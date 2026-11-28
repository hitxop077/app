package Pe;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestVM;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.upi.transaction.common.models.BlockedUserItem;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0003J\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"LPe/Kuh1mAB7;", "LQe/AAnYcst;", "<init>", "()V", "", "awwDYus", "oTNo2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "wPmIc", "()I", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initViews", "Lnet/one97/paytm/upi/transaction/common/models/AAnYcst;", "blockedUserItem", "verQq", "(Lnet/one97/paytm/upi/transaction/common/models/AAnYcst;)V", "bPMWP", "()Lnet/one97/paytm/upi/transaction/common/models/AAnYcst;", "Lnet/one97/paytm/moneytransfer/databinding/H8UuVVi;", "pz7TsV", "Lnet/one97/paytm/moneytransfer/databinding/H8UuVVi;", "binding", "dNE3s", "Lnet/one97/paytm/upi/transaction/common/models/AAnYcst;", "i2VlO", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Kuh1mAB7 extends Qe.AAnYcst {

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zigsCJW = 8;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public BlockedUserItem blockedUserItem;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public net.one97.paytm.moneytransfer.databinding.H8UuVVi binding;

    /* JADX INFO: renamed from: Pe.Kuh1mAB7$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Kuh1mAB7 eszJ2B0a() {
            return new Kuh1mAB7();
        }

        public Companion() {
        }
    }

    private final void awwDYus() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Boolean boolValueOf = arguments != null ? Boolean.valueOf(arguments.containsKey(BlockedUserItem.class.getSimpleName())) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                Bundle arguments2 = getArguments();
                Serializable serializable = arguments2 != null ? arguments2.getSerializable(BlockedUserItem.class.getSimpleName()) : null;
                Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.BlockedUserItem");
                this.blockedUserItem = (BlockedUserItem) serializable;
            }
        }
    }

    public static final void k5jtefQd(Kuh1mAB7 kuh1mAB7, View view) {
        kuh1mAB7.oTNo2();
    }

    private final void oTNo2() {
        PaymentRequestVM paymentRequestVMNcaY0ovd = ncaY0ovd();
        if (paymentRequestVMNcaY0ovd != null) {
            paymentRequestVMNcaY0ovd.m8rcW6();
        }
        dismissAllowingStateLoss();
    }

    public static final void rVUZ0kT(Kuh1mAB7 kuh1mAB7, View view) {
        kuh1mAB7.oTNo2();
    }

    public final BlockedUserItem bPMWP() {
        BlockedUserItem blockedUserItem = this.blockedUserItem;
        if (blockedUserItem == null) {
            return null;
        }
        if (blockedUserItem != null) {
            return blockedUserItem;
        }
        Intrinsics.throwUninitializedPropertyAccessException("blockedUserItem");
        return null;
    }

    public final void initViews() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        net.one97.paytm.moneytransfer.databinding.H8UuVVi h8UuVVi = this.binding;
        net.one97.paytm.moneytransfer.databinding.H8UuVVi h8UuVVi2 = null;
        if (h8UuVVi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            h8UuVVi = null;
        }
        h8UuVVi.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Pe.BgOcqi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Kuh1mAB7.rVUZ0kT(this.njNibPNp, view);
            }
        });
        net.one97.paytm.moneytransfer.databinding.H8UuVVi h8UuVVi3 = this.binding;
        if (h8UuVVi3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            h8UuVVi3 = null;
        }
        h8UuVVi3.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: Pe.FsJiNjAN
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Kuh1mAB7.k5jtefQd(this.njNibPNp, view);
            }
        });
        BlockedUserItem blockedUserItemBPMWP = bPMWP();
        if (blockedUserItemBPMWP != null) {
            net.one97.paytm.moneytransfer.databinding.H8UuVVi h8UuVVi4 = this.binding;
            if (h8UuVVi4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                h8UuVVi2 = h8UuVVi4;
            }
            TextView textView = h8UuVVi2.xINpNt2d;
            int i10 = net.one97.paytm.moneytransfer.XR9Xco.format_unblock_user;
            String strDUI84 = net.one97.paytm.pluginupi.common.utils.ZKBAd.dUI84(blockedUserItemBPMWP.getPayeeName());
            if (strDUI84 == null) {
                strDUI84 = "";
            }
            String string = getString(i10, strDUI84);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(ExtensionsKt.f4bPf(string));
        }
    }

    @Override // Sj.AAnYcst, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        net.one97.paytm.moneytransfer.databinding.H8UuVVi h8UuVViELbhX59K = net.one97.paytm.moneytransfer.databinding.H8UuVVi.eLbhX59K(inflater);
        this.binding = h8UuVViELbhX59K;
        if (h8UuVViELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            h8UuVViELbhX59K = null;
        }
        ConstraintLayout root = h8UuVViELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // Qe.AAnYcst, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        awwDYus();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            xdu68((PaymentRequestVM) new KpPYc30(activity, nZA6mbkU()).eszJ2B0a(PaymentRequestVM.class));
            initViews();
        }
    }

    public final void verQq(BlockedUserItem blockedUserItem) {
        Intrinsics.checkNotNullParameter(blockedUserItem, "blockedUserItem");
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putSerializable(BlockedUserItem.class.getSimpleName(), blockedUserItem);
        setArguments(arguments);
    }

    @Override // Qe.AAnYcst, Sj.AAnYcst
    public int wPmIc() {
        return net.one97.paytm.moneytransfer.AXWzg4r.unblocked_user_info_fragment;
    }
}
