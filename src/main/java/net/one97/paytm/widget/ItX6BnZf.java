package net.one97.paytm.widget;

import android.content.Context;
import android.os.AsyncTask;
import com.android.volley.Cache;
import com.android.volley.toolbox.DiskBasedCache;
import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class ItX6BnZf {
    public Cache eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ Context njNibPNp;

        public MY3jR(Context context) {
            this.njNibPNp = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ItX6BnZf.this) {
                try {
                    File file = new File(this.njNibPNp.getCacheDir().getPath() + File.separator + "paytm-webview-cache");
                    if (!file.exists()) {
                        file.mkdir();
                    }
                    ItX6BnZf.this.eszJ2B0a = new DiskBasedCache(file, 5242880);
                    ItX6BnZf.this.eszJ2B0a.initialize();
                    ItX6BnZf.this.notifyAll();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public ItX6BnZf(Context context) {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new MY3jR(context));
    }

    public Cache.Entry eLbhX59K(String str) {
        ivfTYNl();
        Cache cache = this.eszJ2B0a;
        if (cache != null) {
            return cache.get(str);
        }
        return null;
    }

    public final void ivfTYNl() {
        synchronized (this) {
            while (this.eszJ2B0a == null) {
                try {
                    wait();
                } catch (InterruptedException e10) {
                    e10.getMessage();
                }
            }
        }
    }

    public void zDWsfFRp(String str, byte[] bArr, String str2) {
        ivfTYNl();
        if (this.eszJ2B0a != null) {
            Cache.Entry entry = new Cache.Entry();
            entry.data = bArr;
            entry.etag = str2;
            this.eszJ2B0a.put(str, entry);
        }
    }
}
