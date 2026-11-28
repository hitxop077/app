package net.one97.paytm.utils;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class CJRDottedProgressBar extends LinearLayout {
    public int fdmP9GD;
    public int gmzPK;
    public int njNibPNp;
    public Runnable pz7TsV;
    public int vo5p9AUA;
    public boolean vskcqLTQ;
    public Handler xINpNt2d;
    public long zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CJRDottedProgressBar.this.vskcqLTQ) {
                try {
                    CJRDottedProgressBar cJRDottedProgressBar = CJRDottedProgressBar.this;
                    cJRDottedProgressBar.fdmP9GD = (cJRDottedProgressBar.fdmP9GD + 1) % CJRDottedProgressBar.this.getChildCount();
                    for (int i10 = 0; i10 < CJRDottedProgressBar.this.getChildCount(); i10++) {
                        CJRDottedProgressBar.this.getChildAt(i10).setSelected(false);
                    }
                    CJRDottedProgressBar cJRDottedProgressBar2 = CJRDottedProgressBar.this;
                    cJRDottedProgressBar2.getChildAt(cJRDottedProgressBar2.fdmP9GD).setSelected(true);
                    CJRDottedProgressBar.this.xINpNt2d.postDelayed(CJRDottedProgressBar.this.pz7TsV, CJRDottedProgressBar.this.zYD7SXW6);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }
    }

    public CJRDottedProgressBar(Context context) {
        super(context);
        this.njNibPNp = 6;
        this.vo5p9AUA = 8;
        this.gmzPK = 3;
        this.zYD7SXW6 = 300L;
        this.fdmP9GD = 0;
        this.vskcqLTQ = false;
        this.pz7TsV = new MY3jR();
        dUI84();
    }

    public final void dUI84() {
        this.xINpNt2d = new Handler();
        setOrientation(0);
        int iApplyDimension = (int) TypedValue.applyDimension(1, this.vo5p9AUA, getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, this.njNibPNp, getResources().getDisplayMetrics());
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            View view = new View(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iApplyDimension, iApplyDimension);
            layoutParams.setMargins(iApplyDimension2, iApplyDimension2, iApplyDimension2, iApplyDimension2);
            view.setLayoutParams(layoutParams);
            view.setBackgroundResource(net.one97.paytm.common.widgets.Gyx10a.dotted_progress_bar_item_bg);
            addView(view);
        }
    }

    public CJRDottedProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = 6;
        this.vo5p9AUA = 8;
        this.gmzPK = 3;
        this.zYD7SXW6 = 300L;
        this.fdmP9GD = 0;
        this.vskcqLTQ = false;
        this.pz7TsV = new MY3jR();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, net.one97.paytm.common.widgets.Jg4Z0Io9.CJRDottedProgressBar);
        if (typedArrayObtainStyledAttributes != null) {
            int integer = typedArrayObtainStyledAttributes.getInteger(net.one97.paytm.common.widgets.Jg4Z0Io9.CJRDottedProgressBar_dot_size, -1);
            if (integer != -1) {
                this.vo5p9AUA = integer;
            }
            int integer2 = typedArrayObtainStyledAttributes.getInteger(net.one97.paytm.common.widgets.Jg4Z0Io9.CJRDottedProgressBar_dot_margin, -1);
            if (integer2 != -1) {
                this.njNibPNp = integer2;
            }
        }
        dUI84();
    }

    public CJRDottedProgressBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = 6;
        this.vo5p9AUA = 8;
        this.gmzPK = 3;
        this.zYD7SXW6 = 300L;
        this.fdmP9GD = 0;
        this.vskcqLTQ = false;
        this.pz7TsV = new MY3jR();
        dUI84();
    }
}
