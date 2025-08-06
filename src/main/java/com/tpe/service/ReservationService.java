package com.tpe.service;

import com.tpe.controller.HotelManagementApp;
import com.tpe.domain.Guest;
import com.tpe.domain.Hotel;
import com.tpe.domain.Reservation;
import com.tpe.domain.Room;
import com.tpe.exceptions.ReservationNotFoundException;
import com.tpe.repository.ReservationRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class ReservationService {

    private Scanner scanner= HotelManagementApp.scanner;

    private final ReservationRepository reservationRepository;
    private final RoomService roomService;
    private final GuestService guestService;

    public ReservationService(ReservationRepository reservationRepository, RoomService roomService, GuestService guestService) {
        this.reservationRepository = reservationRepository;
        this.roomService = roomService;
        this.guestService = guestService;
    }

    //ÖDEV:idsi verilen rezervasyonu görüntüleme
    public Reservation findReservationById(long id) {
        Reservation found=reservationRepository.findById(id);//id:99 -->null
        try {

            if (found != null) {
                System.out.println("-------------------------------------------");
                System.out.println(found);
                System.out.println("-------------------------------------------");
            } else {
                throw new ReservationNotFoundException("Reservation not found by ID: " + id);
            }
        }catch (ReservationNotFoundException e){
            System.out.println(e.getMessage());
        }
        return found;
    }
    //ÖDEV
    public void getAllReservations() {
        List<Reservation> reservationList =reservationRepository.findAll();//select * from...
        if (reservationList.isEmpty()){
            System.out.println("Room list is EMPTY!!!");
        }else {
            System.out.println("------------------ALL ROOMS-------------------------");
            for (Reservation reservation: reservationList){
                System.out.println(reservation);
            }
            System.out.println("------------------------------------------------------");
        }
    }

    //10-b
    public void createReservation() {
        Reservation reservation=new Reservation();
        System.out.println("Enter check-in date (yyyy-MM-dd) : ");
        String checkIn=scanner.next();
        System.out.println("Enter check-out date (yyyy-MM-dd) : ");
        String checkOut=scanner.next();
        //tarihlerin odanın diğer rezervasyonları ile karşılaştırılıp
        //çakışmadığını kontrol ettiğimizi kabul ediyoruz.

        reservation.setCheckIn(LocalDate.parse(checkIn));
        reservation.setCheckOut(LocalDate.parse(checkOut));

        System.out.println("Enter room id : ");
        long roomId= scanner.nextLong();
        scanner.nextLine();

        System.out.println("Enter guest id : ");
        long guestId= scanner.nextLong();
        scanner.nextLine();

        //idsi verilen odayı bulalım
        Room room =roomService.findRoomById(roomId);
        Guest guest=guestService.findGuestById(guestId);

        if (room!=null && guest!=null){

            reservation.setRoom(room);//objeler ilişki kuruldu
            reservation.setGuest(guest);

            reservationRepository.save(reservation);
            System.out.println("Reservation is created successfully...");
        }else {
            System.out.println("Reservation couldn't be created!!!");
        }
    }

    public void updateReservation(Long id) {
        //gerekli çakışma kontrollerinin yapıldığını kabul ediyoruz!!!
        Reservation existingReservation=findReservationById(id);
        if (existingReservation!=null) {
            System.out.println("Enter new check-in date (yyyy-MM-dd) : ");
            String checkIn = scanner.next();
            System.out.println("Enter new check-out date (yyyy-MM-dd) : ");
            String checkOut = scanner.next();

            existingReservation.setCheckIn(LocalDate.parse(checkIn));
            existingReservation.setCheckOut(LocalDate.parse(checkOut));

            System.out.println("Enter new room id : ");
            long roomId = scanner.nextLong();
            scanner.nextLine();

            System.out.println("Enter new guest id : ");
            long guestId = scanner.nextLong();
            scanner.nextLine();

            //idsi verilen odayı bulalım
            Room room = roomService.findRoomById(roomId);
            Guest guest = guestService.findGuestById(guestId);

            if (room != null && guest != null) {

                existingReservation.setRoom(room);//objeler ilişki kuruldu
                existingReservation.setGuest(guest);

                reservationRepository.update(existingReservation);
                System.out.println("Reservation is updated successfully...");
            } else {
                System.out.println("Reservation couldn't be updated!!!");
            }
        }
    }
    public void deleteReservationById(long id) {
        //idsi verilen hotel tabloda var mı
        Reservation reservation=findReservationById(id);
        if (reservation!=null) {
            reservationRepository.delete(reservation);
            System.out.println("Reservation is deleted successfully...id: "+id);
        }else {
            System.out.println("Delete operation is CANCELLED!");
        }
    }
}
