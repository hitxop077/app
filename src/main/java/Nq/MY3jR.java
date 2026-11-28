package Nq;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import p090cr.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR {
    public static final C0131MY3jR eLbhX59K = new C0131MY3jR(null);
    public long aXYSYCVY;
    public final W7Cnq5 eszJ2B0a;

    /* JADX INFO: renamed from: Nq.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0131MY3jR {
        public /* synthetic */ C0131MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0131MY3jR() {
        }
    }

    public MY3jR(W7Cnq5 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.eszJ2B0a = source;
        this.aXYSYCVY = 262144L;
    }

    public final String aXYSYCVY() {
        String strUeK9oLv = this.eszJ2B0a.ueK9oLv(this.aXYSYCVY);
        this.aXYSYCVY -= (long) strUeK9oLv.length();
        return strUeK9oLv;
    }

    public final Headers eszJ2B0a() {
        Headers.Builder builder = new Headers.Builder();
        while (true) {
            String strAXYSYCVY = aXYSYCVY();
            if (strAXYSYCVY.length() == 0) {
                return builder.build();
            }
            builder.addLenient$okhttp(strAXYSYCVY);
        }
    }
}
