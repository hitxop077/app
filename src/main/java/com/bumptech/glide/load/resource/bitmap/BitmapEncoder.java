package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.util.Log;
import d14g6x.Jg4Z0Io9;
import hw7y7j.AAnYcst;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import wjvz9nzo.W7Cnq5;
import wtq3v5k.Bv3FS;
import wtq3v5k.GU39Hcg;
import wtq3v5k.HicDZW;
import wtq3v5k.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class BitmapEncoder implements Bv3FS {
    private static final String TAG = "BitmapEncoder";
    private final AAnYcst arrayPool;
    public static final GU39Hcg COMPRESSION_QUALITY = GU39Hcg.osx7Pl0E("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final GU39Hcg COMPRESSION_FORMAT = GU39Hcg.ivfTYNl("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    public BitmapEncoder(AAnYcst aAnYcst) {
        this.arrayPool = aAnYcst;
    }

    private Bitmap.CompressFormat getFormat(Bitmap bitmap, HicDZW hicDZW) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) hicDZW.eLbhX59K(COMPRESSION_FORMAT);
        if (compressFormat != null) {
            return compressFormat;
        }
        return bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // wtq3v5k.Bv3FS
    public RFQ3AA8 getEncodeStrategy(HicDZW hicDZW) {
        return RFQ3AA8.TRANSFORMED;
    }

    @Override // wtq3v5k.LNd998w
    public boolean encode(Jg4Z0Io9 jg4Z0Io9, File file, HicDZW hicDZW) {
        boolean z10;
        Bitmap bitmap = (Bitmap) jg4Z0Io9.get();
        Bitmap.CompressFormat format = getFormat(bitmap, hicDZW);
        ujcld.AAnYcst.zDWsfFRp("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), format);
        try {
            long jAXYSYCVY = W7Cnq5.aXYSYCVY();
            int iIntValue = ((Integer) hicDZW.eLbhX59K(COMPRESSION_QUALITY)).intValue();
            OutputStream rfq3aa8 = null;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        rfq3aa8 = this.arrayPool != null ? new com.bumptech.glide.load.data.RFQ3AA8(fileOutputStream, this.arrayPool) : fileOutputStream;
                        bitmap.compress(format, iIntValue, rfq3aa8);
                        rfq3aa8.close();
                        try {
                            rfq3aa8.close();
                        } catch (IOException unused) {
                        }
                        z10 = true;
                    } catch (IOException unused2) {
                        rfq3aa8 = fileOutputStream;
                        Log.isLoggable(TAG, 3);
                        if (rfq3aa8 != null) {
                            try {
                                rfq3aa8.close();
                            } catch (IOException unused3) {
                            }
                        }
                        z10 = false;
                    } catch (Throwable th2) {
                        th = th2;
                        rfq3aa8 = fileOutputStream;
                        if (rfq3aa8 != null) {
                            try {
                                rfq3aa8.close();
                            } catch (IOException unused4) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException unused5) {
            }
            if (Log.isLoggable(TAG, 2)) {
                Objects.toString(format);
                wjvz9nzo.Bv3FS.rjljd6i(bitmap);
                W7Cnq5.eszJ2B0a(jAXYSYCVY);
                Objects.toString(hicDZW.eLbhX59K(COMPRESSION_FORMAT));
                bitmap.hasAlpha();
            }
            ujcld.AAnYcst.ivfTYNl();
            return z10;
        } catch (Throwable th4) {
            ujcld.AAnYcst.ivfTYNl();
            throw th4;
        }
    }

    @Deprecated
    public BitmapEncoder() {
        this.arrayPool = null;
    }
}
