package hby71;

import android.os.AsyncTask;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS extends AsyncTask {
    public final File aXYSYCVY;
    public final MY3jR eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(File file);
    }

    public Bv3FS(String uriStr, File destFile, MY3jR onSuccess) {
        Intrinsics.checkNotNullParameter(uriStr, "uriStr");
        Intrinsics.checkNotNullParameter(destFile, "destFile");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.eszJ2B0a = uriStr;
        this.aXYSYCVY = destFile;
        this.eLbhX59K = onSuccess;
    }

    public void aXYSYCVY(boolean z10) {
        if (!btgy23u.MY3jR.zDWsfFRp(this) && z10) {
            try {
                this.eLbhX59K.eszJ2B0a(this.aXYSYCVY);
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, this);
            }
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            return eszJ2B0a((String[]) objArr);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public Boolean eszJ2B0a(String... args) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(args, "args");
            try {
                URL url = new URL(this.eszJ2B0a);
                int contentLength = ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection())).getContentLength();
                DataInputStream dataInputStream = new DataInputStream(FirebasePerfUrlConnection.openStream(url));
                byte[] bArr = new byte[contentLength];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
                DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.aXYSYCVY));
                dataOutputStream.write(bArr);
                dataOutputStream.flush();
                dataOutputStream.close();
                return Boolean.TRUE;
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            aXYSYCVY(((Boolean) obj).booleanValue());
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
