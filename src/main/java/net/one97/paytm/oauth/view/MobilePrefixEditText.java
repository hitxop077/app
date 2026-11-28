package net.one97.paytm.oauth.view;

import Ag.LNd998w;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.autofill.AutofillValue;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import fc6oya3h.RFQ3AA8;
import java.lang.reflect.Field;
import net.one97.paytm.oauth.utils.OAuthUtils;
import p261ig.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class MobilePrefixEditText extends AppCompatEditText {
    public boolean fdmP9GD;
    public String gmzPK;
    public final int njNibPNp;
    public TextWatcher pz7TsV;
    public final String vo5p9AUA;
    public long vskcqLTQ;
    public int xINpNt2d;
    public AAnYcst zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void afterTextChanged(Editable editable);
    }

    public MobilePrefixEditText(Context context) {
        super(context);
        this.njNibPNp = 11;
        this.vo5p9AUA = "^(\\+91[\\-\\s]?)?[0]?(91)?[6789]\\d{9}$";
        this.gmzPK = "+91 ";
        this.xINpNt2d = "+91 ".length() + 11;
        this.fdmP9GD = false;
        this.vskcqLTQ = 0L;
        this.pz7TsV = new MY3jR();
        osx7Pl0E();
    }

    private InputFilter[] getMobileNumberFilters() {
        return new InputFilter[]{new InputFilter() { // from class: Ag.RFQ3AA8
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
                return this.eszJ2B0a.dUI84(charSequence, i10, i11, spanned, i12, i13);
            }
        }, new InputFilter.LengthFilter(this.xINpNt2d)};
    }

    private void osx7Pl0E() {
        if (getTag() != null) {
            String string = getTag().toString();
            this.gmzPK = string;
            this.xINpNt2d = string.length() + 11;
        }
        Typeface typeface = getTypeface();
        setInputType(18);
        setTypeface(typeface);
        setTransformationMethod(new LNd998w());
        oZ7qYn();
        setFilters(getMobileNumberFilters());
        addTextChangedListener(this.pz7TsV);
    }

    private void rjljd6i() {
        try {
            Field declaredField = TextView.class.getDeclaredField("mEditor");
            declaredField.setAccessible(true);
            Class.forName("android.widget.Editor").getDeclaredField("mInsertionControllerEnabled").set(declaredField.get(this), Boolean.FALSE);
        } catch (Exception e10) {
            e10.toString();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void autofill(AutofillValue autofillValue) {
        super.autofill(autofillValue);
        if (Build.VERSION.SDK_INT >= 26) {
            zPJpxWz(autofillValue.getTextValue().toString());
        }
    }

    public final /* synthetic */ CharSequence dUI84(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (i12 >= this.gmzPK.length()) {
            return null;
        }
        if (!TextUtils.isEmpty(charSequence) && !TextUtils.isEmpty(spanned)) {
            return "";
        }
        if (TextUtils.isEmpty(charSequence)) {
            return String.valueOf(this.gmzPK.charAt(i12));
        }
        return null;
    }

    public int getMaxLength() {
        return this.xINpNt2d;
    }

    @Override // android.widget.TextView
    public boolean isSuggestionsEnabled() {
        return !this.fdmP9GD;
    }

    public final void ivfTYNl(String str, int i10) {
        String strReplace = str.replace("+91 ", "").replace(" ", "");
        if (strReplace.length() > 5) {
            str = "+91 " + (strReplace.substring(0, 5) + " " + strReplace.substring(5));
        }
        if (i10 < str.length()) {
            i10++;
        }
        setText(str);
        try {
            if (i10 < str.length()) {
                setSelection(i10);
            } else {
                setSelection(str.length());
            }
        } catch (IndexOutOfBoundsException e10) {
            e10.getMessage();
        }
    }

    public final void oZ7qYn() {
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(RFQ3AA8.eLbhX59K(getContext(), VVpVRy.silver));
        int length = this.gmzPK.length();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.gmzPK);
        spannableStringBuilder.setSpan(foregroundColorSpan, 0, length, 18);
        setText(spannableStringBuilder);
        setSelection(length);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        if (i10 != 16908322 && i10 != 16908337) {
            return super.onTextContextMenuItem(i10);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (clipboardManager.getPrimaryClip() == null || clipboardManager.getPrimaryClip().getItemCount() <= 0 || clipboardManager.getPrimaryClip().getItemAt(0) == null || TextUtils.isEmpty(clipboardManager.getPrimaryClip().getItemAt(0).getText())) {
            return true;
        }
        zPJpxWz(clipboardManager.getPrimaryClip().getItemAt(0).getText().toString().replaceAll("\\s", ""));
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.fdmP9GD && SystemClock.elapsedRealtime() - this.vskcqLTQ < 1000) {
            OAuthUtils.hOK23P5(this);
            return false;
        }
        this.vskcqLTQ = SystemClock.elapsedRealtime();
        if (motionEvent.getAction() == 0 && this.fdmP9GD) {
            rjljd6i();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setTextChangedListener(AAnYcst aAnYcst) {
        this.zYD7SXW6 = aAnYcst;
    }

    public final void zPJpxWz(String str) {
        if (str.matches("^(\\+91[\\-\\s]?)?[0]?(91)?[6789]\\d{9}$")) {
            String strSubstring = str.length() >= 10 ? str.substring(str.length() - 10) : str.replace("+91", "");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.gmzPK + OAuthUtils.n84TFkA9(strSubstring));
            spannableStringBuilder.setSpan(new StyleSpan(0), 0, strSubstring.length(), 18);
            setText(spannableStringBuilder);
            int length = this.xINpNt2d;
            if (spannableStringBuilder.length() < this.xINpNt2d) {
                length = spannableStringBuilder.length();
            }
            setSelection(length);
        }
    }

    public MobilePrefixEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = 11;
        this.vo5p9AUA = "^(\\+91[\\-\\s]?)?[0]?(91)?[6789]\\d{9}$";
        this.gmzPK = "+91 ";
        this.xINpNt2d = "+91 ".length() + 11;
        this.fdmP9GD = false;
        this.vskcqLTQ = 0L;
        this.pz7TsV = new MY3jR();
        osx7Pl0E();
    }

    public MobilePrefixEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = 11;
        this.vo5p9AUA = "^(\\+91[\\-\\s]?)?[0]?(91)?[6789]\\d{9}$";
        this.gmzPK = "+91 ";
        this.xINpNt2d = "+91 ".length() + 11;
        this.fdmP9GD = false;
        this.vskcqLTQ = 0L;
        this.pz7TsV = new MY3jR();
        osx7Pl0E();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TextWatcher {
        public int njNibPNp;

        public MY3jR() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string = editable.toString();
            int length = string.length();
            boolean z10 = this.njNibPNp > length;
            if (MobilePrefixEditText.this.getSelectionStart() == MobilePrefixEditText.this.gmzPK.length() - 1 && length > MobilePrefixEditText.this.gmzPK.length()) {
                MobilePrefixEditText.this.removeTextChangedListener(this);
                String strSubstring = string.substring(MobilePrefixEditText.this.getSelectionStart());
                MobilePrefixEditText mobilePrefixEditText = MobilePrefixEditText.this;
                mobilePrefixEditText.setText(String.format("%s%s", mobilePrefixEditText.gmzPK, strSubstring));
                MobilePrefixEditText mobilePrefixEditText2 = MobilePrefixEditText.this;
                mobilePrefixEditText2.setSelection(mobilePrefixEditText2.gmzPK.length());
                MobilePrefixEditText.this.addTextChangedListener(this);
            } else if (!string.startsWith(MobilePrefixEditText.this.gmzPK)) {
                MobilePrefixEditText.this.removeTextChangedListener(this);
                if (string.length() < MobilePrefixEditText.this.gmzPK.length()) {
                    MobilePrefixEditText mobilePrefixEditText3 = MobilePrefixEditText.this;
                    mobilePrefixEditText3.setText(mobilePrefixEditText3.gmzPK);
                    MobilePrefixEditText mobilePrefixEditText4 = MobilePrefixEditText.this;
                    mobilePrefixEditText4.setSelection(mobilePrefixEditText4.length());
                } else if (MobilePrefixEditText.this.getSelectionStart() == MobilePrefixEditText.this.gmzPK.length() - 1) {
                    String strSubstring2 = string.substring(MobilePrefixEditText.this.getSelectionStart());
                    MobilePrefixEditText mobilePrefixEditText5 = MobilePrefixEditText.this;
                    mobilePrefixEditText5.setText(String.format("%s%s", mobilePrefixEditText5.gmzPK, strSubstring2));
                    MobilePrefixEditText mobilePrefixEditText6 = MobilePrefixEditText.this;
                    mobilePrefixEditText6.setSelection(mobilePrefixEditText6.gmzPK.length());
                }
                MobilePrefixEditText.this.addTextChangedListener(this);
            } else if (!z10) {
                MobilePrefixEditText.this.removeTextChangedListener(this);
                int selectionStart = MobilePrefixEditText.this.getSelectionStart();
                if (selectionStart < string.length()) {
                    selectionStart--;
                }
                MobilePrefixEditText.this.ivfTYNl(string, selectionStart);
                MobilePrefixEditText.this.addTextChangedListener(this);
            }
            if (MobilePrefixEditText.this.zYD7SXW6 != null) {
                MobilePrefixEditText.this.zYD7SXW6.afterTextChanged(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            this.njNibPNp = MobilePrefixEditText.this.getText().length();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
