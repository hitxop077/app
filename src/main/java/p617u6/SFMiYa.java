package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class SFMiYa extends IJRPaytmDataModel {

    @AAnYcst("mid")
    private final String mid;

    @AAnYcst("otp")
    private final String otp;

    @AAnYcst("state")
    private final String state;

    public SFMiYa() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SFMiYa copy$default(SFMiYa sFMiYa, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sFMiYa.mid;
        }
        if ((i10 & 2) != 0) {
            str2 = sFMiYa.state;
        }
        if ((i10 & 4) != 0) {
            str3 = sFMiYa.otp;
        }
        return sFMiYa.copy(str, str2, str3);
    }

    public final String component1() {
        return this.mid;
    }

    public final String component2() {
        return this.state;
    }

    public final String component3() {
        return this.otp;
    }

    public final SFMiYa copy(String str, String str2, String str3) {
        return new SFMiYa(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SFMiYa)) {
            return false;
        }
        SFMiYa sFMiYa = (SFMiYa) obj;
        return Intrinsics.areEqual(this.mid, sFMiYa.mid) && Intrinsics.areEqual(this.state, sFMiYa.state) && Intrinsics.areEqual(this.otp, sFMiYa.otp);
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getOtp() {
        return this.otp;
    }

    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        String str = this.mid;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.state;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.otp;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "AuthorisedEditSubscriptionRequestBody(mid=" + this.mid + ", state=" + this.state + ", otp=" + this.otp + ")";
    }

    public /* synthetic */ SFMiYa(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public SFMiYa(String str, String str2, String str3) {
        this.mid = str;
        this.state = str2;
        this.otp = str3;
    }
}
