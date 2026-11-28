package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.IMpOqqn;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.AttachedBehavior {
    public final com.google.android.material.floatingactionbutton.AAnYcst aunfN;
    public final com.google.android.material.floatingactionbutton.AAnYcst c7YX1WU9;
    public int egwiL;
    public ColorStateList gWHlGdCk;
    public final zsk6x03x.MY3jR gzG2nSGx;
    public int hPPIn;
    public int iAc5tE;
    public final int jac3rpKK;
    public final int jjhZYMmG;
    public final com.google.android.material.floatingactionbutton.AAnYcst lxTJQA;
    public int mmRtg;
    public int nhkrxQ;
    public boolean rNBr2J6;
    public final CoordinatorLayout.Behavior tEbMphw;
    public boolean tsE7SX;
    public final com.google.android.material.floatingactionbutton.AAnYcst unpHX;
    public boolean vzUOf;
    public static final int xDFeab8G = g13xi.Bv3FS.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon;
    public static final Property kTQyJgB = new XbU7b(Float.class, p497q7.SFMiYa.WIDTH);
    public static final Property qfNLGfG = new W7Cnq5(Float.class, "height");
    public static final Property iKLSkMU1 = new GU39Hcg(Float.class, "paddingStart");
    public static final Property pl7gz = new HicDZW(Float.class, "paddingEnd");

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements SFMiYa {
        public AAnYcst() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public ViewGroup.LayoutParams eszJ2B0a() {
            return new ViewGroup.LayoutParams(-2, -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getHeight() {
            return ExtendedFloatingActionButton.this.getMeasuredHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.hPPIn;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.egwiL;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getWidth() {
            return (ExtendedFloatingActionButton.this.getMeasuredWidth() - (ExtendedFloatingActionButton.this.getCollapsedPadding() * 2)) + ExtendedFloatingActionButton.this.egwiL + ExtendedFloatingActionButton.this.hPPIn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class Bv3FS {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg extends Property {
        public GU39Hcg(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            B7egvu.gGesuy64(view, f10.intValue(), view.getPaddingTop(), B7egvu.jdF33N(view), view.getPaddingBottom());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(B7egvu.gA0EO(view));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW extends Property {
        public HicDZW(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            B7egvu.gGesuy64(view, B7egvu.gA0EO(view), view.getPaddingTop(), f10.intValue(), view.getPaddingBottom());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(B7egvu.jdF33N(view));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements SFMiYa {
        public final /* synthetic */ SFMiYa aXYSYCVY;
        public final /* synthetic */ SFMiYa eszJ2B0a;

        public LNd998w(SFMiYa sFMiYa, SFMiYa sFMiYa2) {
            this.eszJ2B0a = sFMiYa;
            this.aXYSYCVY = sFMiYa2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public ViewGroup.LayoutParams eszJ2B0a() {
            return new ViewGroup.LayoutParams(ExtendedFloatingActionButton.this.mmRtg == 0 ? -2 : ExtendedFloatingActionButton.this.mmRtg, ExtendedFloatingActionButton.this.iAc5tE != 0 ? ExtendedFloatingActionButton.this.iAc5tE : -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getHeight() {
            if (ExtendedFloatingActionButton.this.iAc5tE == -1) {
                return this.eszJ2B0a.getHeight();
            }
            return (ExtendedFloatingActionButton.this.iAc5tE == 0 || ExtendedFloatingActionButton.this.iAc5tE == -2) ? this.aXYSYCVY.getHeight() : ExtendedFloatingActionButton.this.iAc5tE;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.hPPIn;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.egwiL;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getWidth() {
            if (ExtendedFloatingActionButton.this.mmRtg == -1) {
                return this.eszJ2B0a.getWidth();
            }
            return (ExtendedFloatingActionButton.this.mmRtg == 0 || ExtendedFloatingActionButton.this.mmRtg == -2) ? this.aXYSYCVY.getWidth() : ExtendedFloatingActionButton.this.mmRtg;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements SFMiYa {
        public MY3jR() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public ViewGroup.LayoutParams eszJ2B0a() {
            return new ViewGroup.LayoutParams(getWidth(), getHeight());
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getHeight() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getWidth() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends AnimatorListenerAdapter {
        public final /* synthetic */ com.google.android.material.floatingactionbutton.AAnYcst aXYSYCVY;
        public boolean eszJ2B0a;

        public N1vNRFSd(com.google.android.material.floatingactionbutton.AAnYcst aAnYcst, Bv3FS bv3FS) {
            this.aXYSYCVY = aAnYcst;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.eszJ2B0a = true;
            this.aXYSYCVY.rjljd6i();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.aXYSYCVY.eszJ2B0a();
            if (this.eszJ2B0a) {
                return;
            }
            this.aXYSYCVY.osx7Pl0E(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.aXYSYCVY.onAnimationStart(animator);
            this.eszJ2B0a = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements SFMiYa {
        public final /* synthetic */ SFMiYa eszJ2B0a;

        public RFQ3AA8(SFMiYa sFMiYa) {
            this.eszJ2B0a = sFMiYa;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public ViewGroup.LayoutParams eszJ2B0a() {
            return new ViewGroup.LayoutParams(-1, ExtendedFloatingActionButton.this.iAc5tE == 0 ? -2 : ExtendedFloatingActionButton.this.iAc5tE);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getHeight() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (ExtendedFloatingActionButton.this.iAc5tE != -1) {
                return (ExtendedFloatingActionButton.this.iAc5tE == 0 || ExtendedFloatingActionButton.this.iAc5tE == -2) ? this.eszJ2B0a.getHeight() : ExtendedFloatingActionButton.this.iAc5tE;
            }
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.eszJ2B0a.getHeight();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || layoutParams.height != -2) {
                return (view.getHeight() - ((!(ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) == null) ? 0 : marginLayoutParams.topMargin + marginLayoutParams.bottomMargin)) - (view.getPaddingTop() + view.getPaddingBottom());
            }
            return this.eszJ2B0a.getHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.hPPIn;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.egwiL;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.SFMiYa
        public int getWidth() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.eszJ2B0a.getWidth();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || layoutParams.width != -2) {
                return (view.getWidth() - ((!(ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) == null) ? 0 : marginLayoutParams.leftMargin + marginLayoutParams.rightMargin)) - (view.getPaddingLeft() + view.getPaddingRight());
            }
            return this.eszJ2B0a.getWidth();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface SFMiYa {
        ViewGroup.LayoutParams eszJ2B0a();

        int getHeight();

        int getPaddingEnd();

        int getPaddingStart();

        int getWidth();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 extends Property {
        public W7Cnq5(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            view.getLayoutParams().height = f10.intValue();
            view.requestLayout();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends Property {
        public XbU7b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            view.getLayoutParams().width = f10.intValue();
            view.requestLayout();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }
    }

    public ExtendedFloatingActionButton(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c1pvtY() {
        if (getVisibility() == 0) {
            return this.nhkrxQ == 1;
        }
        return this.nhkrxQ != 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean eImdmIyv() {
        if (getVisibility() != 0) {
            return this.nhkrxQ == 2;
        }
        return this.nhkrxQ != 1;
    }

    public final void eTQUrp() {
        this.gWHlGdCk = getTextColors();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    public CoordinatorLayout.Behavior<ExtendedFloatingActionButton> getBehavior() {
        return this.tEbMphw;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i10 = this.jac3rpKK;
        return i10 < 0 ? (Math.min(B7egvu.gA0EO(this), B7egvu.jdF33N(this)) * 2) + getIconSize() : i10;
    }

    public dkax3h0.GU39Hcg getExtendMotionSpec() {
        return this.lxTJQA.aXYSYCVY();
    }

    public dkax3h0.GU39Hcg getHideMotionSpec() {
        return this.unpHX.aXYSYCVY();
    }

    public dkax3h0.GU39Hcg getShowMotionSpec() {
        return this.c7YX1WU9.aXYSYCVY();
    }

    public dkax3h0.GU39Hcg getShrinkMotionSpec() {
        return this.aunfN.aXYSYCVY();
    }

    public final void mK94T(int i10, Bv3FS bv3FS) {
        com.google.android.material.floatingactionbutton.AAnYcst aAnYcst;
        if (i10 == 0) {
            aAnYcst = this.c7YX1WU9;
        } else if (i10 == 1) {
            aAnYcst = this.unpHX;
        } else if (i10 == 2) {
            aAnYcst = this.aunfN;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("Unknown strategy type: " + i10);
            }
            aAnYcst = this.lxTJQA;
        }
        if (aAnYcst.eLbhX59K()) {
            return;
        }
        if (!nyeBEo()) {
            aAnYcst.dUI84();
            aAnYcst.osx7Pl0E(bv3FS);
            return;
        }
        if (i10 == 2) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                this.mmRtg = layoutParams.width;
                this.iAc5tE = layoutParams.height;
            } else {
                this.mmRtg = getWidth();
                this.iAc5tE = getHeight();
            }
        }
        measure(0, 0);
        AnimatorSet animatorSetIvfTYNl = aAnYcst.ivfTYNl();
        animatorSetIvfTYNl.addListener(new N1vNRFSd(aAnYcst, bv3FS));
        Iterator it2 = aAnYcst.zPJpxWz().iterator();
        while (it2.hasNext()) {
            animatorSetIvfTYNl.addListener((Animator.AnimatorListener) it2.next());
        }
        animatorSetIvfTYNl.start();
    }

    public final boolean nyeBEo() {
        return (B7egvu.yiLiUsMh(this) || (!eImdmIyv() && this.rNBr2J6)) && !isInEditMode();
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.vzUOf && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.vzUOf = false;
            this.aunfN.dUI84();
        }
    }

    public final SFMiYa sMxPLer(int i10) {
        AAnYcst aAnYcst = new AAnYcst();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(aAnYcst);
        LNd998w lNd998w = new LNd998w(rfq3aa8, aAnYcst);
        if (i10 != 1) {
            return i10 != 2 ? lNd998w : rfq3aa8;
        }
        return aAnYcst;
    }

    public void setAnimateShowBeforeLayout(boolean z10) {
        this.rNBr2J6 = z10;
    }

    public void setExtendMotionSpec(dkax3h0.GU39Hcg gU39Hcg) {
        this.lxTJQA.oZ7qYn(gU39Hcg);
    }

    public void setExtendMotionSpecResource(int i10) {
        setExtendMotionSpec(dkax3h0.GU39Hcg.zDWsfFRp(getContext(), i10));
    }

    public void setExtended(boolean z10) {
        if (this.vzUOf == z10) {
            return;
        }
        com.google.android.material.floatingactionbutton.AAnYcst aAnYcst = z10 ? this.lxTJQA : this.aunfN;
        if (aAnYcst.eLbhX59K()) {
            return;
        }
        aAnYcst.dUI84();
    }

    public void setHideMotionSpec(dkax3h0.GU39Hcg gU39Hcg) {
        this.unpHX.oZ7qYn(gU39Hcg);
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(dkax3h0.GU39Hcg.zDWsfFRp(getContext(), i10));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        if (!this.vzUOf || this.tsE7SX) {
            return;
        }
        this.egwiL = B7egvu.gA0EO(this);
        this.hPPIn = B7egvu.jdF33N(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
        if (!this.vzUOf || this.tsE7SX) {
            return;
        }
        this.egwiL = i10;
        this.hPPIn = i12;
    }

    public void setShowMotionSpec(dkax3h0.GU39Hcg gU39Hcg) {
        this.c7YX1WU9.oZ7qYn(gU39Hcg);
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(dkax3h0.GU39Hcg.zDWsfFRp(getContext(), i10));
    }

    public void setShrinkMotionSpec(dkax3h0.GU39Hcg gU39Hcg) {
        this.aunfN.oZ7qYn(gU39Hcg);
    }

    public void setShrinkMotionSpecResource(int i10) {
        setShrinkMotionSpec(dkax3h0.GU39Hcg.zDWsfFRp(getContext(), i10));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i10) {
        super.setTextColor(i10);
        eTQUrp();
    }

    public void wtGiK9b(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.extendedFloatingActionButtonStyle);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.Behavior<T> {
        public boolean gmzPK;
        public Rect njNibPNp;
        public boolean vo5p9AUA;

        public ExtendedFloatingActionButtonBehavior() {
            this.vo5p9AUA = false;
            this.gmzPK = true;
        }

        public static boolean eLbhX59K(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                return ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior() instanceof BottomSheetBehavior;
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, Rect rect) {
            return super.getInsetDodgeRect(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        public void dUI84(ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.mK94T(this.gmzPK ? 2 : 1, null);
        }

        public void eszJ2B0a(ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.mK94T(this.gmzPK ? 3 : 0, null);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, int i10) {
            List<View> dependencies = coordinatorLayout.getDependencies(extendedFloatingActionButton);
            int size = dependencies.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = dependencies.get(i11);
                if (!(view instanceof AppBarLayout)) {
                    if (eLbhX59K(view) && rjljd6i(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (oZ7qYn(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.onLayoutChild(extendedFloatingActionButton, i10);
            return true;
        }

        public final boolean oZ7qYn(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!osx7Pl0E(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.njNibPNp == null) {
                this.njNibPNp = new Rect();
            }
            Rect rect = this.njNibPNp;
            com.google.android.material.internal.LNd998w.eszJ2B0a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                dUI84(extendedFloatingActionButton);
                return true;
            }
            eszJ2B0a(extendedFloatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
            if (layoutParams.dodgeInsetEdges == 0) {
                layoutParams.dodgeInsetEdges = 80;
            }
        }

        public final boolean osx7Pl0E(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.vo5p9AUA || this.gmzPK) && ((CoordinatorLayout.LayoutParams) extendedFloatingActionButton.getLayoutParams()).getAnchorId() == view.getId();
        }

        public final boolean rjljd6i(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!osx7Pl0E(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                dUI84(extendedFloatingActionButton);
                return true;
            }
            eszJ2B0a(extendedFloatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                oZ7qYn(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            }
            if (!eLbhX59K(view)) {
                return false;
            }
            rjljd6i(view, extendedFloatingActionButton);
            return false;
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g13xi.VVpVRy.ExtendedFloatingActionButton_Behavior_Layout);
            this.vo5p9AUA = typedArrayObtainStyledAttributes.getBoolean(g13xi.VVpVRy.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoHide, false);
            this.gmzPK = typedArrayObtainStyledAttributes.getBoolean(g13xi.VVpVRy.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoShrink, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet, int i10) {
        int i11 = xDFeab8G;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.nhkrxQ = 0;
        zsk6x03x.MY3jR mY3jR = new zsk6x03x.MY3jR();
        this.gzG2nSGx = mY3jR;
        VVpVRy vVpVRy = new VVpVRy(mY3jR);
        this.c7YX1WU9 = vVpVRy;
        Lx1jI lx1jI = new Lx1jI(mY3jR);
        this.unpHX = lx1jI;
        this.vzUOf = true;
        this.tsE7SX = false;
        this.rNBr2J6 = false;
        Context context2 = getContext();
        this.tEbMphw = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, g13xi.VVpVRy.ExtendedFloatingActionButton, i10, i11, new int[0]);
        dkax3h0.GU39Hcg gU39HcgELbhX59K = dkax3h0.GU39Hcg.eLbhX59K(context2, typedArrayRjljd6i, g13xi.VVpVRy.ExtendedFloatingActionButton_showMotionSpec);
        dkax3h0.GU39Hcg gU39HcgELbhX59K2 = dkax3h0.GU39Hcg.eLbhX59K(context2, typedArrayRjljd6i, g13xi.VVpVRy.ExtendedFloatingActionButton_hideMotionSpec);
        dkax3h0.GU39Hcg gU39HcgELbhX59K3 = dkax3h0.GU39Hcg.eLbhX59K(context2, typedArrayRjljd6i, g13xi.VVpVRy.ExtendedFloatingActionButton_extendMotionSpec);
        dkax3h0.GU39Hcg gU39HcgELbhX59K4 = dkax3h0.GU39Hcg.eLbhX59K(context2, typedArrayRjljd6i, g13xi.VVpVRy.ExtendedFloatingActionButton_shrinkMotionSpec);
        this.jac3rpKK = typedArrayRjljd6i.getDimensionPixelSize(g13xi.VVpVRy.ExtendedFloatingActionButton_collapsedSize, -1);
        int i12 = typedArrayRjljd6i.getInt(g13xi.VVpVRy.ExtendedFloatingActionButton_extendStrategy, 1);
        this.jjhZYMmG = i12;
        this.egwiL = B7egvu.gA0EO(this);
        this.hPPIn = B7egvu.jdF33N(this);
        zsk6x03x.MY3jR mY3jR2 = new zsk6x03x.MY3jR();
        JQAVH jqavh = new JQAVH(mY3jR2, sMxPLer(i12), true);
        this.lxTJQA = jqavh;
        JQAVH jqavh2 = new JQAVH(mY3jR2, new MY3jR(), false);
        this.aunfN = jqavh2;
        vVpVRy.oZ7qYn(gU39HcgELbhX59K);
        lx1jI.oZ7qYn(gU39HcgELbhX59K2);
        jqavh.oZ7qYn(gU39HcgELbhX59K3);
        jqavh2.oZ7qYn(gU39HcgELbhX59K4);
        typedArrayRjljd6i.recycle();
        setShapeAppearanceModel(q2br1ibc.SFMiYa.dUI84(context2, attributeSet, i10, i11, q2br1ibc.SFMiYa.uTIfLNK0).uTIfLNK0());
        eTQUrp();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        eTQUrp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH extends zsk6x03x.AAnYcst {
        public final SFMiYa dUI84;
        public final boolean oZ7qYn;

        public JQAVH(zsk6x03x.MY3jR mY3jR, SFMiYa sFMiYa, boolean z10) {
            super(ExtendedFloatingActionButton.this, mY3jR);
            this.dUI84 = sFMiYa;
            this.oZ7qYn = z10;
        }

        @Override // com.google.android.material.floatingactionbutton.AAnYcst
        public void dUI84() {
            ExtendedFloatingActionButton.this.vzUOf = this.oZ7qYn;
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            if (!this.oZ7qYn) {
                ExtendedFloatingActionButton.this.mmRtg = layoutParams.width;
                ExtendedFloatingActionButton.this.iAc5tE = layoutParams.height;
            }
            layoutParams.width = this.dUI84.eszJ2B0a().width;
            layoutParams.height = this.dUI84.eszJ2B0a().height;
            B7egvu.gGesuy64(ExtendedFloatingActionButton.this, this.dUI84.getPaddingStart(), ExtendedFloatingActionButton.this.getPaddingTop(), this.dUI84.getPaddingEnd(), ExtendedFloatingActionButton.this.getPaddingBottom());
            ExtendedFloatingActionButton.this.requestLayout();
        }

        @Override // com.google.android.material.floatingactionbutton.AAnYcst
        public boolean eLbhX59K() {
            return this.oZ7qYn == ExtendedFloatingActionButton.this.vzUOf || ExtendedFloatingActionButton.this.getIcon() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }

        @Override // zsk6x03x.AAnYcst, com.google.android.material.floatingactionbutton.AAnYcst
        public void eszJ2B0a() {
            super.eszJ2B0a();
            ExtendedFloatingActionButton.this.tsE7SX = false;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = this.dUI84.eszJ2B0a().width;
            layoutParams.height = this.dUI84.eszJ2B0a().height;
        }

        @Override // zsk6x03x.AAnYcst, com.google.android.material.floatingactionbutton.AAnYcst
        public AnimatorSet ivfTYNl() {
            dkax3h0.GU39Hcg gU39HcgUTIfLNK0 = uTIfLNK0();
            if (gU39HcgUTIfLNK0.zPJpxWz(p497q7.SFMiYa.WIDTH)) {
                PropertyValuesHolder[] propertyValuesHolderArrDUI84 = gU39HcgUTIfLNK0.dUI84(p497q7.SFMiYa.WIDTH);
                propertyValuesHolderArrDUI84[0].setFloatValues(ExtendedFloatingActionButton.this.getWidth(), this.dUI84.getWidth());
                gU39HcgUTIfLNK0.q1ORKN(p497q7.SFMiYa.WIDTH, propertyValuesHolderArrDUI84);
            }
            if (gU39HcgUTIfLNK0.zPJpxWz("height")) {
                PropertyValuesHolder[] propertyValuesHolderArrDUI85 = gU39HcgUTIfLNK0.dUI84("height");
                propertyValuesHolderArrDUI85[0].setFloatValues(ExtendedFloatingActionButton.this.getHeight(), this.dUI84.getHeight());
                gU39HcgUTIfLNK0.q1ORKN("height", propertyValuesHolderArrDUI85);
            }
            if (gU39HcgUTIfLNK0.zPJpxWz("paddingStart")) {
                PropertyValuesHolder[] propertyValuesHolderArrDUI86 = gU39HcgUTIfLNK0.dUI84("paddingStart");
                propertyValuesHolderArrDUI86[0].setFloatValues(B7egvu.gA0EO(ExtendedFloatingActionButton.this), this.dUI84.getPaddingStart());
                gU39HcgUTIfLNK0.q1ORKN("paddingStart", propertyValuesHolderArrDUI86);
            }
            if (gU39HcgUTIfLNK0.zPJpxWz("paddingEnd")) {
                PropertyValuesHolder[] propertyValuesHolderArrDUI87 = gU39HcgUTIfLNK0.dUI84("paddingEnd");
                propertyValuesHolderArrDUI87[0].setFloatValues(B7egvu.jdF33N(ExtendedFloatingActionButton.this), this.dUI84.getPaddingEnd());
                gU39HcgUTIfLNK0.q1ORKN("paddingEnd", propertyValuesHolderArrDUI87);
            }
            if (gU39HcgUTIfLNK0.zPJpxWz("labelOpacity")) {
                PropertyValuesHolder[] propertyValuesHolderArrDUI88 = gU39HcgUTIfLNK0.dUI84("labelOpacity");
                boolean z10 = this.oZ7qYn;
                propertyValuesHolderArrDUI88[0].setFloatValues(z10 ? 0.0f : 1.0f, z10 ? 1.0f : 0.0f);
                gU39HcgUTIfLNK0.q1ORKN("labelOpacity", propertyValuesHolderArrDUI88);
            }
            return super.q1ORKN(gU39HcgUTIfLNK0);
        }

        @Override // zsk6x03x.AAnYcst, com.google.android.material.floatingactionbutton.AAnYcst
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.vzUOf = this.oZ7qYn;
            ExtendedFloatingActionButton.this.tsE7SX = true;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(true);
        }

        @Override // com.google.android.material.floatingactionbutton.AAnYcst
        public int zDWsfFRp() {
            return this.oZ7qYn ? g13xi.AAnYcst.mtrl_extended_fab_change_size_expand_motion_spec : g13xi.AAnYcst.mtrl_extended_fab_change_size_collapse_motion_spec;
        }

        @Override // com.google.android.material.floatingactionbutton.AAnYcst
        public void osx7Pl0E(Bv3FS bv3FS) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI extends zsk6x03x.AAnYcst {
        public boolean dUI84;

        public Lx1jI(zsk6x03x.MY3jR mY3jR) {
            super(ExtendedFloatingActionButton.this, mY3jR);
        }

        @Override // com.google.android.material.floatingactionbutton.AAnYcst
        public void dUI84() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.AAnYcst
        public boolean eLbhX59K() {
            return ExtendedFloatingActionButton.this.c1pvtY();
        }

        @Override // zsk6x03x.AAnYcst, com.google.android.material.floatingactionbutton.AAnYcst
        public void eszJ2B0a() {
            super.eszJ2B0a();
            ExtendedFloatingActionButton.this.nhkrxQ = 0;
            if (this.dUI84) {
                return;
            }
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // zsk6x03x.AAnYcst, com.google.android.material.floatingactionbutton.AAnYcst
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.dUI84 = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.nhkrxQ = 1;
        }

        @Override // zsk6x03x.AAnYcst, com.google.android.material.floatingactionbutton.AAnYcst
        public void rjljd6i() {
            super.rjljd6i();
            this.dUI84 = true;
        }

        @Override // com.google.android.material.floatingactionbutton.AAnYcst
        public int zDWsfFRp() {
            return g13xi.AAnYcst.mtrl_extended_fab_hide_motion_spec;
        }

        @Override // com.google.android.material.floatingactionbutton.AAnYcst
        public void osx7Pl0E(Bv3FS bv3FS) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VVpVRy extends zsk6x03x.AAnYcst {
        public VVpVRy(zsk6x03x.MY3jR mY3jR) {
            super(ExtendedFloatingActionButton.this, mY3jR);
        }

        @Override // com.google.android.material.floatingactionbutton.AAnYcst
        public void dUI84() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.AAnYcst
        public boolean eLbhX59K() {
            return ExtendedFloatingActionButton.this.eImdmIyv();
        }

        @Override // zsk6x03x.AAnYcst, com.google.android.material.floatingactionbutton.AAnYcst
        public void eszJ2B0a() {
            super.eszJ2B0a();
            ExtendedFloatingActionButton.this.nhkrxQ = 0;
        }

        @Override // zsk6x03x.AAnYcst, com.google.android.material.floatingactionbutton.AAnYcst
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.nhkrxQ = 2;
        }

        @Override // com.google.android.material.floatingactionbutton.AAnYcst
        public int zDWsfFRp() {
            return g13xi.AAnYcst.mtrl_extended_fab_show_motion_spec;
        }

        @Override // com.google.android.material.floatingactionbutton.AAnYcst
        public void osx7Pl0E(Bv3FS bv3FS) {
        }
    }
}
