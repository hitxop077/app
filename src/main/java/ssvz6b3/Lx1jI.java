package ssvz6b3;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements VVpVRy {
    public final /* synthetic */ JmXmcSi aXYSYCVY;
    public final /* synthetic */ ZipFile eLbhX59K;
    public final /* synthetic */ Set eszJ2B0a;

    public Lx1jI(U080F u080f, Set set, JmXmcSi jmXmcSi, ZipFile zipFile) {
        this.eszJ2B0a = set;
        this.aXYSYCVY = jmXmcSi;
        this.eLbhX59K = zipFile;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // ssvz6b3.VVpVRy
    public final void eszJ2B0a(SFMiYa sFMiYa, File file, boolean z10) throws IllegalAccessException, IOException, InvocationTargetException {
        this.eszJ2B0a.add(file);
        if (z10) {
            return;
        }
        String.format("NativeLibraryExtractor: split '%s' has native library '%s' that does not exist; extracting from '%s!%s' to '%s'", this.aXYSYCVY.aXYSYCVY(), sFMiYa.eszJ2B0a, this.aXYSYCVY.eszJ2B0a().getAbsolutePath(), sFMiYa.aXYSYCVY.getName(), file.getAbsolutePath());
        ZipFile zipFile = this.eLbhX59K;
        ZipEntry zipEntry = sFMiYa.aXYSYCVY;
        byte[] bArr = new byte[4096];
        if (file.exists()) {
            file.delete();
        }
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                XbU7b.uTIfLNK0(file);
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 <= 0) {
                        fileOutputStream.close();
                        inputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i10);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th4) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th5;
        }
    }
}
