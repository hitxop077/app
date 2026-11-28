package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements OhhnIqrf {
    public final Lx1jI eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Ctz0A.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Ctz0A.AAnYcst.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                eszJ2B0a[Ctz0A.AAnYcst.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public Bv3FS(Lx1jI lx1jI) {
        Lx1jI lx1jI2 = (Lx1jI) RkdvoZ.aXYSYCVY(lx1jI, "output");
        this.eszJ2B0a = lx1jI2;
        lx1jI2.eszJ2B0a = this;
    }

    public static Bv3FS fIz14cTt(Lx1jI lx1jI) {
        Bv3FS bv3FS = lx1jI.eszJ2B0a;
        return bv3FS != null ? bv3FS : new Bv3FS(lx1jI);
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void aNB31q(int i10, List list, D4KLUvX d4KLUvX) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            f4bPf(i10, list.get(i11), d4KLUvX);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public final void aXYSYCVY(int i10, Object obj) {
        if (obj instanceof GU39Hcg) {
            this.eszJ2B0a.oG3PNj(i10, (GU39Hcg) obj);
        } else {
            this.eszJ2B0a.rE2D9ww(i10, (BgOcqi) obj);
        }
    }

    public final void ajI4U(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.gGesuy64(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        int iZ3luKc = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZ3luKc += Lx1jI.z3luKc(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.tV9jQB5(iZ3luKc);
        while (i11 < list.size()) {
            this.eszJ2B0a.jwHWK(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public final void akPTh9t(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.qCP0O(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        int iQ1ORKN = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iQ1ORKN += Lx1jI.q1ORKN(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.tV9jQB5(iQ1ORKN);
        while (i11 < list.size()) {
            this.eszJ2B0a.e13FQ6(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public final void asrpyB(int i10, LksRT6 lksRT6, boolean z10) {
        if (!z10) {
            throw null;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        throw null;
    }

    public final void ax4dV(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.bJd1xA(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        int iSgXstV = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iSgXstV += Lx1jI.sgXstV(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.tV9jQB5(iSgXstV);
        while (i11 < list.size()) {
            this.eszJ2B0a.oZuW0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public final void baBvqf(int i10, Jg4Z0Io9 jg4Z0Io9, boolean z10) {
        if (!z10) {
            throw null;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void bsO5Vo(int i10, List list) {
        int i11 = 0;
        if (!(list instanceof ZKBAd)) {
            while (i11 < list.size()) {
                this.eszJ2B0a.rD35B(i10, (String) list.get(i11));
                i11++;
            }
        } else {
            ZKBAd zKBAd = (ZKBAd) list;
            while (i11 < list.size()) {
                qCP0O(i10, zKBAd.jAM6dcNA(i11));
                i11++;
            }
        }
    }

    public final void bzHsCEa(int i10, UjGBKKw.MY3jR mY3jR, Map map) {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it2 = map.keySet().iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            strArr[i11] = (String) it2.next();
            i11++;
        }
        Arrays.sort(strArr);
        for (int i12 = 0; i12 < size; i12++) {
            String str = strArr[i12];
            Object obj = map.get(str);
            this.eszJ2B0a.h50zL1N(i10, 2);
            this.eszJ2B0a.tV9jQB5(UjGBKKw.aXYSYCVY(mY3jR, str, obj));
            UjGBKKw.ivfTYNl(this.eszJ2B0a, mY3jR, str, obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void c1pvtY(int i10, List list, boolean z10) {
        if (!(list instanceof RNKsLmd)) {
            ax4dV(i10, list, z10);
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            zgyCN88q(i10, null, z10);
        }
    }

    public final void cNOKsX(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.sxIF4R1(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        int iHOK23P5 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iHOK23P5 += Lx1jI.hOK23P5(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.tV9jQB5(iHOK23P5);
        while (i11 < list.size()) {
            this.eszJ2B0a.hFmLjv(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void ceTXybVl(int i10, int i11) {
        this.eszJ2B0a.o2Yc6s8(i10, i11);
    }

    public final void cn2fu(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.aB0u11(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        int iEImdmIyv = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iEImdmIyv += Lx1jI.eImdmIyv(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.tV9jQB5(iEImdmIyv);
        while (i11 < list.size()) {
            this.eszJ2B0a.sgCXktTD(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void d3penA(int i10, GU39Hcg gU39Hcg) {
        this.eszJ2B0a.oFBLnx7(i10, gU39Hcg);
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void dUI84(int i10, int i11) {
        this.eszJ2B0a.cNOKsX(i10, i11);
    }

    public final void dhljW(int i10, RNKsLmd rNKsLmd, boolean z10) {
        if (!z10) {
            throw null;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        throw null;
    }

    public final void e13FQ6(int i10, LksRT6 lksRT6, boolean z10) {
        if (!z10) {
            throw null;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void eImdmIyv(int i10, List list, boolean z10) {
        if (!(list instanceof LksRT6)) {
            akPTh9t(i10, list, z10);
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            wZvYQ(i10, null, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void eLbhX59K(int i10, int i11) {
        this.eszJ2B0a.ajI4U(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void eTQUrp(int i10, List list, boolean z10) {
        if (!(list instanceof RNKsLmd)) {
            iQPti(i10, list, z10);
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            yRhi0ouT(i10, null, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void egsKh(int i10, List list, boolean z10) {
        if (!(list instanceof RNKsLmd)) {
            cn2fu(i10, list, z10);
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            supclA(i10, null, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void eszJ2B0a(int i10, List list, boolean z10) {
        if (!(list instanceof Jg4Z0Io9)) {
            zlPyDfl(i10, list, z10);
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            baBvqf(i10, null, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void f4bPf(int i10, Object obj, D4KLUvX d4KLUvX) {
        this.eszJ2B0a.pv6OM(i10, (BgOcqi) obj, d4KLUvX);
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void fk0tr(int i10, float f10) {
        this.eszJ2B0a.pGHyP(i10, f10);
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void gA0EO(int i10, List list, boolean z10) {
        if (!(list instanceof N1vNRFSd)) {
            m7KrVcu(i10, list, z10);
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            sVizei(i10, null, z10);
        }
    }

    public final void gOqrBax(int i10, UjGBKKw.MY3jR mY3jR, Map map) {
        switch (MY3jR.eszJ2B0a[mY3jR.eszJ2B0a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    rrOpSI(i10, false, obj, mY3jR);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    rrOpSI(i10, true, obj2, mY3jR);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                hOK23P5(i10, mY3jR, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                yiLiUsMh(i10, mY3jR, map);
                return;
            case 12:
                bzHsCEa(i10, mY3jR, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + mY3jR.eszJ2B0a);
        }
    }

    public final void gbFHS2(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.cNOKsX(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        int iSMxPLer = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iSMxPLer += Lx1jI.sMxPLer(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.tV9jQB5(iSMxPLer);
        while (i11 < list.size()) {
            this.eszJ2B0a.u4hrVG5i(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public final void hOK23P5(int i10, UjGBKKw.MY3jR mY3jR, Map map) {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it2 = map.keySet().iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            iArr[i11] = ((Integer) it2.next()).intValue();
            i11++;
        }
        Arrays.sort(iArr);
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = iArr[i12];
            Object obj = map.get(Integer.valueOf(i13));
            this.eszJ2B0a.h50zL1N(i10, 2);
            this.eszJ2B0a.tV9jQB5(UjGBKKw.aXYSYCVY(mY3jR, Integer.valueOf(i13), obj));
            UjGBKKw.ivfTYNl(this.eszJ2B0a, mY3jR, Integer.valueOf(i13), obj);
        }
    }

    public final void htsFy(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.ajI4U(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        int iUYRSwDm = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iUYRSwDm += Lx1jI.uYRSwDm(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.tV9jQB5(iUYRSwDm);
        while (i11 < list.size()) {
            this.eszJ2B0a.yRhi0ouT(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public final void iQPti(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.r5PETn(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        int iCeTXybVl = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iCeTXybVl += Lx1jI.ceTXybVl(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.tV9jQB5(iCeTXybVl);
        while (i11 < list.size()) {
            this.eszJ2B0a.pfHToxF(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void ivfTYNl(int i10, long j10) {
        this.eszJ2B0a.sxIF4R1(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void jAM6dcNA(int i10) {
        this.eszJ2B0a.h50zL1N(i10, 4);
    }

    public final void jNLC3lHE(int i10, VVpVRy vVpVRy, boolean z10) {
        if (!z10) {
            throw null;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void jdF33N(int i10, List list, boolean z10) {
        if (!(list instanceof LksRT6)) {
            ajI4U(i10, list, z10);
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            e13FQ6(i10, null, z10);
        }
    }

    public void k1RnCK1W(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.xAepMXB(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        int iM7KrVcu = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM7KrVcu += Lx1jI.m7KrVcu(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.tV9jQB5(iM7KrVcu);
        while (i11 < list.size()) {
            this.eszJ2B0a.tV9jQB5(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public final void kOOHmYh(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.supclA(i10, ((Double) list.get(i11)).doubleValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        int iZPJpxWz = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZPJpxWz += Lx1jI.zPJpxWz(((Double) list.get(i12)).doubleValue());
        }
        this.eszJ2B0a.tV9jQB5(iZPJpxWz);
        while (i11 < list.size()) {
            this.eszJ2B0a.cn2fu(((Double) list.get(i11)).doubleValue());
            i11++;
        }
    }

    public final void m7KrVcu(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.dhljW(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        int iIvfTYNl = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iIvfTYNl += Lx1jI.ivfTYNl(((Boolean) list.get(i12)).booleanValue());
        }
        this.eszJ2B0a.tV9jQB5(iIvfTYNl);
        while (i11 < list.size()) {
            this.eszJ2B0a.pXVfQS(((Boolean) list.get(i11)).booleanValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void mK94T(int i10, double d10) {
        this.eszJ2B0a.supclA(i10, d10);
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void mTWLV(int i10) {
        this.eszJ2B0a.h50zL1N(i10, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void myMyVU(int i10, UjGBKKw.MY3jR mY3jR, Map map) {
        if (this.eszJ2B0a.kOOHmYh()) {
            gOqrBax(i10, mY3jR, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.eszJ2B0a.h50zL1N(i10, 2);
            this.eszJ2B0a.tV9jQB5(UjGBKKw.aXYSYCVY(mY3jR, entry.getKey(), entry.getValue()));
            UjGBKKw.ivfTYNl(this.eszJ2B0a, mY3jR, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void n84TFkA9(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.eszJ2B0a.oFBLnx7(i10, (GU39Hcg) list.get(i11));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public OhhnIqrf.MY3jR nyeBEo() {
        return OhhnIqrf.MY3jR.ASCENDING;
    }

    public final void oFBLnx7(int i10, LksRT6 lksRT6, boolean z10) {
        if (!z10) {
            throw null;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void oZ7qYn(int i10, List list, boolean z10) {
        if (!(list instanceof LksRT6)) {
            htsFy(i10, list, z10);
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            oqgjooY(i10, null, z10);
        }
    }

    public final void oqgjooY(int i10, LksRT6 lksRT6, boolean z10) {
        if (!z10) {
            throw null;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void osx7Pl0E(int i10, List list, boolean z10) {
        if (!(list instanceof LksRT6)) {
            gbFHS2(i10, list, z10);
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            oFBLnx7(i10, null, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void oyaOvpOs(int i10, List list, boolean z10) {
        if (!(list instanceof VVpVRy)) {
            kOOHmYh(i10, list, z10);
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            jNLC3lHE(i10, null, z10);
        }
    }

    public void pGHyP(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.o2Yc6s8(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        int iF4bPf = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iF4bPf += Lx1jI.f4bPf(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.tV9jQB5(iF4bPf);
        while (i11 < list.size()) {
            this.eszJ2B0a.cSo0B(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public final void pIeOLUO0(int i10, RNKsLmd rNKsLmd, boolean z10) {
        if (!z10) {
            throw null;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        throw null;
    }

    public final void pXVfQS(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.iQPti(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        int iMTWLV = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iMTWLV += Lx1jI.mTWLV(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.tV9jQB5(iMTWLV);
        while (i11 < list.size()) {
            this.eszJ2B0a.rCZ0V(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void q1ORKN(int i10, List list, boolean z10) {
        if (!(list instanceof RNKsLmd)) {
            cNOKsX(i10, list, z10);
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            pIeOLUO0(i10, null, z10);
        }
    }

    public final void qCP0O(int i10, Object obj) {
        if (obj instanceof String) {
            this.eszJ2B0a.rD35B(i10, (String) obj);
        } else {
            this.eszJ2B0a.oFBLnx7(i10, (GU39Hcg) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void qLLw0g(int i10, int i11) {
        this.eszJ2B0a.xAepMXB(i10, i11);
    }

    public final void rCZ0V(int i10, LksRT6 lksRT6, boolean z10) {
        if (!z10) {
            throw null;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void rJCQt16(int i10, List list, boolean z10) {
        if (!(list instanceof RNKsLmd)) {
            pXVfQS(i10, list, z10);
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            dhljW(i10, null, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void rjljd6i(int i10, List list, boolean z10) {
        if (!(list instanceof LksRT6)) {
            k1RnCK1W(i10, list, z10);
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            asrpyB(i10, null, z10);
        }
    }

    public final void rrOpSI(int i10, boolean z10, Object obj, UjGBKKw.MY3jR mY3jR) {
        this.eszJ2B0a.h50zL1N(i10, 2);
        this.eszJ2B0a.tV9jQB5(UjGBKKw.aXYSYCVY(mY3jR, Boolean.valueOf(z10), obj));
        UjGBKKw.ivfTYNl(this.eszJ2B0a, mY3jR, Boolean.valueOf(z10), obj);
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void rtsRj(int i10, List list, boolean z10) {
        if (!(list instanceof LksRT6)) {
            pGHyP(i10, list, z10);
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            rCZ0V(i10, null, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void sMxPLer(int i10, long j10) {
        this.eszJ2B0a.r5PETn(i10, j10);
    }

    public final void sVizei(int i10, N1vNRFSd n1vNRFSd, boolean z10) {
        if (!z10) {
            throw null;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void sgXstV(int i10, List list, D4KLUvX d4KLUvX) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            ydGaB1bU(i10, list.get(i11), d4KLUvX);
        }
    }

    public final void supclA(int i10, RNKsLmd rNKsLmd, boolean z10) {
        if (!z10) {
            throw null;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void uTIfLNK0(int i10, long j10) {
        this.eszJ2B0a.iQPti(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void uYRSwDm(int i10, boolean z10) {
        this.eszJ2B0a.dhljW(i10, z10);
    }

    public final void wZvYQ(int i10, LksRT6 lksRT6, boolean z10) {
        if (!z10) {
            throw null;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void wtGiK9b(int i10, long j10) {
        this.eszJ2B0a.aB0u11(i10, j10);
    }

    public final void yRhi0ouT(int i10, RNKsLmd rNKsLmd, boolean z10) {
        if (!z10) {
            throw null;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void ydGaB1bU(int i10, Object obj, D4KLUvX d4KLUvX) {
        this.eszJ2B0a.asrpyB(i10, (BgOcqi) obj, d4KLUvX);
    }

    public final void yiLiUsMh(int i10, UjGBKKw.MY3jR mY3jR, Map map) {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it2 = map.keySet().iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            jArr[i11] = ((Long) it2.next()).longValue();
            i11++;
        }
        Arrays.sort(jArr);
        for (int i12 = 0; i12 < size; i12++) {
            long j10 = jArr[i12];
            Object obj = map.get(Long.valueOf(j10));
            this.eszJ2B0a.h50zL1N(i10, 2);
            this.eszJ2B0a.tV9jQB5(UjGBKKw.aXYSYCVY(mY3jR, Long.valueOf(j10), obj));
            UjGBKKw.ivfTYNl(this.eszJ2B0a, mY3jR, Long.valueOf(j10), obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void yxejkub(int i10, int i11) {
        this.eszJ2B0a.gGesuy64(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void z3luKc(int i10, int i11) {
        this.eszJ2B0a.qCP0O(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void zDWsfFRp(int i10, String str) {
        this.eszJ2B0a.rD35B(i10, str);
    }

    @Override // androidx.datastore.preferences.protobuf.OhhnIqrf
    public void zPJpxWz(int i10, long j10) {
        this.eszJ2B0a.bJd1xA(i10, j10);
    }

    public final void zgyCN88q(int i10, RNKsLmd rNKsLmd, boolean z10) {
        if (!z10) {
            throw null;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        throw null;
    }

    public final void zlPyDfl(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.pGHyP(i10, ((Float) list.get(i11)).floatValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.h50zL1N(i10, 2);
        int iJAM6dcNA = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iJAM6dcNA += Lx1jI.jAM6dcNA(((Float) list.get(i12)).floatValue());
        }
        this.eszJ2B0a.tV9jQB5(iJAM6dcNA);
        while (i11 < list.size()) {
            this.eszJ2B0a.zgyCN88q(((Float) list.get(i11)).floatValue());
            i11++;
        }
    }
}
