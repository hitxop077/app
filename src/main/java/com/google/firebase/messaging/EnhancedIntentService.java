package com.google.firebase.messaging;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnhancedIntentService extends Service {
    static final long MESSAGE_TIMEOUT_S = 20;
    private static final String TAG = "EnhancedIntentService";
    private Binder binder;
    private int lastStartId;
    final ExecutorService executor = SFMiYa.zDWsfFRp();
    private final Object lock = new Object();
    private int runningTasks = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements IJQvNt.MY3jR {
        public MY3jR() {
        }

        @Override // com.google.firebase.messaging.IJQvNt.MY3jR
        public Task eszJ2B0a(Intent intent) {
            return EnhancedIntentService.this.zDWsfFRp(intent);
        }
    }

    public static /* synthetic */ void eszJ2B0a(EnhancedIntentService enhancedIntentService, Intent intent, a4dh7ol.HicDZW hicDZW) {
        enhancedIntentService.getClass();
        try {
            enhancedIntentService.handleIntent(intent);
        } finally {
            hicDZW.eLbhX59K(null);
        }
    }

    public final void eLbhX59K(Intent intent) {
        if (intent != null) {
            Q5YIo.eLbhX59K(intent);
        }
        synchronized (this.lock) {
            try {
                int i10 = this.runningTasks - 1;
                this.runningTasks = i10;
                if (i10 == 0) {
                    stopSelfResultHook(this.lastStartId);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract void handleIntent(Intent intent);

    public boolean handleIntentOnMainThread(Intent intent) {
        return false;
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            Log.isLoggable(TAG, 3);
            if (this.binder == null) {
                this.binder = new IJQvNt(new MY3jR());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.binder;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.executor.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i10, int i11) {
        synchronized (this.lock) {
            this.lastStartId = i11;
            this.runningTasks++;
        }
        Intent startCommandIntent = getStartCommandIntent(intent);
        if (startCommandIntent == null) {
            eLbhX59K(intent);
            return 2;
        }
        Task taskZDWsfFRp = zDWsfFRp(startCommandIntent);
        if (taskZDWsfFRp.rJCQt16()) {
            eLbhX59K(intent);
            return 2;
        }
        taskZDWsfFRp.eLbhX59K(new x5f8mmu.VVpVRy(), new OnCompleteListener() { // from class: com.google.firebase.messaging.W7Cnq5
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.njNibPNp.eLbhX59K(intent);
            }
        });
        return 3;
    }

    public boolean stopSelfResultHook(int i10) {
        return stopSelfResult(i10);
    }

    public final Task zDWsfFRp(final Intent intent) {
        if (handleIntentOnMainThread(intent)) {
            return a4dh7ol.Lx1jI.osx7Pl0E(null);
        }
        final a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.executor.execute(new Runnable() { // from class: com.google.firebase.messaging.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                EnhancedIntentService.eszJ2B0a(this.njNibPNp, intent, hicDZW);
            }
        });
        return hicDZW.eszJ2B0a();
    }

    public Intent getStartCommandIntent(Intent intent) {
        return intent;
    }
}
