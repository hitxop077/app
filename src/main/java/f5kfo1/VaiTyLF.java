package f5kfo1;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import com.paytm.network.utils.RedirectTrail;
import kotlin.collections.ArraysKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VaiTyLF {
    public static final KpPYc30 eszJ2B0a = new KpPYc30();
    public static final long aXYSYCVY = eszJ2B0a(0, 0);

    public static final long eszJ2B0a(int i10, int i11) {
        return ROakya.eszJ2B0a((((long) i11) & 4294967295L) | (((long) i10) << 32));
    }

    public static final Paint.FontMetricsInt oZ7qYn(FtRxP0tp ftRxP0tp, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, qgkgfg9t.GU39Hcg[] gU39HcgArr) {
        int iUTIfLNK0 = ftRxP0tp.uTIfLNK0() - 1;
        if (ftRxP0tp.rjljd6i().getLineStart(iUTIfLNK0) != ftRxP0tp.rjljd6i().getLineEnd(iUTIfLNK0) || gU39HcgArr == null || gU39HcgArr.length == 0) {
            return null;
        }
        SpannableString spannableString = new SpannableString("\u200b");
        qgkgfg9t.GU39Hcg gU39Hcg = (qgkgfg9t.GU39Hcg) ArraysKt.first(gU39HcgArr);
        spannableString.setSpan(gU39Hcg.aXYSYCVY(0, spannableString.length(), (iUTIfLNK0 == 0 || !gU39Hcg.ivfTYNl()) ? gU39Hcg.ivfTYNl() : false), 0, spannableString.length(), 33);
        StaticLayout staticLayoutEszJ2B0a = Q5YIo.eszJ2B0a.eszJ2B0a(spannableString, textPaint, IntCompanionObject.MAX_VALUE, (2072512 & 8) != 0 ? 0 : 0, (2072512 & 16) != 0 ? spannableString.length() : spannableString.length(), (2072512 & 32) != 0 ? RNKsLmd.eszJ2B0a.aXYSYCVY() : textDirectionHeuristic, (2072512 & 64) != 0 ? RNKsLmd.eszJ2B0a.eszJ2B0a() : null, (2072512 & 128) != 0 ? Integer.MAX_VALUE : 0, (2072512 & 256) != 0 ? null : null, (2072512 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? IntCompanionObject.MAX_VALUE : 0, (2072512 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 1.0f : 0.0f, (2072512 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? 0.0f : 0.0f, (2072512 & 4096) != 0 ? 0 : 0, (2072512 & 8192) != 0 ? false : ftRxP0tp.oZ7qYn(), (2072512 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? true : ftRxP0tp.ivfTYNl(), (32768 & 2072512) != 0 ? 0 : 0, (65536 & 2072512) != 0 ? 0 : 0, (131072 & 2072512) != 0 ? 0 : 0, (262144 & 2072512) != 0 ? 0 : 0, (524288 & 2072512) != 0 ? null : null, (2072512 & 1048576) != 0 ? null : null);
        Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
        fontMetricsInt.ascent = staticLayoutEszJ2B0a.getLineAscent(0);
        fontMetricsInt.descent = staticLayoutEszJ2B0a.getLineDescent(0);
        fontMetricsInt.top = staticLayoutEszJ2B0a.getLineTop(0);
        fontMetricsInt.bottom = staticLayoutEszJ2B0a.getLineBottom(0);
        return fontMetricsInt;
    }

    public static final long q1ORKN(FtRxP0tp ftRxP0tp) {
        if (ftRxP0tp.oZ7qYn() || ftRxP0tp.d3penA()) {
            return aXYSYCVY;
        }
        TextPaint paint = ftRxP0tp.rjljd6i().getPaint();
        CharSequence text = ftRxP0tp.rjljd6i().getText();
        Rect rectELbhX59K = CWlPQz9u.eLbhX59K(paint, text, ftRxP0tp.rjljd6i().getLineStart(0), ftRxP0tp.rjljd6i().getLineEnd(0));
        int lineAscent = ftRxP0tp.rjljd6i().getLineAscent(0);
        int i10 = rectELbhX59K.top;
        int topPadding = i10 < lineAscent ? lineAscent - i10 : ftRxP0tp.rjljd6i().getTopPadding();
        if (ftRxP0tp.uTIfLNK0() != 1) {
            int iUTIfLNK0 = ftRxP0tp.uTIfLNK0() - 1;
            rectELbhX59K = CWlPQz9u.eLbhX59K(paint, text, ftRxP0tp.rjljd6i().getLineStart(iUTIfLNK0), ftRxP0tp.rjljd6i().getLineEnd(iUTIfLNK0));
        }
        int lineDescent = ftRxP0tp.rjljd6i().getLineDescent(ftRxP0tp.uTIfLNK0() - 1);
        int i11 = rectELbhX59K.bottom;
        int bottomPadding = i11 > lineDescent ? i11 - lineDescent : ftRxP0tp.rjljd6i().getBottomPadding();
        return (topPadding == 0 && bottomPadding == 0) ? aXYSYCVY : eszJ2B0a(topPadding, bottomPadding);
    }

    public static final TextDirectionHeuristic qLLw0g(int i10) {
        if (i10 == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i10 == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i10 == 2) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i10 == 3) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (i10 != 4) {
            return i10 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE;
        }
        return TextDirectionHeuristics.ANYRTL_LTR;
    }

    public static final long rjljd6i(qgkgfg9t.GU39Hcg[] gU39HcgArr) {
        int iMax = 0;
        int iMax2 = 0;
        for (qgkgfg9t.GU39Hcg gU39Hcg : gU39HcgArr) {
            if (gU39Hcg.eLbhX59K() < 0) {
                iMax = Math.max(iMax, Math.abs(gU39Hcg.eLbhX59K()));
            }
            if (gU39Hcg.zDWsfFRp() < 0) {
                iMax2 = Math.max(iMax, Math.abs(gU39Hcg.zDWsfFRp()));
            }
        }
        return (iMax == 0 && iMax2 == 0) ? aXYSYCVY : eszJ2B0a(iMax, iMax2);
    }

    public static final boolean uTIfLNK0(Layout layout, int i10) {
        return layout.getEllipsisCount(i10) > 0;
    }

    public static final qgkgfg9t.GU39Hcg[] zPJpxWz(FtRxP0tp ftRxP0tp) {
        if (!(ftRxP0tp.z3luKc() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceZ3luKc = ftRxP0tp.z3luKc();
        Intrinsics.checkNotNull(charSequenceZ3luKc, "null cannot be cast to non-null type android.text.Spanned");
        if (!BgOcqi.eszJ2B0a((Spanned) charSequenceZ3luKc, qgkgfg9t.GU39Hcg.class) && ftRxP0tp.z3luKc().length() > 0) {
            return null;
        }
        CharSequence charSequenceZ3luKc2 = ftRxP0tp.z3luKc();
        Intrinsics.checkNotNull(charSequenceZ3luKc2, "null cannot be cast to non-null type android.text.Spanned");
        return (qgkgfg9t.GU39Hcg[]) ((Spanned) charSequenceZ3luKc2).getSpans(0, ftRxP0tp.z3luKc().length(), qgkgfg9t.GU39Hcg.class);
    }
}
