package N5;

import android.content.ContextWrapper;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.provider.Settings;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AXWzg4r {
    public static ConnectivityManager aXYSYCVY;
    public static Boolean dUI84;
    public static boolean eLbhX59K;
    public static Boolean ivfTYNl;
    public static Boolean osx7Pl0E;
    public static O5Z56VT6 zDWsfFRp;
    public static final LinkedHashMap eszJ2B0a = new LinkedHashMap();
    public static final Object oZ7qYn = new Object();

    public static void aXYSYCVY(O5.XbU7b listener, NUIvmoc nwConfig) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(nwConfig, "nwConfig");
        synchronized (oZ7qYn) {
        }
        if (eLbhX59K) {
            listener.aXYSYCVY(ivfTYNl, osx7Pl0E, dUI84);
        }
    }

    public static boolean dUI84() {
        boolean z10;
        synchronized (oZ7qYn) {
            try {
                Collection collectionValues = eszJ2B0a.values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it2 = collectionValues.iterator();
                    while (it2.hasNext()) {
                        if (((NUIvmoc) it2.next()).eszJ2B0a) {
                            z10 = true;
                        }
                    }
                }
                z10 = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public static void eLbhX59K(ContextWrapper contextWrapper) {
        ConnectivityManager connectivityManager = (ConnectivityManager) contextWrapper.getSystemService("connectivity");
        aXYSYCVY = connectivityManager;
        Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
        ConnectivityManager connectivityManager2 = aXYSYCVY;
        NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
        if (networkCapabilities != null) {
            zDWsfFRp(networkCapabilities, contextWrapper, false);
        }
    }

    public static void eszJ2B0a(O5.XbU7b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (oZ7qYn) {
            LinkedHashMap linkedHashMap = eszJ2B0a;
            linkedHashMap.remove(listener);
            if (linkedHashMap.isEmpty()) {
                O5Z56VT6 o5z56vt6 = zDWsfFRp;
                if (o5z56vt6 != null) {
                    try {
                        ConnectivityManager connectivityManager = aXYSYCVY;
                        if (connectivityManager != null) {
                            connectivityManager.unregisterNetworkCallback(o5z56vt6);
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (Exception e10) {
                        e10.getMessage();
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
                eLbhX59K = false;
                zDWsfFRp = null;
                ivfTYNl = null;
                osx7Pl0E = null;
                dUI84 = null;
            }
            Unit unit3 = Unit.INSTANCE;
        }
    }

    public static void ivfTYNl(Boolean bool, Boolean bool2, Boolean bool3) {
        Map map;
        ivfTYNl = bool;
        osx7Pl0E = bool2;
        dUI84 = bool3;
        synchronized (oZ7qYn) {
            map = MapsKt.toMap(eszJ2B0a);
        }
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            ((O5.XbU7b) ((Map.Entry) it2.next()).getKey()).aXYSYCVY(ivfTYNl, osx7Pl0E, dUI84);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    public static boolean oZ7qYn(ContextWrapper contextWrapper) {
        boolean z10;
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        LinkProperties linkProperties;
        try {
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            String string = Settings.Global.getString(contextWrapper.getContentResolver(), "http_proxy");
            boolean z11 = string != null && string.length() > 0;
            if (Build.VERSION.SDK_INT < 29 || (connectivityManager = aXYSYCVY) == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null) {
                z10 = false;
            } else {
                ConnectivityManager connectivityManager2 = aXYSYCVY;
                if (((connectivityManager2 == null || (linkProperties = connectivityManager2.getLinkProperties(activeNetwork)) == null) ? null : linkProperties.getHttpProxy()) != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            return property != null || property2 != null || z11 || z10;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static boolean osx7Pl0E() {
        boolean z10;
        synchronized (oZ7qYn) {
            try {
                Collection collectionValues = eszJ2B0a.values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it2 = collectionValues.iterator();
                    while (it2.hasNext()) {
                        if (((NUIvmoc) it2.next()).aXYSYCVY) {
                            z10 = true;
                        }
                    }
                }
                z10 = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    public static void rjljd6i(ContextWrapper context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (oZ7qYn) {
            if (eszJ2B0a.isEmpty()) {
                return;
            }
            Unit unit = Unit.INSTANCE;
            if (eLbhX59K) {
                return;
            }
            eLbhX59K = true;
            if (zDWsfFRp == null) {
                zDWsfFRp = new O5Z56VT6(context);
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            aXYSYCVY = connectivityManager;
            try {
                O5Z56VT6 o5z56vt6 = zDWsfFRp;
                if (o5z56vt6 == null || connectivityManager == null) {
                    return;
                }
                connectivityManager.registerDefaultNetworkCallback(o5z56vt6);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public static void zDWsfFRp(NetworkCapabilities networkCapabilities, ContextWrapper contextWrapper, boolean z10) {
        Boolean bool;
        Boolean boolValueOf;
        boolean zHasTransport = networkCapabilities.hasTransport(4);
        dUI84();
        osx7Pl0E();
        zPJpxWz();
        boolean z11 = true;
        Boolean boolValueOf2 = null;
        if (networkCapabilities.hasTransport(1)) {
            if (dUI84()) {
                boolean zHasCapability = networkCapabilities.hasCapability(14);
                boolean zHasCapability2 = networkCapabilities.hasCapability(16);
                boolean zHasCapability3 = networkCapabilities.hasCapability(13);
                boolean zHasCapability4 = networkCapabilities.hasCapability(21);
                boolean zHasCapability5 = networkCapabilities.hasCapability(18);
                boolean zHasCapability6 = networkCapabilities.hasCapability(17);
                boolean zHasCapability7 = networkCapabilities.hasCapability(12);
                if (zHasCapability && zHasCapability2 && zHasCapability3 && zHasCapability4 && zHasCapability5 && !zHasCapability6 && zHasCapability7) {
                    z11 = false;
                }
                boolValueOf = Boolean.valueOf(z11);
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    p585t5.AAnYcst.nyeBEo(p585t5.AAnYcst.eszJ2B0a, "networkSecurity", "wifiNotSecure", null, 4, null);
                }
            } else {
                boolValueOf = null;
            }
            if (osx7Pl0E()) {
                boolean zOZ7qYn = oZ7qYn(contextWrapper);
                boolValueOf2 = Boolean.valueOf(zOZ7qYn);
                if (zOZ7qYn) {
                    p585t5.AAnYcst.nyeBEo(p585t5.AAnYcst.eszJ2B0a, "networkSecurity", "proxyConfigured", null, 4, null);
                }
            }
            Boolean bool2 = boolValueOf2;
            boolValueOf2 = boolValueOf;
            bool = bool2;
        } else {
            bool = null;
        }
        if (zPJpxWz() && zHasTransport) {
            p585t5.AAnYcst.nyeBEo(p585t5.AAnYcst.eszJ2B0a, "networkSecurity", "vpnActive", null, 4, null);
        }
        if (z10) {
            ivfTYNl(Boolean.valueOf(zHasTransport), bool, boolValueOf2);
            return;
        }
        ivfTYNl = Boolean.valueOf(zHasTransport);
        osx7Pl0E = bool;
        dUI84 = boolValueOf2;
    }

    public static boolean zPJpxWz() {
        boolean z10;
        synchronized (oZ7qYn) {
            try {
                Collection collectionValues = eszJ2B0a.values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it2 = collectionValues.iterator();
                    while (it2.hasNext()) {
                        if (((NUIvmoc) it2.next()).eLbhX59K) {
                            z10 = true;
                        }
                    }
                }
                z10 = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }
}
