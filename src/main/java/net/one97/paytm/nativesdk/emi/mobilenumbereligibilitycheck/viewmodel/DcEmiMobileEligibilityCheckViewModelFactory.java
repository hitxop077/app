package net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.viewmodel;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/viewmodel/DcEmiMobileEligibilityCheckViewModelFactory;", "Landroidx/lifecycle/KpPYc30$MY3jR;", "Landroid/app/Application;", "application", "", SDKConstants.KEY_BANK_CODE, "txnAmount", "<init>", "(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/lifecycle/Q5YIo;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/Q5YIo;", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "Ljava/lang/String;", "getBankCode", "()Ljava/lang/String;", "getTxnAmount", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DcEmiMobileEligibilityCheckViewModelFactory extends KpPYc30.MY3jR {
    public static final int $stable = 8;
    private final Application application;
    private final String bankCode;
    private final String txnAmount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DcEmiMobileEligibilityCheckViewModelFactory(Application application, String bankCode, String txnAmount) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(bankCode, "bankCode");
        Intrinsics.checkNotNullParameter(txnAmount, "txnAmount");
        this.application = application;
        this.bankCode = bankCode;
        this.txnAmount = txnAmount;
    }

    @Override // androidx.lifecycle.KpPYc30.MY3jR, androidx.lifecycle.KpPYc30.LNd998w, androidx.lifecycle.KpPYc30.RFQ3AA8
    public <T extends Q5YIo> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(DcEmiMobileNumberEligibilityCheckViewModel.class)) {
            return new DcEmiMobileNumberEligibilityCheckViewModel(this.application, this.bankCode, this.txnAmount);
        }
        throw new RuntimeException(modelClass.getSimpleName() + " view model class is not defined");
    }

    public final Application getApplication() {
        return this.application;
    }

    public final String getBankCode() {
        return this.bankCode;
    }

    public final String getTxnAmount() {
        return this.txnAmount;
    }
}
