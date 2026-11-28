package p101d7;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static final C1314MY3jR aXYSYCVY = new C1314MY3jR(null);
    public final String eszJ2B0a;

    /* JADX INFO: renamed from: d7.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1314MY3jR {
        public /* synthetic */ C1314MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1314MY3jR() {
        }
    }

    public MY3jR(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.eszJ2B0a = tag;
    }

    public final void aXYSYCVY(String str) {
        eszJ2B0a(str);
    }

    public final void eLbhX59K(String str, Throwable th2) {
        eszJ2B0a(str);
    }

    public final String eszJ2B0a(String str) {
        if (StringsKt.isBlank(this.eszJ2B0a)) {
            return String.valueOf(str);
        }
        return this.eszJ2B0a + ">>> " + str;
    }
}
