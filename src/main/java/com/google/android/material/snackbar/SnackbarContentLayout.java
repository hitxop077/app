package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import g13xi.N1vNRFSd;
import g13xi.RFQ3AA8;
import g13xi.W7Cnq5;
import rsd3jae.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SnackbarContentLayout extends LinearLayout implements k1aoke9.MY3jR {
    public final TimeInterpolator gmzPK;
    public TextView njNibPNp;
    public Button vo5p9AUA;
    public int zYD7SXW6;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    public static void zDWsfFRp(View view, int i10, int i11) {
        if (B7egvu.bzHsCEa(view)) {
            B7egvu.gGesuy64(view, B7egvu.gA0EO(view), i10, B7egvu.jdF33N(view), i11);
        } else {
            view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), i11);
        }
    }

    @Override // k1aoke9.MY3jR
    public void aXYSYCVY(int i10, int i11) {
        this.njNibPNp.setAlpha(1.0f);
        long j10 = i11;
        long j11 = i10;
        this.njNibPNp.animate().alpha(0.0f).setDuration(j10).setInterpolator(this.gmzPK).setStartDelay(j11).start();
        if (this.vo5p9AUA.getVisibility() == 0) {
            this.vo5p9AUA.setAlpha(1.0f);
            this.vo5p9AUA.animate().alpha(0.0f).setDuration(j10).setInterpolator(this.gmzPK).setStartDelay(j11).start();
        }
    }

    public void eLbhX59K(float f10) {
        if (f10 != 1.0f) {
            this.vo5p9AUA.setTextColor(rhrh7l5.MY3jR.zPJpxWz(rhrh7l5.MY3jR.zDWsfFRp(this, RFQ3AA8.colorSurface), this.vo5p9AUA.getCurrentTextColor(), f10));
        }
    }

    @Override // k1aoke9.MY3jR
    public void eszJ2B0a(int i10, int i11) {
        this.njNibPNp.setAlpha(0.0f);
        long j10 = i11;
        long j11 = i10;
        this.njNibPNp.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.gmzPK).setStartDelay(j11).start();
        if (this.vo5p9AUA.getVisibility() == 0) {
            this.vo5p9AUA.setAlpha(0.0f);
            this.vo5p9AUA.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.gmzPK).setStartDelay(j11).start();
        }
    }

    public Button getActionView() {
        return this.vo5p9AUA;
    }

    public TextView getMessageView() {
        return this.njNibPNp;
    }

    public final boolean ivfTYNl(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.njNibPNp.getPaddingTop() == i11 && this.njNibPNp.getPaddingBottom() == i12) {
            return z10;
        }
        zDWsfFRp(this.njNibPNp, i11, i12);
        return true;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.njNibPNp = (TextView) findViewById(W7Cnq5.snackbar_text);
        this.vo5p9AUA = (Button) findViewById(W7Cnq5.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(N1vNRFSd.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(N1vNRFSd.design_snackbar_padding_vertical);
        Layout layout = this.njNibPNp.getLayout();
        boolean z10 = layout != null && layout.getLineCount() > 1;
        if (!z10 || this.zYD7SXW6 <= 0 || this.vo5p9AUA.getMeasuredWidth() <= this.zYD7SXW6) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!ivfTYNl(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!ivfTYNl(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i10, i11);
    }

    public void setMaxInlineActionWidth(int i10) {
        this.zYD7SXW6 = i10;
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gmzPK = JQAVH.dUI84(context, RFQ3AA8.motionEasingEmphasizedInterpolator, dkax3h0.MY3jR.aXYSYCVY);
    }
}
