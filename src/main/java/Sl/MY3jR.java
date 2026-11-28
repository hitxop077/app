package Sl;

import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"LSl/MY3jR;", "LSl/GU39Hcg;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "Landroid/os/Bundle;", "savedInstanceState", "", "nXpFZpm", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryProductDetail;", Ac.RFQ3AA8.GTM_KEY_PRODUCT_DETAIL_ECOMMERCE_EVENT, "", "nixfT0", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryProductDetail;)Ljava/lang/String;", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedCart", "Landroid/text/SpannableString;", "bbm3Ae8Q", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Landroid/text/SpannableString;", "egPsQi", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Ljava/lang/String;", "b2Rm3GCi", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MY3jR extends GU39Hcg {
    @Override // Sl.GU39Hcg
    public String b2Rm3GCi(CJROrderedCart orderedCart) {
        return null;
    }

    @Override // Sl.GU39Hcg
    public SpannableString bbm3Ae8Q(CJROrderedCart orderedCart) {
        String operatorDisplayLabel;
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        if (orderedCart == null || (productDetail = orderedCart.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null || (operatorDisplayLabel = attributes.getOperatorDisplayLabel()) == null) {
            operatorDisplayLabel = "";
        }
        return new SpannableString(operatorDisplayLabel);
    }

    @Override // Sl.GU39Hcg
    public String egPsQi(CJROrderedCart orderedCart) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        String operatorDisplayLabel;
        return (orderedCart == null || (productDetail = orderedCart.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null || (operatorDisplayLabel = attributes.getOperatorDisplayLabel()) == null) ? "" : operatorDisplayLabel;
    }

    @Override // Sl.GU39Hcg
    public void nXpFZpm(View view, Bundle savedInstanceState) {
        ArrayList<CJROrderedCart> orderedCartList;
        Intrinsics.checkNotNullParameter(view, "view");
        super.nXpFZpm(view, savedInstanceState);
        Bundle bundle = new Bundle();
        CJROrderSummary mOrderSummary = getMOrderSummary();
        CJROrderedCart cJROrderedCart = (mOrderSummary == null || (orderedCartList = mOrderSummary.getOrderedCartList()) == null) ? null : orderedCartList.get(0);
        CJROrderSummary mOrderSummary2 = getMOrderSummary();
        bundle.putString("order_id", mOrderSummary2 != null ? mOrderSummary2.getId() : null);
        bundle.putString("From", wPmIc());
        bundle.putSerializable(SFMiYa.CART_ITEM, cJROrderedCart);
        if (getContext() != null) {
            Fragment fragmentInstantiate = Fragment.instantiate(requireContext(), Yl.MY3jR.class.getName(), bundle);
            Intrinsics.checkNotNullExpressionValue(fragmentInstantiate, "instantiate(...)");
            int i10 = VVpVRy.container_frame;
            FrameLayout frameLayout = (FrameLayout) view.findViewById(i10);
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(0);
            }
            String name = Yl.MY3jR.class.getName();
            if (getChildFragmentManager().iQPti(name) == null) {
                getChildFragmentManager().rtsRj().n84TFkA9(i10, fragmentInstantiate, name).qLLw0g();
            }
        }
    }

    @Override // Sl.GU39Hcg
    public String nixfT0(CJROrderSummaryProductDetail productDetail) {
        String payTypeDisplayLabel;
        CJRAttributes attributes;
        int i10 = Gyx10a.metro_order_status_success;
        if (productDetail == null || (attributes = productDetail.getAttributes()) == null || (payTypeDisplayLabel = attributes.getPayTypeDisplayLabel()) == null) {
            payTypeDisplayLabel = "";
        }
        String string = getString(i10, payTypeDisplayLabel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
