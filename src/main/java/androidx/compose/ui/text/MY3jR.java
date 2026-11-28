package androidx.compose.ui.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.graphics.TeLT1;
import androidx.compose.ui.graphics.Wg91SLQ;
import f5kfo1.FtRxP0tp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements O5Z56VT6 {
    public final int aXYSYCVY;
    public final List dUI84;
    public final boolean eLbhX59K;
    public final androidx.compose.ui.text.platform.LNd998w eszJ2B0a;
    public final FtRxP0tp ivfTYNl;
    public final CharSequence osx7Pl0E;
    public final long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ QChIE25g $inclusionStrategy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(QChIE25g qChIE25g) {
            super(2);
            this.$inclusionStrategy = qChIE25g;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Boolean invoke(RectF rectF, RectF rectF2) {
            return Boolean.valueOf(this.$inclusionStrategy.eszJ2B0a(TeLT1.osx7Pl0E(rectF), TeLT1.osx7Pl0E(rectF2)));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.text.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C0541MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[androidx.compose.ui.text.style.HicDZW.values().length];
            try {
                iArr[androidx.compose.ui.text.style.HicDZW.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.text.style.HicDZW.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public /* synthetic */ MY3jR(androidx.compose.ui.text.platform.LNd998w lNd998w, int i10, boolean z10, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(lNd998w, i10, z10, j10);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public float aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public FjpcyPCD bsO5Vo(int i10, int i11) {
        if (i10 >= 0 && i10 <= i11 && i11 <= this.osx7Pl0E.length()) {
            Path path = new Path();
            this.ivfTYNl.fk0tr(i10, i11, path);
            return androidx.compose.ui.graphics.VX4rr.eLbhX59K(path);
        }
        throw new IllegalArgumentException(("start(" + i10 + ") or end(" + i11 + ") is out of range [0.." + this.osx7Pl0E.length() + "], or start > end!").toString());
    }

    public final boolean ceTXybVl(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public final void d3penA(Wg91SLQ wg91SLQ) {
        Canvas canvasZDWsfFRp = androidx.compose.ui.graphics.Qq2TyU2J.zDWsfFRp(wg91SLQ);
        if (n84TFkA9()) {
            canvasZDWsfFRp.save();
            canvasZDWsfFRp.clipRect(0.0f, 0.0f, getWidth(), getHeight());
        }
        this.ivfTYNl.sgXstV(canvasZDWsfFRp);
        if (n84TFkA9()) {
            canvasZDWsfFRp.restore();
        }
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public long dUI84(fu36n3.HicDZW hicDZW, int i10, QChIE25g qChIE25g) {
        int[] iArrWtGiK9b = this.ivfTYNl.wtGiK9b(TeLT1.eLbhX59K(hicDZW), androidx.compose.ui.text.AAnYcst.jAM6dcNA(i10), new AAnYcst(qChIE25g));
        return iArrWtGiK9b == null ? Kuh1mAB7.aXYSYCVY.eszJ2B0a() : ECK8f.aXYSYCVY(iArrWtGiK9b[0], iArrWtGiK9b[1]);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public void eImdmIyv(Wg91SLQ wg91SLQ, BcXKTU bcXKTU, float f10, IY86dI iY86dI, androidx.compose.ui.text.style.Lx1jI lx1jI, androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq5, int i10) {
        int iAXYSYCVY = egsKh().aXYSYCVY();
        androidx.compose.ui.text.platform.W7Cnq5 w7Cnq5EgsKh = egsKh();
        w7Cnq5EgsKh.ivfTYNl(bcXKTU, fu36n3.SFMiYa.eszJ2B0a(getWidth(), getHeight()), f10);
        w7Cnq5EgsKh.oZ7qYn(iY86dI);
        w7Cnq5EgsKh.rjljd6i(lx1jI);
        w7Cnq5EgsKh.dUI84(w7Cnq5);
        w7Cnq5EgsKh.zDWsfFRp(i10);
        d3penA(wg91SLQ);
        egsKh().zDWsfFRp(iAXYSYCVY);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public androidx.compose.ui.text.style.HicDZW eLbhX59K(int i10) {
        return this.ivfTYNl.mK94T(this.ivfTYNl.rJCQt16(i10)) == 1 ? androidx.compose.ui.text.style.HicDZW.Ltr : androidx.compose.ui.text.style.HicDZW.Rtl;
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public int eTQUrp(int i10) {
        return this.ivfTYNl.rJCQt16(i10);
    }

    public final androidx.compose.ui.text.platform.W7Cnq5 egsKh() {
        return this.eszJ2B0a.qLLw0g();
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public float eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public float fk0tr(int i10) {
        return this.ivfTYNl.qLLw0g(i10);
    }

    public final FtRxP0tp gA0EO(int i10, int i11, TextUtils.TruncateAt truncateAt, int i12, int i13, int i14, int i15, int i16) {
        return new FtRxP0tp(this.osx7Pl0E, getWidth(), egsKh(), i10, truncateAt, this.eszJ2B0a.zPJpxWz(), 1.0f, 0.0f, androidx.compose.ui.text.platform.RFQ3AA8.aXYSYCVY(this.eszJ2B0a.rjljd6i()), true, i12, i14, i15, i16, i13, i11, null, null, this.eszJ2B0a.oZ7qYn(), 196736, null);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public float getHeight() {
        return this.ivfTYNl.osx7Pl0E();
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public float getWidth() {
        return fxz8mb.AAnYcst.q1ORKN(this.zDWsfFRp);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public long ivfTYNl(int i10) {
        hkbra00.HicDZW hicDZWCeTXybVl = this.ivfTYNl.ceTXybVl();
        return ECK8f.aXYSYCVY(hkbra00.GU39Hcg.aXYSYCVY(hicDZWCeTXybVl, i10), hkbra00.GU39Hcg.eszJ2B0a(hicDZWCeTXybVl, i10));
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public boolean jAM6dcNA(int i10) {
        return this.ivfTYNl.f4bPf(i10);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public List jdF33N() {
        return this.dUI84;
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public float mK94T() {
        return fk0tr(rtsRj() - 1);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public fu36n3.HicDZW mTWLV(int i10) {
        if (i10 >= 0 && i10 <= this.osx7Pl0E.length()) {
            float fNyeBEo = FtRxP0tp.nyeBEo(this.ivfTYNl, i10, false, 2, null);
            int iRJCQt16 = this.ivfTYNl.rJCQt16(i10);
            return new fu36n3.HicDZW(fNyeBEo, this.ivfTYNl.sMxPLer(iRJCQt16), fNyeBEo, this.ivfTYNl.q1ORKN(iRJCQt16));
        }
        throw new IllegalArgumentException(("offset(" + i10 + ") is out of bounds [0," + this.osx7Pl0E.length() + ']').toString());
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public boolean n84TFkA9() {
        return this.ivfTYNl.zDWsfFRp();
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public androidx.compose.ui.text.style.HicDZW nyeBEo(int i10) {
        return this.ivfTYNl.myMyVU(i10) ? androidx.compose.ui.text.style.HicDZW.Rtl : androidx.compose.ui.text.style.HicDZW.Ltr;
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public int oZ7qYn(long j10) {
        return this.ivfTYNl.eImdmIyv(this.ivfTYNl.jAM6dcNA((int) fu36n3.W7Cnq5.uYRSwDm(j10)), fu36n3.W7Cnq5.uTIfLNK0(j10));
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public float osx7Pl0E() {
        return fk0tr(0);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public float oyaOvpOs(int i10) {
        return this.ivfTYNl.n84TFkA9(i10);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public float q1ORKN(int i10) {
        return this.ivfTYNl.oyaOvpOs(i10);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public int qLLw0g(float f10) {
        return this.ivfTYNl.jAM6dcNA((int) f10);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public void rJCQt16(Wg91SLQ wg91SLQ, long j10, IY86dI iY86dI, androidx.compose.ui.text.style.Lx1jI lx1jI, androidx.compose.ui.graphics.drawscope.W7Cnq5 w7Cnq5, int i10) {
        int iAXYSYCVY = egsKh().aXYSYCVY();
        androidx.compose.ui.text.platform.W7Cnq5 w7Cnq5EgsKh = egsKh();
        w7Cnq5EgsKh.osx7Pl0E(j10);
        w7Cnq5EgsKh.oZ7qYn(iY86dI);
        w7Cnq5EgsKh.rjljd6i(lx1jI);
        w7Cnq5EgsKh.dUI84(w7Cnq5);
        w7Cnq5EgsKh.zDWsfFRp(i10);
        d3penA(wg91SLQ);
        egsKh().zDWsfFRp(iAXYSYCVY);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public int rjljd6i(int i10) {
        return this.ivfTYNl.bsO5Vo(i10);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public int rtsRj() {
        return this.ivfTYNl.uTIfLNK0();
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public float sMxPLer(int i10, boolean z10) {
        return z10 ? FtRxP0tp.nyeBEo(this.ivfTYNl, i10, false, 2, null) : FtRxP0tp.gA0EO(this.ivfTYNl, i10, false, 2, null);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public void uTIfLNK0(long j10, float[] fArr, int i10) {
        this.ivfTYNl.eszJ2B0a(Kuh1mAB7.q1ORKN(j10), Kuh1mAB7.qLLw0g(j10), fArr, i10);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public float uYRSwDm(int i10) {
        return this.ivfTYNl.q1ORKN(i10);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public fu36n3.HicDZW wtGiK9b(int i10) {
        if (i10 >= 0 && i10 < this.osx7Pl0E.length()) {
            RectF rectFELbhX59K = this.ivfTYNl.eLbhX59K(i10);
            return new fu36n3.HicDZW(rectFELbhX59K.left, rectFELbhX59K.top, rectFELbhX59K.right, rectFELbhX59K.bottom);
        }
        throw new IllegalArgumentException(("offset(" + i10 + ") is out of bounds [0," + this.osx7Pl0E.length() + ')').toString());
    }

    public final androidx.compose.ui.text.platform.style.AAnYcst[] z3luKc(FtRxP0tp ftRxP0tp) {
        if (!(ftRxP0tp.z3luKc() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceZ3luKc = ftRxP0tp.z3luKc();
        Intrinsics.checkNotNull(charSequenceZ3luKc, "null cannot be cast to non-null type android.text.Spanned");
        if (!ceTXybVl((Spanned) charSequenceZ3luKc, androidx.compose.ui.text.platform.style.AAnYcst.class)) {
            return null;
        }
        CharSequence charSequenceZ3luKc2 = ftRxP0tp.z3luKc();
        Intrinsics.checkNotNull(charSequenceZ3luKc2, "null cannot be cast to non-null type android.text.Spanned");
        return (androidx.compose.ui.text.platform.style.AAnYcst[]) ((Spanned) charSequenceZ3luKc2).getSpans(0, ftRxP0tp.z3luKc().length(), androidx.compose.ui.text.platform.style.AAnYcst.class);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public float zDWsfFRp(int i10) {
        return this.ivfTYNl.sMxPLer(i10);
    }

    @Override // androidx.compose.ui.text.O5Z56VT6
    public int zPJpxWz(int i10, boolean z10) {
        return z10 ? this.ivfTYNl.c1pvtY(i10) : this.ivfTYNl.mTWLV(i10);
    }

    public MY3jR(androidx.compose.ui.text.platform.LNd998w lNd998w, int i10, boolean z10, long j10) {
        MY3jR mY3jR;
        List listEmptyList;
        fu36n3.HicDZW hicDZW;
        float fSMxPLer;
        float fQLLw0g;
        int iAXYSYCVY;
        float fSMxPLer2;
        float fAXYSYCVY;
        float fQLLw0g2;
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = i10;
        this.eLbhX59K = z10;
        this.zDWsfFRp = j10;
        if (fxz8mb.AAnYcst.uTIfLNK0(j10) != 0 || fxz8mb.AAnYcst.uYRSwDm(j10) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i10 < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0");
        }
        ZTkvew3 zTkvew3Rjljd6i = lNd998w.rjljd6i();
        this.osx7Pl0E = androidx.compose.ui.text.AAnYcst.q1ORKN(zTkvew3Rjljd6i, z10) ? androidx.compose.ui.text.AAnYcst.zPJpxWz(lNd998w.osx7Pl0E()) : lNd998w.osx7Pl0E();
        int iUTIfLNK0 = androidx.compose.ui.text.AAnYcst.uTIfLNK0(zTkvew3Rjljd6i.nyeBEo());
        boolean zQLLw0g = androidx.compose.ui.text.style.JQAVH.qLLw0g(zTkvew3Rjljd6i.nyeBEo(), androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eLbhX59K());
        int iYxejkub = androidx.compose.ui.text.AAnYcst.yxejkub(zTkvew3Rjljd6i.c1pvtY().eLbhX59K());
        int iUYRSwDm = androidx.compose.ui.text.AAnYcst.uYRSwDm(androidx.compose.ui.text.style.XbU7b.oZ7qYn(zTkvew3Rjljd6i.oyaOvpOs()));
        int iMTWLV = androidx.compose.ui.text.AAnYcst.mTWLV(androidx.compose.ui.text.style.XbU7b.rjljd6i(zTkvew3Rjljd6i.oyaOvpOs()));
        int iRJCQt16 = androidx.compose.ui.text.AAnYcst.rJCQt16(androidx.compose.ui.text.style.XbU7b.zPJpxWz(zTkvew3Rjljd6i.oyaOvpOs()));
        TextUtils.TruncateAt truncateAt = z10 ? TextUtils.TruncateAt.END : null;
        FtRxP0tp ftRxP0tpGA0EO = gA0EO(iUTIfLNK0, zQLLw0g ? 1 : 0, truncateAt, i10, iYxejkub, iUYRSwDm, iMTWLV, iRJCQt16);
        if (!z10 || ftRxP0tpGA0EO.osx7Pl0E() <= fxz8mb.AAnYcst.qLLw0g(j10) || i10 <= 1) {
            mY3jR = this;
            mY3jR.ivfTYNl = ftRxP0tpGA0EO;
        } else {
            int iQLLw0g = androidx.compose.ui.text.AAnYcst.qLLw0g(ftRxP0tpGA0EO, fxz8mb.AAnYcst.qLLw0g(j10));
            if (iQLLw0g < 0 || iQLLw0g == i10) {
                mY3jR = this;
            } else {
                int iCoerceAtLeast = RangesKt.coerceAtLeast(iQLLw0g, 1);
                mY3jR = this;
                ftRxP0tpGA0EO = mY3jR.gA0EO(iUTIfLNK0, zQLLw0g ? 1 : 0, truncateAt, iCoerceAtLeast, iYxejkub, iUYRSwDm, iMTWLV, iRJCQt16);
            }
            mY3jR.ivfTYNl = ftRxP0tpGA0EO;
        }
        mY3jR.egsKh().ivfTYNl(zTkvew3Rjljd6i.rjljd6i(), fu36n3.SFMiYa.eszJ2B0a(mY3jR.getWidth(), mY3jR.getHeight()), zTkvew3Rjljd6i.osx7Pl0E());
        androidx.compose.ui.text.platform.style.AAnYcst[] aAnYcstArrZ3luKc = mY3jR.z3luKc(mY3jR.ivfTYNl);
        if (aAnYcstArrZ3luKc != null) {
            Iterator it2 = ArrayIteratorKt.iterator(aAnYcstArrZ3luKc);
            while (it2.hasNext()) {
                ((androidx.compose.ui.text.platform.style.AAnYcst) it2.next()).eLbhX59K(fu36n3.SFMiYa.eszJ2B0a(mY3jR.getWidth(), mY3jR.getHeight()));
            }
        }
        CharSequence charSequence = mY3jR.osx7Pl0E;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            boolean z11 = false;
            Object[] spans = spanned.getSpans(0, charSequence.length(), qgkgfg9t.JQAVH.class);
            ArrayList arrayList = new ArrayList(spans.length);
            int length = spans.length;
            int i11 = 0;
            while (i11 < length) {
                qgkgfg9t.JQAVH jqavh = (qgkgfg9t.JQAVH) spans[i11];
                int spanStart = spanned.getSpanStart(jqavh);
                int spanEnd = spanned.getSpanEnd(jqavh);
                int iRJCQt17 = mY3jR.ivfTYNl.rJCQt16(spanStart);
                boolean z12 = iRJCQt17 >= mY3jR.aXYSYCVY ? true : z11;
                boolean z13 = (mY3jR.ivfTYNl.uYRSwDm(iRJCQt17) <= 0 || spanEnd <= mY3jR.ivfTYNl.yxejkub(iRJCQt17)) ? z11 : true;
                boolean z14 = spanEnd > mY3jR.ivfTYNl.mTWLV(iRJCQt17) ? true : z11;
                if (z13 || z14 || z12) {
                    hicDZW = null;
                } else {
                    int i12 = C0541MY3jR.eszJ2B0a[mY3jR.nyeBEo(spanStart).ordinal()];
                    if (i12 == 1) {
                        fSMxPLer = mY3jR.sMxPLer(spanStart, true);
                    } else {
                        if (i12 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fSMxPLer = mY3jR.sMxPLer(spanStart, true) - jqavh.zDWsfFRp();
                    }
                    float fZDWsfFRp = jqavh.zDWsfFRp() + fSMxPLer;
                    FtRxP0tp ftRxP0tp = mY3jR.ivfTYNl;
                    switch (jqavh.eLbhX59K()) {
                        case 0:
                            fQLLw0g = ftRxP0tp.qLLw0g(iRJCQt17);
                            iAXYSYCVY = jqavh.aXYSYCVY();
                            fSMxPLer2 = fQLLw0g - iAXYSYCVY;
                            hicDZW = new fu36n3.HicDZW(fSMxPLer, fSMxPLer2, fZDWsfFRp, jqavh.aXYSYCVY() + fSMxPLer2);
                            break;
                        case 1:
                            fSMxPLer2 = ftRxP0tp.sMxPLer(iRJCQt17);
                            hicDZW = new fu36n3.HicDZW(fSMxPLer, fSMxPLer2, fZDWsfFRp, jqavh.aXYSYCVY() + fSMxPLer2);
                            break;
                        case 2:
                            fQLLw0g = ftRxP0tp.q1ORKN(iRJCQt17);
                            iAXYSYCVY = jqavh.aXYSYCVY();
                            fSMxPLer2 = fQLLw0g - iAXYSYCVY;
                            hicDZW = new fu36n3.HicDZW(fSMxPLer, fSMxPLer2, fZDWsfFRp, jqavh.aXYSYCVY() + fSMxPLer2);
                            break;
                        case 3:
                            fSMxPLer2 = ((ftRxP0tp.sMxPLer(iRJCQt17) + ftRxP0tp.q1ORKN(iRJCQt17)) - jqavh.aXYSYCVY()) / 2;
                            hicDZW = new fu36n3.HicDZW(fSMxPLer, fSMxPLer2, fZDWsfFRp, jqavh.aXYSYCVY() + fSMxPLer2);
                            break;
                        case 4:
                            fAXYSYCVY = jqavh.eszJ2B0a().ascent;
                            fQLLw0g2 = ftRxP0tp.qLLw0g(iRJCQt17);
                            fSMxPLer2 = fAXYSYCVY + fQLLw0g2;
                            hicDZW = new fu36n3.HicDZW(fSMxPLer, fSMxPLer2, fZDWsfFRp, jqavh.aXYSYCVY() + fSMxPLer2);
                            break;
                        case 5:
                            fQLLw0g = jqavh.eszJ2B0a().descent + ftRxP0tp.qLLw0g(iRJCQt17);
                            iAXYSYCVY = jqavh.aXYSYCVY();
                            fSMxPLer2 = fQLLw0g - iAXYSYCVY;
                            hicDZW = new fu36n3.HicDZW(fSMxPLer, fSMxPLer2, fZDWsfFRp, jqavh.aXYSYCVY() + fSMxPLer2);
                            break;
                        case 6:
                            Paint.FontMetricsInt fontMetricsIntEszJ2B0a = jqavh.eszJ2B0a();
                            fAXYSYCVY = ((fontMetricsIntEszJ2B0a.ascent + fontMetricsIntEszJ2B0a.descent) - jqavh.aXYSYCVY()) / 2;
                            fQLLw0g2 = ftRxP0tp.qLLw0g(iRJCQt17);
                            fSMxPLer2 = fAXYSYCVY + fQLLw0g2;
                            hicDZW = new fu36n3.HicDZW(fSMxPLer, fSMxPLer2, fZDWsfFRp, jqavh.aXYSYCVY() + fSMxPLer2);
                            break;
                        default:
                            throw new IllegalStateException("unexpected verticalAlignment");
                    }
                }
                arrayList.add(hicDZW);
                i11++;
                z11 = false;
            }
            listEmptyList = arrayList;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        mY3jR.dUI84 = listEmptyList;
    }
}
