package org.boerg.spinmyheadrightroundrightround.lib.trees;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;

import androidx.core.content.res.ResourcesCompat;

public abstract class Tree implements CalculateableTree{
    private Double A;
    private Double B;
    private Double C;
    private Double diameter;
    private Drawable img;

    public static Resources res;
    protected Tree(Double A, Double B, Double C, Double diameter, int imgID){
        this.A = A;
        this.B = B;
        this.C = C;
        this.diameter = diameter;
        this.img = ResourcesCompat.getDrawable(Tree.res, imgID, null);
        Log.i("TreeInit", "Created img with id"+imgID);
    }

    public void setDiameter(Double diameter){
        this.diameter = diameter;
    }
    @Override
    public Double getBarkPercentage(){
        Double firstPart = (this.A / this.diameter + this.B + (this.C * this.diameter));
        Double secondPart = 1-0.05*(this.A / this.diameter + this.B + (this.C * this.diameter));
        return 20* firstPart * secondPart;
    };

    @Override
    public Double getBarkStrength(){
        return (this.A + (this.B * this.diameter) + (C * this.diameter * 2)) / 2;
    }

    public Drawable getImg(){
        return this.img;
    }
}
