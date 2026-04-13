package org.work.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.work.Dto.ItemDto;
import org.work.Exception.CustomException.DuplicateItemException;
import org.work.Exception.CustomException.ResourceNotFoundException;
import org.work.entity.Item;
import org.work.repo.InputRepo;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class ItemServiceImpl implements itemService{
    @Value("${file.image}")
    private String image;
    private final InputRepo itemRepo;

    public ItemServiceImpl(InputRepo itemRepo) {
        this.itemRepo = itemRepo;
    }

    @Override
    public String registerItem(ItemDto dto) {
        if (dto.getName() == null) {
           throw new ResourceNotFoundException("the item is not provided" );
        }

        if(dto.getImage() == null || dto.getImage().isEmpty()){ //used the .isEmpty() on the image as the image is not null to look it's component
            throw new ResourceNotFoundException("Image not found");
        }
        if(!itemRepo.findByName(dto.getName()).isEmpty()){
            throw new DuplicateItemException("the item : "+ dto.getName() +"already registered" );
        }
        System.out.println(dto.getName());
        System.out.println(dto.getDescription());
        System.out.println(dto.getImage().getOriginalFilename());

        Item newItem = new Item();
        newItem.setName(dto.getName());
        newItem.setDescription(dto.getDescription());

            try {

                //chance of injection + error on path
//                String filename = dto.getImage().getOriginalFilename();
//                Path path = Paths.get("Image/" + filename);
//                newItem.setImage(filename);

                String filename = dto.getImage().getOriginalFilename();
                //for db
                String dbPath = System.currentTimeMillis()+"-"+filename;
               // for disk
                Path path = Paths.get(image + "/" + filename);
                Files.createDirectories(path.getParent()); // to create parent directory or send no error if available
                dto.getImage().transferTo(path.toFile());
                newItem.setImage(dbPath);
                itemRepo.save(newItem);
                return "registered";
            } catch (Exception e) {
                return e.getMessage();
            }


    }

    @Override
    public void deleteItem(Long itemId){
        Item item = itemRepo.findByItemId(itemId).orElseThrow(()-> new ResourceNotFoundException("item not found through itemID"));
        itemRepo.deleteById(itemId);
        System.out.println("item deleted");
    }


    @Override
   public  String updateItem(Long itemId, ItemDto dto){
        Item foundItem = itemRepo.findByItemId(itemId).orElseThrow(()->new ResourceNotFoundException("Item not found"));

            foundItem.setDescription(dto.getDescription());
            foundItem.setName(dto.getName());
            if(dto.getImage() != null ) {
                String filename = dto.getImage().getOriginalFilename();

                try{
                    Path path = Paths.get(image+"/"+filename);
                    Files.createDirectories(path.getParent());
                    dto.getImage().transferTo(path.toFile());
                    foundItem.setImage(filename);
                    itemRepo.save(foundItem);
                    return "Updated";
                }catch (Exception e){
                    return e.getMessage();
                }

            }
        return "not updated";
    }
    @Override
    public  List<Item> showAllItem(){
        return itemRepo.findAll();
  }


}
