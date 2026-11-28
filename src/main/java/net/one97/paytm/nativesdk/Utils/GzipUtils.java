package net.one97.paytm.nativesdk.Utils;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class GzipUtils {
    private static final String TAG = "GzipUtils";

    public static Reader convertReader(byte[] bArr) {
        try {
            return new InputStreamReader(new GZIPInputStream(new ByteArrayInputStream(bArr)));
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            return null;
        }
    }

    public static String convertString(Reader reader) {
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(reader);
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append("\n");
            }
            reader.close();
            bufferedReader.close();
        } catch (IOException e10) {
            e10.getMessage();
        }
        return sb2.toString();
    }
}
