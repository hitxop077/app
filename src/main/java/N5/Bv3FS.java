package N5;

import android.content.ContextWrapper;
import android.os.Build;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Bv3FS {
    public static boolean eLbhX59K;
    public static TelephonyManager eszJ2B0a;
    public static final LinkedHashSet aXYSYCVY = new LinkedHashSet();
    public static int zDWsfFRp = -1;

    public static void aXYSYCVY(int i10) {
        if (i10 == 0) {
            int i11 = zDWsfFRp;
            if (i11 == 2 || i11 == 1) {
                Iterator it2 = aXYSYCVY.iterator();
                while (it2.hasNext()) {
                    ((O5.MY3jR) it2.next()).eszJ2B0a();
                }
            }
        } else if (i10 == 1) {
            Iterator it3 = aXYSYCVY.iterator();
            while (it3.hasNext()) {
                ((O5.MY3jR) it3.next()).aXYSYCVY();
            }
        } else if (i10 == 2) {
            Iterator it4 = aXYSYCVY.iterator();
            while (it4.hasNext()) {
                ((O5.MY3jR) it4.next()).eLbhX59K();
            }
            p585t5.AAnYcst.nyeBEo(p585t5.AAnYcst.eszJ2B0a, "activeCall", "activeCall", null, 4, null);
        }
        zDWsfFRp = i10;
    }

    public static void eLbhX59K(O5.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        aXYSYCVY.add(listener);
    }

    public static void ivfTYNl(O5.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LinkedHashSet linkedHashSet = aXYSYCVY;
        linkedHashSet.remove(listener);
        if (linkedHashSet.size() <= 0) {
            if (eLbhX59K || eszJ2B0a != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    GU39Hcg.aXYSYCVY(eszJ2B0a);
                } else {
                    JQAVH.eszJ2B0a(eszJ2B0a);
                }
                zDWsfFRp = -1;
                eszJ2B0a = null;
                eLbhX59K = false;
            }
        }
    }

    public static void osx7Pl0E(ContextWrapper context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (aXYSYCVY.isEmpty()) {
            return;
        }
        int i10 = zDWsfFRp;
        if (i10 != -1 && i10 != 0) {
            aXYSYCVY(zDWsfFRp);
        }
        if (!eLbhX59K && fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_STATE") == 0) {
            Object systemService = context.getSystemService(p524r4.HicDZW.KEY_PHONE);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            eszJ2B0a = (TelephonyManager) systemService;
            Lx1jI lx1jI = new Lx1jI();
            if (Build.VERSION.SDK_INT >= 31) {
                GU39Hcg.eszJ2B0a(context, eszJ2B0a, lx1jI);
            } else {
                JQAVH.aXYSYCVY(eszJ2B0a, lx1jI);
            }
        }
    }

    public static boolean zDWsfFRp(ContextWrapper context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = zDWsfFRp;
        if (i10 != -1) {
            if (i10 != 2 && i10 != 1) {
                return false;
            }
        } else {
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_STATE") != 0) {
                return false;
            }
            Object systemService = context.getSystemService("telecom");
            TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
            p585t5.AAnYcst.nyeBEo(p585t5.AAnYcst.eszJ2B0a, "activeCall", "activeCall", null, 4, null);
            if (telecomManager == null || !telecomManager.isInCall()) {
                return false;
            }
        }
        return true;
    }
}
