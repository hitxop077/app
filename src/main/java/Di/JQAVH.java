package Di;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH implements Serializable {
    public static final int $stable = 0;
    private final String address1;
    private final String address2;
    private final String city;
    private final String id_str;
    private final String mobile;
    private final String name;
    private final String pin;
    private final String state;

    public JQAVH(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.name = str;
        this.address1 = str2;
        this.address2 = str3;
        this.city = str4;
        this.state = str5;
        this.pin = str6;
        this.mobile = str7;
        this.id_str = str8;
    }

    public static /* synthetic */ JQAVH copy$default(JQAVH jqavh, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jqavh.name;
        }
        if ((i10 & 2) != 0) {
            str2 = jqavh.address1;
        }
        if ((i10 & 4) != 0) {
            str3 = jqavh.address2;
        }
        if ((i10 & 8) != 0) {
            str4 = jqavh.city;
        }
        if ((i10 & 16) != 0) {
            str5 = jqavh.state;
        }
        if ((i10 & 32) != 0) {
            str6 = jqavh.pin;
        }
        if ((i10 & 64) != 0) {
            str7 = jqavh.mobile;
        }
        if ((i10 & 128) != 0) {
            str8 = jqavh.id_str;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return jqavh.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.address1;
    }

    public final String component3() {
        return this.address2;
    }

    public final String component4() {
        return this.city;
    }

    public final String component5() {
        return this.state;
    }

    public final String component6() {
        return this.pin;
    }

    public final String component7() {
        return this.mobile;
    }

    public final String component8() {
        return this.id_str;
    }

    public final JQAVH copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return new JQAVH(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        return Intrinsics.areEqual(this.name, jqavh.name) && Intrinsics.areEqual(this.address1, jqavh.address1) && Intrinsics.areEqual(this.address2, jqavh.address2) && Intrinsics.areEqual(this.city, jqavh.city) && Intrinsics.areEqual(this.state, jqavh.state) && Intrinsics.areEqual(this.pin, jqavh.pin) && Intrinsics.areEqual(this.mobile, jqavh.mobile) && Intrinsics.areEqual(this.id_str, jqavh.id_str);
    }

    public final String getAddress1() {
        return this.address1;
    }

    public final String getAddress2() {
        return this.address2;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getId_str() {
        return this.id_str;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPin() {
        return this.pin;
    }

    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.address1;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.address2;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.city;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.state;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.pin;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.mobile;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.id_str;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "PhoenixAddressModel(name=" + this.name + ", address1=" + this.address1 + ", address2=" + this.address2 + ", city=" + this.city + ", state=" + this.state + ", pin=" + this.pin + ", mobile=" + this.mobile + ", id_str=" + this.id_str + ")";
    }
}
