package net.one97.paytm.nativesdk.instruments.wallet.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/ToolbarState;", "", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "WalletView", "GiftVoucher", "NONE", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/ToolbarState$GiftVoucher;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/ToolbarState$NONE;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/ToolbarState$WalletView;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ToolbarState {
    public static final int $stable = 0;
    private final String name;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/ToolbarState$GiftVoucher;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/ToolbarState;", "<init>", "()V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GiftVoucher extends ToolbarState {
        public static final int $stable = 0;
        public static final GiftVoucher INSTANCE = new GiftVoucher();

        private GiftVoucher() {
            super("Gift Voucher", null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/ToolbarState$NONE;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/ToolbarState;", "<init>", "()V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NONE extends ToolbarState {
        public static final int $stable = 0;
        public static final NONE INSTANCE = new NONE();

        private NONE() {
            super("NONE", null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/ToolbarState$WalletView;", "Lnet/one97/paytm/nativesdk/instruments/wallet/viewmodel/ToolbarState;", "<init>", "()V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WalletView extends ToolbarState {
        public static final int $stable = 0;
        public static final WalletView INSTANCE = new WalletView();

        private WalletView() {
            super("wallet", null);
        }
    }

    public /* synthetic */ ToolbarState(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getName() {
        return this.name;
    }

    private ToolbarState(String str) {
        this.name = str;
    }
}
