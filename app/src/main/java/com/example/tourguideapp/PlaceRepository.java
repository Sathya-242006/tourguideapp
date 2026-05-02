package com.example.tourguideapp;

import java.util.ArrayList;
import java.util.List;

public class PlaceRepository {
    public static List<Place> getPlaces() {
        List<Place> places = new ArrayList<>();
        places.add(new Place("Ooty", "Tamil Nadu", "Queen of Hill Stations", android.R.drawable.ic_menu_gallery, "Oct to June"));
        places.add(new Place("Munnar", "Kerala", "Tea plantations and scenic beauty", android.R.drawable.ic_menu_gallery, "Sept to March"));
        places.add(new Place("Wayanad", "Kerala", "Lush green forests and waterfalls", android.R.drawable.ic_menu_gallery, "Oct to May"));
        places.add(new Place("Hampi", "Karnataka", "Historical ruins and temples", android.R.drawable.ic_menu_gallery, "Oct to Feb"));
        places.add(new Place("Mysore", "Karnataka", "City of palaces and heritage", android.R.drawable.ic_menu_gallery, "Oct to March"));
        places.add(new Place("Alleppey", "Kerala", "Backwaters and houseboat cruises", android.R.drawable.ic_menu_gallery, "Nov to Feb"));
        places.add(new Place("Pondicherry", "Puducherry", "French colonial architecture and beaches", android.R.drawable.ic_menu_gallery, "Oct to March"));
        places.add(new Place("Varkala", "Kerala", "Cliff-side beaches", android.R.drawable.ic_menu_gallery, "Oct to March"));
        places.add(new Place("Coorg", "Karnataka", "Coffee plantations and misty hills", android.R.drawable.ic_menu_gallery, "Oct to March"));
        places.add(new Place("Kodaikanal", "Tamil Nadu", "Princess of Hill Stations", android.R.drawable.ic_menu_gallery, "April to June"));
        return places;
    }
}
