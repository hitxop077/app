package p597th;

import com.paytm.network.model.NetworkCustomError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst {
    public final Object aXYSYCVY;
    public final p597th.MY3jR eLbhX59K;
    public final XbU7b eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst aXYSYCVY(Object obj) {
            return new AAnYcst(XbU7b.SUCCESS, obj, null);
        }

        public final AAnYcst eszJ2B0a(int i10, Object obj, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            return new AAnYcst(XbU7b.ERROR, null, new p597th.MY3jR(i10, obj, networkCustomError));
        }

        public MY3jR() {
        }
    }

    public AAnYcst(XbU7b status, Object obj, p597th.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.eszJ2B0a = status;
        this.aXYSYCVY = obj;
        this.eLbhX59K = mY3jR;
    }

    public final p597th.MY3jR aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final XbU7b eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
    }

    public final Object eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Object obj = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        p597th.MY3jR mY3jR = this.eLbhX59K;
        return iHashCode2 + (mY3jR != null ? mY3jR.hashCode() : 0);
    }

    public String toString() {
        return "NetworkResource(status=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ", error=" + this.eLbhX59K + ")";
    }
}
