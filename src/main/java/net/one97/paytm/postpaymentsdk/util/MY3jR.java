package net.one97.paytm.postpaymentsdk.util;

import android.content.Context;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.cllibsdk.hawkeye.CLlibHawkeyeEventBuilder;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.util.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC1902MY3jR {
        CRITICAL,
        HIGH,
        MEDIUM,
        LOW;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC1902MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public static final void eLbhX59K(Context context, Throwable throwable, String screenName, String str, EnumC1902MY3jR severity) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(severity, "severity");
        if (context == null) {
            try {
                context = eszJ2B0a.aXYSYCVY();
                if (context == null) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        MY3jR mY3jR = eszJ2B0a;
        String simpleName = throwable.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        String message = throwable.getMessage();
        if (message == null) {
            message = "no message";
        }
        new CLlibHawkeyeEventBuilder().setScreenName(screenName).setFlow("unhandled_catch").setVerticalId("PostPayment").setCustomMessage(mY3jR.eszJ2B0a(severity, simpleName, message, str)).pushHawkEyeEvent(context);
    }

    public final Context aXYSYCVY() {
        try {
            IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
            if (ppsListener != null) {
                return ppsListener.getApplicationContext();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final String eszJ2B0a(EnumC1902MY3jR enumC1902MY3jR, String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sev=");
        sb2.append(enumC1902MY3jR.name());
        sb2.append("|type=");
        sb2.append(str);
        sb2.append("|msg=");
        sb2.append(zDWsfFRp(str2));
        if (str3 != null && !StringsKt.isBlank(str3)) {
            sb2.append("|ctx=");
            sb2.append(str3);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String zDWsfFRp(String str) {
        return StringsKt.take(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, "|", " ", false, 4, (Object) null), "\n", " ", false, 4, (Object) null), "\r", "", false, 4, (Object) null), 500);
    }
}
