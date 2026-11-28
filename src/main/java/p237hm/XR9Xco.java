package p237hm;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0003¨\u0006\u0012"}, d2 = {"Lhm/XR9Xco;", "Lhm/XbU7b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "y2LsG", "(Landroid/view/View;Landroid/os/Bundle;)V", "kNsovV", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XR9Xco extends XbU7b {
    @Override // p237hm.XbU7b, net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment
    public void kNsovV() {
        aIDER();
    }

    @Override // p237hm.XbU7b, net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(SFMiYa.content_order_details_my_pay, container, false);
    }

    @Override // p237hm.XbU7b, net.one97.paytm.recharge.ordersummary.fragment.FJRMobileOrderDetailsFragment
    public void y2LsG(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.y2LsG(view, savedInstanceState);
        TextView textView = (TextView) view.findViewById(VVpVRy.recharge_amount);
        CJROrderSummaryViewModel cJROrderSummaryViewModelXdu68 = xdu68();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CJROrderedCart cJROrderedCartZnIff = xdu68().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        textView.setText(cJROrderSummaryViewModelXdu68.zPJpxWz(context, cJROrderedCartZnIff));
        aIDER();
    }
}
