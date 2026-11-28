package d0jit6e;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class XbU7b {
    public W7Cnq5 aXYSYCVY;
    public W7Cnq5 eLbhX59K;
    public final Context eszJ2B0a;

    public XbU7b(Context context) {
        this.eszJ2B0a = context;
        if (Build.VERSION.SDK_INT >= 35) {
            this.eLbhX59K = new LNd998w(context);
        }
        this.aXYSYCVY = aXYSYCVY();
    }

    public final W7Cnq5 aXYSYCVY() {
        String string;
        try {
            ServiceInfo[] serviceInfoArr = this.eszJ2B0a.getPackageManager().getPackageInfo(this.eszJ2B0a.getPackageName(), 132).services;
            if (serviceInfoArr == null) {
                return null;
            }
            String str = null;
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                    if (str != null) {
                        throw new IllegalStateException("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                    }
                    str = string;
                }
            }
            if (str == null) {
                return null;
            }
            return eLbhX59K(str);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final W7Cnq5 eLbhX59K(String str) {
        try {
            return (W7Cnq5) Class.forName(str).getConstructor(Context.class).newInstance(this.eszJ2B0a);
        } catch (Exception e10) {
            throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e10);
        }
    }

    public N1vNRFSd eszJ2B0a(String str) {
        ArrayList arrayList = new ArrayList();
        W7Cnq5 w7Cnq5 = this.aXYSYCVY;
        if (w7Cnq5 != null) {
            arrayList.add(w7Cnq5.eszJ2B0a(str));
        }
        W7Cnq5 w7Cnq6 = this.eLbhX59K;
        if (w7Cnq6 != null) {
            try {
                arrayList.add(w7Cnq6.eszJ2B0a(str));
            } catch (UnsupportedOperationException unused) {
            }
        }
        return new MY3jR(arrayList);
    }
}
