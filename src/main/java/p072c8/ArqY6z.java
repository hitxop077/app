package p072c8;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class ArqY6z implements IJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f613f;

    public ArqY6z(long j10, String str, String str2, String str3, String str4, String str5) {
        this.f608a = j10;
        this.f609b = str;
        this.f610c = str2;
        this.f611d = str3;
        this.f612e = str4;
        this.f613f = str5;
    }

    public final String a() {
        return this.f612e;
    }

    public final long b() {
        return this.f608a;
    }

    public final String c() {
        return this.f611d;
    }

    public final String d() {
        return this.f610c;
    }

    public final String e() {
        return this.f609b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ArqY6z)) {
            return false;
        }
        ArqY6z arqY6z = (ArqY6z) obj;
        return this.f608a == arqY6z.f608a && Intrinsics.areEqual(this.f609b, arqY6z.f609b) && Intrinsics.areEqual(this.f610c, arqY6z.f610c) && Intrinsics.areEqual(this.f611d, arqY6z.f611d) && Intrinsics.areEqual(this.f612e, arqY6z.f612e) && Intrinsics.areEqual(this.f613f, arqY6z.f613f);
    }

    public final String f() {
        return this.f613f;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f608a) * 31;
        String str = this.f609b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f610c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f611d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f612e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f613f;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "PBRecentPayeeDetails(id=" + this.f608a + ", payeeName=" + this.f609b + ", payeeContactNumber=" + this.f610c + ", imageResource=" + this.f611d + ", amount=" + this.f612e + ", timestamp=" + this.f613f + ")";
    }

    public /* synthetic */ ArqY6z(long j10, String str, String str2, String str3, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, str, str2, str3, str4, str5);
    }
}
