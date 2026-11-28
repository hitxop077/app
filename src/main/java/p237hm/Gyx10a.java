package p237hm;

import Ac.RFQ3AA8;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.common.widget.CJRAmountView;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.fragment.MY3jR;
import p481pm.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lhm/Gyx10a;", "Lnet/one97/paytm/recharge/ordersummary/fragment/MY3jR;", "<init>", "()V", "", "f5ULtAb", "()I", "", "mJ8rD82V", "", "ofGNXQ6U", "()Ljava/lang/String;", "b4SuACK", "vxfwH", "amountStr", "i73tA", "(Ljava/lang/String;)Ljava/lang/String;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class Gyx10a extends MY3jR {
    @Override // net.one97.paytm.recharge.ordersummary.fragment.MY3jR
    public void b4SuACK() {
        View view = getView();
        Group group = view != null ? (Group) view.findViewById(VVpVRy.refund_amount_breakup_group) : null;
        View view2 = getView();
        Group group2 = view2 != null ? (Group) view2.findViewById(VVpVRy.refund_amount_details_group) : null;
        View view3 = getView();
        CJRAmountView cJRAmountView = view3 != null ? (CJRAmountView) view3.findViewById(VVpVRy.total_amount) : null;
        View view4 = getView();
        CJRAmountView cJRAmountView2 = view4 != null ? (CJRAmountView) view4.findViewById(VVpVRy.cancellation_charges_amount) : null;
        View view5 = getView();
        TextView textView = view5 != null ? (TextView) view5.findViewById(VVpVRy.final_refund_label) : null;
        View view6 = getView();
        CJRAmountView cJRAmountView3 = view6 != null ? (CJRAmountView) view6.findViewById(VVpVRy.final_refund_amount) : null;
        View view7 = getView();
        if (view7 == null || view7.getContext() == null) {
            return;
        }
        Triple tripleLRish = zHXKq7().lRish();
        if (((Number) tripleLRish.getThird()).doubleValue() <= 0.0d) {
            if (group2 != null) {
                ExtensionsKt.eszJ2B0a(group2);
                return;
            }
            return;
        }
        if (((Number) tripleLRish.getFirst()).doubleValue() <= 0.0d || ((Number) tripleLRish.getSecond()).doubleValue() <= 0.0d) {
            if (group2 != null) {
                ExtensionsKt.qLLw0g(group2);
            }
            if (group != null) {
                ExtensionsKt.eszJ2B0a(group);
            }
            if (textView != null) {
                textView.setText(getString(net.one97.paytm.recharge.Gyx10a.v8_os_qr_ticket_refund_only_amount_label));
            }
            if (cJRAmountView3 != null) {
                cJRAmountView3.setText((CharSequence) i73tA(String.valueOf(((Number) tripleLRish.getThird()).doubleValue())));
                return;
            }
            return;
        }
        if (group2 != null) {
            ExtensionsKt.qLLw0g(group2);
        }
        if (group != null) {
            ExtensionsKt.qLLw0g(group);
        }
        if (cJRAmountView != null) {
            cJRAmountView.setText((CharSequence) i73tA(String.valueOf(((Number) tripleLRish.getFirst()).doubleValue())));
        }
        if (cJRAmountView2 != null) {
            cJRAmountView2.setText((CharSequence) (RFQ3AA8.GTM_CONSTANTS_SEPERATER + i73tA(String.valueOf(((Number) tripleLRish.getSecond()).doubleValue()))));
        }
        if (textView != null) {
            textView.setText(getString(net.one97.paytm.recharge.Gyx10a.v8_os_qr_ticket_refund_total_amount_label));
        }
        if (cJRAmountView3 != null) {
            cJRAmountView3.setText((CharSequence) i73tA(String.valueOf(((Number) tripleLRish.getThird()).doubleValue())));
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.MY3jR
    public int f5ULtAb() {
        return SFMiYa.content_os_metro_qr_cancelled_v8;
    }

    public final String i73tA(String amountStr) {
        String str;
        String strRJCQt16;
        try {
            str = amountStr;
            try {
                strRJCQt16 = AAnYcst.rJCQt16(AAnYcst.eszJ2B0a, str, true, 2, false, 8, null);
            } catch (Exception unused) {
                strRJCQt16 = str;
            }
        } catch (Exception unused2) {
            str = amountStr;
        }
        return "₹" + strRJCQt16;
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.MY3jR
    public void mJ8rD82V() {
        CJRAttributes attributes;
        String payTypeDisplayLabel;
        View view = getView();
        Intrinsics.checkNotNull(view);
        TextView textView = (TextView) view.findViewById(VVpVRy.operator_name);
        View view2 = getView();
        Intrinsics.checkNotNull(view2);
        TextView textView2 = (TextView) view2.findViewById(VVpVRy.operator_type);
        CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq7 = zHXKq7();
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        textView.setText(cJROrderSummaryViewModelZHXKq7.sxIF4R1(context));
        CJROrderSummaryProductDetail productDetail = pI1P8L2().getProductDetail();
        if (productDetail == null || (attributes = productDetail.getAttributes()) == null || (payTypeDisplayLabel = attributes.getPayTypeDisplayLabel()) == null) {
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else if (textView2 != null) {
            textView2.setText(payTypeDisplayLabel);
        }
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.MY3jR
    public String ofGNXQ6U() {
        String string = getString(net.one97.paytm.recharge.Gyx10a.v8_os_header_title_Canceled_1, getString(net.one97.paytm.recharge.Gyx10a.v8_os_qr_ticket_cancelled_header));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Override // net.one97.paytm.recharge.ordersummary.fragment.MY3jR
    public void vxfwH() {
        View view = getView();
        ImageView imageView = view != null ? (ImageView) view.findViewById(VVpVRy.action_next_order_optn) : null;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }
}
