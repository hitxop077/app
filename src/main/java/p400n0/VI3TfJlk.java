package p400n0;

import android.content.Context;
import com.google.firebase.remoteconfig.internal.AAnYcst;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VI3TfJlk {
    public static final Map eLbhX59K = new HashMap();
    public final String aXYSYCVY;
    public final Context eszJ2B0a;

    public VI3TfJlk(Context context, String str) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = str;
    }

    public static synchronized VI3TfJlk eLbhX59K(Context context, String str) {
        Map map;
        try {
            map = eLbhX59K;
            if (!map.containsKey(str)) {
                map.put(str, new VI3TfJlk(context, str));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (VI3TfJlk) map.get(str);
    }

    public String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public synchronized Void eszJ2B0a() {
        this.eszJ2B0a.deleteFile(this.aXYSYCVY);
        return null;
    }

    public synchronized Void ivfTYNl(AAnYcst aAnYcst) {
        FileOutputStream fileOutputStreamOpenFileOutput = this.eszJ2B0a.openFileOutput(this.aXYSYCVY, 0);
        try {
            fileOutputStreamOpenFileOutput.write(aAnYcst.toString().getBytes("UTF-8"));
            fileOutputStreamOpenFileOutput.close();
        } catch (Throwable th2) {
            fileOutputStreamOpenFileOutput.close();
            throw th2;
        }
        return null;
    }

    public synchronized AAnYcst zDWsfFRp() {
        FileInputStream fileInputStreamOpenFileInput;
        Throwable th2;
        try {
            try {
                fileInputStreamOpenFileInput = this.eszJ2B0a.openFileInput(this.aXYSYCVY);
                try {
                    int iAvailable = fileInputStreamOpenFileInput.available();
                    byte[] bArr = new byte[iAvailable];
                    fileInputStreamOpenFileInput.read(bArr, 0, iAvailable);
                    AAnYcst aAnYcstAXYSYCVY = AAnYcst.aXYSYCVY(new JSONObject(new String(bArr, "UTF-8")));
                    fileInputStreamOpenFileInput.close();
                    return aAnYcstAXYSYCVY;
                } catch (FileNotFoundException | JSONException unused) {
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    return null;
                } catch (Throwable th3) {
                    th2 = th3;
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    throw th2;
                }
            } catch (FileNotFoundException | JSONException unused2) {
                fileInputStreamOpenFileInput = null;
            } catch (Throwable th4) {
                fileInputStreamOpenFileInput = null;
                th2 = th4;
            }
        } catch (Throwable th5) {
            throw th5;
        }
    }
}
