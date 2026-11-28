package x74g5hxs;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public final Context eszJ2B0a;

    public LNd998w(Context context) {
        this.eszJ2B0a = context;
    }

    public static AAnYcst eLbhX59K(String str) {
        try {
            Class<?> cls = Class.forName(str);
            Object objNewInstance = null;
            try {
                objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            } catch (IllegalAccessException e10) {
                zDWsfFRp(cls, e10);
            } catch (InstantiationException e11) {
                zDWsfFRp(cls, e11);
            } catch (NoSuchMethodException e12) {
                zDWsfFRp(cls, e12);
            } catch (InvocationTargetException e13) {
                zDWsfFRp(cls, e13);
            }
            if (objNewInstance instanceof AAnYcst) {
                return (AAnYcst) objNewInstance;
            }
            throw new RuntimeException("Expected instanceof GlideModule, but found: " + objNewInstance);
        } catch (ClassNotFoundException e14) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e14);
        }
    }

    public static void zDWsfFRp(Class cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }

    public List aXYSYCVY() {
        Log.isLoggable("ManifestParser", 3);
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfoEszJ2B0a = eszJ2B0a();
            if (applicationInfoEszJ2B0a != null && applicationInfoEszJ2B0a.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Objects.toString(applicationInfoEszJ2B0a.metaData);
                }
                for (String str : applicationInfoEszJ2B0a.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfoEszJ2B0a.metaData.get(str))) {
                        arrayList.add(eLbhX59K(str));
                        Log.isLoggable("ManifestParser", 3);
                    }
                }
                Log.isLoggable("ManifestParser", 3);
                return arrayList;
            }
            Log.isLoggable("ManifestParser", 3);
            return arrayList;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.isLoggable("ManifestParser", 6);
            return arrayList;
        }
    }

    public final ApplicationInfo eszJ2B0a() {
        return this.eszJ2B0a.getPackageManager().getApplicationInfo(this.eszJ2B0a.getPackageName(), 128);
    }
}
