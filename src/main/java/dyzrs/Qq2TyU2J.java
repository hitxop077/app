package dyzrs;

import android.util.Size;
import androidx.camera.core.impl.Ctz0A;
import androidx.camera.core.impl.DuA2vx;
import androidx.camera.core.impl.FjjWA4N;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nuw20tz.BcXKTU;
import zp09c.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Qq2TyU2J implements RNKsLmd {
    public final Ctz0A aXYSYCVY;
    public final boolean eLbhX59K;
    public final Map ivfTYNl = new HashMap();
    public final Map osx7Pl0E = new HashMap();
    public final int zDWsfFRp;

    public Qq2TyU2J(int i10, androidx.camera.core.impl.UjGBKKw ujGBKKw, int i11, FtRxP0tp.MY3jR mY3jR) {
        wodoxfe.HicDZW.aXYSYCVY(i10 == 0 || i10 == 1, "Not a supported video capabilities source: " + i10);
        int i12 = i11 == 2 ? 2 : 1;
        this.zDWsfFRp = i12;
        this.aXYSYCVY = oZ7qYn(i10, ujGBKKw, mY3jR, i12);
        for (nuw20tz.AfGFIA afGFIA : ujGBKKw.aXYSYCVY()) {
            HicDZW hicDZW = new HicDZW(new uek85m.N1vNRFSd(this.aXYSYCVY, afGFIA), this.zDWsfFRp);
            if (!hicDZW.dUI84().isEmpty()) {
                this.ivfTYNl.put(afGFIA, hicDZW);
            }
        }
        this.eLbhX59K = ujGBKKw.bsO5Vo();
    }

    public static Ctz0A oZ7qYn(int i10, androidx.camera.core.impl.UjGBKKw ujGBKKw, FtRxP0tp.MY3jR mY3jR, int i11) {
        FtRxP0tp.MY3jR mY3jR2;
        Ctz0A ctz0AUTIfLNK0 = ujGBKKw.uTIfLNK0();
        if (i11 == 2) {
            return !ujGBKKw.qLLw0g() ? Ctz0A.eszJ2B0a : ctz0AUTIfLNK0;
        }
        if (!HicDZW.aXYSYCVY(ctz0AUTIfLNK0, i11)) {
            BcXKTU.q1ORKN("RecorderVideoCapabilities", "Camera EncoderProfilesProvider doesn't contain any supported Quality.");
            ctz0AUTIfLNK0 = new nkz1yj2i.AAnYcst(ujGBKKw, Arrays.asList(Bv3FS.eLbhX59K, Bv3FS.aXYSYCVY, Bv3FS.eszJ2B0a), mY3jR);
        }
        DuA2vx duA2vxELbhX59K = pfa7axje.RFQ3AA8.eLbhX59K();
        Ctz0A rfq3aa8 = new nkz1yj2i.RFQ3AA8(ctz0AUTIfLNK0, duA2vxELbhX59K, ujGBKKw, mY3jR);
        if (i10 == 1) {
            mY3jR2 = mY3jR;
            rfq3aa8 = new uek85m.W7Cnq5(rfq3aa8, Bv3FS.aXYSYCVY(), Collections.singleton(nuw20tz.AfGFIA.zDWsfFRp), ujGBKKw.oyaOvpOs(34), mY3jR2);
        } else {
            mY3jR2 = mY3jR;
        }
        Ctz0A lNd998w = new nkz1yj2i.LNd998w(rfq3aa8, duA2vxELbhX59K);
        if (rjljd6i(ujGBKKw)) {
            lNd998w = new uek85m.AAnYcst(lNd998w, mY3jR2);
        }
        return new nkz1yj2i.N1vNRFSd(lNd998w, ujGBKKw, duA2vxELbhX59K);
    }

    public static boolean rjljd6i(androidx.camera.core.impl.UjGBKKw ujGBKKw) {
        for (nuw20tz.AfGFIA afGFIA : ujGBKKw.aXYSYCVY()) {
            Integer numValueOf = Integer.valueOf(afGFIA.aXYSYCVY());
            int iEszJ2B0a = afGFIA.eszJ2B0a();
            if (numValueOf.equals(3) && iEszJ2B0a == 10) {
                return true;
            }
        }
        return false;
    }

    @Override // dyzrs.RNKsLmd
    public Set aXYSYCVY() {
        return this.ivfTYNl.keySet();
    }

    public final HicDZW dUI84(nuw20tz.AfGFIA afGFIA) {
        if (afGFIA.ivfTYNl()) {
            return (HicDZW) this.ivfTYNl.get(afGFIA);
        }
        if (this.osx7Pl0E.containsKey(afGFIA)) {
            return (HicDZW) this.osx7Pl0E.get(afGFIA);
        }
        HicDZW hicDZWOsx7Pl0E = osx7Pl0E(afGFIA);
        this.osx7Pl0E.put(afGFIA, hicDZWOsx7Pl0E);
        return hicDZWOsx7Pl0E;
    }

    @Override // dyzrs.RNKsLmd
    public Bv3FS eLbhX59K(Size size, nuw20tz.AfGFIA afGFIA) {
        HicDZW hicDZWDUI84 = dUI84(afGFIA);
        return hicDZWDUI84 == null ? Bv3FS.dUI84 : hicDZWDUI84.zDWsfFRp(size);
    }

    @Override // dyzrs.RNKsLmd
    public uek85m.GU39Hcg eszJ2B0a(Size size, nuw20tz.AfGFIA afGFIA) {
        HicDZW hicDZWDUI84 = dUI84(afGFIA);
        if (hicDZWDUI84 == null) {
            return null;
        }
        return hicDZWDUI84.eLbhX59K(size);
    }

    @Override // dyzrs.RNKsLmd
    public List ivfTYNl(nuw20tz.AfGFIA afGFIA) {
        HicDZW hicDZWDUI84 = dUI84(afGFIA);
        return hicDZWDUI84 == null ? new ArrayList() : hicDZWDUI84.dUI84();
    }

    public final HicDZW osx7Pl0E(nuw20tz.AfGFIA afGFIA) {
        if (FjjWA4N.eLbhX59K(afGFIA, aXYSYCVY())) {
            return new HicDZW(new uek85m.N1vNRFSd(this.aXYSYCVY, afGFIA), this.zDWsfFRp);
        }
        return null;
    }

    @Override // dyzrs.RNKsLmd
    public uek85m.GU39Hcg zDWsfFRp(Bv3FS bv3FS, nuw20tz.AfGFIA afGFIA) {
        HicDZW hicDZWDUI84 = dUI84(afGFIA);
        if (hicDZWDUI84 == null) {
            return null;
        }
        return hicDZWDUI84.osx7Pl0E(bv3FS);
    }
}
