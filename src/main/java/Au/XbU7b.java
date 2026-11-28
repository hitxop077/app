package Au;

import Z9.Ncz6mJ;
import android.content.Context;
import android.os.Build;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class XbU7b {
    public static boolean eLbhX59K;
    public static volatile JQAVH eszJ2B0a;
    public static final Object aXYSYCVY = new Object();
    public static final ArrayList zDWsfFRp = new ArrayList();

    public static void aXYSYCVY(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            new N1vNRFSd(applicationContext).osx7Pl0E(Lx1jI.ihueSqAL);
        } catch (Exception e10) {
            synchronized (aXYSYCVY) {
                eLbhX59K = false;
                zDWsfFRp.clear();
                Unit unit = Unit.INSTANCE;
                LogUtil logUtil = LogUtil.INSTANCE;
                e10.getLocalizedMessage();
                logUtil.getClass();
            }
        }
    }

    public static void eLbhX59K(Context context, Rule rule, VVpVRy mode) {
        boolean z10;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (Build.VERSION.SDK_INT < 31) {
            LogUtil.INSTANCE.getClass();
            return;
        }
        JQAVH jqavh = eszJ2B0a;
        if (jqavh != null) {
            LogUtil logUtil = LogUtil.INSTANCE;
            rule.getRuleid();
            logUtil.getClass();
            eszJ2B0a(jqavh, rule, mode);
            return;
        }
        synchronized (aXYSYCVY) {
            try {
                zDWsfFRp.add(TuplesKt.to(rule, mode));
                z10 = eLbhX59K;
                if (z10) {
                    LogUtil logUtil2 = LogUtil.INSTANCE;
                    rule.getRuleid();
                    logUtil2.getClass();
                } else {
                    eLbhX59K = true;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            return;
        }
        aXYSYCVY(context);
    }

    public static void eszJ2B0a(JQAVH jqavh, Rule rule, VVpVRy vVpVRy) {
        boolean zAreEqual;
        LogUtil logUtil = LogUtil.INSTANCE;
        boolean z10 = jqavh.eszJ2B0a;
        Objects.toString(rule);
        Objects.toString(vVpVRy);
        logUtil.getClass();
        int iOrdinal = vVpVRy.ordinal();
        if (iOrdinal != 0) {
            zAreEqual = true;
            if (iOrdinal == 1) {
                zAreEqual = Intrinsics.areEqual(jqavh.osx7Pl0E, Boolean.TRUE);
            } else {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                Boolean bool = jqavh.dUI84;
                Boolean bool2 = Boolean.TRUE;
                if (!Intrinsics.areEqual(bool, bool2) && !Intrinsics.areEqual(jqavh.oZ7qYn, bool2)) {
                    zAreEqual = false;
                }
            }
        } else {
            zAreEqual = jqavh.eszJ2B0a;
        }
        if (zAreEqual) {
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.xAepMXB(rule, jqavh.rjljd6i);
        }
    }
}
