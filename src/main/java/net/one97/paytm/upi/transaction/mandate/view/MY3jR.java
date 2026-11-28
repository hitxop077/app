package net.one97.paytm.upi.transaction.mandate.view;

import Do.N1vNRFSd;
import Hj.LNd998w;
import Io.MandateDefaultResponseModelPlugin;
import Zo.CreateMandateUiModelPlugin;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.Lx1jI;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.databinding.FragmentDefferedMandatePosttxnBinding;
import net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MandateConfirmationViewModel;
import net.one97.paytm.upi.transaction.mandate.utils.W7Cnq5;
import net.one97.paytm.upi.transaction.mandate.view.model.PendingMandatePagerItemViewModel;
import net.one97.paytm.upi.transaction.mandate.viewmodels.MandatePostTransactionViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\t*\u0001:\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u001f\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/view/MY3jR;", "LDo/N1vNRFSd;", "<init>", "()V", "", "aDAs2Wj", "setAdapter", "Landroidx/databinding/VI3TfJlk;", "kizXFy", "()Landroidx/databinding/VI3TfJlk;", "initViews", "", "zECWbFJ", "()Z", "", "oBgel", "()Ljava/lang/String;", "zQo6G", "wPmIc", "zHXKq7", "Lnet/one97/paytm/upi/databinding/FragmentDefferedMandatePosttxnBinding;", "oTNo2", "()Lnet/one97/paytm/upi/databinding/FragmentDefferedMandatePosttxnBinding;", "l67YuttP", "wfoNLtWI", "Ljava/util/ArrayList;", "LZo/AAnYcst;", "Lkotlin/collections/ArrayList;", "dtqdTx", "()Ljava/util/ArrayList;", "Lnet/one97/paytm/upi/transaction/mandate/viewmodels/MandatePostTransactionViewModel;", "xINpNt2d", "Lnet/one97/paytm/upi/transaction/mandate/viewmodels/MandatePostTransactionViewModel;", "postTxnViewModel", "Lnet/one97/paytm/upi/transaction/mandate/confirmation/viewmodel/MandateConfirmationViewModel;", "fdmP9GD", "Lnet/one97/paytm/upi/transaction/mandate/confirmation/viewmodel/MandateConfirmationViewModel;", "mandateConfirmationViewModel", "Lnet/one97/paytm/upi/transaction/mandate/view/model/PendingMandatePagerItemViewModel;", "vskcqLTQ", "Lnet/one97/paytm/upi/transaction/mandate/view/model/PendingMandatePagerItemViewModel;", "pendingMandatePagerItemViewModel", "LHj/LNd998w;", "pz7TsV", "LHj/LNd998w;", "mandateSource", "LZo/MY3jR;", "dNE3s", "LZo/MY3jR;", "createMandateData", "LIo/W7Cnq5;", "i2VlO", "LIo/W7Cnq5;", "createMandateStatus", "LYo/MY3jR;", "zigsCJW", "LYo/MY3jR;", "mandateStatusDetailAdapter", "net/one97/paytm/upi/transaction/mandate/view/MY3jR$AAnYcst", "ca3iT", "Lkotlin/Lazy;", "verQq", "()Lnet/one97/paytm/upi/transaction/mandate/view/MY3jR$AAnYcst;", "callback", "bBHqyf", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends N1vNRFSd {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy callback = LazyKt.lazy(new Function0() { // from class: Xo.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return net.one97.paytm.upi.transaction.mandate.view.MY3jR.k5jtefQd(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public CreateMandateUiModelPlugin createMandateData;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public MandateConfirmationViewModel mandateConfirmationViewModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public MandateDefaultResponseModelPlugin createMandateStatus;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public LNd998w mandateSource;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public MandatePostTransactionViewModel postTxnViewModel;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Yo.MY3jR mandateStatusDetailAdapter;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Yo.AAnYcst {
        public AAnYcst() {
        }

        @Override // Yo.AAnYcst
        public void eszJ2B0a() {
            Context context = MY3jR.this.getContext();
            if (context != null) {
                QChIE25g.zDWsfFRp().ivfTYNl().rrOpSI(context, null);
            }
            FragmentActivity activity = MY3jR.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.view.MY3jR$MY3jR, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Fragment eszJ2B0a(MandateDefaultResponseModelPlugin mandateDefaultResponseModel, CreateMandateUiModelPlugin createMandateUIData, LNd998w source) {
            Intrinsics.checkNotNullParameter(mandateDefaultResponseModel, "mandateDefaultResponseModel");
            Intrinsics.checkNotNullParameter(createMandateUIData, "createMandateUIData");
            Intrinsics.checkNotNullParameter(source, "source");
            MY3jR mY3jR = new MY3jR();
            Bundle bundle = new Bundle();
            bundle.putSerializable("create_mandate_response_model", mandateDefaultResponseModel);
            bundle.putSerializable("create_mandate_data", createMandateUIData);
            bundle.putSerializable("mandate_source", source);
            mY3jR.setArguments(bundle);
            return mY3jR;
        }

        public Companion() {
        }
    }

    private final void aDAs2Wj() {
        Application application;
        FragmentActivity activity = getActivity();
        if (activity == null || (application = activity.getApplication()) == null) {
            return;
        }
        this.postTxnViewModel = (MandatePostTransactionViewModel) new KpPYc30(this).eszJ2B0a(MandatePostTransactionViewModel.class);
        this.mandateConfirmationViewModel = (MandateConfirmationViewModel) new KpPYc30(this, new W7Cnq5(application)).eszJ2B0a(MandateConfirmationViewModel.class);
        this.pendingMandatePagerItemViewModel = (PendingMandatePagerItemViewModel) new KpPYc30(this).eszJ2B0a(PendingMandatePagerItemViewModel.class);
        MandateConfirmationViewModel mandateConfirmationViewModel = this.mandateConfirmationViewModel;
        MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateConfirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        LNd998w lNd998w = this.mandateSource;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            lNd998w = null;
        }
        mandateConfirmationViewModel.um2Aw(lNd998w);
        MandatePostTransactionViewModel mandatePostTransactionViewModel = this.postTxnViewModel;
        if (mandatePostTransactionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
            mandatePostTransactionViewModel = null;
        }
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin2 = this.createMandateStatus;
        if (mandateDefaultResponseModelPlugin2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateStatus");
        } else {
            mandateDefaultResponseModelPlugin = mandateDefaultResponseModelPlugin2;
        }
        mandatePostTransactionViewModel.mO2eijT(createMandateUiModelPlugin, mandateDefaultResponseModelPlugin);
    }

    public static final void iQdQxA(MY3jR mY3jR, View view) {
        FragmentActivity activity = mY3jR.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final AAnYcst k5jtefQd(MY3jR mY3jR) {
        return mY3jR.new AAnYcst();
    }

    private final void setAdapter() {
        if (this.mandateStatusDetailAdapter == null) {
            this.mandateStatusDetailAdapter = new Yo.MY3jR(new ArrayList(), verQq());
        }
        RecyclerView recyclerView = oTNo2().rvMandateStatus;
        Yo.MY3jR mY3jR = this.mandateStatusDetailAdapter;
        Yo.MY3jR mY3jR2 = null;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateStatusDetailAdapter");
            mY3jR = null;
        }
        recyclerView.setAdapter(mY3jR);
        Yo.MY3jR mY3jR3 = this.mandateStatusDetailAdapter;
        if (mY3jR3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateStatusDetailAdapter");
        } else {
            mY3jR2 = mY3jR3;
        }
        mY3jR2.q1ORKN(dtqdTx());
    }

    public final ArrayList dtqdTx() {
        ArrayList arrayList = new ArrayList();
        String strCeTXybVl = VVpVRy.ceTXybVl(UpiGTMLoader.pv6OM().rxiMtKDl());
        Context context = getContext();
        if (context != null) {
            Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(context, Lx1jI.ic_tick);
            String string = getString(Gyx10a.mandate_status_payment_received);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(Gyx10a.mandate_status_payment_received_desc, strCeTXybVl);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(new Zo.AAnYcst(drawableAXYSYCVY, string, string2, true, false, 16, null));
            Drawable drawableAXYSYCVY2 = epklhjf.MY3jR.aXYSYCVY(context, Lx1jI.upi_bg_inactive_blue);
            String string3 = getString(Gyx10a.mandate_accept_payment_request);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            int i10 = Gyx10a.mandate_accept_payment_request_desc;
            CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
            if (createMandateUiModelPlugin == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin = null;
            }
            String string4 = getString(i10, createMandateUiModelPlugin.getPayeeAccountName());
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            arrayList.add(new Zo.AAnYcst(drawableAXYSYCVY2, string3, string4, true, true));
            Drawable drawableAXYSYCVY3 = epklhjf.MY3jR.aXYSYCVY(context, Lx1jI.circle_grey);
            String string5 = getString(Gyx10a.mandate_automatic_payment_setup);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            String string6 = getString(Gyx10a.mandate_successfull_payment_desc);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            arrayList.add(new Zo.AAnYcst(drawableAXYSYCVY3, string5, string6, false, false, 16, null));
        }
        return arrayList;
    }

    @Override // Do.N1vNRFSd
    public void initViews() {
        l67YuttP();
        wfoNLtWI();
        aDAs2Wj();
        zHXKq7();
    }

    @Override // Do.N1vNRFSd
    public VI3TfJlk kizXFy() {
        FragmentDefferedMandatePosttxnBinding fragmentDefferedMandatePosttxnBindingInflate = FragmentDefferedMandatePosttxnBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentDefferedMandatePosttxnBindingInflate, "inflate(...)");
        return fragmentDefferedMandatePosttxnBindingInflate;
    }

    public final void l67YuttP() {
        Bundle arguments = getArguments();
        CreateMandateUiModelPlugin createMandateUiModelPlugin = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("create_mandate_data") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.view.model.CreateMandateUiModelPlugin");
        this.createMandateData = (CreateMandateUiModelPlugin) serializable;
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable("create_mandate_response_model") : null;
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateDefaultResponseModelPlugin");
        this.createMandateStatus = (MandateDefaultResponseModelPlugin) serializable2;
        Bundle arguments3 = getArguments();
        Serializable serializable3 = arguments3 != null ? arguments3.getSerializable("mandate_source") : null;
        Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.constants.MandateSource");
        this.mandateSource = (LNd998w) serializable3;
        FragmentDefferedMandatePosttxnBinding fragmentDefferedMandatePosttxnBindingOTNo2 = oTNo2();
        CreateMandateUiModelPlugin createMandateUiModelPlugin2 = this.createMandateData;
        if (createMandateUiModelPlugin2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
        } else {
            createMandateUiModelPlugin = createMandateUiModelPlugin2;
        }
        fragmentDefferedMandatePosttxnBindingOTNo2.setUiData(createMandateUiModelPlugin);
        oTNo2().executePendingBindings();
    }

    @Override // Do.N1vNRFSd
    public String oBgel() {
        return "/IPO_create_post-transaction";
    }

    public final FragmentDefferedMandatePosttxnBinding oTNo2() {
        VI3TfJlk vI3TfJlkMEx3H = mEx3H();
        FragmentDefferedMandatePosttxnBinding fragmentDefferedMandatePosttxnBinding = vI3TfJlkMEx3H instanceof FragmentDefferedMandatePosttxnBinding ? (FragmentDefferedMandatePosttxnBinding) vI3TfJlkMEx3H : null;
        if (fragmentDefferedMandatePosttxnBinding != null) {
            return fragmentDefferedMandatePosttxnBinding;
        }
        FragmentDefferedMandatePosttxnBinding fragmentDefferedMandatePosttxnBindingInflate = FragmentDefferedMandatePosttxnBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentDefferedMandatePosttxnBindingInflate, "inflate(...)");
        return fragmentDefferedMandatePosttxnBindingInflate;
    }

    public final AAnYcst verQq() {
        return (AAnYcst) this.callback.getValue();
    }

    @Override // Do.N1vNRFSd
    public String wPmIc() {
        return zECWbFJ() ? "/IPO_create_post-transaction" : "/Automatic_Payment_create_post-transaction";
    }

    public final void wfoNLtWI() {
        String string;
        oTNo2().ivBackArrow.setOnClickListener(new View.OnClickListener() { // from class: Xo.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.upi.transaction.mandate.view.MY3jR.iQdQxA(this.njNibPNp, view);
            }
        });
        TextView textView = oTNo2().amountInWords;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        CreateMandateUiModelPlugin createMandateUiModelPlugin2 = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        if (Intrinsics.areEqual(createMandateUiModelPlugin.getMandateConfirmationUiModel().getAmountRule(), "MAX")) {
            int i10 = Gyx10a.mt_amount_in_words_placeholder;
            CreateMandateUiModelPlugin createMandateUiModelPlugin3 = this.createMandateData;
            if (createMandateUiModelPlugin3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin3 = null;
            }
            string = getString(i10, net.one97.paytm.upi.common.util.AAnYcst.aXYSYCVY(createMandateUiModelPlugin3.getAmount()));
            Intrinsics.checkNotNull(string);
        } else {
            String strDUI84 = ZKBAd.dUI84(getString(Gyx10a.label_upi_mandate_upto));
            int i11 = Gyx10a.mt_amount_in_words_placeholder;
            CreateMandateUiModelPlugin createMandateUiModelPlugin4 = this.createMandateData;
            if (createMandateUiModelPlugin4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin4 = null;
            }
            string = strDUI84 + " " + getString(i11, net.one97.paytm.upi.common.util.AAnYcst.aXYSYCVY(createMandateUiModelPlugin4.getAmount()));
        }
        textView.setText(string);
        TextView uptoPlaceHolder = oTNo2().uptoPlaceHolder;
        Intrinsics.checkNotNullExpressionValue(uptoPlaceHolder, "uptoPlaceHolder");
        CreateMandateUiModelPlugin createMandateUiModelPlugin5 = this.createMandateData;
        if (createMandateUiModelPlugin5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
        } else {
            createMandateUiModelPlugin2 = createMandateUiModelPlugin5;
        }
        ExtensionsKt.c1pvtY(uptoPlaceHolder, Intrinsics.areEqual(createMandateUiModelPlugin2.getMandateConfirmationUiModel().getAmountRule(), "MAX"));
        setAdapter();
    }

    @Override // Do.N1vNRFSd
    public boolean zECWbFJ() {
        MandatePostTransactionViewModel mandatePostTransactionViewModel = this.postTxnViewModel;
        if (mandatePostTransactionViewModel == null) {
            return false;
        }
        if (mandatePostTransactionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
            mandatePostTransactionViewModel = null;
        }
        return mandatePostTransactionViewModel.pRC4y().getMandateConfirmationUiModel().isIPOTxn();
    }

    public final void zHXKq7() {
        String strZ3luKc = UpiGTMLoader.pv6OM().z3luKc();
        String str = p497q7.Lx1jI.oZ7qYn(getActivity(), ((Object) strZ3luKc) + VVpVRy.q1ORKN(getActivity())) + "&child_site_id=" + p497q7.LNd998w.uYRSwDm() + "&site_id=" + p497q7.LNd998w.fIz14cTt();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            QChIE25g.zDWsfFRp().ivfTYNl().fIz14cTt(oTNo2().bottomBarLayout, null, str, activity, null);
        }
    }

    @Override // Do.N1vNRFSd
    public String zQo6G() {
        return "/Automatic_Payment_create_post-transaction";
    }
}
