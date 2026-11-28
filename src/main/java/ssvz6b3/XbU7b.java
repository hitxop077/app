package ssvz6b3;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public final Context aXYSYCVY;
    public File eLbhX59K;
    public final long eszJ2B0a;

    public XbU7b(Context context) {
        this.aXYSYCVY = context;
        this.eszJ2B0a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
    }

    public static String c1pvtY(String str) {
        return String.valueOf(str).concat(".apk");
    }

    public static boolean mTWLV(File file) {
        return !file.canWrite();
    }

    public static File n84TFkA9(File file) throws IOException {
        if (!file.exists()) {
            file.mkdirs();
            if (!file.isDirectory()) {
                throw new IOException("Unable to create directory: ".concat(String.valueOf(file.getAbsolutePath())));
            }
        } else if (!file.isDirectory()) {
            throw new IllegalArgumentException("File input must be directory when it exists.");
        }
        return file;
    }

    public static void q1ORKN(File file) throws IOException {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                q1ORKN(file2);
            }
        }
        if (file.exists() && !file.delete()) {
            throw new IOException(String.format("Failed to delete '%s'", file.getAbsolutePath()));
        }
    }

    public static File rJCQt16(File file, String str) {
        File file2 = new File(file, str);
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            return file2;
        }
        throw new IllegalArgumentException("split ID cannot be placed in target directory");
    }

    public static void uTIfLNK0(File file) {
        file.setWritable(false, true);
        file.setWritable(false, false);
    }

    public final File aXYSYCVY() throws IOException {
        File file = new File(sMxPLer(), "unverified-splits");
        n84TFkA9(file);
        return file;
    }

    public final File bsO5Vo() throws IOException {
        if (this.eLbhX59K == null) {
            Context context = this.aXYSYCVY;
            if (context == null) {
                throw new IllegalStateException("context must be non-null to populate null filesDir");
            }
            this.eLbhX59K = context.getFilesDir();
        }
        File file = new File(this.eLbhX59K, "splitcompat");
        n84TFkA9(file);
        return file;
    }

    public final File dUI84(String str) {
        return rJCQt16(oyaOvpOs(), c1pvtY(str));
    }

    public final File eLbhX59K(String str, String str2) {
        return rJCQt16(rtsRj(str), str2);
    }

    public final File eszJ2B0a(String str) throws IOException {
        File file = new File(sMxPLer(), "dex");
        n84TFkA9(file);
        File fileRJCQt16 = rJCQt16(file, str);
        n84TFkA9(fileRJCQt16);
        return fileRJCQt16;
    }

    public final File ivfTYNl(String str) {
        return rJCQt16(aXYSYCVY(), c1pvtY(str));
    }

    public final File jAM6dcNA() throws IOException {
        File file = new File(sMxPLer(), "native-libraries");
        n84TFkA9(file);
        return file;
    }

    public final List oZ7qYn() {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = jAM6dcNA().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    arrayList.add(file.getName());
                }
            }
        }
        return arrayList;
    }

    public final File osx7Pl0E(File file) {
        return rJCQt16(oyaOvpOs(), file.getName());
    }

    public final File oyaOvpOs() throws IOException {
        File file = new File(sMxPLer(), "verified-splits");
        n84TFkA9(file);
        return file;
    }

    public final void qLLw0g() throws IOException {
        File fileBsO5Vo = bsO5Vo();
        String[] list = fileBsO5Vo.list();
        if (list != null) {
            for (String str : list) {
                if (!str.equals(Long.toString(this.eszJ2B0a))) {
                    File file = new File(fileBsO5Vo, str);
                    file.toString();
                    q1ORKN(file);
                }
            }
        }
    }

    public final Set rjljd6i(String str) {
        HashSet hashSet = new HashSet();
        File[] fileArrListFiles = rtsRj(str).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    hashSet.add(file);
                }
            }
        }
        return hashSet;
    }

    public final File rtsRj(String str) throws IOException {
        File fileRJCQt16 = rJCQt16(jAM6dcNA(), str);
        n84TFkA9(fileRJCQt16);
        return fileRJCQt16;
    }

    public final File sMxPLer() throws IOException {
        File file = new File(bsO5Vo(), Long.toString(this.eszJ2B0a));
        n84TFkA9(file);
        return file;
    }

    public final void uYRSwDm(String str) throws IOException {
        q1ORKN(rtsRj(str));
    }

    public final void yxejkub(File file) throws IOException {
        if (!file.getParentFile().getParentFile().equals(jAM6dcNA())) {
            throw new IllegalStateException("File to remove is not a native library");
        }
        q1ORKN(file);
    }

    public final File zDWsfFRp() {
        return new File(sMxPLer(), "lock.tmp");
    }

    public final Set zPJpxWz() throws IOException {
        File fileOyaOvpOs = oyaOvpOs();
        HashSet hashSet = new HashSet();
        File[] fileArrListFiles = fileOyaOvpOs.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile() && file.getName().endsWith(".apk") && mTWLV(file)) {
                    String name = file.getName();
                    hashSet.add(new RFQ3AA8(file, name.substring(0, name.length() - 4)));
                }
            }
        }
        return hashSet;
    }
}
