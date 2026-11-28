package net.one97.paytm.phoenix.provider;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJO\u0010\u0016\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00140\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixAuthenticateBiometricOnDeviceProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixAuthenticateBiometricOnDeviceProvider;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/biometric/LNd998w;", "getBiometricManager", "(Landroid/content/Context;)Landroidx/biometric/LNd998w;", "", "canAuthenticateBiometric", "(Landroid/content/Context;)I", "Landroidx/fragment/app/FragmentActivity;", "activity", "", "title", p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "cancelText", "Lkotlin/Function2;", "", "", "biometricResult", "launchBiometricAuthenticate", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixAuthenticateBiometricOnDeviceProviderImpl implements PhoenixAuthenticateBiometricOnDeviceProvider {
    public static final int $stable = 0;

    private final androidx.biometric.LNd998w getBiometricManager(Context context) {
        try {
            return androidx.biometric.LNd998w.oZ7qYn(context);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAuthenticateBiometricOnDeviceProvider
    public int canAuthenticateBiometric(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        androidx.biometric.LNd998w biometricManager = getBiometricManager(context);
        Integer numValueOf = biometricManager != null ? Integer.valueOf(biometricManager.eszJ2B0a()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return 1;
        }
        if (numValueOf != null && numValueOf.intValue() == 12) {
            return 0;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return 2;
        }
        return (numValueOf != null && numValueOf.intValue() == 11) ? 3 : 4;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAuthenticateBiometricOnDeviceProvider
    public void launchBiometricAuthenticate(FragmentActivity activity, String title, String description, String cancelText, final Function2<? super Boolean, ? super String, Unit> biometricResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(biometricResult, "biometricResult");
        try {
            androidx.biometric.N1vNRFSd.LNd998w.MY3jR mY3jR = new androidx.biometric.N1vNRFSd.LNd998w.MY3jR();
            if (title == null) {
                title = "";
            }
            androidx.biometric.N1vNRFSd.LNd998w.MY3jR mY3jRDUI84 = mY3jR.dUI84(title);
            if (description == null) {
                description = "";
            }
            androidx.biometric.N1vNRFSd.LNd998w.MY3jR mY3jRZDWsfFRp = mY3jRDUI84.zDWsfFRp(description);
            if (cancelText == null || cancelText.length() == 0) {
                cancelText = "Cancel";
            }
            androidx.biometric.N1vNRFSd.LNd998w.MY3jR mY3jRIvfTYNl = mY3jRZDWsfFRp.ivfTYNl(cancelText);
            Intrinsics.checkNotNullExpressionValue(mY3jRIvfTYNl, "setNegativeButtonText(...)");
            androidx.biometric.N1vNRFSd.LNd998w lNd998wEszJ2B0a = mY3jRIvfTYNl.eszJ2B0a();
            try {
                androidx.biometric.N1vNRFSd n1vNRFSd = new androidx.biometric.N1vNRFSd(activity, fc6oya3h.RFQ3AA8.rjljd6i(activity), new androidx.biometric.N1vNRFSd.MY3jR() { // from class: net.one97.paytm.phoenix.provider.PhoenixAuthenticateBiometricOnDeviceProviderImpl$launchBiometricAuthenticate$callback$1
                    @Override // androidx.biometric.N1vNRFSd.MY3jR
                    public void onAuthenticationError(int errorCode, CharSequence errString) {
                        Intrinsics.checkNotNullParameter(errString, "errString");
                        super.onAuthenticationError(errorCode, errString);
                        biometricResult.invoke(Boolean.FALSE, "Authentication Failed");
                    }

                    @Override // androidx.biometric.N1vNRFSd.MY3jR
                    public void onAuthenticationSucceeded(androidx.biometric.N1vNRFSd.AAnYcst result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        super.onAuthenticationSucceeded(result);
                        biometricResult.invoke(Boolean.TRUE, "Authentication Succeeded");
                    }
                });
                if (lNd998wEszJ2B0a != null) {
                    n1vNRFSd.aXYSYCVY(lNd998wEszJ2B0a);
                } else {
                    biometricResult.invoke(Boolean.FALSE, "Authentication error for an unknown reason");
                }
            } catch (Exception unused) {
                biometricResult.invoke(Boolean.FALSE, "Authentication error for an unknown reason");
            }
        } catch (Exception unused2) {
            biometricResult.invoke(Boolean.FALSE, "Authentication error for an unknown reason");
        }
    }
}
