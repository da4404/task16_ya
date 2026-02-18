package com.example.task16_ya;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

/**
 * An adapter for displaying a list of Costume objects.
 * @author darya_ofek
 * @version 1.0
 * @since 18.2.2026
 */
public class CostumeAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Costume> costumeList;

    /**
     * Constructor for the CostumeAdapter.
     * @param context The context of the application.
     * @param list An ArrayList of Costume objects to be displayed.
     */
    public CostumeAdapter(Context context, ArrayList<Costume> list)
    {
        this.context = context;
        this.costumeList = list;
    }

    /**
     * Gets the number of items in the data set represented by this Adapter.
     * @return The number of items in the list.
     */
    @Override
    public int getCount()
    {
        return costumeList.size();
    }

    /**
     * Get the data item associated with the specified position in the data set.
     * @param position The position of the item within the adapter's data set.
     * @return The Costume object at the specified position.
     */
    @Override
    public Object getItem(int position)
    {
        return costumeList.get(position);
    }

    /**
     * Get the row id associated with the specified position in the list.
     * @param position The position of the item within the adapter's data set.
     * @return The id of the item at the specified position.
     */
    @Override
    public long getItemId(int position)
    {
        return position;
    }

    /**
     * Get a View that displays the data at the specified position in the data set.
     * @param position The position of the item within the adapter's data set.
     * @param convertView The old view to reuse, if possible.
     * @param parent The parent that this view will eventually be attached to.
     * @return A View corresponding to the data at the specified position.
     */
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        convertView = LayoutInflater.from(context).inflate(R.layout.costume_item, parent, false);
        Costume currentCostume = costumeList.get(position);
        ImageView ivIcon = convertView.findViewById(R.id.ivCostumeIcon);
        TextView tvName = convertView.findViewById(R.id.tvCostumeName);
        TextView tvCategory = convertView.findViewById(R.id.tvCostumeCategory);
        TextView tvLevel = convertView.findViewById(R.id.tvCostumeLevel);
        if (position == 0) {
            ivIcon.setVisibility(View.GONE);
            tvCategory.setVisibility(View.GONE);
            tvLevel.setVisibility(View.GONE);
            tvName.setText(currentCostume.getName());
            tvName.setGravity(android.view.Gravity.CENTER);
        }
        else
        {
            ivIcon.setVisibility(View.VISIBLE);
            tvCategory.setVisibility(View.VISIBLE);
            tvLevel.setVisibility(View.VISIBLE);
            tvName.setGravity(android.view.Gravity.START);
            ivIcon.setImageResource(currentCostume.getImage());
            tvName.setText(currentCostume.getName());
            tvCategory.setText("קטגוריה: " + currentCostume.getCategory());
            tvLevel.setText("רמה: " + currentCostume.getLevel());
        }

        return convertView;
    }
}
