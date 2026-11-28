package xaz9o;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.util.LruCache;
import java.io.IOException;
import zp09c.Db8eU7XV;
import zp09c.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static final LruCache eszJ2B0a = new LruCache(10);

    public static MediaCodec aXYSYCVY(Lx1jI lx1jI) {
        return eszJ2B0a(lx1jI.eszJ2B0a());
    }

    public static MediaCodecInfo eLbhX59K(String str) throws Throwable {
        MediaCodecInfo mediaCodecInfo;
        MediaCodec mediaCodecEszJ2B0a;
        LruCache lruCache = eszJ2B0a;
        synchronized (lruCache) {
            mediaCodecInfo = (MediaCodecInfo) lruCache.get(str);
        }
        if (mediaCodecInfo != null) {
            return mediaCodecInfo;
        }
        try {
            mediaCodecEszJ2B0a = eszJ2B0a(str);
            try {
                MediaCodecInfo codecInfo = mediaCodecEszJ2B0a.getCodecInfo();
                synchronized (lruCache) {
                    lruCache.put(str, codecInfo);
                }
                mediaCodecEszJ2B0a.release();
                return codecInfo;
            } catch (Throwable th2) {
                th = th2;
                if (mediaCodecEszJ2B0a != null) {
                    mediaCodecEszJ2B0a.release();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            mediaCodecEszJ2B0a = null;
        }
    }

    public static MediaCodec eszJ2B0a(String str) throws Db8eU7XV {
        try {
            return MediaCodec.createEncoderByType(str);
        } catch (IOException | IllegalArgumentException e10) {
            throw new Db8eU7XV(e10);
        }
    }
}
