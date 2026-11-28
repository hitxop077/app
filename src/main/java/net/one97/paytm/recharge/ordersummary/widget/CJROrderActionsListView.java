package net.one97.paytm.recharge.ordersummary.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryActionURLParams;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 D2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002EFB7\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00060\u0017R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001f\u001a\u00020\u001e2\n\u0010\u001a\u001a\u00060\u0017R\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020\u001e2\b\u0010)\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001c2\b\u0010)\u001a\u0004\u0018\u00010&¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R0\u0010C\u001a\u001e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020&0?j\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020&`@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006G"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/View$OnClickListener;", "Ljm/SFMiYa;", "Landroid/content/Context;", "context", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedItem", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "", "Lnet/one97/paytm/recharge/model/CJROSActionItemV2;", "orderActions", "Ljm/RFQ3AA8;", "actionsListener", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Ljava/util/List;Ljm/RFQ3AA8;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView$RFQ3AA8;", "yxejkub", "(Landroid/view/ViewGroup;I)Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView$RFQ3AA8;", "holder", "action", "", "isEndOfList", "", "q1ORKN", "(Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView$RFQ3AA8;Lnet/one97/paytm/recharge/model/CJROSActionItemV2;Z)V", "", "type", "qLLw0g", "(Ljava/lang/String;)I", "", "Landroid/view/View;", "getSharedElementMap", "()Ljava/util/Map;", "v", "onClick", "(Landroid/view/View;)V", "isTopNav", "uTIfLNK0", "(ZLandroid/view/View;)V", "njNibPNp", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "getOrderedItem", "()Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "vo5p9AUA", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "getViewModel", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "gmzPK", "Ljava/util/List;", "getOrderActions", "()Ljava/util/List;", "zYD7SXW6", "Ljm/RFQ3AA8;", "getActionsListener", "()Ljm/RFQ3AA8;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "xINpNt2d", "Ljava/util/HashMap;", "sharedElementMap", "fdmP9GD", "AAnYcst", "RFQ3AA8", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJROrderActionsListView extends ConstraintLayout implements View.OnClickListener, p298jm.SFMiYa {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final List orderActions;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final CJROrderedCart orderedItem;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final HashMap sharedElementMap;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final p298jm.RFQ3AA8 actionsListener;

    /* JADX INFO: renamed from: net.one97.paytm.recharge.ordersummary.widget.CJROrderActionsListView$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ CJROrderActionsListView zDWsfFRp(Companion companion, Context context, int i10, CJROrderedCart cJROrderedCart, CJROrderSummaryViewModel cJROrderSummaryViewModel, p298jm.RFQ3AA8 rfq3aa8, boolean z10, int i11, Object obj) {
            if ((i11 & 32) != 0) {
                z10 = false;
            }
            return companion.eLbhX59K(context, i10, cJROrderedCart, cJROrderSummaryViewModel, rfq3aa8, z10);
        }

        public final CJROSActionItemV2 aXYSYCVY(int i10, Context context) {
            CJROSActionItemV2 cJROSActionItemV2 = new CJROSActionItemV2();
            cJROSActionItemV2.setLabel(context.getString(net.one97.paytm.recharge.Gyx10a.v8_os_order_option_help));
            cJROSActionItemV2.setVisibility(i10);
            cJROSActionItemV2.setVisibilityMultiItem(2);
            cJROSActionItemV2.setVisibilityCategoryAction(2);
            cJROSActionItemV2.setmUiControl("button");
            cJROSActionItemV2.setmType(CJROSActionItemV2.INSTANCE.getACTION_TYPE_HELP());
            return cJROSActionItemV2;
        }

        public final CJROrderActionsListView eLbhX59K(Context context, int i10, CJROrderedCart orderedItem, CJROrderSummaryViewModel viewModel, p298jm.RFQ3AA8 actionsListener, boolean z10) {
            ArrayList arrayList;
            CJROSActionResponseV2 orderLevelActions;
            List<CJROSActionItemV2> actions;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
            CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) viewModel.getRechargeItemTapActionResMap().get(Long.valueOf(orderedItem.getId()));
            if (cJROSActionResponseV2 == null || (orderLevelActions = cJROSActionResponseV2.getOrderLevelActions()) == null || (actions = orderLevelActions.getActions()) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                for (Object obj : actions) {
                    CJROSActionItemV2 cJROSActionItemV2 = (CJROSActionItemV2) obj;
                    boolean zLJEvO = viewModel.lJEvO(cJROSActionItemV2, i10, z10);
                    if (!TextUtils.isEmpty(cJROSActionItemV2.getPayType())) {
                        zLJEvO = zLJEvO && Intrinsics.areEqual(orderedItem.getProductDetail().getAttributes().getPaytype(), cJROSActionItemV2.getPayType());
                    }
                    if (zLJEvO) {
                        arrayList.add(obj);
                    }
                }
            }
            if ((arrayList != null ? arrayList.size() : 0) != 0) {
                Intrinsics.checkNotNull(arrayList);
                return new CJROrderActionsListView(context, orderedItem, viewModel, arrayList, actionsListener, null);
            }
            if (cJROSActionResponseV2 == null) {
                return eszJ2B0a(context, i10, orderedItem, viewModel, actionsListener, z10);
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0049  */
        /* JADX WARN: Code duplicated, block: B:20:0x004f  */
        /* JADX WARN: Code duplicated, block: B:23:0x005e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0084  */
        /* JADX WARN: Code duplicated, block: B:41:0x0076 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:43:0x0058 A[SYNTHETIC] */
        public final CJROrderActionsListView eszJ2B0a(Context context, int i10, CJROrderedCart cJROrderedCart, CJROrderSummaryViewModel cJROrderSummaryViewModel, p298jm.RFQ3AA8 rfq3aa8, boolean z10) {
            ArrayList<CJROrderSummaryAction> action;
            ArrayList<CJROrderSummaryAction> arrayList;
            ArrayList arrayList2 = new ArrayList();
            if (!z10) {
                List listKHUok5hr = cJROrderSummaryViewModel.kHUok5hr();
                if (!(listKHUok5hr instanceof Collection) || !listKHUok5hr.isEmpty()) {
                    Iterator it2 = listKHUok5hr.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((CJROrderedCart) it2.next()).getId() == cJROrderedCart.getId()) {
                                if (cJROrderSummaryViewModel.getAllSuccess()) {
                                    action = cJROrderedCart.getAction();
                                    if (action != null) {
                                        arrayList = new ArrayList();
                                        for (Object obj : action) {
                                            if (StringsKt.equals(((CJROrderSummaryAction) obj).getmType(), CJROSActionItemV2.INSTANCE.getACTION_TYPE_DOWNLOAD_INVOICE(), true)) {
                                                arrayList.add(obj);
                                            }
                                        }
                                        for (CJROrderSummaryAction cJROrderSummaryAction : arrayList) {
                                            try {
                                                CJROSActionItemV2 cJROSActionItemV2 = (CJROSActionItemV2) new Gson().fromJson(new Gson().toJson(cJROrderSummaryAction), CJROSActionItemV2.class);
                                                cJROSActionItemV2.setVisibilityMultiItem(2);
                                                cJROSActionItemV2.setVisibility(i10);
                                                cJROSActionItemV2.setLabel(context.getString(net.one97.paytm.recharge.Gyx10a.download_invoice));
                                                cJROSActionItemV2.setmUiControl("button");
                                                arrayList2.add(cJROSActionItemV2);
                                            } catch (Exception unused) {
                                                CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                                                String actionName = cJROrderSummaryAction.getActionName();
                                                if (actionName == null) {
                                                    actionName = cJROrderSummaryAction.getLabel();
                                                }
                                                cJRRechargeUtilities.debugLog("Unable to add item-action " + actionName);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (Intrinsics.areEqual(cJROrderedCart.getItemStatus(), "7")) {
                            action = cJROrderedCart.getAction();
                            if (action != null) {
                                arrayList = new ArrayList();
                                while (r13.hasNext()) {
                                    if (StringsKt.equals(((CJROrderSummaryAction) obj).getmType(), CJROSActionItemV2.INSTANCE.getACTION_TYPE_DOWNLOAD_INVOICE(), true)) {
                                        arrayList.add(obj);
                                    }
                                }
                                while (r13.hasNext()) {
                                    CJROSActionItemV2 cJROSActionItemV3 = (CJROSActionItemV2) new Gson().fromJson(new Gson().toJson(cJROrderSummaryAction), CJROSActionItemV2.class);
                                    cJROSActionItemV3.setVisibilityMultiItem(2);
                                    cJROSActionItemV3.setVisibility(i10);
                                    cJROSActionItemV3.setLabel(context.getString(net.one97.paytm.recharge.Gyx10a.download_invoice));
                                    cJROSActionItemV3.setmUiControl("button");
                                    arrayList2.add(cJROSActionItemV3);
                                }
                            }
                        }
                    }
                } else if (Intrinsics.areEqual(cJROrderedCart.getItemStatus(), "7")) {
                    action = cJROrderedCart.getAction();
                    if (action != null) {
                        arrayList = new ArrayList();
                        while (r13.hasNext()) {
                            if (StringsKt.equals(((CJROrderSummaryAction) obj).getmType(), CJROSActionItemV2.INSTANCE.getACTION_TYPE_DOWNLOAD_INVOICE(), true)) {
                                arrayList.add(obj);
                            }
                        }
                        while (r13.hasNext()) {
                            CJROSActionItemV2 cJROSActionItemV4 = (CJROSActionItemV2) new Gson().fromJson(new Gson().toJson(cJROrderSummaryAction), CJROSActionItemV2.class);
                            cJROSActionItemV4.setVisibilityMultiItem(2);
                            cJROSActionItemV4.setVisibility(i10);
                            cJROSActionItemV4.setLabel(context.getString(net.one97.paytm.recharge.Gyx10a.download_invoice));
                            cJROSActionItemV4.setmUiControl("button");
                            arrayList2.add(cJROSActionItemV4);
                        }
                    }
                }
            }
            arrayList2.add(aXYSYCVY(i10, context));
            return new CJROrderActionsListView(context, cJROrderedCart, cJROrderSummaryViewModel, arrayList2, rfq3aa8, null);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.GU39Hcg {
        public MY3jR() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return CJROrderActionsListView.this.getItemCount();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(RFQ3AA8 holder, int i10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            CJROrderActionsListView cJROrderActionsListView = CJROrderActionsListView.this;
            cJROrderActionsListView.q1ORKN(holder, cJROrderActionsListView.getOrderActions().get(i10), i10 == getItemCount() - 1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public RFQ3AA8 onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return CJROrderActionsListView.this.yxejkub(parent, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final View gmzPK;
        public final ImageView njNibPNp;
        public final TextView vo5p9AUA;
        public final /* synthetic */ CJROrderActionsListView zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(CJROrderActionsListView cJROrderActionsListView, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.zYD7SXW6 = cJROrderActionsListView;
            this.njNibPNp = (ImageView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.icon_order_optn);
            this.vo5p9AUA = (TextView) itemView.findViewById(net.one97.paytm.recharge.VVpVRy.txt_order_optn);
            this.gmzPK = itemView.findViewById(net.one97.paytm.recharge.VVpVRy.divider_order_optn);
            itemView.setOnClickListener(cJROrderActionsListView);
        }

        public final ImageView bsO5Vo() {
            return this.njNibPNp;
        }

        public final View n84TFkA9() {
            return this.gmzPK;
        }

        public final TextView sMxPLer() {
            return this.vo5p9AUA;
        }
    }

    public /* synthetic */ CJROrderActionsListView(Context context, CJROrderedCart cJROrderedCart, CJROrderSummaryViewModel cJROrderSummaryViewModel, List list, p298jm.RFQ3AA8 rfq3aa8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, cJROrderedCart, cJROrderSummaryViewModel, list, rfq3aa8);
    }

    public final p298jm.RFQ3AA8 getActionsListener() {
        return this.actionsListener;
    }

    public final int getItemCount() {
        return this.orderActions.size();
    }

    public final List<CJROSActionItemV2> getOrderActions() {
        return this.orderActions;
    }

    public final CJROrderedCart getOrderedItem() {
        return this.orderedItem;
    }

    @Override // p298jm.SFMiYa
    public Map<String, View> getSharedElementMap() {
        return this.sharedElementMap;
    }

    public final CJROrderSummaryViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        uTIfLNK0(false, v10);
    }

    public final void q1ORKN(RFQ3AA8 holder, CJROSActionItemV2 action, boolean isEndOfList) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(action, "action");
        holder.itemView.setTag(new Pair(action.getmType(), action));
        holder.sMxPLer().setText(action.getLabel());
        String str = action.getmType();
        Intrinsics.checkNotNullExpressionValue(str, "getmType(...)");
        int iQLLw0g = qLLw0g(str);
        try {
            ImageView imageViewBsO5Vo = holder.bsO5Vo();
            if (imageViewBsO5Vo != null) {
                String str2 = action.getmIconUrl();
                Intrinsics.checkNotNullExpressionValue(str2, "getmIconUrl(...)");
                ExtensionsKt.ivfTYNl(imageViewBsO5Vo, str2, iQLLw0g, iQLLw0g);
            }
        } catch (Exception unused) {
            holder.bsO5Vo().setImageResource(iQLLw0g);
        }
        if (isEndOfList) {
            holder.n84TFkA9().setVisibility(8);
        }
    }

    public final int qLLw0g(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        CJROSActionItemV2.Companion companion = CJROSActionItemV2.INSTANCE;
        if (Intrinsics.areEqual(type, companion.getACTION_TYPE_REPEAT())) {
            return net.one97.paytm.recharge.Bv3FS.ic_os_action_recharge_another_no;
        }
        if (Intrinsics.areEqual(type, companion.getACTION_TYPE_REDIRECT_TO_CHAT())) {
            return net.one97.paytm.recharge.Bv3FS.ic_chat;
        }
        if (Intrinsics.areEqual(type, companion.getACTION_TYPE_HELP())) {
            return net.one97.paytm.recharge.Bv3FS.ic_os_action_24x7_help;
        }
        if (Intrinsics.areEqual(type, companion.getACTION_TYPE_PAYMENT_DETAILS())) {
            return net.one97.paytm.recharge.Bv3FS.ic_os_action_payement_detail;
        }
        return Intrinsics.areEqual(type, companion.getACTION_TYPE_DOWNLOAD_INVOICE()) ? net.one97.paytm.recharge.Bv3FS.ic_os_action_download : net.one97.paytm.recharge.Bv3FS.invoice_re;
    }

    public final RFQ3AA8 yxejkub(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(net.one97.paytm.recharge.SFMiYa.content_os_order_actions_item, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new RFQ3AA8(this, viewInflate);
    }

    public CJROrderActionsListView(Context context, CJROrderedCart cJROrderedCart, CJROrderSummaryViewModel cJROrderSummaryViewModel, List list, p298jm.RFQ3AA8 rfq3aa8) {
        super(context);
        this.orderedItem = cJROrderedCart;
        this.viewModel = cJROrderSummaryViewModel;
        this.orderActions = list;
        this.actionsListener = rfq3aa8;
        this.sharedElementMap = new HashMap(2);
        LayoutInflater.from(context).inflate(net.one97.paytm.recharge.SFMiYa.content_os_order_actions, (ViewGroup) this, true);
        RecyclerView recyclerView = (RecyclerView) findViewById(net.one97.paytm.recharge.VVpVRy.order_actions_recycler);
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
        }
        if (recyclerView != null) {
            recyclerView.setAdapter(new MY3jR());
        }
    }

    public final void uTIfLNK0(boolean isTopNav, View v10) {
        String str;
        String url;
        CJROrderSummaryProductDetail productDetail;
        if (v10 == null) {
            return;
        }
        p481pm.RFQ3AA8 rfq3aa8 = p481pm.RFQ3AA8.INSTANCE;
        if (rfq3aa8.validateIsAlreadyClicked(v10, rfq3aa8.getDELAY_1000_MILLI())) {
            return;
        }
        CJROrderedCart cJROrderedCartZnIff = this.viewModel.znIff();
        CJRAttributes attributes = (cJROrderedCartZnIff == null || (productDetail = cJROrderedCartZnIff.getProductDetail()) == null) ? null : productDetail.getAttributes();
        if (StringsKt.equals(attributes != null ? attributes.getService() : null, p497q7.SFMiYa.URL_TYPE_METRO, true)) {
            str = "operator_name = " + (attributes != null ? attributes.getOperatorName() : null);
        } else {
            str = null;
        }
        Object tag = v10.getTag();
        if (tag instanceof Pair) {
            Pair pair = (Pair) tag;
            Object first = pair.getFirst();
            CJROSActionItemV2.Companion companion = CJROSActionItemV2.INSTANCE;
            if (Intrinsics.areEqual(first, companion.getACTION_TYPE_CANCEL_ORDER_ITEM()) || Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_PRE_SHIP_CANCEL()) || Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_CANCEL())) {
                p298jm.RFQ3AA8 rfq3aa9 = this.actionsListener;
                Object second = pair.getSecond();
                Intrinsics.checkNotNull(second, "null cannot be cast to non-null type net.one97.paytm.recharge.model.CJROSActionItemV2");
                rfq3aa9.pYrsb((CJROSActionItemV2) second, new DialogInterface.OnDismissListener() { // from class: net.one97.paytm.recharge.ordersummary.widget.GU39Hcg
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        CJROrderActionsListView.uYRSwDm(dialogInterface);
                    }
                });
                return;
            }
            boolean zAreEqual = Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_REPEAT());
            String str2 = SMGb.soqhioplJTT;
            if (zAreEqual || Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_REDIRECT_TO_CHAT()) || Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_REPEAT_WITHOUT_AMOUNT()) || Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_REDIRECT_TO_CATEGORY())) {
                if (this.viewModel.bsO5Vo(this.orderedItem) || this.viewModel.bYzRfh(this.orderedItem)) {
                    jm.Bv3FS.MY3jR.eszJ2B0a(this.viewModel, "try_again_clicked", null, null, null, 14, null);
                } else if (isTopNav) {
                    jm.Bv3FS.MY3jR.eszJ2B0a(this.viewModel, "pay_another_bill_clicked", Ac.RFQ3AA8.GTM_VALUE_HOME_WIDGET_EVENT_CATEGORY, null, null, 12, null);
                } else {
                    jm.Bv3FS.MY3jR.eszJ2B0a(this.viewModel, "pay_another_bill_clicked", Ac.RFQ3AA8.GTM_VALUE_BOTTOM_HOME_WIDGET_EVENT_CATEGORY, null, null, 12, null);
                }
                Object second2 = pair.getSecond();
                CJROSActionItemV2 cJROSActionItemV2 = second2 instanceof CJROSActionItemV2 ? (CJROSActionItemV2) second2 : null;
                if (cJROSActionItemV2 != null && !TextUtils.isEmpty(cJROSActionItemV2.getSmartlink())) {
                    p298jm.RFQ3AA8 rfq3aa10 = this.actionsListener;
                    String smartlink = cJROSActionItemV2.getSmartlink();
                    Intrinsics.checkNotNull(smartlink);
                    rfq3aa10.wsnPLH(smartlink);
                    return;
                }
                p298jm.RFQ3AA8 rfq3aa11 = this.actionsListener;
                CJROrderedCart cJROrderedCart = this.orderedItem;
                Object first2 = pair.getFirst();
                Intrinsics.checkNotNull(first2, str2);
                rfq3aa11.yRhi0ouT(cJROrderedCart, (String) first2);
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_VIEW_DETAILS())) {
                jm.Bv3FS.MY3jR.eszJ2B0a(this.viewModel, "view_details_clicked", str, null, null, 12, null);
                this.actionsListener.fDw2PHn(this.sharedElementMap);
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_AUTOMATIC())) {
                jm.Bv3FS.MY3jR.eszJ2B0a(this.viewModel, "set_auto_pay_clicked", null, null, null, 14, null);
                p298jm.RFQ3AA8 rfq3aa12 = this.actionsListener;
                CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
                CJROrderedCart cJROrderedCart2 = this.orderedItem;
                Object second3 = pair.getSecond();
                Intrinsics.checkNotNull(second3, "null cannot be cast to non-null type net.one97.paytm.recharge.model.CJROSActionItemV2");
                rfq3aa12.setupAutoPay(cJROrderSummaryViewModel, cJROrderedCart2, (CJROSActionItemV2) second3);
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_BILL_CONSENT())) {
                p298jm.RFQ3AA8 rfq3aa13 = this.actionsListener;
                Object second4 = pair.getSecond();
                Intrinsics.checkNotNull(second4, "null cannot be cast to non-null type net.one97.paytm.recharge.model.CJROSActionItemV2");
                rfq3aa13.setBillConsent((CJROSActionItemV2) second4);
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_SHARE()) || Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_SHARE_VOUCHER_CODE())) {
                p298jm.RFQ3AA8 rfq3aa14 = this.actionsListener;
                Object first3 = pair.getFirst();
                Intrinsics.checkNotNull(first3, str2);
                rfq3aa14.v5dmPkk((String) first3, null);
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_COPY_VOUCHER_CODE())) {
                this.actionsListener.pwNLHN6(this.viewModel, this.orderedItem);
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_HELP())) {
                jm.Bv3FS.MY3jR.eszJ2B0a(this.viewModel, "help_clicked", str, null, null, 12, null);
                this.actionsListener.mpAwBV(this.orderedItem);
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_PAYMENT_DETAILS())) {
                this.actionsListener.rNBr2J6(this.viewModel, null);
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_DOWNLOAD_INVOICE())) {
                jm.Bv3FS.MY3jR.eszJ2B0a(this.viewModel, "download_invoice_clicked", str, null, null, 12, null);
                p298jm.RFQ3AA8 rfq3aa15 = this.actionsListener;
                Object second5 = pair.getSecond();
                Intrinsics.checkNotNull(second5, "null cannot be cast to non-null type net.one97.paytm.recharge.model.CJROSActionItemV2");
                rfq3aa15.z4RQA((CJROSActionItemV2) second5);
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_PRO_SHARE())) {
                Object second6 = pair.getSecond();
                Intrinsics.checkNotNull(second6, "null cannot be cast to non-null type net.one97.paytm.recharge.model.CJROSActionItemV2");
                CJROSActionItemV2 cJROSActionItemV3 = (CJROSActionItemV2) second6;
                String message = cJROSActionItemV3.getMessage();
                String smartlink2 = cJROSActionItemV3.getSmartlink();
                if (TextUtils.isEmpty(smartlink2)) {
                    smartlink2 = getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_pm_care_share_smartlink);
                }
                if (TextUtils.isEmpty(message)) {
                    message = getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_pm_care_share_msg) + "\n" + smartlink2;
                }
                this.actionsListener.sgXstV(getContext().getString(net.one97.paytm.recharge.Gyx10a.v8_os_pm_care_share_title), message, cJROSActionItemV3.getImageUrlShare());
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_HTML_BOTTOM_SHEET())) {
                Object second7 = pair.getSecond();
                CJROSActionItemV2 cJROSActionItemV4 = second7 instanceof CJROSActionItemV2 ? (CJROSActionItemV2) second7 : null;
                jm.Bv3FS.MY3jR.eszJ2B0a(this.viewModel, p360lm.GU39Hcg.xINpNt2d.zDWsfFRp(), cJROSActionItemV4 != null ? cJROSActionItemV4.getLabel() : null, null, null, 12, null);
                if (cJROSActionItemV4 != null) {
                    this.actionsListener.dqdxF(cJROSActionItemV4.getHtmlMessage());
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_TRACK_DELIVERY())) {
                Object second8 = pair.getSecond();
                CJROSActionItemV2 cJROSActionItemV5 = second8 instanceof CJROSActionItemV2 ? (CJROSActionItemV2) second8 : null;
                jm.Bv3FS.MY3jR.eszJ2B0a(this.viewModel, p360lm.GU39Hcg.xINpNt2d.jAM6dcNA(), cJROSActionItemV5 != null ? cJROSActionItemV5.getLabel() : null, null, null, 12, null);
                if (cJROSActionItemV5 != null) {
                    this.actionsListener.pGHyP(cJROSActionItemV5.getUrlParams().getUrl());
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_DEEPLINK())) {
                Object second9 = pair.getSecond();
                CJROSActionItemV2 cJROSActionItemV6 = second9 instanceof CJROSActionItemV2 ? (CJROSActionItemV2) second9 : null;
                jm.Bv3FS.MY3jR.eszJ2B0a(this.viewModel, p360lm.GU39Hcg.xINpNt2d.aXYSYCVY(), cJROSActionItemV6 != null ? cJROSActionItemV6.getLabel() : null, null, null, 12, null);
                if (cJROSActionItemV6 != null) {
                    this.actionsListener.gWHlGdCk(cJROSActionItemV6.getUrlParams().getUrl());
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(pair.getFirst(), companion.getACTION_TYPE_SPLIT_BILL())) {
                Object second10 = pair.getSecond();
                CJROSActionItemV2 cJROSActionItemV7 = second10 instanceof CJROSActionItemV2 ? (CJROSActionItemV2) second10 : null;
                jm.Bv3FS.MY3jR.eszJ2B0a(this.viewModel, p360lm.GU39Hcg.xINpNt2d.mTWLV(), cJROSActionItemV7 != null ? cJROSActionItemV7.getLabel() : null, null, null, 12, null);
                if (cJROSActionItemV7 != null) {
                    p298jm.RFQ3AA8 rfq3aa16 = this.actionsListener;
                    CJROrderSummaryActionURLParams urlParams = cJROSActionItemV7.getUrlParams();
                    if (urlParams == null || (url = urlParams.getUrl()) == null) {
                        url = "";
                    }
                    rfq3aa16.vZVj6pRS(url, SetsKt.setOf((Object[]) new String[]{"amount", "note"}));
                }
            }
        }
    }

    public static final void uYRSwDm(DialogInterface dialogInterface) {
    }
}
