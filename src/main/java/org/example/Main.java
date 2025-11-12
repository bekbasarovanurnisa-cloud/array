package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {
//        //создаем пустой а потом даем значение
//        int [] array = new int [5];
//        array[0]=1 ;
//        array[1]=58;
//        array[2]=23;
//        array[3]=76;
//        array[4]=3;
//        System.out.println(array[1]);

        //другой способ
//        int [] array2= {1,58,23,76,3};
//


//        String [] name = new String[3];
//        name [0]= "aizada";
//        name [1]= "aiana";
//        name [2]= "nisa";
//
        String[] name2 = {"aizada", "aiana", "nisa"};
//        System.out.println(name2[1]);
        //чтоб узнать количество
        System.out.println(name2.length);

        //печатаем каждый элемент по отдельности
        for (int i = 0; i < name2.length; i++) {
            System.out.println(name2[i]);
        }



    }

    }
