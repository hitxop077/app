package p217h2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: h2.NUIvmoc, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J^\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b'\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b*\u0010\u0015R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010\u0018¨\u0006-"}, d2 = {"Lh2/NUIvmoc;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "enable", "", "showCount", "intervalMinutes", "", "tooltipAutoDismissMillis", "showAfterMillis", "", "", "customTypesForReminderButton", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;)V", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "()Ljava/lang/Long;", "component5", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;)Lh2/NUIvmoc;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getEnable", "Ljava/lang/Integer;", "getShowCount", "getIntervalMinutes", "Ljava/lang/Long;", "getTooltipAutoDismissMillis", "getShowAfterMillis", "Ljava/util/List;", "getCustomTypesForReminderButton", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatReminderButtonConfig implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("customTypes")
    private final List<String> customTypesForReminderButton;

    @SerializedName("enable")
    private final Boolean enable;

    @SerializedName("intervalMinutes")
    private final Integer intervalMinutes;

    @SerializedName("showAfterMillis")
    private final Long showAfterMillis;

    @SerializedName("maxTooltipShowCount")
    private final Integer showCount;

    @SerializedName("tooltipAutoDismissMillis")
    private final Long tooltipAutoDismissMillis;

    public ChatReminderButtonConfig(Boolean bool, Integer num, Integer num2, Long l10, Long l11, List<String> list) {
        this.enable = bool;
        this.showCount = num;
        this.intervalMinutes = num2;
        this.tooltipAutoDismissMillis = l10;
        this.showAfterMillis = l11;
        this.customTypesForReminderButton = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatReminderButtonConfig copy$default(ChatReminderButtonConfig chatReminderButtonConfig, Boolean bool, Integer num, Integer num2, Long l10, Long l11, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = chatReminderButtonConfig.enable;
        }
        if ((i10 & 2) != 0) {
            num = chatReminderButtonConfig.showCount;
        }
        if ((i10 & 4) != 0) {
            num2 = chatReminderButtonConfig.intervalMinutes;
        }
        if ((i10 & 8) != 0) {
            l10 = chatReminderButtonConfig.tooltipAutoDismissMillis;
        }
        if ((i10 & 16) != 0) {
            l11 = chatReminderButtonConfig.showAfterMillis;
        }
        if ((i10 & 32) != 0) {
            list = chatReminderButtonConfig.customTypesForReminderButton;
        }
        Long l12 = l11;
        List list2 = list;
        return chatReminderButtonConfig.copy(bool, num, num2, l10, l12, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getShowCount() {
        return this.showCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getIntervalMinutes() {
        return this.intervalMinutes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getTooltipAutoDismissMillis() {
        return this.tooltipAutoDismissMillis;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getShowAfterMillis() {
        return this.showAfterMillis;
    }

    public final List<String> component6() {
        return this.customTypesForReminderButton;
    }

    public final ChatReminderButtonConfig copy(Boolean enable, Integer showCount, Integer intervalMinutes, Long tooltipAutoDismissMillis, Long showAfterMillis, List<String> customTypesForReminderButton) {
        return new ChatReminderButtonConfig(enable, showCount, intervalMinutes, tooltipAutoDismissMillis, showAfterMillis, customTypesForReminderButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatReminderButtonConfig)) {
            return false;
        }
        ChatReminderButtonConfig chatReminderButtonConfig = (ChatReminderButtonConfig) other;
        return Intrinsics.areEqual(this.enable, chatReminderButtonConfig.enable) && Intrinsics.areEqual(this.showCount, chatReminderButtonConfig.showCount) && Intrinsics.areEqual(this.intervalMinutes, chatReminderButtonConfig.intervalMinutes) && Intrinsics.areEqual(this.tooltipAutoDismissMillis, chatReminderButtonConfig.tooltipAutoDismissMillis) && Intrinsics.areEqual(this.showAfterMillis, chatReminderButtonConfig.showAfterMillis) && Intrinsics.areEqual(this.customTypesForReminderButton, chatReminderButtonConfig.customTypesForReminderButton);
    }

    public final List<String> getCustomTypesForReminderButton() {
        return this.customTypesForReminderButton;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Integer getIntervalMinutes() {
        return this.intervalMinutes;
    }

    public final Long getShowAfterMillis() {
        return this.showAfterMillis;
    }

    public final Integer getShowCount() {
        return this.showCount;
    }

    public final Long getTooltipAutoDismissMillis() {
        return this.tooltipAutoDismissMillis;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.showCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.intervalMinutes;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l10 = this.tooltipAutoDismissMillis;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.showAfterMillis;
        int iHashCode5 = (iHashCode4 + (l11 == null ? 0 : l11.hashCode())) * 31;
        List<String> list = this.customTypesForReminderButton;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ChatReminderButtonConfig(enable=" + this.enable + ", showCount=" + this.showCount + ", intervalMinutes=" + this.intervalMinutes + ", tooltipAutoDismissMillis=" + this.tooltipAutoDismissMillis + ", showAfterMillis=" + this.showAfterMillis + ", customTypesForReminderButton=" + this.customTypesForReminderButton + ")";
    }

    public /* synthetic */ ChatReminderButtonConfig(Boolean bool, Integer num, Integer num2, Long l10, Long l11, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, num, num2, l10, l11, (i10 & 32) != 0 ? null : list);
    }
}
