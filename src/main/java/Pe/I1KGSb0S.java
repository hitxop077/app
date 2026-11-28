package Pe;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestVM;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, d2 = {"LPe/I1KGSb0S;", "LQe/XbU7b;", "<init>", "()V", "", "aDAs2Wj", "", "show", "dtqdTx", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "initViews", "Lnet/one97/paytm/pluginupi/common/model/transaction/YcaGN;", "piTransactionModelV2", "b1ka9", "(Lnet/one97/paytm/pluginupi/common/model/transaction/YcaGN;)V", "l67YuttP", "LOe/JQAVH;", "bPMWP", "()LOe/JQAVH;", "Lnet/one97/paytm/moneytransfer/databinding/NUIvmoc;", "vskcqLTQ", "Lnet/one97/paytm/moneytransfer/databinding/NUIvmoc;", "binding", "pz7TsV", "LOe/JQAVH;", "receivedPaymentAdapter", "dNE3s", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I1KGSb0S extends Qe.XbU7b {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i2VlO = 8;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Oe.JQAVH receivedPaymentAdapter;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public net.one97.paytm.moneytransfer.databinding.NUIvmoc binding;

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
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public LNd998w(Function1 function) {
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

    /* JADX INFO: renamed from: Pe.I1KGSb0S$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final I1KGSb0S eszJ2B0a() {
            return new I1KGSb0S();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends RecyclerView.AXWzg4r {
        public RFQ3AA8() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            ArrayList arrayListQLLw0g;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            int itemCount = I1KGSb0S.this.bPMWP().getItemCount();
            net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc = I1KGSb0S.this.binding;
            net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc2 = null;
            if (nUIvmoc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                nUIvmoc = null;
            }
            RecyclerView.VI3TfJlk layoutManager = nUIvmoc.ca3iT.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
            net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc3 = I1KGSb0S.this.binding;
            if (nUIvmoc3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                nUIvmoc3 = null;
            }
            RecyclerView.VI3TfJlk layoutManager2 = nUIvmoc3.ca3iT.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findFirstVisibleItemPosition();
            if (iFindFirstVisibleItemPosition != -1 && (arrayListQLLw0g = I1KGSb0S.this.bPMWP().qLLw0g()) != null && !arrayListQLLw0g.isEmpty() && iFindFirstVisibleItemPosition < I1KGSb0S.this.bPMWP().qLLw0g().size()) {
                net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc4 = I1KGSb0S.this.binding;
                if (nUIvmoc4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    nUIvmoc2 = nUIvmoc4;
                }
                nUIvmoc2.bBHqyf.setText(net.one97.paytm.pluginupi.common.utils.ZTkvew3.z3luKc(((net.one97.paytm.pluginupi.common.model.transaction.YcaGN) I1KGSb0S.this.bPMWP().qLLw0g().get(iFindFirstVisibleItemPosition)).getDate()));
            }
            int transactionRequestThreshold = I1KGSb0S.this.tGEOvI2().getTransactionRequestThreshold() / 3;
            if (iFindLastVisibleItemPosition >= (itemCount >= transactionRequestThreshold ? itemCount - transactionRequestThreshold : transactionRequestThreshold - itemCount)) {
                I1KGSb0S.this.tGEOvI2().vtWRdB6(I1KGSb0S.this.tGEOvI2().getTransactionRequestPageNumber());
            }
        }
    }

    private final void aDAs2Wj() {
        net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc = this.binding;
        net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc2 = null;
        if (nUIvmoc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            nUIvmoc = null;
        }
        Group groupNoRequestFound = nUIvmoc.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(groupNoRequestFound, "groupNoRequestFound");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(groupNoRequestFound);
        net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc3 = this.binding;
        if (nUIvmoc3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            nUIvmoc3 = null;
        }
        Group groupRequestFound = nUIvmoc3.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(groupRequestFound, "groupRequestFound");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(groupRequestFound);
        net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc4 = this.binding;
        if (nUIvmoc4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            nUIvmoc4 = null;
        }
        net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(nUIvmoc4.sRtu3PUY);
        net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc5 = this.binding;
        if (nUIvmoc5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            nUIvmoc2 = nUIvmoc5;
        }
        LottieAnimationView upiProgressBar = nUIvmoc2.sRtu3PUY;
        Intrinsics.checkNotNullExpressionValue(upiProgressBar, "upiProgressBar");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(upiProgressBar);
    }

    private final void dtqdTx(boolean show) {
        net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc = null;
        if (show) {
            net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc2 = this.binding;
            if (nUIvmoc2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                nUIvmoc2 = null;
            }
            Group groupNoRequestFound = nUIvmoc2.xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(groupNoRequestFound, "groupNoRequestFound");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(groupNoRequestFound);
            net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc3 = this.binding;
            if (nUIvmoc3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                nUIvmoc = nUIvmoc3;
            }
            Group groupRequestFound = nUIvmoc.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(groupRequestFound, "groupRequestFound");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(groupRequestFound);
            return;
        }
        net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc4 = this.binding;
        if (nUIvmoc4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            nUIvmoc4 = null;
        }
        Group groupNoRequestFound2 = nUIvmoc4.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(groupNoRequestFound2, "groupNoRequestFound");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(groupNoRequestFound2);
        net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc5 = this.binding;
        if (nUIvmoc5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            nUIvmoc = nUIvmoc5;
        }
        Group groupRequestFound2 = nUIvmoc.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(groupRequestFound2, "groupRequestFound");
        net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(groupRequestFound2);
    }

    public static final void k5jtefQd(I1KGSb0S i1KGSb0S, View view) {
        i1KGSb0S.aDAs2Wj();
        if (Qe.XbU7b.k1LND7E1(i1KGSb0S, null, 1, null)) {
            i1KGSb0S.bPMWP().q1ORKN(new ArrayList());
            i1KGSb0S.tGEOvI2().vtWRdB6(0);
        }
    }

    public static final Unit oTNo2(I1KGSb0S i1KGSb0S, Ge.MY3jR mY3jR) {
        net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc = null;
        Ge.AAnYcst aAnYcstELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        int i10 = aAnYcstELbhX59K == null ? -1 : AAnYcst.eszJ2B0a[aAnYcstELbhX59K.ordinal()];
        if (i10 == 1) {
            i1KGSb0S.aDAs2Wj();
        } else if (i10 == 2) {
            net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc2 = i1KGSb0S.binding;
            if (nUIvmoc2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                nUIvmoc2 = null;
            }
            LottieAnimationView upiProgressBar = nUIvmoc2.sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(upiProgressBar, "upiProgressBar");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(upiProgressBar);
            Collection collection = (Collection) mY3jR.eszJ2B0a();
            if (collection == null || collection.isEmpty()) {
                i1KGSb0S.bPMWP().q1ORKN(new ArrayList());
                i1KGSb0S.dtqdTx(true);
            } else {
                ArrayList arrayListQLLw0g = i1KGSb0S.bPMWP().qLLw0g();
                if (arrayListQLLw0g == null || arrayListQLLw0g.isEmpty()) {
                    Oe.JQAVH jqavhBPMWP = i1KGSb0S.bPMWP();
                    Object objEszJ2B0a = mY3jR.eszJ2B0a();
                    Intrinsics.checkNotNull(objEszJ2B0a);
                    jqavhBPMWP.q1ORKN((ArrayList) objEszJ2B0a);
                    net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc3 = i1KGSb0S.binding;
                    if (nUIvmoc3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        nUIvmoc = nUIvmoc3;
                    }
                    TextView textView = nUIvmoc.bBHqyf;
                    Object objEszJ2B0a2 = mY3jR.eszJ2B0a();
                    Intrinsics.checkNotNull(objEszJ2B0a2);
                    textView.setText(net.one97.paytm.pluginupi.common.utils.ZTkvew3.z3luKc(((net.one97.paytm.pluginupi.common.model.transaction.YcaGN) ((ArrayList) objEszJ2B0a2).get(0)).getDate()));
                } else {
                    Oe.JQAVH jqavhBPMWP2 = i1KGSb0S.bPMWP();
                    Object objEszJ2B0a3 = mY3jR.eszJ2B0a();
                    Intrinsics.checkNotNull(objEszJ2B0a3);
                    jqavhBPMWP2.rjljd6i((ArrayList) objEszJ2B0a3);
                }
                i1KGSb0S.dtqdTx(false);
            }
        } else if (i10 != 3) {
            net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc4 = i1KGSb0S.binding;
            if (nUIvmoc4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                nUIvmoc = nUIvmoc4;
            }
            LottieAnimationView upiProgressBar2 = nUIvmoc.sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(upiProgressBar2, "upiProgressBar");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(upiProgressBar2);
            i1KGSb0S.dtqdTx(true);
        } else {
            net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc5 = i1KGSb0S.binding;
            if (nUIvmoc5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                nUIvmoc = nUIvmoc5;
            }
            LottieAnimationView upiProgressBar3 = nUIvmoc.sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(upiProgressBar3, "upiProgressBar");
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(upiProgressBar3);
            i1KGSb0S.bPMWP().q1ORKN(new ArrayList());
            i1KGSb0S.dtqdTx(true);
        }
        return Unit.INSTANCE;
    }

    public static final void rVUZ0kT(I1KGSb0S i1KGSb0S, View view) {
        FragmentActivity activity = i1KGSb0S.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final void verQq(I1KGSb0S i1KGSb0S) {
        FragmentActivity activity = i1KGSb0S.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // Qe.XbU7b, Le.AAnYcst
    public void b1ka9(net.one97.paytm.pluginupi.common.model.transaction.YcaGN piTransactionModelV2) {
        Intrinsics.checkNotNullParameter(piTransactionModelV2, "piTransactionModelV2");
        Je.MY3jR.aXYSYCVY(getContext(), "mt_p2p_new_v99", "history_list_item_clicked", "/mt_p2p_ac_bal_history", "", "", "");
        String txnId = piTransactionModelV2.getTxnId();
        if (txnId == null || StringsKt.isBlank(txnId)) {
            net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().checkDeepLinking(getContext(), "paytmmp://cash_wallet?featuretype=cash_ledger");
            return;
        }
        net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().checkDeepLinking(getContext(), "paytmmp://cash_wallet?featuretype=cash_ledger&tab=payment_history&id=" + piTransactionModelV2.getTxnId() + "&streamSource=UPI");
    }

    public final Oe.JQAVH bPMWP() {
        if (this.receivedPaymentAdapter == null) {
            l67YuttP();
        }
        Oe.JQAVH jqavh = this.receivedPaymentAdapter;
        if (jqavh != null) {
            return jqavh;
        }
        Intrinsics.throwUninitializedPropertyAccessException("receivedPaymentAdapter");
        return null;
    }

    public final void initViews() {
        net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc = this.binding;
        net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc2 = null;
        if (nUIvmoc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            nUIvmoc = null;
        }
        nUIvmoc.pz7TsV.setOnClickListener(new View.OnClickListener() { // from class: Pe.EY5bX
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                I1KGSb0S.rVUZ0kT(this.njNibPNp, view);
            }
        });
        net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc3 = this.binding;
        if (nUIvmoc3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            nUIvmoc3 = null;
        }
        nUIvmoc3.i2VlO.setOnClickListener(new View.OnClickListener() { // from class: Pe.Qq2TyU2J
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                I1KGSb0S.k5jtefQd(this.njNibPNp, view);
            }
        });
        l67YuttP();
        tGEOvI2().getTransactionList().observe(getViewLifecycleOwner(), new LNd998w(new Function1() { // from class: Pe.AfGFIA
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return I1KGSb0S.oTNo2(this.njNibPNp, (Ge.MY3jR) obj);
            }
        }));
        aDAs2Wj();
        if (fNlKEW8(new net.one97.paytm.pluginupi.common.utils.IMpOqqn.MY3jR() { // from class: Pe.RNKsLmd
            @Override // net.one97.paytm.pluginupi.common.utils.IMpOqqn.MY3jR
            public final void onDialogDismissed() {
                I1KGSb0S.verQq(this.eszJ2B0a);
            }
        })) {
            tGEOvI2().vtWRdB6(0);
        }
        net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc4 = this.binding;
        if (nUIvmoc4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            nUIvmoc2 = nUIvmoc4;
        }
        nUIvmoc2.ca3iT.addOnScrollListener(new RFQ3AA8());
    }

    public final void l67YuttP() {
        if (this.receivedPaymentAdapter == null) {
            this.receivedPaymentAdapter = new Oe.JQAVH(new ArrayList(), this);
            net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc = this.binding;
            Oe.JQAVH jqavh = null;
            if (nUIvmoc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                nUIvmoc = null;
            }
            nUIvmoc.ca3iT.setLayoutManager(new LinearLayoutManager(getContext()));
            net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmoc2 = this.binding;
            if (nUIvmoc2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                nUIvmoc2 = null;
            }
            RecyclerView recyclerView = nUIvmoc2.ca3iT;
            Oe.JQAVH jqavh2 = this.receivedPaymentAdapter;
            if (jqavh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("receivedPaymentAdapter");
            } else {
                jqavh = jqavh2;
            }
            recyclerView.setAdapter(jqavh);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        net.one97.paytm.moneytransfer.databinding.NUIvmoc nUIvmocELbhX59K = net.one97.paytm.moneytransfer.databinding.NUIvmoc.eLbhX59K(inflater);
        this.binding = nUIvmocELbhX59K;
        if (nUIvmocELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            nUIvmocELbhX59K = null;
        }
        ConstraintLayout constraintLayoutAXYSYCVY = nUIvmocELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutAXYSYCVY, "getRoot(...)");
        return constraintLayoutAXYSYCVY;
    }

    @Override // Qe.XbU7b, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            eKMa02P((PaymentRequestVM) new KpPYc30(activity, zQo6G()).eszJ2B0a(PaymentRequestVM.class));
            initViews();
        }
    }
}
