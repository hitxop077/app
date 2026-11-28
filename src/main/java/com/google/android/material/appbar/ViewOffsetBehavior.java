package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public int gmzPK;
    public LNd998w njNibPNp;
    public int vo5p9AUA;

    public ViewOffsetBehavior() {
        this.vo5p9AUA = 0;
        this.gmzPK = 0;
    }

    public void aXYSYCVY(CoordinatorLayout coordinatorLayout, View view, int i10) {
        coordinatorLayout.onLayoutChild(view, i10);
    }

    public boolean eLbhX59K(int i10) {
        LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            return lNd998w.osx7Pl0E(i10);
        }
        this.vo5p9AUA = i10;
        return false;
    }

    public int eszJ2B0a() {
        LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            return lNd998w.eLbhX59K();
        }
        return 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
        aXYSYCVY(coordinatorLayout, view, i10);
        if (this.njNibPNp == null) {
            this.njNibPNp = new LNd998w(view);
        }
        this.njNibPNp.zDWsfFRp();
        this.njNibPNp.eszJ2B0a();
        int i11 = this.vo5p9AUA;
        if (i11 != 0) {
            this.njNibPNp.osx7Pl0E(i11);
            this.vo5p9AUA = 0;
        }
        int i12 = this.gmzPK;
        if (i12 == 0) {
            return true;
        }
        this.njNibPNp.ivfTYNl(i12);
        this.gmzPK = 0;
        return true;
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vo5p9AUA = 0;
        this.gmzPK = 0;
    }
}
