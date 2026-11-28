package p399n;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import f5zilcb.VVpVRy;
import java.lang.ref.WeakReference;
import p459p.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {
    public static WeakReference eszJ2B0a;

    public static synchronized RFQ3AA8 eszJ2B0a(Context context) {
        VVpVRy.uTIfLNK0(context);
        WeakReference weakReference = eszJ2B0a;
        RFQ3AA8 rfq3aa8 = weakReference == null ? null : (RFQ3AA8) weakReference.get();
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Gyx10a gyx10a = new Gyx10a(context.getApplicationContext());
        eszJ2B0a = new WeakReference(gyx10a);
        return gyx10a;
    }

    public abstract Task aXYSYCVY(GU39Hcg... gU39HcgArr);
}
