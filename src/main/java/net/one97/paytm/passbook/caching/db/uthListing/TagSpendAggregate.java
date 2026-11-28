package net.one97.paytm.passbook.caching.db.uthListing;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\bHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/passbook/caching/db/uthListing/TagSpendAggregate;", "", Item.KEY_TAG, "", "spentAmt", "", "receivedAmt", "spentTxnCount", "", "receivedTxnCount", "<init>", "(Ljava/lang/String;DDII)V", "getTag", "()Ljava/lang/String;", "getSpentAmt", "()D", "getReceivedAmt", "getSpentTxnCount", "()I", "getReceivedTxnCount", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TagSpendAggregate {
    public static final int $stable = 0;
    private final double receivedAmt;
    private final int receivedTxnCount;
    private final double spentAmt;
    private final int spentTxnCount;
    private final String tag;

    public TagSpendAggregate() {
        this(null, 0.0d, 0.0d, 0, 0, 31, null);
    }

    public static /* synthetic */ TagSpendAggregate copy$default(TagSpendAggregate tagSpendAggregate, String str, double d10, double d11, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = tagSpendAggregate.tag;
        }
        if ((i12 & 2) != 0) {
            d10 = tagSpendAggregate.spentAmt;
        }
        if ((i12 & 4) != 0) {
            d11 = tagSpendAggregate.receivedAmt;
        }
        if ((i12 & 8) != 0) {
            i10 = tagSpendAggregate.spentTxnCount;
        }
        if ((i12 & 16) != 0) {
            i11 = tagSpendAggregate.receivedTxnCount;
        }
        double d12 = d11;
        return tagSpendAggregate.copy(str, d10, d12, i10, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getSpentAmt() {
        return this.spentAmt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getReceivedAmt() {
        return this.receivedAmt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSpentTxnCount() {
        return this.spentTxnCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getReceivedTxnCount() {
        return this.receivedTxnCount;
    }

    public final TagSpendAggregate copy(String tag, double spentAmt, double receivedAmt, int spentTxnCount, int receivedTxnCount) {
        return new TagSpendAggregate(tag, spentAmt, receivedAmt, spentTxnCount, receivedTxnCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TagSpendAggregate)) {
            return false;
        }
        TagSpendAggregate tagSpendAggregate = (TagSpendAggregate) other;
        return Intrinsics.areEqual(this.tag, tagSpendAggregate.tag) && Double.compare(this.spentAmt, tagSpendAggregate.spentAmt) == 0 && Double.compare(this.receivedAmt, tagSpendAggregate.receivedAmt) == 0 && this.spentTxnCount == tagSpendAggregate.spentTxnCount && this.receivedTxnCount == tagSpendAggregate.receivedTxnCount;
    }

    public final double getReceivedAmt() {
        return this.receivedAmt;
    }

    public final int getReceivedTxnCount() {
        return this.receivedTxnCount;
    }

    public final double getSpentAmt() {
        return this.spentAmt;
    }

    public final int getSpentTxnCount() {
        return this.spentTxnCount;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        String str = this.tag;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + Double.hashCode(this.spentAmt)) * 31) + Double.hashCode(this.receivedAmt)) * 31) + Integer.hashCode(this.spentTxnCount)) * 31) + Integer.hashCode(this.receivedTxnCount);
    }

    public String toString() {
        return "TagSpendAggregate(tag=" + this.tag + ", spentAmt=" + this.spentAmt + ", receivedAmt=" + this.receivedAmt + ", spentTxnCount=" + this.spentTxnCount + ", receivedTxnCount=" + this.receivedTxnCount + ")";
    }

    public TagSpendAggregate(String str, double d10, double d11, int i10, int i11) {
        this.tag = str;
        this.spentAmt = d10;
        this.receivedAmt = d11;
        this.spentTxnCount = i10;
        this.receivedTxnCount = i11;
    }

    public /* synthetic */ TagSpendAggregate(String str, double d10, double d11, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? 0.0d : d10, (i12 & 4) != 0 ? 0.0d : d11, (i12 & 8) != 0 ? 0 : i10, (i12 & 16) != 0 ? 0 : i11);
    }
}
