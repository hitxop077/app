package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.lifecycle.LifecycleService;
import androidx.work.H8UuVVi;
import androidx.work.impl.utils.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class SystemAlarmService extends LifecycleService implements LNd998w.RFQ3AA8 {
    public static final String zYD7SXW6 = H8UuVVi.rjljd6i("SystemAlarmService");
    public boolean gmzPK;
    public LNd998w vo5p9AUA;

    @Override // androidx.work.impl.background.systemalarm.LNd998w.RFQ3AA8
    public void aXYSYCVY() {
        this.gmzPK = true;
        H8UuVVi.ivfTYNl().eszJ2B0a(zYD7SXW6, "All commands completed in dispatcher");
        AfGFIA.eszJ2B0a();
        stopSelf();
    }

    public final void ivfTYNl() {
        LNd998w lNd998w = new LNd998w(this);
        this.vo5p9AUA = lNd998w;
        lNd998w.uTIfLNK0(this);
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        ivfTYNl();
        this.gmzPK = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.gmzPK = true;
        this.vo5p9AUA.qLLw0g();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.gmzPK) {
            H8UuVVi.ivfTYNl().osx7Pl0E(zYD7SXW6, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            this.vo5p9AUA.qLLw0g();
            ivfTYNl();
            this.gmzPK = false;
        }
        if (intent == null) {
            return 3;
        }
        this.vo5p9AUA.aXYSYCVY(intent, i11);
        return 3;
    }
}
