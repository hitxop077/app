package com.google.firebase.messaging;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class BgOcqi {
    public final Map aXYSYCVY = new androidx.collection.MY3jR();
    public final Executor eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        Task start();
    }

    public BgOcqi(Executor executor) {
        this.eszJ2B0a = executor;
    }

    public static /* synthetic */ Task eszJ2B0a(BgOcqi bgOcqi, String str, Task task) {
        synchronized (bgOcqi) {
            bgOcqi.aXYSYCVY.remove(str);
        }
        return task;
    }

    public synchronized Task aXYSYCVY(final String str, MY3jR mY3jR) {
        Task task = (Task) this.aXYSYCVY.get(str);
        if (task != null) {
            Log.isLoggable("FirebaseMessaging", 3);
            return task;
        }
        Log.isLoggable("FirebaseMessaging", 3);
        Task taskQ1ORKN = mY3jR.start().q1ORKN(this.eszJ2B0a, new a4dh7ol.RFQ3AA8() { // from class: com.google.firebase.messaging.CWlPQz9u
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task2) {
                return BgOcqi.eszJ2B0a(this.eszJ2B0a, str, task2);
            }
        });
        this.aXYSYCVY.put(str, taskQ1ORKN);
        return taskQ1ORKN;
    }
}
