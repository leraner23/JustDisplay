package org.work.Dto;

import jakarta.persistence.Column;
import org.springframework.web.multipart.MultipartFile;

public class ItemDto {

    private Long itemDtoId;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String Description;
    private MultipartFile Image;

    public Long getItemDtoId() {
        return itemDtoId;
    }

    public void setItemDtoId(Long itemDtoId) {
        this.itemDtoId = itemDtoId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public MultipartFile getImage() {
        return Image;
    }

    public void setImage(MultipartFile image) {
        Image = image;
    }
}
