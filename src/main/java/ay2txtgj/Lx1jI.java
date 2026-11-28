package ay2txtgj;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.OTtpwH;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI extends XbU7b {
    public AssetFileDescriptor dUI84;
    public final ContentResolver ivfTYNl;
    public FileInputStream oZ7qYn;
    public Uri osx7Pl0E;
    public long rjljd6i;
    public boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends U080F {
        @Deprecated
        public AAnYcst(IOException iOException) {
            this(iOException, 2000);
        }

        public AAnYcst(IOException iOException, int i10) {
            super(iOException, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static void eszJ2B0a(Bundle bundle) {
            bundle.putParcelable("android.provider.extra.MEDIA_CAPABILITIES", W7Cnq5.eszJ2B0a().addSupportedVideoMimeType("video/hevc").addSupportedHdrType("android.media.feature.hdr.dolby_vision").addSupportedHdrType("android.media.feature.hdr.hdr10").addSupportedHdrType("android.media.feature.hdr.hdr10_plus").addSupportedHdrType("android.media.feature.hdr.hlg").build());
        }
    }

    public Lx1jI(Context context) {
        super(false);
        this.ivfTYNl = context.getContentResolver();
    }

    @Override // ay2txtgj.SFMiYa
    public long aXYSYCVY(NUIvmoc nUIvmoc) throws AAnYcst {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uri = nUIvmoc.eszJ2B0a;
            this.osx7Pl0E = uri;
            rJCQt16(nUIvmoc);
            if ("content".equals(nUIvmoc.eszJ2B0a.getScheme())) {
                Bundle bundle = new Bundle();
                if (YcaGN.eszJ2B0a >= 31) {
                    MY3jR.eszJ2B0a(bundle);
                }
                assetFileDescriptorOpenAssetFileDescriptor = this.ivfTYNl.openTypedAssetFileDescriptor(uri, p497q7.SFMiYa.ACCEPT_VALUE, bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.ivfTYNl.openAssetFileDescriptor(uri, "r");
            }
            this.dUI84 = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                String strValueOf = String.valueOf(uri);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 36);
                sb2.append("Could not open file descriptor for: ");
                sb2.append(strValueOf);
                throw new AAnYcst(new IOException(sb2.toString()), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.oZ7qYn = fileInputStream;
            if (length != -1 && nUIvmoc.dUI84 > length) {
                throw new AAnYcst(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(nUIvmoc.dUI84 + startOffset) - startOffset;
            if (jSkip != nUIvmoc.dUI84) {
                throw new AAnYcst(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.rjljd6i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.rjljd6i = jPosition;
                    if (jPosition < 0) {
                        throw new AAnYcst(null, 2008);
                    }
                }
            } else {
                long j10 = length - jSkip;
                this.rjljd6i = j10;
                if (j10 < 0) {
                    throw new AAnYcst(null, 2008);
                }
            }
            long jMin = nUIvmoc.oZ7qYn;
            if (jMin != -1) {
                long j11 = this.rjljd6i;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.rjljd6i = jMin;
            }
            this.zPJpxWz = true;
            jAM6dcNA(nUIvmoc);
            long j12 = nUIvmoc.oZ7qYn;
            return j12 != -1 ? j12 : this.rjljd6i;
        } catch (AAnYcst e10) {
            throw e10;
        } catch (IOException e11) {
            throw new AAnYcst(e11, e11 instanceof FileNotFoundException ? OTtpwH.ERROR_CODE_IO_FILE_NOT_FOUND : 2000);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // ay2txtgj.SFMiYa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void close() {
        /*
            r5 = this;
            r0 = 0
            r5.osx7Pl0E = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.oZ7qYn     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            if (r3 == 0) goto L12
            r3.close()     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            goto L12
        Le:
            r3 = move-exception
            goto L44
        L10:
            r3 = move-exception
            goto L3e
        L12:
            r5.oZ7qYn = r0
            android.content.res.AssetFileDescriptor r3 = r5.dUI84     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            if (r3 == 0) goto L20
            r3.close()     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            goto L20
        L1c:
            r1 = move-exception
            goto L32
        L1e:
            r3 = move-exception
            goto L2c
        L20:
            r5.dUI84 = r0
            boolean r0 = r5.zPJpxWz
            if (r0 == 0) goto L2b
            r5.zPJpxWz = r2
            r5.mTWLV()
        L2b:
            return
        L2c:
            ay2txtgj.Lx1jI$AAnYcst r4 = new ay2txtgj.Lx1jI$AAnYcst     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        L32:
            r5.dUI84 = r0
            boolean r0 = r5.zPJpxWz
            if (r0 == 0) goto L3d
            r5.zPJpxWz = r2
            r5.mTWLV()
        L3d:
            throw r1
        L3e:
            ay2txtgj.Lx1jI$AAnYcst r4 = new ay2txtgj.Lx1jI$AAnYcst     // Catch: java.lang.Throwable -> Le
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> Le
            throw r4     // Catch: java.lang.Throwable -> Le
        L44:
            r5.oZ7qYn = r0
            android.content.res.AssetFileDescriptor r4 = r5.dUI84     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            if (r4 == 0) goto L52
            r4.close()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            goto L52
        L4e:
            r1 = move-exception
            goto L64
        L50:
            r3 = move-exception
            goto L5e
        L52:
            r5.dUI84 = r0
            boolean r0 = r5.zPJpxWz
            if (r0 == 0) goto L5d
            r5.zPJpxWz = r2
            r5.mTWLV()
        L5d:
            throw r3
        L5e:
            ay2txtgj.Lx1jI$AAnYcst r4 = new ay2txtgj.Lx1jI$AAnYcst     // Catch: java.lang.Throwable -> L4e
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4e
        L64:
            r5.dUI84 = r0
            boolean r0 = r5.zPJpxWz
            if (r0 == 0) goto L6f
            r5.zPJpxWz = r2
            r5.mTWLV()
        L6f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ay2txtgj.Lx1jI.close():void");
    }

    @Override // ay2txtgj.SFMiYa
    public Uri dUI84() {
        return this.osx7Pl0E;
    }

    @Override // ay2txtgj.Bv3FS
    public int read(byte[] bArr, int i10, int i11) throws AAnYcst {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.rjljd6i;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new AAnYcst(e10, 2000);
            }
        }
        int i12 = ((FileInputStream) YcaGN.zPJpxWz(this.oZ7qYn)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.rjljd6i;
        if (j11 != -1) {
            this.rjljd6i = j11 - ((long) i12);
        }
        yxejkub(i12);
        return i12;
    }
}
