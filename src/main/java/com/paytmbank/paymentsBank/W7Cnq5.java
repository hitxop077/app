package com.paytmbank.paymentsBank;

import G8.LzHtV;
import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class W7Cnq5 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(String bankUserToken, Context context) {
            Intrinsics.checkNotNullParameter(bankUserToken, "bankUserToken");
            Intrinsics.checkNotNullParameter(context, "context");
            LzHtV.eszJ2B0a.oZ7qYn(context, "bank_user_token", bankUserToken, false);
        }

        public final String eLbhX59K(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String strELbhX59K = LzHtV.eszJ2B0a.eLbhX59K(context, "log_id_token", "", true);
            return strELbhX59K.length() == 0 ? "" : strELbhX59K;
        }

        public final String eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return LzHtV.eszJ2B0a.eLbhX59K(context, "bank_user_token", "", false);
        }

        public final void zDWsfFRp(String refreshToken, Context context) {
            Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
            Intrinsics.checkNotNullParameter(context, "context");
            LzHtV.eszJ2B0a.oZ7qYn(context, "bank_refresh_token", refreshToken, false);
        }

        public MY3jR() {
        }
    }

    public static final String eszJ2B0a(Context context) {
        return eszJ2B0a.eszJ2B0a(context);
    }
}
