package com.airbnb.lottie;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class QLaNltKD {
    public final int aXYSYCVY;
    public final String eLbhX59K;
    public final int eszJ2B0a;
    public final String ivfTYNl;
    public Bitmap osx7Pl0E;
    public final String zDWsfFRp;

    public QLaNltKD(int i10, int i11, String str, String str2, String str3) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = str;
        this.zDWsfFRp = str2;
        this.ivfTYNl = str3;
    }

    public Bitmap aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public void dUI84(Bitmap bitmap) {
        this.osx7Pl0E = bitmap;
    }

    public String eLbhX59K() {
        return this.zDWsfFRp;
    }

    public QLaNltKD eszJ2B0a(float f10) {
        QLaNltKD qLaNltKD = new QLaNltKD((int) (this.eszJ2B0a * f10), (int) (this.aXYSYCVY * f10), this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
        Bitmap bitmap = this.osx7Pl0E;
        if (bitmap != null) {
            qLaNltKD.dUI84(Bitmap.createScaledBitmap(bitmap, qLaNltKD.eszJ2B0a, qLaNltKD.aXYSYCVY, true));
        }
        return qLaNltKD;
    }

    public String ivfTYNl() {
        return this.eLbhX59K;
    }

    public int osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
