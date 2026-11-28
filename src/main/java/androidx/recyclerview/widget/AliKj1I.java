package androidx.recyclerview.widget;

import androidx.collection.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AliKj1I {
    public final ZQB7k eszJ2B0a = new ZQB7k();
    public final androidx.collection.Jg4Z0Io9 aXYSYCVY = new androidx.collection.Jg4Z0Io9();

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY(RecyclerView.GMtmhHQ gMtmhHQ);

        void eLbhX59K(RecyclerView.GMtmhHQ gMtmhHQ, RecyclerView.VVpVRy.AAnYcst aAnYcst, RecyclerView.VVpVRy.AAnYcst aAnYcst2);

        void eszJ2B0a(RecyclerView.GMtmhHQ gMtmhHQ, RecyclerView.VVpVRy.AAnYcst aAnYcst, RecyclerView.VVpVRy.AAnYcst aAnYcst2);

        void zDWsfFRp(RecyclerView.GMtmhHQ gMtmhHQ, RecyclerView.VVpVRy.AAnYcst aAnYcst, RecyclerView.VVpVRy.AAnYcst aAnYcst2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static wodoxfe.XbU7b zDWsfFRp = new wodoxfe.W7Cnq5(20);
        public RecyclerView.VVpVRy.AAnYcst aXYSYCVY;
        public RecyclerView.VVpVRy.AAnYcst eLbhX59K;
        public int eszJ2B0a;

        public static MY3jR aXYSYCVY() {
            MY3jR mY3jR = (MY3jR) zDWsfFRp.acquire();
            return mY3jR == null ? new MY3jR() : mY3jR;
        }

        public static void eLbhX59K(MY3jR mY3jR) {
            mY3jR.eszJ2B0a = 0;
            mY3jR.aXYSYCVY = null;
            mY3jR.eLbhX59K = null;
            zDWsfFRp.eszJ2B0a(mY3jR);
        }

        public static void eszJ2B0a() {
            while (zDWsfFRp.acquire() != null) {
            }
        }
    }

    public void aXYSYCVY(RecyclerView.GMtmhHQ gMtmhHQ) {
        MY3jR mY3jRAXYSYCVY = (MY3jR) this.eszJ2B0a.get(gMtmhHQ);
        if (mY3jRAXYSYCVY == null) {
            mY3jRAXYSYCVY = MY3jR.aXYSYCVY();
            this.eszJ2B0a.put(gMtmhHQ, mY3jRAXYSYCVY);
        }
        mY3jRAXYSYCVY.eszJ2B0a |= 1;
    }

    public RecyclerView.GMtmhHQ dUI84(long j10) {
        return (RecyclerView.GMtmhHQ) this.aXYSYCVY.zDWsfFRp(j10);
    }

    public void eLbhX59K(long j10, RecyclerView.GMtmhHQ gMtmhHQ) {
        this.aXYSYCVY.rjljd6i(j10, gMtmhHQ);
    }

    public void eszJ2B0a(RecyclerView.GMtmhHQ gMtmhHQ, RecyclerView.VVpVRy.AAnYcst aAnYcst) {
        MY3jR mY3jRAXYSYCVY = (MY3jR) this.eszJ2B0a.get(gMtmhHQ);
        if (mY3jRAXYSYCVY == null) {
            mY3jRAXYSYCVY = MY3jR.aXYSYCVY();
            this.eszJ2B0a.put(gMtmhHQ, mY3jRAXYSYCVY);
        }
        mY3jRAXYSYCVY.eszJ2B0a |= 2;
        mY3jRAXYSYCVY.aXYSYCVY = aAnYcst;
    }

    public void ivfTYNl(RecyclerView.GMtmhHQ gMtmhHQ, RecyclerView.VVpVRy.AAnYcst aAnYcst) {
        MY3jR mY3jRAXYSYCVY = (MY3jR) this.eszJ2B0a.get(gMtmhHQ);
        if (mY3jRAXYSYCVY == null) {
            mY3jRAXYSYCVY = MY3jR.aXYSYCVY();
            this.eszJ2B0a.put(gMtmhHQ, mY3jRAXYSYCVY);
        }
        mY3jRAXYSYCVY.aXYSYCVY = aAnYcst;
        mY3jRAXYSYCVY.eszJ2B0a |= 4;
    }

    public void mTWLV(RecyclerView.GMtmhHQ gMtmhHQ) {
        MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get(gMtmhHQ);
        if (mY3jR == null) {
            return;
        }
        mY3jR.eszJ2B0a &= -2;
    }

    public boolean oZ7qYn(RecyclerView.GMtmhHQ gMtmhHQ) {
        MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get(gMtmhHQ);
        return (mY3jR == null || (mY3jR.eszJ2B0a & 1) == 0) ? false : true;
    }

    public void osx7Pl0E() {
        this.eszJ2B0a.clear();
        this.aXYSYCVY.eszJ2B0a();
    }

    public final RecyclerView.VVpVRy.AAnYcst q1ORKN(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        MY3jR mY3jR;
        RecyclerView.VVpVRy.AAnYcst aAnYcst;
        int iOZ7qYn = this.eszJ2B0a.oZ7qYn(gMtmhHQ);
        if (iOZ7qYn >= 0 && (mY3jR = (MY3jR) this.eszJ2B0a.uYRSwDm(iOZ7qYn)) != null) {
            int i11 = mY3jR.eszJ2B0a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                mY3jR.eszJ2B0a = i12;
                if (i10 == 4) {
                    aAnYcst = mY3jR.aXYSYCVY;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    aAnYcst = mY3jR.eLbhX59K;
                }
                if ((i12 & 12) == 0) {
                    this.eszJ2B0a.q1ORKN(iOZ7qYn);
                    MY3jR.eLbhX59K(mY3jR);
                }
                return aAnYcst;
            }
        }
        return null;
    }

    public void qLLw0g(RecyclerView.GMtmhHQ gMtmhHQ) {
        mTWLV(gMtmhHQ);
    }

    public void rJCQt16(RecyclerView.GMtmhHQ gMtmhHQ) {
        for (int iMTWLV = this.aXYSYCVY.mTWLV() - 1; iMTWLV >= 0; iMTWLV--) {
            if (gMtmhHQ == this.aXYSYCVY.rJCQt16(iMTWLV)) {
                this.aXYSYCVY.uYRSwDm(iMTWLV);
                break;
            }
        }
        MY3jR mY3jR = (MY3jR) this.eszJ2B0a.remove(gMtmhHQ);
        if (mY3jR != null) {
            MY3jR.eLbhX59K(mY3jR);
        }
    }

    public boolean rjljd6i(RecyclerView.GMtmhHQ gMtmhHQ) {
        MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get(gMtmhHQ);
        return (mY3jR == null || (mY3jR.eszJ2B0a & 4) == 0) ? false : true;
    }

    public RecyclerView.VVpVRy.AAnYcst uTIfLNK0(RecyclerView.GMtmhHQ gMtmhHQ) {
        return q1ORKN(gMtmhHQ, 8);
    }

    public RecyclerView.VVpVRy.AAnYcst uYRSwDm(RecyclerView.GMtmhHQ gMtmhHQ) {
        return q1ORKN(gMtmhHQ, 4);
    }

    public void yxejkub(AAnYcst aAnYcst) {
        for (int size = this.eszJ2B0a.size() - 1; size >= 0; size--) {
            RecyclerView.GMtmhHQ gMtmhHQ = (RecyclerView.GMtmhHQ) this.eszJ2B0a.zPJpxWz(size);
            MY3jR mY3jR = (MY3jR) this.eszJ2B0a.q1ORKN(size);
            int i10 = mY3jR.eszJ2B0a;
            if ((i10 & 3) == 3) {
                aAnYcst.aXYSYCVY(gMtmhHQ);
            } else if ((i10 & 1) != 0) {
                RecyclerView.VVpVRy.AAnYcst aAnYcst2 = mY3jR.aXYSYCVY;
                if (aAnYcst2 == null) {
                    aAnYcst.aXYSYCVY(gMtmhHQ);
                } else {
                    aAnYcst.eLbhX59K(gMtmhHQ, aAnYcst2, mY3jR.eLbhX59K);
                }
            } else if ((i10 & 14) == 14) {
                aAnYcst.eszJ2B0a(gMtmhHQ, mY3jR.aXYSYCVY, mY3jR.eLbhX59K);
            } else if ((i10 & 12) == 12) {
                aAnYcst.zDWsfFRp(gMtmhHQ, mY3jR.aXYSYCVY, mY3jR.eLbhX59K);
            } else if ((i10 & 4) != 0) {
                aAnYcst.eLbhX59K(gMtmhHQ, mY3jR.aXYSYCVY, null);
            } else if ((i10 & 8) != 0) {
                aAnYcst.eszJ2B0a(gMtmhHQ, mY3jR.aXYSYCVY, mY3jR.eLbhX59K);
            }
            MY3jR.eLbhX59K(mY3jR);
        }
    }

    public void zDWsfFRp(RecyclerView.GMtmhHQ gMtmhHQ, RecyclerView.VVpVRy.AAnYcst aAnYcst) {
        MY3jR mY3jRAXYSYCVY = (MY3jR) this.eszJ2B0a.get(gMtmhHQ);
        if (mY3jRAXYSYCVY == null) {
            mY3jRAXYSYCVY = MY3jR.aXYSYCVY();
            this.eszJ2B0a.put(gMtmhHQ, mY3jRAXYSYCVY);
        }
        mY3jRAXYSYCVY.eLbhX59K = aAnYcst;
        mY3jRAXYSYCVY.eszJ2B0a |= 8;
    }

    public void zPJpxWz() {
        MY3jR.eszJ2B0a();
    }
}
