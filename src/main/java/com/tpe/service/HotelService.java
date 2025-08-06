package com.tpe.service;

import com.tpe.controller.HotelManagementApp;
import com.tpe.domain.Hotel;
import com.tpe.exceptions.HotelNotFoundException;
import com.tpe.repository.HotelRepository;

import java.util.List;
import java.util.Scanner;

public class HotelService {

    private final HotelRepository hotelRepository;/*=new HotelRepository()*/

    //paramli const:söz veriyorum objeyi oluştururken sana repo vericem
    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    private Scanner scanner= HotelManagementApp.scanner;


    //1-c
    public void saveHotel(){
        Hotel hotel=new Hotel();

        System.out.println("Enter hotel id : ");//idsi benzersiz olmalı
        hotel.setId(scanner.nextLong());
        scanner.nextLine();

        System.out.println("Enter hotel name : ");
        hotel.setName(scanner.nextLine());

        System.out.println("Enter hotel location : ");
        hotel.setLocation(scanner.nextLine());

        hotelRepository.save(hotel);

        System.out.println("Hotel is saved successfully. Hotel ID : "+hotel.getId());

    }

    //2-b:idsi verilen oteli görüntüleme
    public Hotel findHotelById(long id) {
       Hotel found=hotelRepository.findById(id);//id:99 -->null
        try {

            if (found != null) {
                System.out.println("-------------------------------------------");
                System.out.println(found);
                System.out.println("-------------------------------------------");
            } else {
                throw new HotelNotFoundException("Hotel not found by ID: " + id);
            }
        }catch (HotelNotFoundException e){
            System.out.println(e.getMessage());
        }
        return found;
    }
     //3-b
    public void getAllHotels() {
        List<Hotel> hotelList=hotelRepository.findAll();//select * from...
        if (hotelList.isEmpty()){
            System.out.println("Hotel list is EMPTY!!!");
        }else {
            System.out.println("------------------ALL HOTELS-------------------------");
            for (Hotel hotel:hotelList){
                System.out.println(hotel);
            }
            System.out.println("------------------------------------------------------");
        }
    }
    //7-b
    public void deleteHotelById(long id) {
        //idsi verilen hotel tabloda var mı
        Hotel hotel=findHotelById(id);
        if (hotel!=null) {
            hotelRepository.delete(hotel);
            System.out.println("Hotel is deleted successfully...id: "+id);
        }else {
            System.out.println("Delete operation is CANCELLED!");
        }
    }

    //8-b
    public void updateHotelById(long id) {
//        hotelRepository.findById(id)//null
//        if (null) {
//            throw new HotelNotFoundException
//        }
        Hotel existingHotel=findHotelById(id);//1,A,X

        if (existingHotel!=null){
            System.out.println("Enter new hotel name : ");//B
            existingHotel.setName(scanner.nextLine());

            System.out.println("Enter new hotel location : ");//Y
            existingHotel.setLocation(scanner.nextLine());

            //1,B,Y
            hotelRepository.update(existingHotel);//1,B,Y:detached
            System.out.println("Hotel is updated...");
        }
    }
}
