package Cl;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.v2.CJRProductAttributes;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.recharge.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd extends RFQ3AA8 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(View view, Context context) {
        super(view, context);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // Cl.RFQ3AA8, Cl.XbU7b
    public void n84TFkA9(CJRCartProduct item) {
        Intrinsics.checkNotNullParameter(item, "item");
        CJRProductAttributes cJRProductAttributes = item.getmProductAttrubutes();
        String feeType = cJRProductAttributes != null ? cJRProductAttributes.getFeeType() : null;
        CJRProductAttributes cJRProductAttributes2 = item.getmProductAttrubutes();
        String challanType = cJRProductAttributes2 != null ? cJRProductAttributes2.getChallanType() : null;
        if (feeType != null && !StringsKt.isBlank(feeType) && !StringsKt.equals(feeType, "N/A", true)) {
            sMxPLer().setText(feeType);
        } else if (challanType == null || StringsKt.isBlank(challanType) || StringsKt.equals(challanType, "N/A", true)) {
            CJRProductAttributes cJRProductAttributes3 = item.getmProductAttrubutes();
            String operatorDisplayLabel = cJRProductAttributes3 != null ? cJRProductAttributes3.getOperatorDisplayLabel() : null;
            CJRProductAttributes cJRProductAttributes4 = item.getmProductAttrubutes();
            String paytTypeDisplayLabel = cJRProductAttributes4 != null ? cJRProductAttributes4.getPaytTypeDisplayLabel() : null;
            sMxPLer().setText(operatorDisplayLabel + " " + paytTypeDisplayLabel);
        } else {
            sMxPLer().setText(challanType);
        }
        TextView textViewBsO5Vo = bsO5Vo();
        Resources resources = getContext().getResources();
        int i10 = Gyx10a.price_container_re;
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        String price = item.getPrice();
        Intrinsics.checkNotNullExpressionValue(price, "getPrice(...)");
        textViewBsO5Vo.setText(resources.getString(i10, aAnYcst.uYRSwDm(String.valueOf(Double.parseDouble(price)))));
    }
}
