package net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.listeners;

import androidx.fragment.app.VVpVRy;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/listeners/DcEmiMobileEligibilityCheckCallback;", "", "", "number", "Landroidx/fragment/app/VVpVRy;", "dialog", "", "onNumberIsEligible", "(Ljava/lang/String;Landroidx/fragment/app/VVpVRy;)V", "onNumberIsNotEligible", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DcEmiMobileEligibilityCheckCallback {
    void onNumberIsEligible(String number, VVpVRy dialog);

    void onNumberIsNotEligible(String number, VVpVRy dialog);
}
