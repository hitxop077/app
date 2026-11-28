package com.paytmbank.bankmt.moneytransfer.utils;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.bankmt.FgkUs1;
import com.paytmbank.bankmt.ZTkvew3;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class BankMtCustomAmountTextInputEditText extends AppCompatEditText {
    public String dNE3s;
    public boolean fdmP9GD;
    public int gmzPK;
    public String i2VlO;
    public String njNibPNp;
    public String pz7TsV;
    public MY3jR vo5p9AUA;
    public boolean vskcqLTQ;
    public boolean xINpNt2d;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    public BankMtCustomAmountTextInputEditText(Context context) {
        super(context);
        this.njNibPNp = "";
        this.gmzPK = 7;
        this.zYD7SXW6 = 2;
        this.dNE3s = "##,##,##,##,###";
        this.i2VlO = "##,##,##,##,###.";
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

    public final String eLbhX59K(String str) {
        return new DecimalFormat(this.njNibPNp + this.dNE3s, DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
    }

    public final String eszJ2B0a(String str) {
        if (str.equals(".")) {
            return this.njNibPNp + ".";
        }
        return new DecimalFormat(this.njNibPNp + this.i2VlO + zDWsfFRp(str), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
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
        return this.pz7TsV;
    }

    public String ivfTYNl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strReplaceAll = str.replaceAll("[₹, ]", "").trim().replaceAll("^\\s+", "");
        try {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                return (!strReplaceAll.contains(".") || strReplaceAll.equals(CJRNetworkConstants.LOCATION_DEFAULT_VALUE)) ? eLbhX59K(strReplaceAll) : eszJ2B0a(strReplaceAll);
            }
        } catch (NumberFormatException unused) {
        }
        return "";
    }

    @Override // android.widget.TextView
    public void onEditorAction(int i10) {
        super.onEditorAction(i10);
        if (i10 == 6) {
            this.fdmP9GD = true;
            setText(ivfTYNl(getText().toString()));
            setSelection(getText().length());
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
        } else {
            removeTextChangedListener(this.vo5p9AUA);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            this.xINpNt2d = true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public void setDecimalFormat(String str) {
        this.i2VlO = str;
    }

    public void setIntegerFormat(String str) {
        this.dNE3s = str;
    }

    public void setMaxDigitsAfterDecimalPoint(int i10) {
        this.zYD7SXW6 = i10;
    }

    public void setMaxDigitsBeforeDecimalPoint(int i10) {
        this.gmzPK = i10;
        aXYSYCVY();
    }

    public void setPrefix(String str) {
        this.njNibPNp = str;
    }

    public void setRegex(String str) {
        this.pz7TsV = str;
    }

    public final String zDWsfFRp(String str) {
        int length = (str.length() - 1) - str.indexOf(".");
        String str2 = "";
        if (length == 0 && (!isFocused() || this.xINpNt2d || this.fdmP9GD)) {
            return "00";
        }
        for (int i10 = 0; i10 < length && i10 < 2; i10++) {
            str2 = str2 + "0";
        }
        return str2;
    }

    public BankMtCustomAmountTextInputEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = "";
        this.gmzPK = 7;
        this.zYD7SXW6 = 2;
        this.dNE3s = "##,##,##,##,###";
        this.i2VlO = "##,##,##,##,###.";
        aXYSYCVY();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ZTkvew3.BankMTCustomAmountTextInputEditText, 0, 0);
        this.vskcqLTQ = typedArrayObtainStyledAttributes.getBoolean(ZTkvew3.BankMTCustomAmountTextInputEditText_bankMTPreventCursorShifting, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public BankMtCustomAmountTextInputEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = "";
        this.gmzPK = 7;
        this.zYD7SXW6 = 2;
        this.dNE3s = "##,##,##,##,###";
        this.i2VlO = "##,##,##,##,###.";
        setInputType(8194);
        setImeOptions(6);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ZTkvew3.BankMTCustomAmountTextInputEditText, i10, 0);
        this.vskcqLTQ = typedArrayObtainStyledAttributes.getBoolean(ZTkvew3.BankMTCustomAmountTextInputEditText_bankMTPreventCursorShifting, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setOnEditTextImeBackListener(AAnYcst aAnYcst) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TextWatcher {
        public final AppCompatEditText njNibPNp;
        public String vo5p9AUA;

        public MY3jR(AppCompatEditText appCompatEditText, String str) {
            this.njNibPNp = appCompatEditText;
            this.vo5p9AUA = str;
            BankMtCustomAmountTextInputEditText.this.setFilters(new InputFilter[]{!TextUtils.isEmpty(BankMtCustomAmountTextInputEditText.this.getRegex()) ? new FgkUs1(BankMtCustomAmountTextInputEditText.this.getMaxDigitsBeforeDecimalPoint(), BankMtCustomAmountTextInputEditText.this.getMaxDigitsAfterDecimalPoint(), BankMtCustomAmountTextInputEditText.this.getRegex()) : new FgkUs1(BankMtCustomAmountTextInputEditText.this.getMaxDigitsBeforeDecimalPoint(), BankMtCustomAmountTextInputEditText.this.getMaxDigitsAfterDecimalPoint())});
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.njNibPNp.removeTextChangedListener(this);
            String strIvfTYNl = BankMtCustomAmountTextInputEditText.this.ivfTYNl(editable.toString());
            editable.replace(0, editable.length(), strIvfTYNl);
            if (!BankMtCustomAmountTextInputEditText.this.vskcqLTQ) {
                try {
                    this.njNibPNp.setSelection(strIvfTYNl.length());
                } catch (Exception unused) {
                    this.njNibPNp.setSelection(0);
                }
            }
            this.njNibPNp.addTextChangedListener(this);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            BankMtCustomAmountTextInputEditText bankMtCustomAmountTextInputEditText = BankMtCustomAmountTextInputEditText.this;
            bankMtCustomAmountTextInputEditText.xINpNt2d = false;
            bankMtCustomAmountTextInputEditText.fdmP9GD = false;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
