package B0;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW {
    public static final Object aXYSYCVY = new Object();
    public static HicDZW eLbhX59K;
    public p489q.SFMiYa eszJ2B0a;

    public static HicDZW eLbhX59K() {
        HicDZW hicDZW;
        synchronized (aXYSYCVY) {
            f5zilcb.VVpVRy.jAM6dcNA(eLbhX59K != null, "MlKitContext has not been initialized");
            hicDZW = (HicDZW) f5zilcb.VVpVRy.uTIfLNK0(eLbhX59K);
        }
        return hicDZW;
    }

    public static HicDZW ivfTYNl(Context context, Executor executor) {
        HicDZW hicDZW;
        synchronized (aXYSYCVY) {
            f5zilcb.VVpVRy.jAM6dcNA(eLbhX59K == null, "MlKitContext is already initialized");
            HicDZW hicDZW2 = new HicDZW();
            eLbhX59K = hicDZW2;
            Context contextOsx7Pl0E = osx7Pl0E(context);
            p489q.SFMiYa sFMiYaIvfTYNl = p489q.SFMiYa.uTIfLNK0(executor).zDWsfFRp(p489q.XbU7b.eLbhX59K(contextOsx7Pl0E, MlKitComponentDiscoveryService.class).aXYSYCVY()).aXYSYCVY(p489q.RFQ3AA8.rJCQt16(contextOsx7Pl0E, Context.class, new Class[0])).aXYSYCVY(p489q.RFQ3AA8.rJCQt16(hicDZW2, HicDZW.class, new Class[0])).ivfTYNl();
            hicDZW2.eszJ2B0a = sFMiYaIvfTYNl;
            sFMiYaIvfTYNl.mTWLV(true);
            hicDZW = eLbhX59K;
        }
        return hicDZW;
    }

    public static Context osx7Pl0E(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    public static HicDZW zDWsfFRp(Context context) {
        HicDZW hicDZWIvfTYNl;
        synchronized (aXYSYCVY) {
            hicDZWIvfTYNl = ivfTYNl(context, a4dh7ol.JQAVH.eszJ2B0a);
        }
        return hicDZWIvfTYNl;
    }

    public Context aXYSYCVY() {
        return (Context) eszJ2B0a(Context.class);
    }

    public Object eszJ2B0a(Class cls) {
        f5zilcb.VVpVRy.jAM6dcNA(eLbhX59K == this, "MlKitContext has been deleted");
        f5zilcb.VVpVRy.uTIfLNK0(this.eszJ2B0a);
        return this.eszJ2B0a.eszJ2B0a(cls);
    }
}
