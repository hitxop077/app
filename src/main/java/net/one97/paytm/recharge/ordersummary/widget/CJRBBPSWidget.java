package net.one97.paytm.recharge.ordersummary.widget;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/widget/CJRBBPSWidget;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "tapActionRes", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;)V", "", "aXYSYCVY", "()V", "eszJ2B0a", "njNibPNp", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "getViewModel", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "vo5p9AUA", "Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "getTapActionRes", "()Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRBBPSWidget extends LinearLayout {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final CJROSActionResponseV2 tapActionRes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRBBPSWidget(Context context, CJROrderSummaryViewModel viewModel, CJROSActionResponseV2 cJROSActionResponseV2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.tapActionRes = cJROSActionResponseV2;
        LayoutInflater.from(context).inflate(net.one97.paytm.recharge.SFMiYa.lyt_bbps_widget, (ViewGroup) this, true);
        aXYSYCVY();
    }

    public final void aXYSYCVY() {
        CJROSActionResponseV2 itemLevelActions;
        CJROSActionResponseV2 itemLevelActions2;
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        String bbpsLogoIconUrl;
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes2;
        CJROrderSummaryProductDetail productDetail3;
        CJRAttributes attributes3;
        CJROrderSummaryProductDetail productDetail4;
        CJRAttributes attributes4;
        CJROSActionResponseV2 itemLevelActions3;
        CJROrderSummaryProductDetail productDetail5;
        CJRAttributes attributes5;
        CJROrderedCart cJROrderedCartZnIff = this.viewModel.znIff();
        String operatorReferenceNumber = null;
        if (!TextUtils.isEmpty((cJROrderedCartZnIff == null || (productDetail5 = cJROrderedCartZnIff.getProductDetail()) == null || (attributes5 = productDetail5.getAttributes()) == null) ? null : attributes5.getBbpsLogoIconUrl())) {
            CJROSActionResponseV2 cJROSActionResponseV2 = this.tapActionRes;
            if (!TextUtils.isEmpty((cJROSActionResponseV2 == null || (itemLevelActions3 = cJROSActionResponseV2.getItemLevelActions()) == null) ? null : itemLevelActions3.getOperatorReferenceNumber())) {
                CJROrderedCart cJROrderedCartZnIff2 = this.viewModel.znIff();
                if (!TextUtils.isEmpty((cJROrderedCartZnIff2 == null || (productDetail4 = cJROrderedCartZnIff2.getProductDetail()) == null || (attributes4 = productDetail4.getAttributes()) == null) ? null : attributes4.getBbpsLabel())) {
                    ImageView imageView = (ImageView) findViewById(net.one97.paytm.recharge.VVpVRy.ic_bbps_logo);
                    TextView textView = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.txt_bbps_label);
                    TextView textView2 = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.txt_bbps_ref_no);
                    CJROrderedCart cJROrderedCartZnIff3 = this.viewModel.znIff();
                    if (!TextUtils.isEmpty((cJROrderedCartZnIff3 == null || (productDetail3 = cJROrderedCartZnIff3.getProductDetail()) == null || (attributes3 = productDetail3.getAttributes()) == null) ? null : attributes3.getBbpsLogoIconUrl()) && imageView != null) {
                        CJROrderedCart cJROrderedCartZnIff4 = this.viewModel.znIff();
                        if (cJROrderedCartZnIff4 == null || (productDetail2 = cJROrderedCartZnIff4.getProductDetail()) == null || (attributes2 = productDetail2.getAttributes()) == null || (bbpsLogoIconUrl = attributes2.getBbpsLogoIconUrl()) == null) {
                            bbpsLogoIconUrl = "";
                        }
                        ExtensionsKt.eLbhX59K(imageView, bbpsLogoIconUrl);
                    }
                    if (textView != null) {
                        CJROrderedCart cJROrderedCartZnIff5 = this.viewModel.znIff();
                        textView.setText((cJROrderedCartZnIff5 == null || (productDetail = cJROrderedCartZnIff5.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null) ? null : attributes.getBbpsLabel());
                    }
                    CJROSActionResponseV2 cJROSActionResponseV3 = this.tapActionRes;
                    if (!TextUtils.isEmpty((cJROSActionResponseV3 == null || (itemLevelActions2 = cJROSActionResponseV3.getItemLevelActions()) == null) ? null : itemLevelActions2.getOperatorReferenceNumber()) && textView2 != null) {
                        CJROSActionResponseV2 cJROSActionResponseV4 = this.tapActionRes;
                        if (cJROSActionResponseV4 != null && (itemLevelActions = cJROSActionResponseV4.getItemLevelActions()) != null) {
                            operatorReferenceNumber = itemLevelActions.getOperatorReferenceNumber();
                        }
                        textView2.setText(operatorReferenceNumber);
                    }
                    eszJ2B0a();
                    return;
                }
            }
        }
        ExtensionsKt.eszJ2B0a(this);
    }

    public final void eszJ2B0a() {
        CJRFullFillmentObject fullFillmentOject;
        try {
            LinearLayout linearLayout = (LinearLayout) findViewById(net.one97.paytm.recharge.VVpVRy.bbpsExtrasLL);
            CJROrderedCart cJROrderedCartZnIff = this.viewModel.znIff();
            JSONObject fullFillment = (cJROrderedCartZnIff == null || (fullFillmentOject = cJROrderedCartZnIff.getFullFillmentOject()) == null) ? null : fullFillmentOject.getFullFillment();
            if (fullFillment == null || !fullFillment.has("operatorAttributes")) {
                if (linearLayout != null) {
                    ExtensionsKt.eszJ2B0a(linearLayout);
                    return;
                }
                return;
            }
            Object obj = fullFillment.get("operatorAttributes");
            JSONArray jSONArray = obj instanceof JSONArray ? (JSONArray) obj : null;
            Intrinsics.checkNotNull(jSONArray);
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                if (linearLayout != null) {
                    ExtensionsKt.qLLw0g(linearLayout);
                }
                View viewInflate = LayoutInflater.from(getContext()).inflate(net.one97.paytm.recharge.SFMiYa.row_bbps_extras_os_layout, (ViewGroup) null);
                View viewFindViewById = viewInflate.findViewById(net.one97.paytm.recharge.VVpVRy.bbpsExtraTv);
                TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(jSONArray.getJSONObject(i10).get("label"));
                String strOptString = jSONArray.getJSONObject(i10).optString("value", "");
                if (strOptString != null && !StringsKt.isBlank(strOptString)) {
                    sb2.append(" : " + strOptString);
                }
                if (StringsKt.equals(jSONArray.getJSONObject(i10).get("type").toString(), "hyperlink", true)) {
                    if (textView != null) {
                        textView.setText(Html.fromHtml(sb2.toString(), 0));
                    }
                    if (textView != null) {
                        textView.setMovementMethod(LinkMovementMethod.getInstance());
                    }
                    if (textView != null) {
                        ExtensionsKt.zPJpxWz(textView);
                    }
                } else if (textView != null) {
                    textView.setText(sb2);
                }
                if (linearLayout != null) {
                    linearLayout.addView(viewInflate);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final CJROSActionResponseV2 getTapActionRes() {
        return this.tapActionRes;
    }

    public final CJROrderSummaryViewModel getViewModel() {
        return this.viewModel;
    }
}
