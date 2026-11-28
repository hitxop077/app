package p206gm;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.AfGFIA;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.gson.Gson;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.NUIvmoc;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.JQAVH;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJROtherRechargeItemsWidget;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;
import p451om.LNd998w;
import p451om.N1vNRFSd;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 L2\u00020\u00012\u00020\u0002:\u0002MNB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0\"0!2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00072\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0004J\u0019\u0010,\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b,\u0010-J!\u0010.\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b.\u0010\u001eJ!\u0010/\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b/\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006O"}, d2 = {"Lgm/AAnYcst;", "Lsd/W7Cnq5;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "Landroid/content/DialogInterface$OnDismissListener;", "dismissListener", "", "tGEOvI2", "(Landroid/content/DialogInterface$OnDismissListener;)V", "Ljm/RFQ3AA8;", "actionListener", "zQo6G", "(Ljm/RFQ3AA8;)V", "listener", "yhZm6", "(Landroid/view/View$OnClickListener;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "insuranceItem", "", "Lkotlin/Pair;", "", "dxmdhl6", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Ljava/util/List;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "onDestroyView", "v", "onClick", "(Landroid/view/View;)V", "oXxpXY", "oBgel", "njNibPNp", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "vo5p9AUA", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "gmzPK", "Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "tapActionRes", "zYD7SXW6", "Ljava/lang/String;", "insuranceUrl", "xINpNt2d", "Landroid/view/View$OnClickListener;", "tapActionHandler", "fdmP9GD", "Ljm/RFQ3AA8;", "vskcqLTQ", "Landroid/content/DialogInterface$OnDismissListener;", "", "pz7TsV", "Z", "viewTnCClicked", "", "dNE3s", "I", "viewType", "i2VlO", "MY3jR", "AAnYcst", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AAnYcst extends W7Cnq5 implements View.OnClickListener {

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String zigsCJW = AAnYcst.class.getSimpleName();

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int viewType = CJROtherRechargeItemsWidget.INSTANCE.ivfTYNl();

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public p298jm.RFQ3AA8 actionListener;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public CJROSActionResponseV2 tapActionRes;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public CJROrderedCart insuranceItem;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean viewTnCClicked;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public DialogInterface.OnDismissListener dismissListener;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public View.OnClickListener tapActionHandler;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String insuranceUrl;

    /* JADX INFO: renamed from: gm.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1384AAnYcst extends RecyclerView.GMtmhHQ {
        public final View gmzPK;
        public final TextView njNibPNp;
        public final TextView vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1384AAnYcst(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.njNibPNp = (TextView) itemView.findViewById(VVpVRy.policy_detail_item_name);
            this.vo5p9AUA = (TextView) itemView.findViewById(VVpVRy.policy_detail_item_amount);
            this.gmzPK = itemView.findViewById(VVpVRy.divider);
        }

        public final void n84TFkA9(Pair pair, boolean z10) {
            Intrinsics.checkNotNullParameter(pair, "pair");
            this.njNibPNp.setText((CharSequence) pair.getFirst());
            this.vo5p9AUA.setText((CharSequence) pair.getSecond());
            this.gmzPK.setVisibility(z10 ? 8 : 0);
        }
    }

    /* JADX INFO: renamed from: gm.AAnYcst$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a() {
            return AAnYcst.zigsCJW;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends RecyclerView.GU39Hcg {
        public final /* synthetic */ List njNibPNp;

        public RFQ3AA8(List list) {
            this.njNibPNp = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return this.njNibPNp.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(C1384AAnYcst holder, int i10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.n84TFkA9((Pair) this.njNibPNp.get(i10), i10 == getItemCount() - 1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public C1384AAnYcst onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(SFMiYa.content_os_insurance_policy_details_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new C1384AAnYcst(viewInflate);
        }
    }

    public static final Unit zECWbFJ(AAnYcst aAnYcst, String str) {
        if (!TextUtils.isEmpty(str) && aAnYcst.viewTnCClicked) {
            p298jm.RFQ3AA8 rfq3aa8 = aAnYcst.actionListener;
            if (rfq3aa8 != null) {
                rfq3aa8.removeProgressDialog();
            }
            aAnYcst.viewTnCClicked = false;
            p298jm.RFQ3AA8 rfq3aa9 = aAnYcst.actionListener;
            if (rfq3aa9 != null) {
                String string = aAnYcst.getString(Gyx10a.terms_and_conditions_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                rfq3aa9.puVo4fuE(string, str);
            }
        }
        return Unit.INSTANCE;
    }

    public final List dxmdhl6(CJROrderedCart insuranceItem) {
        String strJAM6dcNA;
        String strJAM6dcNA2;
        String strJAM6dcNA3;
        String sumInsured;
        String fulfillmentResponse;
        String str = "";
        Intrinsics.checkNotNullParameter(insuranceItem, "insuranceItem");
        CJROrderSummaryProductDetail productDetail = insuranceItem.getProductDetail();
        CJRAttributes attributes = productDetail != null ? productDetail.getAttributes() : null;
        ArrayList arrayList = new ArrayList();
        try {
            CJRFullFillmentObject fullFillmentOject = insuranceItem.getFullFillmentOject();
            if (fullFillmentOject == null || (fulfillmentResponse = fullFillmentOject.getFulfillmentResponse()) == null) {
                fulfillmentResponse = "";
            }
            JSONObject jSONObject = new JSONObject(fulfillmentResponse);
            lm.W7Cnq5.MY3jR mY3jR = p360lm.W7Cnq5.eszJ2B0a;
            strJAM6dcNA = mY3jR.jAM6dcNA(jSONObject, "endDate");
            try {
                strJAM6dcNA2 = mY3jR.jAM6dcNA(jSONObject, "policyId");
                try {
                    strJAM6dcNA3 = mY3jR.jAM6dcNA(jSONObject, "insuredAmt");
                } catch (Exception unused) {
                    strJAM6dcNA3 = "";
                }
            } catch (Exception unused2) {
                strJAM6dcNA2 = "";
            }
        } catch (Exception unused3) {
            strJAM6dcNA = "";
            strJAM6dcNA2 = strJAM6dcNA;
        }
        if (!TextUtils.isEmpty(attributes != null ? attributes.getSumInsured() : null)) {
            if (attributes != null && (sumInsured = attributes.getSumInsured()) != null) {
                str = sumInsured;
            }
            strJAM6dcNA3 = str;
        }
        if (!TextUtils.isEmpty(strJAM6dcNA3)) {
            arrayList.add(new Pair(getString(Gyx10a.v8_os_insurance_policy_sum_assured), getString(Gyx10a.rupee, AL02fFI.c1pvtY(strJAM6dcNA3, true))));
        }
        if (!TextUtils.isEmpty(strJAM6dcNA)) {
            arrayList.add(new Pair(getString(Gyx10a.v8_os_insurance_policy_valid_until), Qq2TyU2J.aXYSYCVY(strJAM6dcNA, "yyyy-MM-dd", "dd MMM yyyy")));
        }
        if (!TextUtils.isEmpty(strJAM6dcNA2)) {
            arrayList.add(new Pair(getString(Gyx10a.v8_os_insurance_policy_policy_id), strJAM6dcNA2));
        }
        return arrayList;
    }

    public final void oBgel(View view, Bundle savedInstanceState) {
        String merchantName;
        String serviceLabel;
        TextView textView = (TextView) view.findViewById(VVpVRy.txt_title);
        TextView textView2 = (TextView) view.findViewById(VVpVRy.insurer);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(VVpVRy.recycler_insurance_details);
        TextView textView3 = (TextView) view.findViewById(VVpVRy.txt_tnc);
        TextView textView4 = (TextView) view.findViewById(VVpVRy.title_insurer);
        TextView textView5 = (TextView) view.findViewById(VVpVRy.amount_label);
        TextView textView6 = (TextView) view.findViewById(VVpVRy.amount);
        TextView textView7 = (TextView) view.findViewById(VVpVRy.btn_download_policy);
        TextView textView8 = (TextView) view.findViewById(VVpVRy.btn_cancel);
        textView4.setVisibility(8);
        recyclerView.setVisibility(8);
        lm.W7Cnq5.MY3jR mY3jR = p360lm.W7Cnq5.eszJ2B0a;
        CJROrderedCart cJROrderedCart = this.insuranceItem;
        Intrinsics.checkNotNull(cJROrderedCart);
        CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
        if (productDetail == null || (merchantName = productDetail.getMerchantName()) == null) {
            merchantName = "";
        }
        String strEszJ2B0a = mY3jR.eszJ2B0a(merchantName);
        if (TextUtils.isEmpty(strEszJ2B0a)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(strEszJ2B0a);
        }
        CJROrderedCart cJROrderedCart2 = this.insuranceItem;
        Intrinsics.checkNotNull(cJROrderedCart2);
        CJROrderSummaryProductDetail productDetail2 = cJROrderedCart2.getProductDetail();
        CJRAttributes attributes = productDetail2 != null ? productDetail2.getAttributes() : null;
        if (attributes == null || (serviceLabel = attributes.getPayTypeLabel()) == null) {
            serviceLabel = attributes != null ? attributes.getServiceLabel() : null;
        }
        String strEszJ2B0a2 = mY3jR.eszJ2B0a(serviceLabel);
        if (TextUtils.isEmpty(strEszJ2B0a2)) {
            textView.setText(view.getContext().getString(Gyx10a.v8_os_order_details_header_2));
        } else {
            textView.setText(view.getContext().getString(Gyx10a.multi_item_bottom_sheet_title, strEszJ2B0a2));
        }
        if (TextUtils.isEmpty(strEszJ2B0a2)) {
            if (textView5 != null) {
                textView5.setText(view.getContext().getString(Gyx10a.amount_re));
            }
        } else if (textView5 != null) {
            textView5.setText(view.getContext().getString(Gyx10a.multi_item_paytype_amount, strEszJ2B0a2));
        }
        textView5.setVisibility(0);
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        Intrinsics.checkNotNull(cJROrderSummaryViewModel);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CJROrderedCart cJROrderedCart3 = this.insuranceItem;
        Intrinsics.checkNotNull(cJROrderedCart3);
        textView6.setText(cJROrderSummaryViewModel.zPJpxWz(context, cJROrderedCart3));
        textView6.setVisibility(0);
        CJROrderSummaryViewModel cJROrderSummaryViewModel2 = this.viewModel;
        Intrinsics.checkNotNull(cJROrderSummaryViewModel2);
        HashMap rechargeItemTapActionResMap = cJROrderSummaryViewModel2.getRechargeItemTapActionResMap();
        CJROrderedCart cJROrderedCart4 = this.insuranceItem;
        Intrinsics.checkNotNull(cJROrderedCart4);
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) rechargeItemTapActionResMap.get(Long.valueOf(cJROrderedCart4.getId()));
        if (!TextUtils.isEmpty(cJROSActionResponseV2 != null ? cJROSActionResponseV2.getMessage() : null)) {
            textView3.setText(cJROSActionResponseV2 != null ? cJROSActionResponseV2.getMessage() : null);
            textView3.setVisibility(0);
        }
        textView7.setText(view.getContext().getString(Gyx10a.extra_option_download_invoice));
        if (TextUtils.isEmpty(strEszJ2B0a2)) {
            textView8.setText(view.getContext().getString(Gyx10a.cancel_option_str));
        } else {
            textView8.setText(view.getContext().getString(Gyx10a.cancel_paytype, strEszJ2B0a2));
        }
    }

    public final void oXxpXY(View view, Bundle savedInstanceState) {
        String merchantName;
        TextView textView = (TextView) view.findViewById(VVpVRy.txt_title);
        TextView textView2 = (TextView) view.findViewById(VVpVRy.insurer);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(VVpVRy.recycler_insurance_details);
        TextView textView3 = (TextView) view.findViewById(VVpVRy.txt_tnc);
        TextView textView4 = (TextView) view.findViewById(VVpVRy.btn_download_policy);
        TextView textView5 = (TextView) view.findViewById(VVpVRy.btn_cancel);
        textView.setText(view.getContext().getString(Gyx10a.v8_os_other_items_insurance_title_dialog));
        CJROrderedCart cJROrderedCart = this.insuranceItem;
        Intrinsics.checkNotNull(cJROrderedCart);
        CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
        lm.W7Cnq5.MY3jR mY3jR = p360lm.W7Cnq5.eszJ2B0a;
        if (productDetail == null || (merchantName = productDetail.getMerchantName()) == null) {
            merchantName = "";
        }
        textView2.setText(mY3jR.eszJ2B0a(merchantName));
        if (!TextUtils.isEmpty(productDetail != null ? productDetail.getReturnPolicyText() : null)) {
            textView3.setText(productDetail != null ? productDetail.getReturnPolicyText() : null);
            textView3.setVisibility(0);
        }
        CJROrderedCart cJROrderedCart2 = this.insuranceItem;
        Intrinsics.checkNotNull(cJROrderedCart2);
        List listDxmdhl6 = dxmdhl6(cJROrderedCart2);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new RFQ3AA8(listDxmdhl6));
        textView4.setText(view.getContext().getString(Gyx10a.v8_os_other_items_insurance_download_policy));
        textView5.setText(view.getContext().getString(Gyx10a.v8_os_other_items_insurance_cancel_insurance));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        View.OnClickListener onClickListener;
        AfGFIA personalInsuranceTnC;
        AfGFIA personalInsuranceTnC2;
        String str = null;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = VVpVRy.close_button;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            dismiss();
            return;
        }
        int i11 = VVpVRy.btn_download_policy;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            Object tag = v10.getTag();
            Intrinsics.checkNotNull(tag, SMGb.LjbSrfZOCFlGO);
            CJROrderSummaryAction cJROrderSummaryAction = (CJROrderSummaryAction) tag;
            p298jm.RFQ3AA8 rfq3aa8 = this.actionListener;
            if (rfq3aa8 != null) {
                rfq3aa8.z4RQA(cJROrderSummaryAction);
                return;
            }
            return;
        }
        int i12 = VVpVRy.btn_view_tnc;
        if (numValueOf == null || numValueOf.intValue() != i12) {
            int i13 = VVpVRy.btn_cancel;
            if (numValueOf == null || numValueOf.intValue() != i13 || (onClickListener = this.tapActionHandler) == null) {
                return;
            }
            onClickListener.onClick(v10);
            return;
        }
        this.viewTnCClicked = true;
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        if (!TextUtils.isEmpty((cJROrderSummaryViewModel == null || (personalInsuranceTnC2 = cJROrderSummaryViewModel.getPersonalInsuranceTnC()) == null) ? null : (String) personalInsuranceTnC2.getValue())) {
            this.viewTnCClicked = false;
            p298jm.RFQ3AA8 rfq3aa9 = this.actionListener;
            if (rfq3aa9 != null) {
                String string = getString(Gyx10a.terms_and_conditions_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                CJROrderSummaryViewModel cJROrderSummaryViewModel2 = this.viewModel;
                if (cJROrderSummaryViewModel2 != null && (personalInsuranceTnC = cJROrderSummaryViewModel2.getPersonalInsuranceTnC()) != null) {
                    str = (String) personalInsuranceTnC.getValue();
                }
                rfq3aa9.puVo4fuE(string, str);
                return;
            }
            return;
        }
        p298jm.RFQ3AA8 rfq3aa10 = this.actionListener;
        if (rfq3aa10 != null) {
            rfq3aa10.aVvcBYIN();
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModel3 = this.viewModel;
        if (cJROrderSummaryViewModel3 == null || cJROrderSummaryViewModel3.getIsInsuranceTnCCallinProgress()) {
            return;
        }
        p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        aAnYcstRtsRj.rtsRj(N1vNRFSd.UNDEFINED);
        LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.q1ORKN("UNDEFINED");
        }
        LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.zPJpxWz("FETCH_INSURANCE_POLICY_MANUAL");
        }
        LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i3 != null) {
            lNd998wRjljd6i3.yxejkub("From Order Summary");
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModel4 = this.viewModel;
        if (cJROrderSummaryViewModel4 != null) {
            String str2 = this.insuranceUrl;
            if (str2 == null) {
                str2 = "";
            }
            cJROrderSummaryViewModel4.fxjjp3L("fetch_insurance_data", str2, aAnYcstRtsRj);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(p497q7.SFMiYa.EXTRA_INTENT_RECHARGE_ITEM) : null;
        CJROrderedCart cJROrderedCart = serializable instanceof CJROrderedCart ? (CJROrderedCart) serializable : null;
        this.insuranceItem = cJROrderedCart;
        if (cJROrderedCart == null) {
            p481pm.AAnYcst.eszJ2B0a.dUI84("Insurance Ordered Item is must required, use setter method to achieve");
            dismissAllowingStateLoss();
            return;
        }
        HashMap mapQLLw0g = p360lm.W7Cnq5.eszJ2B0a.qLLw0g();
        CJROrderedCart cJROrderedCart2 = this.insuranceItem;
        Intrinsics.checkNotNull(cJROrderedCart2);
        CJROrderSummaryViewModel cJROrderSummaryViewModel = (CJROrderSummaryViewModel) mapQLLw0g.get(String.valueOf(cJROrderedCart2.getId()));
        if (cJROrderSummaryViewModel == null) {
            p481pm.AAnYcst.eszJ2B0a.dUI84(CJROrderSummaryViewModel.class.getSimpleName() + " is must required, use setter method to achieve");
            dismissAllowingStateLoss();
            return;
        }
        this.viewModel = cJROrderSummaryViewModel;
        HashMap rechargeItemTapActionResMap = cJROrderSummaryViewModel.getRechargeItemTapActionResMap();
        CJROrderedCart cJROrderedCart3 = this.insuranceItem;
        Intrinsics.checkNotNull(cJROrderedCart3);
        this.tapActionRes = (CJROSActionResponseV2) rechargeItemTapActionResMap.get(Long.valueOf(cJROrderedCart3.getId()));
        Bundle arguments2 = getArguments();
        this.viewType = arguments2 != null ? arguments2.getInt(p497q7.SFMiYa.EXTRA_LAYOUT_TYPE, CJROtherRechargeItemsWidget.INSTANCE.ivfTYNl()) : CJROtherRechargeItemsWidget.INSTANCE.ivfTYNl();
        setStyle(0, NUIvmoc.CustomOredrSummaryBottomSheetDialogTheme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(SFMiYa.content_dialog_order_insurance_details_v8, container, false);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        HashMap mapQLLw0g = p360lm.W7Cnq5.eszJ2B0a.qLLw0g();
        CJROrderedCart cJROrderedCart = this.insuranceItem;
        Intrinsics.checkNotNull(cJROrderedCart);
        mapQLLw0g.remove(String.valueOf(cJROrderedCart.getId()));
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.dismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        CJROrderSummaryAction cJROrderSummaryAction;
        CJROSActionItemV2 cJROSActionItemV2;
        List<CJROSActionItemV2> actions;
        ArrayList<CJROrderSummaryAction> action;
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = (TextView) view.findViewById(VVpVRy.btn_download_policy);
        TextView textView2 = (TextView) view.findViewById(VVpVRy.btn_view_tnc);
        TextView textView3 = (TextView) view.findViewById(VVpVRy.btn_cancel);
        try {
            Gson gson = new Gson();
            CJROrderedCart cJROrderedCart = this.insuranceItem;
            String json = gson.toJson(cJROrderedCart != null ? cJROrderedCart.getMetaDataResponse() : null);
            if (!TextUtils.isEmpty(json)) {
                JSONObject jSONObject = new JSONObject(json);
                if (jSONObject.has(p497q7.SFMiYa.KEY_INSURANCE_URL)) {
                    this.insuranceUrl = jSONObject.getString(p497q7.SFMiYa.KEY_INSURANCE_URL);
                }
            }
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(this.insuranceUrl)) {
            p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
            aAnYcstRtsRj.rtsRj(N1vNRFSd.UNDEFINED);
            LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.q1ORKN("UNDEFINED");
            }
            LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.zPJpxWz("FETCH_INSURANCE_POLICY_AUTO");
            }
            LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.yxejkub("From Order Summary");
            }
            CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
            if (cJROrderSummaryViewModel != null) {
                String str = this.insuranceUrl;
                if (str == null) {
                    str = "";
                }
                cJROrderSummaryViewModel.fxjjp3L("fetch_insurance_data", str, aAnYcstRtsRj);
            }
        }
        if (!TextUtils.isEmpty(this.insuranceUrl)) {
            textView2.setOnClickListener(this);
            textView2.setVisibility(0);
        }
        CJROrderedCart cJROrderedCart2 = this.insuranceItem;
        if (cJROrderedCart2 == null || (action = cJROrderedCart2.getAction()) == null) {
            cJROrderSummaryAction = null;
        } else {
            cJROrderSummaryAction = null;
            for (CJROrderSummaryAction cJROrderSummaryAction2 : action) {
                if (StringsKt.equals(p497q7.SFMiYa.ORDER_SUMMARY_TYPE_INVOICE, cJROrderSummaryAction2.getActionName(), true) || StringsKt.equals(CJROSActionItemV2.INSTANCE.getACTION_TYPE_DOWNLOAD_INVOICE(), cJROrderSummaryAction2.getmType(), true)) {
                    cJROrderSummaryAction = cJROrderSummaryAction2;
                }
            }
        }
        if (cJROrderSummaryAction != null) {
            textView.setTag(cJROrderSummaryAction);
            textView.setOnClickListener(this);
            textView.setVisibility(0);
        }
        CJROSActionResponseV2 cJROSActionResponseV2 = this.tapActionRes;
        if (cJROSActionResponseV2 == null || (actions = cJROSActionResponseV2.getActions()) == null) {
            cJROSActionItemV2 = null;
        } else {
            cJROSActionItemV2 = null;
            for (CJROSActionItemV2 cJROSActionItemV3 : actions) {
                if (StringsKt.equals("button", cJROSActionItemV3.getUiControl(), true) && StringsKt.equals(CJROSActionItemV2.INSTANCE.getACTION_TYPE_CANCEL(), cJROSActionItemV3.getLabel(), true)) {
                    cJROSActionItemV2 = cJROSActionItemV3;
                }
            }
        }
        if (cJROSActionItemV2 != null) {
            textView3.setTag(cJROSActionItemV2);
            textView3.setOnClickListener(this);
            textView3.setVisibility(0);
        }
        View viewFindViewById = view.findViewById(VVpVRy.close_button);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModel2 = this.viewModel;
        JQAVH.zDWsfFRp(this, cJROrderSummaryViewModel2 != null ? cJROrderSummaryViewModel2.getPersonalInsuranceTnC() : null, new Function1() { // from class: gm.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AAnYcst.zECWbFJ(this.njNibPNp, (String) obj);
            }
        });
        int i10 = this.viewType;
        CJROtherRechargeItemsWidget.Companion companion = CJROtherRechargeItemsWidget.INSTANCE;
        if (i10 == companion.aXYSYCVY()) {
            oXxpXY(view, savedInstanceState);
        } else if (i10 == companion.ivfTYNl()) {
            oBgel(view, savedInstanceState);
        }
    }

    public final void tGEOvI2(DialogInterface.OnDismissListener dismissListener) {
        this.dismissListener = dismissListener;
    }

    public final void yhZm6(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.tapActionHandler = listener;
    }

    public final void zQo6G(p298jm.RFQ3AA8 actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.actionListener = actionListener;
    }
}
