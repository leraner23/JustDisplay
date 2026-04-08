package org.work.service;

import org.work.Dto.ItemDto;
import org.work.entity.Item;

import java.util.List;

public interface itemService {
     String registerItem(ItemDto dto);
     void deleteItem(Long itemId);
     String updateItem(Long itemId, ItemDto dto);
     List<Item> showAllItem();
}
