package Bi;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.utils.JQAVH;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamicSplash.VVpVRy;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public static long aXYSYCVY;
    public static long eLbhX59K;
    public static long rjljd6i;
    public static long zPJpxWz;
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static String zDWsfFRp = "COLD";
    public static int ivfTYNl = -1;
    public static int osx7Pl0E = -1;
    public static boolean dUI84 = true;
    public static MY3jR oZ7qYn = MY3jR.NA;
    public static String qLLw0g = "";
    public static final int q1ORKN = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public enum MY3jR {
        NA("na"),
        ICON(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON),
        NOTIFICATION("notification"),
        SHORTCUT("shortcut"),
        DEEPLINK("deeplink"),
        SMARTLINK("smartlink");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        MY3jR(String str) {
        }

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public final long aXYSYCVY() {
        return eLbhX59K;
    }

    public final String dUI84() {
        return zDWsfFRp;
    }

    public final long eLbhX59K() {
        return aXYSYCVY;
    }

    public final void eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager activityManager = (ActivityManager) systemService;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(null, 0, 1);
                Intrinsics.checkNotNullExpressionValue(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
                if (!historicalProcessExitReasons.isEmpty()) {
                    ivfTYNl = JQAVH.eszJ2B0a(historicalProcessExitReasons.get(0)).getReason();
                }
            } catch (Exception e10) {
                e10.toString();
            }
        }
        if (Build.VERSION.SDK_INT >= 35) {
            try {
                List historicalProcessStartReasons = activityManager.getHistoricalProcessStartReasons(1);
                Intrinsics.checkNotNullExpressionValue(historicalProcessStartReasons, "getHistoricalProcessStartReasons(...)");
                if (historicalProcessStartReasons.isEmpty()) {
                    return;
                }
                osx7Pl0E = AAnYcst.eszJ2B0a(historicalProcessStartReasons.get(0)).getReason();
            } catch (Exception e11) {
                e11.toString();
            }
        }
    }

    public final long ivfTYNl() {
        return rjljd6i;
    }

    public final void jAM6dcNA() {
        if (CJRJarvisApplication.INSTANCE.aXYSYCVY().getIsBackgroundLaunch() || Intrinsics.areEqual(zDWsfFRp, "HOT")) {
            zPJpxWz = System.currentTimeMillis() - eLbhX59K;
        } else {
            zPJpxWz = System.currentTimeMillis() - aXYSYCVY;
        }
    }

    public final void mTWLV(MY3jR traceSource) {
        Intrinsics.checkNotNullParameter(traceSource, "traceSource");
        oZ7qYn = traceSource;
        p6.RFQ3AA8.MY3jR mY3jR = new p6.RFQ3AA8.MY3jR();
        String lowerCase = oZ7qYn.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        p066c2.MY3jR.uTIfLNK0(mY3jR.n84TFkA9(lowerCase).oZ7qYn());
    }

    public final String oZ7qYn(int i10) {
        switch (i10) {
            case 0:
                return "UNKNOWN";
            case 1:
                return "EXIT_SELF";
            case 2:
                return "SIGNALED";
            case 3:
                return "LOW_MEMORY";
            case 4:
                return "CRASH";
            case 5:
                return "CRASH_NATIVE";
            case 6:
                return "ANR";
            case 7:
                return "INITIALIZATION_FAILURE";
            case 8:
                return "PERMISSION_CHANGE";
            case 9:
                return "EXCESSIVE_RESOURCE_USAGE";
            case 10:
                return "USER_REQUESTED";
            case 11:
                return "USER_STOPPED";
            case 12:
                return "DEPENDENCY_DIED";
            case 13:
                return "REASON_OTHER";
            case 14:
                return "REASON_FREEZER";
            case 15:
                return "PACKAGE_STATE_CHANGE";
            case 16:
                return "PACKAGE_UPDATED";
            default:
                return "REASON_UNKNOWN";
        }
    }

    public final MY3jR osx7Pl0E() {
        return oZ7qYn;
    }

    public final void oyaOvpOs(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        qLLw0g = str;
    }

    public final void qLLw0g(Context context, String traceName, long j10, long j11, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(traceName, "traceName");
        if (zPJpxWz()) {
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            if (Intrinsics.areEqual(traceName, "applaunchbg")) {
                n1vNRFSd.tV9jQB5(rjljd6i(osx7Pl0E));
            } else {
                n1vNRFSd.tV9jQB5(oZ7qYn.name());
            }
            n1vNRFSd.jAMNa31d(traceName);
            n1vNRFSd.aB0u11((int) j10);
            n1vNRFSd.sgCXktTD((int) j11);
            n1vNRFSd.yiLiUsMh(Boolean.valueOf(z10));
            n1vNRFSd.eS7gMnr(Boolean.valueOf(VVpVRy.eszJ2B0a.ceTXybVl()));
            n1vNRFSd.rxiMtKDl(zDWsfFRp);
            n1vNRFSd.qCP0O(Boolean.valueOf(dUI84));
            n1vNRFSd.elpzZmY(oZ7qYn(ivfTYNl));
            HashMap map = new HashMap();
            map.put("flowName", n1vNRFSd.oqgjooY());
            map.put("tn", n1vNRFSd.baBvqf());
            if (qLLw0g.length() > 0 && oZ7qYn == MY3jR.DEEPLINK) {
                map.put("customMessage", qLLw0g);
            }
            map.put("customValue", n1vNRFSd.kOOHmYh());
            map.put("customValue1", n1vNRFSd.wZvYQ());
            map.put("cr", n1vNRFSd.jNLC3lHE());
            map.put("lt", n1vNRFSd.dhljW());
            map.put("bgl", n1vNRFSd.bzHsCEa());
            map.put("lkr", n1vNRFSd.htsFy());
            map.put("saf", n1vNRFSd.pXVfQS());
            Ad.MY3jR mY3jREszJ2B0a = new Ad.MY3jR().eszJ2B0a(map);
            PI2oT3rO.RFQ3AA8 rfq3aa8 = PI2oT3rO.RFQ3AA8.HealthLog;
            String stringValue = rfq3aa8.stringValue;
            Intrinsics.checkNotNullExpressionValue(stringValue, "stringValue");
            String strELbhX59K = mY3jREszJ2B0a.eLbhX59K(context, stringValue);
            Ad.AAnYcst aAnYcst = Ad.AAnYcst.eszJ2B0a;
            CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
            String stringValue2 = rfq3aa8.stringValue;
            Intrinsics.checkNotNullExpressionValue(stringValue2, "stringValue");
            aAnYcst.osx7Pl0E(strELbhX59K, cJRJarvisApplicationAXYSYCVY, stringValue2);
        }
    }

    public final void rJCQt16(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        zDWsfFRp = str;
    }

    public final String rjljd6i(int i10) {
        switch (i10) {
            case 0:
                return "ALARM";
            case 1:
                return "BACKUP";
            case 2:
                return "BOOT_COMPLETE";
            case 3:
                return "BROADCAST";
            case 4:
                return "CONTENT_PROVIDER";
            case 5:
                return "JOB";
            case 6:
                return "LAUNCHER";
            case 7:
                return "LAUNCHER_RECENTS";
            case 8:
                return CJRConstants.MERCHANT_TYPE_OTHER;
            case 9:
                return "PUSH";
            case 10:
                return "SERVICE";
            case 11:
                return "START_ACTIVITY";
            default:
                return "";
        }
    }

    public final void rtsRj() {
        if (!CJRJarvisApplication.INSTANCE.aXYSYCVY().getIsBackgroundLaunch() && !Intrinsics.areEqual(zDWsfFRp, "HOT")) {
            rjljd6i = System.currentTimeMillis() - aXYSYCVY;
        } else {
            rjljd6i = System.currentTimeMillis() - eLbhX59K;
            System.currentTimeMillis();
        }
    }

    public final void uTIfLNK0(long j10) {
        eLbhX59K = j10;
    }

    public final void uYRSwDm(long j10) {
        aXYSYCVY = j10;
    }

    public final void yxejkub(boolean z10) {
        dUI84 = z10;
    }

    public final long zDWsfFRp() {
        return zPJpxWz;
    }

    public final boolean zPJpxWz() {
        return GTMLoader.pGHyP().mK94T("enabled_launcher_logging", false);
    }
}
