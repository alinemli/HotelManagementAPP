package com.tpe.service;

import com.tpe.controller.HotelManagementApp;
import com.tpe.domain.Hotel;
import com.tpe.domain.Room;
import com.tpe.exceptions.RoomNotFoundException;
import com.tpe.repository.RoomRepository;

import java.util.List;
import java.util.Scanner;

//NOT:entitynin service classları kendi repository classları ile görüşür
public class RoomService {

    private Scanner scanner= HotelManagementApp.scanner;

    private final RoomRepository roomRepository;//new RoomRepo
    private final HotelService hotelService;//new HotelService:1

    public RoomService(RoomRepository roomRepository,HotelService hotelService) {
        this.roomRepository = roomRepository;
        this.hotelService=hotelService;
    }

    //4-b
    public void saveRoom() {
        Room room=new Room();
        System.out.println("Enter room number : ");
        room.setNumber(scanner.next());

        System.out.println("Enter room capacity : ");
        room.setCapacity(scanner.nextInt());
        scanner.nextLine();

        //bu oda hangi otele ait
        System.out.println("Enter hotel id : ");
        long hotelId= scanner.nextLong();

        //idsi verilen oteli bulalım:hotelService gerekli
        //hotelRepository.findById();-->99-->null
        Hotel hotel =hotelService.findHotelById(hotelId);
        if (hotel!=null){
            room.setHotel(hotel);//ilişki kurulur
          //  hotel.getRooms().add(room);//mappedBy tarafından yapılır
            roomRepository.save(room);
            System.out.println("Room is saved successfully...Room id: "+room.getId());
        }else {
            System.out.println("Room couldn't saved!");
        }
    }

    //5-b:idsi verilen odayı görüntüleme
    public Room findRoomById(long id) {
        Room found=roomRepository.findById(id);//id:99 -->null
        try {

            if (found != null) {
                System.out.println("-------------------------------------------");
                System.out.println(found);
                System.out.println("-------------------------------------------");
            } else {
                throw new RoomNotFoundException("Room not found by ID: " + id);
            }
        }catch (RoomNotFoundException e){
            System.out.println(e.getMessage());
        }
        return found;
    }
    //6-b
    public void getAllRooms() {
        List<Room> roomList=roomRepository.findAll();//select * from...
        if (roomList.isEmpty()){
            System.out.println("Room list is EMPTY!!!");
        }else {
            System.out.println("------------------ALL ROOMS-------------------------");
            for (Room room:roomList){
                System.out.println(room);
            }
            System.out.println("------------------------------------------------------");
        }
    }


    public void deleteRoomById(long id) {
        Room room=findRoomById(id);
        if (room!=null){
            roomRepository.delete(room);
            System.out.println("Room is deleted!");
        }
    }

    public void updateRoomById(long id) {

        Room existingRoom=findRoomById(id);

        if (existingRoom!=null){
            System.out.println("Enter new room number : ");
            existingRoom.setNumber(scanner.nextLine());

            System.out.println("Enter new capacity : ");
            existingRoom.setCapacity(scanner.nextInt());

            //1,B,Y
            roomRepository.update(existingRoom);
            System.out.println("Room is updated...");
        }
    }
}
