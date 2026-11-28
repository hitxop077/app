package androidx.compose.ui.text;

import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.graphics.Wg91SLQ;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa {
    public final int aXYSYCVY;
    public final List dUI84;
    public final boolean eLbhX59K;
    public final U080F eszJ2B0a;
    public final float ivfTYNl;
    public final List oZ7qYn;
    public final int osx7Pl0E;
    public final float zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ int $end;
        final /* synthetic */ FjpcyPCD $path;
        final /* synthetic */ int $start;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(FjpcyPCD fjpcyPCD, int i10, int i11) {
            super(1);
            this.$path = fjpcyPCD;
            this.$start = i10;
            this.$end = i11;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AXWzg4r) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(AXWzg4r aXWzg4r) {
            FjpcyPCD.uTIfLNK0(this.$path, aXWzg4r.rjljd6i(aXWzg4r.ivfTYNl().bsO5Vo(aXWzg4r.jAM6dcNA(this.$start), aXWzg4r.jAM6dcNA(this.$end))), 0L, 2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ float[] $array;
        final /* synthetic */ Ref.IntRef $currentArrayStart;
        final /* synthetic */ Ref.FloatRef $currentHeight;
        final /* synthetic */ long $range;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(long j10, float[] fArr, Ref.IntRef intRef, Ref.FloatRef floatRef) {
            super(1);
            this.$range = j10;
            this.$array = fArr;
            this.$currentArrayStart = intRef;
            this.$currentHeight = floatRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AXWzg4r) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(AXWzg4r aXWzg4r) {
            long j10 = this.$range;
            float[] fArr = this.$array;
            Ref.IntRef intRef = this.$currentArrayStart;
            Ref.FloatRef floatRef = this.$currentHeight;
            long jAXYSYCVY = ECK8f.aXYSYCVY(aXWzg4r.jAM6dcNA(aXWzg4r.osx7Pl0E() > Kuh1mAB7.q1ORKN(j10) ? aXWzg4r.osx7Pl0E() : Kuh1mAB7.q1ORKN(j10)), aXWzg4r.jAM6dcNA(aXWzg4r.aXYSYCVY() < Kuh1mAB7.qLLw0g(j10) ? aXWzg4r.aXYSYCVY() : Kuh1mAB7.qLLw0g(j10)));
            aXWzg4r.ivfTYNl().uTIfLNK0(jAXYSYCVY, fArr, intRef.element);
            int iZPJpxWz = intRef.element + (Kuh1mAB7.zPJpxWz(jAXYSYCVY) * 4);
            for (int i10 = intRef.element; i10 < iZPJpxWz; i10 += 4) {
                int i11 = i10 + 1;
                float f10 = fArr[i11];
                float f11 = floatRef.element;
                fArr[i11] = f10 + f11;
                int i12 = i10 + 3;
                fArr[i12] = fArr[i12] + f11;
            }
            intRef.element = iZPJpxWz;
            floatRef.element += aXWzg4r.ivfTYNl().getHeight();
        }
    }

    public /* synthetic */ SFMiYa(U080F u080f, long j10, int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(u080f, j10, i10, z10);
    }

    public static /* synthetic */ void z3luKc(SFMiYa sFMiYa, Wg91SLQ wg91SLQ, BcXKTU bcXKTU, float f10, IY86dI iY86dI, androidx.compose.ui.text.style.Lx1jI lx1jI, androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq5, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            f10 = Float.NaN;
        }
        sFMiYa.fk0tr(wg91SLQ, bcXKTU, f10, (i11 & 8) != 0 ? null : iY86dI, (i11 & 16) != 0 ? null : lx1jI, (i11 & 32) != 0 ? null : w7Cnq5, (i11 & 64) != 0 ? androidx.compose.ui.graphics.drawscope.XbU7b.osx7Pl0E.eszJ2B0a() : i10);
    }

    public final LNd998w aXYSYCVY() {
        return this.eszJ2B0a.ivfTYNl();
    }

    public final androidx.compose.ui.text.style.HicDZW bsO5Vo(int i10) {
        ceTXybVl(i10);
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(i10 == aXYSYCVY().length() ? CollectionsKt.getLastIndex(this.oZ7qYn) : Gyx10a.eszJ2B0a(this.oZ7qYn, i10));
        return aXWzg4r.ivfTYNl().eLbhX59K(aXWzg4r.jAM6dcNA(i10));
    }

    public final FjpcyPCD c1pvtY(int i10, int i11) {
        if (i10 >= 0 && i10 <= i11 && i11 <= aXYSYCVY().qLLw0g().length()) {
            if (i10 == i11) {
                return androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
            }
            FjpcyPCD fjpcyPCDEszJ2B0a = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
            Gyx10a.zDWsfFRp(this.oZ7qYn, ECK8f.aXYSYCVY(i10, i11), new AAnYcst(fjpcyPCDEszJ2B0a, i10, i11));
            return fjpcyPCDEszJ2B0a;
        }
        throw new IllegalArgumentException(("Start(" + i10 + ") or End(" + i11 + ") is out of range [0.." + aXYSYCVY().qLLw0g().length() + "), or start > end!").toString());
    }

    public final void ceTXybVl(int i10) {
        if (i10 < 0 || i10 > aXYSYCVY().qLLw0g().length()) {
            throw new IllegalArgumentException(("offset(" + i10 + ") is out of bounds [0, " + aXYSYCVY().length() + ']').toString());
        }
    }

    public final void d3penA(int i10) {
        if (i10 < 0 || i10 >= this.osx7Pl0E) {
            throw new IllegalArgumentException(("lineIndex(" + i10 + ") is out of bounds [0, " + this.osx7Pl0E + ')').toString());
        }
    }

    public final float dUI84() {
        if (this.oZ7qYn.isEmpty()) {
            return 0.0f;
        }
        return ((AXWzg4r) this.oZ7qYn.get(0)).ivfTYNl().osx7Pl0E();
    }

    public final List eImdmIyv() {
        return this.dUI84;
    }

    public final androidx.compose.ui.text.style.HicDZW eLbhX59K(int i10) {
        ceTXybVl(i10);
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(i10 == aXYSYCVY().length() ? CollectionsKt.getLastIndex(this.oZ7qYn) : Gyx10a.eszJ2B0a(this.oZ7qYn, i10));
        return aXWzg4r.ivfTYNl().nyeBEo(aXWzg4r.jAM6dcNA(i10));
    }

    public final float eTQUrp() {
        return this.zDWsfFRp;
    }

    public final void egsKh(int i10) {
        if (i10 < 0 || i10 >= aXYSYCVY().qLLw0g().length()) {
            throw new IllegalArgumentException(("offset(" + i10 + ") is out of bounds [0, " + aXYSYCVY().length() + ')').toString());
        }
    }

    public final float[] eszJ2B0a(long j10, float[] fArr, int i10) {
        egsKh(Kuh1mAB7.q1ORKN(j10));
        ceTXybVl(Kuh1mAB7.qLLw0g(j10));
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i10;
        Gyx10a.zDWsfFRp(this.oZ7qYn, j10, new MY3jR(j10, fArr, intRef, new Ref.FloatRef()));
        return fArr;
    }

    public final void fk0tr(Wg91SLQ wg91SLQ, BcXKTU bcXKTU, float f10, IY86dI iY86dI, androidx.compose.ui.text.style.Lx1jI lx1jI, androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq5, int i10) {
        androidx.compose.ui.text.platform.AAnYcst.eszJ2B0a(this, wg91SLQ, bcXKTU, f10, iY86dI, lx1jI, w7Cnq5, i10);
    }

    public final fu36n3.HicDZW ivfTYNl(int i10) {
        ceTXybVl(i10);
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(i10 == aXYSYCVY().length() ? CollectionsKt.getLastIndex(this.oZ7qYn) : Gyx10a.eszJ2B0a(this.oZ7qYn, i10));
        return aXWzg4r.zPJpxWz(aXWzg4r.ivfTYNl().mTWLV(aXWzg4r.jAM6dcNA(i10)));
    }

    public final float jAM6dcNA(int i10) {
        d3penA(i10);
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(Gyx10a.aXYSYCVY(this.oZ7qYn, i10));
        return aXWzg4r.ivfTYNl().oyaOvpOs(aXWzg4r.rtsRj(i10));
    }

    public final void jdF33N(Wg91SLQ wg91SLQ, long j10, IY86dI iY86dI, androidx.compose.ui.text.style.Lx1jI lx1jI, androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq5, int i10) {
        wg91SLQ.c1pvtY();
        List list = this.oZ7qYn;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            AXWzg4r aXWzg4r = (AXWzg4r) list.get(i11);
            aXWzg4r.ivfTYNl().rJCQt16(wg91SLQ, j10, iY86dI, lx1jI, w7Cnq5, i10);
            wg91SLQ.eLbhX59K(0.0f, aXWzg4r.ivfTYNl().getHeight());
        }
        wg91SLQ.rJCQt16();
    }

    public final long mK94T(fu36n3.HicDZW hicDZW, int i10, QChIE25g qChIE25g) {
        Kuh1mAB7.MY3jR mY3jR;
        Kuh1mAB7.MY3jR mY3jR2;
        int iELbhX59K = Gyx10a.eLbhX59K(this.oZ7qYn, hicDZW.q1ORKN());
        if (((AXWzg4r) this.oZ7qYn.get(iELbhX59K)).eszJ2B0a() >= hicDZW.ivfTYNl() || iELbhX59K == CollectionsKt.getLastIndex(this.oZ7qYn)) {
            AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(iELbhX59K);
            return AXWzg4r.q1ORKN(aXWzg4r, aXWzg4r.ivfTYNl().dUI84(aXWzg4r.mTWLV(hicDZW), i10, qChIE25g), false, 1, null);
        }
        int iELbhX59K2 = Gyx10a.eLbhX59K(this.oZ7qYn, hicDZW.ivfTYNl());
        long jEszJ2B0a = Kuh1mAB7.aXYSYCVY.eszJ2B0a();
        while (true) {
            mY3jR = Kuh1mAB7.aXYSYCVY;
            if (!Kuh1mAB7.dUI84(jEszJ2B0a, mY3jR.eszJ2B0a()) || iELbhX59K > iELbhX59K2) {
                break;
            }
            AXWzg4r aXWzg4r2 = (AXWzg4r) this.oZ7qYn.get(iELbhX59K);
            jEszJ2B0a = AXWzg4r.q1ORKN(aXWzg4r2, aXWzg4r2.ivfTYNl().dUI84(aXWzg4r2.mTWLV(hicDZW), i10, qChIE25g), false, 1, null);
            iELbhX59K++;
        }
        if (Kuh1mAB7.dUI84(jEszJ2B0a, mY3jR.eszJ2B0a())) {
            return mY3jR.eszJ2B0a();
        }
        long jEszJ2B0a2 = mY3jR.eszJ2B0a();
        while (true) {
            mY3jR2 = Kuh1mAB7.aXYSYCVY;
            if (!Kuh1mAB7.dUI84(jEszJ2B0a2, mY3jR2.eszJ2B0a()) || iELbhX59K > iELbhX59K2) {
                break;
            }
            AXWzg4r aXWzg4r3 = (AXWzg4r) this.oZ7qYn.get(iELbhX59K2);
            jEszJ2B0a2 = AXWzg4r.q1ORKN(aXWzg4r3, aXWzg4r3.ivfTYNl().dUI84(aXWzg4r3.mTWLV(hicDZW), i10, qChIE25g), false, 1, null);
            iELbhX59K2--;
        }
        return Kuh1mAB7.dUI84(jEszJ2B0a2, mY3jR2.eszJ2B0a()) ? jEszJ2B0a : ECK8f.aXYSYCVY(Kuh1mAB7.uYRSwDm(jEszJ2B0a), Kuh1mAB7.rjljd6i(jEszJ2B0a2));
    }

    public final int mTWLV(float f10) {
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(Gyx10a.eLbhX59K(this.oZ7qYn, f10));
        return aXWzg4r.zDWsfFRp() == 0 ? aXWzg4r.dUI84() : aXWzg4r.uYRSwDm(aXWzg4r.ivfTYNl().qLLw0g(aXWzg4r.oyaOvpOs(f10)));
    }

    public final int n84TFkA9(long j10) {
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(Gyx10a.eLbhX59K(this.oZ7qYn, fu36n3.W7Cnq5.uYRSwDm(j10)));
        return aXWzg4r.zDWsfFRp() == 0 ? aXWzg4r.osx7Pl0E() : aXWzg4r.uTIfLNK0(aXWzg4r.ivfTYNl().oZ7qYn(aXWzg4r.rJCQt16(j10)));
    }

    public final long nyeBEo(int i10) {
        ceTXybVl(i10);
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(i10 == aXYSYCVY().length() ? CollectionsKt.getLastIndex(this.oZ7qYn) : Gyx10a.eszJ2B0a(this.oZ7qYn, i10));
        return aXWzg4r.qLLw0g(aXWzg4r.ivfTYNl().ivfTYNl(aXWzg4r.jAM6dcNA(i10)), false);
    }

    public final float oZ7qYn() {
        return this.ivfTYNl;
    }

    public final boolean osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final float oyaOvpOs(int i10) {
        d3penA(i10);
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(Gyx10a.aXYSYCVY(this.oZ7qYn, i10));
        return aXWzg4r.yxejkub(aXWzg4r.ivfTYNl().zDWsfFRp(aXWzg4r.rtsRj(i10)));
    }

    public final float q1ORKN(int i10) {
        d3penA(i10);
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(Gyx10a.aXYSYCVY(this.oZ7qYn, i10));
        return aXWzg4r.yxejkub(aXWzg4r.ivfTYNl().uYRSwDm(aXWzg4r.rtsRj(i10)));
    }

    public final float qLLw0g() {
        if (this.oZ7qYn.isEmpty()) {
            return 0.0f;
        }
        AXWzg4r aXWzg4r = (AXWzg4r) CollectionsKt.last(this.oZ7qYn);
        return aXWzg4r.yxejkub(aXWzg4r.ivfTYNl().mK94T());
    }

    public final float rJCQt16(int i10) {
        d3penA(i10);
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(Gyx10a.aXYSYCVY(this.oZ7qYn, i10));
        return aXWzg4r.ivfTYNl().q1ORKN(aXWzg4r.rtsRj(i10));
    }

    public final float rjljd6i(int i10, boolean z10) {
        ceTXybVl(i10);
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(i10 == aXYSYCVY().length() ? CollectionsKt.getLastIndex(this.oZ7qYn) : Gyx10a.eszJ2B0a(this.oZ7qYn, i10));
        return aXWzg4r.ivfTYNl().sMxPLer(aXWzg4r.jAM6dcNA(i10), z10);
    }

    public final int rtsRj(int i10) {
        d3penA(i10);
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(Gyx10a.aXYSYCVY(this.oZ7qYn, i10));
        return aXWzg4r.uTIfLNK0(aXWzg4r.ivfTYNl().rjljd6i(aXWzg4r.rtsRj(i10)));
    }

    public final List sMxPLer() {
        return this.oZ7qYn;
    }

    public final int uTIfLNK0() {
        return this.osx7Pl0E;
    }

    public final int uYRSwDm(int i10, boolean z10) {
        d3penA(i10);
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(Gyx10a.aXYSYCVY(this.oZ7qYn, i10));
        return aXWzg4r.uTIfLNK0(aXWzg4r.ivfTYNl().zPJpxWz(aXWzg4r.rtsRj(i10), z10));
    }

    public final boolean wtGiK9b(int i10) {
        d3penA(i10);
        return ((AXWzg4r) this.oZ7qYn.get(Gyx10a.aXYSYCVY(this.oZ7qYn, i10))).ivfTYNl().jAM6dcNA(i10);
    }

    public final int yxejkub(int i10) {
        int iEszJ2B0a;
        if (i10 >= aXYSYCVY().length()) {
            iEszJ2B0a = CollectionsKt.getLastIndex(this.oZ7qYn);
        } else {
            iEszJ2B0a = i10 < 0 ? 0 : Gyx10a.eszJ2B0a(this.oZ7qYn, i10);
        }
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(iEszJ2B0a);
        return aXWzg4r.uYRSwDm(aXWzg4r.ivfTYNl().eTQUrp(aXWzg4r.jAM6dcNA(i10)));
    }

    public final fu36n3.HicDZW zDWsfFRp(int i10) {
        egsKh(i10);
        AXWzg4r aXWzg4r = (AXWzg4r) this.oZ7qYn.get(Gyx10a.eszJ2B0a(this.oZ7qYn, i10));
        return aXWzg4r.zPJpxWz(aXWzg4r.ivfTYNl().wtGiK9b(aXWzg4r.jAM6dcNA(i10)));
    }

    public final U080F zPJpxWz() {
        return this.eszJ2B0a;
    }

    public SFMiYa(U080F u080f, long j10, int i10, boolean z10) {
        boolean z11;
        this.eszJ2B0a = u080f;
        this.aXYSYCVY = i10;
        if (fxz8mb.AAnYcst.uYRSwDm(j10) != 0 || fxz8mb.AAnYcst.uTIfLNK0(j10) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        List listOsx7Pl0E = u080f.osx7Pl0E();
        int size = listOsx7Pl0E.size();
        int i11 = 0;
        float f10 = 0.0f;
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                z11 = false;
                break;
            }
            JmXmcSi jmXmcSi = (JmXmcSi) listOsx7Pl0E.get(i12);
            O5Z56VT6 o5z56vt6ELbhX59K = H8UuVVi.eLbhX59K(jmXmcSi.aXYSYCVY(), fxz8mb.RFQ3AA8.aXYSYCVY(0, fxz8mb.AAnYcst.q1ORKN(j10), 0, fxz8mb.AAnYcst.dUI84(j10) ? RangesKt.coerceAtLeast(fxz8mb.AAnYcst.qLLw0g(j10) - H8UuVVi.zDWsfFRp(f10), 0) : fxz8mb.AAnYcst.qLLw0g(j10), 5, null), this.aXYSYCVY - i11, z10);
            float height = f10 + o5z56vt6ELbhX59K.getHeight();
            int iRtsRj = i11 + o5z56vt6ELbhX59K.rtsRj();
            arrayList.add(new AXWzg4r(o5z56vt6ELbhX59K, jmXmcSi.eLbhX59K(), jmXmcSi.eszJ2B0a(), i11, iRtsRj, f10, height));
            if (o5z56vt6ELbhX59K.n84TFkA9() || (iRtsRj == this.aXYSYCVY && i12 != CollectionsKt.getLastIndex(this.eszJ2B0a.osx7Pl0E()))) {
                z11 = true;
                i11 = iRtsRj;
                f10 = height;
                break;
            } else {
                i12++;
                i11 = iRtsRj;
                f10 = height;
            }
        }
        this.ivfTYNl = f10;
        this.osx7Pl0E = i11;
        this.eLbhX59K = z11;
        this.oZ7qYn = arrayList;
        this.zDWsfFRp = fxz8mb.AAnYcst.q1ORKN(j10);
        List arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            AXWzg4r aXWzg4r = (AXWzg4r) arrayList.get(i13);
            List listJdF33N = aXWzg4r.ivfTYNl().jdF33N();
            ArrayList arrayList3 = new ArrayList(listJdF33N.size());
            int size3 = listJdF33N.size();
            for (int i14 = 0; i14 < size3; i14++) {
                fu36n3.HicDZW hicDZW = (fu36n3.HicDZW) listJdF33N.get(i14);
                arrayList3.add(hicDZW != null ? aXWzg4r.zPJpxWz(hicDZW) : null);
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
        }
        if (arrayList2.size() < this.eszJ2B0a.dUI84().size()) {
            int size4 = this.eszJ2B0a.dUI84().size() - arrayList2.size();
            ArrayList arrayList4 = new ArrayList(size4);
            for (int i15 = 0; i15 < size4; i15++) {
                arrayList4.add(null);
            }
            arrayList2 = CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList4);
        }
        this.dUI84 = arrayList2;
    }
}
