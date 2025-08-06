package com.tpe.service;

import com.tpe.controller.HotelManagementApp;
import com.tpe.domain.Address;
import com.tpe.domain.Guest;
import com.tpe.exceptions.GuestNotFoundException;
import com.tpe.repository.GuestRepository;

import java.util.List;
import java.util.Scanner;

public class GuestService {

    private Scanner scanner= HotelManagementApp.scanner;

    private final GuestRepository guestRepository;

    public GuestService(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    //ÖDEV:idsi verilen misafiri görüntüleme
    public Guest findGuestById(long id) {
        Guest found=guestRepository.findById(id);//id:99 -->null
        try {

            if (found != null) {
                System.out.println("-------------------------------------------");
                System.out.println(found);
                System.out.println("-------------------------------------------");
            } else {
                throw new GuestNotFoundException("Guest not found by ID: " + id);
            }
        }catch (GuestNotFoundException e){
            System.out.println(e.getMessage());
        }
        return found;
    }
    //ÖDEV
    public void getAllGuests() {
        List<Guest> guestList =guestRepository.findAll();//select * from...
        if (guestList.isEmpty()){
            System.out.println("Room list is EMPTY!!!");
        }else {
            System.out.println("------------------ALL ROOMS-------------------------");
            for (Guest guest: guestList){
                System.out.println(guest);
            }
            System.out.println("------------------------------------------------------");
        }
    }

    //9-b
    public void saveGuest() {
        Guest guest=new Guest();
        System.out.println("Enter name : ");
        guest.setName(scanner.nextLine());

        Address address=new Address();
        System.out.println("Enter street");
        address.setStreet(scanner.nextLine());
        System.out.println("Enter city");
        address.setCity(scanner.nextLine());

        System.out.println("Enter country");
        address.setCountry(scanner.nextLine());

        System.out.println("Enter zipcode");
        address.setZipcode(scanner.nextLine());

        guest.setAddress(address);

        guestRepository.saveOrUpdate(guest);
        System.out.println("Guest is saved successfully...");
    }

    public void deleteGuestById(long id) {
        Guest guest=findGuestById(id);
        if (guest!=null) {
            guestRepository.delete(guest);
            System.out.println("Guest is deleted successfully...id: "+id);
        }else {
            System.out.println("Delete operation is CANCELLED!");
        }
    }

    public void updateGuestById(long id) {

        Guest existingGuest =findGuestById(id);

        if (existingGuest !=null){
            System.out.println("Enter new name : ");//B
            existingGuest.setName(scanner.nextLine());

            System.out.println("Enter new street : ");//Y
            existingGuest.getAddress().setStreet(scanner.nextLine());
            System.out.println("Enter new city : ");//Y
            existingGuest.getAddress().setCity(scanner.nextLine());
            System.out.println("Enter new country : ");//Y
            existingGuest.getAddress().setCountry(scanner.nextLine());
            System.out.println("Enter new zipcode : ");//Y
            existingGuest.getAddress().setZipcode(scanner.nextLine());

            guestRepository.saveOrUpdate(existingGuest);
            System.out.println("Guest is updated...");
        }
    }
}
