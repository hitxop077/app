package ay2txtgj;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.google.android.exoplayer2.OTtpwH;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends XbU7b {
    public InputStream dUI84;
    public final AssetManager ivfTYNl;
    public long oZ7qYn;
    public Uri osx7Pl0E;
    public boolean rjljd6i;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends U080F {
        @Deprecated
        public MY3jR(IOException iOException) {
            super(iOException, 2000);
        }

        public MY3jR(Throwable th2, int i10) {
            super(th2, i10);
        }
    }

    public RFQ3AA8(Context context) {
        super(false);
        this.ivfTYNl = context.getAssets();
    }

    @Override // ay2txtgj.SFMiYa
    public long aXYSYCVY(NUIvmoc nUIvmoc) throws MY3jR {
        try {
            Uri uri = nUIvmoc.eszJ2B0a;
            this.osx7Pl0E = uri;
            String strSubstring = (String) t3jmd7k.MY3jR.ivfTYNl(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            rJCQt16(nUIvmoc);
            InputStream inputStreamOpen = this.ivfTYNl.open(strSubstring, 1);
            this.dUI84 = inputStreamOpen;
            if (inputStreamOpen.skip(nUIvmoc.dUI84) < nUIvmoc.dUI84) {
                throw new MY3jR(null, 2008);
            }
            long j10 = nUIvmoc.oZ7qYn;
            if (j10 != -1) {
                this.oZ7qYn = j10;
            } else {
                long jAvailable = this.dUI84.available();
                this.oZ7qYn = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.oZ7qYn = -1L;
                }
            }
            this.rjljd6i = true;
            jAM6dcNA(nUIvmoc);
            return this.oZ7qYn;
        } catch (MY3jR e10) {
            throw e10;
        } catch (IOException e11) {
            throw new MY3jR(e11, e11 instanceof FileNotFoundException ? OTtpwH.ERROR_CODE_IO_FILE_NOT_FOUND : 2000);
        }
    }

    @Override // ay2txtgj.SFMiYa
    public void close() {
        this.osx7Pl0E = null;
        try {
            try {
                InputStream inputStream = this.dUI84;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.dUI84 = null;
                if (this.rjljd6i) {
                    this.rjljd6i = false;
                    mTWLV();
                }
            } catch (IOException e10) {
                throw new MY3jR(e10, 2000);
            }
        } catch (Throwable th2) {
            this.dUI84 = null;
            if (this.rjljd6i) {
                this.rjljd6i = false;
                mTWLV();
            }
            throw th2;
        }
    }

    @Override // ay2txtgj.SFMiYa
    public Uri dUI84() {
        return this.osx7Pl0E;
    }

    @Override // ay2txtgj.Bv3FS
    public int read(byte[] bArr, int i10, int i11) throws MY3jR {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.oZ7qYn;
        if (j10 == 0) {
            return -1;
        }
        if (j10 != -1) {
            try {
                i11 = (int) Math.min(j10, i11);
            } catch (IOException e10) {
                throw new MY3jR(e10, 2000);
            }
        }
        int i12 = ((InputStream) YcaGN.zPJpxWz(this.dUI84)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        long j11 = this.oZ7qYn;
        if (j11 != -1) {
            this.oZ7qYn = j11 - ((long) i12);
        }
        yxejkub(i12);
        return i12;
    }
}
