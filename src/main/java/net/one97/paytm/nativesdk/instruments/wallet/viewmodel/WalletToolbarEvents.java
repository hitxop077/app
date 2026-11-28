package net.one97.paytm.nativesdk.instruments.wallet.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents;", "", "<init>", "()V", "Initialize", "RefreshWalletToolbar", "WalletState", "SubscriptionWalletToolbarEvent", "WalletSelected", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents$Initialize;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents$RefreshWalletToolbar;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents$SubscriptionWalletToolbarEvent;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents$WalletSelected;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents$WalletState;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class WalletToolbarEvents {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents$Initialize;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents;", "walletDetails", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletDetails;", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletDetails;)V", "getWalletDetails", "()Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletDetails;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Initialize extends WalletToolbarEvents {
        public static final int $stable = 0;
        private final WalletDetails walletDetails;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialize(WalletDetails walletDetails) {
            super(null);
            Intrinsics.checkNotNullParameter(walletDetails, "walletDetails");
            this.walletDetails = walletDetails;
        }

        public final WalletDetails getWalletDetails() {
            return this.walletDetails;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents$RefreshWalletToolbar;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents;", "<init>", "()V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RefreshWalletToolbar extends WalletToolbarEvents {
        public static final int $stable = 0;
        public static final RefreshWalletToolbar INSTANCE = new RefreshWalletToolbar();

        private RefreshWalletToolbar() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents$SubscriptionWalletToolbarEvent;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents;", "isOtpValidateDisabled", "", "<init>", "(Z)V", "()Z", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SubscriptionWalletToolbarEvent extends WalletToolbarEvents {
        public static final int $stable = 0;
        private final boolean isOtpValidateDisabled;

        public SubscriptionWalletToolbarEvent(boolean z10) {
            super(null);
            this.isOtpValidateDisabled = z10;
        }

        /* JADX INFO: renamed from: isOtpValidateDisabled, reason: from getter */
        public final boolean getIsOtpValidateDisabled() {
            return this.isOtpValidateDisabled;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents$WalletSelected;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents;", "<init>", "()V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WalletSelected extends WalletToolbarEvents {
        public static final int $stable = 0;
        public static final WalletSelected INSTANCE = new WalletSelected();

        private WalletSelected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents$WalletState;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/WalletToolbarEvents;", "checked", "", "<init>", "(Z)V", "getChecked", "()Z", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WalletState extends WalletToolbarEvents {
        public static final int $stable = 0;
        private final boolean checked;

        public WalletState(boolean z10) {
            super(null);
            this.checked = z10;
        }

        public final boolean getChecked() {
            return this.checked;
        }
    }

    public /* synthetic */ WalletToolbarEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private WalletToolbarEvents() {
    }
}
