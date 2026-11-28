package com.paytmbank.walletnew.p2b.view.CustomView;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.W4ATocO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/paytmbank/walletnew/p2b/view/CustomView/P2bShimmerAnimationLayout;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "", "eszJ2B0a", "()V", "aXYSYCVY", "Landroid/view/View;", "njNibPNp", "Landroid/view/View;", "shimmer", "Landroid/view/animation/Animation;", "vo5p9AUA", "Landroid/view/animation/Animation;", "shimmerAnimation", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class P2bShimmerAnimationLayout extends RelativeLayout {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public View shimmer;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Animation shimmerAnimation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P2bShimmerAnimationLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, lLImZ.xRn);
        LayoutInflater.from(context).inflate(UpCEL.p2b_shimmer_animation_layout, (ViewGroup) this, true);
        this.shimmerAnimation = AnimationUtils.loadAnimation(context, W4ATocO.p2b_shimmer_anim);
        this.shimmer = findViewById(IN53Wicu.shimmer);
        this.shimmerAnimation.setFillAfter(false);
    }

    public final void aXYSYCVY() {
        View view = this.shimmer;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.shimmer;
        if (view2 != null) {
            view2.clearAnimation();
        }
    }

    public final void eszJ2B0a() {
        View view = this.shimmer;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.shimmer;
        if (view2 != null) {
            view2.startAnimation(this.shimmerAnimation);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public P2bShimmerAnimationLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public P2bShimmerAnimationLayout(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
