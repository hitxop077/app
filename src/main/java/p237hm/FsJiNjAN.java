package p237hm;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.UvR31Td;
import androidx.transition.Fade;
import androidx.transition.TransitionSet;
import com.google.android.material.appbar.AppBarLayout;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryActionURLParams;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRTransactionDetails;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionCheckModel;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionItemModel;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJRBBPSWidget;
import net.one97.paytm.recharge.ordersummary.widget.CJRBaseRechargePromotionalBannerView;
import net.one97.paytm.recharge.ordersummary.widget.CJRBaseRechargePromotionalBannerViewV2;
import net.one97.paytm.recharge.ordersummary.widget.CJROrderActionsListView;
import net.one97.paytm.recharge.ordersummary.widget.CJROrderPaymentDetailsViewV8;
import net.one97.paytm.recharge.ordersummary.widget.CJROtherRechargeItemsWidget;
import net.one97.paytm.recharge.ordersummary.widget.CJRPaymentReminderWidgetV8;
import net.one97.storefront.utils.SFConstants;
import p206gm.O5Z56VT6;
import p451om.MY3jR;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import ypmo8tp.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 ©\u00012\u00020\u0001:\u0002ª\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0014\u0010\fJ)\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\fJ!\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b!\u0010\fJ\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0006H\u0004¢\u0006\u0004\b#\u0010$J-\u0010)\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010'\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010\u0011H\u0004¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0011H\u0014¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0011H\u0014¢\u0006\u0004\b-\u0010,J\u0017\u0010.\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b.\u0010,J\u0017\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u0011H\u0014¢\u0006\u0004\b4\u0010,J\u0019\u00106\u001a\u00020\u00042\b\u00105\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b6\u0010,J\u0019\u00107\u001a\u00020\u00042\b\u00105\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b7\u0010,J\u0019\u0010;\u001a\u00020:2\b\u00109\u001a\u0004\u0018\u000108H\u0014¢\u0006\u0004\b;\u0010<J\u001b\u0010?\u001a\u0004\u0018\u00010:2\b\u0010>\u001a\u0004\u0018\u00010=H\u0014¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0011H\u0014¢\u0006\u0004\bA\u0010,J3\u0010F\u001a\u00020\u00062\u0006\u0010B\u001a\u00020:2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020:0C2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020:0CH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\u00042\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020\u00042\b\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0004\bN\u0010OJ\u0011\u0010Q\u001a\u0004\u0018\u00010PH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\u00042\u0006\u0010S\u001a\u00020=H\u0016¢\u0006\u0004\bT\u0010UJ!\u0010X\u001a\u00020\u00042\u0006\u0010V\u001a\u00020:2\b\u0010W\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\bX\u0010YJ\u0019\u0010[\u001a\u00020\u00042\b\u0010Z\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b[\u0010,J\u000f\u0010\\\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\\\u0010\u0003R\"\u0010d\u001a\u00020]8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR$\u0010l\u001a\u0004\u0018\u00010e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR$\u0010v\u001a\u0004\u0018\u00010P8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010R\"\u0004\bt\u0010uR\u001e\u0010D\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u001e\u0010E\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010xR\"\u0010|\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010\b\"\u0004\b}\u0010$R*\u0010\u0085\u0001\u001a\u0004\u0018\u00010~8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R&\u0010\u0089\u0001\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010{\u001a\u0005\b\u0087\u0001\u0010\b\"\u0005\b\u0088\u0001\u0010$R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0017\u0010\u0090\u0001\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0019\u0010\u0092\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008f\u0001R\u0018\u0010\u0094\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010{R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001c\u0010¤\u0001\u001a\u0005\u0018\u00010¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001c\u0010¨\u0001\u001a\u0005\u0018\u00010¥\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001¨\u0006«\u0001"}, d2 = {"Lhm/FsJiNjAN;", "LSl/GU39Hcg;", "<init>", "()V", "", "bdisc7a", "", "uwVTjyq", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "outState", "onSaveInstanceState", SFConstants.VIEW, "nXpFZpm", "(Landroid/view/View;Landroid/os/Bundle;)V", "lJbmTkk", "isComponentRecreated", "oc8Tbfa", "(Z)V", "Landroid/widget/ImageView;", "actionHome", "logoPaytm", "shareView", "uQYm2Wum", "(Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/view/View;)V", "hTBFqFPh", "(Landroid/view/View;)V", "r3XKhbvb", "yuVF0a", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "orderSummary", "pkC1aPfm", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "bannerView", "ag50RLn1", "viewDetailsBtn", "s6YWl", "aIDER", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryProductDetail;", Ac.RFQ3AA8.GTM_KEY_PRODUCT_DETAIL_ECOMMERCE_EVENT, "", "nixfT0", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryProductDetail;)Ljava/lang/String;", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedCart", "b2Rm3GCi", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)Ljava/lang/String;", "rVUZ0kT", "type", "Lio/reactivex/rxjava3/subjects/LNd998w;", "enableActionObservable", "disableActionObservable", "p9kPGd", "(Ljava/lang/String;Lio/reactivex/rxjava3/subjects/LNd998w;Lio/reactivex/rxjava3/subjects/LNd998w;)Z", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;", "action", "setBillConsent", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;)V", "Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionCheckModel;", "response", "gVPJ4", "(Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionCheckModel;)V", "Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "getOrderActionClickListener", "()Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "orderedItem", "mpAwBV", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "actionType", "message", "v5dmPkk", "(Ljava/lang/String;Ljava/lang/String;)V", "v", "onClick", "onDestroyView", "Landroidx/fragment/app/Fragment;", "unpHX", "Landroidx/fragment/app/Fragment;", "fHcjTPEy", "()Landroidx/fragment/app/Fragment;", "rTaR0", "(Landroidx/fragment/app/Fragment;)V", "successCategoryFragment", "Landroidx/cardview/widget/CardView;", "jac3rpKK", "Landroidx/cardview/widget/CardView;", "getContainerCardRechargeItem", "()Landroidx/cardview/widget/CardView;", "setContainerCardRechargeItem", "(Landroidx/cardview/widget/CardView;)V", "containerCardRechargeItem", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRPaymentReminderWidgetV8;", "egwiL", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRPaymentReminderWidgetV8;", "paymentAutomaticWidget", "hPPIn", "Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "getOrderActionsView", "setOrderActionsView", "(Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;)V", "orderActionsView", "tEbMphw", "Lio/reactivex/rxjava3/subjects/LNd998w;", "vzUOf", "tsE7SX", "Z", "isStatusBannerAnimPending", "setStatusBannerAnimPending", "LRa/RFQ3AA8;", "rNBr2J6", "LRa/RFQ3AA8;", "getDisposableOrderSummaryRes", "()LRa/RFQ3AA8;", "setDisposableOrderSummaryRes", "(LRa/RFQ3AA8;)V", "disposableOrderSummaryRes", "gWHlGdCk", "getShowOnlyItemDetails", "setShowOnlyItemDetails", "showOnlyItemDetails", "Lnet/one97/paytm/recharge/ordersummary/widget/AAnYcst;", "mmRtg", "Lnet/one97/paytm/recharge/ordersummary/widget/AAnYcst;", "mFloatingBarWidgetHandler", "iAc5tE", "I", "HIDE_THRESHOLD", "jjhZYMmG", "scrolledDistance", "xDFeab8G", "controlsVisible", "Landroidx/core/widget/NestedScrollView;", "kTQyJgB", "Landroidx/core/widget/NestedScrollView;", "nestedScrollView", "Landroidx/appcompat/widget/Toolbar;", "qfNLGfG", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "Landroidx/constraintlayout/widget/ConstraintLayout;", "iKLSkMU1", "Landroidx/constraintlayout/widget/ConstraintLayout;", "custom_toolbar", "Lcom/google/android/material/appbar/AppBarLayout;", "pl7gz", "Lcom/google/android/material/appbar/AppBarLayout;", "appbar_layout", "Landroid/widget/FrameLayout;", "dUMDR3", "Landroid/widget/FrameLayout;", "floating_nav_bar", "utI2b6", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class FsJiNjAN extends Sl.GU39Hcg {

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public FrameLayout floating_nav_bar;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public CJRPaymentReminderWidgetV8 paymentAutomaticWidget;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public boolean showOnlyItemDetails;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public CJROrderActionsListView orderActionsView;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public ConstraintLayout custom_toolbar;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public CardView containerCardRechargeItem;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public int scrolledDistance;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public NestedScrollView nestedScrollView;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public net.one97.paytm.recharge.ordersummary.widget.AAnYcst mFloatingBarWidgetHandler;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public AppBarLayout appbar_layout;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public Toolbar toolbar;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public Ra.RFQ3AA8 disposableOrderSummaryRes;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public p269io.reactivex.rxjava3.subjects.LNd998w enableActionObservable;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public boolean isStatusBannerAnimPending;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public Fragment successCategoryFragment;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public p269io.reactivex.rxjava3.subjects.LNd998w disableActionObservable;
    public static final long qIFPdAS = 125;
    public static final long rIHX3 = 250;
    public static final long rVVCuD = 60;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public final int HIDE_THRESHOLD = Lx1jI.bsO5Vo(100);

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public boolean controlsVisible = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ml.LNd998w {
        public AAnYcst() {
        }

        @Override // Ml.LNd998w
        public void aXYSYCVY(boolean z10) {
            if (z10) {
                FsJiNjAN.this.gVPJ4(null);
            }
        }

        @Override // Ml.LNd998w
        public void eLbhX59K() {
            CJRPaymentReminderWidgetV8 cJRPaymentReminderWidgetV8 = FsJiNjAN.this.paymentAutomaticWidget;
            if (cJRPaymentReminderWidgetV8 != null) {
                cJRPaymentReminderWidgetV8.setAutomaticResponse(FsJiNjAN.this.gPR8wSDL().getAutomaticSubscriptionStatusResponse());
            }
        }

        @Override // Ml.LNd998w
        public void eszJ2B0a(CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel) {
            CJRPaymentReminderWidgetV8 cJRPaymentReminderWidgetV8 = FsJiNjAN.this.paymentAutomaticWidget;
            if (cJRPaymentReminderWidgetV8 != null) {
                cJRPaymentReminderWidgetV8.setAutomaticResponse(null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ItX6BnZf {
        @Override // ypmo8tp.ItX6BnZf
        public void zDWsfFRp(List list, Map map) {
            super.zDWsfFRp(list, map);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ View vo5p9AUA;

        public N1vNRFSd(View view) {
            this.vo5p9AUA = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTreeObserver viewTreeObserver;
            NestedScrollView nestedScrollView = FsJiNjAN.this.nestedScrollView;
            if (nestedScrollView != null && (viewTreeObserver = nestedScrollView.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            FsJiNjAN.this.hYBrF(new Rect());
            NestedScrollView nestedScrollView2 = FsJiNjAN.this.nestedScrollView;
            if (nestedScrollView2 != null) {
                nestedScrollView2.getHitRect(FsJiNjAN.this.getScrollBounds());
            }
            int[] iArr = {0, 0};
            NestedScrollView nestedScrollView3 = FsJiNjAN.this.nestedScrollView;
            if (nestedScrollView3 != null) {
                nestedScrollView3.getLocationOnScreen(iArr);
            }
            Rect rectZqnm7T = FsJiNjAN.this.getScrollBounds();
            if (rectZqnm7T != null) {
                rectZqnm7T.left = iArr[0];
            }
            Rect rectZqnm7T2 = FsJiNjAN.this.getScrollBounds();
            if (rectZqnm7T2 != null) {
                rectZqnm7T2.top = iArr[1];
            }
            FsJiNjAN.this.yuVF0a(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Ta.LNd998w {
        public static final W7Cnq5 njNibPNp = new W7Cnq5();

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Ta.LNd998w {
        public XbU7b() {
        }

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(CJROrderSummary cJROrderSummary) {
            FsJiNjAN fsJiNjAN = FsJiNjAN.this;
            Intrinsics.checkNotNull(cJROrderSummary);
            fsJiNjAN.pkC1aPfm(cJROrderSummary);
        }
    }

    public static final void aDOYv(FsJiNjAN fsJiNjAN, NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
        int iComputeVerticalScrollOffset = nestedScrollView != null ? nestedScrollView.computeVerticalScrollOffset() : 0;
        fsJiNjAN.scrolledDistance = iComputeVerticalScrollOffset;
        int i14 = fsJiNjAN.HIDE_THRESHOLD;
        if (iComputeVerticalScrollOffset > i14 && fsJiNjAN.controlsVisible) {
            net.one97.paytm.recharge.ordersummary.widget.AAnYcst aAnYcst = fsJiNjAN.mFloatingBarWidgetHandler;
            if (aAnYcst != null) {
                aAnYcst.dUI84();
            }
            fsJiNjAN.controlsVisible = false;
            return;
        }
        if (iComputeVerticalScrollOffset >= i14 || fsJiNjAN.controlsVisible) {
            return;
        }
        net.one97.paytm.recharge.ordersummary.widget.AAnYcst aAnYcst2 = fsJiNjAN.mFloatingBarWidgetHandler;
        if (aAnYcst2 != null) {
            aAnYcst2.oZ7qYn();
        }
        fsJiNjAN.controlsVisible = true;
    }

    public static final void mCGnzV2j(FsJiNjAN fsJiNjAN) {
        View viewWfoNLtWI = fsJiNjAN.getBannerStatusView();
        Intrinsics.checkNotNull(viewWfoNLtWI);
        fsJiNjAN.ag50RLn1(viewWfoNLtWI);
    }

    public static final void mr1fTNK(FsJiNjAN fsJiNjAN) {
        View viewWfoNLtWI = fsJiNjAN.getBannerStatusView();
        Intrinsics.checkNotNull(viewWfoNLtWI);
        fsJiNjAN.ag50RLn1(viewWfoNLtWI);
    }

    public static final void odQfI1(FsJiNjAN fsJiNjAN, View view) {
        FragmentActivity activity = fsJiNjAN.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final void ybuvckV(FsJiNjAN fsJiNjAN) {
        fsJiNjAN.bdisc7a();
    }

    @Override // Sl.GU39Hcg
    public void ag50RLn1(View bannerView) {
        Intrinsics.checkNotNullParameter(bannerView, "bannerView");
        if (this.showOnlyItemDetails) {
            bannerView.setVisibility(0);
            return;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.0f);
        scaleAnimation.setDuration(200L);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setAnimationListener(new HicDZW(bannerView, this));
        bannerView.setVisibility(4);
        bannerView.startAnimation(scaleAnimation);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0024  */
    /* JADX WARN: Code duplicated, block: B:16:0x0025 A[Catch: Exception -> 0x002e, TRY_LEAVE, TryCatch #0 {Exception -> 0x002e, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x0013, B:13:0x0020, B:16:0x0025, B:11:0x0018), top: B:23:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002b, code lost:
    
        if (r1.longValue() == r2) goto L19;
     */
    @Override // Sl.GU39Hcg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String b2Rm3GCi(net.one97.paytm.common.entity.shopping.CJROrderedCart r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L12
            net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail r1 = r7.getProductDetail()     // Catch: java.lang.Exception -> L2e
            if (r1 == 0) goto L12
            long r1 = r1.getCategoryId()     // Catch: java.lang.Exception -> L2e
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Exception -> L2e
            goto L13
        L12:
            r1 = r0
        L13:
            long r2 = net.one97.paytm.recharge.common.utils.AL02fFI.aXYSYCVY     // Catch: java.lang.Exception -> L2e
            if (r1 != 0) goto L18
            goto L20
        L18:
            long r4 = r1.longValue()     // Catch: java.lang.Exception -> L2e
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 == 0) goto L2d
        L20:
            long r2 = net.one97.paytm.recharge.common.utils.AL02fFI.eLbhX59K     // Catch: java.lang.Exception -> L2e
            if (r1 != 0) goto L25
            goto L2e
        L25:
            long r4 = r1.longValue()     // Catch: java.lang.Exception -> L2e
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L2e
        L2d:
            return r0
        L2e:
            java.lang.String r7 = super.b2Rm3GCi(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p237hm.FsJiNjAN.b2Rm3GCi(net.one97.paytm.common.entity.shopping.CJROrderedCart):java.lang.String");
    }

    public final void bdisc7a() {
        if (uwVTjyq() && getActivity() != null && (getActivity() instanceof AJRechargeOrderSummaryActivity)) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
            CJROrderSummary orderSummary = gPR8wSDL().getOrderSummary();
            Intrinsics.checkNotNull(orderSummary);
            String id2 = orderSummary.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            ((AJRechargeOrderSummaryActivity) activity).tEbMphw(id2, p481pm.AAnYcst.eszJ2B0a.oyaOvpOs(MY3jR.OS_POOLING, p451om.N1vNRFSd.UNDEFINED));
        }
    }

    public final Fragment fHcjTPEy() {
        Fragment fragment = this.successCategoryFragment;
        if (fragment != null) {
            return fragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("successCategoryFragment");
        return null;
    }

    public final void gVPJ4(CJRAutomaticSubscriptionCheckModel response) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.paymentAutomaticWidget = new CJRPaymentReminderWidgetV8(contextRequireContext, gPR8wSDL(), eLTtT(), this, 2, response);
        LinearLayout linearLayoutIQdQxA = getContainerDetails();
        Intrinsics.checkNotNull(linearLayoutIQdQxA);
        linearLayoutIQdQxA.addView(this.paymentAutomaticWidget, 0);
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    /* JADX INFO: renamed from: getOrderActionClickListener, reason: from getter */
    public CJROrderActionsListView getOrderActionsView() {
        return this.orderActionsView;
    }

    @Override // Sl.GU39Hcg
    public void hTBFqFPh(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (gPR8wSDL().kHUok5hr().size() > 1) {
            this.disposableOrderSummaryRes = gPR8wSDL().getOrderSummaryResObservable().jAM6dcNA(new XbU7b(), W7Cnq5.njNibPNp, new Ta.MY3jR() { // from class: hm.QLaNltKD
                @Override // Ta.MY3jR
                public final void run() {
                    FsJiNjAN.gQPRgpV();
                }
            });
        }
        hmKWj3(LayoutInflater.from(getContext()).inflate(aDAs2Wj(), (ViewGroup) null));
        View viewWfoNLtWI = getBannerStatusView();
        Intrinsics.checkNotNull(viewWfoNLtWI);
        TextView textView = (TextView) viewWfoNLtWI.findViewById(VVpVRy.txt_banner_recharge_status);
        if (textView != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelGPR8wSDL = gPR8wSDL();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView.setText(cJROrderSummaryViewModelGPR8wSDL.sgXstV(contextRequireContext, false, eLTtT(), this.showOnlyItemDetails));
        }
        if (textView != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelGPR8wSDL2 = gPR8wSDL();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            textView.setBackgroundColor(cJROrderSummaryViewModelGPR8wSDL2.gOqrBax(contextRequireContext2, eLTtT(), this.showOnlyItemDetails));
        }
        FrameLayout frameLayout = (FrameLayout) view.findViewById(VVpVRy.txt_banner_status);
        if (frameLayout != null) {
            frameLayout.addView(getBannerStatusView(), new ViewGroup.LayoutParams(-1, -2));
        }
        Fragment fragmentIQPti = getChildFragmentManager().iQPti(gPR8wSDL().e0iijGfH());
        if (fragmentIQPti == null || !Intrinsics.areEqual(fragmentIQPti.getClass().getName(), gPR8wSDL().e0iijGfH())) {
            FrameLayout frameLayout2 = (FrameLayout) view.findViewById(VVpVRy.container_frame_recharge_item);
            if (getContext() != null) {
                Bundle bundle = new Bundle();
                if (getArguments() != null) {
                    bundle.putAll(getArguments());
                }
                rTaR0(Fragment.instantiate(requireContext(), gPR8wSDL().e0iijGfH(), bundle));
                for (Fragment fragment : getChildFragmentManager().oG3PNj()) {
                    UvR31Td uvR31TdRtsRj = getChildFragmentManager().rtsRj();
                    Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
                    uvR31TdRtsRj.rtsRj(fragment);
                    uvR31TdRtsRj.qLLw0g();
                }
                getChildFragmentManager().rtsRj().eLbhX59K(frameLayout2.getId(), fHcjTPEy(), gPR8wSDL().e0iijGfH()).qLLw0g();
            }
        }
    }

    @Override // Sl.GU39Hcg
    public void lJbmTkk(Bundle savedInstanceState) {
        ArrayList arrayList;
        CJROSActionResponseV2 itemLevelActions;
        List<CJROSActionItemV2> actions;
        Window window;
        if (getContext() instanceof AJRechargeOrderSummaryActivity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity");
            ((AJRechargeOrderSummaryActivity) context).jbJcSKo(8);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.addFlags(67108864);
        }
        FragmentActivity activity2 = getActivity();
        this.nestedScrollView = activity2 != null ? (NestedScrollView) activity2.findViewById(VVpVRy.nestedScrollView) : null;
        FragmentActivity activity3 = getActivity();
        this.toolbar = activity3 != null ? (Toolbar) activity3.findViewById(VVpVRy.toolbar) : null;
        FragmentActivity activity4 = getActivity();
        this.custom_toolbar = activity4 != null ? (ConstraintLayout) activity4.findViewById(VVpVRy.custom_toolbar) : null;
        FragmentActivity activity5 = getActivity();
        this.appbar_layout = activity5 != null ? (AppBarLayout) activity5.findViewById(VVpVRy.appbar_layout) : null;
        FragmentActivity activity6 = getActivity();
        this.floating_nav_bar = activity6 != null ? (FrameLayout) activity6.findViewById(VVpVRy.floating_nav_bar) : null;
        Toolbar toolbar = this.toolbar;
        ViewGroup.LayoutParams layoutParams = toolbar != null ? toolbar.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        ((LinearLayout.LayoutParams) ((AppBarLayout.LayoutParams) layoutParams)).topMargin = Lx1jI.vBYu1(requireContext());
        ConstraintLayout constraintLayout = this.custom_toolbar;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundColor(0);
        }
        ConstraintLayout constraintLayout2 = this.custom_toolbar;
        ImageView imageView = constraintLayout2 != null ? (ImageView) constraintLayout2.findViewById(VVpVRy.textView45) : null;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ConstraintLayout constraintLayout3 = this.custom_toolbar;
        TextView textView = constraintLayout3 != null ? (TextView) constraintLayout3.findViewById(VVpVRy.share) : null;
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) gPR8wSDL().getRechargeItemTapActionResMap().get(Long.valueOf(eLTtT().getId()));
        if (cJROSActionResponseV2 == null || (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) == null || (actions = itemLevelActions.getActions()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : actions) {
                CJROSActionItemV2 cJROSActionItemV2 = (CJROSActionItemV2) obj;
                CJROSActionItemV2.Companion companion = CJROSActionItemV2.INSTANCE;
                if (StringsKt.equals(companion.getACTION_TYPE_PRO_SHARE(), cJROSActionItemV2.getmType(), true) || (StringsKt.equals(companion.getACTION_TYPE_SHARE(), cJROSActionItemV2.getmType(), true) && (cJROSActionItemV2.getToolbarVisibility() == 2 || cJROSActionItemV2.getToolbarVisibility() == 3))) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList != null && arrayList.size() == 1 && (getContext() instanceof p298jm.VVpVRy)) {
            if (textView != null) {
                textView.setTag(new Pair(((CJROSActionItemV2) arrayList.get(0)).getmType(), arrayList.get(0)));
            }
            if (textView != null) {
                textView.setOnClickListener(this);
            }
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
        ConstraintLayout constraintLayout4 = this.custom_toolbar;
        ImageView imageView2 = constraintLayout4 != null ? (ImageView) constraintLayout4.findViewById(VVpVRy.home) : null;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: hm.YcaGN
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FsJiNjAN.odQfI1(this.njNibPNp, view);
                }
            });
        }
        AppBarLayout appBarLayout = this.appbar_layout;
        if (appBarLayout != null) {
            appBarLayout.setBackgroundColor(-1);
        }
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public void mpAwBV(CJROrderedCart orderedItem) {
        O5Z56VT6 mNeedHelpDialog;
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        if (this.showOnlyItemDetails && (mNeedHelpDialog = getMNeedHelpDialog()) != null) {
            mNeedHelpDialog.zECWbFJ(false);
        }
        super.mpAwBV(orderedItem);
    }

    @Override // Sl.GU39Hcg
    public void nXpFZpm(View view, Bundle savedInstanceState) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        Bundle arguments = getArguments();
        this.showOnlyItemDetails = arguments != null ? arguments.getBoolean("recharge.show.item.details") : false;
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.containsKey(SFMiYa.EXTRA_INTENT_RECHARGE_ITEM)) {
            Bundle arguments3 = getArguments();
            Serializable serializable = arguments3 != null ? arguments3.getSerializable(SFMiYa.EXTRA_INTENT_RECHARGE_ITEM) : null;
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.common.entity.shopping.CJROrderedCart");
            qi41xwp((CJROrderedCart) serializable);
        }
        this.nestedScrollView = (NestedScrollView) view.findViewById(VVpVRy.nestedScrollView);
        this.toolbar = (Toolbar) view.findViewById(VVpVRy.toolbar);
        this.custom_toolbar = (ConstraintLayout) view.findViewById(VVpVRy.custom_toolbar);
        this.appbar_layout = (AppBarLayout) view.findViewById(VVpVRy.appbar_layout);
        this.floating_nav_bar = (FrameLayout) view.findViewById(VVpVRy.floating_nav_bar);
        if (savedInstanceState != null) {
            CJRRechargeUtilities.INSTANCE.debugLog("success-detail : screen re-created");
            if (savedInstanceState.containsKey("tapActionRes")) {
                Serializable serializable2 = savedInstanceState.getSerializable("tapActionRes");
                CJROSActionResponseV2 cJROSActionResponseV2 = serializable2 instanceof CJROSActionResponseV2 ? (CJROSActionResponseV2) serializable2 : null;
                if (cJROSActionResponseV2 != null) {
                    gPR8wSDL().getRechargeItemTapActionResMap().put(Long.valueOf(eLTtT().getId()), cJROSActionResponseV2);
                }
            }
            this.isStatusBannerAnimPending = true;
        } else {
            CJRRechargeUtilities.INSTANCE.debugLog("success-detail : screen created");
        }
        NestedScrollView nestedScrollView = this.nestedScrollView;
        if (nestedScrollView != null) {
            nestedScrollView.setNestedScrollingEnabled(false);
        }
        View viewFindViewById = view.findViewById(VVpVRy.container_details);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
        bglEEIR((LinearLayout) viewFindViewById);
        View viewFindViewById2 = view.findViewById(VVpVRy.container_card_recharge_item);
        this.containerCardRechargeItem = viewFindViewById2 instanceof CardView ? (CardView) viewFindViewById2 : null;
        FragmentActivity activity = getActivity();
        if (activity != null && (frameLayout = this.floating_nav_bar) != null) {
            this.mFloatingBarWidgetHandler = new net.one97.paytm.recharge.ordersummary.widget.AAnYcst(activity, frameLayout, null, gPR8wSDL().getMOrderSummaryDataRepo(), gPR8wSDL(), eLTtT(), 4, null);
        }
        oc8Tbfa(savedInstanceState != null || this.showOnlyItemDetails);
        hTBFqFPh(view);
        r3XKhbvb(view);
        bdisc7a();
    }

    @Override // Sl.GU39Hcg
    public String nixfT0(CJROrderSummaryProductDetail productDetail) {
        String payTypeDisplayLabel;
        String operatorDisplayLabel;
        String rechargeNumber;
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderedCart cJROrderedCart;
        CJRAttributes attributes;
        CJRAttributes attributes2;
        int i10 = Gyx10a.recharge_of;
        if (productDetail == null || (attributes2 = productDetail.getAttributes()) == null || (payTypeDisplayLabel = attributes2.getPayTypeDisplayLabel()) == null) {
            payTypeDisplayLabel = "";
        }
        if (productDetail == null || (attributes = productDetail.getAttributes()) == null || (operatorDisplayLabel = attributes.getOperatorDisplayLabel()) == null) {
            operatorDisplayLabel = "";
        }
        CJROrderSummary mOrderSummary = getMOrderSummary();
        if (mOrderSummary == null || (orderedCartList = mOrderSummary.getOrderedCartList()) == null || (cJROrderedCart = orderedCartList.get(0)) == null || (rechargeNumber = cJROrderedCart.getRechargeNumber()) == null) {
            rechargeNumber = "";
        }
        String string = getString(i10, payTypeDisplayLabel, operatorDisplayLabel, "", rechargeNumber);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void oc8Tbfa(boolean isComponentRecreated) {
        ConstraintLayout constraintLayout = this.custom_toolbar;
        ImageView imageView = constraintLayout != null ? (ImageView) constraintLayout.findViewById(VVpVRy.textView45) : null;
        ConstraintLayout constraintLayout2 = this.custom_toolbar;
        TextView textView = constraintLayout2 != null ? (TextView) constraintLayout2.findViewById(VVpVRy.share) : null;
        ConstraintLayout constraintLayout3 = this.custom_toolbar;
        ImageView imageView2 = constraintLayout3 != null ? (ImageView) constraintLayout3.findViewById(VVpVRy.home) : null;
        setEnterSharedElementCallback(new LNd998w());
        uQYm2Wum(imageView2, imageView, textView);
    }

    @Override // Sl.GU39Hcg, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        removeProgressDialog();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != 203) {
            if (requestCode != 2020) {
                super.onActivityResult(requestCode, resultCode, data);
            }
        } else if (resultCode == -1) {
            gPR8wSDL().mnnFu(null);
            gPR8wSDL().q621agW(new GU39Hcg());
        }
    }

    @Override // Sl.GU39Hcg, android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = VVpVRy.share;
        if (numValueOf == null || numValueOf.intValue() != i10) {
            super.onClick(v10);
            return;
        }
        CJROrderActionsListView cJROrderActionsListView = this.orderActionsView;
        if (cJROrderActionsListView != null) {
            cJROrderActionsListView.onClick(v10);
        }
    }

    @Override // p237hm.AAnYcst, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        boolean z10 = arguments != null ? arguments.getBoolean("recharge.show.item.details") : false;
        this.showOnlyItemDetails = z10;
        if (z10) {
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.xAepMXB(new Fade());
        transitionSet.nZaGFW(375L);
        setEnterTransition(transitionSet);
        postponeEnterTransition();
    }

    @Override // Sl.GU39Hcg, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.content_container_success_recharge_order_summary_v8, container, false);
    }

    @Override // p237hm.AAnYcst, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Ra.RFQ3AA8 rfq3aa8 = this.disposableOrderSummaryRes;
        if (rfq3aa8 != null) {
            Intrinsics.checkNotNull(rfq3aa8);
            if (rfq3aa8.isDisposed()) {
                return;
            }
            Ra.RFQ3AA8 rfq3aa9 = this.disposableOrderSummaryRes;
            Intrinsics.checkNotNull(rfq3aa9);
            rfq3aa9.dispose();
        }
    }

    @Override // p237hm.AAnYcst, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        try {
            outState.putSerializable("tapActionRes", (Serializable) gPR8wSDL().getRechargeItemTapActionResMap().get(Long.valueOf(eLTtT().getId())));
        } catch (Exception e10) {
            p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
            aAnYcst.dUI84("P2 SuccessDetail screen : onSaveInstanceState : ViewModel is not initialized");
            aAnYcst.oZ7qYn(e10);
        }
        super.onSaveInstanceState(outState);
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public boolean p9kPGd(String type, p269io.reactivex.rxjava3.subjects.LNd998w enableActionObservable, p269io.reactivex.rxjava3.subjects.LNd998w disableActionObservable) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(enableActionObservable, "enableActionObservable");
        Intrinsics.checkNotNullParameter(disableActionObservable, "disableActionObservable");
        this.enableActionObservable = enableActionObservable;
        this.disableActionObservable = disableActionObservable;
        CJROSActionItemV2.Companion companion = CJROSActionItemV2.INSTANCE;
        if (Intrinsics.areEqual(type, companion.getACTION_TYPE_AUTOMATIC())) {
            gPR8wSDL().q621agW(new RFQ3AA8(enableActionObservable));
            return false;
        }
        if (Intrinsics.areEqual(type, companion.getACTION_TYPE_BILL_CONSENT())) {
            return false;
        }
        return super.p9kPGd(type, enableActionObservable, disableActionObservable);
    }

    public void pkC1aPfm(CJROrderSummary orderSummary) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        View viewWfoNLtWI = getBannerStatusView();
        TextView textView = viewWfoNLtWI != null ? (TextView) viewWfoNLtWI.findViewById(VVpVRy.txt_banner_recharge_status) : null;
        if (textView != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelGPR8wSDL = gPR8wSDL();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView.setText(cJROrderSummaryViewModelGPR8wSDL.sgXstV(contextRequireContext, false, eLTtT(), this.showOnlyItemDetails));
        }
        if (textView != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelGPR8wSDL2 = gPR8wSDL();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            textView.setBackgroundColor(cJROrderSummaryViewModelGPR8wSDL2.gOqrBax(contextRequireContext2, eLTtT(), this.showOnlyItemDetails));
        }
        View view = getView();
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: hm.CWlPQz9u
                @Override // java.lang.Runnable
                public final void run() {
                    FsJiNjAN.ybuvckV(this.njNibPNp);
                }
            }, gPR8wSDL().ueK9oLv());
        }
    }

    @Override // Sl.GU39Hcg
    public void r3XKhbvb(View view) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        NestedScrollView nestedScrollView = this.nestedScrollView;
        if (nestedScrollView != null && (viewTreeObserver = nestedScrollView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new N1vNRFSd(view));
        }
        NestedScrollView nestedScrollView2 = this.nestedScrollView;
        if (nestedScrollView2 != null) {
            nestedScrollView2.setOnScrollChangeListener(new NestedScrollView.N1vNRFSd() { // from class: hm.UvR31Td
                @Override // androidx.core.widget.NestedScrollView.N1vNRFSd
                public final void eszJ2B0a(NestedScrollView nestedScrollView3, int i10, int i11, int i12, int i13) {
                    FsJiNjAN.aDOYv(this.eszJ2B0a, nestedScrollView3, i10, i11, i12, i13);
                }
            });
        }
    }

    public final void rTaR0(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<set-?>");
        this.successCategoryFragment = fragment;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x024a  */
    @Override // Sl.GU39Hcg
    public void rVUZ0kT(View view) {
        boolean z10;
        CJROSActionItemV2 cJROSActionItemV2;
        LinearLayout linearLayoutIQdQxA;
        Object obj;
        ArrayList arrayList;
        LinearLayout linearLayoutIQdQxA2;
        String string;
        String string2;
        FsJiNjAN fsJiNjAN = this;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!fsJiNjAN.showOnlyItemDetails) {
            if (fsJiNjAN.gPR8wSDL().kHUok5hr().size() > 1) {
                LinearLayout linearLayoutIQdQxA3 = fsJiNjAN.getContainerDetails();
                Intrinsics.checkNotNull(linearLayoutIQdQxA3);
                Context contextRequireContext = fsJiNjAN.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                linearLayoutIQdQxA3.addView(new CJROtherRechargeItemsWidget(contextRequireContext, fsJiNjAN.gPR8wSDL(), CJROtherRechargeItemsWidget.INSTANCE.eLbhX59K(), 2, null, fsJiNjAN, 16, null));
            }
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            CJROrderSummaryProductDetail productDetail = eLTtT().getProductDetail();
            String strSgCXktTD = gTMLoader.sgCXktTD(productDetail != null ? Long.valueOf(productDetail.getCategoryId()).toString() : null);
            if (gTMLoader.hFmLjv() && !TextUtils.isEmpty(strSgCXktTD) && URLUtil.isValidUrl(strSgCXktTD)) {
                LinearLayout linearLayoutIQdQxA4 = getContainerDetails();
                Intrinsics.checkNotNull(linearLayoutIQdQxA4);
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                CJROrderSummaryProductDetail productDetail2 = eLTtT().getProductDetail();
                String str = (productDetail2 == null || (string2 = Long.valueOf(productDetail2.getCategoryId()).toString()) == null) ? "" : string2;
                int i10 = JQAVH.v3_promo_title_bg;
                int i11 = JQAVH.v3_text_2;
                String screenName = gPR8wSDL().getScreenName();
                CJROrderedCart cJROrderedCartZnIff = gPR8wSDL().znIff();
                linearLayoutIQdQxA4.addView(new CJRBaseRechargePromotionalBannerViewV2(fragmentActivityRequireActivity, strSgCXktTD, false, str, i10, i11, screenName, (cJROrderedCartZnIff == null || (string = Long.valueOf(cJROrderedCartZnIff.getVerticalId()).toString()) == null) ? "" : string, false, null, false, null, 3840, null));
            }
            LinearLayout linearLayoutIQdQxA5 = getContainerDetails();
            Intrinsics.checkNotNull(linearLayoutIQdQxA5);
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            CJROrderSummaryViewModel cJROrderSummaryViewModelGPR8wSDL = gPR8wSDL();
            CJROtherRechargeItemsWidget.Companion lNd998w = CJROtherRechargeItemsWidget.INSTANCE;
            int i12 = 16;
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i13 = 2;
            List list = null;
            fsJiNjAN = this;
            linearLayoutIQdQxA5.addView(new CJROtherRechargeItemsWidget(contextRequireContext2, cJROrderSummaryViewModelGPR8wSDL, lNd998w.eszJ2B0a(), i13, list, fsJiNjAN, i12, defaultConstructorMarker));
            LinearLayout linearLayoutIQdQxA6 = getContainerDetails();
            Intrinsics.checkNotNull(linearLayoutIQdQxA6);
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            linearLayoutIQdQxA6.addView(new CJROtherRechargeItemsWidget(contextRequireContext3, gPR8wSDL(), lNd998w.zDWsfFRp(), i13, list, fsJiNjAN, i12, defaultConstructorMarker));
            LinearLayout linearLayoutIQdQxA7 = getContainerDetails();
            Intrinsics.checkNotNull(linearLayoutIQdQxA7);
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            linearLayoutIQdQxA7.addView(new CJROtherRechargeItemsWidget(contextRequireContext4, gPR8wSDL(), lNd998w.aXYSYCVY(), i13, list, fsJiNjAN, i12, defaultConstructorMarker));
            LinearLayout linearLayoutIQdQxA8 = getContainerDetails();
            Intrinsics.checkNotNull(linearLayoutIQdQxA8);
            Context contextRequireContext5 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
            linearLayoutIQdQxA8.addView(new CJROtherRechargeItemsWidget(contextRequireContext5, gPR8wSDL(), lNd998w.ivfTYNl(), i13, list, fsJiNjAN, i12, defaultConstructorMarker));
            LinearLayout linearLayoutIQdQxA9 = fsJiNjAN.getContainerDetails();
            if (linearLayoutIQdQxA9 != null) {
                Context contextRequireContext6 = fsJiNjAN.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "requireContext(...)");
                linearLayoutIQdQxA9.addView(new CJROrderPaymentDetailsViewV8(contextRequireContext6, fsJiNjAN.gPR8wSDL(), fsJiNjAN.eLTtT()));
            }
        }
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) fsJiNjAN.gPR8wSDL().getRechargeItemTapActionResMap().get(Long.valueOf(fsJiNjAN.eLTtT().getId()));
        List<CJROSActionItemV2> orderLevelWidgets = cJROSActionResponseV2 != null ? cJROSActionResponseV2.getOrderLevelWidgets() : null;
        if (fsJiNjAN.showOnlyItemDetails) {
            z10 = false;
        } else {
            if (orderLevelWidgets != null) {
                arrayList = new ArrayList();
                for (Object obj2 : orderLevelWidgets) {
                    CJROSActionItemV2 cJROSActionItemV3 = (CJROSActionItemV2) obj2;
                    if (Intrinsics.areEqual(cJROSActionItemV3.getmType(), CJROSActionItemV2.INSTANCE.getACTION_TYPE_STORE_FRONT()) && CJROrderSummaryViewModel.nTsRtF9(fsJiNjAN.gPR8wSDL(), cJROSActionItemV3, 2, false, 4, null)) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList == null || !(!arrayList.isEmpty())) {
                z10 = false;
            } else {
                CJROrderSummaryActionURLParams urlParams = ((CJROSActionItemV2) arrayList.get(0)).getUrlParams();
                String url = urlParams != null ? urlParams.getUrl() : null;
                if (TextUtils.isEmpty(url) || !URLUtil.isValidUrl(url) || (linearLayoutIQdQxA2 = fsJiNjAN.getContainerDetails()) == null) {
                    z10 = false;
                } else {
                    FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                    z10 = false;
                    fsJiNjAN = this;
                    linearLayoutIQdQxA2.addView(new CJRBaseRechargePromotionalBannerView(fragmentActivityRequireActivity2, gPR8wSDL(), eLTtT(), false, this, url, false, 64, null));
                }
            }
        }
        if (orderLevelWidgets != null) {
            Iterator<T> it2 = orderLevelWidgets.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                Object next = it2.next();
                CJROSActionItemV2 cJROSActionItemV4 = (CJROSActionItemV2) next;
                if (Intrinsics.areEqual(cJROSActionItemV4.getmType(), CJROSActionItemV2.INSTANCE.getACTION_TYPE_AUTOMATIC()) && CJROrderSummaryViewModel.nTsRtF9(fsJiNjAN.gPR8wSDL(), cJROSActionItemV4, 2, false, 4, null)) {
                    obj = next;
                    break;
                }
            }
            cJROSActionItemV2 = (CJROSActionItemV2) obj;
        } else {
            cJROSActionItemV2 = null;
        }
        if (cJROSActionItemV2 != null) {
            fsJiNjAN.gPR8wSDL().q621agW(fsJiNjAN.new AAnYcst());
        }
        Context context = fsJiNjAN.getContext();
        if (context != null) {
            CJRBBPSWidget cJRBBPSWidget = new CJRBBPSWidget(context, fsJiNjAN.gPR8wSDL(), cJROSActionResponseV2);
            LinearLayout linearLayoutIQdQxA10 = fsJiNjAN.getContainerDetails();
            if (linearLayoutIQdQxA10 != null) {
                linearLayoutIQdQxA10.addView(cJRBBPSWidget);
            }
        }
        CJROrderActionsListView.Companion companion = CJROrderActionsListView.INSTANCE;
        Context contextRequireContext7 = fsJiNjAN.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "requireContext(...)");
        FsJiNjAN fsJiNjAN2 = fsJiNjAN;
        CJROrderActionsListView cJROrderActionsListViewELbhX59K = companion.eLbhX59K(contextRequireContext7, 2, fsJiNjAN.eLTtT(), fsJiNjAN.gPR8wSDL(), fsJiNjAN2, (fsJiNjAN.showOnlyItemDetails || fsJiNjAN.gPR8wSDL().kHUok5hr().size() <= 1) ? z10 : true);
        fsJiNjAN2.orderActionsView = cJROrderActionsListViewELbhX59K;
        if (cJROrderActionsListViewELbhX59K != null) {
            LinearLayout linearLayoutIQdQxA11 = fsJiNjAN2.getContainerDetails();
            Intrinsics.checkNotNull(linearLayoutIQdQxA11);
            linearLayoutIQdQxA11.addView(fsJiNjAN2.orderActionsView);
        }
        if (fsJiNjAN2.showOnlyItemDetails) {
            View viewFindViewById = view.findViewById(VVpVRy.paytm_trust);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
                return;
            }
            return;
        }
        if (!fsJiNjAN2.gPR8wSDL().cSo0B() || (linearLayoutIQdQxA = fsJiNjAN2.getContainerDetails()) == null) {
            return;
        }
        FragmentActivity fragmentActivityRequireActivity3 = fsJiNjAN2.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
        linearLayoutIQdQxA.addView(new CJRBaseRechargePromotionalBannerView(fragmentActivityRequireActivity3, fsJiNjAN2.gPR8wSDL(), fsJiNjAN2.eLTtT(), false, this, GTMLoader.eszJ2B0a.jwHWK(), false, 64, null));
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public void setBillConsent(CJROrderSummaryAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    public final void uQYm2Wum(ImageView actionHome, ImageView logoPaytm, View shareView) {
        Window window;
        View decorView;
        CJRRechargeUtilities.INSTANCE.debugLog("onNonLollipopTransitionStart " + FsJiNjAN.class.getName());
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.setSystemUiVisibility(8192);
        }
        CardView cardView = this.containerCardRechargeItem;
        if (cardView != null) {
            cardView.setCardElevation(0.0f);
        }
        CardView cardView2 = this.containerCardRechargeItem;
        if (cardView2 != null) {
            cardView2.setRadius(0.0f);
        }
        if (!this.isStatusBannerAnimPending) {
            View viewWfoNLtWI = getBannerStatusView();
            if (viewWfoNLtWI != null) {
                viewWfoNLtWI.postDelayed(new Runnable() { // from class: hm.O0DWnU
                    @Override // java.lang.Runnable
                    public final void run() {
                        FsJiNjAN.mr1fTNK(this.njNibPNp);
                    }
                }, rVVCuD);
            } else {
                this.isStatusBannerAnimPending = true;
            }
        }
        if (getView() != null) {
            View viewRequireView = requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
            rVUZ0kT(viewRequireView);
        }
    }

    public final boolean uwVTjyq() {
        ArrayList<CJRTransactionDetails> transactionDetails;
        if (!gPR8wSDL().getIsFromPostPaymentScreen() || gPR8wSDL().kHUok5hr().size() <= 1) {
            return false;
        }
        if (!gPR8wSDL().eGN7m5()) {
            List<CJROrderedCart> listKHUok5hr = gPR8wSDL().kHUok5hr();
            if ((listKHUok5hr instanceof Collection) && listKHUok5hr.isEmpty()) {
                return false;
            }
            for (CJROrderedCart cJROrderedCart : listKHUok5hr) {
                if (Intrinsics.areEqual("7", cJROrderedCart.getItemStatus()) || (cJROrderedCart.getRefund() != null && (transactionDetails = cJROrderedCart.getRefund().getTransactionDetails()) != null && !transactionDetails.isEmpty())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p237hm.AAnYcst, p298jm.RFQ3AA8
    public void v5dmPkk(String actionType, String message) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (getContext() instanceof p298jm.VVpVRy) {
            CJROSActionItemV2.Companion companion = CJROSActionItemV2.INSTANCE;
            if (Intrinsics.areEqual(actionType, companion.getACTION_TYPE_SHARE())) {
                Object context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRSharableScreen");
                p298jm.VVpVRy vVpVRy = (p298jm.VVpVRy) context;
                if (message == null && (message = eLTtT().getName()) == null) {
                    message = "";
                }
                vVpVRy.jwHWK(message, getView());
                return;
            }
            if (Intrinsics.areEqual(actionType, companion.getACTION_TYPE_SHARE_VOUCHER_CODE())) {
                Object context2 = getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJRSharableScreen");
                p298jm.VVpVRy vVpVRy2 = (p298jm.VVpVRy) context2;
                String name = eLTtT().getName();
                String str = name != null ? name : "";
                View view = getView();
                vVpVRy2.jwHWK(str, view != null ? view.findViewById(VVpVRy.container_frame_recharge_item) : null);
            }
        }
    }

    @Override // Sl.GU39Hcg
    public void yuVF0a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        CJRRechargeUtilities.INSTANCE.debugLog("initBannerStatusView " + FsJiNjAN.class.getSimpleName());
        if (this.isStatusBannerAnimPending) {
            this.isStatusBannerAnimPending = false;
            View viewWfoNLtWI = getBannerStatusView();
            Intrinsics.checkNotNull(viewWfoNLtWI);
            viewWfoNLtWI.postDelayed(new Runnable() { // from class: hm.BgOcqi
                @Override // java.lang.Runnable
                public final void run() {
                    FsJiNjAN.mCGnzV2j(this.njNibPNp);
                }
            }, rVVCuD);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Ml.LNd998w {
        public GU39Hcg() {
        }

        @Override // Ml.LNd998w
        public void eszJ2B0a(CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel) {
            p269io.reactivex.rxjava3.subjects.LNd998w lNd998w = FsJiNjAN.this.disableActionObservable;
            if (lNd998w != null) {
                lNd998w.onNext(CJROSActionItemV2.INSTANCE.getACTION_TYPE_AUTOMATIC());
            }
            CJRPaymentReminderWidgetV8 cJRPaymentReminderWidgetV8 = FsJiNjAN.this.paymentAutomaticWidget;
            if (cJRPaymentReminderWidgetV8 != null) {
                cJRPaymentReminderWidgetV8.setAutomaticResponse(null);
            }
        }

        @Override // Ml.LNd998w
        public void eLbhX59K() {
        }

        @Override // Ml.LNd998w
        public void aXYSYCVY(boolean z10) {
        }
    }

    public static final void gQPRgpV() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements Animation.AnimationListener {
        public final /* synthetic */ View njNibPNp;
        public final /* synthetic */ FsJiNjAN vo5p9AUA;

        public HicDZW(View view, FsJiNjAN fsJiNjAN) {
            this.njNibPNp = view;
            this.vo5p9AUA = fsJiNjAN;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.vo5p9AUA.aIDER(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.njNibPNp.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Ml.LNd998w {
        public final /* synthetic */ p269io.reactivex.rxjava3.subjects.LNd998w eszJ2B0a;

        public RFQ3AA8(p269io.reactivex.rxjava3.subjects.LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w;
        }

        @Override // Ml.LNd998w
        public void eLbhX59K() {
            this.eszJ2B0a.onNext(CJROSActionItemV2.INSTANCE.getACTION_TYPE_AUTOMATIC());
        }

        @Override // Ml.LNd998w
        public void aXYSYCVY(boolean z10) {
        }

        @Override // Ml.LNd998w
        public void eszJ2B0a(CJRAutomaticSubscriptionItemModel cJRAutomaticSubscriptionItemModel) {
        }
    }

    @Override // Sl.GU39Hcg
    public void aIDER(View viewDetailsBtn) {
    }

    @Override // Sl.GU39Hcg
    public void s6YWl(View viewDetailsBtn) {
    }
}
