package kz.renata.exam.Controller;

import kz.renata.exam.Dto.ItemDto;
import kz.renata.exam.Service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/item")
public class ItemController {
    private final ItemService itemService;

    @GetMapping
    public ResponseEntity<?> getAll(){
        return ResponseEntity.ok(itemService.getAll());
    }

    @GetMapping("/{itemId}")
    public ResponseEntity<?> getById(@PathVariable Long itemId){
        return ResponseEntity.ok(itemService.getById(itemId));
    }

    @PostMapping
    public ResponseEntity<?> addItem(@RequestBody ItemDto itemDto){
        itemService.addItem(itemDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/{itemId}")
    public ResponseEntity<?> updateItem(@PathVariable Long itemId,
                                        @RequestBody ItemDto itemDto){
        itemService.updateItem(itemId, itemDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<?> deleteItem(@PathVariable Long itemId){
        itemService.deleteItem(itemId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
