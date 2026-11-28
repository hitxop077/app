package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.EY5bX;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.ZKBAd;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.List;
import n61oxo9k.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseTransientBottomBar {
    public final int aXYSYCVY;
    public List bsO5Vo;
    public final AccessibilityManager c1pvtY;
    public final ViewGroup dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final TimeInterpolator ivfTYNl;
    public int jAM6dcNA;
    public int mTWLV;
    public boolean n84TFkA9;
    public final Context oZ7qYn;
    public final TimeInterpolator osx7Pl0E;
    public int oyaOvpOs;
    public boolean q1ORKN;
    public int qLLw0g;
    public int rJCQt16;
    public final SnackbarBaseLayout rjljd6i;
    public int rtsRj;
    public Behavior sMxPLer;
    public int yxejkub;
    public final TimeInterpolator zDWsfFRp;
    public final k1aoke9.MY3jR zPJpxWz;
    public static final TimeInterpolator mK94T = dkax3h0.MY3jR.aXYSYCVY;
    public static final TimeInterpolator eTQUrp = dkax3h0.MY3jR.eszJ2B0a;
    public static final TimeInterpolator nyeBEo = dkax3h0.MY3jR.zDWsfFRp;
    public static final boolean jdF33N = false;
    public static final int[] gA0EO = {g13xi.RFQ3AA8.snackbarStyle};
    public static final String fk0tr = BaseTransientBottomBar.class.getSimpleName();
    public static final Handler wtGiK9b = new Handler(Looper.getMainLooper(), new GU39Hcg());
    public boolean uTIfLNK0 = false;
    public final Runnable uYRSwDm = new HicDZW();
    public com.google.android.material.snackbar.MY3jR.AAnYcst eImdmIyv = new Bv3FS();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements ValueAnimator.AnimatorUpdateListener {
        public AAnYcst() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.rjljd6i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Behavior extends SwipeDismissBehavior<View> {
        public final NUIvmoc ca3iT = new NUIvmoc(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean aXYSYCVY(View view) {
            return this.ca3iT.eszJ2B0a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.ca3iT.aXYSYCVY(coordinatorLayout, view, motionEvent);
            return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        }

        public final void uTIfLNK0(BaseTransientBottomBar baseTransientBottomBar) {
            this.ca3iT.eLbhX59K(baseTransientBottomBar);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS implements com.google.android.material.snackbar.MY3jR.AAnYcst {
        public Bv3FS() {
        }

        @Override // com.google.android.material.snackbar.MY3jR.AAnYcst
        public void eszJ2B0a(int i10) {
            Handler handler = BaseTransientBottomBar.wtGiK9b;
            handler.sendMessage(handler.obtainMessage(1, i10, 0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.MY3jR.AAnYcst
        public void show() {
            Handler handler = BaseTransientBottomBar.wtGiK9b;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                ((BaseTransientBottomBar) message.obj).wZvYQ();
                return true;
            }
            if (i10 != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).f4bPf(message.arg1);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements Runnable {
        public HicDZW() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.rjljd6i == null || baseTransientBottomBar.oZ7qYn == null) {
                return;
            }
            int iHeight = (EY5bX.eszJ2B0a(BaseTransientBottomBar.this.oZ7qYn).height() - BaseTransientBottomBar.this.ceTXybVl()) + ((int) BaseTransientBottomBar.this.rjljd6i.getTranslationY());
            if (iHeight >= BaseTransientBottomBar.this.rtsRj) {
                BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
                baseTransientBottomBar2.oyaOvpOs = baseTransientBottomBar2.rtsRj;
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.rjljd6i.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                String unused = BaseTransientBottomBar.fk0tr;
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
            baseTransientBottomBar3.oyaOvpOs = baseTransientBottomBar3.rtsRj;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.rtsRj - iHeight;
            BaseTransientBottomBar.this.rjljd6i.requestLayout();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements RNKsLmd {
        public JQAVH() {
        }

        @Override // androidx.core.view.RNKsLmd
        public HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
            BaseTransientBottomBar.this.yxejkub = hTDmd.zPJpxWz();
            BaseTransientBottomBar.this.mTWLV = hTDmd.qLLw0g();
            BaseTransientBottomBar.this.rJCQt16 = hTDmd.q1ORKN();
            BaseTransientBottomBar.this.baBvqf();
            return hTDmd;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends AnimatorListenerAdapter {
        public LNd998w() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m7KrVcu();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.zPJpxWz.eszJ2B0a(BaseTransientBottomBar.this.eLbhX59K - BaseTransientBottomBar.this.eszJ2B0a, BaseTransientBottomBar.this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI extends androidx.core.view.MY3jR {
        public Lx1jI() {
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            lksRT6.eszJ2B0a(1048576);
            lksRT6.rE2D9ww(true);
        }

        @Override // androidx.core.view.MY3jR
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (i10 != 1048576) {
                return super.performAccessibilityAction(view, i10, bundle);
            }
            BaseTransientBottomBar.this.eImdmIyv();
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.sVizei(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int aXYSYCVY;
        public int eszJ2B0a;

        public N1vNRFSd(int i10) {
            this.aXYSYCVY = i10;
            this.eszJ2B0a = i10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.jdF33N) {
                B7egvu.akPTh9t(BaseTransientBottomBar.this.rjljd6i, iIntValue - this.eszJ2B0a);
            } else {
                BaseTransientBottomBar.this.rjljd6i.setTranslationY(iIntValue);
            }
            this.eszJ2B0a = iIntValue;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class NUIvmoc {
        public com.google.android.material.snackbar.MY3jR.AAnYcst eszJ2B0a;

        public NUIvmoc(SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.rjljd6i(0.1f);
            swipeDismissBehavior.dUI84(0.6f);
            swipeDismissBehavior.zPJpxWz(0);
        }

        public void aXYSYCVY(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.isPointInChildBounds(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.MY3jR.eLbhX59K().zPJpxWz(this.eszJ2B0a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.MY3jR.eLbhX59K().qLLw0g(this.eszJ2B0a);
            }
        }

        public void eLbhX59K(BaseTransientBottomBar baseTransientBottomBar) {
            this.eszJ2B0a = baseTransientBottomBar.eImdmIyv;
        }

        public boolean eszJ2B0a(View view) {
            return view instanceof SnackbarBaseLayout;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements ValueAnimator.AnimatorUpdateListener {
        public RFQ3AA8() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.rjljd6i.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.rjljd6i.setScaleY(fFloatValue);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class SFMiYa implements SwipeDismissBehavior.RFQ3AA8 {
        public SFMiYa() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.RFQ3AA8
        public void aXYSYCVY(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.mK94T(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.RFQ3AA8
        public void eszJ2B0a(int i10) {
            if (i10 == 0) {
                com.google.android.material.snackbar.MY3jR.eLbhX59K().qLLw0g(BaseTransientBottomBar.this.eImdmIyv);
            } else if (i10 == 1 || i10 == 2) {
                com.google.android.material.snackbar.MY3jR.eLbhX59K().zPJpxWz(BaseTransientBottomBar.this.eImdmIyv);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SnackbarBaseLayout extends FrameLayout {
        public static final View.OnTouchListener ca3iT = new MY3jR();
        public PorterDuff.Mode dNE3s;
        public final int fdmP9GD;
        public int gmzPK;
        public Rect i2VlO;
        public BaseTransientBottomBar njNibPNp;
        public ColorStateList pz7TsV;
        public q2br1ibc.SFMiYa vo5p9AUA;
        public final int vskcqLTQ;
        public final float xINpNt2d;
        public final float zYD7SXW6;
        public boolean zigsCJW;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public SnackbarBaseLayout(Context context) {
            this(context, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar baseTransientBottomBar) {
            this.njNibPNp = baseTransientBottomBar;
        }

        public void eLbhX59K(ViewGroup viewGroup) {
            this.zigsCJW = true;
            viewGroup.addView(this);
            this.zigsCJW = false;
        }

        public float getActionTextColorAlpha() {
            return this.xINpNt2d;
        }

        public int getAnimationMode() {
            return this.gmzPK;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.zYD7SXW6;
        }

        public int getMaxInlineActionWidth() {
            return this.vskcqLTQ;
        }

        public int getMaxWidth() {
            return this.fdmP9GD;
        }

        public final void ivfTYNl(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.i2VlO = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar baseTransientBottomBar = this.njNibPNp;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.ydGaB1bU();
            }
            B7egvu.e13FQ6(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar baseTransientBottomBar = this.njNibPNp;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.aNB31q();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            BaseTransientBottomBar baseTransientBottomBar = this.njNibPNp;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.fIz14cTt();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (this.fdmP9GD > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.fdmP9GD;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        public void setAnimationMode(int i10) {
            this.gmzPK = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.pz7TsV != null) {
                drawable = kvnq9ju.MY3jR.jAM6dcNA(drawable.mutate());
                kvnq9ju.MY3jR.yxejkub(drawable, this.pz7TsV);
                kvnq9ju.MY3jR.mTWLV(drawable, this.dNE3s);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.pz7TsV = colorStateList;
            if (getBackground() != null) {
                Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(getBackground().mutate());
                kvnq9ju.MY3jR.yxejkub(drawableJAM6dcNA, colorStateList);
                kvnq9ju.MY3jR.mTWLV(drawableJAM6dcNA, this.dNE3s);
                if (drawableJAM6dcNA != getBackground()) {
                    super.setBackgroundDrawable(drawableJAM6dcNA);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.dNE3s = mode;
            if (getBackground() != null) {
                Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(getBackground().mutate());
                kvnq9ju.MY3jR.mTWLV(drawableJAM6dcNA, mode);
                if (drawableJAM6dcNA != getBackground()) {
                    super.setBackgroundDrawable(drawableJAM6dcNA);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.zigsCJW || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            ivfTYNl((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar baseTransientBottomBar = this.njNibPNp;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.baBvqf();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : ca3iT);
            super.setOnClickListener(onClickListener);
        }

        public final Drawable zDWsfFRp() {
            int iQLLw0g = rhrh7l5.MY3jR.qLLw0g(this, g13xi.RFQ3AA8.colorSurface, g13xi.RFQ3AA8.colorOnSurface, getBackgroundOverlayColorAlpha());
            q2br1ibc.SFMiYa sFMiYa = this.vo5p9AUA;
            Drawable drawableC1pvtY = sFMiYa != null ? BaseTransientBottomBar.c1pvtY(iQLLw0g, sFMiYa) : BaseTransientBottomBar.sMxPLer(iQLLw0g, getResources());
            if (this.pz7TsV == null) {
                return kvnq9ju.MY3jR.jAM6dcNA(drawableC1pvtY);
            }
            Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(drawableC1pvtY);
            kvnq9ju.MY3jR.yxejkub(drawableJAM6dcNA, this.pz7TsV);
            return drawableJAM6dcNA;
        }

        public SnackbarBaseLayout(Context context, AttributeSet attributeSet) {
            super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, g13xi.VVpVRy.SnackbarLayout);
            int i10 = g13xi.VVpVRy.SnackbarLayout_elevation;
            if (typedArrayObtainStyledAttributes.hasValue(i10)) {
                B7egvu.cNOKsX(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(i10, 0));
            }
            this.gmzPK = typedArrayObtainStyledAttributes.getInt(g13xi.VVpVRy.SnackbarLayout_animationMode, 0);
            if (typedArrayObtainStyledAttributes.hasValue(g13xi.VVpVRy.SnackbarLayout_shapeAppearance) || typedArrayObtainStyledAttributes.hasValue(g13xi.VVpVRy.SnackbarLayout_shapeAppearanceOverlay)) {
                this.vo5p9AUA = q2br1ibc.SFMiYa.ivfTYNl(context2, attributeSet, 0, 0).uTIfLNK0();
            }
            this.zYD7SXW6 = typedArrayObtainStyledAttributes.getFloat(g13xi.VVpVRy.SnackbarLayout_backgroundOverlayColorAlpha, 1.0f);
            setBackgroundTintList(qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayObtainStyledAttributes, g13xi.VVpVRy.SnackbarLayout_backgroundTint));
            setBackgroundTintMode(ZKBAd.mTWLV(typedArrayObtainStyledAttributes.getInt(g13xi.VVpVRy.SnackbarLayout_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN));
            this.xINpNt2d = typedArrayObtainStyledAttributes.getFloat(g13xi.VVpVRy.SnackbarLayout_actionTextColorAlpha, 1.0f);
            this.fdmP9GD = typedArrayObtainStyledAttributes.getDimensionPixelSize(g13xi.VVpVRy.SnackbarLayout_android_maxWidth, -1);
            this.vskcqLTQ = typedArrayObtainStyledAttributes.getDimensionPixelSize(g13xi.VVpVRy.SnackbarLayout_maxActionInlineWidth, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(ca3iT);
            setFocusable(true);
            if (getBackground() == null) {
                B7egvu.ax4dV(this, zDWsfFRp());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class U080F implements Runnable {
        public U080F() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnackbarBaseLayout snackbarBaseLayout = BaseTransientBottomBar.this.rjljd6i;
            if (snackbarBaseLayout == null) {
                return;
            }
            if (snackbarBaseLayout.getParent() != null) {
                BaseTransientBottomBar.this.rjljd6i.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.rjljd6i.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.oqgjooY();
            } else {
                BaseTransientBottomBar.this.dhljW();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VI3TfJlk extends AnimatorListenerAdapter {
        public VI3TfJlk() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m7KrVcu();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VVpVRy implements Runnable {
        public VVpVRy() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.sVizei(3);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements ValueAnimator.AnimatorUpdateListener {
        public int eszJ2B0a = 0;

        public W7Cnq5() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.jdF33N) {
                B7egvu.akPTh9t(BaseTransientBottomBar.this.rjljd6i, iIntValue - this.eszJ2B0a);
            } else {
                BaseTransientBottomBar.this.rjljd6i.setTranslationY(iIntValue);
            }
            this.eszJ2B0a = iIntValue;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends AnimatorListenerAdapter {
        public final /* synthetic */ int eszJ2B0a;

        public XbU7b(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.sVizei(this.eszJ2B0a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.zPJpxWz.aXYSYCVY(0, BaseTransientBottomBar.this.aXYSYCVY);
        }
    }

    public BaseTransientBottomBar(Context context, ViewGroup viewGroup, View view, k1aoke9.MY3jR mY3jR) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (mY3jR == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.dUI84 = viewGroup;
        this.zPJpxWz = mY3jR;
        this.oZ7qYn = context;
        IMpOqqn.eszJ2B0a(context);
        SnackbarBaseLayout snackbarBaseLayout = (SnackbarBaseLayout) LayoutInflater.from(context).inflate(fk0tr(), viewGroup, false);
        this.rjljd6i = snackbarBaseLayout;
        snackbarBaseLayout.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            snackbarContentLayout.eLbhX59K(snackbarBaseLayout.getActionTextColorAlpha());
            snackbarContentLayout.setMaxInlineActionWidth(snackbarBaseLayout.getMaxInlineActionWidth());
        }
        snackbarBaseLayout.addView(view);
        B7egvu.pGHyP(snackbarBaseLayout, 1);
        B7egvu.aB0u11(snackbarBaseLayout, 1);
        B7egvu.u4hrVG5i(snackbarBaseLayout, true);
        B7egvu.oG3PNj(snackbarBaseLayout, new JQAVH());
        B7egvu.iQPti(snackbarBaseLayout, new Lx1jI());
        this.c1pvtY = (AccessibilityManager) context.getSystemService("accessibility");
        int i10 = g13xi.RFQ3AA8.motionDurationLong2;
        this.eLbhX59K = rsd3jae.JQAVH.osx7Pl0E(context, i10, 250);
        this.eszJ2B0a = rsd3jae.JQAVH.osx7Pl0E(context, i10, Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN);
        this.aXYSYCVY = rsd3jae.JQAVH.osx7Pl0E(context, g13xi.RFQ3AA8.motionDurationMedium1, 75);
        int i11 = g13xi.RFQ3AA8.motionEasingEmphasizedInterpolator;
        this.zDWsfFRp = rsd3jae.JQAVH.dUI84(context, i11, eTQUrp);
        this.osx7Pl0E = rsd3jae.JQAVH.dUI84(context, i11, nyeBEo);
        this.ivfTYNl = rsd3jae.JQAVH.dUI84(context, i11, mK94T);
    }

    public static q2br1ibc.HicDZW c1pvtY(int i10, q2br1ibc.SFMiYa sFMiYa) {
        q2br1ibc.HicDZW hicDZW = new q2br1ibc.HicDZW(sFMiYa);
        hicDZW.oqgjooY(ColorStateList.valueOf(i10));
        return hicDZW;
    }

    public static GradientDrawable sMxPLer(int i10, Resources resources) {
        float dimension = resources.getDimension(g13xi.N1vNRFSd.mtrl_snackbar_background_corner_radius);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    public void aNB31q() {
        if (myMyVU()) {
            wtGiK9b.post(new VVpVRy());
        }
    }

    public final void akPTh9t() {
        if (bzHsCEa()) {
            oyaOvpOs();
            return;
        }
        if (this.rjljd6i.getParent() != null) {
            this.rjljd6i.setVisibility(0);
        }
        m7KrVcu();
    }

    public final void baBvqf() {
        ViewGroup.LayoutParams layoutParams = this.rjljd6i.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || this.rjljd6i.i2VlO == null || this.rjljd6i.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i10 = this.rjljd6i.i2VlO.bottom + (nyeBEo() != null ? this.jAM6dcNA : this.yxejkub);
        int i11 = this.rjljd6i.i2VlO.left + this.mTWLV;
        int i12 = this.rjljd6i.i2VlO.right + this.rJCQt16;
        int i13 = this.rjljd6i.i2VlO.top;
        boolean z10 = (marginLayoutParams.bottomMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12 && marginLayoutParams.topMargin == i13) ? false : true;
        if (z10) {
            marginLayoutParams.bottomMargin = i10;
            marginLayoutParams.leftMargin = i11;
            marginLayoutParams.rightMargin = i12;
            marginLayoutParams.topMargin = i13;
            this.rjljd6i.requestLayout();
        }
        if ((z10 || this.oyaOvpOs != this.rtsRj) && Build.VERSION.SDK_INT >= 29 && jNLC3lHE()) {
            this.rjljd6i.removeCallbacks(this.uYRSwDm);
            this.rjljd6i.post(this.uYRSwDm);
        }
    }

    public final int bsO5Vo() {
        if (nyeBEo() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        nyeBEo().getLocationOnScreen(iArr);
        int i10 = iArr[1];
        int[] iArr2 = new int[2];
        this.dUI84.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.dUI84.getHeight()) - i10;
    }

    public boolean bzHsCEa() {
        AccessibilityManager accessibilityManager = this.c1pvtY;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    public final int ceTXybVl() {
        int[] iArr = new int[2];
        this.rjljd6i.getLocationInWindow(iArr);
        return iArr[1] + this.rjljd6i.getHeight();
    }

    public boolean d3penA() {
        TypedArray typedArrayObtainStyledAttributes = this.oZ7qYn.obtainStyledAttributes(gA0EO);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    public final void dhljW() {
        int iZ3luKc = z3luKc();
        if (jdF33N) {
            B7egvu.akPTh9t(this.rjljd6i, iZ3luKc);
        } else {
            this.rjljd6i.setTranslationY(iZ3luKc);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iZ3luKc, 0);
        valueAnimator.setInterpolator(this.ivfTYNl);
        valueAnimator.setDuration(this.eLbhX59K);
        valueAnimator.addListener(new LNd998w());
        valueAnimator.addUpdateListener(new N1vNRFSd(iZ3luKc));
        valueAnimator.start();
    }

    public void eImdmIyv() {
        mK94T(3);
    }

    public final ValueAnimator eTQUrp(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.zDWsfFRp);
        valueAnimatorOfFloat.addUpdateListener(new AAnYcst());
        return valueAnimatorOfFloat;
    }

    public View egsKh() {
        return this.rjljd6i;
    }

    public final void f4bPf(int i10) {
        if (bzHsCEa() && this.rjljd6i.getVisibility() == 0) {
            n84TFkA9(i10);
        } else {
            sVizei(i10);
        }
    }

    public void fIz14cTt() {
        if (this.n84TFkA9) {
            akPTh9t();
            this.n84TFkA9 = false;
        }
    }

    public int fk0tr() {
        return d3penA() ? g13xi.HicDZW.mtrl_layout_snackbar : g13xi.HicDZW.design_layout_snackbar;
    }

    public final ValueAnimator gA0EO(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.osx7Pl0E);
        valueAnimatorOfFloat.addUpdateListener(new RFQ3AA8());
        return valueAnimatorOfFloat;
    }

    public final void gOqrBax(CoordinatorLayout.LayoutParams layoutParams) {
        SwipeDismissBehavior swipeDismissBehaviorJdF33N = this.sMxPLer;
        if (swipeDismissBehaviorJdF33N == null) {
            swipeDismissBehaviorJdF33N = jdF33N();
        }
        if (swipeDismissBehaviorJdF33N instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorJdF33N).uTIfLNK0(this);
        }
        swipeDismissBehaviorJdF33N.oZ7qYn(new SFMiYa());
        layoutParams.setBehavior(swipeDismissBehaviorJdF33N);
        if (nyeBEo() == null) {
            layoutParams.insetEdge = 80;
        }
    }

    public BaseTransientBottomBar hOK23P5(int i10) {
        this.rjljd6i.setAnimationMode(i10);
        return this;
    }

    public final void htsFy(int i10) {
        ValueAnimator valueAnimatorETQUrp = eTQUrp(1.0f, 0.0f);
        valueAnimatorETQUrp.setDuration(this.aXYSYCVY);
        valueAnimatorETQUrp.addListener(new MY3jR(i10));
        valueAnimatorETQUrp.start();
    }

    public final boolean jNLC3lHE() {
        return this.rtsRj > 0 && !this.q1ORKN && sgXstV();
    }

    public SwipeDismissBehavior jdF33N() {
        return new Behavior();
    }

    public void kOOHmYh() {
        com.google.android.material.snackbar.MY3jR.eLbhX59K().uTIfLNK0(wtGiK9b(), this.eImdmIyv);
    }

    public void m7KrVcu() {
        com.google.android.material.snackbar.MY3jR.eLbhX59K().rjljd6i(this.eImdmIyv);
        List list = this.bsO5Vo;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((Gyx10a) this.bsO5Vo.get(size)).aXYSYCVY(this);
            }
        }
    }

    public void mK94T(int i10) {
        com.google.android.material.snackbar.MY3jR.eLbhX59K().aXYSYCVY(this.eImdmIyv, i10);
    }

    public boolean myMyVU() {
        return com.google.android.material.snackbar.MY3jR.eLbhX59K().ivfTYNl(this.eImdmIyv);
    }

    public final void n84TFkA9(int i10) {
        if (this.rjljd6i.getAnimationMode() == 1) {
            htsFy(i10);
        } else {
            pXVfQS(i10);
        }
    }

    public View nyeBEo() {
        return null;
    }

    public final void oqgjooY() {
        ValueAnimator valueAnimatorETQUrp = eTQUrp(0.0f, 1.0f);
        ValueAnimator valueAnimatorGA0EO = gA0EO(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorETQUrp, valueAnimatorGA0EO);
        animatorSet.setDuration(this.eszJ2B0a);
        animatorSet.addListener(new VI3TfJlk());
        animatorSet.start();
    }

    public void oyaOvpOs() {
        this.rjljd6i.post(new U080F());
    }

    public final void pXVfQS(int i10) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, z3luKc());
        valueAnimator.setInterpolator(this.ivfTYNl);
        valueAnimator.setDuration(this.eLbhX59K);
        valueAnimator.addListener(new XbU7b(i10));
        valueAnimator.addUpdateListener(new W7Cnq5());
        valueAnimator.start();
    }

    public final void rrOpSI() {
        this.jAM6dcNA = bsO5Vo();
        baBvqf();
    }

    public BaseTransientBottomBar rtsRj(Gyx10a gyx10a) {
        if (gyx10a == null) {
            return this;
        }
        if (this.bsO5Vo == null) {
            this.bsO5Vo = new ArrayList();
        }
        this.bsO5Vo.add(gyx10a);
        return this;
    }

    public void sVizei(int i10) {
        com.google.android.material.snackbar.MY3jR.eLbhX59K().oZ7qYn(this.eImdmIyv);
        List list = this.bsO5Vo;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((Gyx10a) this.bsO5Vo.get(size)).eszJ2B0a(this, i10);
            }
        }
        ViewParent parent = this.rjljd6i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.rjljd6i);
        }
    }

    public final boolean sgXstV() {
        ViewGroup.LayoutParams layoutParams = this.rjljd6i.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.LayoutParams) && (((CoordinatorLayout.LayoutParams) layoutParams).getBehavior() instanceof SwipeDismissBehavior);
    }

    public final void wZvYQ() {
        if (this.rjljd6i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.rjljd6i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                gOqrBax((CoordinatorLayout.LayoutParams) layoutParams);
            }
            this.rjljd6i.eLbhX59K(this.dUI84);
            rrOpSI();
            this.rjljd6i.setVisibility(4);
        }
        if (B7egvu.yiLiUsMh(this.rjljd6i)) {
            akPTh9t();
        } else {
            this.n84TFkA9 = true;
        }
    }

    public int wtGiK9b() {
        return this.qLLw0g;
    }

    public void ydGaB1bU() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.rjljd6i.getRootWindowInsets()) == null) {
            return;
        }
        this.rtsRj = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
        baBvqf();
    }

    public BaseTransientBottomBar yiLiUsMh(int i10) {
        this.qLLw0g = i10;
        return this;
    }

    public final int z3luKc() {
        int height = this.rjljd6i.getHeight();
        ViewGroup.LayoutParams layoutParams = this.rjljd6i.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class Gyx10a {
        public void aXYSYCVY(Object obj) {
        }

        public void eszJ2B0a(Object obj, int i10) {
        }
    }
}
