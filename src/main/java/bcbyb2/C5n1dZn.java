package bcbyb2;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class C5n1dZn {
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(Context context, Intent intent);
    }

    public C5n1dZn(MY3jR mY3jR) {
        f5zilcb.VVpVRy.uTIfLNK0(mY3jR);
        this.eszJ2B0a = mY3jR;
    }

    public final void eszJ2B0a(Context context, Intent intent) {
        O4dWSEah o4dWSEahDUI84 = RwTuuqnz.eszJ2B0a(context, null, null).dUI84();
        if (intent == null) {
            o4dWSEahDUI84.d3penA().eszJ2B0a("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        o4dWSEahDUI84.ceTXybVl().aXYSYCVY("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                o4dWSEahDUI84.d3penA().eszJ2B0a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            o4dWSEahDUI84.ceTXybVl().eszJ2B0a("Starting wakeful intent.");
            this.eszJ2B0a.eszJ2B0a(context, className);
        }
    }
}
