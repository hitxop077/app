package net.one97.paytm.scanner.fastscan.scannerx;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.animation.TranslateAnimation;
import androidx.appcompat.widget.AppCompatImageView;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class ScanAnimationView extends AppCompatImageView {
    public TranslateAnimation njNibPNp;

    public ScanAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(context, R.drawable.new_scanner_anim_gradient));
        setVisibility(4);
    }

    private void osx7Pl0E() {
        if (this.njNibPNp != null) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, ((zDWsfFRp(200) - zDWsfFRp(60)) - zDWsfFRp(2)) - zDWsfFRp(4));
        this.njNibPNp = translateAnimation;
        translateAnimation.setDuration(500L);
        this.njNibPNp.setRepeatMode(2);
        this.njNibPNp.setRepeatCount(-1);
    }

    public void dUI84() {
        if (this.njNibPNp != null) {
            setVisibility(0);
            startAnimation(this.njNibPNp);
        }
    }

    public void oZ7qYn() {
        clearAnimation();
        setVisibility(4);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        osx7Pl0E();
    }

    public void setAnimationColor(int i10) {
        getBackground().setTint(i10);
    }

    public float zDWsfFRp(int i10) {
        return TypedValue.applyDimension(1, i10, getContext().getResources().getDisplayMetrics());
    }
}
