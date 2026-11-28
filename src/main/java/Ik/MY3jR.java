package Ik;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public final HashMap aXYSYCVY;
    public final HashMap eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public MY3jR(String url, HashMap map, HashMap headers, String requestTag) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        this.eszJ2B0a = url;
        this.aXYSYCVY = map;
        this.eLbhX59K = headers;
        this.zDWsfFRp = requestTag;
    }

    public final HashMap aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp);
    }

    public final HashMap eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        HashMap map = this.aXYSYCVY;
        return ((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "ServiceActionApiOptions(url=" + this.eszJ2B0a + ", queryParams=" + this.aXYSYCVY + ", headers=" + this.eLbhX59K + ", requestTag=" + this.zDWsfFRp + ")";
    }

    public final String zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
