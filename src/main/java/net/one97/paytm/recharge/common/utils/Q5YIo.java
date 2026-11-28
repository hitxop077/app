package net.one97.paytm.recharge.common.utils;

import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class Q5YIo {
    public int aXYSYCVY;
    public int eLbhX59K;
    public final View eszJ2B0a;
    public int ivfTYNl;
    public int zDWsfFRp;

    public Q5YIo(View view) {
        this.eszJ2B0a = view;
    }

    public void aXYSYCVY() {
        this.aXYSYCVY = this.eszJ2B0a.getTop();
        this.eLbhX59K = this.eszJ2B0a.getLeft();
        zDWsfFRp();
    }

    public boolean eLbhX59K(int i10) {
        if (this.zDWsfFRp == i10) {
            return false;
        }
        this.zDWsfFRp = i10;
        zDWsfFRp();
        return true;
    }

    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final void zDWsfFRp() {
        View view = this.eszJ2B0a;
        androidx.core.view.B7egvu.akPTh9t(view, this.zDWsfFRp - (view.getTop() - this.aXYSYCVY));
        View view2 = this.eszJ2B0a;
        androidx.core.view.B7egvu.wZvYQ(view2, this.ivfTYNl - (view2.getLeft() - this.eLbhX59K));
    }
}
