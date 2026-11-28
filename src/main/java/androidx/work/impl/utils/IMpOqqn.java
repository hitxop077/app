package androidx.work.impl.utils;

import android.net.NetworkRequest;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final String eLbhX59K;
    public final Object eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a() {
            return IMpOqqn.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    static {
        String strRjljd6i = androidx.work.H8UuVVi.rjljd6i("NetworkRequestCompat");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"NetworkRequestCompat\")");
        eLbhX59K = strRjljd6i;
    }

    public IMpOqqn(Object obj) {
        this.eszJ2B0a = obj;
    }

    public final NetworkRequest aXYSYCVY() {
        return (NetworkRequest) this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IMpOqqn) && Intrinsics.areEqual(this.eszJ2B0a, ((IMpOqqn) obj).eszJ2B0a);
    }

    public int hashCode() {
        Object obj = this.eszJ2B0a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "NetworkRequestCompat(wrapped=" + this.eszJ2B0a + ')';
    }

    public /* synthetic */ IMpOqqn(Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj);
    }
}
