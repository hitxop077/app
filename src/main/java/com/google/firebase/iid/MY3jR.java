package com.google.firebase.iid;

import android.util.Log;
import android.util.Pair;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public final Map aXYSYCVY = new androidx.collection.MY3jR();
    public final Executor eszJ2B0a;

    /* JADX INFO: renamed from: com.google.firebase.iid.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0885MY3jR {
        Task start();
    }

    public MY3jR(Executor executor) {
        this.eszJ2B0a = executor;
    }

    public final /* synthetic */ Task aXYSYCVY(Pair pair, Task task) {
        synchronized (this) {
            this.aXYSYCVY.remove(pair);
        }
        return task;
    }

    public synchronized Task eszJ2B0a(String str, String str2, InterfaceC0885MY3jR interfaceC0885MY3jR) {
        final Pair pair = new Pair(str, str2);
        Task task = (Task) this.aXYSYCVY.get(pair);
        if (task != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                new StringBuilder(String.valueOf(pair).length() + 29);
            }
            return task;
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            new StringBuilder(String.valueOf(pair).length() + 24);
        }
        Task taskQ1ORKN = interfaceC0885MY3jR.start().q1ORKN(this.eszJ2B0a, new a4dh7ol.RFQ3AA8(this, pair) { // from class: O.NUIvmoc
            public final Pair aXYSYCVY;
            public final com.google.firebase.iid.MY3jR eszJ2B0a;

            {
                this.eszJ2B0a = this;
                this.aXYSYCVY = pair;
            }

            @Override // a4dh7ol.RFQ3AA8
            public Object eszJ2B0a(Task task2) {
                this.eszJ2B0a.aXYSYCVY(this.aXYSYCVY, task2);
                return task2;
            }
        });
        this.aXYSYCVY.put(pair, taskQ1ORKN);
        return taskQ1ORKN;
    }
}
