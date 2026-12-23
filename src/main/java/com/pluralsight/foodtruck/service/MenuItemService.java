package com.pluralsight.foodtruck.service;

import com.pluralsight.foodtruck.models.MenuItem;
import com.pluralsight.foodtruck.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// The work on menu items: reading and saving dishes.
// Ticket 1: write the body of each method. TruckService shows the same work for trucks.
@Service
public class MenuItemService {
    private final MenuItemRepository menuItemRepository;

    public MenuItemService(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    public List<MenuItem> getAll() {
        // get every menu item
        return menuItemRepository.findAll();
    }

    public MenuItem getById(int id) {
        // get one menu item by its id; null when there is none
        return menuItemRepository.findById(id).orElse(null);
    }

    public MenuItem create(MenuItem menuItem) {
        // insert a new menu item and return it with its new id
        // (a body that carries an id must still create a new row)

        return menuItemRepository.save(menuItem);
    }

    public MenuItem update(int id, MenuItem menuItem) {
        // replace every field of the menu item with this id and return it
        // null when there is no menu item with this id
        MenuItem existing = menuItemRepository.findById(id).orElse(null);

        if (existing == null){
            return null;
        }

        existing.setName(menuItem.getName());
        existing.setPrice(menuItem.getPrice());
        existing.setVegetarian(menuItem.isVegetarian());

        return menuItemRepository.save(existing);
    }

    public void delete(int id) {
        // delete the menu item with this id
        menuItemRepository.deleteById(id);


    }
}
