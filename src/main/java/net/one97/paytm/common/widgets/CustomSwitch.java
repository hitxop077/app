package net.one97.paytm.common.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.Switch;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CustomSwitch extends Switch {
    public CompoundButton.OnCheckedChangeListener njNibPNp;

    public CustomSwitch(Context context) {
        super(context);
    }

    public CompoundButton.OnCheckedChangeListener getCustomCheckedChangeListener() {
        return this.njNibPNp;
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        super.setOnCheckedChangeListener(onCheckedChangeListener);
        this.njNibPNp = onCheckedChangeListener;
    }

    public CustomSwitch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
