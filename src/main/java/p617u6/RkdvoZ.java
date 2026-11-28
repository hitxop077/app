package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RkdvoZ extends IJRPaytmDataModel {

    @AAnYcst("code")
    private final String code;

    @AAnYcst("message")
    private final String message;

    @AAnYcst("status")
    private final String status;

    public RkdvoZ() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ RkdvoZ copy$default(RkdvoZ rkdvoZ, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = rkdvoZ.code;
        }
        if ((i10 & 2) != 0) {
            str2 = rkdvoZ.message;
        }
        if ((i10 & 4) != 0) {
            str3 = rkdvoZ.status;
        }
        return rkdvoZ.copy(str, str2, str3);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final String component3() {
        return this.status;
    }

    public final RkdvoZ copy(String str, String str2, String str3) {
        return new RkdvoZ(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RkdvoZ)) {
            return false;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) obj;
        return Intrinsics.areEqual(this.code, rkdvoZ.code) && Intrinsics.areEqual(this.message, rkdvoZ.message) && Intrinsics.areEqual(this.status, rkdvoZ.status);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.status;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "EditSubscriptionResponseResultInfo(code=" + this.code + ", message=" + this.message + ", status=" + this.status + ")";
    }

    public /* synthetic */ RkdvoZ(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public RkdvoZ(String str, String str2, String str3) {
        this.code = str;
        this.message = str2;
        this.status = str3;
    }
}
