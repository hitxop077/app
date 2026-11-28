package P6;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final C0154MY3jR aXYSYCVY = new C0154MY3jR(null);
    public final String eszJ2B0a;

    /* JADX INFO: renamed from: P6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0154MY3jR {
        public /* synthetic */ C0154MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0154MY3jR() {
        }
    }

    public MY3jR(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.eszJ2B0a = tag;
    }

    public static /* synthetic */ void ivfTYNl(MY3jR mY3jR, String str, Throwable th2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        mY3jR.zDWsfFRp(str, th2);
    }

    public final void aXYSYCVY(String str) {
        if (eLbhX59K()) {
            eszJ2B0a(str);
        }
    }

    public final boolean eLbhX59K() {
        return true;
    }

    public final String eszJ2B0a(String str) {
        if (StringsKt.isBlank(this.eszJ2B0a)) {
            return String.valueOf(str);
        }
        return this.eszJ2B0a + ">>> " + str;
    }

    public final void zDWsfFRp(String str, Throwable th2) {
        eszJ2B0a(str);
    }
}
