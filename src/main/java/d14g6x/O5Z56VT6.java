package d14g6x;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O5Z56VT6 {
    public final Map eszJ2B0a = new HashMap();
    public final Map aXYSYCVY = new HashMap();

    public final Map aXYSYCVY(boolean z10) {
        return z10 ? this.aXYSYCVY : this.eszJ2B0a;
    }

    public void eLbhX59K(wtq3v5k.XbU7b xbU7b, Bv3FS bv3FS) {
        aXYSYCVY(bv3FS.mTWLV()).put(xbU7b, bv3FS);
    }

    public Bv3FS eszJ2B0a(wtq3v5k.XbU7b xbU7b, boolean z10) {
        return (Bv3FS) aXYSYCVY(z10).get(xbU7b);
    }

    public void zDWsfFRp(wtq3v5k.XbU7b xbU7b, Bv3FS bv3FS) {
        Map mapAXYSYCVY = aXYSYCVY(bv3FS.mTWLV());
        if (bv3FS.equals(mapAXYSYCVY.get(xbU7b))) {
            mapAXYSYCVY.remove(xbU7b);
        }
    }
}
