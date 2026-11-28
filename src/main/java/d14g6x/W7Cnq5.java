package d14g6x;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 {
    public Class dUI84;
    public com.bumptech.glide.N1vNRFSd eLbhX59K;
    public int ivfTYNl;
    public boolean jAM6dcNA;
    public JQAVH mTWLV;
    public GU39Hcg.N1vNRFSd oZ7qYn;
    public int osx7Pl0E;
    public boolean q1ORKN;
    public Class qLLw0g;
    public boolean rJCQt16;
    public wtq3v5k.HicDZW rjljd6i;
    public boolean uTIfLNK0;
    public wtq3v5k.XbU7b uYRSwDm;
    public com.bumptech.glide.GU39Hcg yxejkub;
    public Object zDWsfFRp;
    public Map zPJpxWz;
    public final List eszJ2B0a = new ArrayList();
    public final List aXYSYCVY = new ArrayList();

    public hw7y7j.AAnYcst aXYSYCVY() {
        return this.eLbhX59K.aXYSYCVY();
    }

    public void bsO5Vo(com.bumptech.glide.N1vNRFSd n1vNRFSd, Object obj, wtq3v5k.XbU7b xbU7b, int i10, int i11, JQAVH jqavh, Class cls, Class cls2, com.bumptech.glide.GU39Hcg gU39Hcg, wtq3v5k.HicDZW hicDZW, Map map, boolean z10, boolean z11, GU39Hcg.N1vNRFSd n1vNRFSd2) {
        this.eLbhX59K = n1vNRFSd;
        this.zDWsfFRp = obj;
        this.uYRSwDm = xbU7b;
        this.ivfTYNl = i10;
        this.osx7Pl0E = i11;
        this.mTWLV = jqavh;
        this.dUI84 = cls;
        this.oZ7qYn = n1vNRFSd2;
        this.qLLw0g = cls2;
        this.yxejkub = gU39Hcg;
        this.rjljd6i = hicDZW;
        this.zPJpxWz = map;
        this.rJCQt16 = z10;
        this.jAM6dcNA = z11;
    }

    public boolean c1pvtY() {
        return this.jAM6dcNA;
    }

    public List dUI84() {
        if (!this.q1ORKN) {
            this.q1ORKN = true;
            this.eszJ2B0a.clear();
            List listRjljd6i = this.eLbhX59K.rjljd6i().rjljd6i(this.zDWsfFRp);
            int size = listRjljd6i.size();
            for (int i10 = 0; i10 < size; i10++) {
                com.bumptech.glide.load.model.AAnYcst.MY3jR mY3jREszJ2B0a = ((com.bumptech.glide.load.model.AAnYcst) listRjljd6i.get(i10)).eszJ2B0a(this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.rjljd6i);
                if (mY3jREszJ2B0a != null) {
                    this.eszJ2B0a.add(mY3jREszJ2B0a);
                }
            }
        }
        return this.eszJ2B0a;
    }

    public boolean eImdmIyv(wtq3v5k.XbU7b xbU7b) {
        List listDUI84 = dUI84();
        int size = listDUI84.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((com.bumptech.glide.load.model.AAnYcst.MY3jR) listDUI84.get(i10)).eszJ2B0a.equals(xbU7b)) {
                return true;
            }
        }
        return false;
    }

    public List eLbhX59K() {
        if (!this.uTIfLNK0) {
            this.uTIfLNK0 = true;
            this.aXYSYCVY.clear();
            List listDUI84 = dUI84();
            int size = listDUI84.size();
            for (int i10 = 0; i10 < size; i10++) {
                com.bumptech.glide.load.model.AAnYcst.MY3jR mY3jR = (com.bumptech.glide.load.model.AAnYcst.MY3jR) listDUI84.get(i10);
                if (!this.aXYSYCVY.contains(mY3jR.eszJ2B0a)) {
                    this.aXYSYCVY.add(mY3jR.eszJ2B0a);
                }
                for (int i11 = 0; i11 < mY3jR.aXYSYCVY.size(); i11++) {
                    if (!this.aXYSYCVY.contains(mY3jR.aXYSYCVY.get(i11))) {
                        this.aXYSYCVY.add(mY3jR.aXYSYCVY.get(i11));
                    }
                }
            }
        }
        return this.aXYSYCVY;
    }

    public void eszJ2B0a() {
        this.eLbhX59K = null;
        this.zDWsfFRp = null;
        this.uYRSwDm = null;
        this.dUI84 = null;
        this.qLLw0g = null;
        this.rjljd6i = null;
        this.yxejkub = null;
        this.zPJpxWz = null;
        this.mTWLV = null;
        this.eszJ2B0a.clear();
        this.q1ORKN = false;
        this.aXYSYCVY.clear();
        this.uTIfLNK0 = false;
    }

    public JQAVH ivfTYNl() {
        return this.mTWLV;
    }

    public Class jAM6dcNA() {
        return this.qLLw0g;
    }

    public wtq3v5k.XbU7b mTWLV() {
        return this.uYRSwDm;
    }

    public boolean n84TFkA9(Class cls) {
        return oZ7qYn(cls) != null;
    }

    public AXWzg4r oZ7qYn(Class cls) {
        return this.eLbhX59K.rjljd6i().oZ7qYn(cls, this.dUI84, this.qLLw0g);
    }

    public int osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public int oyaOvpOs() {
        return this.ivfTYNl;
    }

    public com.bumptech.glide.GU39Hcg q1ORKN() {
        return this.yxejkub;
    }

    public wtq3v5k.HicDZW qLLw0g() {
        return this.rjljd6i;
    }

    public wtq3v5k.LNd998w rJCQt16(Object obj) {
        return this.eLbhX59K.rjljd6i().uTIfLNK0(obj);
    }

    public Class rjljd6i() {
        return this.zDWsfFRp.getClass();
    }

    public wtq3v5k.VVpVRy rtsRj(Class cls) {
        wtq3v5k.VVpVRy vVpVRy = (wtq3v5k.VVpVRy) this.zPJpxWz.get(cls);
        if (vVpVRy == null) {
            for (Map.Entry entry : this.zPJpxWz.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    vVpVRy = (wtq3v5k.VVpVRy) entry.getValue();
                    break;
                }
            }
        }
        if (vVpVRy != null) {
            return vVpVRy;
        }
        if (!this.zPJpxWz.isEmpty() || !this.rJCQt16) {
            return ry1d2.N1vNRFSd.eLbhX59K();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    public boolean sMxPLer(Jg4Z0Io9 jg4Z0Io9) {
        return this.eLbhX59K.rjljd6i().uYRSwDm(jg4Z0Io9);
    }

    public List uTIfLNK0() {
        return this.eLbhX59K.rjljd6i().zPJpxWz(this.zDWsfFRp.getClass(), this.dUI84, this.qLLw0g);
    }

    public wtq3v5k.Bv3FS uYRSwDm(Jg4Z0Io9 jg4Z0Io9) {
        return this.eLbhX59K.rjljd6i().qLLw0g(jg4Z0Io9);
    }

    public com.bumptech.glide.load.data.N1vNRFSd yxejkub(Object obj) {
        return this.eLbhX59K.rjljd6i().q1ORKN(obj);
    }

    public t113bffj.MY3jR zDWsfFRp() {
        return this.oZ7qYn.eszJ2B0a();
    }

    public List zPJpxWz(File file) {
        return this.eLbhX59K.rjljd6i().rjljd6i(file);
    }
}
