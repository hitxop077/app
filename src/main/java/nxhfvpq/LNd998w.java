package nxhfvpq;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import rygu31.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public int aXYSYCVY;
    public boolean eLbhX59K;
    public final AAnYcst ivfTYNl;
    public LNd998w osx7Pl0E;
    public olb60wb.HicDZW rjljd6i;
    public final N1vNRFSd zDWsfFRp;
    public HashSet eszJ2B0a = null;
    public int dUI84 = 0;
    public int oZ7qYn = Integer.MIN_VALUE;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[AAnYcst.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[AAnYcst.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[AAnYcst.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[AAnYcst.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[AAnYcst.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[AAnYcst.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[AAnYcst.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[AAnYcst.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[AAnYcst.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public LNd998w(N1vNRFSd n1vNRFSd, AAnYcst aAnYcst) {
        this.zDWsfFRp = n1vNRFSd;
        this.ivfTYNl = aAnYcst;
    }

    public boolean aXYSYCVY(LNd998w lNd998w, int i10, int i11, boolean z10) {
        if (lNd998w == null) {
            rJCQt16();
            return true;
        }
        if (!z10 && !mTWLV(lNd998w)) {
            return false;
        }
        this.osx7Pl0E = lNd998w;
        if (lNd998w.eszJ2B0a == null) {
            lNd998w.eszJ2B0a = new HashSet();
        }
        HashSet hashSet = this.osx7Pl0E.eszJ2B0a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.dUI84 = i10;
        this.oZ7qYn = i11;
        return true;
    }

    public final LNd998w dUI84() {
        switch (MY3jR.eszJ2B0a[this.ivfTYNl.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.zDWsfFRp.rrOpSI;
            case 3:
                return this.zDWsfFRp.sVizei;
            case 4:
                return this.zDWsfFRp.hOK23P5;
            case 5:
                return this.zDWsfFRp.m7KrVcu;
            default:
                throw new AssertionError(this.ivfTYNl.name());
        }
    }

    public void eLbhX59K(int i10, ArrayList arrayList, U080F u080f) {
        HashSet hashSet = this.eszJ2B0a;
        if (hashSet != null) {
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                rygu31.HicDZW.eszJ2B0a(((LNd998w) it2.next()).zDWsfFRp, i10, arrayList, u080f);
            }
        }
    }

    public boolean eszJ2B0a(LNd998w lNd998w, int i10) {
        return aXYSYCVY(lNd998w, i10, Integer.MIN_VALUE, false);
    }

    public int ivfTYNl() {
        if (this.eLbhX59K) {
            return this.aXYSYCVY;
        }
        return 0;
    }

    public void jAM6dcNA() {
        this.eLbhX59K = false;
        this.aXYSYCVY = 0;
    }

    public boolean mTWLV(LNd998w lNd998w) {
        if (lNd998w == null) {
            return false;
        }
        AAnYcst aAnYcstQLLw0g = lNd998w.qLLw0g();
        AAnYcst aAnYcst = this.ivfTYNl;
        if (aAnYcstQLLw0g == aAnYcst) {
            return aAnYcst != AAnYcst.BASELINE || (lNd998w.oZ7qYn().dhljW() && oZ7qYn().dhljW());
        }
        switch (MY3jR.eszJ2B0a[aAnYcst.ordinal()]) {
            case 1:
                return (aAnYcstQLLw0g == AAnYcst.BASELINE || aAnYcstQLLw0g == AAnYcst.CENTER_X || aAnYcstQLLw0g == AAnYcst.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z10 = aAnYcstQLLw0g == AAnYcst.LEFT || aAnYcstQLLw0g == AAnYcst.RIGHT;
                if (lNd998w.oZ7qYn() instanceof GU39Hcg) {
                    return z10 || aAnYcstQLLw0g == AAnYcst.CENTER_X;
                }
                return z10;
            case 4:
            case 5:
                boolean z11 = aAnYcstQLLw0g == AAnYcst.TOP || aAnYcstQLLw0g == AAnYcst.BOTTOM;
                if (lNd998w.oZ7qYn() instanceof GU39Hcg) {
                    return z11 || aAnYcstQLLw0g == AAnYcst.CENTER_Y;
                }
                return z11;
            case 6:
                return (aAnYcstQLLw0g == AAnYcst.LEFT || aAnYcstQLLw0g == AAnYcst.RIGHT) ? false : true;
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.ivfTYNl.name());
        }
    }

    public void n84TFkA9(int i10) {
        if (yxejkub()) {
            this.oZ7qYn = i10;
        }
    }

    public N1vNRFSd oZ7qYn() {
        return this.zDWsfFRp;
    }

    public int osx7Pl0E() {
        LNd998w lNd998w;
        if (this.zDWsfFRp.wZvYQ() == 8) {
            return 0;
        }
        return (this.oZ7qYn == Integer.MIN_VALUE || (lNd998w = this.osx7Pl0E) == null || lNd998w.zDWsfFRp.wZvYQ() != 8) ? this.dUI84 : this.oZ7qYn;
    }

    public void oyaOvpOs(int i10) {
        this.aXYSYCVY = i10;
        this.eLbhX59K = true;
    }

    public boolean q1ORKN() {
        HashSet hashSet = this.eszJ2B0a;
        if (hashSet == null) {
            return false;
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            if (((LNd998w) it2.next()).dUI84().yxejkub()) {
                return true;
            }
        }
        return false;
    }

    public AAnYcst qLLw0g() {
        return this.ivfTYNl;
    }

    public void rJCQt16() {
        HashSet hashSet;
        LNd998w lNd998w = this.osx7Pl0E;
        if (lNd998w != null && (hashSet = lNd998w.eszJ2B0a) != null) {
            hashSet.remove(this);
            if (this.osx7Pl0E.eszJ2B0a.size() == 0) {
                this.osx7Pl0E.eszJ2B0a = null;
            }
        }
        this.eszJ2B0a = null;
        this.osx7Pl0E = null;
        this.dUI84 = 0;
        this.oZ7qYn = Integer.MIN_VALUE;
        this.eLbhX59K = false;
        this.aXYSYCVY = 0;
    }

    public olb60wb.HicDZW rjljd6i() {
        return this.rjljd6i;
    }

    public void rtsRj(olb60wb.RFQ3AA8 rfq3aa8) {
        olb60wb.HicDZW hicDZW = this.rjljd6i;
        if (hicDZW == null) {
            this.rjljd6i = new olb60wb.HicDZW(olb60wb.HicDZW.MY3jR.UNRESTRICTED, null);
        } else {
            hicDZW.rjljd6i();
        }
    }

    public String toString() {
        return this.zDWsfFRp.bsO5Vo() + p497q7.SFMiYa.COLON + this.ivfTYNl.toString();
    }

    public boolean uTIfLNK0() {
        HashSet hashSet = this.eszJ2B0a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean uYRSwDm() {
        return this.eLbhX59K;
    }

    public boolean yxejkub() {
        return this.osx7Pl0E != null;
    }

    public HashSet zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public LNd998w zPJpxWz() {
        return this.osx7Pl0E;
    }
}
