package Bk;

import C6.AAnYcst;
import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static volatile MY3jR ivfTYNl;
    public final Context eszJ2B0a;
    public static final C0012MY3jR aXYSYCVY = new C0012MY3jR(null);
    public static final int eLbhX59K = 8;
    public static final String zDWsfFRp = MY3jR.class.getSimpleName();

    /* JADX INFO: renamed from: Bk.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0012MY3jR {
        public /* synthetic */ C0012MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a(Context context) {
            MY3jR mY3jR;
            Intrinsics.checkNotNullParameter(context, "context");
            Context applicationContext = context.getApplicationContext();
            MY3jR mY3jR2 = MY3jR.ivfTYNl;
            if (mY3jR2 != null) {
                return mY3jR2;
            }
            synchronized (this) {
                mY3jR = MY3jR.ivfTYNl;
                if (mY3jR == null) {
                    Intrinsics.checkNotNull(applicationContext);
                    mY3jR = new MY3jR(applicationContext, null);
                    MY3jR.ivfTYNl = mY3jR;
                }
            }
            return mY3jR;
        }

        public C0012MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public final int eLbhX59K() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).rJCQt16("upi_plugin_zero_account_caution_bottom_sheet_display_count", 0, true);
    }

    public final void ivfTYNl(int i10, long j10) {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
        aAnYcstAXYSYCVY.eTQUrp("upi_plugin_zero_account_caution_bottom_sheet_display_count", i10, true);
        aAnYcstAXYSYCVY.nyeBEo("upi_plugin_zero_account_caution_bottom_sheet_last_display_time", j10, true);
    }

    public final long zDWsfFRp() {
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).rtsRj("upi_plugin_zero_account_caution_bottom_sheet_last_display_time", 0L, true);
    }

    public MY3jR(Context context) {
        this.eszJ2B0a = context;
    }
}
