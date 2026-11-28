package com.google.firebase.perf.network;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p184g0.GU39Hcg;
import p184g0.W7Cnq5;
import p276j0.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfOkHttpClient {
    public static void enqueue(Call call, Callback callback) {
        Timer timer = new Timer();
        call.enqueue(new W7Cnq5(callback, Lx1jI.qLLw0g(), timer, timer.ivfTYNl()));
    }

    public static void eszJ2B0a(Response response, p123e0.W7Cnq5 w7Cnq5, long j10, long j11) throws IOException {
        Request request = response.request();
        if (request == null) {
            return;
        }
        w7Cnq5.oyaOvpOs(request.url().url().toString());
        w7Cnq5.zPJpxWz(request.method());
        if (request.body() != null) {
            long jContentLength = request.body().contentLength();
            if (jContentLength != -1) {
                w7Cnq5.uTIfLNK0(jContentLength);
            }
        }
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            long j12 = responseBodyBody.get$contentLength();
            if (j12 != -1) {
                w7Cnq5.mTWLV(j12);
            }
            MediaType mediaType = responseBodyBody.get$contentType();
            if (mediaType != null) {
                w7Cnq5.yxejkub(mediaType.toString());
            }
        }
        w7Cnq5.qLLw0g(response.code());
        w7Cnq5.uYRSwDm(j10);
        w7Cnq5.jAM6dcNA(j11);
        w7Cnq5.aXYSYCVY();
    }

    public static Response execute(Call call) throws IOException {
        p123e0.W7Cnq5 w7Cnq5ELbhX59K = p123e0.W7Cnq5.eLbhX59K(Lx1jI.qLLw0g());
        Timer timer = new Timer();
        long jIvfTYNl = timer.ivfTYNl();
        try {
            Response responseExecute = call.execute();
            eszJ2B0a(responseExecute, w7Cnq5ELbhX59K, jIvfTYNl, timer.eLbhX59K());
            return responseExecute;
        } catch (IOException e10) {
            Request request = call.request();
            if (request != null) {
                HttpUrl httpUrlUrl = request.url();
                if (httpUrlUrl != null) {
                    w7Cnq5ELbhX59K.oyaOvpOs(httpUrlUrl.url().toString());
                }
                if (request.method() != null) {
                    w7Cnq5ELbhX59K.zPJpxWz(request.method());
                }
            }
            w7Cnq5ELbhX59K.uYRSwDm(jIvfTYNl);
            w7Cnq5ELbhX59K.jAM6dcNA(timer.eLbhX59K());
            GU39Hcg.zDWsfFRp(w7Cnq5ELbhX59K);
            throw e10;
        }
    }
}
