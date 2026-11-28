package S8;

import com.paytm.network.model.NetworkCustomError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Kuh1mAB7 {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public Object aXYSYCVY;
    public NetworkCustomError eLbhX59K;
    public W7Cnq5 eszJ2B0a;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Kuh1mAB7 aXYSYCVY(MY3jR mY3jR, Object obj, boolean z10, int i10, Object obj2) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return mY3jR.zDWsfFRp(obj, z10);
        }

        public static /* synthetic */ Kuh1mAB7 eszJ2B0a(MY3jR mY3jR, NetworkCustomError networkCustomError, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return mY3jR.eLbhX59K(networkCustomError, z10);
        }

        public final Kuh1mAB7 eLbhX59K(NetworkCustomError networkCustomError, boolean z10) {
            return new Kuh1mAB7(W7Cnq5.ERROR, null, networkCustomError, z10, 2, null);
        }

        public final Kuh1mAB7 zDWsfFRp(Object obj, boolean z10) {
            return new Kuh1mAB7(W7Cnq5.SUCCESS, obj, null, z10, 4, null);
        }

        public MY3jR() {
        }
    }

    public Kuh1mAB7(W7Cnq5 status, Object obj, NetworkCustomError networkCustomError, boolean z10) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.eszJ2B0a = status;
        this.aXYSYCVY = obj;
        this.eLbhX59K = networkCustomError;
        this.zDWsfFRp = z10;
    }

    public final NetworkCustomError aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final W7Cnq5 eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Kuh1mAB7)) {
            return false;
        }
        Kuh1mAB7 kuh1mAB7 = (Kuh1mAB7) obj;
        return this.eszJ2B0a == kuh1mAB7.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, kuh1mAB7.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, kuh1mAB7.eLbhX59K) && this.zDWsfFRp == kuh1mAB7.zDWsfFRp;
    }

    public final Object eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Object obj = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        NetworkCustomError networkCustomError = this.eLbhX59K;
        return ((iHashCode2 + (networkCustomError != null ? networkCustomError.hashCode() : 0)) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "KycResource(status=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ", error=" + this.eLbhX59K + ", isPaginatedLoading=" + this.zDWsfFRp + ")";
    }

    public /* synthetic */ Kuh1mAB7(W7Cnq5 w7Cnq5, Object obj, NetworkCustomError networkCustomError, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(w7Cnq5, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? null : networkCustomError, (i10 & 8) != 0 ? false : z10);
    }
}
