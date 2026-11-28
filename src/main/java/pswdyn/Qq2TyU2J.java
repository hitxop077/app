package pswdyn;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Qq2TyU2J implements wtq3v5k.Lx1jI {
    public final hw7y7j.LNd998w aXYSYCVY;
    public final XbU7b eLbhX59K;
    public final N1vNRFSd eszJ2B0a;
    public static final wtq3v5k.GU39Hcg zDWsfFRp = wtq3v5k.GU39Hcg.eszJ2B0a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new MY3jR());
    public static final wtq3v5k.GU39Hcg ivfTYNl = wtq3v5k.GU39Hcg.eszJ2B0a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new AAnYcst());
    public static final XbU7b osx7Pl0E = new XbU7b();
    public static final List dUI84 = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements wtq3v5k.GU39Hcg.AAnYcst {
        public final ByteBuffer eszJ2B0a = ByteBuffer.allocate(4);

        @Override // wtq3v5k.GU39Hcg.AAnYcst
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.eszJ2B0a) {
                this.eszJ2B0a.position(0);
                messageDigest.update(this.eszJ2B0a.putInt(num.intValue()).array());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class GU39Hcg extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        public GU39Hcg() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements wtq3v5k.GU39Hcg.AAnYcst {
        public final ByteBuffer eszJ2B0a = ByteBuffer.allocate(8);

        @Override // wtq3v5k.GU39Hcg.AAnYcst
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(byte[] bArr, Long l10, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.eszJ2B0a) {
                this.eszJ2B0a.position(0);
                messageDigest.update(this.eszJ2B0a.putLong(l10.longValue()).array());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface N1vNRFSd {
        void aXYSYCVY(MediaMetadataRetriever mediaMetadataRetriever, Object obj);

        void eszJ2B0a(MediaExtractor mediaExtractor, Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements N1vNRFSd {
        public RFQ3AA8() {
        }

        @Override // pswdyn.Qq2TyU2J.N1vNRFSd
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(MediaExtractor mediaExtractor, AssetFileDescriptor assetFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        @Override // pswdyn.Qq2TyU2J.N1vNRFSd
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        public /* synthetic */ RFQ3AA8(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements N1vNRFSd {
        @Override // pswdyn.Qq2TyU2J.N1vNRFSd
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(MediaExtractor mediaExtractor, ParcelFileDescriptor parcelFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }

        @Override // pswdyn.Qq2TyU2J.N1vNRFSd
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b {
        public MediaMetadataRetriever eszJ2B0a() {
            return new MediaMetadataRetriever();
        }
    }

    public Qq2TyU2J(hw7y7j.LNd998w lNd998w, N1vNRFSd n1vNRFSd) {
        this(lNd998w, n1vNRFSd, osx7Pl0E);
    }

    public static Bitmap dUI84(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10) {
        return mediaMetadataRetriever.getFrameAtTime(j10, i10);
    }

    public static wtq3v5k.Lx1jI eLbhX59K(hw7y7j.LNd998w lNd998w) {
        return new Qq2TyU2J(lNd998w, new RFQ3AA8(null));
    }

    public static Bitmap ivfTYNl(MediaMetadataRetriever mediaMetadataRetriever, Bitmap bitmap) {
        if (zPJpxWz()) {
            try {
                if (rjljd6i(mediaMetadataRetriever)) {
                    if (Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) != 180) {
                        return bitmap;
                    }
                    Log.isLoggable("VideoDecoder", 3);
                    Matrix matrix = new Matrix();
                    matrix.postRotate(180.0f, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                    return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                }
            } catch (NumberFormatException unused) {
                Log.isLoggable("VideoDecoder", 3);
                return bitmap;
            }
        }
        return bitmap;
    }

    public static Bitmap oZ7qYn(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, int i11, int i12, VVpVRy vVpVRy) {
        try {
            int i13 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i14 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i15 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i15 == 90 || i15 == 270) {
                i14 = i13;
                i13 = i14;
            }
            float fAXYSYCVY = vVpVRy.aXYSYCVY(i13, i14, i11, i12);
            return mediaMetadataRetriever.getScaledFrameAtTime(j10, i10, Math.round(i13 * fAXYSYCVY), Math.round(fAXYSYCVY * i14));
        } catch (Throwable unused) {
            Log.isLoggable("VideoDecoder", 3);
            return null;
        }
    }

    public static boolean qLLw0g() {
        Iterator it2 = dUI84.iterator();
        while (it2.hasNext()) {
            if (Build.ID.startsWith((String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean rjljd6i(MediaMetadataRetriever mediaMetadataRetriever) {
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
        int i10 = Integer.parseInt(strExtractMetadata);
        return (i10 == 7 || i10 == 6) && Integer.parseInt(strExtractMetadata2) == 6;
    }

    public static wtq3v5k.Lx1jI uTIfLNK0(hw7y7j.LNd998w lNd998w) {
        return new Qq2TyU2J(lNd998w, new W7Cnq5());
    }

    public static wtq3v5k.Lx1jI zDWsfFRp(hw7y7j.LNd998w lNd998w) {
        return new Qq2TyU2J(lNd998w, new LNd998w());
    }

    public static boolean zPJpxWz() {
        if (Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            return qLLw0g();
        }
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 30 && i10 < 33;
    }

    @Override // wtq3v5k.Lx1jI
    public d14g6x.Jg4Z0Io9 aXYSYCVY(Object obj, int i10, int i11, wtq3v5k.HicDZW hicDZW) throws Exception {
        long jLongValue = ((Long) hicDZW.eLbhX59K(zDWsfFRp)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) hicDZW.eLbhX59K(ivfTYNl);
        if (num == null) {
            num = 2;
        }
        VVpVRy vVpVRy = (VVpVRy) hicDZW.eLbhX59K(VVpVRy.oZ7qYn);
        if (vVpVRy == null) {
            vVpVRy = VVpVRy.dUI84;
        }
        VVpVRy vVpVRy2 = vVpVRy;
        MediaMetadataRetriever mediaMetadataRetrieverEszJ2B0a = this.eLbhX59K.eszJ2B0a();
        try {
            this.eszJ2B0a.aXYSYCVY(mediaMetadataRetrieverEszJ2B0a, obj);
            try {
                Bitmap bitmapOsx7Pl0E = osx7Pl0E(obj, mediaMetadataRetrieverEszJ2B0a, jLongValue, num.intValue(), i10, i11, vVpVRy2);
                if (Build.VERSION.SDK_INT >= 29) {
                    n0wir8t.U080F.eszJ2B0a(mediaMetadataRetrieverEszJ2B0a);
                } else {
                    mediaMetadataRetrieverEszJ2B0a.release();
                }
                return pswdyn.LNd998w.ivfTYNl(bitmapOsx7Pl0E, this.aXYSYCVY);
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                if (Build.VERSION.SDK_INT >= 29) {
                    n0wir8t.U080F.eszJ2B0a(mediaMetadataRetrieverEszJ2B0a);
                    throw th3;
                }
                mediaMetadataRetrieverEszJ2B0a.release();
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // wtq3v5k.Lx1jI
    public boolean eszJ2B0a(Object obj, wtq3v5k.HicDZW hicDZW) {
        return true;
    }

    public final Bitmap osx7Pl0E(Object obj, MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, int i11, int i12, VVpVRy vVpVRy) {
        if (q1ORKN(obj, mediaMetadataRetriever)) {
            throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
        }
        Bitmap bitmapOZ7qYn = (Build.VERSION.SDK_INT < 27 || i11 == Integer.MIN_VALUE || i12 == Integer.MIN_VALUE || vVpVRy == VVpVRy.osx7Pl0E) ? null : oZ7qYn(mediaMetadataRetriever, j10, i10, i11, i12, vVpVRy);
        if (bitmapOZ7qYn == null) {
            bitmapOZ7qYn = dUI84(mediaMetadataRetriever, j10, i10);
        }
        Bitmap bitmapIvfTYNl = ivfTYNl(mediaMetadataRetriever, bitmapOZ7qYn);
        if (bitmapIvfTYNl != null) {
            return bitmapIvfTYNl;
        }
        throw new GU39Hcg();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056 A[DONT_GENERATE] */
    public final boolean q1ORKN(Object obj, MediaMetadataRetriever mediaMetadataRetriever) {
        String str = Build.DEVICE;
        if (str == null || !str.matches(".+_cheets|cheets_.+")) {
            return false;
        }
        MediaExtractor mediaExtractor = null;
        try {
            try {
                if (!"video/webm".equals(mediaMetadataRetriever.extractMetadata(12))) {
                    return false;
                }
                MediaExtractor mediaExtractor2 = new MediaExtractor();
                try {
                    this.eszJ2B0a.eszJ2B0a(mediaExtractor2, obj);
                    int trackCount = mediaExtractor2.getTrackCount();
                    for (int i10 = 0; i10 < trackCount; i10++) {
                        if ("video/x-vnd.on2.vp8".equals(mediaExtractor2.getTrackFormat(i10).getString("mime"))) {
                            mediaExtractor2.release();
                            return true;
                        }
                    }
                    mediaExtractor2.release();
                } catch (Throwable unused) {
                    mediaExtractor = mediaExtractor2;
                    Log.isLoggable("VideoDecoder", 3);
                }
                return false;
                Log.isLoggable("VideoDecoder", 3);
                return false;
            } finally {
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public Qq2TyU2J(hw7y7j.LNd998w lNd998w, N1vNRFSd n1vNRFSd, XbU7b xbU7b) {
        this.aXYSYCVY = lNd998w;
        this.eszJ2B0a = n1vNRFSd;
        this.eLbhX59K = xbU7b;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements N1vNRFSd {
        public final MediaDataSource eLbhX59K(ByteBuffer byteBuffer) {
            return new MY3jR(byteBuffer);
        }

        @Override // pswdyn.Qq2TyU2J.N1vNRFSd
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(eLbhX59K(byteBuffer));
        }

        @Override // pswdyn.Qq2TyU2J.N1vNRFSd
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(MediaExtractor mediaExtractor, ByteBuffer byteBuffer) throws IOException {
            mediaExtractor.setDataSource(eLbhX59K(byteBuffer));
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public class MY3jR extends MediaDataSource implements AutoCloseable {
            public final /* synthetic */ ByteBuffer njNibPNp;

            public MY3jR(ByteBuffer byteBuffer) {
                this.njNibPNp = byteBuffer;
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.njNibPNp.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j10, byte[] bArr, int i10, int i11) {
                if (j10 >= this.njNibPNp.limit()) {
                    return -1;
                }
                this.njNibPNp.position((int) j10);
                int iMin = Math.min(i11, this.njNibPNp.remaining());
                this.njNibPNp.get(bArr, i10, iMin);
                return iMin;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }
        }
    }
}
