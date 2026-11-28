package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class B56B0 extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2213d;

    public /* synthetic */ B56B0(boolean z10, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13);
    }

    public final boolean a() {
        return this.f2210a;
    }

    public final boolean b() {
        return this.f2212c;
    }

    public final boolean c() {
        return this.f2211b;
    }

    public final boolean d() {
        return this.f2213d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B56B0)) {
            return false;
        }
        B56B0 b56b0 = (B56B0) obj;
        return this.f2210a == b56b0.f2210a && this.f2211b == b56b0.f2211b && this.f2212c == b56b0.f2212c && this.f2213d == b56b0.f2213d;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f2210a) * 31) + Boolean.hashCode(this.f2211b)) * 31) + Boolean.hashCode(this.f2212c)) * 31) + Boolean.hashCode(this.f2213d);
    }

    public String toString() {
        return "TakeToPgPageItem(directlyTakeToPgPage=" + this.f2210a + ", isTakeToPgPageFeatureEnabled=" + this.f2211b + ", isProceedingTakeToPgPage=" + this.f2212c + ", isTakeToPgPageLoaderVisible=" + this.f2213d + ")";
    }

    public B56B0(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f2210a = z10;
        this.f2211b = z11;
        this.f2212c = z12;
        this.f2213d = z13;
    }

    public final void a(boolean z10) {
        this.f2210a = z10;
    }

    public final void b(boolean z10) {
        this.f2212c = z10;
    }

    public final void c(boolean z10) {
        this.f2211b = z10;
    }

    public final void d(boolean z10) {
        this.f2213d = z10;
    }
}
