package Sb;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: Sb.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"LSb/AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "version", "", SFMiYa.KEY_RESPONSE_TYPE, "", "hasNext", "<init>", "(JLjava/lang/String;Z)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(JLjava/lang/String;Z)LSb/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "J", "getVersion", "setVersion", "(J)V", "Ljava/lang/String;", "getResponseType", "setResponseType", "(Ljava/lang/String;)V", "Z", "getHasNext", "setHasNext", "(Z)V", "appmanager_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MetaInfo extends IJRPaytmDataModel {

    @SerializedName("has_next")
    private boolean hasNext;

    @SerializedName("response_type")
    private String responseType;

    @SerializedName("current_version")
    private long version;

    public MetaInfo(long j10, String responseType, boolean z10) {
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        this.version = j10;
        this.responseType = responseType;
        this.hasNext = z10;
    }

    public static /* synthetic */ MetaInfo copy$default(MetaInfo metaInfo, long j10, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = metaInfo.version;
        }
        if ((i10 & 2) != 0) {
            str = metaInfo.responseType;
        }
        if ((i10 & 4) != 0) {
            z10 = metaInfo.hasNext;
        }
        return metaInfo.copy(j10, str, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResponseType() {
        return this.responseType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasNext() {
        return this.hasNext;
    }

    public final MetaInfo copy(long version, String responseType, boolean hasNext) {
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        return new MetaInfo(version, responseType, hasNext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaInfo)) {
            return false;
        }
        MetaInfo metaInfo = (MetaInfo) other;
        return this.version == metaInfo.version && Intrinsics.areEqual(this.responseType, metaInfo.responseType) && this.hasNext == metaInfo.hasNext;
    }

    public final boolean getHasNext() {
        return this.hasNext;
    }

    public final String getResponseType() {
        return this.responseType;
    }

    public final long getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((Long.hashCode(this.version) * 31) + this.responseType.hashCode()) * 31) + Boolean.hashCode(this.hasNext);
    }

    public final void setHasNext(boolean z10) {
        this.hasNext = z10;
    }

    public final void setResponseType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.responseType = str;
    }

    public final void setVersion(long j10) {
        this.version = j10;
    }

    public String toString() {
        return "MetaInfo(version=" + this.version + ", responseType=" + this.responseType + ", hasNext=" + this.hasNext + ")";
    }
}
