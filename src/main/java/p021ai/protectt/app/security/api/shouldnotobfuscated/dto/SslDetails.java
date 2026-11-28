package p021ai.protectt.app.security.api.shouldnotobfuscated.dto;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001b"}, d2 = {"Lai/protectt/app/security/api/shouldnotobfuscated/dto/SslDetails;", "", "sslexpirydate", "", "sslpublickey", "sslflag", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getSslexpirydate", "()Ljava/lang/String;", "setSslexpirydate", "(Ljava/lang/String;)V", "getSslflag", "()Z", "setSslflag", "(Z)V", "getSslpublickey", "setSslpublickey", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SslDetails {
    private String sslexpirydate;
    private boolean sslflag;
    private String sslpublickey;

    public SslDetails(String sslexpirydate, String sslpublickey, boolean z10) {
        Intrinsics.checkNotNullParameter(sslexpirydate, "sslexpirydate");
        Intrinsics.checkNotNullParameter(sslpublickey, "sslpublickey");
        this.sslexpirydate = sslexpirydate;
        this.sslpublickey = sslpublickey;
        this.sslflag = z10;
    }

    public static /* synthetic */ SslDetails copy$default(SslDetails sslDetails, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sslDetails.sslexpirydate;
        }
        if ((i10 & 2) != 0) {
            str2 = sslDetails.sslpublickey;
        }
        if ((i10 & 4) != 0) {
            z10 = sslDetails.sslflag;
        }
        return sslDetails.copy(str, str2, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSslexpirydate() {
        return this.sslexpirydate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSslpublickey() {
        return this.sslpublickey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSslflag() {
        return this.sslflag;
    }

    public final SslDetails copy(String sslexpirydate, String sslpublickey, boolean sslflag) {
        Intrinsics.checkNotNullParameter(sslexpirydate, "sslexpirydate");
        Intrinsics.checkNotNullParameter(sslpublickey, "sslpublickey");
        return new SslDetails(sslexpirydate, sslpublickey, sslflag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SslDetails)) {
            return false;
        }
        SslDetails sslDetails = (SslDetails) other;
        return Intrinsics.areEqual(this.sslexpirydate, sslDetails.sslexpirydate) && Intrinsics.areEqual(this.sslpublickey, sslDetails.sslpublickey) && this.sslflag == sslDetails.sslflag;
    }

    public final String getSslexpirydate() {
        return this.sslexpirydate;
    }

    public final boolean getSslflag() {
        return this.sslflag;
    }

    public final String getSslpublickey() {
        return this.sslpublickey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        int iIhueSqAL = YEvqLi.ihueSqAL(this.sslpublickey, this.sslexpirydate.hashCode() * 31, 31);
        boolean z10 = this.sslflag;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iIhueSqAL + r10;
    }

    public final void setSslexpirydate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sslexpirydate = str;
    }

    public final void setSslflag(boolean z10) {
        this.sslflag = z10;
    }

    public final void setSslpublickey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sslpublickey = str;
    }

    public String toString() {
        return "SslDetails(sslexpirydate=" + this.sslexpirydate + ", sslpublickey=" + this.sslpublickey + ", sslflag=" + this.sslflag + ")";
    }
}
