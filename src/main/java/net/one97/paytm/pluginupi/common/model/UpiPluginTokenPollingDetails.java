package net.one97.paytm.pluginupi.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.PGzD6265, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0018\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JF\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0012J\u0010\u0010\u001a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0010J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0012\"\u0004\b\"\u0010#R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010 \u001a\u0004\b$\u0010\u0012\"\u0004\b%\u0010#R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010 \u001a\u0004\b&\u0010\u0012\"\u0004\b'\u0010#R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0016¨\u0006*"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/PGzD6265;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "initialDelay", "pollingTime", "maxRetries", "", "", "pollIntervalList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "getInitialDelayMilliSec", "()J", "getPollingTimeMilliSec", "getMaxRetriesInt", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lnet/one97/paytm/pluginupi/common/model/PGzD6265;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getInitialDelay", "setInitialDelay", "(Ljava/lang/String;)V", "getPollingTime", "setPollingTime", "getMaxRetries", "setMaxRetries", "Ljava/util/List;", "getPollIntervalList", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginTokenPollingDetails extends SFMiYa {
    public static final int $stable = 8;

    @SerializedName("initialDelay")
    private String initialDelay;

    @SerializedName("maxRetries")
    private String maxRetries;

    @SerializedName("pollIntervalList")
    private final List<Integer> pollIntervalList;

    @SerializedName("pollingTime")
    private String pollingTime;

    public /* synthetic */ UpiPluginTokenPollingDetails(String str, String str2, String str3, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpiPluginTokenPollingDetails copy$default(UpiPluginTokenPollingDetails upiPluginTokenPollingDetails, String str, String str2, String str3, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginTokenPollingDetails.initialDelay;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPluginTokenPollingDetails.pollingTime;
        }
        if ((i10 & 4) != 0) {
            str3 = upiPluginTokenPollingDetails.maxRetries;
        }
        if ((i10 & 8) != 0) {
            list = upiPluginTokenPollingDetails.pollIntervalList;
        }
        return upiPluginTokenPollingDetails.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInitialDelay() {
        return this.initialDelay;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPollingTime() {
        return this.pollingTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMaxRetries() {
        return this.maxRetries;
    }

    public final List<Integer> component4() {
        return this.pollIntervalList;
    }

    public final UpiPluginTokenPollingDetails copy(String initialDelay, String pollingTime, String maxRetries, List<Integer> pollIntervalList) {
        return new UpiPluginTokenPollingDetails(initialDelay, pollingTime, maxRetries, pollIntervalList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginTokenPollingDetails)) {
            return false;
        }
        UpiPluginTokenPollingDetails upiPluginTokenPollingDetails = (UpiPluginTokenPollingDetails) other;
        return Intrinsics.areEqual(this.initialDelay, upiPluginTokenPollingDetails.initialDelay) && Intrinsics.areEqual(this.pollingTime, upiPluginTokenPollingDetails.pollingTime) && Intrinsics.areEqual(this.maxRetries, upiPluginTokenPollingDetails.maxRetries) && Intrinsics.areEqual(this.pollIntervalList, upiPluginTokenPollingDetails.pollIntervalList);
    }

    public final String getInitialDelay() {
        return this.initialDelay;
    }

    public final long getInitialDelayMilliSec() {
        Long longOrNull;
        String str = this.initialDelay;
        if (str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) {
            return 0L;
        }
        return longOrNull.longValue();
    }

    public final String getMaxRetries() {
        return this.maxRetries;
    }

    public final int getMaxRetriesInt() {
        Integer intOrNull;
        String str = this.maxRetries;
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    public final List<Integer> getPollIntervalList() {
        return this.pollIntervalList;
    }

    public final String getPollingTime() {
        return this.pollingTime;
    }

    public final long getPollingTimeMilliSec() {
        Long longOrNull;
        String str = this.pollingTime;
        if (str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) {
            return 0L;
        }
        return longOrNull.longValue();
    }

    public int hashCode() {
        String str = this.initialDelay;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pollingTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.maxRetries;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Integer> list = this.pollIntervalList;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final void setInitialDelay(String str) {
        this.initialDelay = str;
    }

    public final void setMaxRetries(String str) {
        this.maxRetries = str;
    }

    public final void setPollingTime(String str) {
        this.pollingTime = str;
    }

    public String toString() {
        return "UpiPluginTokenPollingDetails(initialDelay=" + this.initialDelay + ", pollingTime=" + this.pollingTime + ", maxRetries=" + this.maxRetries + ", pollIntervalList=" + this.pollIntervalList + ")";
    }

    public UpiPluginTokenPollingDetails(String str, String str2, String str3, List<Integer> list) {
        this.initialDelay = str;
        this.pollingTime = str2;
        this.maxRetries = str3;
        this.pollIntervalList = list;
    }
}
