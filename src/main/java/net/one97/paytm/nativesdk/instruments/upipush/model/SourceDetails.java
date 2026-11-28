package net.one97.paytm.nativesdk.instruments.upipush.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upipush/model/SourceDetails;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "title", "", "subheader2", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/SubHeader2;", "expandedSubheader", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/ExpandedSubheader;", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/upipush/model/SubHeader2;Lnet/one97/paytm/nativesdk/instruments/upipush/model/ExpandedSubheader;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getSubheader2", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/SubHeader2;", "setSubheader2", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/SubHeader2;)V", "getExpandedSubheader", "()Lnet/one97/paytm/nativesdk/instruments/upipush/model/ExpandedSubheader;", "setExpandedSubheader", "(Lnet/one97/paytm/nativesdk/instruments/upipush/model/ExpandedSubheader;)V", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SourceDetails extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("expandedSubheader")
    private ExpandedSubheader expandedSubheader;

    @SerializedName("subheader2")
    private SubHeader2 subheader2;

    @SerializedName("title")
    private String title;

    public SourceDetails() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SourceDetails copy$default(SourceDetails sourceDetails, String str, SubHeader2 subHeader2, ExpandedSubheader expandedSubheader, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sourceDetails.title;
        }
        if ((i10 & 2) != 0) {
            subHeader2 = sourceDetails.subheader2;
        }
        if ((i10 & 4) != 0) {
            expandedSubheader = sourceDetails.expandedSubheader;
        }
        return sourceDetails.copy(str, subHeader2, expandedSubheader);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SubHeader2 getSubheader2() {
        return this.subheader2;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ExpandedSubheader getExpandedSubheader() {
        return this.expandedSubheader;
    }

    public final SourceDetails copy(String title, SubHeader2 subheader2, ExpandedSubheader expandedSubheader) {
        return new SourceDetails(title, subheader2, expandedSubheader);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SourceDetails)) {
            return false;
        }
        SourceDetails sourceDetails = (SourceDetails) other;
        return Intrinsics.areEqual(this.title, sourceDetails.title) && Intrinsics.areEqual(this.subheader2, sourceDetails.subheader2) && Intrinsics.areEqual(this.expandedSubheader, sourceDetails.expandedSubheader);
    }

    public final ExpandedSubheader getExpandedSubheader() {
        return this.expandedSubheader;
    }

    public final SubHeader2 getSubheader2() {
        return this.subheader2;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SubHeader2 subHeader2 = this.subheader2;
        int iHashCode2 = (iHashCode + (subHeader2 == null ? 0 : subHeader2.hashCode())) * 31;
        ExpandedSubheader expandedSubheader = this.expandedSubheader;
        return iHashCode2 + (expandedSubheader != null ? expandedSubheader.hashCode() : 0);
    }

    public final void setExpandedSubheader(ExpandedSubheader expandedSubheader) {
        this.expandedSubheader = expandedSubheader;
    }

    public final void setSubheader2(SubHeader2 subHeader2) {
        this.subheader2 = subHeader2;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "SourceDetails(title=" + this.title + ", subheader2=" + this.subheader2 + ", expandedSubheader=" + this.expandedSubheader + ")";
    }

    public /* synthetic */ SourceDetails(String str, SubHeader2 subHeader2, ExpandedSubheader expandedSubheader, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : subHeader2, (i10 & 4) != 0 ? null : expandedSubheader);
    }

    public SourceDetails(String str, SubHeader2 subHeader2, ExpandedSubheader expandedSubheader) {
        this.title = str;
        this.subheader2 = subHeader2;
        this.expandedSubheader = expandedSubheader;
    }
}
