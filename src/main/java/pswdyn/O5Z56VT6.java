package pswdyn;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class O5Z56VT6 implements wtq3v5k.VVpVRy {
    public final wtq3v5k.VVpVRy aXYSYCVY;
    public final boolean eLbhX59K;

    public O5Z56VT6(wtq3v5k.VVpVRy vVpVRy, boolean z10) {
        this.aXYSYCVY = vVpVRy;
        this.eLbhX59K = z10;
    }

    @Override // wtq3v5k.XbU7b
    public void aXYSYCVY(MessageDigest messageDigest) {
        this.aXYSYCVY.aXYSYCVY(messageDigest);
    }

    @Override // wtq3v5k.XbU7b
    public boolean equals(Object obj) {
        if (obj instanceof O5Z56VT6) {
            return this.aXYSYCVY.equals(((O5Z56VT6) obj).aXYSYCVY);
        }
        return false;
    }

    @Override // wtq3v5k.VVpVRy
    public d14g6x.Jg4Z0Io9 eszJ2B0a(Context context, d14g6x.Jg4Z0Io9 jg4Z0Io9, int i10, int i11) {
        hw7y7j.LNd998w lNd998wOsx7Pl0E = com.bumptech.glide.RFQ3AA8.eLbhX59K(context).osx7Pl0E();
        Drawable drawable = (Drawable) jg4Z0Io9.get();
        d14g6x.Jg4Z0Io9 jg4Z0Io9EszJ2B0a = NUIvmoc.eszJ2B0a(lNd998wOsx7Pl0E, drawable, i10, i11);
        if (jg4Z0Io9EszJ2B0a != null) {
            d14g6x.Jg4Z0Io9 jg4Z0Io9EszJ2B0a2 = this.aXYSYCVY.eszJ2B0a(context, jg4Z0Io9EszJ2B0a, i10, i11);
            if (!jg4Z0Io9EszJ2B0a2.equals(jg4Z0Io9EszJ2B0a)) {
                return zDWsfFRp(context, jg4Z0Io9EszJ2B0a2);
            }
            jg4Z0Io9EszJ2B0a2.eszJ2B0a();
            return jg4Z0Io9;
        }
        if (!this.eLbhX59K) {
            return jg4Z0Io9;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // wtq3v5k.XbU7b
    public int hashCode() {
        return this.aXYSYCVY.hashCode();
    }

    public final d14g6x.Jg4Z0Io9 zDWsfFRp(Context context, d14g6x.Jg4Z0Io9 jg4Z0Io9) {
        return LksRT6.ivfTYNl(context.getResources(), jg4Z0Io9);
    }

    public wtq3v5k.VVpVRy eLbhX59K() {
        return this;
    }
}
