package net.one97.paytm.common.widgets;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class ExpandableLayout extends RelativeLayout {
    public Animation fdmP9GD;
    public Integer gmzPK;
    public Boolean njNibPNp;
    public Boolean vo5p9AUA;
    public FrameLayout xINpNt2d;
    public FrameLayout zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends Animation {
        public final /* synthetic */ View njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public AAnYcst(View view, int i10) {
            this.njNibPNp = view;
            this.vo5p9AUA = i10;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            if (f10 == 1.0f) {
                ExpandableLayout.this.vo5p9AUA = Boolean.TRUE;
            }
            this.njNibPNp.getLayoutParams().height = f10 == 1.0f ? -2 : (int) (this.vo5p9AUA * f10);
            this.njNibPNp.requestLayout();
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {

        /* JADX INFO: renamed from: net.one97.paytm.common.widgets.ExpandableLayout$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC1608MY3jR implements Runnable {
            public RunnableC1608MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ExpandableLayout.this.njNibPNp = Boolean.FALSE;
            }
        }

        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ExpandableLayout.this.njNibPNp.booleanValue()) {
                return;
            }
            if (ExpandableLayout.this.zYD7SXW6.getVisibility() == 0) {
                ExpandableLayout expandableLayout = ExpandableLayout.this;
                expandableLayout.oZ7qYn(expandableLayout.zYD7SXW6);
            } else {
                ExpandableLayout expandableLayout2 = ExpandableLayout.this;
                expandableLayout2.rjljd6i(expandableLayout2.zYD7SXW6);
            }
            ExpandableLayout.this.njNibPNp = Boolean.TRUE;
            new Handler().postDelayed(new RunnableC1608MY3jR(), ExpandableLayout.this.gmzPK.intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends Animation {
        public final /* synthetic */ View njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public RFQ3AA8(View view, int i10) {
            this.njNibPNp = view;
            this.vo5p9AUA = i10;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            if (f10 == 1.0f) {
                this.njNibPNp.setVisibility(8);
                ExpandableLayout.this.vo5p9AUA = Boolean.FALSE;
            } else {
                ViewGroup.LayoutParams layoutParams = this.njNibPNp.getLayoutParams();
                int i10 = this.vo5p9AUA;
                layoutParams.height = i10 - ((int) (i10 * f10));
                this.njNibPNp.requestLayout();
            }
        }

        @Override // android.view.animation.Animation
        public boolean willChangeBounds() {
            return true;
        }
    }

    public ExpandableLayout(Context context) {
        super(context);
        Boolean bool = Boolean.FALSE;
        this.njNibPNp = bool;
        this.vo5p9AUA = bool;
    }

    public FrameLayout getContentLayout() {
        return this.zYD7SXW6;
    }

    public FrameLayout getHeaderLayout() {
        return this.xINpNt2d;
    }

    public final void oZ7qYn(View view) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(view, view.getMeasuredHeight());
        this.fdmP9GD = rfq3aa8;
        rfq3aa8.setDuration(this.gmzPK.intValue());
        view.startAnimation(this.fdmP9GD);
    }

    public final void rjljd6i(View view) {
        view.measure(-1, -2);
        int measuredHeight = view.getMeasuredHeight();
        view.getLayoutParams().height = 0;
        view.setVisibility(0);
        AAnYcst aAnYcst = new AAnYcst(view, measuredHeight);
        this.fdmP9GD = aAnYcst;
        aAnYcst.setDuration(this.gmzPK.intValue());
        view.startAnimation(this.fdmP9GD);
    }

    public void setAnimationRunning(boolean z10) {
        this.njNibPNp = Boolean.valueOf(z10);
    }

    @Override // android.view.ViewGroup
    public void setLayoutAnimationListener(Animation.AnimationListener animationListener) {
        this.fdmP9GD.setAnimationListener(animationListener);
    }

    public final void zPJpxWz(Context context, AttributeSet attributeSet) {
        View viewInflate = View.inflate(context, AXWzg4r.view_expandable, this);
        this.xINpNt2d = (FrameLayout) viewInflate.findViewById(NUIvmoc.view_expandable_headerlayout);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Jg4Z0Io9.ExpandableLayout);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(Jg4Z0Io9.ExpandableLayout_el_headerLayout, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(Jg4Z0Io9.ExpandableLayout_el_contentLayout, -1);
        this.zYD7SXW6 = (FrameLayout) viewInflate.findViewById(NUIvmoc.view_expandable_contentLayout);
        if (resourceId == -1 || resourceId2 == -1) {
            throw new IllegalArgumentException("HeaderLayout and ContentLayout cannot be null!");
        }
        if (isInEditMode()) {
            return;
        }
        this.gmzPK = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(Jg4Z0Io9.ExpandableLayout_el_duration, getContext().getResources().getInteger(R.integer.config_shortAnimTime)));
        View viewInflate2 = View.inflate(context, resourceId, null);
        viewInflate2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        this.xINpNt2d.addView(viewInflate2);
        View viewInflate3 = View.inflate(context, resourceId2, null);
        viewInflate3.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.zYD7SXW6.addView(viewInflate3);
        this.zYD7SXW6.setVisibility(8);
        this.xINpNt2d.setOnClickListener(new MY3jR());
        typedArrayObtainStyledAttributes.recycle();
    }

    public ExpandableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Boolean bool = Boolean.FALSE;
        this.njNibPNp = bool;
        this.vo5p9AUA = bool;
        zPJpxWz(context, attributeSet);
    }

    public ExpandableLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Boolean bool = Boolean.FALSE;
        this.njNibPNp = bool;
        this.vo5p9AUA = bool;
        zPJpxWz(context, attributeSet);
    }
}
