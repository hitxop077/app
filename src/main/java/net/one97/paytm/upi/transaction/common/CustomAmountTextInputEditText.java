package net.one97.paytm.upi.transaction.common;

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
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class CustomAmountTextInputEditText extends AppCompatEditText {
    public static int zigsCJW = 2;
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

    public CustomAmountTextInputEditText(Context context) {
        super(context);
        this.njNibPNp = "";
        this.gmzPK = 7;
        this.zYD7SXW6 = 2;
        this.dNE3s = "##,##,##,##,###";
        this.i2VlO = "##,##,##,##,###.";
    }

    private String dUI84(String str) {
        int length = (str.length() - 1) - str.indexOf(".");
        String str2 = "";
        if (length == 0 && (!isFocused() || this.xINpNt2d || this.fdmP9GD)) {
            return "00";
        }
        for (int i10 = 0; i10 < length && i10 < zigsCJW; i10++) {
            str2 = str2 + "0";
        }
        return str2;
    }

    private String ivfTYNl(String str) {
        if (str.equals(".")) {
            return this.njNibPNp + ".";
        }
        return new DecimalFormat(this.njNibPNp + this.i2VlO + dUI84(str), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
    }

    private String osx7Pl0E(String str) {
        return new DecimalFormat(this.njNibPNp + this.dNE3s, DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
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

    public String oZ7qYn(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strReplaceAll = str.replaceAll("[₹, ]", "").trim().replaceAll("^\\s+", "");
        try {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                return (!strReplaceAll.contains(".") || strReplaceAll.equals(CJRNetworkConstants.LOCATION_DEFAULT_VALUE)) ? osx7Pl0E(strReplaceAll) : ivfTYNl(strReplaceAll);
            }
        } catch (NumberFormatException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return "";
    }

    @Override // android.widget.TextView
    public void onEditorAction(int i10) {
        super.onEditorAction(i10);
        if (i10 == 6) {
            this.fdmP9GD = true;
            setText(oZ7qYn(getText().toString()));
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

    public void setMaxDecimalPoint(int i10) {
        zigsCJW = i10;
    }

    public void setMaxDigitsAfterDecimalPoint(int i10) {
        this.zYD7SXW6 = i10;
    }

    public void setMaxDigitsBeforeDecimalPoint(int i10) {
        this.gmzPK = i10;
        zDWsfFRp();
    }

    public void setPrefix(String str) {
        this.njNibPNp = str;
    }

    public void setRegex(String str) {
        this.pz7TsV = str;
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
        this.dNE3s = "##,##,##,##,###";
        this.i2VlO = "##,##,##,##,###.";
        zDWsfFRp();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O5Z56VT6.CustomAmountTextInputEditText, 0, 0);
        this.vskcqLTQ = typedArrayObtainStyledAttributes.getBoolean(O5Z56VT6.CustomAmountTextInputEditText_preventCursorShifting, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public CustomAmountTextInputEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = "";
        this.gmzPK = 7;
        this.zYD7SXW6 = 2;
        this.dNE3s = "##,##,##,##,###";
        this.i2VlO = "##,##,##,##,###.";
        setInputType(8194);
        setImeOptions(6);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O5Z56VT6.CustomAmountTextInputEditText, i10, 0);
        this.vskcqLTQ = typedArrayObtainStyledAttributes.getBoolean(O5Z56VT6.CustomAmountTextInputEditText_preventCursorShifting, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setOnEditTextImeBackListener(AAnYcst aAnYcst) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TextWatcher {
        public final AppCompatEditText njNibPNp;
        public final String vo5p9AUA;

        public MY3jR(AppCompatEditText appCompatEditText, String str) {
            this.njNibPNp = appCompatEditText;
            this.vo5p9AUA = str;
            CustomAmountTextInputEditText.this.setFilters(new InputFilter[]{!TextUtils.isEmpty(CustomAmountTextInputEditText.this.getRegex()) ? new p573so.MY3jR(CustomAmountTextInputEditText.this.getMaxDigitsBeforeDecimalPoint(), CustomAmountTextInputEditText.this.getMaxDigitsAfterDecimalPoint(), CustomAmountTextInputEditText.this.getRegex()) : new p573so.MY3jR(CustomAmountTextInputEditText.this.getMaxDigitsBeforeDecimalPoint(), CustomAmountTextInputEditText.this.getMaxDigitsAfterDecimalPoint())});
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.njNibPNp.removeTextChangedListener(this);
            String strOZ7qYn = CustomAmountTextInputEditText.this.oZ7qYn(editable.toString());
            editable.replace(0, editable.length(), strOZ7qYn);
            if (!CustomAmountTextInputEditText.this.vskcqLTQ) {
                try {
                    this.njNibPNp.setSelection(strOZ7qYn.length());
                } catch (Exception unused) {
                    this.njNibPNp.setSelection(0);
                }
            }
            this.njNibPNp.addTextChangedListener(this);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CustomAmountTextInputEditText.this.xINpNt2d = false;
            CustomAmountTextInputEditText.this.fdmP9GD = false;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
