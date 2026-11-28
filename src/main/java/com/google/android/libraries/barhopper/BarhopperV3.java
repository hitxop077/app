package com.google.android.libraries.barhopper;

import N0.MY3jR;
import android.graphics.Bitmap;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.IvVqPzQ;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.MHwrO;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class BarhopperV3 implements Closeable, AutoCloseable {
    public long njNibPNp;

    public BarhopperV3() {
        System.loadLibrary("barhopper_v3");
    }

    private native void closeNative(long j10);

    private native long createNativeWithClientOptions(byte[] bArr);

    public static MY3jR oZ7qYn(byte[] bArr) {
        bArr.getClass();
        try {
            return MY3jR.ceTXybVl(bArr, IvVqPzQ.eszJ2B0a());
        } catch (MHwrO e10) {
            throw new IllegalStateException("Received unexpected BarhopperResponse buffer: {0}", e10);
        }
    }

    private native byte[] recognizeBitmapNative(long j10, Bitmap bitmap, RecognitionOptions recognitionOptions);

    private native byte[] recognizeBufferNative(long j10, int i10, int i11, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions);

    private native byte[] recognizeNative(long j10, int i10, int i11, byte[] bArr, RecognitionOptions recognitionOptions);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j10 = this.njNibPNp;
        if (j10 != 0) {
            closeNative(j10);
            this.njNibPNp = 0L;
        }
    }

    public MY3jR dUI84(Bitmap bitmap, RecognitionOptions recognitionOptions) {
        if (this.njNibPNp == 0) {
            throw new IllegalStateException("Native pointer does not exist.");
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            "Input bitmap config is not ARGB_8888. Converting it to ARGB_8888 from ".concat(String.valueOf(bitmap.getConfig()));
            bitmap = bitmap.copy(config2, bitmap.isMutable());
        }
        return oZ7qYn(recognizeBitmapNative(this.njNibPNp, bitmap, recognitionOptions));
    }

    public void eszJ2B0a(y2p8z.MY3jR mY3jR) {
        if (this.njNibPNp != 0) {
            return;
        }
        long jCreateNativeWithClientOptions = createNativeWithClientOptions(mY3jR.ivfTYNl());
        this.njNibPNp = jCreateNativeWithClientOptions;
        if (jCreateNativeWithClientOptions == 0) {
            throw new IllegalArgumentException("Failed to create native pointer with client options.");
        }
    }

    public MY3jR ivfTYNl(int i10, int i11, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions) {
        long j10 = this.njNibPNp;
        if (j10 != 0) {
            return oZ7qYn(recognizeBufferNative(j10, i10, i11, byteBuffer, recognitionOptions));
        }
        throw new IllegalStateException("Native pointer does not exist.");
    }

    public MY3jR osx7Pl0E(int i10, int i11, byte[] bArr, RecognitionOptions recognitionOptions) {
        long j10 = this.njNibPNp;
        if (j10 != 0) {
            return oZ7qYn(recognizeNative(j10, i10, i11, bArr, recognitionOptions));
        }
        throw new IllegalStateException("Native pointer does not exist.");
    }
}
