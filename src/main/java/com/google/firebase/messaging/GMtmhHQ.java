package com.google.firebase.messaging;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GMtmhHQ implements Closeable, AutoCloseable {
    public Task gmzPK;
    public final URL njNibPNp;
    public volatile Future vo5p9AUA;

    public GMtmhHQ(URL url) {
        this.njNibPNp = url;
    }

    public static GMtmhHQ dUI84(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new GMtmhHQ(new URL(str));
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    public static /* synthetic */ void eszJ2B0a(GMtmhHQ gMtmhHQ, a4dh7ol.HicDZW hicDZW) {
        gMtmhHQ.getClass();
        try {
            hicDZW.eLbhX59K(gMtmhHQ.ivfTYNl());
        } catch (Exception e10) {
            hicDZW.aXYSYCVY(e10);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.vo5p9AUA.cancel(true);
    }

    public Bitmap ivfTYNl() throws IOException {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            Objects.toString(this.njNibPNp);
        }
        byte[] bArrOsx7Pl0E = osx7Pl0E();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrOsx7Pl0E, 0, bArrOsx7Pl0E.length);
        if (bitmapDecodeByteArray != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Objects.toString(this.njNibPNp);
            }
            return bitmapDecodeByteArray;
        }
        throw new IOException("Failed to decode image: " + this.njNibPNp);
    }

    public Task oZ7qYn() {
        return (Task) f5zilcb.VVpVRy.uTIfLNK0(this.gmzPK);
    }

    public final byte[] osx7Pl0E() throws IOException {
        URLConnection uRLConnectionOpenConnection = this.njNibPNp.openConnection();
        if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        try {
            byte[] bArrZDWsfFRp = AAnYcst.zDWsfFRp(AAnYcst.aXYSYCVY(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                int length = bArrZDWsfFRp.length;
                Objects.toString(this.njNibPNp);
            }
            if (bArrZDWsfFRp.length <= 1048576) {
                return bArrZDWsfFRp;
            }
            throw new IOException("Image exceeds max size of 1048576");
        } catch (Throwable th2) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public void rjljd6i(ExecutorService executorService) {
        final a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.vo5p9AUA = executorService.submit(new Runnable() { // from class: com.google.firebase.messaging.ItX6BnZf
            @Override // java.lang.Runnable
            public final void run() {
                GMtmhHQ.eszJ2B0a(this.njNibPNp, hicDZW);
            }
        });
        this.gmzPK = hicDZW.eszJ2B0a();
    }
}
