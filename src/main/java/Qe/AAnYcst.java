package Qe;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RkdvoZ;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestVM;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;
import net.one97.paytm.pluginupi.common.model.transaction.YcaGN;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.upi.transaction.common.models.BlockedUserItem;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010 \u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020&2\b\b\u0002\u0010%\u001a\u00020$¢\u0006\u0004\b'\u0010(R\"\u0010.\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0010\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010#\"\u0004\b>\u0010?R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006B"}, d2 = {"LQe/AAnYcst;", "LSj/AAnYcst;", "LLe/AAnYcst;", "<init>", "()V", "", "awwDYus", "", "wPmIc", "()I", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM;", "ncaY0ovd", "()Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM;", "Landroid/view/View;", SFConstants.VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "kizXFy", "()Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "upiPendingRequestModel", "", "screenName", "LLe/MY3jR;", "paymentReqDialogFragmentListener", "directJourney", "sxFvHXY", "(Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;Ljava/lang/String;LLe/MY3jR;Ljava/lang/String;)V", "yhZm6", "()LLe/MY3jR;", "Lnet/one97/paytm/pluginupi/common/utils/IMpOqqn$MY3jR;", "onDialogDismissListener", "", "oBgel", "(Lnet/one97/paytm/pluginupi/common/utils/IMpOqqn$MY3jR;)Z", "gmzPK", "Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM;", "eKMa02P", "xdu68", "(Lnet/one97/paytm/moneytransfer/collect/viewmodel/PaymentRequestVM;)V", "viewModel", "LCe/N1vNRFSd;", "zYD7SXW6", "LCe/N1vNRFSd;", "nZA6mbkU", "()LCe/N1vNRFSd;", "setViewModelFactory", "(LCe/N1vNRFSd;)V", "viewModelFactory", "LLe/RFQ3AA8;", "xINpNt2d", "LLe/RFQ3AA8;", "callBackListener", "fdmP9GD", "LLe/MY3jR;", "zQo6G", "eYV4OT", "(LLe/MY3jR;)V", "vskcqLTQ", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AAnYcst extends Sj.AAnYcst implements Le.AAnYcst {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Le.MY3jR paymentReqDialogFragmentListener;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PaymentRequestVM viewModel;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public QChIE25g upiPendingRequestModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Le.RFQ3AA8 callBackListener;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Ce.N1vNRFSd viewModelFactory;

    public AAnYcst() {
        super(true, false);
    }

    private final void awwDYus() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Boolean boolValueOf = arguments != null ? Boolean.valueOf(arguments.containsKey(QChIE25g.class.getSimpleName())) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                Bundle arguments2 = getArguments();
                Serializable serializable = arguments2 != null ? arguments2.getSerializable(QChIE25g.class.getSimpleName()) : null;
                Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.transaction.UpiPluginPendingRequestModel");
                this.upiPendingRequestModel = (QChIE25g) serializable;
            }
        }
    }

    public static /* synthetic */ boolean zECWbFJ(AAnYcst aAnYcst, IMpOqqn.MY3jR mY3jR, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkIsOnline");
        }
        if ((i10 & 1) != 0) {
            mY3jR = new IMpOqqn.MY3jR() { // from class: Qe.MY3jR
                @Override // net.one97.paytm.pluginupi.common.utils.IMpOqqn.MY3jR
                public final void onDialogDismissed() {
                    AAnYcst.tGEOvI2();
                }
            };
        }
        return aAnYcst.oBgel(mY3jR);
    }

    @Override // Le.AAnYcst
    public void b1ka9(YcaGN ycaGN) {
        Le.AAnYcst.MY3jR.uTIfLNK0(this, ycaGN);
    }

    @Override // Le.AAnYcst
    public void d3penA(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.eLbhX59K(this, qChIE25g);
    }

    public final PaymentRequestVM eKMa02P() {
        PaymentRequestVM paymentRequestVM = this.viewModel;
        if (paymentRequestVM != null) {
            return paymentRequestVM;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void eYV4OT(Le.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.paymentReqDialogFragmentListener = mY3jR;
    }

    @Override // Le.MY3jR
    public void iKLSkMU1(String str, QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.zPJpxWz(this, str, qChIE25g);
    }

    @Override // Le.MY3jR
    public void jMJwZ(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.osx7Pl0E(this, qChIE25g);
    }

    @Override // Le.MY3jR
    public void jjhZYMmG(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.qLLw0g(this, qChIE25g);
    }

    @Override // Le.MY3jR
    public void k3b39g5(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.zDWsfFRp(this, qChIE25g);
    }

    @Override // Le.AAnYcst
    public void kHUok5hr(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.dUI84(this, qChIE25g);
    }

    public final QChIE25g kizXFy() {
        QChIE25g qChIE25g = this.upiPendingRequestModel;
        if (qChIE25g == null) {
            return null;
        }
        if (qChIE25g != null) {
            return qChIE25g;
        }
        Intrinsics.throwUninitializedPropertyAccessException("upiPendingRequestModel");
        return null;
    }

    @Override // Le.AAnYcst
    public void lfkSI(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.oZ7qYn(this, qChIE25g);
    }

    @Override // Le.MY3jR
    public void nQhc4EwB(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.aXYSYCVY(this, qChIE25g);
    }

    public final Ce.N1vNRFSd nZA6mbkU() {
        Ce.N1vNRFSd n1vNRFSd = this.viewModelFactory;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final PaymentRequestVM ncaY0ovd() {
        if (this.viewModel != null) {
            return eKMa02P();
        }
        return null;
    }

    public final boolean oBgel(IMpOqqn.MY3jR onDialogDismissListener) {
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

    @Override // Le.AAnYcst
    public void oG3PNj(BlockedUserItem blockedUserItem) {
        Le.AAnYcst.MY3jR.uYRSwDm(this, blockedUserItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Je.LNd998w.aXYSYCVY().oZ7qYn(this);
        if (context instanceof Le.RFQ3AA8) {
            this.callBackListener = (Le.RFQ3AA8) context;
            return;
        }
        if (context instanceof Le.MY3jR) {
            eYV4OT((Le.MY3jR) context);
        } else if (getParentFragment() instanceof Le.MY3jR) {
            RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.moneytransfer.collect.callback.PaymentReqDialogFragmentListener");
            eYV4OT((Le.MY3jR) parentFragment);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        awwDYus();
    }

    @Override // Le.AAnYcst
    public void pWVfDNv(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.ivfTYNl(this, qChIE25g);
    }

    @Override // Le.MY3jR
    public void pfHToxF(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.eszJ2B0a(this, qChIE25g);
    }

    public final void sxFvHXY(QChIE25g upiPendingRequestModel, String screenName, Le.MY3jR paymentReqDialogFragmentListener, String directJourney) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(paymentReqDialogFragmentListener, "paymentReqDialogFragmentListener");
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putSerializable(QChIE25g.class.getSimpleName(), upiPendingRequestModel);
        arguments.putSerializable("screen_open", screenName);
        arguments.putString("directJourney", directJourney);
        eYV4OT(paymentReqDialogFragmentListener);
        setArguments(arguments);
    }

    @Override // Sj.AAnYcst
    public int wPmIc() {
        return -1;
    }

    public void xcLzV(String str) {
        Le.AAnYcst.MY3jR.rjljd6i(this, str);
    }

    public final void xdu68(PaymentRequestVM paymentRequestVM) {
        Intrinsics.checkNotNullParameter(paymentRequestVM, "<set-?>");
        this.viewModel = paymentRequestVM;
    }

    public final Le.MY3jR yhZm6() {
        if (this.paymentReqDialogFragmentListener != null) {
            return zQo6G();
        }
        return null;
    }

    public final Le.MY3jR zQo6G() {
        Le.MY3jR mY3jR = this.paymentReqDialogFragmentListener;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentReqDialogFragmentListener");
        return null;
    }

    @Override // Le.AAnYcst
    public void zY0gbzI(QChIE25g qChIE25g) {
        Le.AAnYcst.MY3jR.q1ORKN(this, qChIE25g);
    }

    public static final void tGEOvI2() {
    }
}
