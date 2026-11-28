package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Bv3FS extends IJRPaytmDataModel {

    @AAnYcst("code")
    private String code;

    @AAnYcst("message")
    private String message;

    @AAnYcst("status")
    private String status;

    public Bv3FS() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Bv3FS copy$default(Bv3FS bv3FS, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bv3FS.code;
        }
        if ((i10 & 2) != 0) {
            str2 = bv3FS.message;
        }
        if ((i10 & 4) != 0) {
            str3 = bv3FS.status;
        }
        return bv3FS.copy(str, str2, str3);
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

    public final Bv3FS copy(String str, String str2, String str3) {
        return new Bv3FS(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bv3FS)) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        return Intrinsics.areEqual(this.code, bv3FS.code) && Intrinsics.areEqual(this.message, bv3FS.message) && Intrinsics.areEqual(this.status, bv3FS.status);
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

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        return "ActiveSubscriptionsResultInfo(code=" + this.code + ", message=" + this.message + ", status=" + this.status + ")";
    }

    public /* synthetic */ Bv3FS(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public Bv3FS(String str, String str2, String str3) {
        this.code = str;
        this.message = str2;
        this.status = str3;
    }
}
