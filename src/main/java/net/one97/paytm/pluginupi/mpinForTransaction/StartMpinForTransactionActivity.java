package net.one97.paytm.pluginupi.mpinForTransaction;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.pluginupi.common.model.Jg4Z0Io9;
import net.one97.paytm.pluginupi.common.model.XR9Xco;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.mpinForTransaction.StartMpinForTransactionActivity;
import net.one97.paytm.pluginupi.mpinForTransaction.viewmodel.StartMpinForTransactionViewModel;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p539rk.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/pluginupi/mpinForTransaction/StartMpinForTransactionActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "isError", "Lnet/one97/paytm/pluginupi/common/model/Jg4Z0Io9;", "data", "", AddMoneyConstants.THIRD_PARTY_ERROR, "errorCode", "kbvYIwF", "(ZLnet/one97/paytm/pluginupi/common/model/Jg4Z0Io9;Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/pluginupi/mpinForTransaction/viewmodel/StartMpinForTransactionViewModel;", "njNibPNp", "Lnet/one97/paytm/pluginupi/mpinForTransaction/viewmodel/StartMpinForTransactionViewModel;", "viewModel", "vo5p9AUA", "Ljava/lang/String;", RkpDetection.RKP_TAG, "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StartMpinForTransactionActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public StartMpinForTransactionViewModel viewModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String TAG = "UpiPluginTAG";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function) {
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

    public static final Unit ldrPnFf5(StartMpinForTransactionActivity startMpinForTransactionActivity, StartMpinForTransactionViewModel.MY3jR mY3jR) {
        if (mY3jR instanceof StartMpinForTransactionViewModel.MY3jR.C1888MY3jR) {
            StartMpinForTransactionViewModel.MY3jR.C1888MY3jR c1888MY3jR = (StartMpinForTransactionViewModel.MY3jR.C1888MY3jR) mY3jR;
            O0DWnU.eszJ2B0a(startMpinForTransactionActivity.TAG, "Error State message: " + c1888MY3jR.aXYSYCVY());
            nimiGA(startMpinForTransactionActivity, true, null, c1888MY3jR.aXYSYCVY(), c1888MY3jR.eszJ2B0a(), 2, null);
        } else {
            if (!(mY3jR instanceof StartMpinForTransactionViewModel.MY3jR.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            O0DWnU.eszJ2B0a(startMpinForTransactionActivity.TAG, "data State");
            nimiGA(startMpinForTransactionActivity, false, ((StartMpinForTransactionViewModel.MY3jR.AAnYcst) mY3jR).eszJ2B0a(), null, null, 12, null);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void nimiGA(StartMpinForTransactionActivity startMpinForTransactionActivity, boolean z10, Jg4Z0Io9 jg4Z0Io9, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            jg4Z0Io9 = null;
        }
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        startMpinForTransactionActivity.kbvYIwF(z10, jg4Z0Io9, str, str2);
    }

    public final void kbvYIwF(boolean isError, Jg4Z0Io9 data, String error, String errorCode) {
        Intent intent = new Intent();
        if (isError) {
            intent.putExtra(AddMoneyConstants.THIRD_PARTY_ERROR, error);
            intent.putExtra("errorCode", errorCode);
        } else {
            intent.putExtra("mpinData", data);
        }
        setResult(-1, intent);
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        XR9Xco xR9Xco;
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        HicDZW hicDZWOZ7qYn = Vj.MY3jR.oZ7qYn(this);
        StartMpinForTransactionViewModel startMpinForTransactionViewModel = null;
        W7Cnq5 w7Cnq5AXYSYCVY = Vj.MY3jR.aXYSYCVY(this, null);
        N1vNRFSd n1vNRFSdELbhX59K = N1vNRFSd.MY3jR.eLbhX59K(N1vNRFSd.q1ORKN, this, null, 2, null);
        Intrinsics.checkNotNull(hicDZWOZ7qYn);
        Intrinsics.checkNotNull(w7Cnq5AXYSYCVY);
        StartMpinForTransactionViewModel startMpinForTransactionViewModel2 = (StartMpinForTransactionViewModel) new KpPYc30(this, new p509qk.MY3jR(hicDZWOZ7qYn, n1vNRFSdELbhX59K, w7Cnq5AXYSYCVY)).eszJ2B0a(StartMpinForTransactionViewModel.class);
        this.viewModel = startMpinForTransactionViewModel2;
        if (startMpinForTransactionViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            startMpinForTransactionViewModel2 = null;
        }
        startMpinForTransactionViewModel2.getState().observe(this, new MY3jR(new Function1() { // from class: pk.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StartMpinForTransactionActivity.ldrPnFf5(this.njNibPNp, (StartMpinForTransactionViewModel.MY3jR) obj);
            }
        }));
        if (getIntent().hasExtra("mpinMetadataExtra") && getIntent().getSerializableExtra("mpinMetadataExtra") != null && (getIntent().getSerializableExtra("mpinMetadataExtra") instanceof XR9Xco)) {
            Serializable serializableExtra = getIntent().getSerializableExtra("mpinMetadataExtra");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.UpiPluginOpenMpinMetadata");
            xR9Xco = (XR9Xco) serializableExtra;
        } else {
            xR9Xco = null;
        }
        if (xR9Xco == null) {
            O0DWnU.eszJ2B0a(this.TAG, "mpinMetadata is null");
            nimiGA(this, true, null, "mpinMetadata is null", null, 10, null);
            return;
        }
        O0DWnU.eszJ2B0a(this.TAG, "mpinActivtiy mpinMetadata: " + xR9Xco.getAccRefId());
        StartMpinForTransactionViewModel startMpinForTransactionViewModel3 = this.viewModel;
        if (startMpinForTransactionViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            startMpinForTransactionViewModel = startMpinForTransactionViewModel3;
        }
        startMpinForTransactionViewModel.vZ7b2(this, xR9Xco);
    }
}
