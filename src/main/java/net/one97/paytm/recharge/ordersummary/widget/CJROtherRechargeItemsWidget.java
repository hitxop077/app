package net.one97.paytm.recharge.ordersummary.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryActionURLParams;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRRefund;
import net.one97.paytm.common.entity.shopping.CJRTransactionDetails;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.common.widget.CJRAmountView;
import net.one97.paytm.recharge.common.widget.CJRCircleImageViewV8;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.storefront.modal.sfcommon.Item;
import p237hm.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0016\u0018\u0000 \u008c\u00012\u00020\u00012\u00020\u00022\u00020\u00032\f\u0012\b\u0012\u00060\u0005R\u00020\u00000\u00042\u00020\u0006:\u0004\u008d\u0001\u008e\u0001BC\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J=\u0010\u001e\u001a\u00020\u001d2\n\u0010\u0015\u001a\u00060\u0005R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\"\u0010!J\u0017\u0010%\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000bH\u0014¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000bH\u0014¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010(J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u000bH\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u00100J#\u00103\u001a\u00060\u0005R\u00020\u00002\u0006\u00102\u001a\u0002012\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b3\u00104J#\u00105\u001a\u00020\u001d2\n\u0010\u0015\u001a\u00060\u0005R\u00020\u00002\u0006\u0010+\u001a\u00020\u000bH\u0016¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u000f¢\u0006\u0004\b8\u00109J)\u0010:\u001a\u00020\u001d2\n\u0010\u0015\u001a\u00060\u0005R\u00020\u00002\u0006\u00107\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000b¢\u0006\u0004\b:\u0010;J)\u0010<\u001a\u00020\u001d2\n\u0010\u0015\u001a\u00060\u0005R\u00020\u00002\u0006\u00107\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000b¢\u0006\u0004\b<\u0010;J)\u0010=\u001a\u00020\u001d2\n\u0010\u0015\u001a\u00060\u0005R\u00020\u00002\u0006\u00107\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000b¢\u0006\u0004\b=\u0010;J)\u0010>\u001a\u00020\u001d2\n\u0010\u0015\u001a\u00060\u0005R\u00020\u00002\u0006\u00107\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000b¢\u0006\u0004\b>\u0010;J)\u0010?\u001a\u00020\u001d2\n\u0010\u0015\u001a\u00060\u0005R\u00020\u00002\u0006\u00107\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000b¢\u0006\u0004\b?\u0010;J\u001f\u0010A\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0014¢\u0006\u0004\bA\u0010BJ#\u0010G\u001a\u00020\u001d2\b\u0010D\u001a\u0004\u0018\u00010C2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ#\u0010K\u001a\u00020\u001d2\b\u0010J\u001a\u0004\u0018\u00010I2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u000bH\u0014¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u000bH\u0014¢\u0006\u0004\bO\u0010NJ\u0019\u0010R\u001a\u00020\u001d2\b\u0010Q\u001a\u0004\u0018\u00010PH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0018H\u0014¢\u0006\u0004\bT\u0010UJ-\u0010Y\u001a\u00020\u001d2\b\u0010@\u001a\u0004\u0018\u00010\u001b2\b\u0010D\u001a\u0004\u0018\u00010V2\b\u0010X\u001a\u0004\u0018\u00010WH\u0016¢\u0006\u0004\bY\u0010ZJ?\u0010\\\u001a\u00020\u001d2\b\u0010@\u001a\u0004\u0018\u00010\u001b2\u0006\u0010[\u001a\u00020\u000b2\b\u0010D\u001a\u0004\u0018\u00010V2\b\u0010J\u001a\u0004\u0018\u00010I2\b\u0010X\u001a\u0004\u0018\u00010WH\u0016¢\u0006\u0004\b\\\u0010]R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010(R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\be\u0010c\u001a\u0004\bf\u0010(R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\"\u0010v\u001a\u00020o8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR$\u0010~\u001a\u0004\u0018\u00010w8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R*\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u007f8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b\\\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R(\u0010\u008b\u0001\u001a\u00020\u00188\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0005\b\u0088\u0001\u0010U\"\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u008f\u0001"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/widget/CJROtherRechargeItemsWidget;", "Landroid/widget/RelativeLayout;", "Llm/LNd998w$N1vNRFSd;", "Landroid/view/View$OnClickListener;", "LMl/RFQ3AA8;", "Lnet/one97/paytm/recharge/ordersummary/widget/CJROtherRechargeItemsWidget$RFQ3AA8;", "LMl/JQAVH;", "Landroid/content/Context;", "context", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "", "viewType", "visibilityType", "", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedItems", "Ljm/RFQ3AA8;", "actionListener", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;IILjava/util/List;Ljm/RFQ3AA8;)V", "holder", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;", "action", "", "isAlert", "itemPosition", "", p497q7.SFMiYa.PAYTYPE_KEY_INSURANCE, "", "uYRSwDm", "(Lnet/one97/paytm/recharge/ordersummary/widget/CJROtherRechargeItemsWidget$RFQ3AA8;Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;ZILjava/lang/String;)V", "onDetachedFromWindow", "()V", "mTWLV", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "orderSummary", "jdF33N", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "getLayoutResId", "()I", "getAdapterResId", "getItemCount", "position", "", "getItemId", "(I)J", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "wtGiK9b", "(Landroid/view/ViewGroup;I)Lnet/one97/paytm/recharge/ordersummary/widget/CJROtherRechargeItemsWidget$RFQ3AA8;", "n84TFkA9", "(Lnet/one97/paytm/recharge/ordersummary/widget/CJROtherRechargeItemsWidget$RFQ3AA8;I)V", "orderedCart", "jAM6dcNA", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Z", "bsO5Vo", "(Lnet/one97/paytm/recharge/ordersummary/widget/CJROtherRechargeItemsWidget$RFQ3AA8;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;I)V", "eImdmIyv", "sMxPLer", "c1pvtY", "mK94T", Item.KEY_TAG, "uTIfLNK0", "(Ljava/lang/String;I)V", "Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "response", "Landroid/os/Bundle;", "requestData", "aXYSYCVY", "(Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;Landroid/os/Bundle;)V", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "eszJ2B0a", "(Lcom/paytm/network/model/NetworkCustomError;Landroid/os/Bundle;)V", "oyaOvpOs", "(I)V", "rtsRj", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "rJCQt16", "()Z", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "hawkEyeModel", "sisiEl", "(Ljava/lang/String;Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/Object;)V", "status", "pz7TsV", "(Ljava/lang/String;ILcom/paytm/network/model/IJRPaytmDataModel;Lcom/paytm/network/model/NetworkCustomError;Ljava/lang/Object;)V", "njNibPNp", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "getViewModel", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "vo5p9AUA", "I", "getViewType", "gmzPK", "getVisibilityType", "zYD7SXW6", "Ljava/util/List;", "getOrderedItems", "()Ljava/util/List;", "xINpNt2d", "Ljm/RFQ3AA8;", "getActionListener", "()Ljm/RFQ3AA8;", "Landroidx/recyclerview/widget/RecyclerView;", "fdmP9GD", "Landroidx/recyclerview/widget/RecyclerView;", "getMRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setMRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "mRecyclerView", "Landroidx/fragment/app/VVpVRy;", "vskcqLTQ", "Landroidx/fragment/app/VVpVRy;", "getDialogFragment", "()Landroidx/fragment/app/VVpVRy;", "setDialogFragment", "(Landroidx/fragment/app/VVpVRy;)V", "dialogFragment", "LRa/RFQ3AA8;", "LRa/RFQ3AA8;", "getDisposableOrderSummaryRes", "()LRa/RFQ3AA8;", "setDisposableOrderSummaryRes", "(LRa/RFQ3AA8;)V", "disposableOrderSummaryRes", "dNE3s", "Z", "getUpdateWithNewTapActionRes", "setUpdateWithNewTapActionRes", "(Z)V", "updateWithNewTapActionRes", "i2VlO", "LNd998w", "RFQ3AA8", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJROtherRechargeItemsWidget extends RelativeLayout implements lm.LNd998w.N1vNRFSd, View.OnClickListener, Ml.RFQ3AA8, Ml.JQAVH {
    public static final int zigsCJW = 0;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean updateWithNewTapActionRes;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public RecyclerView mRecyclerView;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int visibilityType;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Ra.RFQ3AA8 disposableOrderSummaryRes;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int viewType;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public androidx.fragment.app.VVpVRy dialogFragment;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final p298jm.RFQ3AA8 actionListener;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final List orderedItems;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ca3iT = 1;
    public static final int bBHqyf = 2;
    public static final int xnFvJEz = 3;
    public static final int cOkM2 = 4;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ta.LNd998w {
        public static final AAnYcst njNibPNp = new AAnYcst();

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.recharge.ordersummary.widget.CJROtherRechargeItemsWidget$LNd998w, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return CJROtherRechargeItemsWidget.bBHqyf;
        }

        public final int eLbhX59K() {
            return CJROtherRechargeItemsWidget.xnFvJEz;
        }

        public final int eszJ2B0a() {
            return CJROtherRechargeItemsWidget.ca3iT;
        }

        public final int ivfTYNl() {
            return CJROtherRechargeItemsWidget.zigsCJW;
        }

        public final int zDWsfFRp() {
            return CJROtherRechargeItemsWidget.cOkM2;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ta.LNd998w {
        public MY3jR() {
        }

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(CJROrderSummary cJROrderSummary) {
            CJROtherRechargeItemsWidget cJROtherRechargeItemsWidget = CJROtherRechargeItemsWidget.this;
            Intrinsics.checkNotNull(cJROrderSummary);
            cJROtherRechargeItemsWidget.jdF33N(cJROrderSummary);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ CJROtherRechargeItemsWidget ca3iT;
        public TextView dNE3s;
        public CJRAmountView fdmP9GD;
        public TextView gmzPK;
        public int i2VlO;
        public CJRCircleImageViewV8 njNibPNp;
        public p360lm.LNd998w pz7TsV;
        public ImageView vo5p9AUA;
        public ProgressBar vskcqLTQ;
        public TextView xINpNt2d;
        public TextView zYD7SXW6;
        public boolean zigsCJW;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(CJROtherRechargeItemsWidget cJROtherRechargeItemsWidget, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.ca3iT = cJROtherRechargeItemsWidget;
            this.i2VlO = -1;
            View viewFindViewById = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.img_deal);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type net.one97.paytm.recharge.common.widget.CJRCircleImageViewV8");
            this.njNibPNp = (CJRCircleImageViewV8) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.img_default);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
            this.vo5p9AUA = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.txt_deal);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.txt_merchant);
            Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
            this.zYD7SXW6 = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.txt_action);
            Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
            this.dNE3s = (TextView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.txt_status);
            Intrinsics.checkNotNull(viewFindViewById6, "null cannot be cast to non-null type android.widget.TextView");
            this.xINpNt2d = (TextView) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.txt_amount);
            Intrinsics.checkNotNull(viewFindViewById7, "null cannot be cast to non-null type net.one97.paytm.recharge.common.widget.CJRAmountView");
            this.fdmP9GD = (CJRAmountView) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.progress_bar);
            Intrinsics.checkNotNull(viewFindViewById8, "null cannot be cast to non-null type android.widget.ProgressBar");
            this.vskcqLTQ = (ProgressBar) viewFindViewById8;
            ((RelativeLayout) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.container_img_deal)).setOnClickListener(cJROtherRechargeItemsWidget);
        }

        public final CJRCircleImageViewV8 bsO5Vo() {
            return this.njNibPNp;
        }

        public final ProgressBar c1pvtY() {
            return this.vskcqLTQ;
        }

        public final p360lm.LNd998w eImdmIyv() {
            return this.pz7TsV;
        }

        public final TextView eTQUrp() {
            return this.gmzPK;
        }

        public final void fk0tr(int i10) {
            this.i2VlO = i10;
        }

        public final void jdF33N() {
            this.njNibPNp.setVisibility(8);
            this.vo5p9AUA.setVisibility(8);
            this.gmzPK.setVisibility(8);
            this.zYD7SXW6.setVisibility(8);
            this.xINpNt2d.setVisibility(8);
            this.fdmP9GD.setVisibility(8);
            this.vskcqLTQ.setVisibility(8);
            this.dNE3s.setVisibility(8);
            this.dNE3s.setEnabled(true);
            this.i2VlO = -1;
            this.zigsCJW = false;
        }

        public final CJRAmountView mK94T() {
            return this.fdmP9GD;
        }

        public final TextView n84TFkA9() {
            return this.dNE3s;
        }

        public final TextView nyeBEo() {
            return this.zYD7SXW6;
        }

        public final ImageView sMxPLer() {
            return this.vo5p9AUA;
        }

        public final TextView wtGiK9b() {
            return this.xINpNt2d;
        }

        public final void z3luKc(p360lm.LNd998w lNd998w) {
            this.pz7TsV = lNd998w;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CJROtherRechargeItemsWidget(Context context, CJROrderSummaryViewModel cJROrderSummaryViewModel, int i10, int i11, List list, p298jm.RFQ3AA8 rfq3aa8, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        int i13 = (i12 & 4) != 0 ? zigsCJW : i10;
        int i14 = (i12 & 8) != 0 ? 3 : i11;
        if ((i12 & 16) != 0) {
            list = i13 == ca3iT ? cJROrderSummaryViewModel.pYrsb() : i13 == bBHqyf ? cJROrderSummaryViewModel.bbHLTg0() : i13 == xnFvJEz ? cJROrderSummaryViewModel.kHUok5hr() : i13 == cOkM2 ? cJROrderSummaryViewModel.rGuJugJ() : cJROrderSummaryViewModel.mO2eijT();
        }
        this(context, cJROrderSummaryViewModel, i13, i14, list, rfq3aa8);
    }

    public static final void eTQUrp(CJROtherRechargeItemsWidget cJROtherRechargeItemsWidget, RFQ3AA8 rfq3aa8, int i10, View view) {
        String string;
        androidx.fragment.app.VVpVRy vVpVRy = cJROtherRechargeItemsWidget.dialogFragment;
        Intrinsics.checkNotNull(vVpVRy);
        vVpVRy.dismissAllowingStateLoss();
        Object tag = view.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type net.one97.paytm.common.entity.shopping.CJROrderSummaryAction");
        CJROrderSummaryAction cJROrderSummaryAction = (CJROrderSummaryAction) tag;
        if (cJROtherRechargeItemsWidget.viewType == bBHqyf) {
            Context context = cJROtherRechargeItemsWidget.getContext();
            Intrinsics.checkNotNull(context);
            string = context.getString(net.one97.paytm.recharge.Gyx10a.v8_os_other_items_insurance_title);
        } else {
            Context context2 = cJROtherRechargeItemsWidget.getContext();
            Intrinsics.checkNotNull(context2);
            string = context2.getString(net.one97.paytm.recharge.Gyx10a.bill_payment);
        }
        String str = string;
        Intrinsics.checkNotNull(str);
        cJROtherRechargeItemsWidget.uYRSwDm(rfq3aa8, cJROrderSummaryAction, cJROrderSummaryAction.getAlert() != null, i10, str);
    }

    public static final void nyeBEo(RFQ3AA8 rfq3aa8, CJROtherRechargeItemsWidget cJROtherRechargeItemsWidget, DialogInterface dialogInterface) {
        rfq3aa8.n84TFkA9().setEnabled(true);
        rfq3aa8.n84TFkA9().setClickable(true);
        cJROtherRechargeItemsWidget.actionListener.removeProgressDialog();
        rfq3aa8.c1pvtY().setVisibility(8);
    }

    public static final void yxejkub(RFQ3AA8 rfq3aa8, p206gm.XbU7b xbU7b, CJROtherRechargeItemsWidget cJROtherRechargeItemsWidget, int i10, CJROrderSummaryAction cJROrderSummaryAction, DialogInterface dialogInterface, int i11) {
        androidx.fragment.app.VVpVRy vVpVRy;
        if (i11 == -2) {
            rfq3aa8.n84TFkA9().setEnabled(true);
            rfq3aa8.n84TFkA9().setClickable(true);
            rfq3aa8.c1pvtY().setVisibility(8);
            xbU7b.dismiss();
            androidx.fragment.app.VVpVRy vVpVRy2 = cJROtherRechargeItemsWidget.dialogFragment;
            if (vVpVRy2 != null) {
                vVpVRy2.dismissAllowingStateLoss();
            }
            androidx.fragment.app.VVpVRy vVpVRy3 = cJROtherRechargeItemsWidget.dialogFragment;
            if (vVpVRy3 != null ? vVpVRy3.isVisible() : false) {
                return;
            }
            androidx.fragment.app.VVpVRy vVpVRy4 = cJROtherRechargeItemsWidget.dialogFragment;
            if ((vVpVRy4 != null ? vVpVRy4.isAdded() : false) || cJROtherRechargeItemsWidget.actionListener.getSupportFragmentManager() == null || (vVpVRy = cJROtherRechargeItemsWidget.dialogFragment) == null) {
                return;
            }
            FragmentManager supportFragmentManager = cJROtherRechargeItemsWidget.actionListener.getSupportFragmentManager();
            Intrinsics.checkNotNull(supportFragmentManager);
            vVpVRy.show(supportFragmentManager, p206gm.AAnYcst.INSTANCE.eszJ2B0a());
            return;
        }
        p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.q1ORKN("UNDEFINED");
        }
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.zPJpxWz("OS_TAP_ACTION");
        }
        Bundle bundle = new Bundle();
        bundle.putInt("position", i10);
        aAnYcstRtsRj.oyaOvpOs(bundle);
        p360lm.LNd998w lNd998wEImdmIyv = rfq3aa8.eImdmIyv();
        if (lNd998wEImdmIyv != null) {
            lNd998wEImdmIyv.zPJpxWz("fetch_hit_cancel_api", cJROrderSummaryAction, aAnYcstRtsRj, cJROtherRechargeItemsWidget);
        }
        xbU7b.dismiss();
        cJROtherRechargeItemsWidget.actionListener.aVvcBYIN();
        androidx.fragment.app.VVpVRy vVpVRy5 = cJROtherRechargeItemsWidget.dialogFragment;
        if (vVpVRy5 != null) {
            vVpVRy5.dismissAllowingStateLoss();
        }
    }

    @Override // lm.LNd998w.N1vNRFSd
    public void aXYSYCVY(CJROSActionResponseV2 response, Bundle requestData) {
        int i10 = requestData != null ? requestData.getInt("extra_intent_item_position", -1) : -1;
        if (i10 >= 0) {
            RecyclerView.GU39Hcg adapter = getMRecyclerView().getAdapter();
            Intrinsics.checkNotNull(adapter);
            if (i10 <= adapter.getItemCount()) {
                uTIfLNK0("fetch_order_detail", i10);
                return;
            }
        }
        rtsRj(i10);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    public final void bsO5Vo(RFQ3AA8 holder, CJROrderedCart orderedCart, int position) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        TextView textViewWtGiK9b = holder.wtGiK9b();
        lm.W7Cnq5.MY3jR mY3jR = p360lm.W7Cnq5.eszJ2B0a;
        String status = orderedCart.getStatus();
        if (status != null) {
            lowerCase = status.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        } else {
            lowerCase = "";
        }
        textViewWtGiK9b.setText(mY3jR.eszJ2B0a(lowerCase));
        holder.wtGiK9b().setVisibility(0);
        if (Intrinsics.areEqual(orderedCart.getItemStatus(), "7")) {
            holder.n84TFkA9().setOnClickListener(this);
        }
    }

    public final void c1pvtY(RFQ3AA8 holder, CJROrderedCart orderedCart, int position) {
        CJROSActionItemV2 cJROSActionItemV2;
        CJROSActionResponseV2 itemLevelActions;
        List<CJROSActionItemV2> actions;
        Object next;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        ((RelativeLayout) holder.itemView.findViewById(net.one97.paytm.recharge.VVpVRy.container_img_deal)).setVisibility(8);
        TextView textViewETQUrp = holder.eTQUrp();
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textViewETQUrp.setText(cJROrderSummaryViewModel.n84TFkA9(context, orderedCart));
        holder.n84TFkA9().setOnClickListener(this);
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) this.viewModel.getRechargeItemTapActionResMap().get(Long.valueOf(orderedCart.getId()));
        if (cJROSActionResponseV2 == null || (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) == null || (actions = itemLevelActions.getActions()) == null) {
            cJROSActionItemV2 = null;
        } else {
            Iterator<T> it2 = actions.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                CJROSActionItemV2 cJROSActionItemV3 = (CJROSActionItemV2) next;
                if (StringsKt.equals(CJROSActionItemV2.INSTANCE.getACTION_TYPE_VIEW_DETAILS(), cJROSActionItemV3.getmType(), true) && cJROSActionItemV3.getVisibilityMultiItem() == 1) {
                    break;
                }
            }
            cJROSActionItemV2 = (CJROSActionItemV2) next;
        }
        if (TextUtils.isEmpty(cJROSActionItemV2 != null ? cJROSActionItemV2.getLabel() : null)) {
            holder.n84TFkA9().setVisibility(0);
        } else {
            TextView textViewN84TFkA9 = holder.n84TFkA9();
            Intrinsics.checkNotNull(cJROSActionItemV2);
            textViewN84TFkA9.setText(cJROSActionItemV2.getLabel());
            if (CJROrderSummaryViewModel.nTsRtF9(this.viewModel, cJROSActionItemV2, this.visibilityType, false, 4, null)) {
                holder.n84TFkA9().setVisibility(0);
            } else {
                holder.n84TFkA9().setVisibility(8);
            }
        }
        holder.wtGiK9b().setVisibility(0);
        View view = holder.itemView;
        if (view instanceof ConstraintLayout) {
            ConstraintLayout constraintLayout = view instanceof ConstraintLayout ? (ConstraintLayout) view : null;
            androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
            rfq3aa8.mTWLV(constraintLayout);
            int i10 = net.one97.paytm.recharge.VVpVRy.divider;
            rfq3aa8.bsO5Vo(i10, p497q7.Lx1jI.bsO5Vo(8));
            rfq3aa8.oyaOvpOs(i10, 1, 0, 1, 0);
            rfq3aa8.rjljd6i(constraintLayout);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    public final void eImdmIyv(RFQ3AA8 holder, CJROrderedCart orderedCart, int position) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        TextView textViewWtGiK9b = holder.wtGiK9b();
        lm.W7Cnq5.MY3jR mY3jR = p360lm.W7Cnq5.eszJ2B0a;
        String status = orderedCart.getStatus();
        if (status != null) {
            lowerCase = status.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        } else {
            lowerCase = "";
        }
        textViewWtGiK9b.setText(mY3jR.eszJ2B0a(lowerCase));
        holder.wtGiK9b().setVisibility(0);
        if (Intrinsics.areEqual(orderedCart.getItemStatus(), "7")) {
            holder.n84TFkA9().setOnClickListener(this);
        }
    }

    @Override // lm.LNd998w.N1vNRFSd
    public void eszJ2B0a(NetworkCustomError error, Bundle requestData) {
        int i10 = requestData != null ? requestData.getInt("extra_intent_item_position", -1) : -1;
        if (i10 >= 0) {
            RecyclerView.GU39Hcg adapter = getMRecyclerView().getAdapter();
            Intrinsics.checkNotNull(adapter);
            if (i10 <= adapter.getItemCount()) {
                oyaOvpOs(i10);
                return;
            }
        }
        rtsRj(i10);
    }

    public final p298jm.RFQ3AA8 getActionListener() {
        return this.actionListener;
    }

    public int getAdapterResId() {
        return net.one97.paytm.recharge.SFMiYa.v8_content_os_deal_details_item;
    }

    public final androidx.fragment.app.VVpVRy getDialogFragment() {
        return this.dialogFragment;
    }

    public final Ra.RFQ3AA8 getDisposableOrderSummaryRes() {
        return this.disposableOrderSummaryRes;
    }

    @Override // Ml.RFQ3AA8
    public int getItemCount() {
        return this.orderedItems.size();
    }

    @Override // Ml.RFQ3AA8
    public long getItemId(int position) {
        return ((CJROrderedCart) this.orderedItems.get(position)).getId();
    }

    public int getLayoutResId() {
        return net.one97.paytm.recharge.SFMiYa.v8_content_os_deal_details;
    }

    public final RecyclerView getMRecyclerView() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        return null;
    }

    public final List<CJROrderedCart> getOrderedItems() {
        return this.orderedItems;
    }

    public final boolean getUpdateWithNewTapActionRes() {
        return this.updateWithNewTapActionRes;
    }

    public final CJROrderSummaryViewModel getViewModel() {
        return this.viewModel;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public final int getVisibilityType() {
        return this.visibilityType;
    }

    public final boolean jAM6dcNA(CJROrderedCart orderedCart) {
        boolean z10;
        ArrayList<CJRTransactionDetails> transactionDetails;
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        boolean z11 = false;
        if (orderedCart.getTapAction() != null) {
            if (this.viewType == xnFvJEz) {
                if (this.viewModel.getRechargeItemTapActionResMap().get(Long.valueOf(orderedCart.getId())) != null) {
                    if (this.updateWithNewTapActionRes && !Intrinsics.areEqual(orderedCart.getItemStatus(), "7")) {
                        CJRRefund refund = orderedCart.getRefund();
                        if ((refund == null || (transactionDetails = refund.getTransactionDetails()) == null) ? true : transactionDetails.isEmpty()) {
                        }
                    }
                }
            } else {
                z10 = this.viewModel.getRechargeItemTapActionResMap().get(Long.valueOf(orderedCart.getId())) == null || this.updateWithNewTapActionRes;
            }
            if (z10) {
                z11 = true;
            }
        }
        p481pm.AAnYcst.eszJ2B0a.dUI84("OtherItems: isTapActionReqRequired : Required = " + z11 + " Status = " + orderedCart.getItemStatus() + " Name = " + orderedCart.getName());
        return z11;
    }

    public void jdF33N(CJROrderSummary orderSummary) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        if (getContext() == null || this.actionListener.getSupportFragmentManager() == null) {
            return;
        }
        p481pm.AAnYcst.eszJ2B0a.dUI84("OtherItems: Notified order-summary response changed : ViewType = " + this.viewType);
        this.updateWithNewTapActionRes = true;
        RecyclerView.GU39Hcg adapter = getMRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    public final void mK94T(RFQ3AA8 holder, CJROrderedCart orderedCart, int position) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        TextView textViewWtGiK9b = holder.wtGiK9b();
        lm.W7Cnq5.MY3jR mY3jR = p360lm.W7Cnq5.eszJ2B0a;
        String status = orderedCart.getStatus();
        if (status != null) {
            lowerCase = status.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        } else {
            lowerCase = "";
        }
        textViewWtGiK9b.setText(mY3jR.eszJ2B0a(lowerCase));
        holder.wtGiK9b().setVisibility(0);
        holder.n84TFkA9().setVisibility(0);
        holder.n84TFkA9().setText(getContext().getString(net.one97.paytm.recharge.Gyx10a.view_details_re));
        holder.n84TFkA9().setOnClickListener(this);
    }

    public void mTWLV() {
        String string;
        CJRAttributes attributes;
        String string2;
        CJRAttributes attributes2;
        if (this.orderedItems.isEmpty()) {
            setVisibility(8);
            return;
        }
        setBackgroundColor(-1);
        LayoutInflater.from(getContext()).inflate(getLayoutResId(), (ViewGroup) this, true);
        int i10 = this.viewType;
        if (i10 == ca3iT) {
            ((TextView) findViewById(net.one97.paytm.recharge.VVpVRy.header_deal_details)).setText(getContext().getString(net.one97.paytm.recharge.Gyx10a.deals));
        } else if (i10 == bBHqyf) {
            ((TextView) findViewById(net.one97.paytm.recharge.VVpVRy.header_deal_details)).setText(getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_other_items_insurance_title));
        } else if (i10 == cOkM2) {
            ((TextView) findViewById(net.one97.paytm.recharge.VVpVRy.header_deal_details)).setText(getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_other_items_subscription_title));
        } else {
            String payTypeLabel = null;
            if (i10 == xnFvJEz) {
                CJROrderedCart cJROrderedCartZnIff = this.viewModel.znIff();
                Intrinsics.checkNotNull(cJROrderedCartZnIff);
                CJROrderSummaryProductDetail productDetail = cJROrderedCartZnIff.getProductDetail();
                if (productDetail != null && (attributes2 = productDetail.getAttributes()) != null) {
                    payTypeLabel = attributes2.getPayTypeLabel();
                }
                TextView textView = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.header_deal_details);
                if (TextUtils.isEmpty(payTypeLabel)) {
                    string2 = getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_recharge_items_title_default);
                } else {
                    lm.W7Cnq5.MY3jR mY3jR = p360lm.W7Cnq5.eszJ2B0a;
                    Intrinsics.checkNotNull(payTypeLabel);
                    String lowerCase = payTypeLabel.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    string2 = getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_recharge_items_title, mY3jR.eszJ2B0a(lowerCase));
                }
                textView.setText(string2);
            } else {
                TextView textView2 = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.header_deal_details);
                if (this.orderedItems.size() == 1) {
                    CJROrderSummaryProductDetail productDetail2 = ((CJROrderedCart) this.orderedItems.get(0)).getProductDetail();
                    if (productDetail2 != null && (attributes = productDetail2.getAttributes()) != null) {
                        payTypeLabel = attributes.getPayTypeLabel();
                    }
                    if (TextUtils.isEmpty(payTypeLabel)) {
                        string = getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_extra_items_title_default);
                    } else {
                        lm.W7Cnq5.MY3jR mY3jR2 = p360lm.W7Cnq5.eszJ2B0a;
                        Intrinsics.checkNotNull(payTypeLabel);
                        String lowerCase2 = payTypeLabel.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        string = mY3jR2.eszJ2B0a(lowerCase2);
                    }
                } else {
                    string = getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_extra_items_title_default);
                }
                textView2.setText(string);
            }
        }
        setMRecyclerView((RecyclerView) findViewById(net.one97.paytm.recharge.VVpVRy.recycler_view));
        getMRecyclerView().setNestedScrollingEnabled(false);
        getMRecyclerView().setLayoutManager(new LinearLayoutManager(getContext()));
        getMRecyclerView().setAdapter(new p115dm.MY3jR(this));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        List<CJROSActionItemV2> actions;
        CJROSActionItemV2 cJROSActionItemV2 = null;
        cJROSActionItemV2 = null;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = net.one97.paytm.recharge.VVpVRy.container_img_deal;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            p481pm.RFQ3AA8 rfq3aa8 = p481pm.RFQ3AA8.INSTANCE;
            if (rfq3aa8.validateIsAlreadyClicked(v10, rfq3aa8.getDELAY_1000_MILLI())) {
                return;
            }
            RecyclerView.GMtmhHQ gMtmhHQFindContainingViewHolder = getMRecyclerView().findContainingViewHolder(v10);
            int adapterPosition = gMtmhHQFindContainingViewHolder != null ? gMtmhHQFindContainingViewHolder.getAdapterPosition() : -1;
            if (adapterPosition > -1) {
                CJROrderSummaryProductDetail productDetail = ((CJROrderedCart) this.orderedItems.get(adapterPosition)).getProductDetail();
                if (TextUtils.isEmpty(productDetail != null ? productDetail.getURL() : null)) {
                    return;
                }
                CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                String url = productDetail.getURL();
                Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
                cJRRechargeUtilities.openDetailPage(url);
                return;
            }
            return;
        }
        int i11 = net.one97.paytm.recharge.VVpVRy.txt_action;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            RecyclerView.GMtmhHQ gMtmhHQFindContainingViewHolder2 = getMRecyclerView().findContainingViewHolder(v10);
            final RFQ3AA8 rfq3aa9 = gMtmhHQFindContainingViewHolder2 instanceof RFQ3AA8 ? (RFQ3AA8) gMtmhHQFindContainingViewHolder2 : null;
            if (rfq3aa9 == null) {
                return;
            }
            final int adapterPosition2 = rfq3aa9.getAdapterPosition();
            CJROrderedCart cJROrderedCart = (CJROrderedCart) this.orderedItems.get(adapterPosition2);
            CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) this.viewModel.getRechargeItemTapActionResMap().get(Long.valueOf(cJROrderedCart.getId()));
            if (cJROSActionResponseV2 != null && (actions = cJROSActionResponseV2.getActions()) != null) {
                cJROSActionItemV2 = (CJROSActionItemV2) CollectionsKt.getOrNull(actions, 0);
            }
            p481pm.RFQ3AA8 rfq3aa10 = p481pm.RFQ3AA8.INSTANCE;
            if (rfq3aa10.validateIsAlreadyClicked(v10, rfq3aa10.getDELAY_1000_MILLI())) {
                rfq3aa9.n84TFkA9().setEnabled(true);
                rfq3aa9.n84TFkA9().setClickable(true);
                this.actionListener.removeProgressDialog();
                rfq3aa9.c1pvtY().setVisibility(8);
                return;
            }
            p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
            aAnYcst.dUI84("OtherItems: Action button clicked : ViewType = " + this.viewType + " item = " + cJROrderedCart.getId() + " Position = " + adapterPosition2);
            int i12 = this.viewType;
            if (i12 == ca3iT) {
                rfq3aa9.n84TFkA9().setEnabled(false);
                rfq3aa9.c1pvtY().setVisibility(0);
                Bundle bundle = new Bundle();
                bundle.putInt("extra_intent_item_position", adapterPosition2);
                p360lm.LNd998w lNd998wEImdmIyv = rfq3aa9.eImdmIyv();
                if (lNd998wEImdmIyv != null) {
                    Intrinsics.checkNotNull(cJROSActionItemV2);
                    lNd998wEImdmIyv.q1ORKN("tab_action_view_or_redeem", cJROSActionItemV2, aAnYcst.rtsRj(), bundle);
                    return;
                }
                return;
            }
            if (i12 == cOkM2) {
                rfq3aa9.n84TFkA9().setEnabled(true);
                rfq3aa9.c1pvtY().setVisibility(8);
                return;
            }
            if (i12 == bBHqyf || i12 == zigsCJW) {
                if (this.viewModel.bsO5Vo(cJROrderedCart) || Intrinsics.areEqual(cJROrderedCart.getItemStatus(), "18")) {
                    p298jm.RFQ3AA8 rfq3aa11 = this.actionListener;
                    CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
                    rfq3aa11.gmzPK(cJROrderSummaryViewModel, cJROrderedCart, cJROrderSummaryViewModel.cNOKsX());
                    return;
                } else {
                    rfq3aa9.n84TFkA9().setEnabled(false);
                    rfq3aa9.n84TFkA9().setClickable(false);
                    this.dialogFragment = this.actionListener.jQ1un5PA(this.viewModel, cJROrderedCart, this.viewType, new View.OnClickListener() { // from class: net.one97.paytm.recharge.ordersummary.widget.JQAVH
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            CJROtherRechargeItemsWidget.eTQUrp(this.njNibPNp, rfq3aa9, adapterPosition2, view);
                        }
                    }, new DialogInterface.OnDismissListener() { // from class: net.one97.paytm.recharge.ordersummary.widget.Lx1jI
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            CJROtherRechargeItemsWidget.nyeBEo(rfq3aa9, this, dialogInterface);
                        }
                    });
                    return;
                }
            }
            if (i12 == xnFvJEz) {
                if (!Intrinsics.areEqual(cJROrderedCart.getItemStatus(), "7")) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("recharge.component.name", p237hm.VI3TfJlk.class.getName());
                    this.actionListener.gmzPK(this.viewModel, cJROrderedCart, bundle2);
                } else {
                    Bundle bundle3 = new Bundle();
                    bundle3.putSerializable(p497q7.SFMiYa.EXTRA_ORDERED_ITEM, this.viewModel.getOrderSummary());
                    bundle3.putString("recharge.component.name", FsJiNjAN.class.getName());
                    this.actionListener.gmzPK(this.viewModel, cJROrderedCart, bundle3);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Ra.RFQ3AA8 rfq3aa8 = this.disposableOrderSummaryRes;
        if (rfq3aa8 != null) {
            Intrinsics.checkNotNull(rfq3aa8);
            if (!rfq3aa8.isDisposed()) {
                Ra.RFQ3AA8 rfq3aa9 = this.disposableOrderSummaryRes;
                Intrinsics.checkNotNull(rfq3aa9);
                rfq3aa9.dispose();
            }
        }
        super.onDetachedFromWindow();
    }

    public void oyaOvpOs(int itemPosition) {
        RecyclerView.GU39Hcg adapter = getMRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.notifyItemChanged(itemPosition);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // Ml.JQAVH
    public void pz7TsV(String tag, int status, IJRPaytmDataModel response, NetworkCustomError error, Object hawkEyeModel) {
        Bundle bundleOZ7qYn;
        int i10;
        RFQ3AA8 rfq3aa8;
        Bundle bundleOZ7qYn2;
        int i11;
        p481pm.AAnYcst.eszJ2B0a.dUI84("OtherItems: handleErrorCode : ViewType = " + this.viewType + " tag = " + tag);
        if (tag != null) {
            switch (tag.hashCode()) {
                case -2088830009:
                    if (!tag.equals("fetch_order_detail")) {
                    }
                    if (!(hawkEyeModel instanceof p451om.AAnYcst) && (bundleOZ7qYn = ((p451om.AAnYcst) hawkEyeModel).oZ7qYn()) != null && (i10 = bundleOZ7qYn.getInt("position")) >= 0) {
                        RecyclerView.GU39Hcg adapter = getMRecyclerView().getAdapter();
                        Intrinsics.checkNotNull(adapter);
                        if (i10 <= adapter.getItemCount()) {
                            RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition = getMRecyclerView().findViewHolderForAdapterPosition(i10);
                            rfq3aa8 = gMtmhHQFindViewHolderForAdapterPosition instanceof RFQ3AA8 ? (RFQ3AA8) gMtmhHQFindViewHolderForAdapterPosition : null;
                            if (rfq3aa8 != null) {
                                rfq3aa8.n84TFkA9().setEnabled(true);
                                rfq3aa8.n84TFkA9().setClickable(true);
                                rfq3aa8.c1pvtY().setVisibility(8);
                                int i12 = this.viewType;
                                if ((i12 == bBHqyf || i12 == zigsCJW) && Intrinsics.areEqual("order.detail.after.cancel", tag)) {
                                    this.actionListener.removeProgressDialog();
                                }
                            }
                        }
                        break;
                    }
                    break;
                case -1673464151:
                    if (!tag.equals("order.detail.after.cancel")) {
                    }
                    if (!(hawkEyeModel instanceof p451om.AAnYcst)) {
                    }
                    break;
                case -1638371758:
                    if (!tag.equals("tap_action")) {
                    }
                    if (hawkEyeModel instanceof p451om.AAnYcst) {
                        p451om.AAnYcst aAnYcst = (p451om.AAnYcst) hawkEyeModel;
                        ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
                        bundleOZ7qYn2 = aAnYcst.oZ7qYn();
                        if (bundleOZ7qYn2 == null && (i11 = bundleOZ7qYn2.getInt("position")) >= 0) {
                            RecyclerView.GU39Hcg adapter2 = getMRecyclerView().getAdapter();
                            Intrinsics.checkNotNull(adapter2);
                            if (i11 <= adapter2.getItemCount()) {
                                RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition2 = getMRecyclerView().findViewHolderForAdapterPosition(i11);
                                rfq3aa8 = gMtmhHQFindViewHolderForAdapterPosition2 instanceof RFQ3AA8 ? (RFQ3AA8) gMtmhHQFindViewHolderForAdapterPosition2 : null;
                                if (rfq3aa8 != null) {
                                    int i13 = this.viewType;
                                    if (i13 == bBHqyf || i13 == zigsCJW) {
                                        rfq3aa8.n84TFkA9().setEnabled(true);
                                        rfq3aa8.n84TFkA9().setClickable(true);
                                        this.actionListener.removeProgressDialog();
                                        rfq3aa8.c1pvtY().setVisibility(8);
                                    } else if (i13 != ca3iT) {
                                        rfq3aa8.n84TFkA9().setEnabled(true);
                                        rfq3aa8.c1pvtY().setVisibility(8);
                                    } else {
                                        rfq3aa8.n84TFkA9().setEnabled(false);
                                        rfq3aa8.n84TFkA9().setVisibility(8);
                                        rfq3aa8.c1pvtY().setVisibility(8);
                                    }
                                }
                            }
                            break;
                        }
                    }
                    break;
                case 1912192806:
                    if (!tag.equals("fetch_hit_cancel_api")) {
                    }
                    if (hawkEyeModel instanceof p451om.AAnYcst) {
                        p451om.AAnYcst aAnYcst2 = (p451om.AAnYcst) hawkEyeModel;
                        ZQB7k.eszJ2B0a.eTQUrp(aAnYcst2);
                        bundleOZ7qYn2 = aAnYcst2.oZ7qYn();
                        if (bundleOZ7qYn2 == null) {
                        }
                    }
                    break;
            }
        }
    }

    public boolean rJCQt16() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0047  */
    public final void sMxPLer(RFQ3AA8 holder, CJROrderedCart orderedCart, int position) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        if (this.viewModel.bsO5Vo(orderedCart) || Intrinsics.areEqual(orderedCart.getItemStatus(), "18")) {
            androidx.core.widget.Lx1jI.mTWLV(holder.wtGiK9b(), net.one97.paytm.recharge.NUIvmoc.OSInsuranceStatusCancelled);
            TextView textViewWtGiK9b = holder.wtGiK9b();
            Context context = getContext();
            textViewWtGiK9b.setText(context != null ? context.getString(net.one97.paytm.recharge.Gyx10a.v8_os_status_item_cancelled) : null);
            holder.wtGiK9b().setVisibility(0);
            androidx.core.widget.Lx1jI.mTWLV(holder.n84TFkA9(), net.one97.paytm.recharge.NUIvmoc.OSRechargeItemViewRefundDetails);
            holder.n84TFkA9().setText(getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_status_item_cancelled_view_details));
            holder.n84TFkA9().setVisibility(0);
            holder.c1pvtY().setVisibility(8);
            holder.n84TFkA9().setOnClickListener(this);
            return;
        }
        holder.n84TFkA9().setVisibility(0);
        holder.c1pvtY().setVisibility(8);
        TextView textViewWtGiK9b2 = holder.wtGiK9b();
        lm.W7Cnq5.MY3jR mY3jR = p360lm.W7Cnq5.eszJ2B0a;
        String status = orderedCart.getStatus();
        if (status != null) {
            lowerCase = status.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        } else {
            lowerCase = "";
        }
        textViewWtGiK9b2.setText(mY3jR.eszJ2B0a(lowerCase));
        holder.wtGiK9b().setVisibility(0);
        holder.n84TFkA9().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), net.one97.paytm.recharge.JQAVH.color_os_blue));
        holder.n84TFkA9().setText(getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_other_items_insurance_view_policy_details));
        holder.n84TFkA9().setOnClickListener(this);
    }

    public final void setDialogFragment(androidx.fragment.app.VVpVRy vVpVRy) {
        this.dialogFragment = vVpVRy;
    }

    public final void setDisposableOrderSummaryRes(Ra.RFQ3AA8 rfq3aa8) {
        this.disposableOrderSummaryRes = rfq3aa8;
    }

    public final void setMRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.mRecyclerView = recyclerView;
    }

    public final void setUpdateWithNewTapActionRes(boolean z10) {
        this.updateWithNewTapActionRes = z10;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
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
        Bundle bundleOZ7qYn;
        int i10;
        Bundle bundleOZ7qYn2;
        int i11;
        CJROSActionItemV2 cJROSActionItemV2;
        List<CJROSActionItemV2> actions;
        Object next;
        CJROrderSummaryActionURLParams urlParams;
        p481pm.AAnYcst.eszJ2B0a.dUI84("OtherItems: onApiSuccess : ViewType = " + this.viewType + " tag = " + tag);
        if (tag != null) {
            CJROrderedCart cJROrderedCart = null;
            url = null;
            String url = null;
            Object obj = null;
            switch (tag.hashCode()) {
                case -2088830009:
                    if (!tag.equals("fetch_order_detail")) {
                    }
                    if (getContext() == null && (response instanceof CJROrderSummary)) {
                        if ((hawkEyeModel instanceof p451om.AAnYcst) && (bundleOZ7qYn = ((p451om.AAnYcst) hawkEyeModel).oZ7qYn()) != null && (i10 = bundleOZ7qYn.getInt("position")) >= 0) {
                            RecyclerView.GU39Hcg adapter = getMRecyclerView().getAdapter();
                            Intrinsics.checkNotNull(adapter);
                            if (i10 <= adapter.getItemCount()) {
                                CJROrderedCart cJROrderedCart2 = (CJROrderedCart) this.orderedItems.get(i10);
                                RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition = getMRecyclerView().findViewHolderForAdapterPosition(i10);
                                RFQ3AA8 rfq3aa8 = gMtmhHQFindViewHolderForAdapterPosition instanceof RFQ3AA8 ? (RFQ3AA8) gMtmhHQFindViewHolderForAdapterPosition : null;
                                if (rfq3aa8 != null) {
                                    rfq3aa8.n84TFkA9().setEnabled(true);
                                    rfq3aa8.n84TFkA9().setClickable(true);
                                    rfq3aa8.c1pvtY().setVisibility(8);
                                    int i12 = this.viewType;
                                    if ((i12 == bBHqyf || i12 == zigsCJW) && Intrinsics.areEqual("order.detail.after.cancel", tag)) {
                                        this.actionListener.removeProgressDialog();
                                        ArrayList<CJROrderedCart> orderedCartList = ((CJROrderSummary) response).getOrderedCartList();
                                        if (orderedCartList != null) {
                                            for (Object obj2 : orderedCartList) {
                                                if (((CJROrderedCart) obj2).getId() == cJROrderedCart2.getId()) {
                                                    obj = obj2;
                                                    cJROrderedCart = (CJROrderedCart) obj;
                                                }
                                            }
                                            cJROrderedCart = (CJROrderedCart) obj;
                                        }
                                        if (cJROrderedCart != null && (this.viewModel.bsO5Vo(cJROrderedCart) || Intrinsics.areEqual(cJROrderedCart.getItemStatus(), "18"))) {
                                            p298jm.RFQ3AA8 rfq3aa9 = this.actionListener;
                                            CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
                                            rfq3aa9.gmzPK(cJROrderSummaryViewModel, cJROrderedCart, cJROrderSummaryViewModel.cNOKsX());
                                        }
                                    }
                                }
                            }
                        }
                        this.viewModel.m8rcW6((CJROrderSummary) response);
                        break;
                    }
                    break;
                case -1673464151:
                    if (!tag.equals("order.detail.after.cancel")) {
                    }
                    if (getContext() == null) {
                    }
                    break;
                case -1638371758:
                    if (!tag.equals("tap_action")) {
                    }
                    if (getContext() == null && (response instanceof CJROSActionResponseV2) && (hawkEyeModel instanceof p451om.AAnYcst) && (bundleOZ7qYn2 = ((p451om.AAnYcst) hawkEyeModel).oZ7qYn()) != null && (i11 = bundleOZ7qYn2.getInt("position")) >= 0) {
                        RecyclerView.GU39Hcg adapter2 = getMRecyclerView().getAdapter();
                        Intrinsics.checkNotNull(adapter2);
                        if (i11 <= adapter2.getItemCount()) {
                            this.viewModel.getRechargeItemTapActionResMap().put(Long.valueOf(((CJROrderedCart) this.orderedItems.get(i11)).getId()), response);
                            RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition2 = getMRecyclerView().findViewHolderForAdapterPosition(i11);
                            RFQ3AA8 rfq3aa10 = gMtmhHQFindViewHolderForAdapterPosition2 instanceof RFQ3AA8 ? (RFQ3AA8) gMtmhHQFindViewHolderForAdapterPosition2 : null;
                            if (rfq3aa10 != null) {
                                int i13 = this.viewType;
                                if (i13 == ca3iT) {
                                    List<CJROSActionItemV2> actions2 = ((CJROSActionResponseV2) response).getActions();
                                    CJROSActionItemV2 cJROSActionItemV3 = actions2 != null ? (CJROSActionItemV2) CollectionsKt.getOrNull(actions2, 0) : null;
                                    if (StringsKt.equals("button", cJROSActionItemV3 != null ? cJROSActionItemV3.getUiControl() : null, true)) {
                                        rfq3aa10.n84TFkA9().setText(cJROSActionItemV3 != null ? cJROSActionItemV3.getLabel() : null);
                                        rfq3aa10.n84TFkA9().setEnabled(true);
                                        rfq3aa10.n84TFkA9().setVisibility(0);
                                        rfq3aa10.c1pvtY().setVisibility(8);
                                        if (cJROSActionItemV3 != null && (urlParams = cJROSActionItemV3.getUrlParams()) != null) {
                                            url = urlParams.getUrl();
                                        }
                                        if (TextUtils.isEmpty(url)) {
                                            rfq3aa10.n84TFkA9().setEnabled(false);
                                        } else {
                                            rfq3aa10.n84TFkA9().setOnClickListener(this);
                                        }
                                    } else {
                                        rfq3aa10.n84TFkA9().setEnabled(false);
                                        rfq3aa10.n84TFkA9().setVisibility(4);
                                        rfq3aa10.c1pvtY().setVisibility(8);
                                    }
                                } else if (i13 == bBHqyf || i13 == zigsCJW) {
                                    if (Intrinsics.areEqual("fetch_hit_cancel_api", tag)) {
                                        uTIfLNK0("order.detail.after.cancel", i11);
                                    } else {
                                        rfq3aa10.n84TFkA9().setEnabled(true);
                                        rfq3aa10.n84TFkA9().setVisibility(0);
                                        rfq3aa10.c1pvtY().setVisibility(8);
                                    }
                                } else if (i13 == xnFvJEz) {
                                    CJROSActionResponseV2 itemLevelActions = ((CJROSActionResponseV2) response).getItemLevelActions();
                                    if (itemLevelActions == null || (actions = itemLevelActions.getActions()) == null) {
                                        cJROSActionItemV2 = null;
                                    } else {
                                        Iterator<T> it2 = actions.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                next = it2.next();
                                                CJROSActionItemV2 cJROSActionItemV4 = (CJROSActionItemV2) next;
                                                if (!StringsKt.equals(CJROSActionItemV2.INSTANCE.getACTION_TYPE_VIEW_DETAILS(), cJROSActionItemV4.getmType(), true) || cJROSActionItemV4.getVisibilityMultiItem() != 1) {
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        cJROSActionItemV2 = (CJROSActionItemV2) next;
                                    }
                                    if (TextUtils.isEmpty(cJROSActionItemV2 != null ? cJROSActionItemV2.getLabel() : null)) {
                                        rfq3aa10.n84TFkA9().setVisibility(0);
                                    } else {
                                        TextView textViewN84TFkA9 = rfq3aa10.n84TFkA9();
                                        Intrinsics.checkNotNull(cJROSActionItemV2);
                                        textViewN84TFkA9.setText(cJROSActionItemV2.getLabel());
                                        if (CJROrderSummaryViewModel.nTsRtF9(this.viewModel, cJROSActionItemV2, this.visibilityType, false, 4, null)) {
                                            rfq3aa10.n84TFkA9().setVisibility(0);
                                        } else {
                                            rfq3aa10.n84TFkA9().setVisibility(8);
                                        }
                                    }
                                    rfq3aa10.n84TFkA9().setEnabled(true);
                                    rfq3aa10.c1pvtY().setVisibility(8);
                                } else {
                                    rfq3aa10.n84TFkA9().setEnabled(true);
                                    rfq3aa10.n84TFkA9().setVisibility(0);
                                    rfq3aa10.c1pvtY().setVisibility(8);
                                }
                            }
                        }
                        break;
                    }
                    break;
                case 1912192806:
                    if (!tag.equals("fetch_hit_cancel_api")) {
                    }
                    if (getContext() == null) {
                    }
                    break;
            }
        }
    }

    public void uTIfLNK0(String tag, int itemPosition) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.q1ORKN("UNDEFINED");
        }
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.zPJpxWz("OS_TAP_ACTION");
        }
        Bundle bundle = new Bundle();
        bundle.putInt("position", itemPosition);
        aAnYcstRtsRj.oyaOvpOs(bundle);
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        CJROrderSummary orderSummary = cJROrderSummaryViewModel.getOrderSummary();
        Intrinsics.checkNotNull(orderSummary);
        String id2 = orderSummary.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        cJROrderSummaryViewModel.cn2fu(tag, id2, "", this, aAnYcstRtsRj);
    }

    public final void uYRSwDm(final RFQ3AA8 holder, final CJROrderSummaryAction action, boolean isAlert, final int itemPosition, String paytype) {
        androidx.fragment.app.VVpVRy vVpVRy;
        try {
            CJROrderedCart cJROrderedCart = (CJROrderedCart) this.orderedItems.get(itemPosition);
            p206gm.XbU7b.Companion companion = p206gm.XbU7b.INSTANCE;
            Context context = getContext();
            String string = context != null ? context.getString(net.one97.paytm.recharge.Gyx10a.cancel_paytype, paytype) : null;
            Intrinsics.checkNotNull(string);
            Context context2 = getContext();
            String string2 = context2 != null ? context2.getString(net.one97.paytm.recharge.Gyx10a.v8_os_cancel_insurence_pst_btn_txt) : null;
            Intrinsics.checkNotNull(string2);
            Context context3 = getContext();
            String string3 = context3 != null ? context3.getString(net.one97.paytm.recharge.Gyx10a.v8_os_cancel_insurence_ngtv_btn_txt) : null;
            Intrinsics.checkNotNull(string3);
            Context context4 = getContext();
            String string4 = context4 != null ? context4.getString(net.one97.paytm.recharge.Gyx10a.v8_os_cancel_confirmation_msg_to_original_source, paytype) : null;
            Intrinsics.checkNotNull(string4);
            Context context5 = getContext();
            String string5 = context5 != null ? context5.getString(net.one97.paytm.recharge.Gyx10a.v8_os_cancel_unsurence_sub_msg, paytype) : null;
            Intrinsics.checkNotNull(string5);
            final p206gm.XbU7b xbU7bELbhX59K = companion.eLbhX59K(string, string2, string3, string4, string5, String.valueOf(cJROrderedCart.getSubTotal()));
            xbU7bELbhX59K.kizXFy(rJCQt16());
            xbU7bELbhX59K.ncaY0ovd(new DialogInterface.OnClickListener() { // from class: net.one97.paytm.recharge.ordersummary.widget.Bv3FS
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    CJROtherRechargeItemsWidget.yxejkub(holder, xbU7bELbhX59K, this, itemPosition, action, dialogInterface, i10);
                }
            });
            if (this.actionListener.getSupportFragmentManager() != null) {
                FragmentManager supportFragmentManager = this.actionListener.getSupportFragmentManager();
                Intrinsics.checkNotNull(supportFragmentManager);
                xbU7bELbhX59K.show(supportFragmentManager, p206gm.XbU7b.class.getSimpleName());
            }
        } catch (Exception e10) {
            p481pm.AAnYcst.eszJ2B0a.oZ7qYn(e10);
            holder.n84TFkA9().setEnabled(true);
            holder.n84TFkA9().setClickable(true);
            holder.c1pvtY().setVisibility(8);
            androidx.fragment.app.VVpVRy vVpVRy2 = this.dialogFragment;
            if (vVpVRy2 != null) {
                vVpVRy2.dismissAllowingStateLoss();
            }
            androidx.fragment.app.VVpVRy vVpVRy3 = this.dialogFragment;
            if (vVpVRy3 != null ? vVpVRy3.isVisible() : false) {
                return;
            }
            androidx.fragment.app.VVpVRy vVpVRy4 = this.dialogFragment;
            if ((vVpVRy4 != null ? vVpVRy4.isAdded() : false) || this.actionListener.getSupportFragmentManager() == null || (vVpVRy = this.dialogFragment) == null) {
                return;
            }
            FragmentManager supportFragmentManager2 = this.actionListener.getSupportFragmentManager();
            Intrinsics.checkNotNull(supportFragmentManager2);
            vVpVRy.show(supportFragmentManager2, p206gm.AAnYcst.INSTANCE.eszJ2B0a());
        }
    }

    @Override // Ml.RFQ3AA8
    /* JADX INFO: renamed from: wtGiK9b, reason: merged with bridge method [inline-methods] */
    public RFQ3AA8 kbvYIwF(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(getContext()).inflate(getAdapterResId(), parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new RFQ3AA8(this, viewInflate);
    }

    @Override // Ml.RFQ3AA8
    /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
    public void aYNvW(RFQ3AA8 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        CJROrderedCart cJROrderedCart = (CJROrderedCart) this.orderedItems.get(position);
        CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
        holder.jdF33N();
        holder.fk0tr(position);
        lm.LNd998w.MY3jR mY3jR = p360lm.LNd998w.xnFvJEz;
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        holder.z3luKc(lm.LNd998w.MY3jR.ivfTYNl(mY3jR, context, this, null, null, this.viewModel.getIsFromPostPaymentScreen(), this.viewModel.getScreenName(), 12, null));
        p360lm.LNd998w lNd998wEImdmIyv = holder.eImdmIyv();
        Intrinsics.checkNotNull(lNd998wEImdmIyv);
        lm.W7Cnq5.MY3jR mY3jR2 = p360lm.W7Cnq5.eszJ2B0a;
        long categoryId = productDetail.getCategoryId();
        String itemStatus = cJROrderedCart.getItemStatus();
        Intrinsics.checkNotNullExpressionValue(itemStatus, "getItemStatus(...)");
        lNd998wEImdmIyv.rtsRj(mY3jR2.rJCQt16(1, categoryId, itemStatus));
        if (jAM6dcNA(cJROrderedCart)) {
            holder.n84TFkA9().setEnabled(false);
            holder.n84TFkA9().setVisibility(4);
            holder.c1pvtY().setVisibility(0);
            p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
            p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.q1ORKN("UNDEFINED");
            }
            p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.zPJpxWz("OS_TAP_ACTION");
            }
            Bundle bundle = new Bundle();
            bundle.putInt("position", position);
            aAnYcstRtsRj.oyaOvpOs(bundle);
            p360lm.LNd998w lNd998wEImdmIyv2 = holder.eImdmIyv();
            Intrinsics.checkNotNull(lNd998wEImdmIyv2);
            CJROrderSummaryAction tapAction = cJROrderedCart.getTapAction();
            Intrinsics.checkNotNullExpressionValue(tapAction, "getTapAction(...)");
            lNd998wEImdmIyv2.zPJpxWz("tap_action", tapAction, aAnYcstRtsRj, this);
        }
        if (this.viewType != xnFvJEz) {
            String strYxejkub = this.viewModel.yxejkub(cJROrderedCart);
            if (TextUtils.isEmpty(strYxejkub)) {
                holder.bsO5Vo().setVisibility(8);
                holder.sMxPLer().setVisibility(0);
            } else {
                holder.bsO5Vo().setVisibility(0);
                holder.sMxPLer().setVisibility(8);
                try {
                    CJRCircleImageViewV8 cJRCircleImageViewV8BsO5Vo = holder.bsO5Vo();
                    int i10 = net.one97.paytm.recharge.Bv3FS.ic_deals_default;
                    ExtensionsKt.ivfTYNl(cJRCircleImageViewV8BsO5Vo, strYxejkub, i10, i10);
                } catch (Exception unused) {
                }
            }
        }
        TextView textViewETQUrp = holder.eTQUrp();
        String name = cJROrderedCart.getName();
        String str = "";
        if (name == null) {
            name = "";
        }
        textViewETQUrp.setText(name);
        holder.eTQUrp().setVisibility(0);
        TextView textViewNyeBEo = holder.nyeBEo();
        String brandName = productDetail.getBrandName();
        if (brandName == null) {
            brandName = "";
        }
        textViewNyeBEo.setText(brandName);
        double dUTIfLNK0 = p481pm.AAnYcst.eszJ2B0a.uTIfLNK0(cJROrderedCart.getAggregateItemPrice());
        if (dUTIfLNK0 < 0.0d) {
            holder.mK94T().setText("");
        } else if (dUTIfLNK0 == 0.0d) {
            holder.mK94T().setText(net.one97.paytm.recharge.Gyx10a.recharge_deals_free);
        } else {
            CJRAmountView cJRAmountViewMK94T = holder.mK94T();
            CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            cJRAmountViewMK94T.setText((CharSequence) cJROrderSummaryViewModel.zPJpxWz(context2, cJROrderedCart));
        }
        holder.mK94T().setVisibility(0);
        CJROrderSummary orderSummary = this.viewModel.getOrderSummary();
        Integer numValueOf = orderSummary != null ? Integer.valueOf(orderSummary.getOrderStatus()) : null;
        if (numValueOf != null && numValueOf.intValue() == 2 && Intrinsics.areEqual(cJROrderedCart.getItemStatus(), YXAkFhvmrjl.paqqAEHY)) {
            holder.wtGiK9b().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), net.one97.paytm.recharge.JQAVH.color_21c17a));
            if (this.viewType == xnFvJEz) {
                lm.W7Cnq5.MY3jR mY3jR3 = p360lm.W7Cnq5.eszJ2B0a;
                String status = cJROrderedCart.getStatus();
                if (status != null) {
                    String lowerCase = status.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase != null) {
                        str = lowerCase;
                    }
                }
                String strEszJ2B0a = mY3jR3.eszJ2B0a(str);
                if (TextUtils.isEmpty(strEszJ2B0a)) {
                    strEszJ2B0a = getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_status_item_success);
                }
                holder.wtGiK9b().setText(strEszJ2B0a);
                holder.n84TFkA9().setText(getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_status_item_success_view_details));
            }
        } else if ((numValueOf != null && numValueOf.intValue() == 8) || this.viewModel.bYzRfh(cJROrderedCart) || Intrinsics.areEqual(cJROrderedCart.getItemStatus(), "18")) {
            holder.wtGiK9b().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), net.one97.paytm.recharge.JQAVH.color_999999));
            if (this.viewType == xnFvJEz) {
                lm.W7Cnq5.MY3jR mY3jR4 = p360lm.W7Cnq5.eszJ2B0a;
                String status2 = cJROrderedCart.getStatus();
                if (status2 != null) {
                    String lowerCase2 = status2.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (lowerCase2 != null) {
                        str = lowerCase2;
                    }
                }
                String strEszJ2B0a2 = mY3jR4.eszJ2B0a(str);
                if (TextUtils.isEmpty(strEszJ2B0a2)) {
                    strEszJ2B0a2 = getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_status_item_cancelled);
                }
                holder.wtGiK9b().setText(strEszJ2B0a2);
                holder.n84TFkA9().setText(getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_status_item_cancelled_view_details));
            }
        } else if (this.viewModel.bsO5Vo(cJROrderedCart)) {
            holder.wtGiK9b().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), net.one97.paytm.recharge.JQAVH.color_fd5c5c));
            if (this.viewType == xnFvJEz) {
                lm.W7Cnq5.MY3jR mY3jR5 = p360lm.W7Cnq5.eszJ2B0a;
                String status3 = cJROrderedCart.getStatus();
                if (status3 != null) {
                    String lowerCase3 = status3.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (lowerCase3 != null) {
                        str = lowerCase3;
                    }
                }
                String strEszJ2B0a3 = mY3jR5.eszJ2B0a(str);
                if (TextUtils.isEmpty(strEszJ2B0a3)) {
                    strEszJ2B0a3 = getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_status_item_failed);
                }
                holder.wtGiK9b().setText(strEszJ2B0a3);
                holder.n84TFkA9().setText(getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_status_item_failed_view_details));
            }
        } else {
            holder.wtGiK9b().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), net.one97.paytm.recharge.JQAVH.color_ffa400));
            if (this.viewType == xnFvJEz) {
                lm.W7Cnq5.MY3jR mY3jR6 = p360lm.W7Cnq5.eszJ2B0a;
                String status4 = cJROrderedCart.getStatus();
                if (status4 != null) {
                    String lowerCase4 = status4.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    if (lowerCase4 != null) {
                        str = lowerCase4;
                    }
                }
                String strEszJ2B0a4 = mY3jR6.eszJ2B0a(str);
                if (TextUtils.isEmpty(strEszJ2B0a4)) {
                    strEszJ2B0a4 = getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_status_item_pending);
                }
                holder.wtGiK9b().setText(strEszJ2B0a4);
                holder.n84TFkA9().setText(getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_status_item_pending_view_details));
            }
        }
        View viewFindViewById = holder.itemView.findViewById(net.one97.paytm.recharge.VVpVRy.divider);
        RecyclerView.GU39Hcg adapter = getMRecyclerView().getAdapter();
        Intrinsics.checkNotNull(adapter);
        if (position == adapter.getItemCount() - 1) {
            viewFindViewById.setVisibility(4);
        }
        int i11 = this.viewType;
        if (i11 == ca3iT) {
            bsO5Vo(holder, cJROrderedCart, position);
            return;
        }
        if (i11 == bBHqyf) {
            sMxPLer(holder, cJROrderedCart, position);
            return;
        }
        if (i11 == xnFvJEz) {
            c1pvtY(holder, cJROrderedCart, position);
        } else if (i11 == cOkM2) {
            eImdmIyv(holder, cJROrderedCart, position);
        } else {
            mK94T(holder, cJROrderedCart, position);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJROtherRechargeItemsWidget(Context context, CJROrderSummaryViewModel viewModel, int i10, int i11, List orderedItems, p298jm.RFQ3AA8 actionListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedItems, "orderedItems");
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.viewModel = viewModel;
        this.viewType = i10;
        this.visibilityType = i11;
        this.orderedItems = orderedItems;
        this.actionListener = actionListener;
        mTWLV();
        this.disposableOrderSummaryRes = viewModel.getOrderSummaryResObservable().jAM6dcNA(new MY3jR(), AAnYcst.njNibPNp, new Ta.MY3jR() { // from class: net.one97.paytm.recharge.ordersummary.widget.HicDZW
            @Override // Ta.MY3jR
            public final void run() {
                CJROtherRechargeItemsWidget.dUI84();
            }
        });
    }

    public static final void dUI84() {
    }

    @Override // Ml.RFQ3AA8
    public int getItemViewType(int position) {
        return position;
    }

    public void rtsRj(int itemPosition) {
    }
}
