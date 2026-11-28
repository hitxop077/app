package rcdojyi7;

import android.content.Context;
import android.content.SharedPreferences;
import dwu4u.RkdvoZ;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{"fb_mobile_purchase", "StartTrial", "Subscribe"});

    public static final void dUI84(final String str, final String str2) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return;
        }
        try {
            final Context contextQ1ORKN = O5Z56VT6.q1ORKN();
            if (contextQ1ORKN == null || str == null || str2 == null) {
                return;
            }
            O5Z56VT6.rtsRj().execute(new Runnable() { // from class: rcdojyi7.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    RFQ3AA8.oZ7qYn(contextQ1ORKN, str2, str);
                }
            });
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
        }
    }

    public static final void ivfTYNl(final String applicationId, final besgcl9a.LNd998w event) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(event, "event");
            if (eszJ2B0a.eLbhX59K(event)) {
                O5Z56VT6.rtsRj().execute(new Runnable() { // from class: rcdojyi7.MY3jR
                    @Override // java.lang.Runnable
                    public final void run() {
                        RFQ3AA8.osx7Pl0E(applicationId, event);
                    }
                });
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
        }
    }

    public static final void oZ7qYn(Context context, String str, String str2) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "$context");
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            String strStringPlus = Intrinsics.stringPlus(str2, "pingForOnDevice");
            if (sharedPreferences.getLong(strStringPlus, 0L) == 0) {
                N1vNRFSd.ivfTYNl(str2);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(strStringPlus, System.currentTimeMillis());
                editorEdit.apply();
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
        }
    }

    public static final void osx7Pl0E(String applicationId, besgcl9a.LNd998w event) {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
            Intrinsics.checkNotNullParameter(event, "$event");
            N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
            N1vNRFSd.eLbhX59K(applicationId, CollectionsKt.listOf(event));
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
        }
    }

    public static final boolean zDWsfFRp() {
        if (btgy23u.MY3jR.zDWsfFRp(RFQ3AA8.class)) {
            return false;
        }
        try {
            return (O5Z56VT6.sMxPLer(O5Z56VT6.q1ORKN()) || RkdvoZ.yiLiUsMh() || !N1vNRFSd.aXYSYCVY()) ? false : true;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, RFQ3AA8.class);
            return false;
        }
    }

    public final boolean eLbhX59K(besgcl9a.LNd998w lNd998w) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            return !lNd998w.isImplicit() || (lNd998w.isImplicit() && aXYSYCVY.contains(lNd998w.getName()));
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }
}
