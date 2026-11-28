package p720xm;

import com.paytm.network.model.NetworkCustomError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public Object aXYSYCVY;
    public NetworkCustomError eLbhX59K;
    public AAnYcst eszJ2B0a;
    public boolean ivfTYNl;
    public int zDWsfFRp;
    public static final C2341MY3jR osx7Pl0E = new C2341MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: renamed from: xm.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2341MY3jR {
        public /* synthetic */ C2341MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ MY3jR eLbhX59K(C2341MY3jR c2341MY3jR, Object obj, boolean z10, int i10, Object obj2) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return c2341MY3jR.aXYSYCVY(obj, z10);
        }

        public final MY3jR aXYSYCVY(Object obj, boolean z10) {
            return new MY3jR(AAnYcst.SUCCESS, obj, null, 0, false, 28, null);
        }

        public final MY3jR eszJ2B0a(NetworkCustomError networkCustomError, int i10) {
            return new MY3jR(AAnYcst.ERROR, null, networkCustomError, i10, false, 18, null);
        }

        public C2341MY3jR() {
        }
    }

    public MY3jR(AAnYcst status, Object obj, NetworkCustomError networkCustomError, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.eszJ2B0a = status;
        this.aXYSYCVY = obj;
        this.eLbhX59K = networkCustomError;
        this.zDWsfFRp = i10;
        this.ivfTYNl = z10;
    }

    public final NetworkCustomError aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final int eLbhX59K() {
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
        return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && this.zDWsfFRp == mY3jR.zDWsfFRp && this.ivfTYNl == mY3jR.ivfTYNl;
    }

    public final Object eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Object obj = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        NetworkCustomError networkCustomError = this.eLbhX59K;
        return ((((iHashCode2 + (networkCustomError != null ? networkCustomError.hashCode() : 0)) * 31) + Integer.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl);
    }

    public String toString() {
        return "ReferralResource(status=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ", error=" + this.eLbhX59K + ", errorCode=" + this.zDWsfFRp + ", isPaginatedLoading=" + this.ivfTYNl + ")";
    }

    public final AAnYcst zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ MY3jR(AAnYcst aAnYcst, Object obj, NetworkCustomError networkCustomError, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, (i11 & 2) != 0 ? null : obj, (i11 & 4) != 0 ? null : networkCustomError, (i11 & 8) != 0 ? -1 : i10, (i11 & 16) != 0 ? false : z10);
    }
}
