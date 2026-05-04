package com.scwd.hotel.service;

import com.scwd.hotel.entities.Hotel;

import java.util.List;

public interface HotelService {
    //Crete
    Hotel create(Hotel hotel);
    //Get
    Hotel getHotel(String id);
    //GetAll
    List<Hotel> getAllHotel();

    Hotel update(Hotel hotel, String id);
}
