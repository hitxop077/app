package ufnph8;

import android.content.Context;
import android.graphics.Bitmap;
import d14g6x.Jg4Z0Io9;
import java.security.MessageDigest;
import wjvz9nzo.Lx1jI;
import wtq3v5k.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd implements VVpVRy {
    public final VVpVRy aXYSYCVY;

    public N1vNRFSd(VVpVRy vVpVRy) {
        this.aXYSYCVY = (VVpVRy) Lx1jI.zDWsfFRp(vVpVRy);
    }

    @Override // wtq3v5k.XbU7b
    public void aXYSYCVY(MessageDigest messageDigest) {
        this.aXYSYCVY.aXYSYCVY(messageDigest);
    }

    @Override // wtq3v5k.XbU7b
    public boolean equals(Object obj) {
        if (obj instanceof N1vNRFSd) {
            return this.aXYSYCVY.equals(((N1vNRFSd) obj).aXYSYCVY);
        }
        return false;
    }

    @Override // wtq3v5k.VVpVRy
    public Jg4Z0Io9 eszJ2B0a(Context context, Jg4Z0Io9 jg4Z0Io9, int i10, int i11) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) jg4Z0Io9.get();
        Jg4Z0Io9 lNd998w = new pswdyn.LNd998w(rfq3aa8.ivfTYNl(), com.bumptech.glide.RFQ3AA8.eLbhX59K(context).osx7Pl0E());
        Jg4Z0Io9 jg4Z0Io9EszJ2B0a = this.aXYSYCVY.eszJ2B0a(context, lNd998w, i10, i11);
        if (!lNd998w.equals(jg4Z0Io9EszJ2B0a)) {
            lNd998w.eszJ2B0a();
        }
        rfq3aa8.uTIfLNK0(this.aXYSYCVY, (Bitmap) jg4Z0Io9EszJ2B0a.get());
        return jg4Z0Io9;
    }

    @Override // wtq3v5k.XbU7b
    public int hashCode() {
        return this.aXYSYCVY.hashCode();
    }
}
