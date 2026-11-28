package net.one97.paytm.common.utils;

import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import androidx.appcompat.widget.AppCompatEditText;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CustomAmountTextInputEditText extends AppCompatEditText {
    public String dNE3s;
    public boolean fdmP9GD;
    public int gmzPK;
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
    }

    public void dUI84() {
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
            setText(this.vo5p9AUA.ivfTYNl(getText().toString()));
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
        setText(this.vo5p9AUA.ivfTYNl(getText().toString()));
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            this.xINpNt2d = true;
            setText(this.vo5p9AUA.ivfTYNl(getText().toString()));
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
        dUI84();
    }

    public void setPrefix(String str) {
        this.njNibPNp = str;
    }

    public void setRegex(String str) {
        this.vskcqLTQ = str;
    }

    public CustomAmountTextInputEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = "₹ ";
        this.gmzPK = 6;
        this.zYD7SXW6 = 2;
        this.pz7TsV = "##,##,##,##,###";
        this.dNE3s = "##,##,##,##,###.";
        dUI84();
    }

    public CustomAmountTextInputEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = "₹ ";
        this.gmzPK = 6;
        this.zYD7SXW6 = 2;
        this.pz7TsV = "##,##,##,##,###";
        this.dNE3s = "##,##,##,##,###.";
        setInputType(8194);
        setImeOptions(6);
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
            CustomAmountTextInputEditText.this.setFilters(new InputFilter[]{!TextUtils.isEmpty(CustomAmountTextInputEditText.this.getRegex()) ? new CustomAmountAnimatedEditText.Bv3FS(CustomAmountTextInputEditText.this.getMaxDigitsBeforeDecimalPoint(), CustomAmountTextInputEditText.this.getMaxDigitsAfterDecimalPoint()) : new CustomAmountAnimatedEditText.Bv3FS(CustomAmountTextInputEditText.this.getMaxDigitsBeforeDecimalPoint(), CustomAmountTextInputEditText.this.getMaxDigitsAfterDecimalPoint())});
        }

        public final String aXYSYCVY(String str) {
            if (str.equals(".")) {
                return this.vo5p9AUA + ".";
            }
            return new DecimalFormat(this.vo5p9AUA + CustomAmountTextInputEditText.this.dNE3s + zDWsfFRp(str), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.njNibPNp.removeTextChangedListener(this);
            this.njNibPNp.setText(ivfTYNl(editable.toString()));
            AppCompatEditText appCompatEditText = this.njNibPNp;
            appCompatEditText.setSelection(appCompatEditText.getText().toString().length());
            this.njNibPNp.addTextChangedListener(this);
        }

        public final String eLbhX59K(String str) {
            return new DecimalFormat(this.vo5p9AUA + CustomAmountTextInputEditText.this.pz7TsV, DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
        }

        public final String ivfTYNl(String str) {
            String strReplaceAll = str.replaceAll("[₹, ]", "").trim().replaceAll("^\\s+", "");
            try {
                if (!TextUtils.isEmpty(strReplaceAll)) {
                    return strReplaceAll.contains(".") ? aXYSYCVY(strReplaceAll) : eLbhX59K(strReplaceAll);
                }
            } catch (NumberFormatException e10) {
                e10.toString();
            }
            return "";
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            CustomAmountTextInputEditText.this.xINpNt2d = false;
            CustomAmountTextInputEditText.this.fdmP9GD = false;
        }

        public final String zDWsfFRp(String str) {
            int length = (str.length() - 1) - str.indexOf(".");
            String str2 = "";
            if (length == 0 && (!CustomAmountTextInputEditText.this.isFocused() || CustomAmountTextInputEditText.this.xINpNt2d || CustomAmountTextInputEditText.this.fdmP9GD)) {
                return "00";
            }
            for (int i10 = 0; i10 < length && i10 < 2; i10++) {
                str2 = str2 + "0";
            }
            return str2;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
