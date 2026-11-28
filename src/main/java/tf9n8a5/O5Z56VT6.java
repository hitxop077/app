package tf9n8a5;

import android.net.ConnectivityManager;
import android.net.IpPrefix;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.RouteInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O5Z56VT6 {
    public static final kotlinx.coroutines.QLaNltKD aXYSYCVY;
    public static kotlinx.coroutines.IDClkQ0 bsO5Vo;
    public static final PEHS84h c1pvtY;
    public static boolean dUI84;
    public static final Lazy eLbhX59K;
    public static final kotlinx.coroutines.QLaNltKD eszJ2B0a;
    public static Bu.CWlPQz9u ivfTYNl;
    public static boolean jAM6dcNA;
    public static boolean mTWLV;
    public static boolean n84TFkA9;
    public static Network oZ7qYn;
    public static boolean osx7Pl0E;
    public static boolean oyaOvpOs;
    public static boolean q1ORKN;
    public static boolean qLLw0g;
    public static long rJCQt16;
    public static long rjljd6i;
    public static boolean rtsRj;
    public static kotlinx.coroutines.IDClkQ0 sMxPLer;
    public static CadWAic uTIfLNK0;
    public static Network uYRSwDm;
    public static boolean yxejkub;
    public static final Lazy zDWsfFRp;
    public static S104V zPJpxWz;

    static {
        kotlinx.coroutines.IMpOqqn iMpOqqnAXYSYCVY = kotlinx.coroutines.S104V.aXYSYCVY(null, 1, null);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: tf9n8a5.NUIvmoc
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return O5Z56VT6.aXYSYCVY(runnable);
            }
        });
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        eszJ2B0a = kotlinx.coroutines.YcaGN.eszJ2B0a(iMpOqqnAXYSYCVY.plus(kotlinx.coroutines.Ctz0A.eLbhX59K(executorServiceNewSingleThreadExecutor)).plus(new ArqY6z(kotlinx.coroutines.QChIE25g.mK94T)));
        aXYSYCVY = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.S104V.aXYSYCVY(null, 1, null).plus(kotlinx.coroutines.Q5YIo.aXYSYCVY()));
        eLbhX59K = LazyKt.lazy(Pjwub.ihueSqAL);
        zDWsfFRp = LazyKt.lazy(YcaGN.ihueSqAL);
        c1pvtY = new PEHS84h();
    }

    public static final Thread aXYSYCVY(Runnable runnable) {
        return new Thread(runnable, "protectt-net-monitor");
    }

    public static void dUI84(Function1 function1) {
        Bu.CWlPQz9u cWlPQz9u = ivfTYNl;
        if (cWlPQz9u == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(aXYSYCVY, null, null, new EfnyevO(function1, cWlPQz9u, null), 3, null);
    }

    public static void eLbhX59K() {
        Network network = oZ7qYn;
        if (network == null) {
            return;
        }
        try {
            NetworkCapabilities networkCapabilities = ((ConnectivityManager) eLbhX59K.getValue()).getNetworkCapabilities(network);
            if (networkCapabilities == null) {
                return;
            }
            if (!Intrinsics.areEqual(network, uYRSwDm)) {
                uYRSwDm = network;
                boolean z10 = !yxejkub;
                yxejkub = true;
                dUI84(new U080F(z10));
            }
            if (oyaOvpOs && !n84TFkA9) {
                RkdvoZ.jy5Wq.getClass();
                if (ZTkvew3.eszJ2B0a(networkCapabilities).yDLVZ) {
                    n84TFkA9 = true;
                    LogUtil.INSTANCE.getClass();
                    dUI84(RFQ3AA8.ihueSqAL);
                }
            }
            CadWAic cadWAicQLLw0g = qLLw0g(network, networkCapabilities);
            if (cadWAicQLLw0g != null) {
                oZ7qYn(cadWAicQLLw0g);
            }
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("InternetChecker", "onNetworkSettled failed: " + e10, e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    public static String eszJ2B0a(LinkProperties linkProperties) {
        Object next;
        IpPrefix destination;
        Object next2;
        List<RouteInfo> routes = linkProperties != null ? linkProperties.getRoutes() : null;
        if (routes == null) {
            routes = CollectionsKt.emptyList();
        }
        Iterator<T> it2 = routes.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            RouteInfo routeInfo = (RouteInfo) next;
            if (routeInfo.isDefaultRoute() && (routeInfo.getGateway() instanceof Inet4Address)) {
                break;
            }
        }
        RouteInfo routeInfo2 = (RouteInfo) next;
        InetAddress gateway = routeInfo2 != null ? routeInfo2.getGateway() : null;
        if (gateway != null) {
            Iterator<T> it3 = routes.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                RouteInfo routeInfo3 = (RouteInfo) next2;
                if (!routeInfo3.isDefaultRoute() && routeInfo3.matches(gateway)) {
                    break;
                }
            }
            RouteInfo routeInfo4 = (RouteInfo) next2;
            if (routeInfo4 != null) {
                destination = routeInfo4.getDestination();
            } else {
                destination = null;
            }
        } else {
            destination = null;
        }
        if (gateway == null || destination == null) {
            return null;
        }
        return gateway.getHostAddress() + "@" + destination;
    }

    public static final void ivfTYNl(Network network, NetworkCapabilities networkCapabilities) {
        S104V s104v;
        if (osx7Pl0E && Intrinsics.areEqual(network, oZ7qYn)) {
            if (networkCapabilities.hasTransport(1)) {
                s104v = S104V.WIFI;
            } else {
                s104v = networkCapabilities.hasTransport(0) ? S104V.CELLULAR : null;
            }
            boolean zHasTransport = networkCapabilities.hasTransport(4);
            RkdvoZ.jy5Wq.getClass();
            boolean z10 = ZTkvew3.eszJ2B0a(networkCapabilities).yDLVZ;
            if (z10 && !mTWLV) {
                mTWLV = true;
                rtsRj = false;
                kotlinx.coroutines.IDClkQ0 iDClkQ0 = sMxPLer;
                if (iDClkQ0 != null) {
                    kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
            }
            if (s104v == zPJpxWz && zHasTransport == qLLw0g && z10 == q1ORKN) {
                return;
            }
            zPJpxWz = s104v;
            qLLw0g = zHasTransport;
            q1ORKN = z10;
            kotlinx.coroutines.IDClkQ0 iDClkQ1 = bsO5Vo;
            if (iDClkQ1 != null) {
                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
            }
            bsO5Vo = kotlinx.coroutines.Lx1jI.zDWsfFRp(eszJ2B0a, null, null, new OKFkKs(null), 3, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0060  */
    public static void oZ7qYn(CadWAic next) {
        EmRtIy qq2TyU2J;
        String str;
        String str2;
        String str3;
        String str4;
        CadWAic cadWAic = uTIfLNK0;
        if (cadWAic != null) {
            Intrinsics.checkNotNullParameter(next, "next");
            S104V s104v = cadWAic.aXYSYCVY;
            S104V s104v2 = S104V.WIFI;
            if (s104v == s104v2 && next.aXYSYCVY == S104V.CELLULAR) {
                qq2TyU2J = Wg91SLQ.eszJ2B0a;
            } else if (s104v == S104V.CELLULAR && next.aXYSYCVY == s104v2) {
                qq2TyU2J = Mxizm49z.eszJ2B0a;
            } else if (s104v != s104v2 || ((str = cadWAic.eLbhX59K) == null || (str4 = next.eLbhX59K) == null ? cadWAic.eszJ2B0a == next.eszJ2B0a || (str2 = cadWAic.zDWsfFRp) == null || (str3 = next.zDWsfFRp) == null || Intrinsics.areEqual(str2, str3) : Intrinsics.areEqual(str, str4))) {
                qq2TyU2J = null;
            } else {
                String str5 = cadWAic.eLbhX59K;
                String str6 = SDKConstants.UNKNOWN;
                if (str5 == null) {
                    str5 = SDKConstants.UNKNOWN;
                }
                String str7 = next.eLbhX59K;
                if (str7 != null) {
                    str6 = str7;
                }
                qq2TyU2J = new Qq2TyU2J(str5, str6);
            }
        } else {
            qq2TyU2J = null;
        }
        uTIfLNK0 = next;
        if (qq2TyU2J != null) {
            LogUtil logUtil = LogUtil.INSTANCE;
            qq2TyU2J.toString();
            logUtil.getClass();
            dUI84(new FgkUs1(qq2TyU2J));
        }
    }

    public static void osx7Pl0E(Function0 function0) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(eszJ2B0a, null, null, new AM305(function0, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    /* JADX WARN: Code duplicated, block: B:15:0x0024  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    public static CadWAic qLLw0g(Network network, NetworkCapabilities networkCapabilities) {
        S104V s104v;
        S104V s104v2;
        boolean z10;
        String str;
        WifiManager wifiManager;
        WifiInfo connectionInfo;
        String ssid;
        String strEszJ2B0a = null;
        if (!networkCapabilities.hasTransport(1)) {
            if (networkCapabilities.hasTransport(0)) {
                s104v2 = S104V.CELLULAR;
            } else {
                s104v = null;
            }
            if (s104v == null) {
                return null;
            }
            boolean zHasTransport = networkCapabilities.hasTransport(4);
            z10 = s104v == S104V.WIFI;
            long networkHandle = network.getNetworkHandle();
            if (z10 || (wifiManager = (WifiManager) zDWsfFRp.getValue()) == null || (connectionInfo = wifiManager.getConnectionInfo()) == null || (ssid = connectionInfo.getSSID()) == null || StringsKt.isBlank(ssid) || Intrinsics.areEqual(ssid, "<unknown ssid>")) {
                str = null;
            } else {
                str = ssid;
            }
            if (z10 && !zHasTransport) {
                strEszJ2B0a = eszJ2B0a(((ConnectivityManager) eLbhX59K.getValue()).getLinkProperties(network));
            }
            return new CadWAic(networkHandle, s104v, str, strEszJ2B0a);
        }
        s104v2 = S104V.WIFI;
        s104v = s104v2;
        if (s104v == null) {
            return null;
        }
        boolean zHasTransport2 = networkCapabilities.hasTransport(4);
        if (s104v == S104V.WIFI) {
        }
        long networkHandle2 = network.getNetworkHandle();
        if (z10) {
            str = null;
        } else {
            str = null;
        }
        if (z10) {
            strEszJ2B0a = eszJ2B0a(((ConnectivityManager) eLbhX59K.getValue()).getLinkProperties(network));
        }
        return new CadWAic(networkHandle2, s104v, str, strEszJ2B0a);
    }

    public static boolean rjljd6i() {
        try {
            ((ConnectivityManager) eLbhX59K.getValue()).registerDefaultNetworkCallback(c1pvtY);
            return true;
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("InternetChecker", "registerDefaultNetworkCallback failed: " + e10, e10);
            return false;
        }
    }

    public static void zDWsfFRp(long j10) {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = sMxPLer;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        sMxPLer = kotlinx.coroutines.Lx1jI.zDWsfFRp(eszJ2B0a, null, null, new QwG7ExJ(j10, null), 3, null);
    }

    public static RkdvoZ zPJpxWz() {
        try {
            ZTkvew3 zTkvew3 = RkdvoZ.jy5Wq;
            Lazy lazy = eLbhX59K;
            Network activeNetwork = ((ConnectivityManager) lazy.getValue()).getActiveNetwork();
            NetworkCapabilities networkCapabilities = activeNetwork != null ? ((ConnectivityManager) lazy.getValue()).getNetworkCapabilities(activeNetwork) : null;
            zTkvew3.getClass();
            return ZTkvew3.eszJ2B0a(networkCapabilities);
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("InternetChecker", "readLinkState failed: " + e10, e10);
            return RkdvoZ.UNREADABLE;
        }
    }
}
