package S0;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.AsyncTask;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI {
    public static final String ivfTYNl = "Lx1jI";
    public final BroadcastReceiver aXYSYCVY = new AAnYcst();
    public boolean eLbhX59K = false;
    public final Activity eszJ2B0a;
    public AsyncTask zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                if (intent.getIntExtra("plugged", -1) <= 0) {
                    Lx1jI.this.ivfTYNl();
                } else {
                    Lx1jI.this.zDWsfFRp();
                }
            }
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends AsyncTask {
        @Override // android.os.AsyncTask
        public Object doInBackground(Object... objArr) {
            try {
                Thread.sleep(300000L);
                String unused = Lx1jI.ivfTYNl;
                Lx1jI.this.eszJ2B0a.finish();
                return null;
            } catch (InterruptedException unused2) {
                return null;
            }
        }

        public MY3jR() {
        }
    }

    public Lx1jI(Activity activity) {
        this.eszJ2B0a = activity;
        ivfTYNl();
    }

    public synchronized void dUI84() {
        if (!this.eLbhX59K) {
            this.eszJ2B0a.registerReceiver(this.aXYSYCVY, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            this.eLbhX59K = true;
        }
        ivfTYNl();
    }

    public synchronized void ivfTYNl() {
        zDWsfFRp();
        MY3jR mY3jR = new MY3jR();
        this.zDWsfFRp = mY3jR;
        mY3jR.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
    }

    public void oZ7qYn() {
        zDWsfFRp();
    }

    public synchronized void osx7Pl0E() {
        zDWsfFRp();
        if (this.eLbhX59K) {
            this.eszJ2B0a.unregisterReceiver(this.aXYSYCVY);
            this.eLbhX59K = false;
        }
    }

    public final synchronized void zDWsfFRp() {
        AsyncTask asyncTask = this.zDWsfFRp;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.zDWsfFRp = null;
        }
    }
}
