package p389mk;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: mk.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J4\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000eJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u0010¨\u0006 "}, d2 = {"Lmk/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "initialDelay", "pollTime", "maxTries", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getInitialDelayMilliSec", "()J", "getPollingTimeMilliSec", "", "getMaxRetriesInt", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lmk/MY3jR;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getInitialDelay", "getPollTime", "getMaxTries", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiPluginCommonMapperDetailsModel extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("initialDelay")
    private final String initialDelay;

    @SerializedName("maxTries")
    private final String maxTries;

    @SerializedName("pollTime")
    private final String pollTime;

    public UpiPluginCommonMapperDetailsModel(String str, String str2, String str3) {
        this.initialDelay = str;
        this.pollTime = str2;
        this.maxTries = str3;
    }

    public static /* synthetic */ UpiPluginCommonMapperDetailsModel copy$default(UpiPluginCommonMapperDetailsModel upiPluginCommonMapperDetailsModel, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = upiPluginCommonMapperDetailsModel.initialDelay;
        }
        if ((i10 & 2) != 0) {
            str2 = upiPluginCommonMapperDetailsModel.pollTime;
        }
        if ((i10 & 4) != 0) {
            str3 = upiPluginCommonMapperDetailsModel.maxTries;
        }
        return upiPluginCommonMapperDetailsModel.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInitialDelay() {
        return this.initialDelay;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPollTime() {
        return this.pollTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMaxTries() {
        return this.maxTries;
    }

    public final UpiPluginCommonMapperDetailsModel copy(String initialDelay, String pollTime, String maxTries) {
        return new UpiPluginCommonMapperDetailsModel(initialDelay, pollTime, maxTries);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiPluginCommonMapperDetailsModel)) {
            return false;
        }
        UpiPluginCommonMapperDetailsModel upiPluginCommonMapperDetailsModel = (UpiPluginCommonMapperDetailsModel) other;
        return Intrinsics.areEqual(this.initialDelay, upiPluginCommonMapperDetailsModel.initialDelay) && Intrinsics.areEqual(this.pollTime, upiPluginCommonMapperDetailsModel.pollTime) && Intrinsics.areEqual(this.maxTries, upiPluginCommonMapperDetailsModel.maxTries);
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

    public final int getMaxRetriesInt() {
        Integer intOrNull;
        String str = this.maxTries;
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    public final String getMaxTries() {
        return this.maxTries;
    }

    public final String getPollTime() {
        return this.pollTime;
    }

    public final long getPollingTimeMilliSec() {
        Long longOrNull;
        String str = this.pollTime;
        if (str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) {
            return 0L;
        }
        return longOrNull.longValue();
    }

    public int hashCode() {
        String str = this.initialDelay;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pollTime;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.maxTries;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "UpiPluginCommonMapperDetailsModel(initialDelay=" + this.initialDelay + ", pollTime=" + this.pollTime + ", maxTries=" + this.maxTries + ")";
    }
}
