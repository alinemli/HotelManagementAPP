package com.tpe.controller;

import com.tpe.config.HibernateUtils;
import com.tpe.repository.GuestRepository;
import com.tpe.repository.HotelRepository;
import com.tpe.repository.ReservationRepository;
import com.tpe.repository.RoomRepository;
import com.tpe.service.GuestService;
import com.tpe.service.HotelService;
import com.tpe.service.ReservationService;
import com.tpe.service.RoomService;

import java.util.Scanner;

public class HotelManagementApp {

    public static Scanner scanner=new Scanner(System.in);

    //ana menü kullanıcıya gösterilir ve seçimi alınır
    public static void displayHotelManagementAppMenu(){
        //NOT:sadece 1'er tane service ve repo objeleri oluşturulur ve tüm uygulamada kullanılır.
        HotelRepository hotelRepository=new HotelRepository();
        //bu objeyi hotelservicete kullandığımız gibi aynı zamanda roomservis için de kullanabiliriz.
        HotelService hotelService=new HotelService(hotelRepository);//2.obje
        //bağımlılığı enjekte etmek:obje oluşturma maliyeti azalır

        RoomRepository roomRepository=new RoomRepository();
        RoomService roomService=new RoomService(roomRepository,hotelService);

        GuestRepository guestRepository=new GuestRepository();
        GuestService guestService=new GuestService(guestRepository);

        ReservationRepository reservationRepository=new ReservationRepository();
        ReservationService reservationService=new ReservationService(reservationRepository,roomService,guestService);


        int choice;

        do {
            System.out.println("========== Hotel Management System ==========");
            System.out.println("1.Hotel Operations");
            System.out.println("2.Room Operations");
            System.out.println("3.Guest Operations");
            System.out.println("4.Reservation Operations");
            System.out.println("0.Exit");
            System.out.print("Enter your choice : ");
            choice= scanner.nextInt();// \n
            scanner.nextLine();

            switch (choice){
                case 1:
                    //otelle ilgili işlemler listelenmeli
                    displayHotelOperationsMenu(hotelService);
                    break;
                case 2:
                    displayRoomOperationsMenu(roomService);
                    break;
                case 3:
                    displayGuestOperationsMenu(guestService);
                    break;
                case 4:
                    displayReservationOperationsMenu(reservationService);
                    break;
                case 0:
                    System.out.println("Good bye..:)");
                    HibernateUtils.shutdown();
                    break;
                default:
                    System.out.println("Invalid choice, please try again!");
                    break;
            }

        }while (choice!=0);

    }


