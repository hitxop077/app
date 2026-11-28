package Ad;

import android.content.Context;
import com.paytm.network.utils.CommonUtils;
import com.paytm.utility.permission.VVpVRy;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.homepage.helper.Jg4Z0Io9;
import net.one97.paytm.integrity.Bv3FS;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.PI2oT3rO;
import p497q7.CWlPQz9u;
import p497q7.Lx1jI;
import p497q7.RkdvoZ;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final String aXYSYCVY(Context context) {
        return CWlPQz9u.eszJ2B0a.zPJpxWz(context);
    }

    public final int bsO5Vo(Context context) {
        CWlPQz9u cWlPQz9u = CWlPQz9u.eszJ2B0a;
        if (cWlPQz9u.eLbhX59K(context) != -1) {
            return cWlPQz9u.eLbhX59K(context);
        }
        return 0;
    }

    public final int c1pvtY(Context context) {
        return p497q7.LNd998w.sVizei(context);
    }

    public final double dUI84(Context context) {
        List listOZ7qYn = CWlPQz9u.eszJ2B0a.oZ7qYn(context);
        if (listOZ7qYn.size() == 3) {
            return ((Number) listOZ7qYn.get(2)).doubleValue();
        }
        return 0.0d;
    }

    public final String eImdmIyv() {
        return Jg4Z0Io9.eszJ2B0a.hOK23P5();
    }

    public final String eLbhX59K(Context context) {
        return Lx1jI.dhljW(context) + CJRJarvisApplication.INSTANCE.aXYSYCVY().getAppSessionTime();
    }

    public final String eTQUrp() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String str = simpleDateFormat.format(ZQB7k.eszJ2B0a.zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final double eszJ2B0a(Context context) {
        List listOZ7qYn = CWlPQz9u.eszJ2B0a.oZ7qYn(context);
        if (listOZ7qYn.size() == 3) {
            return ((Number) listOZ7qYn.get(1)).doubleValue();
        }
        return 0.0d;
    }

    public final boolean gA0EO() {
        return ZQB7k.eszJ2B0a.uYRSwDm();
    }

    public final String ivfTYNl() {
        return "722046";
    }

    public final String jAM6dcNA(Context context) {
        return PI2oT3rO.zDWsfFRp(context);
    }

    public final boolean jdF33N(Context context) {
        return VVpVRy.eLbhX59K(context, "android.permission.ACCESS_LOCATION") || VVpVRy.eLbhX59K(context, "android.permission.ACCESS_COARSE_LOCATION") || VVpVRy.eLbhX59K(context, "android.permission.ACCESS_FINE_LOCATION");
    }

    public final int mK94T() {
        return CWlPQz9u.eszJ2B0a.q1ORKN();
    }

    public final String mTWLV() {
        return CWlPQz9u.eszJ2B0a.osx7Pl0E();
    }

    public final int n84TFkA9() {
        return Runtime.getRuntime().availableProcessors();
    }

    public final int nyeBEo(Context context) {
        return Bv3FS.eszJ2B0a.uYRSwDm(context) ? 1 : 0;
    }

    public final HashMap oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return q1ORKN(RFQ3AA8.eszJ2B0a.aXYSYCVY(), context);
    }

    public final int osx7Pl0E(Context context) {
        return p189g5.AAnYcst.aXYSYCVY(context);
    }

    public final String oyaOvpOs(Context context) {
        return RkdvoZ.ivfTYNl(context).aXYSYCVY();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final HashMap q1ORKN(Set keys, Context context) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap map = new HashMap();
        Iterator it2 = keys.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            switch (str.hashCode()) {
                case -1976846032:
                    if (str.equals("appSessionId")) {
                        map.put(str, eszJ2B0a.eLbhX59K(context));
                    }
                    break;
                case -1940613496:
                    if (str.equals("networkType")) {
                        map.put(str, eszJ2B0a.oyaOvpOs(context));
                    }
                    break;
                case -1879240569:
                    if (str.equals("batteryPercentage")) {
                        map.put(str, Integer.valueOf(eszJ2B0a.osx7Pl0E(context)));
                    }
                    break;
                case -1758032884:
                    if (str.equals("appDataSize")) {
                        map.put(str, Double.valueOf(eszJ2B0a.eszJ2B0a(context)));
                    }
                    break;
                case -1568988990:
                    if (str.equals("deviceClass")) {
                        map.put(str, eszJ2B0a.rjljd6i());
                    }
                    break;
                case -1493732661:
                    if (str.equals("ramFreeSize")) {
                        map.put(str, eszJ2B0a.qLLw0g(context));
                    }
                    break;
                case -1239176994:
                    if (str.equals("gpuCls")) {
                        map.put(str, eszJ2B0a.zPJpxWz(context));
                    }
                    break;
                case -1149309718:
                    if (str.equals("networkCarrier")) {
                        map.put(str, eszJ2B0a.jAM6dcNA(context));
                    }
                    break;
                case -892097072:
                    if (str.equals("lastOSUpdateTime")) {
                        map.put(str, eszJ2B0a.mTWLV());
                    }
                    break;
                case -662089212:
                    if (str.equals("appVersionCode")) {
                        map.put(str, eszJ2B0a.ivfTYNl());
                    }
                    break;
                case -553618781:
                    if (str.equals("cacheSize")) {
                        map.put(str, Double.valueOf(eszJ2B0a.dUI84(context)));
                    }
                    break;
                case -251277621:
                    if (str.equals("isRooted")) {
                        map.put(str, Integer.valueOf(eszJ2B0a.nyeBEo(context)));
                    }
                    break;
                case 116980:
                    if (str.equals("vpn")) {
                        map.put(str, Integer.valueOf(eszJ2B0a.uTIfLNK0(context)));
                    }
                    break;
                case 3324494:
                    if (str.equals("llft")) {
                        map.put(str, eszJ2B0a.yxejkub(context));
                    }
                    break;
                case 55126294:
                    if (str.equals("timestamp")) {
                        map.put(str, eszJ2B0a.eTQUrp());
                    }
                    break;
                case 65906227:
                    if (str.equals("Debug")) {
                        map.put(str, Boolean.valueOf(eszJ2B0a.wtGiK9b()));
                    }
                    break;
                case 110327241:
                    if (str.equals("theme")) {
                        map.put(str, eszJ2B0a.eImdmIyv());
                    }
                    break;
                case 157167886:
                    if (str.equals("hotspotOn")) {
                        map.put(str, Boolean.valueOf(eszJ2B0a.jdF33N(context)));
                    }
                    break;
                case 444207736:
                    if (str.equals("simCount")) {
                        map.put(str, Integer.valueOf(eszJ2B0a.bsO5Vo(context)));
                    }
                    break;
                case 683207322:
                    if (str.equals("simSlotCount")) {
                        map.put(str, Integer.valueOf(eszJ2B0a.sMxPLer(context)));
                    }
                    break;
                case 722775948:
                    if (str.equals("networkSubType")) {
                        map.put(str, eszJ2B0a.rtsRj(context));
                    }
                    break;
                case 778786583:
                    if (str.equals("standByBucket")) {
                        map.put(str, Integer.valueOf(eszJ2B0a.c1pvtY(context)));
                    }
                    break;
                case 1050963141:
                    if (str.equals("isTrueTime")) {
                        map.put(str, Boolean.valueOf(eszJ2B0a.gA0EO()));
                    }
                    break;
                case 1105512764:
                    if (str.equals("numOfCore")) {
                        map.put(str, Integer.valueOf(eszJ2B0a.n84TFkA9()));
                    }
                    break;
                case 1484112759:
                    if (str.equals("appVersion")) {
                        map.put(str, eszJ2B0a.zDWsfFRp());
                    }
                    break;
                case 1901043637:
                    if (str.equals("location")) {
                        LNd998w lNd998w = eszJ2B0a;
                        if (!lNd998w.rJCQt16(context).isEmpty()) {
                            map.put(str, lNd998w.rJCQt16(context));
                        }
                    }
                    break;
                case 1905035557:
                    if (str.equals("threadCount")) {
                        map.put(str, Integer.valueOf(eszJ2B0a.mK94T()));
                    }
                    break;
                case 1982292834:
                    if (str.equals("processState")) {
                        map.put(str, eszJ2B0a.aXYSYCVY(context));
                    }
                    break;
                case 2143499324:
                    if (str.equals("installSize")) {
                        map.put(str, Double.valueOf(eszJ2B0a.uYRSwDm(context)));
                    }
                    break;
            }
        }
        return map;
    }

    public final String qLLw0g(Context context) {
        return String.valueOf(CWlPQz9u.eszJ2B0a.ivfTYNl(context));
    }

    public final HashMap rJCQt16(Context context) {
        String strMK94T = p497q7.LNd998w.mK94T(context);
        String strGA0EO = p497q7.LNd998w.gA0EO(context);
        HashMap map = new HashMap();
        if (strMK94T == null || strGA0EO == null || strMK94T.length() == 0 || strGA0EO.length() == 0) {
            return map;
        }
        map.put(SDKConstants.LATITUDE, strMK94T);
        map.put("lon", strGA0EO);
        return map;
    }

    public final String rjljd6i() {
        return p763z6.AAnYcst.Provider.eszJ2B0a().toString();
    }

    public final String rtsRj(Context context) {
        return RkdvoZ.ivfTYNl(context).eszJ2B0a();
    }

    public final int sMxPLer(Context context) {
        CWlPQz9u cWlPQz9u = CWlPQz9u.eszJ2B0a;
        if (cWlPQz9u.uTIfLNK0(context) != -1) {
            return cWlPQz9u.uTIfLNK0(context);
        }
        return 0;
    }

    public final int uTIfLNK0(Context context) {
        return CommonUtils.INSTANCE.checkVPN(context) ? 1 : 0;
    }

    public final double uYRSwDm(Context context) {
        List listOZ7qYn = CWlPQz9u.eszJ2B0a.oZ7qYn(context);
        if (listOZ7qYn.size() == 3) {
            return ((Number) listOZ7qYn.get(0)).doubleValue();
        }
        return 0.0d;
    }

    public final boolean wtGiK9b() {
        return p480pl.MY3jR.uTIfLNK0();
    }

    public final String yxejkub(Context context) {
        return String.valueOf(p497q7.LNd998w.eImdmIyv(context));
    }

    public final String zDWsfFRp() {
        return "10.86.13";
    }

    public final String zPJpxWz(Context context) {
        return p763z6.MY3jR.C2392MY3jR.eLbhX59K(p763z6.MY3jR.Companion, context, false, 2, null).toString();
    }
}
