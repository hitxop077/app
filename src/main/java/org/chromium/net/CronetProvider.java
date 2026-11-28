package org.chromium.net;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class CronetProvider {
    private static final String GMS_CORE_CRONET_PROVIDER_CLASS = "com.google.android.gms.net.GmsCoreCronetProvider";
    private static final String JAVA_CRONET_PROVIDER_CLASS = "org.chromium.net.impl.JavaCronetProvider";
    private static final String NATIVE_CRONET_PROVIDER_CLASS = "org.chromium.net.impl.NativeCronetProvider";
    private static final String PLAY_SERVICES_CRONET_PROVIDER_CLASS = "com.google.android.gms.net.PlayServicesCronetProvider";
    public static final String PROVIDER_NAME_APP_PACKAGED = "App-Packaged-Cronet-Provider";
    public static final String PROVIDER_NAME_FALLBACK = "Fallback-Cronet-Provider";
    private static final String RES_KEY_CRONET_IMPL_CLASS = "CronetProviderClassName";
    private static final String TAG = "CronetProvider";
    protected final Context mContext;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public Ft.MY3jR.AAnYcst aXYSYCVY;
        public CronetProvider eszJ2B0a;

        public boolean equals(Object obj) {
            return (obj instanceof MY3jR) && this.eszJ2B0a.equals(((MY3jR) obj).eszJ2B0a);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }
    }

    public CronetProvider(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null");
        }
        this.mContext = context;
    }

    private static boolean addCronetProviderFromResourceFile(Context context, Ft.MY3jR.AAnYcst aAnYcst, Set<MY3jR> set) {
        String string;
        int identifier = context.getResources().getIdentifier(RES_KEY_CRONET_IMPL_CLASS, "string", context.getPackageName());
        if (identifier == 0 || (string = context.getString(identifier)) == null || string.equals(PLAY_SERVICES_CRONET_PROVIDER_CLASS) || string.equals(GMS_CORE_CRONET_PROVIDER_CLASS) || string.equals(JAVA_CRONET_PROVIDER_CLASS) || string.equals(NATIVE_CRONET_PROVIDER_CLASS)) {
            return false;
        }
        addCronetProviderImplByClassName(context, string, aAnYcst, set, true);
        return true;
    }

    private static boolean addCronetProviderImplByClassName(Context context, String str, Ft.MY3jR.AAnYcst aAnYcst, Set<MY3jR> set, boolean z10) {
        try {
            Constructor constructor = context.getClassLoader().loadClass(str).asSubclass(CronetProvider.class).getConstructor(Context.class);
            MY3jR mY3jR = new MY3jR();
            mY3jR.eszJ2B0a = (CronetProvider) constructor.newInstance(context);
            mY3jR.aXYSYCVY = aAnYcst;
            set.add(mY3jR);
            return true;
        } catch (ClassNotFoundException e10) {
            logReflectiveOperationException(str, z10, e10);
            return false;
        } catch (IllegalAccessException e11) {
            logReflectiveOperationException(str, z10, e11);
            return false;
        } catch (InstantiationException e12) {
            logReflectiveOperationException(str, z10, e12);
            return false;
        } catch (NoSuchMethodException e13) {
            logReflectiveOperationException(str, z10, e13);
            return false;
        } catch (InvocationTargetException e14) {
            logReflectiveOperationException(str, z10, e14);
            return false;
        }
    }

    public static List<MY3jR> getAllProviderInfos(Context context) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        addCronetProviderFromResourceFile(context, Ft.MY3jR.AAnYcst.CRONET_SOURCE_UNSPECIFIED, linkedHashSet);
        Ft.MY3jR.AAnYcst aAnYcst = Ft.MY3jR.AAnYcst.CRONET_SOURCE_PLAY_SERVICES;
        addCronetProviderImplByClassName(context, PLAY_SERVICES_CRONET_PROVIDER_CLASS, aAnYcst, linkedHashSet, false);
        addCronetProviderImplByClassName(context, GMS_CORE_CRONET_PROVIDER_CLASS, aAnYcst, linkedHashSet, false);
        addCronetProviderImplByClassName(context, NATIVE_CRONET_PROVIDER_CLASS, Ft.MY3jR.AAnYcst.CRONET_SOURCE_STATICALLY_LINKED, linkedHashSet, false);
        addCronetProviderImplByClassName(context, JAVA_CRONET_PROVIDER_CLASS, Ft.MY3jR.AAnYcst.CRONET_SOURCE_FALLBACK, linkedHashSet, false);
        return Collections.unmodifiableList(new ArrayList(linkedHashSet));
    }

    public static List<CronetProvider> getAllProviders(Context context) {
        ArrayList arrayList = new ArrayList();
        Iterator<MY3jR> it2 = getAllProviderInfos(context).iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().eszJ2B0a);
        }
        return Collections.unmodifiableList(arrayList);
    }

    private static void logReflectiveOperationException(String str, boolean z10, Exception exc) {
        if (z10) {
            return;
        }
        Log.isLoggable(TAG, 3);
    }

    public abstract CronetEngine.Builder createBuilder();

    public abstract String getName();

    public abstract String getVersion();

    public abstract boolean isEnabled();

    public String toString() {
        return "[class=" + getClass().getName() + ", name=" + getName() + ", version=" + getVersion() + ", enabled=" + isEnabled() + "]";
    }
}
