package com.example.task16_ya;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/**
 * Main activity of the application that displays a list of costumes in a spinner.
 * @author dary_ofek
 * @version 1.0
 * @since 18.2.2026
 */
public class MainActivity extends AppCompatActivity {

    private Spinner spinnerCostumes;
    private TextView tvAccessoriesResult;
    private ArrayList<Costume> costumeList;
    private CostumeAdapter adapter;

    /**
     * Called when the activity is starting.
     * @param savedInstanceState If the activity is being re-initialized after previously being shut down then this Bundle contains the data it most recently supplied in onSaveInstanceState(Bundle).
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerCostumes = findViewById(R.id.spinnerCostumes);
        tvAccessoriesResult = findViewById(R.id.tvAccessoriesResult);

        createCostumeList();

        adapter = new CostumeAdapter(this, costumeList);
        spinnerCostumes.setAdapter(adapter);

        spinnerCostumes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            /**
             * Callback method to be invoked when an item in this view has been selected.
             * @param parent The AdapterView where the selection happened.
             * @param view The view within the AdapterView that was clicked.
             * @param position The position of the view in the adapter.
             * @param id The row id of the item that is selected.
             */
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    tvAccessoriesResult.setText("");
                } else {
                    Costume selectedCostume = costumeList.get(position);
                    tvAccessoriesResult.setText(selectedCostume.getAccessoriesString());
                }
            }

            /**
             * Callback method to be invoked when the selection disappears from this view.
             * @param parent The AdapterView that now contains no selected item.
             */
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    /**
     * Initializes the list of costumes with predefined data.
     */
    private void createCostumeList() {
        costumeList = new ArrayList<>();
        costumeList.add(new Costume("בחר תחפושת מהרשימה...", "", 0, R.drawable.lion, new ArrayList<>()));
        ArrayList<String> acc1 = new ArrayList<>();
        acc1.add("גלימה אדומה");
        acc1.add("חליפה כחולה");
        costumeList.add(new Costume("סופרמן", "גיבורי על", 3, R.drawable.superman, acc1));
        ArrayList<String> acc2 = new ArrayList<>();
        acc2.add("שמלה מפוארת");
        acc2.add("כתר יהלומים");
        acc2.add("נעלי זכוכית");
        costumeList.add(new Costume("סינדרלה", "אגדות", 4, R.drawable.cinderella, acc2));
        ArrayList<String> acc3 = new ArrayList<>();
        acc3.add("כובע משטרה");
        acc3.add("אזיקים");
        acc3.add("משרוקית");
        costumeList.add(new Costume("שוטר", "מקצועות", 2, R.drawable.cap, acc3));
        ArrayList<String> acc4 = new ArrayList<>();
        acc4.add("אף אדום");
        acc4.add("פאה צבעונית");
        acc4.add("בלונים");
        costumeList.add(new Costume("ליצן", "כללי", 2, R.drawable.clone, acc4));
        ArrayList<String> acc5 = new ArrayList<>();
        acc5.add("רעמה");
        acc5.add("זנב");
        acc5.add("איפור שפם");
        costumeList.add(new Costume("אריה", "חיות", 5, R.drawable.lion, acc5));
        ArrayList<String> acc6 = new ArrayList<>();
        acc6.add("רטייה לעין");
        acc6.add("חרב");
        acc6.add("בנדנה");
        costumeList.add(new Costume("פיראט", "היסטורי", 3, R.drawable.pirat, acc6));
        ArrayList<String> acc7 = new ArrayList<>();
        acc7.add("מטאטא");
        acc7.add("כובע מחודד");
        acc7.add("שיקוי קסמים");
        costumeList.add(new Costume("מכשפה", "מפחיד", 4, R.drawable.which, acc7));
    }
}
