package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;
import xdukyd3.HicDZW;
import xdukyd3.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst {
    public final Executor aXYSYCVY;
    public final String dUI84;
    public final RFQ3AA8.InterfaceC0678RFQ3AA8 eLbhX59K;
    public final AssetManager eszJ2B0a;
    public final File ivfTYNl;
    public final String oZ7qYn;
    public final String osx7Pl0E;
    public byte[] qLLw0g;
    public boolean rjljd6i = false;
    public final byte[] zDWsfFRp = zDWsfFRp();
    public xdukyd3.AAnYcst[] zPJpxWz;

    public AAnYcst(AssetManager assetManager, Executor executor, RFQ3AA8.InterfaceC0678RFQ3AA8 interfaceC0678RFQ3AA8, String str, String str2, String str3, File file) {
        this.eszJ2B0a = assetManager;
        this.aXYSYCVY = executor;
        this.eLbhX59K = interfaceC0678RFQ3AA8;
        this.osx7Pl0E = str;
        this.dUI84 = str2;
        this.oZ7qYn = str3;
        this.ivfTYNl = file;
    }

    public static byte[] zDWsfFRp() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return JQAVH.eszJ2B0a;
        }
        switch (i10) {
            case 24:
            case 25:
                return JQAVH.ivfTYNl;
            case 26:
                return JQAVH.zDWsfFRp;
            case 27:
                return JQAVH.eLbhX59K;
            case 28:
            case 29:
            case 30:
                return JQAVH.aXYSYCVY;
            default:
                return null;
        }
    }

    public static boolean zPJpxWz() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 31 || i10 == 24 || i10 == 25;
    }

    public final AAnYcst aXYSYCVY(xdukyd3.AAnYcst[] aAnYcstArr, byte[] bArr) {
        try {
            InputStream inputStreamDUI84 = dUI84(this.eszJ2B0a, this.oZ7qYn);
            if (inputStreamDUI84 == null) {
                if (inputStreamDUI84 != null) {
                    inputStreamDUI84.close();
                }
                return null;
            }
            try {
                this.zPJpxWz = HicDZW.jAM6dcNA(inputStreamDUI84, HicDZW.mTWLV(inputStreamDUI84, HicDZW.aXYSYCVY), bArr, aAnYcstArr);
                inputStreamDUI84.close();
                return this;
            } catch (Throwable th2) {
                try {
                    inputStreamDUI84.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (FileNotFoundException e10) {
            this.eLbhX59K.eszJ2B0a(9, e10);
        } catch (IOException e11) {
            this.eLbhX59K.eszJ2B0a(7, e11);
        } catch (IllegalStateException e12) {
            this.zPJpxWz = null;
            this.eLbhX59K.eszJ2B0a(8, e12);
        }
    }

    public final InputStream dUI84(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message != null && message.contains("compressed")) {
                this.eLbhX59K.aXYSYCVY(5, null);
            }
            return null;
        }
    }

    public final void eLbhX59K() {
        if (!this.rjljd6i) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    public boolean ivfTYNl() {
        if (this.zDWsfFRp == null) {
            qLLw0g(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.ivfTYNl.exists()) {
            try {
                if (!this.ivfTYNl.createNewFile()) {
                    qLLw0g(4, null);
                    return false;
                }
            } catch (IOException unused) {
                qLLw0g(4, null);
                return false;
            }
        } else if (!this.ivfTYNl.canWrite()) {
            qLLw0g(4, null);
            return false;
        }
        this.rjljd6i = true;
        return true;
    }

    public AAnYcst oZ7qYn() {
        AAnYcst aAnYcstAXYSYCVY;
        eLbhX59K();
        if (this.zDWsfFRp != null) {
            InputStream inputStreamOsx7Pl0E = osx7Pl0E(this.eszJ2B0a);
            if (inputStreamOsx7Pl0E != null) {
                this.zPJpxWz = rjljd6i(inputStreamOsx7Pl0E);
            }
            xdukyd3.AAnYcst[] aAnYcstArr = this.zPJpxWz;
            if (aAnYcstArr != null && zPJpxWz() && (aAnYcstAXYSYCVY = aXYSYCVY(aAnYcstArr, this.zDWsfFRp)) != null) {
                return aAnYcstAXYSYCVY;
            }
        }
        return this;
    }

    public final InputStream osx7Pl0E(AssetManager assetManager) {
        try {
            return dUI84(assetManager, this.dUI84);
        } catch (FileNotFoundException e10) {
            this.eLbhX59K.eszJ2B0a(6, e10);
            return null;
        } catch (IOException e11) {
            this.eLbhX59K.eszJ2B0a(7, e11);
            return null;
        }
    }

    public AAnYcst q1ORKN() {
        xdukyd3.AAnYcst[] aAnYcstArr = this.zPJpxWz;
        byte[] bArr = this.zDWsfFRp;
        if (aAnYcstArr != null && bArr != null) {
            eLbhX59K();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    HicDZW.fk0tr(byteArrayOutputStream, bArr);
                    if (!HicDZW.wtGiK9b(byteArrayOutputStream, bArr, aAnYcstArr)) {
                        this.eLbhX59K.eszJ2B0a(5, null);
                        this.zPJpxWz = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.qLLw0g = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.zPJpxWz = null;
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                this.eLbhX59K.eszJ2B0a(7, e10);
            } catch (IllegalStateException e11) {
                this.eLbhX59K.eszJ2B0a(8, e11);
            }
        }
        return this;
    }

    public final void qLLw0g(final int i10, final Object obj) {
        this.aXYSYCVY.execute(new Runnable() { // from class: xdukyd3.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.eLbhX59K.eszJ2B0a(i10, obj);
            }
        });
    }

    public final xdukyd3.AAnYcst[] rjljd6i(InputStream inputStream) {
        try {
            try {
                try {
                    try {
                        xdukyd3.AAnYcst[] aAnYcstArrC1pvtY = HicDZW.c1pvtY(inputStream, HicDZW.mTWLV(inputStream, HicDZW.eszJ2B0a), this.osx7Pl0E);
                        try {
                            return aAnYcstArrC1pvtY;
                        } catch (IOException e10) {
                            return aAnYcstArrC1pvtY;
                        }
                    } catch (IOException e11) {
                        this.eLbhX59K.eszJ2B0a(7, e11);
                        inputStream.close();
                        return null;
                    }
                } catch (IllegalStateException e12) {
                    this.eLbhX59K.eszJ2B0a(8, e12);
                    inputStream.close();
                    return null;
                }
            } catch (IOException e13) {
                this.eLbhX59K.eszJ2B0a(7, e13);
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e14) {
                this.eLbhX59K.eszJ2B0a(7, e14);
            }
        }
    }

    public boolean uTIfLNK0() {
        byte[] bArr = this.qLLw0g;
        if (bArr == null) {
            return false;
        }
        eLbhX59K();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.ivfTYNl);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                xdukyd3.RFQ3AA8.q1ORKN(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                qLLw0g(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                this.qLLw0g = null;
                                this.zPJpxWz = null;
                                return true;
                            } catch (Throwable th2) {
                                if (fileLockTryLock != null) {
                                    try {
                                        fileLockTryLock.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                }
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (Throwable th5) {
                                    th4.addSuppressed(th5);
                                }
                            }
                            throw th4;
                        }
                    } catch (Throwable th6) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                        }
                        throw th6;
                    }
                } catch (Throwable th8) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th9) {
                        th8.addSuppressed(th9);
                    }
                    throw th8;
                }
            } catch (FileNotFoundException e10) {
                qLLw0g(6, e10);
                this.qLLw0g = null;
                this.zPJpxWz = null;
                return false;
            } catch (IOException e11) {
                qLLw0g(7, e11);
                this.qLLw0g = null;
                this.zPJpxWz = null;
                return false;
            }
        } catch (Throwable th10) {
            this.qLLw0g = null;
            this.zPJpxWz = null;
            throw th10;
        }
    }
}
