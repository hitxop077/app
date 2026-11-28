package p381mc;

import android.app.Activity;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XR9Xco {
    public static final XR9Xco eszJ2B0a = new XR9Xco();
    public static Function2 aXYSYCVY = new Function2() { // from class: mc.JmXmcSi
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return XR9Xco.oZ7qYn((Activity) obj, (JQAVH) obj2);
        }
    };
    public static Function2 eLbhX59K = new Function2() { // from class: mc.Jg4Z0Io9
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(XR9Xco.dUI84((Context) obj, (String) obj2));
        }
    };
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {
        public final /* synthetic */ Activity aXYSYCVY;
        public final /* synthetic */ Function1 eLbhX59K;
        public final /* synthetic */ Ref.BooleanRef eszJ2B0a;

        public MY3jR(Ref.BooleanRef booleanRef, Activity activity, Function1 function1) {
            this.eszJ2B0a = booleanRef;
            this.aXYSYCVY = activity;
            this.eLbhX59K = function1;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public boolean onBlocked(Context context, ArrayList arrayList) {
            XR9Xco.osx7Pl0E(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            return true;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onCancelled() {
            XR9Xco.osx7Pl0E(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
            XR9Xco.osx7Pl0E(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            XR9Xco.osx7Pl0E(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }
    }

    public static final boolean dUI84(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        return VVpVRy.eLbhX59K(context, permission);
    }

    public static final Unit oZ7qYn(Activity activity, JQAVH handler) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(handler, "handler");
        VVpVRy.osx7Pl0E(activity, "android.permission.RECORD_AUDIO", VVpVRy.MY3jR.MICROPHONE, CJRCommonNetworkCall.VerticalId.HOME.value, "app_calling", null, handler);
        return Unit.INSTANCE;
    }

    public static final void osx7Pl0E(Ref.BooleanRef booleanRef, Activity activity, Function1 function1) {
        if (booleanRef.element) {
            return;
        }
        booleanRef.element = true;
        boolean zZDWsfFRp = eszJ2B0a.zDWsfFRp(activity);
        if (zZDWsfFRp) {
            AXWzg4r.eszJ2B0a.eszJ2B0a("CallingPermissions", "RECORD_AUDIO granted");
        } else {
            AXWzg4r.eszJ2B0a.aXYSYCVY("CallingPermissions", "RECORD_AUDIO denied - not launching. Grant it in Settings > Apps > Paytm > Permissions.");
        }
        function1.invoke(Boolean.valueOf(zZDWsfFRp));
    }

    public final void ivfTYNl(Activity activity, Function1 onResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (zDWsfFRp(activity)) {
            AXWzg4r.eszJ2B0a.eszJ2B0a("CallingPermissions", "RECORD_AUDIO already granted");
            onResult.invoke(Boolean.TRUE);
        } else {
            AXWzg4r.eszJ2B0a.eszJ2B0a("CallingPermissions", "requesting RECORD_AUDIO via PermissionWrapper");
            aXYSYCVY.invoke(activity, new MY3jR(new Ref.BooleanRef(), activity, onResult));
        }
    }

    public final boolean zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ((Boolean) eLbhX59K.invoke(context, "android.permission.RECORD_AUDIO")).booleanValue();
    }
}
