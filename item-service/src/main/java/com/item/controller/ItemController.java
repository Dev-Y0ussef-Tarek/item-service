package com.item.controller;

import java.io.IOException;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.sql.DataSource;

import com.item.model.Item;
import com.item.service.ItemService;
import com.item.impl.ItemServiceImpl;

@WebServlet("/ItemController")
public class ItemController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Resource(name = "jdbc/itemsdb")
    private DataSource dataSource;

    private ItemService itemService;

    @Override
    public void init() throws ServletException {
        super.init();
        itemService = new ItemServiceImpl(dataSource);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "show-items";
        }

        switch (action) {
            case "add-item":
                addItem(request, response);
                break;
            case "update-item":
                updateItem(request, response);
                break;
            case "delete-item":
                deleteItem(request, response);
                break;
            case "show-item":
                showItem(request, response);
                break;
            case "show-items":
                showItems(request, response);
                break;
            default:
                showItems(request, response);
        }
    }

    private void addItem(HttpServletRequest request, HttpServletResponse response) {
        try {
            String name = request.getParameter("name");
            double price = Double.parseDouble(request.getParameter("price"));
            int totalNumber = Integer.parseInt(request.getParameter("total_number"));

            Item item = new Item(0L, name, price, totalNumber);

            boolean itemAdded = itemService.addItem(item);
            if (itemAdded) {
                showItems(request, response);
            } else {
                request.setAttribute("error", "Failed to add item");
                showItems(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateItem(HttpServletRequest request, HttpServletResponse response) {
        try {
            long id = Long.parseLong(request.getParameter("id"));
            String name = request.getParameter("name");
            double price = Double.parseDouble(request.getParameter("price"));
            int totalNumber = Integer.parseInt(request.getParameter("total_number"));

            Item item = new Item(id, name, price, totalNumber);

            boolean itemUpdated = itemService.updateItem(item);
            if (itemUpdated) {
                showItems(request, response);
            } else {
                request.setAttribute("error", "Failed to update item");
                showItems(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteItem(HttpServletRequest request, HttpServletResponse response) {
        try {
            long id = Long.parseLong(request.getParameter("id"));
            boolean itemDeleted = itemService.deleteItemById(id);

            if (itemDeleted) {
                showItems(request, response);
            } else {
                request.setAttribute("error", "Failed to delete item");
                showItems(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showItems(HttpServletRequest request, HttpServletResponse response) {
        try {
            List<Item> items = itemService.getAllItems();

            request.setAttribute("items", items);

            request.getRequestDispatcher("/show-items.jsp").forward(request, response);
        } catch (Exception e) {
            System.out.println("--------->" + e.getMessage());
        }
    }

    private void showItem(HttpServletRequest request, HttpServletResponse response) {
        try {
            long id = Long.parseLong(request.getParameter("id"));
            Item item = itemService.getItemById(id);

            request.setAttribute("item", item);
            request.getRequestDispatcher("/update-item.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
