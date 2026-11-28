package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import dkax3h0.GU39Hcg;
import dkax3h0.HicDZW;
import dkax3h0.JQAVH;
import g13xi.W7Cnq5;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public final int[] fdmP9GD;
    public final Rect gmzPK;
    public float pz7TsV;
    public float vskcqLTQ;
    public final RectF xINpNt2d;
    public final RectF zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ View eszJ2B0a;

        public AAnYcst(View view) {
            this.eszJ2B0a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.eszJ2B0a.invalidate();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends AnimatorListenerAdapter {
        public final /* synthetic */ com.google.android.material.circularreveal.RFQ3AA8 eszJ2B0a;

        public LNd998w(com.google.android.material.circularreveal.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            com.google.android.material.circularreveal.RFQ3AA8.N1vNRFSd revealInfo = this.eszJ2B0a.getRevealInfo();
            revealInfo.eLbhX59K = Float.MAX_VALUE;
            this.eszJ2B0a.setRevealInfo(revealInfo);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public final /* synthetic */ View aXYSYCVY;
        public final /* synthetic */ View eLbhX59K;
        public final /* synthetic */ boolean eszJ2B0a;

        public MY3jR(boolean z10, View view, View view2) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = view;
            this.eLbhX59K = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.eszJ2B0a) {
                return;
            }
            this.aXYSYCVY.setVisibility(4);
            this.eLbhX59K.setAlpha(1.0f);
            this.eLbhX59K.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.eszJ2B0a) {
                this.aXYSYCVY.setVisibility(0);
                this.eLbhX59K.setAlpha(0.0f);
                this.eLbhX59K.setVisibility(4);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public JQAVH aXYSYCVY;
        public GU39Hcg eszJ2B0a;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends AnimatorListenerAdapter {
        public final /* synthetic */ Drawable aXYSYCVY;
        public final /* synthetic */ com.google.android.material.circularreveal.RFQ3AA8 eszJ2B0a;

        public RFQ3AA8(com.google.android.material.circularreveal.RFQ3AA8 rfq3aa8, Drawable drawable) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.eszJ2B0a.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.eszJ2B0a.setCircularRevealOverlayDrawable(this.aXYSYCVY);
        }
    }

    public FabTransformationBehavior() {
        this.gmzPK = new Rect();
        this.zYD7SXW6 = new RectF();
        this.xINpNt2d = new RectF();
        this.fdmP9GD = new int[2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bsO5Vo(View view, View view2, boolean z10, boolean z11, N1vNRFSd n1vNRFSd, List list, List list2) {
        ObjectAnimator objectAnimatorOfInt;
        if ((view2 instanceof com.google.android.material.circularreveal.RFQ3AA8) && (view instanceof ImageView)) {
            com.google.android.material.circularreveal.RFQ3AA8 rfq3aa8 = (com.google.android.material.circularreveal.RFQ3AA8) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z10) {
                if (!z11) {
                    drawable.setAlpha(255);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, (Property<Drawable, Integer>) dkax3h0.N1vNRFSd.aXYSYCVY, 0);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, (Property<Drawable, Integer>) dkax3h0.N1vNRFSd.aXYSYCVY, 255);
            }
            objectAnimatorOfInt.addUpdateListener(new AAnYcst(view2));
            n1vNRFSd.eszJ2B0a.oZ7qYn("iconFade").eszJ2B0a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
            list2.add(new RFQ3AA8(rfq3aa8, drawable));
        }
    }

    public final void c1pvtY(View view, long j10, int i10, int i11, float f10, List list) {
        if (j10 > 0) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            animatorCreateCircularReveal.setStartDelay(0L);
            animatorCreateCircularReveal.setDuration(j10);
            list.add(animatorCreateCircularReveal);
        }
    }

    public final ViewGroup dUI84(View view) {
        View viewFindViewById = view.findViewById(W7Cnq5.mtrl_child_content_container);
        if (viewFindViewById != null) {
            return nyeBEo(viewFindViewById);
        }
        return ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) ? nyeBEo(((ViewGroup) view).getChildAt(0)) : nyeBEo(view);
    }

    public final void eImdmIyv(View view, View view2, boolean z10, boolean z11, N1vNRFSd n1vNRFSd, List list, List list2, RectF rectF) {
        HicDZW hicDZW;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float fUTIfLNK0 = uTIfLNK0(view, view2, n1vNRFSd.aXYSYCVY);
        float fUYRSwDm = uYRSwDm(view, view2, n1vNRFSd.aXYSYCVY);
        Pair pairZPJpxWz = zPJpxWz(fUTIfLNK0, fUYRSwDm, z10, n1vNRFSd);
        HicDZW hicDZW2 = (HicDZW) pairZPJpxWz.first;
        HicDZW hicDZW3 = (HicDZW) pairZPJpxWz.second;
        if (z10) {
            if (!z11) {
                view2.setTranslationX(-fUTIfLNK0);
                view2.setTranslationY(-fUYRSwDm);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            oZ7qYn(view2, n1vNRFSd, hicDZW2, hicDZW3, -fUTIfLNK0, -fUYRSwDm, 0.0f, 0.0f, rectF);
            hicDZW2 = hicDZW2;
            hicDZW = hicDZW3;
        } else {
            hicDZW = hicDZW3;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fUTIfLNK0);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fUYRSwDm);
        }
        hicDZW2.eszJ2B0a(objectAnimatorOfFloat);
        hicDZW.eszJ2B0a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    public abstract N1vNRFSd eTQUrp(Context context, boolean z10);

    /* JADX WARN: Multi-variable type inference failed */
    public final void jAM6dcNA(View view, View view2, boolean z10, boolean z11, N1vNRFSd n1vNRFSd, List list, List list2) {
        ObjectAnimator objectAnimatorOfInt;
        if (view2 instanceof com.google.android.material.circularreveal.RFQ3AA8) {
            com.google.android.material.circularreveal.RFQ3AA8 rfq3aa8 = (com.google.android.material.circularreveal.RFQ3AA8) view2;
            int iMK94T = mK94T(view);
            int i10 = 16777215 & iMK94T;
            if (z10) {
                if (!z11) {
                    rfq3aa8.setCircularRevealScrimColor(iMK94T);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(rfq3aa8, (Property<com.google.android.material.circularreveal.RFQ3AA8, Integer>) com.google.android.material.circularreveal.RFQ3AA8.LNd998w.eszJ2B0a, i10);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(rfq3aa8, (Property<com.google.android.material.circularreveal.RFQ3AA8, Integer>) com.google.android.material.circularreveal.RFQ3AA8.LNd998w.eszJ2B0a, iMK94T);
            }
            objectAnimatorOfInt.setEvaluator(dkax3h0.RFQ3AA8.aXYSYCVY());
            n1vNRFSd.eszJ2B0a.oZ7qYn("color").eszJ2B0a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
        }
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    public final int mK94T(View view) {
        ColorStateList colorStateListJAM6dcNA = B7egvu.jAM6dcNA(view);
        if (colorStateListJAM6dcNA != null) {
            return colorStateListJAM6dcNA.getColorForState(view.getDrawableState(), colorStateListJAM6dcNA.getDefaultColor());
        }
        return 0;
    }

    public final void mTWLV(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.fdmP9GD;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n84TFkA9(View view, View view2, boolean z10, boolean z11, N1vNRFSd n1vNRFSd, float f10, float f11, List list, List list2) {
        Animator animatorEszJ2B0a;
        if (view2 instanceof com.google.android.material.circularreveal.RFQ3AA8) {
            com.google.android.material.circularreveal.RFQ3AA8 rfq3aa8 = (com.google.android.material.circularreveal.RFQ3AA8) view2;
            float fQLLw0g = qLLw0g(view, view2, n1vNRFSd.aXYSYCVY);
            float fQ1ORKN = q1ORKN(view, view2, n1vNRFSd.aXYSYCVY);
            ((FloatingActionButton) view).rjljd6i(this.gmzPK);
            float fWidth = this.gmzPK.width() / 2.0f;
            HicDZW hicDZWOZ7qYn = n1vNRFSd.eszJ2B0a.oZ7qYn("expansion");
            if (z10) {
                if (!z11) {
                    rfq3aa8.setRevealInfo(new com.google.android.material.circularreveal.RFQ3AA8.N1vNRFSd(fQLLw0g, fQ1ORKN, fWidth));
                }
                if (z11) {
                    fWidth = rfq3aa8.getRevealInfo().eLbhX59K;
                }
                animatorEszJ2B0a = com.google.android.material.circularreveal.MY3jR.eszJ2B0a(rfq3aa8, fQLLw0g, fQ1ORKN, xthhf.MY3jR.aXYSYCVY(fQLLw0g, fQ1ORKN, 0.0f, 0.0f, f10, f11));
                animatorEszJ2B0a.addListener(new LNd998w(rfq3aa8));
                c1pvtY(view2, hicDZWOZ7qYn.eLbhX59K(), (int) fQLLw0g, (int) fQ1ORKN, fWidth, list);
            } else {
                float f12 = rfq3aa8.getRevealInfo().eLbhX59K;
                Animator animatorEszJ2B0a2 = com.google.android.material.circularreveal.MY3jR.eszJ2B0a(rfq3aa8, fQLLw0g, fQ1ORKN, fWidth);
                int i10 = (int) fQLLw0g;
                int i11 = (int) fQ1ORKN;
                c1pvtY(view2, hicDZWOZ7qYn.eLbhX59K(), i10, i11, f12, list);
                sMxPLer(view2, hicDZWOZ7qYn.eLbhX59K(), hicDZWOZ7qYn.zDWsfFRp(), n1vNRFSd.eszJ2B0a.rjljd6i(), i10, i11, fWidth, list);
                animatorEszJ2B0a = animatorEszJ2B0a2;
            }
            hicDZWOZ7qYn.eszJ2B0a(animatorEszJ2B0a);
            list.add(animatorEszJ2B0a);
            list2.add(com.google.android.material.circularreveal.MY3jR.aXYSYCVY(rfq3aa8));
        }
    }

    public final ViewGroup nyeBEo(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    public final void oZ7qYn(View view, N1vNRFSd n1vNRFSd, HicDZW hicDZW, HicDZW hicDZW2, float f10, float f11, float f12, float f13, RectF rectF) {
        float fYxejkub = yxejkub(n1vNRFSd, hicDZW, f10, f12);
        float fYxejkub2 = yxejkub(n1vNRFSd, hicDZW2, f11, f13);
        Rect rect = this.gmzPK;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.zYD7SXW6;
        rectF2.set(rect);
        RectF rectF3 = this.xINpNt2d;
        mTWLV(view, rectF3);
        rectF3.offset(fYxejkub, fYxejkub2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
        if (layoutParams.dodgeInsetEdges == 0) {
            layoutParams.dodgeInsetEdges = 80;
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public AnimatorSet osx7Pl0E(View view, View view2, boolean z10, boolean z11) {
        N1vNRFSd n1vNRFSdETQUrp = eTQUrp(view2.getContext(), z10);
        if (z10) {
            this.vskcqLTQ = view.getTranslationX();
            this.pz7TsV = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        oyaOvpOs(view, view2, z10, z11, n1vNRFSdETQUrp, arrayList, arrayList2);
        RectF rectF = this.zYD7SXW6;
        eImdmIyv(view, view2, z10, z11, n1vNRFSdETQUrp, arrayList, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        rtsRj(view, view2, z10, n1vNRFSdETQUrp, arrayList);
        bsO5Vo(view, view2, z10, z11, n1vNRFSdETQUrp, arrayList, arrayList2);
        n84TFkA9(view, view2, z10, z11, n1vNRFSdETQUrp, fWidth, fHeight, arrayList, arrayList2);
        jAM6dcNA(view, view2, z10, z11, n1vNRFSdETQUrp, arrayList, arrayList2);
        rJCQt16(view, view2, z10, z11, n1vNRFSdETQUrp, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        dkax3h0.AAnYcst.eszJ2B0a(animatorSet, arrayList);
        animatorSet.addListener(new MY3jR(z10, view2, view));
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i10));
        }
        return animatorSet;
    }

    public final void oyaOvpOs(View view, View view2, boolean z10, boolean z11, N1vNRFSd n1vNRFSd, List list, List list2) {
        ObjectAnimator objectAnimatorOfFloat;
        float fN84TFkA9 = B7egvu.n84TFkA9(view2) - B7egvu.n84TFkA9(view);
        if (z10) {
            if (!z11) {
                view2.setTranslationZ(-fN84TFkA9);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fN84TFkA9);
        }
        n1vNRFSd.eszJ2B0a.oZ7qYn("elevation").eszJ2B0a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    public final float q1ORKN(View view, View view2, JQAVH jqavh) {
        RectF rectF = this.zYD7SXW6;
        RectF rectF2 = this.xINpNt2d;
        rjljd6i(view, rectF);
        mTWLV(view2, rectF2);
        rectF2.offset(0.0f, -uYRSwDm(view, view2, jqavh));
        return rectF.centerY() - rectF2.top;
    }

    public final float qLLw0g(View view, View view2, JQAVH jqavh) {
        RectF rectF = this.zYD7SXW6;
        RectF rectF2 = this.xINpNt2d;
        rjljd6i(view, rectF);
        mTWLV(view2, rectF2);
        rectF2.offset(-uTIfLNK0(view, view2, jqavh), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    public final void rJCQt16(View view, View view2, boolean z10, boolean z11, N1vNRFSd n1vNRFSd, List list, List list2) {
        ViewGroup viewGroupDUI84;
        ObjectAnimator objectAnimatorOfFloat;
        if (view2 instanceof ViewGroup) {
            if (((view2 instanceof com.google.android.material.circularreveal.RFQ3AA8) && com.google.android.material.circularreveal.AAnYcst.zPJpxWz == 0) || (viewGroupDUI84 = dUI84(view2)) == null) {
                return;
            }
            if (z10) {
                if (!z11) {
                    dkax3h0.LNd998w.eszJ2B0a.set(viewGroupDUI84, Float.valueOf(0.0f));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupDUI84, (Property<ViewGroup, Float>) dkax3h0.LNd998w.eszJ2B0a, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupDUI84, (Property<ViewGroup, Float>) dkax3h0.LNd998w.eszJ2B0a, 0.0f);
            }
            n1vNRFSd.eszJ2B0a.oZ7qYn("contentFade").eszJ2B0a(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    public final void rjljd6i(View view, RectF rectF) {
        mTWLV(view, rectF);
        rectF.offset(this.vskcqLTQ, this.pz7TsV);
    }

    public final void rtsRj(View view, View view2, boolean z10, N1vNRFSd n1vNRFSd, List list) {
        float fUTIfLNK0 = uTIfLNK0(view, view2, n1vNRFSd.aXYSYCVY);
        float fUYRSwDm = uYRSwDm(view, view2, n1vNRFSd.aXYSYCVY);
        Pair pairZPJpxWz = zPJpxWz(fUTIfLNK0, fUYRSwDm, z10, n1vNRFSd);
        HicDZW hicDZW = (HicDZW) pairZPJpxWz.first;
        HicDZW hicDZW2 = (HicDZW) pairZPJpxWz.second;
        Property property = View.TRANSLATION_X;
        if (!z10) {
            fUTIfLNK0 = this.vskcqLTQ;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fUTIfLNK0);
        Property property2 = View.TRANSLATION_Y;
        if (!z10) {
            fUYRSwDm = this.pz7TsV;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fUYRSwDm);
        hicDZW.eszJ2B0a(objectAnimatorOfFloat);
        hicDZW2.eszJ2B0a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    public final void sMxPLer(View view, long j10, long j11, long j12, int i10, int i11, float f10, List list) {
        long j13 = j10 + j11;
        if (j13 < j12) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            animatorCreateCircularReveal.setStartDelay(j13);
            animatorCreateCircularReveal.setDuration(j12 - j13);
            list.add(animatorCreateCircularReveal);
        }
    }

    public final float uTIfLNK0(View view, View view2, JQAVH jqavh) {
        float fCenterX;
        float fCenterX2;
        float f10;
        RectF rectF = this.zYD7SXW6;
        RectF rectF2 = this.xINpNt2d;
        rjljd6i(view, rectF);
        mTWLV(view2, rectF2);
        int i10 = jqavh.eszJ2B0a & 7;
        if (i10 == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else {
            if (i10 != 3) {
                if (i10 != 5) {
                    f10 = 0.0f;
                } else {
                    fCenterX = rectF2.right;
                    fCenterX2 = rectF.right;
                }
                return f10 + jqavh.aXYSYCVY;
            }
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        }
        f10 = fCenterX - fCenterX2;
        return f10 + jqavh.aXYSYCVY;
    }

    public final float uYRSwDm(View view, View view2, JQAVH jqavh) {
        float fCenterY;
        float fCenterY2;
        float f10;
        RectF rectF = this.zYD7SXW6;
        RectF rectF2 = this.xINpNt2d;
        rjljd6i(view, rectF);
        mTWLV(view2, rectF2);
        int i10 = jqavh.eszJ2B0a & 112;
        if (i10 == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else {
            if (i10 != 48) {
                if (i10 != 80) {
                    f10 = 0.0f;
                } else {
                    fCenterY = rectF2.bottom;
                    fCenterY2 = rectF.bottom;
                }
                return f10 + jqavh.eLbhX59K;
            }
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        }
        f10 = fCenterY - fCenterY2;
        return f10 + jqavh.eLbhX59K;
    }

    public final float yxejkub(N1vNRFSd n1vNRFSd, HicDZW hicDZW, float f10, float f11) {
        long jELbhX59K = hicDZW.eLbhX59K();
        long jZDWsfFRp = hicDZW.zDWsfFRp();
        HicDZW hicDZWOZ7qYn = n1vNRFSd.eszJ2B0a.oZ7qYn("expansion");
        return dkax3h0.MY3jR.eszJ2B0a(f10, f11, hicDZW.ivfTYNl().getInterpolation((((hicDZWOZ7qYn.eLbhX59K() + hicDZWOZ7qYn.zDWsfFRp()) + 17) - jELbhX59K) / jZDWsfFRp));
    }

    public final Pair zPJpxWz(float f10, float f11, boolean z10, N1vNRFSd n1vNRFSd) {
        HicDZW hicDZWOZ7qYn;
        HicDZW hicDZWOZ7qYn2;
        if (f10 == 0.0f || f11 == 0.0f) {
            hicDZWOZ7qYn = n1vNRFSd.eszJ2B0a.oZ7qYn("translationXLinear");
            hicDZWOZ7qYn2 = n1vNRFSd.eszJ2B0a.oZ7qYn("translationYLinear");
        } else if ((!z10 || f11 >= 0.0f) && (z10 || f11 <= 0.0f)) {
            hicDZWOZ7qYn = n1vNRFSd.eszJ2B0a.oZ7qYn("translationXCurveDownwards");
            hicDZWOZ7qYn2 = n1vNRFSd.eszJ2B0a.oZ7qYn("translationYCurveDownwards");
        } else {
            hicDZWOZ7qYn = n1vNRFSd.eszJ2B0a.oZ7qYn("translationXCurveUpwards");
            hicDZWOZ7qYn2 = n1vNRFSd.eszJ2B0a.oZ7qYn("translationYCurveUpwards");
        }
        return new Pair(hicDZWOZ7qYn, hicDZWOZ7qYn2);
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gmzPK = new Rect();
        this.zYD7SXW6 = new RectF();
        this.xINpNt2d = new RectF();
        this.fdmP9GD = new int[2];
    }
}
