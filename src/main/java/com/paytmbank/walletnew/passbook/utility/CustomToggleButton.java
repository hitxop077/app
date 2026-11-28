package com.paytmbank.walletnew.passbook.utility;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatToggleButton;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CustomToggleButton extends AppCompatToggleButton {
    public CompoundButton.OnCheckedChangeListener zYD7SXW6;

    public CustomToggleButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public CompoundButton.OnCheckedChangeListener getCustomOnCheckedChangeListener() {
        return this.zYD7SXW6;
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        super.setOnCheckedChangeListener(onCheckedChangeListener);
        this.zYD7SXW6 = onCheckedChangeListener;
    }

    public CustomToggleButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CustomToggleButton(Context context) {
        super(context);
    }
}
