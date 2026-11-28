package d14g6x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AXWzg4r {
    public final wodoxfe.XbU7b aXYSYCVY;
    public final List eLbhX59K;
    public final Class eszJ2B0a;
    public final String zDWsfFRp;

    public AXWzg4r(Class cls, Class cls2, Class cls3, List list, wodoxfe.XbU7b xbU7b) {
        this.eszJ2B0a = cls;
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = (List) wjvz9nzo.Lx1jI.eLbhX59K(list);
        this.zDWsfFRp = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final Jg4Z0Io9 aXYSYCVY(com.bumptech.glide.load.data.N1vNRFSd n1vNRFSd, wtq3v5k.HicDZW hicDZW, int i10, int i11, HicDZW.MY3jR mY3jR, List list) throws Gyx10a {
        int size = this.eLbhX59K.size();
        Jg4Z0Io9 jg4Z0Io9EszJ2B0a = null;
        for (int i12 = 0; i12 < size; i12++) {
            try {
                jg4Z0Io9EszJ2B0a = ((HicDZW) this.eLbhX59K.get(i12)).eszJ2B0a(n1vNRFSd, i10, i11, hicDZW, mY3jR);
            } catch (Gyx10a e10) {
                list.add(e10);
            }
            if (jg4Z0Io9EszJ2B0a != null) {
                break;
            }
        }
        if (jg4Z0Io9EszJ2B0a != null) {
            return jg4Z0Io9EszJ2B0a;
        }
        throw new Gyx10a(this.zDWsfFRp, new ArrayList(list));
    }

    public Jg4Z0Io9 eszJ2B0a(com.bumptech.glide.load.data.N1vNRFSd n1vNRFSd, wtq3v5k.HicDZW hicDZW, int i10, int i11, HicDZW.MY3jR mY3jR) {
        List list = (List) wjvz9nzo.Lx1jI.zDWsfFRp(this.aXYSYCVY.acquire());
        try {
            return aXYSYCVY(n1vNRFSd, hicDZW, i10, i11, mY3jR, list);
        } finally {
            this.aXYSYCVY.eszJ2B0a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.eLbhX59K.toArray()) + '}';
    }
}
