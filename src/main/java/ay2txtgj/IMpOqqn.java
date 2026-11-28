package ay2txtgj;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import com.google.android.exoplayer2.OTtpwH;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn extends XbU7b {
    public long dUI84;
    public RandomAccessFile ivfTYNl;
    public boolean oZ7qYn;
    public Uri osx7Pl0E;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends U080F {
        @Deprecated
        public AAnYcst(Exception exc) {
            super(exc, 2000);
        }

        @Deprecated
        public AAnYcst(String str, IOException iOException) {
            super(str, iOException, 2000);
        }

        public AAnYcst(Throwable th2, int i10) {
            super(th2, i10);
        }

        public AAnYcst(String str, Throwable th2, int i10) {
            super(str, th2, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        /* JADX INFO: Access modifiers changed from: private */
        public static boolean aXYSYCVY(Throwable th2) {
            return (th2 instanceof ErrnoException) && ((ErrnoException) th2).errno == OsConstants.EACCES;
        }
    }

    public IMpOqqn() {
        super(false);
    }

    public static RandomAccessFile rtsRj(Uri uri) throws AAnYcst {
        int i10 = OTtpwH.ERROR_CODE_IO_NO_PERMISSION;
        try {
            return new RandomAccessFile((String) t3jmd7k.MY3jR.ivfTYNl(uri.getPath()), "r");
        } catch (FileNotFoundException e10) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new AAnYcst(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e10, 1004);
            }
            if (YcaGN.eszJ2B0a < 21 || !MY3jR.aXYSYCVY(e10.getCause())) {
                i10 = OTtpwH.ERROR_CODE_IO_FILE_NOT_FOUND;
            }
            throw new AAnYcst(e10, i10);
        } catch (SecurityException e11) {
            throw new AAnYcst(e11, OTtpwH.ERROR_CODE_IO_NO_PERMISSION);
        } catch (RuntimeException e12) {
            throw new AAnYcst(e12, 2000);
        }
    }

    @Override // ay2txtgj.SFMiYa
    public long aXYSYCVY(NUIvmoc nUIvmoc) throws AAnYcst {
        Uri uri = nUIvmoc.eszJ2B0a;
        this.osx7Pl0E = uri;
        rJCQt16(nUIvmoc);
        RandomAccessFile randomAccessFileRtsRj = rtsRj(uri);
        this.ivfTYNl = randomAccessFileRtsRj;
        try {
            randomAccessFileRtsRj.seek(nUIvmoc.dUI84);
            long length = nUIvmoc.oZ7qYn;
            if (length == -1) {
                length = this.ivfTYNl.length() - nUIvmoc.dUI84;
            }
            this.dUI84 = length;
            if (length < 0) {
                throw new AAnYcst(null, null, 2008);
            }
            this.oZ7qYn = true;
            jAM6dcNA(nUIvmoc);
            return this.dUI84;
        } catch (IOException e10) {
            throw new AAnYcst(e10, 2000);
        }
    }

    @Override // ay2txtgj.SFMiYa
    public void close() {
        this.osx7Pl0E = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.ivfTYNl;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.ivfTYNl = null;
                if (this.oZ7qYn) {
                    this.oZ7qYn = false;
                    mTWLV();
                }
            } catch (IOException e10) {
                throw new AAnYcst(e10, 2000);
            }
        } catch (Throwable th2) {
            this.ivfTYNl = null;
            if (this.oZ7qYn) {
                this.oZ7qYn = false;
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
    public int read(byte[] bArr, int i10, int i11) throws AAnYcst {
        if (i11 == 0) {
            return 0;
        }
        if (this.dUI84 == 0) {
            return -1;
        }
        try {
            int i12 = ((RandomAccessFile) YcaGN.zPJpxWz(this.ivfTYNl)).read(bArr, i10, (int) Math.min(this.dUI84, i11));
            if (i12 > 0) {
                this.dUI84 -= (long) i12;
                yxejkub(i12);
            }
            return i12;
        } catch (IOException e10) {
            throw new AAnYcst(e10, 2000);
        }
    }
}
