package net.one97.paytm.oauth.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.utils.ZKBAd;
import net.one97.paytm.oauth.view.WhiteProgressViewButton;
import p385mg.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0018\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0018\u0010 \u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lnet/one97/paytm/oauth/view/WhiteProgressViewButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "setUpUi", "(Landroid/util/AttributeSet;)V", "", "text", "setButtonText", "(Ljava/lang/String;)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "", "njNibPNp", "Z", "isProgressShowing", "()Z", "setProgressShowing", "(Z)V", "vo5p9AUA", "showImage", "gmzPK", "Landroid/view/View$OnClickListener;", "clickListener", "Lmg/AXWzg4r;", "zYD7SXW6", "Lmg/AXWzg4r;", "binding", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WhiteProgressViewButton extends ConstraintLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public View.OnClickListener clickListener;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isProgressShowing;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean showImage;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public AXWzg4r binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WhiteProgressViewButton(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void qLLw0g(WhiteProgressViewButton whiteProgressViewButton, View view) {
        View.OnClickListener onClickListener;
        if (whiteProgressViewButton.isProgressShowing || (onClickListener = whiteProgressViewButton.clickListener) == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    private final void setUpUi(AttributeSet attrs) {
        View view;
        View view2;
        ViewGroup.LayoutParams layoutParams;
        View view3;
        View view4;
        ViewGroup.LayoutParams layoutParams2;
        AXWzg4r aXWzg4r;
        View view5;
        AXWzg4r aXWzg4r2;
        View view6;
        AXWzg4r aXWzg4r3;
        View view7;
        AXWzg4r aXWzg4r4;
        AppCompatTextView appCompatTextView;
        AXWzg4r aXWzg4r5;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, p261ig.AXWzg4r.ProgressViewButton);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(p261ig.AXWzg4r.ProgressViewButton_btnImage);
            String string = typedArrayObtainStyledAttributes.getString(p261ig.AXWzg4r.ProgressViewButton_btnText);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(p261ig.AXWzg4r.ProgressViewButton_btnBg);
            Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(p261ig.AXWzg4r.ProgressViewButton_progressBg);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(p261ig.AXWzg4r.ProgressViewButton_btnHeight, 0);
            boolean z10 = typedArrayObtainStyledAttributes.getBoolean(p261ig.AXWzg4r.ProgressViewButton_showImage, true);
            this.showImage = z10;
            AXWzg4r aXWzg4r6 = this.binding;
            if (aXWzg4r6 != null && (appCompatImageView2 = aXWzg4r6.vo5p9AUA) != null) {
                appCompatImageView2.setVisibility(z10 ? 0 : 8);
            }
            if (drawable != null && (aXWzg4r5 = this.binding) != null && (appCompatImageView = aXWzg4r5.vo5p9AUA) != null) {
                appCompatImageView.setImageDrawable(drawable);
            }
            if (string != null && (aXWzg4r4 = this.binding) != null && (appCompatTextView = aXWzg4r4.gmzPK) != null) {
                appCompatTextView.setText(string);
            }
            if (drawable2 != null && (aXWzg4r3 = this.binding) != null && (view7 = aXWzg4r3.pz7TsV) != null) {
                view7.setBackground(drawable2);
            }
            if (drawable3 != null && (aXWzg4r2 = this.binding) != null && (view6 = aXWzg4r2.fdmP9GD) != null) {
                view6.setBackground(drawable3);
            }
            if (drawable3 != null && (aXWzg4r = this.binding) != null && (view5 = aXWzg4r.fdmP9GD) != null) {
                view5.setBackground(drawable3);
            }
            if (dimensionPixelSize != 0) {
                AXWzg4r aXWzg4r7 = this.binding;
                if (aXWzg4r7 != null && (view4 = aXWzg4r7.pz7TsV) != null && (layoutParams2 = view4.getLayoutParams()) != null) {
                    layoutParams2.height = dimensionPixelSize;
                }
                AXWzg4r aXWzg4r8 = this.binding;
                if (aXWzg4r8 != null && (view3 = aXWzg4r8.pz7TsV) != null) {
                    view3.requestLayout();
                }
                AXWzg4r aXWzg4r9 = this.binding;
                if (aXWzg4r9 != null && (view2 = aXWzg4r9.fdmP9GD) != null && (layoutParams = view2.getLayoutParams()) != null) {
                    layoutParams.height = dimensionPixelSize;
                }
                AXWzg4r aXWzg4r10 = this.binding;
                if (aXWzg4r10 != null && (view = aXWzg4r10.fdmP9GD) != null) {
                    view.requestLayout();
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setButtonText(String text) {
        AXWzg4r aXWzg4r;
        AppCompatTextView appCompatTextView;
        if (text == null || (aXWzg4r = this.binding) == null || (appCompatTextView = aXWzg4r.gmzPK) == null) {
            return;
        }
        appCompatTextView.setText(text);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l10) {
        this.clickListener = l10;
        super.setOnClickListener(new View.OnClickListener() { // from class: Ag.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WhiteProgressViewButton.qLLw0g(this.njNibPNp, view);
            }
        });
    }

    public final void setProgressShowing(boolean z10) {
        this.isProgressShowing = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WhiteProgressViewButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ WhiteProgressViewButton(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WhiteProgressViewButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.showImage = true;
        AXWzg4r aXWzg4rELbhX59K = AXWzg4r.eLbhX59K(LayoutInflater.from(context));
        this.binding = aXWzg4rELbhX59K;
        ConstraintLayout root = aXWzg4rELbhX59K != null ? aXWzg4rELbhX59K.getRoot() : null;
        if (root != null) {
            root.setId(View.generateViewId());
        }
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        addView(root);
        rfq3aa8.mTWLV(this);
        if (root != null) {
            ZKBAd.eLbhX59K(rfq3aa8, root, this);
        }
        setUpUi(attributeSet);
    }
}
