package net.one97.paytm.passbook.uthdetails;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.passbook.uthdetails.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JF\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0010R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0012¨\u0006%"}, d2 = {"Lnet/one97/paytm/passbook/uthdetails/LNd998w;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "cacheCapacity", "dismissCounter", "", "enable", "", "Lnet/one97/paytm/passbook/uthdetails/RFQ3AA8;", "feedbackCTA", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)Lnet/one97/paytm/passbook/uthdetails/LNd998w;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getCacheCapacity", "getDismissCounter", "Ljava/lang/Boolean;", "getEnable", "Ljava/util/List;", "getFeedbackCTA", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FeedbackDetail implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("cacheCapacity")
    private final Integer cacheCapacity;

    @SerializedName("dismissCounter")
    private final Integer dismissCounter;

    @SerializedName(p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON)
    private final Boolean enable;

    @SerializedName("feedbackCTA")
    private final List<FeedbackCTA> feedbackCTA;

    public FeedbackDetail(Integer num, Integer num2, Boolean bool, List<FeedbackCTA> list) {
        this.cacheCapacity = num;
        this.dismissCounter = num2;
        this.enable = bool;
        this.feedbackCTA = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedbackDetail copy$default(FeedbackDetail feedbackDetail, Integer num, Integer num2, Boolean bool, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = feedbackDetail.cacheCapacity;
        }
        if ((i10 & 2) != 0) {
            num2 = feedbackDetail.dismissCounter;
        }
        if ((i10 & 4) != 0) {
            bool = feedbackDetail.enable;
        }
        if ((i10 & 8) != 0) {
            list = feedbackDetail.feedbackCTA;
        }
        return feedbackDetail.copy(num, num2, bool, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getCacheCapacity() {
        return this.cacheCapacity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDismissCounter() {
        return this.dismissCounter;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getEnable() {
        return this.enable;
    }

    public final List<FeedbackCTA> component4() {
        return this.feedbackCTA;
    }

    public final FeedbackDetail copy(Integer cacheCapacity, Integer dismissCounter, Boolean enable, List<FeedbackCTA> feedbackCTA) {
        return new FeedbackDetail(cacheCapacity, dismissCounter, enable, feedbackCTA);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackDetail)) {
            return false;
        }
        FeedbackDetail feedbackDetail = (FeedbackDetail) other;
        return Intrinsics.areEqual(this.cacheCapacity, feedbackDetail.cacheCapacity) && Intrinsics.areEqual(this.dismissCounter, feedbackDetail.dismissCounter) && Intrinsics.areEqual(this.enable, feedbackDetail.enable) && Intrinsics.areEqual(this.feedbackCTA, feedbackDetail.feedbackCTA);
    }

    public final Integer getCacheCapacity() {
        return this.cacheCapacity;
    }

    public final Integer getDismissCounter() {
        return this.dismissCounter;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final List<FeedbackCTA> getFeedbackCTA() {
        return this.feedbackCTA;
    }

    public int hashCode() {
        Integer num = this.cacheCapacity;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.dismissCounter;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.enable;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<FeedbackCTA> list = this.feedbackCTA;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "FeedbackDetail(cacheCapacity=" + this.cacheCapacity + ", dismissCounter=" + this.dismissCounter + ", enable=" + this.enable + ", feedbackCTA=" + this.feedbackCTA + ")";
    }
}
