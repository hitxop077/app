package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.ZKBAd;
import dkax3h0.Lx1jI;
import g13xi.Bv3FS;
import g13xi.VVpVRy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import q2br1ibc.SFMiYa;
import rsd3jae.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.AttachedBehavior {
    public int aunfN;
    public final boolean bBHqyf;
    public AnimatorListenerAdapter c7YX1WU9;
    public final boolean cOkM2;
    public boolean ca3iT;
    public int dNE3s;
    public int fdmP9GD;
    public Animator gmzPK;
    public int gzG2nSGx;
    public int i2VlO;
    public boolean kEFka3;
    public int lw3QOa;
    public int lxTJQA;
    public Behavior nhkrxQ;
    public Integer njNibPNp;
    public final int pz7TsV;
    public boolean qLTwSRg;
    public int sRtu3PUY;
    public Lx1jI unpHX;
    public final q2br1ibc.HicDZW vo5p9AUA;
    public int vskcqLTQ;
    public int xINpNt2d;
    public final boolean xnFvJEz;
    public ArrayList ytgMq;
    public Animator zYD7SXW6;
    public final boolean zigsCJW;
    public static final int jac3rpKK = Bv3FS.Widget_MaterialComponents_BottomAppBar;
    public static final int egwiL = g13xi.RFQ3AA8.motionDurationLong2;
    public static final int hPPIn = g13xi.RFQ3AA8.motionEasingEmphasizedInterpolator;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Lx1jI {
        public AAnYcst() {
        }

        @Override // dkax3h0.Lx1jI
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(FloatingActionButton floatingActionButton) {
            BottomAppBar.this.vo5p9AUA.htsFy((floatingActionButton.getVisibility() == 0 && BottomAppBar.this.vskcqLTQ == 1) ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // dkax3h0.Lx1jI
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(FloatingActionButton floatingActionButton) {
            if (BottomAppBar.this.vskcqLTQ != 1) {
                return;
            }
            float translationX = floatingActionButton.getTranslationX();
            if (BottomAppBar.this.getTopEdgeTreatment().rjljd6i() != translationX) {
                BottomAppBar.this.getTopEdgeTreatment().jAM6dcNA(translationX);
                BottomAppBar.this.vo5p9AUA.invalidateSelf();
            }
            float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (BottomAppBar.this.getTopEdgeTreatment().eLbhX59K() != fMax) {
                BottomAppBar.this.getTopEdgeTreatment().zPJpxWz(fMax);
                BottomAppBar.this.vo5p9AUA.invalidateSelf();
            }
            BottomAppBar.this.vo5p9AUA.htsFy(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements Runnable {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ ActionMenuView njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public GU39Hcg(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.njNibPNp = actionMenuView;
            this.vo5p9AUA = i10;
            this.gmzPK = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuView actionMenuView = this.njNibPNp;
            actionMenuView.setTranslationX(BottomAppBar.this.yiLiUsMh(actionMenuView, this.vo5p9AUA, this.gmzPK));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW extends AnimatorListenerAdapter {
        public HicDZW() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.c7YX1WU9.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonRrOpSI = BottomAppBar.this.rrOpSI();
            if (floatingActionButtonRrOpSI != null) {
                floatingActionButtonRrOpSI.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends AnimatorListenerAdapter {
        public LNd998w() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.sVizei();
            BottomAppBar.this.gmzPK = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m7KrVcu();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public MY3jR() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (BottomAppBar.this.qLTwSRg) {
                return;
            }
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.jNLC3lHE(bottomAppBar.xINpNt2d, BottomAppBar.this.kEFka3);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends FloatingActionButton.AAnYcst {
        public final /* synthetic */ int eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends FloatingActionButton.AAnYcst {
            public MY3jR() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AAnYcst
            public void aXYSYCVY(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.sVizei();
            }
        }

        public N1vNRFSd(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AAnYcst
        public void eszJ2B0a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.gOqrBax(this.eszJ2B0a));
            floatingActionButton.rtsRj(new MY3jR());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements ZKBAd.LNd998w {
        public RFQ3AA8() {
        }

        @Override // com.google.android.material.internal.ZKBAd.LNd998w
        public HTDmd eszJ2B0a(View view, HTDmd hTDmd, ZKBAd.N1vNRFSd n1vNRFSd) {
            boolean z10;
            if (BottomAppBar.this.bBHqyf) {
                BottomAppBar.this.gzG2nSGx = hTDmd.zPJpxWz();
            }
            boolean z11 = false;
            if (BottomAppBar.this.xnFvJEz) {
                z10 = BottomAppBar.this.lxTJQA != hTDmd.qLLw0g();
                BottomAppBar.this.lxTJQA = hTDmd.qLLw0g();
            } else {
                z10 = false;
            }
            if (BottomAppBar.this.cOkM2) {
                boolean z12 = BottomAppBar.this.aunfN != hTDmd.q1ORKN();
                BottomAppBar.this.aunfN = hTDmd.q1ORKN();
                z11 = z12;
            }
            if (!z10 && !z11) {
                return hTDmd;
            }
            BottomAppBar.this.sgXstV();
            BottomAppBar.this.htsFy();
            BottomAppBar.this.oqgjooY();
            return hTDmd;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public int njNibPNp;
        public boolean vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.njNibPNp);
            parcel.writeInt(this.vo5p9AUA ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.njNibPNp = parcel.readInt();
            this.vo5p9AUA = parcel.readInt() != 0;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 extends AnimatorListenerAdapter {
        public final /* synthetic */ ActionMenuView aXYSYCVY;
        public final /* synthetic */ int eLbhX59K;
        public boolean eszJ2B0a;
        public final /* synthetic */ boolean zDWsfFRp;

        public W7Cnq5(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.aXYSYCVY = actionMenuView;
            this.eLbhX59K = i10;
            this.zDWsfFRp = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.eszJ2B0a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.eszJ2B0a) {
                return;
            }
            boolean z10 = BottomAppBar.this.lw3QOa != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.akPTh9t(bottomAppBar.lw3QOa);
            BottomAppBar.this.baBvqf(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends AnimatorListenerAdapter {
        public XbU7b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.sVizei();
            BottomAppBar.this.qLTwSRg = false;
            BottomAppBar.this.zYD7SXW6 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m7KrVcu();
        }
    }

    public BottomAppBar(Context context) {
        this(context, null);
    }

    private ActionMenuView getActionMenuView() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.gzG2nSGx;
    }

    private int getFabAlignmentAnimationDuration() {
        return JQAVH.osx7Pl0E(getContext(), egwiL, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return gOqrBax(this.xINpNt2d);
    }

    private float getFabTranslationY() {
        if (this.vskcqLTQ == 1) {
            return -getTopEdgeTreatment().eLbhX59K();
        }
        View viewHOK23P5 = hOK23P5();
        return viewHOK23P5 != null ? (-((getMeasuredHeight() + getBottomInset()) - viewHOK23P5.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.lxTJQA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.aunfN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.material.bottomappbar.LNd998w getTopEdgeTreatment() {
        return (com.google.android.material.bottomappbar.LNd998w) this.vo5p9AUA.gA0EO().mTWLV();
    }

    public static void zlPyDfl(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
        layoutParams.anchorGravity = 17;
        int i10 = bottomAppBar.vskcqLTQ;
        if (i10 == 1) {
            layoutParams.anchorGravity = 17 | 48;
        }
        if (i10 == 0) {
            layoutParams.anchorGravity |= 80;
        }
    }

    public final void aNB31q(int i10, List list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(rrOpSI(), "translationX", gOqrBax(i10));
        objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(objectAnimatorOfFloat);
    }

    public void akPTh9t(int i10) {
        if (i10 != 0) {
            this.lw3QOa = 0;
            getMenu().clear();
            inflateMenu(i10);
        }
    }

    public final void baBvqf(ActionMenuView actionMenuView, int i10, boolean z10, boolean z11) {
        GU39Hcg gU39Hcg = new GU39Hcg(actionMenuView, i10, z10);
        if (z11) {
            actionMenuView.post(gU39Hcg);
        } else {
            gU39Hcg.run();
        }
    }

    public final boolean bzHsCEa() {
        FloatingActionButton floatingActionButtonRrOpSI = rrOpSI();
        return floatingActionButtonRrOpSI != null && floatingActionButtonRrOpSI.mTWLV();
    }

    public boolean dhljW(int i10) {
        float f10 = i10;
        if (f10 == getTopEdgeTreatment().oZ7qYn()) {
            return false;
        }
        getTopEdgeTreatment().rJCQt16(f10);
        this.vo5p9AUA.invalidateSelf();
        return true;
    }

    public final void fIz14cTt(int i10, boolean z10, List list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        objectAnimatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
        if (Math.abs(actionMenuView.getTranslationX() - yiLiUsMh(actionMenuView, i10, z10)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(objectAnimatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            objectAnimatorOfFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
            objectAnimatorOfFloat2.addListener(new W7Cnq5(actionMenuView, i10, z10));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            list.add(animatorSet);
        }
    }

    public final float gOqrBax(int i10) {
        boolean zYxejkub = ZKBAd.yxejkub(this);
        if (i10 != 1) {
            return 0.0f;
        }
        View viewHOK23P5 = hOK23P5();
        return ((getMeasuredWidth() / 2) - ((zYxejkub ? this.lxTJQA : this.aunfN) + ((this.dNE3s == -1 || viewHOK23P5 == null) ? this.pz7TsV : (viewHOK23P5.getMeasuredWidth() / 2) + this.dNE3s))) * (zYxejkub ? -1 : 1);
    }

    public ColorStateList getBackgroundTint() {
        return this.vo5p9AUA.ceTXybVl();
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().eLbhX59K();
    }

    public int getFabAlignmentMode() {
        return this.xINpNt2d;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.dNE3s;
    }

    public int getFabAnchorMode() {
        return this.vskcqLTQ;
    }

    public int getFabAnimationMode() {
        return this.fdmP9GD;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().ivfTYNl();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().osx7Pl0E();
    }

    public boolean getHideOnScroll() {
        return this.ca3iT;
    }

    public int getMenuAlignmentMode() {
        return this.i2VlO;
    }

    public final View hOK23P5() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).getDependents(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    public final void htsFy() {
        getTopEdgeTreatment().jAM6dcNA(getFabTranslationX());
        this.vo5p9AUA.htsFy((this.kEFka3 && bzHsCEa() && this.vskcqLTQ == 1) ? 1.0f : 0.0f);
        View viewHOK23P5 = hOK23P5();
        if (viewHOK23P5 != null) {
            viewHOK23P5.setTranslationY(getFabTranslationY());
            viewHOK23P5.setTranslationX(getFabTranslationX());
        }
    }

    public final void jNLC3lHE(int i10, boolean z10) {
        if (!B7egvu.yiLiUsMh(this)) {
            this.qLTwSRg = false;
            akPTh9t(this.lw3QOa);
            return;
        }
        Animator animator = this.zYD7SXW6;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!bzHsCEa()) {
            i10 = 0;
            z10 = false;
        }
        fIz14cTt(i10, z10, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.zYD7SXW6 = animatorSet;
        animatorSet.addListener(new XbU7b());
        this.zYD7SXW6.start();
    }

    public final void kOOHmYh(int i10) {
        if (this.xINpNt2d == i10 || !B7egvu.yiLiUsMh(this)) {
            return;
        }
        Animator animator = this.gmzPK;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.fdmP9GD == 1) {
            aNB31q(i10, arrayList);
        } else {
            ydGaB1bU(i10, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(JQAVH.dUI84(getContext(), hPPIn, dkax3h0.MY3jR.eszJ2B0a));
        this.gmzPK = animatorSet;
        animatorSet.addListener(new LNd998w());
        this.gmzPK.start();
    }

    public final void m7KrVcu() {
        ArrayList arrayList;
        int i10 = this.sRtu3PUY;
        this.sRtu3PUY = i10 + 1;
        if (i10 != 0 || (arrayList = this.ytgMq) == null) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
    }

    public final void myMyVU(FloatingActionButton floatingActionButton) {
        floatingActionButton.ivfTYNl(this.c7YX1WU9);
        floatingActionButton.osx7Pl0E(new HicDZW());
        floatingActionButton.dUI84(this.unpHX);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        q2br1ibc.JQAVH.osx7Pl0E(this, this.vo5p9AUA);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            sgXstV();
            htsFy();
            final View viewHOK23P5 = hOK23P5();
            if (viewHOK23P5 != null && B7egvu.yiLiUsMh(viewHOK23P5)) {
                viewHOK23P5.post(new Runnable() { // from class: com.google.android.material.bottomappbar.RFQ3AA8
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewHOK23P5.requestLayout();
                    }
                });
            }
        }
        oqgjooY();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.xINpNt2d = savedState.njNibPNp;
        this.kEFka3 = savedState.vo5p9AUA;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.njNibPNp = this.xINpNt2d;
        savedState.vo5p9AUA = this.kEFka3;
        return savedState;
    }

    public final void oqgjooY() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.zYD7SXW6 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (bzHsCEa()) {
            pXVfQS(actionMenuView, this.xINpNt2d, this.kEFka3);
        } else {
            pXVfQS(actionMenuView, 0, false);
        }
    }

    public final void pXVfQS(ActionMenuView actionMenuView, int i10, boolean z10) {
        baBvqf(actionMenuView, i10, z10, false);
    }

    public final FloatingActionButton rrOpSI() {
        View viewHOK23P5 = hOK23P5();
        if (viewHOK23P5 instanceof FloatingActionButton) {
            return (FloatingActionButton) viewHOK23P5;
        }
        return null;
    }

    public final void sVizei() {
        ArrayList arrayList;
        int i10 = this.sRtu3PUY - 1;
        this.sRtu3PUY = i10;
        if (i10 != 0 || (arrayList = this.ytgMq) == null) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        kvnq9ju.MY3jR.yxejkub(this.vo5p9AUA, colorStateList);
    }

    public void setCradleVerticalOffset(float f10) {
        if (f10 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().zPJpxWz(f10);
            this.vo5p9AUA.invalidateSelf();
            htsFy();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        this.vo5p9AUA.akPTh9t(f10);
        getBehavior().ivfTYNl(this, this.vo5p9AUA.jdF33N() - this.vo5p9AUA.wtGiK9b());
    }

    public void setFabAlignmentMode(int i10) {
        setFabAlignmentModeAndReplaceMenu(i10, 0);
    }

    public void setFabAlignmentModeAndReplaceMenu(int i10, int i11) {
        this.lw3QOa = i11;
        this.qLTwSRg = true;
        jNLC3lHE(i10, this.kEFka3);
        kOOHmYh(i10);
        this.xINpNt2d = i10;
    }

    public void setFabAlignmentModeEndMargin(int i10) {
        if (this.dNE3s != i10) {
            this.dNE3s = i10;
            htsFy();
        }
    }

    public void setFabAnchorMode(int i10) {
        this.vskcqLTQ = i10;
        htsFy();
        View viewHOK23P5 = hOK23P5();
        if (viewHOK23P5 != null) {
            zlPyDfl(this, viewHOK23P5);
            viewHOK23P5.requestLayout();
            this.vo5p9AUA.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i10) {
        this.fdmP9GD = i10;
    }

    public void setFabCornerSize(float f10) {
        if (f10 != getTopEdgeTreatment().zDWsfFRp()) {
            getTopEdgeTreatment().uTIfLNK0(f10);
            this.vo5p9AUA.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f10) {
        if (f10 != getFabCradleMargin()) {
            getTopEdgeTreatment().uYRSwDm(f10);
            this.vo5p9AUA.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f10) {
        if (f10 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().mTWLV(f10);
            this.vo5p9AUA.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z10) {
        this.ca3iT = z10;
    }

    public void setMenuAlignmentMode(int i10) {
        if (this.i2VlO != i10) {
            this.i2VlO = i10;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                pXVfQS(actionMenuView, this.xINpNt2d, bzHsCEa());
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(wZvYQ(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.njNibPNp = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public final void sgXstV() {
        Animator animator = this.zYD7SXW6;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.gmzPK;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    public final Drawable wZvYQ(Drawable drawable) {
        if (drawable == null || this.njNibPNp == null) {
            return drawable;
        }
        Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(drawable.mutate());
        kvnq9ju.MY3jR.uYRSwDm(drawableJAM6dcNA, this.njNibPNp.intValue());
        return drawableJAM6dcNA;
    }

    public void ydGaB1bU(int i10, List list) {
        FloatingActionButton floatingActionButtonRrOpSI = rrOpSI();
        if (floatingActionButtonRrOpSI == null || floatingActionButtonRrOpSI.yxejkub()) {
            return;
        }
        m7KrVcu();
        floatingActionButtonRrOpSI.uTIfLNK0(new N1vNRFSd(i10));
    }

    public int yiLiUsMh(ActionMenuView actionMenuView, int i10, boolean z10) {
        int dimensionPixelOffset = 0;
        if (this.i2VlO != 1 && (i10 != 1 || !z10)) {
            return 0;
        }
        boolean zYxejkub = ZKBAd.yxejkub(this);
        int measuredWidth = zYxejkub ? getMeasuredWidth() : 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((Toolbar.LayoutParams) childAt.getLayoutParams()).eszJ2B0a & 8388615) == 8388611) {
                measuredWidth = zYxejkub ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zYxejkub ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i12 = zYxejkub ? this.aunfN : -this.lxTJQA;
        if (getNavigationIcon() == null) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(g13xi.N1vNRFSd.m3_bottomappbar_horizontal_padding);
            if (!zYxejkub) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
        }
        return measuredWidth - ((right + i12) + dimensionPixelOffset);
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.bottomAppBarStyle);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    public Behavior getBehavior() {
        if (this.nhkrxQ == null) {
            this.nhkrxQ = new Behavior();
        }
        return this.nhkrxQ;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {
        public final Rect bBHqyf;
        public int cOkM2;
        public final View.OnLayoutChangeListener sRtu3PUY;
        public WeakReference xnFvJEz;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements View.OnLayoutChangeListener {
            public MY3jR() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.xnFvJEz.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.zPJpxWz(Behavior.this.bBHqyf);
                    int iHeight = Behavior.this.bBHqyf.height();
                    bottomAppBar.dhljW(iHeight);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().jAM6dcNA().eszJ2B0a(new RectF(Behavior.this.bBHqyf)));
                    height = iHeight;
                }
                CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
                if (Behavior.this.cOkM2 == 0) {
                    if (bottomAppBar.vskcqLTQ == 1) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(g13xi.N1vNRFSd.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = bottomAppBar.getRightInset();
                    if (ZKBAd.yxejkub(view)) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin += bottomAppBar.pz7TsV;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin += bottomAppBar.pz7TsV;
                    }
                }
                bottomAppBar.htsFy();
            }
        }

        public Behavior() {
            this.sRtu3PUY = new MY3jR();
            this.bBHqyf = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i10) {
            this.xnFvJEz = new WeakReference(bottomAppBar);
            View viewHOK23P5 = bottomAppBar.hOK23P5();
            if (viewHOK23P5 != null && !B7egvu.yiLiUsMh(viewHOK23P5)) {
                BottomAppBar.zlPyDfl(bottomAppBar, viewHOK23P5);
                this.cOkM2 = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) viewHOK23P5.getLayoutParams())).bottomMargin;
                if (viewHOK23P5 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewHOK23P5;
                    if (bottomAppBar.vskcqLTQ == 0 && bottomAppBar.zigsCJW) {
                        B7egvu.cNOKsX(floatingActionButton, 0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(g13xi.AAnYcst.mtrl_fab_show_motion_spec);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(g13xi.AAnYcst.mtrl_fab_hide_motion_spec);
                    }
                    bottomAppBar.myMyVU(floatingActionButton);
                }
                viewHOK23P5.addOnLayoutChangeListener(this.sRtu3PUY);
                bottomAppBar.htsFy();
            }
            coordinatorLayout.onLayoutChild(bottomAppBar, i10);
            return super.onLayoutChild(coordinatorLayout, bottomAppBar, i10);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i10, int i11) {
            return bottomAppBar.getHideOnScroll() && super.onStartNestedScroll(coordinatorLayout, bottomAppBar, view, view2, i10, i11);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.sRtu3PUY = new MY3jR();
            this.bBHqyf = new Rect();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BottomAppBar(Context context, AttributeSet attributeSet, int i10) {
        int i11 = jac3rpKK;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        q2br1ibc.HicDZW hicDZW = new q2br1ibc.HicDZW();
        this.vo5p9AUA = hicDZW;
        this.sRtu3PUY = 0;
        this.lw3QOa = 0;
        this.qLTwSRg = false;
        this.kEFka3 = true;
        this.c7YX1WU9 = new MY3jR();
        this.unpHX = new AAnYcst();
        Context context2 = getContext();
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, VVpVRy.BottomAppBar, i10, i11, new int[0]);
        ColorStateList colorStateListEszJ2B0a = qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayRjljd6i, VVpVRy.BottomAppBar_backgroundTint);
        int i12 = VVpVRy.BottomAppBar_navigationIconTint;
        if (typedArrayRjljd6i.hasValue(i12)) {
            setNavigationIconTint(typedArrayRjljd6i.getColor(i12, -1));
        }
        int dimensionPixelSize = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.BottomAppBar_elevation, 0);
        float dimensionPixelOffset = typedArrayRjljd6i.getDimensionPixelOffset(VVpVRy.BottomAppBar_fabCradleMargin, 0);
        float dimensionPixelOffset2 = typedArrayRjljd6i.getDimensionPixelOffset(VVpVRy.BottomAppBar_fabCradleRoundedCornerRadius, 0);
        float dimensionPixelOffset3 = typedArrayRjljd6i.getDimensionPixelOffset(VVpVRy.BottomAppBar_fabCradleVerticalOffset, 0);
        this.xINpNt2d = typedArrayRjljd6i.getInt(VVpVRy.BottomAppBar_fabAlignmentMode, 0);
        this.fdmP9GD = typedArrayRjljd6i.getInt(VVpVRy.BottomAppBar_fabAnimationMode, 0);
        this.vskcqLTQ = typedArrayRjljd6i.getInt(VVpVRy.BottomAppBar_fabAnchorMode, 1);
        this.zigsCJW = typedArrayRjljd6i.getBoolean(VVpVRy.BottomAppBar_removeEmbeddedFabElevation, true);
        this.i2VlO = typedArrayRjljd6i.getInt(VVpVRy.BottomAppBar_menuAlignmentMode, 0);
        this.ca3iT = typedArrayRjljd6i.getBoolean(VVpVRy.BottomAppBar_hideOnScroll, false);
        this.bBHqyf = typedArrayRjljd6i.getBoolean(VVpVRy.BottomAppBar_paddingBottomSystemWindowInsets, false);
        this.xnFvJEz = typedArrayRjljd6i.getBoolean(VVpVRy.BottomAppBar_paddingLeftSystemWindowInsets, false);
        this.cOkM2 = typedArrayRjljd6i.getBoolean(VVpVRy.BottomAppBar_paddingRightSystemWindowInsets, false);
        this.dNE3s = typedArrayRjljd6i.getDimensionPixelOffset(VVpVRy.BottomAppBar_fabAlignmentModeEndMargin, -1);
        boolean z10 = typedArrayRjljd6i.getBoolean(VVpVRy.BottomAppBar_addElevationShadow, true);
        typedArrayRjljd6i.recycle();
        this.pz7TsV = getResources().getDimensionPixelOffset(g13xi.N1vNRFSd.mtrl_bottomappbar_fabOffsetEndMode);
        hicDZW.setShapeAppearanceModel(SFMiYa.eszJ2B0a().jdF33N(new com.google.android.material.bottomappbar.LNd998w(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3)).uTIfLNK0());
        if (z10) {
            hicDZW.gbFHS2(2);
        } else {
            hicDZW.gbFHS2(1);
            if (Build.VERSION.SDK_INT >= 28) {
                setOutlineAmbientShadowColor(0);
                setOutlineSpotShadowColor(0);
            }
        }
        hicDZW.pXVfQS(Paint.Style.FILL);
        hicDZW.sVizei(context2);
        setElevation(dimensionPixelSize);
        kvnq9ju.MY3jR.yxejkub(hicDZW, colorStateListEszJ2B0a);
        B7egvu.ax4dV(this, hicDZW);
        ZKBAd.ivfTYNl(this, attributeSet, i10, i11, new RFQ3AA8());
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
