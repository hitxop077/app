package p072c8;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class TPlO3 implements IJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f700d;

    public TPlO3(long j10, String contactId, Integer num, String str) {
        Intrinsics.checkNotNullParameter(contactId, "contactId");
        this.f697a = j10;
        this.f698b = contactId;
        this.f699c = num;
        this.f700d = str;
    }

    public final String a() {
        return this.f698b;
    }

    public final long b() {
        return this.f697a;
    }

    public final String c() {
        return this.f700d;
    }

    public final Integer d() {
        return this.f699c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TPlO3)) {
            return false;
        }
        TPlO3 tPlO3 = (TPlO3) obj;
        return this.f697a == tPlO3.f697a && Intrinsics.areEqual(this.f698b, tPlO3.f698b) && Intrinsics.areEqual(this.f699c, tPlO3.f699c) && Intrinsics.areEqual(this.f700d, tPlO3.f700d);
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.f697a) * 31) + this.f698b.hashCode()) * 31;
        Integer num = this.f699c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f700d;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "PBNonExistedContacts(id=" + this.f697a + ", contactId=" + this.f698b + ", type=" + this.f699c + ", mobileNumber=" + this.f700d + ")";
    }

    public /* synthetic */ TPlO3(long j10, String str, Integer num, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, str, num, str2);
    }
}
