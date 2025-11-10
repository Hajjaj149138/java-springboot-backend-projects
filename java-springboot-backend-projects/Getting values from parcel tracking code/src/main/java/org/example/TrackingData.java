package org.example;

import java.util.Scanner;

public class TrackingData {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter the tracking code (e.g., ID-90345-WEIGHT:25.87): ");
        String trackingCode = scanner.nextLine();

        System.out.println("\nInput Tracking Code : " + trackingCode);

        String[] parts = trackingCode.split("-");

        String currentTrackingIdString = parts[1];

        try {
            int currentTrackingId = Integer.parseInt(currentTrackingIdString);
            int nextTrackingId = currentTrackingId + 1;

            System.out.println("\nNext tracking id : " + nextTrackingId);

        } catch (NumberFormatException e) {
            System.out.println("Error: Problem in tracking id");
        }

        String weightPart = parts[2];
        String[] weightAndValue = weightPart.split(":");

        String fullWeightString = weightAndValue[1];

        int decimalIndex = fullWeightString.indexOf('.');

        String weightWithoutDecimalString;

        if (decimalIndex != -1) {
            weightWithoutDecimalString = fullWeightString.substring(0, decimalIndex);
        } else {
            weightWithoutDecimalString = fullWeightString;
        }

        System.out.println("Weight without decimal point : " + weightWithoutDecimalString);

        scanner.close();
    }
}