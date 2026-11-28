package p072c8;

import android.text.TextUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class IvVqPzQ implements IJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f654g;

    public IvVqPzQ(long j10, String payeeInfoId, Boolean bool, Boolean bool2, Integer num, String str, String str2) {
        Intrinsics.checkNotNullParameter(payeeInfoId, "payeeInfoId");
        this.f648a = j10;
        this.f649b = payeeInfoId;
        this.f650c = bool;
        this.f651d = bool2;
        this.f652e = num;
        this.f653f = str;
        this.f654g = str2;
    }

    public final long a() {
        return this.f648a;
    }

    public final String b() {
        return this.f653f;
    }

    public final String c() {
        return this.f649b;
    }

    public final Integer d() {
        return this.f652e;
    }

    public final String e() {
        return this.f654g;
    }

    public boolean equals(Object obj) {
        return obj instanceof IvVqPzQ ? StringsKt.equals(this.f649b, ((IvVqPzQ) obj).f649b, true) : super.equals(obj);
    }

    public final Boolean f() {
        return this.f651d;
    }

    public final Boolean g() {
        return this.f650c;
    }

    public int hashCode() {
        String str = this.f649b + this.f652e;
        return !TextUtils.isEmpty(str) ? str.hashCode() : super.hashCode();
    }

    public String toString() {
        return "PBPayeeInfoDetails(id=" + this.f648a + ", payeeInfoId=" + this.f649b + ", isDirty=" + this.f650c + ", isDeleted=" + this.f651d + ", type=" + this.f652e + ", newContactVisiblity=" + this.f653f + ", version=" + this.f654g + ")";
    }

    public /* synthetic */ IvVqPzQ(long j10, String str, Boolean bool, Boolean bool2, Integer num, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, str, bool, bool2, num, str2, str3);
    }
}
