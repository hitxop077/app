package net.one97.paytm.common.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import androidx.core.view.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CustomAutoCompleteInputLayout extends BaseAutoCompleteLayout implements View.OnFocusChangeListener {
    public AutoCompleteTextView cb8NZGY;

    public CustomAutoCompleteInputLayout(Context context) {
        this(context, null, 0, 0);
    }

    private void setAutoCompleteTextView(AutoCompleteTextView autoCompleteTextView) {
        if (this.cb8NZGY != null) {
            throw new IllegalArgumentException("We already have an AutoCompleteTextView, can only have one");
        }
        this.cb8NZGY = autoCompleteTextView;
        autoCompleteTextView.setInputType(33);
        this.cb8NZGY.setOnFocusChangeListener(this);
        isInEditMode();
    }

    @Override // com.google.android.material.textfield.TextInputLayout, android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof AutoCompleteTextView)) {
            super.addView(view, i10, layoutParams);
        } else {
            setAutoCompleteTextView((AutoCompleteTextView) view);
            super.addView(view, 0, layoutParams);
        }
    }

    public AutoCompleteTextView getAutoCompleteTextView() {
        return this.cb8NZGY;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z10) {
        if (z10 && B7egvu.hOK23P5(this)) {
            this.cb8NZGY.showDropDown();
        }
    }

    public CustomAutoCompleteInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    public CustomAutoCompleteInputLayout(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public CustomAutoCompleteInputLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet);
        setOrientation(1);
        setAddStatesFromChildren(true);
    }
}
