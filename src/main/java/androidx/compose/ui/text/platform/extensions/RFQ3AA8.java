package androidx.compose.ui.text.platform.extensions;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import androidx.compose.ui.graphics.BB13E1gA;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.graphics.O4dWSEah;
import androidx.compose.ui.text.EY5bX;
import androidx.compose.ui.text.ItX6BnZf;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.font.IMpOqqn;
import androidx.compose.ui.text.font.PGzD6265;
import androidx.compose.ui.text.font.VI3TfJlk;
import androidx.compose.ui.text.font.ZKBAd;
import androidx.compose.ui.text.style.GU39Hcg;
import androidx.compose.ui.text.style.Gyx10a;
import androidx.compose.ui.text.style.Lx1jI;
import fxz8mb.H8UuVVi;
import fxz8mb.Jg4Z0Io9;
import fxz8mb.XR9Xco;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import qgkgfg9t.Bv3FS;
import qgkgfg9t.SFMiYa;
import qgkgfg9t.U080F;
import qgkgfg9t.VVpVRy;
import qgkgfg9t.W7Cnq5;
import qgkgfg9t.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function3 {
        final /* synthetic */ Function4<VI3TfJlk, ZKBAd, IMpOqqn, PGzD6265, Typeface> $resolveTypeface;
        final /* synthetic */ Spannable $this_setFontAttributes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Spannable spannable, Function4<? super VI3TfJlk, ? super ZKBAd, ? super IMpOqqn, ? super PGzD6265, ? extends Typeface> function4) {
            super(3);
            this.$this_setFontAttributes = spannable;
            this.$resolveTypeface = function4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((EY5bX) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(EY5bX eY5bX, int i10, int i11) {
            Spannable spannable = this.$this_setFontAttributes;
            Function4<VI3TfJlk, ZKBAd, IMpOqqn, PGzD6265, Typeface> function4 = this.$resolveTypeface;
            VI3TfJlk vI3TfJlkRjljd6i = eY5bX.rjljd6i();
            ZKBAd zKBAdUYRSwDm = eY5bX.uYRSwDm();
            if (zKBAdUYRSwDm == null) {
                zKBAdUYRSwDm = ZKBAd.vo5p9AUA.dUI84();
            }
            IMpOqqn iMpOqqnQ1ORKN = eY5bX.q1ORKN();
            IMpOqqn iMpOqqnELbhX59K = IMpOqqn.eLbhX59K(iMpOqqnQ1ORKN != null ? iMpOqqnQ1ORKN.rjljd6i() : IMpOqqn.aXYSYCVY.aXYSYCVY());
            PGzD6265 pGzD6265UTIfLNK0 = eY5bX.uTIfLNK0();
            spannable.setSpan(new U080F(function4.invoke(vI3TfJlkRjljd6i, zKBAdUYRSwDm, iMpOqqnELbhX59K, PGzD6265.ivfTYNl(pGzD6265UTIfLNK0 != null ? pGzD6265UTIfLNK0.uTIfLNK0() : PGzD6265.aXYSYCVY.eszJ2B0a()))), i10, i11, 33);
        }
    }

    public static final void aXYSYCVY(EY5bX eY5bX, List list, Function3 function3) {
        if (list.size() <= 1) {
            if (list.isEmpty()) {
                return;
            }
            function3.invoke(osx7Pl0E(eY5bX, (EY5bX) ((androidx.compose.ui.text.LNd998w.RFQ3AA8) list.get(0)).ivfTYNl()), Integer.valueOf(((androidx.compose.ui.text.LNd998w.RFQ3AA8) list.get(0)).osx7Pl0E()), Integer.valueOf(((androidx.compose.ui.text.LNd998w.RFQ3AA8) list.get(0)).zDWsfFRp()));
            return;
        }
        int size = list.size();
        int i10 = size * 2;
        Integer[] numArr = new Integer[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            numArr[i11] = 0;
        }
        int size2 = list.size();
        for (int i12 = 0; i12 < size2; i12++) {
            androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) list.get(i12);
            numArr[i12] = Integer.valueOf(rfq3aa8.osx7Pl0E());
            numArr[i12 + size] = Integer.valueOf(rfq3aa8.zDWsfFRp());
        }
        ArraysKt.sort((Object[]) numArr);
        int iIntValue = ((Number) ArraysKt.first(numArr)).intValue();
        for (int i13 = 0; i13 < i10; i13++) {
            Integer num = numArr[i13];
            int iIntValue2 = num.intValue();
            if (iIntValue2 != iIntValue) {
                int size3 = list.size();
                EY5bX eY5bXOsx7Pl0E = eY5bX;
                for (int i14 = 0; i14 < size3; i14++) {
                    androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa9 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) list.get(i14);
                    if (rfq3aa9.osx7Pl0E() != rfq3aa9.zDWsfFRp() && androidx.compose.ui.text.N1vNRFSd.q1ORKN(iIntValue, iIntValue2, rfq3aa9.osx7Pl0E(), rfq3aa9.zDWsfFRp())) {
                        eY5bXOsx7Pl0E = osx7Pl0E(eY5bXOsx7Pl0E, (EY5bX) rfq3aa9.ivfTYNl());
                    }
                }
                if (eY5bXOsx7Pl0E != null) {
                    function3.invoke(eY5bXOsx7Pl0E, Integer.valueOf(iIntValue), num);
                }
                iIntValue = iIntValue2;
            }
        }
    }

    public static final void bsO5Vo(Spannable spannable, androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8, fxz8mb.LNd998w lNd998w) {
        int iOsx7Pl0E = rfq3aa8.osx7Pl0E();
        int iZDWsfFRp = rfq3aa8.zDWsfFRp();
        EY5bX eY5bX = (EY5bX) rfq3aa8.ivfTYNl();
        rjljd6i(spannable, eY5bX.ivfTYNl(), iOsx7Pl0E, iZDWsfFRp);
        qLLw0g(spannable, eY5bX.dUI84(), iOsx7Pl0E, iZDWsfFRp);
        zPJpxWz(spannable, eY5bX.osx7Pl0E(), eY5bX.eLbhX59K(), iOsx7Pl0E, iZDWsfFRp);
        c1pvtY(spannable, eY5bX.rtsRj(), iOsx7Pl0E, iZDWsfFRp);
        yxejkub(spannable, eY5bX.qLLw0g(), lNd998w, iOsx7Pl0E, iZDWsfFRp);
        uYRSwDm(spannable, eY5bX.zPJpxWz(), iOsx7Pl0E, iZDWsfFRp);
        mTWLV(spannable, eY5bX.n84TFkA9(), iOsx7Pl0E, iZDWsfFRp);
        rtsRj(spannable, eY5bX.mTWLV(), iOsx7Pl0E, iZDWsfFRp);
        oZ7qYn(spannable, eY5bX.zDWsfFRp(), iOsx7Pl0E, iZDWsfFRp);
        oyaOvpOs(spannable, eY5bX.jAM6dcNA(), iOsx7Pl0E, iZDWsfFRp);
        q1ORKN(spannable, eY5bX.oZ7qYn(), iOsx7Pl0E, iZDWsfFRp);
    }

    public static final void c1pvtY(Spannable spannable, Lx1jI lx1jI, int i10, int i11) {
        if (lx1jI != null) {
            Lx1jI.MY3jR mY3jR = Lx1jI.aXYSYCVY;
            n84TFkA9(spannable, new SFMiYa(lx1jI.zDWsfFRp(mY3jR.zDWsfFRp()), lx1jI.zDWsfFRp(mY3jR.aXYSYCVY())), i10, i11);
        }
    }

    public static final float dUI84(long j10, float f10, fxz8mb.LNd998w lNd998w) {
        float fOZ7qYn;
        long jDUI84 = Jg4Z0Io9.dUI84(j10);
        H8UuVVi.MY3jR mY3jR = H8UuVVi.aXYSYCVY;
        if (H8UuVVi.dUI84(jDUI84, mY3jR.aXYSYCVY())) {
            if (!ivfTYNl(lNd998w)) {
                return lNd998w.r1Qlf(j10);
            }
            fOZ7qYn = Jg4Z0Io9.oZ7qYn(j10) / Jg4Z0Io9.oZ7qYn(lNd998w.rrOpSI(f10));
        } else {
            if (!H8UuVVi.dUI84(jDUI84, mY3jR.eszJ2B0a())) {
                return Float.NaN;
            }
            fOZ7qYn = Jg4Z0Io9.oZ7qYn(j10);
        }
        return fOZ7qYn * f10;
    }

    public static final void eImdmIyv(Spannable spannable, Gyx10a gyx10a, float f10, fxz8mb.LNd998w lNd998w) {
        float fOZ7qYn;
        if (gyx10a != null) {
            if ((Jg4Z0Io9.ivfTYNl(gyx10a.aXYSYCVY(), XR9Xco.rjljd6i(0)) && Jg4Z0Io9.ivfTYNl(gyx10a.eLbhX59K(), XR9Xco.rjljd6i(0))) || XR9Xco.zPJpxWz(gyx10a.aXYSYCVY()) || XR9Xco.zPJpxWz(gyx10a.eLbhX59K())) {
                return;
            }
            long jDUI84 = Jg4Z0Io9.dUI84(gyx10a.aXYSYCVY());
            H8UuVVi.MY3jR mY3jR = H8UuVVi.aXYSYCVY;
            float fOZ7qYn2 = 0.0f;
            if (H8UuVVi.dUI84(jDUI84, mY3jR.aXYSYCVY())) {
                fOZ7qYn = lNd998w.r1Qlf(gyx10a.aXYSYCVY());
            } else {
                fOZ7qYn = H8UuVVi.dUI84(jDUI84, mY3jR.eszJ2B0a()) ? Jg4Z0Io9.oZ7qYn(gyx10a.aXYSYCVY()) * f10 : 0.0f;
            }
            long jDUI85 = Jg4Z0Io9.dUI84(gyx10a.eLbhX59K());
            if (H8UuVVi.dUI84(jDUI85, mY3jR.aXYSYCVY())) {
                fOZ7qYn2 = lNd998w.r1Qlf(gyx10a.eLbhX59K());
            } else if (H8UuVVi.dUI84(jDUI85, mY3jR.eszJ2B0a())) {
                fOZ7qYn2 = Jg4Z0Io9.oZ7qYn(gyx10a.eLbhX59K()) * f10;
            }
            n84TFkA9(spannable, new LeadingMarginSpan.Standard((int) Math.ceil(fOZ7qYn), (int) Math.ceil(fOZ7qYn2)), 0, spannable.length());
        }
    }

    public static final boolean eLbhX59K(EY5bX eY5bX) {
        long jDUI84 = Jg4Z0Io9.dUI84(eY5bX.yxejkub());
        H8UuVVi.MY3jR mY3jR = H8UuVVi.aXYSYCVY;
        return H8UuVVi.dUI84(jDUI84, mY3jR.aXYSYCVY()) || H8UuVVi.dUI84(Jg4Z0Io9.dUI84(eY5bX.yxejkub()), mY3jR.eszJ2B0a());
    }

    public static final MetricAffectingSpan eszJ2B0a(long j10, fxz8mb.LNd998w lNd998w) {
        long jDUI84 = Jg4Z0Io9.dUI84(j10);
        H8UuVVi.MY3jR mY3jR = H8UuVVi.aXYSYCVY;
        if (H8UuVVi.dUI84(jDUI84, mY3jR.aXYSYCVY())) {
            return new XbU7b(lNd998w.r1Qlf(j10));
        }
        if (H8UuVVi.dUI84(jDUI84, mY3jR.eszJ2B0a())) {
            return new qgkgfg9t.N1vNRFSd(Jg4Z0Io9.oZ7qYn(j10));
        }
        return null;
    }

    public static final boolean ivfTYNl(fxz8mb.LNd998w lNd998w) {
        return ((double) lNd998w.hdY4U1I()) > 1.05d;
    }

    public static final void jAM6dcNA(Spannable spannable, long j10, float f10, fxz8mb.LNd998w lNd998w) {
        float fDUI84 = dUI84(j10, f10, lNd998w);
        if (Float.isNaN(fDUI84)) {
            return;
        }
        n84TFkA9(spannable, new W7Cnq5(fDUI84), 0, spannable.length());
    }

    public static final void mTWLV(Spannable spannable, androidx.compose.ui.text.style.U080F u080f, int i10, int i11) {
        if (u080f != null) {
            n84TFkA9(spannable, new ScaleXSpan(u080f.aXYSYCVY()), i10, i11);
            n84TFkA9(spannable, new VVpVRy(u080f.eLbhX59K()), i10, i11);
        }
    }

    public static final void n84TFkA9(Spannable spannable, Object obj, int i10, int i11) {
        spannable.setSpan(obj, i10, i11, 33);
    }

    public static final void oZ7qYn(Spannable spannable, long j10, int i10, int i11) {
        if (j10 != 16) {
            n84TFkA9(spannable, new BackgroundColorSpan(IvVqPzQ.qLLw0g(j10)), i10, i11);
        }
    }

    public static final EY5bX osx7Pl0E(EY5bX eY5bX, EY5bX eY5bX2) {
        return eY5bX == null ? eY5bX2 : eY5bX.eImdmIyv(eY5bX2);
    }

    public static final void oyaOvpOs(Spannable spannable, IY86dI iY86dI, int i10, int i11) {
        if (iY86dI != null) {
            n84TFkA9(spannable, new Bv3FS(IvVqPzQ.qLLw0g(iY86dI.eLbhX59K()), fu36n3.W7Cnq5.uTIfLNK0(iY86dI.zDWsfFRp()), fu36n3.W7Cnq5.uYRSwDm(iY86dI.zDWsfFRp()), LNd998w.aXYSYCVY(iY86dI.aXYSYCVY())), i10, i11);
        }
    }

    public static final void q1ORKN(Spannable spannable, androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq5, int i10, int i11) {
        if (w7Cnq5 != null) {
            n84TFkA9(spannable, new androidx.compose.ui.text.platform.style.MY3jR(w7Cnq5), i10, i11);
        }
    }

    public static final void qLLw0g(Spannable spannable, long j10, int i10, int i11) {
        if (j10 != 16) {
            n84TFkA9(spannable, new ForegroundColorSpan(IvVqPzQ.qLLw0g(j10)), i10, i11);
        }
    }

    public static final void rJCQt16(Spannable spannable, long j10, float f10, fxz8mb.LNd998w lNd998w, GU39Hcg gU39Hcg) {
        float fDUI84 = dUI84(j10, f10, lNd998w);
        if (Float.isNaN(fDUI84)) {
            return;
        }
        n84TFkA9(spannable, new qgkgfg9t.GU39Hcg(fDUI84, 0, (spannable.length() == 0 || StringsKt.last(spannable) == '\n') ? spannable.length() + 1 : spannable.length(), GU39Hcg.RFQ3AA8.osx7Pl0E(gU39Hcg.eLbhX59K()), GU39Hcg.RFQ3AA8.dUI84(gU39Hcg.eLbhX59K()), gU39Hcg.aXYSYCVY()), 0, spannable.length());
    }

    public static final void rjljd6i(Spannable spannable, androidx.compose.ui.text.style.MY3jR mY3jR, int i10, int i11) {
        if (mY3jR != null) {
            n84TFkA9(spannable, new qgkgfg9t.MY3jR(mY3jR.zPJpxWz()), i10, i11);
        }
    }

    public static final void rtsRj(Spannable spannable, yerx2.N1vNRFSd n1vNRFSd, int i10, int i11) {
        if (n1vNRFSd != null) {
            n84TFkA9(spannable, androidx.compose.ui.text.platform.extensions.MY3jR.eszJ2B0a.eszJ2B0a(n1vNRFSd), i10, i11);
        }
    }

    public static final void sMxPLer(Spannable spannable, ZTkvew3 zTkvew3, List list, fxz8mb.LNd998w lNd998w, Function4 function4) {
        MetricAffectingSpan metricAffectingSpanEszJ2B0a;
        uTIfLNK0(spannable, zTkvew3, list, function4);
        int size = list.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) list.get(i10);
            int iOsx7Pl0E = rfq3aa8.osx7Pl0E();
            int iZDWsfFRp = rfq3aa8.zDWsfFRp();
            if (iOsx7Pl0E >= 0 && iOsx7Pl0E < spannable.length() && iZDWsfFRp > iOsx7Pl0E && iZDWsfFRp <= spannable.length()) {
                bsO5Vo(spannable, rfq3aa8, lNd998w);
                if (eLbhX59K((EY5bX) rfq3aa8.ivfTYNl())) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            int size2 = list.size();
            for (int i11 = 0; i11 < size2; i11++) {
                androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa9 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) list.get(i11);
                int iOsx7Pl0E2 = rfq3aa9.osx7Pl0E();
                int iZDWsfFRp2 = rfq3aa9.zDWsfFRp();
                EY5bX eY5bX = (EY5bX) rfq3aa9.ivfTYNl();
                if (iOsx7Pl0E2 >= 0 && iOsx7Pl0E2 < spannable.length() && iZDWsfFRp2 > iOsx7Pl0E2 && iZDWsfFRp2 <= spannable.length() && (metricAffectingSpanEszJ2B0a = eszJ2B0a(eY5bX.yxejkub(), lNd998w)) != null) {
                    n84TFkA9(spannable, metricAffectingSpanEszJ2B0a, iOsx7Pl0E2, iZDWsfFRp2);
                }
            }
        }
    }

    public static final void uTIfLNK0(Spannable spannable, ZTkvew3 zTkvew3, List list, Function4 function4) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.text.LNd998w.RFQ3AA8) obj;
            if (LNd998w.zDWsfFRp((EY5bX) rfq3aa8.ivfTYNl()) || ((EY5bX) rfq3aa8.ivfTYNl()).uTIfLNK0() != null) {
                arrayList.add(obj);
            }
        }
        aXYSYCVY(zDWsfFRp(zTkvew3) ? new EY5bX(0L, 0L, zTkvew3.rJCQt16(), zTkvew3.yxejkub(), zTkvew3.mTWLV(), zTkvew3.q1ORKN(), (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (Lx1jI) null, (IY86dI) null, (ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65475, (DefaultConstructorMarker) null) : null, arrayList, new MY3jR(spannable, function4));
    }

    public static final void uYRSwDm(Spannable spannable, String str, int i10, int i11) {
        if (str != null) {
            n84TFkA9(spannable, new qgkgfg9t.AAnYcst(str), i10, i11);
        }
    }

    public static final void yxejkub(Spannable spannable, long j10, fxz8mb.LNd998w lNd998w, int i10, int i11) {
        long jDUI84 = Jg4Z0Io9.dUI84(j10);
        H8UuVVi.MY3jR mY3jR = H8UuVVi.aXYSYCVY;
        if (H8UuVVi.dUI84(jDUI84, mY3jR.aXYSYCVY())) {
            n84TFkA9(spannable, new AbsoluteSizeSpan(MathKt.roundToInt(lNd998w.r1Qlf(j10)), false), i10, i11);
        } else if (H8UuVVi.dUI84(jDUI84, mY3jR.eszJ2B0a())) {
            n84TFkA9(spannable, new RelativeSizeSpan(Jg4Z0Io9.oZ7qYn(j10)), i10, i11);
        }
    }

    public static final boolean zDWsfFRp(ZTkvew3 zTkvew3) {
        return LNd998w.zDWsfFRp(zTkvew3.fIz14cTt()) || zTkvew3.mTWLV() != null;
    }

    public static final void zPJpxWz(Spannable spannable, BcXKTU bcXKTU, float f10, int i10, int i11) {
        if (bcXKTU != null) {
            if (bcXKTU instanceof BB13E1gA) {
                qLLw0g(spannable, ((BB13E1gA) bcXKTU).eszJ2B0a(), i10, i11);
            } else if (bcXKTU instanceof O4dWSEah) {
                n84TFkA9(spannable, new androidx.compose.ui.text.platform.style.AAnYcst((O4dWSEah) bcXKTU, f10), i10, i11);
            }
        }
    }
}
