package pu9bv6dy;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import d14g6x.Jg4Z0Io9;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements N1vNRFSd {
    public final N1vNRFSd aXYSYCVY;
    public final N1vNRFSd eLbhX59K;
    public final hw7y7j.LNd998w eszJ2B0a;

    public RFQ3AA8(hw7y7j.LNd998w lNd998w, N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = n1vNRFSd;
        this.eLbhX59K = n1vNRFSd2;
    }

    @Override // pu9bv6dy.N1vNRFSd
    public Jg4Z0Io9 eszJ2B0a(Jg4Z0Io9 jg4Z0Io9, HicDZW hicDZW) {
        Drawable drawable = (Drawable) jg4Z0Io9.get();
        if (drawable instanceof BitmapDrawable) {
            return this.aXYSYCVY.eszJ2B0a(pswdyn.LNd998w.ivfTYNl(((BitmapDrawable) drawable).getBitmap(), this.eszJ2B0a), hicDZW);
        }
        if (drawable instanceof ufnph8.RFQ3AA8) {
            return this.eLbhX59K.eszJ2B0a(aXYSYCVY(jg4Z0Io9), hicDZW);
        }
        return null;
    }

    public static Jg4Z0Io9 aXYSYCVY(Jg4Z0Io9 jg4Z0Io9) {
        return jg4Z0Io9;
    }
}
