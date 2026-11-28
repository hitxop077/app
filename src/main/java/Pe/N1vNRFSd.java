package Pe;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"LPe/N1vNRFSd;", "LQe/AAnYcst;", "<init>", "()V", "", "initView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "LLe/AAnYcst;", "k5jtefQd", "()LLe/AAnYcst;", "", "action", "aDAs2Wj", "(Ljava/lang/String;)V", "Lnet/one97/paytm/moneytransfer/databinding/SFMiYa;", "pz7TsV", "Lnet/one97/paytm/moneytransfer/databinding/SFMiYa;", "actionSheetLayoutBinding", "dNE3s", "LLe/AAnYcst;", "paymentRequestCommonListeners", "i2VlO", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N1vNRFSd extends Qe.AAnYcst {

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zigsCJW = 8;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public Le.AAnYcst paymentRequestCommonListeners;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public net.one97.paytm.moneytransfer.databinding.SFMiYa actionSheetLayoutBinding;

    /* JADX INFO: renamed from: Pe.N1vNRFSd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd eszJ2B0a() {
            return new N1vNRFSd();
        }

        public Companion() {
        }
    }

    public static final void dtqdTx(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (frameLayout != null) {
            frameLayout.setBackground(null);
        }
    }

    private final void initView() {
        net.one97.paytm.moneytransfer.databinding.SFMiYa sFMiYa = this.actionSheetLayoutBinding;
        net.one97.paytm.moneytransfer.databinding.SFMiYa sFMiYa2 = null;
        if (sFMiYa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetLayoutBinding");
            sFMiYa = null;
        }
        sFMiYa.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: Pe.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                N1vNRFSd.oTNo2(this.njNibPNp, view);
            }
        });
        net.one97.paytm.moneytransfer.databinding.SFMiYa sFMiYa3 = this.actionSheetLayoutBinding;
        if (sFMiYa3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetLayoutBinding");
            sFMiYa3 = null;
        }
        sFMiYa3.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Pe.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                N1vNRFSd.verQq(this.njNibPNp, view);
            }
        });
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25gKizXFy = kizXFy();
        if (StringsKt.equals("02", qChIE25gKizXFy != null ? qChIE25gKizXFy.getRefCategory() : null, true)) {
            net.one97.paytm.moneytransfer.databinding.SFMiYa sFMiYa4 = this.actionSheetLayoutBinding;
            if (sFMiYa4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionSheetLayoutBinding");
            } else {
                sFMiYa2 = sFMiYa4;
            }
            sFMiYa2.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: Pe.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    N1vNRFSd.l67YuttP(this.njNibPNp, view);
                }
            });
        }
    }

    public static final void l67YuttP(N1vNRFSd n1vNRFSd, View view) {
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25gKizXFy;
        Le.AAnYcst aAnYcstK5jtefQd;
        if (Qe.AAnYcst.zECWbFJ(n1vNRFSd, null, 1, null) && (qChIE25gKizXFy = n1vNRFSd.kizXFy()) != null && (aAnYcstK5jtefQd = n1vNRFSd.k5jtefQd()) != null) {
            aAnYcstK5jtefQd.kHUok5hr(qChIE25gKizXFy);
        }
        n1vNRFSd.dismiss();
    }

    public static final void oTNo2(N1vNRFSd n1vNRFSd, View view) {
        Le.AAnYcst aAnYcstK5jtefQd;
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25gKizXFy = n1vNRFSd.kizXFy();
        if (qChIE25gKizXFy != null && (aAnYcstK5jtefQd = n1vNRFSd.k5jtefQd()) != null) {
            aAnYcstK5jtefQd.pfHToxF(qChIE25gKizXFy);
        }
        Bundle arguments = n1vNRFSd.getArguments();
        String string = arguments != null ? arguments.getString("directJourney") : null;
        if (string == null || StringsKt.isBlank(string)) {
            n1vNRFSd.dismiss();
            return;
        }
        FragmentActivity activity = n1vNRFSd.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void verQq(N1vNRFSd n1vNRFSd, View view) {
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25gKizXFy;
        Le.AAnYcst aAnYcstK5jtefQd;
        if (Qe.AAnYcst.zECWbFJ(n1vNRFSd, null, 1, null) && (qChIE25gKizXFy = n1vNRFSd.kizXFy()) != null && (aAnYcstK5jtefQd = n1vNRFSd.k5jtefQd()) != null) {
            aAnYcstK5jtefQd.d3penA(qChIE25gKizXFy);
        }
        n1vNRFSd.dismiss();
    }

    public final void aDAs2Wj(String action) {
        p746yj.Qq2TyU2J.zDWsfFRp(getContext(), "upi_collect_pay_v1", action, "payment_request_screen", "", "", "", "", "/mt_hompage_pop-up_screen", "TPAP_UPI");
    }

    public final Le.AAnYcst k5jtefQd() {
        Le.AAnYcst aAnYcst = this.paymentRequestCommonListeners;
        if (aAnYcst == null) {
            return null;
        }
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentRequestCommonListeners");
        return null;
    }

    @Override // Qe.AAnYcst, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (getParentFragment() == null || !(getParentFragment() instanceof Le.AAnYcst)) {
            return;
        }
        androidx.lifecycle.RkdvoZ parentFragment = getParentFragment();
        Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type net.one97.paytm.moneytransfer.collect.callback.PaymentReqFragmentListener");
        this.paymentRequestCommonListeners = (Le.AAnYcst) parentFragment;
    }

    @Override // Sj.AAnYcst, com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: Pe.MY3jR
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                N1vNRFSd.dtqdTx(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // Sj.AAnYcst, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        net.one97.paytm.moneytransfer.databinding.SFMiYa sFMiYaELbhX59K = net.one97.paytm.moneytransfer.databinding.SFMiYa.eLbhX59K(inflater);
        this.actionSheetLayoutBinding = sFMiYaELbhX59K;
        if (sFMiYaELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionSheetLayoutBinding");
            sFMiYaELbhX59K = null;
        }
        ConstraintLayout root = sFMiYaELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // Qe.AAnYcst, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        aDAs2Wj("bottom_sheet_screen_open");
    }
}
