package p493q3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public Object aXYSYCVY;
    public com.paytm.android.ebd.utils.MY3jR eLbhX59K;
    public XbU7b eszJ2B0a;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ N1vNRFSd aXYSYCVY(MY3jR mY3jR, com.paytm.android.ebd.utils.MY3jR mY3jR2, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return mY3jR.eszJ2B0a(mY3jR2, z10);
        }

        public static /* synthetic */ N1vNRFSd osx7Pl0E(MY3jR mY3jR, Object obj, boolean z10, int i10, Object obj2) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return mY3jR.ivfTYNl(obj, z10);
        }

        public static /* synthetic */ N1vNRFSd zDWsfFRp(MY3jR mY3jR, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return mY3jR.eLbhX59K(z10);
        }

        public final N1vNRFSd eLbhX59K(boolean z10) {
            return new N1vNRFSd(XbU7b.LOADING, null, null, z10, 6, null);
        }

        public final N1vNRFSd eszJ2B0a(com.paytm.android.ebd.utils.MY3jR mY3jR, boolean z10) {
            return new N1vNRFSd(XbU7b.ERROR, null, mY3jR, z10, 2, null);
        }

        public final N1vNRFSd ivfTYNl(Object obj, boolean z10) {
            return new N1vNRFSd(XbU7b.SUCCESS, obj, null, z10, 4, null);
        }

        public MY3jR() {
        }
    }

    public N1vNRFSd(XbU7b status, Object obj, com.paytm.android.ebd.utils.MY3jR mY3jR, boolean z10) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.eszJ2B0a = status;
        this.aXYSYCVY = obj;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = z10;
    }

    public final Object aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final Object eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return this.eszJ2B0a == n1vNRFSd.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K) && this.zDWsfFRp == n1vNRFSd.zDWsfFRp;
    }

    public final XbU7b eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Object obj = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        com.paytm.android.ebd.utils.MY3jR mY3jR = this.eLbhX59K;
        return ((iHashCode2 + (mY3jR != null ? mY3jR.hashCode() : 0)) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public final XbU7b ivfTYNl() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "Resource(status=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ", error=" + this.eLbhX59K + ", isPaginatedLoading=" + this.zDWsfFRp + ")";
    }

    public final com.paytm.android.ebd.utils.MY3jR zDWsfFRp() {
        return this.eLbhX59K;
    }

    public /* synthetic */ N1vNRFSd(XbU7b xbU7b, Object obj, com.paytm.android.ebd.utils.MY3jR mY3jR, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(xbU7b, (i10 & 2) != 0 ? null : obj, (i10 & 4) != 0 ? null : mY3jR, (i10 & 8) != 0 ? false : z10);
    }
}
