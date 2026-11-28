package net.one97.paytm;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.util.Base64;
import androidx.core.content.FileProvider;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CSTH5FileUtil {
    private static final String TAG = "CSTH5FileUtil";

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Runnable {
        public String njNibPNp;
        public final WeakReference vo5p9AUA;

        public MY3jR(String str, Activity activity) {
            this.njNibPNp = str;
            this.vo5p9AUA = new WeakReference(activity);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject(this.njNibPNp);
                CSTH5FileUtil.saveImageToStorage(String.valueOf(jSONObject.get("fileData")), String.valueOf(jSONObject.get(HawkEyeUtils.FILE_NAME)), String.valueOf(jSONObject.get("fileType")), this.vo5p9AUA);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public static /* synthetic */ void eszJ2B0a(Intent intent, Activity activity) {
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            activity.startActivity(intent);
        }
    }

    private static void openFile(String str, String str2, WeakReference<Activity> weakReference) {
        File file;
        File file2 = new File(weakReference.get().getExternalFilesDir(Environment.DIRECTORY_PICTURES), "Paytm");
        if (str.contains(p497q7.SFMiYa.ATTACHMENT_TYPE_PDF)) {
            file = new File(file2, str2 + ".pdf");
        } else {
            file = new File(file2, str2 + ".jpg");
        }
        final Activity activity = weakReference.get();
        if (activity != null) {
            final Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(FileProvider.oZ7qYn(activity, activity.getApplicationContext().getPackageName() + ".provider", file));
            intent.addFlags(1);
            activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.TPlO3
                @Override // java.lang.Runnable
                public final void run() {
                    CSTH5FileUtil.eszJ2B0a(intent, activity);
                }
            });
        }
    }

    public static boolean saveAttachmentToStorage(String str, String str2, String str3, WeakReference<Activity> weakReference) {
        File file = new File(weakReference.get().getExternalFilesDir(Environment.DIRECTORY_PICTURES), "Paytm");
        File file2 = new File(file, str3 + ".pdf");
        try {
            if (!file.exists()) {
                file.mkdir();
            }
            if (!file2.exists()) {
                file2.createNewFile();
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    fileOutputStream.write(Base64.decode(str, 2));
                    fileOutputStream.flush();
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
            openFile(str2, str3, weakReference);
            return true;
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    public static boolean saveImageToStorage(String str, String str2, String str3, WeakReference<Activity> weakReference) {
        if (str3.contains(p497q7.SFMiYa.ATTACHMENT_TYPE_PDF)) {
            return saveAttachmentToStorage(str, str3, str2, weakReference);
        }
        if (str3.contains("image")) {
            File file = new File(weakReference.get().getExternalFilesDir(Environment.DIRECTORY_PICTURES), "Paytm");
            File file2 = new File(file, str2 + ".jpg");
            try {
                if (!file.exists()) {
                    file.mkdir();
                }
                if (!file2.exists()) {
                    file2.createNewFile();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new ByteArrayInputStream(Base64.decode(str, 2)));
                    bitmapDecodeStream.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    bitmapDecodeStream.recycle();
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    fileOutputStream.close();
                    openFile(str3, str2, weakReference);
                    return true;
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return false;
    }

    public void saveFileToStorage(String str, Activity activity) {
        new Thread(new MY3jR(str, activity)).start();
    }
}
