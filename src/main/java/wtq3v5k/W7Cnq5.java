package wtq3v5k;

import android.content.Context;
import d14g6x.Jg4Z0Io9;
import java.security.MessageDigest;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class W7Cnq5 implements VVpVRy {
    public final Collection aXYSYCVY;

    public W7Cnq5(Collection collection) {
        if (collection.isEmpty()) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.aXYSYCVY = collection;
    }

    @Override // wtq3v5k.XbU7b
    public void aXYSYCVY(MessageDigest messageDigest) {
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            ((VVpVRy) it2.next()).aXYSYCVY(messageDigest);
        }
    }

    @Override // wtq3v5k.XbU7b
    public boolean equals(Object obj) {
        if (obj instanceof W7Cnq5) {
            return this.aXYSYCVY.equals(((W7Cnq5) obj).aXYSYCVY);
        }
        return false;
    }

    @Override // wtq3v5k.VVpVRy
    public Jg4Z0Io9 eszJ2B0a(Context context, Jg4Z0Io9 jg4Z0Io9, int i10, int i11) {
        Iterator it2 = this.aXYSYCVY.iterator();
        Jg4Z0Io9 jg4Z0Io10 = jg4Z0Io9;
        while (it2.hasNext()) {
            Jg4Z0Io9 jg4Z0Io9EszJ2B0a = ((VVpVRy) it2.next()).eszJ2B0a(context, jg4Z0Io10, i10, i11);
            if (jg4Z0Io10 != null && !jg4Z0Io10.equals(jg4Z0Io9) && !jg4Z0Io10.equals(jg4Z0Io9EszJ2B0a)) {
                jg4Z0Io10.eszJ2B0a();
            }
            jg4Z0Io10 = jg4Z0Io9EszJ2B0a;
        }
        return jg4Z0Io10;
    }

    @Override // wtq3v5k.XbU7b
    public int hashCode() {
        return this.aXYSYCVY.hashCode();
    }
}
