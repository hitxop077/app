package qj7xas;

import hkpzcs0s.JQAVH;
import java.util.List;
import java.util.Locale;
import ue0wz.Lx1jI;
import ue0wz.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd {
    public final com.airbnb.lottie.HicDZW aXYSYCVY;
    public final boolean bsO5Vo;
    public final JQAVH c1pvtY;
    public final String dUI84;
    public final gvghbx0k.GU39Hcg eImdmIyv;
    public final String eLbhX59K;
    public final List eszJ2B0a;
    public final MY3jR ivfTYNl;
    public final Lx1jI jAM6dcNA;
    public final float mTWLV;
    public final AAnYcst n84TFkA9;
    public final List oZ7qYn;
    public final long osx7Pl0E;
    public final List oyaOvpOs;
    public final int q1ORKN;
    public final int qLLw0g;
    public final ue0wz.JQAVH rJCQt16;
    public final SFMiYa rjljd6i;
    public final ue0wz.AAnYcst rtsRj;
    public final gvghbx0k.MY3jR sMxPLer;
    public final float uTIfLNK0;
    public final float uYRSwDm;
    public final float yxejkub;
    public final long zDWsfFRp;
    public final int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public N1vNRFSd(List list, com.airbnb.lottie.HicDZW hicDZW, String str, long j10, MY3jR mY3jR, long j11, String str2, List list2, SFMiYa sFMiYa, int i10, int i11, int i12, float f10, float f11, float f12, float f13, ue0wz.JQAVH jqavh, Lx1jI lx1jI, List list3, AAnYcst aAnYcst, ue0wz.AAnYcst aAnYcst2, boolean z10, gvghbx0k.MY3jR mY3jR2, JQAVH jqavh2, gvghbx0k.GU39Hcg gU39Hcg) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = hicDZW;
        this.eLbhX59K = str;
        this.zDWsfFRp = j10;
        this.ivfTYNl = mY3jR;
        this.osx7Pl0E = j11;
        this.dUI84 = str2;
        this.oZ7qYn = list2;
        this.rjljd6i = sFMiYa;
        this.zPJpxWz = i10;
        this.qLLw0g = i11;
        this.q1ORKN = i12;
        this.uTIfLNK0 = f10;
        this.uYRSwDm = f11;
        this.yxejkub = f12;
        this.mTWLV = f13;
        this.rJCQt16 = jqavh;
        this.jAM6dcNA = lx1jI;
        this.oyaOvpOs = list3;
        this.n84TFkA9 = aAnYcst;
        this.rtsRj = aAnYcst2;
        this.bsO5Vo = z10;
        this.sMxPLer = mY3jR2;
        this.c1pvtY = jqavh2;
        this.eImdmIyv = gU39Hcg;
    }

    public gvghbx0k.MY3jR aXYSYCVY() {
        return this.sMxPLer;
    }

    public ue0wz.AAnYcst bsO5Vo() {
        return this.rtsRj;
    }

    public SFMiYa c1pvtY() {
        return this.rjljd6i;
    }

    public MY3jR dUI84() {
        return this.ivfTYNl;
    }

    public boolean eImdmIyv() {
        return this.bsO5Vo;
    }

    public com.airbnb.lottie.HicDZW eLbhX59K() {
        return this.aXYSYCVY;
    }

    public gvghbx0k.GU39Hcg eszJ2B0a() {
        return this.eImdmIyv;
    }

    public long ivfTYNl() {
        return this.zDWsfFRp;
    }

    public int jAM6dcNA() {
        return this.zPJpxWz;
    }

    public String mK94T(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(zPJpxWz());
        sb2.append("\n");
        N1vNRFSd n1vNRFSdBsO5Vo = this.aXYSYCVY.bsO5Vo(qLLw0g());
        if (n1vNRFSdBsO5Vo != null) {
            sb2.append("\t\tParents: ");
            sb2.append(n1vNRFSdBsO5Vo.zPJpxWz());
            N1vNRFSd n1vNRFSdBsO5Vo2 = this.aXYSYCVY.bsO5Vo(n1vNRFSdBsO5Vo.qLLw0g());
            while (n1vNRFSdBsO5Vo2 != null) {
                sb2.append("->");
                sb2.append(n1vNRFSdBsO5Vo2.zPJpxWz());
                n1vNRFSdBsO5Vo2 = this.aXYSYCVY.bsO5Vo(n1vNRFSdBsO5Vo2.qLLw0g());
            }
            sb2.append(str);
            sb2.append("\n");
        }
        if (!oZ7qYn().isEmpty()) {
            sb2.append(str);
            sb2.append("\tMasks: ");
            sb2.append(oZ7qYn().size());
            sb2.append("\n");
        }
        if (jAM6dcNA() != 0 && rJCQt16() != 0) {
            sb2.append(str);
            sb2.append("\tBackground: ");
            sb2.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(jAM6dcNA()), Integer.valueOf(rJCQt16()), Integer.valueOf(mTWLV())));
        }
        if (!this.eszJ2B0a.isEmpty()) {
            sb2.append(str);
            sb2.append("\tShapes:\n");
            for (Object obj : this.eszJ2B0a) {
                sb2.append(str);
                sb2.append("\t\t");
                sb2.append(obj);
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }

    public int mTWLV() {
        return this.q1ORKN;
    }

    public Lx1jI n84TFkA9() {
        return this.jAM6dcNA;
    }

    public List oZ7qYn() {
        return this.oZ7qYn;
    }

    public List osx7Pl0E() {
        return this.oyaOvpOs;
    }

    public ue0wz.JQAVH oyaOvpOs() {
        return this.rJCQt16;
    }

    public float q1ORKN() {
        return this.mTWLV;
    }

    public long qLLw0g() {
        return this.osx7Pl0E;
    }

    public int rJCQt16() {
        return this.qLLw0g;
    }

    public AAnYcst rjljd6i() {
        return this.n84TFkA9;
    }

    public float rtsRj() {
        return this.uYRSwDm / this.aXYSYCVY.ivfTYNl();
    }

    public float sMxPLer() {
        return this.uTIfLNK0;
    }

    public String toString() {
        return mK94T("");
    }

    public float uTIfLNK0() {
        return this.yxejkub;
    }

    public String uYRSwDm() {
        return this.dUI84;
    }

    public List yxejkub() {
        return this.eszJ2B0a;
    }

    public JQAVH zDWsfFRp() {
        return this.c1pvtY;
    }

    public String zPJpxWz() {
        return this.eLbhX59K;
    }
}
