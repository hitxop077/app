package com.paytmbank.ppssdk.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\t\n\u000b\fB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSBalanceState;", "", "", "indexVal", "<init>", "(I)V", "I", "getIndexVal", "()I", "EmptyStateBankPPS", "ShowLoader", "com/paytmbank/ppssdk/q", "ShowBankPPSBalance", "LM8/HQRREN;", "Lcom/paytmbank/ppssdk/model/BankPPSBalanceState$EmptyStateBankPPS;", "Lcom/paytmbank/ppssdk/model/BankPPSBalanceState$ShowBankPPSBalance;", "Lcom/paytmbank/ppssdk/model/BankPPSBalanceState$ShowLoader;", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BankPPSBalanceState {
    public static final int $stable = 0;
    private final int indexVal;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSBalanceState$EmptyStateBankPPS;", "Lcom/paytmbank/ppssdk/model/BankPPSBalanceState;", "<init>", "()V", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EmptyStateBankPPS extends BankPPSBalanceState {
        public static final int $stable = 0;
        public static final EmptyStateBankPPS INSTANCE = new EmptyStateBankPPS();

        private EmptyStateBankPPS() {
            super(0, 1, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSBalanceState$ShowBankPPSBalance;", "Lcom/paytmbank/ppssdk/model/BankPPSBalanceState;", SFConstants.UPI_LITE_BALANCE, "", "index", "", "<init>", "(Ljava/lang/String;I)V", "getBalance", "()Ljava/lang/String;", "getIndex", "()I", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowBankPPSBalance extends BankPPSBalanceState {
        public static final int $stable = 0;
        private final String balance;
        private final int index;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowBankPPSBalance(String balance, int i10) {
            super(i10, null);
            Intrinsics.checkNotNullParameter(balance, "balance");
            this.balance = balance;
            this.index = i10;
        }

        public static /* synthetic */ ShowBankPPSBalance copy$default(ShowBankPPSBalance showBankPPSBalance, String str, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = showBankPPSBalance.balance;
            }
            if ((i11 & 2) != 0) {
                i10 = showBankPPSBalance.index;
            }
            return showBankPPSBalance.copy(str, i10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBalance() {
            return this.balance;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final ShowBankPPSBalance copy(String balance, int index) {
            Intrinsics.checkNotNullParameter(balance, "balance");
            return new ShowBankPPSBalance(balance, index);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowBankPPSBalance)) {
                return false;
            }
            ShowBankPPSBalance showBankPPSBalance = (ShowBankPPSBalance) other;
            return Intrinsics.areEqual(this.balance, showBankPPSBalance.balance) && this.index == showBankPPSBalance.index;
        }

        public final String getBalance() {
            return this.balance;
        }

        public final int getIndex() {
            return this.index;
        }

        public int hashCode() {
            return Integer.hashCode(this.index) + (this.balance.hashCode() * 31);
        }

        public String toString() {
            return "ShowBankPPSBalance(balance=" + this.balance + ", index=" + this.index + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytmbank/ppssdk/model/BankPPSBalanceState$ShowLoader;", "Lcom/paytmbank/ppssdk/model/BankPPSBalanceState;", "index", "", "<init>", "(I)V", "getIndex", "()I", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ShowLoader extends BankPPSBalanceState {
        public static final int $stable = 0;
        private final int index;

        public ShowLoader(int i10) {
            super(i10, null);
            this.index = i10;
        }

        public final int getIndex() {
            return this.index;
        }
    }

    public /* synthetic */ BankPPSBalanceState(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public final int getIndexVal() {
        return this.indexVal;
    }

    private BankPPSBalanceState(int i10) {
        this.indexVal = i10;
    }

    public /* synthetic */ BankPPSBalanceState(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? -1 : i10, null);
    }
}
