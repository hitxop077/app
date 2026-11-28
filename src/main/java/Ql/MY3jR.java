package Ql;

import Pl.XbU7b;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final Class aXYSYCVY() {
        Object obj = XbU7b.eszJ2B0a.eszJ2B0a().getActivityMap().get(Pl.MY3jR.EnumC0159MY3jR.AuthActivity);
        Intrinsics.checkNotNull(obj);
        return (Class) obj;
    }

    public final Intent eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XbU7b.eszJ2B0a.eszJ2B0a().getMainActivityIntent(context);
    }

    public final Class eszJ2B0a() {
        Object obj = XbU7b.eszJ2B0a.eszJ2B0a().getActivityMap().get(Pl.MY3jR.EnumC0159MY3jR.ActiveSubscriptionActivity);
        Intrinsics.checkNotNull(obj);
        return (Class) obj;
    }

    public final Class ivfTYNl() {
        Object obj = XbU7b.eszJ2B0a.eszJ2B0a().getActivityMap().get(Pl.MY3jR.EnumC0159MY3jR.AJRRechargePaymentActivity);
        Intrinsics.checkNotNull(obj);
        return (Class) obj;
    }

    public final Class osx7Pl0E() {
        Object obj = XbU7b.eszJ2B0a.eszJ2B0a().getActivityMap().get(Pl.MY3jR.EnumC0159MY3jR.WebViewActivity);
        Intrinsics.checkNotNull(obj);
        return (Class) obj;
    }

    public final Class zDWsfFRp() {
        Object obj = XbU7b.eszJ2B0a.eszJ2B0a().getActivityMap().get(Pl.MY3jR.EnumC0159MY3jR.ORDER_SUMMARY);
        Intrinsics.checkNotNull(obj);
        return (Class) obj;
    }
}
