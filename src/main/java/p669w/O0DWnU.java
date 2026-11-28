package p669w;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class O0DWnU {
    public static void aXYSYCVY(File file, List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            UvR31Td uvR31Td = (UvR31Td) it2.next();
            InputStream inputStreamDUI84 = null;
            try {
                inputStreamDUI84 = uvR31Td.dUI84();
                if (inputStreamDUI84 != null) {
                    eszJ2B0a(inputStreamDUI84, new File(file, uvR31Td.eszJ2B0a()));
                }
            } catch (IOException unused) {
            } finally {
                HicDZW.dUI84(null);
            }
        }
    }

    public static void eszJ2B0a(InputStream inputStream, File file) throws Throwable {
        if (inputStream == null) {
            return;
        }
        byte[] bArr = new byte[8192];
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(file));
            while (true) {
                try {
                    int i10 = inputStream.read(bArr);
                    if (i10 <= 0) {
                        gZIPOutputStream2.finish();
                        HicDZW.dUI84(gZIPOutputStream2);
                        return;
                    }
                    gZIPOutputStream2.write(bArr, 0, i10);
                } catch (Throwable th2) {
                    th = th2;
                    gZIPOutputStream = gZIPOutputStream2;
                    HicDZW.dUI84(gZIPOutputStream);
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
