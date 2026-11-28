package p557s7;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: s7.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0012J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0012J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0012J\u0088\u0001\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÇ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\tH×\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\u0002H×\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#H×\u0003¢\u0006\u0004\b&\u0010'R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b*\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b+\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b,\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b1\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b2\u0010\u0012R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b3\u0010\u0012R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b4\u0010\u0012¨\u00065"}, d2 = {"Ls7/W7Cnq5;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "connectTimeout", "writeTimeout", "readTimeout", "maxNumRetries", "", "backoffMultiplier", "", "retryIntervalStratergy", "retryTimeoutStratergy", "retryIntervalMultiplier", "retryTimeoutMultiplier", "retryAfter", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "component4", "component5", "()Ljava/lang/Float;", "component6", "()Ljava/lang/String;", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Ls7/W7Cnq5;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getConnectTimeout", "getWriteTimeout", "getReadTimeout", "getMaxNumRetries", "Ljava/lang/Float;", "getBackoffMultiplier", "Ljava/lang/String;", "getRetryIntervalStratergy", "getRetryTimeoutStratergy", "getRetryIntervalMultiplier", "getRetryTimeoutMultiplier", "getRetryAfter", "android-module-utilityCommon_paytmRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Timeouts extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("back_off_multiplier")
    private final Float backoffMultiplier;

    @SerializedName("connect_timeout")
    private final Integer connectTimeout;

    @SerializedName("max_num_retries")
    private final Integer maxNumRetries;

    @SerializedName("read_timeout")
    private final Integer readTimeout;

    @SerializedName("retry_after")
    private final Integer retryAfter;

    @SerializedName("retry_interval_multiplier")
    private final Integer retryIntervalMultiplier;

    @SerializedName("retry_interval_strategy")
    private final String retryIntervalStratergy;

    @SerializedName("retry_timeout_multiplier")
    private final Integer retryTimeoutMultiplier;

    @SerializedName("retry_timeout_strategy")
    private final String retryTimeoutStratergy;

    @SerializedName("write_timeout")
    private final Integer writeTimeout;

    public Timeouts() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public static /* synthetic */ Timeouts copy$default(Timeouts timeouts, Integer num, Integer num2, Integer num3, Integer num4, Float f10, String str, String str2, Integer num5, Integer num6, Integer num7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = timeouts.connectTimeout;
        }
        if ((i10 & 2) != 0) {
            num2 = timeouts.writeTimeout;
        }
        if ((i10 & 4) != 0) {
            num3 = timeouts.readTimeout;
        }
        if ((i10 & 8) != 0) {
            num4 = timeouts.maxNumRetries;
        }
        if ((i10 & 16) != 0) {
            f10 = timeouts.backoffMultiplier;
        }
        if ((i10 & 32) != 0) {
            str = timeouts.retryIntervalStratergy;
        }
        if ((i10 & 64) != 0) {
            str2 = timeouts.retryTimeoutStratergy;
        }
        if ((i10 & 128) != 0) {
            num5 = timeouts.retryIntervalMultiplier;
        }
        if ((i10 & 256) != 0) {
            num6 = timeouts.retryTimeoutMultiplier;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            num7 = timeouts.retryAfter;
        }
        Integer num8 = num6;
        Integer num9 = num7;
        String str3 = str2;
        Integer num10 = num5;
        Float f11 = f10;
        String str4 = str;
        return timeouts.copy(num, num2, num3, num4, f11, str4, str3, num10, num8, num9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getConnectTimeout() {
        return this.connectTimeout;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getRetryAfter() {
        return this.retryAfter;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getWriteTimeout() {
        return this.writeTimeout;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getReadTimeout() {
        return this.readTimeout;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMaxNumRetries() {
        return this.maxNumRetries;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getBackoffMultiplier() {
        return this.backoffMultiplier;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRetryIntervalStratergy() {
        return this.retryIntervalStratergy;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRetryTimeoutStratergy() {
        return this.retryTimeoutStratergy;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getRetryIntervalMultiplier() {
        return this.retryIntervalMultiplier;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getRetryTimeoutMultiplier() {
        return this.retryTimeoutMultiplier;
    }

    public final Timeouts copy(Integer connectTimeout, Integer writeTimeout, Integer readTimeout, Integer maxNumRetries, Float backoffMultiplier, String retryIntervalStratergy, String retryTimeoutStratergy, Integer retryIntervalMultiplier, Integer retryTimeoutMultiplier, Integer retryAfter) {
        return new Timeouts(connectTimeout, writeTimeout, readTimeout, maxNumRetries, backoffMultiplier, retryIntervalStratergy, retryTimeoutStratergy, retryIntervalMultiplier, retryTimeoutMultiplier, retryAfter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Timeouts)) {
            return false;
        }
        Timeouts timeouts = (Timeouts) other;
        return Intrinsics.areEqual(this.connectTimeout, timeouts.connectTimeout) && Intrinsics.areEqual(this.writeTimeout, timeouts.writeTimeout) && Intrinsics.areEqual(this.readTimeout, timeouts.readTimeout) && Intrinsics.areEqual(this.maxNumRetries, timeouts.maxNumRetries) && Intrinsics.areEqual((Object) this.backoffMultiplier, (Object) timeouts.backoffMultiplier) && Intrinsics.areEqual(this.retryIntervalStratergy, timeouts.retryIntervalStratergy) && Intrinsics.areEqual(this.retryTimeoutStratergy, timeouts.retryTimeoutStratergy) && Intrinsics.areEqual(this.retryIntervalMultiplier, timeouts.retryIntervalMultiplier) && Intrinsics.areEqual(this.retryTimeoutMultiplier, timeouts.retryTimeoutMultiplier) && Intrinsics.areEqual(this.retryAfter, timeouts.retryAfter);
    }

    public final Float getBackoffMultiplier() {
        return this.backoffMultiplier;
    }

    public final Integer getConnectTimeout() {
        return this.connectTimeout;
    }

    public final Integer getMaxNumRetries() {
        return this.maxNumRetries;
    }

    public final Integer getReadTimeout() {
        return this.readTimeout;
    }

    public final Integer getRetryAfter() {
        return this.retryAfter;
    }

    public final Integer getRetryIntervalMultiplier() {
        return this.retryIntervalMultiplier;
    }

    public final String getRetryIntervalStratergy() {
        return this.retryIntervalStratergy;
    }

    public final Integer getRetryTimeoutMultiplier() {
        return this.retryTimeoutMultiplier;
    }

    public final String getRetryTimeoutStratergy() {
        return this.retryTimeoutStratergy;
    }

    public final Integer getWriteTimeout() {
        return this.writeTimeout;
    }

    public int hashCode() {
        Integer num = this.connectTimeout;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.writeTimeout;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.readTimeout;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.maxNumRetries;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Float f10 = this.backoffMultiplier;
        int iHashCode5 = (iHashCode4 + (f10 == null ? 0 : f10.hashCode())) * 31;
        String str = this.retryIntervalStratergy;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.retryTimeoutStratergy;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num5 = this.retryIntervalMultiplier;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.retryTimeoutMultiplier;
        int iHashCode9 = (iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.retryAfter;
        return iHashCode9 + (num7 != null ? num7.hashCode() : 0);
    }

    public String toString() {
        return "Timeouts(connectTimeout=" + this.connectTimeout + ", writeTimeout=" + this.writeTimeout + ", readTimeout=" + this.readTimeout + ", maxNumRetries=" + this.maxNumRetries + ", backoffMultiplier=" + this.backoffMultiplier + ", retryIntervalStratergy=" + this.retryIntervalStratergy + ", retryTimeoutStratergy=" + this.retryTimeoutStratergy + ", retryIntervalMultiplier=" + this.retryIntervalMultiplier + ", retryTimeoutMultiplier=" + this.retryTimeoutMultiplier + ", retryAfter=" + this.retryAfter + ")";
    }

    public /* synthetic */ Timeouts(Integer num, Integer num2, Integer num3, Integer num4, Float f10, String str, String str2, Integer num5, Integer num6, Integer num7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : num3, (i10 & 8) != 0 ? null : num4, (i10 & 16) != 0 ? null : f10, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : str2, (i10 & 128) != 0 ? null : num5, (i10 & 256) != 0 ? null : num6, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : num7);
    }

    public Timeouts(Integer num, Integer num2, Integer num3, Integer num4, Float f10, String str, String str2, Integer num5, Integer num6, Integer num7) {
        this.connectTimeout = num;
        this.writeTimeout = num2;
        this.readTimeout = num3;
        this.maxNumRetries = num4;
        this.backoffMultiplier = f10;
        this.retryIntervalStratergy = str;
        this.retryTimeoutStratergy = str2;
        this.retryIntervalMultiplier = num5;
        this.retryTimeoutMultiplier = num6;
        this.retryAfter = num7;
    }
}
