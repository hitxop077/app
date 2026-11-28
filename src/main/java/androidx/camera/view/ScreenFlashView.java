package androidx.camera.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.util.Objects;
import nuw20tz.B7egvu;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ScreenFlashView extends View {
    public B7egvu.JQAVH gmzPK;
    public Lx1jI njNibPNp;
    public Window vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements B7egvu.JQAVH {
        public ValueAnimator aXYSYCVY;
        public float eszJ2B0a;

        public MY3jR() {
        }

        @Override // nuw20tz.B7egvu.JQAVH
        public void clear() {
            BcXKTU.eszJ2B0a("ScreenFlashView", "ScreenFlash#clear");
            ValueAnimator valueAnimator = this.aXYSYCVY;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.aXYSYCVY = null;
            }
            ScreenFlashView.this.setAlpha(0.0f);
            ScreenFlashView.this.setBrightness(this.eszJ2B0a);
        }

        @Override // nuw20tz.B7egvu.JQAVH
        public void eszJ2B0a(long j10, final B7egvu.Lx1jI lx1jI) {
            BcXKTU.eszJ2B0a("ScreenFlashView", "ScreenFlash#apply");
            this.eszJ2B0a = ScreenFlashView.this.getBrightness();
            ScreenFlashView.this.setBrightness(1.0f);
            ValueAnimator valueAnimator = this.aXYSYCVY;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ScreenFlashView screenFlashView = ScreenFlashView.this;
            Objects.requireNonNull(lx1jI);
            this.aXYSYCVY = screenFlashView.ivfTYNl(new Runnable() { // from class: androidx.camera.view.RNKsLmd
                @Override // java.lang.Runnable
                public final void run() {
                    lx1jI.onCompleted();
                }
            });
        }
    }

    public ScreenFlashView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void eszJ2B0a(ScreenFlashView screenFlashView, ValueAnimator valueAnimator) {
        screenFlashView.getClass();
        BcXKTU.eszJ2B0a("ScreenFlashView", "animateToFullOpacity: value = " + ((Float) valueAnimator.getAnimatedValue()).floatValue());
        screenFlashView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getBrightness() {
        Window window = this.vo5p9AUA;
        if (window != null) {
            return window.getAttributes().screenBrightness;
        }
        BcXKTU.eLbhX59K("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
        return Float.NaN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(float f10) {
        if (this.vo5p9AUA == null) {
            BcXKTU.eLbhX59K("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return;
        }
        if (Float.isNaN(f10)) {
            BcXKTU.eLbhX59K("ScreenFlashView", "setBrightness: value is NaN!");
            return;
        }
        WindowManager.LayoutParams attributes = this.vo5p9AUA.getAttributes();
        attributes.screenBrightness = f10;
        this.vo5p9AUA.setAttributes(attributes);
        BcXKTU.eszJ2B0a("ScreenFlashView", "Brightness set to " + attributes.screenBrightness);
    }

    private void setScreenFlashUiInfo(B7egvu.JQAVH jqavh) {
        Lx1jI lx1jI = this.njNibPNp;
        if (lx1jI == null) {
            BcXKTU.eszJ2B0a("ScreenFlashView", "setScreenFlashUiInfo: mCameraController is null!");
        } else {
            lx1jI.bzHsCEa(new ntxkiwl.MY3jR(ntxkiwl.MY3jR.EnumC2137MY3jR.SCREEN_FLASH_VIEW, jqavh));
        }
    }

    public B7egvu.JQAVH getScreenFlash() {
        return this.gmzPK;
    }

    public long getVisibilityRampUpAnimationDurationMillis() {
        return 1000L;
    }

    public final ValueAnimator ivfTYNl(Runnable runnable) {
        BcXKTU.eszJ2B0a("ScreenFlashView", "animateToFullOpacity");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(getVisibilityRampUpAnimationDurationMillis());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.camera.view.AfGFIA
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ScreenFlashView.eszJ2B0a(this.eszJ2B0a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new AAnYcst(runnable));
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }

    public final void osx7Pl0E(Window window) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("updateScreenFlash: is new window null = ");
        sb2.append(window == null);
        sb2.append(",  is new window same as previous = ");
        sb2.append(window == this.vo5p9AUA);
        BcXKTU.eszJ2B0a("ScreenFlashView", sb2.toString());
        if (this.vo5p9AUA != window) {
            this.gmzPK = window == null ? null : new MY3jR();
        }
    }

    public void setController(Lx1jI lx1jI) {
        irvr1b.LksRT6.aXYSYCVY();
        Lx1jI lx1jI2 = this.njNibPNp;
        if (lx1jI2 != null && lx1jI2 != lx1jI) {
            setScreenFlashUiInfo(null);
        }
        this.njNibPNp = lx1jI;
        if (lx1jI == null) {
            return;
        }
        if (lx1jI.jAM6dcNA() == 3 && this.vo5p9AUA == null) {
            throw new IllegalStateException("No window set despite setting FLASH_MODE_SCREEN in CameraController");
        }
        setScreenFlashUiInfo(getScreenFlash());
    }

    public void setScreenFlashWindow(Window window) {
        irvr1b.LksRT6.aXYSYCVY();
        osx7Pl0E(window);
        this.vo5p9AUA = window;
        setScreenFlashUiInfo(getScreenFlash());
    }

    public ScreenFlashView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScreenFlashView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public ScreenFlashView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        setBackgroundColor(-1);
        setAlpha(0.0f);
        setElevation(Float.MAX_VALUE);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Animator.AnimatorListener {
        public final /* synthetic */ Runnable eszJ2B0a;

        public AAnYcst(Runnable runnable) {
            this.eszJ2B0a = runnable;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BcXKTU.eszJ2B0a("ScreenFlashView", "ScreenFlash#apply: onAnimationEnd");
            Runnable runnable = this.eszJ2B0a;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
