package net.one97.paytm.recharge.ordersummary.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJROrderedCartInfoObj;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.widget.CJRAmountView;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0002BCB9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010)R\u0018\u00100\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010)R\u0018\u00102\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010)R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00109¨\u0006D"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/widget/CJRFailedPendingOrderDetailsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedItem", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "", "showOtherItemsExplicitly", "showOnlyItemDetails", "Ljm/RFQ3AA8;", "actionListener", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;ZZLjm/RFQ3AA8;)V", "Landroid/view/View;", "v", "", "onClick", "(Landroid/view/View;)V", "njNibPNp", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "getOrderedItem", "()Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "vo5p9AUA", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "getViewModel", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "gmzPK", "Z", "getShowOtherItemsExplicitly", "()Z", "zYD7SXW6", "getShowOnlyItemDetails", "xINpNt2d", "Ljm/RFQ3AA8;", "getActionListener", "()Ljm/RFQ3AA8;", "Landroid/widget/TextView;", "fdmP9GD", "Landroid/widget/TextView;", Ac.RFQ3AA8.GTM_KEY_BUS_OPERATOR_NAME, "vskcqLTQ", "header_order_details", "pz7TsV", "recharge_number", "dNE3s", "order_id", "i2VlO", "action_view_payment_details", "Landroidx/constraintlayout/widget/Group;", "zigsCJW", "Landroidx/constraintlayout/widget/Group;", "group_payment_details", "Lnet/one97/paytm/recharge/common/widget/CJRAmountView;", "ca3iT", "Lnet/one97/paytm/recharge/common/widget/CJRAmountView;", "recharge_amount", "Landroidx/recyclerview/widget/RecyclerView;", "bBHqyf", "Landroidx/recyclerview/widget/RecyclerView;", "other_items_recycler", "xnFvJEz", "total_amount", "cOkM2", "AAnYcst", "RFQ3AA8", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRFailedPendingOrderDetailsView extends ConstraintLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public RecyclerView other_items_recycler;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public CJRAmountView recharge_amount;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView order_id;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView operator_name;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final boolean showOtherItemsExplicitly;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public TextView action_view_payment_details;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final CJROrderedCart orderedItem;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView recharge_number;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView header_order_details;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final p298jm.RFQ3AA8 actionListener;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public CJRAmountView total_amount;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final boolean showOnlyItemDetails;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Group group_payment_details;

    /* JADX INFO: renamed from: net.one97.paytm.recharge.ordersummary.widget.CJRFailedPendingOrderDetailsView$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Pair eszJ2B0a(Context context, CJROrderSummaryViewModel viewModel) {
            double d10;
            double d11;
            double d12;
            double d13;
            String string;
            CJRAttributes attributes;
            String convFee;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            List listPYrsb = viewModel.pYrsb();
            List listBbHLTg0 = viewModel.bbHLTg0();
            List<CJROrderedCart> listRGuJugJ = viewModel.rGuJugJ();
            List listMO2eijT = viewModel.mO2eijT();
            ArrayList arrayList = new ArrayList(5);
            double d14 = 0.0d;
            if (listPYrsb.isEmpty()) {
                d10 = 0.0d;
            } else {
                String string2 = listPYrsb.size() == 1 ? context.getString(net.one97.paytm.recharge.Gyx10a.v8_os_order_details_other_deals) : context.getString(net.one97.paytm.recharge.Gyx10a.v8_os_order_details_other_deals_multiple, Integer.valueOf(listPYrsb.size()));
                Intrinsics.checkNotNull(string2);
                Iterator it2 = listPYrsb.iterator();
                double d15 = 0.0d;
                while (it2.hasNext()) {
                    String aggregateItemPrice = ((CJROrderedCart) it2.next()).getAggregateItemPrice();
                    Intrinsics.checkNotNullExpressionValue(aggregateItemPrice, "getAggregateItemPrice(...)");
                    d15 += Double.parseDouble(aggregateItemPrice);
                }
                d10 = 0.0d + d15;
                arrayList.add(new Pair(string2, Double.valueOf(d15)));
            }
            if (!listBbHLTg0.isEmpty()) {
                String string3 = listBbHLTg0.size() == 1 ? context.getString(net.one97.paytm.recharge.Gyx10a.v8_os_order_details_other_insurances) : context.getString(net.one97.paytm.recharge.Gyx10a.v8_os_order_details_other_insurances_multiple, Integer.valueOf(listBbHLTg0.size()));
                Intrinsics.checkNotNull(string3);
                Iterator it3 = listBbHLTg0.iterator();
                double d16 = 0.0d;
                while (it3.hasNext()) {
                    String aggregateItemPrice2 = ((CJROrderedCart) it3.next()).getAggregateItemPrice();
                    Intrinsics.checkNotNullExpressionValue(aggregateItemPrice2, "getAggregateItemPrice(...)");
                    d16 += Double.parseDouble(aggregateItemPrice2);
                }
                d10 += d16;
                arrayList.add(new Pair(string3, Double.valueOf(d16)));
            }
            if (listRGuJugJ.isEmpty()) {
                d11 = 0.0d;
                d12 = 0.0d;
                d13 = 0.0d;
            } else {
                String string4 = listRGuJugJ.size() == 1 ? context.getString(net.one97.paytm.recharge.Gyx10a.v8_os_order_details_other_subscriptions) : context.getString(net.one97.paytm.recharge.Gyx10a.v8_os_order_details_other_subscriptions_multiple, Integer.valueOf(listRGuJugJ.size()));
                Intrinsics.checkNotNull(string4);
                double d17 = 0.0d;
                d12 = 0.0d;
                d13 = 0.0d;
                for (CJROrderedCart cJROrderedCart : listRGuJugJ) {
                    String aggregateItemPrice3 = cJROrderedCart.getAggregateItemPrice();
                    Intrinsics.checkNotNullExpressionValue(aggregateItemPrice3, "getAggregateItemPrice(...)");
                    d17 += Double.parseDouble(aggregateItemPrice3);
                    p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
                    double d18 = d14;
                    Map<String, String> rechargeConfiguration = cJROrderedCart.getRechargeConfiguration();
                    double dUTIfLNK0 = aAnYcst.uTIfLNK0(rechargeConfiguration != null ? rechargeConfiguration.get("platform_fee") : null);
                    if (dUTIfLNK0 >= d18) {
                        d12 += dUTIfLNK0;
                    }
                    CJROrderedCartInfoObj infoObject = cJROrderedCart.getInfoObject();
                    if ((infoObject == null || (convFee = infoObject.getPgCf()) == null) && (convFee = cJROrderedCart.getConvFee()) == null) {
                        convFee = "";
                    }
                    double dUTIfLNK1 = aAnYcst.uTIfLNK0(convFee);
                    if (dUTIfLNK1 >= d18) {
                        d13 += dUTIfLNK1;
                    }
                    d14 = d18;
                }
                d11 = d14;
                d10 += d17 + d12 + d13;
                arrayList.add(new Pair(string4, Double.valueOf(d17)));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listMO2eijT) {
                CJROrderSummaryProductDetail productDetail = ((CJROrderedCart) obj).getProductDetail();
                if (productDetail == null || (attributes = productDetail.getAttributes()) == null || (string = attributes.getPayTypeLabel()) == null) {
                    string = context.getString(net.one97.paytm.recharge.Gyx10a.other_items);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                Object arrayList2 = linkedHashMap.get(string);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(string, arrayList2);
                }
                ((List) arrayList2).add(obj);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = ((List) entry.getValue()).size() == 1 ? (String) entry.getKey() : entry.getKey() + " (" + ((List) entry.getValue()).size() + ")";
                Iterator it4 = ((Iterable) entry.getValue()).iterator();
                double d19 = d11;
                while (it4.hasNext()) {
                    String aggregateItemPrice4 = ((CJROrderedCart) it4.next()).getAggregateItemPrice();
                    Intrinsics.checkNotNullExpressionValue(aggregateItemPrice4, "getAggregateItemPrice(...)");
                    d19 += Double.parseDouble(aggregateItemPrice4);
                }
                d10 += d19;
                arrayList.add(new Pair(str, Double.valueOf(d19)));
            }
            CJROrderedCart cJROrderedCartZnIff = viewModel.znIff();
            Object metaDataResponse = cJROrderedCartZnIff != null ? cJROrderedCartZnIff.getMetaDataResponse() : null;
            Map map = metaDataResponse instanceof Map ? (Map) metaDataResponse : null;
            Object obj2 = map != null ? map.get("platform_fee_additional_label") : null;
            String string5 = obj2 instanceof String ? (String) obj2 : null;
            if (string5 == null || string5.length() == 0) {
                string5 = context.getString(net.one97.paytm.recharge.Gyx10a.convenience_fee);
            }
            Object obj3 = map != null ? map.get("platform_fee_label_v2") : null;
            String string6 = obj3 instanceof String ? (String) obj3 : null;
            if (string6 == null || string6.length() == 0) {
                string6 = context.getString(net.one97.paytm.recharge.Gyx10a.platform_fee);
            }
            if (d12 > d11) {
                arrayList.add(new Pair(string6, Double.valueOf(d12)));
            }
            if (d13 > d11) {
                arrayList.add(new Pair(string5, Double.valueOf(d13)));
            }
            return new Pair(Double.valueOf(d10), arrayList);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.GU39Hcg {
        public final /* synthetic */ ArrayList njNibPNp;

        public MY3jR(ArrayList arrayList) {
            this.njNibPNp = arrayList;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return this.njNibPNp.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(RFQ3AA8 holder, int i10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Object obj = this.njNibPNp.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            holder.n84TFkA9((Pair) obj);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public RFQ3AA8 onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(net.one97.paytm.recharge.SFMiYa.content_os_order_details_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new RFQ3AA8(viewInflate);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final TextView njNibPNp;
        public final CJRAmountView vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.njNibPNp = (TextView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.order_detail_item_name);
            this.vo5p9AUA = (CJRAmountView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.order_detail_item_amount);
        }

        public final void n84TFkA9(Pair pair) {
            Intrinsics.checkNotNullParameter(pair, "pair");
            this.njNibPNp.setText((CharSequence) pair.getFirst());
            if (((Number) pair.getSecond()).doubleValue() == 0.0d) {
                this.vo5p9AUA.setText((CharSequence) this.itemView.getContext().getString(net.one97.paytm.recharge.Gyx10a.recharge_deals_free));
            } else {
                this.vo5p9AUA.setText(AL02fFI.c1pvtY(String.valueOf(((Number) pair.getSecond()).doubleValue()), true));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRFailedPendingOrderDetailsView(Context context, CJROrderedCart orderedItem, CJROrderSummaryViewModel viewModel, boolean z10, boolean z11, p298jm.RFQ3AA8 rfq3aa8) {
        CharSequence text;
        TextView textView;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.orderedItem = orderedItem;
        this.viewModel = viewModel;
        this.showOtherItemsExplicitly = z10;
        this.showOnlyItemDetails = z11;
        this.actionListener = rfq3aa8;
        LayoutInflater.from(context).inflate(net.one97.paytm.recharge.SFMiYa.content_os_order_details, (ViewGroup) this, true);
        this.operator_name = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.operator_name);
        this.header_order_details = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.header_order_details);
        this.recharge_amount = (CJRAmountView) findViewById(net.one97.paytm.recharge.VVpVRy.recharge_amount);
        this.recharge_number = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.recharge_number);
        this.order_id = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.order_id);
        this.action_view_payment_details = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.action_view_payment_details);
        this.group_payment_details = (Group) findViewById(net.one97.paytm.recharge.VVpVRy.group_payment_details);
        this.other_items_recycler = (RecyclerView) findViewById(net.one97.paytm.recharge.VVpVRy.other_items_recycler);
        this.total_amount = (CJRAmountView) findViewById(net.one97.paytm.recharge.VVpVRy.total_amount);
        CJROrderSummary orderSummary = viewModel.getOrderSummary();
        Intrinsics.checkNotNull(orderSummary);
        TextView textView2 = this.header_order_details;
        if (textView2 != null) {
            textView2.setText(z11 ? context.getString(net.one97.paytm.recharge.Gyx10a.v8_os_order_details_header_2) : context.getString(net.one97.paytm.recharge.Gyx10a.v8_os_order_details_header_1));
        }
        if (z11) {
            TextView textView3 = this.operator_name;
            if (textView3 != null) {
                textView3.setText(viewModel.n84TFkA9(context, orderedItem));
            }
            TextView textView4 = this.recharge_number;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
        } else {
            TextView textView5 = this.operator_name;
            if (textView5 != null) {
                textView5.setText(viewModel.pv6OM(context, orderedItem));
            }
            TextView textView6 = this.recharge_number;
            if (textView6 != null) {
                textView6.setText(viewModel.xAepMXB(context, orderedItem));
            }
            TextView textView7 = this.recharge_number;
            if (textView7 != null && (text = textView7.getText()) != null && text.length() == 0 && (textView = this.recharge_number) != null) {
                textView.setVisibility(8);
            }
        }
        if (z11 || viewModel.kHUok5hr().size() == 1) {
            CJRAmountView cJRAmountView = this.recharge_amount;
            if (cJRAmountView != null) {
                cJRAmountView.setText((CharSequence) viewModel.zPJpxWz(context, orderedItem));
            }
        } else {
            CJRAmountView cJRAmountView2 = this.recharge_amount;
            if (cJRAmountView2 != null) {
                cJRAmountView2.setText((CharSequence) viewModel.oqgjooY(context));
            }
        }
        TextView textView8 = this.order_id;
        if (textView8 != null) {
            textView8.setText(viewModel.oZ7qYn(context));
        }
        String aggregateItemPrice = orderedItem.getAggregateItemPrice();
        Intrinsics.checkNotNullExpressionValue(aggregateItemPrice, "getAggregateItemPrice(...)");
        double d10 = Double.parseDouble(aggregateItemPrice);
        if (orderSummary.getOrderStatus() == 2) {
            if (z11 || viewModel.zY0gbzI().isEmpty()) {
                return;
            }
            TextView textView9 = this.action_view_payment_details;
            textView9 = textView9 == null ? null : textView9;
            if (textView9 != null) {
                textView9.setVisibility(0);
            }
            if (textView9 != null) {
                textView9.setOnClickListener(this);
                return;
            }
            return;
        }
        if (z11 || !z10) {
            return;
        }
        Pair pairEszJ2B0a = INSTANCE.eszJ2B0a(context, viewModel);
        double dDoubleValue = d10 + ((Number) pairEszJ2B0a.getFirst()).doubleValue();
        ArrayList arrayList = (ArrayList) pairEszJ2B0a.getSecond();
        RecyclerView recyclerView = this.other_items_recycler;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        RecyclerView recyclerView2 = this.other_items_recycler;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(context));
        }
        RecyclerView recyclerView3 = this.other_items_recycler;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(new MY3jR(arrayList));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        CJRAmountView cJRAmountView3 = this.total_amount;
        if (cJRAmountView3 != null) {
            cJRAmountView3.setText((CharSequence) context.getString(net.one97.paytm.recharge.Gyx10a.price_container_re_v8, AL02fFI.c1pvtY(String.valueOf(dDoubleValue), true)));
        }
        Group group = this.group_payment_details;
        if (group != null) {
            group.setVisibility(0);
        }
    }

    public static final void qLLw0g(View view, DialogInterface dialogInterface) {
        view.setClickable(true);
        view.setEnabled(true);
    }

    public final p298jm.RFQ3AA8 getActionListener() {
        return this.actionListener;
    }

    public final CJROrderedCart getOrderedItem() {
        return this.orderedItem;
    }

    public final boolean getShowOnlyItemDetails() {
        return this.showOnlyItemDetails;
    }

    public final boolean getShowOtherItemsExplicitly() {
        return this.showOtherItemsExplicitly;
    }

    public final CJROrderSummaryViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(final View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = net.one97.paytm.recharge.VVpVRy.action_view_payment_details;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            v10.setClickable(false);
            v10.setEnabled(false);
            p298jm.RFQ3AA8 rfq3aa8 = this.actionListener;
            if (rfq3aa8 != null) {
                rfq3aa8.rNBr2J6(this.viewModel, new DialogInterface.OnDismissListener() { // from class: net.one97.paytm.recharge.ordersummary.widget.MY3jR
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        CJRFailedPendingOrderDetailsView.qLLw0g(v10, dialogInterface);
                    }
                });
            }
        }
    }
}
