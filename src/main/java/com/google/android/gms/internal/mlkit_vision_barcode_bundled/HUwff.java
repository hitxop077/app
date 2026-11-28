package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HUwff implements H2DWl {
    public final MCUSO eszJ2B0a;

    public HUwff(MCUSO mcuso) {
        Charset charset = S104V.eszJ2B0a;
        this.eszJ2B0a = mcuso;
        mcuso.eszJ2B0a = this;
    }

    public static HUwff myMyVU(MCUSO mcuso) {
        HUwff hUwff = mcuso.eszJ2B0a;
        return hUwff != null ? hUwff : new HUwff(mcuso);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void aXYSYCVY(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof B7jyquGm)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.zPJpxWz(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.n84TFkA9(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            this.eszJ2B0a.sMxPLer(i12);
            while (i11 < list.size()) {
                this.eszJ2B0a.qLLw0g(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        B7jyquGm b7jyquGm = (B7jyquGm) list;
        if (!z10) {
            while (i11 < b7jyquGm.size()) {
                this.eszJ2B0a.zPJpxWz(i10, b7jyquGm.eLbhX59K(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.n84TFkA9(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < b7jyquGm.size(); i15++) {
            b7jyquGm.eLbhX59K(i15);
            i14 += 4;
        }
        this.eszJ2B0a.sMxPLer(i14);
        while (i11 < b7jyquGm.size()) {
            this.eszJ2B0a.qLLw0g(b7jyquGm.eLbhX59K(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void bsO5Vo(int i10, Object obj) {
        if (obj instanceof CPitRVD) {
            this.eszJ2B0a.rtsRj(i10, (CPitRVD) obj);
        } else {
            this.eszJ2B0a.jAM6dcNA(i10, (FgkUs1) obj);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void c1pvtY(int i10, long j10) {
        this.eszJ2B0a.q1ORKN(i10, j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void ceTXybVl(int i10, long j10) {
        this.eszJ2B0a.q1ORKN(i10, j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void d3penA(int i10, Object obj, SUkpKn2 sUkpKn2) {
        MCUSO mcuso = this.eszJ2B0a;
        mcuso.n84TFkA9(i10, 3);
        sUkpKn2.ivfTYNl((FgkUs1) obj, mcuso.eszJ2B0a);
        mcuso.n84TFkA9(i10, 4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void dUI84(int i10, boolean z10) {
        this.eszJ2B0a.oZ7qYn(i10, z10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void eImdmIyv(int i10, List list) {
        int i11 = 0;
        if (!(list instanceof SiyNFU)) {
            while (i11 < list.size()) {
                this.eszJ2B0a.oyaOvpOs(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        SiyNFU siyNFU = (SiyNFU) list;
        while (i11 < list.size()) {
            Object objZza = siyNFU.zza();
            if (objZza instanceof String) {
                this.eszJ2B0a.oyaOvpOs(i10, (String) objZza);
            } else {
                this.eszJ2B0a.rjljd6i(i10, (CPitRVD) objZza);
            }
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void eLbhX59K(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof B7jyquGm)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.uYRSwDm(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.n84TFkA9(i10, 2);
            int iAXYSYCVY = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iAXYSYCVY += MCUSO.aXYSYCVY(((Integer) list.get(i12)).intValue());
            }
            this.eszJ2B0a.sMxPLer(iAXYSYCVY);
            while (i11 < list.size()) {
                this.eszJ2B0a.yxejkub(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        B7jyquGm b7jyquGm = (B7jyquGm) list;
        if (!z10) {
            while (i11 < b7jyquGm.size()) {
                this.eszJ2B0a.uYRSwDm(i10, b7jyquGm.eLbhX59K(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.n84TFkA9(i10, 2);
        int iAXYSYCVY2 = 0;
        for (int i13 = 0; i13 < b7jyquGm.size(); i13++) {
            iAXYSYCVY2 += MCUSO.aXYSYCVY(b7jyquGm.eLbhX59K(i13));
        }
        this.eszJ2B0a.sMxPLer(iAXYSYCVY2);
        while (i11 < b7jyquGm.size()) {
            this.eszJ2B0a.yxejkub(b7jyquGm.eLbhX59K(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void eTQUrp(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.eszJ2B0a.rjljd6i(i10, (CPitRVD) list.get(i11));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void egsKh(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof B7jyquGm)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.zPJpxWz(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.n84TFkA9(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            this.eszJ2B0a.sMxPLer(i12);
            while (i11 < list.size()) {
                this.eszJ2B0a.qLLw0g(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        B7jyquGm b7jyquGm = (B7jyquGm) list;
        if (!z10) {
            while (i11 < b7jyquGm.size()) {
                this.eszJ2B0a.zPJpxWz(i10, b7jyquGm.eLbhX59K(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.n84TFkA9(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < b7jyquGm.size(); i15++) {
            b7jyquGm.eLbhX59K(i15);
            i14 += 4;
        }
        this.eszJ2B0a.sMxPLer(i14);
        while (i11 < b7jyquGm.size()) {
            this.eszJ2B0a.qLLw0g(b7jyquGm.eLbhX59K(i11));
            i11++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void eszJ2B0a(int i10, List list, boolean z10) {
        if (list instanceof TPlO3) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            if (!z10) {
                throw null;
            }
            this.eszJ2B0a.n84TFkA9(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.oZ7qYn(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.n84TFkA9(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Boolean) list.get(i13)).getClass();
            i12++;
        }
        this.eszJ2B0a.sMxPLer(i12);
        while (i11 < list.size()) {
            this.eszJ2B0a.dUI84(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void f4bPf(int i10, List list, boolean z10) {
        if (list instanceof KPH7ZX6) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            if (!z10) {
                throw null;
            }
            this.eszJ2B0a.n84TFkA9(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.c1pvtY(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.n84TFkA9(i10, 2);
        int iAXYSYCVY = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iAXYSYCVY += MCUSO.aXYSYCVY(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.sMxPLer(iAXYSYCVY);
        while (i11 < list.size()) {
            this.eszJ2B0a.eImdmIyv(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void fk0tr(int i10, int i11) {
        this.eszJ2B0a.zPJpxWz(i10, i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void gA0EO(int i10, List list, boolean z10) {
        if (list instanceof KPH7ZX6) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            if (!z10) {
                throw null;
            }
            this.eszJ2B0a.n84TFkA9(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.c1pvtY(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.n84TFkA9(i10, 2);
        int iAXYSYCVY = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iAXYSYCVY += MCUSO.aXYSYCVY(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.sMxPLer(iAXYSYCVY);
        while (i11 < list.size()) {
            this.eszJ2B0a.eImdmIyv(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void ivfTYNl(int i10, List list, boolean z10) {
        if (list instanceof KPH7ZX6) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            if (!z10) {
                throw null;
            }
            this.eszJ2B0a.n84TFkA9(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.q1ORKN(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.n84TFkA9(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).getClass();
            i12 += 8;
        }
        this.eszJ2B0a.sMxPLer(i12);
        while (i11 < list.size()) {
            this.eszJ2B0a.uTIfLNK0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void jAM6dcNA(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof B7jyquGm)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.bsO5Vo(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.n84TFkA9(i10, 2);
            int iEszJ2B0a = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iEszJ2B0a += MCUSO.eszJ2B0a(((Integer) list.get(i12)).intValue());
            }
            this.eszJ2B0a.sMxPLer(iEszJ2B0a);
            while (i11 < list.size()) {
                this.eszJ2B0a.sMxPLer(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        B7jyquGm b7jyquGm = (B7jyquGm) list;
        if (!z10) {
            while (i11 < b7jyquGm.size()) {
                this.eszJ2B0a.bsO5Vo(i10, b7jyquGm.eLbhX59K(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.n84TFkA9(i10, 2);
        int iEszJ2B0a2 = 0;
        for (int i13 = 0; i13 < b7jyquGm.size(); i13++) {
            iEszJ2B0a2 += MCUSO.eszJ2B0a(b7jyquGm.eLbhX59K(i13));
        }
        this.eszJ2B0a.sMxPLer(iEszJ2B0a2);
        while (i11 < b7jyquGm.size()) {
            this.eszJ2B0a.sMxPLer(b7jyquGm.eLbhX59K(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void jdF33N(int i10, int i11) {
        this.eszJ2B0a.uYRSwDm(i10, i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void mK94T(int i10, long j10) {
        this.eszJ2B0a.c1pvtY(i10, j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void mTWLV(int i10, int i11) {
        this.eszJ2B0a.bsO5Vo(i10, i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void n84TFkA9(int i10, float f10) {
        this.eszJ2B0a.zPJpxWz(i10, Float.floatToRawIntBits(f10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void nyeBEo(int i10, long j10) {
        this.eszJ2B0a.c1pvtY(i10, j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void oZ7qYn(int i10, Object obj, SUkpKn2 sUkpKn2) {
        this.eszJ2B0a.rJCQt16(i10, (FgkUs1) obj, sUkpKn2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void osx7Pl0E(int i10, String str) {
        this.eszJ2B0a.oyaOvpOs(i10, str);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void oyaOvpOs(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof B7jyquGm)) {
            if (!z10) {
                while (i11 < list.size()) {
                    MCUSO mcuso = this.eszJ2B0a;
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    mcuso.bsO5Vo(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.n84TFkA9(i10, 2);
            int iEszJ2B0a = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iEszJ2B0a += MCUSO.eszJ2B0a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            this.eszJ2B0a.sMxPLer(iEszJ2B0a);
            while (i11 < list.size()) {
                MCUSO mcuso2 = this.eszJ2B0a;
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                mcuso2.sMxPLer((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        B7jyquGm b7jyquGm = (B7jyquGm) list;
        if (!z10) {
            while (i11 < b7jyquGm.size()) {
                MCUSO mcuso3 = this.eszJ2B0a;
                int iELbhX59K = b7jyquGm.eLbhX59K(i11);
                mcuso3.bsO5Vo(i10, (iELbhX59K >> 31) ^ (iELbhX59K + iELbhX59K));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.n84TFkA9(i10, 2);
        int iEszJ2B0a2 = 0;
        for (int i13 = 0; i13 < b7jyquGm.size(); i13++) {
            int iELbhX59K2 = b7jyquGm.eLbhX59K(i13);
            iEszJ2B0a2 += MCUSO.eszJ2B0a((iELbhX59K2 >> 31) ^ (iELbhX59K2 + iELbhX59K2));
        }
        this.eszJ2B0a.sMxPLer(iEszJ2B0a2);
        while (i11 < b7jyquGm.size()) {
            MCUSO mcuso4 = this.eszJ2B0a;
            int iELbhX59K3 = b7jyquGm.eLbhX59K(i11);
            mcuso4.sMxPLer((iELbhX59K3 >> 31) ^ (iELbhX59K3 + iELbhX59K3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void q1ORKN(int i10, long j10) {
        this.eszJ2B0a.c1pvtY(i10, (j10 >> 63) ^ (j10 + j10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void qLLw0g(int i10, double d10) {
        this.eszJ2B0a.q1ORKN(i10, Double.doubleToRawLongBits(d10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void rJCQt16(int i10, int i11) {
        this.eszJ2B0a.zPJpxWz(i10, i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void rjljd6i(int i10, List list, boolean z10) {
        if (list instanceof KPH7ZX6) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            if (!z10) {
                throw null;
            }
            this.eszJ2B0a.n84TFkA9(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.q1ORKN(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.n84TFkA9(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).getClass();
            i12 += 8;
        }
        this.eszJ2B0a.sMxPLer(i12);
        while (i11 < list.size()) {
            this.eszJ2B0a.uTIfLNK0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void rtsRj(int i10, int i11) {
        this.eszJ2B0a.uYRSwDm(i10, i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void sMxPLer(int i10, List list, boolean z10) {
        if (list instanceof KPH7ZX6) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            if (!z10) {
                throw null;
            }
            this.eszJ2B0a.n84TFkA9(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                MCUSO mcuso = this.eszJ2B0a;
                long jLongValue = ((Long) list.get(i11)).longValue();
                mcuso.c1pvtY(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.n84TFkA9(i10, 2);
        int iAXYSYCVY = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            long jLongValue2 = ((Long) list.get(i12)).longValue();
            iAXYSYCVY += MCUSO.aXYSYCVY((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        this.eszJ2B0a.sMxPLer(iAXYSYCVY);
        while (i11 < list.size()) {
            MCUSO mcuso2 = this.eszJ2B0a;
            long jLongValue3 = ((Long) list.get(i11)).longValue();
            mcuso2.eImdmIyv((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void uTIfLNK0(int i10, int i11) {
        this.eszJ2B0a.bsO5Vo(i10, (i11 >> 31) ^ (i11 + i11));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void uYRSwDm(int i10) {
        this.eszJ2B0a.n84TFkA9(i10, 4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void wtGiK9b(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof B7jyquGm)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.uYRSwDm(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.n84TFkA9(i10, 2);
            int iAXYSYCVY = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iAXYSYCVY += MCUSO.aXYSYCVY(((Integer) list.get(i12)).intValue());
            }
            this.eszJ2B0a.sMxPLer(iAXYSYCVY);
            while (i11 < list.size()) {
                this.eszJ2B0a.yxejkub(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        B7jyquGm b7jyquGm = (B7jyquGm) list;
        if (!z10) {
            while (i11 < b7jyquGm.size()) {
                this.eszJ2B0a.uYRSwDm(i10, b7jyquGm.eLbhX59K(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.n84TFkA9(i10, 2);
        int iAXYSYCVY2 = 0;
        for (int i13 = 0; i13 < b7jyquGm.size(); i13++) {
            iAXYSYCVY2 += MCUSO.aXYSYCVY(b7jyquGm.eLbhX59K(i13));
        }
        this.eszJ2B0a.sMxPLer(iAXYSYCVY2);
        while (i11 < b7jyquGm.size()) {
            this.eszJ2B0a.yxejkub(b7jyquGm.eLbhX59K(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void yxejkub(int i10) {
        this.eszJ2B0a.n84TFkA9(i10, 3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void z3luKc(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof GJpNs6)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.zPJpxWz(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.n84TFkA9(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).getClass();
                i12 += 4;
            }
            this.eszJ2B0a.sMxPLer(i12);
            while (i11 < list.size()) {
                this.eszJ2B0a.qLLw0g(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        GJpNs6 gJpNs6 = (GJpNs6) list;
        if (!z10) {
            while (i11 < gJpNs6.size()) {
                this.eszJ2B0a.zPJpxWz(i10, Float.floatToRawIntBits(gJpNs6.eLbhX59K(i11)));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.n84TFkA9(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < gJpNs6.size(); i15++) {
            gJpNs6.eLbhX59K(i15);
            i14 += 4;
        }
        this.eszJ2B0a.sMxPLer(i14);
        while (i11 < gJpNs6.size()) {
            this.eszJ2B0a.qLLw0g(Float.floatToRawIntBits(gJpNs6.eLbhX59K(i11)));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void zDWsfFRp(int i10, List list, boolean z10) {
        if (list instanceof LzHtV) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            if (!z10) {
                throw null;
            }
            this.eszJ2B0a.n84TFkA9(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.q1ORKN(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.n84TFkA9(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Double) list.get(i13)).getClass();
            i12 += 8;
        }
        this.eszJ2B0a.sMxPLer(i12);
        while (i11 < list.size()) {
            this.eszJ2B0a.uTIfLNK0(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.H2DWl
    public final void zPJpxWz(int i10, CPitRVD cPitRVD) {
        this.eszJ2B0a.rjljd6i(i10, cPitRVD);
    }
}
