package xg1i86h;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import com.paytm.network.utils.RedirectTrail;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ItX6BnZf {
    public static ByteBuffer aXYSYCVY(Context context, Resources resources, int i10) {
        File fileIvfTYNl = ivfTYNl(context);
        if (fileIvfTYNl == null) {
            return null;
        }
        try {
            if (eLbhX59K(fileIvfTYNl, resources, i10)) {
                return dUI84(fileIvfTYNl);
            }
            return null;
        } finally {
            fileIvfTYNl.delete();
        }
    }

    public static ByteBuffer dUI84(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                return map;
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static boolean eLbhX59K(File file, Resources resources, int i10) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i10);
            try {
                boolean zZDWsfFRp = zDWsfFRp(file, inputStreamOpenRawResource);
                eszJ2B0a(inputStreamOpenRawResource);
                return zZDWsfFRp;
            } catch (Throwable th2) {
                th = th2;
                eszJ2B0a(inputStreamOpenRawResource);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpenRawResource = null;
        }
    }

    public static void eszJ2B0a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static File ivfTYNl(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + Process.myTid() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
        for (int i10 = 0; i10 < 100; i10++) {
            File file = new File(cacheDir, str + i10);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static Map oZ7qYn(Context context, sctyryv.W7Cnq5.AAnYcst[] aAnYcstArr, CancellationSignal cancellationSignal) {
        HashMap map = new HashMap();
        for (sctyryv.W7Cnq5.AAnYcst aAnYcst : aAnYcstArr) {
            if (aAnYcst.aXYSYCVY() == 0) {
                Uri uriIvfTYNl = aAnYcst.ivfTYNl();
                if (!map.containsKey(uriIvfTYNl)) {
                    map.put(uriIvfTYNl, osx7Pl0E(context, cancellationSignal, uriIvfTYNl));
                }
            }
        }
        return Collections.unmodifiableMap(map);
    }

    public static ByteBuffer osx7Pl0E(Context context, CancellationSignal cancellationSignal, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th4;
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                    throw th4;
                }
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static boolean zDWsfFRp(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[RedirectTrail.MAX_SERIALIZED_LEN];
                    while (true) {
                        int i10 = inputStream.read(bArr);
                        if (i10 == -1) {
                            eszJ2B0a(fileOutputStream2);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            return true;
                        }
                        fileOutputStream2.write(bArr, 0, i10);
                    }
                } catch (IOException e10) {
                    e = e10;
                    fileOutputStream = fileOutputStream2;
                    e.getMessage();
                    eszJ2B0a(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    eszJ2B0a(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e11) {
            e = e11;
        }
    }
}
