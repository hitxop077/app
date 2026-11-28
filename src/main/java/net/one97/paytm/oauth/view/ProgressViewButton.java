package net.one97.paytm.oauth.view;

import Ac.HicDZW;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.ZKBAd;
import net.one97.paytm.oauth.view.ProgressViewButton;
import p261ig.AXWzg4r;
import p261ig.VVpVRy;
import p385mg.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010\u001eJ\u0019\u0010\"\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#R\"\u0010)\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u0011R\u0016\u0010+\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010%R\u0018\u0010.\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lnet/one97/paytm/oauth/view/ProgressViewButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "setUpUi", "(Landroid/util/AttributeSet;)V", "", "isShowImage", "yxejkub", "(Z)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setDrawableBg", "(Landroid/graphics/drawable/Drawable;)V", "", "text", "setButtonText", "(Ljava/lang/String;)V", "color", "setTextColor", "(I)V", "qLLw0g", "()V", "q1ORKN", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "njNibPNp", "Z", "uTIfLNK0", "()Z", "setProgressShowing", "isProgressShowing", "vo5p9AUA", "showImage", "gmzPK", "Landroid/view/View$OnClickListener;", "clickListener", "Lmg/O5Z56VT6;", "zYD7SXW6", "Lmg/O5Z56VT6;", "binding", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProgressViewButton extends ConstraintLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public View.OnClickListener clickListener;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isProgressShowing;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean showImage;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public O5Z56VT6 binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressViewButton(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setUpUi(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes;
        View view;
        View view2;
        ViewGroup.LayoutParams layoutParams;
        View view3;
        View view4;
        ViewGroup.LayoutParams layoutParams2;
        O5Z56VT6 o5z56vt6;
        View view5;
        O5Z56VT6 o5z56vt7;
        AppCompatTextView appCompatTextView;
        O5Z56VT6 o5z56vt8;
        View view6;
        O5Z56VT6 o5z56vt9;
        View view7;
        O5Z56VT6 o5z56vt10;
        AppCompatTextView appCompatTextView2;
        O5Z56VT6 o5z56vt11;
        ImageView imageView;
        if (attrs != null) {
            try {
                typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AXWzg4r.ProgressViewButton);
            } catch (ArrayIndexOutOfBoundsException e10) {
                HicDZW.zDWsfFRp(e10);
                typedArrayObtainStyledAttributes = null;
            }
            Drawable drawable = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getDrawable(AXWzg4r.ProgressViewButton_btnImage) : null;
            String string = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getString(AXWzg4r.ProgressViewButton_btnText) : null;
            Drawable drawable2 = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getDrawable(AXWzg4r.ProgressViewButton_btnBg) : null;
            Drawable drawable3 = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getDrawable(AXWzg4r.ProgressViewButton_progressBg) : null;
            Integer numValueOf = typedArrayObtainStyledAttributes != null ? Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(AXWzg4r.ProgressViewButton_btnHeight, 0)) : null;
            Integer numValueOf2 = typedArrayObtainStyledAttributes != null ? Integer.valueOf(typedArrayObtainStyledAttributes.getColor(AXWzg4r.ProgressViewButton_btnTextColor, RFQ3AA8.eLbhX59K(getContext(), VVpVRy.white))) : null;
            boolean z10 = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getBoolean(AXWzg4r.ProgressViewButton_showImage, true) : false;
            this.showImage = z10;
            yxejkub(z10);
            if (drawable != null && (o5z56vt11 = this.binding) != null && (imageView = o5z56vt11.vo5p9AUA) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (string != null && (o5z56vt10 = this.binding) != null && (appCompatTextView2 = o5z56vt10.gmzPK) != null) {
                appCompatTextView2.setText(string);
            }
            if (drawable2 != null && (o5z56vt9 = this.binding) != null && (view7 = o5z56vt9.pz7TsV) != null) {
                view7.setBackground(drawable2);
            }
            if (drawable3 != null && (o5z56vt8 = this.binding) != null && (view6 = o5z56vt8.fdmP9GD) != null) {
                view6.setBackground(drawable3);
            }
            if (numValueOf2 != null && (o5z56vt7 = this.binding) != null && (appCompatTextView = o5z56vt7.gmzPK) != null) {
                appCompatTextView.setTextColor(numValueOf2.intValue());
            }
            if (drawable3 != null && (o5z56vt6 = this.binding) != null && (view5 = o5z56vt6.fdmP9GD) != null) {
                view5.setBackground(drawable3);
            }
            if (numValueOf == null || numValueOf.intValue() != 0) {
                O5Z56VT6 o5z56vt12 = this.binding;
                if (o5z56vt12 != null && (view4 = o5z56vt12.pz7TsV) != null && (layoutParams2 = view4.getLayoutParams()) != null) {
                    layoutParams2.height = numValueOf != null ? numValueOf.intValue() : 0;
                }
                O5Z56VT6 o5z56vt13 = this.binding;
                if (o5z56vt13 != null && (view3 = o5z56vt13.pz7TsV) != null) {
                    view3.requestLayout();
                }
                O5Z56VT6 o5z56vt14 = this.binding;
                if (o5z56vt14 != null && (view2 = o5z56vt14.fdmP9GD) != null && (layoutParams = view2.getLayoutParams()) != null) {
                    layoutParams.height = numValueOf != null ? numValueOf.intValue() : 0;
                }
                O5Z56VT6 o5z56vt15 = this.binding;
                if (o5z56vt15 != null && (view = o5z56vt15.fdmP9GD) != null) {
                    view.requestLayout();
                }
            }
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    public static final void uYRSwDm(ProgressViewButton progressViewButton, View view) {
        View.OnClickListener onClickListener;
        if (progressViewButton.isProgressShowing || (onClickListener = progressViewButton.clickListener) == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    public final void q1ORKN() {
        Group group;
        ImageView imageView;
        Group group2;
        O5Z56VT6 o5z56vt6 = this.binding;
        if (o5z56vt6 != null && (group2 = o5z56vt6.vskcqLTQ) != null) {
            group2.setVisibility(8);
        }
        O5Z56VT6 o5z56vt7 = this.binding;
        if (o5z56vt7 != null && (imageView = o5z56vt7.vo5p9AUA) != null) {
            imageView.setVisibility(this.showImage ? 0 : 8);
        }
        O5Z56VT6 o5z56vt8 = this.binding;
        if (o5z56vt8 != null && (group = o5z56vt8.xINpNt2d) != null) {
            group.setVisibility(0);
        }
        O5Z56VT6 o5z56vt9 = this.binding;
        OAuthUtils.akPTh9t(o5z56vt9 != null ? o5z56vt9.zYD7SXW6 : null);
        this.isProgressShowing = false;
    }

    public final void qLLw0g() {
        Group group;
        ImageView imageView;
        Group group2;
        O5Z56VT6 o5z56vt6 = this.binding;
        if (o5z56vt6 != null && (group2 = o5z56vt6.xINpNt2d) != null) {
            group2.setVisibility(8);
        }
        O5Z56VT6 o5z56vt7 = this.binding;
        if (o5z56vt7 != null && (imageView = o5z56vt7.vo5p9AUA) != null) {
            imageView.setVisibility(8);
        }
        O5Z56VT6 o5z56vt8 = this.binding;
        if (o5z56vt8 != null && (group = o5z56vt8.vskcqLTQ) != null) {
            group.setVisibility(0);
        }
        O5Z56VT6 o5z56vt9 = this.binding;
        OAuthUtils.wZvYQ(o5z56vt9 != null ? o5z56vt9.zYD7SXW6 : null);
        this.isProgressShowing = true;
    }

    public final void setButtonText(String text) {
        O5Z56VT6 o5z56vt6;
        AppCompatTextView appCompatTextView;
        if (text == null || (o5z56vt6 = this.binding) == null || (appCompatTextView = o5z56vt6.gmzPK) == null) {
            return;
        }
        appCompatTextView.setText(text);
    }

    public final void setDrawableBg(Drawable drawable) {
        View view;
        O5Z56VT6 o5z56vt6 = this.binding;
        if (o5z56vt6 == null || (view = o5z56vt6.pz7TsV) == null) {
            return;
        }
        view.setBackground(drawable);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l10) {
        this.clickListener = l10;
        super.setOnClickListener(new View.OnClickListener() { // from class: Ag.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProgressViewButton.uYRSwDm(this.njNibPNp, view);
            }
        });
    }

    public final void setProgressShowing(boolean z10) {
        this.isProgressShowing = z10;
    }

    public final void setTextColor(int color) {
        AppCompatTextView appCompatTextView;
        O5Z56VT6 o5z56vt6 = this.binding;
        if (o5z56vt6 == null || (appCompatTextView = o5z56vt6.gmzPK) == null) {
            return;
        }
        appCompatTextView.setTextColor(color);
    }

    /* JADX INFO: renamed from: uTIfLNK0, reason: from getter */
    public final boolean getIsProgressShowing() {
        return this.isProgressShowing;
    }

    public final void yxejkub(boolean isShowImage) {
        ImageView imageView;
        O5Z56VT6 o5z56vt6 = this.binding;
        if (o5z56vt6 == null || (imageView = o5z56vt6.vo5p9AUA) == null) {
            return;
        }
        imageView.setVisibility(isShowImage ? 0 : 8);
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

    public /* synthetic */ ProgressViewButton(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressViewButton(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.showImage = true;
        O5Z56VT6 o5z56vt6ELbhX59K = O5Z56VT6.eLbhX59K(LayoutInflater.from(context));
        this.binding = o5z56vt6ELbhX59K;
        ConstraintLayout root = o5z56vt6ELbhX59K != null ? o5z56vt6ELbhX59K.getRoot() : null;
        if (root != null) {
            root.setId(View.generateViewId());
        }
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        addView(root);
        rfq3aa8.mTWLV(this);
        if (root != null) {
            ZKBAd.eLbhX59K(rfq3aa8, root, this);
        }
        setUpUi(attributeSet);
    }
}
