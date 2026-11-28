package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class O5Z56VT6 {
    /* JADX WARN: Code duplicated, block: B:34:0x006f A[Catch: RuntimeException -> 0x0075, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0075, blocks: (B:32:0x0069, B:34:0x006f), top: B:45:0x0069 }] */
    public static MY3jR aXYSYCVY(Context context, Fragment fragment, boolean z10, boolean z11) {
        Animator animatorLoadAnimator;
        int nextTransition = fragment.getNextTransition();
        int iEszJ2B0a = eszJ2B0a(fragment, z10, z11);
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            int i10 = nzq191.AAnYcst.visible_removing_fragment_view_tag;
            if (viewGroup.getTag(i10) != null) {
                fragment.mContainer.setTag(i10, null);
            }
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z10, iEszJ2B0a);
        if (animationOnCreateAnimation != null) {
            return new MY3jR(animationOnCreateAnimation);
        }
        Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z10, iEszJ2B0a);
        if (animatorOnCreateAnimator != null) {
            return new MY3jR(animatorOnCreateAnimator);
        }
        if (iEszJ2B0a == 0 && nextTransition != 0) {
            iEszJ2B0a = zDWsfFRp(context, nextTransition, z10);
        }
        if (iEszJ2B0a != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iEszJ2B0a));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iEszJ2B0a);
                    if (animationLoadAnimation != null) {
                        return new MY3jR(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e10) {
                    throw e10;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iEszJ2B0a);
                        if (animatorLoadAnimator != null) {
                            return new MY3jR(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e11) {
                        if (zEquals) {
                            throw e11;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iEszJ2B0a);
                        if (animationLoadAnimation2 != null) {
                            return new MY3jR(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iEszJ2B0a);
                if (animatorLoadAnimator != null) {
                    return new MY3jR(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    public static int eLbhX59K(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i10});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static int eszJ2B0a(Fragment fragment, boolean z10, boolean z11) {
        if (z11) {
            return z10 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim();
        }
        return z10 ? fragment.getEnterAnim() : fragment.getExitAnim();
    }

    public static int zDWsfFRp(Context context, int i10, boolean z10) {
        if (i10 == 4097) {
            return z10 ? nzq191.MY3jR.fragment_open_enter : nzq191.MY3jR.fragment_open_exit;
        }
        if (i10 == 8194) {
            return z10 ? nzq191.MY3jR.fragment_close_enter : nzq191.MY3jR.fragment_close_exit;
        }
        if (i10 == 8197) {
            return z10 ? eLbhX59K(context, R.attr.activityCloseEnterAnimation) : eLbhX59K(context, R.attr.activityCloseExitAnimation);
        }
        if (i10 == 4099) {
            return z10 ? nzq191.MY3jR.fragment_fade_enter : nzq191.MY3jR.fragment_fade_exit;
        }
        if (i10 != 4100) {
            return -1;
        }
        return z10 ? eLbhX59K(context, R.attr.activityOpenEnterAnimation) : eLbhX59K(context, R.attr.activityOpenExitAnimation);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public final AnimatorSet aXYSYCVY;
        public final Animation eszJ2B0a;

        public MY3jR(Animation animation) {
            this.eszJ2B0a = animation;
            this.aXYSYCVY = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        public MY3jR(Animator animator) {
            this.eszJ2B0a = null;
            AnimatorSet animatorSet = new AnimatorSet();
            this.aXYSYCVY = animatorSet;
            animatorSet.play(animator);
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst extends AnimationSet implements Runnable {
        public boolean gmzPK;
        public final ViewGroup njNibPNp;
        public final View vo5p9AUA;
        public boolean xINpNt2d;
        public boolean zYD7SXW6;

        public AAnYcst(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.xINpNt2d = true;
            this.njNibPNp = viewGroup;
            this.vo5p9AUA = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation) {
            this.xINpNt2d = true;
            if (this.gmzPK) {
                return !this.zYD7SXW6;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.gmzPK = true;
                androidx.core.view.QChIE25g.eszJ2B0a(this.njNibPNp, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.gmzPK || !this.xINpNt2d) {
                this.njNibPNp.endViewTransition(this.vo5p9AUA);
                this.zYD7SXW6 = true;
            } else {
                this.xINpNt2d = false;
                this.njNibPNp.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j10, Transformation transformation, float f10) {
            this.xINpNt2d = true;
            if (this.gmzPK) {
                return !this.zYD7SXW6;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.gmzPK = true;
                androidx.core.view.QChIE25g.eszJ2B0a(this.njNibPNp, this);
            }
            return true;
        }
    }
}
