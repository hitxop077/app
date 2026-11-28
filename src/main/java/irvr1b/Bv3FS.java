package irvr1b;

import androidx.lifecycle.ZKBAd;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS {
    public static final Bv3FS eszJ2B0a = new Bv3FS();

    public static final ZKBAd eszJ2B0a(ZKBAd source, cep38wc.MY3jR mapFunction) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mapFunction, "mapFunction");
        NUIvmoc nUIvmoc = new NUIvmoc(mapFunction.apply(source.getValue()), mapFunction);
        nUIvmoc.osx7Pl0E(source);
        return nUIvmoc;
    }
}
