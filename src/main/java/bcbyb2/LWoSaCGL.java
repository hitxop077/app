package bcbyb2;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LWoSaCGL {
    public final Context eszJ2B0a;

    public LWoSaCGL(Context context) {
        f5zilcb.VVpVRy.uTIfLNK0(context);
        this.eszJ2B0a = context;
    }

    public final IBinder aXYSYCVY(Intent intent) {
        if (intent == null) {
            zPJpxWz().gA0EO().eszJ2B0a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new BlcPEwBI(YTT5ppK.zPJpxWz(this.eszJ2B0a));
        }
        zPJpxWz().d3penA().aXYSYCVY("onBind received unknown action", action);
        return null;
    }

    public final boolean dUI84(final JobParameters jobParameters) {
        final O4dWSEah o4dWSEahDUI84 = RwTuuqnz.eszJ2B0a(this.eszJ2B0a, null, null).dUI84();
        String string = jobParameters.getExtras().getString("action");
        o4dWSEahDUI84.ceTXybVl().aXYSYCVY("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        osx7Pl0E(new Runnable() { // from class: bcbyb2.O19iBnVu
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.ivfTYNl(o4dWSEahDUI84, jobParameters);
            }
        });
        return true;
    }

    public final void eLbhX59K() {
        RwTuuqnz.eszJ2B0a(this.eszJ2B0a, null, null).dUI84().ceTXybVl().eszJ2B0a("Local AppMeasurementService is starting up");
    }

    public final int eszJ2B0a(final Intent intent, int i10, final int i11) {
        final O4dWSEah o4dWSEahDUI84 = RwTuuqnz.eszJ2B0a(this.eszJ2B0a, null, null).dUI84();
        if (intent == null) {
            o4dWSEahDUI84.d3penA().eszJ2B0a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        o4dWSEahDUI84.ceTXybVl().eLbhX59K("Local AppMeasurementService called. startId, action", Integer.valueOf(i11), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            osx7Pl0E(new Runnable() { // from class: bcbyb2.S8B65
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.zDWsfFRp(i11, o4dWSEahDUI84, intent);
                }
            });
        }
        return 2;
    }

    public final /* synthetic */ void ivfTYNl(O4dWSEah o4dWSEah, JobParameters jobParameters) {
        o4dWSEah.ceTXybVl().eszJ2B0a("AppMeasurementJobService processed last upload request.");
        ((OF8EsBO) this.eszJ2B0a).oZ7qYn(jobParameters, false);
    }

    public final void oZ7qYn() {
        RwTuuqnz.eszJ2B0a(this.eszJ2B0a, null, null).dUI84().ceTXybVl().eszJ2B0a("Local AppMeasurementService is shutting down");
    }

    public final void osx7Pl0E(Runnable runnable) {
        YTT5ppK yTT5ppKZPJpxWz = YTT5ppK.zPJpxWz(this.eszJ2B0a);
        yTT5ppKZPJpxWz.qLLw0g().nyeBEo(new TBnnG9V(this, yTT5ppKZPJpxWz, runnable));
    }

    public final boolean qLLw0g(Intent intent) {
        if (intent == null) {
            zPJpxWz().gA0EO().eszJ2B0a("onUnbind called with null intent");
            return true;
        }
        zPJpxWz().ceTXybVl().aXYSYCVY("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    public final /* synthetic */ void zDWsfFRp(int i10, O4dWSEah o4dWSEah, Intent intent) {
        if (((OF8EsBO) this.eszJ2B0a).osx7Pl0E(i10)) {
            o4dWSEah.ceTXybVl().aXYSYCVY("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i10));
            zPJpxWz().ceTXybVl().eszJ2B0a("Completed wakeful intent.");
            ((OF8EsBO) this.eszJ2B0a).dUI84(intent);
        }
    }

    public final O4dWSEah zPJpxWz() {
        return RwTuuqnz.eszJ2B0a(this.eszJ2B0a, null, null).dUI84();
    }

    public final void rjljd6i(Intent intent) {
        if (intent == null) {
            zPJpxWz().gA0EO().eszJ2B0a(DxFIWmn.MiVLTrnTl);
        } else {
            zPJpxWz().ceTXybVl().aXYSYCVY("onRebind called. action", intent.getAction());
        }
    }
}
