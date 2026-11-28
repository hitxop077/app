package X5;

import android.content.Context;
import android.content.SharedPreferences;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.notification.GU39Hcg;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p282j6.Bv3FS;
import p466p6.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements MY3jR {
    public C6.AAnYcst aXYSYCVY;
    public final Context eszJ2B0a;

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        eLbhX59K();
    }

    public final C6.AAnYcst aXYSYCVY() {
        if (this.aXYSYCVY == null) {
            synchronized (this) {
                try {
                    if (this.aXYSYCVY == null) {
                        if (GU39Hcg.aXYSYCVY.rjljd6i() == null) {
                            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).aXYSYCVY("PaytmNotifications.appContext == null", new Object[0]);
                        }
                        this.aXYSYCVY = C6.AAnYcst.aXYSYCVY.osx7Pl0E(this.eszJ2B0a, CJRCommonNetworkCall.VerticalId.NOTIFICATION_SDK);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C6.AAnYcst aAnYcst = this.aXYSYCVY;
        Intrinsics.checkNotNull(aAnYcst);
        return aAnYcst;
    }

    public void eLbhX59K() {
        Context contextRjljd6i = GU39Hcg.aXYSYCVY.rjljd6i();
        boolean z10 = false;
        SharedPreferences sharedPreferences = contextRjljd6i != null ? contextRjljd6i.getSharedPreferences("com.paytm.android_notification.prefernces", 0) : null;
        com.paytm.paicommon.MY3jR mY3jR = new com.paytm.paicommon.MY3jR(LNd998w.MY3jR.PUSH_SIGNAL);
        if (sharedPreferences != null && sharedPreferences.contains(mY3jR.eszJ2B0a("PUSH_notification_id", "PUSH_")) && sharedPreferences.getInt(mY3jR.eszJ2B0a("PUSH_notification_id", "PUSH_"), 0) != 0) {
            z10 = true;
        }
        if (sharedPreferences == null || !z10) {
            return;
        }
        mY3jR.eLbhX59K(sharedPreferences, aXYSYCVY(), "PUSH_notification_id", "PUSH_");
    }

    @Override // X5.MY3jR
    public synchronized int eszJ2B0a() {
        int i10;
        C6.AAnYcst aAnYcstAXYSYCVY = aXYSYCVY();
        int iJAM6dcNA = C6.AAnYcst.jAM6dcNA(aAnYcstAXYSYCVY, "PUSH_notification_id", 0, false, 4, null);
        aAnYcstAXYSYCVY.eTQUrp("PUSH_notification_id", iJAM6dcNA + 1, false);
        i10 = iJAM6dcNA + 5001;
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        LNd998w.MY3jR mY3jR = LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(SharedPref)(NotificationPref) - getNotificationId() : [PUSH_notification_id] " + i10, new Object[0]);
        return i10;
    }
}
