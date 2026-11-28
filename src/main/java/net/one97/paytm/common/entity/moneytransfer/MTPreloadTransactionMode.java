package net.one97.paytm.common.entity.moneytransfer;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\t\n\u000b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005\u0082\u0001\u0006\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode;", "", "value", "", "<init>", "(I)V", "getValue", "()I", "setValue", "CustomerID", "BankAccountWithAccRefId", "BankAccountWithAccountIFSC", "MobileNumber", "VPA", "Merchant", "Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode$BankAccountWithAccRefId;", "Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode$BankAccountWithAccountIFSC;", "Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode$CustomerID;", "Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode$Merchant;", "Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode$MobileNumber;", "Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode$VPA;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class MTPreloadTransactionMode {
    private int value;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode$BankAccountWithAccRefId;", "Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode;", "value", "", "<init>", "(I)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BankAccountWithAccRefId extends MTPreloadTransactionMode {
        public BankAccountWithAccRefId() {
            this(0, 1, null);
        }

        public BankAccountWithAccRefId(int i10) {
            super(i10, null);
        }

        public /* synthetic */ BankAccountWithAccRefId(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 2 : i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode$BankAccountWithAccountIFSC;", "Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode;", "value", "", "<init>", "(I)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BankAccountWithAccountIFSC extends MTPreloadTransactionMode {
        public BankAccountWithAccountIFSC() {
            this(0, 1, null);
        }

        public BankAccountWithAccountIFSC(int i10) {
            super(i10, null);
        }

        public /* synthetic */ BankAccountWithAccountIFSC(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 3 : i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode$CustomerID;", "Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode;", "value", "", "<init>", "(I)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CustomerID extends MTPreloadTransactionMode {
        public CustomerID() {
            this(0, 1, null);
        }

        public CustomerID(int i10) {
            super(i10, null);
        }

        public /* synthetic */ CustomerID(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 1 : i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode$Merchant;", "Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode;", "value", "", "<init>", "(I)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Merchant extends MTPreloadTransactionMode {
        public Merchant() {
            this(0, 1, null);
        }

        public Merchant(int i10) {
            super(i10, null);
        }

        public /* synthetic */ Merchant(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 6 : i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode$MobileNumber;", "Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode;", "value", "", "<init>", "(I)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MobileNumber extends MTPreloadTransactionMode {
        public MobileNumber() {
            this(0, 1, null);
        }

        public MobileNumber(int i10) {
            super(i10, null);
        }

        public /* synthetic */ MobileNumber(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 4 : i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode$VPA;", "Lnet/one97/paytm/common/entity/moneytransfer/MTPreloadTransactionMode;", "value", "", "<init>", "(I)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class VPA extends MTPreloadTransactionMode {
        public VPA() {
            this(0, 1, null);
        }

        public VPA(int i10) {
            super(i10, null);
        }

        public /* synthetic */ VPA(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 5 : i10);
        }
    }

    public /* synthetic */ MTPreloadTransactionMode(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i10) {
        this.value = i10;
    }

    private MTPreloadTransactionMode(int i10) {
        this.value = i10;
    }
}
