package lab9.soft.api;

import lab9.soft.entities.Item;
import lab9.soft.services.ItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemRestController {

    private final ItemService itemService;

    public ItemRestController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public List<Item> getAll() {
        return itemService.getAllItems();
    }

    @PostMapping
    public Item addItem(@RequestBody Item item) {
        itemService.addItem(item);
        return item;
    }

    @GetMapping("/{id}")
    public Item getOne(@PathVariable Long id) {
        return itemService.getItem(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        itemService.deleteItem(id);
    }
}
