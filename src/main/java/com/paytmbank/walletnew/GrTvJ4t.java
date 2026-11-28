package com.paytmbank.walletnew;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GrTvJ4t extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2372b;

    public GrTvJ4t(String message, boolean z10) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f2371a = message;
        this.f2372b = z10;
    }

    public final boolean a() {
        return this.f2372b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GrTvJ4t)) {
            return false;
        }
        GrTvJ4t grTvJ4t = (GrTvJ4t) obj;
        return Intrinsics.areEqual(this.f2371a, grTvJ4t.f2371a) && this.f2372b == grTvJ4t.f2372b;
    }

    public int hashCode() {
        return (this.f2371a.hashCode() * 31) + Boolean.hashCode(this.f2372b);
    }

    public String toString() {
        return "LoaderWrapper(message=" + this.f2371a + ", isShow=" + this.f2372b + ")";
    }
}
