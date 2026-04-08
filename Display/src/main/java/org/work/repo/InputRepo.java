package org.work.repo;

import com.fasterxml.jackson.annotation.OptBoolean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.work.entity.Item;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Repository
public interface InputRepo extends JpaRepository<Item,Long> {

    Optional<Item> findByItemId(Long itemId);
    Optional<Item> findByName(String name);

}