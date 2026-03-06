package org.example;

import java.util.*;

public class PhoneBook {
    private Map<String, List<String>> phoneBook;

    public PhoneBook() {
        this.phoneBook = new HashMap<>();
    }

    public void add(String surname, String phoneNumber) {
        List<String> phoneNumbers = phoneBook.get(surname);

        if (phoneNumbers == null) {
            phoneNumbers = new ArrayList<>();
            phoneBook.put(surname, phoneNumbers);
        }

        phoneNumbers.add(phoneNumber);
    }


    public List<String> get(String surname) {
        List<String> result = phoneBook.get(surname);
        return result != null ? result : new ArrayList<>();
    }
}

