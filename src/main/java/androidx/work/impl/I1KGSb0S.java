package androidx.work.impl;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class I1KGSb0S {
    public static final String[] aXYSYCVY;
    public static final String eszJ2B0a;

    static {
        String strRjljd6i = androidx.work.H8UuVVi.rjljd6i("WrkDbPathHelper");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"WrkDbPathHelper\")");
        eszJ2B0a = strRjljd6i;
        aXYSYCVY = new String[]{"-journal", "-shm", "-wal"};
    }
}
