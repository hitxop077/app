package p072c8;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Wl27nX2 implements IJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f718l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f719m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f720n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f721o;

    public Wl27nX2(long j10, String str, String str2, String str3, String str4, String str5, String payeeMetaId, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        Intrinsics.checkNotNullParameter(payeeMetaId, "payeeMetaId");
        this.f707a = j10;
        this.f708b = str;
        this.f709c = str2;
        this.f710d = str3;
        this.f711e = str4;
        this.f712f = str5;
        this.f713g = payeeMetaId;
        this.f714h = str6;
        this.f715i = str7;
        this.f716j = str8;
        this.f717k = str9;
        this.f718l = str10;
        this.f719m = str11;
        this.f720n = str12;
        this.f721o = str13;
    }

    public final void a(String str) {
        this.f712f = str;
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f713g = str;
    }

    public final String c() {
        return this.f715i;
    }

    public final String d() {
        return this.f721o;
    }

    public final long e() {
        return this.f707a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Wl27nX2)) {
            return false;
        }
        Wl27nX2 wl27nX2 = (Wl27nX2) obj;
        return this.f707a == wl27nX2.f707a && Intrinsics.areEqual(this.f708b, wl27nX2.f708b) && Intrinsics.areEqual(this.f709c, wl27nX2.f709c) && Intrinsics.areEqual(this.f710d, wl27nX2.f710d) && Intrinsics.areEqual(this.f711e, wl27nX2.f711e) && Intrinsics.areEqual(this.f712f, wl27nX2.f712f) && Intrinsics.areEqual(this.f713g, wl27nX2.f713g) && Intrinsics.areEqual(this.f714h, wl27nX2.f714h) && Intrinsics.areEqual(this.f715i, wl27nX2.f715i) && Intrinsics.areEqual(this.f716j, wl27nX2.f716j) && Intrinsics.areEqual(this.f717k, wl27nX2.f717k) && Intrinsics.areEqual(this.f718l, wl27nX2.f718l) && Intrinsics.areEqual(this.f719m, wl27nX2.f719m) && Intrinsics.areEqual(this.f720n, wl27nX2.f720n) && Intrinsics.areEqual(this.f721o, wl27nX2.f721o);
    }

    public final String f() {
        return this.f719m;
    }

    public final String g() {
        return this.f717k;
    }

    public final String h() {
        return this.f714h;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f707a) * 31;
        String str = this.f708b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f709c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f710d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f711e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f712f;
        int iHashCode6 = (((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.f713g.hashCode()) * 31;
        String str6 = this.f714h;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f715i;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f716j;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f717k;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f718l;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f719m;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.f720n;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.f721o;
        return iHashCode13 + (str13 != null ? str13.hashCode() : 0);
    }

    public final String i() {
        return this.f712f;
    }

    public final String j() {
        return this.f713g;
    }

    public final String k() {
        return this.f708b;
    }

    public final String l() {
        return this.f711e;
    }

    public final String m() {
        return this.f710d;
    }

    public final String n() {
        return this.f709c;
    }

    public final String o() {
        return this.f720n;
    }

    public String toString() {
        return "PBPaymentInstrumentDetails(id=" + this.f707a + ", paymentInstrumentId=" + this.f708b + ", type=" + this.f709c + ", status=" + this.f710d + ", score=" + this.f711e + ", payeeInfoId=" + this.f712f + ", payeeMetaId=" + this.f713g + ", mobileNo=" + this.f714h + ", custId=" + this.f715i + ", bankName=" + this.f716j + ", instrument_meta_status=" + this.f717k + ", accountNo=" + this.f718l + ", ifsc=" + this.f719m + ", vpa=" + this.f720n + ", expiryTime=" + this.f721o + ")";
    }

    public final String a() {
        return this.f718l;
    }

    public final String b() {
        return this.f716j;
    }
}
