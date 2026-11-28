package Qe;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.collect.view.activity.PaymentReqActivity;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestAnalyticsVM;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestVM;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;
import net.one97.paytm.pluginupi.common.model.transaction.YcaGN;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.transaction.common.models.BlockedUserItem;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u001d\u001a\u00020\u00072&\u0010\u001c\u001a\"\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0018j\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010#\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J/\u0010%\u001a\"\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0018j\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u001bH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b(\u0010)R\"\u0010/\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\f\"\u0004\b-\u0010.R\"\u00105\u001a\u00020\r8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u000f\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R$\u0010H\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GRB\u0010M\u001a\"\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0018j\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010&\"\u0004\bL\u0010\u001e¨\u0006N"}, d2 = {"LQe/XbU7b;", "Landroidx/fragment/app/Fragment;", "LLe/AAnYcst;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM;", "zECWbFJ", "()Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM;", "Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestAnalyticsVM;", "lF33E", "()Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestAnalyticsVM;", "LLe/RFQ3AA8;", "oBgel", "()LLe/RFQ3AA8;", "Lnet/one97/paytm/pluginupi/common/utils/IMpOqqn$MY3jR;", "onDialogDismissListener", "", "fNlKEW8", "(Lnet/one97/paytm/pluginupi/common/utils/IMpOqqn$MY3jR;)Z", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", Item.CTA_URL_TYPE_MAP, "nZA6mbkU", "(Ljava/util/HashMap;)V", "Landroid/view/View;", SFConstants.VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "dxmdhl6", "()Ljava/util/HashMap;", "message", "showToast", "(Ljava/lang/String;)V", "njNibPNp", "Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM;", "tGEOvI2", "eKMa02P", "(Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM;)V", "viewModel", "vo5p9AUA", "Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestAnalyticsVM;", "wPmIc", "ncaY0ovd", "(Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestAnalyticsVM;)V", "analyticsViewModel", "LCe/N1vNRFSd;", "gmzPK", "LCe/N1vNRFSd;", "zQo6G", "()LCe/N1vNRFSd;", "setViewModelFactory", "(LCe/N1vNRFSd;)V", "viewModelFactory", "zYD7SXW6", "LLe/RFQ3AA8;", "callBackListener", "LPj/AAnYcst;", "xINpNt2d", "LPj/AAnYcst;", "getInstrumentationTrace", "()LPj/AAnYcst;", "setInstrumentationTrace", "(LPj/AAnYcst;)V", "instrumentationTrace", "fdmP9GD", "Ljava/util/HashMap;", "oXxpXY", "kizXFy", "hawkeyeTraceMap", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class XbU7b extends Fragment implements Le.AAnYcst {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public HashMap hawkeyeTraceMap;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Ce.N1vNRFSd viewModelFactory;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PaymentRequestVM viewModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public PaymentRequestAnalyticsVM analyticsViewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Pj.AAnYcst instrumentationTrace;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Le.RFQ3AA8 callBackListener;

    public static /* synthetic */ boolean k1LND7E1(XbU7b xbU7b, IMpOqqn.MY3jR mY3jR, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkIsOnline");
        }
        if ((i10 & 1) != 0) {
            mY3jR = new IMpOqqn.MY3jR() { // from class: Qe.N1vNRFSd
                @Override // net.one97.paytm.pluginupi.common.utils.IMpOqqn.MY3jR
                public final void onDialogDismissed() {
                    XbU7b.mEx3H();
                }
            };
        }
        return xbU7b.fNlKEW8(mY3jR);
    }

    public static final HTDmd yhZm6(View v10, HTDmd insets) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = insets.osx7Pl0E(HTDmd.VI3TfJlk.aXYSYCVY() | HTDmd.VI3TfJlk.oZ7qYn());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E, "getInsets(...)");
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E2 = insets.osx7Pl0E(HTDmd.VI3TfJlk.eLbhX59K());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E2, "getInsets(...)");
        int iMax = Math.max(n1vNRFSdOsx7Pl0E.zDWsfFRp, n1vNRFSdOsx7Pl0E2.zDWsfFRp);
        v10.setPadding(n1vNRFSdOsx7Pl0E.eszJ2B0a, n1vNRFSdOsx7Pl0E.aXYSYCVY, n1vNRFSdOsx7Pl0E.eLbhX59K, iMax);
        return insets;
    }

    public void b1ka9(YcaGN ycaGN) {
        Le.AAnYcst.MY3jR.uTIfLNK0(this, ycaGN);
    }

    public void d3penA(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.eLbhX59K(this, qChIE25g);
    }

    /* JADX INFO: renamed from: dxmdhl6, reason: from getter */
    public HashMap getHawkeyeTraceMap() {
        return this.hawkeyeTraceMap;
    }

    public final void eKMa02P(PaymentRequestVM paymentRequestVM) {
        Intrinsics.checkNotNullParameter(paymentRequestVM, "<set-?>");
        this.viewModel = paymentRequestVM;
    }

    public final boolean fNlKEW8(IMpOqqn.MY3jR onDialogDismissListener) {
        Intrinsics.checkNotNullParameter(onDialogDismissListener, "onDialogDismissListener");
        if (Gyx10a.sVizei(getContext()) || getActivity() == null) {
            return true;
        }
        FragmentActivity activity = getActivity();
        Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            return true;
        }
        IMpOqqn.qLLw0g(getActivity(), getString(XR9Xco.no_connection), getString(XR9Xco.mt_no_internet_message), false, getString(XR9Xco.f3944ok), onDialogDismissListener);
        return false;
    }

    public void iKLSkMU1(String str, QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.zPJpxWz(this, str, qChIE25g);
    }

    public void jMJwZ(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.osx7Pl0E(this, qChIE25g);
    }

    public void jjhZYMmG(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.qLLw0g(this, qChIE25g);
    }

    public void k3b39g5(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.zDWsfFRp(this, qChIE25g);
    }

    public void kHUok5hr(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.dUI84(this, qChIE25g);
    }

    public final void kizXFy(HashMap map) {
        this.hawkeyeTraceMap = map;
    }

    public final PaymentRequestAnalyticsVM lF33E() {
        if (this.analyticsViewModel != null) {
            return wPmIc();
        }
        return null;
    }

    public void lfkSI(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.oZ7qYn(this, qChIE25g);
    }

    public void nQhc4EwB(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.aXYSYCVY(this, qChIE25g);
    }

    public final void nZA6mbkU(HashMap map) {
        Pj.RFQ3AA8.eszJ2B0a.dUI84();
        if (map != null) {
            Pj.AAnYcst aAnYcst = new Pj.AAnYcst(map, "PaymentReq");
            this.instrumentationTrace = aAnYcst;
            aAnYcst.startTrace();
        }
    }

    public final void ncaY0ovd(PaymentRequestAnalyticsVM paymentRequestAnalyticsVM) {
        Intrinsics.checkNotNullParameter(paymentRequestAnalyticsVM, "<set-?>");
        this.analyticsViewModel = paymentRequestAnalyticsVM;
    }

    public final Le.RFQ3AA8 oBgel() {
        Le.RFQ3AA8 rfq3aa8 = this.callBackListener;
        if (rfq3aa8 == null) {
            return null;
        }
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("callBackListener");
        return null;
    }

    public void oG3PNj(BlockedUserItem blockedUserItem) {
        Le.AAnYcst.MY3jR.uYRSwDm(this, blockedUserItem);
    }

    public final HashMap oXxpXY() {
        return this.hawkeyeTraceMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Je.LNd998w.aXYSYCVY().osx7Pl0E(this);
        if (context instanceof PaymentReqActivity) {
            this.callBackListener = (Le.RFQ3AA8) context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        B7egvu.oG3PNj(view, new RNKsLmd() { // from class: Qe.LNd998w
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view2, HTDmd hTDmd) {
                return XbU7b.yhZm6(view2, hTDmd);
            }
        });
        nZA6mbkU(getHawkeyeTraceMap());
    }

    public void pWVfDNv(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.ivfTYNl(this, qChIE25g);
    }

    public void pfHToxF(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.eszJ2B0a(this, qChIE25g);
    }

    public final void showToast(String message) {
        if (getContext() == null || !isAdded() || message == null || StringsKt.isBlank(message)) {
            return;
        }
        try {
            Context context = getContext();
            if (message == null) {
                message = getString(XR9Xco.some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
            }
            Toast.makeText(context, message, 0).show();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public final PaymentRequestVM tGEOvI2() {
        PaymentRequestVM paymentRequestVM = this.viewModel;
        if (paymentRequestVM != null) {
            return paymentRequestVM;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final PaymentRequestAnalyticsVM wPmIc() {
        PaymentRequestAnalyticsVM paymentRequestAnalyticsVM = this.analyticsViewModel;
        if (paymentRequestAnalyticsVM != null) {
            return paymentRequestAnalyticsVM;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
        return null;
    }

    @Override // Le.AAnYcst
    public void xcLzV(String str) {
        Le.AAnYcst.MY3jR.rjljd6i(this, str);
    }

    public final PaymentRequestVM zECWbFJ() {
        if (this.viewModel != null) {
            return tGEOvI2();
        }
        return null;
    }

    public final Ce.N1vNRFSd zQo6G() {
        Ce.N1vNRFSd n1vNRFSd = this.viewModelFactory;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void zY0gbzI(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.q1ORKN(this, qChIE25g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mEx3H() {
    }
}
