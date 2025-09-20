package com.todoapp.todo.service;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsClass {
    public static void main(String[] args) {
        var immutableList = Stream.of("red","green",null).toList();

        var modifiabvlelist = Stream.of("red","green",null).collect(Collectors.toList());

        record Product(String name,String category,int price){};
        Stream<Product> products = Stream.of(
                new Product("Laptop","Electronics",1000),
                new Product("TV","Electronics",1500),
                new Product("Sofa","Furniture",700),
                new Product("Table","Furniture",300),
                new Product("Lamp","Home Decor",50)
        );

//        Map<String, List<Product>> stringListMap = products.collect(Collectors.groupingBy(Product::category));
//        System.out.println(stringListMap);
//
//        Map<String, Integer> stringListMap1 = products.collect(Collectors.groupingBy(Product::category,Collectors.summingInt(Product::price)));

        var filteredProd = products.filter(product -> product.price > 50).toList();
        System.out.println(filteredProd);
    }

}
