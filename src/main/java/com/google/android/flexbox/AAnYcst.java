package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst {
    public int dUI84;
    public int ivfTYNl;
    public boolean jAM6dcNA;
    public int mTWLV;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int q1ORKN;
    public float qLLw0g;
    public boolean rJCQt16;
    public int rjljd6i;
    public int uTIfLNK0;
    public int yxejkub;
    public float zPJpxWz;
    public int eszJ2B0a = IntCompanionObject.MAX_VALUE;
    public int aXYSYCVY = IntCompanionObject.MAX_VALUE;
    public int eLbhX59K = Integer.MIN_VALUE;
    public int zDWsfFRp = Integer.MIN_VALUE;
    public List uYRSwDm = new ArrayList();

    public int aXYSYCVY() {
        return this.oZ7qYn;
    }

    public int eLbhX59K() {
        return this.oZ7qYn - this.rjljd6i;
    }

    public int eszJ2B0a() {
        return this.dUI84;
    }

    public void zDWsfFRp(View view, int i10, int i11, int i12, int i13) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.eszJ2B0a = Math.min(this.eszJ2B0a, (view.getLeft() - flexItem.ouycaSm()) - i10);
        this.aXYSYCVY = Math.min(this.aXYSYCVY, (view.getTop() - flexItem.gbFHS2()) - i11);
        this.eLbhX59K = Math.max(this.eLbhX59K, view.getRight() + flexItem.xh7Miikf() + i12);
        this.zDWsfFRp = Math.max(this.zDWsfFRp, view.getBottom() + flexItem.tV9jQB5() + i13);
    }
}
