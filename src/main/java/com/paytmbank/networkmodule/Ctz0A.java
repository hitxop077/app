package com.paytmbank.networkmodule;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Ctz0A {
    public final String aXYSYCVY;
    public final boolean eszJ2B0a;

    public Ctz0A() {
        this.eszJ2B0a = true;
        this.aXYSYCVY = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ctz0A)) {
            return false;
        }
        Ctz0A ctz0A = (Ctz0A) obj;
        return this.eszJ2B0a == ctz0A.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, ctz0A.aXYSYCVY);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
        String str = this.aXYSYCVY;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "PBValidRequestModel(isValid=" + this.eszJ2B0a + ", errorMessage=" + this.aXYSYCVY + ")";
    }

    public Ctz0A(String str) {
        this.eszJ2B0a = false;
        this.aXYSYCVY = str;
    }
}
