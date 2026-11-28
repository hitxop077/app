package vdb0zgj;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst {
    public int aXYSYCVY;
    public Object dUI84;
    public int eLbhX59K;
    public final int eszJ2B0a;
    public int ivfTYNl;
    public boolean oZ7qYn;
    public String osx7Pl0E;
    public float zDWsfFRp;
    public static final Object rjljd6i = new Object();
    public static final Object zPJpxWz = new Object();
    public static final Object qLLw0g = new Object();
    public static final Object q1ORKN = new Object();
    public static final Object uTIfLNK0 = new Object();
    public static final Object uYRSwDm = new Object();

    public AAnYcst() {
        this.eszJ2B0a = -2;
        this.aXYSYCVY = 0;
        this.eLbhX59K = IntCompanionObject.MAX_VALUE;
        this.zDWsfFRp = 1.0f;
        this.ivfTYNl = 0;
        this.osx7Pl0E = null;
        this.dUI84 = zPJpxWz;
        this.oZ7qYn = false;
    }

    public static AAnYcst aXYSYCVY(Object obj) {
        AAnYcst aAnYcst = new AAnYcst(rjljd6i);
        aAnYcst.oZ7qYn(obj);
        return aAnYcst;
    }

    public static AAnYcst eLbhX59K() {
        return new AAnYcst(q1ORKN);
    }

    public static AAnYcst eszJ2B0a(int i10) {
        AAnYcst aAnYcst = new AAnYcst(rjljd6i);
        aAnYcst.dUI84(i10);
        return aAnYcst;
    }

    public static AAnYcst ivfTYNl() {
        return new AAnYcst(zPJpxWz);
    }

    public static AAnYcst zDWsfFRp(Object obj) {
        AAnYcst aAnYcst = new AAnYcst();
        aAnYcst.uYRSwDm(obj);
        return aAnYcst;
    }

    public AAnYcst dUI84(int i10) {
        this.dUI84 = null;
        this.ivfTYNl = i10;
        return this;
    }

    public AAnYcst oZ7qYn(Object obj) {
        this.dUI84 = obj;
        if (obj instanceof Integer) {
            this.ivfTYNl = ((Integer) obj).intValue();
            this.dUI84 = null;
        }
        return this;
    }

    public void osx7Pl0E(N1vNRFSd n1vNRFSd, nxhfvpq.N1vNRFSd n1vNRFSd2, int i10) {
        String str = this.osx7Pl0E;
        if (str != null) {
            n1vNRFSd2.o2Yc6s8(str);
        }
        int i11 = 2;
        if (i10 == 0) {
            if (this.oZ7qYn) {
                n1vNRFSd2.rxiMtKDl(nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT);
                Object obj = this.dUI84;
                if (obj == zPJpxWz) {
                    i11 = 1;
                } else if (obj != uTIfLNK0) {
                    i11 = 0;
                }
                n1vNRFSd2.jQ1un5PA(i11, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
                return;
            }
            int i12 = this.aXYSYCVY;
            if (i12 > 0) {
                n1vNRFSd2.e0iijGfH(i12);
            }
            int i13 = this.eLbhX59K;
            if (i13 < Integer.MAX_VALUE) {
                n1vNRFSd2.g6RGH0(i13);
            }
            Object obj2 = this.dUI84;
            if (obj2 == zPJpxWz) {
                n1vNRFSd2.rxiMtKDl(nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT);
                return;
            }
            if (obj2 == q1ORKN) {
                n1vNRFSd2.rxiMtKDl(nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT);
                return;
            } else {
                if (obj2 == null) {
                    n1vNRFSd2.rxiMtKDl(nxhfvpq.N1vNRFSd.AAnYcst.FIXED);
                    n1vNRFSd2.tF6en9aP(this.ivfTYNl);
                    return;
                }
                return;
            }
        }
        if (this.oZ7qYn) {
            n1vNRFSd2.iQJlO(nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT);
            Object obj3 = this.dUI84;
            if (obj3 == zPJpxWz) {
                i11 = 1;
            } else if (obj3 != uTIfLNK0) {
                i11 = 0;
            }
            n1vNRFSd2.pe41HzYS(i11, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
            return;
        }
        int i14 = this.aXYSYCVY;
        if (i14 > 0) {
            n1vNRFSd2.fDw2PHn(i14);
        }
        int i15 = this.eLbhX59K;
        if (i15 < Integer.MAX_VALUE) {
            n1vNRFSd2.wzitIAJ8(i15);
        }
        Object obj4 = this.dUI84;
        if (obj4 == zPJpxWz) {
            n1vNRFSd2.iQJlO(nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT);
            return;
        }
        if (obj4 == q1ORKN) {
            n1vNRFSd2.iQJlO(nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT);
        } else if (obj4 == null) {
            n1vNRFSd2.iQJlO(nxhfvpq.N1vNRFSd.AAnYcst.FIXED);
            n1vNRFSd2.tV9jQB5(this.ivfTYNl);
        }
    }

    public AAnYcst q1ORKN(int i10) {
        if (i10 >= 0) {
            this.aXYSYCVY = i10;
        }
        return this;
    }

    public AAnYcst qLLw0g(Object obj) {
        Object obj2 = zPJpxWz;
        if (obj == obj2 && this.oZ7qYn) {
            this.dUI84 = obj2;
            this.eLbhX59K = IntCompanionObject.MAX_VALUE;
        }
        return this;
    }

    public int rjljd6i() {
        return this.ivfTYNl;
    }

    public AAnYcst uTIfLNK0(Object obj) {
        if (obj == zPJpxWz) {
            this.aXYSYCVY = -2;
        }
        return this;
    }

    public AAnYcst uYRSwDm(Object obj) {
        this.dUI84 = obj;
        this.oZ7qYn = true;
        return this;
    }

    public AAnYcst zPJpxWz(int i10) {
        if (this.eLbhX59K >= 0) {
            this.eLbhX59K = i10;
        }
        return this;
    }

    public AAnYcst(Object obj) {
        this.eszJ2B0a = -2;
        this.aXYSYCVY = 0;
        this.eLbhX59K = IntCompanionObject.MAX_VALUE;
        this.zDWsfFRp = 1.0f;
        this.ivfTYNl = 0;
        this.osx7Pl0E = null;
        this.oZ7qYn = false;
        this.dUI84 = obj;
    }
}
