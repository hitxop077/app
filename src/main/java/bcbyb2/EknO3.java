package bcbyb2;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EknO3 implements Runnable {
    public final String gmzPK;
    public final URL njNibPNp;
    public final ZbNvtLI vo5p9AUA;
    public final /* synthetic */ RZwu3 xINpNt2d;
    public final Map zYD7SXW6;

    public EknO3(RZwu3 rZwu3, String str, URL url, byte[] bArr, Map map, ZbNvtLI zbNvtLI) {
        this.xINpNt2d = rZwu3;
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.uTIfLNK0(url);
        f5zilcb.VVpVRy.uTIfLNK0(zbNvtLI);
        this.njNibPNp = url;
        this.vo5p9AUA = zbNvtLI;
        this.gmzPK = str;
        this.zYD7SXW6 = null;
    }

    public final void aXYSYCVY(final int i10, final Exception exc, final byte[] bArr, final Map map) {
        this.xINpNt2d.qLLw0g().nyeBEo(new Runnable() { // from class: bcbyb2.SggC3CNl
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.eszJ2B0a(i10, exc, bArr, map);
            }
        });
    }

    public final /* synthetic */ void eszJ2B0a(int i10, Exception exc, byte[] bArr, Map map) {
        this.vo5p9AUA.eszJ2B0a(this.gmzPK, i10, exc, bArr, map);
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        Map<String, List<String>> headerFields;
        this.xINpNt2d.rjljd6i();
        int responseCode = 0;
        try {
            URLConnection uRLConnectionAXYSYCVY = com.google.android.gms.internal.measurement.ANa7XE.eszJ2B0a().aXYSYCVY(this.njNibPNp, "client-measurement");
            if (!(uRLConnectionAXYSYCVY instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionAXYSYCVY;
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                responseCode = httpURLConnection.getResponseCode();
                headerFields = httpURLConnection.getHeaderFields();
                try {
                    RZwu3 rZwu3 = this.xINpNt2d;
                    byte[] bArrOyaOvpOs = RZwu3.oyaOvpOs(httpURLConnection);
                    httpURLConnection.disconnect();
                    aXYSYCVY(responseCode, null, bArrOyaOvpOs, headerFields);
                } catch (IOException e10) {
                    e = e10;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    aXYSYCVY(responseCode, e, null, headerFields);
                } catch (Throwable th2) {
                    th = th2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    aXYSYCVY(responseCode, null, null, headerFields);
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
                headerFields = null;
            } catch (Throwable th3) {
                th = th3;
                headerFields = null;
            }
        } catch (IOException e12) {
            e = e12;
            httpURLConnection = null;
            headerFields = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
            headerFields = null;
        }
    }
}
