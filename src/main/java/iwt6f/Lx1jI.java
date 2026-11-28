package iwt6f;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI {
    public static final Lx1jI eszJ2B0a = new Lx1jI();
    public static final AtomicBoolean aXYSYCVY = new AtomicBoolean(false);

    public static final void aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(Lx1jI.class)) {
            return;
        }
        try {
            if (aXYSYCVY.get()) {
                if (eszJ2B0a.eLbhX59K()) {
                    dwu4u.LNd998w lNd998w = dwu4u.LNd998w.eszJ2B0a;
                    if (dwu4u.LNd998w.dUI84(dwu4u.LNd998w.AAnYcst.IapLoggingLib2)) {
                        XbU7b xbU7b = XbU7b.eszJ2B0a;
                        XbU7b.zDWsfFRp(O5Z56VT6.q1ORKN());
                        return;
                    }
                }
                MY3jR.dUI84();
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, Lx1jI.class);
        }
    }

    public static final void eszJ2B0a() {
        if (btgy23u.MY3jR.zDWsfFRp(Lx1jI.class)) {
            return;
        }
        try {
            aXYSYCVY.set(true);
            aXYSYCVY();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, Lx1jI.class);
        }
    }

    public final boolean eLbhX59K() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            Context contextQ1ORKN = O5Z56VT6.q1ORKN();
            ApplicationInfo applicationInfo = contextQ1ORKN.getPackageManager().getApplicationInfo(contextQ1ORKN.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "context.packageManager.getApplicationInfo(\n              context.packageName, PackageManager.GET_META_DATA)");
            String string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version");
            return string != null && Integer.parseInt((String) StringsKt.split$default((CharSequence) string, new String[]{"."}, false, 3, 2, (Object) null).get(0)) >= 2;
        } catch (Exception unused) {
            return false;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }
}
