package net.one97.paytm.oauth.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Q5YIo {
    public final String aXYSYCVY;
    public Object eszJ2B0a;

    public Q5YIo(Object data, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.eszJ2B0a = data;
        this.aXYSYCVY = str;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q5YIo)) {
            return false;
        }
        Q5YIo q5YIo = (Q5YIo) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, q5YIo.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, q5YIo.aXYSYCVY);
    }

    public final Object eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PreferenceDataWithDate(data=" + this.eszJ2B0a + ", date=" + this.aXYSYCVY + ")";
    }
}
