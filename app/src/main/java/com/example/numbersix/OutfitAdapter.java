package com.example.numbersix;



import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

    public class OutfitAdapter extends RecyclerView.Adapter<OutfitAdapter.OutfitViewHolder> {

        private Context context;
        private ArrayList<Outfit> outfitList;

        public OutfitAdapter(Context context, ArrayList<Outfit> outfitList) {
            this.context = context;
            this.outfitList = outfitList;
        }

        @NonNull
        @Override
        public OutfitViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(context).inflate(R.layout.item_outfit, parent, false);
            return new OutfitViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull OutfitViewHolder holder, int position) {
            Outfit outfit = outfitList.get(position);

            holder.tvItemName.setText(outfit.getName());
            holder.tvItemDetails.setText(outfit.getCategory() + " • " + outfit.getColor() + " • " + outfit.getStoreBrand());

            // تحميل وعرض صورة قطعة الملابس باستخدام Glide
            Glide.with(context)
                    .load(outfit.getImageUrl())
                    .into(holder.ivItemImage);

            // تفعيل زر الحذف مع رسالة تأكيد
            holder.btnDelete.setOnClickListener(v -> {
                new AlertDialog.Builder(context)
                        .setTitle("Delete Item")
                        .setMessage("Are you sure you want to delete this item?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            Firebase.getInstance().getDb()
                                    .collection("wardrobe")
                                    .document(outfit.getId())
                                    .delete()
                                    .addOnSuccessListener(aVoid -> {
                                        outfitList.remove(position);
                                        notifyItemRemoved(position);
                                        notifyItemRangeChanged(position, outfitList.size());
                                        Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show();
                                    });
                        })
                        .setNegativeButton("No", null)
                        .show();
            });
        }

        @Override
        public int getItemCount() {
            return outfitList.size();
        }

        public static class OutfitViewHolder extends RecyclerView.ViewHolder {
            ImageView ivItemImage;
            TextView tvItemName, tvItemDetails;
            ImageButton btnDelete;

            public OutfitViewHolder(@NonNull View itemView) {
                super(itemView);
                ivItemImage = itemView.findViewById(R.id.ivItemImage);
                tvItemName = itemView.findViewById(R.id.tvItemName);
                tvItemDetails = itemView.findViewById(R.id.tvItemDetails);
                btnDelete = itemView.findViewById(R.id.btnDelete);
            }
        }
    }


