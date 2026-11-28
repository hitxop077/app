package C6;

import android.content.Context;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.FtRxP0tp;
import p497q7.IJQvNt;
import p497q7.KpPYc30;
import p497q7.Kuh1mAB7;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static boolean ivfTYNl;
    public final B6.N1vNRFSd eszJ2B0a;
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public static final HashMap zDWsfFRp = new HashMap();
    public static final Lazy osx7Pl0E = LazyKt.lazy(new Function0() { // from class: C6.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AAnYcst.z3luKc();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(String str, String str2) {
            if (rjljd6i() || !B6.LNd998w.yxejkub || oZ7qYn().size() <= 1) {
                return;
            }
            IllegalAccessError illegalAccessError = new IllegalAccessError("[T]" + Thread.currentThread().getName() + " | [P]" + str + " - PrefMap Size is greater than 1. prefMap=" + str2);
            if (Lx1jI.jAM6dcNA && !zPJpxWz().contains(str)) {
                illegalAccessError.getMessage();
                throw illegalAccessError;
            }
            Ac.HicDZW.eLbhX59K(Kuh1mAB7.eszJ2B0a(illegalAccessError));
            Ac.HicDZW.zDWsfFRp(illegalAccessError);
        }

        public final AAnYcst dUI84(Context context, CJRCommonNetworkCall.VerticalId verticalId, U080F prefName) {
            Object obj;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            Intrinsics.checkNotNullParameter(prefName, "prefName");
            String strIvfTYNl = ivfTYNl(verticalId, prefName);
            Object obj2 = oZ7qYn().get(strIvfTYNl);
            if (obj2 == null) {
                synchronized (oZ7qYn()) {
                    try {
                        MY3jR mY3jR = AAnYcst.aXYSYCVY;
                        Object obj3 = mY3jR.oZ7qYn().get(strIvfTYNl);
                        if (obj3 == null) {
                            mY3jR.oZ7qYn().put(strIvfTYNl, new AAnYcst(context, strIvfTYNl, (DefaultConstructorMarker) null));
                            obj = mY3jR.oZ7qYn().get(strIvfTYNl);
                        } else {
                            obj = obj3;
                        }
                        String string = mY3jR.oZ7qYn().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        mY3jR.aXYSYCVY(strIvfTYNl, string);
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                obj2 = obj;
            }
            Intrinsics.checkNotNull(obj2);
            return (AAnYcst) obj2;
        }

        public final void eLbhX59K() {
            if (B6.LNd998w.yxejkub) {
                B6.LNd998w.zPJpxWz.eszJ2B0a();
            }
        }

        public final String ivfTYNl(CJRCommonNetworkCall.VerticalId verticalId, U080F u080f) {
            return verticalId.name() + "_" + u080f.getPrefname();
        }

        public final HashMap oZ7qYn() {
            return AAnYcst.zDWsfFRp;
        }

        public final void q1ORKN(boolean z10) {
            AAnYcst.ivfTYNl = z10;
        }

        public final void qLLw0g(boolean z10) {
            q1ORKN(z10);
        }

        public final boolean rjljd6i() {
            return AAnYcst.ivfTYNl;
        }

        public final void zDWsfFRp() {
            synchronized (oZ7qYn()) {
                try {
                    Collection collectionValues = AAnYcst.aXYSYCVY.oZ7qYn().values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    Iterator it2 = collectionValues.iterator();
                    while (it2.hasNext()) {
                        B6.N1vNRFSd n1vNRFSd = ((AAnYcst) it2.next()).eszJ2B0a;
                        Intrinsics.checkNotNull(n1vNRFSd, "null cannot be cast to non-null type com.paytm.preference.CJRPreferenceManager");
                        ((B6.LNd998w) n1vNRFSd).nyeBEo();
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final HashSet zPJpxWz() {
            return (HashSet) AAnYcst.osx7Pl0E.getValue();
        }

        public MY3jR() {
        }

        public final AAnYcst osx7Pl0E(Context context, CJRCommonNetworkCall.VerticalId verticalId) {
            Object obj;
            Intrinsics.checkNotNullParameter(context, lLImZ.hzRwSVnvnP);
            Intrinsics.checkNotNullParameter(verticalId, "verticalId");
            Object obj2 = oZ7qYn().get(verticalId.name());
            if (obj2 == null) {
                synchronized (oZ7qYn()) {
                    try {
                        MY3jR mY3jR = AAnYcst.aXYSYCVY;
                        Object obj3 = mY3jR.oZ7qYn().get(verticalId.name());
                        if (obj3 == null) {
                            mY3jR.oZ7qYn().put(verticalId.name(), new AAnYcst(context, verticalId, (DefaultConstructorMarker) null));
                            obj = mY3jR.oZ7qYn().get(verticalId.name());
                        } else {
                            obj = obj3;
                        }
                        String strName = verticalId.name();
                        String string = mY3jR.oZ7qYn().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        mY3jR.aXYSYCVY(strName, string);
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                obj2 = obj;
            }
            Intrinsics.checkNotNull(obj2);
            return (AAnYcst) obj2;
        }
    }

    public /* synthetic */ AAnYcst(Context context, CJRCommonNetworkCall.VerticalId verticalId, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, verticalId);
    }

    public static final void fk0tr(boolean z10) {
        aXYSYCVY.qLLw0g(z10);
    }

    public static /* synthetic */ int jAM6dcNA(AAnYcst aAnYcst, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return aAnYcst.rJCQt16(str, i10, z10);
    }

    public static final AAnYcst mTWLV(Context context, CJRCommonNetworkCall.VerticalId verticalId, U080F u080f) {
        return aXYSYCVY.dUI84(context, verticalId, u080f);
    }

    public static /* synthetic */ long oyaOvpOs(AAnYcst aAnYcst, String str, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return aAnYcst.rtsRj(str, j10, z10);
    }

    public static /* synthetic */ boolean q1ORKN(AAnYcst aAnYcst, String str, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return aAnYcst.qLLw0g(str, z10, z11);
    }

    public static /* synthetic */ String sMxPLer(AAnYcst aAnYcst, String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return aAnYcst.bsO5Vo(str, str2, z10);
    }

    public static /* synthetic */ float uYRSwDm(AAnYcst aAnYcst, String str, float f10, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return aAnYcst.uTIfLNK0(str, f10, z10);
    }

    public static final AAnYcst yxejkub(Context context, CJRCommonNetworkCall.VerticalId verticalId) {
        return aXYSYCVY.osx7Pl0E(context, verticalId);
    }

    public static final HashSet z3luKc() {
        MY3jR mY3jR = aXYSYCVY;
        return SetsKt.hashSetOf(mY3jR.ivfTYNl(CJRCommonNetworkCall.VerticalId.SMS, U080F.SMS_SDK_PREF), mY3jR.ivfTYNl(CJRCommonNetworkCall.VerticalId.TASK_PILOT, U080F.TASK_PILOT_PREF_KEY), mY3jR.ivfTYNl(CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH), "HOME", mY3jR.ivfTYNl(CJRCommonNetworkCall.VerticalId.JARVIS, U080F.ML_PARSER_PERSISTENT));
    }

    public static final void zPJpxWz() {
        aXYSYCVY.eLbhX59K();
    }

    public final String bsO5Vo(String key, String str, boolean z10) {
        String str2;
        Intrinsics.checkNotNullParameter(key, "key");
        return (!StringsKt.equals(key, SFMiYa.COUNTRY_CODE, false) || !Lx1jI.jAM6dcNA || (str2 = (String) this.eszJ2B0a.dUI84(SFMiYa.OAUTH_MOCK_COUNTRY_CODE, str, false)) == null || str2.length() == 0) ? (String) this.eszJ2B0a.dUI84(key, str, z10) : str2;
    }

    public final Set c1pvtY(String key, Set set, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.eszJ2B0a.eLbhX59K(key, set, z10);
    }

    public final synchronized boolean dUI84(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.eszJ2B0a.ivfTYNl(key, z10);
    }

    public final synchronized void eImdmIyv(String key, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.eszJ2B0a.zDWsfFRp(key, Boolean.valueOf(z10), z11);
    }

    public final synchronized void eTQUrp(String key, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.eszJ2B0a.zDWsfFRp(key, Integer.valueOf(i10), z10);
    }

    public final boolean gA0EO(String str, String str2) {
        KpPYc30 kpPYc30ELbhX59K = FtRxP0tp.eLbhX59K();
        if ((Intrinsics.areEqual(str, "sso_token=") || Intrinsics.areEqual(str, "wallet_sso_token=") || Intrinsics.areEqual(str, "oauth_wallet_refresh_token") || Intrinsics.areEqual(str, "oauth_paytm_refresh_token")) && kpPYc30ELbhX59K != null && kpPYc30ELbhX59K.zDWsfFRp()) {
            KpPYc30 kpPYc30ELbhX59K2 = FtRxP0tp.eLbhX59K();
            Context applicationContext = FtRxP0tp.eLbhX59K().getApplicationContext();
            String str3 = (String) this.eszJ2B0a.dUI84(str, "", false);
            String strELbhX59K = IJQvNt.eLbhX59K(str3 != null ? str3 : "");
            Intrinsics.checkNotNullExpressionValue(strELbhX59K, "maskWithLast5Chars(...)");
            kpPYc30ELbhX59K2.ivfTYNl(applicationContext, strELbhX59K, IJQvNt.eLbhX59K(str2), str + "_updated");
            if ((str2 == null || str2.length() == 0) && Lx1jI.rOicYIrx(FtRxP0tp.eLbhX59K().getApplicationContext(), p136ed.XbU7b.zDWsfFRp().getString(SFMiYa.KEY_STOP_RESETTING_TOKEN, "10.42.0"))) {
                Ac.HicDZW.zDWsfFRp(new IllegalStateException(str + " is being set to empty/null value"));
                return true;
            }
        }
        return false;
    }

    public final synchronized void jdF33N(String key, Set set, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.eszJ2B0a.osx7Pl0E(key, set, z10);
    }

    public final synchronized void mK94T(String key, float f10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.eszJ2B0a.zDWsfFRp(key, Float.valueOf(f10), z10);
    }

    public final B6.N1vNRFSd n84TFkA9() {
        return this.eszJ2B0a;
    }

    public final synchronized void nyeBEo(String key, long j10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.eszJ2B0a.zDWsfFRp(key, Long.valueOf(j10), z10);
    }

    public final synchronized void oZ7qYn(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.eszJ2B0a.aXYSYCVY(key, z10);
    }

    public final boolean qLLw0g(String key, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(key, "key");
        Boolean bool = (Boolean) this.eszJ2B0a.dUI84(key, Boolean.valueOf(z10), z11);
        return bool != null ? bool.booleanValue() : z10;
    }

    public final int rJCQt16(String key, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        Integer num = (Integer) this.eszJ2B0a.dUI84(key, Integer.valueOf(i10), z10);
        return num != null ? num.intValue() : i10;
    }

    public final synchronized void rjljd6i() {
        this.eszJ2B0a.eszJ2B0a();
    }

    public final long rtsRj(String key, long j10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        Long l10 = (Long) this.eszJ2B0a.dUI84(key, Long.valueOf(j10), z10);
        return l10 != null ? l10.longValue() : j10;
    }

    public final float uTIfLNK0(String key, float f10, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        Float f11 = (Float) this.eszJ2B0a.dUI84(key, Float.valueOf(f10), z10);
        return f11 != null ? f11.floatValue() : f10;
    }

    public final synchronized void wtGiK9b(String key, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (gA0EO(key, str)) {
            return;
        }
        this.eszJ2B0a.zDWsfFRp(key, str, z10);
    }

    public /* synthetic */ AAnYcst(Context context, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str);
    }

    public AAnYcst(Context context, CJRCommonNetworkCall.VerticalId verticalId) {
        this.eszJ2B0a = new B6.LNd998w(context, verticalId.name());
    }

    public AAnYcst(Context context, String str) {
        this.eszJ2B0a = new B6.LNd998w(context, str);
    }
}
