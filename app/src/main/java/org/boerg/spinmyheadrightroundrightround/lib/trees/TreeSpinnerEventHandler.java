package org.boerg.spinmyheadrightroundrightround.lib.trees;


import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.res.ResourcesCompat;

import com.google.android.material.textfield.TextInputEditText;

import org.boerg.spinmyheadrightroundrightround.R;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class TreeSpinnerEventHandler implements AdapterView.OnItemSelectedListener {
    Resources res;
    List<String> availTrees;
    private HashMap<String, Tree> inputToTree = new HashMap<String, Tree>();
    private EditText inputField;
    private TextView outputField;
    private Context ctx;

    private ImageView outputImageView;
    private int currentID = 0;
    public TreeSpinnerEventHandler(Resources res, EditText inputField, TextView outputField, Context ctx, ImageView outputImageView){
        this.res = res;
        this.availTrees = Arrays.asList(res.getStringArray(R.array.treeNames));
        this.ctx = ctx;
        this.inputField = inputField;
        this.outputField = outputField;
        this.outputImageView = outputImageView;
        this.inputToTree.put("Bergahorn", new Bergahorn(0.0));
        this.inputToTree.put("Douglasie", new Douglasie(0.0));
        this.inputToTree.put("Esche", new Esche(0.0));
        this.inputToTree.put("Fichte", new Fichte(0.0));
        this.inputToTree.put("Lärche", new Lärche(0.0));
        this.inputToTree.put("Rotbuche", new Rotbuche(0.0));
        this.inputToTree.put("Schwarzkiefer", new Schwarzkiefer(0.0));
        this.inputToTree.put("Tanne", new Tanne(0.0));
        this.inputToTree.put("Traubeneiche (Lehm)", new Traubeneiche_Lehm(0.0));
        this.inputToTree.put("Traubeneiche (Muschelkalk)", new Traubeneiche_Muschelkalk(0.0));
        this.inputToTree.put("Weißkiefer", new Weißkiefer(0.0));
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        try{
            // Get tree classes (old one and the currently selected one)
            Double diameter = Double.valueOf(this.inputField.getText().toString());
            String currentlySelectedTree = this.availTrees.get((int) id);
            Tree currentlySelectedClass = this.inputToTree.get(currentlySelectedTree);
            Tree oldSelected = this.inputToTree.get(this.availTrees.get(this.currentID));
            assert currentlySelectedClass != null;
            currentlySelectedClass.setDiameter(diameter);

            // Calculate bark percentage and strength
            Double percentage = currentlySelectedClass.getBarkPercentage();
            Double strength = currentlySelectedClass.getBarkStrength();

            // Get the drawables:
            Drawable oldImg = oldSelected.getImg();
            Drawable newImg = currentlySelectedClass.getImg();
            TransitionDrawable transition = new TransitionDrawable(new Drawable[]{oldImg, newImg});
            transition.setCrossFadeEnabled(true);
            // Add the transition to the ImageView:
            this.outputImageView.setImageDrawable(transition);
            //Start the transition:
            transition.startTransition(1000);

            this.outputField.setText("Bark percentage: "+percentage+" Bark Strength: "+strength);
            this.currentID = (int) id;
        }
        catch(Exception e){
            Toast.makeText(this.ctx, "Could not parse Diameter Input", Toast.LENGTH_SHORT).show();
        }
    }
    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }
}
