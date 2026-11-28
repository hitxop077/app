package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static Context eszJ2B0a(Context context) {
            return context.createDeviceProtectedStorageContext();
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0677MY3jR {
        public static File eszJ2B0a(Context context) {
            return context.getCodeCacheDir();
        }
    }

    public static void aXYSYCVY(Context context, ProfileInstallReceiver.MY3jR mY3jR) {
        if (eszJ2B0a(Build.VERSION.SDK_INT >= 34 ? AAnYcst.eszJ2B0a(context).getCacheDir() : C0677MY3jR.eszJ2B0a(AAnYcst.eszJ2B0a(context)))) {
            mY3jR.eszJ2B0a(14, null);
        } else {
            mY3jR.eszJ2B0a(15, null);
        }
    }

    public static boolean eszJ2B0a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z10 = true;
        for (File file2 : fileArrListFiles) {
            z10 = eszJ2B0a(file2) && z10;
        }
        return z10;
    }
}
