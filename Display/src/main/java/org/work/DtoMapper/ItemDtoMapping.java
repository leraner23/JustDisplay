package org.work.DtoMapper;

import org.springframework.stereotype.Component;
import org.work.Dto.ItemDto;
import org.work.entity.Item;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
public class ItemDtoMapping {

    ///dto to entity mapping need to make entity type method calling dto argument

    public Item DtoToEntity(ItemDto dto){
 Item item = new Item();
item.setName(dto.getName());
item.setDescription(dto.getDescription());
if(dto.getImage() != null){
    item.setImage(dto.getImage().getOriginalFilename());
}
return item;
    }


    public ItemDto EntityToDto(Item item){
        ItemDto dto = new ItemDto();
        dto.setName(item.getName());
       dto.setDescription(item.getDescription());
       return dto;
    }
}
