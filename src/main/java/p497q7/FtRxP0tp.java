package p497q7;

import Ac.HicDZW;
import android.app.Application;
import net.one97.paytm.utils.UtilityDataProviderImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class FtRxP0tp {
    public static String aXYSYCVY = null;
    public static String dUI84 = null;
    public static String eLbhX59K = null;
    public static String eszJ2B0a = null;
    public static String ivfTYNl = null;
    public static String mTWLV = null;
    public static String oZ7qYn = null;
    public static String osx7Pl0E = null;
    public static KpPYc30 q1ORKN = null;
    public static String qLLw0g = null;
    public static Application rJCQt16 = null;
    public static String rjljd6i = null;
    public static boolean uTIfLNK0 = false;
    public static boolean uYRSwDm = false;
    public static String yxejkub;
    public static String zDWsfFRp;
    public static boolean zPJpxWz;

    public static Application aXYSYCVY() {
        return rJCQt16;
    }

    public static boolean dUI84() {
        return zPJpxWz;
    }

    public static KpPYc30 eLbhX59K() {
        if (q1ORKN == null) {
            osx7Pl0E();
        }
        return q1ORKN;
    }

    public static void eszJ2B0a(boolean z10) {
        zPJpxWz = z10;
    }

    public static void ivfTYNl(KpPYc30 kpPYc30) {
        q1ORKN = kpPYc30;
    }

    public static boolean oZ7qYn() {
        return uTIfLNK0;
    }

    public static void osx7Pl0E() {
        try {
            UtilityDataProviderImpl.Companion companion = UtilityDataProviderImpl.INSTANCE;
            UtilityDataProviderImpl.class.getMethod("initUtilityModule", null).invoke(null, null);
        } catch (Exception e10) {
            e10.getMessage();
            HicDZW.zDWsfFRp(e10);
        }
    }

    public static void q1ORKN(boolean z10) {
        uYRSwDm = z10;
    }

    public static void qLLw0g(boolean z10) {
        uTIfLNK0 = z10;
    }

    public static boolean rjljd6i() {
        return uYRSwDm;
    }

    public static void zDWsfFRp(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z10, String str10) {
        eszJ2B0a = str;
        aXYSYCVY = str2;
        eLbhX59K = str3;
        zDWsfFRp = str4;
        ivfTYNl = str5;
        osx7Pl0E = str6;
        dUI84 = str7;
        oZ7qYn = str8;
        rjljd6i = str9;
        zPJpxWz = z10;
        qLLw0g = str10;
    }

    public static void zPJpxWz(Application application) {
        rJCQt16 = application;
    }
}
