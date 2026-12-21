package com.hexaware.set2;

import java.util.HashSet;

public class Task2 {

    static String normalize(String value) {
        return value.replaceAll("\\s+", "").toUpperCase();
    }

    public static void main(String[] args) {

        String[][] claims = {
            {"POL 101", "2026-10-01"},
            {"pol101", "2026-10-01"},
            {"POL102", "2026-10-02"},
            {"POL 103", "2026-10-03"},
            {"POL103", "2026-10-03"},
            {"POL104", "2026-10-04"},
            {"POL105", "2026-10-05"},
            {"POL 106", "2026-10-06"},
            {"POL106", "2026-10-06"},
            {"POL107", "2026-10-07"}
        };

        HashSet<String> set = new HashSet<>();
        System.out.println("Duplicate Claim Detection:");
        for (int i = 0; i < claims.length; i++) {

            String policy = normalize(claims[i][0]);
            String date = normalize(claims[i][1]);
            String key = policy + "|" + date;
            if (set.add(key)) {
                System.out.println("Claim " + (i + 1) + ": New Claim");
            } else {
                System.out.println("Claim " + (i + 1) + ": Duplicate Claim");
            }
        }

        System.out.println("\nTotal Claims: " + claims.length);
        System.out.println("Unique Claims: " + set.size());
        System.out.println("Duplicate Claims: " + (claims.length - set.size()));
    }
}


OUTPUT:

Duplicate Claim Detection:
Claim 1: New Claim
Claim 2: Duplicate Claim
Claim 3: New Claim
Claim 4: New Claim
Claim 5: Duplicate Claim
Claim 6: New Claim
Claim 7: New Claim
Claim 8: New Claim
Claim 9: Duplicate Claim
Claim 10: New Claim

Total Claims: 10
Unique Claims: 7
Duplicate Claims: 3

A collision happens when two different keys produce the same hash value or bucket.
Java HashSet handles collisions internally using its hashing mechanism and equality checking. 
We don't need to implement collision handling manually here.
