package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.BioAuthBottomSheet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0007J<\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00052\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010`\u0011H\u0007J\u001c\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/BiometricManagerUtil;", "", "<init>", "()V", "canUseBiometric", "", "context", "Landroid/content/Context;", "isBiometricEnabledByUser", "isBiometricAuthSupported", "isPasskeyPreferredForCardPayment", "isPasskeyEligible", "addPasskeyPreferredForCardPayment", "", "pgParam", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "showBioAuthKnowMoreSheet", "listener", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/BioAuthBottomSheet$IBioAuthBottomSheetListener;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BiometricManagerUtil {
    public static final int $stable = 0;
    public static final BiometricManagerUtil INSTANCE = new BiometricManagerUtil();

    private BiometricManagerUtil() {
    }

    @JvmStatic
    public static final void addPasskeyPreferredForCardPayment(Context context, boolean isPasskeyEligible, HashMap<String, String> pgParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pgParam, "pgParam");
        if (isPasskeyPreferredForCardPayment(context, isPasskeyEligible)) {
            pgParam.put(SDKConstants.KEY_PASSKEY_PREFERRED, "true");
            pgParam.put(SDKConstants.KEY_APPLINK, SDKConstants.PG_BIOMETRIC_CARD_APPLINK);
        }
    }

    private final boolean canUseBiometric(Context context) {
        androidx.biometric.LNd998w lNd998wOZ7qYn = androidx.biometric.LNd998w.oZ7qYn(context);
        Intrinsics.checkNotNullExpressionValue(lNd998wOZ7qYn, "from(...)");
        return lNd998wOZ7qYn.aXYSYCVY(255) == 0;
    }

    @JvmStatic
    public static final boolean isBiometricAuthSupported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BiometricManagerUtil biometricManagerUtil = INSTANCE;
        return biometricManagerUtil.isBiometricEnabledByUser(context) && !RiskInfoCache.INSTANCE.isRoot() && biometricManagerUtil.canUseBiometric(context) && !BioAuthCounterManager.isFeatureSuppressed$default(BioAuthCounterManager.INSTANCE.getInstance(), 0L, 1, null);
    }

    private final boolean isBiometricEnabledByUser(Context context) {
        return context.getSharedPreferences(SDKConstants.PREF_BIOMETRIC_CARD_PAYMENT, 0).getBoolean(SDKConstants.KEY_BIOMETRIC_ENABLED, true);
    }

    @JvmStatic
    public static final boolean isPasskeyPreferredForCardPayment(Context context, boolean isPasskeyEligible) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isPasskeyEligible && isBiometricAuthSupported(context);
    }

    @JvmStatic
    public static final void showBioAuthKnowMoreSheet(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        showBioAuthKnowMoreSheet$default(context, null, 2, null);
    }

    public static /* synthetic */ void showBioAuthKnowMoreSheet$default(Context context, BioAuthBottomSheet.IBioAuthBottomSheetListener iBioAuthBottomSheetListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            iBioAuthBottomSheetListener = null;
        }
        showBioAuthKnowMoreSheet(context, iBioAuthBottomSheetListener);
    }

    @JvmStatic
    public static final void showBioAuthKnowMoreSheet(Context context, BioAuthBottomSheet.IBioAuthBottomSheetListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        BioAuthBottomSheet bioAuthBottomSheetNewInstance = BioAuthBottomSheet.INSTANCE.newInstance();
        bioAuthBottomSheetNewInstance.setListener(listener);
        FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        bioAuthBottomSheetNewInstance.show(supportFragmentManager, BioAuthBottomSheet.class.getSimpleName());
    }
}
