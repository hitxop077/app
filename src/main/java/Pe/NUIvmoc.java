package Pe;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestVM;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 72\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010&J#\u0010)\u001a\u00020\u00042\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"LPe/NUIvmoc;", "LQe/AAnYcst;", "<init>", "()V", "", "initViews", "setAdapter", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "y2LsG", "()Ljava/util/ArrayList;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "wPmIc", "()I", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "reason", "xcLzV", "(Ljava/lang/String;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;", "upiPendingRequestModel", "LLe/MY3jR;", "paymentReqDialogFragmentListener", "oTNo2", "(Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;LLe/MY3jR;)V", "_request", "verQq", "(Lnet/one97/paytm/pluginupi/common/model/transaction/QChIE25g;Ljava/lang/String;)V", "", "showThankYouFragment", "rVUZ0kT", "(ZLjava/lang/String;)V", "Lnet/one97/paytm/moneytransfer/databinding/U080F;", "pz7TsV", "Lnet/one97/paytm/moneytransfer/databinding/U080F;", "binding", "LOe/AAnYcst;", "dNE3s", "LOe/AAnYcst;", "paymentBlockReasonsAdapter", "LPe/ZKBAd;", "i2VlO", "LPe/ZKBAd;", "thankYouDeclinedBottomSheet", "zigsCJW", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NUIvmoc extends Qe.AAnYcst {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public Oe.AAnYcst paymentBlockReasonsAdapter;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ZKBAd thankYouDeclinedBottomSheet;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public net.one97.paytm.moneytransfer.databinding.U080F binding;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ca3iT = 8;

    /* JADX INFO: renamed from: Pe.NUIvmoc$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NUIvmoc eszJ2B0a() {
            return new NUIvmoc();
        }

        public Companion() {
        }
    }

    public static final void bPMWP(NUIvmoc nUIvmoc, View view) {
        Le.MY3jR mY3jRYhZm6;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25gKizXFy = nUIvmoc.kizXFy();
        if (qChIE25gKizXFy != null && (mY3jRYhZm6 = nUIvmoc.yhZm6()) != null) {
            mY3jRYhZm6.k3b39g5(qChIE25gKizXFy);
        }
        k5jtefQd(nUIvmoc, false, null, 3, null);
        nUIvmoc.dismissAllowingStateLoss();
    }

    private final void initViews() {
        String strDUI84;
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        net.one97.paytm.moneytransfer.databinding.U080F u080f = this.binding;
        net.one97.paytm.moneytransfer.databinding.U080F u080f2 = null;
        if (u080f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            u080f = null;
        }
        u080f.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Pe.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NUIvmoc.bPMWP(this.njNibPNp, view);
            }
        });
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25gKizXFy = kizXFy();
        if (qChIE25gKizXFy != null) {
            net.one97.paytm.moneytransfer.databinding.U080F u080f3 = this.binding;
            if (u080f3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                u080f2 = u080f3;
            }
            TextView textView = u080f2.fdmP9GD;
            int i10 = net.one97.paytm.moneytransfer.XR9Xco.format_decline_subheader;
            String payeeName = qChIE25gKizXFy.getPayeeName();
            if (payeeName == null || (strDUI84 = net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(payeeName)) == null) {
                strDUI84 = "";
            }
            String string = getString(i10, strDUI84);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(ExtensionsKt.f4bPf(string));
        }
        setAdapter();
    }

    public static /* synthetic */ void k5jtefQd(NUIvmoc nUIvmoc, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            str = "";
        }
        nUIvmoc.rVUZ0kT(z10, str);
    }

    private final void setAdapter() {
        this.paymentBlockReasonsAdapter = new Oe.AAnYcst(new ArrayList(), this);
        net.one97.paytm.moneytransfer.databinding.U080F u080f = this.binding;
        Oe.AAnYcst aAnYcst = null;
        if (u080f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            u080f = null;
        }
        u080f.gmzPK.setLayoutManager(new LinearLayoutManager(getContext()));
        net.one97.paytm.moneytransfer.databinding.U080F u080f2 = this.binding;
        if (u080f2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            u080f2 = null;
        }
        RecyclerView recyclerView = u080f2.gmzPK;
        Oe.AAnYcst aAnYcst2 = this.paymentBlockReasonsAdapter;
        if (aAnYcst2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentBlockReasonsAdapter");
            aAnYcst2 = null;
        }
        recyclerView.setAdapter(aAnYcst2);
        Oe.AAnYcst aAnYcst3 = this.paymentBlockReasonsAdapter;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentBlockReasonsAdapter");
        } else {
            aAnYcst = aAnYcst3;
        }
        aAnYcst.qLLw0g(y2LsG());
    }

    private final ArrayList y2LsG() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(net.one97.paytm.moneytransfer.XR9Xco.reason_option_one));
        arrayList.add(getString(net.one97.paytm.moneytransfer.XR9Xco.reason_option_two));
        arrayList.add(getString(net.one97.paytm.moneytransfer.XR9Xco.reason_option_three));
        return arrayList;
    }

    public final void oTNo2(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g upiPendingRequestModel, Le.MY3jR paymentReqDialogFragmentListener) {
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

    @Override // Sj.AAnYcst, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        net.one97.paytm.moneytransfer.databinding.U080F u080fELbhX59K = net.one97.paytm.moneytransfer.databinding.U080F.eLbhX59K(inflater);
        this.binding = u080fELbhX59K;
        if (u080fELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            u080fELbhX59K = null;
        }
        ConstraintLayout root = u080fELbhX59K.getRoot();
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

    public final void rVUZ0kT(boolean showThankYouFragment, String reason) {
        if (kizXFy() == null || yhZm6() == null) {
            return;
        }
        if (showThankYouFragment) {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25gKizXFy = kizXFy();
            if (qChIE25gKizXFy != null) {
                verQq(qChIE25gKizXFy, reason);
                return;
            }
            return;
        }
        Le.MY3jR mY3jRYhZm6 = yhZm6();
        if (mY3jRYhZm6 != null) {
            net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25gKizXFy2 = kizXFy();
            Intrinsics.checkNotNull(qChIE25gKizXFy2);
            mY3jRYhZm6.jMJwZ(qChIE25gKizXFy2);
        }
    }

    public final void verQq(net.one97.paytm.pluginupi.common.model.transaction.QChIE25g _request, String reason) {
        if (this.thankYouDeclinedBottomSheet == null) {
            this.thankYouDeclinedBottomSheet = ZKBAd.INSTANCE.eszJ2B0a();
        }
        ZKBAd zKBAd = this.thankYouDeclinedBottomSheet;
        if (zKBAd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thankYouDeclinedBottomSheet");
            zKBAd = null;
        }
        if (!zKBAd.isVisible()) {
            ZKBAd zKBAd2 = this.thankYouDeclinedBottomSheet;
            if (zKBAd2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thankYouDeclinedBottomSheet");
                zKBAd2 = null;
            }
            Le.MY3jR mY3jRYhZm6 = yhZm6();
            if (mY3jRYhZm6 == null) {
                mY3jRYhZm6 = this;
            }
            zKBAd2.bPMWP(_request, mY3jRYhZm6);
            ZKBAd zKBAd3 = this.thankYouDeclinedBottomSheet;
            if (zKBAd3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("thankYouDeclinedBottomSheet");
                zKBAd3 = null;
            }
            FragmentActivity activity = getActivity();
            FragmentManager supportFragmentManager = activity != null ? activity.getSupportFragmentManager() : null;
            Intrinsics.checkNotNull(supportFragmentManager);
            zKBAd3.show(supportFragmentManager, ZKBAd.class.getSimpleName());
            dismissAllowingStateLoss();
        }
        p746yj.Qq2TyU2J.zDWsfFRp(getContext(), "upi_collect_pay_v1", "feedback_bottom_sheet", "", "", reason, "", "", "/mt_hompage_pop-up_screen", "TPAP_UPI");
    }

    @Override // Qe.AAnYcst, Sj.AAnYcst
    public int wPmIc() {
        return net.one97.paytm.moneytransfer.AXWzg4r.payment_decline_options_fragment;
    }

    @Override // Qe.AAnYcst, Le.AAnYcst
    public void xcLzV(String reason) {
        Le.MY3jR mY3jRYhZm6;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!Qe.AAnYcst.zECWbFJ(this, null, 1, null)) {
            dismissAllowingStateLoss();
            return;
        }
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25gKizXFy = kizXFy();
        if (qChIE25gKizXFy != null && (mY3jRYhZm6 = yhZm6()) != null) {
            mY3jRYhZm6.iKLSkMU1(reason, qChIE25gKizXFy);
        }
        rVUZ0kT(true, reason);
    }
}
