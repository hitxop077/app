package p237hm;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.transition.Fade;
import androidx.transition.TransitionSet;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRFailedOrderSummary;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRMetroTicketCancelledOrderSummary;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRPendingOrderSummary;
import net.one97.paytm.recharge.legacy.ordersummary.widget.CJRProcessingOrderSummaryLayout;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.paytm.recharge.ordersummary.widget.CJRProcessingOrderSummaryLayoutV8;
import net.one97.storefront.utils.SFConstants;
import p206gm.O5Z56VT6;
import p298jm.Gyx10a;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0091\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0004¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020%¢\u0006\u0004\b(\u0010'J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0019H\u0014¢\u0006\u0004\b*\u0010\u001cJG\u00105\u001a\u0002042\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00100\u001a\u0004\u0018\u00010\u00022\b\u00101\u001a\u0004\u0018\u00010\u00032\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b5\u00106JE\u00109\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!2\b\u00108\u001a\u0004\u0018\u0001072\b\u00103\u001a\u0004\u0018\u0001022\b\u00101\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b9\u0010:JE\u0010<\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020!2\b\u0010;\u001a\u0004\u0018\u0001072\b\u00103\u001a\u0004\u0018\u0001022\b\u00101\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b<\u0010:J\u001d\u0010>\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010=\u001a\u00020\u0019¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b@\u0010$J\u001d\u0010A\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010=\u001a\u00020\u0019¢\u0006\u0004\bA\u0010?J\u0015\u0010B\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\bB\u0010$J\u001d\u0010C\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010=\u001a\u00020\u0019¢\u0006\u0004\bC\u0010?J\u0015\u0010D\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\bD\u0010$J\u0017\u0010F\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u000fH\u0016¢\u0006\u0004\bF\u0010GJ\u0019\u0010J\u001a\u00020\u00062\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H¢\u0006\u0004\bJ\u0010KR\"\u0010S\u001a\u00020L8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010Y\u001a\u00020%8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010'\"\u0004\bW\u0010XR\"\u0010a\u001a\u00020Z8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010g\u001a\u00020\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010\u001cR\"\u0010o\u001a\u00020h8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010UR\u0016\u0010u\u001a\u00020r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\"\u0010}\u001a\u00020v8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR(\u0010\u0086\u0001\u001a\u00020\u00028\u0004@\u0004X\u0084.¢\u0006\u0017\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0005\b\u0085\u0001\u0010 R)\u0010\u008d\u0001\u001a\u0002028\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0017\u0010\u0090\u0001\u001a\u00020H8\u0002X\u0082D¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001¨\u0006\u0092\u0001"}, d2 = {"Lhm/I1KGSb0S;", "Lhm/AAnYcst;", "Ljm/Lx1jI;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "b2Rm3GCi", "yuVF0a", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "", "startPaymentProcessing", "qCGxj", "(Z)V", "x7Pg0Y", "onSummaryListener", "zigsCJW", "(Ljm/Lx1jI;)V", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "orderSummary", "vtWRdB6", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "", "cHqesYC", "()J", "y2LsG", "show", "bnJzqfq", "Landroid/content/Context;", "context", "rootLayout", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "cart", "onSummaryRequired", "clickListener", "Ljm/Gyx10a;", "rechargeOrderSummaryInteractionListener", "Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRProcessingOrderSummaryLayout;", "l67YuttP", "(Landroid/content/Context;Landroid/view/ViewGroup;Lnet/one97/paytm/common/entity/CJRRechargeCart;Ljm/Lx1jI;Landroid/view/View$OnClickListener;Ljm/Gyx10a;)Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRProcessingOrderSummaryLayout;", "Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;", "response", "bPMWP", "(Landroid/content/Context;Landroid/view/ViewGroup;Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;Lnet/one97/paytm/recharge/model/CJROSActionResponseV2;Ljm/Gyx10a;Landroid/view/View$OnClickListener;)V", "actionResponse", "verQq", "handledTapAction", "xUx1Ru", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;Z)V", "eLTtT", "ii763sXT", "iQdQxA", "ujRx4Hw0", "egPsQi", "v", "onClick", "(Landroid/view/View;)V", "", "publisherName", "eeNMl", "(Ljava/lang/String;)V", "Landroid/widget/FrameLayout;", "cOkM2", "Landroid/widget/FrameLayout;", "oTNo2", "()Landroid/widget/FrameLayout;", "o5jRF", "(Landroid/widget/FrameLayout;)V", "parentContainer", "sRtu3PUY", "J", "wfoNLtWI", "setWaitTime", "(J)V", "waitTime", "", "ytgMq", SFMiYa.DEBIT_BANK, "dtqdTx", "()D", "hTBFqFPh", "(D)V", "retryCount", "lw3QOa", "Z", "getRechargeProcessing", "()Z", "l9JoL", "rechargeProcessing", "Ljava/util/Calendar;", "qLTwSRg", "Ljava/util/Calendar;", "aDAs2Wj", "()Ljava/util/Calendar;", "zLvhw", "(Ljava/util/Calendar;)V", "startTime", "kEFka3", "maxPendingProcessingTime", "", "nhkrxQ", "I", "maxPendingProcessingRetryCount", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "gzG2nSGx", "Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "zHXKq7", "()Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;", "yx4qN1St", "(Lnet/one97/paytm/recharge/ordersummary/data/CJROrderSummaryViewModel;)V", "viewModel", "aunfN", "Lnet/one97/paytm/recharge/legacy/ordersummary/widget/CJRProcessingOrderSummaryLayout;", "processingLayout", "lxTJQA", "Ljm/Lx1jI;", "k5jtefQd", "()Ljm/Lx1jI;", "hKDYFgjB", "orderSummaryRequestListener", "c7YX1WU9", "Ljm/Gyx10a;", "rVUZ0kT", "()Ljm/Gyx10a;", "r3XKhbvb", "(Ljm/Gyx10a;)V", "orderSummaryListener", "unpHX", "Ljava/lang/String;", "ERROR_MSG", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class I1KGSb0S extends p237hm.AAnYcst implements p298jm.Lx1jI, View.OnClickListener {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public CJRProcessingOrderSummaryLayout processingLayout;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public Gyx10a orderSummaryListener;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public FrameLayout parentContainer;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public CJROrderSummaryViewModel viewModel;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public long maxPendingProcessingTime;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public boolean rechargeProcessing;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public p298jm.Lx1jI orderSummaryRequestListener;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public int maxPendingProcessingRetryCount;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public Calendar startTime;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final String ERROR_MSG;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public long waitTime = 2000;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public double retryCount = 1.0d;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ml.JQAVH {
        public final /* synthetic */ CJROrderSummary gmzPK;
        public final /* synthetic */ CJROrderedCart vo5p9AUA;

        public AAnYcst(CJROrderedCart cJROrderedCart, CJROrderSummary cJROrderSummary) {
            this.vo5p9AUA = cJROrderedCart;
            this.gmzPK = cJROrderSummary;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (I1KGSb0S.this.isAdded() && I1KGSb0S.this.getContext() != null) {
                I1KGSb0S.this.zHXKq7().getRechargeItemTapActionResMap().remove(Long.valueOf(this.vo5p9AUA.getId()));
                I1KGSb0S i1KGSb0S = I1KGSb0S.this;
                i1KGSb0S.ii763sXT(this.gmzPK, !i1KGSb0S.zHXKq7().wtGiK9b());
            }
            if (obj instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                String strDUI84 = aAnYcst.dUI84();
                if (strDUI84 == null || StringsKt.isBlank(strDUI84)) {
                    aAnYcst.jAM6dcNA(I1KGSb0S.this.ERROR_MSG);
                }
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (!I1KGSb0S.this.isAdded() || I1KGSb0S.this.getContext() == null) {
                return;
            }
            if (iJRPaytmDataModel instanceof CJROSActionResponseV2) {
                I1KGSb0S.this.zHXKq7().getRechargeItemTapActionResMap().put(Long.valueOf(this.vo5p9AUA.getId()), iJRPaytmDataModel);
            }
            I1KGSb0S.this.ii763sXT(this.gmzPK, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements Ml.JQAVH {
        public final /* synthetic */ CJROrderSummary gmzPK;
        public final /* synthetic */ CJROrderedCart vo5p9AUA;

        public Bv3FS(CJROrderedCart cJROrderedCart, CJROrderSummary cJROrderSummary) {
            this.vo5p9AUA = cJROrderedCart;
            this.gmzPK = cJROrderSummary;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            CJRRechargeUtilities.INSTANCE.debugLog("Post: Payment Success Screen: Tap Action Error - Must Provide Default Local TapAction Response");
            I1KGSb0S.this.zHXKq7().getRechargeItemTapActionResMap().remove(Long.valueOf(this.vo5p9AUA.getId()));
            I1KGSb0S i1KGSb0S = I1KGSb0S.this;
            i1KGSb0S.xUx1Ru(this.gmzPK, !i1KGSb0S.zHXKq7().wtGiK9b());
            if (obj instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                String strDUI84 = aAnYcst.dUI84();
                if (strDUI84 == null || StringsKt.isBlank(strDUI84)) {
                    aAnYcst.jAM6dcNA(I1KGSb0S.this.ERROR_MSG);
                }
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (iJRPaytmDataModel instanceof CJROSActionResponseV2) {
                I1KGSb0S.this.zHXKq7().getRechargeItemTapActionResMap().put(Long.valueOf(this.vo5p9AUA.getId()), iJRPaytmDataModel);
                I1KGSb0S.this.xUx1Ru(this.gmzPK, true);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Ml.JQAVH {
        public final /* synthetic */ CJROrderSummary gmzPK;
        public final /* synthetic */ CJROrderedCart vo5p9AUA;

        public GU39Hcg(CJROrderedCart cJROrderedCart, CJROrderSummary cJROrderSummary) {
            this.vo5p9AUA = cJROrderedCart;
            this.gmzPK = cJROrderSummary;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (I1KGSb0S.this.isAdded() && I1KGSb0S.this.getContext() != null) {
                I1KGSb0S.this.zHXKq7().getRechargeItemTapActionResMap().remove(Long.valueOf(this.vo5p9AUA.getId()));
                I1KGSb0S i1KGSb0S = I1KGSb0S.this;
                i1KGSb0S.ujRx4Hw0(this.gmzPK, !i1KGSb0S.zHXKq7().wtGiK9b());
            }
            if (obj instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                String strDUI84 = aAnYcst.dUI84();
                if (strDUI84 == null || StringsKt.isBlank(strDUI84)) {
                    aAnYcst.jAM6dcNA(I1KGSb0S.this.ERROR_MSG);
                }
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (!I1KGSb0S.this.isAdded() || I1KGSb0S.this.getContext() == null) {
                return;
            }
            if (iJRPaytmDataModel instanceof CJROSActionResponseV2) {
                I1KGSb0S.this.zHXKq7().getRechargeItemTapActionResMap().put(Long.valueOf(this.vo5p9AUA.getId()), iJRPaytmDataModel);
            }
            I1KGSb0S.this.ujRx4Hw0(this.gmzPK, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements MY3jR {
        public final /* synthetic */ CJROrderSummary aXYSYCVY;

        public HicDZW(CJROrderSummary cJROrderSummary) {
            this.aXYSYCVY = cJROrderSummary;
        }

        @Override // hm.I1KGSb0S.MY3jR
        public void eszJ2B0a() {
            CJRRechargeUtilities.INSTANCE.debugLog("Post: Multi-item all pending");
            if (I1KGSb0S.this.getContext() != null) {
                I1KGSb0S.this.eLTtT(this.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements MY3jR {
        public JQAVH() {
        }

        @Override // hm.I1KGSb0S.MY3jR
        public void eszJ2B0a() {
            if (I1KGSb0S.this.getContext() != null) {
                I1KGSb0S.this.k5jtefQd().x7Pg0Y();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements MY3jR {
        public final /* synthetic */ CJROrderSummary aXYSYCVY;
        public final /* synthetic */ CJROrderedCart eLbhX59K;

        public LNd998w(CJROrderSummary cJROrderSummary, CJROrderedCart cJROrderedCart) {
            this.aXYSYCVY = cJROrderSummary;
            this.eLbhX59K = cJROrderedCart;
        }

        @Override // hm.I1KGSb0S.MY3jR
        public void eszJ2B0a() {
            I1KGSb0S.this.bnJzqfq(false);
            CJRRechargeUtilities.INSTANCE.debugLog("Post: Payment Failed Screen");
            if (I1KGSb0S.this.getContext() != null) {
                I1KGSb0S i1KGSb0S = I1KGSb0S.this;
                Context context = i1KGSb0S.getContext();
                Intrinsics.checkNotNull(context);
                FrameLayout frameLayoutOTNo2 = I1KGSb0S.this.oTNo2();
                CJROrderSummary cJROrderSummary = this.aXYSYCVY;
                HashMap rechargeItemTapActionResMap = I1KGSb0S.this.zHXKq7().getRechargeItemTapActionResMap();
                CJROrderedCart cJROrderedCart = this.eLbhX59K;
                Intrinsics.checkNotNull(cJROrderedCart);
                i1KGSb0S.bPMWP(context, frameLayoutOTNo2, cJROrderSummary, (CJROSActionResponseV2) rechargeItemTapActionResMap.get(Long.valueOf(cJROrderedCart.getId())), I1KGSb0S.this.rVUZ0kT(), I1KGSb0S.this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements Ml.JQAVH {
        public final /* synthetic */ CJROrderSummary gmzPK;
        public final /* synthetic */ CJROrderedCart vo5p9AUA;

        public Lx1jI(CJROrderedCart cJROrderedCart, CJROrderSummary cJROrderSummary) {
            this.vo5p9AUA = cJROrderedCart;
            this.gmzPK = cJROrderSummary;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            CJRRechargeUtilities.INSTANCE.debugLog("Payment Success Screen - Must Provide Default Local TapAction Response");
            if (!I1KGSb0S.this.isAdded() || I1KGSb0S.this.getContext() == null) {
                return;
            }
            HashMap rechargeItemTapActionResMap = I1KGSb0S.this.zHXKq7().getRechargeItemTapActionResMap();
            CJROrderedCart cJROrderedCart = this.vo5p9AUA;
            Intrinsics.checkNotNull(cJROrderedCart);
            rechargeItemTapActionResMap.remove(Long.valueOf(cJROrderedCart.getId()));
            I1KGSb0S.this.xUx1Ru(this.gmzPK, true);
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (!I1KGSb0S.this.isAdded() || I1KGSb0S.this.getContext() == null) {
                return;
            }
            if (iJRPaytmDataModel instanceof CJROSActionResponseV2) {
                HashMap rechargeItemTapActionResMap = I1KGSb0S.this.zHXKq7().getRechargeItemTapActionResMap();
                CJROrderedCart cJROrderedCart = this.vo5p9AUA;
                Intrinsics.checkNotNull(cJROrderedCart);
                rechargeItemTapActionResMap.put(Long.valueOf(cJROrderedCart.getId()), iJRPaytmDataModel);
            }
            I1KGSb0S.this.xUx1Ru(this.gmzPK, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Ml.JQAVH {
        public final /* synthetic */ CJROrderSummary gmzPK;
        public final /* synthetic */ CJROrderedCart vo5p9AUA;

        public N1vNRFSd(CJROrderedCart cJROrderedCart, CJROrderSummary cJROrderSummary) {
            this.vo5p9AUA = cJROrderedCart;
            this.gmzPK = cJROrderSummary;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            CJRRechargeUtilities.INSTANCE.debugLog("Payment Failed Screen - Must Provide Default Local TapAction Response");
            if (I1KGSb0S.this.isAdded() && I1KGSb0S.this.getContext() != null) {
                HashMap rechargeItemTapActionResMap = I1KGSb0S.this.zHXKq7().getRechargeItemTapActionResMap();
                CJROrderedCart cJROrderedCart = this.vo5p9AUA;
                Intrinsics.checkNotNull(cJROrderedCart);
                rechargeItemTapActionResMap.remove(Long.valueOf(cJROrderedCart.getId()));
                I1KGSb0S.this.ii763sXT(this.gmzPK, true);
            }
            if (obj instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                String strDUI84 = aAnYcst.dUI84();
                if (strDUI84 == null || StringsKt.isBlank(strDUI84)) {
                    aAnYcst.jAM6dcNA(I1KGSb0S.this.ERROR_MSG);
                }
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (!I1KGSb0S.this.isAdded() || I1KGSb0S.this.getContext() == null) {
                return;
            }
            if (iJRPaytmDataModel instanceof CJROSActionResponseV2) {
                HashMap rechargeItemTapActionResMap = I1KGSb0S.this.zHXKq7().getRechargeItemTapActionResMap();
                CJROrderedCart cJROrderedCart = this.vo5p9AUA;
                Intrinsics.checkNotNull(cJROrderedCart);
                rechargeItemTapActionResMap.put(Long.valueOf(cJROrderedCart.getId()), iJRPaytmDataModel);
            }
            I1KGSb0S.this.ii763sXT(this.gmzPK, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements MY3jR {
        public final /* synthetic */ CJROrderSummary aXYSYCVY;

        public RFQ3AA8(CJROrderSummary cJROrderSummary) {
            this.aXYSYCVY = cJROrderSummary;
        }

        @Override // hm.I1KGSb0S.MY3jR
        public void eszJ2B0a() {
            CJRRechargeUtilities.INSTANCE.debugLog("Post: Multi-item all failed");
            if (I1KGSb0S.this.getContext() != null) {
                I1KGSb0S.this.eLTtT(this.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Ml.JQAVH {
        public final /* synthetic */ CJROrderSummary gmzPK;
        public final /* synthetic */ CJROrderedCart vo5p9AUA;

        public W7Cnq5(CJROrderedCart cJROrderedCart, CJROrderSummary cJROrderSummary) {
            this.vo5p9AUA = cJROrderedCart;
            this.gmzPK = cJROrderSummary;
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            CJRRechargeUtilities.INSTANCE.debugLog("Payment Pending Screen - Must Provide Default Local TapAction Response");
            if (!I1KGSb0S.this.isAdded() || I1KGSb0S.this.getContext() == null) {
                return;
            }
            HashMap rechargeItemTapActionResMap = I1KGSb0S.this.zHXKq7().getRechargeItemTapActionResMap();
            CJROrderedCart cJROrderedCart = this.vo5p9AUA;
            Intrinsics.checkNotNull(cJROrderedCart);
            rechargeItemTapActionResMap.remove(Long.valueOf(cJROrderedCart.getId()));
            I1KGSb0S.this.ujRx4Hw0(this.gmzPK, true);
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (!I1KGSb0S.this.isAdded() || I1KGSb0S.this.getContext() == null) {
                return;
            }
            if (iJRPaytmDataModel instanceof CJROSActionResponseV2) {
                HashMap rechargeItemTapActionResMap = I1KGSb0S.this.zHXKq7().getRechargeItemTapActionResMap();
                CJROrderedCart cJROrderedCart = this.vo5p9AUA;
                Intrinsics.checkNotNull(cJROrderedCart);
                rechargeItemTapActionResMap.put(Long.valueOf(cJROrderedCart.getId()), iJRPaytmDataModel);
            }
            I1KGSb0S.this.ujRx4Hw0(this.gmzPK, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements MY3jR {
        public final /* synthetic */ CJROrderSummary aXYSYCVY;
        public final /* synthetic */ CJROrderedCart eLbhX59K;

        public XbU7b(CJROrderSummary cJROrderSummary, CJROrderedCart cJROrderedCart) {
            this.aXYSYCVY = cJROrderSummary;
            this.eLbhX59K = cJROrderedCart;
        }

        @Override // hm.I1KGSb0S.MY3jR
        public void eszJ2B0a() {
            CJRAttributes attributes;
            I1KGSb0S.this.bnJzqfq(false);
            CJRRechargeUtilities.INSTANCE.debugLog("Post: Payment Pending Screen");
            if (I1KGSb0S.this.getContext() != null) {
                I1KGSb0S i1KGSb0S = I1KGSb0S.this;
                Context context = i1KGSb0S.getContext();
                Intrinsics.checkNotNull(context);
                FrameLayout frameLayoutOTNo2 = I1KGSb0S.this.oTNo2();
                CJROrderSummary cJROrderSummary = this.aXYSYCVY;
                HashMap rechargeItemTapActionResMap = I1KGSb0S.this.zHXKq7().getRechargeItemTapActionResMap();
                CJROrderedCart cJROrderedCart = this.eLbhX59K;
                Intrinsics.checkNotNull(cJROrderedCart);
                i1KGSb0S.verQq(context, frameLayoutOTNo2, cJROrderSummary, (CJROSActionResponseV2) rechargeItemTapActionResMap.get(Long.valueOf(cJROrderedCart.getId())), I1KGSb0S.this.rVUZ0kT(), I1KGSb0S.this);
                CJROrderSummaryProductDetail productDetail = this.eLbhX59K.getProductDetail();
                I1KGSb0S.this.eeNMl((productDetail == null || (attributes = productDetail.getAttributes()) == null) ? null : attributes.getService());
            }
        }
    }

    public I1KGSb0S() {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        this.startTime = calendar;
        this.maxPendingProcessingTime = 7000L;
        this.maxPendingProcessingRetryCount = 2;
        this.ERROR_MSG = "Error while fetching tap action response";
    }

    public static final void aIDER(I1KGSb0S i1KGSb0S, CJROrderSummary cJROrderSummary) {
        i1KGSb0S.vtWRdB6(cJROrderSummary);
    }

    private final void b2Rm3GCi() {
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.xAepMXB(new Fade());
        transitionSet.nZaGFW(375L);
        setExitTransition(transitionSet);
    }

    public static final void bbm3Ae8Q(View view) {
        view.setEnabled(true);
    }

    public static final void gPR8wSDL(I1KGSb0S i1KGSb0S, CJROrderSummary cJROrderSummary) {
        i1KGSb0S.vtWRdB6(cJROrderSummary);
    }

    public static final void jMuFaJ(I1KGSb0S i1KGSb0S) {
        i1KGSb0S.zigsCJW(i1KGSb0S);
    }

    public static final void kNsovV(I1KGSb0S i1KGSb0S) {
        i1KGSb0S.zigsCJW(i1KGSb0S);
    }

    public static final void lJbmTkk(I1KGSb0S i1KGSb0S) {
        CJROrderSummary mOrderSummary = i1KGSb0S.getMOrderSummary();
        Intrinsics.checkNotNull(mOrderSummary);
        i1KGSb0S.vtWRdB6(mOrderSummary);
    }

    public static final void nixfT0(I1KGSb0S i1KGSb0S, CJROrderSummary cJROrderSummary) {
        i1KGSb0S.vtWRdB6(cJROrderSummary);
    }

    public static final void zqnm7T(I1KGSb0S i1KGSb0S, CJROrderSummary cJROrderSummary) {
        i1KGSb0S.vtWRdB6(cJROrderSummary);
    }

    /* JADX INFO: renamed from: aDAs2Wj, reason: from getter */
    public final Calendar getStartTime() {
        return this.startTime;
    }

    public void bPMWP(Context context, ViewGroup rootLayout, CJROrderSummary orderSummary, CJROSActionResponseV2 response, Gyx10a rechargeOrderSummaryInteractionListener, View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Bundle bundleES7gMnr = zHXKq7().eS7gMnr();
        String string = bundleES7gMnr.getString("recharge.component.name");
        int i10 = bundleES7gMnr.getInt("recharge.layout.id");
        int i11 = bundleES7gMnr.getInt("recharge.logo.id");
        if (StringsKt.equals(CJRMetroTicketCancelledOrderSummary.class.getName(), string, true)) {
            new CJRMetroTicketCancelledOrderSummary(context, rootLayout, i10, i11, orderSummary, response, rVUZ0kT(), clickListener, zHXKq7());
            return;
        }
        if (!zHXKq7().wtGiK9b()) {
            new CJRFailedOrderSummary(context, rootLayout, i10, i11, orderSummary, response, rVUZ0kT(), clickListener, zHXKq7());
            return;
        }
        CJROrderedCart cJROrderedCartZnIff = zHXKq7().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        zHXKq7().getRechargeItemTapActionResMap().put(Long.valueOf(cJROrderedCartZnIff.getId()), response);
        bundleES7gMnr.putSerializable(SFMiYa.EXTRA_INTENT_RECHARGE_ITEM, cJROrderedCartZnIff);
        Gyx10a gyx10aRVUZ0kT = rVUZ0kT();
        if (string == null) {
            string = "";
        }
        gyx10aRVUZ0kT.asrpyB(string, false, bundleES7gMnr);
        Unit unit = Unit.INSTANCE;
    }

    public void bnJzqfq(boolean show) {
        rVUZ0kT().qTUhfZ(show);
    }

    public final long cHqesYC() {
        return Calendar.getInstance().getTimeInMillis() - this.startTime.getTimeInMillis();
    }

    /* JADX INFO: renamed from: dtqdTx, reason: from getter */
    public final double getRetryCount() {
        return this.retryCount;
    }

    public final void eLTtT(CJROrderSummary orderSummary) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        if (!isAdded() || getContext() == null) {
            return;
        }
        CJROrderedCart cJROrderedCartZnIff = zHXKq7().znIff();
        CJROrderSummaryAction tapAction = cJROrderedCartZnIff != null ? cJROrderedCartZnIff.getTapAction() : null;
        if (tapAction == null || !zHXKq7().wtGiK9b()) {
            xUx1Ru(orderSummary, !zHXKq7().wtGiK9b());
            return;
        }
        try {
            CJRRechargeUtilities.INSTANCE.debugLog("Post: Order Success item - requested for tap-action");
            lm.LNd998w.MY3jR mY3jR = p360lm.LNd998w.xnFvJEz;
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            p360lm.LNd998w lNd998wZDWsfFRp = mY3jR.zDWsfFRp(context, zHXKq7().getIsFromPostPaymentScreen(), zHXKq7().getScreenName());
            if (zHXKq7().wtGiK9b()) {
                lm.W7Cnq5.MY3jR mY3jR2 = p360lm.W7Cnq5.eszJ2B0a;
                long mOrderCategoryId = zHXKq7().getMOrderCategoryId();
                String itemStatus = cJROrderedCartZnIff.getItemStatus();
                Intrinsics.checkNotNullExpressionValue(itemStatus, "getItemStatus(...)");
                lNd998wZDWsfFRp.rtsRj(mY3jR2.rJCQt16(1, mOrderCategoryId, itemStatus));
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
            p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.oyaOvpOs(getTag());
            }
            lNd998wZDWsfFRp.zPJpxWz("tap_action", tapAction, aAnYcstRtsRj, new Bv3FS(cJROrderedCartZnIff, orderSummary));
        } catch (Exception unused) {
            CJRRechargeUtilities.INSTANCE.debugLog("Post: Payment Success Screen: Tap Action Error - Must Provide Default Local TapAction Response");
            zHXKq7().getRechargeItemTapActionResMap().remove(Long.valueOf(cJROrderedCartZnIff.getId()));
            xUx1Ru(orderSummary, !zHXKq7().wtGiK9b());
        }
    }

    public final void eeNMl(String publisherName) {
        if (zHXKq7().getIsFromPostPaymentScreen() || GTMLoader.eszJ2B0a.k85yoboL()) {
            try {
                Kl.MY3jR mY3jR = new Kl.MY3jR(publisherName);
                mY3jR.aXYSYCVY(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_WIDGET_REFRESH.INSTANCE, null, null, null, null, null, 62, null));
                mY3jR.zDWsfFRp();
            } catch (Throwable unused) {
            }
        }
    }

    public final void egPsQi(CJROrderSummary orderSummary) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        if (2 != orderSummary.getOrderStatus()) {
            ujRx4Hw0(orderSummary, !zHXKq7().wtGiK9b());
            return;
        }
        if (zHXKq7().kHUok5hr().size() != 1) {
            if (this.processingLayout != null && !zHXKq7().getAllSuccess()) {
                CJRProcessingOrderSummaryLayout cJRProcessingOrderSummaryLayout = this.processingLayout;
                Intrinsics.checkNotNull(cJRProcessingOrderSummaryLayout);
                cJRProcessingOrderSummaryLayout.yxejkub(orderSummary, new HicDZW(orderSummary));
                return;
            } else {
                CJRRechargeUtilities.INSTANCE.debugLog("History: Multi-item all pending");
                if (getContext() != null) {
                    eLTtT(orderSummary);
                    return;
                }
                return;
            }
        }
        CJROrderedCart cJROrderedCartZnIff = zHXKq7().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        if (cJROrderedCartZnIff.getTapAction() == null) {
            ujRx4Hw0(orderSummary, !zHXKq7().wtGiK9b());
            return;
        }
        try {
            CJRRechargeUtilities.INSTANCE.debugLog("Order Pending item - requested for tap-action");
            lm.LNd998w.MY3jR mY3jR = p360lm.LNd998w.xnFvJEz;
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            p360lm.LNd998w lNd998wZDWsfFRp = mY3jR.zDWsfFRp(context, zHXKq7().getIsFromPostPaymentScreen(), zHXKq7().getScreenName());
            if (zHXKq7().wtGiK9b()) {
                lm.W7Cnq5.MY3jR mY3jR2 = p360lm.W7Cnq5.eszJ2B0a;
                long mOrderCategoryId = zHXKq7().getMOrderCategoryId();
                String itemStatus = cJROrderedCartZnIff.getItemStatus();
                Intrinsics.checkNotNullExpressionValue(itemStatus, "getItemStatus(...)");
                lNd998wZDWsfFRp.rtsRj(mY3jR2.rJCQt16(1, mOrderCategoryId, itemStatus));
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
            p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.oyaOvpOs(getTag());
            }
            CJROrderSummaryAction tapAction = cJROrderedCartZnIff.getTapAction();
            Intrinsics.checkNotNullExpressionValue(tapAction, "getTapAction(...)");
            lNd998wZDWsfFRp.zPJpxWz("tap_action", tapAction, aAnYcstRtsRj, new GU39Hcg(cJROrderedCartZnIff, orderSummary));
        } catch (Exception unused) {
            if (!isAdded() || getContext() == null) {
                return;
            }
            zHXKq7().getRechargeItemTapActionResMap().remove(Long.valueOf(cJROrderedCartZnIff.getId()));
            ujRx4Hw0(orderSummary, !zHXKq7().wtGiK9b());
        }
    }

    public final void hKDYFgjB(p298jm.Lx1jI lx1jI) {
        Intrinsics.checkNotNullParameter(lx1jI, "<set-?>");
        this.orderSummaryRequestListener = lx1jI;
    }

    public final void hTBFqFPh(double d10) {
        this.retryCount = d10;
    }

    public final void iQdQxA(CJROrderSummary orderSummary) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        if (2 != orderSummary.getOrderStatus()) {
            ii763sXT(orderSummary, !zHXKq7().wtGiK9b());
            return;
        }
        if (zHXKq7().kHUok5hr().size() != 1) {
            if (this.processingLayout != null && !zHXKq7().getAllSuccess() && !zHXKq7().eGN7m5()) {
                CJRProcessingOrderSummaryLayout cJRProcessingOrderSummaryLayout = this.processingLayout;
                Intrinsics.checkNotNull(cJRProcessingOrderSummaryLayout);
                cJRProcessingOrderSummaryLayout.q1ORKN(orderSummary, new RFQ3AA8(orderSummary));
                return;
            } else {
                CJRRechargeUtilities.INSTANCE.debugLog("History: Multi-item all failed");
                if (getContext() != null) {
                    eLTtT(orderSummary);
                    return;
                }
                return;
            }
        }
        CJROrderedCart cJROrderedCartZnIff = zHXKq7().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        if (cJROrderedCartZnIff.getTapAction() == null) {
            ii763sXT(orderSummary, !zHXKq7().wtGiK9b());
            return;
        }
        try {
            CJRRechargeUtilities.INSTANCE.debugLog("Order Failed item - requested for tap-action");
            lm.LNd998w.MY3jR mY3jR = p360lm.LNd998w.xnFvJEz;
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            p360lm.LNd998w lNd998wZDWsfFRp = mY3jR.zDWsfFRp(context, zHXKq7().getIsFromPostPaymentScreen(), zHXKq7().getScreenName());
            if (zHXKq7().wtGiK9b()) {
                lm.W7Cnq5.MY3jR mY3jR2 = p360lm.W7Cnq5.eszJ2B0a;
                long mOrderCategoryId = zHXKq7().getMOrderCategoryId();
                String itemStatus = cJROrderedCartZnIff.getItemStatus();
                Intrinsics.checkNotNullExpressionValue(itemStatus, "getItemStatus(...)");
                lNd998wZDWsfFRp.rtsRj(mY3jR2.rJCQt16(1, mOrderCategoryId, itemStatus));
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
            p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.oyaOvpOs(getTag());
            }
            CJROrderSummaryAction tapAction = cJROrderedCartZnIff.getTapAction();
            Intrinsics.checkNotNullExpressionValue(tapAction, "getTapAction(...)");
            lNd998wZDWsfFRp.zPJpxWz("tap_action", tapAction, aAnYcstRtsRj, new AAnYcst(cJROrderedCartZnIff, orderSummary));
        } catch (Exception unused) {
            if (!isAdded() || getContext() == null) {
                return;
            }
            zHXKq7().getRechargeItemTapActionResMap().remove(Long.valueOf(cJROrderedCartZnIff.getId()));
            ii763sXT(orderSummary, !zHXKq7().wtGiK9b());
        }
    }

    public final void ii763sXT(CJROrderSummary orderSummary, boolean handledTapAction) {
        CJROrderSummary cJROrderSummary;
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        CJROrderedCart cJROrderedCartZnIff = zHXKq7().znIff();
        if (handledTapAction) {
            CJRProcessingOrderSummaryLayout cJRProcessingOrderSummaryLayout = this.processingLayout;
            if (cJRProcessingOrderSummaryLayout != null) {
                cJRProcessingOrderSummaryLayout.q1ORKN(orderSummary, new LNd998w(orderSummary, cJROrderedCartZnIff));
                return;
            }
            bnJzqfq(false);
            CJRRechargeUtilities.INSTANCE.debugLog("History: Payment Failed item");
            if (getContext() != null) {
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                FrameLayout frameLayoutOTNo2 = oTNo2();
                CJROrderSummary cJROrderSummaryPLwVUFgf = pLwVUFgf();
                HashMap rechargeItemTapActionResMap = zHXKq7().getRechargeItemTapActionResMap();
                Intrinsics.checkNotNull(cJROrderedCartZnIff);
                bPMWP(context, frameLayoutOTNo2, cJROrderSummaryPLwVUFgf, (CJROSActionResponseV2) rechargeItemTapActionResMap.get(Long.valueOf(cJROrderedCartZnIff.getId())), rVUZ0kT(), this);
                return;
            }
            return;
        }
        try {
            CJRRechargeUtilities.INSTANCE.debugLog("Requested for default Failed tap-action");
            p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
            p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.q1ORKN("UNDEFINED");
            }
            p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.zPJpxWz("OS_TAP_ACTION");
            }
            p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.oyaOvpOs(getTag());
            }
            lm.W7Cnq5.MY3jR mY3jR = p360lm.W7Cnq5.eszJ2B0a;
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            cJROrderSummary = orderSummary;
            try {
                lm.W7Cnq5.MY3jR.yxejkub(mY3jR, "tap_action_static", context2, cJROrderSummary, zHXKq7().getIsFromPostPaymentScreen(), new N1vNRFSd(cJROrderedCartZnIff, orderSummary), aAnYcstRtsRj, zHXKq7().getScreenName(), null, 128, null);
            } catch (Exception unused) {
                CJRRechargeUtilities.INSTANCE.debugLog("Payment Failed Screen - Must Provide Default Local TapAction Response");
                if (!isAdded() || getContext() == null) {
                    return;
                }
                HashMap rechargeItemTapActionResMap2 = zHXKq7().getRechargeItemTapActionResMap();
                Intrinsics.checkNotNull(cJROrderedCartZnIff);
                rechargeItemTapActionResMap2.remove(Long.valueOf(cJROrderedCartZnIff.getId()));
                ii763sXT(cJROrderSummary, true);
            }
        } catch (Exception unused2) {
            cJROrderSummary = orderSummary;
        }
    }

    public final p298jm.Lx1jI k5jtefQd() {
        p298jm.Lx1jI lx1jI = this.orderSummaryRequestListener;
        if (lx1jI != null) {
            return lx1jI;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orderSummaryRequestListener");
        return null;
    }

    public CJRProcessingOrderSummaryLayout l67YuttP(Context context, ViewGroup rootLayout, CJRRechargeCart cart, p298jm.Lx1jI onSummaryRequired, View.OnClickListener clickListener, Gyx10a rechargeOrderSummaryInteractionListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        return Intrinsics.areEqual(zHXKq7().rD35B(), CJRProcessingOrderSummaryLayoutV8.class.getName()) ? new CJRProcessingOrderSummaryLayoutV8(context, rootLayout, cart, onSummaryRequired, clickListener, rVUZ0kT(), zHXKq7()) : new CJRProcessingOrderSummaryLayout(context, rootLayout, cart, onSummaryRequired, clickListener, rVUZ0kT(), zHXKq7());
    }

    public final void l9JoL(boolean z10) {
        this.rechargeProcessing = z10;
    }

    public final void o5jRF(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.parentContainer = frameLayout;
    }

    public final FrameLayout oTNo2() {
        FrameLayout frameLayout = this.parentContainer;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parentContainer");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws Exception {
        super.onActivityCreated(savedInstanceState);
        if (!(getContext() instanceof Gyx10a)) {
            throw new Exception("Context must implement " + Gyx10a.class.getName());
        }
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.RechargeOrderSummaryInteractionListener");
        r3XKhbvb((Gyx10a) context);
        if (!(getContext() instanceof p298jm.Lx1jI)) {
            throw new Exception("Context must implement " + p298jm.Lx1jI.class.getName());
        }
        Object context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.listener.IJROrderSummaryRequired");
        hKDYFgjB((p298jm.Lx1jI) context2);
        yx4qN1St(rVUZ0kT().baBvqf());
        tGEOvI2(zHXKq7().getOrderSummary());
        if (savedInstanceState != null) {
            bnJzqfq(true);
            this.retryCount = savedInstanceState.getDouble("retryCount", 1.0d);
            this.rechargeProcessing = savedInstanceState.getBoolean("rechargeProcessing", this.rechargeProcessing);
            Serializable serializable = savedInstanceState.getSerializable("startTime");
            Calendar calendar = serializable instanceof Calendar ? (Calendar) serializable : null;
            if (calendar == null) {
                calendar = Calendar.getInstance();
                Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
            }
            this.startTime = calendar;
        }
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        this.waitTime = gTMLoader.qCP0O();
        this.maxPendingProcessingTime = gTMLoader.gbFHS2();
        this.maxPendingProcessingRetryCount = gTMLoader.oFBLnx7() + 1;
        if (zHXKq7().wtGiK9b()) {
            b2Rm3GCi();
        }
        qCGxj(cHqesYC() <= this.waitTime && zHXKq7().getIsFromPostPaymentScreen());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(final View v10) {
        CJROrderedCart cJROrderedCart;
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        CJROrderedCart cJROrderedCart2;
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes2;
        int i10;
        Intrinsics.checkNotNullParameter(v10, "v");
        int id2 = v10.getId();
        if (id2 == VVpVRy.txt_help || id2 == (i10 = VVpVRy.need_help) || id2 == net.one97.paytm.recharge.Bv3FS.ic_help || id2 == i10) {
            v10.setEnabled(false);
            v10.postDelayed(new Runnable() { // from class: hm.AliKj1I
                @Override // java.lang.Runnable
                public final void run() {
                    I1KGSb0S.bbm3Ae8Q(v10);
                }
            }, 200L);
            ArrayList<CJROrderedCart> orderedCartList = pLwVUFgf().getOrderedCartList();
            String operatorName = null;
            if (StringsKt.equals((orderedCartList == null || (cJROrderedCart2 = orderedCartList.get(0)) == null || (productDetail2 = cJROrderedCart2.getProductDetail()) == null || (attributes2 = productDetail2.getAttributes()) == null) ? null : attributes2.getService(), SFMiYa.URL_TYPE_METRO, true)) {
                ArrayList<CJROrderedCart> orderedCartList2 = pLwVUFgf().getOrderedCartList();
                if (orderedCartList2 != null && (cJROrderedCart = orderedCartList2.get(0)) != null && (productDetail = cJROrderedCart.getProductDetail()) != null && (attributes = productDetail.getAttributes()) != null) {
                    operatorName = attributes.getOperatorName();
                }
                operatorName = "operator_name = " + operatorName;
            }
            jm.Bv3FS.MY3jR.eszJ2B0a(zHXKq7(), "help_clicked", operatorName, null, null, 12, null);
            O5Z56VT6 mNeedHelpDialog = getMNeedHelpDialog();
            if (mNeedHelpDialog != null) {
                mNeedHelpDialog.zECWbFJ(false);
            }
            ArrayList<CJROrderedCart> orderedCartList3 = pLwVUFgf().getOrderedCartList();
            Intrinsics.checkNotNull(orderedCartList3);
            CJROrderedCart cJROrderedCart3 = orderedCartList3.get(0);
            Intrinsics.checkNotNullExpressionValue(cJROrderedCart3, "get(...)");
            mpAwBV(cJROrderedCart3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.fragment_pre_success_recharge_order_summary, container, false);
    }

    @Override // p237hm.AAnYcst, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putSerializable("startTime", this.startTime);
        outState.putDouble("retryCount", this.retryCount);
        outState.putBoolean("rechargeProcessing", this.rechargeProcessing);
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(VVpVRy.parent_container);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        o5jRF((FrameLayout) viewFindViewById);
    }

    public void qCGxj(boolean startPaymentProcessing) {
        if (startPaymentProcessing) {
            bnJzqfq(false);
            if (!p497q7.Lx1jI.eGN7m5(getContext())) {
                zigsCJW(this);
                return;
            }
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            cJRRechargeUtilities.debugLog("Post: Payment Processing");
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            FrameLayout frameLayoutOTNo2 = oTNo2();
            Bundle arguments = getArguments();
            this.processingLayout = l67YuttP(context, frameLayoutOTNo2, (CJRRechargeCart) (arguments != null ? arguments.getSerializable(SFMiYa.INTENT_CART) : null), this, this, rVUZ0kT());
            long jY2LsG = y2LsG();
            cJRRechargeUtilities.debugLog("Post: All Order Pending : exponentialBackOff:" + jY2LsG);
            if (getMOrderSummary() == null) {
                View view = getView();
                if (view != null) {
                    view.postDelayed(new Runnable() { // from class: hm.AfGFIA
                        @Override // java.lang.Runnable
                        public final void run() {
                            I1KGSb0S.jMuFaJ(this.njNibPNp);
                        }
                    }, jY2LsG);
                    return;
                }
                return;
            }
            View view2 = getView();
            if (view2 != null) {
                view2.postDelayed(new Runnable() { // from class: hm.RNKsLmd
                    @Override // java.lang.Runnable
                    public final void run() {
                        I1KGSb0S.lJbmTkk(this.njNibPNp);
                    }
                }, jY2LsG);
                return;
            }
            return;
        }
        if (getMOrderSummary() == null) {
            if (p497q7.Lx1jI.eGN7m5(getContext())) {
                qCGxj(true);
                return;
            } else {
                zigsCJW(this);
                return;
            }
        }
        yuVF0a();
        if (4 == pLwVUFgf().getOrderStatus() || 8 == pLwVUFgf().getOrderStatus() || (zHXKq7().kHUok5hr().size() == 1 && zHXKq7().getAllFailed())) {
            if (getContext() == null) {
                return;
            }
            iQdQxA(pLwVUFgf());
        } else if (2 != pLwVUFgf().getOrderStatus()) {
            if (getContext() == null) {
                return;
            }
            egPsQi(pLwVUFgf());
        } else if (zHXKq7().kHUok5hr().size() != 1 || !zHXKq7().getAllPending()) {
            CJRRechargeUtilities.INSTANCE.debugLog("History: Multi-item, Success default handling");
            eLTtT(pLwVUFgf());
        } else {
            if (getContext() == null) {
                return;
            }
            egPsQi(pLwVUFgf());
        }
    }

    public final void r3XKhbvb(Gyx10a gyx10a) {
        Intrinsics.checkNotNullParameter(gyx10a, "<set-?>");
        this.orderSummaryListener = gyx10a;
    }

    public final Gyx10a rVUZ0kT() {
        Gyx10a gyx10a = this.orderSummaryListener;
        if (gyx10a != null) {
            return gyx10a;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orderSummaryListener");
        return null;
    }

    public final void ujRx4Hw0(CJROrderSummary orderSummary, boolean handledTapAction) {
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        CJROrderedCart cJROrderedCartZnIff = zHXKq7().znIff();
        if (handledTapAction) {
            CJRProcessingOrderSummaryLayout cJRProcessingOrderSummaryLayout = this.processingLayout;
            if (cJRProcessingOrderSummaryLayout != null) {
                cJRProcessingOrderSummaryLayout.yxejkub(orderSummary, new XbU7b(orderSummary, cJROrderedCartZnIff));
                return;
            }
            bnJzqfq(false);
            CJRRechargeUtilities.INSTANCE.debugLog("History: Payment Pending item");
            if (getContext() != null) {
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                FrameLayout frameLayoutOTNo2 = oTNo2();
                HashMap rechargeItemTapActionResMap = zHXKq7().getRechargeItemTapActionResMap();
                Intrinsics.checkNotNull(cJROrderedCartZnIff);
                verQq(context, frameLayoutOTNo2, orderSummary, (CJROSActionResponseV2) rechargeItemTapActionResMap.get(Long.valueOf(cJROrderedCartZnIff.getId())), rVUZ0kT(), this);
                CJROrderSummaryProductDetail productDetail = cJROrderedCartZnIff.getProductDetail();
                eeNMl((productDetail == null || (attributes = productDetail.getAttributes()) == null) ? null : attributes.getService());
                return;
            }
            return;
        }
        CJROrderSummary cJROrderSummary = orderSummary;
        try {
            CJRRechargeUtilities.INSTANCE.debugLog("Requested for default Pending tap-action");
            p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
            p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.q1ORKN("UNDEFINED");
            }
            p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.zPJpxWz("OS_TAP_ACTION");
            }
            p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.oyaOvpOs(getTag());
            }
            lm.W7Cnq5.MY3jR mY3jR = p360lm.W7Cnq5.eszJ2B0a;
            try {
                Context context2 = getContext();
                Intrinsics.checkNotNull(context2);
                lm.W7Cnq5.MY3jR.yxejkub(mY3jR, "tap_action_static", context2, cJROrderSummary, zHXKq7().getIsFromPostPaymentScreen(), new W7Cnq5(cJROrderedCartZnIff, cJROrderSummary), aAnYcstRtsRj, zHXKq7().getScreenName(), null, 128, null);
            } catch (Exception unused) {
                cJROrderSummary = cJROrderSummary;
                CJRRechargeUtilities.INSTANCE.debugLog("Post: Payment Pending Screen - Must Provide Default Local TapAction Response");
                if (!isAdded() || getContext() == null) {
                    return;
                }
                HashMap rechargeItemTapActionResMap2 = zHXKq7().getRechargeItemTapActionResMap();
                Intrinsics.checkNotNull(cJROrderedCartZnIff);
                rechargeItemTapActionResMap2.remove(Long.valueOf(cJROrderedCartZnIff.getId()));
                ujRx4Hw0(cJROrderSummary, true);
            }
        } catch (Exception unused2) {
        }
    }

    public void verQq(Context context, ViewGroup rootLayout, CJROrderSummary orderSummary, CJROSActionResponseV2 actionResponse, Gyx10a rechargeOrderSummaryInteractionListener, View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Bundle bundleFDw2PHn = zHXKq7().fDw2PHn();
        String string = bundleFDw2PHn.getString("recharge.component.name");
        int i10 = bundleFDw2PHn.getInt("recharge.layout.id");
        if (!zHXKq7().wtGiK9b()) {
            new CJRPendingOrderSummary(context, rootLayout, orderSummary, actionResponse, rVUZ0kT(), clickListener, i10, zHXKq7());
            return;
        }
        CJROrderedCart cJROrderedCartZnIff = zHXKq7().znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        zHXKq7().getRechargeItemTapActionResMap().put(Long.valueOf(cJROrderedCartZnIff.getId()), actionResponse);
        bundleFDw2PHn.putSerializable(SFMiYa.EXTRA_INTENT_RECHARGE_ITEM, cJROrderedCartZnIff);
        Gyx10a gyx10aRVUZ0kT = rVUZ0kT();
        if (string == null) {
            string = "";
        }
        gyx10aRVUZ0kT.asrpyB(string, false, bundleFDw2PHn);
        Unit unit = Unit.INSTANCE;
    }

    @Override // p298jm.Lx1jI
    public void vtWRdB6(final CJROrderSummary orderSummary) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        tGEOvI2(orderSummary);
        yuVF0a();
        long jCHqesYC = cHqesYC();
        if ((2 == orderSummary.getOrderStatus() && !this.rechargeProcessing) || zHXKq7().getAllSuccess()) {
            if (jCHqesYC <= this.waitTime) {
                View view = getView();
                if (view != null) {
                    view.postDelayed(new Runnable() { // from class: hm.GMtmhHQ
                        @Override // java.lang.Runnable
                        public final void run() {
                            I1KGSb0S.zqnm7T(this.njNibPNp, orderSummary);
                        }
                    }, this.waitTime - jCHqesYC);
                    return;
                }
                return;
            }
            if (this.rechargeProcessing) {
                p237hm.AAnYcst.oXxpXY(this, orderSummary, null, 2, null);
                eLTtT(orderSummary);
                return;
            }
            CJRRechargeUtilities.INSTANCE.debugLog("Post: Order Processing");
            CJRProcessingOrderSummaryLayout cJRProcessingOrderSummaryLayout = this.processingLayout;
            if (cJRProcessingOrderSummaryLayout != null) {
                cJRProcessingOrderSummaryLayout.mTWLV(orderSummary);
            }
            this.startTime = Calendar.getInstance();
            this.rechargeProcessing = true;
            View view2 = getView();
            if (view2 != null) {
                view2.postDelayed(new Runnable() { // from class: hm.ItX6BnZf
                    @Override // java.lang.Runnable
                    public final void run() {
                        I1KGSb0S.nixfT0(this.njNibPNp, orderSummary);
                    }
                }, this.waitTime + ((long) 2));
                return;
            }
            return;
        }
        if (4 == orderSummary.getOrderStatus() || 8 == pLwVUFgf().getOrderStatus() || zHXKq7().getAllFailed() || !(zHXKq7().kHUok5hr().size() <= 1 || zHXKq7().eGN7m5() || zHXKq7().kwniG())) {
            if (jCHqesYC > this.waitTime) {
                p237hm.AAnYcst.oXxpXY(this, orderSummary, null, 2, null);
                iQdQxA(orderSummary);
                return;
            } else {
                View view3 = getView();
                if (view3 != null) {
                    view3.postDelayed(new Runnable() { // from class: hm.ZKBAd
                        @Override // java.lang.Runnable
                        public final void run() {
                            I1KGSb0S.gPR8wSDL(this.njNibPNp, orderSummary);
                        }
                    }, this.waitTime - jCHqesYC);
                    return;
                }
                return;
            }
        }
        if (1 != orderSummary.getOrderStatus() && !zHXKq7().getAllPending() && (zHXKq7().kHUok5hr().size() <= 1 || !zHXKq7().eGN7m5())) {
            if (jCHqesYC > this.waitTime) {
                p237hm.AAnYcst.oXxpXY(this, orderSummary, null, 2, null);
                eLTtT(orderSummary);
                return;
            } else {
                View view4 = getView();
                if (view4 != null) {
                    view4.postDelayed(new Runnable() { // from class: hm.Qq2TyU2J
                        @Override // java.lang.Runnable
                        public final void run() {
                            I1KGSb0S.aIDER(this.njNibPNp, orderSummary);
                        }
                    }, this.waitTime - jCHqesYC);
                    return;
                }
                return;
            }
        }
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        cJRRechargeUtilities.debugLog("Post: All Order Pending : TimeElapsed:" + jCHqesYC);
        if (jCHqesYC > this.maxPendingProcessingTime && this.retryCount > this.maxPendingProcessingRetryCount) {
            p237hm.AAnYcst.oXxpXY(this, orderSummary, null, 2, null);
            egPsQi(orderSummary);
            return;
        }
        if (1 == orderSummary.getOrderStatus()) {
            cJRRechargeUtilities.debugLog("Post: Payment Pending");
        } else {
            cJRRechargeUtilities.debugLog("Post: All Order Pending");
        }
        long jY2LsG = y2LsG();
        cJRRechargeUtilities.debugLog("Post: All Order Pending : exponentialBackOff:" + jY2LsG);
        View view5 = getView();
        if (view5 != null) {
            view5.postDelayed(new Runnable() { // from class: hm.EY5bX
                @Override // java.lang.Runnable
                public final void run() {
                    I1KGSb0S.kNsovV(this.njNibPNp);
                }
            }, jY2LsG);
        }
    }

    /* JADX INFO: renamed from: wfoNLtWI, reason: from getter */
    public final long getWaitTime() {
        return this.waitTime;
    }

    @Override // p298jm.Lx1jI
    public void x7Pg0Y() {
        k5jtefQd().x7Pg0Y();
    }

    public final void xUx1Ru(CJROrderSummary orderSummary, boolean handledTapAction) {
        CJROrderSummary cJROrderSummary;
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        CJROrderedCart cJROrderedCartZnIff = zHXKq7().znIff();
        if (handledTapAction) {
            bnJzqfq(false);
            if (zHXKq7().kHUok5hr().size() != 1) {
                if (!Intrinsics.areEqual("7", cJROrderedCartZnIff != null ? cJROrderedCartZnIff.getItemStatus() : null)) {
                    if (getContext() != null) {
                        k5jtefQd().x7Pg0Y();
                        return;
                    }
                    return;
                }
            }
            CJRProcessingOrderSummaryLayout cJRProcessingOrderSummaryLayout = this.processingLayout;
            if (cJRProcessingOrderSummaryLayout != null) {
                cJRProcessingOrderSummaryLayout.rJCQt16(orderSummary, new JQAVH());
                return;
            } else {
                if (getContext() != null) {
                    k5jtefQd().x7Pg0Y();
                    return;
                }
                return;
            }
        }
        try {
            CJRRechargeUtilities.INSTANCE.debugLog("Requested for default Success tap-action");
            p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
            p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.q1ORKN("UNDEFINED");
            }
            p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.zPJpxWz("OS_TAP_ACTION");
            }
            p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i3 != null) {
                lNd998wRjljd6i3.oyaOvpOs(getTag());
            }
            lm.W7Cnq5.MY3jR mY3jR = p360lm.W7Cnq5.eszJ2B0a;
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            cJROrderSummary = orderSummary;
            try {
                lm.W7Cnq5.MY3jR.yxejkub(mY3jR, "tap_action_static", context, cJROrderSummary, zHXKq7().getIsFromPostPaymentScreen(), new Lx1jI(cJROrderedCartZnIff, orderSummary), aAnYcstRtsRj, zHXKq7().getScreenName(), null, 128, null);
            } catch (Exception unused) {
                CJRRechargeUtilities.INSTANCE.debugLog("Payment Success Screen - Must Provide Default Local TapAction Response");
                if (!isAdded() || getContext() == null) {
                    return;
                }
                HashMap rechargeItemTapActionResMap = zHXKq7().getRechargeItemTapActionResMap();
                Intrinsics.checkNotNull(cJROrderedCartZnIff);
                rechargeItemTapActionResMap.remove(Long.valueOf(cJROrderedCartZnIff.getId()));
                xUx1Ru(cJROrderSummary, true);
            }
        } catch (Exception unused2) {
            cJROrderSummary = orderSummary;
        }
    }

    public final long y2LsG() {
        double d10 = this.retryCount;
        this.retryCount = 1.0d + d10;
        return ((long) Math.pow(2.0d, d10)) * ((long) 1000);
    }

    public final void yuVF0a() {
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderSummary mOrderSummary = getMOrderSummary();
        if (mOrderSummary == null || (orderedCartList = mOrderSummary.getOrderedCartList()) == null) {
            return;
        }
        for (CJROrderedCart cJROrderedCart : orderedCartList) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelZHXKq7 = zHXKq7();
            Intrinsics.checkNotNull(cJROrderedCart);
            String strYxejkub = cJROrderSummaryViewModelZHXKq7.yxejkub(cJROrderedCart);
            if (!TextUtils.isEmpty(strYxejkub)) {
                try {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context = getContext();
                    Intrinsics.checkNotNull(context);
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), strYxejkub, null, 2, null);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public final void yx4qN1St(CJROrderSummaryViewModel cJROrderSummaryViewModel) {
        Intrinsics.checkNotNullParameter(cJROrderSummaryViewModel, "<set-?>");
        this.viewModel = cJROrderSummaryViewModel;
    }

    public final CJROrderSummaryViewModel zHXKq7() {
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.viewModel;
        if (cJROrderSummaryViewModel != null) {
            return cJROrderSummaryViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void zLvhw(Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "<set-?>");
        this.startTime = calendar;
    }

    @Override // p298jm.Lx1jI
    public void zigsCJW(p298jm.Lx1jI onSummaryListener) {
        Intrinsics.checkNotNullParameter(onSummaryListener, "onSummaryListener");
        if (isAdded()) {
            k5jtefQd().zigsCJW(onSummaryListener);
        }
    }
}
