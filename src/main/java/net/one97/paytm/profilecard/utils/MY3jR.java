package net.one97.paytm.profilecard.utils;

import android.app.Activity;
import android.os.Build;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MY3jR extends VX4rr {
    public static final C1943MY3jR eszJ2B0a = new C1943MY3jR(null);

    /* JADX INFO: renamed from: net.one97.paytm.profilecard.utils.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1943MY3jR {
        public /* synthetic */ C1943MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY() {
            return true;
        }

        public final boolean eLbhX59K() {
            return Build.VERSION.SDK_INT < 29;
        }

        public final boolean eszJ2B0a(Activity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return zDWsfFRp(context);
        }

        public final void ivfTYNl(Activity activity, String screenName, JQAVH handler) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(handler, "handler");
            VVpVRy.rjljd6i(activity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, VVpVRy.MY3jR.IMAGE, "Home", screenName, "", handler);
        }

        public final boolean zDWsfFRp(Activity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (Build.VERSION.SDK_INT >= 29) {
                return true;
            }
            return VVpVRy.eLbhX59K(context, "android.permission.WRITE_EXTERNAL_STORAGE");
        }

        public C1943MY3jR() {
        }
    }
}
