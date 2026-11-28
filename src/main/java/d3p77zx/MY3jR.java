package d3p77zx;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final Object ivfTYNl = new Object();
    public static volatile MY3jR zDWsfFRp;
    public final Context eLbhX59K;
    public final Set aXYSYCVY = new HashSet();
    public final Map eszJ2B0a = new HashMap();

    public MY3jR(Context context) {
        this.eLbhX59K = context.getApplicationContext();
    }

    public static MY3jR ivfTYNl(Context context) {
        if (zDWsfFRp == null) {
            synchronized (ivfTYNl) {
                try {
                    if (zDWsfFRp == null) {
                        zDWsfFRp = new MY3jR(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return zDWsfFRp;
    }

    public void aXYSYCVY(Class cls) {
        try {
            try {
                zsspz4.MY3jR.eLbhX59K("Startup");
                eszJ2B0a(this.eLbhX59K.getPackageManager().getProviderInfo(new ComponentName(this.eLbhX59K, (Class<?>) cls), 128).metaData);
                zsspz4.MY3jR.osx7Pl0E();
            } catch (PackageManager.NameNotFoundException e10) {
                throw new LNd998w(e10);
            }
        } catch (Throwable th2) {
            zsspz4.MY3jR.osx7Pl0E();
            throw th2;
        }
    }

    public boolean dUI84(Class cls) {
        return this.aXYSYCVY.contains(cls);
    }

    public Object eLbhX59K(Class cls) {
        Object objZDWsfFRp;
        synchronized (ivfTYNl) {
            try {
                objZDWsfFRp = this.eszJ2B0a.get(cls);
                if (objZDWsfFRp == null) {
                    objZDWsfFRp = zDWsfFRp(cls, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objZDWsfFRp;
    }

    public void eszJ2B0a(Bundle bundle) {
        String string = this.eLbhX59K.getString(RFQ3AA8.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (AAnYcst.class.isAssignableFrom(cls)) {
                            this.aXYSYCVY.add(cls);
                        }
                    }
                }
                Iterator it2 = this.aXYSYCVY.iterator();
                while (it2.hasNext()) {
                    zDWsfFRp((Class) it2.next(), hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new LNd998w(e10);
            }
        }
    }

    public Object osx7Pl0E(Class cls) {
        return eLbhX59K(cls);
    }

    public final Object zDWsfFRp(Class cls, Set set) {
        Object objCreate;
        if (zsspz4.MY3jR.oZ7qYn()) {
            try {
                zsspz4.MY3jR.eLbhX59K(cls.getSimpleName());
            } catch (Throwable th2) {
                zsspz4.MY3jR.osx7Pl0E();
                throw th2;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.eszJ2B0a.containsKey(cls)) {
            objCreate = this.eszJ2B0a.get(cls);
        } else {
            set.add(cls);
            try {
                AAnYcst aAnYcst = (AAnYcst) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listDependencies = aAnYcst.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class cls2 : listDependencies) {
                        if (!this.eszJ2B0a.containsKey(cls2)) {
                            zDWsfFRp(cls2, set);
                        }
                    }
                }
                objCreate = aAnYcst.create(this.eLbhX59K);
                set.remove(cls);
                this.eszJ2B0a.put(cls, objCreate);
            } catch (Throwable th3) {
                throw new LNd998w(th3);
            }
        }
        zsspz4.MY3jR.osx7Pl0E();
        return objCreate;
    }
}
