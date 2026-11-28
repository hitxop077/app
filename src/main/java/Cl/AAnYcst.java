package Cl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.recharge.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst extends RFQ3AA8 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(View view, Context context) {
        super(view, context);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // Cl.RFQ3AA8, Cl.XbU7b
    public void n84TFkA9(CJRCartProduct item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String price = item.getPrice();
        Intrinsics.checkNotNullExpressionValue(price, "getPrice(...)");
        double d10 = Double.parseDouble(price);
        bsO5Vo().setText(getContext().getResources().getString(Gyx10a.price_container_re, p481pm.AAnYcst.eszJ2B0a.uYRSwDm(String.valueOf(d10))));
        if (d10 == 0.0d) {
            bsO5Vo().setText(getContext().getResources().getString(Gyx10a.free));
        }
        sMxPLer().setText(item.getBrand());
    }
}
