package net.one97.paytm.oauth.fragment;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.ContextThemeWrapper;
import android.widget.LinearLayout;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.VaiTyLF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ProgressView extends LinearLayout {
    public LottieAnimationView njNibPNp;
    public final Choreographer.FrameCallback vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Choreographer.FrameCallback {
        public MY3jR() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            if (ProgressView.this.getVisibility() == 0 && ProgressView.this.isAttachedToWindow()) {
                if (ProgressView.this.njNibPNp != null && ProgressView.this.njNibPNp.getVisibility() == 0 && !ProgressView.this.njNibPNp.isAnimating()) {
                    ProgressView.this.njNibPNp.resumeAnimation();
                }
                Choreographer.getInstance().postFrameCallback(this);
            }
        }
    }

    public ProgressView(Context context) {
        super(context);
        this.vo5p9AUA = new MY3jR();
        ivfTYNl(context, null, 0, 0);
    }

    public final void aXYSYCVY() {
        if (eLbhX59K(getContext())) {
            return;
        }
        try {
            eLbhX59K(new ContextThemeWrapper(getContext(), VaiTyLF.eszJ2B0a.eszJ2B0a() ? p261ig.O5Z56VT6.Theme_Paytm_Dark_NoActionBar_v3 : p261ig.O5Z56VT6.Theme_Paytm_Light_NoActionBar_v3));
        } catch (Throwable unused) {
        }
    }

    public final boolean eLbhX59K(Context context) {
        TypedValue typedValueAXYSYCVY;
        if (context == null) {
            return false;
        }
        try {
            int identifier = context.getResources().getIdentifier("surface1", "attr", context.getPackageName());
            if (identifier == 0 || (typedValueAXYSYCVY = Yc.N1vNRFSd.eszJ2B0a.aXYSYCVY(context, identifier)) == null) {
                return false;
            }
            int i10 = typedValueAXYSYCVY.resourceId;
            if (i10 != 0) {
                setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
                return true;
            }
            int i11 = typedValueAXYSYCVY.type;
            if (i11 >= 28 && i11 <= 31) {
                setBackgroundColor(typedValueAXYSYCVY.data);
                return true;
            }
            return false;
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        zDWsfFRp();
        Choreographer.getInstance().postFrameCallback(this.vo5p9AUA);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Choreographer.getInstance().removeFrameCallback(this.vo5p9AUA);
        OAuthUtils.akPTh9t(this.njNibPNp);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        aXYSYCVY();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(p261ig.VI3TfJlk.lottie_view_id);
        this.njNibPNp = lottieAnimationView;
        if (lottieAnimationView == null) {
            throw new IllegalArgumentException("Layout must have child with id lottie_view_id");
        }
    }

    public void zDWsfFRp() {
        if (this.njNibPNp == null) {
            this.njNibPNp = (LottieAnimationView) findViewById(p261ig.VI3TfJlk.lottie_view_id);
        }
        OAuthUtils.wZvYQ(this.njNibPNp);
    }

    public ProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vo5p9AUA = new MY3jR();
        ivfTYNl(context, attributeSet, 0, 0);
    }

    public ProgressView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.vo5p9AUA = new MY3jR();
        ivfTYNl(context, attributeSet, 0, 0);
    }

    public final void ivfTYNl(Context context, AttributeSet attributeSet, int i10, int i11) {
    }
}
