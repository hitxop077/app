package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class StepIndicatorView extends LinearLayoutCompat {
    public AppCompatTextView OooO00o;
    public ProgressBar OooO0O0;
    public int OooO0OO;

    public StepIndicatorView(Context context) {
        super(context);
        OooO00o(context);
    }

    public final void OooO00o(Context context) {
        LayoutInflater.from(context).inflate(R.layout.linear_progressbar, (ViewGroup) this, true);
        this.OooO00o = (AppCompatTextView) findViewById(R.id.tv_step);
        this.OooO0O0 = (ProgressBar) findViewById(R.id.progressBar);
        setStep(1);
    }

    public int getTotalSteps() {
        return this.OooO0OO;
    }

    public void setStep(int i10) {
        this.OooO00o.setText(i10 + "/" + this.OooO0OO);
        this.OooO0O0.setProgress(i10);
    }

    public void setTotalSteps(int i10) {
        this.OooO0OO = i10;
        this.OooO0O0.setMax(i10);
    }

    public StepIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        OooO00o(context);
    }
}
