package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJV\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0010\u0010\fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0011\u0010\fR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/GroupPayOptionsPriorities;", "", "paytmFeatured", "", "userProfileSarvatra", "savedInstruments", "savedMandateBanks", "upiProfile", "otherOptions", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getPaytmFeatured", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUserProfileSarvatra", "getSavedInstruments", "getSavedMandateBanks", "getUpiProfile", "getOtherOptions", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lnet/one97/paytm/nativesdk/common/model/GroupPayOptionsPriorities;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GroupPayOptionsPriorities {
    public static final int $stable = 0;

    @SerializedName("other_options")
    private final Integer otherOptions;

    @SerializedName("paytm_featured")
    private final Integer paytmFeatured;

    @SerializedName("savedInstruments")
    private final Integer savedInstruments;

    @SerializedName("savedMandateBanks")
    private final Integer savedMandateBanks;

    @SerializedName("upiProfile")
    private final Integer upiProfile;

    @SerializedName("userProfileSarvatra")
    private final Integer userProfileSarvatra;

    public GroupPayOptionsPriorities() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ GroupPayOptionsPriorities copy$default(GroupPayOptionsPriorities groupPayOptionsPriorities, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = groupPayOptionsPriorities.paytmFeatured;
        }
        if ((i10 & 2) != 0) {
            num2 = groupPayOptionsPriorities.userProfileSarvatra;
        }
        if ((i10 & 4) != 0) {
            num3 = groupPayOptionsPriorities.savedInstruments;
        }
        if ((i10 & 8) != 0) {
            num4 = groupPayOptionsPriorities.savedMandateBanks;
        }
        if ((i10 & 16) != 0) {
            num5 = groupPayOptionsPriorities.upiProfile;
        }
        if ((i10 & 32) != 0) {
            num6 = groupPayOptionsPriorities.otherOptions;
        }
        Integer num7 = num5;
        Integer num8 = num6;
        return groupPayOptionsPriorities.copy(num, num2, num3, num4, num7, num8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getPaytmFeatured() {
        return this.paytmFeatured;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getUserProfileSarvatra() {
        return this.userProfileSarvatra;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSavedInstruments() {
        return this.savedInstruments;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSavedMandateBanks() {
        return this.savedMandateBanks;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getUpiProfile() {
        return this.upiProfile;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getOtherOptions() {
        return this.otherOptions;
    }

    public final GroupPayOptionsPriorities copy(Integer paytmFeatured, Integer userProfileSarvatra, Integer savedInstruments, Integer savedMandateBanks, Integer upiProfile, Integer otherOptions) {
        return new GroupPayOptionsPriorities(paytmFeatured, userProfileSarvatra, savedInstruments, savedMandateBanks, upiProfile, otherOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupPayOptionsPriorities)) {
            return false;
        }
        GroupPayOptionsPriorities groupPayOptionsPriorities = (GroupPayOptionsPriorities) other;
        return Intrinsics.areEqual(this.paytmFeatured, groupPayOptionsPriorities.paytmFeatured) && Intrinsics.areEqual(this.userProfileSarvatra, groupPayOptionsPriorities.userProfileSarvatra) && Intrinsics.areEqual(this.savedInstruments, groupPayOptionsPriorities.savedInstruments) && Intrinsics.areEqual(this.savedMandateBanks, groupPayOptionsPriorities.savedMandateBanks) && Intrinsics.areEqual(this.upiProfile, groupPayOptionsPriorities.upiProfile) && Intrinsics.areEqual(this.otherOptions, groupPayOptionsPriorities.otherOptions);
    }

    public final Integer getOtherOptions() {
        return this.otherOptions;
    }

    public final Integer getPaytmFeatured() {
        return this.paytmFeatured;
    }

    public final Integer getSavedInstruments() {
        return this.savedInstruments;
    }

    public final Integer getSavedMandateBanks() {
        return this.savedMandateBanks;
    }

    public final Integer getUpiProfile() {
        return this.upiProfile;
    }

    public final Integer getUserProfileSarvatra() {
        return this.userProfileSarvatra;
    }

    public int hashCode() {
        Integer num = this.paytmFeatured;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.userProfileSarvatra;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.savedInstruments;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.savedMandateBanks;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.upiProfile;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.otherOptions;
        return iHashCode5 + (num6 != null ? num6.hashCode() : 0);
    }

    public String toString() {
        return "GroupPayOptionsPriorities(paytmFeatured=" + this.paytmFeatured + ", userProfileSarvatra=" + this.userProfileSarvatra + ", savedInstruments=" + this.savedInstruments + ", savedMandateBanks=" + this.savedMandateBanks + ", upiProfile=" + this.upiProfile + ", otherOptions=" + this.otherOptions + ")";
    }

    public GroupPayOptionsPriorities(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.paytmFeatured = num;
        this.userProfileSarvatra = num2;
        this.savedInstruments = num3;
        this.savedMandateBanks = num4;
        this.upiProfile = num5;
        this.otherOptions = num6;
    }

    public /* synthetic */ GroupPayOptionsPriorities(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1 : num, (i10 & 2) != 0 ? 2 : num2, (i10 & 4) != 0 ? 3 : num3, (i10 & 8) != 0 ? 4 : num4, (i10 & 16) != 0 ? 2 : num5, (i10 & 32) != 0 ? 5 : num6);
    }
}
