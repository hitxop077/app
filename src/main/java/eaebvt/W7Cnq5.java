package eaebvt;

import android.util.Pair;
import com.paytm.network.utils.RedirectTrail;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class W7Cnq5 {
    public final N1vNRFSd eszJ2B0a;

    public W7Cnq5(N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = n1vNRFSd;
    }

    public static String eLbhX59K(String str, RFQ3AA8 rfq3aa8, boolean z10) {
        String strTempExtension = z10 ? rfq3aa8.tempExtension() : rfq3aa8.extension;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strTempExtension.length();
        if (strReplaceAll.length() > length) {
            strReplaceAll = ivfTYNl(strReplaceAll, length);
        }
        return "lottie_cache_" + strReplaceAll + strTempExtension;
    }

    public static String ivfTYNl(String str, int i10) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b10)));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException unused) {
            return str.substring(0, i10);
        }
    }

    public Pair aXYSYCVY(String str) {
        RFQ3AA8 rfq3aa8;
        try {
            File fileZDWsfFRp = zDWsfFRp(str);
            if (fileZDWsfFRp == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileZDWsfFRp);
            if (fileZDWsfFRp.getAbsolutePath().endsWith(".zip")) {
                rfq3aa8 = RFQ3AA8.ZIP;
            } else {
                rfq3aa8 = fileZDWsfFRp.getAbsolutePath().endsWith(".gz") ? RFQ3AA8.GZIP : RFQ3AA8.JSON;
            }
            j05nfv3.XbU7b.eszJ2B0a("Cache hit for " + str + " at " + fileZDWsfFRp.getAbsolutePath());
            return new Pair(rfq3aa8, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    public void dUI84(String str, RFQ3AA8 rfq3aa8) {
        File file = new File(osx7Pl0E(), eLbhX59K(str, rfq3aa8, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        j05nfv3.XbU7b.eszJ2B0a("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        j05nfv3.XbU7b.eLbhX59K("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
    }

    public void eszJ2B0a() {
        File fileOsx7Pl0E = osx7Pl0E();
        if (fileOsx7Pl0E.exists()) {
            File[] fileArrListFiles = fileOsx7Pl0E.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
            fileOsx7Pl0E.delete();
        }
    }

    public File oZ7qYn(String str, InputStream inputStream, RFQ3AA8 rfq3aa8) throws IOException {
        File file = new File(osx7Pl0E(), eLbhX59K(str, rfq3aa8, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[RedirectTrail.MAX_SERIALIZED_LEN];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th2) {
                fileOutputStream.close();
                throw th2;
            }
        } catch (Throwable th3) {
            inputStream.close();
            throw th3;
        }
    }

    public final File osx7Pl0E() {
        File fileEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        if (fileEszJ2B0a.isFile()) {
            fileEszJ2B0a.delete();
        }
        if (!fileEszJ2B0a.exists()) {
            fileEszJ2B0a.mkdirs();
        }
        return fileEszJ2B0a;
    }

    public final File zDWsfFRp(String str) {
        File file = new File(osx7Pl0E(), eLbhX59K(str, RFQ3AA8.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(osx7Pl0E(), eLbhX59K(str, RFQ3AA8.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(osx7Pl0E(), eLbhX59K(str, RFQ3AA8.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }
}
