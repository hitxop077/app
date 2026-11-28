package vdb0zgj;

import Jk.lHPv.dmEsJK;
import java.util.HashMap;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class XbU7b {
    public static float n84TFkA9 = Float.NaN;
    public int aXYSYCVY;
    public float dUI84;
    public int eLbhX59K;
    public nxhfvpq.N1vNRFSd eszJ2B0a;
    public int ivfTYNl;
    public int jAM6dcNA;
    public float mTWLV;
    public float oZ7qYn;
    public float osx7Pl0E;
    public String oyaOvpOs;
    public float q1ORKN;
    public float qLLw0g;
    public float rJCQt16;
    public float rjljd6i;
    public final HashMap rtsRj;
    public float uTIfLNK0;
    public float uYRSwDm;
    public float yxejkub;
    public int zDWsfFRp;
    public float zPJpxWz;

    public XbU7b(nxhfvpq.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = null;
        this.aXYSYCVY = 0;
        this.eLbhX59K = 0;
        this.zDWsfFRp = 0;
        this.ivfTYNl = 0;
        this.osx7Pl0E = Float.NaN;
        this.dUI84 = Float.NaN;
        this.oZ7qYn = Float.NaN;
        this.rjljd6i = Float.NaN;
        this.zPJpxWz = Float.NaN;
        this.qLLw0g = Float.NaN;
        this.q1ORKN = Float.NaN;
        this.uTIfLNK0 = Float.NaN;
        this.uYRSwDm = Float.NaN;
        this.yxejkub = Float.NaN;
        this.mTWLV = Float.NaN;
        this.rJCQt16 = Float.NaN;
        this.jAM6dcNA = 0;
        this.rtsRj = new HashMap();
        this.oyaOvpOs = null;
        this.eszJ2B0a = n1vNRFSd;
    }

    public static void aXYSYCVY(StringBuilder sb2, String str, int i10) {
        sb2.append(str);
        sb2.append(": ");
        sb2.append(i10);
        sb2.append(",\n");
    }

    public static void eszJ2B0a(StringBuilder sb2, String str, float f10) {
        if (Float.isNaN(f10)) {
            return;
        }
        sb2.append(str);
        sb2.append(": ");
        sb2.append(f10);
        sb2.append(",\n");
    }

    public void dUI84(String str, int i10, int i11) {
        if (this.rtsRj.containsKey(str)) {
            ((aeelj5.MY3jR) this.rtsRj.get(str)).zPJpxWz(i11);
        } else {
            this.rtsRj.put(str, new aeelj5.MY3jR(str, i10, i11));
        }
    }

    public boolean eLbhX59K() {
        return Float.isNaN(this.oZ7qYn) && Float.isNaN(this.rjljd6i) && Float.isNaN(this.zPJpxWz) && Float.isNaN(this.qLLw0g) && Float.isNaN(this.q1ORKN) && Float.isNaN(this.uTIfLNK0) && Float.isNaN(this.uYRSwDm) && Float.isNaN(this.yxejkub) && Float.isNaN(this.mTWLV);
    }

    public final void ivfTYNl(StringBuilder sb2, nxhfvpq.LNd998w.AAnYcst aAnYcst) {
        nxhfvpq.LNd998w lNd998wRJCQt16 = this.eszJ2B0a.rJCQt16(aAnYcst);
        if (lNd998wRJCQt16 == null || lNd998wRJCQt16.osx7Pl0E == null) {
            return;
        }
        sb2.append("Anchor");
        sb2.append(aAnYcst.name());
        sb2.append(": ['");
        String str = lNd998wRJCQt16.osx7Pl0E.oZ7qYn().yxejkub;
        if (str == null) {
            str = "#PARENT";
        }
        sb2.append(str);
        sb2.append("', '");
        sb2.append(lNd998wRJCQt16.osx7Pl0E.qLLw0g().name());
        sb2.append("', '");
        sb2.append(lNd998wRJCQt16.dUI84);
        sb2.append("'],\n");
    }

    public XbU7b oZ7qYn() {
        nxhfvpq.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
        if (n1vNRFSd != null) {
            this.aXYSYCVY = n1vNRFSd.z3luKc();
            this.eLbhX59K = this.eszJ2B0a.yiLiUsMh();
            this.zDWsfFRp = this.eszJ2B0a.fIz14cTt();
            this.ivfTYNl = this.eszJ2B0a.oyaOvpOs();
            rjljd6i(this.eszJ2B0a.uYRSwDm);
        }
        return this;
    }

    public void osx7Pl0E(String str, int i10, float f10) {
        if (this.rtsRj.containsKey(str)) {
            ((aeelj5.MY3jR) this.rtsRj.get(str)).rjljd6i(f10);
        } else {
            this.rtsRj.put(str, new aeelj5.MY3jR(str, i10, f10));
        }
    }

    public void rjljd6i(XbU7b xbU7b) {
        this.osx7Pl0E = xbU7b.osx7Pl0E;
        this.dUI84 = xbU7b.dUI84;
        this.oZ7qYn = xbU7b.oZ7qYn;
        this.rjljd6i = xbU7b.rjljd6i;
        this.zPJpxWz = xbU7b.zPJpxWz;
        this.qLLw0g = xbU7b.qLLw0g;
        this.q1ORKN = xbU7b.q1ORKN;
        this.uTIfLNK0 = xbU7b.uTIfLNK0;
        this.uYRSwDm = xbU7b.uYRSwDm;
        this.yxejkub = xbU7b.yxejkub;
        this.mTWLV = xbU7b.mTWLV;
        this.jAM6dcNA = xbU7b.jAM6dcNA;
        this.rtsRj.clear();
        for (aeelj5.MY3jR mY3jR : xbU7b.rtsRj.values()) {
            this.rtsRj.put(mY3jR.osx7Pl0E(), mY3jR.aXYSYCVY());
        }
    }

    public StringBuilder zDWsfFRp(StringBuilder sb2, boolean z10) {
        sb2.append("{\n");
        aXYSYCVY(sb2, SFConstants.LEFT, this.aXYSYCVY);
        aXYSYCVY(sb2, SFConstants.TOP, this.eLbhX59K);
        aXYSYCVY(sb2, SFConstants.RIGHT, this.zDWsfFRp);
        aXYSYCVY(sb2, "bottom", this.ivfTYNl);
        eszJ2B0a(sb2, "pivotX", this.osx7Pl0E);
        eszJ2B0a(sb2, "pivotY", this.dUI84);
        eszJ2B0a(sb2, "rotationX", this.oZ7qYn);
        eszJ2B0a(sb2, "rotationY", this.rjljd6i);
        eszJ2B0a(sb2, "rotationZ", this.zPJpxWz);
        eszJ2B0a(sb2, "translationX", this.qLLw0g);
        eszJ2B0a(sb2, "translationY", this.q1ORKN);
        eszJ2B0a(sb2, "translationZ", this.uTIfLNK0);
        eszJ2B0a(sb2, "scaleX", this.uYRSwDm);
        eszJ2B0a(sb2, "scaleY", this.yxejkub);
        eszJ2B0a(sb2, "alpha", this.mTWLV);
        aXYSYCVY(sb2, "visibility", this.jAM6dcNA);
        eszJ2B0a(sb2, "interpolatedPos", this.rJCQt16);
        if (this.eszJ2B0a != null) {
            for (nxhfvpq.LNd998w.AAnYcst aAnYcst : nxhfvpq.LNd998w.AAnYcst.values()) {
                ivfTYNl(sb2, aAnYcst);
            }
        }
        String str = dmEsJK.JjmLaugphWuNJUB;
        if (z10) {
            eszJ2B0a(sb2, str, n84TFkA9);
        }
        if (z10) {
            eszJ2B0a(sb2, str, n84TFkA9);
        }
        if (this.rtsRj.size() != 0) {
            sb2.append("custom : {\n");
            for (String str2 : this.rtsRj.keySet()) {
                aeelj5.MY3jR mY3jR = (aeelj5.MY3jR) this.rtsRj.get(str2);
                sb2.append(str2);
                sb2.append(": ");
                switch (mY3jR.oZ7qYn()) {
                    case 900:
                        sb2.append(mY3jR.ivfTYNl());
                        sb2.append(",\n");
                        break;
                    case 901:
                    case 905:
                        sb2.append(mY3jR.zDWsfFRp());
                        sb2.append(",\n");
                        break;
                    case 902:
                        sb2.append("'");
                        sb2.append(aeelj5.MY3jR.eszJ2B0a(mY3jR.ivfTYNl()));
                        sb2.append("',\n");
                        break;
                    case 903:
                        sb2.append("'");
                        sb2.append(mY3jR.dUI84());
                        sb2.append("',\n");
                        break;
                    case 904:
                        sb2.append("'");
                        sb2.append(mY3jR.eLbhX59K());
                        sb2.append("',\n");
                        break;
                }
            }
            sb2.append("}\n");
        }
        sb2.append("}\n");
        return sb2;
    }

    public XbU7b(XbU7b xbU7b) {
        this.eszJ2B0a = null;
        this.aXYSYCVY = 0;
        this.eLbhX59K = 0;
        this.zDWsfFRp = 0;
        this.ivfTYNl = 0;
        this.osx7Pl0E = Float.NaN;
        this.dUI84 = Float.NaN;
        this.oZ7qYn = Float.NaN;
        this.rjljd6i = Float.NaN;
        this.zPJpxWz = Float.NaN;
        this.qLLw0g = Float.NaN;
        this.q1ORKN = Float.NaN;
        this.uTIfLNK0 = Float.NaN;
        this.uYRSwDm = Float.NaN;
        this.yxejkub = Float.NaN;
        this.mTWLV = Float.NaN;
        this.rJCQt16 = Float.NaN;
        this.jAM6dcNA = 0;
        this.rtsRj = new HashMap();
        this.oyaOvpOs = null;
        this.eszJ2B0a = xbU7b.eszJ2B0a;
        this.aXYSYCVY = xbU7b.aXYSYCVY;
        this.eLbhX59K = xbU7b.eLbhX59K;
        this.zDWsfFRp = xbU7b.zDWsfFRp;
        this.ivfTYNl = xbU7b.ivfTYNl;
        rjljd6i(xbU7b);
    }
}
