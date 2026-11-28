package Pe;

import Io.MandateItem;
import Vn.Eu8HaRy;
import Vn.GlDZha1l;
import Vn.PYiNAdIe;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestAnalyticsVM;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestVM;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.upi.common.util.UpiWebViewActivity;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.mandate.confirmation.activity.MandateConfirmationDetailActivity;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 v2\u00020\u0001:\u0001wB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0015J\u001f\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010 J+\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\"0!j\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\"`#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u000eH\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010\u0003J\u0017\u0010+\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000eH\u0002¢\u0006\u0004\b1\u0010\u0003J\u0017\u00103\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u001dH\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000eH\u0002¢\u0006\u0004\b5\u0010\u0003J\u000f\u00107\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b9\u0010\u0015J\u0017\u0010:\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b:\u0010\u0015J\u0019\u0010<\u001a\u00020\u000e2\b\b\u0002\u0010;\u001a\u00020)H\u0002¢\u0006\u0004\b<\u0010,J\u000f\u0010=\u001a\u00020\u000eH\u0002¢\u0006\u0004\b=\u0010\u0003J\u0019\u0010>\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b>\u0010\u0015J\u000f\u0010?\u001a\u00020)H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u001dH\u0002¢\u0006\u0004\bB\u00104J\u000f\u0010C\u001a\u00020\u000eH\u0002¢\u0006\u0004\bC\u0010\u0003R\u0018\u0010F\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010ER\u0016\u0010K\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010ER\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010V\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010^\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010b\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010JR\u0016\u0010f\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010JR\u0016\u0010h\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010JR\u0014\u0010j\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\bi\u0010ER\u0014\u0010l\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\bk\u0010ER\u0014\u0010n\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\bm\u0010ER#\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010p0o8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t¨\u0006x"}, d2 = {"LPe/ItX6BnZf;", "LQe/XbU7b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initViews", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "upiPendingRequestModel", "zY0gbzI", "(Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;)V", "kHUok5hr", "onResume", "lfkSI", "pWVfDNv", "d3penA", "onDetach", "k3b39g5", "", "reason", "iKLSkMU1", "(Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "dxmdhl6", "()Ljava/util/HashMap;", "wfoNLtWI", "o5jRF", "eeNMl", "", "success", "r3XKhbvb", "(Z)V", "", "size", "hKDYFgjB", "(I)V", "dtqdTx", "flowName", "l67YuttP", "(Ljava/lang/String;)V", "l9JoL", "LOe/GU39Hcg;", "zHXKq7", "()LOe/GU39Hcg;", "hTBFqFPh", "zLvhw", "show", "bnJzqfq", "qCGxj", "yx4qN1St", "bbm3Ae8Q", "()Z", "sTxnId", "yuVF0a", "nixfT0", "vskcqLTQ", "Ljava/lang/String;", "rrn", "pz7TsV", SDKConstants.KEY_UTM_SOURCE_MANDATE, "dNE3s", "Z", "navigatedToEAS", "i2VlO", "firstTimeLandedToRequestScreen", "zigsCJW", "pspName", "Lnet/one97/paytm/moneytransfer/databinding/Gyx10a;", "ca3iT", "Lnet/one97/paytm/moneytransfer/databinding/Gyx10a;", "binding", "bBHqyf", "LOe/GU39Hcg;", "receivedPaymentAdapter", "LPe/NUIvmoc;", "xnFvJEz", "LPe/NUIvmoc;", "reasonBottomSheet", "LPe/VI3TfJlk;", "cOkM2", "LPe/VI3TfJlk;", "blockUserInformationFragment", "LPe/N1vNRFSd;", "sRtu3PUY", "LPe/N1vNRFSd;", "actionsButtonSheetFragment", "ytgMq", "isRefreshBtnClicked", "lw3QOa", "isUserLandedOnPage", "qLTwSRg", "isStopRefresh", "kEFka3", "BLOCK_USER", "nhkrxQ", "DECLINE_REQUEST", "gzG2nSGx", "DEB_REASON", "Landroidx/lifecycle/RNKsLmd;", "Lnet/one97/paytm/upi/common/util/Qq2TyU2J$MY3jR;", "aunfN", "Lkotlin/Lazy;", "aDAs2Wj", "()Landroidx/lifecycle/RNKsLmd;", "onViewAllObserver", "lxTJQA", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ItX6BnZf extends Qe.XbU7b {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public Oe.GU39Hcg receivedPaymentAdapter;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public VI3TfJlk blockUserInformationFragment;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public net.one97.paytm.moneytransfer.databinding.Gyx10a binding;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean navigatedToEAS;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public boolean isUserLandedOnPage;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String utmSource;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean isStopRefresh;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Pe.N1vNRFSd actionsButtonSheetFragment;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String rrn;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public NUIvmoc reasonBottomSheet;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean isRefreshBtnClicked;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String pspName;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c7YX1WU9 = 8;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean firstTimeLandedToRequestScreen = true;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final String BLOCK_USER = "Block User";

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final String DECLINE_REQUEST = "Decline Request";

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final String DEB_REASON = " deb local check fail";

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final Lazy onViewAllObserver = LazyKt.lazy(new Function0() { // from class: Pe.IMpOqqn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ItX6BnZf.kNsovV(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Ge.AAnYcst.values().length];
            try {
                iArr[Ge.AAnYcst.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ge.AAnYcst.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Ge.AAnYcst.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Ge.AAnYcst.AUTHENTICATION_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Zj.RFQ3AA8 {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.model.transaction.QChIE25g aXYSYCVY;

        public LNd998w(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g) {
            this.aXYSYCVY = qChIE25g;
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            if (z10) {
                PaymentRequestVM.vY04b(ItX6BnZf.this.tGEOvI2(), this.aXYSYCVY, null, 2, null);
            }
        }
    }

    /* JADX INFO: renamed from: Pe.ItX6BnZf$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ItX6BnZf eszJ2B0a(String str, String str2) {
            ItX6BnZf itX6BnZf = new ItX6BnZf();
            Bundle bundle = new Bundle();
            bundle.putString("rrn", str);
            bundle.putString("utm_source", str2);
            itX6BnZf.setArguments(bundle);
            return itX6BnZf;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Zj.RFQ3AA8 {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.model.transaction.QChIE25g aXYSYCVY;

        public N1vNRFSd(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g) {
            this.aXYSYCVY = qChIE25g;
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            PaymentRequestVM paymentRequestVMZECWbFJ;
            if (!z10 || (paymentRequestVMZECWbFJ = ItX6BnZf.this.zECWbFJ()) == null) {
                return;
            }
            PaymentRequestVM.pYrsb(paymentRequestVMZECWbFJ, this.aXYSYCVY, null, 2, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public XbU7b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    private final androidx.lifecycle.RNKsLmd aDAs2Wj() {
        return (androidx.lifecycle.RNKsLmd) this.onViewAllObserver.getValue();
    }

    public static final void aIDER(ItX6BnZf itX6BnZf, net.one97.paytm.upi.common.util.Qq2TyU2J.MY3jR mY3jR) {
        if ((mY3jR != null ? mY3jR.eszJ2B0a() : null) != null && Intrinsics.areEqual(mY3jR.aXYSYCVY(), "PAY")) {
            itX6BnZf.zHXKq7().uTIfLNK0(mY3jR.eszJ2B0a());
            itX6BnZf.dtqdTx();
        }
    }

    public static final Unit b2Rm3GCi(ItX6BnZf itX6BnZf, Ge.MY3jR mY3jR) {
        String txnId;
        String payerPspName;
        String payerPspName2;
        String amount;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g;
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = itX6BnZf.lF33E();
        String str = "";
        if (paymentRequestAnalyticsVMLF33E != null) {
            if (mY3jR == null || (qChIE25g = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a()) == null || (amount = qChIE25g.getAmount()) == null) {
                amount = "";
            }
            paymentRequestAnalyticsVMLF33E.setTxnAmount(amount);
        }
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a = null;
        Ge.AAnYcst aAnYcstELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        int i10 = aAnYcstELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[aAnYcstELbhX59K.ordinal()];
        if (i10 == 1) {
            net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a2 = itX6BnZf.binding;
            if (gyx10a2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                gyx10a2 = null;
            }
            net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(gyx10a2.ytgMq);
            net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a3 = itX6BnZf.binding;
            if (gyx10a3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                gyx10a = gyx10a3;
            }
            LottieAnimationView upiProgressBar = gyx10a.ytgMq;
            Intrinsics.checkNotNullExpressionValue(upiProgressBar, "upiProgressBar");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(upiProgressBar);
        } else if (i10 == 2) {
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E2 = itX6BnZf.lF33E();
            if (paymentRequestAnalyticsVMLF33E2 != null) {
                net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a();
                if (qChIE25g2 != null && (payerPspName = qChIE25g2.getPayerPspName()) != null) {
                    str = payerPspName;
                }
                paymentRequestAnalyticsVMLF33E2.zY0gbzI(true, str);
            }
            p331ko.MY3jR mY3jR2 = p331ko.MY3jR.eszJ2B0a;
            net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a4 = itX6BnZf.binding;
            if (gyx10a4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                gyx10a = gyx10a4;
            }
            LottieAnimationView upiProgressBar2 = gyx10a.ytgMq;
            Intrinsics.checkNotNullExpressionValue(upiProgressBar2, "upiProgressBar");
            mY3jR2.eszJ2B0a(upiProgressBar2);
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g3 = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a();
            if (qChIE25g3 != null && (txnId = qChIE25g3.getTxnId()) != null) {
                itX6BnZf.yuVF0a(txnId);
            }
            itX6BnZf.yx4qN1St((net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a());
            itX6BnZf.zHXKq7().q1ORKN((net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a());
            itX6BnZf.dtqdTx();
        } else if (i10 == 4) {
            p331ko.MY3jR mY3jR3 = p331ko.MY3jR.eszJ2B0a;
            net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a5 = itX6BnZf.binding;
            if (gyx10a5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                gyx10a = gyx10a5;
            }
            LottieAnimationView upiProgressBar3 = gyx10a.ytgMq;
            Intrinsics.checkNotNullExpressionValue(upiProgressBar3, "upiProgressBar");
            mY3jR3.eszJ2B0a(upiProgressBar3);
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E3 = itX6BnZf.lF33E();
            if (paymentRequestAnalyticsVMLF33E3 != null) {
                net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g4 = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a();
                if (qChIE25g4 != null && (payerPspName2 = qChIE25g4.getPayerPspName()) != null) {
                    str = payerPspName2;
                }
                paymentRequestAnalyticsVMLF33E3.zY0gbzI(false, str);
            }
            itX6BnZf.l67YuttP("collect_decline");
        }
        return Unit.INSTANCE;
    }

    private final boolean bbm3Ae8Q() {
        FragmentManager supportFragmentManager;
        List listOG3PNj;
        FragmentManager supportFragmentManager2;
        List listOG3PNj2;
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (listOG3PNj = supportFragmentManager.oG3PNj()) == null || !(!listOG3PNj.isEmpty())) {
            return false;
        }
        FragmentActivity activity2 = getActivity();
        return ((activity2 == null || (supportFragmentManager2 = activity2.getSupportFragmentManager()) == null || (listOG3PNj2 = supportFragmentManager2.oG3PNj()) == null) ? null : (Fragment) CollectionsKt.last(listOG3PNj2)) instanceof ItX6BnZf;
    }

    private final void bnJzqfq(boolean show) {
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a = null;
        if (!show) {
            net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a2 = this.binding;
            if (gyx10a2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                gyx10a2 = null;
            }
            Group groupNoRequestFound = gyx10a2.xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(groupNoRequestFound, "groupNoRequestFound");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(groupNoRequestFound);
            net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a3 = this.binding;
            if (gyx10a3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                gyx10a = gyx10a3;
            }
            Group groupRequestFound = gyx10a.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(groupRequestFound, "groupRequestFound");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(groupRequestFound);
            return;
        }
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a4 = this.binding;
        if (gyx10a4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10a4 = null;
        }
        Group groupNoRequestFound2 = gyx10a4.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(groupNoRequestFound2, "groupNoRequestFound");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(groupNoRequestFound2);
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a5 = this.binding;
        if (gyx10a5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10a5 = null;
        }
        Group groupRequestFound2 = gyx10a5.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(groupRequestFound2, "groupRequestFound");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(groupRequestFound2);
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a6 = this.binding;
        if (gyx10a6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            gyx10a = gyx10a6;
        }
        View root = gyx10a.bBHqyf.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root);
    }

    private final void dtqdTx() {
        ArrayList arrayListZPJpxWz = zHXKq7().zPJpxWz();
        if (arrayListZPJpxWz != null && !arrayListZPJpxWz.isEmpty()) {
            bnJzqfq(false);
        } else {
            zHXKq7().mTWLV(new ArrayList());
            bnJzqfq(true);
        }
    }

    public static final void eLTtT(ItX6BnZf itX6BnZf, View view) {
        itX6BnZf.eeNMl();
    }

    public static final void egPsQi(ItX6BnZf itX6BnZf, View view) {
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = itX6BnZf.lF33E();
        if (paymentRequestAnalyticsVMLF33E != null) {
            paymentRequestAnalyticsVMLF33E.mdZSo();
        }
        Le.RFQ3AA8 rfq3aa8OBgel = itX6BnZf.oBgel();
        if (rfq3aa8OBgel != null) {
            rfq3aa8OBgel.zqwV0();
        }
    }

    public static final Unit gPR8wSDL(ItX6BnZf itX6BnZf, net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g) {
        PaymentRequestVM paymentRequestVMZECWbFJ = itX6BnZf.zECWbFJ();
        if (paymentRequestVMZECWbFJ == null) {
            return null;
        }
        PaymentRequestVM.pYrsb(paymentRequestVMZECWbFJ, qChIE25g, null, 2, null);
        return Unit.INSTANCE;
    }

    private final void hKDYFgjB(int size) {
        if (this.isUserLandedOnPage) {
            this.isUserLandedOnPage = false;
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
            if (paymentRequestAnalyticsVMLF33E != null) {
                paymentRequestAnalyticsVMLF33E.t6NhO2(String.valueOf(size));
            }
        }
    }

    public static final void iQdQxA(ItX6BnZf itX6BnZf, View view) {
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = itX6BnZf.lF33E();
        if (paymentRequestAnalyticsVMLF33E != null) {
            paymentRequestAnalyticsVMLF33E.pRC4y();
        }
        FragmentActivity activity = itX6BnZf.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final Unit ii763sXT(ItX6BnZf itX6BnZf, Ge.MY3jR mY3jR) {
        String payerPspName;
        String payerPspName2;
        String amount;
        String payeeVa;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2;
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = itX6BnZf.lF33E();
        String str = "";
        if (paymentRequestAnalyticsVMLF33E != null) {
            if (mY3jR == null || (qChIE25g2 = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a()) == null || (amount = qChIE25g2.getAmount()) == null) {
                amount = "";
            }
            paymentRequestAnalyticsVMLF33E.setTxnAmount(amount);
            if (mY3jR == null || (qChIE25g = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a()) == null || (payeeVa = qChIE25g.getPayeeVa()) == null) {
                payeeVa = "";
            }
            paymentRequestAnalyticsVMLF33E.setPayeeVPA(payeeVa);
        }
        Ge.AAnYcst aAnYcstELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        int i10 = aAnYcstELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[aAnYcstELbhX59K.ordinal()];
        if (i10 == 2) {
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E2 = itX6BnZf.lF33E();
            if (paymentRequestAnalyticsVMLF33E2 != null) {
                net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g3 = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a();
                if (qChIE25g3 != null && (payerPspName = qChIE25g3.getPayerPspName()) != null) {
                    str = payerPspName;
                }
                paymentRequestAnalyticsVMLF33E2.fxjjp3L(true, str);
            }
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g4 = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a();
            if (qChIE25g4 != null) {
                itX6BnZf.zLvhw(qChIE25g4);
                itX6BnZf.zHXKq7().qLLw0g(qChIE25g4);
                itX6BnZf.dtqdTx();
            }
        } else if (i10 == 4) {
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E3 = itX6BnZf.lF33E();
            if (paymentRequestAnalyticsVMLF33E3 != null) {
                net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g5 = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a();
                if (qChIE25g5 != null && (payerPspName2 = qChIE25g5.getPayerPspName()) != null) {
                    str = payerPspName2;
                }
                paymentRequestAnalyticsVMLF33E3.fxjjp3L(false, str);
            }
            itX6BnZf.l67YuttP("collect_spam");
        }
        return Unit.INSTANCE;
    }

    public static final androidx.lifecycle.RNKsLmd kNsovV(final ItX6BnZf itX6BnZf) {
        return new androidx.lifecycle.RNKsLmd() { // from class: Pe.PGzD6265
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                ItX6BnZf.aIDER(this.njNibPNp, (net.one97.paytm.upi.common.util.Qq2TyU2J.MY3jR) obj);
            }
        };
    }

    private final void l9JoL() {
        if (this.receivedPaymentAdapter == null) {
            this.receivedPaymentAdapter = new Oe.GU39Hcg(new ArrayList(), this);
            net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a = this.binding;
            Oe.GU39Hcg gU39Hcg = null;
            if (gyx10a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                gyx10a = null;
            }
            gyx10a.ca3iT.setLayoutManager(new LinearLayoutManager(getContext()));
            net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a2 = this.binding;
            if (gyx10a2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                gyx10a2 = null;
            }
            RecyclerView recyclerView = gyx10a2.ca3iT;
            Oe.GU39Hcg gU39Hcg2 = this.receivedPaymentAdapter;
            if (gU39Hcg2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("receivedPaymentAdapter");
            } else {
                gU39Hcg = gU39Hcg2;
            }
            recyclerView.setAdapter(gU39Hcg);
        }
    }

    private final void nixfT0() {
        net.one97.paytm.upi.common.util.U080F u080f = net.one97.paytm.upi.common.util.U080F.eszJ2B0a;
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a = this.binding;
        if (gyx10a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10a = null;
        }
        net.one97.paytm.upi.databinding.O0DWnU o0DWnU = gyx10a.i2VlO;
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        boolean zBooleanValue = boolAkPTh9t.booleanValue();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        u080f.qLLw0g(o0DWnU, "payment_request", zBooleanValue, contextRequireContext);
    }

    private final void qCGxj() {
        String str = this.rrn;
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a = null;
        if (str != null && !StringsKt.isBlank(str)) {
            net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a2 = this.binding;
            if (gyx10a2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                gyx10a2 = null;
            }
            View root = gyx10a2.bBHqyf.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(root);
        }
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a3 = this.binding;
        if (gyx10a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10a3 = null;
        }
        Group groupNoRequestFound = gyx10a3.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(groupNoRequestFound, "groupNoRequestFound");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(groupNoRequestFound);
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a4 = this.binding;
        if (gyx10a4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10a4 = null;
        }
        Group groupRequestFound = gyx10a4.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(groupRequestFound, "groupRequestFound");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(groupRequestFound);
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a5 = this.binding;
        if (gyx10a5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10a5 = null;
        }
        net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(gyx10a5.ytgMq);
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a6 = this.binding;
        if (gyx10a6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            gyx10a = gyx10a6;
        }
        LottieAnimationView upiProgressBar = gyx10a.ytgMq;
        Intrinsics.checkNotNullExpressionValue(upiProgressBar, "upiProgressBar");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(upiProgressBar);
    }

    private final void r3XKhbvb(boolean success) {
        if (this.isRefreshBtnClicked) {
            this.isRefreshBtnClicked = false;
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
            if (paymentRequestAnalyticsVMLF33E != null) {
                paymentRequestAnalyticsVMLF33E.lRish(new Date().getTime());
            }
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E2 = lF33E();
            if (paymentRequestAnalyticsVMLF33E2 != null) {
                paymentRequestAnalyticsVMLF33E2.xaBTL6e(success);
            }
        }
    }

    public static final void ujRx4Hw0(ItX6BnZf itX6BnZf) {
        FragmentActivity activity = itX6BnZf.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final Unit xUx1Ru(ItX6BnZf itX6BnZf, Ge.MY3jR mY3jR) {
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g;
        int i10 = AAnYcst.eszJ2B0a[mY3jR.eLbhX59K().ordinal()];
        if (i10 != 1) {
            net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a = null;
            if (i10 == 2) {
                ArrayList arrayList = (ArrayList) mY3jR.eszJ2B0a();
                itX6BnZf.hKDYFgjB(arrayList != null ? arrayList.size() : 0);
                itX6BnZf.r3XKhbvb(true);
                net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a2 = itX6BnZf.binding;
                if (gyx10a2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    gyx10a2 = null;
                }
                LottieAnimationView upiProgressBar = gyx10a2.ytgMq;
                Intrinsics.checkNotNullExpressionValue(upiProgressBar, "upiProgressBar");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(upiProgressBar);
                Collection collection = (Collection) mY3jR.eszJ2B0a();
                if (collection == null || collection.isEmpty()) {
                    itX6BnZf.zHXKq7().mTWLV(new ArrayList());
                    itX6BnZf.bnJzqfq(true);
                } else {
                    ArrayList arrayList2 = (ArrayList) mY3jR.eszJ2B0a();
                    if (arrayList2 == null || arrayList2.size() != 1 || !itX6BnZf.bbm3Ae8Q() || itX6BnZf.isStopRefresh) {
                        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a3 = itX6BnZf.binding;
                        if (gyx10a3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            gyx10a = gyx10a3;
                        }
                        View root = gyx10a.bBHqyf.getRoot();
                        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root);
                    } else {
                        ArrayList arrayList3 = (ArrayList) mY3jR.eszJ2B0a();
                        if (arrayList3 != null && (qChIE25g = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) CollectionsKt.first((List) arrayList3)) != null) {
                            itX6BnZf.lfkSI(qChIE25g);
                        }
                    }
                    Oe.GU39Hcg gU39HcgZHXKq7 = itX6BnZf.zHXKq7();
                    Object objEszJ2B0a = mY3jR.eszJ2B0a();
                    Intrinsics.checkNotNull(objEszJ2B0a);
                    gU39HcgZHXKq7.mTWLV((ArrayList) objEszJ2B0a);
                    itX6BnZf.bnJzqfq(false);
                }
            } else if (i10 != 3) {
                net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a4 = itX6BnZf.binding;
                if (gyx10a4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    gyx10a = gyx10a4;
                }
                LottieAnimationView upiProgressBar2 = gyx10a.ytgMq;
                Intrinsics.checkNotNullExpressionValue(upiProgressBar2, "upiProgressBar");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(upiProgressBar2);
                itX6BnZf.bnJzqfq(true);
            } else {
                itX6BnZf.hKDYFgjB(0);
                itX6BnZf.r3XKhbvb(false);
                net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a5 = itX6BnZf.binding;
                if (gyx10a5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    gyx10a = gyx10a5;
                }
                LottieAnimationView upiProgressBar3 = gyx10a.ytgMq;
                Intrinsics.checkNotNullExpressionValue(upiProgressBar3, "upiProgressBar");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(upiProgressBar3);
                itX6BnZf.zHXKq7().mTWLV(new ArrayList());
                itX6BnZf.bnJzqfq(true);
            }
        } else {
            itX6BnZf.qCGxj();
        }
        return Unit.INSTANCE;
    }

    private final void yuVF0a(String sTxnId) {
        net.one97.paytm.pluginupi.eventflux.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp;
        gU39Hcg.uTIfLNK0();
        gU39Hcg.qLLw0g(gU39Hcg.aXYSYCVY(sTxnId, ""));
    }

    public static final Unit zqnm7T(ItX6BnZf itX6BnZf, net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g) {
        PaymentRequestVM.vY04b(itX6BnZf.tGEOvI2(), qChIE25g, null, 2, null);
        return Unit.INSTANCE;
    }

    @Override // Qe.XbU7b, Le.AAnYcst
    public void d3penA(final net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        if (Qe.XbU7b.k1LND7E1(this, null, 1, null)) {
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
            if (paymentRequestAnalyticsVMLF33E != null) {
                String payerPspName = upiPendingRequestModel.getPayerPspName();
                if (payerPspName == null) {
                    payerPspName = "";
                }
                paymentRequestAnalyticsVMLF33E.wsnPLH(payerPspName);
            }
            String payerPspName2 = upiPendingRequestModel.getPayerPspName();
            if (payerPspName2 == null) {
                new Function0() { // from class: Pe.AliKj1I
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ItX6BnZf.zqnm7T(this.njNibPNp, upiPendingRequestModel);
                    }
                };
                return;
            }
            if (Zj.LNd998w.dUI84(Zj.LNd998w.eszJ2B0a, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, payerPspName2, null, null, 12, null)) {
                PaymentRequestVM.vY04b(tGEOvI2(), upiPendingRequestModel, null, 2, null);
                return;
            }
            this.pspName = upiPendingRequestModel.getPayerPspName();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
            PaytmActivity paytmActivity = (PaytmActivity) activity;
            LNd998w lNd998w = new LNd998w(upiPendingRequestModel);
            String str = this.BLOCK_USER;
            String strFIz14cTt = GlDZha1l.eszJ2B0a.fIz14cTt();
            String str2 = this.DEB_REASON;
            String payerDefaultAccRefId = upiPendingRequestModel.getPayerDefaultAccRefId();
            Zj.LNd998w.zDWsfFRp(paytmActivity, lNd998w, true, false, str, strFIz14cTt, str2, "", payerPspName2, payerDefaultAccRefId == null ? "" : payerDefaultAccRefId, null, RedirectTrail.MAX_SERIALIZED_LEN, null);
        }
    }

    @Override // Qe.XbU7b
    /* JADX INFO: renamed from: dxmdhl6 */
    public HashMap getHawkeyeTraceMap() {
        kizXFy(new HashMap());
        HashMap mapOXxpXY = oXxpXY();
        Intrinsics.checkNotNull(mapOXxpXY);
        mapOXxpXY.put("actionEvent", "Navigate");
        HashMap mapOXxpXY2 = oXxpXY();
        Intrinsics.checkNotNull(mapOXxpXY2);
        mapOXxpXY2.put("category", p078cf.GU39Hcg.eszJ2B0a.zDWsfFRp(net.one97.paytm.upi.transaction.common.models.GU39Hcg.AAnYcst.INSTANCE));
        HashMap mapOXxpXY3 = oXxpXY();
        Intrinsics.checkNotNull(mapOXxpXY3);
        mapOXxpXY3.put("screenName", "CollectRequest");
        HashMap mapOXxpXY4 = oXxpXY();
        Intrinsics.checkNotNull(mapOXxpXY4);
        return mapOXxpXY4;
    }

    public final void eeNMl() {
        qCGxj();
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a = null;
        if (Qe.XbU7b.k1LND7E1(this, null, 1, null)) {
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
            if (paymentRequestAnalyticsVMLF33E != null) {
                paymentRequestAnalyticsVMLF33E.q621agW();
            }
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E2 = lF33E();
            if (paymentRequestAnalyticsVMLF33E2 != null) {
                paymentRequestAnalyticsVMLF33E2.vtWRdB6(new Date().getTime());
            }
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E3 = lF33E();
            if (paymentRequestAnalyticsVMLF33E3 != null) {
                paymentRequestAnalyticsVMLF33E3.i8UtiT();
            }
            this.isRefreshBtnClicked = true;
            this.isStopRefresh = true;
            PaymentRequestVM.lRish(tGEOvI2(), null, null, 3, null);
            return;
        }
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a2 = this.binding;
        if (gyx10a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10a2 = null;
        }
        net.one97.paytm.pluginupi.common.utils.SFMiYa.eLbhX59K(gyx10a2.ytgMq);
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a3 = this.binding;
        if (gyx10a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10a3 = null;
        }
        LottieAnimationView upiProgressBar = gyx10a3.ytgMq;
        Intrinsics.checkNotNullExpressionValue(upiProgressBar, "upiProgressBar");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(upiProgressBar);
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a4 = this.binding;
        if (gyx10a4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            gyx10a = gyx10a4;
        }
        View root = gyx10a.bBHqyf.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root);
    }

    public final void hTBFqFPh(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        if (this.actionsButtonSheetFragment == null) {
            this.actionsButtonSheetFragment = Pe.N1vNRFSd.INSTANCE.eszJ2B0a();
        }
        Pe.N1vNRFSd n1vNRFSd = this.actionsButtonSheetFragment;
        Pe.N1vNRFSd n1vNRFSd2 = null;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionsButtonSheetFragment");
            n1vNRFSd = null;
        }
        if (n1vNRFSd.isVisible()) {
            return;
        }
        Pe.N1vNRFSd n1vNRFSd3 = this.actionsButtonSheetFragment;
        if (n1vNRFSd3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionsButtonSheetFragment");
            n1vNRFSd3 = null;
        }
        Bundle arguments = getArguments();
        n1vNRFSd3.sxFvHXY(upiPendingRequestModel, "/mt_hompage_pop-up_screen", this, arguments != null ? arguments.getString("directJourney") : null);
        Pe.N1vNRFSd n1vNRFSd4 = this.actionsButtonSheetFragment;
        if (n1vNRFSd4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionsButtonSheetFragment");
        } else {
            n1vNRFSd2 = n1vNRFSd4;
        }
        n1vNRFSd2.show(getChildFragmentManager(), Pe.N1vNRFSd.class.getSimpleName());
    }

    @Override // Qe.XbU7b, Le.MY3jR
    public void iKLSkMU1(String reason, net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
        if (paymentRequestAnalyticsVMLF33E != null) {
            String payerPspName = upiPendingRequestModel.getPayerPspName();
            if (payerPspName == null) {
                payerPspName = "";
            }
            paymentRequestAnalyticsVMLF33E.p5ixf7A(reason, payerPspName);
        }
    }

    public final void initViews() {
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a = this.binding;
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a2 = null;
        if (gyx10a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10a = null;
        }
        gyx10a.vskcqLTQ.setOnClickListener(new View.OnClickListener() { // from class: Pe.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItX6BnZf.iQdQxA(this.njNibPNp, view);
            }
        });
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a3 = this.binding;
        if (gyx10a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10a3 = null;
        }
        gyx10a3.xnFvJEz.setOnClickListener(new View.OnClickListener() { // from class: Pe.JmXmcSi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItX6BnZf.egPsQi(this.njNibPNp, view);
            }
        });
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a4 = this.binding;
        if (gyx10a4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            gyx10a2 = gyx10a4;
        }
        gyx10a2.dNE3s.setOnClickListener(new View.OnClickListener() { // from class: Pe.Jg4Z0Io9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItX6BnZf.eLTtT(this.njNibPNp, view);
            }
        });
        l9JoL();
        tGEOvI2().getPendingRequestsLiveData().observe(getViewLifecycleOwner(), new XbU7b(new Function1() { // from class: Pe.XR9Xco
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ItX6BnZf.xUx1Ru(this.njNibPNp, (Ge.MY3jR) obj);
            }
        }));
        tGEOvI2().getDeclinePaymentRequestsLiveData().observe(getViewLifecycleOwner(), new XbU7b(new Function1() { // from class: Pe.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ItX6BnZf.b2Rm3GCi(this.njNibPNp, (Ge.MY3jR) obj);
            }
        }));
        tGEOvI2().getOnRequestMarkedAsBlock().observe(getViewLifecycleOwner(), new XbU7b(new Function1() { // from class: Pe.LksRT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ItX6BnZf.ii763sXT(this.njNibPNp, (Ge.MY3jR) obj);
            }
        }));
        qCGxj();
        if (fNlKEW8(new net.one97.paytm.pluginupi.common.utils.IMpOqqn.MY3jR() { // from class: Pe.RkdvoZ
            @Override // net.one97.paytm.pluginupi.common.utils.IMpOqqn.MY3jR
            public final void onDialogDismissed() {
                ItX6BnZf.ujRx4Hw0(this.eszJ2B0a);
            }
        })) {
            tGEOvI2().lLajV96G("", this.rrn);
        }
        net.one97.paytm.upi.common.util.Qq2TyU2J.eszJ2B0a.eszJ2B0a().observeForever(aDAs2Wj());
    }

    @Override // Qe.XbU7b, Le.MY3jR
    public void k3b39g5(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
        if (paymentRequestAnalyticsVMLF33E != null) {
            String payerPspName = upiPendingRequestModel.getPayerPspName();
            if (payerPspName == null) {
                payerPspName = "";
            }
            paymentRequestAnalyticsVMLF33E.vZ7b2(payerPspName);
        }
    }

    @Override // Qe.XbU7b, Le.AAnYcst
    public void kHUok5hr(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            UpiWebViewActivity.Companion companion = UpiWebViewActivity.INSTANCE;
            String refUrl = upiPendingRequestModel.getRefUrl();
            if (refUrl == null) {
                refUrl = "";
            }
            UpiWebViewActivity.Companion.aXYSYCVY(companion, activity, refUrl, null, 4, null);
        }
    }

    public final void l67YuttP(String flowName) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            PaytmActivity paytmActivity = (PaytmActivity) activity;
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            String strFIz14cTt = GlDZha1l.eszJ2B0a.fIz14cTt();
            String str = this.pspName;
            if (str == null) {
                str = "";
            }
            Zj.LNd998w.zDWsfFRp(paytmActivity, rfq3aa8, true, true, flowName, strFIz14cTt, "", "", str, null, null, 1536, null);
        }
    }

    @Override // Qe.XbU7b, Le.AAnYcst
    public void lfkSI(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        this.firstTimeLandedToRequestScreen = false;
        this.isStopRefresh = false;
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
        if (paymentRequestAnalyticsVMLF33E != null) {
            String amount = upiPendingRequestModel.getAmount();
            if (amount == null) {
                amount = "";
            }
            paymentRequestAnalyticsVMLF33E.setTxnAmount(amount);
            String payeeVa = upiPendingRequestModel.getPayeeVa();
            if (payeeVa == null) {
                payeeVa = "";
            }
            paymentRequestAnalyticsVMLF33E.setPayeeVPA(payeeVa);
            String payerPspName = upiPendingRequestModel.getPayerPspName();
            paymentRequestAnalyticsVMLF33E.ueK9oLv(payerPspName != null ? payerPspName : "");
        }
        CollectPaymentModelClass collectPaymentModelClassAXYSYCVY = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a.aXYSYCVY(upiPendingRequestModel);
        collectPaymentModelClassAXYSYCVY.r5PETn(this.utmSource);
        if (Intrinsics.areEqual(upiPendingRequestModel.getType(), SFConstants.COLLECT)) {
            Context context = getContext();
            if (context != null) {
                net.one97.paytm.moneytransfer.eas.helper.LNd998w.zDWsfFRp(net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a, context, collectPaymentModelClassAXYSYCVY, net.one97.paytm.upi.transaction.common.models.GU39Hcg.AAnYcst.INSTANCE, null, null, false, 48, null);
            }
        } else if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue()) {
                Oo.MY3jR mY3jR = Oo.MY3jR.eszJ2B0a;
                MandateItem mandateItemEszJ2B0a = mY3jR.eszJ2B0a(upiPendingRequestModel);
                Hj.LNd998w lNd998wOsx7Pl0E = net.one97.paytm.upi.common.util.U080F.eszJ2B0a.osx7Pl0E(upiPendingRequestModel, mandateItemEszJ2B0a.getAccRefId());
                Context context2 = getContext();
                if (context2 != null) {
                    MandateConfirmationDetailActivity.Companion companion = MandateConfirmationDetailActivity.INSTANCE;
                    String accRefId = upiPendingRequestModel.getMandateDetails().getAccRefId();
                    Intrinsics.checkNotNullExpressionValue(accRefId, "getAccRefId(...)");
                    MandateConfirmationDetailActivity.Companion.eLbhX59K(companion, mY3jR.aXYSYCVY(mandateItemEszJ2B0a, context2, accRefId), lNd998wOsx7Pl0E, 0L, so.RFQ3AA8.AAnYcst.INSTANCE, 4, null);
                }
            }
        }
        String str = this.rrn;
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        this.navigatedToEAS = true;
    }

    public final void o5jRF() {
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
        if (paymentRequestAnalyticsVMLF33E != null) {
            paymentRequestAnalyticsVMLF33E.setCategory(Eu8HaRy.eszJ2B0a.jdF33N());
        }
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E2 = lF33E();
        if (paymentRequestAnalyticsVMLF33E2 != null) {
            paymentRequestAnalyticsVMLF33E2.setScreenName(GlDZha1l.eszJ2B0a.wZvYQ());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10aELbhX59K = net.one97.paytm.moneytransfer.databinding.Gyx10a.eLbhX59K(inflater);
        this.binding = gyx10aELbhX59K;
        if (gyx10aELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gyx10aELbhX59K = null;
        }
        ConstraintLayout constraintLayoutAXYSYCVY = gyx10aELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutAXYSYCVY, "getRoot(...)");
        return constraintLayoutAXYSYCVY;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        net.one97.paytm.upi.common.util.Qq2TyU2J qq2TyU2J = net.one97.paytm.upi.common.util.Qq2TyU2J.eszJ2B0a;
        qq2TyU2J.eszJ2B0a().setValue(null);
        qq2TyU2J.eszJ2B0a().removeObserver(aDAs2Wj());
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        super.onResume();
        if (this.navigatedToEAS && (str = this.rrn) != null && !StringsKt.isBlank(str)) {
            try {
                net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a = this.binding;
                if (gyx10a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    gyx10a = null;
                }
                View root = gyx10a.bBHqyf.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(root);
            } catch (Exception e10) {
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            }
        }
        if (this.firstTimeLandedToRequestScreen || this.isStopRefresh) {
            return;
        }
        eeNMl();
    }

    @Override // Qe.XbU7b, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.isUserLandedOnPage = true;
            Bundle arguments = getArguments();
            this.rrn = arguments != null ? arguments.getString("rrn") : null;
            Bundle arguments2 = getArguments();
            this.utmSource = arguments2 != null ? arguments2.getString("utm_source") : null;
            eKMa02P((PaymentRequestVM) new KpPYc30(activity, zQo6G()).eszJ2B0a(PaymentRequestVM.class));
            ncaY0ovd((PaymentRequestAnalyticsVM) new KpPYc30(activity).eszJ2B0a(PaymentRequestAnalyticsVM.class));
            initViews();
            o5jRF();
            nixfT0();
            wfoNLtWI();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0070  */
    @Override // Qe.XbU7b, Le.AAnYcst
    public void pWVfDNv(final net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        Unit unit = null;
        if (Qe.XbU7b.k1LND7E1(this, null, 1, null)) {
            String payerPspName = upiPendingRequestModel.getPayerPspName();
            if (payerPspName == null) {
                new Function0() { // from class: Pe.AXWzg4r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ItX6BnZf.gPR8wSDL(this.njNibPNp, upiPendingRequestModel);
                    }
                };
            } else {
                if (Zj.LNd998w.dUI84(Zj.LNd998w.eszJ2B0a, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, payerPspName, null, null, 12, null)) {
                    PaymentRequestVM paymentRequestVMZECWbFJ = zECWbFJ();
                    if (paymentRequestVMZECWbFJ != null) {
                        PaymentRequestVM.pYrsb(paymentRequestVMZECWbFJ, upiPendingRequestModel, null, 2, null);
                        unit = Unit.INSTANCE;
                    }
                } else {
                    this.pspName = upiPendingRequestModel.getPayerPspName();
                    FragmentActivity activity = getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
                    PaytmActivity paytmActivity = (PaytmActivity) activity;
                    N1vNRFSd n1vNRFSd = new N1vNRFSd(upiPendingRequestModel);
                    String str = this.DECLINE_REQUEST;
                    String strFIz14cTt = GlDZha1l.eszJ2B0a.fIz14cTt();
                    String str2 = this.DEB_REASON;
                    String payerDefaultAccRefId = upiPendingRequestModel.getPayerDefaultAccRefId();
                    Zj.LNd998w.zDWsfFRp(paytmActivity, n1vNRFSd, true, false, str, strFIz14cTt, str2, "", payerPspName, payerDefaultAccRefId == null ? "" : payerDefaultAccRefId, null, RedirectTrail.MAX_SERIALIZED_LEN, null);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    new Function0() { // from class: Pe.AXWzg4r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ItX6BnZf.gPR8wSDL(this.njNibPNp, upiPendingRequestModel);
                        }
                    };
                }
            }
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
            if (paymentRequestAnalyticsVMLF33E != null) {
                String payerPspName2 = upiPendingRequestModel.getPayerPspName();
                paymentRequestAnalyticsVMLF33E.n40GqHTQ(payerPspName2 != null ? payerPspName2 : "");
            }
        }
    }

    public final void wfoNLtWI() {
        if (p497q7.LNd998w.akPTh9t().booleanValue()) {
            net.one97.paytm.moneytransfer.databinding.Gyx10a gyx10a = this.binding;
            if (gyx10a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                gyx10a = null;
            }
            gyx10a.pz7TsV.setImageResource(net.one97.paytm.moneytransfer.NUIvmoc.ic_no_request_ultra);
        }
    }

    public final void yx4qN1St(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        if (upiPendingRequestModel != null) {
            if (this.reasonBottomSheet == null) {
                this.reasonBottomSheet = NUIvmoc.INSTANCE.eszJ2B0a();
            }
            NUIvmoc nUIvmoc = this.reasonBottomSheet;
            if (nUIvmoc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reasonBottomSheet");
                nUIvmoc = null;
            }
            if (!nUIvmoc.isVisible()) {
                NUIvmoc nUIvmoc2 = this.reasonBottomSheet;
                if (nUIvmoc2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("reasonBottomSheet");
                    nUIvmoc2 = null;
                }
                nUIvmoc2.oTNo2(upiPendingRequestModel, this);
            }
            NUIvmoc nUIvmoc3 = this.reasonBottomSheet;
            if (nUIvmoc3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reasonBottomSheet");
                nUIvmoc3 = null;
            }
            if (nUIvmoc3.isAdded()) {
                return;
            }
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
            if (paymentRequestAnalyticsVMLF33E != null) {
                String strQ6fOe = PYiNAdIe.eszJ2B0a.q6fOe();
                String payerPspName = upiPendingRequestModel.getPayerPspName();
                if (payerPspName == null) {
                    payerPspName = "";
                }
                paymentRequestAnalyticsVMLF33E.hk3cm(strQ6fOe, payerPspName);
            }
            NUIvmoc nUIvmoc4 = this.reasonBottomSheet;
            if (nUIvmoc4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reasonBottomSheet");
                nUIvmoc4 = null;
            }
            FragmentActivity activity = getActivity();
            FragmentManager supportFragmentManager = activity != null ? activity.getSupportFragmentManager() : null;
            Intrinsics.checkNotNull(supportFragmentManager);
            nUIvmoc4.show(supportFragmentManager, NUIvmoc.class.getSimpleName());
        }
    }

    public final Oe.GU39Hcg zHXKq7() {
        if (this.receivedPaymentAdapter == null) {
            l9JoL();
        }
        Oe.GU39Hcg gU39Hcg = this.receivedPaymentAdapter;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("receivedPaymentAdapter");
        return null;
    }

    public final void zLvhw(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        if (this.blockUserInformationFragment == null) {
            this.blockUserInformationFragment = VI3TfJlk.INSTANCE.eszJ2B0a(new Bundle());
        }
        VI3TfJlk vI3TfJlk = this.blockUserInformationFragment;
        VI3TfJlk vI3TfJlk2 = null;
        if (vI3TfJlk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blockUserInformationFragment");
            vI3TfJlk = null;
        }
        if (vI3TfJlk.isVisible()) {
            return;
        }
        VI3TfJlk vI3TfJlk3 = this.blockUserInformationFragment;
        if (vI3TfJlk3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blockUserInformationFragment");
            vI3TfJlk3 = null;
        }
        vI3TfJlk3.sxFvHXY(upiPendingRequestModel, "", this, null);
        VI3TfJlk vI3TfJlk4 = this.blockUserInformationFragment;
        if (vI3TfJlk4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blockUserInformationFragment");
        } else {
            vI3TfJlk2 = vI3TfJlk4;
        }
        vI3TfJlk2.show(getChildFragmentManager(), VI3TfJlk.class.getSimpleName());
    }

    @Override // Qe.XbU7b, Le.AAnYcst
    public void zY0gbzI(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        hTBFqFPh(upiPendingRequestModel);
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
        if (paymentRequestAnalyticsVMLF33E != null) {
            String payerPspName = upiPendingRequestModel.getPayerPspName();
            if (payerPspName == null) {
                payerPspName = "";
            }
            paymentRequestAnalyticsVMLF33E.vY04b(payerPspName);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Zj.RFQ3AA8 {
        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
        }
    }
}
