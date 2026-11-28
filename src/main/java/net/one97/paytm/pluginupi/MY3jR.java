package net.one97.paytm.pluginupi;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.model.JmXmcSi;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static Context aXYSYCVY;
    public static JmXmcSi eLbhX59K;
    public static Xj.RFQ3AA8 zDWsfFRp;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static Yj.AAnYcst ivfTYNl = new Yj.MY3jR();
    public static Xj.AAnYcst osx7Pl0E = new Xj.MY3jR();
    public static Wj.AAnYcst dUI84 = new Wj.MY3jR();
    public static String oZ7qYn = "debug";
    public static boolean rjljd6i = true;
    public static final int zPJpxWz = 8;

    public final Yj.AAnYcst aXYSYCVY() {
        return ivfTYNl;
    }

    public final void dUI84(JmXmcSi pluginMetadata, Xj.RFQ3AA8 upiPluginOperationHandler) {
        Intrinsics.checkNotNullParameter(pluginMetadata, "pluginMetadata");
        Intrinsics.checkNotNullParameter(upiPluginOperationHandler, "upiPluginOperationHandler");
        eLbhX59K = pluginMetadata;
        zDWsfFRp = upiPluginOperationHandler;
        rjljd6i = true;
    }

    public final Xj.AAnYcst eLbhX59K() {
        return osx7Pl0E;
    }

    public final Context eszJ2B0a() {
        return aXYSYCVY;
    }

    public final Wj.AAnYcst ivfTYNl() {
        return dUI84;
    }

    public final boolean oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Lx1jI.ywA25jds(context);
    }

    public final Xj.RFQ3AA8 osx7Pl0E() {
        return zDWsfFRp;
    }

    public final void qLLw0g(Yj.AAnYcst aAnYcst, Xj.AAnYcst aAnYcst2, Wj.AAnYcst aAnYcst3) {
        if (aAnYcst != null) {
            ivfTYNl = aAnYcst;
        }
        if (aAnYcst2 != null) {
            osx7Pl0E = aAnYcst2;
        }
        if (aAnYcst3 != null) {
            dUI84 = aAnYcst3;
        }
    }

    public final void rjljd6i(Context context) {
        aXYSYCVY = context;
    }

    public final JmXmcSi zDWsfFRp() {
        return eLbhX59K;
    }

    public final void zPJpxWz(String buildType) {
        Intrinsics.checkNotNullParameter(buildType, "buildType");
        oZ7qYn = buildType;
    }
}
