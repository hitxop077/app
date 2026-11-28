package net.one97.paytm.pluginupi.common.utils;

import android.content.Context;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.cllibsdk.hawkeye.CLlibHawkeyeEventBuilder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        CRITICAL,
        HIGH,
        MEDIUM,
        LOW;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public static final void aXYSYCVY(Context context, Throwable e10, String screenName, String customMessage, MY3jR severity) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(e10, "e");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(severity, "severity");
        if (context == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                objM429constructorimpl = Result.m429constructorimpl(rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.getApplicationContext() : null);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            context = (Context) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        }
        if (context == null) {
            O0DWnU.eLbhX59K("CatchLeakLogger", "[" + screenName + "] caught exception (no context, Hawkeye skipped): " + e10.getMessage(), e10);
            return;
        }
        try {
            new CLlibHawkeyeEventBuilder().setCustomMessage(eszJ2B0a.eszJ2B0a(severity, e10, customMessage)).setScreenName(screenName).setFlow("unhandled_catch").setVerticalId("TPAP_MONEYTRANSFER").pushHawkEyeEvent(context);
        } catch (Exception e11) {
            O0DWnU.eLbhX59K("CatchLeakLogger", "[" + screenName + "] Hawkeye push failed: " + e11.getMessage(), e11);
        }
    }

    public final String eszJ2B0a(MY3jR mY3jR, Throwable th2, String str) {
        String strName = mY3jR.name();
        String simpleName = th2.getClass().getSimpleName();
        String message = th2.getMessage();
        if (message == null) {
            message = p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        String str2 = "sev=" + strName + "|type=" + simpleName + "|msg=" + message;
        if (StringsKt.isBlank(str)) {
            return str2;
        }
        return str2 + "|ctx=" + str;
    }
}
