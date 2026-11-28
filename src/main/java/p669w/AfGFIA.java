package p669w;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import p756z.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AfGFIA implements UvR31Td {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final File eszJ2B0a;

    public AfGFIA(String str, String str2, File file) {
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.eszJ2B0a = file;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private byte[] eLbhX59K() {
        byte[] bArr = new byte[8192];
        try {
            InputStream inputStreamDUI84 = dUI84();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    if (inputStreamDUI84 == null) {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        if (inputStreamDUI84 != null) {
                            inputStreamDUI84.close();
                        }
                        return null;
                    }
                    while (true) {
                        try {
                            int i10 = inputStreamDUI84.read(bArr);
                            if (i10 <= 0) {
                                gZIPOutputStream.finish();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                gZIPOutputStream.close();
                                byteArrayOutputStream.close();
                                inputStreamDUI84.close();
                                return byteArray;
                            }
                            gZIPOutputStream.write(bArr, 0, i10);
                        } catch (Throwable th2) {
                            try {
                                gZIPOutputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th4) {
                            th.addSuppressed(th4);
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    byteArrayOutputStream.close();
                    throw th5;
                }
            } catch (Throwable th6) {
                if (inputStreamDUI84 != null) {
                    try {
                        inputStreamDUI84.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
            if (inputStreamDUI84 != null) {
                inputStreamDUI84.close();
            }
            throw th6;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p669w.UvR31Td
    public ZKBAd.LNd998w.AAnYcst aXYSYCVY() {
        byte[] bArrELbhX59K = eLbhX59K();
        if (bArrELbhX59K != null) {
            return ZKBAd.LNd998w.AAnYcst.eszJ2B0a().aXYSYCVY(bArrELbhX59K).eLbhX59K(this.aXYSYCVY).eszJ2B0a();
        }
        return null;
    }

    @Override // p669w.UvR31Td
    public InputStream dUI84() {
        if (this.eszJ2B0a.exists() && this.eszJ2B0a.isFile()) {
            try {
                return new FileInputStream(this.eszJ2B0a);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }

    @Override // p669w.UvR31Td
    public String eszJ2B0a() {
        return this.eLbhX59K;
    }
}
