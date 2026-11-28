package net.one97.paytm.recharge.legacy.ordersummary.widget;

import Nl.LNd998w;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryActionURLParams;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRPendingOrderSummary;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.model.imps.CJRImpsRefundConsultViewV8;
import net.one97.paytm.recharge.model.imps.CJRRefundConsultViewV8;
import net.one97.paytm.recharge.ordersummary.activity.AJRechargeOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.storefront.modal.sfcommon.Item;
import p206gm.JQAVH;
import p206gm.NUIvmoc;
import p237hm.I1KGSb0S;
import p237hm.QChIE25g;
import p298jm.AXWzg4r;
import p298jm.Gyx10a;
import p298jm.Lx1jI;
import p298jm.O5Z56VT6;
import p329km.W7Cnq5;
import p451om.N1vNRFSd;
import p481pm.AAnYcst;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BO\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010!J\u0019\u0010%\u001a\u00020\u001b2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J!\u0010%\u001a\u00020\u001b2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b%\u0010*J\u000f\u0010+\u001a\u00020\u001bH\u0014¢\u0006\u0004\b+\u0010!J+\u00102\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u001b¢\u0006\u0004\b4\u0010!J#\u00107\u001a\u00020\u001b2\b\u00105\u001a\u0004\u0018\u00010.2\b\u00106\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b7\u00108J!\u0010;\u001a\u00020\u001b2\u0006\u0010:\u001a\u0002092\b\u00106\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b;\u0010<J)\u0010A\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u00112\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u001bH\u0002¢\u0006\u0004\bC\u0010!J\u000f\u0010D\u001a\u00020\u001bH\u0002¢\u0006\u0004\bD\u0010!R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010\u001fR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010[\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010ZR\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010d\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR$\u0010p\u001a\u0004\u0018\u00010i8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010o¨\u0006q"}, d2 = {"Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRPendingOrderSummary;", "Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRBaseFailedPendingOrderSummary;", "Landroid/content/DialogInterface$OnClickListener;", "Ljm/Lx1jI;", "Ljm/AXWzg4r;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "rootLayout", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "orderSummary", "Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "actionResponse", "Ljm/Gyx10a;", "rechargeOrderSummaryInteractionListener", "Landroid/view/View$OnClickListener;", "clickListener", "", "layoutResId", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;Ljm/Gyx10a;Landroid/view/View$OnClickListener;ILnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;)V", "", "getExponentialBackoff", "()J", "onSummaryListener", "", "zigsCJW", "(Ljm/Lx1jI;)V", "vtWRdB6", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "x7Pg0Y", "()V", "sMxPLer", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "Landroid/content/DialogInterface;", "dialog", "which", "(Landroid/content/DialogInterface;I)V", "bsO5Vo", "", Item.KEY_TAG, "Lcom/paytm/network/model/IJRPaytmDataModel;", "response", "", "hawkEyeModel", "sisiEl", "(Ljava/lang/String;Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/Object;)V", "jAM6dcNA", "dataModel", "callBackId", "aXYSYCVY", "(Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/Integer;)V", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "eszJ2B0a", "(Lcom/paytm/network/model/NetworkCustomError;Ljava/lang/Integer;)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "n84TFkA9", "rtsRj", "fdmP9GD", "Landroid/view/ViewGroup;", "getRootLayout", "()Landroid/view/ViewGroup;", "setRootLayout", "(Landroid/view/ViewGroup;)V", "vskcqLTQ", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "getOrderSummary", "()Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "setOrderSummary", "pz7TsV", "Ljm/Gyx10a;", "", "dNE3s", SFMiYa.DEBIT_BANK, "retryCount", "Ljava/util/Calendar;", "i2VlO", "Ljava/util/Calendar;", "startTime", "Ljm/Lx1jI;", "onSummaryRequired", "Landroid/widget/TextView;", "ca3iT", "Landroid/widget/TextView;", SFMiYa.UTILITY_KEY_DESCRIPTION, "bBHqyf", "Ljava/lang/String;", "cancelUrl", "xnFvJEz", "payTypeLabel", "Lkm/W7Cnq5;", "cOkM2", "Lkm/W7Cnq5;", "mPresenter", "Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRProcessingOrderSummaryLayout;", "sRtu3PUY", "Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRProcessingOrderSummaryLayout;", "getProcessingOrderSummaryLayoutView", "()Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRProcessingOrderSummaryLayout;", "setProcessingOrderSummaryLayoutView", "(Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRProcessingOrderSummaryLayout;)V", "processingOrderSummaryLayoutView", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJRPendingOrderSummary extends CJRBaseFailedPendingOrderSummary implements DialogInterface.OnClickListener, Lx1jI, AXWzg4r {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String cancelUrl;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public W7Cnq5 mPresenter;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final TextView description;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public double retryCount;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ViewGroup rootLayout;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public Calendar startTime;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Gyx10a rechargeOrderSummaryInteractionListener;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public CJRProcessingOrderSummaryLayout processingOrderSummaryLayoutView;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public CJROrderSummary orderSummary;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String payTypeLabel;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Lx1jI onSummaryRequired;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ClickableSpan {
        public MY3jR() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            Context context = CJRPendingOrderSummary.this.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).onBackPressed();
            if (CJRPendingOrderSummary.this.getViewModel().getIsFromPostPaymentScreen()) {
                try {
                    CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                    Context context2 = CJRPendingOrderSummary.this.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    cJRRechargeUtilities.launchDeeplink(context2, GTMLoader.eszJ2B0a.jNLC3lHE(), new CJRHomePageItem());
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            ds2.setUnderlineText(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:53:0x0150 A[EDGE_INSN: B:53:0x0150->B:52:0x014e BREAK  A[LOOP:0: B:29:0x00f1->B:63:?]] */
    public CJRPendingOrderSummary(Context context, ViewGroup rootLayout, CJROrderSummary orderSummary, CJROSActionResponseV2 cJROSActionResponseV2, Gyx10a gyx10a, View.OnClickListener onClickListener, int i10, CJROrderSummaryViewModel viewModel) {
        String strPIeOLUO0;
        String string;
        List<CJROSActionItemV2> actions;
        CJROSActionItemV2 cJROSActionItemV2;
        CJROrderSummaryActionURLParams urlParams;
        List<CJROSActionItemV2> actions2;
        super(context, rootLayout, i10, Bv3FS.ic_pending_copy, gyx10a, onClickListener, viewModel);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.rootLayout = rootLayout;
        this.orderSummary = orderSummary;
        this.rechargeOrderSummaryInteractionListener = gyx10a;
        this.retryCount = 1.0d;
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        this.startTime = calendar;
        if (viewModel.getIsFromPostPaymentScreen()) {
            if (onClickListener instanceof Lx1jI) {
                this.onSummaryRequired = (Lx1jI) onClickListener;
            }
            postDelayed(new Runnable() { // from class: Vl.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    CJRPendingOrderSummary.rJCQt16(this.njNibPNp);
                }
            }, getExponentialBackoff());
        }
        TextView textView = (TextView) findViewById(VVpVRy.pending_action_button);
        ((LinearLayout) findViewById(VVpVRy.message_layout)).setVisibility(0);
        TextView textView2 = (TextView) findViewById(VVpVRy.message);
        this.description = textView2;
        if (1 == this.orderSummary.getOrderStatus()) {
            string = context.getString(net.one97.paytm.recharge.Gyx10a.money_already_deducted);
            textView.setVisibility(0);
            getTitle().setText(viewModel.nCkWf());
            textView2.setText(viewModel.mTWLV());
        } else {
            this.payTypeLabel = this.orderSummary.getOrderedCartList().get(0).getProductDetail().getAttributes().getPayTypeDisplayLabel();
            getTitle().setText(viewModel.rjljd6i(context));
            textView2.setText(TextUtils.isEmpty(cJROSActionResponseV2 != null ? cJROSActionResponseV2.getMessage() : null) ? viewModel.gA0EO(context) : viewModel.rJCQt16(cJROSActionResponseV2));
            if (cJROSActionResponseV2 != null && (actions = cJROSActionResponseV2.getActions()) != null) {
                List<CJROSActionItemV2> list = actions;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            strPIeOLUO0 = "";
                            break;
                        }
                        if (Intrinsics.areEqual(((CJROSActionItemV2) it2.next()).getLabel(), "Cancel")) {
                            textView.setVisibility(0);
                            strPIeOLUO0 = viewModel.pIeOLUO0(context);
                            if (cJROSActionResponseV2 == null || (actions2 = cJROSActionResponseV2.getActions()) == null) {
                                cJROSActionItemV2 = null;
                            } else {
                                Iterator<T> it3 = actions2.iterator();
                                do {
                                    if (!it3.hasNext()) {
                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                    }
                                    cJROSActionItemV2 = (CJROSActionItemV2) it3.next();
                                } while (!Intrinsics.areEqual(cJROSActionItemV2.getLabel(), "Cancel"));
                            }
                            this.cancelUrl = (cJROSActionItemV2 == null || (urlParams = cJROSActionItemV2.getUrlParams()) == null) ? null : urlParams.getUrl();
                            break;
                        }
                    }
                } else {
                    strPIeOLUO0 = "";
                    break;
                }
            } else {
                strPIeOLUO0 = "";
                break;
            }
            string = strPIeOLUO0;
            sMxPLer();
        }
        textView.setText(string);
        textView.setOnClickListener(this);
        n84TFkA9();
        AJRechargeOrderSummaryActivity aJRechargeOrderSummaryActivity = context instanceof AJRechargeOrderSummaryActivity ? (AJRechargeOrderSummaryActivity) context : null;
        if (aJRechargeOrderSummaryActivity != null) {
            aJRechargeOrderSummaryActivity.pnM8H(0);
        }
    }

    private final long getExponentialBackoff() {
        double d10 = this.retryCount;
        this.retryCount = 1.0d + d10;
        return ((long) Math.pow(2.0d, d10)) * ((long) 1000);
    }

    public static final void oyaOvpOs(CJRPendingOrderSummary cJRPendingOrderSummary) {
        Lx1jI lx1jI = cJRPendingOrderSummary.onSummaryRequired;
        if (lx1jI != null) {
            lx1jI.zigsCJW(cJRPendingOrderSummary);
        }
    }

    public static final void rJCQt16(CJRPendingOrderSummary cJRPendingOrderSummary) {
        Lx1jI lx1jI = cJRPendingOrderSummary.onSummaryRequired;
        if (lx1jI != null) {
            lx1jI.zigsCJW(cJRPendingOrderSummary);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    @Override // p298jm.AXWzg4r
    public void aXYSYCVY(IJRPaytmDataModel dataModel, Integer callBackId) {
        boolean z10;
        boolean z11;
        String disableReason;
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderedCart cJROrderedCart;
        qLLw0g();
        if (callBackId == null || callBackId.intValue() != 0 || dataModel == null) {
            return;
        }
        CJRImpsRefundConsultViewV8 cJRImpsRefundConsultViewV8 = dataModel instanceof CJRImpsRefundConsultViewV8 ? (CJRImpsRefundConsultViewV8) dataModel : null;
        if (cJRImpsRefundConsultViewV8 != null) {
            try {
                List<CJRRefundConsultViewV8> otherRefundConsultView = cJRImpsRefundConsultViewV8.getOtherRefundConsultView();
                if (otherRefundConsultView != null) {
                    if (otherRefundConsultView.isEmpty()) {
                        z10 = false;
                    } else {
                        Iterator<T> it2 = otherRefundConsultView.iterator();
                        int i10 = 0;
                        z10 = false;
                        while (true) {
                            try {
                                if (it2.hasNext()) {
                                    Object next = it2.next();
                                    int i11 = i10 + 1;
                                    if (i10 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    CJRRefundConsultViewV8 cJRRefundConsultViewV8 = (CJRRefundConsultViewV8) next;
                                    z11 = true;
                                    if (StringsKt.equals(cJRRefundConsultViewV8 != null ? cJRRefundConsultViewV8.getDestination() : null, SFMiYa.TO_INSTANT_SOURCE, true)) {
                                        if (StringsKt.equals(cJRRefundConsultViewV8 != null ? cJRRefundConsultViewV8.getEnableStatus() : null, "true", true)) {
                                            break;
                                        }
                                        if (cJRRefundConsultViewV8 != null && (disableReason = cJRRefundConsultViewV8.getDisableReason()) != null && StringsKt.equals(disableReason, SFMiYa.IMPS_ACCOUNT_NOT_EXIST, true)) {
                                            try {
                                                cJRImpsRefundConsultViewV8.setStatus(1);
                                                z10 = true;
                                            } catch (Exception unused) {
                                                z10 = true;
                                            }
                                        }
                                    }
                                    i10 = i11;
                                }
                            } catch (Exception unused2) {
                            }
                        }
                    }
                    z11 = z10;
                    break;
                }
                z11 = false;
            } catch (Exception unused3) {
            }
        } else {
            z11 = false;
        }
        try {
            if (!z11) {
                rtsRj();
                return;
            }
            if (cJRImpsRefundConsultViewV8 != null) {
                CJROrderSummary cJROrderSummary = this.orderSummary;
                cJRImpsRefundConsultViewV8.setRefundAmount((cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || (cJROrderedCart = orderedCartList.get(0)) == null) ? null : Double.valueOf(cJROrderedCart.getSubTotal()));
            }
            if (cJRImpsRefundConsultViewV8 != null) {
                cJRImpsRefundConsultViewV8.setCancelUrl(this.cancelUrl);
            }
            if (cJRImpsRefundConsultViewV8 != null) {
                CJROrderSummary cJROrderSummary2 = this.orderSummary;
                cJRImpsRefundConsultViewV8.setOrderId(cJROrderSummary2 != null ? cJROrderSummary2.getId() : null);
            }
            if (cJRImpsRefundConsultViewV8 != null) {
                cJRImpsRefundConsultViewV8.setOrderSummary(this.orderSummary);
            }
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            JQAVH.Companion.zDWsfFRp(JQAVH.INSTANCE, cJRImpsRefundConsultViewV8, null, 2, null).show(supportFragmentManager, JQAVH.class.getSimpleName());
        } catch (Exception unused4) {
            AL02fFI.ceTXybVl(getContext(), null, null);
        }
    }

    public void bsO5Vo() {
        Resources resources;
        Resources resources2;
        ZQB7k zQB7k = ZQB7k.eszJ2B0a;
        Context context = getContext();
        N1vNRFSd n1vNRFSd = N1vNRFSd.NO_CONNECTION;
        p451om.MY3jR mY3jR = p451om.MY3jR.UNDEFINED;
        Context context2 = getContext();
        String string = null;
        String string2 = (context2 == null || (resources2 = context2.getResources()) == null) ? null : resources2.getString(net.one97.paytm.recharge.Gyx10a.no_connection);
        Context context3 = getContext();
        if (context3 != null && (resources = context3.getResources()) != null) {
            string = resources.getString(net.one97.paytm.recharge.Gyx10a.no_internet);
        }
        zQB7k.z3luKc(context, n1vNRFSd, mY3jR, string2, string);
    }

    @Override // p298jm.AXWzg4r
    public void eszJ2B0a(NetworkCustomError error, Integer callBackId) {
        Intrinsics.checkNotNullParameter(error, "error");
        pz7TsV("", 0, null, error, AAnYcst.eszJ2B0a.rtsRj());
        try {
            if (!TextUtils.isEmpty(error.getMessage())) {
                CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                if (cJRRechargeUtilities.isAuthError(error) && getContext() != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    cJRRechargeUtilities.showSessionTimeoutAlert((Activity) context, null, null, error, false, true);
                    return;
                }
            }
        } catch (Exception unused) {
        }
        if (callBackId != null && callBackId.intValue() == 0) {
            AL02fFI.ceTXybVl(getContext(), !TextUtils.isEmpty(error.getAlertMessage()) ? error.getAlertMessage() : null, TextUtils.isEmpty(error.getAlertTitle()) ? error.getAlertTitle() : null);
        }
    }

    public final CJROrderSummary getOrderSummary() {
        return this.orderSummary;
    }

    public final CJRProcessingOrderSummaryLayout getProcessingOrderSummaryLayoutView() {
        return this.processingOrderSummaryLayoutView;
    }

    public final ViewGroup getRootLayout() {
        return this.rootLayout;
    }

    public final void jAM6dcNA() {
        aVvcBYIN();
        if (this.mPresenter == null) {
            Il.N1vNRFSd.MY3jR mY3jR = Il.N1vNRFSd.zDWsfFRp;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.mPresenter = new W7Cnq5(this, mY3jR.eszJ2B0a(context), this.orderSummary);
        }
        W7Cnq5 w7Cnq5 = this.mPresenter;
        if (w7Cnq5 != null) {
            O5Z56VT6.MY3jR.eszJ2B0a(w7Cnq5, 0, null, 2, null);
        }
    }

    public final void n84TFkA9() {
        CJROrderSummaryViewModel viewModel = getViewModel();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SpannableString spannableStringPe41HzYS = viewModel.pe41HzYS(context);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) spannableStringPe41HzYS, "My", 0, false, 6, (Object) null);
        if (iIndexOf$default != -1) {
            int i10 = iIndexOf$default + 9;
            spannableStringPe41HzYS.setSpan(new ForegroundColorSpan(RFQ3AA8.eLbhX59K(getContext(), net.one97.paytm.recharge.JQAVH.order_summary_blue)), iIndexOf$default, i10, 33);
            spannableStringPe41HzYS.setSpan(new MY3jR(), iIndexOf$default, i10, 33);
        }
        TextView textView = (TextView) findViewById(VVpVRy.recharge_pending_message);
        textView.setText(spannableStringPe41HzYS);
        textView.setVisibility(0);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseFailedPendingOrderSummary, android.view.View.OnClickListener
    public void onClick(View v10) {
        String str;
        List listDhljW;
        String str2;
        String str3;
        CJROrderSummaryProductDetail productDetail;
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderedCart cJROrderedCart;
        if (v10 == null || v10.getId() != VVpVRy.pending_action_button) {
            super.onClick(v10);
            return;
        }
        boolean z10 = true;
        if (1 == this.orderSummary.getOrderStatus()) {
            String string = getContext().getString(net.one97.paytm.recharge.Gyx10a.money_already_deducted);
            String string2 = getContext().getString(net.one97.paytm.recharge.Gyx10a.okay_got_it);
            String string3 = getContext().getString(net.one97.paytm.recharge.Gyx10a.still_need_help);
            CJROrderSummaryViewModel viewModel = getViewModel();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            str = string;
            listDhljW = viewModel.jAMNa31d(context);
            str2 = string2;
            z10 = false;
            str3 = string3;
        } else {
            jm.Bv3FS.MY3jR.eszJ2B0a(getViewModel(), SDKConstants.AI_CANCEL_TRANSACTION_CLICKED, null, null, null, 14, null);
            String string4 = getContext().getString(net.one97.paytm.recharge.Gyx10a.please_note);
            String string5 = getContext().getString(net.one97.paytm.recharge.Gyx10a.cancel_anyway);
            CJROrderSummaryViewModel viewModel2 = getViewModel();
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            CJROrderedCart cJROrderedCart2 = this.orderSummary.getOrderedCartList().get(0);
            Intrinsics.checkNotNullExpressionValue(cJROrderedCart2, "get(...)");
            String strJwHWK = viewModel2.jwHWK(context2, cJROrderedCart2);
            CJROrderSummaryViewModel viewModel3 = getViewModel();
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            List listSupclA = viewModel3.supclA(context3);
            CJROrderSummaryViewModel viewModel4 = getViewModel();
            Context context4 = getContext();
            Intrinsics.checkNotNull(context4);
            CJROrderedCart cJROrderedCart3 = this.orderSummary.getOrderedCartList().get(0);
            Intrinsics.checkNotNullExpressionValue(cJROrderedCart3, "get(...)");
            if (viewModel4.yRhi0ouT(context4, cJROrderedCart3)) {
                CJROrderSummaryViewModel viewModel5 = getViewModel();
                Context context5 = getContext();
                Intrinsics.checkNotNull(context5);
                CJROrderedCart cJROrderedCart4 = this.orderSummary.getOrderedCartList().get(0);
                Intrinsics.checkNotNullExpressionValue(cJROrderedCart4, "get(...)");
                String strRE2D9ww = viewModel5.rE2D9ww(context5, cJROrderedCart4);
                String string6 = getContext().getString(net.one97.paytm.recharge.Gyx10a.imps_wait_for_confirmation);
                CJROrderSummaryViewModel viewModel6 = getViewModel();
                Context context6 = getContext();
                Intrinsics.checkNotNull(context6);
                str = string4;
                str2 = strRE2D9ww;
                str3 = string6;
                listDhljW = viewModel6.dhljW(context6);
            } else {
                str = string4;
                listDhljW = listSupclA;
                z10 = false;
                str2 = string5;
                str3 = strJwHWK;
            }
        }
        Context context7 = getContext();
        Intrinsics.checkNotNull(context7, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context7).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (!z10) {
            QChIE25g.INSTANCE.eszJ2B0a(str, str2, str3, listDhljW, this).show(supportFragmentManager, QChIE25g.class.getSimpleName());
            return;
        }
        CJROrderSummary cJROrderSummary = this.orderSummary;
        Long lValueOf = null;
        Double dValueOf = (cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || (cJROrderedCart = orderedCartList.get(0)) == null) ? null : Double.valueOf(cJROrderedCart.getSubTotal());
        CJROrderSummary cJROrderSummary2 = this.orderSummary;
        Intrinsics.checkNotNull(cJROrderSummary2);
        CJROrderedCart cJROrderedCart5 = cJROrderSummary2.getOrderedCartList().get(0);
        if (cJROrderedCart5 != null && (productDetail = cJROrderedCart5.getProductDetail()) != null) {
            lValueOf = Long.valueOf(productDetail.getCategoryId());
        }
        NUIvmoc.INSTANCE.eLbhX59K(str, str2, str3, listDhljW, this, dValueOf, String.valueOf(lValueOf)).show(supportFragmentManager, NUIvmoc.class.getSimpleName());
    }

    public final void rtsRj() {
        if (StringsKt.equals(p237hm.AAnYcst.Companion.EnumC1400MY3jR.PROCESSING.toString(), this.orderSummary.getPaymentStatus(), true) || this.cancelUrl == null) {
            return;
        }
        aVvcBYIN();
        HashMap map = new HashMap();
        map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(getContext()));
        LNd998w.zDWsfFRp(getContext()).eszJ2B0a(new Nl.AAnYcst("fetch_hit_cancel_api", this.cancelUrl, this, new CJROSActionResponseV2(), map, AAnYcst.eszJ2B0a.rtsRj()));
    }

    public void sMxPLer() {
        View viewFindViewById = findViewById(VVpVRy.container_main);
        LinearLayout linearLayout = viewFindViewById instanceof LinearLayout ? (LinearLayout) viewFindViewById : null;
        int iIndexOfChild = linearLayout != null ? linearLayout.indexOfChild(findViewById(VVpVRy.need_help)) : -1;
        if (iIndexOfChild < 0 || linearLayout == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CJROrderSummaryViewModel viewModel = getViewModel();
        CJROrderedCart cJROrderedCartZnIff = getViewModel().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        linearLayout.addView(new CJRBaseRechargeOrderPaymentDetailsView(context, viewModel, cJROrderedCartZnIff), iIndexOfChild + 1);
    }

    public final void setOrderSummary(CJROrderSummary cJROrderSummary) {
        Intrinsics.checkNotNullParameter(cJROrderSummary, "<set-?>");
        this.orderSummary = cJROrderSummary;
    }

    public final void setProcessingOrderSummaryLayoutView(CJRProcessingOrderSummaryLayout cJRProcessingOrderSummaryLayout) {
        this.processingOrderSummaryLayoutView = cJRProcessingOrderSummaryLayout;
    }

    public final void setRootLayout(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.rootLayout = viewGroup;
    }

    @Override // net.one97.paytm.recharge.legacy.ordersummary.widget.CJRBaseFailedPendingOrderSummary, Ml.JQAVH
    public void sisiEl(String tag, IJRPaytmDataModel response, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        super.sisiEl(tag, response, hawkEyeModel);
        if (response instanceof CJROSActionResponseV2) {
            p451om.AAnYcst aAnYcstRtsRj = AAnYcst.eszJ2B0a.rtsRj();
            p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.zPJpxWz("OS_CTA_CANCEL");
            }
            p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.q1ORKN("UNDEFINED");
            }
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity");
            String id2 = this.orderSummary.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            ((CJRBaseOrderSummaryActivity) context).vzUOf(id2, true, aAnYcstRtsRj);
        }
    }

    @Override // p298jm.Lx1jI
    public void vtWRdB6(CJROrderSummary orderSummary) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        this.orderSummary = orderSummary;
        if (2 == orderSummary.getOrderStatus() && "7".equals(orderSummary.getOrderedCartList().get(0).getItemStatus())) {
            Lx1jI lx1jI = this.onSummaryRequired;
            if (lx1jI != null) {
                lx1jI.x7Pg0Y();
                return;
            }
            return;
        }
        if (4 != orderSummary.getOrderStatus() && 8 != orderSummary.getOrderStatus()) {
            CJROrderSummaryViewModel viewModel = getViewModel();
            CJROrderedCart cJROrderedCart = orderSummary.getOrderedCartList().get(0);
            Intrinsics.checkNotNullExpressionValue(cJROrderedCart, "get(...)");
            if (!viewModel.bsO5Vo(cJROrderedCart)) {
                if (this.retryCount < 4.0d) {
                    postDelayed(new Runnable() { // from class: Vl.LNd998w
                        @Override // java.lang.Runnable
                        public final void run() {
                            CJRPendingOrderSummary.oyaOvpOs(this.njNibPNp);
                        }
                    }, getExponentialBackoff());
                    return;
                }
                return;
            }
        }
        if (getClickListener() instanceof I1KGSb0S) {
            View.OnClickListener clickListener = getClickListener();
            Intrinsics.checkNotNull(clickListener, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.fragment.FJRPreSuccessRechargeOrderSummaryFragment");
            ((I1KGSb0S) clickListener).iQdQxA(orderSummary);
        }
    }

    @Override // p298jm.Lx1jI
    public void zigsCJW(Lx1jI onSummaryListener) {
        Intrinsics.checkNotNullParameter(onSummaryListener, "onSummaryListener");
        throw new NotImplementedError("An operation is not implemented: not implemented");
    }

    @Override // p298jm.Lx1jI
    public void x7Pg0Y() {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialog, int which) {
        if (which == -2) {
            if (1 == this.orderSummary.getOrderStatus()) {
                onClick(findViewById(VVpVRy.need_help));
                return;
            }
            return;
        }
        if (getContext() != null && !p497q7.Lx1jI.eGN7m5(getContext())) {
            bsO5Vo();
            return;
        }
        if (1 != this.orderSummary.getOrderStatus()) {
            CJROrderSummaryViewModel viewModel = getViewModel();
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            CJROrderedCart cJROrderedCart = this.orderSummary.getOrderedCartList().get(0);
            Intrinsics.checkNotNullExpressionValue(cJROrderedCart, "get(...)");
            if (viewModel.yRhi0ouT(context, cJROrderedCart)) {
                jAM6dcNA();
            } else if (this.cancelUrl != null) {
                aVvcBYIN();
                HashMap map = new HashMap();
                map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(getContext()));
                LNd998w.zDWsfFRp(getContext()).eszJ2B0a(new Nl.AAnYcst("fetch_hit_cancel_api", this.cancelUrl, this, new CJROSActionResponseV2(), map, AAnYcst.eszJ2B0a.rtsRj()));
            }
        }
    }

    @Override // p298jm.AXWzg4r
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
    }
}
