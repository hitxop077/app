package com.google.android.play.integrity.internal;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Kuh1mAB7 implements Runnable {
    public final a4dh7ol.HicDZW njNibPNp;

    public Kuh1mAB7() {
        this.njNibPNp = null;
    }

    public abstract void aXYSYCVY();

    public final a4dh7ol.HicDZW eLbhX59K() {
        return this.njNibPNp;
    }

    public void eszJ2B0a(Exception exc) {
        a4dh7ol.HicDZW hicDZW = this.njNibPNp;
        if (hicDZW != null) {
            hicDZW.zDWsfFRp(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            aXYSYCVY();
        } catch (Exception e10) {
            eszJ2B0a(e10);
        }
    }

    public Kuh1mAB7(a4dh7ol.HicDZW hicDZW) {
        this.njNibPNp = hicDZW;
    }
}
