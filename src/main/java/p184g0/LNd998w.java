package p184g0;

import com.google.firebase.perf.util.Timer;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.security.Permission;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import p123e0.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends HttpsURLConnection {
    public final HttpsURLConnection aXYSYCVY;
    public final N1vNRFSd eszJ2B0a;

    public LNd998w(HttpsURLConnection httpsURLConnection, Timer timer, W7Cnq5 w7Cnq5) {
        super(httpsURLConnection.getURL());
        this.aXYSYCVY = httpsURLConnection;
        this.eszJ2B0a = new N1vNRFSd(httpsURLConnection, timer, w7Cnq5);
    }

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        this.eszJ2B0a.eszJ2B0a(str, str2);
    }

    @Override // java.net.URLConnection
    public void connect() {
        this.eszJ2B0a.aXYSYCVY();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        this.eszJ2B0a.eLbhX59K();
    }

    public boolean equals(Object obj) {
        return this.eszJ2B0a.equals(obj);
    }

    @Override // java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.eszJ2B0a.zDWsfFRp();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public String getCipherSuite() {
        return this.aXYSYCVY.getCipherSuite();
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.eszJ2B0a.ivfTYNl();
    }

    @Override // java.net.URLConnection
    public Object getContent() {
        return this.eszJ2B0a.osx7Pl0E();
    }

    @Override // java.net.URLConnection
    public String getContentEncoding() {
        return this.eszJ2B0a.oZ7qYn();
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        return this.eszJ2B0a.rjljd6i();
    }

    @Override // java.net.URLConnection
    public long getContentLengthLong() {
        return this.eszJ2B0a.zPJpxWz();
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        return this.eszJ2B0a.qLLw0g();
    }

    @Override // java.net.URLConnection
    public long getDate() {
        return this.eszJ2B0a.q1ORKN();
    }

    @Override // java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.eszJ2B0a.uTIfLNK0();
    }

    @Override // java.net.URLConnection
    public boolean getDoInput() {
        return this.eszJ2B0a.uYRSwDm();
    }

    @Override // java.net.URLConnection
    public boolean getDoOutput() {
        return this.eszJ2B0a.yxejkub();
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        return this.eszJ2B0a.mTWLV();
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        return this.eszJ2B0a.rJCQt16();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i10) {
        return this.eszJ2B0a.jAM6dcNA(i10);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public long getHeaderFieldDate(String str, long j10) {
        return this.eszJ2B0a.oyaOvpOs(str, j10);
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i10) {
        return this.eszJ2B0a.n84TFkA9(str, i10);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i10) {
        return this.eszJ2B0a.bsO5Vo(i10);
    }

    @Override // java.net.URLConnection
    public long getHeaderFieldLong(String str, long j10) {
        return this.eszJ2B0a.sMxPLer(str, j10);
    }

    @Override // java.net.URLConnection
    public Map getHeaderFields() {
        return this.eszJ2B0a.c1pvtY();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public HostnameVerifier getHostnameVerifier() {
        return this.aXYSYCVY.getHostnameVerifier();
    }

    @Override // java.net.URLConnection
    public long getIfModifiedSince() {
        return this.eszJ2B0a.eImdmIyv();
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() {
        return this.eszJ2B0a.mK94T();
    }

    @Override // java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.eszJ2B0a.eTQUrp();
    }

    @Override // java.net.URLConnection
    public long getLastModified() {
        return this.eszJ2B0a.nyeBEo();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Certificate[] getLocalCertificates() {
        return this.aXYSYCVY.getLocalCertificates();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Principal getLocalPrincipal() {
        return this.aXYSYCVY.getLocalPrincipal();
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() {
        return this.eszJ2B0a.wtGiK9b();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Principal getPeerPrincipal() {
        return this.aXYSYCVY.getPeerPrincipal();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() {
        return this.eszJ2B0a.jdF33N();
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.eszJ2B0a.gA0EO();
    }

    @Override // java.net.HttpURLConnection
    public String getRequestMethod() {
        return this.eszJ2B0a.fk0tr();
    }

    @Override // java.net.URLConnection
    public Map getRequestProperties() {
        return this.eszJ2B0a.z3luKc();
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.eszJ2B0a.egsKh(str);
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() {
        return this.eszJ2B0a.ceTXybVl();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() {
        return this.eszJ2B0a.d3penA();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public SSLSocketFactory getSSLSocketFactory() {
        return this.aXYSYCVY.getSSLSocketFactory();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Certificate[] getServerCertificates() {
        return this.aXYSYCVY.getServerCertificates();
    }

    @Override // java.net.URLConnection
    public URL getURL() {
        return this.eszJ2B0a.f4bPf();
    }

    @Override // java.net.URLConnection
    public boolean getUseCaches() {
        return this.eszJ2B0a.myMyVU();
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    @Override // java.net.URLConnection
    public void setAllowUserInteraction(boolean z10) {
        this.eszJ2B0a.sgXstV(z10);
    }

    @Override // java.net.HttpURLConnection
    public void setChunkedStreamingMode(int i10) {
        this.eszJ2B0a.ydGaB1bU(i10);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i10) {
        this.eszJ2B0a.aNB31q(i10);
    }

    @Override // java.net.URLConnection
    public void setDefaultUseCaches(boolean z10) {
        this.eszJ2B0a.fIz14cTt(z10);
    }

    @Override // java.net.URLConnection
    public void setDoInput(boolean z10) {
        this.eszJ2B0a.sVizei(z10);
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean z10) {
        this.eszJ2B0a.m7KrVcu(z10);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i10) {
        this.eszJ2B0a.rrOpSI(i10);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.aXYSYCVY.setHostnameVerifier(hostnameVerifier);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j10) {
        this.eszJ2B0a.yiLiUsMh(j10);
    }

    @Override // java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z10) {
        this.eszJ2B0a.gOqrBax(z10);
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i10) {
        this.eszJ2B0a.bzHsCEa(i10);
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) {
        this.eszJ2B0a.jNLC3lHE(str);
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        this.eszJ2B0a.kOOHmYh(str, str2);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.aXYSYCVY.setSSLSocketFactory(sSLSocketFactory);
    }

    @Override // java.net.URLConnection
    public void setUseCaches(boolean z10) {
        this.eszJ2B0a.wZvYQ(z10);
    }

    @Override // java.net.URLConnection
    public String toString() {
        return this.eszJ2B0a.toString();
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return this.eszJ2B0a.oqgjooY();
    }

    @Override // java.net.URLConnection
    public Object getContent(Class[] clsArr) {
        return this.eszJ2B0a.dUI84(clsArr);
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        return this.eszJ2B0a.rtsRj(str);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(long j10) {
        this.eszJ2B0a.hOK23P5(j10);
    }
}
