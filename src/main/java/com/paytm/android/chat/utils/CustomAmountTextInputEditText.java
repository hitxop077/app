package com.paytm.android.chat.utils;

import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import androidx.appcompat.widget.AppCompatEditText;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class CustomAmountTextInputEditText extends AppCompatEditText {
    public final String dNE3s;
    public boolean fdmP9GD;
    public int gmzPK;
    public boolean i2VlO;
    public final String njNibPNp;
    public final String pz7TsV;
    public AAnYcst vo5p9AUA;
    public boolean vskcqLTQ;
    public double xINpNt2d;
    public final int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements InputFilter {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final Pattern eszJ2B0a;

        public MY3jR(int i10, int i11, double d10, boolean z10) {
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            if (z10) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("(([₹]{1})?([\\s]{1})?([0-9]{1})([0-9,]{0,");
                sb2.append(i10 - 1);
                sb2.append("})?)(?:\\.[0-9]{0,");
                sb2.append(i11);
                sb2.append("})?");
                this.eszJ2B0a = Pattern.compile(sb2.toString());
                return;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("(([₹]{1})?([\\s]{1})?([1-9]{1})([0-9,]{0,");
            sb3.append(i10 - 1);
            sb3.append("})?)(?:\\.[0-9]{0,");
            sb3.append(i11);
            sb3.append("})?");
            this.eszJ2B0a = Pattern.compile(sb3.toString());
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
            final StringBuilder sb2 = new StringBuilder(spanned);
            sb2.replace(i12, i13, charSequence.subSequence(i10, i11).toString());
            try {
                if (sb2.toString().equals(".")) {
                    return "";
                }
                double dDoubleValue = ((Double) AppUtilKt.kOOHmYh(null, new Function0() { // from class: com.paytm.android.chat.utils.Gyx10a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Double.valueOf(Double.parseDouble(p497q7.Lx1jI.gOqrBax(sb2.toString())));
                    }
                })).doubleValue();
                if ((dDoubleValue >= 1.0d || dDoubleValue < 0.0d) && !this.eszJ2B0a.matcher(sb2.toString()).matches()) {
                    return "";
                }
            } catch (Exception unused) {
            }
            return null;
        }
    }

    public CustomAmountTextInputEditText(Context context) {
        super(context);
        this.njNibPNp = "";
        this.gmzPK = 7;
        this.zYD7SXW6 = 2;
        this.xINpNt2d = -1.0d;
        this.pz7TsV = "##,##,##,##,###";
        this.dNE3s = "##,##,##,##,##0.";
        this.i2VlO = false;
    }

    private String osx7Pl0E(String str) {
        return new DecimalFormat("##,##,##,##,###", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
    }

    public final String dUI84(String str) {
        int length = (str.length() - 1) - str.indexOf(".");
        String str2 = "";
        if (length == 0 && (!isFocused() || this.fdmP9GD || this.vskcqLTQ)) {
            return "00";
        }
        for (int i10 = 0; i10 < length && i10 < 2; i10++) {
            str2 = str2 + "0";
        }
        return str2;
    }

    public Double getAmount() {
        return (Double) AppUtilKt.kOOHmYh(null, new Function0() { // from class: com.paytm.android.chat.utils.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Double.valueOf(Double.parseDouble(p497q7.Lx1jI.gOqrBax(this.njNibPNp.getText().toString())));
            }
        });
    }

    public double getMaxAmountLimit() {
        return this.xINpNt2d;
    }

    public int getMaxDigitsAfterDecimalPoint() {
        return 2;
    }

    public int getMaxDigitsBeforeDecimalPoint() {
        return this.gmzPK;
    }

    public final String ivfTYNl(String str) {
        if (str.equals(".")) {
            return ".";
        }
        return new DecimalFormat("##,##,##,##,##0." + dUI84(str), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
    }

    public String oZ7qYn(String str) {
        String strIvfTYNl = "";
        try {
            String strReplaceAll = str.replaceAll("[₹, ]", "").trim().replaceAll("^\\s+", "");
            if (!TextUtils.isEmpty(strReplaceAll)) {
                strIvfTYNl = strReplaceAll.contains(".") ? ivfTYNl(strReplaceAll) : osx7Pl0E(strReplaceAll);
            }
        } catch (NumberFormatException | Exception unused) {
        }
        return strIvfTYNl;
    }

    @Override // android.widget.TextView
    public void onEditorAction(int i10) {
        super.onEditorAction(i10);
        if (i10 == 6) {
            this.vskcqLTQ = true;
            setText(oZ7qYn(getText().toString()));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.vo5p9AUA == null) {
            this.vo5p9AUA = new AAnYcst(this, "");
        }
        if (z10) {
            addTextChangedListener(this.vo5p9AUA);
        } else {
            removeTextChangedListener(this.vo5p9AUA);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            this.fdmP9GD = true;
            setText(oZ7qYn(getText().toString()));
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public void setMaxAmountLimit(double d10) {
        this.xINpNt2d = d10;
    }

    public void zDWsfFRp() {
        int i10 = this.gmzPK;
        if (i10 <= 3) {
            this.gmzPK = i10;
            return;
        }
        if (i10 <= 5) {
            this.gmzPK = i10 + 1;
            return;
        }
        if (i10 <= 7) {
            this.gmzPK = i10 + 2;
        } else if (i10 <= 9) {
            this.gmzPK = i10 + 3;
        } else if (i10 <= 11) {
            this.gmzPK = i10 + 4;
        }
    }

    public CustomAmountTextInputEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = "";
        this.gmzPK = 7;
        this.zYD7SXW6 = 2;
        this.xINpNt2d = -1.0d;
        this.pz7TsV = "##,##,##,##,###";
        this.dNE3s = "##,##,##,##,##0.";
        this.i2VlO = false;
        zDWsfFRp();
    }

    public CustomAmountTextInputEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = "";
        this.gmzPK = 7;
        this.zYD7SXW6 = 2;
        this.xINpNt2d = -1.0d;
        this.pz7TsV = "##,##,##,##,###";
        this.dNE3s = "##,##,##,##,##0.";
        this.i2VlO = false;
        setInputType(8194);
        setImeOptions(6);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements TextWatcher {
        public final AppCompatEditText njNibPNp;

        public AAnYcst(AppCompatEditText appCompatEditText, String str) {
            this.njNibPNp = appCompatEditText;
            CustomAmountTextInputEditText.this.setFilters(new InputFilter[]{new MY3jR(CustomAmountTextInputEditText.this.getMaxDigitsBeforeDecimalPoint(), CustomAmountTextInputEditText.this.getMaxDigitsAfterDecimalPoint(), CustomAmountTextInputEditText.this.getMaxAmountLimit(), CustomAmountTextInputEditText.this.i2VlO)});
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.njNibPNp.removeTextChangedListener(this);
            this.njNibPNp.setText(CustomAmountTextInputEditText.this.oZ7qYn(editable.toString()));
            AppCompatEditText appCompatEditText = this.njNibPNp;
            appCompatEditText.setSelection(appCompatEditText.length());
            this.njNibPNp.addTextChangedListener(this);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CustomAmountTextInputEditText.this.fdmP9GD = false;
            CustomAmountTextInputEditText.this.vskcqLTQ = false;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
