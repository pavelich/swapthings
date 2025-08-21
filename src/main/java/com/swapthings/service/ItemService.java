package com.swapthings.service;

import com.swapthings.model.Item;
import com.swapthings.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ItemService {
    @Autowired
    private ItemRepository itemRepository;

    public Item addItem(Item item) {
        return itemRepository.save(item);
    }

    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    public Item updateItem(Item item) {
        return itemRepository.save(item);
    }

    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }

    public List<Item> searchItems(String query) {
        return itemRepository.searchItems(query);
    }

    public List<Item> getItemsByUser(Long userId) {
        return itemRepository.findByOwnerId(userId);
    }
}