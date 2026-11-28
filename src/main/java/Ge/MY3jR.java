package Ge;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final C0060MY3jR ivfTYNl = new C0060MY3jR(null);
    public static final int osx7Pl0E = 8;
    public Object aXYSYCVY;
    public N1vNRFSd eLbhX59K;
    public AAnYcst eszJ2B0a;
    public boolean zDWsfFRp;

    /* JADX INFO: renamed from: Ge.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0060MY3jR {
        public /* synthetic */ C0060MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ MY3jR dUI84(C0060MY3jR c0060MY3jR, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return c0060MY3jR.osx7Pl0E(z10);
        }

        public static /* synthetic */ MY3jR ivfTYNl(C0060MY3jR c0060MY3jR, N1vNRFSd n1vNRFSd, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return c0060MY3jR.zDWsfFRp(n1vNRFSd, z10);
        }

        public static /* synthetic */ MY3jR rjljd6i(C0060MY3jR c0060MY3jR, Object obj, boolean z10, int i10, Object obj2) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return c0060MY3jR.oZ7qYn(obj, z10);
        }

        public final MY3jR aXYSYCVY() {
            return new MY3jR(AAnYcst.AUTHENTICATION_FAILURE, null, null, false, 14, null);
        }

        public final MY3jR eLbhX59K(Object obj) {
            return new MY3jR(AAnYcst.AUTHENTICATION_FAILURE, obj, null, false, 12, null);
        }

        public final MY3jR eszJ2B0a() {
            return new MY3jR(AAnYcst.ABORTED, null, null, false, 14, null);
        }

        public final MY3jR oZ7qYn(Object obj, boolean z10) {
            return new MY3jR(AAnYcst.SUCCESS, obj, null, z10, 4, null);
        }

        public final MY3jR osx7Pl0E(boolean z10) {
            return new MY3jR(AAnYcst.LOADING, null, null, z10, 6, null);
        }

        public final MY3jR zDWsfFRp(N1vNRFSd n1vNRFSd, boolean z10) {
            return new MY3jR(AAnYcst.ERROR, null, n1vNRFSd, z10, 2, null);
        }

        public C0060MY3jR() {
        }
    }

    public MY3jR(AAnYcst status, Object obj, N1vNRFSd n1vNRFSd, boolean z10) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.eszJ2B0a = status;
        this.aXYSYCVY = obj;
        this.eLbhX59K = n1vNRFSd;
        this.zDWsfFRp = z10;
    }

    public final N1vNRFSd aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final AAnYcst eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && this.zDWsfFRp == mY3jR.zDWsfFRp;
    }

    public final Object eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Object obj = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        N1vNRFSd n1vNRFSd = this.eLbhX59K;
        return ((iHashCode2 + (n1vNRFSd != null ? n1vNRFSd.hashCode() : 0)) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "Resource(status=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ", error=" + this.eLbhX59K + ", isPaginatedLoading=" + this.zDWsfFRp + ")";
    }

    public /* synthetic */ MY3jR(AAnYcst aAnYcst, Object obj, N1vNRFSd n1vNRFSd, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? null : n1vNRFSd, (i10 & 8) != 0 ? false : z10);
    }
}
