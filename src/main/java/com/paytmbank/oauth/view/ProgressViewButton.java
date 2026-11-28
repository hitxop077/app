package com.paytmbank.oauth.view;

import Ac.HicDZW;
import C8.AAnYcst;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.oauth.utils.OAuthUtils;
import com.paytmbank.oauth.view.ProgressViewButton;
import fc6oya3h.RFQ3AA8;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p498q8.Bv3FS;
import p498q8.GU39Hcg;
import p498q8.LNd998w;
import p498q8.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001aJ\u0019\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0018\u0010'\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R#\u0010.\u001a\n )*\u0004\u0018\u00010(0(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R#\u00103\u001a\n )*\u0004\u0018\u00010/0/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u00102R#\u00108\u001a\n )*\u0004\u0018\u000104048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010+\u001a\u0004\b6\u00107R#\u0010;\u001a\n )*\u0004\u0018\u000104048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010+\u001a\u0004\b:\u00107R#\u0010>\u001a\n )*\u0004\u0018\u000104048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010+\u001a\u0004\b=\u00107R#\u0010A\u001a\n )*\u0004\u0018\u000104048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010+\u001a\u0004\b@\u00107R#\u0010F\u001a\n )*\u0004\u0018\u00010B0B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010+\u001a\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/paytmbank/oauth/view/ProgressViewButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "setUpUi", "(Landroid/util/AttributeSet;)V", "", "isShowImage", "jAM6dcNA", "(Z)V", "", "text", "setButtonText", "(Ljava/lang/String;)V", "color", "setTextColor", "(I)V", "zPJpxWz", "()V", "qLLw0g", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "njNibPNp", "Z", "isProgressShowing", "vo5p9AUA", "showImage", "gmzPK", "Landroid/view/View$OnClickListener;", "clickListener", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "zYD7SXW6", "Lkotlin/Lazy;", "getImgLeft", "()Landroid/widget/ImageView;", "imgLeft", "Landroidx/appcompat/widget/AppCompatTextView;", "xINpNt2d", "getLblProceed", "()Landroidx/appcompat/widget/AppCompatTextView;", "lblProceed", "Landroid/view/View;", "fdmP9GD", "getViewProceedClick", "()Landroid/view/View;", "viewProceedClick", "vskcqLTQ", "getProgressGroup", "progressGroup", "pz7TsV", "getProceedClickGroup", "proceedClickGroup", "dNE3s", "getProgressBgView", "progressBgView", "Lcom/airbnb/lottie/LottieAnimationView;", "i2VlO", "getLoader", "()Lcom/airbnb/lottie/LottieAnimationView;", "loader", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProgressViewButton extends ConstraintLayout {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy progressBgView;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy viewProceedClick;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public View.OnClickListener clickListener;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy loader;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isProgressShowing;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy proceedClickGroup;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean showImage;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy progressGroup;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy lblProceed;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy imgLeft;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressViewButton(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ImageView getImgLeft() {
        return (ImageView) this.imgLeft.getValue();
    }

    private final AppCompatTextView getLblProceed() {
        return (AppCompatTextView) this.lblProceed.getValue();
    }

    private final LottieAnimationView getLoader() {
        return (LottieAnimationView) this.loader.getValue();
    }

    private final View getProceedClickGroup() {
        return (View) this.proceedClickGroup.getValue();
    }

    private final View getProgressBgView() {
        return (View) this.progressBgView.getValue();
    }

    private final View getProgressGroup() {
        return (View) this.progressGroup.getValue();
    }

    private final View getViewProceedClick() {
        return (View) this.viewProceedClick.getValue();
    }

    public static final View mTWLV(ProgressViewButton progressViewButton) {
        return progressViewButton.findViewById(W7Cnq5.progressBgView);
    }

    public static final ImageView q1ORKN(ProgressViewButton progressViewButton) {
        return (ImageView) progressViewButton.findViewById(W7Cnq5.imgLeft);
    }

    public static final View rJCQt16(ProgressViewButton progressViewButton) {
        return progressViewButton.findViewById(W7Cnq5.progressGroup);
    }

    public static final View rtsRj(ProgressViewButton progressViewButton) {
        return progressViewButton.findViewById(W7Cnq5.viewProceedClick);
    }

    public static final void setOnClickListener$lambda$14(ProgressViewButton progressViewButton, View view) {
        View.OnClickListener onClickListener;
        if (progressViewButton.isProgressShowing || (onClickListener = progressViewButton.clickListener) == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    private final void setUpUi(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        View progressBgView;
        AppCompatTextView lblProceed;
        View progressBgView2;
        View viewProceedClick;
        AppCompatTextView lblProceed2;
        ImageView imgLeft;
        if (attrs != null) {
            try {
                typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, Bv3FS.ProgressViewButton);
            } catch (ArrayIndexOutOfBoundsException e10) {
                HicDZW.zDWsfFRp(e10);
                typedArrayObtainStyledAttributes = null;
            }
            Drawable drawable = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getDrawable(Bv3FS.ProgressViewButton_btnImage) : null;
            String string = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getString(Bv3FS.ProgressViewButton_btnText) : null;
            Drawable drawable2 = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getDrawable(Bv3FS.ProgressViewButton_btnBg) : null;
            Drawable drawable3 = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getDrawable(Bv3FS.ProgressViewButton_progressBg) : null;
            Integer numValueOf = typedArrayObtainStyledAttributes != null ? Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(Bv3FS.ProgressViewButton_btnHeight, 0)) : null;
            Integer numValueOf2 = typedArrayObtainStyledAttributes != null ? Integer.valueOf(typedArrayObtainStyledAttributes.getColor(Bv3FS.ProgressViewButton_btnTextColor, RFQ3AA8.eLbhX59K(getContext(), LNd998w.white))) : null;
            boolean z10 = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getBoolean(Bv3FS.ProgressViewButton_showImage, true) : false;
            this.showImage = z10;
            jAM6dcNA(z10);
            if (drawable != null && (imgLeft = getImgLeft()) != null) {
                imgLeft.setImageDrawable(drawable);
            }
            if (string != null && (lblProceed2 = getLblProceed()) != null) {
                lblProceed2.setText(string);
            }
            if (drawable2 != null && (viewProceedClick = getViewProceedClick()) != null) {
                viewProceedClick.setBackground(drawable2);
            }
            if (drawable3 != null && (progressBgView2 = getProgressBgView()) != null) {
                progressBgView2.setBackground(drawable3);
            }
            if (numValueOf2 != null && (lblProceed = getLblProceed()) != null) {
                lblProceed.setTextColor(numValueOf2.intValue());
            }
            if (drawable3 != null && (progressBgView = getProgressBgView()) != null) {
                progressBgView.setBackground(drawable3);
            }
            if (numValueOf == null || numValueOf.intValue() != 0) {
                View viewProceedClick2 = getViewProceedClick();
                if (viewProceedClick2 != null && (layoutParams2 = viewProceedClick2.getLayoutParams()) != null) {
                    layoutParams2.height = numValueOf != null ? numValueOf.intValue() : 0;
                }
                View viewProceedClick3 = getViewProceedClick();
                if (viewProceedClick3 != null) {
                    viewProceedClick3.requestLayout();
                }
                View progressBgView3 = getProgressBgView();
                if (progressBgView3 != null && (layoutParams = progressBgView3.getLayoutParams()) != null) {
                    layoutParams.height = numValueOf != null ? numValueOf.intValue() : 0;
                }
                View progressBgView4 = getProgressBgView();
                if (progressBgView4 != null) {
                    progressBgView4.requestLayout();
                }
            }
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    public static final AppCompatTextView uTIfLNK0(ProgressViewButton progressViewButton) {
        return (AppCompatTextView) progressViewButton.findViewById(W7Cnq5.lblProceed);
    }

    public static final LottieAnimationView uYRSwDm(ProgressViewButton progressViewButton) {
        return (LottieAnimationView) progressViewButton.findViewById(W7Cnq5.loader);
    }

    public static final View yxejkub(ProgressViewButton progressViewButton) {
        return progressViewButton.findViewById(W7Cnq5.proceedClickGroup);
    }

    public final void jAM6dcNA(boolean isShowImage) {
        ImageView imgLeft = getImgLeft();
        if (imgLeft != null) {
            imgLeft.setVisibility(isShowImage ? 0 : 8);
        }
    }

    public final void qLLw0g() {
        getProgressGroup().setVisibility(8);
        ImageView imgLeft = getImgLeft();
        if (imgLeft != null) {
            imgLeft.setVisibility(this.showImage ? 0 : 8);
        }
        getProceedClickGroup().setVisibility(0);
        OAuthUtils.uTIfLNK0(getLoader());
        this.isProgressShowing = false;
    }

    public final void setButtonText(String text) {
        AppCompatTextView lblProceed;
        if (text == null || (lblProceed = getLblProceed()) == null) {
            return;
        }
        lblProceed.setText(text);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l10) {
        this.clickListener = l10;
        super.setOnClickListener(new View.OnClickListener() { // from class: D8.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProgressViewButton.setOnClickListener$lambda$14(this.njNibPNp, view);
            }
        });
    }

    public final void setTextColor(int color) {
        AppCompatTextView lblProceed = getLblProceed();
        if (lblProceed != null) {
            lblProceed.setTextColor(color);
        }
    }

    public final void zPJpxWz() {
        getProceedClickGroup().setVisibility(8);
        ImageView imgLeft = getImgLeft();
        if (imgLeft != null) {
            imgLeft.setVisibility(8);
        }
        getProgressGroup().setVisibility(0);
        OAuthUtils.q1ORKN(getLoader());
        this.isProgressShowing = true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressViewButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressViewButton(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressViewButton(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.showImage = true;
        this.imgLeft = LazyKt.lazy(new Function0() { // from class: D8.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProgressViewButton.q1ORKN(this.njNibPNp);
            }
        });
        this.lblProceed = LazyKt.lazy(new Function0() { // from class: D8.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProgressViewButton.uTIfLNK0(this.njNibPNp);
            }
        });
        this.viewProceedClick = LazyKt.lazy(new Function0() { // from class: D8.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProgressViewButton.rtsRj(this.njNibPNp);
            }
        });
        this.progressGroup = LazyKt.lazy(new Function0() { // from class: D8.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProgressViewButton.rJCQt16(this.njNibPNp);
            }
        });
        this.proceedClickGroup = LazyKt.lazy(new Function0() { // from class: D8.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProgressViewButton.yxejkub(this.njNibPNp);
            }
        });
        this.progressBgView = LazyKt.lazy(new Function0() { // from class: D8.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProgressViewButton.mTWLV(this.njNibPNp);
            }
        });
        this.loader = LazyKt.lazy(new Function0() { // from class: D8.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProgressViewButton.uYRSwDm(this.njNibPNp);
            }
        });
        View viewOsx7Pl0E = AAnYcst.osx7Pl0E(this, GU39Hcg.layout_progress_button, context);
        viewOsx7Pl0E.setId(View.generateViewId());
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        addView(viewOsx7Pl0E);
        rfq3aa8.mTWLV(this);
        AAnYcst.dUI84(rfq3aa8, viewOsx7Pl0E, this);
        setUpUi(attributeSet);
    }

    public /* synthetic */ ProgressViewButton(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }
}
