package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements Runnable {
    public final CountDownLatch gmzPK;
    public final Uri njNibPNp;
    public final Bitmap vo5p9AUA;

    public AAnYcst(ImageManager imageManager, Uri uri, Bitmap bitmap, boolean z10, CountDownLatch countDownLatch) {
        this.njNibPNp = uri;
        this.vo5p9AUA = bitmap;
        this.gmzPK = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f5zilcb.AAnYcst.eszJ2B0a("OnBitmapLoadedRunnable must be executed in the main thread");
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) ImageManager.dUI84(null).remove(this.njNibPNp);
        if (imageReceiver != null) {
            ArrayList arrayList = imageReceiver.vo5p9AUA;
            if (arrayList.size() > 0) {
                android.support.v4.media.MY3jR.eszJ2B0a(arrayList.get(0));
                if (this.vo5p9AUA != null) {
                    ImageManager.eszJ2B0a(null);
                    throw null;
                }
                ImageManager.osx7Pl0E(null).put(this.njNibPNp, Long.valueOf(SystemClock.elapsedRealtime()));
                ImageManager.eszJ2B0a(null);
                ImageManager.eLbhX59K(null);
                throw null;
            }
        }
        this.gmzPK.countDown();
        synchronized (ImageManager.eszJ2B0a) {
            ImageManager.aXYSYCVY.remove(this.njNibPNp);
        }
    }
}
