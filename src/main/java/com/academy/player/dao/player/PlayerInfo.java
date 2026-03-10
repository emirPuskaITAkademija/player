package com.academy.player.dao.player;

import javafx.scene.paint.Color;

import java.io.Serializable;
import java.util.Objects;
//klasa PlayerInfo u Java App predstavlja tabelu player_info iz MySQL Baze

/**
 * 1/1 -> MySQL DB player_info <-> PlayerInfo klasom u APP
 *
 * TABELA - struktura player_info(id, first_name, last_name..)
 * KLASA - struktura  PlayerInfo(id , firstName, lastName, ..)
 * <p>
 *      Podaci nisu sačuvani u TABELI - nego u REDOVIMA
 *      Podaci nisu učitani u KLASU - nego u OBJEKTE/INSTANCE kreirane po šablonu klase
 * </p>
 */
public class PlayerInfo implements Serializable {
    private Integer id;
    private String firstName;
    private String lastName;
    private String sport;
    private Integer years;
    private boolean vegetarian;
    private Color color;


    public PlayerInfo() {
    }

    public PlayerInfo(Integer id, String firstName, String lastName, String sport, Integer years, boolean vegetarian, Color color) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.sport = sport;
        this.years = years;
        this.vegetarian = vegetarian;
        this.color = color;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getSport() {
        return sport;
    }

    public void setSport(String sport) {
        this.sport = sport;
    }

    public Integer getYears() {
        return years;
    }

    public void setYears(Integer years) {
        this.years = years;
    }

    public boolean isVegetarian() {
        return vegetarian;
    }

    public void setVegetarian(boolean vegetarian) {
        this.vegetarian = vegetarian;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PlayerInfo that = (PlayerInfo) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "PlayerInfo{" +
                "lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", id=" + id +
                '}';
    }
}
