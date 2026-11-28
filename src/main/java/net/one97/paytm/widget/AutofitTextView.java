package net.one97.paytm.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class AutofitTextView extends AppCompatTextView implements SFMiYa.RFQ3AA8 {
    public SFMiYa njNibPNp;

    public AutofitTextView(Context context) {
        super(context);
        dUI84(context, null, 0);
    }

    public final void dUI84(Context context, AttributeSet attributeSet, int i10) {
        this.njNibPNp = SFMiYa.ivfTYNl(this, attributeSet, i10).aXYSYCVY(this);
    }

    public SFMiYa getAutofitHelper() {
        return this.njNibPNp;
    }

    public float getMaxTextSize() {
        return this.njNibPNp.rjljd6i();
    }

    public float getMinTextSize() {
        return this.njNibPNp.zPJpxWz();
    }

    public float getPrecision() {
        return this.njNibPNp.qLLw0g();
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        super.setLines(i10);
        SFMiYa sFMiYa = this.njNibPNp;
        if (sFMiYa != null) {
            sFMiYa.uYRSwDm(i10);
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        super.setMaxLines(i10);
        SFMiYa sFMiYa = this.njNibPNp;
        if (sFMiYa != null) {
            sFMiYa.uYRSwDm(i10);
        }
    }

    public void setMaxTextSize(float f10) {
        this.njNibPNp.yxejkub(f10);
    }

    public void setMinTextSize(int i10) {
        this.njNibPNp.rJCQt16(2, i10);
    }

    public void setPrecision(float f10) {
        this.njNibPNp.jAM6dcNA(f10);
    }

    public void setSizeToFit() {
        setSizeToFit(true);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        SFMiYa sFMiYa = this.njNibPNp;
        if (sFMiYa != null) {
            sFMiYa.bsO5Vo(i10, f10);
        }
    }

    public void setMaxTextSize(int i10, float f10) {
        this.njNibPNp.mTWLV(i10, f10);
    }

    public void setMinTextSize(int i10, float f10) {
        this.njNibPNp.rJCQt16(i10, f10);
    }

    public void setSizeToFit(boolean z10) {
        this.njNibPNp.uTIfLNK0(z10);
    }

    public AutofitTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        dUI84(context, attributeSet, 0);
    }

    public AutofitTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        dUI84(context, attributeSet, i10);
    }

    @Override // net.one97.paytm.widget.SFMiYa.RFQ3AA8
    public void zDWsfFRp(float f10, float f11) {
    }
}
