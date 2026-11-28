package q9zeiwup;

import a4dh7ol.HicDZW;
import android.content.Context;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.tasks.Task;
import f5zilcb.Gyx10a;
import f5zilcb.NUIvmoc;
import jcwfs78.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends com.google.android.gms.common.api.LNd998w implements Gyx10a {
    public static final com.google.android.gms.common.api.MY3jR.AbstractC0848MY3jR q1ORKN;
    public static final com.google.android.gms.common.api.MY3jR.W7Cnq5 qLLw0g;
    public static final com.google.android.gms.common.api.MY3jR uTIfLNK0;

    static {
        com.google.android.gms.common.api.MY3jR.W7Cnq5 w7Cnq5 = new com.google.android.gms.common.api.MY3jR.W7Cnq5();
        qLLw0g = w7Cnq5;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        q1ORKN = rfq3aa8;
        uTIfLNK0 = new com.google.android.gms.common.api.MY3jR("ClientTelemetry.API", rfq3aa8, w7Cnq5);
    }

    public LNd998w(Context context, NUIvmoc nUIvmoc) {
        super(context, uTIfLNK0, nUIvmoc, com.google.android.gms.common.api.LNd998w.MY3jR.eLbhX59K);
    }

    @Override // f5zilcb.Gyx10a
    public final Task osx7Pl0E(final TelemetryData telemetryData) {
        JmXmcSi.MY3jR mY3jRELbhX59K = JmXmcSi.eLbhX59K();
        mY3jRELbhX59K.zDWsfFRp(ir9vwy.LNd998w.eszJ2B0a);
        mY3jRELbhX59K.eLbhX59K(false);
        mY3jRELbhX59K.aXYSYCVY(new jcwfs78.Gyx10a() { // from class: q9zeiwup.AAnYcst
            @Override // jcwfs78.Gyx10a
            public final void accept(Object obj, Object obj2) {
                com.google.android.gms.common.api.MY3jR.W7Cnq5 w7Cnq5 = LNd998w.qLLw0g;
                ((MY3jR) ((N1vNRFSd) obj).ceTXybVl()).mnnFu(telemetryData);
                ((HicDZW) obj2).eLbhX59K(null);
            }
        });
        return uYRSwDm(mY3jRELbhX59K.eszJ2B0a());
    }
}
