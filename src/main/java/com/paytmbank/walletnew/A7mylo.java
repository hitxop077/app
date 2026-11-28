package com.paytmbank.walletnew;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class A7mylo extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f2165d;

    public /* synthetic */ A7mylo(boolean z10, boolean z11, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? "" : str2);
    }

    public final void a(boolean z10) {
        this.f2162a = z10;
    }

    public final boolean b() {
        return this.f2163b;
    }

    public final boolean c() {
        return this.f2162a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A7mylo)) {
            return false;
        }
        A7mylo a7mylo = (A7mylo) obj;
        return this.f2162a == a7mylo.f2162a && this.f2163b == a7mylo.f2163b && Intrinsics.areEqual(this.f2164c, a7mylo.f2164c) && Intrinsics.areEqual(this.f2165d, a7mylo.f2165d);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f2162a) * 31) + Boolean.hashCode(this.f2163b)) * 31) + this.f2164c.hashCode()) * 31) + this.f2165d.hashCode();
    }

    public String toString() {
        return "AmWalletLimit(isLimitApplicable=" + this.f2162a + ", needToUpdateKYC=" + this.f2163b + ", statusCode=" + this.f2164c + ", limitMessage=" + this.f2165d + ")";
    }

    public A7mylo(boolean z10, boolean z11, String statusCode, String limitMessage) {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(limitMessage, "limitMessage");
        this.f2162a = z10;
        this.f2163b = z11;
        this.f2164c = statusCode;
        this.f2165d = limitMessage;
    }

    public final String a() {
        return this.f2165d;
    }

    public final void b(boolean z10) {
        this.f2163b = z10;
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f2165d = str;
    }
}
