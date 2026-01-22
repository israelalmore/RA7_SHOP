/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author israel
 */
abstract class Person {

    private String name;

    protected abstract void name();

    public Person(String name) {
        this.name = name;
    }
}
