package Pe;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestVM;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0003R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"LPe/VI3TfJlk;", "LQe/AAnYcst;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "wPmIc", "()I", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initViews", "verQq", "Lnet/one97/paytm/moneytransfer/databinding/AAnYcst;", "pz7TsV", "Lnet/one97/paytm/moneytransfer/databinding/AAnYcst;", "binding", "dNE3s", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VI3TfJlk extends Qe.AAnYcst {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i2VlO = 8;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public net.one97.paytm.moneytransfer.databinding.AAnYcst binding;

    /* JADX INFO: renamed from: Pe.VI3TfJlk$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VI3TfJlk eszJ2B0a(Bundle bundle) {
            VI3TfJlk vI3TfJlk = new VI3TfJlk();
            vI3TfJlk.setArguments(bundle);
            return vI3TfJlk;
        }

        public Companion() {
        }
    }

    public static final void k5jtefQd(VI3TfJlk vI3TfJlk, View view) {
        vI3TfJlk.verQq();
    }

    public static final void oTNo2(VI3TfJlk vI3TfJlk, View view) {
        vI3TfJlk.verQq();
        Context context = vI3TfJlk.getContext();
        if (context != null) {
            DeepLinkData deepLinkData = new DeepLinkData();
            deepLinkData.setMUrlType(p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK);
            deepLinkData.setMFeatureType("block_users");
            net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().rrOpSI(context, deepLinkData);
        }
        vI3TfJlk.dismissAllowingStateLoss();
        FragmentActivity activity = vI3TfJlk.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void rVUZ0kT(VI3TfJlk vI3TfJlk, View view) {
        vI3TfJlk.verQq();
    }

    public final void initViews() {
        String strDUI84;
        String payeeName;
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        net.one97.paytm.moneytransfer.databinding.AAnYcst aAnYcst = this.binding;
        net.one97.paytm.moneytransfer.databinding.AAnYcst aAnYcst2 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        aAnYcst.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Pe.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VI3TfJlk.rVUZ0kT(this.njNibPNp, view);
            }
        });
        net.one97.paytm.moneytransfer.databinding.AAnYcst aAnYcst3 = this.binding;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst3 = null;
        }
        aAnYcst3.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: Pe.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VI3TfJlk.k5jtefQd(this.njNibPNp, view);
            }
        });
        net.one97.paytm.moneytransfer.databinding.AAnYcst aAnYcst4 = this.binding;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst4 = null;
        }
        aAnYcst4.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: Pe.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VI3TfJlk.oTNo2(this.njNibPNp, view);
            }
        });
        if (kizXFy() != null) {
            net.one97.paytm.moneytransfer.databinding.AAnYcst aAnYcst5 = this.binding;
            if (aAnYcst5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst5 = null;
            }
            TextView textView = aAnYcst5.fdmP9GD;
            int i10 = net.one97.paytm.moneytransfer.XR9Xco.format_block_user;
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25gKizXFy = kizXFy();
            if (qChIE25gKizXFy == null || (payeeName = qChIE25gKizXFy.getPayeeName()) == null || (strDUI84 = net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(payeeName)) == null) {
                strDUI84 = "";
            }
            String string = getString(i10, strDUI84);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(ExtensionsKt.f4bPf(string));
        }
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Boolean boolValueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean("block_user_cta_enable", false)) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                net.one97.paytm.moneytransfer.databinding.AAnYcst aAnYcst6 = this.binding;
                if (aAnYcst6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aAnYcst2 = aAnYcst6;
                }
                TextView tvBlockUserDeepLink = aAnYcst2.zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(tvBlockUserDeepLink, "tvBlockUserDeepLink");
                net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(tvBlockUserDeepLink);
                return;
            }
        }
        net.one97.paytm.moneytransfer.databinding.AAnYcst aAnYcst7 = this.binding;
        if (aAnYcst7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aAnYcst2 = aAnYcst7;
        }
        TextView tvBlockUserDeepLink2 = aAnYcst2.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(tvBlockUserDeepLink2, "tvBlockUserDeepLink");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(tvBlockUserDeepLink2);
    }

    @Override // Qe.AAnYcst, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (getParentFragment() == null || !(getParentFragment() instanceof Le.MY3jR)) {
            return;
        }
        androidx.lifecycle.RkdvoZ parentFragment = getParentFragment();
        Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.moneytransfer.collect.callback.PaymentReqDialogFragmentListener");
        eYV4OT((Le.MY3jR) parentFragment);
    }

    @Override // Sj.AAnYcst, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        net.one97.paytm.moneytransfer.databinding.AAnYcst aAnYcstELbhX59K = net.one97.paytm.moneytransfer.databinding.AAnYcst.eLbhX59K(inflater);
        this.binding = aAnYcstELbhX59K;
        if (aAnYcstELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcstELbhX59K = null;
        }
        ConstraintLayout root = aAnYcstELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // Qe.AAnYcst, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            xdu68((PaymentRequestVM) new KpPYc30(activity, nZA6mbkU()).eszJ2B0a(PaymentRequestVM.class));
            initViews();
        }
    }

    public final void verQq() {
        PaymentRequestVM paymentRequestVMNcaY0ovd = ncaY0ovd();
        if (paymentRequestVMNcaY0ovd != null) {
            paymentRequestVMNcaY0ovd.hOufK();
        }
        if (kizXFy() != null && yhZm6() != null) {
            Le.MY3jR mY3jRZQo6G = zQo6G();
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25gKizXFy = kizXFy();
            Intrinsics.checkNotNull(qChIE25gKizXFy);
            mY3jRZQo6G.nQhc4EwB(qChIE25gKizXFy);
        }
        dismissAllowingStateLoss();
    }

    @Override // Qe.AAnYcst, Sj.AAnYcst
    public int wPmIc() {
        return net.one97.paytm.moneytransfer.AXWzg4r.blocked_user_info_fragment;
    }
}
