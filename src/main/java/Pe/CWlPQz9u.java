package Pe;

import Vn.Eu8HaRy;
import Vn.GlDZha1l;
import Vn.PYiNAdIe;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.transition.Slide;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import java.io.Serializable;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.cllibsdk.analytics.AnalyticsBaseViewModel;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestAnalyticsVM;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestVM;
import net.one97.paytm.phoenix.provider.ThreatDetectionStatus;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.upi.common.util.UpiCircularImageView;
import net.one97.paytm.upi.common.util.UpiWebViewActivity;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001RB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u0003J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\fJ+\u0010*\u001a\u00020)2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b3\u0010\u0019J\u0017\u00104\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b4\u0010\u0019J\u0017\u00105\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b5\u0010\u0019J\u0017\u00106\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b6\u0010\u0019J\u0017\u00107\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b7\u0010\u0019J\u0017\u00108\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b8\u0010\u0019R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006S"}, d2 = {"LPe/CWlPQz9u;", "LQe/XbU7b;", "<init>", "()V", "", "bbm3Ae8Q", "egPsQi", "nixfT0", "initView", "", "flowName", "oTNo2", "(Ljava/lang/String;)V", "verQq", "k5jtefQd", "showLoader", "hideLoader", "action", "xUx1Ru", "Lxo/MY3jR;", "l67YuttP", "()Lxo/MY3jR;", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "upiPendingRequestModel", "gPR8wSDL", "(Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;)V", "zqnm7T", "kNsovV", "", "isShow", "aIDER", "(Z)V", "b2Rm3GCi", "sTxnId", "eLTtT", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "pWVfDNv", "d3penA", "jjhZYMmG", "jMJwZ", "nQhc4EwB", "pfHToxF", "vskcqLTQ", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "pz7TsV", "Lxo/MY3jR;", "upiPaymentRequestListener", "Lnet/one97/paytm/moneytransfer/databinding/W7Cnq5;", "dNE3s", "Lnet/one97/paytm/moneytransfer/databinding/W7Cnq5;", "binding", "LPe/NUIvmoc;", "i2VlO", "LPe/NUIvmoc;", "reasonBottomSheet", "LPe/VI3TfJlk;", "zigsCJW", "LPe/VI3TfJlk;", "blockUserInformationFragment", "LPe/N1vNRFSd;", "ca3iT", "LPe/N1vNRFSd;", "actionsButtonSheetFragment", "bBHqyf", "Ljava/lang/String;", "pspName", "xnFvJEz", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CWlPQz9u extends Qe.XbU7b {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String pspName;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Pe.N1vNRFSd actionsButtonSheetFragment;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public net.one97.paytm.moneytransfer.databinding.W7Cnq5 binding;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public NUIvmoc reasonBottomSheet;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public p722xo.MY3jR upiPaymentRequestListener;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public VI3TfJlk blockUserInformationFragment;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int cOkM2 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Ge.AAnYcst.values().length];
            try {
                iArr[Ge.AAnYcst.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ge.AAnYcst.AUTHENTICATION_FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Ge.AAnYcst.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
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
            p722xo.MY3jR mY3jRL67YuttP;
            Intrinsics.checkNotNullParameter(debError, "debError");
            CWlPQz9u.this.hideLoader();
            Bundle arguments = CWlPQz9u.this.getArguments();
            String string = arguments != null ? arguments.getString("directJourney") : null;
            if (string == null || StringsKt.isBlank(string) || (mY3jRL67YuttP = CWlPQz9u.this.l67YuttP()) == null) {
                return;
            }
            mY3jRL67YuttP.kOOHmYh(this.aXYSYCVY);
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            p722xo.MY3jR mY3jRL67YuttP;
            if (z10) {
                PaymentRequestVM.vY04b(CWlPQz9u.this.tGEOvI2(), this.aXYSYCVY, null, 2, null);
                return;
            }
            CWlPQz9u.this.hideLoader();
            Bundle arguments = CWlPQz9u.this.getArguments();
            String string = arguments != null ? arguments.getString("directJourney") : null;
            if (string == null || StringsKt.isBlank(string) || (mY3jRL67YuttP = CWlPQz9u.this.l67YuttP()) == null) {
                return;
            }
            mY3jRL67YuttP.kOOHmYh(this.aXYSYCVY);
        }
    }

    /* JADX INFO: renamed from: Pe.CWlPQz9u$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CWlPQz9u eszJ2B0a(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g, Pj.N1vNRFSd n1vNRFSd, String str) {
            CWlPQz9u cWlPQz9u = new CWlPQz9u();
            Bundle bundle = new Bundle();
            bundle.putSerializable("upiPendingRequestModel", qChIE25g);
            bundle.putSerializable(Pj.N1vNRFSd.class.getSimpleName(), n1vNRFSd);
            bundle.putString("directJourney", str);
            cWlPQz9u.setArguments(bundle);
            return cWlPQz9u;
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
            p722xo.MY3jR mY3jRL67YuttP;
            Intrinsics.checkNotNullParameter(debError, "debError");
            CWlPQz9u.this.hideLoader();
            Bundle arguments = CWlPQz9u.this.getArguments();
            String string = arguments != null ? arguments.getString("directJourney") : null;
            if (string == null || StringsKt.isBlank(string) || (mY3jRL67YuttP = CWlPQz9u.this.l67YuttP()) == null) {
                return;
            }
            mY3jRL67YuttP.kOOHmYh(this.aXYSYCVY);
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            p722xo.MY3jR mY3jRL67YuttP;
            if (z10) {
                PaymentRequestVM.pYrsb(CWlPQz9u.this.tGEOvI2(), this.aXYSYCVY, null, 2, null);
                return;
            }
            CWlPQz9u.this.hideLoader();
            Bundle arguments = CWlPQz9u.this.getArguments();
            String string = arguments != null ? arguments.getString("directJourney") : null;
            if (string == null || StringsKt.isBlank(string) || (mY3jRL67YuttP = CWlPQz9u.this.l67YuttP()) == null) {
                return;
            }
            mY3jRL67YuttP.kOOHmYh(this.aXYSYCVY);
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

    public static final Unit aDAs2Wj(CWlPQz9u cWlPQz9u, Ge.MY3jR mY3jR) {
        String payerPspName;
        String payerPspName2;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g;
        Ge.AAnYcst aAnYcstELbhX59K;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2;
        cWlPQz9u.hideLoader();
        String txnId = (mY3jR == null || (qChIE25g2 = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a()) == null) ? null : qChIE25g2.getTxnId();
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g3 = cWlPQz9u.upiPendingRequestModel;
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a("PaymentReqUPIMoneyPagerFragment", "Cancelled req id : " + txnId + " upiPendingRequestModel : " + (qChIE25g3 != null ? qChIE25g3.getTxnId() : null) + "status : " + ((mY3jR == null || (aAnYcstELbhX59K = mY3jR.eLbhX59K()) == null) ? null : aAnYcstELbhX59K.name()));
        String txnId2 = (mY3jR == null || (qChIE25g = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a()) == null) ? null : qChIE25g.getTxnId();
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g4 = cWlPQz9u.upiPendingRequestModel;
        if (Intrinsics.areEqual(txnId2, qChIE25g4 != null ? qChIE25g4.getTxnId() : null)) {
            Ge.AAnYcst aAnYcstELbhX59K2 = mY3jR != null ? mY3jR.eLbhX59K() : null;
            int i10 = aAnYcstELbhX59K2 == null ? -1 : AAnYcst.eszJ2B0a[aAnYcstELbhX59K2.ordinal()];
            String str = "";
            if (i10 == 1) {
                PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = cWlPQz9u.lF33E();
                if (paymentRequestAnalyticsVMLF33E != null) {
                    net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g5 = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a();
                    if (qChIE25g5 != null && (payerPspName = qChIE25g5.getPayerPspName()) != null) {
                        str = payerPspName;
                    }
                    paymentRequestAnalyticsVMLF33E.zY0gbzI(true, str);
                }
                net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g6 = cWlPQz9u.upiPendingRequestModel;
                if (qChIE25g6 != null) {
                    String txnId3 = qChIE25g6.getTxnId();
                    net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g7 = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a();
                    if (StringsKt.equals(txnId3, qChIE25g7 != null ? qChIE25g7.getTxnId() : null, true)) {
                        String txnId4 = qChIE25g6.getTxnId();
                        Intrinsics.checkNotNullExpressionValue(txnId4, "getTxnId(...)");
                        cWlPQz9u.eLTtT(txnId4);
                        cWlPQz9u.aIDER(false);
                        cWlPQz9u.kNsovV(cWlPQz9u.upiPendingRequestModel);
                    }
                }
            } else if (i10 == 2) {
                cWlPQz9u.oTNo2("collect_decline");
                PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E2 = cWlPQz9u.lF33E();
                if (paymentRequestAnalyticsVMLF33E2 != null) {
                    net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g8 = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a();
                    if (qChIE25g8 != null && (payerPspName2 = qChIE25g8.getPayerPspName()) != null) {
                        str = payerPspName2;
                    }
                    paymentRequestAnalyticsVMLF33E2.zY0gbzI(false, str);
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final void bbm3Ae8Q() {
        AnalyticsBaseViewModel screenName;
        AnalyticsBaseViewModel category;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        String strCeTXybVl = net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(qChIE25g != null ? qChIE25g.getAmount() : null);
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = this.upiPendingRequestModel;
        String payeeVa = qChIE25g2 != null ? qChIE25g2.getPayeeVa() : null;
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
        if (paymentRequestAnalyticsVMLF33E == null || (screenName = paymentRequestAnalyticsVMLF33E.setScreenName(GlDZha1l.eszJ2B0a.kOOHmYh())) == null || (category = screenName.setCategory(Eu8HaRy.eszJ2B0a.jdF33N())) == null) {
            return;
        }
        if (payeeVa == null) {
            payeeVa = "";
        }
        AnalyticsBaseViewModel payeeVPA = category.setPayeeVPA(payeeVa);
        if (payeeVPA != null) {
            if (strCeTXybVl == null) {
                strCeTXybVl = "";
            }
            payeeVPA.setTxnAmount(strCeTXybVl);
        }
    }

    public static final CWlPQz9u dtqdTx(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g, Pj.N1vNRFSd n1vNRFSd, String str) {
        return INSTANCE.eszJ2B0a(qChIE25g, n1vNRFSd, str);
    }

    private final void eLTtT(String sTxnId) {
        net.one97.paytm.pluginupi.eventflux.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp;
        gU39Hcg.uTIfLNK0();
        gU39Hcg.qLLw0g(gU39Hcg.aXYSYCVY(sTxnId, ""));
    }

    private final void egPsQi() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable("upiPendingRequestModel") : null;
            this.upiPendingRequestModel = serializable instanceof net.one97.paytm.pluginupi.common.model.transaction.QChIE25g ? (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) serializable : null;
        }
    }

    private final void gPR8wSDL(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        if (this.blockUserInformationFragment == null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("block_user_cta_enable", true);
            this.blockUserInformationFragment = VI3TfJlk.INSTANCE.eszJ2B0a(bundle);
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
        vI3TfJlk3.sxFvHXY(upiPendingRequestModel, "/mt_hompage_pop-up_screen", this, null);
        VI3TfJlk vI3TfJlk4 = this.blockUserInformationFragment;
        if (vI3TfJlk4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blockUserInformationFragment");
        } else {
            vI3TfJlk2 = vI3TfJlk4;
        }
        vI3TfJlk2.show(getParentFragmentManager(), VI3TfJlk.class.getSimpleName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoader() {
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq5 = this.binding;
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq6 = null;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq5 = null;
        }
        w7Cnq5.cOkM2.setEnabled(true);
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq7 = this.binding;
        if (w7Cnq7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq7 = null;
        }
        w7Cnq7.cOkM2.setVisibility(0);
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq8 = this.binding;
        if (w7Cnq8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq8 = null;
        }
        w7Cnq8.bBHqyf.setVisibility(0);
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq9 = this.binding;
        if (w7Cnq9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            w7Cnq6 = w7Cnq9;
        }
        LottieAnimationView upiProgressBar = w7Cnq6.ytgMq;
        Intrinsics.checkNotNullExpressionValue(upiProgressBar, "upiProgressBar");
        net.one97.paytm.upi.common.util.N1vNRFSd.eLbhX59K(upiProgressBar, false, true);
    }

    public static final void iQdQxA(CWlPQz9u cWlPQz9u, View view) {
        String payerPspName;
        if (Qe.XbU7b.k1LND7E1(cWlPQz9u, null, 1, null)) {
            cWlPQz9u.showLoader();
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = cWlPQz9u.upiPendingRequestModel;
            if (qChIE25g != null) {
                cWlPQz9u.pWVfDNv(qChIE25g);
            }
        }
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = cWlPQz9u.lF33E();
        if (paymentRequestAnalyticsVMLF33E != null) {
            String strAMEyavb = PYiNAdIe.eszJ2B0a.aMEyavb();
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = cWlPQz9u.upiPendingRequestModel;
            if (qChIE25g2 == null || (payerPspName = qChIE25g2.getPayerPspName()) == null) {
                payerPspName = "";
            }
            PaymentRequestAnalyticsVM.lLajV96G(paymentRequestAnalyticsVMLF33E, strAMEyavb, false, payerPspName, 2, null);
        }
    }

    public static final void ii763sXT(CWlPQz9u cWlPQz9u, View view) {
        FragmentActivity activity = cWlPQz9u.getActivity();
        if (activity != null) {
            UpiWebViewActivity.Companion companion = UpiWebViewActivity.INSTANCE;
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = cWlPQz9u.upiPendingRequestModel;
            Intrinsics.checkNotNull(qChIE25g);
            String refUrl = qChIE25g.getRefUrl();
            Intrinsics.checkNotNullExpressionValue(refUrl, "getRefUrl(...)");
            UpiWebViewActivity.Companion.aXYSYCVY(companion, activity, refUrl, null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    private final void initView() {
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq5;
        String payeeName;
        String refCategory;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq6 = null;
        if (Intrinsics.areEqual(qChIE25g != null ? qChIE25g.getType() : null, SFConstants.COLLECT)) {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = this.upiPendingRequestModel;
            if ((qChIE25g2 != null ? qChIE25g2.getMandateDetails() : null) != null) {
                net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq7 = this.binding;
                if (w7Cnq7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    w7Cnq7 = null;
                }
                w7Cnq7.xnFvJEz.setVisibility(8);
            }
        }
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq8 = this.binding;
        if (w7Cnq8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq8 = null;
        }
        w7Cnq8.ytgMq.setVisibility(8);
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g3 = this.upiPendingRequestModel;
        String refCategory2 = qChIE25g3 != null ? qChIE25g3.getRefCategory() : null;
        if (refCategory2 == null || StringsKt.isBlank(refCategory2) || !UhFXwfhx.pOWyalWZ.q1ORKN().nZssKt()) {
            w7Cnq5 = this.binding;
            if (w7Cnq5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                w7Cnq5 = null;
            }
            w7Cnq5.dNE3s.setVisibility(4);
        } else {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g4 = this.upiPendingRequestModel;
            if (qChIE25g4 == null || (refCategory = qChIE25g4.getRefCategory()) == null) {
                refCategory = "";
            }
            if (StringsKt.equals("02", refCategory, true)) {
                net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq9 = this.binding;
                if (w7Cnq9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    w7Cnq9 = null;
                }
                w7Cnq9.dNE3s.setVisibility(0);
            } else {
                w7Cnq5 = this.binding;
                if (w7Cnq5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    w7Cnq5 = null;
                }
                w7Cnq5.dNE3s.setVisibility(4);
            }
        }
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq10 = this.binding;
        if (w7Cnq10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq10 = null;
        }
        w7Cnq10.cOkM2.setOnClickListener(new View.OnClickListener() { // from class: Pe.UjGBKKw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CWlPQz9u.wfoNLtWI(this.njNibPNp, view);
            }
        });
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq11 = this.binding;
        if (w7Cnq11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq11 = null;
        }
        w7Cnq11.bBHqyf.setOnClickListener(new View.OnClickListener() { // from class: Pe.QChIE25g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CWlPQz9u.iQdQxA(this.njNibPNp, view);
            }
        });
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq12 = this.binding;
        if (w7Cnq12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq12 = null;
        }
        w7Cnq12.dNE3s.setOnClickListener(new View.OnClickListener() { // from class: Pe.UvR31Td
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CWlPQz9u.ii763sXT(this.njNibPNp, view);
            }
        });
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq13 = this.binding;
        if (w7Cnq13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq13 = null;
        }
        w7Cnq13.xnFvJEz.setOnClickListener(new View.OnClickListener() { // from class: Pe.O0DWnU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CWlPQz9u.ujRx4Hw0(this.njNibPNp, view);
            }
        });
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq14 = this.binding;
        if (w7Cnq14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq14 = null;
        }
        TextView textView = w7Cnq14.xnFvJEz;
        int i10 = net.one97.paytm.moneytransfer.XR9Xco.txt_block_this_user;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g5 = this.upiPendingRequestModel;
        textView.setText(getString(i10, (qChIE25g5 == null || (payeeName = qChIE25g5.getPayeeName()) == null) ? null : net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(payeeName)));
        int[] iArrRjljd6i = Je.GU39Hcg.rjljd6i();
        Intrinsics.checkNotNullExpressionValue(iArrRjljd6i, "getColorArray(...)");
        int iRandom = ArraysKt.random(iArrRjljd6i, (Random) Random.INSTANCE);
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq15 = this.binding;
        if (w7Cnq15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq15 = null;
        }
        UpiCircularImageView receiverIv = w7Cnq15.vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(receiverIv, "receiverIv");
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g6 = this.upiPendingRequestModel;
        String logoUrl = qChIE25g6 != null ? qChIE25g6.getLogoUrl() : null;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g7 = this.upiPendingRequestModel;
        String payeeName2 = qChIE25g7 != null ? qChIE25g7.getPayeeName() : null;
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq16 = this.binding;
        if (w7Cnq16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            w7Cnq6 = w7Cnq16;
        }
        Je.AAnYcst.eszJ2B0a(receiverIv, logoUrl, payeeName2, w7Cnq6.xINpNt2d, Integer.valueOf(iRandom));
        tGEOvI2().getDeclinePaymentRequestsLiveData().observe(getViewLifecycleOwner(), new XbU7b(new Function1() { // from class: Pe.QLaNltKD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CWlPQz9u.aDAs2Wj(this.njNibPNp, (Ge.MY3jR) obj);
            }
        }));
        tGEOvI2().getOnRequestMarkedAsBlock().observe(getViewLifecycleOwner(), new XbU7b(new Function1() { // from class: Pe.YcaGN
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CWlPQz9u.zHXKq7(this.njNibPNp, (Ge.MY3jR) obj);
            }
        }));
    }

    private final void kNsovV(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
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
                String strPfJQSW01 = PYiNAdIe.eszJ2B0a.pfJQSW01();
                String payerPspName = upiPendingRequestModel.getPayerPspName();
                if (payerPspName == null) {
                    payerPspName = "";
                }
                paymentRequestAnalyticsVMLF33E.hk3cm(strPfJQSW01, payerPspName);
            }
            NUIvmoc nUIvmoc4 = this.reasonBottomSheet;
            if (nUIvmoc4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reasonBottomSheet");
                nUIvmoc4 = null;
            }
            nUIvmoc4.show(getParentFragmentManager(), NUIvmoc.class.getSimpleName());
        }
        if ((upiPendingRequestModel != null ? upiPendingRequestModel.getMandateDetails() : null) != null) {
            xUx1Ru("Create_decline_request_pop_up_bottomsheet");
        } else {
            xUx1Ru("decline_clicked");
        }
    }

    private final void nixfT0() {
        String payeeName;
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq5 = this.binding;
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq6 = null;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq5 = null;
        }
        TextView textView = w7Cnq5.zigsCJW;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        textView.setText((qChIE25g == null || (payeeName = qChIE25g.getPayeeName()) == null) ? null : net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(payeeName));
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq7 = this.binding;
        if (w7Cnq7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq7 = null;
        }
        TextView upiBankName = w7Cnq7.zigsCJW;
        Intrinsics.checkNotNullExpressionValue(upiBankName, "upiBankName");
        String string = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_payee_name);
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = this.upiPendingRequestModel;
        ExtensionsKt.mTWLV(upiBankName, string, qChIE25g2 != null ? qChIE25g2.getPayeeName() : null);
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq8 = this.binding;
        if (w7Cnq8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq8 = null;
        }
        TextView textView2 = w7Cnq8.i2VlO;
        int i10 = net.one97.paytm.moneytransfer.XR9Xco.upi_rupee;
        String string2 = getString(i10);
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g3 = this.upiPendingRequestModel;
        Intrinsics.checkNotNull(qChIE25g3);
        textView2.setText(string2 + net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(qChIE25g3.getAmount()));
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq9 = this.binding;
        if (w7Cnq9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq9 = null;
        }
        TextView textView3 = w7Cnq9.ca3iT;
        String string3 = getString(net.one97.paytm.moneytransfer.XR9Xco.request_money_upi_pending_dialog);
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g4 = this.upiPendingRequestModel;
        textView3.setText(string3 + (qChIE25g4 != null ? qChIE25g4.getPayeeVa() : null));
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq10 = this.binding;
        if (w7Cnq10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq10 = null;
        }
        TextView upiBankUpiid = w7Cnq10.ca3iT;
        Intrinsics.checkNotNullExpressionValue(upiBankUpiid, "upiBankUpiid");
        String string4 = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_upi_id);
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g5 = this.upiPendingRequestModel;
        ExtensionsKt.mTWLV(upiBankUpiid, string4, qChIE25g5 != null ? qChIE25g5.getPayeeVa() : null);
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq11 = this.binding;
        if (w7Cnq11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq11 = null;
        }
        PaytmButton paytmButton = w7Cnq11.cOkM2;
        int i11 = net.one97.paytm.moneytransfer.XR9Xco.upi_pay_format;
        String string5 = getString(i10);
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g6 = this.upiPendingRequestModel;
        Intrinsics.checkNotNull(qChIE25g6);
        paytmButton.setText(getString(i11, string5 + net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(qChIE25g6.getAmount())));
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq12 = this.binding;
        if (w7Cnq12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq12 = null;
        }
        PaytmButton upiPay = w7Cnq12.cOkM2;
        Intrinsics.checkNotNullExpressionValue(upiPay, "upiPay");
        String string6 = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_amount);
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g7 = this.upiPendingRequestModel;
        Intrinsics.checkNotNull(qChIE25g7);
        ExtensionsKt.mTWLV(upiPay, string6, net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(qChIE25g7.getAmount()));
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq13 = this.binding;
        if (w7Cnq13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq13 = null;
        }
        TextView upiMarkSpam = w7Cnq13.xnFvJEz;
        Intrinsics.checkNotNullExpressionValue(upiMarkSpam, "upiMarkSpam");
        String string7 = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_block_button);
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g8 = this.upiPendingRequestModel;
        ExtensionsKt.mTWLV(upiMarkSpam, string7, qChIE25g8 != null ? qChIE25g8.getPayeeName() : null);
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq14 = this.binding;
        if (w7Cnq14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            w7Cnq6 = w7Cnq14;
        }
        PaytmButton upiPay2 = w7Cnq6.cOkM2;
        Intrinsics.checkNotNullExpressionValue(upiPay2, "upiPay");
        String string8 = getResources().getString(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_pay_button);
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g9 = this.upiPendingRequestModel;
        Intrinsics.checkNotNull(qChIE25g9);
        ExtensionsKt.mTWLV(upiPay2, string8, net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(qChIE25g9.getAmount()));
    }

    private final void oTNo2(String flowName) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            PaytmActivity paytmActivity = (PaytmActivity) activity;
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            String str = this.pspName;
            if (str == null) {
                str = "";
            }
            Zj.LNd998w.zDWsfFRp(paytmActivity, rfq3aa8, true, true, flowName, "UpiMoneyPagerFragment", "", "", str, null, null, 1536, null);
        }
    }

    private final void showLoader() {
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq5 = this.binding;
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq6 = null;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq5 = null;
        }
        w7Cnq5.cOkM2.setEnabled(false);
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq7 = this.binding;
        if (w7Cnq7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq7 = null;
        }
        w7Cnq7.cOkM2.setVisibility(4);
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq8 = this.binding;
        if (w7Cnq8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq8 = null;
        }
        w7Cnq8.bBHqyf.setVisibility(4);
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq9 = this.binding;
        if (w7Cnq9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            w7Cnq6 = w7Cnq9;
        }
        LottieAnimationView upiProgressBar = w7Cnq6.ytgMq;
        Intrinsics.checkNotNullExpressionValue(upiProgressBar, "upiProgressBar");
        net.one97.paytm.upi.common.util.N1vNRFSd.eLbhX59K(upiProgressBar, true, true);
    }

    public static final void ujRx4Hw0(CWlPQz9u cWlPQz9u, View view) {
        String payerPspName;
        if (Qe.XbU7b.k1LND7E1(cWlPQz9u, null, 1, null) && cWlPQz9u.upiPendingRequestModel != null) {
            cWlPQz9u.k5jtefQd();
        }
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = cWlPQz9u.lF33E();
        if (paymentRequestAnalyticsVMLF33E != null) {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = cWlPQz9u.upiPendingRequestModel;
            if (qChIE25g == null || (payerPspName = qChIE25g.getPayerPspName()) == null) {
                payerPspName = "";
            }
            paymentRequestAnalyticsVMLF33E.znIff(payerPspName);
        }
    }

    public static final void wfoNLtWI(CWlPQz9u cWlPQz9u, View view) {
        String payerPspName;
        cWlPQz9u.showLoader();
        cWlPQz9u.verQq();
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = cWlPQz9u.upiPendingRequestModel;
        if ((qChIE25g != null ? qChIE25g.getMandateDetails() : null) != null) {
            cWlPQz9u.xUx1Ru("Create_proceed_cashier_sheet_clicked");
        } else {
            cWlPQz9u.xUx1Ru("pay_clicked");
        }
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = cWlPQz9u.lF33E();
        if (paymentRequestAnalyticsVMLF33E != null) {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = cWlPQz9u.upiPendingRequestModel;
            if (qChIE25g2 == null || (payerPspName = qChIE25g2.getPayerPspName()) == null) {
                payerPspName = "";
            }
            paymentRequestAnalyticsVMLF33E.mO2eijT(payerPspName);
        }
    }

    private final void xUx1Ru(String action) {
        String refCategory;
        if (this.upiPendingRequestModel != null) {
            Context context = getContext();
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
            if (qChIE25g == null || (refCategory = qChIE25g.getRefCategory()) == null) {
                refCategory = "";
            }
            String str = refCategory;
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = this.upiPendingRequestModel;
            Intrinsics.checkNotNull(qChIE25g2);
            String payeeVa = qChIE25g2.getPayeeVa();
            Intrinsics.checkNotNullExpressionValue(payeeVa, "getPayeeVa(...)");
            p746yj.Qq2TyU2J.zDWsfFRp(context, "upi_collect_pay_v1", action, "homepage_pop_up", str, "", payeeVa, "", "/mt_hompage_pop-up_screen", "TPAP_UPI");
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g3 = this.upiPendingRequestModel;
            if ((qChIE25g3 != null ? qChIE25g3.getMandateDetails() : null) != null) {
                Context context2 = getContext();
                net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g4 = this.upiPendingRequestModel;
                Intrinsics.checkNotNull(qChIE25g4);
                String refCategory2 = qChIE25g4.getRefCategory();
                Intrinsics.checkNotNullExpressionValue(refCategory2, "getRefCategory(...)");
                net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g5 = this.upiPendingRequestModel;
                Intrinsics.checkNotNull(qChIE25g5);
                String payeeVa2 = qChIE25g5.getPayeeVa();
                Intrinsics.checkNotNullExpressionValue(payeeVa2, "getPayeeVa(...)");
                p746yj.Qq2TyU2J.zDWsfFRp(context2, "/Automatic_Payment_Collect_Execution", action, "homepage_pop_up", refCategory2, "", payeeVa2, "", "/Automatic_Payment_Execution_request_pop-up", "TPAP_UPI");
            }
        }
    }

    public static final Unit zHXKq7(CWlPQz9u cWlPQz9u, Ge.MY3jR mY3jR) {
        String payerPspName;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g;
        String payerPspName2;
        cWlPQz9u.hideLoader();
        Ge.AAnYcst aAnYcstELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        int i10 = aAnYcstELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[aAnYcstELbhX59K.ordinal()];
        String str = "";
        if (i10 == 1) {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = cWlPQz9u.upiPendingRequestModel;
            if (qChIE25g2 != null && (qChIE25g = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a()) != null && StringsKt.equals(qChIE25g2.getTxnId(), qChIE25g.getTxnId(), true)) {
                cWlPQz9u.gPR8wSDL(qChIE25g);
            }
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = cWlPQz9u.lF33E();
            if (paymentRequestAnalyticsVMLF33E != null) {
                net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g3 = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a();
                if (qChIE25g3 != null && (payerPspName = qChIE25g3.getPayerPspName()) != null) {
                    str = payerPspName;
                }
                paymentRequestAnalyticsVMLF33E.fxjjp3L(true, str);
            }
        } else if (i10 == 2) {
            cWlPQz9u.oTNo2("collect_spam");
        } else if (i10 == 3) {
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E2 = cWlPQz9u.lF33E();
            if (paymentRequestAnalyticsVMLF33E2 != null) {
                net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g4 = (net.one97.paytm.pluginupi.common.model.transaction.QChIE25g) mY3jR.eszJ2B0a();
                if (qChIE25g4 != null && (payerPspName2 = qChIE25g4.getPayerPspName()) != null) {
                    str = payerPspName2;
                }
                paymentRequestAnalyticsVMLF33E2.fxjjp3L(false, str);
            }
            ExtensionsKt.gA0EO(cWlPQz9u.getContext(), net.one97.paytm.moneytransfer.XR9Xco.mt_block_req_error_message, 0, 2, null);
            FragmentActivity activity = cWlPQz9u.getActivity();
            if (activity != null) {
                activity.setResult(0);
            }
            FragmentActivity activity2 = cWlPQz9u.getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
        return Unit.INSTANCE;
    }

    private final void zqnm7T(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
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

    public final void aIDER(boolean isShow) {
        Bundle arguments = getArguments();
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq5 = null;
        String string = arguments != null ? arguments.getString("directJourney") : null;
        if (string == null || StringsKt.isBlank(string)) {
            if (isShow) {
                b2Rm3GCi();
                net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq6 = this.binding;
                if (w7Cnq6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    w7Cnq5 = w7Cnq6;
                }
                w7Cnq5.fdmP9GD.setVisibility(0);
                return;
            }
            b2Rm3GCi();
            net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq7 = this.binding;
            if (w7Cnq7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                w7Cnq5 = w7Cnq7;
            }
            w7Cnq5.fdmP9GD.setVisibility(4);
        }
    }

    public final void b2Rm3GCi() {
        Slide slide = new Slide(80);
        slide.nZaGFW(300L);
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq5 = this.binding;
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq6 = null;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq5 = null;
        }
        slide.ivfTYNl(w7Cnq5.fdmP9GD);
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq7 = this.binding;
        if (w7Cnq7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            w7Cnq6 = w7Cnq7;
        }
        androidx.transition.RFQ3AA8.aXYSYCVY(w7Cnq6.getRoot(), slide);
    }

    @Override // Qe.XbU7b, Le.AAnYcst
    public void d3penA(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        showLoader();
        String payerPspName = upiPendingRequestModel.getPayerPspName();
        if (payerPspName != null) {
            this.pspName = payerPspName;
            if (Zj.LNd998w.dUI84(Zj.LNd998w.eszJ2B0a, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, payerPspName, null, null, 12, null)) {
                PaymentRequestVM.vY04b(tGEOvI2(), upiPendingRequestModel, null, 2, null);
            } else {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
                PaytmActivity paytmActivity = (PaytmActivity) activity;
                LNd998w lNd998w = new LNd998w(upiPendingRequestModel);
                String payerDefaultAccRefId = upiPendingRequestModel.getPayerDefaultAccRefId();
                if (payerDefaultAccRefId == null) {
                    payerDefaultAccRefId = "";
                }
                Zj.LNd998w.zDWsfFRp(paytmActivity, lNd998w, true, false, ThreatDetectionStatus.VULN_ACTION_BLOCK, "Collect Popup", "deb check fail", "", payerPspName, payerDefaultAccRefId, null, RedirectTrail.MAX_SERIALIZED_LEN, null);
            }
        } else {
            PaymentRequestVM.vY04b(tGEOvI2(), upiPendingRequestModel, null, 2, null);
        }
        if (upiPendingRequestModel.getMandateDetails() != null) {
            xUx1Ru("Pending_mandate_decline_clicked");
        } else {
            xUx1Ru("blocked_Click_bottom_sheet");
        }
    }

    @Override // Qe.XbU7b, Le.MY3jR
    public void jMJwZ(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        p722xo.MY3jR mY3jRL67YuttP = l67YuttP();
        if (mY3jRL67YuttP != null) {
            mY3jRL67YuttP.mtvoSHYx(upiPendingRequestModel);
        }
        p746yj.Qq2TyU2J.zDWsfFRp(getContext(), "upi_collect_pay_v1", "block_clicked", "declined_clicked", "", "", "", "", "/mt_hompage_pop-up_screen", "TPAP_UPI");
    }

    @Override // Qe.XbU7b, Le.MY3jR
    public void jjhZYMmG(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        p722xo.MY3jR mY3jRL67YuttP = l67YuttP();
        if (mY3jRL67YuttP != null) {
            mY3jRL67YuttP.mtvoSHYx(upiPendingRequestModel);
        }
    }

    public final void k5jtefQd() {
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        if (qChIE25g != null) {
            aIDER(false);
            zqnm7T(qChIE25g);
            PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
            if (paymentRequestAnalyticsVMLF33E != null) {
                paymentRequestAnalyticsVMLF33E.pYrsb();
            }
        }
        xUx1Ru("block_clicked");
    }

    public final p722xo.MY3jR l67YuttP() {
        p722xo.MY3jR mY3jR = this.upiPaymentRequestListener;
        if (mY3jR == null) {
            return null;
        }
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("upiPaymentRequestListener");
        return null;
    }

    @Override // Qe.XbU7b, Le.MY3jR
    public void nQhc4EwB(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        p722xo.MY3jR mY3jRL67YuttP = l67YuttP();
        if (mY3jRL67YuttP != null) {
            mY3jRL67YuttP.d3penA(upiPendingRequestModel);
        }
    }

    @Override // Qe.XbU7b, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if ((context instanceof Activity) && (getActivity() instanceof p722xo.MY3jR)) {
            fc6oya3h.XbU7b activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.fragment.UpiPaymentRequestListener");
            this.upiPaymentRequestListener = (p722xo.MY3jR) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.binding = net.one97.paytm.moneytransfer.databinding.W7Cnq5.eLbhX59K(inflater);
        Bundle arguments = getArguments();
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq5 = null;
        String string = arguments != null ? arguments.getString("directJourney") : null;
        if (string != null && !StringsKt.isBlank(string)) {
            p331ko.MY3jR mY3jR = p331ko.MY3jR.eszJ2B0a;
            net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq6 = this.binding;
            if (w7Cnq6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                w7Cnq6 = null;
            }
            ConstraintLayout parentConst = w7Cnq6.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(parentConst, "parentConst");
            mY3jR.eszJ2B0a(parentConst);
        }
        net.one97.paytm.moneytransfer.databinding.W7Cnq5 w7Cnq7 = this.binding;
        if (w7Cnq7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            w7Cnq5 = w7Cnq7;
        }
        ConstraintLayout root = w7Cnq5.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // Qe.XbU7b, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            eKMa02P((PaymentRequestVM) new KpPYc30(activity, zQo6G()).eszJ2B0a(PaymentRequestVM.class));
            ncaY0ovd((PaymentRequestAnalyticsVM) new KpPYc30(activity).eszJ2B0a(PaymentRequestAnalyticsVM.class));
            egPsQi();
            initView();
            nixfT0();
            bbm3Ae8Q();
        }
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
        if (paymentRequestAnalyticsVMLF33E != null) {
            paymentRequestAnalyticsVMLF33E.bbHLTg0();
        }
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("directJourney") : null;
        if (string != null && !StringsKt.isBlank(string) && Qe.XbU7b.k1LND7E1(this, null, 1, null) && (qChIE25g = this.upiPendingRequestModel) != null) {
            Bundle arguments2 = getArguments();
            String string2 = arguments2 != null ? arguments2.getString("directJourney") : null;
            PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
            if (StringsKt.equals$default(string2, pYiNAdIe.tWvQZCn(), false, 2, null)) {
                pWVfDNv(qChIE25g);
            } else {
                Bundle arguments3 = getArguments();
                if (StringsKt.equals$default(arguments3 != null ? arguments3.getString("directJourney") : null, pYiNAdIe.jmqgT(), false, 2, null)) {
                    k5jtefQd();
                }
            }
        }
        if (UpiUtilsKT.eszJ2B0a.zgyCN88q("collect_post_payment")) {
            p497q7.Lx1jI.pYrsb(getActivity(), q7.Lx1jI.AAnYcst.Restricted);
        }
    }

    @Override // Qe.XbU7b, Le.AAnYcst
    public void pWVfDNv(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        showLoader();
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
        if (paymentRequestAnalyticsVMLF33E != null) {
            String payerPspName = upiPendingRequestModel.getPayerPspName();
            if (payerPspName == null) {
                payerPspName = "";
            }
            paymentRequestAnalyticsVMLF33E.kHUok5hr(payerPspName);
        }
        String payerPspName2 = upiPendingRequestModel.getPayerPspName();
        if (payerPspName2 == null) {
            PaymentRequestVM.pYrsb(tGEOvI2(), upiPendingRequestModel, null, 2, null);
            return;
        }
        this.pspName = payerPspName2;
        if (Zj.LNd998w.dUI84(Zj.LNd998w.eszJ2B0a, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, payerPspName2, null, null, 12, null)) {
            PaymentRequestVM.pYrsb(tGEOvI2(), upiPendingRequestModel, null, 2, null);
        } else {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
            PaytmActivity paytmActivity = (PaytmActivity) activity;
            N1vNRFSd n1vNRFSd = new N1vNRFSd(upiPendingRequestModel);
            String payerDefaultAccRefId = upiPendingRequestModel.getPayerDefaultAccRefId();
            Zj.LNd998w.zDWsfFRp(paytmActivity, n1vNRFSd, true, false, "Decline", "Collect Popup", "Deb", "", payerPspName2, payerDefaultAccRefId == null ? "" : payerDefaultAccRefId, null, RedirectTrail.MAX_SERIALIZED_LEN, null);
        }
        if (upiPendingRequestModel.getMandateDetails() != null) {
            xUx1Ru("Pending_mandate_decline_clicked");
        } else {
            xUx1Ru("decline_Click_bottom_sheet");
        }
    }

    @Override // Qe.XbU7b, Le.MY3jR
    public void pfHToxF(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel) {
        p722xo.MY3jR mY3jRL67YuttP;
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("directJourney") : null;
        if (string != null && !StringsKt.isBlank(string) && (mY3jRL67YuttP = l67YuttP()) != null) {
            mY3jRL67YuttP.kOOHmYh(upiPendingRequestModel);
        }
        aIDER(true);
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVMLF33E = lF33E();
        if (paymentRequestAnalyticsVMLF33E != null) {
            String strYNAwJdF4 = PYiNAdIe.eszJ2B0a.yNAwJdF4();
            String payerPspName = upiPendingRequestModel.getPayerPspName();
            if (payerPspName == null) {
                payerPspName = "";
            }
            PaymentRequestAnalyticsVM.lLajV96G(paymentRequestAnalyticsVMLF33E, strYNAwJdF4, false, payerPspName, 2, null);
        }
    }

    public final void verQq() {
        Context context = getContext();
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g = this.upiPendingRequestModel;
        Intrinsics.checkNotNull(qChIE25g);
        String payeeVa = qChIE25g.getPayeeVa();
        Intrinsics.checkNotNullExpressionValue(payeeVa, "getPayeeVa(...)");
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g2 = this.upiPendingRequestModel;
        Intrinsics.checkNotNull(qChIE25g2);
        p746yj.Qq2TyU2J.zDWsfFRp(context, "upi_collect_pay_v1", "screen_open", "homepage_pop_up", "", "", payeeVa, qChIE25g2.getAmount(), "/mt_enter_amt_screen", "TPAP_UPI");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25g3 = this.upiPendingRequestModel;
            if (qChIE25g3 != null) {
                CollectPaymentModelClass collectPaymentModelClassAXYSYCVY = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a.aXYSYCVY(qChIE25g3);
                collectPaymentModelClassAXYSYCVY.r5PETn(PYiNAdIe.eszJ2B0a.dL5WSOy());
                net.one97.paytm.moneytransfer.eas.helper.LNd998w.zDWsfFRp(net.one97.paytm.moneytransfer.eas.helper.LNd998w.eszJ2B0a, activity, collectPaymentModelClassAXYSYCVY, net.one97.paytm.upi.transaction.common.models.GU39Hcg.AAnYcst.INSTANCE, null, null, false, 48, null);
            }
            activity.finish();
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
