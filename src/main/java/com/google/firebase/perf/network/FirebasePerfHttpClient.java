package com.google.firebase.perf.network;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;
import p123e0.W7Cnq5;
import p184g0.GU39Hcg;
import p184g0.XbU7b;
import p276j0.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class FirebasePerfHttpClient {
    public static Object aXYSYCVY(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler responseHandler, HttpContext httpContext, Timer timer, Lx1jI lx1jI) throws IOException {
        W7Cnq5 w7Cnq5ELbhX59K = W7Cnq5.eLbhX59K(lx1jI);
        try {
            w7Cnq5ELbhX59K.oyaOvpOs(httpHost.toURI() + httpRequest.getRequestLine().getUri()).zPJpxWz(httpRequest.getRequestLine().getMethod());
            Long lEszJ2B0a = GU39Hcg.eszJ2B0a(httpRequest);
            if (lEszJ2B0a != null) {
                w7Cnq5ELbhX59K.uTIfLNK0(lEszJ2B0a.longValue());
            }
            timer.dUI84();
            w7Cnq5ELbhX59K.uYRSwDm(timer.ivfTYNl());
            return httpClient.execute(httpHost, httpRequest, new XbU7b(responseHandler, timer, w7Cnq5ELbhX59K), httpContext);
        } catch (IOException e10) {
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            GU39Hcg.zDWsfFRp(w7Cnq5ELbhX59K);
            throw e10;
        }
    }

    public static HttpResponse dUI84(HttpClient httpClient, HttpUriRequest httpUriRequest, Timer timer, Lx1jI lx1jI) throws IOException {
        W7Cnq5 w7Cnq5ELbhX59K = W7Cnq5.eLbhX59K(lx1jI);
        try {
            w7Cnq5ELbhX59K.oyaOvpOs(httpUriRequest.getURI().toString()).zPJpxWz(httpUriRequest.getMethod());
            Long lEszJ2B0a = GU39Hcg.eszJ2B0a(httpUriRequest);
            if (lEszJ2B0a != null) {
                w7Cnq5ELbhX59K.uTIfLNK0(lEszJ2B0a.longValue());
            }
            timer.dUI84();
            w7Cnq5ELbhX59K.uYRSwDm(timer.ivfTYNl());
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest);
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            w7Cnq5ELbhX59K.qLLw0g(httpResponseExecute.getStatusLine().getStatusCode());
            Long lEszJ2B0a2 = GU39Hcg.eszJ2B0a(httpResponseExecute);
            if (lEszJ2B0a2 != null) {
                w7Cnq5ELbhX59K.mTWLV(lEszJ2B0a2.longValue());
            }
            String strAXYSYCVY = GU39Hcg.aXYSYCVY(httpResponseExecute);
            if (strAXYSYCVY != null) {
                w7Cnq5ELbhX59K.yxejkub(strAXYSYCVY);
            }
            w7Cnq5ELbhX59K.aXYSYCVY();
            return httpResponseExecute;
        } catch (IOException e10) {
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            GU39Hcg.zDWsfFRp(w7Cnq5ELbhX59K);
            throw e10;
        }
    }

    public static Object eLbhX59K(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler responseHandler, Timer timer, Lx1jI lx1jI) throws IOException {
        W7Cnq5 w7Cnq5ELbhX59K = W7Cnq5.eLbhX59K(lx1jI);
        try {
            w7Cnq5ELbhX59K.oyaOvpOs(httpUriRequest.getURI().toString()).zPJpxWz(httpUriRequest.getMethod());
            Long lEszJ2B0a = GU39Hcg.eszJ2B0a(httpUriRequest);
            if (lEszJ2B0a != null) {
                w7Cnq5ELbhX59K.uTIfLNK0(lEszJ2B0a.longValue());
            }
            timer.dUI84();
            w7Cnq5ELbhX59K.uYRSwDm(timer.ivfTYNl());
            return httpClient.execute(httpUriRequest, new XbU7b(responseHandler, timer, w7Cnq5ELbhX59K));
        } catch (IOException e10) {
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            GU39Hcg.zDWsfFRp(w7Cnq5ELbhX59K);
            throw e10;
        }
    }

    public static Object eszJ2B0a(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler responseHandler, Timer timer, Lx1jI lx1jI) throws IOException {
        W7Cnq5 w7Cnq5ELbhX59K = W7Cnq5.eLbhX59K(lx1jI);
        try {
            w7Cnq5ELbhX59K.oyaOvpOs(httpHost.toURI() + httpRequest.getRequestLine().getUri()).zPJpxWz(httpRequest.getRequestLine().getMethod());
            Long lEszJ2B0a = GU39Hcg.eszJ2B0a(httpRequest);
            if (lEszJ2B0a != null) {
                w7Cnq5ELbhX59K.uTIfLNK0(lEszJ2B0a.longValue());
            }
            timer.dUI84();
            w7Cnq5ELbhX59K.uYRSwDm(timer.ivfTYNl());
            return httpClient.execute(httpHost, httpRequest, new XbU7b(responseHandler, timer, w7Cnq5ELbhX59K));
        } catch (IOException e10) {
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            GU39Hcg.zDWsfFRp(w7Cnq5ELbhX59K);
            throw e10;
        }
    }

    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest) throws IOException {
        return dUI84(httpClient, httpUriRequest, new Timer(), Lx1jI.qLLw0g());
    }

    public static HttpResponse ivfTYNl(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, Timer timer, Lx1jI lx1jI) throws IOException {
        W7Cnq5 w7Cnq5ELbhX59K = W7Cnq5.eLbhX59K(lx1jI);
        try {
            w7Cnq5ELbhX59K.oyaOvpOs(httpHost.toURI() + httpRequest.getRequestLine().getUri()).zPJpxWz(httpRequest.getRequestLine().getMethod());
            Long lEszJ2B0a = GU39Hcg.eszJ2B0a(httpRequest);
            if (lEszJ2B0a != null) {
                w7Cnq5ELbhX59K.uTIfLNK0(lEszJ2B0a.longValue());
            }
            timer.dUI84();
            w7Cnq5ELbhX59K.uYRSwDm(timer.ivfTYNl());
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest);
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            w7Cnq5ELbhX59K.qLLw0g(httpResponseExecute.getStatusLine().getStatusCode());
            Long lEszJ2B0a2 = GU39Hcg.eszJ2B0a(httpResponseExecute);
            if (lEszJ2B0a2 != null) {
                w7Cnq5ELbhX59K.mTWLV(lEszJ2B0a2.longValue());
            }
            String strAXYSYCVY = GU39Hcg.aXYSYCVY(httpResponseExecute);
            if (strAXYSYCVY != null) {
                w7Cnq5ELbhX59K.yxejkub(strAXYSYCVY);
            }
            w7Cnq5ELbhX59K.aXYSYCVY();
            return httpResponseExecute;
        } catch (IOException e10) {
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            GU39Hcg.zDWsfFRp(w7Cnq5ELbhX59K);
            throw e10;
        }
    }

    public static HttpResponse oZ7qYn(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext, Timer timer, Lx1jI lx1jI) throws IOException {
        W7Cnq5 w7Cnq5ELbhX59K = W7Cnq5.eLbhX59K(lx1jI);
        try {
            w7Cnq5ELbhX59K.oyaOvpOs(httpUriRequest.getURI().toString()).zPJpxWz(httpUriRequest.getMethod());
            Long lEszJ2B0a = GU39Hcg.eszJ2B0a(httpUriRequest);
            if (lEszJ2B0a != null) {
                w7Cnq5ELbhX59K.uTIfLNK0(lEszJ2B0a.longValue());
            }
            timer.dUI84();
            w7Cnq5ELbhX59K.uYRSwDm(timer.ivfTYNl());
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest, httpContext);
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            w7Cnq5ELbhX59K.qLLw0g(httpResponseExecute.getStatusLine().getStatusCode());
            Long lEszJ2B0a2 = GU39Hcg.eszJ2B0a(httpResponseExecute);
            if (lEszJ2B0a2 != null) {
                w7Cnq5ELbhX59K.mTWLV(lEszJ2B0a2.longValue());
            }
            String strAXYSYCVY = GU39Hcg.aXYSYCVY(httpResponseExecute);
            if (strAXYSYCVY != null) {
                w7Cnq5ELbhX59K.yxejkub(strAXYSYCVY);
            }
            w7Cnq5ELbhX59K.aXYSYCVY();
            return httpResponseExecute;
        } catch (IOException e10) {
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            GU39Hcg.zDWsfFRp(w7Cnq5ELbhX59K);
            throw e10;
        }
    }

    public static HttpResponse osx7Pl0E(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext, Timer timer, Lx1jI lx1jI) throws IOException {
        W7Cnq5 w7Cnq5ELbhX59K = W7Cnq5.eLbhX59K(lx1jI);
        try {
            w7Cnq5ELbhX59K.oyaOvpOs(httpHost.toURI() + httpRequest.getRequestLine().getUri()).zPJpxWz(httpRequest.getRequestLine().getMethod());
            Long lEszJ2B0a = GU39Hcg.eszJ2B0a(httpRequest);
            if (lEszJ2B0a != null) {
                w7Cnq5ELbhX59K.uTIfLNK0(lEszJ2B0a.longValue());
            }
            timer.dUI84();
            w7Cnq5ELbhX59K.uYRSwDm(timer.ivfTYNl());
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest, httpContext);
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            w7Cnq5ELbhX59K.qLLw0g(httpResponseExecute.getStatusLine().getStatusCode());
            Long lEszJ2B0a2 = GU39Hcg.eszJ2B0a(httpResponseExecute);
            if (lEszJ2B0a2 != null) {
                w7Cnq5ELbhX59K.mTWLV(lEszJ2B0a2.longValue());
            }
            String strAXYSYCVY = GU39Hcg.aXYSYCVY(httpResponseExecute);
            if (strAXYSYCVY != null) {
                w7Cnq5ELbhX59K.yxejkub(strAXYSYCVY);
            }
            w7Cnq5ELbhX59K.aXYSYCVY();
            return httpResponseExecute;
        } catch (IOException e10) {
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            GU39Hcg.zDWsfFRp(w7Cnq5ELbhX59K);
            throw e10;
        }
    }

    public static Object zDWsfFRp(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler responseHandler, HttpContext httpContext, Timer timer, Lx1jI lx1jI) throws IOException {
        W7Cnq5 w7Cnq5ELbhX59K = W7Cnq5.eLbhX59K(lx1jI);
        try {
            w7Cnq5ELbhX59K.oyaOvpOs(httpUriRequest.getURI().toString()).zPJpxWz(httpUriRequest.getMethod());
            Long lEszJ2B0a = GU39Hcg.eszJ2B0a(httpUriRequest);
            if (lEszJ2B0a != null) {
                w7Cnq5ELbhX59K.uTIfLNK0(lEszJ2B0a.longValue());
            }
            timer.dUI84();
            w7Cnq5ELbhX59K.uYRSwDm(timer.ivfTYNl());
            return httpClient.execute(httpUriRequest, new XbU7b(responseHandler, timer, w7Cnq5ELbhX59K), httpContext);
        } catch (IOException e10) {
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            GU39Hcg.zDWsfFRp(w7Cnq5ELbhX59K);
            throw e10;
        }
    }

    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext) throws IOException {
        return oZ7qYn(httpClient, httpUriRequest, httpContext, new Timer(), Lx1jI.qLLw0g());
    }

    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler) throws IOException {
        return (T) eLbhX59K(httpClient, httpUriRequest, responseHandler, new Timer(), Lx1jI.qLLw0g());
    }

    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) zDWsfFRp(httpClient, httpUriRequest, responseHandler, httpContext, new Timer(), Lx1jI.qLLw0g());
    }

    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        return ivfTYNl(httpClient, httpHost, httpRequest, new Timer(), Lx1jI.qLLw0g());
    }

    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws IOException {
        return osx7Pl0E(httpClient, httpHost, httpRequest, httpContext, new Timer(), Lx1jI.qLLw0g());
    }

    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        return (T) eszJ2B0a(httpClient, httpHost, httpRequest, responseHandler, new Timer(), Lx1jI.qLLw0g());
    }

    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) aXYSYCVY(httpClient, httpHost, httpRequest, responseHandler, httpContext, new Timer(), Lx1jI.qLLw0g());
    }
}
