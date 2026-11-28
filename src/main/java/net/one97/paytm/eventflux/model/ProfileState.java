package net.one97.paytm.eventflux.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000e\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000e\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState;", "", "<init>", "()V", "MPinSet", "MPinChange", "DefaultAccountUpdated", "VpaUpdated", "ProfileDeactivated", "ProfileReactivated", "BankAccountRemoved", "BankAccountAdded", "IsDeviceBinded", "UpiWalletAdded", "UpiWalletRemoved", "UpiCreditCardAdded", "UpiCreditCardRemoved", "NullValue", "Lnet/one97/paytm/eventflux/model/ProfileState$BankAccountAdded;", "Lnet/one97/paytm/eventflux/model/ProfileState$BankAccountRemoved;", "Lnet/one97/paytm/eventflux/model/ProfileState$DefaultAccountUpdated;", "Lnet/one97/paytm/eventflux/model/ProfileState$IsDeviceBinded;", "Lnet/one97/paytm/eventflux/model/ProfileState$MPinChange;", "Lnet/one97/paytm/eventflux/model/ProfileState$MPinSet;", "Lnet/one97/paytm/eventflux/model/ProfileState$NullValue;", "Lnet/one97/paytm/eventflux/model/ProfileState$ProfileDeactivated;", "Lnet/one97/paytm/eventflux/model/ProfileState$ProfileReactivated;", "Lnet/one97/paytm/eventflux/model/ProfileState$UpiCreditCardAdded;", "Lnet/one97/paytm/eventflux/model/ProfileState$UpiCreditCardRemoved;", "Lnet/one97/paytm/eventflux/model/ProfileState$UpiWalletAdded;", "Lnet/one97/paytm/eventflux/model/ProfileState$UpiWalletRemoved;", "Lnet/one97/paytm/eventflux/model/ProfileState$VpaUpdated;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ProfileState {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\b¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState$BankAccountAdded;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "value", "", "isAccountAlreadyLinked", "<init>", "(ZZ)V", "getValue", "()Z", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BankAccountAdded extends ProfileState {
        private final boolean isAccountAlreadyLinked;
        private final boolean value;

        public BankAccountAdded(boolean z10, boolean z11) {
            super(null);
            this.value = z10;
            this.isAccountAlreadyLinked = z11;
        }

        public static /* synthetic */ BankAccountAdded copy$default(BankAccountAdded bankAccountAdded, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = bankAccountAdded.value;
            }
            if ((i10 & 2) != 0) {
                z11 = bankAccountAdded.isAccountAlreadyLinked;
            }
            return bankAccountAdded.copy(z10, z11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsAccountAlreadyLinked() {
            return this.isAccountAlreadyLinked;
        }

        public final BankAccountAdded copy(boolean value, boolean isAccountAlreadyLinked) {
            return new BankAccountAdded(value, isAccountAlreadyLinked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BankAccountAdded)) {
                return false;
            }
            BankAccountAdded bankAccountAdded = (BankAccountAdded) other;
            return this.value == bankAccountAdded.value && this.isAccountAlreadyLinked == bankAccountAdded.isAccountAlreadyLinked;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.value) * 31) + Boolean.hashCode(this.isAccountAlreadyLinked);
        }

        public final boolean isAccountAlreadyLinked() {
            return this.isAccountAlreadyLinked;
        }

        public String toString() {
            return "BankAccountAdded(value=" + this.value + ", isAccountAlreadyLinked=" + this.isAccountAlreadyLinked + ")";
        }

        public /* synthetic */ BankAccountAdded(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(z10, (i10 & 2) != 0 ? false : z11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState$BankAccountRemoved;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class BankAccountRemoved extends ProfileState {
        private final boolean value;

        public BankAccountRemoved(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ BankAccountRemoved copy$default(BankAccountRemoved bankAccountRemoved, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = bankAccountRemoved.value;
            }
            return bankAccountRemoved.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final BankAccountRemoved copy(boolean value) {
            return new BankAccountRemoved(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BankAccountRemoved) && this.value == ((BankAccountRemoved) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "BankAccountRemoved(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState$DefaultAccountUpdated;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DefaultAccountUpdated extends ProfileState {
        private final boolean value;

        public DefaultAccountUpdated(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ DefaultAccountUpdated copy$default(DefaultAccountUpdated defaultAccountUpdated, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = defaultAccountUpdated.value;
            }
            return defaultAccountUpdated.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final DefaultAccountUpdated copy(boolean value) {
            return new DefaultAccountUpdated(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DefaultAccountUpdated) && this.value == ((DefaultAccountUpdated) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "DefaultAccountUpdated(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState$IsDeviceBinded;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class IsDeviceBinded extends ProfileState {
        private final boolean value;

        public IsDeviceBinded(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ IsDeviceBinded copy$default(IsDeviceBinded isDeviceBinded, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = isDeviceBinded.value;
            }
            return isDeviceBinded.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final IsDeviceBinded copy(boolean value) {
            return new IsDeviceBinded(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IsDeviceBinded) && this.value == ((IsDeviceBinded) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "IsDeviceBinded(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState$MPinChange;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class MPinChange extends ProfileState {
        private final boolean value;

        public MPinChange(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ MPinChange copy$default(MPinChange mPinChange, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = mPinChange.value;
            }
            return mPinChange.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final MPinChange copy(boolean value) {
            return new MPinChange(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MPinChange) && this.value == ((MPinChange) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "MPinChange(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState$MPinSet;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class MPinSet extends ProfileState {
        private final boolean value;

        public MPinSet(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ MPinSet copy$default(MPinSet mPinSet, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = mPinSet.value;
            }
            return mPinSet.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final MPinSet copy(boolean value) {
            return new MPinSet(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MPinSet) && this.value == ((MPinSet) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "MPinSet(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState$NullValue;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NullValue extends ProfileState {
        private final boolean value;

        public NullValue(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ NullValue copy$default(NullValue nullValue, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = nullValue.value;
            }
            return nullValue.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final NullValue copy(boolean value) {
            return new NullValue(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NullValue) && this.value == ((NullValue) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "NullValue(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState$ProfileDeactivated;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ProfileDeactivated extends ProfileState {
        private final boolean value;

        public ProfileDeactivated(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ ProfileDeactivated copy$default(ProfileDeactivated profileDeactivated, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = profileDeactivated.value;
            }
            return profileDeactivated.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final ProfileDeactivated copy(boolean value) {
            return new ProfileDeactivated(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProfileDeactivated) && this.value == ((ProfileDeactivated) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "ProfileDeactivated(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState$ProfileReactivated;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ProfileReactivated extends ProfileState {
        private final boolean value;

        public ProfileReactivated(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ ProfileReactivated copy$default(ProfileReactivated profileReactivated, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = profileReactivated.value;
            }
            return profileReactivated.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final ProfileReactivated copy(boolean value) {
            return new ProfileReactivated(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProfileReactivated) && this.value == ((ProfileReactivated) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "ProfileReactivated(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState$UpiCreditCardAdded;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpiCreditCardAdded extends ProfileState {
        private final boolean value;

        public UpiCreditCardAdded(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ UpiCreditCardAdded copy$default(UpiCreditCardAdded upiCreditCardAdded, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = upiCreditCardAdded.value;
            }
            return upiCreditCardAdded.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final UpiCreditCardAdded copy(boolean value) {
            return new UpiCreditCardAdded(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpiCreditCardAdded) && this.value == ((UpiCreditCardAdded) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "UpiCreditCardAdded(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState$UpiCreditCardRemoved;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpiCreditCardRemoved extends ProfileState {
        private final boolean value;

        public UpiCreditCardRemoved(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ UpiCreditCardRemoved copy$default(UpiCreditCardRemoved upiCreditCardRemoved, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = upiCreditCardRemoved.value;
            }
            return upiCreditCardRemoved.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final UpiCreditCardRemoved copy(boolean value) {
            return new UpiCreditCardRemoved(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpiCreditCardRemoved) && this.value == ((UpiCreditCardRemoved) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "UpiCreditCardRemoved(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState$UpiWalletAdded;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpiWalletAdded extends ProfileState {
        private final boolean value;

        public UpiWalletAdded(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ UpiWalletAdded copy$default(UpiWalletAdded upiWalletAdded, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = upiWalletAdded.value;
            }
            return upiWalletAdded.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final UpiWalletAdded copy(boolean value) {
            return new UpiWalletAdded(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpiWalletAdded) && this.value == ((UpiWalletAdded) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "UpiWalletAdded(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState$UpiWalletRemoved;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpiWalletRemoved extends ProfileState {
        private final boolean value;

        public UpiWalletRemoved(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ UpiWalletRemoved copy$default(UpiWalletRemoved upiWalletRemoved, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = upiWalletRemoved.value;
            }
            return upiWalletRemoved.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final UpiWalletRemoved copy(boolean value) {
            return new UpiWalletRemoved(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpiWalletRemoved) && this.value == ((UpiWalletRemoved) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "UpiWalletRemoved(value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/eventflux/model/ProfileState$VpaUpdated;", "Lnet/one97/paytm/eventflux/model/ProfileState;", "value", "", "<init>", "(Z)V", "getValue", "()Z", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class VpaUpdated extends ProfileState {
        private final boolean value;

        public VpaUpdated(boolean z10) {
            super(null);
            this.value = z10;
        }

        public static /* synthetic */ VpaUpdated copy$default(VpaUpdated vpaUpdated, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = vpaUpdated.value;
            }
            return vpaUpdated.copy(z10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }

        public final VpaUpdated copy(boolean value) {
            return new VpaUpdated(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VpaUpdated) && this.value == ((VpaUpdated) other).value;
        }

        public final boolean getValue() {
            return this.value;
        }

        public int hashCode() {
            return Boolean.hashCode(this.value);
        }

        public String toString() {
            return "VpaUpdated(value=" + this.value + ")";
        }
    }

    public /* synthetic */ ProfileState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ProfileState() {
    }
}
