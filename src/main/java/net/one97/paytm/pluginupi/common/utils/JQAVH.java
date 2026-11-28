package net.one97.paytm.pluginupi.common.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentManager;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JQAVH {
    public static Map aXYSYCVY;
    public static JsonObject dUI84;
    public static Boolean eLbhX59K;
    public static LNd998w ivfTYNl;
    public static RFQ3AA8 osx7Pl0E;
    public static Boolean zDWsfFRp;
    public static final JQAVH eszJ2B0a = new JQAVH();
    public static final Lazy oZ7qYn = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.common.utils.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return JQAVH.oZ7qYn();
        }
    });
    public static final int rjljd6i = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {

        /* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.utils.JQAVH$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1877AAnYcst extends AAnYcst {
            public static final C1877AAnYcst eszJ2B0a = new C1877AAnYcst();

            public C1877AAnYcst() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AAnYcst {
            public static final MY3jR eszJ2B0a = new MY3jR();

            public MY3jR() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends AAnYcst {
            public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

            public RFQ3AA8() {
                super(null);
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements p675w5.LNd998w {
        @Override // p675w5.LNd998w
        public void eszJ2B0a(boolean z10, Map p10) {
            Intrinsics.checkNotNullParameter(p10, "p1");
            Objects.toString(p10);
            LNd998w lNd998w = JQAVH.ivfTYNl;
            LNd998w lNd998w2 = null;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            LNd998w lNd998w3 = JQAVH.ivfTYNl;
            if (lNd998w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w3 = null;
            }
            lNd998w.bsO5Vo(jCurrentTimeMillis - lNd998w3.q1ORKN());
            JQAVH.eLbhX59K = Boolean.valueOf(z10);
            if (!z10) {
                JQAVH.eszJ2B0a.eTQUrp();
                return;
            }
            JQAVH jqavh = JQAVH.eszJ2B0a;
            LNd998w lNd998w4 = JQAVH.ivfTYNl;
            if (lNd998w4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            } else {
                lNd998w2 = lNd998w4;
            }
            String string = lNd998w2.aXYSYCVY().getString(p363lp.GU39Hcg.upi_plugin_root_detected);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            jqavh.m7KrVcu(JQAVH.fk0tr(jqavh, string, "ROOTED", null, 4, null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements Xj.LNd998w {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a;

        public HicDZW(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = n1vNRFSd;
        }

        public static final Unit eLbhX59K(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str, boolean z10) {
            if (z10) {
                JQAVH.eszJ2B0a.gOqrBax();
            } else {
                JQAVH jqavh = JQAVH.eszJ2B0a;
                if (str == null && (str = n1vNRFSd.getAlertMessage()) == null) {
                    str = "";
                }
                jqavh.rrOpSI(n1vNRFSd, str);
            }
            Xj.AAnYcst aAnYcstELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K();
            LNd998w lNd998w = JQAVH.ivfTYNl;
            LNd998w lNd998w2 = null;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w = null;
            }
            aAnYcstELbhX59K.f4bPf(lNd998w.aXYSYCVY(), "cl_lib", "mpin", "accessibility", "app shield " + z10, "TPAP_UPI", null);
            LNd998w lNd998w3 = JQAVH.ivfTYNl;
            if (lNd998w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            } else {
                lNd998w2 = lNd998w3;
            }
            PaytmActivity paytmActivityAXYSYCVY = lNd998w2.aXYSYCVY();
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(Boolean.valueOf(z10));
            Intrinsics.checkNotNull(arrayListArrayListOf, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
            p746yj.Qq2TyU2J.ivfTYNl(paytmActivityAXYSYCVY, "", "app_shield_result", arrayListArrayListOf, null, "integrity", "TPAP_MONEYTRANSFER");
            return Unit.INSTANCE;
        }

        @Override // Xj.LNd998w
        public void eszJ2B0a(boolean z10, boolean z11, final String str, String str2) {
            if (!z10) {
                JQAVH jqavh = JQAVH.eszJ2B0a;
                jqavh.akPTh9t();
                jqavh.bzHsCEa(this.eszJ2B0a, "paytm_protect_dialog_not_shown");
                return;
            }
            LNd998w lNd998w = null;
            if (!z11) {
                RFQ3AA8 rfq3aa8 = JQAVH.osx7Pl0E;
                if (rfq3aa8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentCallback");
                    rfq3aa8 = null;
                }
                JQAVH jqavh2 = JQAVH.eszJ2B0a;
                LNd998w lNd998w2 = JQAVH.ivfTYNl;
                if (lNd998w2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                    lNd998w2 = null;
                }
                String string = lNd998w2.aXYSYCVY().getString(p363lp.GU39Hcg.upi_plugin_di_failed);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdFk0tr = JQAVH.fk0tr(jqavh2, string, "USER_CANCELLED", null, 4, null);
                LNd998w lNd998w3 = JQAVH.ivfTYNl;
                if (lNd998w3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                    lNd998w3 = null;
                }
                long jQLLw0g = lNd998w3.qLLw0g();
                LNd998w lNd998w4 = JQAVH.ivfTYNl;
                if (lNd998w4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                    lNd998w4 = null;
                }
                long jDUI84 = lNd998w4.dUI84();
                LNd998w lNd998w5 = JQAVH.ivfTYNl;
                if (lNd998w5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                } else {
                    lNd998w = lNd998w5;
                }
                rfq3aa8.aXYSYCVY(n1vNRFSdFk0tr, new N1vNRFSd(jQLLw0g, jDUI84, lNd998w.zPJpxWz()));
                return;
            }
            if (str2 != null) {
                if ((!StringsKt.isBlank(str2) ? str2 : null) != null) {
                    Xj.AAnYcst aAnYcstELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K();
                    LNd998w lNd998w6 = JQAVH.ivfTYNl;
                    if (lNd998w6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                        lNd998w6 = null;
                    }
                    aAnYcstELbhX59K.egsKh(lNd998w6.aXYSYCVY(), str2);
                }
            }
            if (!StringsKt.equals(str2, UpiGTMLoader.pv6OM().eS7gMnr(), true)) {
                JQAVH jqavh3 = JQAVH.eszJ2B0a;
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
                if (str == null && (str = n1vNRFSd.getAlertMessage()) == null) {
                    str = "";
                }
                jqavh3.rrOpSI(n1vNRFSd, str);
                return;
            }
            Xj.AAnYcst aAnYcstELbhX59K2 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K();
            LNd998w lNd998w7 = JQAVH.ivfTYNl;
            if (lNd998w7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w7 = null;
            }
            aAnYcstELbhX59K2.f4bPf(lNd998w7.aXYSYCVY(), "cl_lib", "mpin", "accessibility", "app shield invoked", "TPAP_UPI", null);
            LNd998w lNd998w8 = JQAVH.ivfTYNl;
            if (lNd998w8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            } else {
                lNd998w = lNd998w8;
            }
            PaytmActivity paytmActivityAXYSYCVY = lNd998w.aXYSYCVY();
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(str2);
            Intrinsics.checkNotNull(arrayListArrayListOf, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
            p746yj.Qq2TyU2J.ivfTYNl(paytmActivityAXYSYCVY, "", "app_shield_triggered", arrayListArrayListOf, null, "integrity", "TPAP_MONEYTRANSFER");
            p497q7.AAnYcst aAnYcst = p497q7.AAnYcst.eszJ2B0a;
            final net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = this.eszJ2B0a;
            aAnYcst.aXYSYCVY("5656", new Function1() { // from class: net.one97.paytm.pluginupi.common.utils.Lx1jI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return JQAVH.HicDZW.eLbhX59K(n1vNRFSd2, str, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public final long aXYSYCVY;
        public final long eLbhX59K;
        public final long eszJ2B0a;

        public N1vNRFSd(long j10, long j11, long j12) {
            this.eszJ2B0a = j10;
            this.aXYSYCVY = j11;
            this.eLbhX59K = j12;
        }

        public final long aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final long eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof N1vNRFSd)) {
                return false;
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            return this.eszJ2B0a == n1vNRFSd.eszJ2B0a && this.aXYSYCVY == n1vNRFSd.aXYSYCVY && this.eLbhX59K == n1vNRFSd.eLbhX59K;
        }

        public final long eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (((Long.hashCode(this.eszJ2B0a) * 31) + Long.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "SecurityCheckResult(rootTime=" + this.eszJ2B0a + ", emulatorTime=" + this.aXYSYCVY + ", integrityTime=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2);

        void eszJ2B0a(N1vNRFSd n1vNRFSd);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements O5.RFQ3AA8 {
        @Override // O5.RFQ3AA8
        public void eszJ2B0a(Map result, Map details) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(details, "details");
            Objects.toString(result);
            LNd998w lNd998w = JQAVH.ivfTYNl;
            LNd998w lNd998w2 = null;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            LNd998w lNd998w3 = JQAVH.ivfTYNl;
            if (lNd998w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w3 = null;
            }
            lNd998w.n84TFkA9(jCurrentTimeMillis - lNd998w3.q1ORKN());
            JQAVH.aXYSYCVY = result;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : result.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue(), Boolean.TRUE)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (linkedHashMap.isEmpty()) {
                JQAVH.eszJ2B0a.gOqrBax();
                return;
            }
            Iterator it2 = linkedHashMap.entrySet().iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it2.next();
            if (it2.hasNext()) {
                int iANB31q = JQAVH.eszJ2B0a.aNB31q(((M5.MY3jR) ((Map.Entry) next).getKey()).name());
                do {
                    Object next2 = it2.next();
                    int iANB31q2 = JQAVH.eszJ2B0a.aNB31q(((M5.MY3jR) ((Map.Entry) next2).getKey()).name());
                    if (iANB31q < iANB31q2) {
                        next = next2;
                        iANB31q = iANB31q2;
                    }
                } while (it2.hasNext());
            }
            Map.Entry entry2 = (Map.Entry) next;
            ((M5.MY3jR) entry2.getKey()).name();
            JQAVH jqavh = JQAVH.eszJ2B0a;
            LNd998w lNd998w4 = JQAVH.ivfTYNl;
            if (lNd998w4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            } else {
                lNd998w2 = lNd998w4;
            }
            String string = lNd998w2.aXYSYCVY().getString(p363lp.GU39Hcg.upi_plugin_di_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            jqavh.m7KrVcu(jqavh.gA0EO(string, ((M5.MY3jR) entry2.getKey()).name(), (String) details.get(M5.MY3jR.ACCESSIBILITY_APP)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements p675w5.MY3jR {
        @Override // p675w5.MY3jR
        public void eszJ2B0a(boolean z10, Map p10) {
            Intrinsics.checkNotNullParameter(p10, "p1");
            Objects.toString(p10);
            LNd998w lNd998w = JQAVH.ivfTYNl;
            LNd998w lNd998w2 = null;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            LNd998w lNd998w3 = JQAVH.ivfTYNl;
            if (lNd998w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w3 = null;
            }
            lNd998w.oyaOvpOs(jCurrentTimeMillis - lNd998w3.q1ORKN());
            JQAVH.zDWsfFRp = Boolean.valueOf(z10);
            if (!z10) {
                JQAVH.eszJ2B0a.eImdmIyv();
                return;
            }
            JQAVH jqavh = JQAVH.eszJ2B0a;
            LNd998w lNd998w4 = JQAVH.ivfTYNl;
            if (lNd998w4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            } else {
                lNd998w2 = lNd998w4;
            }
            String string = lNd998w2.aXYSYCVY().getString(p363lp.GU39Hcg.upi_plugin_emulator_detected);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            jqavh.m7KrVcu(JQAVH.fk0tr(jqavh, string, "EMULATOR", null, 4, null));
        }
    }

    public static final Unit dhljW(final net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, final MY3jR mY3jR, String str) {
        if (StringsKt.equals(str, UpiGTMLoader.pv6OM().eS7gMnr(), true)) {
            Xj.AAnYcst aAnYcstELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K();
            LNd998w lNd998w = ivfTYNl;
            LNd998w lNd998w2 = null;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w = null;
            }
            aAnYcstELbhX59K.f4bPf(lNd998w.aXYSYCVY(), "cl_lib", "mpin", "accessibility", "app shield invoked", "TPAP_UPI", null);
            LNd998w lNd998w3 = ivfTYNl;
            if (lNd998w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            } else {
                lNd998w2 = lNd998w3;
            }
            PaytmActivity paytmActivityAXYSYCVY = lNd998w2.aXYSYCVY();
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(str);
            Intrinsics.checkNotNull(arrayListArrayListOf, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
            p746yj.Qq2TyU2J.ivfTYNl(paytmActivityAXYSYCVY, "", "app_shield_triggered", arrayListArrayListOf, null, "integrity", "TPAP_MONEYTRANSFER");
            p497q7.AAnYcst.eszJ2B0a.aXYSYCVY("5656", new Function1() { // from class: net.one97.paytm.pluginupi.common.utils.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return JQAVH.pXVfQS(n1vNRFSd, mY3jR, ((Boolean) obj).booleanValue());
                }
            });
        } else {
            eszJ2B0a.rrOpSI(n1vNRFSd, mY3jR.ivfTYNl());
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ net.one97.paytm.pluginupi.common.network.N1vNRFSd fk0tr(JQAVH jqavh, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        return jqavh.gA0EO(str, str2, str3);
    }

    public static final void htsFy(final net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, final MY3jR mY3jR) {
        LNd998w lNd998w = ivfTYNl;
        LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        if (!lNd998w.aXYSYCVY().isFinishing()) {
            LNd998w lNd998w3 = ivfTYNl;
            if (lNd998w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w3 = null;
            }
            if (!lNd998w3.aXYSYCVY().isDestroyed()) {
                LNd998w lNd998w4 = ivfTYNl;
                if (lNd998w4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                    lNd998w4 = null;
                }
                if (lNd998w4.aXYSYCVY() != null) {
                    LNd998w lNd998w5 = ivfTYNl;
                    if (lNd998w5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                        lNd998w5 = null;
                    }
                    Map mapRJCQt16 = lNd998w5.rJCQt16();
                    LNd998w lNd998w6 = ivfTYNl;
                    if (lNd998w6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                        lNd998w6 = null;
                    }
                    mapRJCQt16.put(lNd998w6.mTWLV().value, n1vNRFSd.getmErrorCode() + "," + System.currentTimeMillis());
                    LNd998w lNd998w7 = ivfTYNl;
                    if (lNd998w7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                        lNd998w7 = null;
                    }
                    String strUTIfLNK0 = lNd998w7.uTIfLNK0();
                    if (strUTIfLNK0 != null) {
                        LNd998w lNd998w8 = ivfTYNl;
                        if (lNd998w8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                            lNd998w8 = null;
                        }
                        lNd998w8.uYRSwDm().put(strUTIfLNK0, n1vNRFSd.getmErrorCode());
                    }
                    LNd998w lNd998w9 = ivfTYNl;
                    if (lNd998w9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                        lNd998w9 = null;
                    }
                    FragmentManager supportFragmentManager = lNd998w9.aXYSYCVY().getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    Tj.RFQ3AA8 rfq3aa8 = new Tj.RFQ3AA8();
                    rfq3aa8.zECWbFJ(mY3jR.zDWsfFRp());
                    rfq3aa8.tGEOvI2(mY3jR.ivfTYNl());
                    rfq3aa8.oBgel(mY3jR.eLbhX59K());
                    rfq3aa8.yhZm6(mY3jR.osx7Pl0E());
                    rfq3aa8.kizXFy(mY3jR.oZ7qYn());
                    rfq3aa8.nZA6mbkU(mY3jR.zPJpxWz());
                    rfq3aa8.ncaY0ovd(mY3jR.dUI84());
                    rfq3aa8.eKMa02P(mY3jR.rjljd6i());
                    rfq3aa8.dxmdhl6(mY3jR.eszJ2B0a());
                    rfq3aa8.oXxpXY(mY3jR.aXYSYCVY());
                    try {
                        if (supportFragmentManager.ixFdeR()) {
                            supportFragmentManager.rtsRj().ivfTYNl(rfq3aa8, "DuringCallPaymentWarningDialogFragment").qLLw0g();
                        } else {
                            rfq3aa8.show(supportFragmentManager, "DuringCallPaymentWarningDialogFragment");
                        }
                        rfq3aa8.zQo6G(new Function1() { // from class: net.one97.paytm.pluginupi.common.utils.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return JQAVH.dhljW(n1vNRFSd, mY3jR, (String) obj);
                            }
                        });
                        return;
                    } catch (Exception e10) {
                        ZKBAd.zDWsfFRp(e10);
                        LNd998w lNd998w10 = ivfTYNl;
                        if (lNd998w10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                        } else {
                            lNd998w2 = lNd998w10;
                        }
                        Function1 function1OZ7qYn = lNd998w2.oZ7qYn();
                        if (function1OZ7qYn != null) {
                            function1OZ7qYn.invoke(e10);
                        } else {
                            e10.getMessage();
                        }
                        eszJ2B0a.bzHsCEa(n1vNRFSd, "legacy_dialog_show_exception");
                        return;
                    }
                }
            }
        }
        eszJ2B0a.bzHsCEa(n1vNRFSd, "activity_unavailable_legacy");
    }

    public static final void mK94T(PaytmActivity paytmActivity, List list) {
        LNd998w lNd998w = ivfTYNl;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        DeviceIntegrityObserver deviceIntegrityObserverOsx7Pl0E = lNd998w.osx7Pl0E();
        if (deviceIntegrityObserverOsx7Pl0E == null) {
            deviceIntegrityObserverOsx7Pl0E = DeviceIntegrityObserver.INSTANCE.init(paytmActivity, list);
        }
        deviceIntegrityObserverOsx7Pl0E.getDeviceIntegrityStatus((List<? extends M5.MY3jR>) list, eszJ2B0a.z3luKc());
    }

    public static final JsonObject oZ7qYn() {
        return JsonParser.parseString("{\n            \"0\": [],\n            \"1\": [\n                \"ACTIVE_CALL\",\n                \"NETWORK_PROXY\",\n                \"NETWORK_SECURE_WIFI\",\n                \"NETWORK_VPN\",\n                \"USB_DEBUGGING\",\n                \"DEVELOPER_OPTIONS\",\n                \"MALICIOUS_CERTIFICATE\"\n            ],\n            \"2\": [\n                \"ACTIVE_SCREEN_RECORDING\",\n                \"ROOTED\",\n                \"ACCESSIBILITY_APP\",\n                \"EMULATOR\",\n                \"CL_DEVICE_CHECK\"\n            ]\n        }").getAsJsonObject();
    }

    public static final Unit pXVfQS(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, MY3jR mY3jR, boolean z10) {
        if (z10) {
            eszJ2B0a.gOqrBax();
        } else {
            eszJ2B0a.rrOpSI(n1vNRFSd, mY3jR.ivfTYNl());
        }
        Xj.AAnYcst aAnYcstELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K();
        LNd998w lNd998w = ivfTYNl;
        LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        aAnYcstELbhX59K.f4bPf(lNd998w.aXYSYCVY(), "cl_lib", "mpin", "accessibility", "app shield " + z10, "TPAP_UPI", null);
        LNd998w lNd998w3 = ivfTYNl;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
        } else {
            lNd998w2 = lNd998w3;
        }
        PaytmActivity paytmActivityAXYSYCVY = lNd998w2.aXYSYCVY();
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(Boolean.valueOf(z10));
        Intrinsics.checkNotNull(arrayListArrayListOf, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
        p746yj.Qq2TyU2J.ivfTYNl(paytmActivityAXYSYCVY, "", "app_shield_result", arrayListArrayListOf, null, "integrity", "TPAP_MONEYTRANSFER");
        return Unit.INSTANCE;
    }

    public static final JsonObject ydGaB1bU() {
        JsonObject jsonObjectSgXstV = eszJ2B0a.sgXstV();
        Intrinsics.checkNotNullExpressionValue(jsonObjectSgXstV, "<get-DEFAULT_DEVICE_INTEGRITY_CONFIG>(...)");
        return jsonObjectSgXstV;
    }

    public static final Unit yiLiUsMh(boolean z10) {
        LNd998w lNd998w = null;
        if (z10) {
            eszJ2B0a.gOqrBax();
        } else {
            JQAVH jqavh = eszJ2B0a;
            LNd998w lNd998w2 = ivfTYNl;
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w2 = null;
            }
            PaytmActivity paytmActivityAXYSYCVY = lNd998w2.aXYSYCVY();
            int i10 = p363lp.GU39Hcg.pp_accessibility_header;
            String string = paytmActivityAXYSYCVY.getString(i10);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdFk0tr = fk0tr(jqavh, string, "ACCESSIBILITY_APP", null, 4, null);
            LNd998w lNd998w3 = ivfTYNl;
            if (lNd998w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w3 = null;
            }
            String string2 = lNd998w3.aXYSYCVY().getString(i10);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            jqavh.rrOpSI(n1vNRFSdFk0tr, string2);
        }
        Xj.AAnYcst aAnYcstELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K();
        LNd998w lNd998w4 = ivfTYNl;
        if (lNd998w4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w4 = null;
        }
        aAnYcstELbhX59K.f4bPf(lNd998w4.aXYSYCVY(), "cl_lib", "mpin", "accessibility", "app shield " + z10, "TPAP_UPI", null);
        LNd998w lNd998w5 = ivfTYNl;
        if (lNd998w5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
        } else {
            lNd998w = lNd998w5;
        }
        PaytmActivity paytmActivityAXYSYCVY2 = lNd998w.aXYSYCVY();
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(Boolean.valueOf(z10));
        Intrinsics.checkNotNull(arrayListArrayListOf, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
        p746yj.Qq2TyU2J.ivfTYNl(paytmActivityAXYSYCVY2, "", "app_shield_result", arrayListArrayListOf, null, "integrity", "TPAP_MONEYTRANSFER");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void zlPyDfl(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        Pair pair;
        String str;
        String strKOOHmYh;
        Drawable drawableWZvYQ;
        LNd998w lNd998w = ivfTYNl;
        LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        if (!lNd998w.aXYSYCVY().isFinishing()) {
            LNd998w lNd998w3 = ivfTYNl;
            if (lNd998w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w3 = null;
            }
            if (!lNd998w3.aXYSYCVY().isDestroyed()) {
                LNd998w lNd998w4 = ivfTYNl;
                if (lNd998w4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                    lNd998w4 = null;
                }
                if (lNd998w4.aXYSYCVY() != null) {
                    LNd998w lNd998w5 = ivfTYNl;
                    if (lNd998w5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                        lNd998w5 = null;
                    }
                    Map mapRJCQt16 = lNd998w5.rJCQt16();
                    LNd998w lNd998w6 = ivfTYNl;
                    if (lNd998w6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                        lNd998w6 = null;
                    }
                    mapRJCQt16.put(lNd998w6.mTWLV().value, n1vNRFSd.getmErrorCode() + "," + System.currentTimeMillis());
                    LNd998w lNd998w7 = ivfTYNl;
                    if (lNd998w7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                        lNd998w7 = null;
                    }
                    String strUTIfLNK0 = lNd998w7.uTIfLNK0();
                    if (strUTIfLNK0 != null) {
                        LNd998w lNd998w8 = ivfTYNl;
                        if (lNd998w8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                            lNd998w8 = null;
                        }
                        lNd998w8.uYRSwDm().put(strUTIfLNK0, n1vNRFSd.getmErrorCode());
                    }
                    JQAVH jqavh = eszJ2B0a;
                    jqavh.gbFHS2(n1vNRFSd);
                    LNd998w lNd998w9 = ivfTYNl;
                    if (lNd998w9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                        lNd998w9 = null;
                    }
                    PaytmActivity paytmActivityAXYSYCVY = lNd998w9.aXYSYCVY();
                    String alertTitle = n1vNRFSd.getAlertTitle();
                    if (alertTitle == null || StringsKt.isBlank(alertTitle)) {
                        alertTitle = null;
                    }
                    if (UpiGTMLoader.pv6OM().egwiL()) {
                        if (alertTitle != null) {
                            strKOOHmYh = jqavh.kOOHmYh(paytmActivityAXYSYCVY, alertTitle);
                            if (strKOOHmYh == null) {
                                strKOOHmYh = alertTitle;
                            }
                        } else {
                            strKOOHmYh = null;
                        }
                        pair = (alertTitle == null || (drawableWZvYQ = jqavh.wZvYQ(paytmActivityAXYSYCVY, alertTitle)) == null) ? null : TuplesKt.to(drawableWZvYQ, ExtensionsKt.egsKh(drawableWZvYQ));
                        str = strKOOHmYh;
                    } else {
                        pair = null;
                        str = null;
                    }
                    ECK8f eCK8f = ECK8f.eszJ2B0a;
                    LNd998w lNd998w10 = ivfTYNl;
                    if (lNd998w10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                        lNd998w10 = null;
                    }
                    if (eCK8f.zDWsfFRp(lNd998w10.aXYSYCVY(), "paytm_protect_v1")) {
                        UpiGTMLoader upiGTMLoaderPv6OM = UpiGTMLoader.pv6OM();
                        LNd998w lNd998w11 = ivfTYNl;
                        if (lNd998w11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                            lNd998w11 = null;
                        }
                        if (!upiGTMLoaderPv6OM.xnFvJEz(lNd998w11.mTWLV().value)) {
                            Xj.AAnYcst aAnYcstELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K();
                            LNd998w lNd998w12 = ivfTYNl;
                            if (lNd998w12 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                                lNd998w12 = null;
                            }
                            PaytmActivity paytmActivityAXYSYCVY2 = lNd998w12.aXYSYCVY();
                            Intrinsics.checkNotNull(paytmActivityAXYSYCVY2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            String str2 = n1vNRFSd.getmErrorCode();
                            Intrinsics.checkNotNullExpressionValue(str2, "getmErrorCode(...)");
                            String alertTitle2 = n1vNRFSd.getAlertTitle();
                            byte[] bArr = pair != null ? (byte[]) pair.getSecond() : null;
                            LNd998w lNd998w13 = ivfTYNl;
                            if (lNd998w13 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                            } else {
                                lNd998w2 = lNd998w13;
                            }
                            aAnYcstELbhX59K.uYRSwDm(paytmActivityAXYSYCVY2, str2, alertTitle2, str, bArr, lNd998w2.eszJ2B0a(), new HicDZW(n1vNRFSd));
                            return;
                        }
                    }
                    String str3 = n1vNRFSd.getmErrorCode();
                    Intrinsics.checkNotNullExpressionValue(str3, "getmErrorCode(...)");
                    MY3jR mY3jRFIz14cTt = jqavh.fIz14cTt(str3, n1vNRFSd.getAlertTitle(), str, pair != null ? (Drawable) pair.getFirst() : null);
                    if (mY3jRFIz14cTt != null) {
                        jqavh.oqgjooY(mY3jRFIz14cTt, n1vNRFSd);
                        return;
                    } else {
                        jqavh.bzHsCEa(n1vNRFSd, "legacy_dialog_info_null");
                        return;
                    }
                }
            }
        }
        eszJ2B0a.bzHsCEa(n1vNRFSd, "activity_unavailable");
    }

    public final int aNB31q(String str) {
        JsonArray asJsonArray;
        JsonArray asJsonArray2;
        JsonArray asJsonArray3;
        try {
            JsonObject jsonObject = dUI84;
            if (jsonObject == null || jsonObject.isJsonNull()) {
                return 1;
            }
            JsonElement jsonElement = jsonObject.get("2");
            if (jsonElement != null && (asJsonArray3 = jsonElement.getAsJsonArray()) != null) {
                Iterator<JsonElement> it2 = asJsonArray3.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(it2.next().getAsString(), str)) {
                        return 2;
                    }
                }
            }
            JsonElement jsonElement2 = jsonObject.get("1");
            if (jsonElement2 != null && (asJsonArray2 = jsonElement2.getAsJsonArray()) != null) {
                Iterator<JsonElement> it3 = asJsonArray2.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    if (Intrinsics.areEqual(it3.next().getAsString(), str)) {
                        return 1;
                    }
                }
            }
            JsonElement jsonElement3 = jsonObject.get("0");
            if (jsonElement3 != null && (asJsonArray = jsonElement3.getAsJsonArray()) != null) {
                Iterator<JsonElement> it4 = asJsonArray.iterator();
                Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                while (it4.hasNext()) {
                    if (Intrinsics.areEqual(it4.next().getAsString(), str)) {
                        return 0;
                    }
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return 1;
    }

    public final void akPTh9t() {
        p688wj.O5Z56VT6 o5z56vt6 = p688wj.O5Z56VT6.eszJ2B0a;
        LNd998w lNd998w = ivfTYNl;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        PaytmActivity paytmActivityAXYSYCVY = lNd998w.aXYSYCVY();
        LNd998w lNd998w2 = null;
        p688wj.HicDZW hicDZW = p688wj.HicDZW.LOCAL;
        p688wj.GU39Hcg gU39Hcg = p688wj.GU39Hcg.ImplicitEvent;
        LNd998w lNd998w3 = ivfTYNl;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w3 = null;
        }
        String value = lNd998w3.mTWLV().value;
        Intrinsics.checkNotNullExpressionValue(value, "value");
        p688wj.N1vNRFSd n1vNRFSd = p688wj.N1vNRFSd.FAIL;
        LNd998w lNd998w4 = ivfTYNl;
        if (lNd998w4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w4 = null;
        }
        Long lValueOf = Long.valueOf(lNd998w4.qLLw0g());
        LNd998w lNd998w5 = ivfTYNl;
        if (lNd998w5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w5 = null;
        }
        Long lValueOf2 = Long.valueOf(lNd998w5.qLLw0g());
        LNd998w lNd998w6 = ivfTYNl;
        if (lNd998w6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
        } else {
            lNd998w2 = lNd998w6;
        }
        o5z56vt6.osx7Pl0E(paytmActivityAXYSYCVY, hicDZW, gU39Hcg, value, n1vNRFSd, null, null, lValueOf, lValueOf2, Long.valueOf(lNd998w2.qLLw0g()), "security_info_dialog_not_shown");
    }

    public final void baBvqf(final net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        LNd998w lNd998w = ivfTYNl;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        lNd998w.aXYSYCVY().runOnUiThread(new Runnable() { // from class: net.one97.paytm.pluginupi.common.utils.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                JQAVH.zlPyDfl(n1vNRFSd);
            }
        });
    }

    public final void bzHsCEa(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str) {
        String str2 = n1vNRFSd.getmErrorCode();
        if (str2 == null) {
            str2 = "";
        }
        boolean z10 = true;
        if (!StringsKt.equals(str2, "ACCESSIBILITY_APP", true) && aNB31q(str2) != 2) {
            z10 = false;
        }
        Xj.AAnYcst aAnYcstELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K();
        LNd998w lNd998w = ivfTYNl;
        LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        aAnYcstELbhX59K.f4bPf(lNd998w.aXYSYCVY(), "cl_lib", "mpin", "accessibility", z10 ? "dialog_unavailable_fail_closed" : "dialog_unavailable_fail_open", "TPAP_UPI", str2 + "|" + str);
        if (!z10) {
            gOqrBax();
            return;
        }
        RFQ3AA8 rfq3aa8 = osx7Pl0E;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentCallback");
            rfq3aa8 = null;
        }
        LNd998w lNd998w3 = ivfTYNl;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w3 = null;
        }
        String string = lNd998w3.aXYSYCVY().getString(p363lp.GU39Hcg.upi_plugin_di_failed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (StringsKt.isBlank(str2)) {
            str2 = "DIALOG_UNAVAILABLE";
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdGA0EO = gA0EO(string, str2, n1vNRFSd.getAlertTitle());
        LNd998w lNd998w4 = ivfTYNl;
        if (lNd998w4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w4 = null;
        }
        long jQLLw0g = lNd998w4.qLLw0g();
        LNd998w lNd998w5 = ivfTYNl;
        if (lNd998w5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w5 = null;
        }
        long jDUI84 = lNd998w5.dUI84();
        LNd998w lNd998w6 = ivfTYNl;
        if (lNd998w6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
        } else {
            lNd998w2 = lNd998w6;
        }
        rfq3aa8.aXYSYCVY(n1vNRFSdGA0EO, new N1vNRFSd(jQLLw0g, jDUI84, lNd998w2.zPJpxWz()));
    }

    public final void c1pvtY() {
        LNd998w lNd998w = null;
        Boolean boolSVizei = Vj.MY3jR.aXYSYCVY(null, null).sVizei();
        Xj.AAnYcst aAnYcstELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K();
        LNd998w lNd998w2 = ivfTYNl;
        if (lNd998w2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w2 = null;
        }
        aAnYcstELbhX59K.f4bPf(lNd998w2.aXYSYCVY(), "cl_lib", "mpin", "cl_device_supported", boolSVizei.toString(), "TPAP_UPI", null);
        if (!boolSVizei.booleanValue()) {
            ECK8f eCK8f = ECK8f.eszJ2B0a;
            LNd998w lNd998w3 = ivfTYNl;
            if (lNd998w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w3 = null;
            }
            if (eCK8f.zDWsfFRp(lNd998w3.aXYSYCVY(), "cl_device_check")) {
                LNd998w lNd998w4 = ivfTYNl;
                if (lNd998w4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                } else {
                    lNd998w = lNd998w4;
                }
                String string = lNd998w.aXYSYCVY().getString(p363lp.GU39Hcg.upi_plugin_root_detected);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                m7KrVcu(fk0tr(this, string, "CL_DEVICE_CHECK", null, 4, null));
                return;
            }
        }
        nyeBEo();
    }

    public final AAnYcst ceTXybVl(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (!CollectionsKt.listOf((Object[]) new String[]{"ACTIVE_SCREEN_RECORDING", "ACTIVE_CALL", "USB_DEBUGGING", "DEVELOPER_OPTIONS", "NETWORK_PROXY", "NETWORK_SECURE_WIFI", "NETWORK_VPN", "MALICIOUS_CERTIFICATE", "ACCESSIBILITY_APP", "ROOTED", "EMULATOR", "CL_DEVICE_CHECK"}).contains(n1vNRFSd.getmErrorCode())) {
            n1vNRFSd.getmErrorCode();
            return AAnYcst.C1877AAnYcst.eszJ2B0a;
        }
        String str = n1vNRFSd.getmErrorCode();
        Intrinsics.checkNotNullExpressionValue(str, "getmErrorCode(...)");
        int iANB31q = aNB31q(str);
        n1vNRFSd.getmErrorCode();
        if (iANB31q == 0) {
            return AAnYcst.C1877AAnYcst.eszJ2B0a;
        }
        if (iANB31q != 1) {
            return iANB31q != 2 ? AAnYcst.RFQ3AA8.eszJ2B0a : AAnYcst.MY3jR.eszJ2B0a;
        }
        return d3penA(n1vNRFSd);
    }

    public final AAnYcst d3penA(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        List listSplit$default;
        String str;
        List listSplit$default2;
        int iNZaGFW = UpiGTMLoader.pv6OM().nZaGFW();
        LNd998w lNd998w = ivfTYNl;
        LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        Map mapRJCQt16 = lNd998w.rJCQt16();
        LNd998w lNd998w3 = ivfTYNl;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w3 = null;
        }
        String str2 = (String) mapRJCQt16.get(lNd998w3.mTWLV().value);
        String str3 = (str2 == null || (listSplit$default2 = StringsKt.split$default((CharSequence) str2, new String[]{","}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.getOrNull(listSplit$default2, 0);
        LNd998w lNd998w4 = ivfTYNl;
        if (lNd998w4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w4 = null;
        }
        Map mapRJCQt17 = lNd998w4.rJCQt16();
        LNd998w lNd998w5 = ivfTYNl;
        if (lNd998w5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w5 = null;
        }
        String str4 = (String) mapRJCQt17.get(lNd998w5.mTWLV().value);
        long j10 = (str4 == null || (listSplit$default = StringsKt.split$default((CharSequence) str4, new String[]{","}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt.getOrNull(listSplit$default, 1)) == null) ? -1L : Long.parseLong(str);
        LNd998w lNd998w6 = ivfTYNl;
        if (lNd998w6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w6 = null;
        }
        Map mapUYRSwDm = lNd998w6.uYRSwDm();
        LNd998w lNd998w7 = ivfTYNl;
        if (lNd998w7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
        } else {
            lNd998w2 = lNd998w7;
        }
        return (StringsKt.equals((String) mapUYRSwDm.get(lNd998w2.uTIfLNK0()), n1vNRFSd.getmErrorCode(), true) || (StringsKt.equals(str3, n1vNRFSd.getmErrorCode(), true) && System.currentTimeMillis() - j10 < ((long) iNZaGFW))) ? AAnYcst.C1877AAnYcst.eszJ2B0a : AAnYcst.RFQ3AA8.eszJ2B0a;
    }

    public final void eImdmIyv() {
        String[] strArrGGesuy64 = UpiGTMLoader.pv6OM().gGesuy64();
        Intrinsics.checkNotNullExpressionValue(strArrGGesuy64, "getIntegrityEnabledVerticals(...)");
        LNd998w lNd998w = ivfTYNl;
        LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        if (!ArraysKt.contains(strArrGGesuy64, lNd998w.mTWLV().value)) {
            gOqrBax();
            return;
        }
        LNd998w lNd998w3 = ivfTYNl;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w3 = null;
        }
        final PaytmActivity paytmActivityAXYSYCVY = lNd998w3.aXYSYCVY();
        if (paytmActivityAXYSYCVY == null) {
            paytmActivityAXYSYCVY = null;
        }
        if (paytmActivityAXYSYCVY == null) {
            gOqrBax();
            return;
        }
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        LNd998w lNd998w4 = ivfTYNl;
        if (lNd998w4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w4 = null;
        }
        final List listSMxPLer = gyx10a.sMxPLer(lNd998w4.aXYSYCVY());
        Objects.toString(listSMxPLer);
        LNd998w lNd998w5 = ivfTYNl;
        if (lNd998w5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
        } else {
            lNd998w2 = lNd998w5;
        }
        lNd998w2.aXYSYCVY().runOnUiThread(new Runnable() { // from class: net.one97.paytm.pluginupi.common.utils.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                JQAVH.mK94T(paytmActivityAXYSYCVY, listSMxPLer);
            }
        });
    }

    public final void eTQUrp() {
        ECK8f eCK8f = ECK8f.eszJ2B0a;
        LNd998w lNd998w = ivfTYNl;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        if (eCK8f.zDWsfFRp(lNd998w.aXYSYCVY(), "emulator_check")) {
            p585t5.AAnYcst.eszJ2B0a.uYRSwDm(Gyx10a.eszJ2B0a.oyaOvpOs(), jdF33N());
        } else {
            zDWsfFRp = Boolean.FALSE;
            eImdmIyv();
        }
    }

    public final GU39Hcg egsKh() {
        return new GU39Hcg();
    }

    public final void f4bPf(LNd998w config, RFQ3AA8 callback) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        config.rjljd6i();
        ivfTYNl = config;
        osx7Pl0E = callback;
        sMxPLer();
        c1pvtY();
    }

    public final net.one97.paytm.pluginupi.common.network.N1vNRFSd gA0EO(String str, String str2, String str3) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage(str);
        if (str3 != null) {
            n1vNRFSd.setmAlertTitle(str3);
        }
        n1vNRFSd.setmErrorCode(str2);
        if (StringsKt.isBlank(str2)) {
            str2 = null;
        }
        n1vNRFSd.setValue(str2);
        return n1vNRFSd;
    }

    public final void gOqrBax() {
        LNd998w lNd998w = ivfTYNl;
        RFQ3AA8 rfq3aa8 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        long jQLLw0g = lNd998w.qLLw0g();
        LNd998w lNd998w2 = ivfTYNl;
        if (lNd998w2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w2 = null;
        }
        long jDUI84 = lNd998w2.dUI84();
        LNd998w lNd998w3 = ivfTYNl;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w3 = null;
        }
        N1vNRFSd n1vNRFSd = new N1vNRFSd(jQLLw0g, jDUI84, lNd998w3.zPJpxWz());
        dUI84 = null;
        RFQ3AA8 rfq3aa9 = osx7Pl0E;
        if (rfq3aa9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentCallback");
        } else {
            rfq3aa8 = rfq3aa9;
        }
        rfq3aa8.eszJ2B0a(n1vNRFSd);
    }

    public final void gbFHS2(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        LNd998w lNd998w = ivfTYNl;
        LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        Function5 function5ELbhX59K = lNd998w.eLbhX59K();
        if (function5ELbhX59K != null) {
            String str = n1vNRFSd.getmErrorCode();
            LNd998w lNd998w3 = ivfTYNl;
            if (lNd998w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w3 = null;
            }
            Long lValueOf = Long.valueOf(lNd998w3.qLLw0g());
            LNd998w lNd998w4 = ivfTYNl;
            if (lNd998w4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w4 = null;
            }
            Long lValueOf2 = Long.valueOf(lNd998w4.dUI84());
            LNd998w lNd998w5 = ivfTYNl;
            if (lNd998w5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            } else {
                lNd998w2 = lNd998w5;
            }
            function5ELbhX59K.invoke(str, lValueOf, lValueOf2, Long.valueOf(lNd998w2.zPJpxWz()), Boolean.FALSE);
        }
    }

    public final void hOK23P5(boolean z10, boolean z11, String str) {
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        Xj.AAnYcst aAnYcstELbhX59K = mY3jR.eLbhX59K();
        LNd998w lNd998w = ivfTYNl;
        LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        aAnYcstELbhX59K.f4bPf(lNd998w.aXYSYCVY(), "cl_lib", "mpin", "accessibility", "app shield invoked", "TPAP_UPI", str);
        LNd998w lNd998w3 = ivfTYNl;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w3 = null;
        }
        p746yj.Qq2TyU2J.ivfTYNl(lNd998w3.aXYSYCVY(), "", "app_shield_triggered", CollectionsKt.arrayListOf(String.valueOf(z10), String.valueOf(z11)), null, "integrity", "TPAP_MONEYTRANSFER");
        UpiGTMLoader.pv6OM().eS7gMnr();
        Xj.AAnYcst aAnYcstELbhX59K2 = mY3jR.eLbhX59K();
        LNd998w lNd998w4 = ivfTYNl;
        if (lNd998w4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
        } else {
            lNd998w2 = lNd998w4;
        }
        aAnYcstELbhX59K2.egsKh(lNd998w2.aXYSYCVY(), UpiGTMLoader.pv6OM().eS7gMnr());
        p497q7.AAnYcst.eszJ2B0a.aXYSYCVY("5656", new Function1() { // from class: net.one97.paytm.pluginupi.common.utils.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.yiLiUsMh(((Boolean) obj).booleanValue());
            }
        });
    }

    public final void jNLC3lHE(AAnYcst aAnYcst, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String strName;
        String strName2;
        if (aAnYcst instanceof AAnYcst.C1877AAnYcst) {
            gOqrBax();
            return;
        }
        if (aAnYcst instanceof AAnYcst.RFQ3AA8) {
            baBvqf(n1vNRFSd);
            return;
        }
        if (!(aAnYcst instanceof AAnYcst.MY3jR)) {
            throw new NoWhenBranchMatchedException();
        }
        if (!n1vNRFSd.getmErrorCode().equals("ACCESSIBILITY_APP")) {
            baBvqf(n1vNRFSd);
            return;
        }
        LNd998w lNd998w = ivfTYNl;
        LNd998w lNd998w2 = null;
        LNd998w lNd998w3 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        lNd998w.eszJ2B0a();
        LNd998w lNd998w4 = ivfTYNl;
        if (lNd998w4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w4 = null;
        }
        lNd998w4.zDWsfFRp();
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        mY3jR.eLbhX59K().eszJ2B0a();
        String strYxejkub = UpiGTMLoader.pv6OM().yxejkub();
        Intrinsics.checkNotNullExpressionValue(strYxejkub, "getAccessibilityCredType(...)");
        LNd998w lNd998w5 = ivfTYNl;
        if (lNd998w5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w5 = null;
        }
        NUIvmoc nUIvmocIvfTYNl = lNd998w5.ivfTYNl();
        if (nUIvmocIvfTYNl == null || (strName = nUIvmocIvfTYNl.name()) == null) {
            strName = "";
        }
        if (!StringsKt.contains((CharSequence) strYxejkub, (CharSequence) strName, true)) {
            gOqrBax();
            LNd998w lNd998w6 = ivfTYNl;
            if (lNd998w6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w6 = null;
            }
            PaytmActivity paytmActivityAXYSYCVY = lNd998w6.aXYSYCVY();
            LNd998w lNd998w7 = ivfTYNl;
            if (lNd998w7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w7 = null;
            }
            NUIvmoc nUIvmocIvfTYNl2 = lNd998w7.ivfTYNl();
            if (nUIvmocIvfTYNl2 == null || (strName2 = nUIvmocIvfTYNl2.name()) == null) {
                strName2 = "";
            }
            p746yj.Qq2TyU2J.ivfTYNl(paytmActivityAXYSYCVY, "", "accessibility_skipped", CollectionsKt.arrayListOf("credtype", strName2, n1vNRFSd.getAlertTitle()), null, "integrity", "TPAP_MONEYTRANSFER");
            Xj.AAnYcst aAnYcstELbhX59K = mY3jR.eLbhX59K();
            LNd998w lNd998w8 = ivfTYNl;
            if (lNd998w8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w8 = null;
            }
            PaytmActivity paytmActivityAXYSYCVY2 = lNd998w8.aXYSYCVY();
            LNd998w lNd998w9 = ivfTYNl;
            if (lNd998w9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w9 = null;
            }
            NUIvmoc nUIvmocIvfTYNl3 = lNd998w9.ivfTYNl();
            String str = "accessibility_skipped_" + (nUIvmocIvfTYNl3 != null ? nUIvmocIvfTYNl3.name() : null);
            aAnYcstELbhX59K.f4bPf(paytmActivityAXYSYCVY2, "cl_lib", "mpin", "accessibility", str == null ? "" : str, "TPAP_UPI", n1vNRFSd.getAlertTitle());
            return;
        }
        if (!UpiGTMLoader.pv6OM().adXMZ()) {
            baBvqf(n1vNRFSd);
            return;
        }
        if (UpiGTMLoader.pv6OM().nimiGA()) {
            baBvqf(n1vNRFSd);
            return;
        }
        LNd998w lNd998w10 = ivfTYNl;
        if (lNd998w10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w10 = null;
        }
        if (lNd998w10.zDWsfFRp()) {
            LNd998w lNd998w11 = ivfTYNl;
            if (lNd998w11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w11 = null;
            }
            lNd998w11.jAM6dcNA(true);
            LNd998w lNd998w12 = ivfTYNl;
            if (lNd998w12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w12 = null;
            }
            lNd998w12.rtsRj(n1vNRFSd.getAlertTitle());
            gOqrBax();
            LNd998w lNd998w13 = ivfTYNl;
            if (lNd998w13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                lNd998w13 = null;
            }
            p746yj.Qq2TyU2J.ivfTYNl(lNd998w13.aXYSYCVY(), "", "accessibility_skipped", CollectionsKt.arrayListOf("bioAuthTxn", n1vNRFSd.getAlertTitle()), null, "integrity", "TPAP_MONEYTRANSFER");
            Xj.AAnYcst aAnYcstELbhX59K2 = mY3jR.eLbhX59K();
            LNd998w lNd998w14 = ivfTYNl;
            if (lNd998w14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            } else {
                lNd998w3 = lNd998w14;
            }
            aAnYcstELbhX59K2.f4bPf(lNd998w3.aXYSYCVY(), "cl_lib", "mpin", "accessibility", "accessibility_skipped_bioAuthTxn", "TPAP_UPI", n1vNRFSd.getAlertTitle());
            return;
        }
        if (!mY3jR.eLbhX59K().eszJ2B0a()) {
            baBvqf(n1vNRFSd);
            return;
        }
        boolean z10 = p497q7.ZQB7k.eszJ2B0a.ivfTYNl() - mY3jR.eLbhX59K().oyaOvpOs() >= ((long) UpiGTMLoader.pv6OM().n84TFkA9()) * 1000;
        if (UpiGTMLoader.pv6OM().n84TFkA9() == -1) {
            hOK23P5(false, true, n1vNRFSd.getAlertTitle());
            return;
        }
        if (z10) {
            hOK23P5(z10, true, n1vNRFSd.getAlertTitle());
            return;
        }
        gOqrBax();
        LNd998w lNd998w15 = ivfTYNl;
        if (lNd998w15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w15 = null;
        }
        p746yj.Qq2TyU2J.ivfTYNl(lNd998w15.aXYSYCVY(), "", "accessibility_skipped", CollectionsKt.arrayListOf("cooloff", n1vNRFSd.getAlertTitle()), null, "integrity", "TPAP_MONEYTRANSFER");
        Xj.AAnYcst aAnYcstELbhX59K3 = mY3jR.eLbhX59K();
        LNd998w lNd998w16 = ivfTYNl;
        if (lNd998w16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
        } else {
            lNd998w2 = lNd998w16;
        }
        aAnYcstELbhX59K3.f4bPf(lNd998w2.aXYSYCVY(), "cl_lib", "mpin", "accessibility", "accessibility_skipped_cooloff", "TPAP_UPI", n1vNRFSd.getAlertTitle());
    }

    public final XbU7b jdF33N() {
        return new XbU7b();
    }

    public final String kOOHmYh(Context context, String str) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            return packageManager.getApplicationLabel(applicationInfo).toString();
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final void m7KrVcu(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        n1vNRFSd.getmErrorCode();
        jNLC3lHE(ceTXybVl(n1vNRFSd), n1vNRFSd);
    }

    public final LNd998w myMyVU() {
        LNd998w lNd998w = ivfTYNl;
        if (lNd998w == null) {
            return null;
        }
        if (lNd998w != null) {
            return lNd998w;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
        return null;
    }

    public final void nyeBEo() {
        ECK8f eCK8f = ECK8f.eszJ2B0a;
        LNd998w lNd998w = ivfTYNl;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        if (eCK8f.zDWsfFRp(lNd998w.aXYSYCVY(), "root_check")) {
            p585t5.AAnYcst.eszJ2B0a.rJCQt16(Gyx10a.eszJ2B0a.jdF33N(), egsKh());
        } else {
            eLbhX59K = Boolean.FALSE;
            eTQUrp();
        }
    }

    public final String oFBLnx7() {
        try {
            JsonObject jsonObject = new JsonObject();
            Map map = aXYSYCVY;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    M5.MY3jR mY3jR = (M5.MY3jR) entry.getKey();
                    jsonObject.addProperty(mY3jR.name(), (Boolean) entry.getValue());
                }
            }
            Boolean bool = eLbhX59K;
            if (bool != null) {
                jsonObject.addProperty("ROOTED", bool);
            }
            Boolean bool2 = zDWsfFRp;
            if (bool2 != null) {
                jsonObject.addProperty("EMULATOR", bool2);
            }
            return jsonObject.toString();
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final void oqgjooY(final MY3jR mY3jR, final net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        LNd998w lNd998w = ivfTYNl;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        lNd998w.aXYSYCVY().runOnUiThread(new Runnable() { // from class: net.one97.paytm.pluginupi.common.utils.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                JQAVH.htsFy(n1vNRFSd, mY3jR);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0014  */
    public final void rrOpSI(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str) {
        String str2 = n1vNRFSd.getmErrorCode();
        LNd998w lNd998w = null;
        if (str2 == null) {
            str2 = "USER_CONSENT_SUPPRESSED";
        } else {
            if (StringsKt.isBlank(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "USER_CONSENT_SUPPRESSED";
            }
        }
        String str3 = str2;
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdFk0tr = fk0tr(this, StringsKt.isBlank(str) ? str3 : str, str3, null, 4, null);
        n1vNRFSdFk0tr.setValue(str3);
        LNd998w lNd998w2 = ivfTYNl;
        if (lNd998w2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w2 = null;
        }
        Function2 function2Yxejkub = lNd998w2.yxejkub();
        if (function2Yxejkub != null) {
            function2Yxejkub.invoke(n1vNRFSdFk0tr, Boolean.TRUE);
            return;
        }
        RFQ3AA8 rfq3aa8 = osx7Pl0E;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentCallback");
            rfq3aa8 = null;
        }
        LNd998w lNd998w3 = ivfTYNl;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w3 = null;
        }
        long jQLLw0g = lNd998w3.qLLw0g();
        LNd998w lNd998w4 = ivfTYNl;
        if (lNd998w4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w4 = null;
        }
        long jDUI84 = lNd998w4.dUI84();
        LNd998w lNd998w5 = ivfTYNl;
        if (lNd998w5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
        } else {
            lNd998w = lNd998w5;
        }
        rfq3aa8.aXYSYCVY(n1vNRFSdFk0tr, new N1vNRFSd(jQLLw0g, jDUI84, lNd998w.zPJpxWz()));
    }

    public final void sMxPLer() {
        if (dUI84 != null) {
            return;
        }
        try {
            JsonObject jsonObjectUYRSwDm = p557s7.XbU7b.eszJ2B0a.uYRSwDm("integrity_config");
            if (jsonObjectUYRSwDm == null) {
                jsonObjectUYRSwDm = sgXstV();
            }
            dUI84 = jsonObjectUYRSwDm;
        } catch (Exception e10) {
            e10.getMessage();
            dUI84 = sgXstV();
        }
    }

    public final Map sVizei() {
        return aXYSYCVY;
    }

    public final JsonObject sgXstV() {
        return (JsonObject) oZ7qYn.getValue();
    }

    public final Drawable wZvYQ(Context context, String str) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            return packageManager.getApplicationIcon(applicationInfo);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final void wtGiK9b() {
        aXYSYCVY = null;
        eLbhX59K = null;
        zDWsfFRp = null;
        dUI84 = null;
    }

    public final W7Cnq5 z3luKc() {
        return new W7Cnq5();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final MY3jR fIz14cTt(String str, String str2, String str3, Drawable drawable) {
        LNd998w lNd998w = ivfTYNl;
        LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
            lNd998w = null;
        }
        PaytmActivity paytmActivityAXYSYCVY = lNd998w.aXYSYCVY();
        switch (str) {
            case "ROOTED":
                String string = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_root_check_header);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_root_check_message);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_root_check_action);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return new MY3jR(string, string2, string3, null, null, null, null, null, null, null, 1016, null);
            case "CL_DEVICE_CHECK":
                String string4 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_npci_device_check_header);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String string5 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_npci_device_check_message);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String string6 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_npci_device_check_action);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return new MY3jR(string4, string5, string6, null, null, null, null, null, null, null, 1016, null);
            case "DEVELOPER_OPTIONS":
                String string7 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_developer_option_header);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                String string8 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_developer_option_message);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                String string9 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_developer_option_action);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                return new MY3jR(string7, string8, string9, null, null, null, null, null, null, null, 1016, null);
            case "NETWORK_PROXY":
                String string10 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_network_proxy_header);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                String string11 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_network_proxy_message);
                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                String string12 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_network_proxy_action);
                Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                return new MY3jR(string10, string11, string12, null, null, null, null, null, null, null, 1016, null);
            case "ACCESSIBILITY_APP":
                boolean zNimiGA = UpiGTMLoader.pv6OM().nimiGA();
                if (UpiGTMLoader.pv6OM().adXMZ() && !zNimiGA) {
                    Xj.AAnYcst aAnYcstELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K();
                    LNd998w lNd998w3 = ivfTYNl;
                    if (lNd998w3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                        lNd998w3 = null;
                    }
                    aAnYcstELbhX59K.f4bPf(lNd998w3.aXYSYCVY(), "cl_lib", "mpin", "accessibility", "Accessibility Dialog Invoked for app shield", "TPAP_UPI", str2);
                    LNd998w lNd998w4 = ivfTYNl;
                    if (lNd998w4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                    } else {
                        lNd998w2 = lNd998w4;
                    }
                    PaytmActivity paytmActivityAXYSYCVY2 = lNd998w2.aXYSYCVY();
                    ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(str, str2, "shield_not_enabled");
                    Intrinsics.checkNotNull(arrayListArrayListOf, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
                    p746yj.Qq2TyU2J.ivfTYNl(paytmActivityAXYSYCVY2, "", "txn_verify_app_shield", arrayListArrayListOf, null, "integrity", "TPAP_MONEYTRANSFER");
                    String string13 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.app_shield_accessibility_on_header);
                    Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                    String string14 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.app_shield_off_accessibility_subheader);
                    Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                    return new MY3jR(string13, string14, "", str2, paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.enable_app_shield), paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.app_shield_know_more), UpiGTMLoader.pv6OM().eS7gMnr(), UpiGTMLoader.pv6OM().mTWLV(), str3, drawable);
                }
                Xj.AAnYcst aAnYcstELbhX59K2 = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K();
                LNd998w lNd998w5 = ivfTYNl;
                if (lNd998w5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                    lNd998w5 = null;
                }
                aAnYcstELbhX59K2.f4bPf(lNd998w5.aXYSYCVY(), "cl_lib", "mpin", "accessibility", "Accessibility Dialog Invoked for txn block", "TPAP_UPI", str2);
                LNd998w lNd998w6 = ivfTYNl;
                if (lNd998w6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentConfig");
                } else {
                    lNd998w2 = lNd998w6;
                }
                PaytmActivity paytmActivityAXYSYCVY3 = lNd998w2.aXYSYCVY();
                ArrayList arrayListArrayListOf2 = CollectionsKt.arrayListOf(str, str2, zNimiGA ? aOrlEQzSQza.nllxlMdklphtez : "");
                Intrinsics.checkNotNull(arrayListArrayListOf2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
                p746yj.Qq2TyU2J.ivfTYNl(paytmActivityAXYSYCVY3, "", "txn_blocked", arrayListArrayListOf2, null, "integrity", "TPAP_MONEYTRANSFER");
                String string15 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_accessibility_action);
                Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                String string16 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.pp_accessibility_header);
                Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                String string17 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.pp_accessibility_subheader);
                Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                return new MY3jR(string15, string16, string17, str2, paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_pp_know_more), paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.upi_warning_dialog_pay_button_label), UpiGTMLoader.pv6OM().mTWLV(), null, str3, drawable, 128, null);
            case "MALICIOUS_CERTIFICATE":
                String string18 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_malicious_cert_header);
                Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
                String string19 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_malicious_cert_message);
                Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                String string20 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_malicious_cert_action);
                Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
                return new MY3jR(string18, string19, string20, null, null, null, null, null, null, null, 1016, null);
            case "NETWORK_VPN":
                String string21 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_network_vpn_header);
                Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
                String string22 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_network_vpn_message);
                Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
                String string23 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_network_vpn_action);
                Intrinsics.checkNotNullExpressionValue(string23, "getString(...)");
                return new MY3jR(string21, string22, string23, null, null, null, null, null, null, null, 1016, null);
            case "ACTIVE_CALL":
                String string24 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_active_call_header);
                Intrinsics.checkNotNullExpressionValue(string24, "getString(...)");
                String string25 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_active_call_message);
                Intrinsics.checkNotNullExpressionValue(string25, "getString(...)");
                String string26 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_active_call_action);
                Intrinsics.checkNotNullExpressionValue(string26, "getString(...)");
                return new MY3jR(string24, string25, string26, null, null, null, null, null, null, null, 1016, null);
            case "USB_DEBUGGING":
                String string27 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_usb_debugging_header);
                Intrinsics.checkNotNullExpressionValue(string27, "getString(...)");
                String string28 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_usb_debugging_message);
                Intrinsics.checkNotNullExpressionValue(string28, "getString(...)");
                String string29 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_usb_debugging_action);
                Intrinsics.checkNotNullExpressionValue(string29, "getString(...)");
                return new MY3jR(string27, string28, string29, null, null, null, null, null, null, null, 1016, null);
            case "NETWORK_SECURE_WIFI":
                String string30 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_secure_wifi_header);
                Intrinsics.checkNotNullExpressionValue(string30, "getString(...)");
                String string31 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_secure_wifi_message);
                Intrinsics.checkNotNullExpressionValue(string31, "getString(...)");
                String string32 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_secure_wifi_action);
                Intrinsics.checkNotNullExpressionValue(string32, "getString(...)");
                return new MY3jR(string30, string31, string32, null, null, null, null, null, null, null, 1016, null);
            case "EMULATOR":
                String string33 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_emulator_check_header);
                Intrinsics.checkNotNullExpressionValue(string33, "getString(...)");
                String string34 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_emulator_check_message);
                Intrinsics.checkNotNullExpressionValue(string34, "getString(...)");
                String string35 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_emulator_check_action);
                Intrinsics.checkNotNullExpressionValue(string35, "getString(...)");
                return new MY3jR(string33, string34, string35, null, null, null, null, null, null, null, 1016, null);
            case "ACTIVE_SCREEN_RECORDING":
                String string36 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_screen_recording_header);
                Intrinsics.checkNotNullExpressionValue(string36, "getString(...)");
                String string37 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_screen_recording_message);
                Intrinsics.checkNotNullExpressionValue(string37, "getString(...)");
                String string38 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_screen_recording_action);
                Intrinsics.checkNotNullExpressionValue(string38, "getString(...)");
                return new MY3jR(string36, string37, string38, null, null, null, null, null, null, null, 1016, null);
            default:
                if (str.equals("ROOTED")) {
                    String string39 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_root_check_header);
                    Intrinsics.checkNotNullExpressionValue(string39, "getString(...)");
                    String string40 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_root_check_message);
                    Intrinsics.checkNotNullExpressionValue(string40, "getString(...)");
                    String string41 = paytmActivityAXYSYCVY.getString(p363lp.GU39Hcg.mt_root_check_action);
                    Intrinsics.checkNotNullExpressionValue(string41, "getString(...)");
                    return new MY3jR(string39, string40, string41, null, null, null, null, null, null, null, 1016, null);
                }
                return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String dUI84;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final String ivfTYNl;
        public final String oZ7qYn;
        public final String osx7Pl0E;
        public final String rjljd6i;
        public final String zDWsfFRp;
        public final Drawable zPJpxWz;

        public MY3jR(String headingText, String messageText, String actionText, String str, String str2, String str3, String str4, String str5, String str6, Drawable drawable) {
            Intrinsics.checkNotNullParameter(headingText, "headingText");
            Intrinsics.checkNotNullParameter(messageText, "messageText");
            Intrinsics.checkNotNullParameter(actionText, "actionText");
            this.eszJ2B0a = headingText;
            this.aXYSYCVY = messageText;
            this.eLbhX59K = actionText;
            this.zDWsfFRp = str;
            this.ivfTYNl = str2;
            this.osx7Pl0E = str3;
            this.dUI84 = str4;
            this.oZ7qYn = str5;
            this.rjljd6i = str6;
            this.zPJpxWz = drawable;
        }

        public final Drawable aXYSYCVY() {
            return this.zPJpxWz;
        }

        public final String dUI84() {
            return this.dUI84;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && Intrinsics.areEqual(this.oZ7qYn, mY3jR.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, mY3jR.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, mY3jR.zPJpxWz);
        }

        public final String eszJ2B0a() {
            return this.rjljd6i;
        }

        public int hashCode() {
            int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
            String str = this.zDWsfFRp;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.ivfTYNl;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.osx7Pl0E;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.dUI84;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.oZ7qYn;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.rjljd6i;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Drawable drawable = this.zPJpxWz;
            return iHashCode7 + (drawable != null ? drawable.hashCode() : 0);
        }

        public final String ivfTYNl() {
            return this.aXYSYCVY;
        }

        public final String oZ7qYn() {
            return this.ivfTYNl;
        }

        public final String osx7Pl0E() {
            return this.zDWsfFRp;
        }

        public final String rjljd6i() {
            return this.oZ7qYn;
        }

        public String toString() {
            return "DuringCallPaymentWarningDialogInfo(headingText=" + this.eszJ2B0a + ", messageText=" + this.aXYSYCVY + ", actionText=" + this.eLbhX59K + ", packageName=" + this.zDWsfFRp + ", primaryCtaText=" + this.ivfTYNl + ", secondaryCtaText=" + this.osx7Pl0E + ", primaryCtaDeeplink=" + this.dUI84 + ", secondaryCtaDeeplink=" + this.oZ7qYn + ", accessibilityAppDisplayName=" + this.rjljd6i + ", accessibilityAppIcon=" + this.zPJpxWz + ")";
        }

        public final String zDWsfFRp() {
            return this.eszJ2B0a;
        }

        public final String zPJpxWz() {
            return this.osx7Pl0E;
        }

        public /* synthetic */ MY3jR(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Drawable drawable, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : drawable);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final CJRCommonNetworkCall.VerticalId aXYSYCVY;
        public final Map dUI84;
        public final String eLbhX59K;
        public final PaytmActivity eszJ2B0a;
        public final String ivfTYNl;
        public final Function2 jAM6dcNA;
        public final Function5 mTWLV;
        public long oZ7qYn;
        public final Map osx7Pl0E;
        public boolean q1ORKN;
        public long qLLw0g;
        public final Function1 rJCQt16;
        public long rjljd6i;
        public boolean uTIfLNK0;
        public String uYRSwDm;
        public NUIvmoc yxejkub;
        public final DeviceIntegrityObserver zDWsfFRp;
        public long zPJpxWz;

        public LNd998w(PaytmActivity activityContext, CJRCommonNetworkCall.VerticalId verticalId, String str, DeviceIntegrityObserver deviceIntegrityObserver, String flowName, Map txnIdErrorMap, Map verticalIdErrorTimeMap, long j10, long j11, long j12, long j13, boolean z10, boolean z11, String str2, NUIvmoc nUIvmoc, Function5 function5, Function1 function1, Function2 function2) {
            Intrinsics.checkNotNullParameter(activityContext, "activityContext");
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            Intrinsics.checkNotNullParameter(txnIdErrorMap, "txnIdErrorMap");
            Intrinsics.checkNotNullParameter(verticalIdErrorTimeMap, "verticalIdErrorTimeMap");
            this.eszJ2B0a = activityContext;
            this.aXYSYCVY = verticalId;
            this.eLbhX59K = str;
            this.zDWsfFRp = deviceIntegrityObserver;
            this.ivfTYNl = flowName;
            this.osx7Pl0E = txnIdErrorMap;
            this.dUI84 = verticalIdErrorTimeMap;
            this.oZ7qYn = j10;
            this.rjljd6i = j11;
            this.zPJpxWz = j12;
            this.qLLw0g = j13;
            this.q1ORKN = z10;
            this.uTIfLNK0 = z11;
            this.uYRSwDm = str2;
            this.yxejkub = nUIvmoc;
            this.mTWLV = function5;
            this.rJCQt16 = function1;
            this.jAM6dcNA = function2;
        }

        public final PaytmActivity aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final void bsO5Vo(long j10) {
            this.rjljd6i = j10;
        }

        public final long dUI84() {
            return this.zPJpxWz;
        }

        public final Function5 eLbhX59K() {
            return this.mTWLV;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && this.aXYSYCVY == lNd998w.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lNd998w.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lNd998w.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, lNd998w.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, lNd998w.dUI84) && this.oZ7qYn == lNd998w.oZ7qYn && this.rjljd6i == lNd998w.rjljd6i && this.zPJpxWz == lNd998w.zPJpxWz && this.qLLw0g == lNd998w.qLLw0g && this.q1ORKN == lNd998w.q1ORKN && this.uTIfLNK0 == lNd998w.uTIfLNK0 && Intrinsics.areEqual(this.uYRSwDm, lNd998w.uYRSwDm) && this.yxejkub == lNd998w.yxejkub && Intrinsics.areEqual(this.mTWLV, lNd998w.mTWLV) && Intrinsics.areEqual(this.rJCQt16, lNd998w.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, lNd998w.jAM6dcNA);
        }

        public final boolean eszJ2B0a() {
            return this.uTIfLNK0;
        }

        public int hashCode() {
            int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
            String str = this.eLbhX59K;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            DeviceIntegrityObserver deviceIntegrityObserver = this.zDWsfFRp;
            int iHashCode3 = (((((((((((((((((((iHashCode2 + (deviceIntegrityObserver == null ? 0 : deviceIntegrityObserver.hashCode())) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + Long.hashCode(this.oZ7qYn)) * 31) + Long.hashCode(this.rjljd6i)) * 31) + Long.hashCode(this.zPJpxWz)) * 31) + Long.hashCode(this.qLLw0g)) * 31) + Boolean.hashCode(this.q1ORKN)) * 31) + Boolean.hashCode(this.uTIfLNK0)) * 31;
            String str2 = this.uYRSwDm;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            NUIvmoc nUIvmoc = this.yxejkub;
            int iHashCode5 = (iHashCode4 + (nUIvmoc == null ? 0 : nUIvmoc.hashCode())) * 31;
            Function5 function5 = this.mTWLV;
            int iHashCode6 = (iHashCode5 + (function5 == null ? 0 : function5.hashCode())) * 31;
            Function1 function1 = this.rJCQt16;
            int iHashCode7 = (iHashCode6 + (function1 == null ? 0 : function1.hashCode())) * 31;
            Function2 function2 = this.jAM6dcNA;
            return iHashCode7 + (function2 != null ? function2.hashCode() : 0);
        }

        public final NUIvmoc ivfTYNl() {
            return this.yxejkub;
        }

        public final void jAM6dcNA(boolean z10) {
            this.uTIfLNK0 = z10;
        }

        public final CJRCommonNetworkCall.VerticalId mTWLV() {
            return this.aXYSYCVY;
        }

        public final void n84TFkA9(long j10) {
            this.qLLw0g = j10;
        }

        public final Function1 oZ7qYn() {
            return this.rJCQt16;
        }

        public final DeviceIntegrityObserver osx7Pl0E() {
            return this.zDWsfFRp;
        }

        public final void oyaOvpOs(long j10) {
            this.zPJpxWz = j10;
        }

        public final long q1ORKN() {
            return this.oZ7qYn;
        }

        public final long qLLw0g() {
            return this.rjljd6i;
        }

        public final Map rJCQt16() {
            return this.dUI84;
        }

        public final String rjljd6i() {
            return this.ivfTYNl;
        }

        public final void rtsRj(String str) {
            this.uYRSwDm = str;
        }

        public String toString() {
            return "SecurityCheckConfig(activityContext=" + this.eszJ2B0a + ", verticalId=" + this.aXYSYCVY + ", txnId=" + this.eLbhX59K + ", deviceIntegrityObserver=" + this.zDWsfFRp + ", flowName=" + this.ivfTYNl + ", txnIdErrorMap=" + this.osx7Pl0E + ", verticalIdErrorTimeMap=" + this.dUI84 + ", startTime=" + this.oZ7qYn + ", rootTime=" + this.rjljd6i + ", emulatorTime=" + this.zPJpxWz + ", integrityTime=" + this.qLLw0g + ", bioAuthTxn=" + this.q1ORKN + ", accessibilityFailedForbioAuthTxn=" + this.uTIfLNK0 + ", accessibilityPackageName=" + this.uYRSwDm + ", credType=" + this.yxejkub + ", analyticsCallback=" + this.mTWLV + ", exceptionHandler=" + this.rJCQt16 + ", userConsentErrorCallback=" + this.jAM6dcNA + ")";
        }

        public final String uTIfLNK0() {
            return this.eLbhX59K;
        }

        public final Map uYRSwDm() {
            return this.osx7Pl0E;
        }

        public final Function2 yxejkub() {
            return this.jAM6dcNA;
        }

        public final boolean zDWsfFRp() {
            return this.q1ORKN;
        }

        public final long zPJpxWz() {
            return this.qLLw0g;
        }

        public /* synthetic */ LNd998w(PaytmActivity paytmActivity, CJRCommonNetworkCall.VerticalId verticalId, String str, DeviceIntegrityObserver deviceIntegrityObserver, String str2, Map map, Map map2, long j10, long j11, long j12, long j13, boolean z10, boolean z11, String str3, NUIvmoc nUIvmoc, Function5 function5, Function1 function1, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(paytmActivity, verticalId, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : deviceIntegrityObserver, (i10 & 16) != 0 ? "UNKNOWN_FLOW" : str2, map, map2, (i10 & 128) != 0 ? System.currentTimeMillis() : j10, (i10 & 256) != 0 ? 0L : j11, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 0L : j12, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? 0L : j13, z10, (i10 & 4096) != 0 ? false : z11, (i10 & 8192) != 0 ? null : str3, nUIvmoc, (32768 & i10) != 0 ? null : function5, (65536 & i10) != 0 ? null : function1, (i10 & 131072) != 0 ? null : function2);
        }
    }
}
