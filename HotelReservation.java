package codealphatask;
import java.util.Scanner;

public class HotelReservation
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        String room[] = {"Standard", "Deluxe", "Suite"};
        boolean booked[] = {false, false, false};

        int ch;

        do
        {
            System.out.println("\n--- Hotel Reservation System ---");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");
            ch = sc.nextInt();

            switch(ch)
            {
                case 1:
                    System.out.println("\nRoom Status:");
                    for(int i=0; i<room.length; i++)
                    {
                        if(booked[i])
                            System.out.println((i+1)+". "+room[i]+" - Booked");
                        else
                            System.out.println((i+1)+". "+room[i]+" - Available");
                    }
                    break;

                case 2:
                    System.out.print("Enter Room Number (1-3): ");
                    int b = sc.nextInt();

                    if(!booked[b-1])
                    {
                        booked[b-1] = true;
                        System.out.println("Room Booked Successfully");
                    }
                    else
                    {
                        System.out.println("Room Already Booked");
                    }
                    break;

                case 3:
                    System.out.print("Enter Room Number (1-3): ");
                    int c = sc.nextInt();

                    if(booked[c-1])
                    {
                        booked[c-1] = false;
                        System.out.println("Booking Cancelled");
                    }
                    else
                    {
                        System.out.println("Room is Not Booked");
                    }
                    break;

                case 4:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(ch != 4);
    }
}