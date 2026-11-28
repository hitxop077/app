package ay2txtgj;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.OTtpwH;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZKBAd extends XbU7b {
    public Uri dUI84;
    public final Resources ivfTYNl;
    public AssetFileDescriptor oZ7qYn;
    public final String osx7Pl0E;
    public boolean qLLw0g;
    public InputStream rjljd6i;
    public long zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends U080F {
        @Deprecated
        public MY3jR(String str) {
            super(str, null, 2000);
        }

        @Deprecated
        public MY3jR(Throwable th2) {
            super(th2, 2000);
        }

        public MY3jR(String str, Throwable th2, int i10) {
            super(str, th2, i10);
        }
    }

    public ZKBAd(Context context) {
        super(false);
        this.ivfTYNl = context.getResources();
        this.osx7Pl0E = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i10) {
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("rawresource:///");
        sb2.append(i10);
        return Uri.parse(sb2.toString());
    }

    @Override // ay2txtgj.SFMiYa
    public long aXYSYCVY(NUIvmoc nUIvmoc) throws MY3jR {
        int identifier;
        Uri uri = nUIvmoc.eszJ2B0a;
        this.dUI84 = uri;
        if (TextUtils.equals("rawresource", uri.getScheme()) || (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1 && ((String) t3jmd7k.MY3jR.ivfTYNl(uri.getLastPathSegment())).matches("\\d+"))) {
            try {
                identifier = Integer.parseInt((String) t3jmd7k.MY3jR.ivfTYNl(uri.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new MY3jR("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", uri.getScheme())) {
                throw new MY3jR("URI must either use scheme rawresource or android.resource", null, 1004);
            }
            String strSubstring = (String) t3jmd7k.MY3jR.ivfTYNl(uri.getPath());
            if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            String host = uri.getHost();
            String strValueOf = String.valueOf(TextUtils.isEmpty(host) ? "" : String.valueOf(host).concat(p497q7.SFMiYa.COLON));
            String strValueOf2 = String.valueOf(strSubstring);
            identifier = this.ivfTYNl.getIdentifier(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf), "raw", this.osx7Pl0E);
            if (identifier == 0) {
                throw new MY3jR("Resource not found.", null, OTtpwH.ERROR_CODE_IO_FILE_NOT_FOUND);
            }
        }
        rJCQt16(nUIvmoc);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.ivfTYNl.openRawResourceFd(identifier);
            this.oZ7qYn = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                String strValueOf3 = String.valueOf(uri);
                StringBuilder sb2 = new StringBuilder(strValueOf3.length() + 24);
                sb2.append("Resource is compressed: ");
                sb2.append(strValueOf3);
                throw new MY3jR(sb2.toString(), null, 2000);
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.rjljd6i = fileInputStream;
            if (length != -1) {
                try {
                    if (nUIvmoc.dUI84 > length) {
                        throw new MY3jR(null, null, 2008);
                    }
                } catch (MY3jR e10) {
                    throw e10;
                } catch (IOException e11) {
                    throw new MY3jR(null, e11, 2000);
                }
            }
            long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
            long jSkip = fileInputStream.skip(nUIvmoc.dUI84 + startOffset) - startOffset;
            if (jSkip != nUIvmoc.dUI84) {
                throw new MY3jR(null, null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.zPJpxWz = -1L;
                } else {
                    long size = channel.size() - channel.position();
                    this.zPJpxWz = size;
                    if (size < 0) {
                        throw new MY3jR(null, null, 2008);
                    }
                }
            } else {
                long j10 = length - jSkip;
                this.zPJpxWz = j10;
                if (j10 < 0) {
                    throw new U080F(2008);
                }
            }
            long jMin = nUIvmoc.oZ7qYn;
            if (jMin != -1) {
                long j11 = this.zPJpxWz;
                if (j11 != -1) {
                    jMin = Math.min(j11, jMin);
                }
                this.zPJpxWz = jMin;
            }
            this.qLLw0g = true;
            jAM6dcNA(nUIvmoc);
            long j12 = nUIvmoc.oZ7qYn;
            return j12 != -1 ? j12 : this.zPJpxWz;
        } catch (Resources.NotFoundException e12) {
            throw new MY3jR(null, e12, OTtpwH.ERROR_CODE_IO_FILE_NOT_FOUND);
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
            r5.dUI84 = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.InputStream r3 = r5.rjljd6i     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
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
            r5.rjljd6i = r0
            android.content.res.AssetFileDescriptor r3 = r5.oZ7qYn     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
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
            r5.oZ7qYn = r0
            boolean r0 = r5.qLLw0g
            if (r0 == 0) goto L2b
            r5.qLLw0g = r2
            r5.mTWLV()
        L2b:
            return
        L2c:
            ay2txtgj.ZKBAd$MY3jR r4 = new ay2txtgj.ZKBAd$MY3jR     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        L32:
            r5.oZ7qYn = r0
            boolean r0 = r5.qLLw0g
            if (r0 == 0) goto L3d
            r5.qLLw0g = r2
            r5.mTWLV()
        L3d:
            throw r1
        L3e:
            ay2txtgj.ZKBAd$MY3jR r4 = new ay2txtgj.ZKBAd$MY3jR     // Catch: java.lang.Throwable -> Le
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> Le
            throw r4     // Catch: java.lang.Throwable -> Le
        L44:
            r5.rjljd6i = r0
            android.content.res.AssetFileDescriptor r4 = r5.oZ7qYn     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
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
            r5.oZ7qYn = r0
            boolean r0 = r5.qLLw0g
            if (r0 == 0) goto L5d
            r5.qLLw0g = r2
            r5.mTWLV()
        L5d:
            throw r3
        L5e:
            ay2txtgj.ZKBAd$MY3jR r4 = new ay2txtgj.ZKBAd$MY3jR     // Catch: java.lang.Throwable -> L4e
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4e
        L64:
            r5.oZ7qYn = r0
            boolean r0 = r5.qLLw0g
            if (r0 == 0) goto L6f
            r5.qLLw0g = r2
            r5.mTWLV()
        L6f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ay2txtgj.ZKBAd.close():void");
    }

    @Override // ay2txtgj.SFMiYa
    public Uri dUI84() {
        return this.dUI84;
    }

    @Override // ay2txtgj.Bv3FS
    public int read(byte[] bArr, int i10, int i11) throws MY3jR {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.zPJpxWz;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new MY3jR(null, e10, 2000);
            }
        }
        int i12 = ((InputStream) YcaGN.zPJpxWz(this.rjljd6i)).read(bArr, i10, i11);
        if (i12 == -1) {
            if (this.zPJpxWz == -1) {
                return -1;
            }
            throw new MY3jR("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j11 = this.zPJpxWz;
        if (j11 != -1) {
            this.zPJpxWz = j11 - ((long) i12);
        }
        yxejkub(i12);
        return i12;
    }
}
