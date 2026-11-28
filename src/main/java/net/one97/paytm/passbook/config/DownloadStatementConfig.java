package net.one97.paytm.passbook.config;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003JJ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0006HÖ\u0001J\t\u0010$\u001a\u00020\nHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lnet/one97/paytm/passbook/config/DownloadStatementConfig;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "tooltipVisibilityDelay", "", "tooltipAutoDismissDuration", "tooltipVisibilityCount", "", "showDownload", "", "deeplink", "", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)V", "getTooltipVisibilityDelay", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTooltipAutoDismissDuration", "getTooltipVisibilityCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getShowDownload", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDeeplink", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)Lnet/one97/paytm/passbook/config/DownloadStatementConfig;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DownloadStatementConfig implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("deeplink")
    private final String deeplink;

    @SerializedName("showDownload")
    private final Boolean showDownload;

    @SerializedName("tooltipAutoDismissDuration")
    private final Long tooltipAutoDismissDuration;

    @SerializedName("tooltipVisibilityCount")
    private final Integer tooltipVisibilityCount;

    @SerializedName("tooltipVisibilityDelay")
    private final Long tooltipVisibilityDelay;

    public DownloadStatementConfig(Long l10, Long l11, Integer num, Boolean bool, String str) {
        this.tooltipVisibilityDelay = l10;
        this.tooltipAutoDismissDuration = l11;
        this.tooltipVisibilityCount = num;
        this.showDownload = bool;
        this.deeplink = str;
    }

    public static /* synthetic */ DownloadStatementConfig copy$default(DownloadStatementConfig downloadStatementConfig, Long l10, Long l11, Integer num, Boolean bool, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = downloadStatementConfig.tooltipVisibilityDelay;
        }
        if ((i10 & 2) != 0) {
            l11 = downloadStatementConfig.tooltipAutoDismissDuration;
        }
        if ((i10 & 4) != 0) {
            num = downloadStatementConfig.tooltipVisibilityCount;
        }
        if ((i10 & 8) != 0) {
            bool = downloadStatementConfig.showDownload;
        }
        if ((i10 & 16) != 0) {
            str = downloadStatementConfig.deeplink;
        }
        String str2 = str;
        Integer num2 = num;
        return downloadStatementConfig.copy(l10, l11, num2, bool, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getTooltipVisibilityDelay() {
        return this.tooltipVisibilityDelay;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getTooltipAutoDismissDuration() {
        return this.tooltipAutoDismissDuration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTooltipVisibilityCount() {
        return this.tooltipVisibilityCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getShowDownload() {
        return this.showDownload;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    public final DownloadStatementConfig copy(Long tooltipVisibilityDelay, Long tooltipAutoDismissDuration, Integer tooltipVisibilityCount, Boolean showDownload, String deeplink) {
        return new DownloadStatementConfig(tooltipVisibilityDelay, tooltipAutoDismissDuration, tooltipVisibilityCount, showDownload, deeplink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadStatementConfig)) {
            return false;
        }
        DownloadStatementConfig downloadStatementConfig = (DownloadStatementConfig) other;
        return Intrinsics.areEqual(this.tooltipVisibilityDelay, downloadStatementConfig.tooltipVisibilityDelay) && Intrinsics.areEqual(this.tooltipAutoDismissDuration, downloadStatementConfig.tooltipAutoDismissDuration) && Intrinsics.areEqual(this.tooltipVisibilityCount, downloadStatementConfig.tooltipVisibilityCount) && Intrinsics.areEqual(this.showDownload, downloadStatementConfig.showDownload) && Intrinsics.areEqual(this.deeplink, downloadStatementConfig.deeplink);
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final Boolean getShowDownload() {
        return this.showDownload;
    }

    public final Long getTooltipAutoDismissDuration() {
        return this.tooltipAutoDismissDuration;
    }

    public final Integer getTooltipVisibilityCount() {
        return this.tooltipVisibilityCount;
    }

    public final Long getTooltipVisibilityDelay() {
        return this.tooltipVisibilityDelay;
    }

    public int hashCode() {
        Long l10 = this.tooltipVisibilityDelay;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.tooltipAutoDismissDuration;
        int iHashCode2 = (iHashCode + (l11 == null ? 0 : l11.hashCode())) * 31;
        Integer num = this.tooltipVisibilityCount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.showDownload;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.deeplink;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "DownloadStatementConfig(tooltipVisibilityDelay=" + this.tooltipVisibilityDelay + ", tooltipAutoDismissDuration=" + this.tooltipAutoDismissDuration + ", tooltipVisibilityCount=" + this.tooltipVisibilityCount + ", showDownload=" + this.showDownload + ", deeplink=" + this.deeplink + ")";
    }
}
