package com.paytmbank.oauth.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.oauth.utils.OAuthUtils;
import p498q8.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class ProgressView extends LinearLayout {
    public LottieAnimationView njNibPNp;

    public ProgressView(Context context) {
        super(context);
        eszJ2B0a(context, null, 0, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        OAuthUtils.q1ORKN(this.njNibPNp);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        OAuthUtils.uTIfLNK0(this.njNibPNp);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(W7Cnq5.lottie_view_id);
        this.njNibPNp = lottieAnimationView;
        if (lottieAnimationView == null) {
            throw new IllegalArgumentException("Layout must have child with id lottie_view_id");
        }
    }

    public ProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        eszJ2B0a(context, attributeSet, 0, 0);
    }

    public ProgressView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        eszJ2B0a(context, attributeSet, 0, 0);
    }

    public final void eszJ2B0a(Context context, AttributeSet attributeSet, int i10, int i11) {
    }
}
