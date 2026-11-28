package androidx.window.core;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends GU39Hcg {
    public final Object aXYSYCVY;
    public final Bv3FS dUI84;
    public final String eLbhX59K;
    public final W7Cnq5 ivfTYNl;
    public final JQAVH osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[JQAVH.values().length];
            try {
                iArr[JQAVH.STRICT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JQAVH.LOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JQAVH.QUIET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public XbU7b(Object value, String tag, String message, W7Cnq5 logger, JQAVH verificationMode) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(verificationMode, "verificationMode");
        this.aXYSYCVY = value;
        this.eLbhX59K = tag;
        this.zDWsfFRp = message;
        this.ivfTYNl = logger;
        this.osx7Pl0E = verificationMode;
        Bv3FS bv3FS = new Bv3FS(aXYSYCVY(value, message));
        StackTraceElement[] stackTrace = bv3FS.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        bv3FS.setStackTrace((StackTraceElement[]) ArraysKt.drop(stackTrace, 2).toArray(new StackTraceElement[0]));
        this.dUI84 = bv3FS;
    }

    @Override // androidx.window.core.GU39Hcg
    public GU39Hcg eLbhX59K(String message, Function1 condition) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(condition, "condition");
        return this;
    }

    @Override // androidx.window.core.GU39Hcg
    public Object eszJ2B0a() throws Bv3FS {
        int i10 = MY3jR.eszJ2B0a[this.osx7Pl0E.ordinal()];
        if (i10 == 1) {
            throw this.dUI84;
        }
        if (i10 == 2) {
            this.ivfTYNl.eszJ2B0a(this.eLbhX59K, aXYSYCVY(this.aXYSYCVY, this.zDWsfFRp));
            return null;
        }
        if (i10 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
