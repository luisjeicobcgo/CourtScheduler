package com.example.courtscheduler;

import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class Dashboard extends AppCompatActivity {

    Button btnDate, btnTime9, btnTime10;
    Button btnConfirm, btnFindGame;
    Button btnHome, btnBookings, btnCourts, btnAccount;

    TextView tvUpcoming;

    String selectedCourt = "";
    String selectedDate = "";
    String selectedTime = "";

    ArrayList<String> bookingList = new ArrayList<>();
}