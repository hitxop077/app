package net.one97.paytm.moneytransfer.eas.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJj\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0011J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b,\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b-\u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u0019R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b1\u0010\u001b¨\u00062"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "connectTimeout", "writeTimeout", "readTimeout", "", "backOffMultiplier", "retries", "localTimeout", "maxRetries", "", "", "nonRetriableErrorCodes", "<init>", "(IIIFIILjava/lang/Integer;Ljava/util/List;)V", "component1", "()I", "component2", "component3", "component4", "()F", "component5", "component6", "component7", "()Ljava/lang/Integer;", "component8", "()Ljava/util/List;", "copy", "(IIIFIILjava/lang/Integer;Ljava/util/List;)Lnet/one97/paytm/moneytransfer/eas/model/MY3jR;", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getConnectTimeout", "getWriteTimeout", "getReadTimeout", "F", "getBackOffMultiplier", "getRetries", "getLocalTimeout", "Ljava/lang/Integer;", "getMaxRetries", "Ljava/util/List;", "getNonRetriableErrorCodes", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MY3jR extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("backOffMultiplier")
    private final float backOffMultiplier;

    @SerializedName("connectTimeout")
    private final int connectTimeout;

    @SerializedName("localTimeout")
    private final int localTimeout;

    @SerializedName("maxRetries")
    private final Integer maxRetries;

    @SerializedName("nonRetriableErrorCodes")
    private final List<String> nonRetriableErrorCodes;

    @SerializedName("readTimeout")
    private final int readTimeout;

    @SerializedName("retries")
    private final int retries;

    @SerializedName("writeTimeout")
    private final int writeTimeout;

    public /* synthetic */ MY3jR(int i10, int i11, int i12, float f10, int i13, int i14, Integer num, List list, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, f10, i13, i14, (i15 & 64) != 0 ? null : num, (i15 & 128) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, int i10, int i11, int i12, float f10, int i13, int i14, Integer num, List list, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i10 = mY3jR.connectTimeout;
        }
        if ((i15 & 2) != 0) {
            i11 = mY3jR.writeTimeout;
        }
        if ((i15 & 4) != 0) {
            i12 = mY3jR.readTimeout;
        }
        if ((i15 & 8) != 0) {
            f10 = mY3jR.backOffMultiplier;
        }
        if ((i15 & 16) != 0) {
            i13 = mY3jR.retries;
        }
        if ((i15 & 32) != 0) {
            i14 = mY3jR.localTimeout;
        }
        if ((i15 & 64) != 0) {
            num = mY3jR.maxRetries;
        }
        if ((i15 & 128) != 0) {
            list = mY3jR.nonRetriableErrorCodes;
        }
        Integer num2 = num;
        List list2 = list;
        int i16 = i13;
        int i17 = i14;
        return mY3jR.copy(i10, i11, i12, f10, i16, i17, num2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWriteTimeout() {
        return this.writeTimeout;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getReadTimeout() {
        return this.readTimeout;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getBackOffMultiplier() {
        return this.backOffMultiplier;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRetries() {
        return this.retries;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getLocalTimeout() {
        return this.localTimeout;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getMaxRetries() {
        return this.maxRetries;
    }

    public final List<String> component8() {
        return this.nonRetriableErrorCodes;
    }

    public final MY3jR copy(int connectTimeout, int writeTimeout, int readTimeout, float backOffMultiplier, int retries, int localTimeout, Integer maxRetries, List<String> nonRetriableErrorCodes) {
        return new MY3jR(connectTimeout, writeTimeout, readTimeout, backOffMultiplier, retries, localTimeout, maxRetries, nonRetriableErrorCodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) other;
        return this.connectTimeout == mY3jR.connectTimeout && this.writeTimeout == mY3jR.writeTimeout && this.readTimeout == mY3jR.readTimeout && Float.compare(this.backOffMultiplier, mY3jR.backOffMultiplier) == 0 && this.retries == mY3jR.retries && this.localTimeout == mY3jR.localTimeout && Intrinsics.areEqual(this.maxRetries, mY3jR.maxRetries) && Intrinsics.areEqual(this.nonRetriableErrorCodes, mY3jR.nonRetriableErrorCodes);
    }

    public final float getBackOffMultiplier() {
        return this.backOffMultiplier;
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    public final int getLocalTimeout() {
        return this.localTimeout;
    }

    public final Integer getMaxRetries() {
        return this.maxRetries;
    }

    public final List<String> getNonRetriableErrorCodes() {
        return this.nonRetriableErrorCodes;
    }

    public final int getReadTimeout() {
        return this.readTimeout;
    }

    public final int getRetries() {
        return this.retries;
    }

    public final int getWriteTimeout() {
        return this.writeTimeout;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.connectTimeout) * 31) + Integer.hashCode(this.writeTimeout)) * 31) + Integer.hashCode(this.readTimeout)) * 31) + Float.hashCode(this.backOffMultiplier)) * 31) + Integer.hashCode(this.retries)) * 31) + Integer.hashCode(this.localTimeout)) * 31;
        Integer num = this.maxRetries;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.nonRetriableErrorCodes;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public MY3jR(int i10, int i11, int i12, float f10, int i13, int i14, Integer num, List<String> list) {
        this.connectTimeout = i10;
        this.writeTimeout = i11;
        this.readTimeout = i12;
        this.backOffMultiplier = f10;
        this.retries = i13;
        this.localTimeout = i14;
        this.maxRetries = num;
        this.nonRetriableErrorCodes = list;
    }

    public String toString() {
        return "ApiConfig(connectTimeout=" + this.connectTimeout + ", writeTimeout=" + this.writeTimeout + ", readTimeout=" + this.readTimeout + ", backOffMultiplier=" + this.backOffMultiplier + ", retries=" + this.retries + ", localTimeout=" + this.localTimeout + ", maxRetries=" + this.maxRetries + YiyAhAFssd.jTOeRZBuwKlbkk + this.nonRetriableErrorCodes + ")";
    }
}
