package net.one97.paytm.recharge.common.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ScaleXSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import java.text.DecimalFormat;
import net.one97.paytm.recharge.O5Z56VT6;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRAmountView extends AppCompatTextView {
    public boolean gmzPK;
    public boolean njNibPNp;
    public float vo5p9AUA;
    public boolean zYD7SXW6;
    public static DecimalFormat xINpNt2d = new DecimalFormat("##,##,##,##,##,##,##0.00");
    public static DecimalFormat fdmP9GD = new DecimalFormat(SFMiYa.FORMATTER_TOTAL_AMOUNT_WITHOUT_DECIMAL);

    public CJRAmountView(Context context) {
        super(context);
    }

    public static boolean zPJpxWz(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public void dUI84(boolean z10) {
        this.njNibPNp = z10;
    }

    public void oZ7qYn(boolean z10) {
        this.gmzPK = z10;
    }

    public SpannableStringBuilder qLLw0g(String str, boolean z10, float f10, boolean z11) {
        StringBuilder sb2 = new StringBuilder();
        if (TextUtils.isEmpty(str)) {
            return z11 ? new SpannableStringBuilder("₹ 0.00") : new SpannableStringBuilder("₹ 0");
        }
        if (zPJpxWz(str)) {
            if (z10) {
                sb2.append("₹ ");
            }
            if (z11) {
                sb2.append(xINpNt2d.format(Double.parseDouble(str)));
            } else {
                sb2.append(fdmP9GD.format(Double.parseDouble(str)));
            }
        } else {
            if (z10) {
                sb2.append("₹ ");
            }
            sb2.append(str);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb2.toString());
        if (z10) {
            if (f10 == 0.0f) {
                spannableStringBuilder.replace(1, 2, (CharSequence) "");
            } else {
                spannableStringBuilder.setSpan(new ScaleXSpan(f10), 1, 2, 33);
            }
        }
        int iIndexOf = spannableStringBuilder.toString().indexOf(".");
        if (iIndexOf == -1) {
            iIndexOf = spannableStringBuilder.length();
        }
        if (this.zYD7SXW6) {
            spannableStringBuilder.setSpan(new StyleSpan(1), 0, iIndexOf, 33);
        }
        return spannableStringBuilder;
    }

    public void rjljd6i(AttributeSet attributeSet, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, O5Z56VT6.CJRAmountView, 0, 0);
        try {
            this.njNibPNp = typedArrayObtainStyledAttributes.getBoolean(O5Z56VT6.CJRAmountView_displayRupee, true);
            float f10 = typedArrayObtainStyledAttributes.getFloat(O5Z56VT6.CJRAmountView_rupeeLetterSpacing, 1.0f);
            this.vo5p9AUA = f10;
            if (f10 < 0.0d) {
                this.vo5p9AUA = 0.0f;
            } else if (f10 > 1.0d) {
                this.vo5p9AUA = 1.0f;
            }
            this.gmzPK = typedArrayObtainStyledAttributes.getBoolean(O5Z56VT6.CJRAmountView_enableDecimalFormat, false);
            this.zYD7SXW6 = typedArrayObtainStyledAttributes.getBoolean(O5Z56VT6.CJRAmountView_enableBoldFormat, true);
            typedArrayObtainStyledAttributes.recycle();
            setText(qLLw0g(getText().toString(), this.njNibPNp, this.vo5p9AUA, this.gmzPK));
        } catch (Throwable th2) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th2;
        }
    }

    public void setText(String str) {
        setText(qLLw0g(str, this.njNibPNp, this.vo5p9AUA, this.gmzPK));
    }

    public CJRAmountView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        rjljd6i(attributeSet, context);
    }
}
