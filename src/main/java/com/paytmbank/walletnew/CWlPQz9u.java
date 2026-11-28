package com.paytmbank.walletnew;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class CWlPQz9u extends Dialog {
    public int njNibPNp;

    public CWlPQz9u(Activity activity) {
        super(activity);
        this.njNibPNp = 0;
        if (activity != null) {
            this.njNibPNp = p497q7.Lx1jI.yRR2N(activity) * 14;
        }
    }

    @Override // android.app.Dialog
    public void show() {
        Window window = getWindow();
        window.setBackgroundDrawableResource(R.color.white);
        window.addFlags(2);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        int i10 = this.njNibPNp;
        if (i10 > 0) {
            layoutParams.width = i10;
        }
        layoutParams.height = -2;
        layoutParams.dimAmount = 0.7f;
        super.show();
        getWindow().setAttributes(layoutParams);
    }
}
