package net.one97.paytm.passbook.uthdetails;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.passbook.uthdetails.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u0005\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001b\u0010\n¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/passbook/uthdetails/RFQ3AA8;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "emojiUnicode", "", "isPositive", "feedbackLabel", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lnet/one97/paytm/passbook/uthdetails/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEmojiUnicode", "Ljava/lang/Boolean;", "getFeedbackLabel", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FeedbackCTA implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("emojiUniCode")
    private final String emojiUnicode;

    @SerializedName("feedbackLable")
    private final String feedbackLabel;

    @SerializedName("isPositive")
    private final Boolean isPositive;

    public FeedbackCTA(String str, Boolean bool, String str2) {
        this.emojiUnicode = str;
        this.isPositive = bool;
        this.feedbackLabel = str2;
    }

    public static /* synthetic */ FeedbackCTA copy$default(FeedbackCTA feedbackCTA, String str, Boolean bool, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = feedbackCTA.emojiUnicode;
        }
        if ((i10 & 2) != 0) {
            bool = feedbackCTA.isPositive;
        }
        if ((i10 & 4) != 0) {
            str2 = feedbackCTA.feedbackLabel;
        }
        return feedbackCTA.copy(str, bool, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmojiUnicode() {
        return this.emojiUnicode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsPositive() {
        return this.isPositive;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFeedbackLabel() {
        return this.feedbackLabel;
    }

    public final FeedbackCTA copy(String emojiUnicode, Boolean isPositive, String feedbackLabel) {
        return new FeedbackCTA(emojiUnicode, isPositive, feedbackLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackCTA)) {
            return false;
        }
        FeedbackCTA feedbackCTA = (FeedbackCTA) other;
        return Intrinsics.areEqual(this.emojiUnicode, feedbackCTA.emojiUnicode) && Intrinsics.areEqual(this.isPositive, feedbackCTA.isPositive) && Intrinsics.areEqual(this.feedbackLabel, feedbackCTA.feedbackLabel);
    }

    public final String getEmojiUnicode() {
        return this.emojiUnicode;
    }

    public final String getFeedbackLabel() {
        return this.feedbackLabel;
    }

    public int hashCode() {
        String str = this.emojiUnicode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isPositive;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.feedbackLabel;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final Boolean isPositive() {
        return this.isPositive;
    }

    public String toString() {
        return "FeedbackCTA(emojiUnicode=" + this.emojiUnicode + ", isPositive=" + this.isPositive + ", feedbackLabel=" + this.feedbackLabel + ")";
    }
}
