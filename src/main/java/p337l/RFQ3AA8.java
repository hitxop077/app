package p337l;

import android.os.Bundle;
import bcbyb2.EIrKRl7y;
import bcbyb2.FLPyF60W;
import bcbyb2.G3aFYR0;
import bcbyb2.GYgUjW6;
import com.google.common.collect.GAJbYy;
import com.google.common.collect.UhFXwfhx;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import f5zilcb.VVpVRy;
import p306k.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public static final GAJbYy eszJ2B0a = GAJbYy.of("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");
    public static final UhFXwfhx aXYSYCVY = UhFXwfhx.of("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");
    public static final UhFXwfhx eLbhX59K = UhFXwfhx.of("auto", CJRConstants.APP, "am");
    public static final UhFXwfhx zDWsfFRp = UhFXwfhx.of("_r", "_dbg");
    public static final UhFXwfhx ivfTYNl = new UhFXwfhx.MY3jR().qLLw0g(EIrKRl7y.eszJ2B0a).qLLw0g(EIrKRl7y.aXYSYCVY).ivfTYNl();
    public static final UhFXwfhx osx7Pl0E = UhFXwfhx.of("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    public static String aXYSYCVY(String str) {
        String strEszJ2B0a = GYgUjW6.eszJ2B0a(str);
        return strEszJ2B0a != null ? strEszJ2B0a : str;
    }

    public static boolean dUI84(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!zPJpxWz(str) || bundle == null) {
            return false;
        }
        UhFXwfhx uhFXwfhx = zDWsfFRp;
        int size = uhFXwfhx.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = uhFXwfhx.get(i10);
            i10++;
            if (bundle.containsKey((String) obj)) {
                return false;
            }
        }
        str.getClass();
        switch (str) {
            case "fcm":
                bundle.putString("_cis", "fcm_integration");
                return true;
            case "fdl":
                bundle.putString("_cis", "fdl_integration");
                return true;
            case "fiam":
                bundle.putString("_cis", "fiam_integration");
                return true;
            default:
                return false;
        }
    }

    public static MY3jR.RFQ3AA8 eLbhX59K(Bundle bundle) {
        VVpVRy.uTIfLNK0(bundle);
        MY3jR.RFQ3AA8 rfq3aa8 = new MY3jR.RFQ3AA8();
        rfq3aa8.eszJ2B0a = (String) VVpVRy.uTIfLNK0((String) G3aFYR0.eszJ2B0a(bundle, "origin", String.class, null));
        rfq3aa8.aXYSYCVY = (String) VVpVRy.uTIfLNK0((String) G3aFYR0.eszJ2B0a(bundle, "name", String.class, null));
        rfq3aa8.eLbhX59K = G3aFYR0.eszJ2B0a(bundle, "value", Object.class, null);
        rfq3aa8.zDWsfFRp = (String) G3aFYR0.eszJ2B0a(bundle, "trigger_event_name", String.class, null);
        rfq3aa8.ivfTYNl = ((Long) G3aFYR0.eszJ2B0a(bundle, "trigger_timeout", Long.class, 0L)).longValue();
        rfq3aa8.osx7Pl0E = (String) G3aFYR0.eszJ2B0a(bundle, "timed_out_event_name", String.class, null);
        rfq3aa8.dUI84 = (Bundle) G3aFYR0.eszJ2B0a(bundle, "timed_out_event_params", Bundle.class, null);
        rfq3aa8.oZ7qYn = (String) G3aFYR0.eszJ2B0a(bundle, "triggered_event_name", String.class, null);
        rfq3aa8.rjljd6i = (Bundle) G3aFYR0.eszJ2B0a(bundle, "triggered_event_params", Bundle.class, null);
        rfq3aa8.zPJpxWz = ((Long) G3aFYR0.eszJ2B0a(bundle, "time_to_live", Long.class, 0L)).longValue();
        rfq3aa8.qLLw0g = (String) G3aFYR0.eszJ2B0a(bundle, "expired_event_name", String.class, null);
        rfq3aa8.q1ORKN = (Bundle) G3aFYR0.eszJ2B0a(bundle, "expired_event_params", Bundle.class, null);
        rfq3aa8.uYRSwDm = ((Boolean) G3aFYR0.eszJ2B0a(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
        rfq3aa8.uTIfLNK0 = ((Long) G3aFYR0.eszJ2B0a(bundle, "creation_timestamp", Long.class, 0L)).longValue();
        rfq3aa8.yxejkub = ((Long) G3aFYR0.eszJ2B0a(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        return rfq3aa8;
    }

    public static Bundle eszJ2B0a(MY3jR.RFQ3AA8 rfq3aa8) {
        Bundle bundle = new Bundle();
        String str = rfq3aa8.eszJ2B0a;
        if (str != null) {
            bundle.putString("origin", str);
        }
        String str2 = rfq3aa8.aXYSYCVY;
        if (str2 != null) {
            bundle.putString("name", str2);
        }
        Object obj = rfq3aa8.eLbhX59K;
        if (obj != null) {
            G3aFYR0.aXYSYCVY(bundle, obj);
        }
        String str3 = rfq3aa8.zDWsfFRp;
        if (str3 != null) {
            bundle.putString("trigger_event_name", str3);
        }
        bundle.putLong("trigger_timeout", rfq3aa8.ivfTYNl);
        String str4 = rfq3aa8.osx7Pl0E;
        if (str4 != null) {
            bundle.putString("timed_out_event_name", str4);
        }
        Bundle bundle2 = rfq3aa8.dUI84;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str5 = rfq3aa8.oZ7qYn;
        if (str5 != null) {
            bundle.putString("triggered_event_name", str5);
        }
        Bundle bundle3 = rfq3aa8.rjljd6i;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", rfq3aa8.zPJpxWz);
        String str6 = rfq3aa8.qLLw0g;
        if (str6 != null) {
            bundle.putString("expired_event_name", str6);
        }
        Bundle bundle4 = rfq3aa8.q1ORKN;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", rfq3aa8.uTIfLNK0);
        bundle.putBoolean("active", rfq3aa8.uYRSwDm);
        bundle.putLong("triggered_timestamp", rfq3aa8.yxejkub);
        return bundle;
    }

    public static boolean ivfTYNl(String str, Bundle bundle) {
        if (aXYSYCVY.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        UhFXwfhx uhFXwfhx = zDWsfFRp;
        int size = uhFXwfhx.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = uhFXwfhx.get(i10);
            i10++;
            if (bundle.containsKey((String) obj)) {
                return false;
            }
        }
        return true;
    }

    public static boolean oZ7qYn(MY3jR.RFQ3AA8 rfq3aa8) {
        String str;
        if (rfq3aa8 == null || (str = rfq3aa8.eszJ2B0a) == null || str.isEmpty()) {
            return false;
        }
        Object obj = rfq3aa8.eLbhX59K;
        if ((obj != null && FLPyF60W.eszJ2B0a(obj) == null) || !zPJpxWz(str) || !osx7Pl0E(str, rfq3aa8.aXYSYCVY)) {
            return false;
        }
        String str2 = rfq3aa8.qLLw0g;
        if (str2 != null && (!ivfTYNl(str2, rfq3aa8.q1ORKN) || !dUI84(str, rfq3aa8.qLLw0g, rfq3aa8.q1ORKN))) {
            return false;
        }
        String str3 = rfq3aa8.oZ7qYn;
        if (str3 != null && (!ivfTYNl(str3, rfq3aa8.rjljd6i) || !dUI84(str, rfq3aa8.oZ7qYn, rfq3aa8.rjljd6i))) {
            return false;
        }
        String str4 = rfq3aa8.osx7Pl0E;
        if (str4 != null) {
            return ivfTYNl(str4, rfq3aa8.dUI84) && dUI84(str, rfq3aa8.osx7Pl0E, rfq3aa8.dUI84);
        }
        return true;
    }

    public static boolean osx7Pl0E(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (ivfTYNl.contains(str2)) {
            return false;
        }
        UhFXwfhx uhFXwfhx = osx7Pl0E;
        int size = uhFXwfhx.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = uhFXwfhx.get(i10);
            i10++;
            if (str2.matches((String) obj)) {
                return false;
            }
        }
        return true;
    }

    public static boolean rjljd6i(String str) {
        return !eszJ2B0a.contains(str);
    }

    public static void zDWsfFRp(String str, String str2, Bundle bundle) {
        if ("clx".equals(str) && "_ae".equals(str2)) {
            bundle.putLong("_r", 1L);
        }
    }

    public static boolean zPJpxWz(String str) {
        return !eLbhX59K.contains(str);
    }
}
