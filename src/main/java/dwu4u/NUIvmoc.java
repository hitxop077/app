package dwu4u;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NUIvmoc {
    public static File eLbhX59K;
    public static final NUIvmoc eszJ2B0a = new NUIvmoc();
    public static final String aXYSYCVY = NUIvmoc.class.getName();

    public static final File aXYSYCVY(UUID callId, boolean z10) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        if (eLbhX59K == null) {
            return null;
        }
        File file = new File(eLbhX59K, callId.toString());
        if (z10 && !file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static final File eLbhX59K(UUID uuid, String str) throws FileNotFoundException {
        if (RkdvoZ.bzHsCEa(str) || uuid == null) {
            throw new FileNotFoundException();
        }
        try {
            return eszJ2B0a(uuid, str, false);
        } catch (IOException unused) {
            throw new FileNotFoundException();
        }
    }

    public static final File eszJ2B0a(UUID callId, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        File fileAXYSYCVY = aXYSYCVY(callId, z10);
        if (fileAXYSYCVY == null) {
            return null;
        }
        try {
            return new File(fileAXYSYCVY, URLEncoder.encode(str, "UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }
}
