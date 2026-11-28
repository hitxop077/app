package V2;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: V2.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0016\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001e"}, d2 = {"LV2/XbU7b;", "", "LV2/W7Cnq5;", "data", "", "status", "statusCode", AddMoneyConstants.THIRD_PARTY_ERROR, "<init>", "(LV2/W7Cnq5;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "LV2/W7Cnq5;", "()LV2/W7Cnq5;", "aXYSYCVY", "Ljava/lang/String;", "getStatus", "eLbhX59K", "zDWsfFRp", "getError", "ivfTYNl", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DaakChangelogPurgeResponse {

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata and from toString */
    @SerializedName("status")
    private final String status;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata and from toString */
    @SerializedName("statusCode")
    private final String statusCode;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
    @SerializedName("data")
    private final DaakChangelogPurgeResponseData data;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private final String error;

    /* JADX INFO: renamed from: V2.XbU7b$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DaakChangelogPurgeResponse eszJ2B0a(NetworkCustomError networkCustomError, Gson gson) {
            NetworkResponse networkResponse;
            byte[] bArr;
            Object objM429constructorimpl;
            Intrinsics.checkNotNullParameter(gson, "gson");
            if (networkCustomError == null || (networkResponse = networkCustomError.networkResponse) == null || (bArr = networkResponse.data) == null) {
                return null;
            }
            String str = new String(bArr, Charsets.UTF_8);
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl((DaakChangelogPurgeResponse) gson.fromJson(str, DaakChangelogPurgeResponse.class));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return (DaakChangelogPurgeResponse) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        }

        public Companion() {
        }
    }

    public DaakChangelogPurgeResponse() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final String getStatusCode() {
        return this.statusCode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DaakChangelogPurgeResponse)) {
            return false;
        }
        DaakChangelogPurgeResponse daakChangelogPurgeResponse = (DaakChangelogPurgeResponse) other;
        return Intrinsics.areEqual(this.data, daakChangelogPurgeResponse.data) && Intrinsics.areEqual(this.status, daakChangelogPurgeResponse.status) && Intrinsics.areEqual(this.statusCode, daakChangelogPurgeResponse.statusCode) && Intrinsics.areEqual(this.error, daakChangelogPurgeResponse.error);
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final DaakChangelogPurgeResponseData getData() {
        return this.data;
    }

    public int hashCode() {
        DaakChangelogPurgeResponseData daakChangelogPurgeResponseData = this.data;
        int iHashCode = (daakChangelogPurgeResponseData == null ? 0 : daakChangelogPurgeResponseData.hashCode()) * 31;
        String str = this.status;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.statusCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.error;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "DaakChangelogPurgeResponse(data=" + this.data + ", status=" + this.status + ", statusCode=" + this.statusCode + ", error=" + this.error + ")";
    }

    public DaakChangelogPurgeResponse(DaakChangelogPurgeResponseData daakChangelogPurgeResponseData, String str, String str2, String str3) {
        this.data = daakChangelogPurgeResponseData;
        this.status = str;
        this.statusCode = str2;
        this.error = str3;
    }

    public /* synthetic */ DaakChangelogPurgeResponse(DaakChangelogPurgeResponseData daakChangelogPurgeResponseData, String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : daakChangelogPurgeResponseData, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3);
    }
}
