package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements Runnable {
    public final Uri njNibPNp;
    public final ParcelFileDescriptor vo5p9AUA;

    public MY3jR(ImageManager imageManager, Uri uri, ParcelFileDescriptor parcelFileDescriptor) {
        this.njNibPNp = uri;
        this.vo5p9AUA = parcelFileDescriptor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f5zilcb.AAnYcst.aXYSYCVY("LoadBitmapFromDiskRunnable can't be executed in the main thread");
        ParcelFileDescriptor parcelFileDescriptor = this.vo5p9AUA;
        Bitmap bitmapDecodeFileDescriptor = null;
        boolean z10 = false;
        if (parcelFileDescriptor != null) {
            try {
                bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptor.getFileDescriptor());
            } catch (OutOfMemoryError unused) {
                "OOM while loading bitmap for uri: ".concat(String.valueOf(this.njNibPNp));
                z10 = true;
            }
            try {
                this.vo5p9AUA.close();
            } catch (IOException unused2) {
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ImageManager.aXYSYCVY(null).post(new AAnYcst(null, this.njNibPNp, bitmapDecodeFileDescriptor, z10, countDownLatch));
        try {
            countDownLatch.await();
        } catch (InterruptedException unused3) {
            "Latch interrupted while posting ".concat(String.valueOf(this.njNibPNp));
        }
    }
}
