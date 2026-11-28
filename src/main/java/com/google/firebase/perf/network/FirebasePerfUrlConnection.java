package com.google.firebase.perf.network;

import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.util.VVpVRy;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import p123e0.W7Cnq5;
import p184g0.GU39Hcg;
import p184g0.LNd998w;
import p184g0.RFQ3AA8;
import p276j0.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfUrlConnection {
    public static Object aXYSYCVY(VVpVRy vVpVRy, Class[] clsArr, Lx1jI lx1jI, Timer timer) throws IOException {
        timer.dUI84();
        long jIvfTYNl = timer.ivfTYNl();
        W7Cnq5 w7Cnq5ELbhX59K = W7Cnq5.eLbhX59K(lx1jI);
        try {
            URLConnection uRLConnectionEszJ2B0a = vVpVRy.eszJ2B0a();
            if (uRLConnectionEszJ2B0a instanceof HttpsURLConnection) {
                return new LNd998w((HttpsURLConnection) uRLConnectionEszJ2B0a, timer, w7Cnq5ELbhX59K).getContent(clsArr);
            }
            return uRLConnectionEszJ2B0a instanceof HttpURLConnection ? new RFQ3AA8((HttpURLConnection) uRLConnectionEszJ2B0a, timer, w7Cnq5ELbhX59K).getContent(clsArr) : uRLConnectionEszJ2B0a.getContent(clsArr);
        } catch (IOException e10) {
            w7Cnq5ELbhX59K.uYRSwDm(jIvfTYNl);
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            w7Cnq5ELbhX59K.oyaOvpOs(vVpVRy.toString());
            GU39Hcg.zDWsfFRp(w7Cnq5ELbhX59K);
            throw e10;
        }
    }

    public static InputStream eLbhX59K(VVpVRy vVpVRy, Lx1jI lx1jI, Timer timer) throws IOException {
        if (!Lx1jI.qLLw0g().n84TFkA9()) {
            return vVpVRy.eszJ2B0a().getInputStream();
        }
        timer.dUI84();
        long jIvfTYNl = timer.ivfTYNl();
        W7Cnq5 w7Cnq5ELbhX59K = W7Cnq5.eLbhX59K(lx1jI);
        try {
            URLConnection uRLConnectionEszJ2B0a = vVpVRy.eszJ2B0a();
            if (uRLConnectionEszJ2B0a instanceof HttpsURLConnection) {
                return new LNd998w((HttpsURLConnection) uRLConnectionEszJ2B0a, timer, w7Cnq5ELbhX59K).getInputStream();
            }
            return uRLConnectionEszJ2B0a instanceof HttpURLConnection ? new RFQ3AA8((HttpURLConnection) uRLConnectionEszJ2B0a, timer, w7Cnq5ELbhX59K).getInputStream() : uRLConnectionEszJ2B0a.getInputStream();
        } catch (IOException e10) {
            w7Cnq5ELbhX59K.uYRSwDm(jIvfTYNl);
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            w7Cnq5ELbhX59K.oyaOvpOs(vVpVRy.toString());
            GU39Hcg.zDWsfFRp(w7Cnq5ELbhX59K);
            throw e10;
        }
    }

    public static Object eszJ2B0a(VVpVRy vVpVRy, Lx1jI lx1jI, Timer timer) throws IOException {
        timer.dUI84();
        long jIvfTYNl = timer.ivfTYNl();
        W7Cnq5 w7Cnq5ELbhX59K = W7Cnq5.eLbhX59K(lx1jI);
        try {
            URLConnection uRLConnectionEszJ2B0a = vVpVRy.eszJ2B0a();
            if (uRLConnectionEszJ2B0a instanceof HttpsURLConnection) {
                return new LNd998w((HttpsURLConnection) uRLConnectionEszJ2B0a, timer, w7Cnq5ELbhX59K).getContent();
            }
            return uRLConnectionEszJ2B0a instanceof HttpURLConnection ? new RFQ3AA8((HttpURLConnection) uRLConnectionEszJ2B0a, timer, w7Cnq5ELbhX59K).getContent() : uRLConnectionEszJ2B0a.getContent();
        } catch (IOException e10) {
            w7Cnq5ELbhX59K.uYRSwDm(jIvfTYNl);
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            w7Cnq5ELbhX59K.oyaOvpOs(vVpVRy.toString());
            GU39Hcg.zDWsfFRp(w7Cnq5ELbhX59K);
            throw e10;
        }
    }

    public static Object getContent(URL url) throws IOException {
        return eszJ2B0a(new VVpVRy(url), Lx1jI.qLLw0g(), new Timer());
    }

    public static Object instrument(Object obj) throws IOException {
        if (obj instanceof HttpsURLConnection) {
            return new LNd998w((HttpsURLConnection) obj, new Timer(), W7Cnq5.eLbhX59K(Lx1jI.qLLw0g()));
        }
        return obj instanceof HttpURLConnection ? new RFQ3AA8((HttpURLConnection) obj, new Timer(), W7Cnq5.eLbhX59K(Lx1jI.qLLw0g())) : obj;
    }

    public static InputStream openStream(URL url) throws IOException {
        return eLbhX59K(new VVpVRy(url), Lx1jI.qLLw0g(), new Timer());
    }

    public static Object getContent(URL url, Class[] clsArr) throws IOException {
        return aXYSYCVY(new VVpVRy(url), clsArr, Lx1jI.qLLw0g(), new Timer());
    }
}
