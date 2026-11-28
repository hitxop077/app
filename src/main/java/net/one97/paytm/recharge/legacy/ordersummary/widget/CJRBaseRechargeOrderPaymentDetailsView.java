package net.one97.paytm.recharge.legacy.ordersummary.widget;

import Ml.JQAVH;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import fc6oya3h.RFQ3AA8;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryPayment;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONObject;
import p298jm.GU39Hcg;
import p360lm.LNd998w;
import p497q7.Lx1jI;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "Needs to be merged with CJROrderPaymentDetailsViewV8")
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001hB7\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fB!\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0018\u0010\u0013J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010 \u001a\u00060\u001fR\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0011H\u0014¢\u0006\u0004\b \u0010!J+\u0010&\u001a\u00020\u00142\n\u0010\"\u001a\u00060\u001fR\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0011H\u0014¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u00020\u00142\n\u0010\"\u001a\u00060\u001fR\u00020\u0000H\u0014¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0014¢\u0006\u0004\b+\u0010,J+\u00102\u001a\u00020\u00142\u0006\u0010-\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J;\u00108\u001a\u00020\u00142\u0006\u0010-\u001a\u00020*2\u0006\u00104\u001a\u00020\u00112\b\u00105\u001a\u0004\u0018\u00010.2\u0006\u00107\u001a\u0002062\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010:\u001a\u00020\u00142\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0014H\u0002¢\u0006\u0004\b<\u0010\u0016J\u0019\u0010>\u001a\u00020\u00142\b\u0010=\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0014H\u0002¢\u0006\u0004\b@\u0010\u0016J\u0019\u0010B\u001a\u00020\u00142\b\u0010A\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\bB\u0010?R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bO\u0010L\u001a\u0004\bP\u0010NR\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bQ\u0010L\u001a\u0004\bR\u0010NR\u0016\u0010T\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010LR$\u0010\\\u001a\u0004\u0018\u00010U8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010_\u001a\u0004\u0018\u00010U8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b8\u0010W\u001a\u0004\b]\u0010Y\"\u0004\b^\u0010[R$\u0010g\u001a\u0004\u0018\u00010`8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010f¨\u0006i"}, d2 = {"Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseRechargeOrderPaymentDetailsView;", "Landroid/widget/LinearLayout;", "LMl/JQAVH;", "Ljm/GU39Hcg;", "Landroid/content/Context;", "context", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedCart", "", "showPromoCode", "showOperatorReferenceAndOrderId", "showOnlyOrderId", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;ZZZ)V", "(Landroid/content/Context;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "", "getLayoutResId", "()I", "", "osx7Pl0E", "()V", "ivfTYNl", "getAdapterLayout", "Landroidx/recyclerview/widget/RecyclerView$U080F;", "getItemDecorator", "()Landroidx/recyclerview/widget/RecyclerView$U080F;", "Landroid/view/ViewGroup;", "parent", "viewType", "Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseRechargeOrderPaymentDetailsView$MY3jR;", "oZ7qYn", "(Landroid/view/ViewGroup;I)Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseRechargeOrderPaymentDetailsView$MY3jR;", "holder", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryPayment;", "payMode", "position", "dUI84", "(Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseRechargeOrderPaymentDetailsView$MY3jR;Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryPayment;I)V", "eszJ2B0a", "(Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseRechargeOrderPaymentDetailsView$MY3jR;)V", "", "aXYSYCVY", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryPayment;)Ljava/lang/String;", Item.KEY_TAG, "Lcom/paytm/network/model/IJRPaytmDataModel;", "response", "", "hawkEyeModel", "sisiEl", "(Ljava/lang/String;Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/Object;)V", "statusCode", "model", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "pz7TsV", "(Ljava/lang/String;ILcom/paytm/network/model/IJRPaytmDataModel;Lcom/paytm/network/model/NetworkCustomError;Ljava/lang/Object;)V", "jac3rpKK", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "eLbhX59K", "orderId", "zDWsfFRp", "(Ljava/lang/String;)V", "rjljd6i", "contactMessage", "zPJpxWz", "njNibPNp", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "getViewModel", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "vo5p9AUA", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "getOrderedCart", "()Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "gmzPK", "Z", "getShowPromoCode", "()Z", "zYD7SXW6", "getShowOperatorReferenceAndOrderId", "xINpNt2d", "getShowOnlyOrderId", "fdmP9GD", "isViewVisible", "Landroid/widget/TextView;", "vskcqLTQ", "Landroid/widget/TextView;", "getTitleWithBackground", "()Landroid/widget/TextView;", "setTitleWithBackground", "(Landroid/widget/TextView;)V", "titleWithBackground", "getTitle", "setTitle", "title", "Landroid/view/View;", "dNE3s", "Landroid/view/View;", "getDividerView", "()Landroid/view/View;", "setDividerView", "(Landroid/view/View;)V", "dividerView", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJRBaseRechargeOrderPaymentDetailsView extends LinearLayout implements JQAVH, GU39Hcg {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public View dividerView;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isViewVisible;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final boolean showPromoCode;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView title;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final CJROrderedCart orderedCart;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView titleWithBackground;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final boolean showOnlyOrderId;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final boolean showOperatorReferenceAndOrderId;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.GU39Hcg {
        public final /* synthetic */ List vo5p9AUA;

        public AAnYcst(List list) {
            this.vo5p9AUA = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return this.vo5p9AUA.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(MY3jR holder, int i10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            CJRBaseRechargeOrderPaymentDetailsView.this.dUI84(holder, (CJROrderSummaryPayment) this.vo5p9AUA.get(i10), i10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return CJRBaseRechargeOrderPaymentDetailsView.this.oZ7qYn(parent, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final TextView gmzPK;
        public final TextView njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ CJRBaseRechargeOrderPaymentDetailsView xINpNt2d;
        public final TextView zYD7SXW6;

        public final TextView bsO5Vo() {
            return this.njNibPNp;
        }

        public final TextView n84TFkA9() {
            return this.zYD7SXW6;
        }

        public final TextView sMxPLer() {
            return this.vo5p9AUA;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CJRBaseRechargeOrderPaymentDetailsView cJRBaseRechargeOrderPaymentDetailsView, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.xINpNt2d = cJRBaseRechargeOrderPaymentDetailsView;
            View viewFindViewById = itemView.findViewById(VVpVRy.title);
            String str = qYkcJkCHDCbfS.DKxY;
            Intrinsics.checkNotNull(viewFindViewById, str);
            this.njNibPNp = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(VVpVRy.transaction_id);
            Intrinsics.checkNotNull(viewFindViewById2, str);
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(VVpVRy.card_number);
            Intrinsics.checkNotNull(viewFindViewById3, str);
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(VVpVRy.amount);
            Intrinsics.checkNotNull(viewFindViewById4, str);
            this.zYD7SXW6 = (TextView) viewFindViewById4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRBaseRechargeOrderPaymentDetailsView(Context context, CJROrderSummaryViewModel viewModel, CJROrderedCart orderedCart, boolean z10, boolean z11, boolean z12) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        this.viewModel = viewModel;
        this.orderedCart = orderedCart;
        this.showPromoCode = z10;
        this.showOperatorReferenceAndOrderId = z11;
        this.showOnlyOrderId = z12;
        if (viewModel.zY0gbzI().isEmpty()) {
            setVisibility(8);
            return;
        }
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        LayoutInflater.from(context).inflate(getLayoutResId(), (ViewGroup) this, true);
        osx7Pl0E();
        ivfTYNl();
        eLbhX59K();
        CJROrderSummary orderSummary = viewModel.getOrderSummary();
        Intrinsics.checkNotNull(orderSummary);
        zDWsfFRp(orderSummary.getId());
        setVisibility(this.isViewVisible ? 0 : 8);
    }

    public String aXYSYCVY(Context context, CJROrderSummaryPayment payMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        String string = context.getString(Gyx10a.price_container_re, Lx1jI.wtGiK9b(payMode.getPgAmount()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public void dUI84(MY3jR holder, CJROrderSummaryPayment payMode, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        TextView textViewBsO5Vo = holder.bsO5Vo();
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        String paymentBank = payMode.getPaymentBank();
        String paymentMethod = payMode.getPaymentMethod();
        Intrinsics.checkNotNullExpressionValue(paymentMethod, "getPaymentMethod(...)");
        textViewBsO5Vo.setText(cJROrderSummaryViewModel.qLLw0g(paymentBank, paymentMethod, getContext()));
        String bankTransactionId = payMode.getBankTransactionId();
        if (bankTransactionId == null || bankTransactionId.length() == 0) {
            holder.sMxPLer().setVisibility(8);
            eszJ2B0a(holder);
        } else {
            holder.sMxPLer().setVisibility(0);
            holder.sMxPLer().setText(getContext().getString(Gyx10a.colon_place_holder, getContext().getString(Gyx10a.transaction_id), payMode.getBankTransactionId()));
        }
        TextView textViewN84TFkA9 = holder.n84TFkA9();
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textViewN84TFkA9.setText(aXYSYCVY(context, payMode));
    }

    public final void eLbhX59K() {
        List listZY0gbzI = this.viewModel.zY0gbzI();
        if (listZY0gbzI.isEmpty()) {
            return;
        }
        this.isViewVisible = true;
        RecyclerView recyclerView = (RecyclerView) findViewById(VVpVRy.recycler_view);
        recyclerView.setVisibility(0);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new AAnYcst(listZY0gbzI));
        RecyclerView.U080F itemDecorator = getItemDecorator();
        if (itemDecorator != null) {
            recyclerView.addItemDecoration(itemDecorator);
        }
    }

    public void eszJ2B0a(MY3jR holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.itemView.setPadding(Lx1jI.bsO5Vo(20), Lx1jI.bsO5Vo(15), Lx1jI.bsO5Vo(20), 0);
    }

    public int getAdapterLayout() {
        return SFMiYa.content_recharge_order_payment_detail_item;
    }

    public final View getDividerView() {
        return this.dividerView;
    }

    public RecyclerView.U080F getItemDecorator() {
        Drawable drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(getContext(), Bv3FS.divider);
        if (drawableOsx7Pl0E != null) {
            drawableOsx7Pl0E.setColorFilter(RFQ3AA8.eLbhX59K(getContext(), net.one97.paytm.recharge.JQAVH.color_f3f7f8), PorterDuff.Mode.SRC_IN);
        }
        return new net.one97.paytm.common.widgets.GU39Hcg(1, drawableOsx7Pl0E, true);
    }

    public int getLayoutResId() {
        return SFMiYa.content_base_recharge_order_payment_details;
    }

    public final CJROrderedCart getOrderedCart() {
        return this.orderedCart;
    }

    public final boolean getShowOnlyOrderId() {
        return this.showOnlyOrderId;
    }

    public final boolean getShowOperatorReferenceAndOrderId() {
        return this.showOperatorReferenceAndOrderId;
    }

    public final boolean getShowPromoCode() {
        return this.showPromoCode;
    }

    public final TextView getTitle() {
        return this.title;
    }

    public final TextView getTitleWithBackground() {
        return this.titleWithBackground;
    }

    public final CJROrderSummaryViewModel getViewModel() {
        return this.viewModel;
    }

    public void ivfTYNl() {
        String promoCode;
        String promoText;
        if (!this.showPromoCode || (promoCode = this.orderedCart.getPromoCode()) == null || promoCode.length() == 0 || (promoText = this.orderedCart.getPromoText()) == null || promoText.length() == 0) {
            return;
        }
        this.isViewVisible = true;
        findViewById(VVpVRy.layout_promo_code).setVisibility(0);
        ((TextView) findViewById(VVpVRy.txt_promo_code)).setText(this.orderedCart.getPromoCode());
        ((TextView) findViewById(VVpVRy.txt_promo_description)).setText(this.orderedCart.getPromoText());
    }

    @Override // p298jm.GU39Hcg
    public void jac3rpKK(IJRPaytmDataModel response) {
        rjljd6i();
    }

    public MY3jR oZ7qYn(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(getContext()).inflate(getAdapterLayout(), parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new MY3jR(this, viewInflate);
    }

    public void osx7Pl0E() {
        setBackgroundColor(-1);
        this.title = (TextView) findViewById(VVpVRy.heading_without_background);
        this.titleWithBackground = (TextView) findViewById(VVpVRy.heading_with_background);
        this.dividerView = findViewById(VVpVRy.divider_view);
        TextView textView = this.titleWithBackground;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.title;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
    }

    @Override // Ml.JQAVH
    public void pz7TsV(String tag, int statusCode, IJRPaytmDataModel model, NetworkCustomError error, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(error, "error");
        rjljd6i();
    }

    public final void rjljd6i() {
        String payTypeDisplayLabel;
        CJRAttributes attributes;
        String payTypeDisplayLabel2;
        CJRAttributes attributes2;
        CJRAttributes attributes3;
        String operatorDisplayLabel;
        if (getContext() == null) {
            return;
        }
        View viewFindViewById = findViewById(VVpVRy.txt_operator_reference_id);
        TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        CJRFullFillmentObject fullFillmentOject = this.orderedCart.getFullFillmentOject();
        JSONObject fullFillment = fullFillmentOject != null ? fullFillmentOject.getFullFillment() : null;
        String string = (!(fullFillment != null ? fullFillment.has("operator") : false) || fullFillment == null) ? null : fullFillment.getString("operator");
        String string2 = (!(fullFillment != null ? fullFillment.has(p497q7.SFMiYa.FULLFILLMENT_KEY_OPERATOR_REF_ID) : false) || fullFillment == null) ? null : fullFillment.getString(p497q7.SFMiYa.FULLFILLMENT_KEY_OPERATOR_REF_ID);
        if (fullFillment != null ? fullFillment.has(p497q7.SFMiYa.FULLFILLMENT_KEY_OPERATOR_REF_NUMBER) : false) {
            string2 = fullFillment != null ? fullFillment.getString(p497q7.SFMiYa.FULLFILLMENT_KEY_OPERATOR_REF_NUMBER) : null;
        }
        CJROrderSummaryProductDetail productDetail = this.orderedCart.getProductDetail();
        if (productDetail != null && (attributes3 = productDetail.getAttributes()) != null && (operatorDisplayLabel = attributes3.getOperatorDisplayLabel()) != null) {
            string = operatorDisplayLabel;
        }
        if (string2 == null || string2.length() == 0) {
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (textView != null) {
                Context context = getContext();
                int i10 = Gyx10a.recharge_details_operator_contact_customer_care;
                CJROrderSummaryProductDetail productDetail2 = this.orderedCart.getProductDetail();
                if (productDetail2 == null || (attributes = productDetail2.getAttributes()) == null || (payTypeDisplayLabel = attributes.getPayTypeDisplayLabel()) == null) {
                    payTypeDisplayLabel = "";
                }
                if (string == null) {
                    string = "";
                }
                textView.setText(context.getString(i10, payTypeDisplayLabel, string));
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (textView != null) {
            Context context2 = getContext();
            int i11 = Gyx10a.recharge_details_operator_contact_referenceid;
            CJROrderSummaryProductDetail productDetail3 = this.orderedCart.getProductDetail();
            if (productDetail3 == null || (attributes2 = productDetail3.getAttributes()) == null || (payTypeDisplayLabel2 = attributes2.getPayTypeDisplayLabel()) == null) {
                payTypeDisplayLabel2 = "";
            }
            if (string == null) {
                string = "";
            }
            textView.setText(context2.getString(i11, payTypeDisplayLabel2, string, string2));
        }
    }

    public final void setDividerView(View view) {
        this.dividerView = view;
    }

    public final void setTitle(TextView textView) {
        this.title = textView;
    }

    public final void setTitleWithBackground(TextView textView) {
        this.titleWithBackground = textView;
    }

    @Override // Ml.JQAVH
    public void sisiEl(String tag, IJRPaytmDataModel response, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (response instanceof CJROSActionResponseV2) {
            zPJpxWz(((CJROSActionResponseV2) response).getMessage());
        }
    }

    public final void zDWsfFRp(String orderId) {
        CJRBaseRechargeOrderPaymentDetailsView cJRBaseRechargeOrderPaymentDetailsView;
        if (this.showOperatorReferenceAndOrderId) {
            LNd998w.MY3jR mY3jR = LNd998w.xnFvJEz;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            cJRBaseRechargeOrderPaymentDetailsView = this;
            mY3jR.zDWsfFRp(context, this.viewModel.getIsFromPostPaymentScreen(), this.viewModel.getScreenName()).uYRSwDm("tap_action", this.orderedCart, cJRBaseRechargeOrderPaymentDetailsView, this, p481pm.AAnYcst.eszJ2B0a.rtsRj());
        } else {
            cJRBaseRechargeOrderPaymentDetailsView = this;
        }
        View viewFindViewById = findViewById(VVpVRy.txt_order_id);
        TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        if ((!cJRBaseRechargeOrderPaymentDetailsView.showOnlyOrderId && !cJRBaseRechargeOrderPaymentDetailsView.showOperatorReferenceAndOrderId) || orderId == null || orderId.length() == 0) {
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
        String string = getContext().getString(Gyx10a.recharge_details_orderid, orderId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ForegroundColorSpan(RFQ3AA8.eLbhX59K(getContext(), net.one97.paytm.recharge.JQAVH.color_222222)), StringsKt.indexOf$default((CharSequence) string, orderId, 0, false, 6, (Object) null), string.length(), 33);
        if (textView != null) {
            textView.setText(spannableString);
        }
    }

    public final void zPJpxWz(String contactMessage) {
        if (getContext() == null) {
            return;
        }
        if (contactMessage == null || contactMessage.length() == 0) {
            rjljd6i();
            return;
        }
        View viewFindViewById = findViewById(VVpVRy.txt_operator_reference_id);
        TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (textView != null) {
            textView.setText(contactMessage);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CJRBaseRechargeOrderPaymentDetailsView(Context context, CJROrderSummaryViewModel viewModel, CJROrderedCart orderedCart) {
        this(context, viewModel, orderedCart, false, false, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
    }
}
