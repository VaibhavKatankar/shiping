package com.example.myorders;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myorders.adapters.OrderAdapter;
import com.example.myorders.models.Order;
import com.example.jdk.JdkModule;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myorders.adapters.OrderAdapter;
import com.example.myorders.models.Order;
import com.example.jdk.JdkModule;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // Bottom navigation views
    private BottomNavigationView bottomNav;
    private View layoutOrdersPage, layoutHomePage, layoutPaymentsPage, layoutAccountPage;

    // Orders page views
    private RecyclerView rvOrders;
    public OrderAdapter adapter; // modified to public for access from other parts
    public List<Order> allOrdersList; // modified to public
    private List<Order> filteredList;

    private TextView tabAll, tabCompleted, tabCancelled, tabBookedAgain;
    private View bannerInfo, btnCloseBanner;
    private EditText etSearch;
    private View btnFilter, btnSort, btnHelp;

    private String currentSelectedTab = "all"; // all, completed, cancelled, booked_again
    private String currentSearchQuery = "";

    // App State Variables
    private double walletBalance = 450.00;
    private String userName = "Vaibhav Katankar";
    private String userPhone = "+91 98765 43210";
    private String userEmail = "vaibhav@example.com";
    private String homeAddress = "741, Gumanwara, Jhansi";
    private String workAddress = "Elite Crossing, Jhansi";
    private boolean notificationsEnabled = true;
    private String appLanguage = "English";
    private boolean hasActiveBooking = true;
    private String selectedFilterVehicle = "All";
    private String selectedFilterPrice = "All";

    // Home page views
    private TextView tvHomeWelcome;
    private View cardActiveTrip;
    private TextView tvActiveDriverOtp, tvActiveVehicle;
    private View btnTrackRide, btnCallDriver;
    private View btnHomeHourlyRental, btnHomeLocalDelivery, btnHomeOutstation, btnHomePackersMovers, btnHomePromos;

    // Payments page views
    private TextView tvWalletBalance;
    private View btnWalletTopUp;
    private View btnPayUpi, btnPayCard, btnPayCash;
    private TextView tvPayUpiStatus, tvPayCardStatus, tvPayCashStatus;
    private View btnTxn1, btnTxn2;

    // Account page views
    private TextView tvProfileInitial, tvProfileName, tvProfilePhone, tvProfileEmail;
    private View btnEditProfile;
    private TextView tvAddressHome, tvAddressWork;
    private View btnEditHome, btnEditWork;
    private View btnSettingLanguage, btnSettingNotifications, btnSettingSupport;
    private TextView tvCurrentLanguage, tvNotificationStatus;
    private View btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Call JDK module method
        JdkModule.showMessage(this);

        // Bind main structure views
        bottomNav = findViewById(R.id.bottom_navigation);
        layoutOrdersPage = findViewById(R.id.layout_orders_page);
        layoutHomePage = findViewById(R.id.layout_home_page);
        layoutPaymentsPage = findViewById(R.id.layout_payments_page);
        layoutAccountPage = findViewById(R.id.layout_account_page);

        // Bind orders page specific views
        rvOrders = findViewById(R.id.rv_orders);
        tabAll = findViewById(R.id.tab_all);
        tabCompleted = findViewById(R.id.tab_completed);
        tabCancelled = findViewById(R.id.tab_cancelled);
        tabBookedAgain = findViewById(R.id.tab_booked_again);
        bannerInfo = findViewById(R.id.banner_info);
        btnCloseBanner = findViewById(R.id.btn_close_banner);
        etSearch = findViewById(R.id.et_search);
        btnFilter = findViewById(R.id.btn_filter);
        btnSort = findViewById(R.id.btn_sort);
        btnHelp = findViewById(R.id.btn_help);

        // Bind home page specific views
        tvHomeWelcome = findViewById(R.id.tv_home_welcome);
        cardActiveTrip = findViewById(R.id.card_active_trip);
        tvActiveDriverOtp = findViewById(R.id.tv_active_driver_otp);
        tvActiveVehicle = findViewById(R.id.tv_active_vehicle);
        btnTrackRide = findViewById(R.id.btn_track_ride);
        btnCallDriver = findViewById(R.id.btn_call_driver);
        btnHomeHourlyRental = findViewById(R.id.btn_home_hourly_rental);
        btnHomeLocalDelivery = findViewById(R.id.btn_home_local_delivery);
        btnHomeOutstation = findViewById(R.id.btn_home_outstation);
        btnHomePackersMovers = findViewById(R.id.btn_home_packers_movers);
        btnHomePromos = findViewById(R.id.btn_home_promos);

        // Bind payments page specific views
        tvWalletBalance = findViewById(R.id.tv_wallet_balance);
        btnWalletTopUp = findViewById(R.id.btn_wallet_top_up);
        btnPayUpi = findViewById(R.id.btn_pay_upi);
        btnPayCard = findViewById(R.id.btn_pay_card);
        btnPayCash = findViewById(R.id.btn_pay_cash);
        tvPayUpiStatus = findViewById(R.id.tv_pay_upi_status);
        tvPayCardStatus = findViewById(R.id.tv_pay_card_status);
        tvPayCashStatus = findViewById(R.id.tv_pay_cash_status);
        btnTxn1 = findViewById(R.id.btn_txn_1);
        btnTxn2 = findViewById(R.id.btn_txn_2);

        // Bind account page specific views
        tvProfileInitial = findViewById(R.id.tv_profile_initial);
        tvProfileName = findViewById(R.id.tv_profile_name);
        tvProfilePhone = findViewById(R.id.tv_profile_phone);
        tvProfileEmail = findViewById(R.id.tv_profile_email);
        btnEditProfile = findViewById(R.id.btn_edit_profile);
        tvAddressHome = findViewById(R.id.tv_address_home);
        tvAddressWork = findViewById(R.id.tv_address_work);
        btnEditHome = findViewById(R.id.btn_edit_home);
        btnEditWork = findViewById(R.id.btn_edit_work);
        btnSettingLanguage = findViewById(R.id.btn_setting_language);
        tvCurrentLanguage = findViewById(R.id.tv_current_language);
        btnSettingNotifications = findViewById(R.id.btn_setting_notifications);
        tvNotificationStatus = findViewById(R.id.tv_notification_status);
        btnSettingSupport = findViewById(R.id.btn_setting_support);
        btnLogout = findViewById(R.id.btn_logout);

        // Setup bottom navigation listener
        setupBottomNavigation();

        // Initialize orders page data and elements
        allOrdersList = new ArrayList<>();
        filteredList = new ArrayList<>();
        generateMockData();

        // Setup RecyclerView
        adapter = new OrderAdapter(this, filteredList);
        rvOrders.setLayoutManager(new LinearLayoutManager(this));
        rvOrders.setAdapter(adapter);

        // Initial filter load
        applyFilter();

        // Setup page listeners
        setupTabListeners();
        setupBannerListener();
        setupSearchListener();
        setupHelpButton();
        setupFilterSortButtons();
        setupHomeListeners();
        setupPaymentsListeners();
        setupAccountListeners();

        // Load initial UI configurations
        updateHomeUI();
        updatePaymentsUI();
        updateAccountUI();
    }

    private void setupBottomNavigation() {
        // Set Orders tab selected by default on startup
        bottomNav.setSelectedItemId(R.id.navigation_orders);
        showPage("orders");

        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.navigation_home) {
                showPage("home");
                return true;
            } else if (itemId == R.id.navigation_orders) {
                showPage("orders");
                return true;
            } else if (itemId == R.id.navigation_payments) {
                showPage("payments");
                return true;
            } else if (itemId == R.id.navigation_account) {
                showPage("account");
                return true;
            }
            return false;
        });
    }

    private void showPage(String pageName) {
        // Reset all to GONE
        layoutOrdersPage.setVisibility(View.GONE);
        layoutHomePage.setVisibility(View.GONE);
        layoutPaymentsPage.setVisibility(View.GONE);
        layoutAccountPage.setVisibility(View.GONE);
        btnHelp.setVisibility(View.GONE);

        // Show selected page
        switch (pageName) {
            case "home":
                layoutHomePage.setVisibility(View.VISIBLE);
                break;
            case "orders":
                layoutOrdersPage.setVisibility(View.VISIBLE);
                btnHelp.setVisibility(View.VISIBLE);
                break;
            case "payments":
                layoutPaymentsPage.setVisibility(View.VISIBLE);
                break;
            case "account":
                layoutAccountPage.setVisibility(View.VISIBLE);
                break;
        }
    }

    private void generateMockData() {
        allOrdersList.add(new Order(
                "#ORD12345",
                "Four Wheeler",
                "05 Feb, 4:46 PM",
                "741, Gumanwara",
                "00, Main Rd, Shivaji Nagar, Jhansi, Uttar Pradesh 284001, India",
                229.0,
                "cancelled"
        ));

        allOrdersList.add(new Order(
                "#ORD12346",
                "Four Wheeler",
                "05 Feb, 4:46 PM",
                "741, Gumanwara",
                "00, Main Rd, Shivaji Nagar, Jhansi, Uttar Pradesh 284001, India",
                229.0,
                "cancelled"
        ));

        allOrdersList.add(new Order(
                "#ORD12347",
                "Four Wheeler",
                "05 Feb, 4:46 PM",
                "332, Gumanwara",
                "GC72+GGV, Kamrari, Madhya Pradesh 475661, India",
                1515.0,
                "cancelled"
        ));

        allOrdersList.add(new Order(
                "#ORD12348",
                "Four Wheeler",
                "05 Feb, 4:46 PM",
                "332, Gumanwara",
                "GC72+GGV, Kamrari, Madhya Pradesh 475661, India",
                1634.0,
                "completed"
        ));

        allOrdersList.add(new Order(
                "#ORD12349",
                "Three Wheeler",
                "10 Feb, 1:15 PM",
                "Railway Station, Jhansi",
                "Elite Crossing, Jhansi, Uttar Pradesh 284001, India",
                120.0,
                "completed"
        ));

        allOrdersList.add(new Order(
                "#ORD12350",
                "Four Wheeler",
                "12 Feb, 9:30 AM",
                "Civil Lines, Jhansi",
                "Sadar Bazar, Jhansi, Uttar Pradesh 284001, India",
                350.0,
                "booked_again"
        ));
    }

    private void setupTabListeners() {
        tabAll.setOnClickListener(v -> selectTab("all"));
        tabCompleted.setOnClickListener(v -> selectTab("completed"));
        tabCancelled.setOnClickListener(v -> selectTab("cancelled"));
        tabBookedAgain.setOnClickListener(v -> selectTab("booked_again"));
    }

    private void selectTab(String tab) {
        currentSelectedTab = tab;

        // Reset backgrounds & colors
        resetTabStyles();

        // Apply new style to selected
        switch (tab) {
            case "all":
                tabAll.setBackgroundResource(R.drawable.bg_tab_selected);
                tabAll.setTextColor(getResources().getColor(R.color.black));
                tabAll.setTypeface(null, android.graphics.Typeface.BOLD);
                break;
            case "completed":
                tabCompleted.setBackgroundResource(R.drawable.bg_tab_selected);
                tabCompleted.setTextColor(getResources().getColor(R.color.black));
                tabCompleted.setTypeface(null, android.graphics.Typeface.BOLD);
                break;
            case "cancelled":
                tabCancelled.setBackgroundResource(R.drawable.bg_tab_selected);
                tabCancelled.setTextColor(getResources().getColor(R.color.black));
                tabCancelled.setTypeface(null, android.graphics.Typeface.BOLD);
                break;
            case "booked_again":
                tabBookedAgain.setBackgroundResource(R.drawable.bg_tab_selected);
                tabBookedAgain.setTextColor(getResources().getColor(R.color.black));
                tabBookedAgain.setTypeface(null, android.graphics.Typeface.BOLD);
                break;
        }

        // Apply filtering
        applyFilter();
    }

    private void resetTabStyles() {
        TextView[] tabs = {tabAll, tabCompleted, tabCancelled, tabBookedAgain};
        for (TextView tab : tabs) {
            tab.setBackgroundResource(R.drawable.bg_tab_unselected);
            tab.setTextColor(getResources().getColor(R.color.grey_text));
            tab.setTypeface(null, android.graphics.Typeface.NORMAL);
        }
    }

    private void setupBannerListener() {
        btnCloseBanner.setOnClickListener(v -> {
            bannerInfo.setVisibility(View.GONE);
            Toast.makeText(this, "Banner closed", Toast.LENGTH_SHORT).show();
        });
    }

    private void setupSearchListener() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentSearchQuery = s.toString().trim().toLowerCase();
                applyFilter();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupHelpButton() {
        btnHelp.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Support Helpline & FAQs");
            String[] options = {
                    "📞 Call Customer Helpline",
                    "💬 Chat with Support Assistant",
                    "❓ View Frequently Asked Questions",
                    "⚠️ Raise a Dispute for Recent Order"
            };
            builder.setItems(options, (dialog, which) -> {
                switch (which) {
                    case 0:
                        Toast.makeText(this, "Calling 1800-SHIP-HELP...", Toast.LENGTH_SHORT).show();
                        break;
                    case 1:
                        showChatAssistantDialog();
                        break;
                    case 2:
                        Toast.makeText(this, "Opening FAQ Center...", Toast.LENGTH_SHORT).show();
                        break;
                    case 3:
                        Toast.makeText(this, "Navigating to dispute forms...", Toast.LENGTH_SHORT).show();
                        break;
                }
            });
            builder.setNegativeButton("Close", null);
            builder.show();
        });
    }

    private void showChatAssistantDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Support Chat");
        builder.setMessage("Assistant: Hi there! How can I assist you with your orders today?");
        final EditText input = new EditText(this);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT);
        input.setLayoutParams(lp);
        input.setHint("Type your issue here...");
        builder.setView(input);
        builder.setPositiveButton("Send", (dialog, which) -> {
            String msg = input.getText().toString();
            if(!msg.isEmpty()) {
                Toast.makeText(MainActivity.this, "Ticket submitted for: \"" + msg + "\". We'll resolve it shortly.", Toast.LENGTH_LONG).show();
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void setupFilterSortButtons() {
        btnFilter.setOnClickListener(v -> showFilterDialog());
        btnSort.setOnClickListener(this::showSortPopupMenu);
    }

    private void showFilterDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Filter Orders");

        View view = LayoutInflater.from(this).inflate(android.R.layout.select_dialog_item, null);
        String[] criteria = {
                "All Vehicle Types",
                "Three Wheeler Only",
                "Four Wheeler Only",
                "Price: Under ₹500",
                "Price: Over ₹500"
        };

        builder.setItems(criteria, (dialog, which) -> {
            switch (which) {
                case 0:
                    selectedFilterVehicle = "All";
                    selectedFilterPrice = "All";
                    break;
                case 1:
                    selectedFilterVehicle = "Three Wheeler";
                    selectedFilterPrice = "All";
                    break;
                case 2:
                    selectedFilterVehicle = "Four Wheeler";
                    selectedFilterPrice = "All";
                    break;
                case 3:
                    selectedFilterVehicle = "All";
                    selectedFilterPrice = "Under ₹500";
                    break;
                case 4:
                    selectedFilterVehicle = "All";
                    selectedFilterPrice = "Over ₹500";
                    break;
            }
            applyFilter();
            Toast.makeText(this, "Filter Applied: " + criteria[which], Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Reset Filters", (dialog, which) -> {
            selectedFilterVehicle = "All";
            selectedFilterPrice = "All";
            applyFilter();
            Toast.makeText(this, "Filters Reset", Toast.LENGTH_SHORT).show();
        });

        builder.show();
    }

    private void showSortPopupMenu(View view) {
        PopupMenu popup = new PopupMenu(this, view);
        popup.getMenu().clear();
        popup.getMenu().add(0, 1, 0, "Price: Low to High");
        popup.getMenu().add(0, 2, 1, "Price: High to Low");
        popup.getMenu().add(0, 3, 2, "Order ID: Newest First");

        popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                switch (item.getItemId()) {
                    case 1:
                        Collections.sort(filteredList, (o1, o2) -> Double.compare(o1.getPrice(), o2.getPrice()));
                        adapter.notifyDataSetChanged();
                        Toast.makeText(MainActivity.this, "Sorted by Price: Low to High", Toast.LENGTH_SHORT).show();
                        return true;
                    case 2:
                        Collections.sort(filteredList, (o1, o2) -> Double.compare(o2.getPrice(), o1.getPrice()));
                        adapter.notifyDataSetChanged();
                        Toast.makeText(MainActivity.this, "Sorted by Price: High to Low", Toast.LENGTH_SHORT).show();
                        return true;
                    case 3:
                        Collections.sort(filteredList, (o1, o2) -> o2.getOrderId().compareTo(o1.getOrderId()));
                        adapter.notifyDataSetChanged();
                        Toast.makeText(MainActivity.this, "Sorted by Order ID", Toast.LENGTH_SHORT).show();
                        return true;
                }
                return false;
            }
        });
        popup.show();
    }

    public void applyFilter() {
        filteredList.clear();

        for (Order order : allOrdersList) {
            // Check status tab matching
            boolean matchesTab = false;
            if (currentSelectedTab.equals("all")) {
                matchesTab = true;
            } else if (currentSelectedTab.equals("completed") && order.getStatus().equalsIgnoreCase("completed")) {
                matchesTab = true;
            } else if (currentSelectedTab.equals("cancelled") && order.getStatus().equalsIgnoreCase("cancelled")) {
                matchesTab = true;
            } else if (currentSelectedTab.equals("booked_again") && order.getStatus().equalsIgnoreCase("booked_again")) {
                matchesTab = true;
            }

            // Check vehicle filter
            boolean matchesFilterVehicle = false;
            if (selectedFilterVehicle.equals("All")) {
                matchesFilterVehicle = true;
            } else if (selectedFilterVehicle.equalsIgnoreCase(order.getVehicleType())) {
                matchesFilterVehicle = true;
            }

            // Check price filter
            boolean matchesFilterPrice = false;
            double price = order.getPrice();
            if (selectedFilterPrice.equals("All")) {
                matchesFilterPrice = true;
            } else if (selectedFilterPrice.equals("Under ₹500") && price < 500) {
                matchesFilterPrice = true;
            } else if (selectedFilterPrice.equals("Over ₹500") && price >= 500) {
                matchesFilterPrice = true;
            }

            // Check search text matching
            boolean matchesSearch = false;
            if (currentSearchQuery.isEmpty()) {
                matchesSearch = true;
            } else {
                if (order.getOrderId().toLowerCase().contains(currentSearchQuery) ||
                        order.getPickupAddress().toLowerCase().contains(currentSearchQuery) ||
                        order.getDropoffAddress().toLowerCase().contains(currentSearchQuery) ||
                        order.getVehicleType().toLowerCase().contains(currentSearchQuery)) {
                    matchesSearch = true;
                }
            }

            if (matchesTab && matchesFilterVehicle && matchesFilterPrice && matchesSearch) {
                filteredList.add(order);
            }
        }

        if (adapter != null) {
            adapter.updateData(filteredList);
        }
    }

    // ==========================================
    // HOME SCREEN LISTENERS & ACTIONS
    // ==========================================
    private void setupHomeListeners() {
        btnTrackRide.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Track Order Details");
            builder.setMessage("Status: In Transit\nETA: 12 minutes away\nDriver Location: Shivaji Nagar Main Road");
            builder.setPositiveButton("OK", null);
            builder.show();
        });

        btnCallDriver.setOnClickListener(v -> {
            Toast.makeText(this, "Calling Driver Ramesh Kumar (+91 98765 43000)...", Toast.LENGTH_SHORT).show();
        });

        btnHomeHourlyRental.setOnClickListener(v -> showBookingDialog("Hourly Rental"));
        btnHomeLocalDelivery.setOnClickListener(v -> showBookingDialog("Local Delivery"));
        btnHomeOutstation.setOnClickListener(v -> showBookingDialog("Outstation"));
        btnHomePackersMovers.setOnClickListener(v -> showBookingDialog("Packers & Movers"));

        btnHomePromos.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Promo Code Details");
            builder.setMessage("Apply Code: SUPER20\nGet 20% discount on packers & movers or local delivery bookings.");
            builder.setPositiveButton("Copy Code", (dialog, which) -> {
                Toast.makeText(MainActivity.this, "Code 'SUPER20' copied to clipboard!", Toast.LENGTH_SHORT).show();
            });
            builder.setNegativeButton("Cancel", null);
            builder.show();
        });
    }

    private void showBookingDialog(String serviceName) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Book " + serviceName);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 16, 32, 16);

        final EditText etPickup = new EditText(this);
        etPickup.setHint("Pickup Address");
        etPickup.setText(homeAddress);
        layout.addView(etPickup);

        final EditText etDrop = new EditText(this);
        etDrop.setHint("Dropoff Address");
        etDrop.setText(workAddress);
        layout.addView(etDrop);

        builder.setView(layout);

        builder.setPositiveButton("Estimate Fare", (dialog, which) -> {
            String pickup = etPickup.getText().toString();
            String drop = etDrop.getText().toString();
            if (pickup.isEmpty() || drop.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter both addresses", Toast.LENGTH_SHORT).show();
                return;
            }
            showFareConfirmationDialog(serviceName, pickup, drop);
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showFareConfirmationDialog(String service, String pickup, String drop) {
        double estimatedFare = (service.equals("Packers & Movers") || service.equals("Outstation")) ? 1250.0 : 180.0;

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Confirm Booking");
        builder.setMessage("Service: " + service + "\nPickup: " + pickup + "\nDrop: " + drop + "\nEstimated Fare: ₹ " + estimatedFare);

        builder.setPositiveButton("Book Ride", (dialog, which) -> {
            // Deduct from wallet if payments mode
            if (walletBalance >= estimatedFare) {
                walletBalance -= estimatedFare;
                updatePaymentsUI();
                Toast.makeText(this, "Booking Successful! ₹ " + estimatedFare + " deducted from Wallet", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Booking Confirmed! Pay ₹ " + estimatedFare + " on Delivery", Toast.LENGTH_LONG).show();
            }

            // Create new Order
            String newId = "#ORD" + (12350 + allOrdersList.size());
            Order newOrder = new Order(
                    newId,
                    service.contains("Rental") ? "Three Wheeler" : "Four Wheeler",
                    "Just Now",
                    pickup,
                    drop,
                    estimatedFare,
                    "booked_again"
            );

            allOrdersList.add(0, newOrder);
            applyFilter();

            // Set active trip details
            hasActiveBooking = true;
            tvActiveDriverOtp.setText("Driver: Vinay Pathak | OTP: 7721");
            tvActiveVehicle.setText("Vehicle: " + (service.contains("Rental") ? "Auto Rickshaw" : "Mini Truck") + " (UP-93-AL-9876)");
            cardActiveTrip.setVisibility(View.VISIBLE);

            updateHomeUI();

            // Navigate to orders page
            bottomNav.setSelectedItemId(R.id.navigation_orders);
            showPage("orders");
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    public void updateHomeUI() {
        tvHomeWelcome.setText("Welcome, " + userName + "!");
        if (hasActiveBooking) {
            cardActiveTrip.setVisibility(View.VISIBLE);
        } else {
            cardActiveTrip.setVisibility(View.GONE);
        }
    }

    // ==========================================
    // PAYMENTS SCREEN LISTENERS & ACTIONS
    // ==========================================
    private void setupPaymentsListeners() {
        btnWalletTopUp.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Top Up Wallet Balance");
            String[] amounts = {"₹ 100", "₹ 500", "₹ 1000", "Custom Amount"};
            builder.setItems(amounts, (dialog, which) -> {
                if (which == 3) {
                    showCustomTopupDialog();
                } else {
                    double amt = (which == 0) ? 100.0 : (which == 1) ? 500.0 : 1000.0;
                    walletBalance += amt;
                    updatePaymentsUI();
                    Toast.makeText(this, "Added ₹ " + amt + " to wallet!", Toast.LENGTH_SHORT).show();
                }
            });
            builder.show();
        });

        btnPayUpi.setOnClickListener(v -> {
            tvPayUpiStatus.setText("Selected");
            tvPayUpiStatus.setTextColor(getResources().getColor(R.color.green_pin));
            tvPayCardStatus.setText("Add");
            tvPayCardStatus.setTextColor(getResources().getColor(R.color.primary_yellow_dark));
            tvPayCashStatus.setText("");
            Toast.makeText(this, "UPI selected as default payment method", Toast.LENGTH_SHORT).show();
        });

        btnPayCard.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Add Debit/Credit Card");
            final EditText inputCard = new EditText(this);
            inputCard.setHint("Enter 16 Digit Card Number");
            builder.setView(inputCard);
            builder.setPositiveButton("Save Card", (dialog, which) -> {
                String cardNum = inputCard.getText().toString();
                if (cardNum.length() == 16) {
                    tvPayCardStatus.setText("Selected");
                    tvPayCardStatus.setTextColor(getResources().getColor(R.color.green_pin));
                    tvPayUpiStatus.setText("");
                    tvPayCashStatus.setText("");
                    Toast.makeText(MainActivity.this, "Card ending in " + cardNum.substring(12) + " selected", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Invalid Card Number", Toast.LENGTH_SHORT).show();
                }
            });
            builder.setNegativeButton("Cancel", null);
            builder.show();
        });

        btnPayCash.setOnClickListener(v -> {
            tvPayCashStatus.setText("Selected");
            tvPayCashStatus.setTextColor(getResources().getColor(R.color.green_pin));
            tvPayUpiStatus.setText("");
            tvPayCardStatus.setText("Add");
            tvPayCardStatus.setTextColor(getResources().getColor(R.color.primary_yellow_dark));
            Toast.makeText(this, "Cash payment selected", Toast.LENGTH_SHORT).show();
        });

        btnTxn1.setOnClickListener(v -> showReceiptDialog("Order #ORD12348", "₹ 1634.00", "05 Feb, 4:50 PM", "Paid via UPI"));
        btnTxn2.setOnClickListener(v -> showReceiptDialog("Order #ORD12349", "₹ 120.00", "10 Feb, 1:20 PM", "Paid via Wallet"));
    }

    private void showCustomTopupDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter Topup Amount");
        final EditText input = new EditText(this);
        input.setHint("Amount in ₹");
        builder.setView(input);
        builder.setPositiveButton("Top Up", (dialog, which) -> {
            try {
                double amt = Double.parseDouble(input.getText().toString());
                walletBalance += amt;
                updatePaymentsUI();
                Toast.makeText(MainActivity.this, "Added ₹ " + amt + " to wallet!", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(MainActivity.this, "Invalid Amount", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showReceiptDialog(String orderId, String amount, String dateTime, String method) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Transaction Receipt");
        builder.setMessage("Transaction Reference: TXN" + System.currentTimeMillis() / 100000 + "\n" +
                orderId + "\nAmount: " + amount + "\nDate: " + dateTime + "\nPayment Status: SUCCESS\nMethod: " + method);
        builder.setPositiveButton("Close", null);
        builder.show();
    }

    public void updatePaymentsUI() {
        tvWalletBalance.setText("₹ " + String.format("%.2f", walletBalance));
    }

    // ==========================================
    // ACCOUNT SCREEN LISTENERS & ACTIONS
    // ==========================================
    private void setupAccountListeners() {
        btnEditProfile.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Edit Profile Settings");

            LinearLayout layout = new LinearLayout(this);
            layout.setOrientation(LinearLayout.VERTICAL);
            layout.setPadding(32, 16, 32, 16);

            final EditText etName = new EditText(this);
            etName.setHint("Name");
            etName.setText(userName);
            layout.addView(etName);

            final EditText etPhone = new EditText(this);
            etPhone.setHint("Phone");
            etPhone.setText(userPhone);
            layout.addView(etPhone);

            final EditText etEmail = new EditText(this);
            etEmail.setHint("Email");
            etEmail.setText(userEmail);
            layout.addView(etEmail);

            builder.setView(layout);

            builder.setPositiveButton("Save Profile", (dialog, which) -> {
                String n = etName.getText().toString();
                String p = etPhone.getText().toString();
                String e = etEmail.getText().toString();
                if (!n.isEmpty() && !p.isEmpty() && !e.isEmpty()) {
                    userName = n;
                    userPhone = p;
                    userEmail = e;
                    updateAccountUI();
                    updateHomeUI();
                    Toast.makeText(MainActivity.this, "Profile Saved", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Fields cannot be empty", Toast.LENGTH_SHORT).show();
                }
            });

            builder.setNegativeButton("Cancel", null);
            builder.show();
        });

        btnEditHome.setOnClickListener(v -> showAddressDialog("Home"));
        btnEditWork.setOnClickListener(v -> showAddressDialog("Work"));

        btnSettingLanguage.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Select App Language");
            String[] langs = {"English", "Hindi (हिंदी)", "Marathi (मराठी)"};
            builder.setItems(langs, (dialog, which) -> {
                appLanguage = langs[which];
                updateAccountUI();
                Toast.makeText(this, "Language set to " + appLanguage, Toast.LENGTH_SHORT).show();
            });
            builder.show();
        });

        btnSettingNotifications.setOnClickListener(v -> {
            notificationsEnabled = !notificationsEnabled;
            updateAccountUI();
            String status = notificationsEnabled ? "Notifications Activated" : "Notifications Silenced";
            Toast.makeText(this, status, Toast.LENGTH_SHORT).show();
        });

        btnSettingSupport.setOnClickListener(v -> btnHelp.performClick());

        btnCancelActiveBooking();

        btnLogout.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Log Out");
            builder.setMessage("Are you sure you want to sign out?");
            builder.setPositiveButton("Log Out", (dialog, which) -> {
                Toast.makeText(MainActivity.this, "Logged out successfully!", Toast.LENGTH_SHORT).show();
                finish();
            });
            builder.setNegativeButton("Cancel", null);
            builder.show();
        });
    }

    private void btnCancelActiveBooking() {
        // Double clicks on active banner card could cancel booking
        cardActiveTrip.setOnLongClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Cancel Active Trip");
            builder.setMessage("Do you want to cancel the current in-transit booking?");
            builder.setPositiveButton("Yes, Cancel", (dialog, which) -> {
                hasActiveBooking = false;
                updateHomeUI();
                Toast.makeText(MainActivity.this, "Active trip cancelled successfully", Toast.LENGTH_SHORT).show();
            });
            builder.setNegativeButton("Keep Trip", null);
            builder.show();
            return true;
        });
    }

    private void showAddressDialog(String type) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit " + type + " Address");
        final EditText input = new EditText(this);
        input.setText(type.equals("Home") ? homeAddress : workAddress);
        builder.setView(input);
        builder.setPositiveButton("Save Address", (dialog, which) -> {
            String addr = input.getText().toString();
            if (!addr.isEmpty()) {
                if (type.equals("Home")) {
                    homeAddress = addr;
                } else {
                    workAddress = addr;
                }
                updateAccountUI();
                Toast.makeText(MainActivity.this, type + " Address Updated", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    public void updateAccountUI() {
        tvProfileName.setText(userName);
        tvProfilePhone.setText(userPhone);
        tvProfileEmail.setText(userEmail);
        if (!userName.isEmpty()) {
            tvProfileInitial.setText(String.valueOf(userName.charAt(0)).toUpperCase());
        }
        tvAddressHome.setText(homeAddress);
        tvAddressWork.setText(workAddress);
        tvCurrentLanguage.setText(appLanguage);
        if (notificationsEnabled) {
            tvNotificationStatus.setText("Enabled");
            tvNotificationStatus.setTextColor(getResources().getColor(R.color.green_pin));
        } else {
            tvNotificationStatus.setText("Disabled");
            tvNotificationStatus.setTextColor(getResources().getColor(R.color.grey_text));
        }
    }
}

