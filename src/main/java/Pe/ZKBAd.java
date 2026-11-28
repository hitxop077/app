package Pe;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.KpPYc30;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestVM;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0003J\u001d\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"LPe/ZKBAd;", "LQe/AAnYcst;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "wPmIc", "()I", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initViews", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "upiPendingRequestModel", "LLe/MY3jR;", "paymentReqDialogFragmentListener", "bPMWP", "(Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;LLe/MY3jR;)V", "Lnet/one97/paytm/moneytransfer/databinding/AXWzg4r;", "pz7TsV", "Lnet/one97/paytm/moneytransfer/databinding/AXWzg4r;", "binding", "dNE3s", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ZKBAd extends Qe.AAnYcst {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i2VlO = 8;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public net.one97.paytm.moneytransfer.databinding.AXWzg4r binding;

    /* JADX INFO: renamed from: Pe.ZKBAd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ZKBAd eszJ2B0a() {
            return new ZKBAd();
        }

        public Companion() {
        }
    }

    public static final void y2LsG(ZKBAd zKBAd, View view) {
        Le.MY3jR mY3jRYhZm6;
        if (zKBAd.kizXFy() != null && zKBAd.yhZm6() != null && (mY3jRYhZm6 = zKBAd.yhZm6()) != null) {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25gKizXFy = zKBAd.kizXFy();
            Intrinsics.checkNotNull(qChIE25gKizXFy);
            mY3jRYhZm6.jjhZYMmG(qChIE25gKizXFy);
        }
        zKBAd.dismissAllowingStateLoss();
    }

    public final void bPMWP(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel, Le.MY3jR paymentReqDialogFragmentListener) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        Intrinsics.checkNotNullParameter(paymentReqDialogFragmentListener, "paymentReqDialogFragmentListener");
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putSerializable(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g.class.getSimpleName(), upiPendingRequestModel);
        eYV4OT(paymentReqDialogFragmentListener);
        setArguments(arguments);
    }

    public final void initViews() {
        net.one97.paytm.moneytransfer.databinding.AXWzg4r aXWzg4r = null;
        if (getContext() != null) {
            if (p497q7.LNd998w.akPTh9t().booleanValue()) {
                net.one97.paytm.moneytransfer.databinding.AXWzg4r aXWzg4r2 = this.binding;
                if (aXWzg4r2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aXWzg4r2 = null;
                }
                aXWzg4r2.gmzPK.setImageResource(net.one97.paytm.moneytransfer.NUIvmoc.ic_thumbs_decline_ultra);
            } else {
                net.one97.paytm.moneytransfer.databinding.AXWzg4r aXWzg4r3 = this.binding;
                if (aXWzg4r3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aXWzg4r3 = null;
                }
                aXWzg4r3.gmzPK.setImageResource(net.one97.paytm.moneytransfer.NUIvmoc.ic_thumbs_decline);
            }
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        net.one97.paytm.moneytransfer.databinding.AXWzg4r aXWzg4r4 = this.binding;
        if (aXWzg4r4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aXWzg4r = aXWzg4r4;
        }
        aXWzg4r.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Pe.GMtmhHQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZKBAd.y2LsG(this.njNibPNp, view);
            }
        });
    }

    @Override // Sj.AAnYcst, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        net.one97.paytm.moneytransfer.databinding.AXWzg4r aXWzg4rELbhX59K = net.one97.paytm.moneytransfer.databinding.AXWzg4r.eLbhX59K(inflater);
        this.binding = aXWzg4rELbhX59K;
        if (aXWzg4rELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aXWzg4rELbhX59K = null;
        }
        ConstraintLayout root = aXWzg4rELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // Qe.AAnYcst, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        xdu68((PaymentRequestVM) new KpPYc30(this, nZA6mbkU()).eszJ2B0a(PaymentRequestVM.class));
        initViews();
    }

    @Override // Qe.AAnYcst, Sj.AAnYcst
    public int wPmIc() {
        return net.one97.paytm.moneytransfer.AXWzg4r.payment_thankyou_options_fragment;
    }
}
