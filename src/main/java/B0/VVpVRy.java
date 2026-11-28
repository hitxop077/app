package B0;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VVpVRy {
    public static final p489q.RFQ3AA8 aXYSYCVY = p489q.RFQ3AA8.eLbhX59K(VVpVRy.class).aXYSYCVY(p489q.Gyx10a.qLLw0g(HicDZW.class)).aXYSYCVY(p489q.Gyx10a.qLLw0g(Context.class)).osx7Pl0E(new p489q.W7Cnq5() { // from class: B0.GMtmhHQ
        @Override // p489q.W7Cnq5
        public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
            return new VVpVRy((Context) lNd998w.eszJ2B0a(Context.class));
        }
    }).zDWsfFRp();
    public final Context eszJ2B0a;

    public VVpVRy(Context context) {
        this.eszJ2B0a = context;
    }

    public final SharedPreferences aXYSYCVY() {
        return this.eszJ2B0a.getSharedPreferences("com.google.mlkit.internal", 0);
    }

    public synchronized String eszJ2B0a() {
        String string = aXYSYCVY().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        aXYSYCVY().edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }
}
