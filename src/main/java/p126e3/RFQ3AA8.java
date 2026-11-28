package p126e3;

import android.content.Context;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final String aXYSYCVY = "CHAT";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {
        public final /* synthetic */ Function0 aXYSYCVY;
        public final /* synthetic */ Function0 eLbhX59K;
        public final /* synthetic */ Function0 eszJ2B0a;

        public MY3jR(Function0 function0, Function0 function1, Function0 function2) {
            this.eszJ2B0a = function0;
            this.aXYSYCVY = function1;
            this.eLbhX59K = function2;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onCancelled() {
            super.onCancelled();
            this.eLbhX59K.invoke();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
            this.aXYSYCVY.invoke();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            this.eszJ2B0a.invoke();
        }
    }

    public static final void eLbhX59K(Context context, String screenName, Function0 onPermissionGranted, Function0 onPermissionDenied, Function0 onPermissionDialogCancelled) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(onPermissionGranted, "onPermissionGranted");
        Intrinsics.checkNotNullParameter(onPermissionDenied, "onPermissionDenied");
        Intrinsics.checkNotNullParameter(onPermissionDialogCancelled, "onPermissionDialogCancelled");
        VVpVRy.rjljd6i(context, new String[]{"android.permission.READ_CONTACTS"}, VVpVRy.MY3jR.CONTACTS, aXYSYCVY, screenName, screenName, new MY3jR(onPermissionGranted, onPermissionDenied, onPermissionDialogCancelled));
    }

    public static final Unit ivfTYNl() {
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E() {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void zDWsfFRp(Context context, String str, Function0 function0, Function0 function1, Function0 function2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function1 = new Function0() { // from class: e3.MY3jR
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RFQ3AA8.ivfTYNl();
                }
            };
        }
        if ((i10 & 16) != 0) {
            function2 = new Function0() { // from class: e3.AAnYcst
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RFQ3AA8.osx7Pl0E();
                }
            };
        }
        eLbhX59K(context, str, function0, function1, function2);
    }
}
