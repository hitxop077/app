package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import androidx.concurrent.futures.XbU7b;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import kh5243.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static final XbU7b eszJ2B0a = XbU7b.aNB31q();
    public static final Object aXYSYCVY = new Object();
    public static RFQ3AA8 eLbhX59K = null;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final int aXYSYCVY;
        public final long eLbhX59K;
        public final int eszJ2B0a;
        public final long zDWsfFRp;

        public AAnYcst(int i10, int i11, long j10, long j11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = j10;
            this.zDWsfFRp = j11;
        }

        public static AAnYcst eszJ2B0a(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                AAnYcst aAnYcst = new AAnYcst(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return aAnYcst;
            } catch (Throwable th2) {
                try {
                    dataInputStream.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        }

        public void aXYSYCVY(File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.eszJ2B0a);
                dataOutputStream.writeInt(this.aXYSYCVY);
                dataOutputStream.writeLong(this.eLbhX59K);
                dataOutputStream.writeLong(this.zDWsfFRp);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof AAnYcst)) {
                AAnYcst aAnYcst = (AAnYcst) obj;
                if (this.aXYSYCVY == aAnYcst.aXYSYCVY && this.eLbhX59K == aAnYcst.eLbhX59K && this.eszJ2B0a == aAnYcst.eszJ2B0a && this.zDWsfFRp == aAnYcst.zDWsfFRp) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.aXYSYCVY), Long.valueOf(this.eLbhX59K), Integer.valueOf(this.eszJ2B0a), Long.valueOf(this.zDWsfFRp));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static PackageInfo eszJ2B0a(PackageManager packageManager, Context context) {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final int eszJ2B0a;
        public final boolean zDWsfFRp;

        public RFQ3AA8(int i10, boolean z10, boolean z11, boolean z12) {
            this.eszJ2B0a = i10;
            this.eLbhX59K = z11;
            this.aXYSYCVY = z10;
            this.zDWsfFRp = z12;
        }

        public int eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public static long aXYSYCVY(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? MY3jR.eszJ2B0a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static RFQ3AA8 eLbhX59K(int i10, boolean z10, boolean z11, boolean z12) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(i10, z10, z11, z12);
        eLbhX59K = rfq3aa8;
        eszJ2B0a.f4bPf(rfq3aa8);
        return eLbhX59K;
    }

    public static N1vNRFSd eszJ2B0a() {
        return eszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x002b  */
    /* JADX WARN: Code duplicated, block: B:21:0x002d  */
    /* JADX WARN: Code duplicated, block: B:43:0x006e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    public static RFQ3AA8 zDWsfFRp(Context context, boolean z10) {
        int i10;
        boolean z11;
        int i11;
        File file;
        boolean z12;
        File file2;
        long length;
        boolean z13;
        File file3;
        AAnYcst aAnYcstEszJ2B0a;
        AAnYcst aAnYcst;
        int i12;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        RFQ3AA8 rfq3aa8;
        if (!z10 && (rfq3aa8 = eLbhX59K) != null) {
            return rfq3aa8;
        }
        synchronized (aXYSYCVY) {
            if (z10) {
                i10 = 0;
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                if (assetFileDescriptorOpenFd.getLength() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                assetFileDescriptorOpenFd.close();
                i11 = Build.VERSION.SDK_INT;
                if (i11 >= 28) {
                    file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length2 = file.length();
                    if (file.exists()) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    length = file2.length();
                    if (file2.exists()) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    long jAXYSYCVY = aXYSYCVY(context);
                    file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        aAnYcstEszJ2B0a = AAnYcst.eszJ2B0a(file3);
                    } else {
                        aAnYcstEszJ2B0a = null;
                    }
                    if (aAnYcstEszJ2B0a == null) {
                        if (!z11) {
                            i10 = 327680;
                        } else if (z12) {
                            i10 = 1;
                        } else if (z13) {
                            i10 = 2;
                        }
                    } else if (!z11) {
                        i10 = 327680;
                    } else if (z12) {
                        i10 = 1;
                    } else if (z13) {
                        i10 = 2;
                    }
                    if (z10) {
                        i10 = 2;
                    }
                    if (aAnYcstEszJ2B0a != null) {
                        i10 = 3;
                    }
                    int i13 = i10;
                    aAnYcst = new AAnYcst(1, i13, jAXYSYCVY, length);
                    if (aAnYcstEszJ2B0a != null) {
                        aAnYcst.aXYSYCVY(file3);
                    } else {
                        aAnYcst.aXYSYCVY(file3);
                    }
                    return eLbhX59K(i13, z12, z13, z11);
                }
                return eLbhX59K(262144, false, false, z11);
            }
            RFQ3AA8 rfq3aa9 = eLbhX59K;
            if (rfq3aa9 != null) {
                return rfq3aa9;
            }
            i10 = 0;
            try {
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                try {
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    assetFileDescriptorOpenFd.close();
                    i11 = Build.VERSION.SDK_INT;
                    if (i11 >= 28 && i11 != 30) {
                        file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                        long length3 = file.length();
                        if (file.exists() || length3 <= 0) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                        length = file2.length();
                        if (file2.exists() || length <= 0) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        try {
                            long jAXYSYCVY2 = aXYSYCVY(context);
                            file3 = new File(context.getFilesDir(), "profileInstalled");
                            if (file3.exists()) {
                                try {
                                    aAnYcstEszJ2B0a = AAnYcst.eszJ2B0a(file3);
                                } catch (IOException unused) {
                                    return eLbhX59K(131072, z12, z13, z11);
                                }
                            } else {
                                aAnYcstEszJ2B0a = null;
                            }
                            if (aAnYcstEszJ2B0a == null && aAnYcstEszJ2B0a.eLbhX59K == jAXYSYCVY2 && (i12 = aAnYcstEszJ2B0a.aXYSYCVY) != 2) {
                                i10 = i12;
                            } else if (!z11) {
                                i10 = 327680;
                            } else if (z12) {
                                i10 = 1;
                            } else if (z13) {
                                i10 = 2;
                            }
                            if (z10 && z13 && i10 != 1) {
                                i10 = 2;
                            }
                            if (aAnYcstEszJ2B0a != null && aAnYcstEszJ2B0a.aXYSYCVY == 2 && i10 == 1 && length3 < aAnYcstEszJ2B0a.zDWsfFRp) {
                                i10 = 3;
                            }
                            int i14 = i10;
                            aAnYcst = new AAnYcst(1, i14, jAXYSYCVY2, length);
                            if (aAnYcstEszJ2B0a != null || !aAnYcstEszJ2B0a.equals(aAnYcst)) {
                                try {
                                    aAnYcst.aXYSYCVY(file3);
                                } catch (IOException unused2) {
                                    i14 = 196608;
                                }
                            }
                            return eLbhX59K(i14, z12, z13, z11);
                        } catch (PackageManager.NameNotFoundException unused3) {
                            return eLbhX59K(65536, z12, z13, z11);
                        }
                    }
                    return eLbhX59K(262144, false, false, z11);
                } catch (Throwable th2) {
                    if (assetFileDescriptorOpenFd == null) {
                        throw th2;
                    }
                    try {
                        assetFileDescriptorOpenFd.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (IOException unused4) {
                z11 = false;
            }
            throw th;
        }
    }
}
