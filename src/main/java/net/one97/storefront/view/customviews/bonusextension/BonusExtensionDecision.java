package net.one97.storefront.view.customviews.bonusextension;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionDecision;", "", "<init>", "()V", "shouldExtend", "", "getShouldExtend", "()Z", "newExpiryMillisOrNull", "", "getNewExpiryMillisOrNull", "()Ljava/lang/Long;", "NoExtension", "ExtendAboutToExpire", "ExtendFromExpired", "Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionDecision$ExtendAboutToExpire;", "Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionDecision$ExtendFromExpired;", "Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionDecision$NoExtension;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BonusExtensionDecision {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionDecision$ExtendAboutToExpire;", "Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionDecision;", "newExpiryMillis", "", "grantedCount", "", "<init>", "(JI)V", "getNewExpiryMillis", "()J", "getGrantedCount", "()I", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExtendAboutToExpire extends BonusExtensionDecision {
        public static final int $stable = 0;
        private final int grantedCount;
        private final long newExpiryMillis;

        public ExtendAboutToExpire(long j10, int i10) {
            super(null);
            this.newExpiryMillis = j10;
            this.grantedCount = i10;
        }

        public static /* synthetic */ ExtendAboutToExpire copy$default(ExtendAboutToExpire extendAboutToExpire, long j10, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                j10 = extendAboutToExpire.newExpiryMillis;
            }
            if ((i11 & 2) != 0) {
                i10 = extendAboutToExpire.grantedCount;
            }
            return extendAboutToExpire.copy(j10, i10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getNewExpiryMillis() {
            return this.newExpiryMillis;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getGrantedCount() {
            return this.grantedCount;
        }

        public final ExtendAboutToExpire copy(long newExpiryMillis, int grantedCount) {
            return new ExtendAboutToExpire(newExpiryMillis, grantedCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExtendAboutToExpire)) {
                return false;
            }
            ExtendAboutToExpire extendAboutToExpire = (ExtendAboutToExpire) other;
            return this.newExpiryMillis == extendAboutToExpire.newExpiryMillis && this.grantedCount == extendAboutToExpire.grantedCount;
        }

        public final int getGrantedCount() {
            return this.grantedCount;
        }

        public final long getNewExpiryMillis() {
            return this.newExpiryMillis;
        }

        public int hashCode() {
            return (Long.hashCode(this.newExpiryMillis) * 31) + Integer.hashCode(this.grantedCount);
        }

        public String toString() {
            return "ExtendAboutToExpire(newExpiryMillis=" + this.newExpiryMillis + ", grantedCount=" + this.grantedCount + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionDecision$ExtendFromExpired;", "Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionDecision;", "newExpiryMillis", "", "grantedCount", "", "<init>", "(JI)V", "getNewExpiryMillis", "()J", "getGrantedCount", "()I", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExtendFromExpired extends BonusExtensionDecision {
        public static final int $stable = 0;
        private final int grantedCount;
        private final long newExpiryMillis;

        public ExtendFromExpired(long j10, int i10) {
            super(null);
            this.newExpiryMillis = j10;
            this.grantedCount = i10;
        }

        public static /* synthetic */ ExtendFromExpired copy$default(ExtendFromExpired extendFromExpired, long j10, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                j10 = extendFromExpired.newExpiryMillis;
            }
            if ((i11 & 2) != 0) {
                i10 = extendFromExpired.grantedCount;
            }
            return extendFromExpired.copy(j10, i10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getNewExpiryMillis() {
            return this.newExpiryMillis;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getGrantedCount() {
            return this.grantedCount;
        }

        public final ExtendFromExpired copy(long newExpiryMillis, int grantedCount) {
            return new ExtendFromExpired(newExpiryMillis, grantedCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExtendFromExpired)) {
                return false;
            }
            ExtendFromExpired extendFromExpired = (ExtendFromExpired) other;
            return this.newExpiryMillis == extendFromExpired.newExpiryMillis && this.grantedCount == extendFromExpired.grantedCount;
        }

        public final int getGrantedCount() {
            return this.grantedCount;
        }

        public final long getNewExpiryMillis() {
            return this.newExpiryMillis;
        }

        public int hashCode() {
            return (Long.hashCode(this.newExpiryMillis) * 31) + Integer.hashCode(this.grantedCount);
        }

        public String toString() {
            return "ExtendFromExpired(newExpiryMillis=" + this.newExpiryMillis + ", grantedCount=" + this.grantedCount + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionDecision$NoExtension;", "Lnet/one97/storefront/view/customviews/bonusextension/BonusExtensionDecision;", "<init>", "()V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NoExtension extends BonusExtensionDecision {
        public static final int $stable = 0;
        public static final NoExtension INSTANCE = new NoExtension();

        private NoExtension() {
            super(null);
        }
    }

    public /* synthetic */ BonusExtensionDecision(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final Long getNewExpiryMillisOrNull() {
        if (this instanceof ExtendAboutToExpire) {
            return Long.valueOf(((ExtendAboutToExpire) this).getNewExpiryMillis());
        }
        if (this instanceof ExtendFromExpired) {
            return Long.valueOf(((ExtendFromExpired) this).getNewExpiryMillis());
        }
        if (Intrinsics.areEqual(this, NoExtension.INSTANCE)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean getShouldExtend() {
        return !(this instanceof NoExtension);
    }

    private BonusExtensionDecision() {
    }
}
