package p669w;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import p756z.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class W7Cnq5 implements UvR31Td {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final byte[] eszJ2B0a;

    public W7Cnq5(String str, String str2, byte[] bArr) {
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.eszJ2B0a = bArr;
    }

    @Override // p669w.UvR31Td
    public ZKBAd.LNd998w.AAnYcst aXYSYCVY() {
        byte[] bArrELbhX59K = eLbhX59K();
        if (bArrELbhX59K == null) {
            return null;
        }
        return ZKBAd.LNd998w.AAnYcst.eszJ2B0a().aXYSYCVY(bArrELbhX59K).eLbhX59K(this.aXYSYCVY).eszJ2B0a();
    }

    @Override // p669w.UvR31Td
    public InputStream dUI84() {
        if (zDWsfFRp()) {
            return null;
        }
        return new ByteArrayInputStream(this.eszJ2B0a);
    }

    public final byte[] eLbhX59K() {
        if (zDWsfFRp()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.eszJ2B0a);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th2) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p669w.UvR31Td
    public String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final boolean zDWsfFRp() {
        byte[] bArr = this.eszJ2B0a;
        return bArr == null || bArr.length == 0;
    }
}
