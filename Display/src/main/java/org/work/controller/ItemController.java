package org.work.controller;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.work.Dto.ItemDto;
import org.work.entity.Item;
import org.work.service.ItemServiceImpl;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;


@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping("/api-item")
public class ItemController {

    private final ItemServiceImpl itemService;

    public ItemController(ItemServiceImpl itemService) {
        this.itemService = itemService;
    }

    @GetMapping("/item-show")
    public ResponseEntity<?> showItemDisplay() { //just use List<item> in type
        try {
            List<Item> items = itemService.showAllItem();
            return ResponseEntity.ok(items);
        } catch (Exception e) {
            return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request from server"+ e.getMessage());
        }
    }

    @PostMapping("/item-show")
    public ResponseEntity<?> getItem(@ModelAttribute ItemDto dto){//use modelattribute here because it coverts every type of data into java objects

        System.out.println(dto.getName());
        System.out.println(dto.getDescription());
        System.out.println(dto.getImage().getOriginalFilename());

   if(itemService.registerItem(dto).equals("registered")) {
//       System.out.println(itemService.registerItem(dto));
     return  ResponseEntity.ok("Registered successful");
   }else{
//       System.out.println(itemService.registerItem(dto));
     return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body("not registered");
   }
    }

    @PutMapping("/item-update/{itemId}")
    public ResponseEntity<?> updateItem(@PathVariable Long itemId, @ModelAttribute ItemDto dto ){
      if(itemService.updateItem(itemId,dto).equals("Updated")){
          return ResponseEntity.ok("Item Updated");

      }else{
          return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Item not found to update"); //badrequest()
      }

    }

    @DeleteMapping("/item-delete/{itemId}")
    public ResponseEntity<?> deleteItem(@PathVariable Long itemId) {
        try {
            itemService.deleteItem(itemId);
            return ResponseEntity.ok().body("Item deleted successful");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }


}
