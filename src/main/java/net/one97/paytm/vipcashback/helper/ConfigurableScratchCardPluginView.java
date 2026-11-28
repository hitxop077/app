package net.one97.paytm.vipcashback.helper;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ!\u0010\u0013\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/vipcashback/helper/ConfigurableScratchCardPluginView;", "Lnet/one97/paytm/vipcashback/helper/ScratchCardPluginView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "kOOHmYh", "()V", "jNLC3lHE", "wZvYQ", "Landroid/view/View;", SFConstants.VIEW, "", "radiusDp", "iQPti", "(Landroid/view/View;F)V", "rCZ0V", "(F)V", "tEbMphw", "F", "bottomCornerRadiusDp", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfigurableScratchCardPluginView extends ScratchCardPluginView {

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public float bottomCornerRadiusDp;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConfigurableScratchCardPluginView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void iQPti(View view, float radiusDp) {
        float fOsx7Pl0E = p497q7.LNd998w.osx7Pl0E((int) radiusDp);
        if (view != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fOsx7Pl0E, fOsx7Pl0E, fOsx7Pl0E, fOsx7Pl0E});
            view.setBackground(gradientDrawable);
        }
        if (view != null) {
            view.setClipToOutline(true);
        }
    }

    @Override // net.one97.paytm.vipcashback.helper.ScratchCardPluginView
    public void jNLC3lHE() {
        float f10 = this.bottomCornerRadiusDp;
        if (f10 <= 0.0f) {
            return;
        }
        rCZ0V(f10);
    }

    @Override // net.one97.paytm.vipcashback.helper.ScratchCardPluginView
    public void kOOHmYh() {
        if (this.bottomCornerRadiusDp <= 0.0f) {
            return;
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) findViewById(Mp.W7Cnq5.scratchCardAnimationShimmer);
        float fOsx7Pl0E = p497q7.LNd998w.osx7Pl0E((int) this.bottomCornerRadiusDp);
        if (shimmerFrameLayout != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(Color.parseColor("#E3E2E8"));
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fOsx7Pl0E, fOsx7Pl0E, fOsx7Pl0E, fOsx7Pl0E});
            shimmerFrameLayout.setBackground(gradientDrawable);
        }
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.setClipToOutline(true);
        }
    }

    public final void rCZ0V(float radiusDp) {
        float fOsx7Pl0E = p497q7.LNd998w.osx7Pl0E((int) radiusDp);
        TextView textView = (TextView) findViewById(Mp.W7Cnq5.tvYouWonText);
        if (textView != null) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{getContext().getColor(Mp.LNd998w.color_270061), getContext().getColor(Mp.LNd998w.color_A162FF)});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fOsx7Pl0E, fOsx7Pl0E, fOsx7Pl0E, fOsx7Pl0E});
            textView.setBackground(gradientDrawable);
        }
    }

    @Override // net.one97.paytm.vipcashback.helper.ScratchCardPluginView
    public void wZvYQ() {
        if (this.bottomCornerRadiusDp <= 0.0f) {
            return;
        }
        iQPti(findViewById(Mp.W7Cnq5.llPaytmBrandView), this.bottomCornerRadiusDp);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConfigurableScratchCardPluginView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ConfigurableScratchCardPluginView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigurableScratchCardPluginView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, false, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
