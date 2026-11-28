package dyzrs;

import android.util.Size;
import androidx.camera.core.impl.Ctz0A;
import androidx.camera.core.impl.OhhnIqrf;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class HicDZW {
    public final uek85m.GU39Hcg eLbhX59K;
    public final uek85m.GU39Hcg zDWsfFRp;
    public final Map eszJ2B0a = new LinkedHashMap();
    public final TreeMap aXYSYCVY = new TreeMap(new irvr1b.LNd998w());

    public HicDZW(Ctz0A ctz0A, int i10) {
        for (Bv3FS bv3FS : Bv3FS.aXYSYCVY()) {
            OhhnIqrf ohhnIqrfIvfTYNl = ivfTYNl(bv3FS, ctz0A, i10);
            if (ohhnIqrfIvfTYNl != null) {
                BcXKTU.eszJ2B0a("CapabilitiesByQuality", "profiles = " + ohhnIqrfIvfTYNl);
                uek85m.GU39Hcg gU39HcgOZ7qYn = oZ7qYn(ohhnIqrfIvfTYNl);
                if (gU39HcgOZ7qYn == null) {
                    BcXKTU.q1ORKN("CapabilitiesByQuality", "EncoderProfiles of quality " + bv3FS + " has no video validated profiles.");
                } else {
                    this.aXYSYCVY.put(gU39HcgOZ7qYn.qLLw0g().qLLw0g(), bv3FS);
                    this.eszJ2B0a.put(bv3FS, gU39HcgOZ7qYn);
                }
            }
        }
        if (this.eszJ2B0a.isEmpty()) {
            BcXKTU.eLbhX59K("CapabilitiesByQuality", "No supported EncoderProfiles");
            this.zDWsfFRp = null;
            this.eLbhX59K = null;
        } else {
            ArrayDeque arrayDeque = new ArrayDeque(this.eszJ2B0a.values());
            this.eLbhX59K = (uek85m.GU39Hcg) arrayDeque.peekFirst();
            this.zDWsfFRp = (uek85m.GU39Hcg) arrayDeque.peekLast();
        }
    }

    public static boolean aXYSYCVY(Ctz0A ctz0A, int i10) {
        return !new HicDZW(ctz0A, i10).dUI84().isEmpty();
    }

    public static void eszJ2B0a(Bv3FS bv3FS) {
        wodoxfe.HicDZW.aXYSYCVY(Bv3FS.eszJ2B0a(bv3FS), "Unknown quality: " + bv3FS);
    }

    public List dUI84() {
        return new ArrayList(this.eszJ2B0a.keySet());
    }

    public uek85m.GU39Hcg eLbhX59K(Size size) {
        Bv3FS bv3FSZDWsfFRp = zDWsfFRp(size);
        BcXKTU.eszJ2B0a("CapabilitiesByQuality", "Using supported quality of " + bv3FSZDWsfFRp + " for size " + size);
        if (bv3FSZDWsfFRp == Bv3FS.dUI84) {
            return null;
        }
        uek85m.GU39Hcg gU39HcgOsx7Pl0E = osx7Pl0E(bv3FSZDWsfFRp);
        if (gU39HcgOsx7Pl0E != null) {
            return gU39HcgOsx7Pl0E;
        }
        throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles for advertised quality.");
    }

    public final OhhnIqrf ivfTYNl(Bv3FS bv3FS, Ctz0A ctz0A, int i10) {
        wodoxfe.HicDZW.zPJpxWz(bv3FS instanceof Bv3FS.AAnYcst, "Currently only support ConstantQuality");
        return ctz0A.eszJ2B0a(((Bv3FS.AAnYcst) bv3FS).ivfTYNl(i10));
    }

    public final uek85m.GU39Hcg oZ7qYn(OhhnIqrf ohhnIqrf) {
        if (ohhnIqrf.ivfTYNl().isEmpty()) {
            return null;
        }
        return uek85m.GU39Hcg.rjljd6i(ohhnIqrf);
    }

    public uek85m.GU39Hcg osx7Pl0E(Bv3FS bv3FS) {
        eszJ2B0a(bv3FS);
        if (bv3FS == Bv3FS.osx7Pl0E) {
            return this.eLbhX59K;
        }
        return bv3FS == Bv3FS.ivfTYNl ? this.zDWsfFRp : (uek85m.GU39Hcg) this.eszJ2B0a.get(bv3FS);
    }

    public Bv3FS zDWsfFRp(Size size) {
        Bv3FS bv3FS = (Bv3FS) jo3h9.LNd998w.eszJ2B0a(size, this.aXYSYCVY);
        return bv3FS != null ? bv3FS : Bv3FS.dUI84;
    }
}
