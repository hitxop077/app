package Yl;

import Zl.Jg4Z0Io9;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketQRItemModel;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryActionURLParams;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.common.utils.EY5bX;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.model.utility.CJRUtilityAlertV2;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import p298jm.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001|B\u0007¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J)\u0010&\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020!H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020\u00132\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0018H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\u00132\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0018H\u0016¢\u0006\u0004\b1\u00100J-\u00103\u001a\u00020\u00132\u0006\u0010-\u001a\u00020,2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u00102\u001a\u00020\u001eH\u0016¢\u0006\u0004\b3\u00104J!\u00108\u001a\u00020\u00132\b\u00106\u001a\u0004\u0018\u0001052\u0006\u00107\u001a\u00020\u0018H\u0016¢\u0006\u0004\b8\u00109J+\u0010=\u001a\u00020\u00132\u0006\u0010:\u001a\u0002052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>J=\u0010C\u001a\u00020\u00132\u0006\u0010:\u001a\u0002052\u0006\u0010?\u001a\u00020!2\b\u0010@\u001a\u0004\u0018\u00010\u001c2\b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\bC\u0010DJ\u0019\u0010E\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u000205¢\u0006\u0004\bG\u0010HJ#\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u0018H\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0013H\u0002¢\u0006\u0004\bM\u0010\bJ\u0019\u0010P\u001a\u00020\u00132\b\u0010O\u001a\u0004\u0018\u00010NH\u0002¢\u0006\u0004\bP\u0010QJ'\u0010T\u001a\u00020\u00132\n\b\u0002\u0010R\u001a\u0004\u0018\u0001052\n\b\u0002\u0010S\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\bT\u0010UJ#\u0010V\u001a\u00020\u00132\b\u0010R\u001a\u0004\u0018\u0001052\b\u0010S\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\bV\u0010UJ\u000f\u0010W\u001a\u00020\u001eH\u0002¢\u0006\u0004\bW\u0010XR\u0016\u0010[\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010b\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u0018\u0010f\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010ZR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u001e\u0010p\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010v\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010ZR$\u0010{\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010Z\u001a\u0004\bx\u0010H\"\u0004\by\u0010z¨\u0006}"}, d2 = {"LYl/MY3jR;", "Lsd/HicDZW;", "LMl/JQAVH;", "Ljm/U080F;", "LZl/Jg4Z0Io9$AAnYcst;", "LYl/LNd998w$AAnYcst;", "Ljm/GU39Hcg;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;", "tickets", "wPmIc", "(Ljava/util/List;)V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "response", "", "jeZdGEk", "(Lcom/paytm/network/model/IJRPaytmDataModel;)Z", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "itemView", "position", "ymaVJO", "(Landroid/view/View;I)V", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryProductDetail;", Ac.RFQ3AA8.GTM_KEY_PRODUCT_DETAIL_ECOMMERCE_EVENT, "pass", "xAtQNfA", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryProductDetail;Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;)V", "rIHX3", "showTicketsInStack", "pCNha", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryProductDetail;Ljava/util/List;Z)V", "", "productName", "ticket", "nMgzJAb", "(Ljava/lang/String;Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;)V", Item.KEY_TAG, "", "hawkEyeModel", "sisiEl", "(Ljava/lang/String;Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/Object;)V", "statusCode", "model", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "pz7TsV", "(Ljava/lang/String;ILcom/paytm/network/model/IJRPaytmDataModel;Lcom/paytm/network/model/NetworkCustomError;Ljava/lang/Object;)V", "jac3rpKK", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "k1LND7E1", "()Ljava/lang/String;", "lF33E", "(Ljava/util/List;)Ljava/util/List;", "mEx3H", "(Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;)Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;", "tGEOvI2", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;", "tapAction", "fNlKEW8", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;)V", "catId", "orderId", "oBgel", "(Ljava/lang/String;Ljava/lang/String;)V", "oXxpXY", "dxmdhl6", "()Z", "njNibPNp", "Ljava/lang/String;", "mOrderId", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "vo5p9AUA", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "mOrderedCart", "gmzPK", "Z", "mFetchingTickets", "zYD7SXW6", "mShowProductsOnly", "xINpNt2d", "requestForScreen", "Landroidx/recyclerview/widget/RecyclerView;", "fdmP9GD", "Landroidx/recyclerview/widget/RecyclerView;", "mTicketsRecyclerView", "Lcom/airbnb/lottie/LottieAnimationView;", "vskcqLTQ", "Lcom/airbnb/lottie/LottieAnimationView;", "mLottieAnimationView", "Ljava/util/List;", p497q7.SFMiYa.EXTRA_ACTIVE_METRO_TICKETS, "Landroid/widget/TextView;", "dNE3s", "Landroid/widget/TextView;", "mTxtTitle", "i2VlO", "mProductName", "zigsCJW", "getActiveTicketsResponse", "setActiveTicketsResponse", "(Ljava/lang/String;)V", "activeTicketsResponse", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class MY3jR extends p562sd.HicDZW implements Ml.JQAVH, U080F, Jg4Z0Io9.AAnYcst, LNd998w.AAnYcst, p298jm.GU39Hcg {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView mTxtTitle;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public RecyclerView mTicketsRecyclerView;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean mFetchingTickets;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String mProductName;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String mOrderId = "";

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public List activeMetroTickets;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public CJROrderedCart mOrderedCart;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public LottieAnimationView mLottieAnimationView;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String requestForScreen;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean mShowProductsOnly;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String activeTicketsResponse;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Boolean.valueOf(StringsKt.equals("ACTIVE", ((CJRActiveMetroTicketQRItemModel) obj2).getStatus(), true)), Boolean.valueOf(StringsKt.equals("ACTIVE", ((CJRActiveMetroTicketQRItemModel) obj).getStatus(), true)));
        }
    }

    /* JADX INFO: renamed from: Yl.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0246MY3jR extends RecyclerView.GU39Hcg {
        public List njNibPNp;
        public final /* synthetic */ MY3jR vo5p9AUA;

        public C0246MY3jR(MY3jR mY3jR, List tickets) {
            Intrinsics.checkNotNullParameter(tickets, "tickets");
            this.vo5p9AUA = mY3jR;
            this.njNibPNp = tickets;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            if (this.vo5p9AUA.mShowProductsOnly) {
                return 1;
            }
            return this.njNibPNp.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int i10) {
            String productType;
            List list = this.njNibPNp;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((CJRActiveMetroTicketModel) obj).isPass()) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                productType = ((CJRActiveMetroTicketModel) arrayList.get(i10)).getProductType();
            } else if (this.njNibPNp.isEmpty()) {
                productType = null;
            } else {
                String subType = ((CJRActiveMetroTicketModel) this.njNibPNp.get(i10)).getSubType();
                productType = subType == null ? ((CJRActiveMetroTicketModel) this.njNibPNp.get(i10)).getProductType() : subType;
            }
            int iAXYSYCVY = CJRMetroUtils.AAnYcst.Companion.aXYSYCVY(productType);
            if (this.vo5p9AUA.mShowProductsOnly) {
                return iAXYSYCVY;
            }
            if (iAXYSYCVY == CJRMetroUtils.AAnYcst.MUMBAI_METRO_QR.getValue()) {
                return CJRMetroUtils.AAnYcst.MUMBAI_METRO_QR_TICKET.getValue();
            }
            if (iAXYSYCVY == CJRMetroUtils.AAnYcst.MUMBAI_METRO_TP.getValue()) {
                return CJRMetroUtils.AAnYcst.MUMBAI_METRO_TP_TICKET.getValue();
            }
            return iAXYSYCVY == CJRMetroUtils.AAnYcst.MUMBAI_METRO_SVP.getValue() ? CJRMetroUtils.AAnYcst.MUMBAI_METRO_SVP_TICKET.getValue() : CJRMetroUtils.AAnYcst.NONE.getValue();
        }

        public final void qLLw0g(List tickets) {
            Intrinsics.checkNotNullParameter(tickets, "tickets");
            List list = this.njNibPNp;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel>");
            ArrayList arrayList = (ArrayList) list;
            arrayList.clear();
            arrayList.addAll(tickets);
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(Jg4Z0Io9 holder, int i10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            CJROrderedCart cJROrderedCart = this.vo5p9AUA.mOrderedCart;
            holder.bsO5Vo(cJROrderedCart != null ? cJROrderedCart.getProductDetail() : null, this.vo5p9AUA.mShowProductsOnly ? this.njNibPNp : CollectionsKt.listOf(this.njNibPNp.get(i10)));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public Jg4Z0Io9 onCreateViewHolder(ViewGroup parent, int i10) {
            String string;
            CJROrderSummaryProductDetail productDetail;
            CJROrderSummaryProductDetail productDetail2;
            Intrinsics.checkNotNullParameter(parent, "parent");
            CJRMetroUtils.Companion companion = CJRMetroUtils.eszJ2B0a;
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CJROrderedCart cJROrderedCart = this.vo5p9AUA.mOrderedCart;
            if (cJROrderedCart == null || (productDetail2 = cJROrderedCart.getProductDetail()) == null || (string = Long.valueOf(productDetail2.getCategoryId()).toString()) == null) {
                string = "";
            }
            CJROrderedCart cJROrderedCart2 = this.vo5p9AUA.mOrderedCart;
            if (companion.mK94T(context, string, (cJROrderedCart2 == null || (productDetail = cJROrderedCart2.getProductDetail()) == null) ? -1L : productDetail.getId())) {
                Jg4Z0Io9.MY3jR mY3jR = Jg4Z0Io9.vskcqLTQ;
                LayoutInflater layoutInflater = this.vo5p9AUA.getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
                return mY3jR.aXYSYCVY(layoutInflater, parent, this.vo5p9AUA, i10);
            }
            Jg4Z0Io9.MY3jR mY3jR2 = Jg4Z0Io9.vskcqLTQ;
            View viewInflate = this.vo5p9AUA.getLayoutInflater().inflate(net.one97.paytm.recharge.SFMiYa.active_metro_ticket_item, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return mY3jR2.eszJ2B0a(viewInflate, this.vo5p9AUA, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) obj2;
            List<CJRActiveMetroTicketQRItemModel> qrCodes = cJRActiveMetroTicketModel.getQrCodes();
            Intrinsics.checkNotNullExpressionValue(qrCodes, "getQrCodes(...)");
            Boolean boolValueOf = Boolean.valueOf(!qrCodes.isEmpty() && StringsKt.equals("ACTIVE", cJRActiveMetroTicketModel.getQrCodes().get(0).getStatus(), true));
            CJRActiveMetroTicketModel cJRActiveMetroTicketModel2 = (CJRActiveMetroTicketModel) obj;
            List<CJRActiveMetroTicketQRItemModel> qrCodes2 = cJRActiveMetroTicketModel2.getQrCodes();
            Intrinsics.checkNotNullExpressionValue(qrCodes2, "getQrCodes(...)");
            return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(!qrCodes2.isEmpty() && StringsKt.equals("ACTIVE", cJRActiveMetroTicketModel2.getQrCodes().get(0).getStatus(), true)));
        }
    }

    public static /* synthetic */ void zECWbFJ(MY3jR mY3jR, String str, String str2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openQRBottomSheet");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        mY3jR.oBgel(str, str2);
    }

    public final boolean dxmdhl6() {
        return Intrinsics.areEqual(this.requestForScreen, "Order_history");
    }

    public final void fNlKEW8(CJROrderSummaryAction tapAction) {
        CJROrderSummaryActionURLParams urlParams;
        String url;
        CardView cardView;
        if (tapAction == null || (urlParams = tapAction.getUrlParams()) == null || (url = urlParams.getUrl()) == null || url.length() == 0) {
            return;
        }
        this.mFetchingTickets = true;
        View view = getView();
        if (view != null && (cardView = (CardView) view.findViewById(net.one97.paytm.recharge.VVpVRy.progress_view)) != null) {
            cardView.setVisibility(0);
        }
        lm.LNd998w.MY3jR mY3jR = p360lm.LNd998w.xnFvJEz;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        mY3jR.eszJ2B0a(context, "").zPJpxWz("tap_action", tapAction, p481pm.AAnYcst.eszJ2B0a.oyaOvpOs(p451om.MY3jR.OS_TAP_ACTION, p451om.N1vNRFSd.UNDEFINED), this);
        CJRMetroUtils.eszJ2B0a.d3penA(false);
    }

    @Override // p298jm.U080F
    public boolean jeZdGEk(IJRPaytmDataModel response) {
        CJROrderedCart cJROrderedCart;
        if (response instanceof CJROrderSummary) {
            ArrayList<CJROrderedCart> orderedCartList = ((CJROrderSummary) response).getOrderedCartList();
            if (((orderedCartList == null || (cJROrderedCart = orderedCartList.get(0)) == null) ? null : cJROrderedCart.getTapAction()) != null) {
                return true;
            }
        }
        return false;
    }

    public final String k1LND7E1() {
        String lowerCase;
        String str;
        CJROrderSummaryProductDetail productDetail;
        String brandName;
        CJROrderedCart cJROrderedCart = this.mOrderedCart;
        if (cJROrderedCart == null || (productDetail = cJROrderedCart.getProductDetail()) == null || (brandName = productDetail.getBrandName()) == null) {
            lowerCase = null;
        } else {
            lowerCase = brandName.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        String lowerCase2 = p497q7.SFMiYa.MUMBAI_METRO.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (!Intrinsics.areEqual(lowerCase, lowerCase2)) {
            String lowerCase3 = "Delhi Metro".toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase3)) {
                String str2 = this.mProductName;
                if (str2 != null) {
                    String lowerCase4 = str2.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    if (lowerCase4 != null) {
                        String lowerCase5 = "Trip Pass".toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                        if (StringsKt.contains$default((CharSequence) lowerCase4, (CharSequence) lowerCase5, false, 2, (Object) null)) {
                            return "delhi metro trip pass";
                        }
                    }
                }
                String str3 = this.mProductName;
                if (str3 != null) {
                    String lowerCase6 = str3.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                    if (lowerCase6 != null) {
                        String lowerCase7 = "Metro QR Ticket".toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                        if (StringsKt.contains$default((CharSequence) lowerCase6, (CharSequence) lowerCase7, false, 2, (Object) null)) {
                            return "delhi metro qr";
                        }
                    }
                }
                return "";
            }
            String lowerCase8 = "Hyderabad Metro".toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase8, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase8) && (str = this.mProductName) != null) {
                String lowerCase9 = str.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase9, "toLowerCase(...)");
                if (lowerCase9 != null) {
                    String lowerCase10 = "Metro QR Ticket".toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase10, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase9, (CharSequence) lowerCase10, false, 2, (Object) null)) {
                        return "hyderabad metro qr";
                    }
                }
            }
        } else if (!TextUtils.isEmpty(this.mProductName)) {
            String str4 = this.mProductName;
            if (str4 != null) {
                String lowerCase11 = str4.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase11, "toLowerCase(...)");
                if (lowerCase11 != null) {
                    String lowerCase12 = "Trip Pass".toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase12, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase11, (CharSequence) lowerCase12, false, 2, (Object) null)) {
                        return "mumbai metro trip pass";
                    }
                }
            }
            String str5 = this.mProductName;
            if (str5 != null) {
                String lowerCase13 = str5.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase13, "toLowerCase(...)");
                if (lowerCase13 != null) {
                    String lowerCase14 = "Metro QR Ticket".toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase14, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase13, (CharSequence) lowerCase14, false, 2, (Object) null)) {
                        return Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_CATEGORY_MUMBAI_METRO_QR;
                    }
                }
            }
            String str6 = this.mProductName;
            if (str6 != null) {
                String lowerCase15 = str6.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase15, "toLowerCase(...)");
                if (lowerCase15 != null) {
                    String lowerCase16 = "Store Value Pass".toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase16, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase15, (CharSequence) lowerCase16, false, 2, (Object) null)) {
                        return "mumbai metro store value pass";
                    }
                }
            }
            return "";
        }
        return "";
    }

    public final List lF33E(List tickets) {
        List list = tickets;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            mEx3H((CJRActiveMetroTicketModel) it2.next());
        }
        return new ArrayList(CollectionsKt.sortedWith(list, new RFQ3AA8()));
    }

    public final CJRActiveMetroTicketModel mEx3H(CJRActiveMetroTicketModel ticket) {
        List<CJRActiveMetroTicketQRItemModel> qrCodes = ticket.getQrCodes();
        List listSortedWith = qrCodes != null ? CollectionsKt.sortedWith(qrCodes, new AAnYcst()) : null;
        List<CJRActiveMetroTicketQRItemModel> qrCodes2 = ticket.getQrCodes();
        ArrayList arrayList = qrCodes2 instanceof ArrayList ? (ArrayList) qrCodes2 : null;
        if (arrayList != null) {
            arrayList.clear();
        }
        if (arrayList != null) {
            Intrinsics.checkNotNull(listSortedWith);
            arrayList.addAll(listSortedWith);
        }
        return ticket;
    }

    @Override // Yl.LNd998w.AAnYcst
    public void nMgzJAb(String productName, CJRActiveMetroTicketModel ticket) {
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        try {
            Ql.AAnYcst.eszJ2B0a.ivfTYNl(getContext(), Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_CATEGORY_MUMBAI_METRO_QR, Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_VIEW_TICKET_CLICKED, "", "", Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_SCREEN_ACTIVE_TICKETS, "utility");
        } catch (Throwable unused) {
        }
        oBgel(p497q7.SFMiYa.METRO_CATEGORY_ID, ticket.getOrderId());
        CJROrderedCart cJROrderedCart = this.mOrderedCart;
        fNlKEW8(cJROrderedCart != null ? cJROrderedCart.getTapAction() : null);
    }

    public final void oBgel(String catId, String orderId) {
        String str = catId;
        if (p025am.MY3jR.INSTANCE.validateIsAlreadyClicked(this)) {
            return;
        }
        if (GTMLoader.eszJ2B0a.cSo0B(getContext(), str == null ? "" : str) && p497q7.SFMiYa.METRO_CATEGORY_ID.equals(str)) {
            if (str == null) {
                str = "";
            }
            oXxpXY(str, orderId);
        } else {
            p451om.AAnYcst aAnYcstOyaOvpOs = p481pm.AAnYcst.eszJ2B0a.oyaOvpOs(p451om.MY3jR.OS_TAP_ACTION, p451om.N1vNRFSd.UNDEFINED);
            aAnYcstOyaOvpOs.jAM6dcNA("View Tickets CTA not handled correctly");
            aAnYcstOyaOvpOs.n84TFkA9(new p451om.LNd998w(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, String.valueOf(str), null, 786431, null));
            ZQB7k.eszJ2B0a.eTQUrp(aAnYcstOyaOvpOs);
        }
    }

    public final void oXxpXY(String catId, String orderId) {
        if (catId == null || StringsKt.isBlank(catId)) {
            return;
        }
        Map<String, String> mapMapOf = MapsKt.mapOf(new Pair("order_id", orderId), new Pair("is_from_history", String.valueOf(dxmdhl6())));
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        cJRRechargeUtilities.launchDeeplinkOnRecreate(fragmentActivityRequireActivity, catId, mapMapOf);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1005 && resultCode == 1006) {
            CJROrderedCart cJROrderedCart = this.mOrderedCart;
            fNlKEW8(cJROrderedCart != null ? cJROrderedCart.getTapAction() : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.fragment_active_metro_tickets, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mFetchingTickets) {
            return;
        }
        tGEOvI2();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String ticketType;
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes2;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(net.one97.paytm.recharge.VVpVRy.tickets);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        this.mTicketsRecyclerView = (RecyclerView) viewFindViewById;
        this.mLottieAnimationView = (LottieAnimationView) view.findViewById(net.one97.paytm.recharge.VVpVRy.loading_threedots_lav);
        this.mTxtTitle = (TextView) view.findViewById(net.one97.paytm.recharge.VVpVRy.txt_title);
        Bundle arguments = getArguments();
        if (arguments == null || arguments.containsKey(p497q7.SFMiYa.EXTRA_ACTIVE_METRO_TICKETS)) {
            this.mShowProductsOnly = false;
            Bundle arguments2 = getArguments();
            this.mProductName = arguments2 != null ? arguments2.getString("operator") : null;
            Bundle arguments3 = getArguments();
            Serializable serializable = arguments3 != null ? arguments3.getSerializable(p497q7.SFMiYa.EXTRA_ACTIVE_METRO_TICKETS) : null;
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.collections.List<net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel>");
            List list = (List) serializable;
            this.activeMetroTickets = list;
            Intrinsics.checkNotNull(list);
            wPmIc(list);
            return;
        }
        CardView cardView = (CardView) view.findViewById(net.one97.paytm.recharge.VVpVRy.progress_view);
        if (cardView != null) {
            cardView.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView = this.mLottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation("Payments-Loader.json");
        }
        LottieAnimationView lottieAnimationView2 = this.mLottieAnimationView;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.loop(true);
        }
        LottieAnimationView lottieAnimationView3 = this.mLottieAnimationView;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.playAnimation();
        }
        Bundle arguments4 = getArguments();
        String str = "";
        if (arguments4 != null && (string2 = arguments4.getString("order_id", "")) != null) {
            str = string2;
        }
        this.mOrderId = str;
        Bundle arguments5 = getArguments();
        String str2 = "Payment";
        if (arguments5 != null && (string = arguments5.getString("From", "Payment")) != null) {
            str2 = string;
        }
        this.requestForScreen = str2;
        Bundle arguments6 = getArguments();
        Serializable serializable2 = arguments6 != null ? arguments6.getSerializable(p497q7.SFMiYa.CART_ITEM) : null;
        CJROrderedCart cJROrderedCart = serializable2 instanceof CJROrderedCart ? (CJROrderedCart) serializable2 : null;
        this.mOrderedCart = cJROrderedCart;
        if (cJROrderedCart != null) {
            cJROrderedCart.setOrderId(this.mOrderId);
        }
        this.mShowProductsOnly = true;
        CJROrderedCart cJROrderedCart2 = this.mOrderedCart;
        if (cJROrderedCart2 == null || (productDetail2 = cJROrderedCart2.getProductDetail()) == null || (attributes2 = productDetail2.getAttributes()) == null || (ticketType = attributes2.getConfigTicketType()) == null) {
            CJROrderedCart cJROrderedCart3 = this.mOrderedCart;
            ticketType = (cJROrderedCart3 == null || (productDetail = cJROrderedCart3.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null) ? null : attributes.getTicketType();
        }
        this.mProductName = ticketType;
        if (StringsKt.equals(CJRMetroUtils.eszJ2B0a.osx7Pl0E(), this.mProductName, true)) {
            TextView textView = this.mTxtTitle;
            if (textView != null) {
                Context context = getContext();
                textView.setText(context != null ? context.getString(Gyx10a.msg_metro_fetching_tickets) : null);
            }
        } else {
            TextView textView2 = this.mTxtTitle;
            if (textView2 != null) {
                Context context2 = getContext();
                textView2.setText(context2 != null ? context2.getString(Gyx10a.msg_metro_fetching_pass_details) : null);
            }
        }
        CJROrderedCart cJROrderedCart4 = this.mOrderedCart;
        if ((cJROrderedCart4 != null ? cJROrderedCart4.getTapAction() : null) != null) {
            CJROrderedCart cJROrderedCart5 = this.mOrderedCart;
            fNlKEW8(cJROrderedCart5 != null ? cJROrderedCart5.getTapAction() : null);
            return;
        }
        try {
            try {
                EY5bX.zDWsfFRp("fetch_order_detail", getContext(), this.requestForScreen, this.mOrderId, this, this, this, new Handler(Looper.getMainLooper()), 1, p481pm.AAnYcst.eszJ2B0a.oyaOvpOs(p451om.MY3jR.UNDEFINED, p451om.N1vNRFSd.UNDEFINED));
            } catch (IllegalStateException e10) {
                e = e10;
                e.getMessage();
            } catch (NullPointerException e11) {
                e = e11;
                e.getMessage();
            }
        } catch (IllegalStateException e12) {
            e = e12;
        } catch (NullPointerException e13) {
            e = e13;
        }
    }

    @Override // Zl.Jg4Z0Io9.AAnYcst
    public void pCNha(CJROrderSummaryProductDetail productDetail, List tickets, boolean showTicketsInStack) {
        ArrayList arrayList;
        String orderId;
        String str;
        String str2;
        String operatorName;
        Intrinsics.checkNotNullParameter(productDetail, "productDetail");
        Intrinsics.checkNotNullParameter(tickets, "tickets");
        try {
            if (tickets.size() > 1) {
                str = "view_all_clicked";
                str2 = Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_SCREEN_ALL_ACTIVE_TICKETS;
            } else {
                str = Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_VIEW_TICKET_CLICKED;
                str2 = Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_SCREEN_ACTIVE_TICKETS;
            }
            String str3 = str;
            String str4 = str2;
            Ql.AAnYcst aAnYcst = Ql.AAnYcst.eszJ2B0a;
            Context context = getContext();
            String strK1LND7E1 = k1LND7E1();
            CJRAttributes attributes = productDetail.getAttributes();
            if (attributes == null || (operatorName = attributes.getOperatorName()) == null) {
                operatorName = "";
            }
            aAnYcst.ivfTYNl(context, strK1LND7E1, str3, "operator_name = " + operatorName, "", str4, "utility");
        } catch (Throwable unused) {
        }
        List listLF33E = lF33E(tickets);
        Intrinsics.checkNotNull(listLF33E, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel>");
        ArrayList arrayList2 = (ArrayList) listLF33E;
        if (arrayList2 != null) {
            arrayList = new ArrayList();
            for (Object obj : arrayList2) {
                if (((CJRActiveMetroTicketModel) obj).getQrCodes() != null) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.size() != 1) {
            zECWbFJ(this, String.valueOf(productDetail.getCategoryId()), null, 2, null);
            return;
        }
        String strValueOf = String.valueOf(productDetail.getCategoryId());
        CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) CollectionsKt.getOrNull(arrayList, 0);
        if (cJRActiveMetroTicketModel == null || (orderId = cJRActiveMetroTicketModel.getOrderId()) == null) {
            orderId = this.mOrderId;
        }
        oBgel(strValueOf, orderId);
    }

    @Override // Ml.JQAVH
    public void pz7TsV(String tag, int statusCode, IJRPaytmDataModel model, NetworkCustomError error, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // Zl.Jg4Z0Io9.AAnYcst
    public void rIHX3(CJROrderSummaryProductDetail productDetail, CJRActiveMetroTicketModel pass) {
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(productDetail, "productDetail");
        Intrinsics.checkNotNullParameter(pass, "pass");
        CJRUtilityAlertV2 cJRUtilityAlertV2 = new CJRUtilityAlertV2();
        CJRAttributes attributes2 = productDetail.getAttributes();
        cJRUtilityAlertV2.setHeading(attributes2 != null ? attributes2.getAlert_heading() : null);
        CJRAttributes attributes3 = productDetail.getAttributes();
        cJRUtilityAlertV2.setMessage(attributes3 != null ? attributes3.getAlert_message() : null);
        cJRUtilityAlertV2.setPositive_btn_txt(getString(Gyx10a.confirm_re));
        Bundle bundle = new Bundle();
        bundle.putString("operator", this.mProductName);
        bundle.putSerializable("extra_home_data", cJRUtilityAlertV2);
        bundle.putSerializable(p497q7.SFMiYa.EXTRA_ACTIVE_METRO_TICKETS, pass);
        CJROrderedCart cJROrderedCart = this.mOrderedCart;
        bundle.putBoolean("is_cancellable", (cJROrderedCart == null || (productDetail2 = cJROrderedCart.getProductDetail()) == null || (attributes = productDetail2.getAttributes()) == null) ? false : attributes.isCancellable());
        if (getContext() != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            Fragment fragmentInstantiate = Fragment.instantiate(context, LNd998w.class.getName(), bundle);
            Intrinsics.checkNotNull(fragmentInstantiate, "null cannot be cast to non-null type net.one97.paytm.recharge.metro.fragment.FJRMetroGenerateQrCodeDialogFragment");
            LNd998w lNd998w = (LNd998w) fragmentInstantiate;
            lNd998w.oBgel(this);
            lNd998w.show(getChildFragmentManager(), LNd998w.class.getName());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Ml.JQAVH
    public void sisiEl(String tag, IJRPaytmDataModel response, Object hawkEyeModel) {
        CardView cardView;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (response != null) {
            if (response instanceof CJROrderSummary) {
                CJROrderedCart cJROrderedCart = this.mOrderedCart;
                if (cJROrderedCart == null) {
                    ArrayList<CJROrderedCart> orderedCartList = ((CJROrderSummary) response).getOrderedCartList();
                    CJROrderedCart cJROrderedCart2 = orderedCartList != null ? orderedCartList.get(0) : null;
                    this.mOrderedCart = cJROrderedCart2;
                    if (cJROrderedCart2 != null) {
                        cJROrderedCart2.setOrderId(this.mOrderId);
                    }
                } else {
                    Intrinsics.checkNotNull(cJROrderedCart);
                    synchronized (cJROrderedCart) {
                        try {
                            ArrayList<CJROrderedCart> orderedCartList2 = ((CJROrderSummary) response).getOrderedCartList();
                            CJROrderedCart cJROrderedCart3 = orderedCartList2 != null ? orderedCartList2.get(0) : null;
                            this.mOrderedCart = cJROrderedCart3;
                            if (cJROrderedCart3 != null) {
                                cJROrderedCart3.setOrderId(this.mOrderId);
                            }
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                CJROrderedCart cJROrderedCart4 = this.mOrderedCart;
                fNlKEW8(cJROrderedCart4 != null ? cJROrderedCart4.getTapAction() : null);
                return;
            }
            if (response instanceof CJROSActionResponseV2) {
                CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) response;
                this.activeTicketsResponse = new Gson().toJson(cJROSActionResponseV2);
                List listRJCQt16 = CJRMetroUtils.eszJ2B0a.rJCQt16(cJROSActionResponseV2.getTickets(), cJROSActionResponseV2.getPasses());
                if (listRJCQt16 == null || listRJCQt16.isEmpty()) {
                    return;
                }
                this.activeMetroTickets = listRJCQt16;
                String value = CJRMetroUtils.RFQ3AA8.PENALTY.getValue();
                List list = this.activeMetroTickets;
                Intrinsics.checkNotNull(list);
                if (value.equals(((CJRActiveMetroTicketModel) list.get(0)).getType())) {
                    List list2 = this.activeMetroTickets;
                    Intrinsics.checkNotNull(list2);
                    List<CJRActiveMetroTicketQRItemModel> qrCodes = ((CJRActiveMetroTicketModel) list2.get(0)).getQrCodes();
                    if (qrCodes != null && !qrCodes.isEmpty()) {
                        List list3 = this.activeMetroTickets;
                        Intrinsics.checkNotNull(list3);
                        for (CJRActiveMetroTicketQRItemModel cJRActiveMetroTicketQRItemModel : ((CJRActiveMetroTicketModel) list3.get(0)).getQrCodes()) {
                            String previousQrCodeId = cJRActiveMetroTicketQRItemModel.getPreviousQrCodeId();
                            if (isAdded() && getContext() != null && !TextUtils.isEmpty(previousQrCodeId) && "ACTIVE".equals(cJRActiveMetroTicketQRItemModel.getStatus())) {
                                CJRMetroUtils.Companion companion = CJRMetroUtils.eszJ2B0a;
                                Intrinsics.checkNotNull(previousQrCodeId);
                                List list4 = this.activeMetroTickets;
                                Intrinsics.checkNotNull(list4);
                                CJRActiveMetroTicketModel cJRActiveMetroTicketModel = (CJRActiveMetroTicketModel) list4.get(0);
                                Context context = getContext();
                                Intrinsics.checkNotNull(context);
                                companion.z3luKc(previousQrCodeId, cJRActiveMetroTicketModel, context);
                                break;
                            }
                        }
                    }
                }
                CJRMetroUtils.Companion companion2 = CJRMetroUtils.eszJ2B0a;
                List list5 = this.activeMetroTickets;
                Intrinsics.checkNotNull(list5);
                boolean zBsO5Vo = companion2.bsO5Vo(list5);
                net.one97.paytm.recharge.metro.utils.AAnYcst.MY3jR mY3jR = net.one97.paytm.recharge.metro.utils.AAnYcst.xINpNt2d;
                List list6 = this.activeMetroTickets;
                Intrinsics.checkNotNull(list6);
                mY3jR.eszJ2B0a(((CJRActiveMetroTicketModel) list6.get(0)).getProductId(), zBsO5Vo);
                List list7 = this.activeMetroTickets;
                CJROrderedCart cJROrderedCart5 = this.mOrderedCart;
                companion2.ceTXybVl(list7, cJROrderedCart5 != null ? cJROrderedCart5.getProductDetail() : null);
                this.mFetchingTickets = false;
                LottieAnimationView lottieAnimationView = this.mLottieAnimationView;
                if (lottieAnimationView != null) {
                    lottieAnimationView.cancelAnimation();
                }
                View view = getView();
                if (view != null && (cardView = (CardView) view.findViewById(net.one97.paytm.recharge.VVpVRy.progress_view)) != null) {
                    cardView.setVisibility(8);
                }
                tGEOvI2();
            }
        }
    }

    public final void tGEOvI2() {
        if (this.activeMetroTickets == null || getContext() == null) {
            return;
        }
        List list = this.activeMetroTickets;
        Intrinsics.checkNotNull(list);
        wPmIc(list);
    }

    public void wPmIc(List tickets) {
        Intrinsics.checkNotNullParameter(tickets, "tickets");
        RecyclerView recyclerView = this.mTicketsRecyclerView;
        if ((recyclerView != null ? recyclerView.getAdapter() : null) instanceof C0246MY3jR) {
            RecyclerView recyclerView2 = this.mTicketsRecyclerView;
            Intrinsics.checkNotNull(recyclerView2);
            RecyclerView.GU39Hcg adapter = recyclerView2.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type net.one97.paytm.recharge.metro.fragment.FJRActiveMetroTicketsFragment.CJRTicketsAdapter");
            ((C0246MY3jR) adapter).qLLw0g(new ArrayList(tickets));
            return;
        }
        RecyclerView recyclerView3 = this.mTicketsRecyclerView;
        if (recyclerView3 != null) {
            recyclerView3.setNestedScrollingEnabled(false);
        }
        RecyclerView recyclerView4 = this.mTicketsRecyclerView;
        if (recyclerView4 != null) {
            recyclerView4.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView5 = this.mTicketsRecyclerView;
        if (recyclerView5 != null) {
            recyclerView5.setAdapter(new C0246MY3jR(this, tickets));
        }
    }

    @Override // Zl.Jg4Z0Io9.AAnYcst
    public void xAtQNfA(CJROrderSummaryProductDetail productDetail, CJRActiveMetroTicketModel pass) {
        CJROrderedCart cJROrderedCart;
        Map<String, String> rechargeConfiguration;
        Map<String, String> rechargeConfiguration2;
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(productDetail, "productDetail");
        Intrinsics.checkNotNullParameter(pass, "pass");
        if (!(getContext() instanceof AJRechargeOrderSummaryActivity) || (cJROrderedCart = this.mOrderedCart) == null) {
            return;
        }
        if (cJROrderedCart != null && (rechargeConfiguration2 = cJROrderedCart.getRechargeConfiguration()) != null) {
            CJROrderedCart cJROrderedCart2 = this.mOrderedCart;
            boolean z10 = false;
            if (cJROrderedCart2 != null && (productDetail2 = cJROrderedCart2.getProductDetail()) != null && (attributes = productDetail2.getAttributes()) != null && !attributes.isProductDisabled()) {
                z10 = true;
            }
            rechargeConfiguration2.put("is_product_rechargable", String.valueOf(z10));
        }
        CJROrderedCart cJROrderedCart3 = this.mOrderedCart;
        if (cJROrderedCart3 != null && (rechargeConfiguration = cJROrderedCart3.getRechargeConfiguration()) != null) {
            rechargeConfiguration.put("is_for_order_history", "TRUE");
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
        CJROrderedCart cJROrderedCart4 = this.mOrderedCart;
        Intrinsics.checkNotNull(cJROrderedCart4);
        CJRBaseOrderSummaryActivity.iKLSkMU1((AJRechargeOrderSummaryActivity) context, cJROrderedCart4, true, false, false, 12, null);
    }

    @Override // Zl.Jg4Z0Io9.AAnYcst
    public void ymaVJO(View itemView, int position) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        try {
            Ql.AAnYcst.eszJ2B0a.ivfTYNl(getContext(), Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_CATEGORY_MUMBAI_METRO_QR, Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_VIEW_TICKET_CLICKED, "", "", Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_SCREEN_ACTIVE_TICKETS, "utility");
        } catch (Throwable unused) {
        }
        List list = this.activeMetroTickets;
        CJRActiveMetroTicketModel cJRActiveMetroTicketModel = list != null ? (CJRActiveMetroTicketModel) list.get(position) : null;
        oBgel(p497q7.SFMiYa.METRO_CATEGORY_ID, cJRActiveMetroTicketModel != null ? cJRActiveMetroTicketModel.getOrderId() : null);
    }

    @Override // p298jm.GU39Hcg
    public void jac3rpKK(IJRPaytmDataModel response) {
    }
}
