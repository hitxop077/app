package y3uvzdrw;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import qf5rr.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static final void eszJ2B0a(String str) {
        try {
            try {
                HicDZW.aXYSYCVY(263);
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    int responseCode = httpURLConnection.getResponseCode();
                    if (responseCode < 200 || responseCode >= 300) {
                        new StringBuilder(String.valueOf(str).length() + 65);
                    }
                    httpURLConnection.disconnect();
                    HicDZW.eszJ2B0a();
                } catch (Throwable th2) {
                    httpURLConnection.disconnect();
                    throw th2;
                }
            } catch (IOException e10) {
                e = e10;
                new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(e.getMessage()).length());
                HicDZW.eszJ2B0a();
            } catch (IndexOutOfBoundsException e11) {
                new StringBuilder(String.valueOf(str).length() + 32 + String.valueOf(e11.getMessage()).length());
                HicDZW.eszJ2B0a();
            } catch (RuntimeException e12) {
                e = e12;
                new StringBuilder(String.valueOf(str).length() + 27 + String.valueOf(e.getMessage()).length());
                HicDZW.eszJ2B0a();
            }
        } catch (Throwable th3) {
            HicDZW.eszJ2B0a();
            throw th3;
        }
    }
}
