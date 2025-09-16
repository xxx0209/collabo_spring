package com.coffee.controller;

import com.coffee.entity.Fruit;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class FruitController {

    @GetMapping("/fruit")
    public Fruit test() {
        Fruit bean = new Fruit();
        bean.setId("banana");
        bean.setName("바나나");
        bean.setPrice(1000);
        return bean;
    }

    @GetMapping("/fruit/list")
    public List<Fruit> testList() {

        List<Fruit> fruitList = new ArrayList<Fruit>();

        Fruit fruit1 = new Fruit();
        fruit1.setId("banana");
        fruit1.setName("바나나");
        fruit1.setPrice(1000);

        Fruit fruit2 = new Fruit();
        fruit2.setId("apple");
        fruit2.setName("사과");
        fruit2.setPrice(2000);

        fruitList.add(fruit1);
        fruitList.add(fruit2);
        fruitList.add(new Fruit("grape", "포도", 3000));

        return fruitList;
    }
}
