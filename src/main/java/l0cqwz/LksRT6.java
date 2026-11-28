package l0cqwz;

import Jq.nWf.npHpAFFKC;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import com.paytm.network.utils.RedirectTrail;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LksRT6 {
    public static Uri aXYSYCVY(File file, nuw20tz.B7egvu.GU39Hcg gU39Hcg) throws Throwable {
        ContentResolver contentResolverEszJ2B0a = gU39Hcg.eszJ2B0a();
        Objects.requireNonNull(contentResolverEszJ2B0a);
        ContentValues contentValues = gU39Hcg.aXYSYCVY() != null ? new ContentValues(gU39Hcg.aXYSYCVY()) : new ContentValues();
        qLLw0g(contentValues, 1);
        Uri uri = null;
        try {
            try {
                Uri uriInsert = contentResolverEszJ2B0a.insert(gU39Hcg.osx7Pl0E(), contentValues);
                try {
                    if (uriInsert == null) {
                        throw new nuw20tz.TPlO3(1, "Failed to insert a MediaStore URI.", null);
                    }
                    zDWsfFRp(file, uriInsert, contentResolverEszJ2B0a);
                    uTIfLNK0(uriInsert, contentResolverEszJ2B0a, 0);
                    return uriInsert;
                } catch (IOException e10) {
                    e = e10;
                    uri = uriInsert;
                    throw new nuw20tz.TPlO3(1, "Failed to write to MediaStore URI: " + uri, e);
                } catch (SecurityException e11) {
                    e = e11;
                    uri = uriInsert;
                    throw new nuw20tz.TPlO3(1, "Failed to write to MediaStore URI: " + uri, e);
                } catch (Throwable th2) {
                    th = th2;
                    uri = uriInsert;
                    if (uri != null) {
                        uTIfLNK0(uri, contentResolverEszJ2B0a, 0);
                    }
                    throw th;
                }
            } catch (IOException e12) {
                e = e12;
            } catch (SecurityException e13) {
                e = e13;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static boolean dUI84(nuw20tz.B7egvu.GU39Hcg gU39Hcg) {
        return gU39Hcg.eLbhX59K() != null;
    }

    public static void eLbhX59K(File file, OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[RedirectTrail.MAX_SERIALIZED_LEN];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i10);
            }
        } catch (Throwable th2) {
            try {
                fileInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static Uri eszJ2B0a(File file, File file2) throws nuw20tz.TPlO3 {
        if (file2.exists()) {
            file2.delete();
        }
        if (file.renameTo(file2)) {
            return Uri.fromFile(file2);
        }
        throw new nuw20tz.TPlO3(1, "Failed to overwrite the file: " + file2.getAbsolutePath(), null);
    }

    public static boolean oZ7qYn(nuw20tz.B7egvu.GU39Hcg gU39Hcg) {
        return (gU39Hcg.osx7Pl0E() == null || gU39Hcg.eszJ2B0a() == null || gU39Hcg.aXYSYCVY() == null) ? false : true;
    }

    public static String osx7Pl0E(File file) {
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf >= 0 ? name.substring(iLastIndexOf) : "";
    }

    public static void q1ORKN(File file, irvr1b.XbU7b xbU7b, nuw20tz.B7egvu.GU39Hcg gU39Hcg, int i10) {
        try {
            irvr1b.XbU7b xbU7bOZ7qYn = irvr1b.XbU7b.oZ7qYn(file);
            xbU7b.dUI84(xbU7bOZ7qYn);
            if (xbU7bOZ7qYn.rtsRj() == 0 && i10 != 0) {
                xbU7bOZ7qYn.mK94T(i10);
            }
            nuw20tz.B7egvu.N1vNRFSd n1vNRFSdZDWsfFRp = gU39Hcg.zDWsfFRp();
            if (n1vNRFSdZDWsfFRp.aXYSYCVY()) {
                xbU7bOZ7qYn.q1ORKN();
            }
            if (n1vNRFSdZDWsfFRp.zDWsfFRp()) {
                xbU7bOZ7qYn.uTIfLNK0();
            }
            if (n1vNRFSdZDWsfFRp.eszJ2B0a() != null) {
                xbU7bOZ7qYn.aXYSYCVY(n1vNRFSdZDWsfFRp.eszJ2B0a());
            }
            xbU7bOZ7qYn.eTQUrp();
        } catch (IOException e10) {
            throw new nuw20tz.TPlO3(1, "Failed to update Exif data", e10);
        }
    }

    public static void qLLw0g(ContentValues contentValues, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i10));
        }
    }

    public static boolean rjljd6i(nuw20tz.B7egvu.GU39Hcg gU39Hcg) {
        return gU39Hcg.ivfTYNl() != null;
    }

    public static void uTIfLNK0(Uri uri, ContentResolver contentResolver, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            qLLw0g(contentValues, i10);
            contentResolver.update(uri, contentValues, null, null);
        }
    }

    public static void zDWsfFRp(File file, Uri uri, ContentResolver contentResolver) throws IOException {
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
        try {
            if (outputStreamOpenOutputStream != null) {
                eLbhX59K(file, outputStreamOpenOutputStream);
                outputStreamOpenOutputStream.close();
            } else {
                throw new FileNotFoundException(uri + " cannot be resolved.");
            }
        } catch (Throwable th2) {
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public static Uri zPJpxWz(File file, nuw20tz.B7egvu.GU39Hcg gU39Hcg) {
        Uri uriEszJ2B0a = null;
        try {
            try {
                if (oZ7qYn(gU39Hcg)) {
                    uriEszJ2B0a = aXYSYCVY(file, gU39Hcg);
                } else if (rjljd6i(gU39Hcg)) {
                    OutputStream outputStreamIvfTYNl = gU39Hcg.ivfTYNl();
                    Objects.requireNonNull(outputStreamIvfTYNl);
                    eLbhX59K(file, outputStreamIvfTYNl);
                } else if (dUI84(gU39Hcg)) {
                    File fileELbhX59K = gU39Hcg.eLbhX59K();
                    Objects.requireNonNull(fileELbhX59K);
                    uriEszJ2B0a = eszJ2B0a(file, fileELbhX59K);
                }
                file.delete();
                return uriEszJ2B0a;
            } catch (IOException unused) {
                throw new nuw20tz.TPlO3(1, "Failed to write to OutputStream.", null);
            }
        } catch (Throwable th2) {
            file.delete();
            throw th2;
        }
    }

    public static File ivfTYNl(nuw20tz.B7egvu.GU39Hcg gU39Hcg) {
        try {
            File fileELbhX59K = gU39Hcg.eLbhX59K();
            if (fileELbhX59K != null) {
                return new File(fileELbhX59K.getParent(), "CameraX" + UUID.randomUUID().toString() + osx7Pl0E(fileELbhX59K));
            }
            return File.createTempFile("CameraX", npHpAFFKC.QzBH);
        } catch (IOException e10) {
            throw new nuw20tz.TPlO3(1, "Failed to create temp file.", e10);
        }
    }
}
