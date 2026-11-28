package p072c8;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class FOuNY implements IJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f633j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f634k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Boolean f635l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f636m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f637n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Integer f638o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f639p;

    public FOuNY(long j10, String payeeInfoId, String str, String str2, String str3, String str4, String str5, String str6, int i10, String str7, boolean z10, Boolean bool, String str8, String str9, Integer num, String str10) {
        Intrinsics.checkNotNullParameter(payeeInfoId, "payeeInfoId");
        this.f624a = j10;
        this.f625b = payeeInfoId;
        this.f626c = str;
        this.f627d = str2;
        this.f628e = str3;
        this.f629f = str4;
        this.f630g = str5;
        this.f631h = str6;
        this.f632i = i10;
        this.f633j = str7;
        this.f634k = z10;
        this.f635l = bool;
        this.f636m = str8;
        this.f637n = str9;
        this.f638o = num;
        this.f639p = str10;
    }

    public final String a() {
        return this.f639p;
    }

    public final long b() {
        return this.f624a;
    }

    public final String c() {
        return this.f630g;
    }

    public final Integer d() {
        return this.f638o;
    }

    public final String e() {
        return this.f631h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FOuNY)) {
            return false;
        }
        FOuNY fOuNY = (FOuNY) obj;
        return this.f624a == fOuNY.f624a && Intrinsics.areEqual(this.f625b, fOuNY.f625b) && Intrinsics.areEqual(this.f626c, fOuNY.f626c) && Intrinsics.areEqual(this.f627d, fOuNY.f627d) && Intrinsics.areEqual(this.f628e, fOuNY.f628e) && Intrinsics.areEqual(this.f629f, fOuNY.f629f) && Intrinsics.areEqual(this.f630g, fOuNY.f630g) && Intrinsics.areEqual(this.f631h, fOuNY.f631h) && this.f632i == fOuNY.f632i && Intrinsics.areEqual(this.f633j, fOuNY.f633j) && this.f634k == fOuNY.f634k && Intrinsics.areEqual(this.f635l, fOuNY.f635l) && Intrinsics.areEqual(this.f636m, fOuNY.f636m) && Intrinsics.areEqual(this.f637n, fOuNY.f637n) && Intrinsics.areEqual(this.f638o, fOuNY.f638o) && Intrinsics.areEqual(this.f639p, fOuNY.f639p);
    }

    public final String f() {
        return this.f628e;
    }

    public final String g() {
        return this.f636m;
    }

    public final String h() {
        return this.f637n;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.f624a) * 31) + this.f625b.hashCode()) * 31;
        String str = this.f626c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f627d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f628e;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f629f;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f630g;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f631h;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + Integer.hashCode(this.f632i)) * 31;
        String str7 = this.f633j;
        int iHashCode8 = (((iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.f634k)) * 31;
        Boolean bool = this.f635l;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str8 = this.f636m;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f637n;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.f638o;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        String str10 = this.f639p;
        return iHashCode12 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String i() {
        return this.f629f;
    }

    public final String j() {
        return this.f625b;
    }

    public final String k() {
        return this.f626c;
    }

    public final String l() {
        return this.f627d;
    }

    public final String m() {
        return this.f633j;
    }

    public final int n() {
        return this.f632i;
    }

    public final Boolean o() {
        return this.f635l;
    }

    public final boolean p() {
        return this.f634k;
    }

    public String toString() {
        return "PBPayeeMetaInfo(id=" + this.f624a + ", payeeInfoId=" + this.f625b + ", payeeMetaId=" + this.f626c + ", phoneNumber=" + this.f627d + ", name=" + this.f628e + ", nickName=" + this.f629f + ", imageUrl=" + this.f630g + ", localImageUrl=" + this.f631h + ", type=" + this.f632i + ", status=" + this.f633j + ", isPrimary=" + this.f634k + ", isDeleted=" + this.f635l + ", newContactVisiblity=" + this.f636m + ", newExpiryTime=" + this.f637n + ", inviteOnPaytm=" + this.f638o + ", custId=" + this.f639p + ")";
    }

    public /* synthetic */ FOuNY(long j10, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, String str8, boolean z10, Boolean bool, String str9, String str10, Integer num, String str11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0L : j10, str, str2, str3, str4, str5, str6, str7, i10, str8, z10, bool, str9, str10, num, str11);
    }
}
