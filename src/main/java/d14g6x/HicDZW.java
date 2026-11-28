package d14g6x;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW {
    public final List aXYSYCVY;
    public final pu9bv6dy.N1vNRFSd eLbhX59K;
    public final Class eszJ2B0a;
    public final String ivfTYNl;
    public final wodoxfe.XbU7b zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        Jg4Z0Io9 eszJ2B0a(Jg4Z0Io9 jg4Z0Io9);
    }

    public HicDZW(Class cls, Class cls2, Class cls3, List list, pu9bv6dy.N1vNRFSd n1vNRFSd, wodoxfe.XbU7b xbU7b) {
        this.eszJ2B0a = cls;
        this.aXYSYCVY = list;
        this.eLbhX59K = n1vNRFSd;
        this.zDWsfFRp = xbU7b;
        this.ivfTYNl = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final Jg4Z0Io9 aXYSYCVY(com.bumptech.glide.load.data.N1vNRFSd n1vNRFSd, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        List list = (List) wjvz9nzo.Lx1jI.zDWsfFRp(this.zDWsfFRp.acquire());
        try {
            return eLbhX59K(n1vNRFSd, i10, i11, hicDZW, list);
        } finally {
            this.zDWsfFRp.eszJ2B0a(list);
        }
    }

    public final Jg4Z0Io9 eLbhX59K(com.bumptech.glide.load.data.N1vNRFSd n1vNRFSd, int i10, int i11, wtq3v5k.HicDZW hicDZW, List list) throws Gyx10a {
        int size = this.aXYSYCVY.size();
        Jg4Z0Io9 jg4Z0Io9AXYSYCVY = null;
        for (int i12 = 0; i12 < size; i12++) {
            wtq3v5k.Lx1jI lx1jI = (wtq3v5k.Lx1jI) this.aXYSYCVY.get(i12);
            try {
                if (lx1jI.eszJ2B0a(n1vNRFSd.eszJ2B0a(), hicDZW)) {
                    jg4Z0Io9AXYSYCVY = lx1jI.aXYSYCVY(n1vNRFSd.eszJ2B0a(), i10, i11, hicDZW);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(lx1jI);
                }
                list.add(e10);
            }
            if (jg4Z0Io9AXYSYCVY != null) {
                break;
            }
        }
        if (jg4Z0Io9AXYSYCVY != null) {
            return jg4Z0Io9AXYSYCVY;
        }
        throw new Gyx10a(this.ivfTYNl, new ArrayList(list));
    }

    public Jg4Z0Io9 eszJ2B0a(com.bumptech.glide.load.data.N1vNRFSd n1vNRFSd, int i10, int i11, wtq3v5k.HicDZW hicDZW, MY3jR mY3jR) {
        return this.eLbhX59K.eszJ2B0a(mY3jR.eszJ2B0a(aXYSYCVY(n1vNRFSd, i10, i11, hicDZW)), hicDZW);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.eszJ2B0a + ", decoders=" + this.aXYSYCVY + ", transcoder=" + this.eLbhX59K + '}';
    }
}
