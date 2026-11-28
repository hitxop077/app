package net.one97.paytm.moneytransfer.eas.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.model.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\nJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/model/W7Cnq5;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "maxRetries", "", "", "nonRetriableErrorCodes", "<init>", "(ILjava/util/List;)V", "component1", "()I", "component2", "()Ljava/util/List;", "copy", "(ILjava/util/List;)Lnet/one97/paytm/moneytransfer/eas/model/W7Cnq5;", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getMaxRetries", "Ljava/util/List;", "getNonRetriableErrorCodes", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EasConfigMetaData extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("maxRetries")
    private final int maxRetries;

    @SerializedName("nonRetriableErrorCodes")
    private final List<String> nonRetriableErrorCodes;

    public EasConfigMetaData(int i10, List<String> nonRetriableErrorCodes) {
        Intrinsics.checkNotNullParameter(nonRetriableErrorCodes, "nonRetriableErrorCodes");
        this.maxRetries = i10;
        this.nonRetriableErrorCodes = nonRetriableErrorCodes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EasConfigMetaData copy$default(EasConfigMetaData easConfigMetaData, int i10, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = easConfigMetaData.maxRetries;
        }
        if ((i11 & 2) != 0) {
            list = easConfigMetaData.nonRetriableErrorCodes;
        }
        return easConfigMetaData.copy(i10, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public final List<String> component2() {
        return this.nonRetriableErrorCodes;
    }

    public final EasConfigMetaData copy(int maxRetries, List<String> nonRetriableErrorCodes) {
        Intrinsics.checkNotNullParameter(nonRetriableErrorCodes, "nonRetriableErrorCodes");
        return new EasConfigMetaData(maxRetries, nonRetriableErrorCodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EasConfigMetaData)) {
            return false;
        }
        EasConfigMetaData easConfigMetaData = (EasConfigMetaData) other;
        return this.maxRetries == easConfigMetaData.maxRetries && Intrinsics.areEqual(this.nonRetriableErrorCodes, easConfigMetaData.nonRetriableErrorCodes);
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public final List<String> getNonRetriableErrorCodes() {
        return this.nonRetriableErrorCodes;
    }

    public int hashCode() {
        return (Integer.hashCode(this.maxRetries) * 31) + this.nonRetriableErrorCodes.hashCode();
    }

    public String toString() {
        return "EasConfigMetaData(maxRetries=" + this.maxRetries + ", nonRetriableErrorCodes=" + this.nonRetriableErrorCodes + ")";
    }
}
