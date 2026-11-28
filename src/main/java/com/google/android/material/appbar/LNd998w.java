package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public int aXYSYCVY;
    public int eLbhX59K;
    public final View eszJ2B0a;
    public int ivfTYNl;
    public int zDWsfFRp;
    public boolean osx7Pl0E = true;
    public boolean dUI84 = true;

    public LNd998w(View view) {
        this.eszJ2B0a = view;
    }

    public int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public int eLbhX59K() {
        return this.zDWsfFRp;
    }

    public void eszJ2B0a() {
        View view = this.eszJ2B0a;
        B7egvu.akPTh9t(view, this.zDWsfFRp - (view.getTop() - this.aXYSYCVY));
        View view2 = this.eszJ2B0a;
        B7egvu.wZvYQ(view2, this.ivfTYNl - (view2.getLeft() - this.eLbhX59K));
    }

    public boolean ivfTYNl(int i10) {
        if (!this.dUI84 || this.ivfTYNl == i10) {
            return false;
        }
        this.ivfTYNl = i10;
        eszJ2B0a();
        return true;
    }

    public boolean osx7Pl0E(int i10) {
        if (!this.osx7Pl0E || this.zDWsfFRp == i10) {
            return false;
        }
        this.zDWsfFRp = i10;
        eszJ2B0a();
        return true;
    }

    public void zDWsfFRp() {
        this.aXYSYCVY = this.eszJ2B0a.getTop();
        this.eLbhX59K = this.eszJ2B0a.getLeft();
    }
}
