package net.one97.paytm.nativesdk.paymethods.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent;", "", "<init>", "()V", "BackClicked", "FeeInfoClicked", "SubscriptionInfoClicked", "feeDisplayedForFirstTime", "Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent$BackClicked;", "Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent$FeeInfoClicked;", "Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent$SubscriptionInfoClicked;", "Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent$feeDisplayedForFirstTime;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ToolbarEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent$BackClicked;", "Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent;", "<init>", "()V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BackClicked extends ToolbarEvent {
        public static final int $stable = 0;
        public static final BackClicked INSTANCE = new BackClicked();

        private BackClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent$FeeInfoClicked;", "Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent;", "isConveinienceFeeEnable", "", "cf", "", "pf", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "()Z", "getCf", "()Ljava/lang/String;", "getPf", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FeeInfoClicked extends ToolbarEvent {
        public static final int $stable = 0;
        private final String cf;
        private final boolean isConveinienceFeeEnable;
        private final String pf;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FeeInfoClicked(boolean z10, String cf2, String pf2) {
            super(null);
            Intrinsics.checkNotNullParameter(cf2, "cf");
            Intrinsics.checkNotNullParameter(pf2, "pf");
            this.isConveinienceFeeEnable = z10;
            this.cf = cf2;
            this.pf = pf2;
        }

        public static /* synthetic */ FeeInfoClicked copy$default(FeeInfoClicked feeInfoClicked, boolean z10, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = feeInfoClicked.isConveinienceFeeEnable;
            }
            if ((i10 & 2) != 0) {
                str = feeInfoClicked.cf;
            }
            if ((i10 & 4) != 0) {
                str2 = feeInfoClicked.pf;
            }
            return feeInfoClicked.copy(z10, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsConveinienceFeeEnable() {
            return this.isConveinienceFeeEnable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCf() {
            return this.cf;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPf() {
            return this.pf;
        }

        public final FeeInfoClicked copy(boolean isConveinienceFeeEnable, String cf2, String pf2) {
            Intrinsics.checkNotNullParameter(cf2, "cf");
            Intrinsics.checkNotNullParameter(pf2, "pf");
            return new FeeInfoClicked(isConveinienceFeeEnable, cf2, pf2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeeInfoClicked)) {
                return false;
            }
            FeeInfoClicked feeInfoClicked = (FeeInfoClicked) other;
            return this.isConveinienceFeeEnable == feeInfoClicked.isConveinienceFeeEnable && Intrinsics.areEqual(this.cf, feeInfoClicked.cf) && Intrinsics.areEqual(this.pf, feeInfoClicked.pf);
        }

        public final String getCf() {
            return this.cf;
        }

        public final String getPf() {
            return this.pf;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.isConveinienceFeeEnable) * 31) + this.cf.hashCode()) * 31) + this.pf.hashCode();
        }

        public final boolean isConveinienceFeeEnable() {
            return this.isConveinienceFeeEnable;
        }

        public String toString() {
            return "FeeInfoClicked(isConveinienceFeeEnable=" + this.isConveinienceFeeEnable + ", cf=" + this.cf + ", pf=" + this.pf + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent$SubscriptionInfoClicked;", "Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent;", "<init>", "()V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SubscriptionInfoClicked extends ToolbarEvent {
        public static final int $stable = 0;
        public static final SubscriptionInfoClicked INSTANCE = new SubscriptionInfoClicked();

        private SubscriptionInfoClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent$feeDisplayedForFirstTime;", "Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent;", "<init>", "()V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class feeDisplayedForFirstTime extends ToolbarEvent {
        public static final int $stable = 0;
        public static final feeDisplayedForFirstTime INSTANCE = new feeDisplayedForFirstTime();

        private feeDisplayedForFirstTime() {
            super(null);
        }
    }

    public /* synthetic */ ToolbarEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ToolbarEvent() {
    }
}