    //her bir kategori için ayrı metodlar oluşturalım:işlemleri listeleyen ve seçimi alan
    //hotel operations
    private static void displayHotelOperationsMenu(HotelService hotelService){

        //HotelService hotelService=new HotelService();
        long id;

        boolean exit=false;
        while (!exit){
            System.out.println("==== Hotel Operations ====");
            System.out.println("1. Add a new hotel");
            System.out.println("2. Find Hotel By ID");
            System.out.println("3. Delete Hotel By ID");
            System.out.println("4. Find All Hotels");
            System.out.println("5. Update Hotel By ID");
            System.out.println("0. Return to Main Menu");
            System.out.print("Enter your choice: ");
            int choice= scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1:
                    //1-a:oteli kaydetme
                    //serviste metod çağırılıcak
                    hotelService.saveHotel();
                    break;
                case 2:
                    //2-a:bir oteli görüntüleme
                    System.out.println("Enter hotel id: ");
                    id=scanner.nextLong();
                    scanner.nextLine();
                    hotelService.findHotelById(id);
                    break;
                case 3:
                    //7-a
                    System.out.println("Enter hotel id: ");
                    id=scanner.nextLong();
                    scanner.nextLine();
                    hotelService.deleteHotelById(id);
                    break;
                case 4:
                    //3-a:tüm otelleri listeleme
                    hotelService.getAllHotels();
                    break;
                case 5:
                    //8-a
                    System.out.println("Enter hotel id: ");
                    id=scanner.nextLong();
                    scanner.nextLine();
                    hotelService.updateHotelById(id);
                    break;
                case 0:
                    exit=true;
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice, please try again!");
                    break;
            }
        }


    }

    //room operations
    private static void displayRoomOperationsMenu(RoomService roomService) {

        long id;

        boolean exit = false;
        while (!exit) {
            System.out.println("==== Room Operations ====");
            System.out.println("1. Add a new room");
            System.out.println("2. Find Room By ID");
            System.out.println("3. Delete Room By ID");
            System.out.println("4. Find All Rooms");
            System.out.println("5. Update Room By ID");
            System.out.println("0. Return to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    //4-a
                    roomService.saveRoom();
                    break;
                case 2:
                    //5-a:ÖDEV
                    System.out.println("Enter room id: ");
                    id=scanner.nextLong();
                    scanner.nextLine();
                    roomService.findRoomById(id);
                    break;
                case 3:
                    //ÖDEV:)
                    System.out.println("Enter room id: ");
                    id=scanner.nextLong();
                    scanner.nextLine();
                    roomService.deleteRoomById(id);
                    break;
                case 4:
                    //6-a:ÖDEV
                    roomService.getAllRooms();
                    break;
                case 5:
                    //ÖDEV:)
                    //sadece number ve capacity
                    System.out.println("Enter room id: ");
                    id=scanner.nextLong();
                    scanner.nextLine();
                    roomService.updateRoomById(id);
                    break;
                case 0:
                    exit = true;
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }

    }

    //guest operations
    private static void displayGuestOperationsMenu(GuestService guestService) {
        long id;

        boolean exit = false;
        while (!exit) {
            System.out.println("==== Guest Operations ====");
            System.out.println("1. Add a new guest");
            System.out.println("2. Find Guest By ID");
            System.out.println("3. Delete Guest By ID");
            System.out.println("4. Find All Guests");
            System.out.println("5. Update Guest By ID");
            System.out.println("0. Return to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    //9-a
                    guestService.saveGuest();
                    break;
                case 2:
                    //ÖDEV
                    System.out.println("Enter guest id: ");
                    id=scanner.nextLong();
                    scanner.nextLine();
                    guestService.findGuestById(id);
                    break;
                case 3:
                    //ÖDEV:)
                    System.out.println("Enter guest id: ");
                    id=scanner.nextLong();
                    scanner.nextLine();
                    guestService.deleteGuestById(id);
                    break;
                case 4:
                    //ÖDEV
                    guestService.getAllGuests();
                    break;
                case 5:
                    //ÖDEV:)
                    System.out.println("Enter guest id: ");
                    id=scanner.nextLong();
                    scanner.nextLine();
                    guestService.updateGuestById(id);
                    break;
                case 0:
                    exit = true;
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice, try again!");
                    break;
            }
        }
    }

    //reservation operations
    private static void displayReservationOperationsMenu(ReservationService reservationService) {
        long id;

        boolean exit = false;
        while (!exit) {
            System.out.println("==== Reservation Operations ====");
            System.out.println("1. Add a new reservation");
            System.out.println("2. Find Reservation By ID");
            System.out.println("3. Find All Reservations");
            System.out.println("4. Delete Reservation By ID");
            System.out.println("5. Update Reservation By ID");
            System.out.println("0. Return to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    //10-a
                    reservationService.createReservation();
                    break;
                case 2:
                    //ÖDEV
                    System.out.println("Enter room id: ");
                    id=scanner.nextLong();
                    scanner.nextLine();
                    reservationService.findReservationById(id);
                    break;
                case 3:
                    //ÖDEV:)
                    reservationService.getAllReservations();
                    break;
                case 4:
                    //ÖDEV
                    System.out.println("Enter reservation id: ");
                    id=scanner.nextLong();
                    scanner.nextLine();
                    reservationService.deleteReservationById(id);
                    break;
                case 5:
                    //ÖDEV:)
                    System.out.println("Enter reservation id: ");
                    id=scanner.nextLong();
                    scanner.nextLine();
                    reservationService.updateReservation(id);
                    break;
                case 0:
                    exit = true;
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }


    }


}
