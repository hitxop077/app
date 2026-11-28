package Mh;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Mh.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0018\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJF\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001c\u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001d\u0010\n¨\u0006\u001e"}, d2 = {"LMh/LNd998w;", "LMh/MY3jR;", "", "LMh/RFQ3AA8;", "txnTags", "suggestedTags", "searchSupportedTags", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "component3", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)LMh/LNd998w;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getTxnTags", "getSuggestedTags", "getSearchSupportedTags", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Tags extends MY3jR {
    public static final int $stable = 8;

    @SerializedName("searchSupportedTags")
    private final List<TagDetails> searchSupportedTags;

    @SerializedName("suggestedTags")
    private final List<TagDetails> suggestedTags;

    @SerializedName("currentTxnTags")
    private final List<TagDetails> txnTags;

    public Tags() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Tags copy$default(Tags tags, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = tags.txnTags;
        }
        if ((i10 & 2) != 0) {
            list2 = tags.suggestedTags;
        }
        if ((i10 & 4) != 0) {
            list3 = tags.searchSupportedTags;
        }
        return tags.copy(list, list2, list3);
    }

    public final List<TagDetails> component1() {
        return this.txnTags;
    }

    public final List<TagDetails> component2() {
        return this.suggestedTags;
    }

    public final List<TagDetails> component3() {
        return this.searchSupportedTags;
    }

    public final Tags copy(List<TagDetails> txnTags, List<TagDetails> suggestedTags, List<TagDetails> searchSupportedTags) {
        return new Tags(txnTags, suggestedTags, searchSupportedTags);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tags)) {
            return false;
        }
        Tags tags = (Tags) other;
        return Intrinsics.areEqual(this.txnTags, tags.txnTags) && Intrinsics.areEqual(this.suggestedTags, tags.suggestedTags) && Intrinsics.areEqual(this.searchSupportedTags, tags.searchSupportedTags);
    }

    public final List<TagDetails> getSearchSupportedTags() {
        return this.searchSupportedTags;
    }

    public final List<TagDetails> getSuggestedTags() {
        return this.suggestedTags;
    }

    public final List<TagDetails> getTxnTags() {
        return this.txnTags;
    }

    public int hashCode() {
        List<TagDetails> list = this.txnTags;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<TagDetails> list2 = this.suggestedTags;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<TagDetails> list3 = this.searchSupportedTags;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        return "Tags(txnTags=" + this.txnTags + ", suggestedTags=" + this.suggestedTags + ", searchSupportedTags=" + this.searchSupportedTags + ")";
    }

    public /* synthetic */ Tags(List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2, (i10 & 4) != 0 ? null : list3);
    }

    public Tags(List<TagDetails> list, List<TagDetails> list2, List<TagDetails> list3) {
        this.txnTags = list;
        this.suggestedTags = list2;
        this.searchSupportedTags = list3;
    }
}
