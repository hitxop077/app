package net.one97.paytm.scanner.fastscan.custom;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.fastscan.custom.UpDownAnimatingImageView;
import net.one97.paytm.scannpay.BR;
import net.one97.paytm.scannpay.R;
import p454op.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000eR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/scanner/fastscan/custom/UpDownAnimatingImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "", "defStyleAttrs", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "playAnimation", "()V", "clearAnimation", "rjljd6i", "qLLw0g", "Landroid/animation/ObjectAnimator;", "njNibPNp", "Landroid/animation/ObjectAnimator;", "animator", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpDownAnimatingImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ObjectAnimator animator;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements View.OnLayoutChangeListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            UpDownAnimatingImageView.this.rjljd6i();
            ObjectAnimator objectAnimator = UpDownAnimatingImageView.this.animator;
            if (objectAnimator != null) {
                objectAnimator.start();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpDownAnimatingImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setImageIfNotSet$lambda$3(UpDownAnimatingImageView upDownAnimatingImageView) {
        upDownAnimatingImageView.setImageResource(R.drawable.scan_animation_pattern);
    }

    public static final void zPJpxWz(UpDownAnimatingImageView upDownAnimatingImageView, ValueAnimator it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Object animatedValue = it2.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        upDownAnimatingImageView.setY(((Float) animatedValue).floatValue());
    }

    @Override // android.view.View
    public void clearAnimation() {
        setVisibility(8);
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public final void playAnimation() {
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            setVisibility(0);
            qLLw0g();
            if (!isLaidOut() || isLayoutRequested()) {
                addOnLayoutChangeListener(new MY3jR());
                return;
            }
            rjljd6i();
            ObjectAnimator objectAnimator2 = this.animator;
            if (objectAnimator2 != null) {
                objectAnimator2.start();
            }
        }
    }

    public final void qLLw0g() {
        if (getDrawable() == null) {
            post(new Runnable() { // from class: Hm.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    UpDownAnimatingImageView.setImageIfNotSet$lambda$3(this.njNibPNp);
                }
            });
        }
    }

    public final void rjljd6i() {
        ViewParent parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        float y10 = viewGroup.getY();
        Drawable drawable = getDrawable();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", y10 - (drawable != null ? drawable.getMinimumHeight() : AAnYcst.oyaOvpOs(BR.viewModel)), viewGroup.getBottom());
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setDuration(2000L);
        objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Hm.AAnYcst
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                UpDownAnimatingImageView.zPJpxWz(this.eszJ2B0a, valueAnimator);
            }
        });
        this.animator = objectAnimatorOfFloat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpDownAnimatingImageView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpDownAnimatingImageView(Context context, AttributeSet attrs, int i10) {
        super(context, attrs, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }
}
