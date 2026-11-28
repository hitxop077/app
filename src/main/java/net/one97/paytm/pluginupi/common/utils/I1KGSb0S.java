package net.one97.paytm.pluginupi.common.utils;

import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class I1KGSb0S {
    public static String aXYSYCVY(Reader reader) {
        StringBuilder sb2 = new StringBuilder();
        try {
            char[] cArr = new char[8192];
            while (true) {
                int i10 = reader.read(cArr, 0, 8192);
                if (i10 == -1) {
                    break;
                }
                sb2.append(cArr, 0, i10);
            }
            reader.close();
        } catch (Exception e10) {
            O0DWnU.aXYSYCVY("VolleyUtils", e10.getMessage());
        }
        return sb2.toString();
    }

    public static Reader eszJ2B0a(byte[] bArr) {
        try {
            return new InputStreamReader(new GZIPInputStream(new ByteArrayInputStream(bArr)));
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return null;
        }
    }
}
