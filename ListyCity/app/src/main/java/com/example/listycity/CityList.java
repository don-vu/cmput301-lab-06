package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     *  This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     *  Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This returns whether a city is in a list
     * @param city
     * This is the city to check
     * @return
     * boolean value
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Check if a city is present in the list.
     * If it does then remove it from the list, if not then **throw an exception**
     * @param city
     * @throws Exception
     */
    public void removeCity(City city) throws Exception {
        if (hasCity(city)) {
            cities.remove(city);
        } else {
            throw new Exception();
        }
    }

    /**
     * This returns how many cities are in the list
     * @return
     */
    public int countCities() {
        return cities.size();
    }
}