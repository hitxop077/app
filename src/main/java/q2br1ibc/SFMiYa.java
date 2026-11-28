package q2br1ibc;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SFMiYa {
    public static final LNd998w uTIfLNK0 = new Bv3FS(0.5f);
    public N1vNRFSd aXYSYCVY;
    public LNd998w dUI84;
    public N1vNRFSd eLbhX59K;
    public N1vNRFSd eszJ2B0a;
    public LNd998w ivfTYNl;
    public LNd998w oZ7qYn;
    public LNd998w osx7Pl0E;
    public W7Cnq5 q1ORKN;
    public W7Cnq5 qLLw0g;
    public W7Cnq5 rjljd6i;
    public N1vNRFSd zDWsfFRp;
    public W7Cnq5 zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface RFQ3AA8 {
        LNd998w eszJ2B0a(LNd998w lNd998w);
    }

    public static AAnYcst aXYSYCVY(Context context, int i10, int i11) {
        return eLbhX59K(context, i10, i11, 0);
    }

    public static AAnYcst dUI84(Context context, AttributeSet attributeSet, int i10, int i11, LNd998w lNd998w) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g13xi.VVpVRy.MaterialShape, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(g13xi.VVpVRy.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(g13xi.VVpVRy.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        return zDWsfFRp(context, resourceId, resourceId2, lNd998w);
    }

    public static AAnYcst eLbhX59K(Context context, int i10, int i11, int i12) {
        return zDWsfFRp(context, i10, i11, new q2br1ibc.MY3jR(i12));
    }

    public static AAnYcst eszJ2B0a() {
        return new AAnYcst();
    }

    public static AAnYcst ivfTYNl(Context context, AttributeSet attributeSet, int i10, int i11) {
        return osx7Pl0E(context, attributeSet, i10, i11, 0);
    }

    public static AAnYcst osx7Pl0E(Context context, AttributeSet attributeSet, int i10, int i11, int i12) {
        return dUI84(context, attributeSet, i10, i11, new q2br1ibc.MY3jR(i12));
    }

    public static LNd998w uTIfLNK0(TypedArray typedArray, int i10, LNd998w lNd998w) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new q2br1ibc.MY3jR(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new Bv3FS(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return lNd998w;
    }

    public static AAnYcst zDWsfFRp(Context context, int i10, int i11, LNd998w lNd998w) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(g13xi.VVpVRy.ShapeAppearance);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(g13xi.VVpVRy.ShapeAppearance_cornerFamily, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(g13xi.VVpVRy.ShapeAppearance_cornerFamilyTopLeft, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(g13xi.VVpVRy.ShapeAppearance_cornerFamilyTopRight, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(g13xi.VVpVRy.ShapeAppearance_cornerFamilyBottomRight, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(g13xi.VVpVRy.ShapeAppearance_cornerFamilyBottomLeft, i12);
            LNd998w lNd998wUTIfLNK0 = uTIfLNK0(typedArrayObtainStyledAttributes, g13xi.VVpVRy.ShapeAppearance_cornerSize, lNd998w);
            LNd998w lNd998wUTIfLNK1 = uTIfLNK0(typedArrayObtainStyledAttributes, g13xi.VVpVRy.ShapeAppearance_cornerSizeTopLeft, lNd998wUTIfLNK0);
            LNd998w lNd998wUTIfLNK2 = uTIfLNK0(typedArrayObtainStyledAttributes, g13xi.VVpVRy.ShapeAppearance_cornerSizeTopRight, lNd998wUTIfLNK0);
            LNd998w lNd998wUTIfLNK3 = uTIfLNK0(typedArrayObtainStyledAttributes, g13xi.VVpVRy.ShapeAppearance_cornerSizeBottomRight, lNd998wUTIfLNK0);
            return new AAnYcst().fk0tr(i13, lNd998wUTIfLNK1).f4bPf(i14, lNd998wUTIfLNK2).mK94T(i15, lNd998wUTIfLNK3).n84TFkA9(i16, uTIfLNK0(typedArrayObtainStyledAttributes, g13xi.VVpVRy.ShapeAppearance_cornerSizeBottomLeft, lNd998wUTIfLNK0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public AAnYcst bsO5Vo() {
        return new AAnYcst(this);
    }

    public SFMiYa c1pvtY(LNd998w lNd998w) {
        return bsO5Vo().mTWLV(lNd998w).uTIfLNK0();
    }

    public SFMiYa eImdmIyv(RFQ3AA8 rfq3aa8) {
        return bsO5Vo().ceTXybVl(rfq3aa8.eszJ2B0a(jAM6dcNA())).ydGaB1bU(rfq3aa8.eszJ2B0a(oyaOvpOs())).c1pvtY(rfq3aa8.eszJ2B0a(zPJpxWz())).wtGiK9b(rfq3aa8.eszJ2B0a(q1ORKN())).uTIfLNK0();
    }

    public LNd998w jAM6dcNA() {
        return this.ivfTYNl;
    }

    public W7Cnq5 mTWLV() {
        return this.rjljd6i;
    }

    public boolean n84TFkA9(RectF rectF) {
        boolean z10 = this.q1ORKN.getClass().equals(W7Cnq5.class) && this.zPJpxWz.getClass().equals(W7Cnq5.class) && this.rjljd6i.getClass().equals(W7Cnq5.class) && this.qLLw0g.getClass().equals(W7Cnq5.class);
        float fEszJ2B0a = this.ivfTYNl.eszJ2B0a(rectF);
        return z10 && ((this.osx7Pl0E.eszJ2B0a(rectF) > fEszJ2B0a ? 1 : (this.osx7Pl0E.eszJ2B0a(rectF) == fEszJ2B0a ? 0 : -1)) == 0 && (this.oZ7qYn.eszJ2B0a(rectF) > fEszJ2B0a ? 1 : (this.oZ7qYn.eszJ2B0a(rectF) == fEszJ2B0a ? 0 : -1)) == 0 && (this.dUI84.eszJ2B0a(rectF) > fEszJ2B0a ? 1 : (this.dUI84.eszJ2B0a(rectF) == fEszJ2B0a ? 0 : -1)) == 0) && ((this.aXYSYCVY instanceof VVpVRy) && (this.eszJ2B0a instanceof VVpVRy) && (this.eLbhX59K instanceof VVpVRy) && (this.zDWsfFRp instanceof VVpVRy));
    }

    public W7Cnq5 oZ7qYn() {
        return this.qLLw0g;
    }

    public LNd998w oyaOvpOs() {
        return this.osx7Pl0E;
    }

    public LNd998w q1ORKN() {
        return this.dUI84;
    }

    public N1vNRFSd qLLw0g() {
        return this.eLbhX59K;
    }

    public N1vNRFSd rJCQt16() {
        return this.eszJ2B0a;
    }

    public N1vNRFSd rjljd6i() {
        return this.zDWsfFRp;
    }

    public N1vNRFSd rtsRj() {
        return this.aXYSYCVY;
    }

    public SFMiYa sMxPLer(float f10) {
        return bsO5Vo().yxejkub(f10).uTIfLNK0();
    }

    public W7Cnq5 uYRSwDm() {
        return this.q1ORKN;
    }

    public W7Cnq5 yxejkub() {
        return this.zPJpxWz;
    }

    public LNd998w zPJpxWz() {
        return this.oZ7qYn;
    }

    public SFMiYa(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst.eszJ2B0a;
        this.aXYSYCVY = aAnYcst.aXYSYCVY;
        this.eLbhX59K = aAnYcst.eLbhX59K;
        this.zDWsfFRp = aAnYcst.zDWsfFRp;
        this.ivfTYNl = aAnYcst.ivfTYNl;
        this.osx7Pl0E = aAnYcst.osx7Pl0E;
        this.dUI84 = aAnYcst.dUI84;
        this.oZ7qYn = aAnYcst.oZ7qYn;
        this.rjljd6i = aAnYcst.rjljd6i;
        this.zPJpxWz = aAnYcst.zPJpxWz;
        this.qLLw0g = aAnYcst.qLLw0g;
        this.q1ORKN = aAnYcst.q1ORKN;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public N1vNRFSd aXYSYCVY;
        public LNd998w dUI84;
        public N1vNRFSd eLbhX59K;
        public N1vNRFSd eszJ2B0a;
        public LNd998w ivfTYNl;
        public LNd998w oZ7qYn;
        public LNd998w osx7Pl0E;
        public W7Cnq5 q1ORKN;
        public W7Cnq5 qLLw0g;
        public W7Cnq5 rjljd6i;
        public N1vNRFSd zDWsfFRp;
        public W7Cnq5 zPJpxWz;

        public AAnYcst() {
            this.eszJ2B0a = JQAVH.aXYSYCVY();
            this.aXYSYCVY = JQAVH.aXYSYCVY();
            this.eLbhX59K = JQAVH.aXYSYCVY();
            this.zDWsfFRp = JQAVH.aXYSYCVY();
            this.ivfTYNl = new q2br1ibc.MY3jR(0.0f);
            this.osx7Pl0E = new q2br1ibc.MY3jR(0.0f);
            this.dUI84 = new q2br1ibc.MY3jR(0.0f);
            this.oZ7qYn = new q2br1ibc.MY3jR(0.0f);
            this.rjljd6i = JQAVH.eLbhX59K();
            this.zPJpxWz = JQAVH.eLbhX59K();
            this.qLLw0g = JQAVH.eLbhX59K();
            this.q1ORKN = JQAVH.eLbhX59K();
        }

        public static float uYRSwDm(N1vNRFSd n1vNRFSd) {
            if (n1vNRFSd instanceof VVpVRy) {
                return ((VVpVRy) n1vNRFSd).eszJ2B0a;
            }
            if (n1vNRFSd instanceof XbU7b) {
                return ((XbU7b) n1vNRFSd).eszJ2B0a;
            }
            return -1.0f;
        }

        public AAnYcst bsO5Vo(N1vNRFSd n1vNRFSd) {
            this.zDWsfFRp = n1vNRFSd;
            float fUYRSwDm = uYRSwDm(n1vNRFSd);
            if (fUYRSwDm != -1.0f) {
                sMxPLer(fUYRSwDm);
            }
            return this;
        }

        public AAnYcst c1pvtY(LNd998w lNd998w) {
            this.oZ7qYn = lNd998w;
            return this;
        }

        public AAnYcst ceTXybVl(LNd998w lNd998w) {
            this.ivfTYNl = lNd998w;
            return this;
        }

        public AAnYcst d3penA(int i10, float f10) {
            return myMyVU(JQAVH.eszJ2B0a(i10)).sgXstV(f10);
        }

        public AAnYcst eImdmIyv(int i10, float f10) {
            return eTQUrp(JQAVH.eszJ2B0a(i10)).nyeBEo(f10);
        }

        public AAnYcst eTQUrp(N1vNRFSd n1vNRFSd) {
            this.eLbhX59K = n1vNRFSd;
            float fUYRSwDm = uYRSwDm(n1vNRFSd);
            if (fUYRSwDm != -1.0f) {
                nyeBEo(fUYRSwDm);
            }
            return this;
        }

        public AAnYcst egsKh(float f10) {
            this.ivfTYNl = new q2br1ibc.MY3jR(f10);
            return this;
        }

        public AAnYcst f4bPf(int i10, LNd998w lNd998w) {
            return myMyVU(JQAVH.eszJ2B0a(i10)).ydGaB1bU(lNd998w);
        }

        public AAnYcst fk0tr(int i10, LNd998w lNd998w) {
            return z3luKc(JQAVH.eszJ2B0a(i10)).ceTXybVl(lNd998w);
        }

        public AAnYcst gA0EO(int i10, float f10) {
            return z3luKc(JQAVH.eszJ2B0a(i10)).egsKh(f10);
        }

        public AAnYcst jAM6dcNA(N1vNRFSd n1vNRFSd) {
            return z3luKc(n1vNRFSd).myMyVU(n1vNRFSd).eTQUrp(n1vNRFSd).bsO5Vo(n1vNRFSd);
        }

        public AAnYcst jdF33N(W7Cnq5 w7Cnq5) {
            this.rjljd6i = w7Cnq5;
            return this;
        }

        public AAnYcst mK94T(int i10, LNd998w lNd998w) {
            return eTQUrp(JQAVH.eszJ2B0a(i10)).wtGiK9b(lNd998w);
        }

        public AAnYcst mTWLV(LNd998w lNd998w) {
            return ceTXybVl(lNd998w).ydGaB1bU(lNd998w).wtGiK9b(lNd998w).c1pvtY(lNd998w);
        }

        public AAnYcst myMyVU(N1vNRFSd n1vNRFSd) {
            this.aXYSYCVY = n1vNRFSd;
            float fUYRSwDm = uYRSwDm(n1vNRFSd);
            if (fUYRSwDm != -1.0f) {
                sgXstV(fUYRSwDm);
            }
            return this;
        }

        public AAnYcst n84TFkA9(int i10, LNd998w lNd998w) {
            return bsO5Vo(JQAVH.eszJ2B0a(i10)).c1pvtY(lNd998w);
        }

        public AAnYcst nyeBEo(float f10) {
            this.dUI84 = new q2br1ibc.MY3jR(f10);
            return this;
        }

        public AAnYcst oyaOvpOs(int i10, float f10) {
            return bsO5Vo(JQAVH.eszJ2B0a(i10)).sMxPLer(f10);
        }

        public AAnYcst rJCQt16(int i10, float f10) {
            return jAM6dcNA(JQAVH.eszJ2B0a(i10)).yxejkub(f10);
        }

        public AAnYcst rtsRj(W7Cnq5 w7Cnq5) {
            this.qLLw0g = w7Cnq5;
            return this;
        }

        public AAnYcst sMxPLer(float f10) {
            this.oZ7qYn = new q2br1ibc.MY3jR(f10);
            return this;
        }

        public AAnYcst sgXstV(float f10) {
            this.osx7Pl0E = new q2br1ibc.MY3jR(f10);
            return this;
        }

        public SFMiYa uTIfLNK0() {
            return new SFMiYa(this);
        }

        public AAnYcst wtGiK9b(LNd998w lNd998w) {
            this.dUI84 = lNd998w;
            return this;
        }

        public AAnYcst ydGaB1bU(LNd998w lNd998w) {
            this.osx7Pl0E = lNd998w;
            return this;
        }

        public AAnYcst yxejkub(float f10) {
            return egsKh(f10).sgXstV(f10).nyeBEo(f10).sMxPLer(f10);
        }

        public AAnYcst z3luKc(N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = n1vNRFSd;
            float fUYRSwDm = uYRSwDm(n1vNRFSd);
            if (fUYRSwDm != -1.0f) {
                egsKh(fUYRSwDm);
            }
            return this;
        }

        public AAnYcst(SFMiYa sFMiYa) {
            this.eszJ2B0a = JQAVH.aXYSYCVY();
            this.aXYSYCVY = JQAVH.aXYSYCVY();
            this.eLbhX59K = JQAVH.aXYSYCVY();
            this.zDWsfFRp = JQAVH.aXYSYCVY();
            this.ivfTYNl = new q2br1ibc.MY3jR(0.0f);
            this.osx7Pl0E = new q2br1ibc.MY3jR(0.0f);
            this.dUI84 = new q2br1ibc.MY3jR(0.0f);
            this.oZ7qYn = new q2br1ibc.MY3jR(0.0f);
            this.rjljd6i = JQAVH.eLbhX59K();
            this.zPJpxWz = JQAVH.eLbhX59K();
            this.qLLw0g = JQAVH.eLbhX59K();
            this.q1ORKN = JQAVH.eLbhX59K();
            this.eszJ2B0a = sFMiYa.eszJ2B0a;
            this.aXYSYCVY = sFMiYa.aXYSYCVY;
            this.eLbhX59K = sFMiYa.eLbhX59K;
            this.zDWsfFRp = sFMiYa.zDWsfFRp;
            this.ivfTYNl = sFMiYa.ivfTYNl;
            this.osx7Pl0E = sFMiYa.osx7Pl0E;
            this.dUI84 = sFMiYa.dUI84;
            this.oZ7qYn = sFMiYa.oZ7qYn;
            this.rjljd6i = sFMiYa.rjljd6i;
            this.zPJpxWz = sFMiYa.zPJpxWz;
            this.qLLw0g = sFMiYa.qLLw0g;
            this.q1ORKN = sFMiYa.q1ORKN;
        }
    }

    public SFMiYa() {
        this.eszJ2B0a = JQAVH.aXYSYCVY();
        this.aXYSYCVY = JQAVH.aXYSYCVY();
        this.eLbhX59K = JQAVH.aXYSYCVY();
        this.zDWsfFRp = JQAVH.aXYSYCVY();
        this.ivfTYNl = new q2br1ibc.MY3jR(0.0f);
        this.osx7Pl0E = new q2br1ibc.MY3jR(0.0f);
        this.dUI84 = new q2br1ibc.MY3jR(0.0f);
        this.oZ7qYn = new q2br1ibc.MY3jR(0.0f);
        this.rjljd6i = JQAVH.eLbhX59K();
        this.zPJpxWz = JQAVH.eLbhX59K();
        this.qLLw0g = JQAVH.eLbhX59K();
        this.q1ORKN = JQAVH.eLbhX59K();
    }
}
