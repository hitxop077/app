package Zk;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Zk.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J$\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0082\u0001\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010)R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010&\u001a\u0004\b*\u0010\u0011\"\u0004\b+\u0010)R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010&\u001a\u0004\b,\u0010\u0011\"\u0004\b-\u0010)R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010&\u001a\u0004\b.\u0010\u0011\"\u0004\b/\u0010)R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010&\u001a\u0004\b0\u0010\u0011\"\u0004\b1\u0010)R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010&\u001a\u0004\b2\u0010\u0011\"\u0004\b3\u0010)R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010&\u001a\u0004\b4\u0010\u0011\"\u0004\b5\u0010)R6\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00106\u001a\u0004\b7\u0010\u0019\"\u0004\b8\u00109¨\u0006:"}, d2 = {"LZk/N1vNRFSd;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "startDelay", "endDelay", "bsAnimDuration", "bsAnimResetTimeMinutes", "buttonAnimTargetValue", "buttonAnimStartDelay", "buttonAnimDuration", "Ljava/util/ArrayList;", "LZk/XbU7b;", "Lkotlin/collections/ArrayList;", "feedbackInputs", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/ArrayList;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/util/ArrayList;", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/ArrayList;)LZk/N1vNRFSd;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getStartDelay", "setStartDelay", "(Ljava/lang/Integer;)V", "getEndDelay", "setEndDelay", "getBsAnimDuration", "setBsAnimDuration", "getBsAnimResetTimeMinutes", "setBsAnimResetTimeMinutes", "getButtonAnimTargetValue", "setButtonAnimTargetValue", "getButtonAnimStartDelay", "setButtonAnimStartDelay", "getButtonAnimDuration", "setButtonAnimDuration", "Ljava/util/ArrayList;", "getFeedbackInputs", "setFeedbackInputs", "(Ljava/util/ArrayList;)V", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FeedbackBottomSheetConfig implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("bs_anim_duration")
    private Integer bsAnimDuration;

    @SerializedName("bs_anim_reset_time_minutes")
    private Integer bsAnimResetTimeMinutes;

    @SerializedName("button_anim_duration")
    private Integer buttonAnimDuration;

    @SerializedName("button_anim_start_delay")
    private Integer buttonAnimStartDelay;

    @SerializedName("button_anim_target_value")
    private Integer buttonAnimTargetValue;

    @SerializedName("bs_end_delay")
    private Integer endDelay;

    @SerializedName("bs_feedback_inputs")
    private ArrayList<FeedbackConfig> feedbackInputs;

    @SerializedName("bs_start_delay")
    private Integer startDelay;

    public FeedbackBottomSheetConfig() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeedbackBottomSheetConfig copy$default(FeedbackBottomSheetConfig feedbackBottomSheetConfig, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = feedbackBottomSheetConfig.startDelay;
        }
        if ((i10 & 2) != 0) {
            num2 = feedbackBottomSheetConfig.endDelay;
        }
        if ((i10 & 4) != 0) {
            num3 = feedbackBottomSheetConfig.bsAnimDuration;
        }
        if ((i10 & 8) != 0) {
            num4 = feedbackBottomSheetConfig.bsAnimResetTimeMinutes;
        }
        if ((i10 & 16) != 0) {
            num5 = feedbackBottomSheetConfig.buttonAnimTargetValue;
        }
        if ((i10 & 32) != 0) {
            num6 = feedbackBottomSheetConfig.buttonAnimStartDelay;
        }
        if ((i10 & 64) != 0) {
            num7 = feedbackBottomSheetConfig.buttonAnimDuration;
        }
        if ((i10 & 128) != 0) {
            arrayList = feedbackBottomSheetConfig.feedbackInputs;
        }
        Integer num8 = num7;
        ArrayList arrayList2 = arrayList;
        Integer num9 = num5;
        Integer num10 = num6;
        return feedbackBottomSheetConfig.copy(num, num2, num3, num4, num9, num10, num8, arrayList2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStartDelay() {
        return this.startDelay;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getEndDelay() {
        return this.endDelay;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getBsAnimDuration() {
        return this.bsAnimDuration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getBsAnimResetTimeMinutes() {
        return this.bsAnimResetTimeMinutes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getButtonAnimTargetValue() {
        return this.buttonAnimTargetValue;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getButtonAnimStartDelay() {
        return this.buttonAnimStartDelay;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getButtonAnimDuration() {
        return this.buttonAnimDuration;
    }

    public final ArrayList<FeedbackConfig> component8() {
        return this.feedbackInputs;
    }

    public final FeedbackBottomSheetConfig copy(Integer startDelay, Integer endDelay, Integer bsAnimDuration, Integer bsAnimResetTimeMinutes, Integer buttonAnimTargetValue, Integer buttonAnimStartDelay, Integer buttonAnimDuration, ArrayList<FeedbackConfig> feedbackInputs) {
        return new FeedbackBottomSheetConfig(startDelay, endDelay, bsAnimDuration, bsAnimResetTimeMinutes, buttonAnimTargetValue, buttonAnimStartDelay, buttonAnimDuration, feedbackInputs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedbackBottomSheetConfig)) {
            return false;
        }
        FeedbackBottomSheetConfig feedbackBottomSheetConfig = (FeedbackBottomSheetConfig) other;
        return Intrinsics.areEqual(this.startDelay, feedbackBottomSheetConfig.startDelay) && Intrinsics.areEqual(this.endDelay, feedbackBottomSheetConfig.endDelay) && Intrinsics.areEqual(this.bsAnimDuration, feedbackBottomSheetConfig.bsAnimDuration) && Intrinsics.areEqual(this.bsAnimResetTimeMinutes, feedbackBottomSheetConfig.bsAnimResetTimeMinutes) && Intrinsics.areEqual(this.buttonAnimTargetValue, feedbackBottomSheetConfig.buttonAnimTargetValue) && Intrinsics.areEqual(this.buttonAnimStartDelay, feedbackBottomSheetConfig.buttonAnimStartDelay) && Intrinsics.areEqual(this.buttonAnimDuration, feedbackBottomSheetConfig.buttonAnimDuration) && Intrinsics.areEqual(this.feedbackInputs, feedbackBottomSheetConfig.feedbackInputs);
    }

    public final Integer getBsAnimDuration() {
        return this.bsAnimDuration;
    }

    public final Integer getBsAnimResetTimeMinutes() {
        return this.bsAnimResetTimeMinutes;
    }

    public final Integer getButtonAnimDuration() {
        return this.buttonAnimDuration;
    }

    public final Integer getButtonAnimStartDelay() {
        return this.buttonAnimStartDelay;
    }

    public final Integer getButtonAnimTargetValue() {
        return this.buttonAnimTargetValue;
    }

    public final Integer getEndDelay() {
        return this.endDelay;
    }

    public final ArrayList<FeedbackConfig> getFeedbackInputs() {
        return this.feedbackInputs;
    }

    public final Integer getStartDelay() {
        return this.startDelay;
    }

    public int hashCode() {
        Integer num = this.startDelay;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.endDelay;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.bsAnimDuration;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.bsAnimResetTimeMinutes;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.buttonAnimTargetValue;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.buttonAnimStartDelay;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.buttonAnimDuration;
        int iHashCode7 = (iHashCode6 + (num7 == null ? 0 : num7.hashCode())) * 31;
        ArrayList<FeedbackConfig> arrayList = this.feedbackInputs;
        return iHashCode7 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final void setBsAnimDuration(Integer num) {
        this.bsAnimDuration = num;
    }

    public final void setBsAnimResetTimeMinutes(Integer num) {
        this.bsAnimResetTimeMinutes = num;
    }

    public final void setButtonAnimDuration(Integer num) {
        this.buttonAnimDuration = num;
    }

    public final void setButtonAnimStartDelay(Integer num) {
        this.buttonAnimStartDelay = num;
    }

    public final void setButtonAnimTargetValue(Integer num) {
        this.buttonAnimTargetValue = num;
    }

    public final void setEndDelay(Integer num) {
        this.endDelay = num;
    }

    public final void setFeedbackInputs(ArrayList<FeedbackConfig> arrayList) {
        this.feedbackInputs = arrayList;
    }

    public final void setStartDelay(Integer num) {
        this.startDelay = num;
    }

    public String toString() {
        return "FeedbackBottomSheetConfig(startDelay=" + this.startDelay + ", endDelay=" + this.endDelay + ", bsAnimDuration=" + this.bsAnimDuration + ", bsAnimResetTimeMinutes=" + this.bsAnimResetTimeMinutes + ", buttonAnimTargetValue=" + this.buttonAnimTargetValue + ", buttonAnimStartDelay=" + this.buttonAnimStartDelay + ", buttonAnimDuration=" + this.buttonAnimDuration + ", feedbackInputs=" + this.feedbackInputs + ")";
    }

    public FeedbackBottomSheetConfig(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, ArrayList<FeedbackConfig> arrayList) {
        this.startDelay = num;
        this.endDelay = num2;
        this.bsAnimDuration = num3;
        this.bsAnimResetTimeMinutes = num4;
        this.buttonAnimTargetValue = num5;
        this.buttonAnimStartDelay = num6;
        this.buttonAnimDuration = num7;
        this.feedbackInputs = arrayList;
    }

    public /* synthetic */ FeedbackBottomSheetConfig(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, ArrayList arrayList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 3000 : num, (i10 & 2) != 0 ? 2000 : num2, (i10 & 4) != 0 ? 1000 : num3, (i10 & 8) != 0 ? null : num4, (i10 & 16) != 0 ? null : num5, (i10 & 32) != 0 ? null : num6, (i10 & 64) != 0 ? null : num7, (i10 & 128) != 0 ? null : arrayList);
    }
}
