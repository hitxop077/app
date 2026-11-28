package net.one97.paytm.recharge.ordersummary.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J:\u0010 \u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0001¢\u0006\u0004\b \u0010!J\"\u0010\"\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0001¢\u0006\u0004\b\"\u0010#J\"\u0010%\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020$2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010'H\u0096\u0001¢\u0006\u0004\b)\u0010*J \u0010,\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020+H\u0096\u0001¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b.\u0010/J4\u00104\u001a\u00020\u00122\"\u00103\u001a\u001e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020100j\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u000201`2H\u0096\u0001¢\u0006\u0004\b4\u00105J\u0018\u00106\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020$H\u0096\u0001¢\u0006\u0004\b6\u00107J\u0018\u00109\u001a\u00020\u00122\u0006\u00108\u001a\u00020+H\u0096\u0001¢\u0006\u0004\b9\u0010:J4\u0010@\u001a\u00020?2\u0006\u0010;\u001a\u00020+2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020+0<2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020+0<H\u0096\u0001¢\u0006\u0004\b@\u0010AJ(\u0010B\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020$H\u0096\u0001¢\u0006\u0004\bB\u0010CJ\u0018\u0010D\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020$H\u0096\u0001¢\u0006\u0004\bD\u00107J\"\u0010G\u001a\u00020\u00122\u0006\u0010E\u001a\u00020+2\b\u0010F\u001a\u0004\u0018\u00010+H\u0096\u0001¢\u0006\u0004\bG\u0010HJ(\u0010K\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010J\u001a\u00020IH\u0096\u0001¢\u0006\u0004\bK\u0010LJ,\u0010O\u001a\u00020\u00122\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010\u0011\u001a\u00020$2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0001¢\u0006\u0004\bO\u0010PJ\"\u0010S\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020+2\b\u0010R\u001a\u0004\u0018\u00010+H\u0096\u0001¢\u0006\u0004\bS\u0010HJ \u0010T\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\bT\u0010UJ.\u0010Y\u001a\u00020\u00122\b\u0010V\u001a\u0004\u0018\u00010+2\b\u0010W\u001a\u0004\u0018\u00010+2\b\u0010X\u001a\u0004\u0018\u00010+H\u0096\u0001¢\u0006\u0004\bY\u0010ZJ\u0010\u0010[\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\b[\u0010\\J\u0010\u0010]\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\b]\u0010\\J\u0012\u0010_\u001a\u0004\u0018\u00010^H\u0096\u0001¢\u0006\u0004\b_\u0010`J\u0012\u0010b\u001a\u0004\u0018\u00010aH\u0096\u0001¢\u0006\u0004\bb\u0010cJ\u0010\u0010d\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\bd\u0010\\J\u001a\u0010e\u001a\u00020\u00122\b\u0010R\u001a\u0004\u0018\u00010+H\u0096\u0001¢\u0006\u0004\be\u0010:J\u001a\u0010f\u001a\u00020\u00122\b\u00108\u001a\u0004\u0018\u00010+H\u0096\u0001¢\u0006\u0004\bf\u0010:J&\u0010j\u001a\u00020\u00122\u0006\u0010g\u001a\u00020+2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020+0hH\u0096\u0001¢\u0006\u0004\bj\u0010kJ\u001a\u0010l\u001a\u00020\u00122\b\u00108\u001a\u0004\u0018\u00010+H\u0096\u0001¢\u0006\u0004\bl\u0010:R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u0010u\u001a\u0004\bv\u0010wR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0082\u0001R\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u008a\u0001"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/widget/CJRPaymentSubscriptionWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Ljm/RFQ3AA8;", "Landroid/content/Context;", "context", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "orderedCart", "actionsListener", "", "actionVisibility", "Lnet/one97/paytm/recharge/model/CJROSActionItemV2;", "response", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Ljm/RFQ3AA8;ILnet/one97/paytm/recharge/model/CJROSActionItemV2;)V", "orderedItem", "action", "", "zPJpxWz", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Lnet/one97/paytm/recharge/model/CJROSActionItemV2;)V", "Ljm/Lx1jI;", "onSummaryListener", "gYrer6", "(Ljm/Lx1jI;)V", "insuranceItem", "viewType", "Landroid/view/View$OnClickListener;", "tapActionHandler", "Landroid/content/DialogInterface$OnDismissListener;", "dismissListener", "Landroidx/fragment/app/VVpVRy;", "jQ1un5PA", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;ILandroid/view/View$OnClickListener;Landroid/content/DialogInterface$OnDismissListener;)Landroidx/fragment/app/VVpVRy;", "rNBr2J6", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Landroid/content/DialogInterface$OnDismissListener;)V", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;", "pYrsb", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;Landroid/content/DialogInterface$OnDismissListener;)V", "Landroid/content/DialogInterface$OnClickListener;", "dialogInterface", "rJf1uA1G", "(Landroid/content/DialogInterface$OnClickListener;)V", "", "yRhi0ouT", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Ljava/lang/String;)V", "mpAwBV", "(Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "Ljava/util/HashMap;", "Landroid/view/View;", "Lkotlin/collections/HashMap;", "sharedElementsMap", "fDw2PHn", "(Ljava/util/HashMap;)V", "z4RQA", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;)V", "deeplink", "wsnPLH", "(Ljava/lang/String;)V", "type", "Lio/reactivex/rxjava3/subjects/LNd998w;", "enableActionObservable", "disableActionObservable", "", "p9kPGd", "(Ljava/lang/String;Lio/reactivex/rxjava3/subjects/LNd998w;Lio/reactivex/rxjava3/subjects/LNd998w;)Z", "setupAutoPay", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;)V", "setBillConsent", "itncTitle", "tncText", "puVo4fuE", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "itemArgs", "gmzPK", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "mHsPVeZ1", "(Landroid/content/DialogInterface;Lnet/one97/paytm/common/entity/shopping/CJROrderSummaryAction;Landroid/content/DialogInterface$OnDismissListener;)V", "actionType", "message", "v5dmPkk", "pwNLHN6", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;)V", "subject", "shareText", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "sgXstV", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "aVvcBYIN", "()V", "removeProgressDialog", "Landroidx/fragment/app/FragmentManager;", "getSupportFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "getOrderActionClickListener", "()Lnet/one97/paytm/recharge/ordersummary/widget/CJROrderActionsListView;", "f65E22u", "dqdxF", "gWHlGdCk", "url", "", "paramsList", "vZVj6pRS", "(Ljava/lang/String;Ljava/util/Set;)V", "pGHyP", "njNibPNp", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "getViewModel", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "vo5p9AUA", "Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "getOrderedCart", "()Lnet/one97/paytm/common/entity/shopping/CJROrderedCart;", "Ljm/RFQ3AA8;", "getActionsListener", "()Ljm/RFQ3AA8;", "zYD7SXW6", "I", "getActionVisibility", "()I", "xINpNt2d", "Lnet/one97/paytm/recharge/model/CJROSActionItemV2;", "getResponse", "()Lnet/one97/paytm/recharge/model/CJROSActionItemV2;", "Landroid/widget/TextView;", "fdmP9GD", "Landroid/widget/TextView;", "txt_title", "vskcqLTQ", "txt_description", "Landroid/widget/ImageView;", "pz7TsV", "Landroid/widget/ImageView;", "img_logo", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJRPaymentSubscriptionWidget extends ConstraintLayout implements p298jm.RFQ3AA8 {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView txt_title;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final p298jm.RFQ3AA8 actionsListener;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public ImageView img_logo;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final CJROrderedCart orderedCart;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView txt_description;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final CJROSActionItemV2 response;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final int actionVisibility;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRPaymentSubscriptionWidget(Context context, CJROrderSummaryViewModel viewModel, CJROrderedCart orderedCart, p298jm.RFQ3AA8 actionsListener, int i10, CJROSActionItemV2 cJROSActionItemV2) {
        ArrayList arrayList;
        List<CJROSActionItemV2> actions;
        String label;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(orderedCart, "orderedCart");
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.viewModel = viewModel;
        this.orderedCart = orderedCart;
        this.actionsListener = actionsListener;
        this.actionVisibility = i10;
        this.response = cJROSActionItemV2;
        setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, net.one97.paytm.recharge.JQAVH.white));
        LayoutInflater.from(context).inflate(net.one97.paytm.recharge.SFMiYa.content_os_payment_subscription, (ViewGroup) this, true);
        this.txt_title = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.txt_title);
        this.txt_description = (TextView) findViewById(net.one97.paytm.recharge.VVpVRy.txt_description);
        this.img_logo = (ImageView) findViewById(net.one97.paytm.recharge.VVpVRy.img_logo);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        if (cJROSActionItemV2 != null && (label = cJROSActionItemV2.getLabel()) != null && StringsKt.isBlank(label)) {
            setVisibility(8);
            return;
        }
        if (cJROSActionItemV2 != null) {
            TextView textView = this.txt_title;
            if (textView != null) {
                textView.setText(cJROSActionItemV2.getLabel());
            }
            String message = cJROSActionItemV2.getMessage();
            if (message != null && (!StringsKt.isBlank(message))) {
                TextView textView2 = this.txt_description;
                if (textView2 != null) {
                    textView2.setText(cJROSActionItemV2.getMessage());
                }
                TextView textView3 = this.txt_description;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
            }
        }
        if (cJROSActionItemV2 == null || (actions = cJROSActionItemV2.getActions()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : actions) {
                CJROSActionItemV2 cJROSActionItemV3 = (CJROSActionItemV2) obj;
                if (Intrinsics.areEqual(CJROSActionItemV2.INSTANCE.getACTION_TYPE_VIEW_SUBSCRIPTION_DETAILS(), cJROSActionItemV3.getmType()) && CJROrderSummaryViewModel.nTsRtF9(this.viewModel, cJROSActionItemV3, this.actionVisibility, false, 4, null)) {
                    arrayList.add(obj);
                }
            }
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(net.one97.paytm.recharge.VVpVRy.lyt_actions);
        if (arrayList != null && (!arrayList.isEmpty())) {
            frameLayout.addView(new CJRRechargeItemActionsListView(context, arrayList, this, this.actionVisibility, this.orderedCart, this.viewModel) { // from class: net.one97.paytm.recharge.ordersummary.widget.CJRPaymentSubscriptionWidget.2
                public final /* synthetic */ CJRPaymentSubscriptionWidget xnFvJEz;

                {
                    this.xnFvJEz = this;
                }

                @Override // net.one97.paytm.recharge.ordersummary.widget.CJRRechargeItemActionsListView, android.view.View.OnClickListener
                public void onClick(View v10) throws JSONException {
                    if (v10 == null) {
                        return;
                    }
                    p481pm.RFQ3AA8 rfq3aa8 = p481pm.RFQ3AA8.INSTANCE;
                    if (rfq3aa8.validateIsAlreadyClicked(v10, rfq3aa8.getDELAY_1000_MILLI())) {
                        return;
                    }
                    Object tag = v10.getTag();
                    if (tag instanceof Pair) {
                        Pair pair = (Pair) tag;
                        if (!Intrinsics.areEqual(pair.getFirst(), CJROSActionItemV2.INSTANCE.getACTION_TYPE_VIEW_SUBSCRIPTION_DETAILS())) {
                            super.onClick(v10);
                            return;
                        }
                        Object second = pair.getSecond();
                        CJROSActionItemV2 cJROSActionItemV4 = second instanceof CJROSActionItemV2 ? (CJROSActionItemV2) second : null;
                        jm.Bv3FS.MY3jR.eszJ2B0a(getViewModel(), p360lm.GU39Hcg.xINpNt2d.rtsRj(), cJROSActionItemV4 != null ? cJROSActionItemV4.getLabel() : null, null, null, 12, null);
                        if (cJROSActionItemV4 != null) {
                            this.xnFvJEz.zPJpxWz(getOrderedItem(), cJROSActionItemV4);
                        }
                    }
                }
            });
            frameLayout.setVisibility(0);
        }
        CJROSActionItemV2 cJROSActionItemV4 = this.response;
        if (TextUtils.isEmpty(cJROSActionItemV4 != null ? cJROSActionItemV4.getmIconUrl() : null)) {
            return;
        }
        try {
            ImageView imageView = this.img_logo;
            if (imageView != null) {
                CJROSActionItemV2 cJROSActionItemV5 = this.response;
                Intrinsics.checkNotNull(cJROSActionItemV5);
                String str = cJROSActionItemV5.getmIconUrl();
                Intrinsics.checkNotNullExpressionValue(str, "getmIconUrl(...)");
                ExtensionsKt.eLbhX59K(imageView, str);
            }
            ImageView imageView2 = this.img_logo;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        } catch (Exception unused) {
            ImageView imageView3 = this.img_logo;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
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

    public final CJROSActionItemV2 getResponse() {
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

    public final void zPJpxWz(CJROrderedCart orderedItem, CJROSActionItemV2 action) throws JSONException {
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        Intrinsics.checkNotNullParameter(action, "action");
        if (getContext() != null && Intrinsics.areEqual(CJROSActionItemV2.INSTANCE.getACTION_TYPE_VIEW_SUBSCRIPTION_DETAILS(), action.getmType()) && ZQB7k.rJCQt16(getContext())) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            ZQB7k.n84TFkA9(context, "");
        }
    }
}
