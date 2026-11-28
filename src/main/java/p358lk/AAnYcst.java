package p358lk;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst extends IJRPaytmDataModel {
    public static final int $stable = 0;
    private final String respCode;
    private final String status;

    public AAnYcst(String status, String respCode) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(respCode, "respCode");
        this.status = status;
        this.respCode = respCode;
    }

    public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aAnYcst.status;
        }
        if ((i10 & 2) != 0) {
            str2 = aAnYcst.respCode;
        }
        return aAnYcst.copy(str, str2);
    }

    public final String component1() {
        return this.status;
    }

    public final String component2() {
        return this.respCode;
    }

    public final AAnYcst copy(String status, String respCode) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(respCode, "respCode");
        return new AAnYcst(status, respCode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.status, aAnYcst.status) && Intrinsics.areEqual(this.respCode, aAnYcst.respCode);
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (this.status.hashCode() * 31) + this.respCode.hashCode();
    }

    public String toString() {
        return "UpiPluginStatusCode(status=" + this.status + ", respCode=" + this.respCode + ")";
    }
}
