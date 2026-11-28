package p184g0;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.Permission;
import java.util.Map;
import p094d0.MY3jR;
import p123e0.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd {
    public static final MY3jR osx7Pl0E = MY3jR.ivfTYNl();
    public final W7Cnq5 aXYSYCVY;
    public final HttpURLConnection eszJ2B0a;
    public final Timer ivfTYNl;
    public long eLbhX59K = -1;
    public long zDWsfFRp = -1;

    public N1vNRFSd(HttpURLConnection httpURLConnection, Timer timer, W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = httpURLConnection;
        this.aXYSYCVY = w7Cnq5;
        this.ivfTYNl = timer;
        w7Cnq5.oyaOvpOs(httpURLConnection.getURL().toString());
    }

    public void aNB31q(int i10) {
        this.eszJ2B0a.setConnectTimeout(i10);
    }

    public void aXYSYCVY() {
        if (this.eLbhX59K == -1) {
            this.ivfTYNl.dUI84();
            long jIvfTYNl = this.ivfTYNl.ivfTYNl();
            this.eLbhX59K = jIvfTYNl;
            this.aXYSYCVY.uYRSwDm(jIvfTYNl);
        }
        try {
            this.eszJ2B0a.connect();
        } catch (IOException e10) {
            this.aXYSYCVY.jAM6dcNA(this.ivfTYNl.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.aXYSYCVY);
            throw e10;
        }
    }

    public final void akPTh9t() {
        if (this.eLbhX59K == -1) {
            this.ivfTYNl.dUI84();
            long jIvfTYNl = this.ivfTYNl.ivfTYNl();
            this.eLbhX59K = jIvfTYNl;
            this.aXYSYCVY.uYRSwDm(jIvfTYNl);
        }
        String strFk0tr = fk0tr();
        if (strFk0tr != null) {
            this.aXYSYCVY.zPJpxWz(strFk0tr);
        } else if (yxejkub()) {
            this.aXYSYCVY.zPJpxWz("POST");
        } else {
            this.aXYSYCVY.zPJpxWz("GET");
        }
    }

    public String bsO5Vo(int i10) {
        akPTh9t();
        return this.eszJ2B0a.getHeaderFieldKey(i10);
    }

    public void bzHsCEa(int i10) {
        this.eszJ2B0a.setReadTimeout(i10);
    }

    public Map c1pvtY() {
        akPTh9t();
        return this.eszJ2B0a.getHeaderFields();
    }

    public int ceTXybVl() throws IOException {
        akPTh9t();
        if (this.zDWsfFRp == -1) {
            long jELbhX59K = this.ivfTYNl.eLbhX59K();
            this.zDWsfFRp = jELbhX59K;
            this.aXYSYCVY.rtsRj(jELbhX59K);
        }
        try {
            int responseCode = this.eszJ2B0a.getResponseCode();
            this.aXYSYCVY.qLLw0g(responseCode);
            return responseCode;
        } catch (IOException e10) {
            this.aXYSYCVY.jAM6dcNA(this.ivfTYNl.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.aXYSYCVY);
            throw e10;
        }
    }

    public String d3penA() throws IOException {
        akPTh9t();
        if (this.zDWsfFRp == -1) {
            long jELbhX59K = this.ivfTYNl.eLbhX59K();
            this.zDWsfFRp = jELbhX59K;
            this.aXYSYCVY.rtsRj(jELbhX59K);
        }
        try {
            String responseMessage = this.eszJ2B0a.getResponseMessage();
            this.aXYSYCVY.qLLw0g(this.eszJ2B0a.getResponseCode());
            return responseMessage;
        } catch (IOException e10) {
            this.aXYSYCVY.jAM6dcNA(this.ivfTYNl.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.aXYSYCVY);
            throw e10;
        }
    }

    public Object dUI84(Class[] clsArr) throws IOException {
        akPTh9t();
        this.aXYSYCVY.qLLw0g(this.eszJ2B0a.getResponseCode());
        try {
            Object content = this.eszJ2B0a.getContent(clsArr);
            if (content instanceof InputStream) {
                this.aXYSYCVY.yxejkub(this.eszJ2B0a.getContentType());
                return new MY3jR((InputStream) content, this.aXYSYCVY, this.ivfTYNl);
            }
            this.aXYSYCVY.yxejkub(this.eszJ2B0a.getContentType());
            this.aXYSYCVY.mTWLV(this.eszJ2B0a.getContentLength());
            this.aXYSYCVY.jAM6dcNA(this.ivfTYNl.eLbhX59K());
            this.aXYSYCVY.aXYSYCVY();
            return content;
        } catch (IOException e10) {
            this.aXYSYCVY.jAM6dcNA(this.ivfTYNl.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.aXYSYCVY);
            throw e10;
        }
    }

    public long eImdmIyv() {
        return this.eszJ2B0a.getIfModifiedSince();
    }

    public void eLbhX59K() {
        this.aXYSYCVY.jAM6dcNA(this.ivfTYNl.eLbhX59K());
        this.aXYSYCVY.aXYSYCVY();
        this.eszJ2B0a.disconnect();
    }

    public boolean eTQUrp() {
        return this.eszJ2B0a.getInstanceFollowRedirects();
    }

    public String egsKh(String str) {
        return this.eszJ2B0a.getRequestProperty(str);
    }

    public boolean equals(Object obj) {
        return this.eszJ2B0a.equals(obj);
    }

    public void eszJ2B0a(String str, String str2) {
        this.eszJ2B0a.addRequestProperty(str, str2);
    }

    public URL f4bPf() {
        return this.eszJ2B0a.getURL();
    }

    public void fIz14cTt(boolean z10) {
        this.eszJ2B0a.setDefaultUseCaches(z10);
    }

    public String fk0tr() {
        return this.eszJ2B0a.getRequestMethod();
    }

    public int gA0EO() {
        return this.eszJ2B0a.getReadTimeout();
    }

    public void gOqrBax(boolean z10) {
        this.eszJ2B0a.setInstanceFollowRedirects(z10);
    }

    public void hOK23P5(long j10) {
        this.eszJ2B0a.setFixedLengthStreamingMode(j10);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public int ivfTYNl() {
        return this.eszJ2B0a.getConnectTimeout();
    }

    public String jAM6dcNA(int i10) {
        akPTh9t();
        return this.eszJ2B0a.getHeaderField(i10);
    }

    public void jNLC3lHE(String str) {
        this.eszJ2B0a.setRequestMethod(str);
    }

    public Permission jdF33N() throws IOException {
        try {
            return this.eszJ2B0a.getPermission();
        } catch (IOException e10) {
            this.aXYSYCVY.jAM6dcNA(this.ivfTYNl.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.aXYSYCVY);
            throw e10;
        }
    }

    public void kOOHmYh(String str, String str2) {
        if ("User-Agent".equalsIgnoreCase(str)) {
            this.aXYSYCVY.n84TFkA9(str2);
        }
        this.eszJ2B0a.setRequestProperty(str, str2);
    }

    public void m7KrVcu(boolean z10) {
        this.eszJ2B0a.setDoOutput(z10);
    }

    public InputStream mK94T() throws IOException {
        akPTh9t();
        this.aXYSYCVY.qLLw0g(this.eszJ2B0a.getResponseCode());
        this.aXYSYCVY.yxejkub(this.eszJ2B0a.getContentType());
        try {
            InputStream inputStream = this.eszJ2B0a.getInputStream();
            return inputStream != null ? new MY3jR(inputStream, this.aXYSYCVY, this.ivfTYNl) : inputStream;
        } catch (IOException e10) {
            this.aXYSYCVY.jAM6dcNA(this.ivfTYNl.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.aXYSYCVY);
            throw e10;
        }
    }

    public InputStream mTWLV() {
        akPTh9t();
        try {
            this.aXYSYCVY.qLLw0g(this.eszJ2B0a.getResponseCode());
        } catch (IOException unused) {
            osx7Pl0E.eszJ2B0a("IOException thrown trying to obtain the response code");
        }
        InputStream errorStream = this.eszJ2B0a.getErrorStream();
        return errorStream != null ? new MY3jR(errorStream, this.aXYSYCVY, this.ivfTYNl) : errorStream;
    }

    public boolean myMyVU() {
        return this.eszJ2B0a.getUseCaches();
    }

    public int n84TFkA9(String str, int i10) {
        akPTh9t();
        return this.eszJ2B0a.getHeaderFieldInt(str, i10);
    }

    public long nyeBEo() {
        akPTh9t();
        return this.eszJ2B0a.getLastModified();
    }

    public String oZ7qYn() {
        akPTh9t();
        return this.eszJ2B0a.getContentEncoding();
    }

    public boolean oqgjooY() {
        return this.eszJ2B0a.usingProxy();
    }

    public Object osx7Pl0E() throws IOException {
        akPTh9t();
        this.aXYSYCVY.qLLw0g(this.eszJ2B0a.getResponseCode());
        try {
            Object content = this.eszJ2B0a.getContent();
            if (content instanceof InputStream) {
                this.aXYSYCVY.yxejkub(this.eszJ2B0a.getContentType());
                return new MY3jR((InputStream) content, this.aXYSYCVY, this.ivfTYNl);
            }
            this.aXYSYCVY.yxejkub(this.eszJ2B0a.getContentType());
            this.aXYSYCVY.mTWLV(this.eszJ2B0a.getContentLength());
            this.aXYSYCVY.jAM6dcNA(this.ivfTYNl.eLbhX59K());
            this.aXYSYCVY.aXYSYCVY();
            return content;
        } catch (IOException e10) {
            this.aXYSYCVY.jAM6dcNA(this.ivfTYNl.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.aXYSYCVY);
            throw e10;
        }
    }

    public long oyaOvpOs(String str, long j10) {
        akPTh9t();
        return this.eszJ2B0a.getHeaderFieldDate(str, j10);
    }

    public long q1ORKN() {
        akPTh9t();
        return this.eszJ2B0a.getDate();
    }

    public String qLLw0g() {
        akPTh9t();
        return this.eszJ2B0a.getContentType();
    }

    public long rJCQt16() {
        akPTh9t();
        return this.eszJ2B0a.getExpiration();
    }

    public int rjljd6i() {
        akPTh9t();
        return this.eszJ2B0a.getContentLength();
    }

    public void rrOpSI(int i10) {
        this.eszJ2B0a.setFixedLengthStreamingMode(i10);
    }

    public String rtsRj(String str) {
        akPTh9t();
        return this.eszJ2B0a.getHeaderField(str);
    }

    public long sMxPLer(String str, long j10) {
        akPTh9t();
        return this.eszJ2B0a.getHeaderFieldLong(str, j10);
    }

    public void sVizei(boolean z10) {
        this.eszJ2B0a.setDoInput(z10);
    }

    public void sgXstV(boolean z10) {
        this.eszJ2B0a.setAllowUserInteraction(z10);
    }

    public String toString() {
        return this.eszJ2B0a.toString();
    }

    public boolean uTIfLNK0() {
        return this.eszJ2B0a.getDefaultUseCaches();
    }

    public boolean uYRSwDm() {
        return this.eszJ2B0a.getDoInput();
    }

    public void wZvYQ(boolean z10) {
        this.eszJ2B0a.setUseCaches(z10);
    }

    public OutputStream wtGiK9b() throws IOException {
        try {
            OutputStream outputStream = this.eszJ2B0a.getOutputStream();
            return outputStream != null ? new AAnYcst(outputStream, this.aXYSYCVY, this.ivfTYNl) : outputStream;
        } catch (IOException e10) {
            this.aXYSYCVY.jAM6dcNA(this.ivfTYNl.eLbhX59K());
            GU39Hcg.zDWsfFRp(this.aXYSYCVY);
            throw e10;
        }
    }

    public void ydGaB1bU(int i10) {
        this.eszJ2B0a.setChunkedStreamingMode(i10);
    }

    public void yiLiUsMh(long j10) {
        this.eszJ2B0a.setIfModifiedSince(j10);
    }

    public boolean yxejkub() {
        return this.eszJ2B0a.getDoOutput();
    }

    public Map z3luKc() {
        return this.eszJ2B0a.getRequestProperties();
    }

    public boolean zDWsfFRp() {
        return this.eszJ2B0a.getAllowUserInteraction();
    }

    public long zPJpxWz() {
        akPTh9t();
        return this.eszJ2B0a.getContentLengthLong();
    }
}
