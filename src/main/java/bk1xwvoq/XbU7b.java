package bk1xwvoq;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final XbU7b zDWsfFRp;
    public final bk1xwvoq.MY3jR aXYSYCVY;
    public final bk1xwvoq.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    static {
        bk1xwvoq.MY3jR.AAnYcst aAnYcst = bk1xwvoq.MY3jR.AAnYcst.eszJ2B0a;
        zDWsfFRp = new XbU7b(aAnYcst, aAnYcst);
    }

    public XbU7b(bk1xwvoq.MY3jR mY3jR, bk1xwvoq.MY3jR mY3jR2) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = mY3jR2;
    }

    public final bk1xwvoq.MY3jR aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY);
    }

    public final bk1xwvoq.MY3jR eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "Size(width=" + this.eszJ2B0a + ", height=" + this.aXYSYCVY + ')';
    }
}
