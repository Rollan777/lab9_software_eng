package lab9.soft.controllers;

import lab9.soft.services.ItemService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping("/items")
    public String itemsPage(Model model) {
        model.addAttribute("items", itemService.getAllItems());
        return "items";
    }
}
