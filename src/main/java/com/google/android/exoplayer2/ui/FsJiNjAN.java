package com.google.android.exoplayer2.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FsJiNjAN {
    public final View aXYSYCVY;
    public final ViewGroup dUI84;
    public final ViewGroup eLbhX59K;
    public boolean eTQUrp;
    public final StyledPlayerControlView eszJ2B0a;
    public final ViewGroup ivfTYNl;
    public final ValueAnimator jAM6dcNA;
    public final AnimatorSet mTWLV;
    public boolean nyeBEo;
    public final ViewGroup oZ7qYn;
    public final ViewGroup osx7Pl0E;
    public final AnimatorSet q1ORKN;
    public final View qLLw0g;
    public final ValueAnimator rJCQt16;
    public final ViewGroup rjljd6i;
    public final AnimatorSet uTIfLNK0;
    public final AnimatorSet uYRSwDm;
    public final AnimatorSet yxejkub;
    public final ViewGroup zDWsfFRp;
    public final View zPJpxWz;
    public final Runnable rtsRj = new Runnable() { // from class: com.google.android.exoplayer2.ui.EY5bX
        @Override // java.lang.Runnable
        public final void run() {
            this.njNibPNp.kOOHmYh();
        }
    };
    public final Runnable oyaOvpOs = new Runnable() { // from class: com.google.android.exoplayer2.ui.QChIE25g
        @Override // java.lang.Runnable
        public final void run() {
            this.njNibPNp.jdF33N();
        }
    };
    public final Runnable n84TFkA9 = new Runnable() { // from class: com.google.android.exoplayer2.ui.UvR31Td
        @Override // java.lang.Runnable
        public final void run() {
            this.njNibPNp.egsKh();
        }
    };
    public final Runnable bsO5Vo = new Runnable() { // from class: com.google.android.exoplayer2.ui.O0DWnU
        @Override // java.lang.Runnable
        public final void run() {
            this.njNibPNp.z3luKc();
        }
    };
    public final Runnable sMxPLer = new Runnable() { // from class: com.google.android.exoplayer2.ui.QLaNltKD
        @Override // java.lang.Runnable
        public final void run() {
            this.njNibPNp.gA0EO();
        }
    };
    public final View.OnLayoutChangeListener c1pvtY = new View.OnLayoutChangeListener() { // from class: com.google.android.exoplayer2.ui.YcaGN
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.njNibPNp.ydGaB1bU(view, i10, i11, i12, i13, i14, i15, i16, i17);
        }
    };
    public boolean wtGiK9b = true;
    public int mK94T = 0;
    public final List eImdmIyv = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends AnimatorListenerAdapter {
        public AAnYcst() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (FsJiNjAN.this.aXYSYCVY != null) {
                FsJiNjAN.this.aXYSYCVY.setVisibility(0);
            }
            if (FsJiNjAN.this.eLbhX59K != null) {
                FsJiNjAN.this.eLbhX59K.setVisibility(0);
            }
            if (FsJiNjAN.this.ivfTYNl != null) {
                FsJiNjAN.this.ivfTYNl.setVisibility(FsJiNjAN.this.eTQUrp ? 0 : 4);
            }
            if (!(FsJiNjAN.this.zPJpxWz instanceof DefaultTimeBar) || FsJiNjAN.this.eTQUrp) {
                return;
            }
            ((DefaultTimeBar) FsJiNjAN.this.zPJpxWz).jAM6dcNA(250L);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg extends AnimatorListenerAdapter {
        public GU39Hcg() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (FsJiNjAN.this.osx7Pl0E != null) {
                FsJiNjAN.this.osx7Pl0E.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (FsJiNjAN.this.oZ7qYn != null) {
                FsJiNjAN.this.oZ7qYn.setVisibility(0);
                FsJiNjAN.this.oZ7qYn.setTranslationX(FsJiNjAN.this.oZ7qYn.getWidth());
                FsJiNjAN.this.oZ7qYn.scrollTo(FsJiNjAN.this.oZ7qYn.getWidth(), 0);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW extends AnimatorListenerAdapter {
        public HicDZW() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (FsJiNjAN.this.oZ7qYn != null) {
                FsJiNjAN.this.oZ7qYn.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (FsJiNjAN.this.osx7Pl0E != null) {
                FsJiNjAN.this.osx7Pl0E.setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends AnimatorListenerAdapter {
        public final /* synthetic */ StyledPlayerControlView eszJ2B0a;

        public LNd998w(StyledPlayerControlView styledPlayerControlView) {
            this.eszJ2B0a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FsJiNjAN.this.gOqrBax(2);
            if (FsJiNjAN.this.nyeBEo) {
                this.eszJ2B0a.post(FsJiNjAN.this.rtsRj);
                FsJiNjAN.this.nyeBEo = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            FsJiNjAN.this.gOqrBax(3);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public MY3jR() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (FsJiNjAN.this.aXYSYCVY != null) {
                FsJiNjAN.this.aXYSYCVY.setVisibility(4);
            }
            if (FsJiNjAN.this.eLbhX59K != null) {
                FsJiNjAN.this.eLbhX59K.setVisibility(4);
            }
            if (FsJiNjAN.this.ivfTYNl != null) {
                FsJiNjAN.this.ivfTYNl.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(FsJiNjAN.this.zPJpxWz instanceof DefaultTimeBar) || FsJiNjAN.this.eTQUrp) {
                return;
            }
            ((DefaultTimeBar) FsJiNjAN.this.zPJpxWz).dUI84(250L);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends AnimatorListenerAdapter {
        public final /* synthetic */ StyledPlayerControlView eszJ2B0a;

        public N1vNRFSd(StyledPlayerControlView styledPlayerControlView) {
            this.eszJ2B0a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FsJiNjAN.this.gOqrBax(2);
            if (FsJiNjAN.this.nyeBEo) {
                this.eszJ2B0a.post(FsJiNjAN.this.rtsRj);
                FsJiNjAN.this.nyeBEo = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            FsJiNjAN.this.gOqrBax(3);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends AnimatorListenerAdapter {
        public final /* synthetic */ StyledPlayerControlView eszJ2B0a;

        public RFQ3AA8(StyledPlayerControlView styledPlayerControlView) {
            this.eszJ2B0a = styledPlayerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FsJiNjAN.this.gOqrBax(1);
            if (FsJiNjAN.this.nyeBEo) {
                this.eszJ2B0a.post(FsJiNjAN.this.rtsRj);
                FsJiNjAN.this.nyeBEo = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            FsJiNjAN.this.gOqrBax(3);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 extends AnimatorListenerAdapter {
        public W7Cnq5() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FsJiNjAN.this.gOqrBax(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            FsJiNjAN.this.gOqrBax(4);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends AnimatorListenerAdapter {
        public XbU7b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FsJiNjAN.this.gOqrBax(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            FsJiNjAN.this.gOqrBax(4);
        }
    }

    public FsJiNjAN(StyledPlayerControlView styledPlayerControlView) {
        this.eszJ2B0a = styledPlayerControlView;
        this.aXYSYCVY = styledPlayerControlView.findViewById(U080F.exo_controls_background);
        this.eLbhX59K = (ViewGroup) styledPlayerControlView.findViewById(U080F.exo_center_controls);
        this.ivfTYNl = (ViewGroup) styledPlayerControlView.findViewById(U080F.exo_minimal_controls);
        ViewGroup viewGroup = (ViewGroup) styledPlayerControlView.findViewById(U080F.exo_bottom_bar);
        this.zDWsfFRp = viewGroup;
        this.rjljd6i = (ViewGroup) styledPlayerControlView.findViewById(U080F.exo_time);
        View viewFindViewById = styledPlayerControlView.findViewById(U080F.exo_progress);
        this.zPJpxWz = viewFindViewById;
        this.osx7Pl0E = (ViewGroup) styledPlayerControlView.findViewById(U080F.exo_basic_controls);
        this.dUI84 = (ViewGroup) styledPlayerControlView.findViewById(U080F.exo_extra_controls);
        this.oZ7qYn = (ViewGroup) styledPlayerControlView.findViewById(U080F.exo_extra_controls_scroll_view);
        View viewFindViewById2 = styledPlayerControlView.findViewById(U080F.exo_overflow_show);
        this.qLLw0g = viewFindViewById2;
        View viewFindViewById3 = styledPlayerControlView.findViewById(U080F.exo_overflow_hide);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.CWlPQz9u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.fIz14cTt(view);
                }
            });
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.exoplayer2.ui.CWlPQz9u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.fIz14cTt(view);
                }
            });
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.BgOcqi
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FsJiNjAN.zDWsfFRp(this.eszJ2B0a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new MY3jR());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.Qq2TyU2J
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FsJiNjAN.dUI84(this.eszJ2B0a, valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addListener(new AAnYcst());
        Resources resources = styledPlayerControlView.getResources();
        int i10 = Bv3FS.exo_styled_bottom_bar_height;
        float dimension = resources.getDimension(i10) - resources.getDimension(Bv3FS.exo_styled_progress_bar_height);
        float dimension2 = resources.getDimension(i10);
        AnimatorSet animatorSet = new AnimatorSet();
        this.q1ORKN = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new RFQ3AA8(styledPlayerControlView));
        animatorSet.play(valueAnimatorOfFloat).with(d3penA(0.0f, dimension, viewFindViewById)).with(d3penA(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.uTIfLNK0 = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new LNd998w(styledPlayerControlView));
        animatorSet2.play(d3penA(dimension, dimension2, viewFindViewById)).with(d3penA(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.uYRSwDm = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new N1vNRFSd(styledPlayerControlView));
        animatorSet3.play(valueAnimatorOfFloat).with(d3penA(0.0f, dimension2, viewFindViewById)).with(d3penA(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.yxejkub = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new XbU7b());
        animatorSet4.play(valueAnimatorOfFloat2).with(d3penA(dimension, 0.0f, viewFindViewById)).with(d3penA(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.mTWLV = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new W7Cnq5());
        animatorSet5.play(valueAnimatorOfFloat2).with(d3penA(dimension2, 0.0f, viewFindViewById)).with(d3penA(dimension2, 0.0f, viewGroup));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.rJCQt16 = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.I1KGSb0S
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FsJiNjAN.aXYSYCVY(this.eszJ2B0a, valueAnimator);
            }
        });
        valueAnimatorOfFloat3.addListener(new GU39Hcg());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.jAM6dcNA = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.exoplayer2.ui.UjGBKKw
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FsJiNjAN.uTIfLNK0(this.eszJ2B0a, valueAnimator);
            }
        });
        valueAnimatorOfFloat4.addListener(new HicDZW());
    }

    public static /* synthetic */ void aXYSYCVY(FsJiNjAN fsJiNjAN, ValueAnimator valueAnimator) {
        fsJiNjAN.getClass();
        fsJiNjAN.eImdmIyv(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static ObjectAnimator d3penA(float f10, float f11, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f10, f11);
    }

    public static /* synthetic */ void dUI84(FsJiNjAN fsJiNjAN, ValueAnimator valueAnimator) {
        fsJiNjAN.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = fsJiNjAN.aXYSYCVY;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = fsJiNjAN.eLbhX59K;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = fsJiNjAN.ivfTYNl;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    public static int mK94T(View view) {
        if (view == null) {
            return 0;
        }
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return height;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return height + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public static int nyeBEo(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return width + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    public static /* synthetic */ void uTIfLNK0(FsJiNjAN fsJiNjAN, ValueAnimator valueAnimator) {
        fsJiNjAN.getClass();
        fsJiNjAN.eImdmIyv(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void zDWsfFRp(FsJiNjAN fsJiNjAN, ValueAnimator valueAnimator) {
        fsJiNjAN.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = fsJiNjAN.aXYSYCVY;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = fsJiNjAN.eLbhX59K;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = fsJiNjAN.ivfTYNl;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
    }

    public final void aNB31q() {
        int i10;
        if (this.osx7Pl0E == null || this.dUI84 == null) {
            return;
        }
        int width = (this.eszJ2B0a.getWidth() - this.eszJ2B0a.getPaddingLeft()) - this.eszJ2B0a.getPaddingRight();
        while (true) {
            if (this.dUI84.getChildCount() <= 1) {
                break;
            }
            int childCount = this.dUI84.getChildCount() - 2;
            View childAt = this.dUI84.getChildAt(childCount);
            this.dUI84.removeViewAt(childCount);
            this.osx7Pl0E.addView(childAt, 0);
        }
        View view = this.qLLw0g;
        if (view != null) {
            view.setVisibility(8);
        }
        int iNyeBEo = nyeBEo(this.rjljd6i);
        int childCount2 = this.osx7Pl0E.getChildCount() - 1;
        for (int i11 = 0; i11 < childCount2; i11++) {
            iNyeBEo += nyeBEo(this.osx7Pl0E.getChildAt(i11));
        }
        if (iNyeBEo <= width) {
            ViewGroup viewGroup = this.oZ7qYn;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.jAM6dcNA.isStarted()) {
                return;
            }
            this.rJCQt16.cancel();
            this.jAM6dcNA.start();
            return;
        }
        View view2 = this.qLLw0g;
        if (view2 != null) {
            view2.setVisibility(0);
            iNyeBEo += nyeBEo(this.qLLw0g);
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = this.osx7Pl0E.getChildAt(i12);
            iNyeBEo -= nyeBEo(childAt2);
            arrayList.add(childAt2);
            if (iNyeBEo <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.osx7Pl0E.removeViews(0, arrayList.size());
        for (i10 = 0; i10 < arrayList.size(); i10++) {
            this.dUI84.addView((View) arrayList.get(i10), this.dUI84.getChildCount() - 1);
        }
    }

    public final boolean akPTh9t() {
        int width = (this.eszJ2B0a.getWidth() - this.eszJ2B0a.getPaddingLeft()) - this.eszJ2B0a.getPaddingRight();
        int height = (this.eszJ2B0a.getHeight() - this.eszJ2B0a.getPaddingBottom()) - this.eszJ2B0a.getPaddingTop();
        int iNyeBEo = nyeBEo(this.eLbhX59K);
        ViewGroup viewGroup = this.eLbhX59K;
        int paddingLeft = iNyeBEo - (viewGroup != null ? viewGroup.getPaddingLeft() + this.eLbhX59K.getPaddingRight() : 0);
        int iMK94T = mK94T(this.eLbhX59K);
        ViewGroup viewGroup2 = this.eLbhX59K;
        return width <= Math.max(paddingLeft, nyeBEo(this.rjljd6i) + nyeBEo(this.qLLw0g)) || height <= (iMK94T - (viewGroup2 != null ? viewGroup2.getPaddingTop() + this.eLbhX59K.getPaddingBottom() : 0)) + (mK94T(this.zDWsfFRp) * 2);
    }

    public final boolean bzHsCEa(View view) {
        int id2 = view.getId();
        return id2 == U080F.exo_bottom_bar || id2 == U080F.exo_prev || id2 == U080F.exo_next || id2 == U080F.exo_rew || id2 == U080F.exo_rew_with_amount || id2 == U080F.exo_ffwd || id2 == U080F.exo_ffwd_with_amount;
    }

    public boolean ceTXybVl() {
        return this.mK94T == 0 && this.eszJ2B0a.oFBLnx7();
    }

    public final void eImdmIyv(float f10) {
        ViewGroup viewGroup = this.oZ7qYn;
        if (viewGroup != null) {
            this.oZ7qYn.setTranslationX((int) (viewGroup.getWidth() * (1.0f - f10)));
        }
        ViewGroup viewGroup2 = this.rjljd6i;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f10);
        }
        ViewGroup viewGroup3 = this.osx7Pl0E;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f10);
        }
    }

    public boolean eTQUrp(View view) {
        return view != null && this.eImdmIyv.contains(view);
    }

    public final void egsKh() {
        this.uTIfLNK0.start();
    }

    public void f4bPf() {
        this.eszJ2B0a.addOnLayoutChangeListener(this.c1pvtY);
    }

    public final void fIz14cTt(View view) {
        rrOpSI();
        if (view.getId() == U080F.exo_overflow_show) {
            this.rJCQt16.start();
        } else if (view.getId() == U080F.exo_overflow_hide) {
            this.jAM6dcNA.start();
        }
    }

    public void fk0tr() {
        int i10 = this.mK94T;
        if (i10 == 3 || i10 == 2) {
            return;
        }
        m7KrVcu();
        gA0EO();
    }

    public final void gA0EO() {
        gOqrBax(2);
    }

    public final void gOqrBax(int i10) {
        int i11 = this.mK94T;
        this.mK94T = i10;
        if (i10 == 2) {
            this.eszJ2B0a.setVisibility(8);
        } else if (i11 == 2) {
            this.eszJ2B0a.setVisibility(0);
        }
        if (i11 != i10) {
            this.eszJ2B0a.gbFHS2();
        }
    }

    public void hOK23P5(boolean z10) {
        this.wtGiK9b = z10;
    }

    public void jNLC3lHE() {
        if (!this.eszJ2B0a.oFBLnx7()) {
            this.eszJ2B0a.setVisibility(0);
            this.eszJ2B0a.zgyCN88q();
            this.eszJ2B0a.ajI4U();
        }
        kOOHmYh();
    }

    public final void jdF33N() {
        this.uYRSwDm.start();
    }

    public final void kOOHmYh() {
        if (!this.wtGiK9b) {
            gOqrBax(0);
            rrOpSI();
            return;
        }
        int i10 = this.mK94T;
        if (i10 == 1) {
            this.yxejkub.start();
        } else if (i10 == 2) {
            this.mTWLV.start();
        } else if (i10 == 3) {
            this.nyeBEo = true;
        } else if (i10 == 4) {
            return;
        }
        rrOpSI();
    }

    public void m7KrVcu() {
        this.eszJ2B0a.removeCallbacks(this.sMxPLer);
        this.eszJ2B0a.removeCallbacks(this.oyaOvpOs);
        this.eszJ2B0a.removeCallbacks(this.bsO5Vo);
        this.eszJ2B0a.removeCallbacks(this.n84TFkA9);
    }

    public void myMyVU() {
        this.eszJ2B0a.removeOnLayoutChangeListener(this.c1pvtY);
    }

    public void rrOpSI() {
        if (this.mK94T == 3) {
            return;
        }
        m7KrVcu();
        int showTimeoutMs = this.eszJ2B0a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.wtGiK9b) {
                sVizei(this.sMxPLer, showTimeoutMs);
            } else if (this.mK94T == 1) {
                sVizei(this.n84TFkA9, 2000L);
            } else {
                sVizei(this.bsO5Vo, showTimeoutMs);
            }
        }
    }

    public final void sVizei(Runnable runnable, long j10) {
        if (j10 >= 0) {
            this.eszJ2B0a.postDelayed(runnable, j10);
        }
    }

    public void sgXstV(boolean z10, int i10, int i11, int i12, int i13) {
        View view = this.aXYSYCVY;
        if (view != null) {
            view.layout(0, 0, i12 - i10, i13 - i11);
        }
    }

    public final void wZvYQ() {
        ViewGroup viewGroup = this.ivfTYNl;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.eTQUrp ? 0 : 4);
        }
        View view = this.zPJpxWz;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int dimensionPixelSize = this.eszJ2B0a.getResources().getDimensionPixelSize(Bv3FS.exo_styled_progress_margin_bottom);
            if (this.eTQUrp) {
                dimensionPixelSize = 0;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize;
            this.zPJpxWz.setLayoutParams(marginLayoutParams);
            View view2 = this.zPJpxWz;
            if (view2 instanceof DefaultTimeBar) {
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view2;
                if (this.eTQUrp) {
                    defaultTimeBar.oZ7qYn(true);
                } else {
                    int i10 = this.mK94T;
                    if (i10 == 1) {
                        defaultTimeBar.oZ7qYn(false);
                    } else if (i10 != 3) {
                        defaultTimeBar.rJCQt16();
                    }
                }
            }
        }
        for (View view3 : this.eImdmIyv) {
            view3.setVisibility((this.eTQUrp && bzHsCEa(view3)) ? 4 : 0);
        }
    }

    public void wtGiK9b() {
        int i10 = this.mK94T;
        if (i10 == 3 || i10 == 2) {
            return;
        }
        m7KrVcu();
        if (!this.wtGiK9b) {
            gA0EO();
        } else if (this.mK94T == 1) {
            egsKh();
        } else {
            jdF33N();
        }
    }

    public final void ydGaB1bU(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        boolean zAkPTh9t = akPTh9t();
        if (this.eTQUrp != zAkPTh9t) {
            this.eTQUrp = zAkPTh9t;
            view.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.AfGFIA
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.wZvYQ();
                }
            });
        }
        boolean z10 = i12 - i10 != i16 - i14;
        if (this.eTQUrp || !z10) {
            return;
        }
        view.post(new Runnable() { // from class: com.google.android.exoplayer2.ui.RNKsLmd
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.aNB31q();
            }
        });
    }

    public void yiLiUsMh(View view, boolean z10) {
        if (view == null) {
            return;
        }
        if (!z10) {
            view.setVisibility(8);
            this.eImdmIyv.remove(view);
            return;
        }
        if (this.eTQUrp && bzHsCEa(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        this.eImdmIyv.add(view);
    }

    public final void z3luKc() {
        this.q1ORKN.start();
        sVizei(this.n84TFkA9, 2000L);
    }
}
