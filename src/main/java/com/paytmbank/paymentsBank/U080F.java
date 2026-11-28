package com.paytmbank.paymentsBank;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class U080F {
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final Object aXYSYCVY;
    public final Throwable eLbhX59K;
    public final G8.U080F eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final U080F aXYSYCVY(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new U080F(G8.U080F.ERROR, null, error);
        }

        public final U080F eLbhX59K(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new U080F(G8.U080F.SESSION_EXPIRED, null, error);
        }

        public final U080F eszJ2B0a(Object obj) {
            return new U080F(G8.U080F.SUCCESS, obj, null);
        }

        public MY3jR() {
        }
    }

    public U080F(G8.U080F status, Object obj, Throwable th2) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.eszJ2B0a = status;
        this.aXYSYCVY = obj;
        this.eLbhX59K = th2;
    }

    public final Throwable aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final G8.U080F eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U080F)) {
            return false;
        }
        U080F u080f = (U080F) obj;
        return this.eszJ2B0a == u080f.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, u080f.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, u080f.eLbhX59K);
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
