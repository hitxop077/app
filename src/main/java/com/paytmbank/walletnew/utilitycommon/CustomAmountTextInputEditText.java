package com.paytmbank.walletnew.utilitycommon;

import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputEditText;
import com.paytmbank.walletnew.ODSvHB;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CustomAmountTextInputEditText extends TextInputEditText {
    public String dNE3s;
    public boolean fdmP9GD;
    public int gmzPK;
    public boolean i2VlO;
    public String njNibPNp;
    public String pz7TsV;
    public MY3jR vo5p9AUA;
    public String vskcqLTQ;
    public boolean xINpNt2d;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    public CustomAmountTextInputEditText(Context context) {
        super(context);
        this.njNibPNp = "₹ ";
        this.gmzPK = 6;
        this.zYD7SXW6 = 2;
        this.pz7TsV = "##,##,##,##,###";
        this.dNE3s = "##,##,##,##,###.";
        this.i2VlO = false;
    }

    public void aXYSYCVY() {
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

    public final boolean eLbhX59K(String str) {
        try {
            return Double.parseDouble(Lx1jI.gOqrBax(str)) >= 1.0d;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public String getCleanString() {
        return getText().toString().replaceAll("[₹, ]", "").trim().replaceAll("^\\s+", "");
    }

    public int getMaxDigitsAfterDecimalPoint() {
        return this.zYD7SXW6;
    }

    public int getMaxDigitsBeforeDecimalPoint() {
        return this.gmzPK;
    }

    public String getPrefix() {
        return this.njNibPNp;
    }

    public String getRegex() {
        return this.vskcqLTQ;
    }

    @Override // android.widget.TextView
    public void onEditorAction(int i10) {
        super.onEditorAction(i10);
        if (i10 == 6) {
            this.fdmP9GD = true;
            setText(this.vo5p9AUA.zDWsfFRp(getText().toString()));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.vo5p9AUA == null) {
            this.vo5p9AUA = new MY3jR(this, this.njNibPNp);
        }
        if (z10) {
            addTextChangedListener(this.vo5p9AUA);
            if (getText().toString().isEmpty()) {
                setText(this.njNibPNp);
                return;
            }
            return;
        }
        removeTextChangedListener(this.vo5p9AUA);
        if (getText().toString().equals(this.njNibPNp)) {
            setText("");
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            this.xINpNt2d = true;
            setText(this.vo5p9AUA.zDWsfFRp(getText().toString()));
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public void setDecimalFormat(String str) {
        this.dNE3s = str;
    }

    public void setIntegerFormat(String str) {
        this.pz7TsV = str;
    }

    public void setMaxDigitsAfterDecimalPoint(int i10) {
        this.zYD7SXW6 = i10;
    }

    public void setMaxDigitsBeforeDecimalPoint(int i10) {
        this.gmzPK = i10;
        aXYSYCVY();
    }

    public void setNumberCheckEnabled(boolean z10) {
        this.i2VlO = z10;
    }

    public void setPrefix(String str) {
        this.njNibPNp = str;
    }

    public void setRegex(String str) {
        this.vskcqLTQ = str;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if ((!this.i2VlO || !(charSequence != null)) || charSequence.length() <= 0) {
            super.setText(charSequence, bufferType);
            return;
        }
        String string = charSequence.toString();
        if (!eLbhX59K(string)) {
            string = "1000";
        }
        super.setText(string, bufferType);
    }

    public CustomAmountTextInputEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = "₹ ";
        this.gmzPK = 6;
        this.zYD7SXW6 = 2;
        this.pz7TsV = "##,##,##,##,###";
        this.dNE3s = "##,##,##,##,###.";
        this.i2VlO = false;
        aXYSYCVY();
    }

    public CustomAmountTextInputEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = "₹ ";
        this.gmzPK = 6;
        this.zYD7SXW6 = 2;
        this.pz7TsV = "##,##,##,##,###";
        this.dNE3s = "##,##,##,##,###.";
        this.i2VlO = false;
        setInputType(8194);
        setImeOptions(6);
    }

    public void setOnEditTextImeBackListener(AAnYcst aAnYcst) {
    }

    public void setRangeForAmount(String str, String str2) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TextWatcher {
        public final TextInputEditText njNibPNp;
        public final String vo5p9AUA;

        public MY3jR(TextInputEditText textInputEditText, String str) {
            this.njNibPNp = textInputEditText;
            this.vo5p9AUA = str;
            CustomAmountTextInputEditText.this.setFilters(new InputFilter[]{!TextUtils.isEmpty(CustomAmountTextInputEditText.this.getRegex()) ? new ODSvHB(CustomAmountTextInputEditText.this.getMaxDigitsBeforeDecimalPoint(), CustomAmountTextInputEditText.this.getMaxDigitsAfterDecimalPoint(), CustomAmountTextInputEditText.this.getRegex()) : new ODSvHB(CustomAmountTextInputEditText.this.getMaxDigitsBeforeDecimalPoint(), CustomAmountTextInputEditText.this.getMaxDigitsAfterDecimalPoint())});
        }

        public final String aXYSYCVY(String str) {
            return new DecimalFormat(this.vo5p9AUA + CustomAmountTextInputEditText.this.pz7TsV, DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.njNibPNp.removeTextChangedListener(this);
            this.njNibPNp.setText(zDWsfFRp(editable.toString()));
            TextInputEditText textInputEditText = this.njNibPNp;
            textInputEditText.setSelection(textInputEditText.getText().toString().length());
            this.njNibPNp.addTextChangedListener(this);
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
        
            if (r1.fdmP9GD == false) goto L12;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String eLbhX59K(java.lang.String r4) {
            /*
                r3 = this;
                int r0 = r4.length()
                int r0 = r0 + (-1)
                java.lang.String r1 = "."
                int r4 = r4.indexOf(r1)
                int r0 = r0 - r4
                java.lang.String r4 = ""
                if (r0 != 0) goto L35
                com.paytmbank.walletnew.utilitycommon.CustomAmountTextInputEditText r1 = com.paytmbank.walletnew.utilitycommon.CustomAmountTextInputEditText.this
                boolean r1 = r1.isFocused()
                if (r1 == 0) goto L23
                com.paytmbank.walletnew.utilitycommon.CustomAmountTextInputEditText r1 = com.paytmbank.walletnew.utilitycommon.CustomAmountTextInputEditText.this
                boolean r2 = r1.xINpNt2d
                if (r2 != 0) goto L23
                boolean r1 = r1.fdmP9GD
                if (r1 == 0) goto L35
            L23:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r4)
                java.lang.String r4 = "00"
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                return r4
            L35:
                r1 = 0
            L36:
                if (r1 >= r0) goto L4f
                r2 = 2
                if (r1 >= r2) goto L4f
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r4)
                java.lang.String r4 = "0"
                r2.append(r4)
                java.lang.String r4 = r2.toString()
                int r1 = r1 + 1
                goto L36
            L4f:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.walletnew.utilitycommon.CustomAmountTextInputEditText.MY3jR.eLbhX59K(java.lang.String):java.lang.String");
        }

        public final String eszJ2B0a(String str) {
            if (str.equals(".")) {
                return this.vo5p9AUA + ".";
            }
            return new DecimalFormat(this.vo5p9AUA + CustomAmountTextInputEditText.this.dNE3s + eLbhX59K(str), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CustomAmountTextInputEditText customAmountTextInputEditText = CustomAmountTextInputEditText.this;
            customAmountTextInputEditText.xINpNt2d = false;
            customAmountTextInputEditText.fdmP9GD = false;
        }

        public final String zDWsfFRp(String str) {
            String strReplaceAll = str.replaceAll("[₹, ]", "").trim().replaceAll("^\\s+", "");
            try {
                if (!TextUtils.isEmpty(strReplaceAll)) {
                    return strReplaceAll.contains(".") ? eszJ2B0a(strReplaceAll) : aXYSYCVY(strReplaceAll);
                }
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
            }
            return "";
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
