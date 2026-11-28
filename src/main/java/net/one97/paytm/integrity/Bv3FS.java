package net.one97.paytm.integrity;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.NetworkModule;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.S9Hj6Bxi;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS {
    public static boolean aXYSYCVY;
    public static boolean eLbhX59K;
    public static boolean ivfTYNl;
    public static boolean osx7Pl0E;
    public static boolean zDWsfFRp;
    public static final Bv3FS eszJ2B0a = new Bv3FS();
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements p675w5.MY3jR {
        @Override // p675w5.MY3jR
        public void eszJ2B0a(boolean z10, Map p10) {
            Intrinsics.checkNotNullParameter(p10, "p1");
            if (z10) {
                Bv3FS.eszJ2B0a.oyaOvpOs(p10);
            } else {
                Bv3FS.eszJ2B0a.jAM6dcNA();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements p675w5.LNd998w {
        @Override // p675w5.LNd998w
        public void eszJ2B0a(boolean z10, Map p10) {
            Intrinsics.checkNotNullParameter(p10, "p1");
            if (z10) {
                Bv3FS.eszJ2B0a.bsO5Vo(p10);
            } else {
                Bv3FS.eszJ2B0a.jAM6dcNA();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements p675w5.RFQ3AA8 {
        @Override // p675w5.RFQ3AA8
        public void eszJ2B0a(boolean z10, Map p10) {
            Intrinsics.checkNotNullParameter(p10, "p1");
            if (z10) {
                Bv3FS.eszJ2B0a.rtsRj(p10);
            } else {
                Bv3FS.eszJ2B0a.jAM6dcNA();
            }
        }
    }

    public static final Unit q1ORKN() {
        eszJ2B0a.oZ7qYn();
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(Context context, String str) {
        String strYxejkub = eszJ2B0a.yxejkub(context);
        if (strYxejkub != null && !Intrinsics.areEqual(strYxejkub, str)) {
            p585t5.AAnYcst.eszJ2B0a.wtGiK9b(strYxejkub, new Function0() { // from class: net.one97.paytm.integrity.Lx1jI
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Bv3FS.q1ORKN();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public final void bsO5Vo(Map map) {
        aXYSYCVY = true;
        Objects.toString(map);
        NetworkModule.setUserAgent(S9Hj6Bxi.eszJ2B0a.zDWsfFRp(CJRJarvisApplication.INSTANCE.aXYSYCVY()));
        net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY("IntegrityEventRo", map.toString(), "", "", 0, 0L);
        p066c2.MY3jR.zDWsfFRp();
        PI2oT3rO.eLbhX59K();
    }

    public final void jAM6dcNA() {
        NetworkModule.setUserAgent(S9Hj6Bxi.eszJ2B0a.zDWsfFRp(CJRJarvisApplication.INSTANCE.aXYSYCVY()));
    }

    public final boolean mTWLV() {
        return eLbhX59K;
    }

    public final void n84TFkA9() {
        ivfTYNl = false;
    }

    public final void oZ7qYn() {
        List listMutableListOf = CollectionsKt.mutableListOf(A5.RFQ3AA8.CHECK_MAGISK_BINARY, A5.RFQ3AA8.CHECK_ROOT_NATIVE, A5.RFQ3AA8.CHECK_SU_EXISTS, A5.RFQ3AA8.DANGEROUS_PROPS, A5.RFQ3AA8.DETECT_TEST_KEYS, A5.RFQ3AA8.KNOWN_ROOT_CLOAKING_PACKAGES, A5.RFQ3AA8.KNOWN_DANGEROUS_APPS, A5.RFQ3AA8.KNOWN_ROOT_PACKAGES, A5.RFQ3AA8.CHECK_WRITABLE_PATHS, A5.RFQ3AA8.CHECK_SU_PATHS, A5.RFQ3AA8.CHECK_MAGISK_HIDE, A5.RFQ3AA8.CHECK_HIDE_MY_APP_MODULE);
        p585t5.AAnYcst aAnYcst = p585t5.AAnYcst.eszJ2B0a;
        aAnYcst.rJCQt16(listMutableListOf, new MY3jR());
        aAnYcst.uYRSwDm(CollectionsKt.mutableListOf(A5.MY3jR.CHECK_EMU_KEYWORDS, A5.MY3jR.CHECK_EMU_PATHS, A5.MY3jR.CHECK_EMU_KNOWN_NUMBERS), new AAnYcst());
        aAnYcst.mTWLV(CollectionsKt.mutableListOf(A5.AAnYcst.CHECK_APP_DEBUGGABLE), new RFQ3AA8());
    }

    public final void oyaOvpOs(Map map) {
        eLbhX59K = true;
        Objects.toString(map);
        NetworkModule.setUserAgent(S9Hj6Bxi.eszJ2B0a.zDWsfFRp(CJRJarvisApplication.INSTANCE.aXYSYCVY()));
        net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY("IntegrityEventEmu", map.toString(), "", "", 0, 0L);
        p066c2.MY3jR.zDWsfFRp();
        PI2oT3rO.eLbhX59K();
    }

    public final boolean rJCQt16() {
        return aXYSYCVY;
    }

    public final void rjljd6i() {
        p585t5.AAnYcst.eszJ2B0a.yxejkub(new LNd998w());
    }

    public final void rtsRj(Map map) {
        zDWsfFRp = true;
        Objects.toString(map);
        NetworkModule.setUserAgent(S9Hj6Bxi.eszJ2B0a.zDWsfFRp(CJRJarvisApplication.INSTANCE.aXYSYCVY()));
        net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY("IntegrityEventOther", map.toString(), "", "", 0, 0L);
        if (p480pl.MY3jR.zPJpxWz()) {
            p066c2.MY3jR.zDWsfFRp();
            PI2oT3rO.eLbhX59K();
        }
    }

    public final C6.AAnYcst uTIfLNK0(Context context) {
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
    }

    public final boolean uYRSwDm(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!p480pl.MY3jR.uTIfLNK0()) {
            return p585t5.JQAVH.eszJ2B0a.uYRSwDm(context) || mTWLV() || rJCQt16() || C6.AAnYcst.q1ORKN(uTIfLNK0(context), "is_app_tampered", false, false, 4, null) || ivfTYNl;
        }
        if (!osx7Pl0E) {
            osx7Pl0E = true;
            net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY("Integrity", "RootChecksBypassed", "", "", 0, 0L);
        }
        return false;
    }

    public final String yxejkub(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return uTIfLNK0(context).bsO5Vo("pdi_config_v2", null, false);
    }

    public final void zPJpxWz(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final String strYxejkub = yxejkub(context);
        p557s7.XbU7b.eszJ2B0a.rtsRj(CJRJarvisApplication.INSTANCE.aXYSYCVY(), new Function0() { // from class: net.one97.paytm.integrity.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Bv3FS.qLLw0g(context, strYxejkub);
            }
        });
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements p675w5.AAnYcst {
        @Override // p675w5.AAnYcst
        public void eszJ2B0a() {
            Bv3FS.eszJ2B0a.n84TFkA9();
        }

        @Override // p675w5.AAnYcst
        public void aXYSYCVY() {
        }
    }
}
