package B;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import p497q7.SFMiYa;
import p579t.W7Cnq5;
import p698x.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public final Map aXYSYCVY;
    public final Map eLbhX59K = new HashMap();
    public final String eszJ2B0a;

    public MY3jR(String str, Map map) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = map;
    }

    public final String aXYSYCVY(String str, Map map) {
        String strEszJ2B0a = eszJ2B0a(map);
        if (strEszJ2B0a.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return str + "?" + strEszJ2B0a;
        }
        if (!str.endsWith("&")) {
            strEszJ2B0a = "&" + strEszJ2B0a;
        }
        return str + strEszJ2B0a;
    }

    public RFQ3AA8 eLbhX59K() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        XbU7b.zDWsfFRp();
        InputStream inputStream = null;
        String strIvfTYNl = null;
        inputStream = null;
        try {
            String strAXYSYCVY = aXYSYCVY(this.eszJ2B0a, this.aXYSYCVY);
            W7Cnq5.osx7Pl0E().rjljd6i("GET Request URL: " + strAXYSYCVY);
            httpsURLConnection = (HttpsURLConnection) new URL(strAXYSYCVY).openConnection();
            try {
                httpsURLConnection.setReadTimeout(ModuleDescriptor.MODULE_VERSION);
                httpsURLConnection.setConnectTimeout(ModuleDescriptor.MODULE_VERSION);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : this.eLbhX59K.entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        strIvfTYNl = ivfTYNl(inputStream2);
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new RFQ3AA8(responseCode, strIvfTYNl);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            httpsURLConnection = null;
        }
    }

    public final String eszJ2B0a(Map map) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = map.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it2.next();
        sb2.append((String) entry.getKey());
        sb2.append(SFMiYa.EQUAL_TO);
        sb2.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), "UTF-8") : "");
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            sb2.append("&");
            sb2.append((String) entry2.getKey());
            sb2.append(SFMiYa.EQUAL_TO);
            sb2.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), "UTF-8") : "");
        }
        return sb2.toString();
    }

    public final String ivfTYNl(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        char[] cArr = new char[8192];
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i10 = bufferedReader.read(cArr);
            if (i10 == -1) {
                return sb2.toString();
            }
            sb2.append(cArr, 0, i10);
        }
    }

    public MY3jR zDWsfFRp(String str, String str2) {
        this.eLbhX59K.put(str, str2);
        return this;
    }
}
