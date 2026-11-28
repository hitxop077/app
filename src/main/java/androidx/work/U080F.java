package androidx.work;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class U080F {
    public final SFMiYa aXYSYCVY(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        SFMiYa sFMiYaEszJ2B0a = eszJ2B0a(className);
        return sFMiYaEszJ2B0a == null ? VI3TfJlk.eszJ2B0a(className) : sFMiYaEszJ2B0a;
    }

    public abstract SFMiYa eszJ2B0a(String str);
}
