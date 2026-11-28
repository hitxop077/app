package net.one97.paytm.common.widgets;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import easypay.manager.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CustomEditText extends LinearLayout {
    public String fdmP9GD;
    public View gmzPK;
    public EditText njNibPNp;
    public View vo5p9AUA;
    public int vskcqLTQ;
    public TextView xINpNt2d;
    public LinearLayout zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnFocusChangeListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                CustomEditText.this.vo5p9AUA.setBackgroundResource(Gyx10a.edit_view_divider_selected);
            } else {
                CustomEditText.this.vo5p9AUA.setBackgroundResource(Gyx10a.edit_view_divider);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements TextWatcher {
        public LNd998w(N1vNRFSd n1vNRFSd) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            throw null;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            throw null;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ Context njNibPNp;

        public MY3jR(Context context) {
            this.njNibPNp = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CustomEditText.this.njNibPNp.requestFocus();
            ((InputMethodManager) this.njNibPNp.getSystemService("input_method")).showSoftInput(CustomEditText.this.njNibPNp, 1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnFocusChangeListener {
        public final /* synthetic */ View.OnFocusChangeListener njNibPNp;

        public RFQ3AA8(View.OnFocusChangeListener onFocusChangeListener) {
            this.njNibPNp = onFocusChangeListener;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                CustomEditText.this.vo5p9AUA.setBackgroundResource(Gyx10a.edit_view_divider_selected);
            } else {
                CustomEditText.this.vo5p9AUA.setBackgroundResource(Gyx10a.edit_view_divider);
            }
            this.njNibPNp.onFocusChange(view, z10);
        }
    }

    public CustomEditText(Context context) {
        super(context);
        this.vskcqLTQ = 0;
        zDWsfFRp(context);
    }

    public final void eLbhX59K(int i10) {
        int i11 = this.vskcqLTQ;
        if (i11 == 0) {
            this.vskcqLTQ = i10;
        } else {
            this.vskcqLTQ = i10 | i11;
        }
    }

    public EditText getEditText() {
        return this.njNibPNp;
    }

    public String getText() {
        return this.njNibPNp.getText().toString();
    }

    public final void ivfTYNl(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Jg4Z0Io9.PasscodeEditText);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.PasscodeEditText_textSize, 0);
            int integer2 = typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.PasscodeEditText_maxLength, Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN);
            int integer3 = typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.PasscodeEditText_maxLines, 5);
            this.fdmP9GD = typedArrayObtainStyledAttributes.getString(Jg4Z0Io9.PasscodeEditText_inputType);
            String string = typedArrayObtainStyledAttributes.getString(Jg4Z0Io9.PasscodeEditText_hint);
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(Jg4Z0Io9.PasscodeEditText_textColorHint);
            boolean z10 = typedArrayObtainStyledAttributes.getBoolean(Jg4Z0Io9.PasscodeEditText_singleLine, false);
            boolean z11 = typedArrayObtainStyledAttributes.getBoolean(Jg4Z0Io9.PasscodeEditText_password, false);
            boolean z12 = typedArrayObtainStyledAttributes.getBoolean(Jg4Z0Io9.PasscodeEditText_isLastEditView, false);
            int integer4 = typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.PasscodeEditText_fontName, 0);
            typedArrayObtainStyledAttributes.recycle();
            this.njNibPNp.setTypeface(Typeface.create("sans-serif", 0));
            if (integer4 != 0) {
                if (integer4 == 1) {
                    p497q7.Lx1jI.cC1u7(context, this.njNibPNp, 0);
                } else if (integer4 == 2) {
                    p497q7.Lx1jI.sisiEl(context, this.njNibPNp, 0);
                } else if (integer4 == 3) {
                    p497q7.Lx1jI.ahGz5t(context, this.njNibPNp, 0);
                } else if (integer4 == 4) {
                    p497q7.Lx1jI.eeLOeo0r(context, this.njNibPNp, 0);
                }
            }
            if (integer != 0) {
                this.njNibPNp.setTextSize(2, integer);
            }
            String str = this.fdmP9GD;
            if (str == null || !str.equalsIgnoreCase("number")) {
                String str2 = this.fdmP9GD;
                if (str2 != null && str2.equalsIgnoreCase("numberDecimal")) {
                    this.vskcqLTQ = 8194;
                }
            } else {
                this.vskcqLTQ = 2;
            }
            String str3 = this.fdmP9GD;
            if (str3 != null) {
                if (str3.contains("textNoSuggestions")) {
                    eLbhX59K(524288);
                }
                if (this.fdmP9GD.contains("textCapWords")) {
                    eLbhX59K(8192);
                }
                if (this.fdmP9GD.contains("textMultiLine")) {
                    eLbhX59K(131072);
                }
                if (this.fdmP9GD.contains("textEmailAddress")) {
                    eLbhX59K(32);
                }
                this.njNibPNp.setInputType(this.vskcqLTQ);
            }
            if (string != null) {
                this.njNibPNp.setHint(string);
                this.xINpNt2d.setText(string);
            }
            if (colorStateList != null) {
                this.njNibPNp.setHintTextColor(colorStateList);
            }
            this.njNibPNp.setSingleLine(z10);
            if (z11) {
                eLbhX59K(129);
                this.njNibPNp.setInputType(this.vskcqLTQ);
                this.njNibPNp.setTypeface(Typeface.SANS_SERIF);
            }
            this.njNibPNp.setFilters(new InputFilter[]{new InputFilter.LengthFilter(integer2)});
            this.njNibPNp.setMaxLines(integer3);
            this.njNibPNp.setTextColor(p497q7.SFMiYa.QR_KEY_BLACK);
            if (z12) {
                this.njNibPNp.setImeOptions(6);
            } else {
                this.njNibPNp.setImeOptions(5);
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void setEditableDisable() {
        this.njNibPNp.setEnabled(false);
    }

    public void setEditableEnable() {
        this.njNibPNp.setEnabled(true);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        this.njNibPNp.setEnabled(z10);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        this.njNibPNp.setFilters(inputFilterArr);
    }

    public void setFocusChangedListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.njNibPNp.setOnFocusChangeListener(new RFQ3AA8(onFocusChangeListener));
    }

    public void setFocusSelected(boolean z10) {
        try {
            if (z10) {
                this.vo5p9AUA.setBackgroundResource(Gyx10a.edit_view_divider_selected);
            } else {
                this.vo5p9AUA.setBackgroundResource(Gyx10a.edit_view_divider);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // android.view.View
    public void setFocusable(boolean z10) {
        this.njNibPNp.setFocusable(z10);
    }

    @Override // android.view.View
    public void setFocusableInTouchMode(boolean z10) {
        this.njNibPNp.setFocusableInTouchMode(z10);
    }

    public void setHint(String str) {
        this.njNibPNp.setHint(str);
        this.xINpNt2d.setText(str);
    }

    public void setHintColor(int i10) {
        this.njNibPNp.setHintTextColor(i10);
    }

    public void setHintSpanned(SpannableString spannableString) {
        this.njNibPNp.setHint(spannableString);
        this.xINpNt2d.setText(spannableString);
    }

    public void setInputType(String str) {
        if (str.equals("text")) {
            this.njNibPNp.setInputType(1);
            return;
        }
        if (str.equals("number")) {
            this.njNibPNp.setInputType(2);
        } else if (str.equals(p497q7.SFMiYa.TEXT_AND_NUMBER)) {
            this.njNibPNp.setInputType(3);
        } else if (str.equals(p497q7.SFMiYa.DECIMAL_NUMBER_TYPE)) {
            this.njNibPNp.setInputType(8194);
        }
    }

    public void setLeftBottomTextPadding(int i10, int i11) {
        EditText editText = this.njNibPNp;
        if (editText != null) {
            editText.setPadding(i10, 0, 0, i11);
        }
    }

    public void setLeftTextPadding(int i10) {
        EditText editText = this.njNibPNp;
        if (editText != null) {
            editText.setPadding(i10, 0, 0, 0);
        }
    }

    public void setMaxLength(int i10) {
        this.njNibPNp.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i10)});
    }

    public void setText(String str) {
        this.njNibPNp.setText(str);
    }

    public void setTextChangeListener(N1vNRFSd n1vNRFSd) {
        this.njNibPNp.addTextChangedListener(new LNd998w(n1vNRFSd));
    }

    public void setTextSize(int i10) {
        this.njNibPNp.setTextSize(2, i10);
    }

    public void setUnderlineVisibility() {
        this.vo5p9AUA.setVisibility(8);
    }

    public void setUtilityMaxLength(int i10) {
        this.njNibPNp.setFilters(new InputFilter[]{new W7Cnq5(i10, 3)});
    }

    public final void zDWsfFRp(Context context) {
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(AXWzg4r.layout_custom_edit_view, this);
        this.gmzPK = viewInflate;
        this.zYD7SXW6 = (LinearLayout) viewInflate.findViewById(NUIvmoc.lyt_custom_edit_view);
        EditText editText = (EditText) this.gmzPK.findViewById(NUIvmoc.edit_view);
        this.njNibPNp = editText;
        editText.setEllipsize(TextUtils.TruncateAt.END);
        this.vo5p9AUA = this.gmzPK.findViewById(NUIvmoc.image_underline);
        TextView textView = (TextView) this.gmzPK.findViewById(NUIvmoc.floating_hint);
        this.xINpNt2d = textView;
        textView.setVisibility(8);
        this.zYD7SXW6.setOnClickListener(new MY3jR(context));
        this.njNibPNp.setOnFocusChangeListener(new AAnYcst());
    }

    public CustomEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vskcqLTQ = 0;
        zDWsfFRp(context);
        ivfTYNl(context, attributeSet);
    }

    public CustomEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.vskcqLTQ = 0;
        zDWsfFRp(context);
        ivfTYNl(context, attributeSet);
    }

    private void setShowHint(boolean z10) {
    }
}
