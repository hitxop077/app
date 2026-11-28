package U0;

import android.content.Context;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.preference.PreferenceManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements Camera.AutoFocusCallback {
    public static final Collection osx7Pl0E;
    public boolean aXYSYCVY;
    public final boolean eLbhX59K;
    public boolean eszJ2B0a;
    public AsyncTask ivfTYNl;
    public final Camera zDWsfFRp;

    /* JADX INFO: renamed from: U0.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class AsyncTaskC0196MY3jR extends AsyncTask {
        @Override // android.os.AsyncTask
        public Object doInBackground(Object... objArr) {
            try {
                Thread.sleep(2000L);
            } catch (InterruptedException unused) {
            }
            MY3jR.this.eLbhX59K();
            return null;
        }

        public AsyncTaskC0196MY3jR() {
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        osx7Pl0E = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    public MY3jR(Context context, Camera camera) {
        this.zDWsfFRp = camera;
        this.eLbhX59K = PreferenceManager.getDefaultSharedPreferences(context).getBoolean("preferences_auto_focus", true) && osx7Pl0E.contains(camera.getParameters().getFocusMode());
        eLbhX59K();
    }

    public final synchronized void aXYSYCVY() {
        try {
            AsyncTask asyncTask = this.ivfTYNl;
            if (asyncTask != null) {
                if (asyncTask.getStatus() != AsyncTask.Status.FINISHED) {
                    this.ivfTYNl.cancel(true);
                }
                this.ivfTYNl = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void eLbhX59K() {
        if (this.eLbhX59K) {
            this.ivfTYNl = null;
            if (!this.eszJ2B0a && !this.aXYSYCVY) {
                try {
                    this.zDWsfFRp.autoFocus(this);
                    this.aXYSYCVY = true;
                } catch (RuntimeException unused) {
                    eszJ2B0a();
                }
            }
        }
    }

    public final synchronized void eszJ2B0a() {
        if (!this.eszJ2B0a && this.ivfTYNl == null) {
            AsyncTaskC0196MY3jR asyncTaskC0196MY3jR = new AsyncTaskC0196MY3jR();
            try {
                asyncTaskC0196MY3jR.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
                this.ivfTYNl = asyncTaskC0196MY3jR;
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public synchronized void onAutoFocus(boolean z10, Camera camera) {
        this.aXYSYCVY = false;
        eszJ2B0a();
    }

    public synchronized void zDWsfFRp() {
        this.eszJ2B0a = true;
        if (this.eLbhX59K) {
            aXYSYCVY();
            try {
                this.zDWsfFRp.cancelAutoFocus();
            } catch (RuntimeException unused) {
            }
        }
    }
}
