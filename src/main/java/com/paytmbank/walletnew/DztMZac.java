package com.paytmbank.walletnew;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class DztMZac {
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final Object aXYSYCVY;
    public final Throwable eLbhX59K;
    public final Rd6mON eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DztMZac aXYSYCVY(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new DztMZac(Rd6mON.ERROR, null, error);
        }

        public final DztMZac eszJ2B0a(Object obj) {
            return new DztMZac(Rd6mON.SUCCESS, obj, null);
        }

        public MY3jR() {
        }
    }

    public DztMZac(Rd6mON status, Object obj, Throwable th2) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.eszJ2B0a = status;
        this.aXYSYCVY = obj;
        this.eLbhX59K = th2;
    }

    public final Throwable aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final Rd6mON eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DztMZac)) {
            return false;
        }
        DztMZac dztMZac = (DztMZac) obj;
        return this.eszJ2B0a == dztMZac.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, dztMZac.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, dztMZac.eLbhX59K);
    }

    public final Object eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Object obj = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Throwable th2 = this.eLbhX59K;
        return iHashCode2 + (th2 != null ? th2.hashCode() : 0);
    }

    public String toString() {
        return "Resource(status=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ", error=" + this.eLbhX59K + ")";
    }
}
