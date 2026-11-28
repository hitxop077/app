package net.one97.paytm.recharge.ordersummary.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionCheckModel;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0012¢\u0006\u0004\b!\u0010 J\u001a\u0010$\u001a\u00020\u00122\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0001¢\u0006\u0004\b$\u0010%J:\u0010-\u001a\u00020,2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\n2\u0006\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0096\u0001¢\u0006\u0004\b-\u0010.J\"\u0010/\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010*H\u0096\u0001¢\u0006\u0004\b/\u00100J\"\u00103\u001a\u00020\u00122\u0006\u00102\u001a\u0002012\b\u0010+\u001a\u0004\u0018\u00010*H\u0096\u0001¢\u0006\u0004\b3\u00104J\u001a\u00107\u001a\u00020\u00122\b\u00106\u001a\u0004\u0018\u000105H\u0096\u0001¢\u0006\u0004\b7\u00108J \u0010:\u001a\u00020\u00122\u0006\u00109\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b:\u0010;J\u0018\u0010<\u001a\u00020\u00122\u0006\u00109\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b<\u0010=J4\u0010B\u001a\u00020\u00122\"\u0010A\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020?0>j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020?`@H\u0096\u0001¢\u0006\u0004\bB\u0010CJ\u0018\u0010D\u001a\u00020\u00122\u0006\u00102\u001a\u000201H\u0096\u0001¢\u0006\u0004\bD\u0010EJ\u0018\u0010G\u001a\u00020\u00122\u0006\u0010F\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\bG\u0010HJ(\u0010I\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u00102\u001a\u000201H\u0096\u0001¢\u0006\u0004\bI\u0010JJ\u0018\u0010K\u001a\u00020\u00122\u0006\u00102\u001a\u000201H\u0096\u0001¢\u0006\u0004\bK\u0010EJ\"\u0010N\u001a\u00020\u00122\u0006\u0010L\u001a\u00020\u00152\b\u0010M\u001a\u0004\u0018\u00010\u0015H\u0096\u0001¢\u0006\u0004\bN\u0010OJ(\u0010R\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00072\u0006\u0010Q\u001a\u00020PH\u0096\u0001¢\u0006\u0004\bR\u0010SJ,\u0010V\u001a\u00020\u00122\b\u0010U\u001a\u0004\u0018\u00010T2\u0006\u00102\u001a\u0002012\b\u0010+\u001a\u0004\u0018\u00010*H\u0096\u0001¢\u0006\u0004\bV\u0010WJ\"\u0010Z\u001a\u00020\u00122\u0006\u0010X\u001a\u00020\u00152\b\u0010Y\u001a\u0004\u0018\u00010\u0015H\u0096\u0001¢\u0006\u0004\bZ\u0010OJ \u0010[\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b[\u0010\\J.\u0010`\u001a\u00020\u00122\b\u0010]\u001a\u0004\u0018\u00010\u00152\b\u0010^\u001a\u0004\u0018\u00010\u00152\b\u0010_\u001a\u0004\u0018\u00010\u0015H\u0096\u0001¢\u0006\u0004\b`\u0010aJ\u0010\u0010b\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\bb\u0010 J\u0010\u0010c\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\bc\u0010 J\u0012\u0010e\u001a\u0004\u0018\u00010dH\u0096\u0001¢\u0006\u0004\be\u0010fJ\u0012\u0010h\u001a\u0004\u0018\u00010gH\u0096\u0001¢\u0006\u0004\bh\u0010iJ\u0010\u0010j\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\bj\u0010 J\u001a\u0010k\u001a\u00020\u00122\b\u0010Y\u001a\u0004\u0018\u00010\u0015H\u0096\u0001¢\u0006\u0004\bk\u0010HJ\u001a\u0010l\u001a\u00020\u00122\b\u0010F\u001a\u0004\u0018\u00010\u0015H\u0096\u0001¢\u0006\u0004\bl\u0010HJ&\u0010p\u001a\u00020\u00122\u0006\u0010m\u001a\u00020\u00152\f\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00150nH\u0096\u0001¢\u0006\u0004\bp\u0010qJ\u001a\u0010r\u001a\u00020\u00122\b\u0010F\u001a\u0004\u0018\u00010\u0015H\u0096\u0001¢\u0006\u0004\br\u0010HR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bR\u0010{\u001a\u0004\b|\u0010}R\u0019\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001d\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0092\u0001"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/widget/CJRPaymentReminderWidgetV8;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Ljm/RFQ3AA8;", "Landroid/content/Context;", "context", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedCart", "actionsListener", "", "actionVisibility", "Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionCheckModel;", "response", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Ljm/RFQ3AA8;ILnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionCheckModel;)V", "Lnet/one97/paytm/recharge/model/CJROSActionItemV2;", "automaticWidget", "", "q1ORKN", "(Lnet/one97/paytm/recharge/model/CJROSActionItemV2;)V", "", "type", "Lio/reactivex/rxjava3/subjects/LNd998w;", "enableActionObservable", "disableActionObservable", "", "p9kPGd", "(Ljava/lang/String;Lio/reactivex/rxjava3/subjects/LNd998w;Lio/reactivex/rxjava3/subjects/LNd998w;)Z", "setAutomaticResponse", "(Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionCheckModel;)V", "uTIfLNK0", "()V", "uYRSwDm", "Ljm/Lx1jI;", "onSummaryListener", "gYrer6", "(Ljm/Lx1jI;)V", "insuranceItem", "viewType", "Landroid/view/View$OnClickListener;", "tapActionHandler", "Landroid/content/DialogInterface$OnDismissListener;", "dismissListener", "Landroidx/fragment/app/VVpVRy;", "jQ1un5PA", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;ILandroid/view/View$OnClickListener;Landroid/content/DialogInterface$OnDismissListener;)Landroidx/fragment/app/VVpVRy;", "rNBr2J6", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Landroid/content/DialogInterface$OnDismissListener;)V", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;", "action", "pYrsb", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;Landroid/content/DialogInterface$OnDismissListener;)V", "Landroid/content/DialogInterface$OnClickListener;", "dialogInterface", "rJf1uA1G", "(Landroid/content/DialogInterface$OnClickListener;)V", "orderedItem", "yRhi0ouT", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Ljava/lang/String;)V", "mpAwBV", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "Ljava/util/HashMap;", "Landroid/view/View;", "Lkotlin/collections/HashMap;", "sharedElementsMap", "fDw2PHn", "(Ljava/util/HashMap;)V", "z4RQA", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;)V", "deeplink", "wsnPLH", "(Ljava/lang/String;)V", "setupAutoPay", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;)V", "setBillConsent", "itncTitle", "tncText", "puVo4fuE", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "itemArgs", "gmzPK", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "mHsPVeZ1", "(Landroid/content/DialogInterface;Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;Landroid/content/DialogInterface$OnDismissListener;)V", "actionType", "message", "v5dmPkk", "pwNLHN6", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "subject", "shareText", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "sgXstV", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "aVvcBYIN", "removeProgressDialog", "Landroidx/fragment/app/FragmentManager;", "getSupportFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "getOrderActionClickListener", "()Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "f65E22u", "dqdxF", "gWHlGdCk", "url", "", "paramsList", "vZVj6pRS", "(Ljava/lang/String;Ljava/util/Set;)V", "pGHyP", "njNibPNp", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "getViewModel", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "vo5p9AUA", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "getOrderedCart", "()Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "Ljm/RFQ3AA8;", "getActionsListener", "()Ljm/RFQ3AA8;", "zYD7SXW6", "I", "getActionVisibility", "()I", "xINpNt2d", "Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionCheckModel;", "getResponse", "()Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionCheckModel;", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryProductDetail;", "fdmP9GD", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryProductDetail;", Ac.RFQ3AA8.GTM_KEY_PRODUCT_DETAIL_ECOMMERCE_EVENT, "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "vskcqLTQ", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "shimmer_lyt", "Landroidx/constraintlayout/widget/Group;", "pz7TsV", "Landroidx/constraintlayout/widget/Group;", "automatic_view", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJRPaymentReminderWidgetV8 extends ConstraintLayout implements p298jm.RFQ3AA8 {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public CJROrderSummaryProductDetail productDetail;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final p298jm.RFQ3AA8 actionsListener;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Group automatic_view;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final CJROrderedCart orderedCart;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ShimmerFrameLayout shimmer_lyt;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final CJRAutomaticSubscriptionCheckModel response;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final int actionVisibility;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AnimatorListenerAdapter {
        public AAnYcst() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            Group group = CJRPaymentReminderWidgetV8.this.automatic_view;
            if (group != null) {
                ExtensionsKt.qLLw0g(group);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AnimatorListenerAdapter {
        public MY3jR() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ShimmerFrameLayout shimmerFrameLayout = CJRPaymentReminderWidgetV8.this.shimmer_lyt;
            if (shimmerFrameLayout != null) {
                ExtensionsKt.eszJ2B0a(shimmerFrameLayout);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRPaymentReminderWidgetV8(Context context, CJROrderSummaryViewModel viewModel, CJROrderedCart orderedCart, p298jm.RFQ3AA8 actionsListener, int i10, CJRAutomaticSubscriptionCheckModel cJRAutomaticSubscriptionCheckModel) {
        ArrayList arrayList;
        List<CJROSActionItemV2> orderLevelWidgets;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.viewModel = viewModel;
        this.orderedCart = orderedCart;
        this.actionsListener = actionsListener;
        this.actionVisibility = i10;
        this.response = cJRAutomaticSubscriptionCheckModel;
        setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, net.one97.paytm.recharge.JQAVH.white));
        LayoutInflater.from(context).inflate(net.one97.paytm.recharge.SFMiYa.content_os_payment_reminder_add_new_v8, (ViewGroup) this, true);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.shimmer_lyt = (ShimmerFrameLayout) findViewById(net.one97.paytm.recharge.VVpVRy.shimmer_lyt);
        this.automatic_view = (Group) findViewById(net.one97.paytm.recharge.VVpVRy.automatic_view);
        this.productDetail = orderedCart.getProductDetail();
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) viewModel.getRechargeItemTapActionResMap().get(Long.valueOf(orderedCart.getId()));
        if (cJROSActionResponseV2 == null || (orderLevelWidgets = cJROSActionResponseV2.getOrderLevelWidgets()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : orderLevelWidgets) {
                CJROSActionItemV2 cJROSActionItemV2 = (CJROSActionItemV2) obj;
                if (Intrinsics.areEqual(CJROSActionItemV2.INSTANCE.getACTION_TYPE_AUTOMATIC(), cJROSActionItemV2.getmType()) && CJROrderSummaryViewModel.nTsRtF9(this.viewModel, cJROSActionItemV2, this.actionVisibility, false, 4, null)) {
                    arrayList.add(obj);
                }
            }
        }
        if (this.response == null || arrayList == null || !(!arrayList.isEmpty())) {
            uTIfLNK0();
        } else {
            q1ORKN((CJROSActionItemV2) arrayList.get(0));
            uYRSwDm();
        }
    }

    @Override // p298jm.RFQ3AA8
    public void aVvcBYIN() {
        this.actionsListener.aVvcBYIN();
    }

    @Override // p298jm.RFQ3AA8
    public void dqdxF(String message) {
        this.actionsListener.dqdxF(message);
    }

    @Override // p298jm.RFQ3AA8
    public void f65E22u() {
        this.actionsListener.f65E22u();
    }

    @Override // p298jm.RFQ3AA8
    public void fDw2PHn(HashMap sharedElementsMap) {
        Intrinsics.checkNotNullParameter(sharedElementsMap, "sharedElementsMap");
        this.actionsListener.fDw2PHn(sharedElementsMap);
    }

    @Override // p298jm.RFQ3AA8
    public void gWHlGdCk(String deeplink) {
        this.actionsListener.gWHlGdCk(deeplink);
    }

    @Override // p298jm.RFQ3AA8
    public void gYrer6(p298jm.Lx1jI onSummaryListener) {
        this.actionsListener.gYrer6(onSummaryListener);
    }

    public final int getActionVisibility() {
        return this.actionVisibility;
    }

    public final p298jm.RFQ3AA8 getActionsListener() {
        return this.actionsListener;
    }

    @Override // p298jm.RFQ3AA8
    /* JADX INFO: renamed from: getOrderActionClickListener */
    public CJROrderActionsListView getOrderActionsView() {
        return this.actionsListener.getOrderActionsView();
    }

    public final CJROrderedCart getOrderedCart() {
        return this.orderedCart;
    }

    public final CJRAutomaticSubscriptionCheckModel getResponse() {
        return this.response;
    }

    @Override // p298jm.RFQ3AA8
    public FragmentManager getSupportFragmentManager() {
        return this.actionsListener.getSupportFragmentManager();
    }

    public final CJROrderSummaryViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // p298jm.RFQ3AA8
    public void gmzPK(CJROrderSummaryViewModel viewModel, CJROrderedCart orderedItem, Bundle itemArgs) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        Intrinsics.checkNotNullParameter(itemArgs, "itemArgs");
        this.actionsListener.gmzPK(viewModel, orderedItem, itemArgs);
    }

    @Override // p298jm.RFQ3AA8
    public androidx.fragment.app.VVpVRy jQ1un5PA(CJROrderSummaryViewModel viewModel, CJROrderedCart insuranceItem, int viewType, View.OnClickListener tapActionHandler, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(insuranceItem, "insuranceItem");
        Intrinsics.checkNotNullParameter(tapActionHandler, "tapActionHandler");
        return this.actionsListener.jQ1un5PA(viewModel, insuranceItem, viewType, tapActionHandler, dismissListener);
    }

    @Override // p298jm.RFQ3AA8
    public void mHsPVeZ1(DialogInterface dialog, CJROrderSummaryAction action, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.actionsListener.mHsPVeZ1(dialog, action, dismissListener);
    }

    @Override // p298jm.RFQ3AA8
    public void mpAwBV(CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        this.actionsListener.mpAwBV(orderedItem);
    }

    @Override // p298jm.RFQ3AA8
    public boolean p9kPGd(String type, p269io.reactivex.rxjava3.subjects.LNd998w enableActionObservable, p269io.reactivex.rxjava3.subjects.LNd998w disableActionObservable) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(enableActionObservable, "enableActionObservable");
        Intrinsics.checkNotNullParameter(disableActionObservable, "disableActionObservable");
        if (Intrinsics.areEqual(type, CJROSActionItemV2.INSTANCE.getACTION_TYPE_AUTOMATIC())) {
            return true;
        }
        return this.actionsListener.p9kPGd(type, enableActionObservable, disableActionObservable);
    }

    @Override // p298jm.RFQ3AA8
    public void pGHyP(String deeplink) {
        this.actionsListener.pGHyP(deeplink);
    }

    @Override // p298jm.RFQ3AA8
    public void pYrsb(CJROrderSummaryAction action, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.actionsListener.pYrsb(action, dismissListener);
    }

    @Override // p298jm.RFQ3AA8
    public void puVo4fuE(String itncTitle, String tncText) {
        Intrinsics.checkNotNullParameter(itncTitle, "itncTitle");
        this.actionsListener.puVo4fuE(itncTitle, tncText);
    }

    @Override // p298jm.RFQ3AA8
    public void pwNLHN6(CJROrderSummaryViewModel viewModel, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        this.actionsListener.pwNLHN6(viewModel, orderedItem);
    }

    public final void q1ORKN(CJROSActionItemV2 automaticWidget) {
        Intrinsics.checkNotNullParameter(automaticWidget, "automaticWidget");
        TextView textView = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.txt_alert_msg);
        String label = automaticWidget.getLabel();
        if (label == null) {
            label = "";
        }
        textView.setText(label);
        TextView textView2 = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.txt_alert_description);
        String message = automaticWidget.getMessage();
        textView2.setText(message != null ? message : "");
        CJRRechargeUtilities.INSTANCE.debugLog(CJRPaymentReminderWidgetV8.class.getSimpleName() + " initViews");
        FrameLayout frameLayout = (FrameLayout) findViewById(net.one97.paytm.recharge.VVpVRy.lyt_actions);
        List<CJROSActionItemV2> actions = automaticWidget.getActions();
        if (actions == null || !(!actions.isEmpty())) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CJROrderedCart cJROrderedCart = this.orderedCart;
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        List<CJROSActionItemV2> actions2 = automaticWidget.getActions();
        Intrinsics.checkNotNull(actions2);
        frameLayout.addView(new CJRRechargeItemActionsListView(context, 3, cJROrderedCart, cJROrderSummaryViewModel, actions2, this, false, 64, null));
    }

    @Override // p298jm.RFQ3AA8
    public void rJf1uA1G(DialogInterface.OnClickListener dialogInterface) {
        this.actionsListener.rJf1uA1G(dialogInterface);
    }

    @Override // p298jm.RFQ3AA8
    public void rNBr2J6(CJROrderSummaryViewModel viewModel, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.actionsListener.rNBr2J6(viewModel, dismissListener);
    }

    @Override // p298jm.RFQ3AA8
    public void removeProgressDialog() {
        this.actionsListener.removeProgressDialog();
    }

    public void setAutomaticResponse(CJRAutomaticSubscriptionCheckModel response) {
        ArrayList arrayList;
        List<CJROSActionItemV2> orderLevelWidgets;
        if (response == null) {
            uYRSwDm();
            ExtensionsKt.eszJ2B0a(this);
            return;
        }
        uYRSwDm();
        CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) this.viewModel.getRechargeItemTapActionResMap().get(Long.valueOf(this.orderedCart.getId()));
        if (cJROSActionResponseV2 == null || (orderLevelWidgets = cJROSActionResponseV2.getOrderLevelWidgets()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : orderLevelWidgets) {
                CJROSActionItemV2 cJROSActionItemV2 = (CJROSActionItemV2) obj;
                if (Intrinsics.areEqual(CJROSActionItemV2.INSTANCE.getACTION_TYPE_AUTOMATIC(), cJROSActionItemV2.getmType()) && CJROrderSummaryViewModel.nTsRtF9(this.viewModel, cJROSActionItemV2, this.actionVisibility, false, 4, null)) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList == null || !(!arrayList.isEmpty())) {
            return;
        }
        q1ORKN((CJROSActionItemV2) arrayList.get(0));
    }

    @Override // p298jm.RFQ3AA8
    public void setBillConsent(CJROrderSummaryAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.actionsListener.setBillConsent(action);
    }

    @Override // p298jm.RFQ3AA8
    public void setupAutoPay(CJROrderSummaryViewModel viewModel, CJROrderedCart orderedCart, CJROrderSummaryAction action) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        Intrinsics.checkNotNullParameter(action, "action");
        this.actionsListener.setupAutoPay(viewModel, orderedCart, action);
    }

    @Override // p298jm.RFQ3AA8
    public void sgXstV(String subject, String shareText, String imageUrl) {
        this.actionsListener.sgXstV(subject, shareText, imageUrl);
    }

    public final void uTIfLNK0() {
        try {
            ShimmerFrameLayout shimmerFrameLayout = this.shimmer_lyt;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.yxejkub();
            }
            ShimmerFrameLayout shimmerFrameLayout2 = this.shimmer_lyt;
            if (shimmerFrameLayout2 != null) {
                ExtensionsKt.qLLw0g(shimmerFrameLayout2);
            }
            Group group = this.automatic_view;
            if (group != null) {
                ExtensionsKt.eszJ2B0a(group);
            }
        } catch (Exception unused) {
        }
    }

    public final void uYRSwDm() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        try {
            ShimmerFrameLayout shimmerFrameLayout = this.shimmer_lyt;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.mTWLV();
            }
            ShimmerFrameLayout shimmerFrameLayout2 = this.shimmer_lyt;
            if (shimmerFrameLayout2 != null && (viewPropertyAnimatorAnimate2 = shimmerFrameLayout2.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(0.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(300L)) != null) {
                duration2.setListener(new MY3jR());
            }
            Group group = this.automatic_view;
            if (group == null || (viewPropertyAnimatorAnimate = group.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(300L)) == null) {
                return;
            }
            duration.setListener(new AAnYcst());
        } catch (Exception unused) {
        }
    }

    @Override // p298jm.RFQ3AA8
    public void v5dmPkk(String actionType, String message) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.actionsListener.v5dmPkk(actionType, message);
    }

    @Override // p298jm.RFQ3AA8
    public void vZVj6pRS(String url, Set paramsList) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(paramsList, "paramsList");
        this.actionsListener.vZVj6pRS(url, paramsList);
    }

    @Override // p298jm.RFQ3AA8
    public void wsnPLH(String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.actionsListener.wsnPLH(deeplink);
    }

    @Override // p298jm.RFQ3AA8
    public void yRhi0ouT(CJROrderedCart orderedItem, String action) {
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        Intrinsics.checkNotNullParameter(action, "action");
        this.actionsListener.yRhi0ouT(orderedItem, action);
    }

    @Override // p298jm.RFQ3AA8
    public void z4RQA(CJROrderSummaryAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.actionsListener.z4RQA(action);
    }
}
