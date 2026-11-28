package eaebvt;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR implements LNd998w {
    public final HttpURLConnection njNibPNp;

    public MY3jR(HttpURLConnection httpURLConnection) {
        this.njNibPNp = httpURLConnection;
    }

    @Override // eaebvt.LNd998w
    public InputStream bbHLTg0() {
        return this.njNibPNp.getInputStream();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.njNibPNp.disconnect();
    }

    public final String eszJ2B0a(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                    sb2.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th2;
            }
        }
        bufferedReader.close();
        return sb2.toString();
    }

    @Override // eaebvt.LNd998w
    public String hk3cm() {
        return this.njNibPNp.getContentType();
    }

    @Override // eaebvt.LNd998w
    public boolean isSuccessful() {
        try {
            return this.njNibPNp.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // eaebvt.LNd998w
    public String rxiMtKDl() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.njNibPNp.getURL() + ". Failed with " + this.njNibPNp.getResponseCode() + "\n" + eszJ2B0a(this.njNibPNp);
        } catch (IOException e10) {
            j05nfv3.XbU7b.zDWsfFRp("get error failed ", e10);
            return e10.getMessage();
        }
    }
}
