package p314k7;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final String aXYSYCVY = MY3jR.class.getSimpleName();

    public final String aXYSYCVY(String path) throws Throwable {
        RandomAccessFile randomAccessFile;
        Intrinsics.checkNotNullParameter(path, "path");
        RandomAccessFile randomAccessFile2 = null;
        line = null;
        String line = null;
        try {
            randomAccessFile = new RandomAccessFile(path, "r");
            try {
                line = randomAccessFile.readLine();
            } catch (Exception unused) {
                if (randomAccessFile != null) {
                }
                return line;
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception unused3) {
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            randomAccessFile.close();
        } catch (IOException unused4) {
        }
        return line;
    }

    public final List eszJ2B0a(String path) throws Throwable {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            String strAXYSYCVY = aXYSYCVY(path);
            if (strAXYSYCVY != null && strAXYSYCVY.length() != 0) {
                List<String> listSplit = new Regex(" ").split(strAXYSYCVY, 0);
                if (listSplit.isEmpty()) {
                    listSplit = null;
                }
                return listSplit;
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }
}
