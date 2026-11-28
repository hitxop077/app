package net.one97.paytm.phoenix.plugin;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 {
    public final boolean aXYSYCVY;
    public final String eszJ2B0a;

    public W7Cnq5(String str, boolean z10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = z10;
    }

    public final boolean aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && this.aXYSYCVY == w7Cnq5.aXYSYCVY;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "ErrorCallback(callbackId=" + this.eszJ2B0a + ", keepCallback=" + this.aXYSYCVY + ")";
    }
}
