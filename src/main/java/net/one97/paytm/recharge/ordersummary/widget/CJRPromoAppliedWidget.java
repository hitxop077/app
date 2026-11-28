package net.one97.paytm.recharge.ordersummary.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/widget/CJRPromoAppliedWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedCart", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "", "getLayoutResId", "()I", "", "zPJpxWz", "()V", "njNibPNp", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "getOrderedCart", "()Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRPromoAppliedWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final CJROrderedCart orderedCart;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRPromoAppliedWidget(Context context, CJROrderedCart orderedCart) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        this.orderedCart = orderedCart;
        LayoutInflater.from(context).inflate(getLayoutResId(), (ViewGroup) this, true);
        zPJpxWz();
    }

    private final int getLayoutResId() {
        return net.one97.paytm.recharge.SFMiYa.layout_promo_applied_widget;
    }

    private final void zPJpxWz() {
        String promoText;
        String promoCode = this.orderedCart.getPromoCode();
        if (promoCode == null || promoCode.length() == 0 || (promoText = this.orderedCart.getPromoText()) == null || promoText.length() == 0) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        findViewById(net.one97.paytm.recharge.VVpVRy.layout_promo_code_cl).setVisibility(0);
        ((TextView) findViewById(net.one97.paytm.recharge.VVpVRy.txt_promo_code)).setText(this.orderedCart.getPromoCode());
        ((TextView) findViewById(net.one97.paytm.recharge.VVpVRy.txt_promo_description)).setText(this.orderedCart.getPromoText());
    }

    public final CJROrderedCart getOrderedCart() {
        return this.orderedCart;
    }
}
