package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.RkdvoZ;
import com.google.android.material.internal.ZKBAd;
import com.google.android.material.textfield.TextInputLayout;
import g13xi.HicDZW;
import g13xi.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {
    public final EditText gmzPK;
    public final Chip njNibPNp;
    public final TextInputLayout vo5p9AUA;
    public TextView xINpNt2d;
    public TextWatcher zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends RkdvoZ {
        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.njNibPNp.setText(ChipTextInputComboView.this.eLbhX59K("00"));
                return;
            }
            String strELbhX59K = ChipTextInputComboView.this.eLbhX59K(editable);
            Chip chip = ChipTextInputComboView.this.njNibPNp;
            if (TextUtils.isEmpty(strELbhX59K)) {
                strELbhX59K = ChipTextInputComboView.this.eLbhX59K("00");
            }
            chip.setText(strELbhX59K);
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final String eLbhX59K(CharSequence charSequence) {
        return TimeModel.eszJ2B0a(getResources(), charSequence);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.njNibPNp.isChecked();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        zDWsfFRp();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        this.njNibPNp.setChecked(z10);
        this.gmzPK.setVisibility(z10 ? 0 : 4);
        this.njNibPNp.setVisibility(z10 ? 8 : 0);
        if (isChecked()) {
            ZKBAd.jAM6dcNA(this.gmzPK, false);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.njNibPNp.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        this.njNibPNp.setTag(i10, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.njNibPNp.toggle();
    }

    public final void zDWsfFRp() {
        this.gmzPK.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(HicDZW.material_time_chip, (ViewGroup) this, false);
        this.njNibPNp = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(HicDZW.material_time_input, (ViewGroup) this, false);
        this.vo5p9AUA = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.gmzPK = editText;
        editText.setVisibility(4);
        AAnYcst aAnYcst = new AAnYcst();
        this.zYD7SXW6 = aAnYcst;
        editText.addTextChangedListener(aAnYcst);
        zDWsfFRp();
        addView(chip);
        addView(textInputLayout);
        this.xINpNt2d = (TextView) findViewById(W7Cnq5.material_label);
        editText.setId(B7egvu.qLLw0g());
        B7egvu.nZaGFW(this.xINpNt2d, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
