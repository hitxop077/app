package net.one97.paytm.common.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import easypay.manager.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class EditTextWithLabel extends LinearLayout {
    public int dNE3s;
    public RelativeLayout fdmP9GD;
    public TextView gmzPK;
    public CustomAutoCompleteTextView njNibPNp;
    public String pz7TsV;
    public TextView vo5p9AUA;
    public TextView vskcqLTQ;
    public View xINpNt2d;
    public View zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public final /* synthetic */ Context njNibPNp;

        public AAnYcst(Context context) {
            this.njNibPNp = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditTextWithLabel.this.njNibPNp.requestFocus();
            ((InputMethodManager) this.njNibPNp.getSystemService("input_method")).showSoftInput(EditTextWithLabel.this.njNibPNp, 1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements TextWatcher {
        public LNd998w(CustomEditText.N1vNRFSd n1vNRFSd) {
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
    public class N1vNRFSd implements View.OnFocusChangeListener {
        public final /* synthetic */ View.OnFocusChangeListener njNibPNp;

        public N1vNRFSd(View.OnFocusChangeListener onFocusChangeListener) {
            this.njNibPNp = onFocusChangeListener;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                EditTextWithLabel.this.zYD7SXW6.setBackgroundResource(Gyx10a.edit_view_divider_selected);
            } else {
                EditTextWithLabel.this.zYD7SXW6.setBackgroundResource(Gyx10a.edit_view_divider);
            }
            this.njNibPNp.onFocusChange(view, z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnFocusChangeListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (z10) {
                EditTextWithLabel.this.zYD7SXW6.setBackgroundResource(Gyx10a.edit_view_divider_selected);
            } else {
                EditTextWithLabel.this.zYD7SXW6.setBackgroundResource(Gyx10a.edit_view_divider);
            }
        }
    }

    public EditTextWithLabel(Context context) {
        super(context);
        this.dNE3s = 0;
        zDWsfFRp(context);
    }

    public final void eLbhX59K(int i10) {
        int i11 = this.dNE3s;
        if (i11 == 0) {
            this.dNE3s = i10;
        } else {
            this.dNE3s = i10 | i11;
        }
    }

    public CustomAutoCompleteTextView getAutoCompleteTextView() {
        return this.njNibPNp;
    }

    public TextView getRightLabel() {
        return this.vo5p9AUA;
    }

    public RelativeLayout getRootLayout() {
        return this.fdmP9GD;
    }

    public Editable getText() {
        return this.njNibPNp.getText();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00b0  */
    public final void ivfTYNl(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Jg4Z0Io9.PasscodeEditText);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.PasscodeEditText_textSize, 0);
            int integer2 = typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.PasscodeEditText_labelSize, 0);
            int integer3 = typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.PasscodeEditText_maxLength, Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN);
            int integer4 = typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.PasscodeEditText_maxLines, 5);
            this.pz7TsV = typedArrayObtainStyledAttributes.getString(Jg4Z0Io9.PasscodeEditText_inputType);
            String string = typedArrayObtainStyledAttributes.getString(Jg4Z0Io9.PasscodeEditText_hint);
            String string2 = typedArrayObtainStyledAttributes.getString(Jg4Z0Io9.PasscodeEditText_leftLabel);
            String string3 = typedArrayObtainStyledAttributes.getString(Jg4Z0Io9.PasscodeEditText_rightLabel);
            boolean z10 = typedArrayObtainStyledAttributes.getBoolean(Jg4Z0Io9.PasscodeEditText_singleLine, false);
            boolean z11 = typedArrayObtainStyledAttributes.getBoolean(Jg4Z0Io9.PasscodeEditText_password, false);
            int integer5 = typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.PasscodeEditText_fontName, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (integer5 != 0) {
                if (integer5 == 1) {
                    p497q7.Lx1jI.cC1u7(context, this.njNibPNp, 0);
                    p497q7.Lx1jI.cC1u7(context, this.vo5p9AUA, 0);
                    p497q7.Lx1jI.cC1u7(context, this.gmzPK, 0);
                } else if (integer5 == 2) {
                    p497q7.Lx1jI.sisiEl(context, this.njNibPNp, 0);
                    p497q7.Lx1jI.ziEMq(context, this.vo5p9AUA, 0);
                    p497q7.Lx1jI.ziEMq(context, this.gmzPK, 0);
                } else if (integer5 == 3) {
                    p497q7.Lx1jI.ahGz5t(context, this.njNibPNp, 0);
                    p497q7.Lx1jI.ahGz5t(context, this.vo5p9AUA, 0);
                    p497q7.Lx1jI.ahGz5t(context, this.gmzPK, 0);
                } else if (integer5 == 4) {
                    p497q7.Lx1jI.eeLOeo0r(context, this.njNibPNp, 0);
                    p497q7.Lx1jI.eeLOeo0r(context, this.vo5p9AUA, 0);
                    p497q7.Lx1jI.eeLOeo0r(context, this.gmzPK, 0);
                }
            }
            if (integer != 0) {
                this.njNibPNp.setTextSize(2, integer);
                if (integer2 != 0) {
                    integer = integer2;
                }
            } else {
                integer = integer2;
            }
            if (integer != 0) {
                float f10 = integer;
                this.vo5p9AUA.setTextSize(2, f10);
                this.gmzPK.setTextSize(2, f10);
            }
            String str = this.pz7TsV;
            if (str == null || !str.equalsIgnoreCase("number")) {
                String str2 = this.pz7TsV;
                if (str2 != null && str2.equalsIgnoreCase("numberDecimal")) {
                    this.dNE3s = 8194;
                }
            } else {
                this.dNE3s = 2;
            }
            String str3 = this.pz7TsV;
            if (str3 != null) {
                if (str3.contains("textNoSuggestions")) {
                    eLbhX59K(524288);
                }
                if (this.pz7TsV.contains("textCapWords")) {
                    eLbhX59K(8192);
                }
                if (this.pz7TsV.contains("textMultiLine")) {
                    eLbhX59K(131072);
                }
                if (this.pz7TsV.contains("textEmailAddress")) {
                    eLbhX59K(32);
                }
                this.njNibPNp.setInputType(this.dNE3s);
            }
            if (string != null) {
                this.njNibPNp.setHint(string);
                this.vskcqLTQ.setText(string);
            }
            if (string2 != null) {
                setLeftLabel(string2);
                this.gmzPK.setVisibility(0);
            }
            if (string3 != null) {
                setRightLabel(string3);
                this.vo5p9AUA.setVisibility(0);
            }
            this.njNibPNp.setSingleLine(z10);
            if (z11) {
                eLbhX59K(129);
                this.njNibPNp.setInputType(this.dNE3s);
            }
            this.njNibPNp.setFilters(new InputFilter[]{new InputFilter.LengthFilter(integer3)});
            this.njNibPNp.setMaxLines(integer4);
            this.njNibPNp.setImeOptions(5);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public void setAlphaNumericKeyBoard() {
        this.njNibPNp.setInputType(1);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        this.njNibPNp.setEnabled(z10);
    }

    public void setFocusChangedListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.njNibPNp.setOnFocusChangeListener(new N1vNRFSd(onFocusChangeListener));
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
        this.vskcqLTQ.setText(str);
    }

    public void setImeOption(int i10) {
        this.njNibPNp.setImeOptions(i10);
    }

    public void setLeftBottomTextPadding(int i10, int i11) {
        CustomAutoCompleteTextView customAutoCompleteTextView = this.njNibPNp;
        if (customAutoCompleteTextView != null) {
            customAutoCompleteTextView.setPadding(i10, 0, 0, i11);
        }
    }

    public void setLeftLabel(String str) {
        this.gmzPK.setText(str);
    }

    public void setLeftLabelVisibility(int i10) {
        this.gmzPK.setVisibility(i10);
    }

    public void setLeftTextPadding(int i10) {
        CustomAutoCompleteTextView customAutoCompleteTextView = this.njNibPNp;
        if (customAutoCompleteTextView != null) {
            customAutoCompleteTextView.setPadding(i10, 0, 0, 0);
        }
    }

    public void setMaxLength(int i10) {
        this.njNibPNp.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i10)});
    }

    public void setNumericKeyBoard() {
        this.njNibPNp.setInputType(2);
    }

    public void setRegEx(String str) {
        this.njNibPNp.addTextChangedListener(new MY3jR(str));
    }

    public void setRightLabel(String str) {
        this.vo5p9AUA.setText(str);
    }

    public void setRightLabelVisibility(int i10) {
        this.vo5p9AUA.setVisibility(i10);
    }

    @Override // android.view.View
    public void setSelected(boolean z10) {
        if (z10) {
            this.zYD7SXW6.setBackgroundResource(Gyx10a.edit_view_divider_selected);
        } else {
            this.zYD7SXW6.setBackgroundResource(Gyx10a.edit_view_divider);
        }
    }

    public void setText(String str) {
        CustomAutoCompleteTextView customAutoCompleteTextView = this.njNibPNp;
        if (customAutoCompleteTextView != null) {
            customAutoCompleteTextView.setText(str);
        }
    }

    public void setTextChangeListener(CustomEditText.N1vNRFSd n1vNRFSd) {
        this.njNibPNp.addTextChangedListener(new LNd998w(n1vNRFSd));
    }

    public void setTextSize(int i10) {
        this.njNibPNp.setTextSize(2, i10);
    }

    public void setUnderlineVisibility() {
        this.zYD7SXW6.setVisibility(8);
    }

    public final void zDWsfFRp(Context context) {
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(AXWzg4r.layout_edit_text_with_label, this);
        this.xINpNt2d = viewInflate;
        this.fdmP9GD = (RelativeLayout) viewInflate.findViewById(NUIvmoc.lyt_custom_edit_view);
        CustomAutoCompleteTextView customAutoCompleteTextView = (CustomAutoCompleteTextView) this.xINpNt2d.findViewById(NUIvmoc.edit_field);
        this.njNibPNp = customAutoCompleteTextView;
        customAutoCompleteTextView.setImeOptions(5);
        this.vo5p9AUA = (TextView) this.xINpNt2d.findViewById(NUIvmoc.right_label);
        this.gmzPK = (TextView) this.xINpNt2d.findViewById(NUIvmoc.left_label);
        this.njNibPNp.setEllipsize(TextUtils.TruncateAt.END);
        this.zYD7SXW6 = this.xINpNt2d.findViewById(NUIvmoc.image_underline);
        TextView textView = (TextView) this.xINpNt2d.findViewById(NUIvmoc.floating_hint);
        this.vskcqLTQ = textView;
        textView.setVisibility(8);
        this.fdmP9GD.setOnClickListener(new AAnYcst(context));
        this.njNibPNp.setOnFocusChangeListener(new RFQ3AA8());
    }

    public EditTextWithLabel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dNE3s = 0;
        zDWsfFRp(context);
        ivfTYNl(context, attributeSet);
    }

    public EditTextWithLabel(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.dNE3s = 0;
        zDWsfFRp(context);
        ivfTYNl(context, attributeSet);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TextWatcher {
        public String njNibPNp = "";
        public final /* synthetic */ String vo5p9AUA;

        public MY3jR(String str) {
            this.vo5p9AUA = str;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            String string = charSequence.toString();
            if (string.equals("")) {
                return;
            }
            if (string.matches(this.vo5p9AUA)) {
                this.njNibPNp = string;
            } else {
                EditTextWithLabel.this.njNibPNp.setText(this.njNibPNp);
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void setShowHint(boolean z10) {
    }
}
