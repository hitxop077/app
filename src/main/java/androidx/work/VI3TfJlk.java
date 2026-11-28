package androidx.work;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VI3TfJlk {
    public static final String eszJ2B0a;

    static {
        String strRjljd6i = H8UuVVi.rjljd6i("InputMerger");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"InputMerger\")");
        eszJ2B0a = strRjljd6i;
    }

    public static final SFMiYa eszJ2B0a(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        try {
            Object objNewInstance = Class.forName(className).getDeclaredConstructor(null).newInstance(null);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (SFMiYa) objNewInstance;
        } catch (Exception e10) {
            H8UuVVi.ivfTYNl().zDWsfFRp(eszJ2B0a, "Trouble instantiating " + className, e10);
            return null;
        }
    }
}
