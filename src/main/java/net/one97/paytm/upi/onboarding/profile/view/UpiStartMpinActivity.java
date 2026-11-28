package net.one97.paytm.upi.onboarding.profile.view;

import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.upi.onboarding.profile.viewmodel.UpiStartMpinViewModel;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/view/UpiStartMpinActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "fdmP9GD", "xINpNt2d", "", "pspName", "vo5p9AUA", "(Ljava/lang/String;)V", "", "isError", "data", "clTxnId", "gmzPK", "(ZLjava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/upi/onboarding/profile/viewmodel/UpiStartMpinViewModel;", "njNibPNp", "Lnet/one97/paytm/upi/onboarding/profile/viewmodel/UpiStartMpinViewModel;", "viewModel", "Ljava/lang/String;", p524r4.HicDZW.KEY_ACC_REF_ID, "txnId", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiStartMpinActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public UpiStartMpinViewModel viewModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String accRefId = "";

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String txnId = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Zj.RFQ3AA8 {
        public MY3jR() {
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            UpiStartMpinActivity.this.gmzPK(true, "isDeviceBind error", "");
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            O0DWnU.eszJ2B0a("StartMpinScreenTag", "onDeviceBinded: " + z10);
            if (!z10) {
                UpiStartMpinActivity.this.gmzPK(true, "isDeviceBind false", "");
                return;
            }
            UpiStartMpinViewModel upiStartMpinViewModel = UpiStartMpinActivity.this.viewModel;
            if (upiStartMpinViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                upiStartMpinViewModel = null;
            }
            UpiStartMpinActivity upiStartMpinActivity = UpiStartMpinActivity.this;
            upiStartMpinViewModel.p5ixf7A(upiStartMpinActivity, upiStartMpinActivity.accRefId, UpiStartMpinActivity.this.txnId);
        }
    }

    public static final Unit i2VlO(UpiStartMpinActivity upiStartMpinActivity, UpiStartMpinViewModel.AAnYcst aAnYcst) {
        if (aAnYcst instanceof UpiStartMpinViewModel.AAnYcst.C2061AAnYcst) {
            UpiStartMpinViewModel.AAnYcst.C2061AAnYcst c2061AAnYcst = (UpiStartMpinViewModel.AAnYcst.C2061AAnYcst) aAnYcst;
            O0DWnU.eszJ2B0a("StartMpinScreenTag", "Error State message: " + c2061AAnYcst.eszJ2B0a());
            upiStartMpinActivity.gmzPK(true, c2061AAnYcst.eszJ2B0a(), "");
        } else if (aAnYcst instanceof UpiStartMpinViewModel.AAnYcst.RFQ3AA8) {
            O0DWnU.eszJ2B0a("StartMpinScreenTag", "data State");
            UpiStartMpinViewModel.AAnYcst.RFQ3AA8 rfq3aa8 = (UpiStartMpinViewModel.AAnYcst.RFQ3AA8) aAnYcst;
            upiStartMpinActivity.gmzPK(false, rfq3aa8.aXYSYCVY(), rfq3aa8.eszJ2B0a());
        } else {
            if (!(aAnYcst instanceof UpiStartMpinViewModel.AAnYcst.MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            upiStartMpinActivity.vo5p9AUA(((UpiStartMpinViewModel.AAnYcst.MY3jR) aAnYcst).eszJ2B0a());
        }
        return Unit.INSTANCE;
    }

    public final void fdmP9GD() {
        UpiStartMpinViewModel upiStartMpinViewModel = this.viewModel;
        if (upiStartMpinViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            upiStartMpinViewModel = null;
        }
        upiStartMpinViewModel.getState().observe(this, new AAnYcst(new Function1() { // from class: net.one97.paytm.upi.onboarding.profile.view.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiStartMpinActivity.i2VlO(this.njNibPNp, (UpiStartMpinViewModel.AAnYcst) obj);
            }
        }));
    }

    public final void gmzPK(boolean isError, String data, String clTxnId) {
        Intent intent = new Intent();
        intent.putExtra("txnId", clTxnId);
        if (isError) {
            intent.putExtra(AddMoneyConstants.THIRD_PARTY_ERROR, data);
        } else {
            intent.putExtra("mpin", data);
        }
        setResult(-1, intent);
        finish();
    }

    public final void vo5p9AUA(String pspName) {
        O0DWnU.eszJ2B0a("StartMpinScreenTag", "Deb on psp: " + pspName);
        if (pspName.length() == 0) {
            gmzPK(true, "psp not found", "");
        } else {
            Zj.LNd998w.zDWsfFRp(this, new MY3jR(), false, false, "upi_open_mpin", "upi_open_mpin", "", "", pspName, null, null, 1536, null);
        }
    }

    public final void xINpNt2d() {
        if (this.accRefId.length() <= 0) {
            O0DWnU.eszJ2B0a("StartMpinScreenTag", "accRefId is null or empty");
            gmzPK(true, "accRefId is null or empty", "");
            return;
        }
        UpiStartMpinViewModel upiStartMpinViewModel = this.viewModel;
        if (upiStartMpinViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            upiStartMpinViewModel = null;
        }
        upiStartMpinViewModel.p5ixf7A(this, this.accRefId, this.txnId);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p539rk.W7Cnq5 w7Cnq5AXYSYCVY = Vj.MY3jR.aXYSYCVY(this, null);
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdELbhX59K = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN, this, null, 2, null);
        Intrinsics.checkNotNull(w7Cnq5AXYSYCVY);
        this.viewModel = (UpiStartMpinViewModel) new KpPYc30(this, new p147eo.MY3jR(n1vNRFSdELbhX59K, w7Cnq5AXYSYCVY)).eszJ2B0a(UpiStartMpinViewModel.class);
        String stringExtra = getIntent().getStringExtra(p524r4.HicDZW.KEY_ACC_REF_ID);
        String str = AKXHYEfN.WPXosh;
        if (stringExtra == null) {
            stringExtra = str;
        }
        this.accRefId = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("txnId");
        if (stringExtra2 != null) {
            str = stringExtra2;
        }
        this.txnId = str;
        fdmP9GD();
        xINpNt2d();
    }
}
