package cyb88c;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import java.io.File;
import java.io.FileOutputStream;
import vtiwnr1.Lx1jI;
import vtiwnr1.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class N1vNRFSd {
    public final Bitmap aXYSYCVY;
    public final AsyncTask dUI84 = new MY3jR();
    public final String eLbhX59K;
    public final Context eszJ2B0a;
    public final String ivfTYNl;
    public AAnYcst osx7Pl0E;
    public final Lx1jI zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AsyncTask {
        public MY3jR() {
        }

        public final long aXYSYCVY() {
            try {
                return N1vNRFSd.this.eszJ2B0a.getPackageManager().getPackageInfo(N1vNRFSd.this.eszJ2B0a.getPackageName(), 0).lastUpdateTime;
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            if (N1vNRFSd.this.osx7Pl0E == null || isCancelled()) {
                return;
            }
            N1vNRFSd.this.osx7Pl0E.eszJ2B0a(bool.booleanValue());
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(Void... voidArr) {
            Boolean boolValueOf;
            if (isCancelled()) {
                return Boolean.FALSE;
            }
            File file = new File(N1vNRFSd.this.eszJ2B0a.getFilesDir(), "twa_splash");
            if (!file.exists() && !file.mkdir()) {
                return Boolean.FALSE;
            }
            File file2 = new File(file, "splash_image.png");
            SharedPreferences sharedPreferences = N1vNRFSd.this.eszJ2B0a.getSharedPreferences("splashImagePrefs", 0);
            long jAXYSYCVY = aXYSYCVY();
            if (file2.exists() && jAXYSYCVY == sharedPreferences.getLong("lastUpdateTime", 0L)) {
                return Boolean.valueOf(zDWsfFRp(file2));
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    if (isCancelled()) {
                        boolValueOf = Boolean.FALSE;
                    } else {
                        N1vNRFSd.this.aXYSYCVY.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        sharedPreferences.edit().putLong("lastUpdateTime", jAXYSYCVY).commit();
                        boolValueOf = isCancelled() ? Boolean.FALSE : Boolean.valueOf(zDWsfFRp(file2));
                    }
                    fileOutputStream.close();
                    return boolValueOf;
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }

        public final boolean zDWsfFRp(File file) {
            return VI3TfJlk.aXYSYCVY(N1vNRFSd.this.eszJ2B0a, file, N1vNRFSd.this.eLbhX59K, N1vNRFSd.this.ivfTYNl, N1vNRFSd.this.zDWsfFRp);
        }
    }

    public N1vNRFSd(Context context, Bitmap bitmap, String str, Lx1jI lx1jI, String str2) {
        this.eszJ2B0a = context.getApplicationContext();
        this.aXYSYCVY = bitmap;
        this.eLbhX59K = str;
        this.zDWsfFRp = lx1jI;
        this.ivfTYNl = str2;
    }

    public void dUI84() {
        this.dUI84.cancel(true);
        this.osx7Pl0E = null;
    }

    public void oZ7qYn(AAnYcst aAnYcst) {
        this.osx7Pl0E = aAnYcst;
        this.dUI84.execute(new Void[0]);
    }
}
