package com.top.fastcourier;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {
    private  List<Order> orderList;

    public OrderAdapter(List<Order>orderList){
        this.orderList = orderList;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orderList.get(position);

        holder.tvNumber.setText("Заказ #" + order.getNumber());
        holder.tvPrice.setText(order.getPrice() + " руб. (" + order.getPaymentType() + ")");
        holder.tvClient.setText("Клиент: " + order.getClientName() + " (" + order.getPhone() + ")");
        holder.tvAddress.setText("Куда: " + order.getAddress());
        holder.tvStatus.setText(order.isCompleted() ? "ДОСТАВЛЕН" : "В ПУТИ");
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }
    //Вспомогательный класс для удаления элементов одной карточки
    public static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tvNumber, tvPrice, tvClient, tvAddress, tvStatus;
        public OrderViewHolder(@NonNull View itemView){
            super(itemView);
            tvNumber = itemView.findViewById(R.id.tvOrderNumber);
            tvPrice = itemView.findViewById(R.id.tvOrderPrice);
            tvClient = itemView.findViewById(R.id.tvOrderClient);
            tvAddress = itemView.findViewById(R.id.tvOrderAddress);
            tvStatus = itemView.findViewById(R.id.tvOrderStatus);
        }
    }
}
