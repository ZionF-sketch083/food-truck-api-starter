package com.pluralsight.foodtruck.controllers;

import com.pluralsight.foodtruck.models.MenuItem;
import com.pluralsight.foodtruck.service.MenuItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

// Receives every request for /menu-items and decides the answer.
// Ticket 1: this class is not a controller yet.
// add the annotations to make this a REST controller
// add the annotation to make this controller the endpoint for the url
//     http://localhost:8080/menu-items
// add the annotation to allow requests from another origin

@RestController
@RequestMapping("/menu-items")
@CrossOrigin
public class MenuItemController {
    // a menu item controller depends on the service layer
    private MenuItemService menuItemService;

    // add a constructor so that Spring hands over the menuItemService

    public MenuItemController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    // add the annotation for a GET action
    //     GET http://localhost:8080/menu-items
    @GetMapping
    public List<MenuItem> getAll(@RequestParam(required = false) String name,
                                 @RequestParam(required = false) BigDecimal price,
                                 @RequestParam(required = false) boolean vegetarian) {
        // return every menu item (200 OK)
        return menuItemService.getAll();
    }

    // add the annotation for a GET action; the url includes the id
    //     GET http://localhost:8080/menu-items/3
    @GetMapping("/{id}")
    public MenuItem getById(@PathVariable int id) {
        // return the menu item with this id (200 OK)
        if (id <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The id must be 1 or more, not " + id);
        }

        MenuItem menuItem = menuItemService.getById(id);
        // an unknown id answers 404 Not Found, with a message that names the id

        if (menuItem == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Unable to find id");
        }
        return menuItem;
    }

    // add the annotation for a POST action
    //     POST http://localhost:8080/menu-items     body: a menu item
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<MenuItem> create(@Valid @RequestBody MenuItem menuItem) {
        // insert the menu item and return it, with its new id, with status 201 Created
        MenuItem saved = menuItemService.create(menuItem);

        if (saved == null){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This id " + menuItem.getMenuItemId() + " is already exists");
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // add the annotation for a PUT action; the url includes the id
    //     PUT http://localhost:8080/menu-items/3     body: a menu item
    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public MenuItem update(@PathVariable int id, @RequestBody MenuItem menuItem) {
        // replace every field of the menu item and return it (200 OK)
        // an unknown id answers 404 Not Found
        MenuItem updated = menuItemService.update(id, menuItem);

        if (updated == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "This id " + menuItem.getMenuItemId() + " can not be found");
        }

        return updated;
    }

    // add the annotation for a DELETE action; the url includes the id
    //     DELETE http://localhost:8080/menu-items/3
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        // delete the menu item and answer 204 No Content
        // an unknown id answers 404 Not Found
        if (menuItemService.getById(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "This id " + id + " can not be found");
        }
        menuItemService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
