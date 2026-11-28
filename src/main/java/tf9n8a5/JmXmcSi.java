package tf9n8a5;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.PowerManager;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JmXmcSi {
    public static String aXYSYCVY(NetworkCapabilities networkCapabilities) {
        List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(1, "WIFI"), TuplesKt.to(0, "CELLULAR"), TuplesKt.to(4, "VPN"), TuplesKt.to(3, "ETHERNET")});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (networkCapabilities.hasTransport(((Number) ((Pair) obj).getFirst()).intValue())) {
                arrayList.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ku.XbU7b.ANY_NON_NULL_MARKER, null, null, 0, null, IGWlX.ihueSqAL, 30, null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = CJRConstants.MERCHANT_TYPE_OTHER;
        }
        return strJoinToString$default + "(" + CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{networkCapabilities.hasCapability(12) ? "internet" : null, networkCapabilities.hasCapability(16) ? "validated" : null, networkCapabilities.hasCapability(17) ? "captivePortal" : null}), ",", null, null, 0, null, null, 62, null) + ")";
    }

    public static String eLbhX59K(Function0 function0) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(function0.invoke());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
            objM429constructorimpl = "err";
        }
        return String.valueOf(objM429constructorimpl);
    }

    public static final String eszJ2B0a() {
        int restrictBackgroundStatus = ((ConnectivityManager) O5Z56VT6.eLbhX59K.getValue()).getRestrictBackgroundStatus();
        if (restrictBackgroundStatus != 2) {
            return restrictBackgroundStatus != 3 ? "off" : "on";
        }
        return "onAppExempt";
    }

    public static final String ivfTYNl() {
        Network[] allNetworks = ((ConnectivityManager) O5Z56VT6.eLbhX59K.getValue()).getAllNetworks();
        Intrinsics.checkNotNullExpressionValue(allNetworks, "getAllNetworks(...)");
        return ArraysKt.joinToString$default(allNetworks, ";", "[", "]", 0, (CharSequence) null, OhhnIqrf.ihueSqAL, 24, (Object) null);
    }

    public static String zDWsfFRp(RkdvoZ state, long j10, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(state, "state");
        NVYHbAY nVYHbAY = N5ObrQe.zhrt;
        Object systemService = NVYHbAY.yDLVZ().getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        return CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{"reason:" + state.ihueSqAL, "wifiEnabled:" + eLbhX59K(Jgaqro.ihueSqAL), "networks:" + eLbhX59K(ZzUok5.ihueSqAL), "activeInfo:" + eLbhX59K(DrXCNOo9.ihueSqAL), "dataSaver:" + eLbhX59K(JQAVH.ihueSqAL), "doze:" + eLbhX59K(new LV4CzgpJ(powerManager)), "batterySaver:" + eLbhX59K(new OTtpwH(powerManager)), "callback:" + (z11 ? "registered" : "failed"), "waitedMs:" + j10, "deferred:" + z10}), "|", null, null, 0, null, null, 62, null);
    }
}
