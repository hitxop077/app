package com.paytm.android.pd.tomobilenew.usecase;

import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class DrXCNOo9 {
    public static /* synthetic */ boolean aXYSYCVY(int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = Random.INSTANCE.nextInt(100);
        }
        return eszJ2B0a(i10, i11);
    }

    public static final String eLbhX59K(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        String simpleName = error.getClass().getSimpleName();
        String message = error.getMessage();
        if (message == null) {
            message = "";
        }
        return osx7Pl0E(simpleName + ": " + message);
    }

    public static final boolean eszJ2B0a(int i10, int i11) {
        if (i10 >= 100) {
            return true;
        }
        return i10 > 0 && i11 < i10;
    }

    public static final String ivfTYNl(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (StringsKt.equals(source, "Initial Load", true)) {
            return "initial";
        }
        if (Intrinsics.areEqual(source, SFConstants.SF_RESPONSE)) {
            return SFConstants.SF_RESPONSE;
        }
        if (StringsKt.startsWith$default(source, "refresh_suggestion_", false, 2, (Object) null) && (StringsKt.contains((CharSequence) source, (CharSequence) "PIN", true) || StringsKt.contains((CharSequence) source, (CharSequence) "FAVOURITE", true))) {
            return "refresh_pin_unpin";
        }
        if (Intrinsics.areEqual(source, "refresh_suggestion_DELETE_CHAT")) {
            return "refresh_chat_sync";
        }
        StringsKt.startsWith$default(source, "refresh_suggestion_", false, 2, (Object) null);
        return "refresh_unknown";
    }

    public static final String osx7Pl0E(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return StringsKt.take(reason, 120);
    }

    public static final long zDWsfFRp() {
        return System.nanoTime() / 1000000;
    }
}
