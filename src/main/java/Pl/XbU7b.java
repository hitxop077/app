package Pl;

import android.content.Context;
import android.content.IntentFilter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.CJRJarvisCommonComponentImpl;
import net.one97.paytm.recharge.common.utils.CJRRechargeAuthReceiver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b {
    public static AAnYcst aXYSYCVY;
    public static LNd998w eLbhX59K;
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static N1vNRFSd ivfTYNl;
    public static RFQ3AA8 osx7Pl0E;
    public static MY3jR zDWsfFRp;

    public final Context aXYSYCVY() {
        return ivfTYNl().getApplicationContext();
    }

    public final void dUI84() {
        try {
            int i10 = CJRJarvisCommonComponentImpl.$stable;
            Object objNewInstance = CJRJarvisCommonComponentImpl.class.getConstructor(null).newInstance(null);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type net.one97.paytm.recharge.di.IJRRechargeComponent");
            osx7Pl0E((AAnYcst) objNewInstance);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final RFQ3AA8 eLbhX59K() {
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst == null) {
            aAnYcst = null;
        }
        osx7Pl0E = aAnYcst;
        if (aAnYcst != null) {
            Intrinsics.checkNotNull(aAnYcst);
            return aAnYcst;
        }
        dUI84();
        AAnYcst aAnYcst2 = aXYSYCVY;
        Intrinsics.checkNotNull(aAnYcst2, "null cannot be cast to non-null type net.one97.paytm.recharge.di.IJRRechargeEvents");
        osx7Pl0E = aAnYcst2;
        Intrinsics.checkNotNull(aAnYcst2);
        return aAnYcst2;
    }

    public final MY3jR eszJ2B0a() {
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst == null) {
            aAnYcst = null;
        }
        zDWsfFRp = aAnYcst;
        if (aXYSYCVY != null) {
            Intrinsics.checkNotNull(aAnYcst);
            return aAnYcst;
        }
        dUI84();
        AAnYcst aAnYcst2 = aXYSYCVY;
        Intrinsics.checkNotNull(aAnYcst2, "null cannot be cast to non-null type net.one97.paytm.recharge.di.IJRActivityNavigationHelper");
        zDWsfFRp = aAnYcst2;
        Intrinsics.checkNotNull(aAnYcst2);
        return aAnYcst2;
    }

    public final N1vNRFSd ivfTYNl() {
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst == null) {
            aAnYcst = null;
        }
        ivfTYNl = aAnYcst;
        if (aAnYcst != null) {
            Intrinsics.checkNotNull(aAnYcst);
            return aAnYcst;
        }
        dUI84();
        AAnYcst aAnYcst2 = aXYSYCVY;
        AAnYcst aAnYcst3 = aAnYcst2 != null ? aAnYcst2 : null;
        ivfTYNl = aAnYcst3;
        Intrinsics.checkNotNull(aAnYcst3);
        return aAnYcst3;
    }

    public final void osx7Pl0E(AAnYcst mIJRDependencyHelper) {
        Intrinsics.checkNotNullParameter(mIJRDependencyHelper, "mIJRDependencyHelper");
        aXYSYCVY = mIJRDependencyHelper;
        Context contextAXYSYCVY = aXYSYCVY();
        if (contextAXYSYCVY != null) {
            aedbszp.MY3jR.aXYSYCVY(contextAXYSYCVY).eLbhX59K(new CJRRechargeAuthReceiver(), new IntentFilter("action_update_login_status"));
        }
    }

    public final LNd998w zDWsfFRp() {
        AAnYcst aAnYcst = aXYSYCVY;
        if (aAnYcst == null) {
            aAnYcst = null;
        }
        eLbhX59K = aAnYcst;
        if (aAnYcst != null) {
            Intrinsics.checkNotNull(aAnYcst);
            return aAnYcst;
        }
        dUI84();
        AAnYcst aAnYcst2 = aXYSYCVY;
        AAnYcst aAnYcst3 = aAnYcst2 != null ? aAnYcst2 : null;
        eLbhX59K = aAnYcst3;
        Intrinsics.checkNotNull(aAnYcst3);
        return aAnYcst3;
    }
}
