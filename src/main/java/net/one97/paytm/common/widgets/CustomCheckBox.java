package net.one97.paytm.common.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CheckBox;
import android.widget.CompoundButton;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CustomCheckBox extends CheckBox {
    public CompoundButton.OnCheckedChangeListener njNibPNp;

    public CustomCheckBox(Context context) {
        super(context);
    }

    public CompoundButton.OnCheckedChangeListener getCustomOnCheckedChangeListener() {
        return this.njNibPNp;
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        super.setOnCheckedChangeListener(onCheckedChangeListener);
        this.njNibPNp = onCheckedChangeListener;
    }

    public CustomCheckBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
