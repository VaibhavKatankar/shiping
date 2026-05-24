package com.example.myorders.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myorders.MainActivity;
import com.example.myorders.R;
import com.example.myorders.models.Order;
import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private final Context context;
    private List<Order> orderList;

    public OrderAdapter(Context context, List<Order> orderList) {
        this.context = context;
        this.orderList = orderList;
    }

    public void updateData(List<Order> newOrderList) {
        this.orderList = newOrderList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orderList.get(position);

        holder.tvTitle.setText(order.getVehicleType());
        holder.tvSubtitle.setText(order.getDateTime() + "  |  Order ID: " + order.getOrderId());
        holder.tvPrice.setText("₹ " + order.getPrice());
        holder.tvPickup.setText(order.getPickupAddress());
        holder.tvDropoff.setText(order.getDropoffAddress());

        // Status styling
        String status = order.getStatus();
        holder.tvStatus.setText(status.toUpperCase());
        if (status.equalsIgnoreCase("cancelled")) {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_cancelled);
            holder.tvStatus.setTextColor(context.getResources().getColor(R.color.cancelled_text));
        } else if (status.equalsIgnoreCase("completed")) {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_tab_selected); // yellow background as general capsule
            holder.tvStatus.setTextColor(context.getResources().getColor(R.color.black));
        } else {
            // Booked Again
            holder.tvStatus.setBackgroundResource(R.drawable.bg_info_banner); // light purple
            holder.tvStatus.setTextColor(context.getResources().getColor(R.color.banner_text));
        }

        // Action click effects
        holder.btnInvoice.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Invoice Summary - " + order.getOrderId());
            
            double baseFare = 80.0;
            double distanceFare = order.getPrice() - baseFare - 30.0;
            if(distanceFare < 0) distanceFare = 0;
            double taxes = 20.0;
            double convenience = 10.0;
            
            String msg = "Fare Details:\n" +
                    "----------------------------------\n" +
                    "Base Fare:  ₹ " + baseFare + "\n" +
                    "Distance Charge:  ₹ " + String.format("%.2f", distanceFare) + "\n" +
                    "Tolls & Taxes:  ₹ " + taxes + "\n" +
                    "Convenience Fee:  ₹ " + convenience + "\n" +
                    "----------------------------------\n" +
                    "Total Paid Amount:  ₹ " + order.getPrice() + "\n\n" +
                    "Payment Mode: Online (UPI / Wallet)";
            
            builder.setMessage(msg);
            builder.setPositiveButton("Download PDF", (dialog, which) -> {
                Toast.makeText(context, "Downloading invoice PDF...", Toast.LENGTH_SHORT).show();
                v.postDelayed(() -> 
                    Toast.makeText(context, "Invoice_" + order.getOrderId() + ".pdf downloaded successfully!", Toast.LENGTH_LONG).show(),
                    1500
                );
            });
            builder.setNegativeButton("Close", null);
            builder.show();
        });

        holder.btnBookAgain.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Book Trip Again?");
            builder.setMessage("Do you want to re-book this order?\n\n" +
                    "Vehicle: " + order.getVehicleType() + "\n" +
                    "From: " + order.getPickupAddress() + "\n" +
                    "To: " + order.getDropoffAddress() + "\n" +
                    "Fare: ₹ " + order.getPrice());
            
            builder.setPositiveButton("Confirm Booking", (dialog, which) -> {
                if (context instanceof MainActivity) {
                    MainActivity act = (MainActivity) context;
                    
                    // Create new Order
                    String newId = "#ORD" + (12350 + act.allOrdersList.size());
                    Order newOrder = new Order(
                            newId,
                            order.getVehicleType(),
                            "Just Now",
                            order.getPickupAddress(),
                            order.getDropoffAddress(),
                            order.getPrice(),
                            "booked_again"
                    );
                    
                    act.allOrdersList.add(0, newOrder);
                    act.applyFilter();
                    act.updateHomeUI();
                    
                    Toast.makeText(context, "Order placed successfully! ID: " + newId, Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(context, "Booking re-initiated!", Toast.LENGTH_SHORT).show();
                }
            });
            builder.setNegativeButton("Cancel", null);
            builder.show();
        });

        holder.btnMenu.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(context, v);
            popup.getMenu().add(0, 1, 0, "Detailed Invoice");
            popup.getMenu().add(0, 2, 1, "Rate Driver");
            popup.getMenu().add(0, 3, 2, "Report Issue");
            popup.getMenu().add(0, 4, 3, "Share Status");
            
            popup.setOnMenuItemClickListener(item -> {
                switch (item.getItemId()) {
                    case 1:
                        holder.btnInvoice.performClick();
                        return true;
                    case 2:
                        showRatingDialog(order);
                        return true;
                    case 3:
                        showDisputeDialog(order);
                        return true;
                    case 4:
                        Toast.makeText(context, "Sharing status link for order " + order.getOrderId(), Toast.LENGTH_SHORT).show();
                        return true;
                }
                return false;
            });
            popup.show();
        });
        
        holder.itemView.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Order Details - " + order.getOrderId());
            
            String msg = "Order ID: " + order.getOrderId() + "\n" +
                    "Status: " + order.getStatus().toUpperCase() + "\n" +
                    "Date & Time: " + order.getDateTime() + "\n" +
                    "Vehicle Class: " + order.getVehicleType() + "\n" +
                    "----------------------------------\n" +
                    "Pickup: " + order.getPickupAddress() + "\n" +
                    "Dropoff: " + order.getDropoffAddress() + "\n" +
                    "----------------------------------\n" +
                    "Driver: Ramesh Kumar (4.8 ★)\n" +
                    "Vehicle No: UP-93-AL-9876\n" +
                    "OTP: 5839\n" +
                    "Total Fare: ₹ " + order.getPrice();
            
            builder.setMessage(msg);
            builder.setPositiveButton("Close", null);
            builder.setNeutralButton("Book Again", (dialog, which) -> holder.btnBookAgain.performClick());
            builder.show();
        });
    }

    private void showRatingDialog(Order order) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Rate Driver - " + order.getOrderId());
        builder.setMessage("How was your experience with driver Ramesh Kumar?");
        
        String[] ratings = {"⭐ (Very Poor)", "⭐⭐ (Poor)", "⭐⭐⭐ (Average)", "⭐⭐⭐⭐ (Good)", "⭐⭐⭐⭐⭐ (Excellent)"};
        builder.setItems(ratings, (dialog, which) -> {
            Toast.makeText(context, "Thank you for rating: " + ratings[which], Toast.LENGTH_SHORT).show();
        });
        builder.show();
    }

    private void showDisputeDialog(Order order) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Report Issue - " + order.getOrderId());
        
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 16, 32, 16);
        
        final EditText input = new EditText(context);
        input.setHint("Describe your issue...");
        layout.addView(input);
        
        builder.setView(layout);
        builder.setPositiveButton("Submit Issue", (dialog, which) -> {
            String issueText = input.getText().toString();
            if (!issueText.isEmpty()) {
                Toast.makeText(context, "Support ticket created. We will get back to you.", Toast.LENGTH_LONG).show();
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvSubtitle, tvPrice, tvPickup, tvDropoff, tvStatus;
        View btnInvoice, btnBookAgain;
        ImageView btnMenu;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_order_title);
            tvSubtitle = itemView.findViewById(R.id.tv_order_subtitle);
            tvPrice = itemView.findViewById(R.id.tv_order_price);
            tvPickup = itemView.findViewById(R.id.tv_pickup_address);
            tvDropoff = itemView.findViewById(R.id.tv_dropoff_address);
            tvStatus = itemView.findViewById(R.id.tv_status);
            btnInvoice = itemView.findViewById(R.id.btn_invoice);
            btnBookAgain = itemView.findViewById(R.id.btn_book_again);
            btnMenu = itemView.findViewById(R.id.btn_menu);
        }
    }
}
