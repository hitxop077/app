package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.B7egvu;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.PGzD6265;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.ZKBAd;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LksRT6 {
    public final View aXYSYCVY;
    public final Toolbar dUI84;
    public final ClippableRoundedCornerLayout eLbhX59K;
    public final SearchView eszJ2B0a;
    public final FrameLayout ivfTYNl;
    public final TextView oZ7qYn;
    public final Toolbar osx7Pl0E;
    public final TouchObserverFrameLayout q1ORKN;
    public final View qLLw0g;
    public final EditText rjljd6i;
    public final rsd3jae.GU39Hcg uTIfLNK0;
    public AnimatorSet uYRSwDm;
    public SearchBar yxejkub;
    public final FrameLayout zDWsfFRp;
    public final ImageButton zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends AnimatorListenerAdapter {
        public AAnYcst() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            LksRT6.this.eLbhX59K.setVisibility(8);
            if (!LksRT6.this.eszJ2B0a.yxejkub()) {
                LksRT6.this.eszJ2B0a.q1ORKN();
            }
            LksRT6.this.eszJ2B0a.setTransitionState(SearchView.AAnYcst.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            LksRT6.this.eszJ2B0a.setTransitionState(SearchView.AAnYcst.HIDING);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public MY3jR() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            LksRT6.this.eLbhX59K.setVisibility(8);
            if (!LksRT6.this.eszJ2B0a.yxejkub()) {
                LksRT6.this.eszJ2B0a.q1ORKN();
            }
            LksRT6.this.eszJ2B0a.setTransitionState(SearchView.AAnYcst.HIDDEN);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            LksRT6.this.eszJ2B0a.setTransitionState(SearchView.AAnYcst.HIDING);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean eszJ2B0a;

        public RFQ3AA8(boolean z10) {
            this.eszJ2B0a = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            LksRT6.this.fIz14cTt(this.eszJ2B0a ? 1.0f : 0.0f);
            LksRT6.this.eLbhX59K.eszJ2B0a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            LksRT6.this.fIz14cTt(this.eszJ2B0a ? 0.0f : 1.0f);
        }
    }

    public LksRT6(SearchView searchView) {
        this.eszJ2B0a = searchView;
        this.aXYSYCVY = searchView.njNibPNp;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.vo5p9AUA;
        this.eLbhX59K = clippableRoundedCornerLayout;
        this.zDWsfFRp = searchView.xINpNt2d;
        this.ivfTYNl = searchView.fdmP9GD;
        this.osx7Pl0E = searchView.vskcqLTQ;
        this.dUI84 = searchView.pz7TsV;
        this.oZ7qYn = searchView.dNE3s;
        this.rjljd6i = searchView.i2VlO;
        this.zPJpxWz = searchView.zigsCJW;
        this.qLLw0g = searchView.ca3iT;
        this.q1ORKN = searchView.bBHqyf;
        this.uTIfLNK0 = new rsd3jae.GU39Hcg(clippableRoundedCornerLayout);
    }

    public static /* synthetic */ void aXYSYCVY(LksRT6 lksRT6, float f10, float f11, Rect rect, ValueAnimator valueAnimator) {
        lksRT6.getClass();
        lksRT6.eLbhX59K.eLbhX59K(rect, dkax3h0.MY3jR.eszJ2B0a(f10, f11, valueAnimator.getAnimatedFraction()));
    }

    public static /* synthetic */ void eszJ2B0a(LksRT6 lksRT6) {
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = lksRT6.eLbhX59K;
        clippableRoundedCornerLayout.setTranslationY(clippableRoundedCornerLayout.getHeight());
        AnimatorSet animatorSetD3penA = lksRT6.d3penA(true);
        animatorSetD3penA.addListener(new RkdvoZ(lksRT6));
        animatorSetD3penA.start();
    }

    public static /* synthetic */ void zDWsfFRp(LksRT6 lksRT6) {
        AnimatorSet animatorSetNyeBEo = lksRT6.nyeBEo(true);
        animatorSetNyeBEo.addListener(new H8UuVVi(lksRT6));
        animatorSetNyeBEo.start();
    }

    public final void aNB31q(float f10) {
        ActionMenuView actionMenuViewEszJ2B0a;
        if (!this.eszJ2B0a.jAM6dcNA() || (actionMenuViewEszJ2B0a = PGzD6265.eszJ2B0a(this.osx7Pl0E)) == null) {
            return;
        }
        actionMenuViewEszJ2B0a.setAlpha(f10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void akPTh9t(androidx.activity.AAnYcst aAnYcst) {
        if (aAnYcst.eszJ2B0a() <= 0.0f) {
            return;
        }
        rsd3jae.GU39Hcg gU39Hcg = this.uTIfLNK0;
        SearchBar searchBar = this.yxejkub;
        gU39Hcg.n84TFkA9(aAnYcst, searchBar, searchBar.getCornerSize());
        AnimatorSet animatorSet = this.uYRSwDm;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (aAnYcst.eszJ2B0a() * this.uYRSwDm.getDuration()));
            return;
        }
        if (this.eszJ2B0a.yxejkub()) {
            this.eszJ2B0a.q1ORKN();
        }
        if (this.eszJ2B0a.mTWLV()) {
            AnimatorSet animatorSetRtsRj = rtsRj(false);
            this.uYRSwDm = animatorSetRtsRj;
            animatorSetRtsRj.start();
            this.uYRSwDm.pause();
        }
    }

    public final Animator bsO5Vo(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 150L : 83L);
        valueAnimatorOfFloat.setStartDelay(z10 ? 75L : 0L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.AXWzg4r.eszJ2B0a(z10, dkax3h0.MY3jR.eszJ2B0a));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.U080F.ivfTYNl(this.qLLw0g, this.q1ORKN));
        return valueAnimatorOfFloat;
    }

    public final AnimatorSet bzHsCEa() {
        if (this.eszJ2B0a.yxejkub()) {
            this.eszJ2B0a.q1ORKN();
        }
        AnimatorSet animatorSetNyeBEo = nyeBEo(false);
        animatorSetNyeBEo.addListener(new MY3jR());
        animatorSetNyeBEo.start();
        return animatorSetNyeBEo;
    }

    public final Animator c1pvtY(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.AXWzg4r.eszJ2B0a(z10, dkax3h0.MY3jR.aXYSYCVY));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.U080F.osx7Pl0E(this.q1ORKN));
        return valueAnimatorOfFloat;
    }

    public final Animator ceTXybVl(boolean z10) {
        return f4bPf(z10, true, this.oZ7qYn);
    }

    public final AnimatorSet d3penA(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(myMyVU());
        qLLw0g(animatorSet);
        animatorSet.setInterpolator(com.google.android.material.internal.AXWzg4r.eszJ2B0a(z10, dkax3h0.MY3jR.aXYSYCVY));
        animatorSet.setDuration(z10 ? 350L : 300L);
        return animatorSet;
    }

    public final Animator eImdmIyv(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((this.q1ORKN.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.AXWzg4r.eszJ2B0a(z10, dkax3h0.MY3jR.aXYSYCVY));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.U080F.q1ORKN(this.qLLw0g));
        return valueAnimatorOfFloat;
    }

    public final Animator eTQUrp(boolean z10) {
        return f4bPf(z10, true, this.rjljd6i);
    }

    public final Animator egsKh(boolean z10) {
        TimeInterpolator timeInterpolator = z10 ? dkax3h0.MY3jR.eszJ2B0a : dkax3h0.MY3jR.aXYSYCVY;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.AXWzg4r.eszJ2B0a(z10, timeInterpolator));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.U080F.ivfTYNl(this.aXYSYCVY));
        return valueAnimatorOfFloat;
    }

    public final Animator f4bPf(boolean z10, boolean z11, View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z11 ? jdF33N(view) : wtGiK9b(view), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.U080F.qLLw0g(view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(gA0EO(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.U080F.q1ORKN(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(com.google.android.material.internal.AXWzg4r.eszJ2B0a(z10, dkax3h0.MY3jR.aXYSYCVY));
        return animatorSet;
    }

    public final void fIz14cTt(float f10) {
        this.zPJpxWz.setAlpha(f10);
        this.qLLw0g.setAlpha(f10);
        this.q1ORKN.setAlpha(f10);
        aNB31q(f10);
    }

    public final Animator fk0tr(boolean z10) {
        return f4bPf(z10, false, this.zDWsfFRp);
    }

    public final int gA0EO() {
        return ((this.yxejkub.getTop() + this.yxejkub.getBottom()) / 2) - ((this.ivfTYNl.getTop() + this.ivfTYNl.getBottom()) / 2);
    }

    public void gOqrBax(androidx.activity.AAnYcst aAnYcst) {
        this.uTIfLNK0.rtsRj(aAnYcst, this.yxejkub);
    }

    public final void hOK23P5() {
        Menu menu = this.dUI84.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (this.yxejkub.getMenuResId() == -1 || !this.eszJ2B0a.jAM6dcNA()) {
            this.dUI84.setVisibility(8);
            return;
        }
        this.dUI84.inflateMenu(this.yxejkub.getMenuResId());
        m7KrVcu(this.dUI84);
        this.dUI84.setVisibility(0);
    }

    public rsd3jae.GU39Hcg jAM6dcNA() {
        return this.uTIfLNK0;
    }

    public final AnimatorSet jNLC3lHE() {
        if (this.eszJ2B0a.yxejkub()) {
            this.eszJ2B0a.q1ORKN();
        }
        AnimatorSet animatorSetD3penA = d3penA(false);
        animatorSetD3penA.addListener(new AAnYcst());
        animatorSetD3penA.start();
        return animatorSetD3penA;
    }

    public final int jdF33N(View view) {
        int iAXYSYCVY = androidx.core.view.XR9Xco.aXYSYCVY((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        int iGA0EO = B7egvu.gA0EO(this.yxejkub);
        return ZKBAd.yxejkub(this.yxejkub) ? ((this.yxejkub.getWidth() - this.yxejkub.getRight()) + iAXYSYCVY) - iGA0EO : (this.yxejkub.getLeft() - iAXYSYCVY) + iGA0EO;
    }

    public final void kOOHmYh() {
        if (this.eszJ2B0a.yxejkub()) {
            this.eszJ2B0a.bsO5Vo();
        }
        this.eszJ2B0a.setTransitionState(SearchView.AAnYcst.SHOWING);
        hOK23P5();
        this.rjljd6i.setText(this.yxejkub.getText());
        EditText editText = this.rjljd6i;
        editText.setSelection(editText.getText().length());
        this.eLbhX59K.setVisibility(4);
        this.eLbhX59K.post(new Runnable() { // from class: com.google.android.material.search.AXWzg4r
            @Override // java.lang.Runnable
            public final void run() {
                LksRT6.zDWsfFRp(this.njNibPNp);
            }
        });
    }

    public final void m7KrVcu(Toolbar toolbar) {
        ActionMenuView actionMenuViewEszJ2B0a = PGzD6265.eszJ2B0a(toolbar);
        if (actionMenuViewEszJ2B0a != null) {
            for (int i10 = 0; i10 < actionMenuViewEszJ2B0a.getChildCount(); i10++) {
                View childAt = actionMenuViewEszJ2B0a.getChildAt(i10);
                childAt.setClickable(false);
                childAt.setFocusable(false);
                childAt.setFocusableInTouchMode(false);
            }
        }
    }

    public final Animator mK94T(boolean z10) {
        return f4bPf(z10, false, this.dUI84);
    }

    public void mTWLV() {
        this.uTIfLNK0.zPJpxWz(sgXstV().getTotalDuration(), this.yxejkub);
        if (this.uYRSwDm != null) {
            oyaOvpOs(false).start();
            this.uYRSwDm.resume();
        }
        this.uYRSwDm = null;
    }

    public final Animator myMyVU() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.eLbhX59K.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.U080F.q1ORKN(this.eLbhX59K));
        return valueAnimatorOfFloat;
    }

    public final Animator n84TFkA9(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 50L : 42L);
        valueAnimatorOfFloat.setStartDelay(z10 ? 250L : 0L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.AXWzg4r.eszJ2B0a(z10, dkax3h0.MY3jR.eszJ2B0a));
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.U080F.ivfTYNl(this.zPJpxWz));
        return valueAnimatorOfFloat;
    }

    public final AnimatorSet nyeBEo(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.uYRSwDm == null) {
            animatorSet.playTogether(rtsRj(z10), oyaOvpOs(z10));
        }
        animatorSet.playTogether(egsKh(z10), z3luKc(z10), n84TFkA9(z10), sMxPLer(z10), fk0tr(z10), mK94T(z10), rJCQt16(z10), eTQUrp(z10), ceTXybVl(z10));
        animatorSet.addListener(new RFQ3AA8(z10));
        return animatorSet;
    }

    public final AnimatorSet oyaOvpOs(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        q1ORKN(animatorSet);
        zPJpxWz(animatorSet);
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(com.google.android.material.internal.AXWzg4r.eszJ2B0a(z10, dkax3h0.MY3jR.aXYSYCVY));
        return animatorSet;
    }

    public final void q1ORKN(AnimatorSet animatorSet) {
        ImageButton imageButtonZDWsfFRp = PGzD6265.zDWsfFRp(this.osx7Pl0E);
        if (imageButtonZDWsfFRp == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(jdF33N(imageButtonZDWsfFRp), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.U080F.qLLw0g(imageButtonZDWsfFRp));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(gA0EO(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.U080F.q1ORKN(imageButtonZDWsfFRp));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
    }

    public final void qLLw0g(AnimatorSet animatorSet) {
        ImageButton imageButtonZDWsfFRp = PGzD6265.zDWsfFRp(this.osx7Pl0E);
        if (imageButtonZDWsfFRp == null) {
            return;
        }
        Drawable drawableRJCQt16 = kvnq9ju.MY3jR.rJCQt16(imageButtonZDWsfFRp.getDrawable());
        if (!this.eszJ2B0a.mTWLV()) {
            sVizei(drawableRJCQt16);
        } else {
            uTIfLNK0(animatorSet, drawableRJCQt16);
            uYRSwDm(animatorSet, drawableRJCQt16);
        }
    }

    public final Animator rJCQt16(boolean z10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(com.google.android.material.internal.AXWzg4r.eszJ2B0a(z10, dkax3h0.MY3jR.aXYSYCVY));
        if (this.eszJ2B0a.jAM6dcNA()) {
            valueAnimatorOfFloat.addUpdateListener(new com.google.android.material.internal.W7Cnq5(PGzD6265.eszJ2B0a(this.dUI84), PGzD6265.eszJ2B0a(this.osx7Pl0E)));
        }
        return valueAnimatorOfFloat;
    }

    public void rrOpSI(SearchBar searchBar) {
        this.yxejkub = searchBar;
    }

    public final AnimatorSet rtsRj(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        qLLw0g(animatorSet);
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(com.google.android.material.internal.AXWzg4r.eszJ2B0a(z10, dkax3h0.MY3jR.aXYSYCVY));
        return animatorSet;
    }

    public final Animator sMxPLer(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(bsO5Vo(z10), eImdmIyv(z10), c1pvtY(z10));
        return animatorSet;
    }

    public final void sVizei(Drawable drawable) {
        if (drawable instanceof c97kw.AAnYcst) {
            ((c97kw.AAnYcst) drawable).setProgress(1.0f);
        }
        if (drawable instanceof com.google.android.material.internal.XbU7b) {
            ((com.google.android.material.internal.XbU7b) drawable).eszJ2B0a(1.0f);
        }
    }

    public AnimatorSet sgXstV() {
        return this.yxejkub != null ? bzHsCEa() : jNLC3lHE();
    }

    public final void uTIfLNK0(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof c97kw.AAnYcst) {
            final c97kw.AAnYcst aAnYcst = (c97kw.AAnYcst) drawable;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.O5Z56VT6
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    aAnYcst.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
    }

    public final void uYRSwDm(AnimatorSet animatorSet, Drawable drawable) {
        if (drawable instanceof com.google.android.material.internal.XbU7b) {
            final com.google.android.material.internal.XbU7b xbU7b = (com.google.android.material.internal.XbU7b) drawable;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.JmXmcSi
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    xbU7b.eszJ2B0a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
    }

    public final void wZvYQ() {
        if (this.eszJ2B0a.yxejkub()) {
            final SearchView searchView = this.eszJ2B0a;
            Objects.requireNonNull(searchView);
            searchView.postDelayed(new Runnable() { // from class: com.google.android.material.search.Jg4Z0Io9
                @Override // java.lang.Runnable
                public final void run() {
                    searchView.bsO5Vo();
                }
            }, 150L);
        }
        this.eLbhX59K.setVisibility(4);
        this.eLbhX59K.post(new Runnable() { // from class: com.google.android.material.search.XR9Xco
            @Override // java.lang.Runnable
            public final void run() {
                LksRT6.eszJ2B0a(this.njNibPNp);
            }
        });
    }

    public final int wtGiK9b(View view) {
        int iEszJ2B0a = androidx.core.view.XR9Xco.eszJ2B0a((ViewGroup.MarginLayoutParams) view.getLayoutParams());
        return ZKBAd.yxejkub(this.yxejkub) ? this.yxejkub.getLeft() - iEszJ2B0a : (this.yxejkub.getRight() - this.eszJ2B0a.getWidth()) + iEszJ2B0a;
    }

    public androidx.activity.AAnYcst ydGaB1bU() {
        return this.uTIfLNK0.eLbhX59K();
    }

    public void yiLiUsMh() {
        if (this.yxejkub != null) {
            kOOHmYh();
        } else {
            wZvYQ();
        }
    }

    public void yxejkub() {
        this.uTIfLNK0.dUI84(this.yxejkub);
        AnimatorSet animatorSet = this.uYRSwDm;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        this.uYRSwDm = null;
    }

    public final Animator z3luKc(boolean z10) {
        Rect rectUTIfLNK0 = this.uTIfLNK0.uTIfLNK0();
        Rect rectQ1ORKN = this.uTIfLNK0.q1ORKN();
        if (rectUTIfLNK0 == null) {
            rectUTIfLNK0 = ZKBAd.eLbhX59K(this.eszJ2B0a);
        }
        if (rectQ1ORKN == null) {
            rectQ1ORKN = ZKBAd.aXYSYCVY(this.eLbhX59K, this.yxejkub);
        }
        final Rect rect = new Rect(rectQ1ORKN);
        final float cornerSize = this.yxejkub.getCornerSize();
        final float fMax = Math.max(this.eLbhX59K.getCornerRadius(), this.uTIfLNK0.qLLw0g());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new com.google.android.material.internal.O5Z56VT6(rect), rectQ1ORKN, rectUTIfLNK0);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.search.NUIvmoc
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LksRT6.aXYSYCVY(this.eszJ2B0a, cornerSize, fMax, rect, valueAnimator);
            }
        });
        valueAnimatorOfObject.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfObject.setInterpolator(com.google.android.material.internal.AXWzg4r.eszJ2B0a(z10, dkax3h0.MY3jR.aXYSYCVY));
        return valueAnimatorOfObject;
    }

    public final void zPJpxWz(AnimatorSet animatorSet) {
        ActionMenuView actionMenuViewEszJ2B0a = PGzD6265.eszJ2B0a(this.osx7Pl0E);
        if (actionMenuViewEszJ2B0a == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(wtGiK9b(actionMenuViewEszJ2B0a), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(com.google.android.material.internal.U080F.qLLw0g(actionMenuViewEszJ2B0a));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(gA0EO(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(com.google.android.material.internal.U080F.q1ORKN(actionMenuViewEszJ2B0a));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
    }
}
