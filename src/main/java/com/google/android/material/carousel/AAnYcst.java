package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final List aXYSYCVY;
    public final int eLbhX59K;
    public final float eszJ2B0a;
    public final int zDWsfFRp;

    /* JADX INFO: renamed from: com.google.android.material.carousel.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0851AAnYcst {
        public final float aXYSYCVY;
        public final float eszJ2B0a;
        public RFQ3AA8 ivfTYNl;
        public RFQ3AA8 zDWsfFRp;
        public final List eLbhX59K = new ArrayList();
        public int osx7Pl0E = -1;
        public int dUI84 = -1;
        public float oZ7qYn = 0.0f;
        public int rjljd6i = -1;

        public C0851AAnYcst(float f10, float f11) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
        }

        public static float zPJpxWz(float f10, float f11, int i10, int i11) {
            return (f10 - (i10 * f11)) + (i11 * f11);
        }

        public C0851AAnYcst aXYSYCVY(float f10, float f11, float f12) {
            return eLbhX59K(f10, f11, f12, false);
        }

        public C0851AAnYcst dUI84(float f10, float f11, float f12, int i10) {
            return oZ7qYn(f10, f11, f12, i10, false);
        }

        public C0851AAnYcst eLbhX59K(float f10, float f11, float f12, boolean z10) {
            return zDWsfFRp(f10, f11, f12, z10, false);
        }

        public C0851AAnYcst eszJ2B0a(float f10, float f11, float f12) {
            return zDWsfFRp(f10, f11, f12, false, true);
        }

        public C0851AAnYcst ivfTYNl(float f10, float f11, float f12, boolean z10, boolean z11, float f13) {
            return osx7Pl0E(f10, f11, f12, z10, z11, f13, 0.0f, 0.0f);
        }

        public C0851AAnYcst oZ7qYn(float f10, float f11, float f12, int i10, boolean z10) {
            if (i10 > 0 && f12 > 0.0f) {
                for (int i11 = 0; i11 < i10; i11++) {
                    eLbhX59K((i11 * f12) + f10, f11, f12, z10);
                }
            }
            return this;
        }

        public C0851AAnYcst osx7Pl0E(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14, float f15) {
            if (f12 <= 0.0f) {
                return this;
            }
            if (z11) {
                if (z10) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i10 = this.rjljd6i;
                if (i10 != -1 && i10 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.rjljd6i = this.eLbhX59K.size();
            }
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(Float.MIN_VALUE, f10, f11, f12, z11, f13, f14, f15);
            if (z10) {
                if (this.zDWsfFRp == null) {
                    this.zDWsfFRp = rfq3aa8;
                    this.osx7Pl0E = this.eLbhX59K.size();
                }
                if (this.dUI84 != -1 && this.eLbhX59K.size() - this.dUI84 > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 != this.zDWsfFRp.zDWsfFRp) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.ivfTYNl = rfq3aa8;
                this.dUI84 = this.eLbhX59K.size();
            } else {
                if (this.zDWsfFRp == null && rfq3aa8.zDWsfFRp < this.oZ7qYn) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.ivfTYNl != null && rfq3aa8.zDWsfFRp > this.oZ7qYn) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.oZ7qYn = rfq3aa8.zDWsfFRp;
            this.eLbhX59K.add(rfq3aa8);
            return this;
        }

        public AAnYcst rjljd6i() {
            if (this.zDWsfFRp == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.eLbhX59K.size(); i10++) {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.eLbhX59K.get(i10);
                arrayList.add(new RFQ3AA8(zPJpxWz(this.zDWsfFRp.aXYSYCVY, this.eszJ2B0a, this.osx7Pl0E, i10), rfq3aa8.aXYSYCVY, rfq3aa8.eLbhX59K, rfq3aa8.zDWsfFRp, rfq3aa8.ivfTYNl, rfq3aa8.osx7Pl0E, rfq3aa8.dUI84, rfq3aa8.oZ7qYn));
            }
            return new AAnYcst(this.eszJ2B0a, arrayList, this.osx7Pl0E, this.dUI84);
        }

        public C0851AAnYcst zDWsfFRp(float f10, float f11, float f12, boolean z10, boolean z11) {
            float fAbs;
            float f13 = f12 / 2.0f;
            float f14 = f10 - f13;
            float f15 = f13 + f10;
            float f16 = this.aXYSYCVY;
            if (f15 > f16) {
                fAbs = Math.abs(f15 - Math.max(f15 - f12, f16));
            } else {
                fAbs = 0.0f;
                if (f14 < 0.0f) {
                    fAbs = Math.abs(f14 - Math.min(f14 + f12, 0.0f));
                }
            }
            return ivfTYNl(f10, f11, f12, z10, z11, fAbs);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final float aXYSYCVY;
        public final float dUI84;
        public final float eLbhX59K;
        public final float eszJ2B0a;
        public final boolean ivfTYNl;
        public final float oZ7qYn;
        public final float osx7Pl0E;
        public final float zDWsfFRp;

        public RFQ3AA8(float f10, float f11, float f12, float f13) {
            this(f10, f11, f12, f13, false, 0.0f, 0.0f, 0.0f);
        }

        public static RFQ3AA8 eszJ2B0a(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9, float f10) {
            return new RFQ3AA8(dkax3h0.MY3jR.eszJ2B0a(rfq3aa8.eszJ2B0a, rfq3aa9.eszJ2B0a, f10), dkax3h0.MY3jR.eszJ2B0a(rfq3aa8.aXYSYCVY, rfq3aa9.aXYSYCVY, f10), dkax3h0.MY3jR.eszJ2B0a(rfq3aa8.eLbhX59K, rfq3aa9.eLbhX59K, f10), dkax3h0.MY3jR.eszJ2B0a(rfq3aa8.zDWsfFRp, rfq3aa9.zDWsfFRp, f10));
        }

        public RFQ3AA8(float f10, float f11, float f12, float f13, boolean z10, float f14, float f15, float f16) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
            this.eLbhX59K = f12;
            this.zDWsfFRp = f13;
            this.ivfTYNl = z10;
            this.osx7Pl0E = f14;
            this.dUI84 = f15;
            this.oZ7qYn = f16;
        }
    }

    public static AAnYcst uTIfLNK0(AAnYcst aAnYcst, AAnYcst aAnYcst2, float f10) {
        if (aAnYcst.osx7Pl0E() != aAnYcst2.osx7Pl0E()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List listDUI84 = aAnYcst.dUI84();
        List listDUI85 = aAnYcst2.dUI84();
        if (listDUI84.size() != listDUI85.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < aAnYcst.dUI84().size(); i10++) {
            arrayList.add(RFQ3AA8.eszJ2B0a((RFQ3AA8) listDUI84.get(i10), (RFQ3AA8) listDUI85.get(i10), f10));
        }
        return new AAnYcst(aAnYcst.osx7Pl0E(), arrayList, dkax3h0.MY3jR.eLbhX59K(aAnYcst.aXYSYCVY(), aAnYcst2.aXYSYCVY(), f10), dkax3h0.MY3jR.eLbhX59K(aAnYcst.rjljd6i(), aAnYcst2.rjljd6i(), f10));
    }

    public static AAnYcst uYRSwDm(AAnYcst aAnYcst, float f10) {
        C0851AAnYcst c0851AAnYcst = new C0851AAnYcst(aAnYcst.osx7Pl0E(), f10);
        float f11 = (f10 - aAnYcst.zPJpxWz().aXYSYCVY) - (aAnYcst.zPJpxWz().zDWsfFRp / 2.0f);
        int size = aAnYcst.dUI84().size() - 1;
        while (size >= 0) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) aAnYcst.dUI84().get(size);
            c0851AAnYcst.zDWsfFRp((rfq3aa8.zDWsfFRp / 2.0f) + f11, rfq3aa8.eLbhX59K, rfq3aa8.zDWsfFRp, size >= aAnYcst.aXYSYCVY() && size <= aAnYcst.rjljd6i(), rfq3aa8.ivfTYNl);
            f11 += rfq3aa8.zDWsfFRp;
            size--;
        }
        return c0851AAnYcst.rjljd6i();
    }

    public int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public List dUI84() {
        return this.aXYSYCVY;
    }

    public RFQ3AA8 eLbhX59K() {
        return (RFQ3AA8) this.aXYSYCVY.get(0);
    }

    public RFQ3AA8 eszJ2B0a() {
        return (RFQ3AA8) this.aXYSYCVY.get(this.eLbhX59K);
    }

    public List ivfTYNl() {
        return this.aXYSYCVY.subList(this.eLbhX59K, this.zDWsfFRp + 1);
    }

    public RFQ3AA8 oZ7qYn() {
        return (RFQ3AA8) this.aXYSYCVY.get(this.zDWsfFRp);
    }

    public float osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public int q1ORKN() {
        Iterator it2 = this.aXYSYCVY.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            if (((RFQ3AA8) it2.next()).ivfTYNl) {
                i10++;
            }
        }
        return this.aXYSYCVY.size() - i10;
    }

    public RFQ3AA8 qLLw0g() {
        for (int size = this.aXYSYCVY.size() - 1; size >= 0; size--) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.aXYSYCVY.get(size);
            if (!rfq3aa8.ivfTYNl) {
                return rfq3aa8;
            }
        }
        return null;
    }

    public int rjljd6i() {
        return this.zDWsfFRp;
    }

    public RFQ3AA8 zDWsfFRp() {
        for (int i10 = 0; i10 < this.aXYSYCVY.size(); i10++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.aXYSYCVY.get(i10);
            if (!rfq3aa8.ivfTYNl) {
                return rfq3aa8;
            }
        }
        return null;
    }

    public RFQ3AA8 zPJpxWz() {
        List list = this.aXYSYCVY;
        return (RFQ3AA8) list.get(list.size() - 1);
    }

    public AAnYcst(float f10, List list, int i10, int i11) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = Collections.unmodifiableList(list);
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
    }
}
