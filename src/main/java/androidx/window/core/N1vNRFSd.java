package androidx.window.core;

import androidx.window.extensions.WindowExtensionsProvider;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final String aXYSYCVY = Reflection.getOrCreateKotlinClass(N1vNRFSd.class).getSimpleName();

    public final int eszJ2B0a() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError unused) {
            RFQ3AA8.eszJ2B0a.eszJ2B0a();
            JQAVH jqavh = JQAVH.STRICT;
            return 0;
        } catch (UnsupportedOperationException unused2) {
            RFQ3AA8.eszJ2B0a.eszJ2B0a();
            JQAVH jqavh2 = JQAVH.STRICT;
            return 0;
        }
    }
}
