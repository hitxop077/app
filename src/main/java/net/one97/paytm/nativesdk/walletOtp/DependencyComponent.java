package net.one97.paytm.nativesdk.walletOtp;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.walletOtp.view.SubscriptionOtpBottomSheet;
import net.one97.paytm.nativesdk.walletOtp.viewmodel.WalletOtpBsheetVM;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/paytm/nativesdk/walletOtp/DependencyComponent;", "", "<init>", "()V", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DependencyComponent {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/walletOtp/DependencyComponent$Companion;", "", "<init>", "()V", "inject", "", "subscriptionOtpBottomSheet", "Lnet/one97/paytm/nativesdk/walletOtp/view/SubscriptionOtpBottomSheet;", "inject$nativesdk_release", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void inject$nativesdk_release(SubscriptionOtpBottomSheet subscriptionOtpBottomSheet) {
            Intrinsics.checkNotNullParameter(subscriptionOtpBottomSheet, "subscriptionOtpBottomSheet");
            NativeSDKRepository companion = NativeSDKRepository.INSTANCE.getInstance();
            Application application = subscriptionOtpBottomSheet.requireActivity().getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            subscriptionOtpBottomSheet.setMViewModel$nativesdk_release((WalletOtpBsheetVM) new KpPYc30(subscriptionOtpBottomSheet, new WalletOtpVMFactory(application, companion)).eszJ2B0a(WalletOtpBsheetVM.class));
        }

        private Companion() {
        }
    }
}
