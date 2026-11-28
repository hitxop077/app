package a3q01h;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Lx1jI implements N1vNRFSd {
    public final HicDZW aXYSYCVY;
    public final Map eLbhX59K;
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public Map aXYSYCVY = null;
        public final Context eszJ2B0a;

        public MY3jR(Context context) {
            this.eszJ2B0a = context;
        }

        public static Bundle zDWsfFRp(Context context) {
            ServiceInfo serviceInfo;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128)) == null) {
                    return null;
                }
                return serviceInfo.metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        public LNd998w aXYSYCVY(String str) {
            String str2 = (String) eLbhX59K().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (LNd998w) Class.forName(str2).asSubclass(LNd998w.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException unused) {
                String.format("Class %s is not found.", str2);
                return null;
            } catch (IllegalAccessException unused2) {
                String.format("Could not instantiate %s.", str2);
                return null;
            } catch (InstantiationException unused3) {
                String.format("Could not instantiate %s.", str2);
                return null;
            } catch (NoSuchMethodException unused4) {
                String.format("Could not instantiate %s", str2);
                return null;
            } catch (InvocationTargetException unused5) {
                String.format("Could not instantiate %s", str2);
                return null;
            }
        }

        public final Map eLbhX59K() {
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = eszJ2B0a(this.eszJ2B0a);
            }
            return this.aXYSYCVY;
        }

        public final Map eszJ2B0a(Context context) {
            Bundle bundleZDWsfFRp = zDWsfFRp(context);
            if (bundleZDWsfFRp == null) {
                return Collections.EMPTY_MAP;
            }
            HashMap map = new HashMap();
            for (String str : bundleZDWsfFRp.keySet()) {
                Object obj = bundleZDWsfFRp.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            map.put(strTrim, str.substring(8));
                        }
                    }
                }
            }
            return map;
        }
    }

    public Lx1jI(Context context, HicDZW hicDZW) {
        this(new MY3jR(context), hicDZW);
    }

    @Override // a3q01h.N1vNRFSd
    public synchronized VVpVRy get(String str) {
        if (this.eLbhX59K.containsKey(str)) {
            return (VVpVRy) this.eLbhX59K.get(str);
        }
        LNd998w lNd998wAXYSYCVY = this.eszJ2B0a.aXYSYCVY(str);
        if (lNd998wAXYSYCVY == null) {
            return null;
        }
        VVpVRy vVpVRyCreate = lNd998wAXYSYCVY.create(this.aXYSYCVY.eszJ2B0a(str));
        this.eLbhX59K.put(str, vVpVRyCreate);
        return vVpVRyCreate;
    }

    public Lx1jI(MY3jR mY3jR, HicDZW hicDZW) {
        this.eLbhX59K = new HashMap();
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = hicDZW;
    }
}
