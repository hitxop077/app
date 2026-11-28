package besgcl9a;

import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Qq2TyU2J {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final NUIvmoc eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Executor aXYSYCVY() {
            return NUIvmoc.eLbhX59K.oZ7qYn();
        }

        public final U080F.AAnYcst eLbhX59K() {
            return NUIvmoc.eLbhX59K.zPJpxWz();
        }

        public final Qq2TyU2J eszJ2B0a(String activityName, String str, AccessToken accessToken) {
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            return new Qq2TyU2J(activityName, str, accessToken);
        }

        public final void ivfTYNl(Map ud2) {
            Intrinsics.checkNotNullParameter(ud2, "ud");
            UjGBKKw.dUI84(ud2);
        }

        public final String zDWsfFRp() {
            return NUIvmoc.eLbhX59K.q1ORKN();
        }

        public MY3jR() {
        }
    }

    public Qq2TyU2J(NUIvmoc loggerImpl) {
        Intrinsics.checkNotNullParameter(loggerImpl, "loggerImpl");
        this.eszJ2B0a = loggerImpl;
    }

    public final void aXYSYCVY(Bundle parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        if (((parameters.getInt("previous") & 2) != 0) || ui8rywy.O5Z56VT6.mTWLV()) {
            this.eszJ2B0a.yxejkub("fb_sdk_settings_changed", null, parameters);
        }
    }

    public final void dUI84(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (ui8rywy.O5Z56VT6.mTWLV()) {
            this.eszJ2B0a.jAM6dcNA(bigDecimal, currency, bundle);
        }
    }

    public final void eLbhX59K(String str, double d10, Bundle bundle) {
        if (ui8rywy.O5Z56VT6.mTWLV()) {
            this.eszJ2B0a.qLLw0g(str, d10, bundle);
        }
    }

    public final void eszJ2B0a() {
        this.eszJ2B0a.zPJpxWz();
    }

    public final void ivfTYNl(String str, String str2) {
        this.eszJ2B0a.uYRSwDm(str, str2);
    }

    public final void osx7Pl0E(String str, BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (ui8rywy.O5Z56VT6.mTWLV()) {
            this.eszJ2B0a.mTWLV(str, bigDecimal, currency, bundle);
        }
    }

    public final void zDWsfFRp(String str, Bundle bundle) {
        if (ui8rywy.O5Z56VT6.mTWLV()) {
            this.eszJ2B0a.q1ORKN(str, bundle);
        }
    }

    public Qq2TyU2J(Context context) {
        this(new NUIvmoc(context, (String) null, (AccessToken) null));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Qq2TyU2J(String activityName, String str, AccessToken accessToken) {
        this(new NUIvmoc(activityName, str, accessToken));
        Intrinsics.checkNotNullParameter(activityName, "activityName");
    }
}
