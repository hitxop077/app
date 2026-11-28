package p663vn;

import java.net.URI;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS {
    public static final Bv3FS eszJ2B0a = new Bv3FS();

    public final boolean eszJ2B0a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            URI uri = new URI(url);
            return uri.getScheme() != null && uri.isAbsolute();
        } catch (Exception unused) {
        }
    }
}
