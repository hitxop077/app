package p765z8;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Bv3FS implements Serializable {
    private final String carrier;
    private final String countryCode;
    private final String iccId;
    private final String isoCode;
    private final String mobile;
    private final String ssId;

    public Bv3FS() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ Bv3FS copy$default(Bv3FS bv3FS, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bv3FS.mobile;
        }
        if ((i10 & 2) != 0) {
            str2 = bv3FS.ssId;
        }
        if ((i10 & 4) != 0) {
            str3 = bv3FS.iccId;
        }
        if ((i10 & 8) != 0) {
            str4 = bv3FS.carrier;
        }
        if ((i10 & 16) != 0) {
            str5 = bv3FS.countryCode;
        }
        if ((i10 & 32) != 0) {
            str6 = bv3FS.isoCode;
        }
        String str7 = str5;
        String str8 = str6;
        return bv3FS.copy(str, str2, str3, str4, str7, str8);
    }

    public final String component1() {
        return this.mobile;
    }

    public final String component2() {
        return this.ssId;
    }

    public final String component3() {
        return this.iccId;
    }

    public final String component4() {
        return this.carrier;
    }

    public final String component5() {
        return this.countryCode;
    }

    public final String component6() {
        return this.isoCode;
    }

    public final Bv3FS copy(String mobile, String ssId, String iccId, String carrier, String countryCode, String isoCode) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(ssId, "ssId");
        Intrinsics.checkNotNullParameter(iccId, "iccId");
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(isoCode, "isoCode");
        return new Bv3FS(mobile, ssId, iccId, carrier, countryCode, isoCode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bv3FS)) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        return Intrinsics.areEqual(this.mobile, bv3FS.mobile) && Intrinsics.areEqual(this.ssId, bv3FS.ssId) && Intrinsics.areEqual(this.iccId, bv3FS.iccId) && Intrinsics.areEqual(this.carrier, bv3FS.carrier) && Intrinsics.areEqual(this.countryCode, bv3FS.countryCode) && Intrinsics.areEqual(this.isoCode, bv3FS.isoCode);
    }

    public final String getCarrier() {
        return this.carrier;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getIccId() {
        return this.iccId;
    }

    public final String getIsoCode() {
        return this.isoCode;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getSsId() {
        return this.ssId;
    }

    public int hashCode() {
        return (((((((((this.mobile.hashCode() * 31) + this.ssId.hashCode()) * 31) + this.iccId.hashCode()) * 31) + this.carrier.hashCode()) * 31) + this.countryCode.hashCode()) * 31) + this.isoCode.hashCode();
    }

    public String toString() {
        return "VerificationRequiredData(mobile=" + this.mobile + ", ssId=" + this.ssId + ", iccId=" + this.iccId + ", carrier=" + this.carrier + ", countryCode=" + this.countryCode + ", isoCode=" + this.isoCode + ")";
    }

    public Bv3FS(String mobile, String ssId, String iccId, String carrier, String countryCode, String isoCode) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(ssId, "ssId");
        Intrinsics.checkNotNullParameter(iccId, "iccId");
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(isoCode, "isoCode");
        this.mobile = mobile;
        this.ssId = ssId;
        this.iccId = iccId;
        this.carrier = carrier;
        this.countryCode = countryCode;
        this.isoCode = isoCode;
    }

    public /* synthetic */ Bv3FS(String str, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "" : str6);
    }
}
