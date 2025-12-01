package org.boerg.spinmyheadrightroundrightround;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;

import org.boerg.spinmyheadrightroundrightround.lib.trees.Fichte;
import org.boerg.spinmyheadrightroundrightround.lib.trees.Tree;
import org.boerg.spinmyheadrightroundrightround.lib.trees.TreeSpinnerEventHandler;

public class MainActivity extends AppCompatActivity{
    Resources res;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.res = getResources();
        Tree.res = this.res;
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Spinner tree_spinner = findViewById(R.id.sp_Tree);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.treeNames, android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        CoordinatorLayout cl = findViewById(R.id.theRootOfAllEvil);
        int stringId = R.string.info_message;
        int duration = Snackbar.LENGTH_SHORT;
        Snackbar mySnackbar = Snackbar.make(cl, stringId, duration);


        /*
            Callbacks
         */
        mySnackbar.addCallback(new Snackbar.Callback(){
            @Override
            public void onShown(Snackbar sb){
                // Called on Shown
            }

            @Override
            public void onDismissed(Snackbar transientBottomBar, int event){
                // Called when Snacbkar is GONE
            }
        });
        /*
        * Actions
        * */
        mySnackbar.setAction("Rückgängig", new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // Code that is run on click
            }
        });
        mySnackbar.show();

        EditText diameterInput = findViewById(R.id.te_diameterInput);
        TextView outputField = findViewById(R.id.tv_ResDisplay);
        ImageView imageViewOutputField = findViewById(R.id.iv_ResImg);

        tree_spinner.setAdapter(adapter);
        tree_spinner.setOnItemSelectedListener(new TreeSpinnerEventHandler(this.res, diameterInput, outputField, getApplicationContext(),imageViewOutputField));
        //Toast.makeText(getApplicationContext(), "Trees imported", Toast.LENGTH_SHORT).show();
    }
}