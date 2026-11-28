package net.one97.paytm.recharge.ordersummary.widget;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.widgets.utils.CJREmptyBroadcastReceiver;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 s2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002tuBG\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001f\u001a\u00060\u001eR\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010 J!\u0010#\u001a\u00020\"2\n\u0010!\u001a\u00060\u001eR\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u000e¢\u0006\u0004\b'\u0010(J5\u0010/\u001a\u00020\"2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00012\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\"2\u0006\u00101\u001a\u00020&¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\"2\u0006\u00101\u001a\u00020&¢\u0006\u0004\b4\u00103J\u001b\u00106\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020+05H\u0016¢\u0006\u0004\b6\u00107J#\u0010:\u001a\u00020\"2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u00020\"2\b\u0010<\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\"H\u0014¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\"2\u0006\u0010A\u001a\u00020&H\u0004¢\u0006\u0004\bB\u00103J\u000f\u0010C\u001a\u00020\"H\u0002¢\u0006\u0004\bC\u0010@R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\b\u0013\u0010YR$\u0010^\u001a\u0012\u0012\u0004\u0012\u00020\u000e0Zj\b\u0012\u0004\u0012\u00020\u000e`[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R \u0010a\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020+058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001d\u0010g\u001a\b\u0012\u0004\u0012\u00020&0b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020&0b8\u0006¢\u0006\f\n\u0004\bh\u0010d\u001a\u0004\bi\u0010fR\"\u0010l\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010X\u001a\u0004\bl\u0010Y\"\u0004\bm\u0010nR\u0018\u0010r\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010q¨\u0006v"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/widget/CJRRechargeItemActionsListView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/view/View$OnClickListener;", "Ljm/SFMiYa;", "Lnm/MY3jR;", "Landroid/content/Context;", "context", "", "positionType", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedItem", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "", "Lnet/one97/paytm/recharge/model/CJROSActionItemV2;", "itemLevelActions", "Ljm/RFQ3AA8;", "actionsListener", "", "isScrollVertically", "<init>", "(Landroid/content/Context;ILnet/one97/paytm/common/entity/shopping/CJROrderedCart;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Ljava/util/List;Ljm/RFQ3AA8;Z)V", "getItemCount", "()I", "position", "zPJpxWz", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRRechargeItemActionsListView$W7Cnq5;", "q1ORKN", "(Landroid/view/ViewGroup;I)Lnet/one97/paytm/recharge/ordersummary/widget/CJRRechargeItemActionsListView$W7Cnq5;", "holder", "", "qLLw0g", "(Lnet/one97/paytm/recharge/ordersummary/widget/CJRRechargeItemActionsListView$W7Cnq5;I)V", "action", "", "oZ7qYn", "(Lnet/one97/paytm/recharge/model/CJROSActionItemV2;)Ljava/lang/String;", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", SFConstants.VIEW, "Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;", "state", "rjljd6i", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;)V", "type", "dUI84", "(Ljava/lang/String;)V", "osx7Pl0E", "", "getSharedElementMap", "()Ljava/util/Map;", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "cn2fu", "(Landroid/content/Context;Landroid/content/Intent;)V", "v", "onClick", "(Landroid/view/View;)V", "onDetachedFromWindow", "()V", "actionType", "uYRSwDm", "uTIfLNK0", "njNibPNp", "I", "getPositionType", "vo5p9AUA", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "getOrderedItem", "()Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "gmzPK", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "getViewModel", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "zYD7SXW6", "Ljava/util/List;", "getItemLevelActions", "()Ljava/util/List;", "xINpNt2d", "Ljm/RFQ3AA8;", "getActionsListener", "()Ljm/RFQ3AA8;", "fdmP9GD", "Z", "()Z", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "vskcqLTQ", "Ljava/util/ArrayList;", "visibleActions", "pz7TsV", "Ljava/util/Map;", "sharedElementMap", "Lio/reactivex/rxjava3/subjects/RFQ3AA8;", "dNE3s", "Lio/reactivex/rxjava3/subjects/RFQ3AA8;", "getEnableActionObservable", "()Lio/reactivex/rxjava3/subjects/RFQ3AA8;", "enableActionObservable", "i2VlO", "getDisableActionObservable", "disableActionObservable", "zigsCJW", "isCLickable", "setCLickable", "(Z)V", "Lnet/one97/paytm/recharge/widgets/utils/CJREmptyBroadcastReceiver;", "ca3iT", "Lnet/one97/paytm/recharge/widgets/utils/CJREmptyBroadcastReceiver;", "handleCancelActionBroadcastReceiver", "bBHqyf", "GU39Hcg", "W7Cnq5", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJRRechargeItemActionsListView extends RecyclerView implements View.OnClickListener, p298jm.SFMiYa, p422nm.MY3jR {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public CJREmptyBroadcastReceiver handleCancelActionBroadcastReceiver;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final p269io.reactivex.rxjava3.subjects.RFQ3AA8 enableActionObservable;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final boolean isScrollVertically;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final p269io.reactivex.rxjava3.subjects.RFQ3AA8 disableActionObservable;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int positionType;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Map sharedElementMap;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final CJROrderedCart orderedItem;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final ArrayList visibleActions;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final p298jm.RFQ3AA8 actionsListener;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final List itemLevelActions;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean isCLickable;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.U080F {
        public AAnYcst() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.U080F
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            super.getItemOffsets(outRect, view, parent, state);
            CJRRechargeItemActionsListView.this.rjljd6i(outRect, view, parent, state);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView$GU39Hcg, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ TextView aXYSYCVY(Companion companion, Context context, int i10, String str, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                str = "";
            }
            return companion.eszJ2B0a(context, i10, str);
        }

        public static /* synthetic */ CJRRechargeItemActionsListView zDWsfFRp(Companion companion, Context context, int i10, int i11, CJROrderedCart cJROrderedCart, CJROrderSummaryViewModel cJROrderSummaryViewModel, p298jm.RFQ3AA8 rfq3aa8, boolean z10, boolean z11, int i12, Object obj) {
            if ((i12 & 64) != 0) {
                z10 = false;
            }
            if ((i12 & 128) != 0) {
                z11 = false;
            }
            return companion.eLbhX59K(context, i10, i11, cJROrderedCart, cJROrderSummaryViewModel, rfq3aa8, z10, z11);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x003e  */
        public final CJRRechargeItemActionsListView eLbhX59K(Context context, int i10, int i11, CJROrderedCart orderedItem, CJROrderSummaryViewModel viewModel, p298jm.RFQ3AA8 actionsListener, boolean z10, boolean z11) {
            ArrayList arrayList;
            CJROSActionResponseV2 itemLevelActions;
            ArrayList arrayList2;
            CJROSActionResponseV2 itemLevelActions2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
            CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) viewModel.getRechargeItemTapActionResMap().get(Long.valueOf(orderedItem.getId()));
            if (z11) {
                List<CJROSActionItemV2> verticalActions = (cJROSActionResponseV2 == null || (itemLevelActions2 = cJROSActionResponseV2.getItemLevelActions()) == null) ? null : itemLevelActions2.getVerticalActions();
                if (verticalActions instanceof ArrayList) {
                    arrayList = (ArrayList) verticalActions;
                } else {
                    arrayList = null;
                }
            } else {
                List<CJROSActionItemV2> actions = (cJROSActionResponseV2 == null || (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) == null) ? null : itemLevelActions.getActions();
                if (actions instanceof ArrayList) {
                    arrayList = (ArrayList) actions;
                } else {
                    arrayList = null;
                }
            }
            if (arrayList != null) {
                arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    CJROSActionItemV2 cJROSActionItemV2 = (CJROSActionItemV2) obj;
                    boolean zLJEvO = viewModel.lJEvO(cJROSActionItemV2, i10, z10);
                    if (TextUtils.isEmpty(cJROSActionItemV2.getPayType())) {
                        if (zLJEvO && CJRRechargeItemActionsListView.INSTANCE.ivfTYNl(cJROSActionItemV2, i10)) {
                            arrayList2.add(obj);
                        }
                    } else if (zLJEvO && Intrinsics.areEqual(orderedItem.getProductDetail().getAttributes().getPaytype(), cJROSActionItemV2.getPayType()) && CJRRechargeItemActionsListView.INSTANCE.ivfTYNl(cJROSActionItemV2, i10)) {
                        arrayList2.add(obj);
                    }
                }
            } else {
                arrayList2 = null;
            }
            if ((arrayList2 != null ? arrayList2.size() : 0) == 0) {
                return null;
            }
            Intrinsics.checkNotNull(arrayList2);
            return new CJRRechargeItemActionsListView(context, i11, orderedItem, viewModel, arrayList2, actionsListener, z11);
        }

        public final TextView eszJ2B0a(Context context, int i10, String value) {
            TextView textView;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                textView = new TextView(new nozcevf.LNd998w(context, i10));
            } catch (Exception e10) {
                CJRRechargeUtilities.INSTANCE.debugLog("Item action drawing issue with constructor : " + e10.getMessage());
                textView = new TextView(context);
                int iBsO5Vo = p497q7.Lx1jI.bsO5Vo(10);
                int iBsO5Vo2 = p497q7.Lx1jI.bsO5Vo(16);
                textView.setPadding(iBsO5Vo2, iBsO5Vo, iBsO5Vo2, iBsO5Vo);
                textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, net.one97.paytm.recharge.JQAVH.color_os_blue));
                textView.setBackgroundResource(net.one97.paytm.recharge.Bv3FS.selector_os_btn_action_bg_gray);
            }
            textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            textView.setText(value);
            return textView;
        }

        public final boolean ivfTYNl(CJROSActionItemV2 action, int i10) {
            Intrinsics.checkNotNullParameter(action, "action");
            String str = action.getmType();
            CJROSActionItemV2.Companion companion = CJROSActionItemV2.INSTANCE;
            if (Intrinsics.areEqual(str, companion.getACTION_TYPE_IMPS_REFUND()) || Intrinsics.areEqual(str, companion.getACTION_TYPE_PAYMENT_NOT_SHOWING())) {
                return false;
            }
            return (Intrinsics.areEqual(str, companion.getACTION_TYPE_PRO_SHARE()) && i10 == 2) ? false : true;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Ta.LNd998w {
        public static final LNd998w njNibPNp = new LNd998w();

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.GU39Hcg {
        public MY3jR() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return CJRRechargeItemActionsListView.this.getItemCount();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int i10) {
            return CJRRechargeItemActionsListView.this.zPJpxWz(i10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(W7Cnq5 holder, int i10) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            CJRRechargeItemActionsListView.this.qLLw0g(holder, i10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public W7Cnq5 onCreateViewHolder(ViewGroup parent, int i10) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return CJRRechargeItemActionsListView.this.q1ORKN(parent, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Ta.LNd998w {
        public N1vNRFSd() {
        }

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(String str) {
            CJRRechargeItemActionsListView cJRRechargeItemActionsListView = CJRRechargeItemActionsListView.this;
            Intrinsics.checkNotNull(str);
            cJRRechargeItemActionsListView.osx7Pl0E(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Ta.LNd998w {
        public RFQ3AA8() {
        }

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(String str) {
            CJRRechargeItemActionsListView cJRRechargeItemActionsListView = CJRRechargeItemActionsListView.this;
            Intrinsics.checkNotNull(str);
            cJRRechargeItemActionsListView.dUI84(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class W7Cnq5 extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ CJRRechargeItemActionsListView njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(CJRRechargeItemActionsListView cJRRechargeItemActionsListView, TextView itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.njNibPNp = cJRRechargeItemActionsListView;
            itemView.setOnClickListener(cJRRechargeItemActionsListView);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Ta.LNd998w {
        public static final XbU7b njNibPNp = new XbU7b();

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
        }
    }

    public /* synthetic */ CJRRechargeItemActionsListView(Context context, int i10, CJROrderedCart cJROrderedCart, CJROrderSummaryViewModel cJROrderSummaryViewModel, List list, p298jm.RFQ3AA8 rfq3aa8, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i10, cJROrderedCart, cJROrderSummaryViewModel, list, rfq3aa8, (i11 & 64) != 0 ? false : z10);
    }

    @Override // p422nm.MY3jR
    public void cn2fu(Context context, Intent intent) {
        Object obj = null;
        String action = intent != null ? intent.getAction() : null;
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        aAnYcst.dUI84("onReceivedBroadcast : ActionsView received for intentAction -> " + action);
        if (!Intrinsics.areEqual(action, CJROSActionItemV2.INSTANCE.getACTION_TYPE_CANCEL())) {
            aAnYcst.dUI84("onReceivedBroadcast : ActionsView received : Other");
            return;
        }
        CJREmptyBroadcastReceiver cJREmptyBroadcastReceiver = (CJREmptyBroadcastReceiver) this.viewModel.getRegisteredBroadcastReceivers().get(action);
        if (Intrinsics.areEqual(cJREmptyBroadcastReceiver != null ? cJREmptyBroadcastReceiver.getListener() : null, this)) {
            aAnYcst.dUI84("onReceivedBroadcast : ActionsView received : Cancel : Can be handled");
            for (Object obj2 : this.visibleActions) {
                if (StringsKt.equals(((CJROSActionItemV2) obj2).getmType(), action, true)) {
                    obj = obj2;
                    break;
                }
            }
            CJROSActionItemV2 cJROSActionItemV2 = (CJROSActionItemV2) obj;
            if (cJROSActionItemV2 != null) {
                View view = new View(context);
                view.setTag(new Pair(action, cJROSActionItemV2));
                CJROrderActionsListView orderActionClickListener = this.actionsListener.getOrderActionsView();
                if (orderActionClickListener != null) {
                    orderActionClickListener.uTIfLNK0(true, view);
                }
            }
            uYRSwDm(action);
            this.viewModel.getRegisteredBroadcastReceivers().remove(action);
        }
    }

    public final void dUI84(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        CJROSActionItemV2.Companion companion = CJROSActionItemV2.INSTANCE;
        if (Intrinsics.areEqual(type, companion.getACTION_TYPE_AUTOMATIC()) || Intrinsics.areEqual(type, companion.getACTION_TYPE_BILL_CONSENT())) {
            this.visibleActions.clear();
            for (CJROSActionItemV2 cJROSActionItemV2 : this.itemLevelActions) {
                if (cJROSActionItemV2.getIsEnabled() || StringsKt.equals(cJROSActionItemV2.getmType(), type, true)) {
                    cJROSActionItemV2.setEnabled(true);
                    this.visibleActions.add(cJROSActionItemV2);
                }
            }
            RecyclerView.GU39Hcg adapter = getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }

    public final p298jm.RFQ3AA8 getActionsListener() {
        return this.actionsListener;
    }

    public final p269io.reactivex.rxjava3.subjects.RFQ3AA8 getDisableActionObservable() {
        return this.disableActionObservable;
    }

    public final p269io.reactivex.rxjava3.subjects.RFQ3AA8 getEnableActionObservable() {
        return this.enableActionObservable;
    }

    public final int getItemCount() {
        return this.visibleActions.size();
    }

    public final List<CJROSActionItemV2> getItemLevelActions() {
        return this.itemLevelActions;
    }

    public final CJROrderedCart getOrderedItem() {
        return this.orderedItem;
    }

    public final int getPositionType() {
        return this.positionType;
    }

    @Override // p298jm.SFMiYa
    public Map<String, View> getSharedElementMap() {
        return this.sharedElementMap;
    }

    public final CJROrderSummaryViewModel getViewModel() {
        return this.viewModel;
    }

    public final String oZ7qYn(CJROSActionItemV2 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!Intrinsics.areEqual(action.getmType(), CJROSActionItemV2.INSTANCE.getACTION_TYPE_CANCEL())) {
            String label = action.getLabel();
            Intrinsics.checkNotNullExpressionValue(label, "getLabel(...)");
            return label;
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return cJROrderSummaryViewModel.pIeOLUO0(context);
    }

    public void onClick(View v10) {
        CJROrderActionsListView orderActionClickListener = this.actionsListener.getOrderActionsView();
        if (orderActionClickListener != null) {
            orderActionClickListener.uTIfLNK0(true, v10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        p481pm.AAnYcst.eszJ2B0a.dUI84("onReceivedBroadcast : ActionsView onDetachedFromWindow");
        uYRSwDm(CJROSActionItemV2.INSTANCE.getACTION_TYPE_CANCEL());
        super.onDetachedFromWindow();
    }

    public final void osx7Pl0E(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        CJROSActionItemV2.Companion companion = CJROSActionItemV2.INSTANCE;
        if (Intrinsics.areEqual(type, companion.getACTION_TYPE_AUTOMATIC()) || Intrinsics.areEqual(type, companion.getACTION_TYPE_BILL_CONSENT()) || Intrinsics.areEqual(type, companion.getACTION_TYPE_SHARE_VOUCHER_CODE())) {
            this.visibleActions.clear();
            for (CJROSActionItemV2 cJROSActionItemV2 : this.itemLevelActions) {
                if (StringsKt.equals(cJROSActionItemV2.getmType(), type, true)) {
                    cJROSActionItemV2.setEnabled(false);
                } else if (cJROSActionItemV2.getIsEnabled()) {
                    this.visibleActions.add(cJROSActionItemV2);
                }
            }
            RecyclerView.GU39Hcg adapter = getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }

    public final W7Cnq5 q1ORKN(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            Companion companion = INSTANCE;
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new W7Cnq5(this, Companion.aXYSYCVY(companion, context, net.one97.paytm.recharge.NUIvmoc.OSStatusActionTextNoBG, null, 4, null));
        }
        if (viewType == 2) {
            Companion companion2 = INSTANCE;
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            return new W7Cnq5(this, Companion.aXYSYCVY(companion2, context2, net.one97.paytm.recharge.NUIvmoc.OSStatusActionTextBGBlueBorder, null, 4, null));
        }
        if (viewType != 4) {
            Companion companion3 = INSTANCE;
            Context context3 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            return new W7Cnq5(this, Companion.aXYSYCVY(companion3, context3, net.one97.paytm.recharge.NUIvmoc.OSStatusActionTextBGFill, null, 4, null));
        }
        Companion companion4 = INSTANCE;
        Context context4 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        return new W7Cnq5(this, Companion.aXYSYCVY(companion4, context4, net.one97.paytm.recharge.NUIvmoc.OSStatusActionTextBGGrayBorder, null, 4, null));
    }

    public final void qLLw0g(W7Cnq5 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.visibleActions.get(position);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        CJROSActionItemV2 cJROSActionItemV2 = (CJROSActionItemV2) obj;
        View view = holder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        textView.setText(oZ7qYn(cJROSActionItemV2));
        textView.setTag(new Pair(cJROSActionItemV2.getmType(), cJROSActionItemV2));
        if (cJROSActionItemV2.getVisibility() == 3) {
            textView.setTransitionName(cJROSActionItemV2.getmType());
            Map map = this.sharedElementMap;
            if (map instanceof HashMap) {
                map.put(cJROSActionItemV2.getmType(), holder.itemView);
            }
        }
    }

    public final void rjljd6i(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
        if (outRect != null) {
            outRect.set(0, p497q7.Lx1jI.bsO5Vo(16), p497q7.Lx1jI.bsO5Vo(16), 0);
        }
    }

    public final void setCLickable(boolean z10) {
        this.isCLickable = z10;
    }

    public final void uTIfLNK0() {
        CJREmptyBroadcastReceiver cJREmptyBroadcastReceiver;
        String action_type_cancel = CJROSActionItemV2.INSTANCE.getACTION_TYPE_CANCEL();
        ArrayList arrayList = this.visibleActions;
        if (arrayList == null || !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (StringsKt.equals(((CJROSActionItemV2) it2.next()).getmType(), action_type_cancel, true)) {
                    if (this.viewModel.getRegisteredBroadcastReceivers().containsKey(action_type_cancel)) {
                        return;
                    }
                    aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(getContext());
                    Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "getInstance(...)");
                    if (this.viewModel.getRegisteredBroadcastReceivers().containsKey(action_type_cancel) && (cJREmptyBroadcastReceiver = (CJREmptyBroadcastReceiver) this.viewModel.getRegisteredBroadcastReceivers().get(action_type_cancel)) != null) {
                        p481pm.AAnYcst.eszJ2B0a.dUI84("onReceivedBroadcast : ActionsView unregisterReceiver : Already exists previously");
                        mY3jRAXYSYCVY.osx7Pl0E(cJREmptyBroadcastReceiver);
                        this.viewModel.getRegisteredBroadcastReceivers().remove(action_type_cancel);
                    }
                    p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
                    aAnYcst.dUI84("onReceivedBroadcast : ActionsView created receiver for actionType -> " + action_type_cancel);
                    this.handleCancelActionBroadcastReceiver = new CJREmptyBroadcastReceiver(this);
                    HashMap registeredBroadcastReceivers = this.viewModel.getRegisteredBroadcastReceivers();
                    CJREmptyBroadcastReceiver cJREmptyBroadcastReceiver2 = this.handleCancelActionBroadcastReceiver;
                    Intrinsics.checkNotNull(cJREmptyBroadcastReceiver2);
                    registeredBroadcastReceivers.put(action_type_cancel, cJREmptyBroadcastReceiver2);
                    CJREmptyBroadcastReceiver cJREmptyBroadcastReceiver3 = this.handleCancelActionBroadcastReceiver;
                    Intrinsics.checkNotNull(cJREmptyBroadcastReceiver3);
                    mY3jRAXYSYCVY.eLbhX59K(cJREmptyBroadcastReceiver3, new IntentFilter(action_type_cancel));
                    aAnYcst.dUI84("onReceivedBroadcast : ActionsView sent Broadcast READY_LISTENER for actionType -> " + action_type_cancel);
                    Intent intent = new Intent("os_action_listener_ready");
                    intent.putExtra("os_action_type", action_type_cancel);
                    mY3jRAXYSYCVY.zDWsfFRp(intent);
                    return;
                }
            }
        }
    }

    public final void uYRSwDm(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (Intrinsics.areEqual(actionType, CJROSActionItemV2.INSTANCE.getACTION_TYPE_CANCEL())) {
            if (getContext() == null || this.handleCancelActionBroadcastReceiver == null) {
                p481pm.AAnYcst.eszJ2B0a.dUI84("onReceivedBroadcast : ActionsView : ALREADY unregistered for actionType -> " + actionType);
                return;
            }
            p481pm.AAnYcst.eszJ2B0a.dUI84("onReceivedBroadcast : ActionsView : unregisterReceiver for actionType -> " + actionType);
            aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(getContext());
            CJREmptyBroadcastReceiver cJREmptyBroadcastReceiver = this.handleCancelActionBroadcastReceiver;
            Intrinsics.checkNotNull(cJREmptyBroadcastReceiver);
            mY3jRAXYSYCVY.osx7Pl0E(cJREmptyBroadcastReceiver);
            this.handleCancelActionBroadcastReceiver = null;
        }
    }

    public final int zPJpxWz(int position) {
        return ((CJROSActionItemV2) this.visibleActions.get(position)).getButtonType();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRRechargeItemActionsListView(Context context, int i10, CJROrderedCart orderedItem, CJROrderSummaryViewModel viewModel, List itemLevelActions, p298jm.RFQ3AA8 actionsListener, boolean z10) {
        Map<String, View> sharedElementMap;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(itemLevelActions, "itemLevelActions");
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.positionType = i10;
        this.orderedItem = orderedItem;
        this.viewModel = viewModel;
        this.itemLevelActions = itemLevelActions;
        this.actionsListener = actionsListener;
        this.isScrollVertically = z10;
        this.visibleActions = new ArrayList();
        CJROrderActionsListView orderActionClickListener = actionsListener.getOrderActionsView();
        this.sharedElementMap = (orderActionClickListener == null || (sharedElementMap = orderActionClickListener.getSharedElementMap()) == null) ? new HashMap<>(2) : sharedElementMap;
        p269io.reactivex.rxjava3.subjects.RFQ3AA8 rfq3aa8SMxPLer = p269io.reactivex.rxjava3.subjects.RFQ3AA8.sMxPLer();
        Intrinsics.checkNotNullExpressionValue(rfq3aa8SMxPLer, "create(...)");
        this.enableActionObservable = rfq3aa8SMxPLer;
        p269io.reactivex.rxjava3.subjects.RFQ3AA8 rfq3aa8SMxPLer2 = p269io.reactivex.rxjava3.subjects.RFQ3AA8.sMxPLer();
        Intrinsics.checkNotNullExpressionValue(rfq3aa8SMxPLer2, "create(...)");
        this.disableActionObservable = rfq3aa8SMxPLer2;
        this.isCLickable = true;
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        setOverScrollMode(2);
        setNestedScrollingEnabled(false);
        Iterator it2 = itemLevelActions.iterator();
        while (it2.hasNext()) {
            CJROSActionItemV2 cJROSActionItemV2 = (CJROSActionItemV2) it2.next();
            if (cJROSActionItemV2.getIsEnabled()) {
                p298jm.RFQ3AA8 rfq3aa8 = this.actionsListener;
                String str = cJROSActionItemV2.getmType();
                Intrinsics.checkNotNullExpressionValue(str, "getmType(...)");
                if (rfq3aa8.p9kPGd(str, this.enableActionObservable, this.disableActionObservable)) {
                    this.visibleActions.add(cJROSActionItemV2);
                } else {
                    cJROSActionItemV2.setEnabled(false);
                }
            }
        }
        setLayoutManager(new LinearLayoutManager(context, this.isScrollVertically ? 1 : 0, false));
        setAdapter(new MY3jR());
        addItemDecoration(new AAnYcst());
        this.enableActionObservable.jAM6dcNA(new RFQ3AA8(), LNd998w.njNibPNp, new Ta.MY3jR() { // from class: net.one97.paytm.recharge.ordersummary.widget.NUIvmoc
            @Override // Ta.MY3jR
            public final void run() {
                CJRRechargeItemActionsListView.zDWsfFRp();
            }
        });
        this.disableActionObservable.jAM6dcNA(new N1vNRFSd(), XbU7b.njNibPNp, new Ta.MY3jR() { // from class: net.one97.paytm.recharge.ordersummary.widget.O5Z56VT6
            @Override // Ta.MY3jR
            public final void run() {
                CJRRechargeItemActionsListView.ivfTYNl();
            }
        });
        uTIfLNK0();
    }

    public static final void ivfTYNl() {
    }

    public static final void zDWsfFRp() {
    }
}
