package Cl;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class RFQ3AA8 extends XbU7b {
    public final TextView gmzPK;
    public final Context njNibPNp;
    public final TextView vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(View view, Context context) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = context;
        this.vo5p9AUA = (TextView) view.findViewById(VVpVRy.title);
        this.gmzPK = (TextView) view.findViewById(VVpVRy.price);
    }

    public final TextView bsO5Vo() {
        return this.gmzPK;
    }

    public final Context getContext() {
        return this.njNibPNp;
    }

    @Override // Cl.XbU7b
    public void n84TFkA9(CJRCartProduct item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.vo5p9AUA.setText(item.getName());
        TextView textView = this.gmzPK;
        Resources resources = this.njNibPNp.getResources();
        int i10 = Gyx10a.price_container_re;
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        String price = item.getPrice();
        Intrinsics.checkNotNullExpressionValue(price, "getPrice(...)");
        textView.setText(resources.getString(i10, aAnYcst.uYRSwDm(String.valueOf(Double.parseDouble(price)))));
    }

    public final TextView sMxPLer() {
        return this.vo5p9AUA;
    }
}
