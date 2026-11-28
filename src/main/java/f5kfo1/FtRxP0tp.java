package f5kfo1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FtRxP0tp {
    public final boolean aXYSYCVY;
    public final Layout dUI84;
    public final boolean eLbhX59K;
    public final TextPaint eszJ2B0a;
    public final boolean ivfTYNl;
    public UjGBKKw jAM6dcNA;
    public final qgkgfg9t.GU39Hcg[] mTWLV;
    public final int oZ7qYn;
    public hkbra00.HicDZW osx7Pl0E;
    public final float q1ORKN;
    public final float qLLw0g;
    public final Rect rJCQt16;
    public final int rjljd6i;
    public final boolean uTIfLNK0;
    public final Paint.FontMetricsInt uYRSwDm;
    public final int yxejkub;
    public final QChIE25g zDWsfFRp;
    public final int zPJpxWz;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [int] */
    /* JADX WARN: Type inference failed for: r14v7 */
    public FtRxP0tp(CharSequence charSequence, float f10, TextPaint textPaint, int i10, TextUtils.TruncateAt truncateAt, int i11, float f11, float f12, boolean z10, boolean z11, int i12, int i13, int i14, int i15, int i16, int i17, int[] iArr, int[] iArr2, QChIE25g qChIE25g) {
        TextPaint textPaint2;
        int i18;
        boolean z12;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layoutEszJ2B0a;
        this.eszJ2B0a = textPaint;
        this.aXYSYCVY = z10;
        this.eLbhX59K = z11;
        this.zDWsfFRp = qChIE25g;
        this.rJCQt16 = new Rect();
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicQLLw0g = VaiTyLF.qLLw0g(i11);
        Layout.Alignment alignmentEszJ2B0a = D4KLUvX.eszJ2B0a.eszJ2B0a(i10);
        boolean z13 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, qgkgfg9t.MY3jR.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsEszJ2B0a = qChIE25g.eszJ2B0a();
            double d10 = f10;
            int iCeil = (int) Math.ceil(d10);
            if (metricsEszJ2B0a == null || qChIE25g.aXYSYCVY() > f10 || z13) {
                this.uTIfLNK0 = false;
                Q5YIo q5YIo = Q5YIo.eszJ2B0a;
                int length2 = charSequence.length();
                int iCeil2 = (int) Math.ceil(d10);
                textPaint2 = textPaint;
                i18 = i12;
                z12 = false;
                textDirectionHeuristic = textDirectionHeuristicQLLw0g;
                layoutEszJ2B0a = q5YIo.eszJ2B0a(charSequence, textPaint2, iCeil, 0, length2, textDirectionHeuristic, alignmentEszJ2B0a, i18, truncateAt, iCeil2, f11, f12, i17, z10, z11, i13, i14, i15, i16, iArr, iArr2);
            } else {
                this.uTIfLNK0 = true;
                textPaint2 = textPaint;
                i18 = i12;
                layoutEszJ2B0a = Lx1jI.eszJ2B0a.eszJ2B0a(charSequence, textPaint, iCeil, metricsEszJ2B0a, alignmentEszJ2B0a, z10, z11, truncateAt, iCeil);
                textDirectionHeuristic = textDirectionHeuristicQLLw0g;
                z12 = false;
            }
            this.dUI84 = layoutEszJ2B0a;
            Trace.endSection();
            int iMin = Math.min(layoutEszJ2B0a.getLineCount(), i18);
            this.oZ7qYn = iMin;
            int i19 = iMin - 1;
            this.ivfTYNl = (iMin >= i18 && (layoutEszJ2B0a.getEllipsisCount(i19) > 0 || layoutEszJ2B0a.getLineEnd(i19) != charSequence.length())) ? true : z12;
            long jQ1ORKN = VaiTyLF.q1ORKN(this);
            qgkgfg9t.GU39Hcg[] gU39HcgArrZPJpxWz = VaiTyLF.zPJpxWz(this);
            this.mTWLV = gU39HcgArrZPJpxWz;
            long jRjljd6i = gU39HcgArrZPJpxWz != null ? VaiTyLF.rjljd6i(gU39HcgArrZPJpxWz) : VaiTyLF.aXYSYCVY;
            this.rjljd6i = Math.max(ROakya.eLbhX59K(jQ1ORKN), ROakya.eLbhX59K(jRjljd6i));
            this.zPJpxWz = Math.max(ROakya.aXYSYCVY(jQ1ORKN), ROakya.aXYSYCVY(jRjljd6i));
            Paint.FontMetricsInt fontMetricsIntOZ7qYn = VaiTyLF.oZ7qYn(this, textPaint2, textDirectionHeuristic, gU39HcgArrZPJpxWz);
            this.yxejkub = fontMetricsIntOZ7qYn != null ? fontMetricsIntOZ7qYn.bottom - ((int) rtsRj(i19)) : z12;
            this.uYRSwDm = fontMetricsIntOZ7qYn;
            this.qLLw0g = qgkgfg9t.LNd998w.aXYSYCVY(layoutEszJ2B0a, i19, null, 2, null);
            this.q1ORKN = qgkgfg9t.LNd998w.zDWsfFRp(layoutEszJ2B0a, i19, null, 2, null);
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public static /* synthetic */ float gA0EO(FtRxP0tp ftRxP0tp, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return ftRxP0tp.jdF33N(i10, z10);
    }

    public static /* synthetic */ float nyeBEo(FtRxP0tp ftRxP0tp, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return ftRxP0tp.eTQUrp(i10, z10);
    }

    public final void aXYSYCVY(int i10, float[] fArr) {
        float fZDWsfFRp;
        float fIvfTYNl;
        int iBsO5Vo = bsO5Vo(i10);
        int iMTWLV = mTWLV(i10);
        if (fArr.length < (iMTWLV - iBsO5Vo) * 2) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        AfGFIA afGFIA = new AfGFIA(this);
        int i11 = 0;
        boolean z10 = mK94T(i10) == 1;
        while (iBsO5Vo < iMTWLV) {
            boolean zMyMyVU = myMyVU(iBsO5Vo);
            if (z10 && !zMyMyVU) {
                fZDWsfFRp = afGFIA.aXYSYCVY(iBsO5Vo);
                fIvfTYNl = afGFIA.eLbhX59K(iBsO5Vo + 1);
            } else if (z10 && zMyMyVU) {
                fIvfTYNl = afGFIA.zDWsfFRp(iBsO5Vo);
                fZDWsfFRp = afGFIA.ivfTYNl(iBsO5Vo + 1);
            } else if (zMyMyVU) {
                fIvfTYNl = afGFIA.aXYSYCVY(iBsO5Vo);
                fZDWsfFRp = afGFIA.eLbhX59K(iBsO5Vo + 1);
            } else {
                fZDWsfFRp = afGFIA.zDWsfFRp(iBsO5Vo);
                fIvfTYNl = afGFIA.ivfTYNl(iBsO5Vo + 1);
            }
            fArr[i11] = fZDWsfFRp;
            fArr[i11 + 1] = fIvfTYNl;
            i11 += 2;
            iBsO5Vo++;
        }
    }

    public final int bsO5Vo(int i10) {
        return this.dUI84.getLineStart(i10);
    }

    public final int c1pvtY(int i10) {
        return this.dUI84.getEllipsisStart(i10) == 0 ? zPJpxWz().ivfTYNl(i10) : this.dUI84.getLineStart(i10) + this.dUI84.getEllipsisStart(i10);
    }

    public final hkbra00.HicDZW ceTXybVl() {
        hkbra00.HicDZW hicDZW = this.osx7Pl0E;
        if (hicDZW != null) {
            return hicDZW;
        }
        hkbra00.HicDZW hicDZW2 = new hkbra00.HicDZW(this.dUI84.getText(), 0, this.dUI84.getText().length(), this.eszJ2B0a.getTextLocale());
        this.osx7Pl0E = hicDZW2;
        return hicDZW2;
    }

    public final boolean d3penA() {
        if (this.uTIfLNK0) {
            Lx1jI lx1jI = Lx1jI.eszJ2B0a;
            Layout layout = this.dUI84;
            Intrinsics.checkNotNull(layout, "null cannot be cast to non-null type android.text.BoringLayout");
            return lx1jI.aXYSYCVY((BoringLayout) layout);
        }
        Q5YIo q5YIo = Q5YIo.eszJ2B0a;
        Layout layout2 = this.dUI84;
        Intrinsics.checkNotNull(layout2, "null cannot be cast to non-null type android.text.StaticLayout");
        return q5YIo.eLbhX59K((StaticLayout) layout2, this.eLbhX59K);
    }

    public final float dUI84(int i10) {
        if (i10 == this.oZ7qYn - 1) {
            return this.qLLw0g + this.q1ORKN;
        }
        return 0.0f;
    }

    public final int eImdmIyv(int i10, float f10) {
        return this.dUI84.getOffsetForHorizontal(i10, f10 + ((-1) * dUI84(i10)));
    }

    public final RectF eLbhX59K(int i10) {
        float fJdF33N;
        float fJdF33N2;
        float fETQUrp;
        float fETQUrp2;
        int iRJCQt16 = rJCQt16(i10);
        float fSMxPLer = sMxPLer(iRJCQt16);
        float fQ1ORKN = q1ORKN(iRJCQt16);
        boolean z10 = mK94T(iRJCQt16) == 1;
        boolean zIsRtlCharAt = this.dUI84.isRtlCharAt(i10);
        if (!z10 || zIsRtlCharAt) {
            if (z10 && zIsRtlCharAt) {
                fETQUrp = jdF33N(i10, false);
                fETQUrp2 = jdF33N(i10 + 1, true);
            } else if (zIsRtlCharAt) {
                fETQUrp = eTQUrp(i10, false);
                fETQUrp2 = eTQUrp(i10 + 1, true);
            } else {
                fJdF33N = jdF33N(i10, false);
                fJdF33N2 = jdF33N(i10 + 1, true);
            }
            float f10 = fETQUrp;
            fJdF33N = fETQUrp2;
            fJdF33N2 = f10;
        } else {
            fJdF33N = eTQUrp(i10, false);
            fJdF33N2 = eTQUrp(i10 + 1, true);
        }
        return new RectF(fJdF33N, fSMxPLer, fJdF33N2, fQ1ORKN);
    }

    public final float eTQUrp(int i10, boolean z10) {
        return zPJpxWz().eLbhX59K(i10, true, z10) + dUI84(rJCQt16(i10));
    }

    public final TextPaint egsKh() {
        return this.eszJ2B0a;
    }

    public final void eszJ2B0a(int i10, int i11, float[] fArr, int i12) {
        float fZDWsfFRp;
        float fIvfTYNl;
        int length = z3luKc().length();
        if (i10 < 0) {
            throw new IllegalArgumentException("startOffset must be > 0");
        }
        if (i10 >= length) {
            throw new IllegalArgumentException("startOffset must be less than text length");
        }
        if (i11 <= i10) {
            throw new IllegalArgumentException("endOffset must be greater than startOffset");
        }
        if (i11 > length) {
            throw new IllegalArgumentException("endOffset must be smaller or equal to text length");
        }
        if (fArr.length - i12 < (i11 - i10) * 4) {
            throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
        }
        int iRJCQt16 = rJCQt16(i10);
        int iRJCQt17 = rJCQt16(i11 - 1);
        AfGFIA afGFIA = new AfGFIA(this);
        if (iRJCQt16 > iRJCQt17) {
            return;
        }
        while (true) {
            int iBsO5Vo = bsO5Vo(iRJCQt16);
            int iMTWLV = mTWLV(iRJCQt16);
            int iMin = Math.min(i11, iMTWLV);
            float fSMxPLer = sMxPLer(iRJCQt16);
            float fQ1ORKN = q1ORKN(iRJCQt16);
            boolean z10 = mK94T(iRJCQt16) == 1;
            for (int iMax = Math.max(i10, iBsO5Vo); iMax < iMin; iMax++) {
                boolean zMyMyVU = myMyVU(iMax);
                if (z10 && !zMyMyVU) {
                    fZDWsfFRp = afGFIA.aXYSYCVY(iMax);
                    fIvfTYNl = afGFIA.eLbhX59K(iMax + 1);
                } else if (z10 && zMyMyVU) {
                    fIvfTYNl = afGFIA.zDWsfFRp(iMax);
                    fZDWsfFRp = afGFIA.ivfTYNl(iMax + 1);
                } else if (z10 || !zMyMyVU) {
                    fZDWsfFRp = afGFIA.zDWsfFRp(iMax);
                    fIvfTYNl = afGFIA.ivfTYNl(iMax + 1);
                } else {
                    fIvfTYNl = afGFIA.aXYSYCVY(iMax);
                    fZDWsfFRp = afGFIA.eLbhX59K(iMax + 1);
                }
                fArr[i12] = fZDWsfFRp;
                fArr[i12 + 1] = fSMxPLer;
                fArr[i12 + 2] = fIvfTYNl;
                fArr[i12 + 3] = fQ1ORKN;
                i12 += 4;
            }
            if (iRJCQt16 == iRJCQt17) {
                return;
            } else {
                iRJCQt16++;
            }
        }
    }

    public final boolean f4bPf(int i10) {
        return VaiTyLF.uTIfLNK0(this.dUI84, i10);
    }

    public final void fk0tr(int i10, int i11, Path path) {
        this.dUI84.getSelectionPath(i10, i11, path);
        if (this.rjljd6i == 0 || path.isEmpty()) {
            return;
        }
        path.offset(0.0f, this.rjljd6i);
    }

    public final boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public final int jAM6dcNA(int i10) {
        return this.dUI84.getLineForVertical(i10 - this.rjljd6i);
    }

    public final float jdF33N(int i10, boolean z10) {
        return zPJpxWz().eLbhX59K(i10, false, z10) + dUI84(rJCQt16(i10));
    }

    public final int mK94T(int i10) {
        return this.dUI84.getParagraphDirection(i10);
    }

    public final int mTWLV(int i10) {
        return this.dUI84.getEllipsisStart(i10) == 0 ? this.dUI84.getLineEnd(i10) : this.dUI84.getText().length();
    }

    public final boolean myMyVU(int i10) {
        return this.dUI84.isRtlCharAt(i10);
    }

    public final float n84TFkA9(int i10) {
        return this.dUI84.getLineRight(i10) + (i10 == this.oZ7qYn + (-1) ? this.q1ORKN : 0.0f);
    }

    public final boolean oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final int osx7Pl0E() {
        return (this.ivfTYNl ? this.dUI84.getLineBottom(this.oZ7qYn - 1) : this.dUI84.getHeight()) + this.rjljd6i + this.zPJpxWz + this.yxejkub;
    }

    public final float oyaOvpOs(int i10) {
        return this.dUI84.getLineLeft(i10) + (i10 == this.oZ7qYn + (-1) ? this.qLLw0g : 0.0f);
    }

    public final float q1ORKN(int i10) {
        if (i10 != this.oZ7qYn - 1 || this.uYRSwDm == null) {
            return this.rjljd6i + this.dUI84.getLineBottom(i10) + (i10 == this.oZ7qYn + (-1) ? this.zPJpxWz : 0);
        }
        return this.dUI84.getLineBottom(i10 - 1) + this.uYRSwDm.bottom;
    }

    public final float qLLw0g(int i10) {
        return this.rjljd6i + ((i10 != this.oZ7qYn + (-1) || this.uYRSwDm == null) ? this.dUI84.getLineBaseline(i10) : sMxPLer(i10) - this.uYRSwDm.ascent);
    }

    public final int rJCQt16(int i10) {
        return this.dUI84.getLineForOffset(i10);
    }

    public final Layout rjljd6i() {
        return this.dUI84;
    }

    public final float rtsRj(int i10) {
        return q1ORKN(i10) - sMxPLer(i10);
    }

    public final float sMxPLer(int i10) {
        return this.dUI84.getLineTop(i10) + (i10 == 0 ? 0 : this.rjljd6i);
    }

    public final void sgXstV(Canvas canvas) {
        if (canvas.getClipBounds(this.rJCQt16)) {
            int i10 = this.rjljd6i;
            if (i10 != 0) {
                canvas.translate(0.0f, i10);
            }
            KpPYc30 kpPYc30 = VaiTyLF.eszJ2B0a;
            kpPYc30.eszJ2B0a(canvas);
            this.dUI84.draw(kpPYc30);
            int i11 = this.rjljd6i;
            if (i11 != 0) {
                canvas.translate(0.0f, (-1) * i11);
            }
        }
    }

    public final int uTIfLNK0() {
        return this.oZ7qYn;
    }

    public final int uYRSwDm(int i10) {
        return this.dUI84.getEllipsisCount(i10);
    }

    public final int[] wtGiK9b(RectF rectF, int i10, Function2 function2) {
        return Build.VERSION.SDK_INT >= 34 ? XbU7b.eszJ2B0a.eLbhX59K(this, rectF, i10, function2) : PNhZ1c.zDWsfFRp(this, this.dUI84, zPJpxWz(), rectF, i10, function2);
    }

    public final int yxejkub(int i10) {
        return this.dUI84.getEllipsisStart(i10);
    }

    public final CharSequence z3luKc() {
        return this.dUI84.getText();
    }

    public final boolean zDWsfFRp() {
        return this.ivfTYNl;
    }

    public final UjGBKKw zPJpxWz() {
        UjGBKKw ujGBKKw = this.jAM6dcNA;
        if (ujGBKKw != null) {
            Intrinsics.checkNotNull(ujGBKKw);
            return ujGBKKw;
        }
        UjGBKKw ujGBKKw2 = new UjGBKKw(this.dUI84);
        this.jAM6dcNA = ujGBKKw2;
        return ujGBKKw2;
    }

    public /* synthetic */ FtRxP0tp(CharSequence charSequence, float f10, TextPaint textPaint, int i10, TextUtils.TruncateAt truncateAt, int i11, float f11, float f12, boolean z10, boolean z11, int i12, int i13, int i14, int i15, int i16, int i17, int[] iArr, int[] iArr2, QChIE25g qChIE25g, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        CharSequence charSequence2;
        TextPaint textPaint2;
        QChIE25g qChIE25g2;
        int i19 = (i18 & 8) != 0 ? 0 : i10;
        TextUtils.TruncateAt truncateAt2 = (i18 & 16) != 0 ? null : truncateAt;
        int i20 = (i18 & 32) != 0 ? 2 : i11;
        float f13 = (i18 & 64) != 0 ? 1.0f : f11;
        float f14 = (i18 & 128) != 0 ? 0.0f : f12;
        boolean z12 = (i18 & 256) != 0 ? false : z10;
        boolean z13 = (i18 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? true : z11;
        int i21 = (i18 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? Integer.MAX_VALUE : i12;
        int i22 = (i18 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0 : i13;
        int i23 = (i18 & 4096) != 0 ? 0 : i14;
        int i24 = (i18 & 8192) != 0 ? 0 : i15;
        int i25 = (i18 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? 0 : i16;
        int i26 = (32768 & i18) != 0 ? 0 : i17;
        int[] iArr3 = (65536 & i18) != 0 ? null : iArr;
        int[] iArr4 = (131072 & i18) != 0 ? null : iArr2;
        if ((i18 & 262144) != 0) {
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            qChIE25g2 = new QChIE25g(charSequence2, textPaint2, i20);
        } else {
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            qChIE25g2 = qChIE25g;
        }
        this(charSequence2, f10, textPaint2, i19, truncateAt2, i20, f13, f14, z12, z13, i21, i22, i23, i24, i25, i26, iArr3, iArr4, qChIE25g2);
    }
}
