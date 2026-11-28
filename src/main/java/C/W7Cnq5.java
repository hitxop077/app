package C;

import android.content.Context;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p497q7.SFMiYa;
import p579t.JQAVH;
import p669w.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 {
    public final File aXYSYCVY;
    public final File dUI84;
    public final File eLbhX59K;
    public final String eszJ2B0a;
    public final File ivfTYNl;
    public final File osx7Pl0E;
    public final File zDWsfFRp;

    public W7Cnq5(Context context) {
        String str;
        String strZDWsfFRp = JQAVH.eszJ2B0a.ivfTYNl(context).zDWsfFRp();
        this.eszJ2B0a = strZDWsfFRp;
        File filesDir = context.getFilesDir();
        this.aXYSYCVY = filesDir;
        if (c1pvtY()) {
            str = ".crashlytics.v3" + File.separator + sMxPLer(strZDWsfFRp);
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File fileRtsRj = rtsRj(new File(filesDir, str));
        this.eLbhX59K = fileRtsRj;
        this.zDWsfFRp = rtsRj(new File(fileRtsRj, "open-sessions"));
        this.ivfTYNl = rtsRj(new File(fileRtsRj, "reports"));
        this.osx7Pl0E = rtsRj(new File(fileRtsRj, "priority-reports"));
        this.dUI84 = rtsRj(new File(fileRtsRj, "native-reports"));
    }

    public static List bsO5Vo(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    public static boolean n84TFkA9(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                n84TFkA9(file2);
            }
        }
        return file.delete();
    }

    public static File oyaOvpOs(File file) {
        file.mkdirs();
        return file;
    }

    public static synchronized File rtsRj(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return file;
                }
                p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                file.delete();
            }
            if (!file.mkdirs()) {
                p579t.W7Cnq5.osx7Pl0E().zDWsfFRp("Could not create Crashlytics-specific directory: " + file);
            }
            return file;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static String sMxPLer(String str) {
        return str.length() > 40 ? HicDZW.mK94T(str) : str.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    public final void aXYSYCVY(String str) {
        File file = new File(this.aXYSYCVY, str);
        if (file.exists() && n84TFkA9(file)) {
            p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }

    public final boolean c1pvtY() {
        return !this.eszJ2B0a.isEmpty();
    }

    public File dUI84(String str) {
        return new File(this.eLbhX59K, str);
    }

    public final void eLbhX59K(final String str) {
        String[] list;
        if (!this.aXYSYCVY.exists() || (list = this.aXYSYCVY.list(new FilenameFilter() { // from class: C.XbU7b
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return str2.startsWith(str);
            }
        })) == null) {
            return;
        }
        for (String str2 : list) {
            aXYSYCVY(str2);
        }
    }

    public boolean ivfTYNl(String str) {
        return n84TFkA9(new File(this.zDWsfFRp, str));
    }

    public List jAM6dcNA(String str, FilenameFilter filenameFilter) {
        return bsO5Vo(mTWLV(str).listFiles(filenameFilter));
    }

    public final File mTWLV(String str) {
        return oyaOvpOs(new File(this.zDWsfFRp, str));
    }

    public List oZ7qYn(FilenameFilter filenameFilter) {
        return bsO5Vo(this.eLbhX59K.listFiles(filenameFilter));
    }

    public List osx7Pl0E() {
        return bsO5Vo(this.zDWsfFRp.list());
    }

    public File q1ORKN(String str) {
        return new File(this.osx7Pl0E, str);
    }

    public File qLLw0g(String str) {
        return oyaOvpOs(new File(mTWLV(str), SFMiYa.NATIVE));
    }

    public File rJCQt16(String str, String str2) {
        return new File(mTWLV(str), str2);
    }

    public File rjljd6i(String str) {
        return new File(this.dUI84, str);
    }

    public List uTIfLNK0() {
        return bsO5Vo(this.osx7Pl0E.listFiles());
    }

    public File uYRSwDm(String str) {
        return new File(this.ivfTYNl, str);
    }

    public List yxejkub() {
        return bsO5Vo(this.ivfTYNl.listFiles());
    }

    public void zDWsfFRp() {
        aXYSYCVY(".com.google.firebase.crashlytics");
        aXYSYCVY(".com.google.firebase.crashlytics-ndk");
        if (c1pvtY()) {
            aXYSYCVY(".com.google.firebase.crashlytics.files.v1");
            eLbhX59K(".com.google.firebase.crashlytics.files.v2" + File.pathSeparator);
        }
    }

    public List zPJpxWz() {
        return bsO5Vo(this.dUI84.listFiles());
    }
}
