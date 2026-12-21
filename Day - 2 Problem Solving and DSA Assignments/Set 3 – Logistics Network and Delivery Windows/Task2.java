package com.hexaware.set3;

import java.util.HashMap;
import java.util.HashSet;

public class Task2 {

    public static void main(String[] args) {

        String[] tracking = { "P101", "P102", "P103", "P101", "P104", "P102", "P105", "P106", "P103", "P107" };
        String[] hub = { "H1", "H2", "H1", "H1", "H3", "H2", "H4", "H2", "H1", "H3" };

        HashMap<String, HashSet<String>> map =new HashMap<>();
        System.out.println("Parcel Scan Details:");
        for (int i = 0; i < tracking.length; i++) {
            String parcel = tracking[i];
            String location = hub[i];
            if (!map.containsKey(parcel)) {
                map.put(parcel, new HashSet<>());
            }
            HashSet<String> hubs = map.get(parcel);
            if (hubs.contains(location)) {
                System.out.println(parcel + " scanned twice at " + location);
            } else {
                hubs.add(location);
                System.out.println(parcel + " scanned at " + location);
            }
        }
        System.out.println("\nTotal Unique Parcels: " + map.size());
    }
}


OUTPUT:

Parcel Scan Details:
P101 scanned at H1
P102 scanned at H2
P103 scanned at H1
P101 scanned twice at H1
P104 scanned at H3
P102 scanned twice at H2
P105 scanned at H4
P106 scanned at H2
P103 scanned twice at H1
P107 scanned at H3

Total Unique Parcels: 7

HashSet stores the hubs where each parcel has been scanned.
If the same parcel is scanned again at the same hub, it reports a duplicate.
