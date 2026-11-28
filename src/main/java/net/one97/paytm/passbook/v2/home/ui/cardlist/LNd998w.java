package net.one97.paytm.passbook.v2.home.ui.cardlist;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.Q5YIo;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.IvVqPzQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import p537ri.Desc;
import p537ri.Info;
import p537ri.Instrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ float gmzPK;
        public final /* synthetic */ p658vi.MY3jR njNibPNp;
        public final /* synthetic */ float vo5p9AUA;

        public MY3jR(p658vi.MY3jR mY3jR, float f10, float f11) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = f10;
            this.gmzPK = f11;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            androidx.compose.runtime.SFMiYa sFMiYa2;
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(287888799, i10, -1, "net.one97.paytm.passbook.v2.home.ui.cardlist.AccountCardList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountCardList.kt:65)");
            }
            p658vi.W7Cnq5 w7Cnq5IvfTYNl = this.njNibPNp.ivfTYNl();
            if (w7Cnq5IvfTYNl != null) {
                float f10 = this.vo5p9AUA;
                float f11 = this.gmzPK;
                sFMiYa.rJCQt16(1704834017);
                String strZDWsfFRp = w7Cnq5IvfTYNl.zDWsfFRp();
                if (strZDWsfFRp == null || StringsKt.isBlank(strZDWsfFRp)) {
                    sFMiYa2 = sFMiYa;
                } else {
                    sFMiYa.rJCQt16(-2024885791);
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = Boolean.valueOf(w7Cnq5IvfTYNl.eLbhX59K());
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    boolean zBooleanValue = ((Boolean) objSgXstV).booleanValue();
                    sFMiYa.uYRSwDm();
                    sFMiYa2 = sFMiYa;
                    Lx1jI.aXYSYCVY(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, f10, f11, 0.0f, 0.0f, 12, null), w7Cnq5IvfTYNl.zDWsfFRp(), w7Cnq5IvfTYNl.eszJ2B0a(), w7Cnq5IvfTYNl.aXYSYCVY(), zBooleanValue, sFMiYa2, 24576, 0);
                    w7Cnq5IvfTYNl.ivfTYNl(false);
                }
                sFMiYa2.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit dUI84(p658vi.MY3jR mY3jR, Function2 function2, Function1 function1, Function1 function3, boolean z10, Function1 function4, Function2 function5, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zDWsfFRp(mY3jR, function2, function1, function3, z10, function4, function5, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit ivfTYNl(net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, Set set, Activity activity, Function1 function1, boolean z10, p658vi.MY3jR mY3jR, float f10, float f11, Function2 function2, Function1 function3, Function1 function4, Function2 function5, androidx.compose.foundation.lazy.LksRT6 LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        androidx.compose.foundation.lazy.LksRT6.ivfTYNl(LazyRow, aAnYcst.size(), new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LNd998w.osx7Pl0E(((Integer) obj).intValue());
            }
        }, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1934807610, true, new AAnYcst(aAnYcst, set, activity, function1, z10, mY3jR, f10, f11, function2, function3, function4, function5)), 4, null);
        return Unit.INSTANCE;
    }

    public static final Object osx7Pl0E(int i10) {
        return Integer.valueOf(i10);
    }

    public static final void rjljd6i(Context context, String str, Instrument instrument, String str2, int i10, Function1 function1, boolean z10) {
        if (Intrinsics.areEqual(instrument != null ? instrument.getInstrumentType() : null, "UPI")) {
            function1.invoke(Boolean.FALSE);
        }
        net.one97.paytm.passbook.v2.util.JQAVH.zPJpxWz(context, str, instrument, str2, i10, "carousel view", z10);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x012d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0138  */
    /* JADX WARN: Code duplicated, block: B:109:0x0163  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:124:0x028e  */
    /* JADX WARN: Code duplicated, block: B:127:0x029a  */
    /* JADX WARN: Code duplicated, block: B:128:0x029e  */
    /* JADX WARN: Code duplicated, block: B:131:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:133:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:136:0x0305  */
    /* JADX WARN: Code duplicated, block: B:139:0x0311  */
    /* JADX WARN: Code duplicated, block: B:140:0x0315  */
    /* JADX WARN: Code duplicated, block: B:143:0x0336  */
    /* JADX WARN: Code duplicated, block: B:145:0x0344  */
    /* JADX WARN: Code duplicated, block: B:148:0x035f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0366  */
    /* JADX WARN: Code duplicated, block: B:151:0x036a  */
    /* JADX WARN: Code duplicated, block: B:155:0x0373  */
    /* JADX WARN: Code duplicated, block: B:158:0x03da  */
    /* JADX WARN: Code duplicated, block: B:159:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:162:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:163:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:166:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:167:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:170:0x0403  */
    /* JADX WARN: Code duplicated, block: B:171:0x0405  */
    /* JADX WARN: Code duplicated, block: B:174:0x040e  */
    /* JADX WARN: Code duplicated, block: B:175:0x0410  */
    /* JADX WARN: Code duplicated, block: B:178:0x0418  */
    /* JADX WARN: Code duplicated, block: B:179:0x041a  */
    /* JADX WARN: Code duplicated, block: B:183:0x0424  */
    /* JADX WARN: Code duplicated, block: B:186:0x042c  */
    /* JADX WARN: Code duplicated, block: B:188:0x0432  */
    /* JADX WARN: Code duplicated, block: B:193:0x047c  */
    /* JADX WARN: Code duplicated, block: B:197:0x0488  */
    /* JADX WARN: Code duplicated, block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:86:0x0101  */
    /* JADX WARN: Code duplicated, block: B:88:0x0104  */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:91:0x0109  */
    /* JADX WARN: Code duplicated, block: B:94:0x0110  */
    /* JADX WARN: Code duplicated, block: B:97:0x011c  */
    public static final void zDWsfFRp(final p658vi.MY3jR categoryWithTab, Function2 function2, final Function1 refreshNeeded, final Function1 animateSound, boolean z10, Function1 function1, Function2 function3, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Function2 function4;
        int i13;
        int i14;
        int i15;
        boolean z11;
        int i16;
        int i17;
        Function1 function5;
        int i18;
        int i19;
        Function2 function6;
        int i20;
        boolean z12;
        Function1 function7;
        List listZDWsfFRp;
        String strELbhX59K;
        List listELbhX59K;
        final net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstEszJ2B0a;
        final Activity activity;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final Set set;
        final float fEszJ2B0a;
        boolean z13;
        final float fEszJ2B0a2;
        Function2 function8;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function9;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        p658vi.W7Cnq5 w7Cnq5IvfTYNl;
        String strZDWsfFRp;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        Object objSgXstV2;
        final Function1 function10;
        final Function2 function11;
        final boolean z23;
        final Function2 function12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final Function2 function13;
        final Function1 function14;
        final Function2 function15;
        p658vi.XbU7b xbU7b;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(categoryWithTab, "categoryWithTab");
        Intrinsics.checkNotNullParameter(refreshNeeded, "refreshNeeded");
        Intrinsics.checkNotNullParameter(animateSound, "animateSound");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1343819221);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(categoryWithTab) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i21 = i11 & 2;
        if (i21 == 0) {
            if ((i10 & 48) == 0) {
                function4 = function2;
                i12 |= sFMiYaMK94T.aNB31q(function4) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(refreshNeeded)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(animateSound)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    z11 = z10;
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i16 = 8192;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 32;
                if (i17 != 0) {
                    i12 |= 196608;
                    function5 = function1;
                } else {
                    function5 = function1;
                    if ((i10 & 196608) == 0) {
                        if (sFMiYaMK94T.aNB31q(function5)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i12 |= i18;
                    }
                }
                i19 = i11 & 64;
                if (i19 != 0) {
                    i12 |= 1572864;
                    function6 = function3;
                } else {
                    function6 = function3;
                    if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(function6)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i12 |= i20;
                    }
                }
                if ((i12 & 599187) == 599186 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i21 != 0) {
                        function4 = null;
                    }
                    if (i15 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if (i17 != 0) {
                        function7 = null;
                    } else {
                        function7 = function5;
                    }
                    if (i19 != 0) {
                        function6 = null;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1343819221, i12, -1, "net.one97.paytm.passbook.v2.home.ui.cardlist.AccountCardList (AccountCardList.kt:43)");
                    }
                    listZDWsfFRp = categoryWithTab.zDWsfFRp();
                    if (listZDWsfFRp != null || (xbU7b = (p658vi.XbU7b) CollectionsKt.getOrNull(listZDWsfFRp, 0)) == null || (strELbhX59K = xbU7b.eLbhX59K()) == null) {
                        strELbhX59K = "";
                    }
                    String str = strELbhX59K;
                    net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR2 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
                    listELbhX59K = categoryWithTab.eLbhX59K();
                    if (listELbhX59K == null) {
                        listELbhX59K = CollectionsKt.emptyList();
                    }
                    aAnYcstEszJ2B0a = mY3jR2.eszJ2B0a(listELbhX59K);
                    activity = (Activity) sFMiYaMK94T.gA0EO(androidx.activity.compose.RFQ3AA8.eszJ2B0a());
                    androidx.compose.foundation.lazy.PGzD6265 pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    sFMiYaMK94T.rJCQt16(-711051284);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new LinkedHashSet();
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    set = (Set) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_16, sFMiYaMK94T, 0);
                    z13 = z12;
                    fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12dp, sFMiYaMK94T, 0);
                    float fEszJ2B0a3 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_6dp, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    function8 = function6;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR5.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    function9 = function4;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR5.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
                    function2AXYSYCVY = mY3jR5.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    IvVqPzQ.aXYSYCVY(str, S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(mY3jR3, fEszJ2B0a, 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/account-section-title"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).wtGiK9b(), sFMiYaMK94T, 0, 0, 65528);
                    UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.yxejkub(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR3);
                    function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR5.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
                    function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR3);
                    function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
                    function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
                    w7Cnq5IvfTYNl = categoryWithTab.ivfTYNl();
                    if (w7Cnq5IvfTYNl != null) {
                        strZDWsfFRp = w7Cnq5IvfTYNl.zDWsfFRp();
                    } else {
                        strZDWsfFRp = null;
                    }
                    if (strZDWsfFRp != null || strZDWsfFRp.length() == 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = true;
                    androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt6, !z14, null, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(287888799, true, new MY3jR(categoryWithTab, fEszJ2B0a, fEszJ2B0a3), sFMiYaMK94T, 54), sFMiYaMK94T, 1572870, 30);
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fEszJ2B0a2, 0.0f, 0.0f, 13, null);
                    Q5YIo q5YIoIvfTYNl = Db8eU7XV.ivfTYNl(0.0f, 0.0f, fEszJ2B0a, 0.0f, 11, null);
                    sFMiYaMK94T.rJCQt16(-1325844029);
                    boolean zMTWLV = sFMiYaMK94T.mTWLV(aAnYcstEszJ2B0a) | sFMiYaMK94T.aNB31q(set) | sFMiYaMK94T.aNB31q(activity);
                    if ((i12 & 896) == 256) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean z24 = zMTWLV | z16;
                    if ((57344 & i12) == 16384) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean z25 = z24 | z17;
                    if ((i12 & 14) == 4) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    boolean zOyaOvpOs = z25 | z18 | sFMiYaMK94T.oyaOvpOs(fEszJ2B0a) | sFMiYaMK94T.oyaOvpOs(fEszJ2B0a2);
                    if ((i12 & 112) == 32) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    boolean z26 = zOyaOvpOs | z19;
                    if ((458752 & i12) == 131072) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    boolean z27 = z26 | z20;
                    if ((i12 & 7168) == 2048) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    boolean z28 = z27 | z21;
                    if ((3670016 & i12) != 1048576) {
                        z15 = false;
                    }
                    z22 = z28 | z15;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (!z22 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                        function10 = function7;
                        function11 = function9;
                        z23 = z13;
                        function12 = function8;
                        Function1 function16 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.MY3jR
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LNd998w.ivfTYNl(aAnYcstEszJ2B0a, set, activity, refreshNeeded, z23, categoryWithTab, fEszJ2B0a, fEszJ2B0a2, function11, function10, animateSound, function12, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(function16);
                        objSgXstV2 = function16;
                    } else {
                        z23 = z13;
                        function10 = function7;
                        function11 = function9;
                        function12 = function8;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhUYRSwDm, pGzD6265ELbhX59K, q5YIoIvfTYNl, false, null, null, null, false, (Function1) objSgXstV2, sFMiYa2, 0, 248);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function13 = function11;
                    function14 = function10;
                    function15 = function12;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    function15 = function6;
                    sFMiYa2 = sFMiYaMK94T;
                    function13 = function4;
                    z23 = z11;
                    function14 = function5;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.AAnYcst
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return LNd998w.dUI84(categoryWithTab, function13, refreshNeeded, animateSound, z23, function14, function15, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            z11 = z10;
            i17 = i11 & 32;
            if (i17 != 0) {
                i12 |= 196608;
                function5 = function1;
            } else {
                function5 = function1;
                if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.aNB31q(function5)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i12 |= i18;
                }
            }
            i19 = i11 & 64;
            if (i19 != 0) {
                i12 |= 1572864;
                function6 = function3;
            } else {
                function6 = function3;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function6)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i12 |= i20;
                }
            }
            if ((i12 & 599187) == 599186) {
                if (i21 != 0) {
                    function4 = null;
                }
                if (i15 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (i17 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (i19 != 0) {
                    function6 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1343819221, i12, -1, "net.one97.paytm.passbook.v2.home.ui.cardlist.AccountCardList (AccountCardList.kt:43)");
                }
                listZDWsfFRp = categoryWithTab.zDWsfFRp();
                if (listZDWsfFRp != null) {
                    strELbhX59K = "";
                } else {
                    strELbhX59K = "";
                }
                String str2 = strELbhX59K;
                net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR6 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
                listELbhX59K = categoryWithTab.eLbhX59K();
                if (listELbhX59K == null) {
                    listELbhX59K = CollectionsKt.emptyList();
                }
                aAnYcstEszJ2B0a = mY3jR6.eszJ2B0a(listELbhX59K);
                activity = (Activity) sFMiYaMK94T.gA0EO(androidx.activity.compose.RFQ3AA8.eszJ2B0a());
                androidx.compose.foundation.lazy.PGzD6265 pGzD6265ELbhX59K2 = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                sFMiYaMK94T.rJCQt16(-711051284);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new LinkedHashSet();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                set = (Set) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_16, sFMiYaMK94T, 0);
                z13 = z12;
                fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12dp, sFMiYaMK94T, 0);
                float fEszJ2B0a4 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_6dp, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR7 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                function8 = function6;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR8 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR8.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR7);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR9.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                function9 = function4;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR9.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR9.dUI84());
                function2AXYSYCVY = mY3jR9.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR9.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                IvVqPzQ.aXYSYCVY(str2, S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(mY3jR7, fEszJ2B0a, 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/account-section-title"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).wtGiK9b(), sFMiYaMK94T, 0, 0, 65528);
                UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR8.yxejkub(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR7);
                function0EszJ2B0a2 = mY3jR9.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR9.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp5, mY3jR9.dUI84());
                function2AXYSYCVY2 = mY3jR9.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E5, mY3jR9.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR8.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR7);
                function0EszJ2B0a3 = mY3jR9.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a4, mY3jR9.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp6, mY3jR9.dUI84());
                function2AXYSYCVY3 = mY3jR9.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E6, mY3jR9.osx7Pl0E());
                w7Cnq5IvfTYNl = categoryWithTab.ivfTYNl();
                if (w7Cnq5IvfTYNl != null) {
                    strZDWsfFRp = w7Cnq5IvfTYNl.zDWsfFRp();
                } else {
                    strZDWsfFRp = null;
                }
                if (strZDWsfFRp != null) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                z15 = true;
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt7, !z14, null, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(287888799, true, new MY3jR(categoryWithTab, fEszJ2B0a, fEszJ2B0a4), sFMiYaMK94T, 54), sFMiYaMK94T, 1572870, 30);
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhUYRSwDm2 = Db8eU7XV.uYRSwDm(mY3jR7, 0.0f, fEszJ2B0a2, 0.0f, 0.0f, 13, null);
                Q5YIo q5YIoIvfTYNl2 = Db8eU7XV.ivfTYNl(0.0f, 0.0f, fEszJ2B0a, 0.0f, 11, null);
                sFMiYaMK94T.rJCQt16(-1325844029);
                boolean zMTWLV2 = sFMiYaMK94T.mTWLV(aAnYcstEszJ2B0a) | sFMiYaMK94T.aNB31q(set) | sFMiYaMK94T.aNB31q(activity);
                if ((i12 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z29 = zMTWLV2 | z16;
                if ((57344 & i12) == 16384) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean z210 = z29 | z17;
                if ((i12 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean zOyaOvpOs2 = z210 | z18 | sFMiYaMK94T.oyaOvpOs(fEszJ2B0a) | sFMiYaMK94T.oyaOvpOs(fEszJ2B0a2);
                if ((i12 & 112) == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean z211 = zOyaOvpOs2 | z19;
                if ((458752 & i12) == 131072) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                boolean z212 = z211 | z20;
                if ((i12 & 7168) == 2048) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                boolean z213 = z212 | z21;
                if ((3670016 & i12) != 1048576) {
                    z15 = false;
                }
                z22 = z213 | z15;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z22) {
                    function10 = function7;
                    function11 = function9;
                    z23 = z13;
                    function12 = function8;
                    Function1 function17 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.ivfTYNl(aAnYcstEszJ2B0a, set, activity, refreshNeeded, z23, categoryWithTab, fEszJ2B0a, fEszJ2B0a2, function11, function10, animateSound, function12, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function17);
                    objSgXstV2 = function17;
                } else {
                    function10 = function7;
                    function11 = function9;
                    z23 = z13;
                    function12 = function8;
                    Function1 function18 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.ivfTYNl(aAnYcstEszJ2B0a, set, activity, refreshNeeded, z23, categoryWithTab, fEszJ2B0a, fEszJ2B0a2, function11, function10, animateSound, function12, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function18);
                    objSgXstV2 = function18;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhUYRSwDm2, pGzD6265ELbhX59K2, q5YIoIvfTYNl2, false, null, null, null, false, (Function1) objSgXstV2, sFMiYa2, 0, 248);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function13 = function11;
                function14 = function10;
                function15 = function12;
            } else {
                if (i21 != 0) {
                    function4 = null;
                }
                if (i15 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (i17 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (i19 != 0) {
                    function6 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1343819221, i12, -1, "net.one97.paytm.passbook.v2.home.ui.cardlist.AccountCardList (AccountCardList.kt:43)");
                }
                listZDWsfFRp = categoryWithTab.zDWsfFRp();
                if (listZDWsfFRp != null) {
                    strELbhX59K = "";
                } else {
                    strELbhX59K = "";
                }
                String str3 = strELbhX59K;
                net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR10 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
                listELbhX59K = categoryWithTab.eLbhX59K();
                if (listELbhX59K == null) {
                    listELbhX59K = CollectionsKt.emptyList();
                }
                aAnYcstEszJ2B0a = mY3jR10.eszJ2B0a(listELbhX59K);
                activity = (Activity) sFMiYaMK94T.gA0EO(androidx.activity.compose.RFQ3AA8.eszJ2B0a());
                androidx.compose.foundation.lazy.PGzD6265 pGzD6265ELbhX59K3 = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                sFMiYaMK94T.rJCQt16(-711051284);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new LinkedHashSet();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                set = (Set) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_16, sFMiYaMK94T, 0);
                z13 = z12;
                fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12dp, sFMiYaMK94T, 0);
                float fEszJ2B0a5 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_6dp, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR11 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                function8 = function6;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR12 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR12.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR11);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR13 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR13.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                function9 = function4;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR13.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR13.dUI84());
                function2AXYSYCVY = mY3jR13.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR13.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                IvVqPzQ.aXYSYCVY(str3, S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(mY3jR11, fEszJ2B0a, 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/account-section-title"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).wtGiK9b(), sFMiYaMK94T, 0, 0, 65528);
                UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR12.yxejkub(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR11);
                function0EszJ2B0a2 = mY3jR13.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn3, mY3jR13.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR13.dUI84());
                function2AXYSYCVY2 = mY3jR13.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR13.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd3.oZ7qYn(), mY3jR12.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR11);
                function0EszJ2B0a3 = mY3jR13.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a6, mY3jR13.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp9, mY3jR13.dUI84());
                function2AXYSYCVY3 = mY3jR13.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E9, mY3jR13.osx7Pl0E());
                w7Cnq5IvfTYNl = categoryWithTab.ivfTYNl();
                if (w7Cnq5IvfTYNl != null) {
                    strZDWsfFRp = w7Cnq5IvfTYNl.zDWsfFRp();
                } else {
                    strZDWsfFRp = null;
                }
                if (strZDWsfFRp != null) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                z15 = true;
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt8, !z14, null, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(287888799, true, new MY3jR(categoryWithTab, fEszJ2B0a, fEszJ2B0a5), sFMiYaMK94T, 54), sFMiYaMK94T, 1572870, 30);
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhUYRSwDm3 = Db8eU7XV.uYRSwDm(mY3jR11, 0.0f, fEszJ2B0a2, 0.0f, 0.0f, 13, null);
                Q5YIo q5YIoIvfTYNl3 = Db8eU7XV.ivfTYNl(0.0f, 0.0f, fEszJ2B0a, 0.0f, 11, null);
                sFMiYaMK94T.rJCQt16(-1325844029);
                boolean zMTWLV3 = sFMiYaMK94T.mTWLV(aAnYcstEszJ2B0a) | sFMiYaMK94T.aNB31q(set) | sFMiYaMK94T.aNB31q(activity);
                if ((i12 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z214 = zMTWLV3 | z16;
                if ((57344 & i12) == 16384) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean z215 = z214 | z17;
                if ((i12 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean zOyaOvpOs3 = z215 | z18 | sFMiYaMK94T.oyaOvpOs(fEszJ2B0a) | sFMiYaMK94T.oyaOvpOs(fEszJ2B0a2);
                if ((i12 & 112) == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean z216 = zOyaOvpOs3 | z19;
                if ((458752 & i12) == 131072) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                boolean z217 = z216 | z20;
                if ((i12 & 7168) == 2048) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                boolean z218 = z217 | z21;
                if ((3670016 & i12) != 1048576) {
                    z15 = false;
                }
                z22 = z218 | z15;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z22) {
                    function10 = function7;
                    function11 = function9;
                    z23 = z13;
                    function12 = function8;
                    Function1 function19 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.ivfTYNl(aAnYcstEszJ2B0a, set, activity, refreshNeeded, z23, categoryWithTab, fEszJ2B0a, fEszJ2B0a2, function11, function10, animateSound, function12, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function19);
                    objSgXstV2 = function19;
                } else {
                    function10 = function7;
                    function11 = function9;
                    z23 = z13;
                    function12 = function8;
                    Function1 function110 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.ivfTYNl(aAnYcstEszJ2B0a, set, activity, refreshNeeded, z23, categoryWithTab, fEszJ2B0a, fEszJ2B0a2, function11, function10, animateSound, function12, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function110);
                    objSgXstV2 = function110;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhUYRSwDm3, pGzD6265ELbhX59K3, q5YIoIvfTYNl3, false, null, null, null, false, (Function1) objSgXstV2, sFMiYa2, 0, 248);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function13 = function11;
                function14 = function10;
                function15 = function12;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.AAnYcst
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LNd998w.dUI84(categoryWithTab, function13, refreshNeeded, animateSound, z23, function14, function15, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        function4 = function2;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.aNB31q(refreshNeeded)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(animateSound)) {
                i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i14 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i14;
        }
        i15 = i11 & 16;
        if (i15 != 0) {
            if ((i10 & 24576) == 0) {
                z11 = z10;
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i16 = 8192;
                }
                i12 |= i16;
            }
            i17 = i11 & 32;
            if (i17 != 0) {
                i12 |= 196608;
                function5 = function1;
            } else {
                function5 = function1;
                if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.aNB31q(function5)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i12 |= i18;
                }
            }
            i19 = i11 & 64;
            if (i19 != 0) {
                i12 |= 1572864;
                function6 = function3;
            } else {
                function6 = function3;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function6)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i12 |= i20;
                }
            }
            if ((i12 & 599187) == 599186) {
                if (i21 != 0) {
                    function4 = null;
                }
                if (i15 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (i17 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (i19 != 0) {
                    function6 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1343819221, i12, -1, "net.one97.paytm.passbook.v2.home.ui.cardlist.AccountCardList (AccountCardList.kt:43)");
                }
                listZDWsfFRp = categoryWithTab.zDWsfFRp();
                if (listZDWsfFRp != null) {
                    strELbhX59K = "";
                } else {
                    strELbhX59K = "";
                }
                String str4 = strELbhX59K;
                net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR14 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
                listELbhX59K = categoryWithTab.eLbhX59K();
                if (listELbhX59K == null) {
                    listELbhX59K = CollectionsKt.emptyList();
                }
                aAnYcstEszJ2B0a = mY3jR14.eszJ2B0a(listELbhX59K);
                activity = (Activity) sFMiYaMK94T.gA0EO(androidx.activity.compose.RFQ3AA8.eszJ2B0a());
                androidx.compose.foundation.lazy.PGzD6265 pGzD6265ELbhX59K4 = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                sFMiYaMK94T.rJCQt16(-711051284);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new LinkedHashSet();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                set = (Set) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_16, sFMiYaMK94T, 0);
                z13 = z12;
                fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12dp, sFMiYaMK94T, 0);
                float fEszJ2B0a6 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_6dp, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR15 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd4 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                function8 = function6;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn4 = n1vNRFSd4.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR16 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn4, mY3jR16.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR15);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR17 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR17.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                function9 = function4;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR17.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR17.dUI84());
                function2AXYSYCVY = mY3jR17.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E10, mY3jR17.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(mY3jR15, fEszJ2B0a, 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/account-section-title"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).wtGiK9b(), sFMiYaMK94T, 0, 0, 65528);
                UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR16.yxejkub(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR15);
                function0EszJ2B0a2 = mY3jR17.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn4, mY3jR17.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11, mY3jR17.dUI84());
                function2AXYSYCVY2 = mY3jR17.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11, mY3jR17.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a8 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd4.oZ7qYn(), mY3jR16.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR15);
                function0EszJ2B0a3 = mY3jR17.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a8, mY3jR17.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp12, mY3jR17.dUI84());
                function2AXYSYCVY3 = mY3jR17.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E12, mY3jR17.osx7Pl0E());
                w7Cnq5IvfTYNl = categoryWithTab.ivfTYNl();
                if (w7Cnq5IvfTYNl != null) {
                    strZDWsfFRp = w7Cnq5IvfTYNl.zDWsfFRp();
                } else {
                    strZDWsfFRp = null;
                }
                if (strZDWsfFRp != null) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                z15 = true;
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt9, !z14, null, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(287888799, true, new MY3jR(categoryWithTab, fEszJ2B0a, fEszJ2B0a6), sFMiYaMK94T, 54), sFMiYaMK94T, 1572870, 30);
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhUYRSwDm4 = Db8eU7XV.uYRSwDm(mY3jR15, 0.0f, fEszJ2B0a2, 0.0f, 0.0f, 13, null);
                Q5YIo q5YIoIvfTYNl4 = Db8eU7XV.ivfTYNl(0.0f, 0.0f, fEszJ2B0a, 0.0f, 11, null);
                sFMiYaMK94T.rJCQt16(-1325844029);
                boolean zMTWLV4 = sFMiYaMK94T.mTWLV(aAnYcstEszJ2B0a) | sFMiYaMK94T.aNB31q(set) | sFMiYaMK94T.aNB31q(activity);
                if ((i12 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z219 = zMTWLV4 | z16;
                if ((57344 & i12) == 16384) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean z2110 = z219 | z17;
                if ((i12 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean zOyaOvpOs4 = z2110 | z18 | sFMiYaMK94T.oyaOvpOs(fEszJ2B0a) | sFMiYaMK94T.oyaOvpOs(fEszJ2B0a2);
                if ((i12 & 112) == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean z2111 = zOyaOvpOs4 | z19;
                if ((458752 & i12) == 131072) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                boolean z2112 = z2111 | z20;
                if ((i12 & 7168) == 2048) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                boolean z2113 = z2112 | z21;
                if ((3670016 & i12) != 1048576) {
                    z15 = false;
                }
                z22 = z2113 | z15;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z22) {
                    function10 = function7;
                    function11 = function9;
                    z23 = z13;
                    function12 = function8;
                    Function1 function111 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.ivfTYNl(aAnYcstEszJ2B0a, set, activity, refreshNeeded, z23, categoryWithTab, fEszJ2B0a, fEszJ2B0a2, function11, function10, animateSound, function12, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function111);
                    objSgXstV2 = function111;
                } else {
                    function10 = function7;
                    function11 = function9;
                    z23 = z13;
                    function12 = function8;
                    Function1 function112 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.ivfTYNl(aAnYcstEszJ2B0a, set, activity, refreshNeeded, z23, categoryWithTab, fEszJ2B0a, fEszJ2B0a2, function11, function10, animateSound, function12, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function112);
                    objSgXstV2 = function112;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhUYRSwDm4, pGzD6265ELbhX59K4, q5YIoIvfTYNl4, false, null, null, null, false, (Function1) objSgXstV2, sFMiYa2, 0, 248);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function13 = function11;
                function14 = function10;
                function15 = function12;
            } else {
                if (i21 != 0) {
                    function4 = null;
                }
                if (i15 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (i17 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (i19 != 0) {
                    function6 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1343819221, i12, -1, "net.one97.paytm.passbook.v2.home.ui.cardlist.AccountCardList (AccountCardList.kt:43)");
                }
                listZDWsfFRp = categoryWithTab.zDWsfFRp();
                if (listZDWsfFRp != null) {
                    strELbhX59K = "";
                } else {
                    strELbhX59K = "";
                }
                String str5 = strELbhX59K;
                net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR18 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
                listELbhX59K = categoryWithTab.eLbhX59K();
                if (listELbhX59K == null) {
                    listELbhX59K = CollectionsKt.emptyList();
                }
                aAnYcstEszJ2B0a = mY3jR18.eszJ2B0a(listELbhX59K);
                activity = (Activity) sFMiYaMK94T.gA0EO(androidx.activity.compose.RFQ3AA8.eszJ2B0a());
                androidx.compose.foundation.lazy.PGzD6265 pGzD6265ELbhX59K5 = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                sFMiYaMK94T.rJCQt16(-711051284);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new LinkedHashSet();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                set = (Set) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_16, sFMiYaMK94T, 0);
                z13 = z12;
                fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12dp, sFMiYaMK94T, 0);
                float fEszJ2B0a7 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_6dp, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR19 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd5 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                function8 = function6;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn5 = n1vNRFSd5.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR110 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a9 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn5, mY3jR110.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR19);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                function9 = function4;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a9, mY3jR111.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR111.dUI84());
                function2AXYSYCVY = mY3jR111.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR111.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                IvVqPzQ.aXYSYCVY(str5, S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(mY3jR19, fEszJ2B0a, 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/account-section-title"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).wtGiK9b(), sFMiYaMK94T, 0, 0, 65528);
                UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR110.yxejkub(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR19);
                function0EszJ2B0a2 = mY3jR111.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn5, mY3jR111.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR111.dUI84());
                function2AXYSYCVY2 = mY3jR111.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR111.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a10 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd5.oZ7qYn(), mY3jR110.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR19);
                function0EszJ2B0a3 = mY3jR111.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a10, mY3jR111.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp15, mY3jR111.dUI84());
                function2AXYSYCVY3 = mY3jR111.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E15, mY3jR111.osx7Pl0E());
                w7Cnq5IvfTYNl = categoryWithTab.ivfTYNl();
                if (w7Cnq5IvfTYNl != null) {
                    strZDWsfFRp = w7Cnq5IvfTYNl.zDWsfFRp();
                } else {
                    strZDWsfFRp = null;
                }
                if (strZDWsfFRp != null) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                z15 = true;
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt10, !z14, null, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(287888799, true, new MY3jR(categoryWithTab, fEszJ2B0a, fEszJ2B0a7), sFMiYaMK94T, 54), sFMiYaMK94T, 1572870, 30);
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhUYRSwDm5 = Db8eU7XV.uYRSwDm(mY3jR19, 0.0f, fEszJ2B0a2, 0.0f, 0.0f, 13, null);
                Q5YIo q5YIoIvfTYNl5 = Db8eU7XV.ivfTYNl(0.0f, 0.0f, fEszJ2B0a, 0.0f, 11, null);
                sFMiYaMK94T.rJCQt16(-1325844029);
                boolean zMTWLV5 = sFMiYaMK94T.mTWLV(aAnYcstEszJ2B0a) | sFMiYaMK94T.aNB31q(set) | sFMiYaMK94T.aNB31q(activity);
                if ((i12 & 896) == 256) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean z2114 = zMTWLV5 | z16;
                if ((57344 & i12) == 16384) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean z2115 = z2114 | z17;
                if ((i12 & 14) == 4) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean zOyaOvpOs5 = z2115 | z18 | sFMiYaMK94T.oyaOvpOs(fEszJ2B0a) | sFMiYaMK94T.oyaOvpOs(fEszJ2B0a2);
                if ((i12 & 112) == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean z2116 = zOyaOvpOs5 | z19;
                if ((458752 & i12) == 131072) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                boolean z2117 = z2116 | z20;
                if ((i12 & 7168) == 2048) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                boolean z2118 = z2117 | z21;
                if ((3670016 & i12) != 1048576) {
                    z15 = false;
                }
                z22 = z2118 | z15;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z22) {
                    function10 = function7;
                    function11 = function9;
                    z23 = z13;
                    function12 = function8;
                    Function1 function113 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.ivfTYNl(aAnYcstEszJ2B0a, set, activity, refreshNeeded, z23, categoryWithTab, fEszJ2B0a, fEszJ2B0a2, function11, function10, animateSound, function12, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function113);
                    objSgXstV2 = function113;
                } else {
                    function10 = function7;
                    function11 = function9;
                    z23 = z13;
                    function12 = function8;
                    Function1 function114 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LNd998w.ivfTYNl(aAnYcstEszJ2B0a, set, activity, refreshNeeded, z23, categoryWithTab, fEszJ2B0a, fEszJ2B0a2, function11, function10, animateSound, function12, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function114);
                    objSgXstV2 = function114;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhUYRSwDm5, pGzD6265ELbhX59K5, q5YIoIvfTYNl5, false, null, null, null, false, (Function1) objSgXstV2, sFMiYa2, 0, 248);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function13 = function11;
                function14 = function10;
                function15 = function12;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.AAnYcst
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LNd998w.dUI84(categoryWithTab, function13, refreshNeeded, animateSound, z23, function14, function15, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        z11 = z10;
        i17 = i11 & 32;
        if (i17 != 0) {
            i12 |= 196608;
            function5 = function1;
        } else {
            function5 = function1;
            if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(function5)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i12 |= i18;
            }
        }
        i19 = i11 & 64;
        if (i19 != 0) {
            i12 |= 1572864;
            function6 = function3;
        } else {
            function6 = function3;
            if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function6)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i12 |= i20;
            }
        }
        if ((i12 & 599187) == 599186) {
            if (i21 != 0) {
                function4 = null;
            }
            if (i15 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (i17 != 0) {
                function7 = null;
            } else {
                function7 = function5;
            }
            if (i19 != 0) {
                function6 = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1343819221, i12, -1, "net.one97.paytm.passbook.v2.home.ui.cardlist.AccountCardList (AccountCardList.kt:43)");
            }
            listZDWsfFRp = categoryWithTab.zDWsfFRp();
            if (listZDWsfFRp != null) {
                strELbhX59K = "";
            } else {
                strELbhX59K = "";
            }
            String str6 = strELbhX59K;
            net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR112 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
            listELbhX59K = categoryWithTab.eLbhX59K();
            if (listELbhX59K == null) {
                listELbhX59K = CollectionsKt.emptyList();
            }
            aAnYcstEszJ2B0a = mY3jR112.eszJ2B0a(listELbhX59K);
            activity = (Activity) sFMiYaMK94T.gA0EO(androidx.activity.compose.RFQ3AA8.eszJ2B0a());
            androidx.compose.foundation.lazy.PGzD6265 pGzD6265ELbhX59K6 = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
            sFMiYaMK94T.rJCQt16(-711051284);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new LinkedHashSet();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            set = (Set) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_16, sFMiYaMK94T, 0);
            z13 = z12;
            fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12dp, sFMiYaMK94T, 0);
            float fEszJ2B0a8 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_6dp, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR113 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd6 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            function8 = function6;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn6 = n1vNRFSd6.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR114 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a11 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn6, mY3jR114.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp16 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR113);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR115 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR115.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            function9 = function4;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a11, mY3jR115.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp16, mY3jR115.dUI84());
            function2AXYSYCVY = mY3jR115.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E16, mY3jR115.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            IvVqPzQ.aXYSYCVY(str6, S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(mY3jR113, fEszJ2B0a, 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/account-section-title"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).wtGiK9b(), sFMiYaMK94T, 0, 0, 65528);
            UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR114.yxejkub(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp17 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR113);
            function0EszJ2B0a2 = mY3jR115.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn6, mY3jR115.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp17, mY3jR115.dUI84());
            function2AXYSYCVY2 = mY3jR115.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E17, mY3jR115.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a12 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd6.oZ7qYn(), mY3jR114.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp18 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E18 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR113);
            function0EszJ2B0a3 = mY3jR115.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a12, mY3jR115.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp18, mY3jR115.dUI84());
            function2AXYSYCVY3 = mY3jR115.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E18, mY3jR115.osx7Pl0E());
            w7Cnq5IvfTYNl = categoryWithTab.ivfTYNl();
            if (w7Cnq5IvfTYNl != null) {
                strZDWsfFRp = w7Cnq5IvfTYNl.zDWsfFRp();
            } else {
                strZDWsfFRp = null;
            }
            if (strZDWsfFRp != null) {
                z14 = true;
            } else {
                z14 = true;
            }
            z15 = true;
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt11, !z14, null, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(287888799, true, new MY3jR(categoryWithTab, fEszJ2B0a, fEszJ2B0a8), sFMiYaMK94T, 54), sFMiYaMK94T, 1572870, 30);
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhUYRSwDm6 = Db8eU7XV.uYRSwDm(mY3jR113, 0.0f, fEszJ2B0a2, 0.0f, 0.0f, 13, null);
            Q5YIo q5YIoIvfTYNl6 = Db8eU7XV.ivfTYNl(0.0f, 0.0f, fEszJ2B0a, 0.0f, 11, null);
            sFMiYaMK94T.rJCQt16(-1325844029);
            boolean zMTWLV6 = sFMiYaMK94T.mTWLV(aAnYcstEszJ2B0a) | sFMiYaMK94T.aNB31q(set) | sFMiYaMK94T.aNB31q(activity);
            if ((i12 & 896) == 256) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean z2119 = zMTWLV6 | z16;
            if ((57344 & i12) == 16384) {
                z17 = true;
            } else {
                z17 = false;
            }
            boolean z21110 = z2119 | z17;
            if ((i12 & 14) == 4) {
                z18 = true;
            } else {
                z18 = false;
            }
            boolean zOyaOvpOs6 = z21110 | z18 | sFMiYaMK94T.oyaOvpOs(fEszJ2B0a) | sFMiYaMK94T.oyaOvpOs(fEszJ2B0a2);
            if ((i12 & 112) == 32) {
                z19 = true;
            } else {
                z19 = false;
            }
            boolean z21111 = zOyaOvpOs6 | z19;
            if ((458752 & i12) == 131072) {
                z20 = true;
            } else {
                z20 = false;
            }
            boolean z21112 = z21111 | z20;
            if ((i12 & 7168) == 2048) {
                z21 = true;
            } else {
                z21 = false;
            }
            boolean z21113 = z21112 | z21;
            if ((3670016 & i12) != 1048576) {
                z15 = false;
            }
            z22 = z21113 | z15;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z22) {
                function10 = function7;
                function11 = function9;
                z23 = z13;
                function12 = function8;
                Function1 function115 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LNd998w.ivfTYNl(aAnYcstEszJ2B0a, set, activity, refreshNeeded, z23, categoryWithTab, fEszJ2B0a, fEszJ2B0a2, function11, function10, animateSound, function12, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(function115);
                objSgXstV2 = function115;
            } else {
                function10 = function7;
                function11 = function9;
                z23 = z13;
                function12 = function8;
                Function1 function116 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LNd998w.ivfTYNl(aAnYcstEszJ2B0a, set, activity, refreshNeeded, z23, categoryWithTab, fEszJ2B0a, fEszJ2B0a2, function11, function10, animateSound, function12, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(function116);
                objSgXstV2 = function116;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhUYRSwDm6, pGzD6265ELbhX59K6, q5YIoIvfTYNl6, false, null, null, null, false, (Function1) objSgXstV2, sFMiYa2, 0, 248);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function13 = function11;
            function14 = function10;
            function15 = function12;
        } else {
            if (i21 != 0) {
                function4 = null;
            }
            if (i15 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (i17 != 0) {
                function7 = null;
            } else {
                function7 = function5;
            }
            if (i19 != 0) {
                function6 = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1343819221, i12, -1, "net.one97.paytm.passbook.v2.home.ui.cardlist.AccountCardList (AccountCardList.kt:43)");
            }
            listZDWsfFRp = categoryWithTab.zDWsfFRp();
            if (listZDWsfFRp != null) {
                strELbhX59K = "";
            } else {
                strELbhX59K = "";
            }
            String str7 = strELbhX59K;
            net.one97.paytm.passbook.v2.util.AAnYcst.MY3jR mY3jR116 = net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA;
            listELbhX59K = categoryWithTab.eLbhX59K();
            if (listELbhX59K == null) {
                listELbhX59K = CollectionsKt.emptyList();
            }
            aAnYcstEszJ2B0a = mY3jR116.eszJ2B0a(listELbhX59K);
            activity = (Activity) sFMiYaMK94T.gA0EO(androidx.activity.compose.RFQ3AA8.eszJ2B0a());
            androidx.compose.foundation.lazy.PGzD6265 pGzD6265ELbhX59K7 = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
            sFMiYaMK94T.rJCQt16(-711051284);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new LinkedHashSet();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            set = (Set) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_16, sFMiYaMK94T, 0);
            z13 = z12;
            fEszJ2B0a2 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12dp, sFMiYaMK94T, 0);
            float fEszJ2B0a9 = yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_6dp, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR117 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd7 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            function8 = function6;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn7 = n1vNRFSd7.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR118 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a13 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn7, mY3jR118.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp19 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E19 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR117);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR119 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR119.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            function9 = function4;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a13, mY3jR119.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp19, mY3jR119.dUI84());
            function2AXYSYCVY = mY3jR119.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E19, mY3jR119.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt12 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            IvVqPzQ.aXYSYCVY(str7, S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(mY3jR117, fEszJ2B0a, 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/account-section-title"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).wtGiK9b(), sFMiYaMK94T, 0, 0, 65528);
            UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR118.yxejkub(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp110 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR117);
            function0EszJ2B0a2 = mY3jR119.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn7, mY3jR119.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp110, mY3jR119.dUI84());
            function2AXYSYCVY2 = mY3jR119.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E110, mY3jR119.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a14 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd7.oZ7qYn(), mY3jR118.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR117);
            function0EszJ2B0a3 = mY3jR119.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a14, mY3jR119.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp111, mY3jR119.dUI84());
            function2AXYSYCVY3 = mY3jR119.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E111, mY3jR119.osx7Pl0E());
            w7Cnq5IvfTYNl = categoryWithTab.ivfTYNl();
            if (w7Cnq5IvfTYNl != null) {
                strZDWsfFRp = w7Cnq5IvfTYNl.zDWsfFRp();
            } else {
                strZDWsfFRp = null;
            }
            if (strZDWsfFRp != null) {
                z14 = true;
            } else {
                z14 = true;
            }
            z15 = true;
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt12, !z14, null, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(287888799, true, new MY3jR(categoryWithTab, fEszJ2B0a, fEszJ2B0a9), sFMiYaMK94T, 54), sFMiYaMK94T, 1572870, 30);
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhUYRSwDm7 = Db8eU7XV.uYRSwDm(mY3jR117, 0.0f, fEszJ2B0a2, 0.0f, 0.0f, 13, null);
            Q5YIo q5YIoIvfTYNl7 = Db8eU7XV.ivfTYNl(0.0f, 0.0f, fEszJ2B0a, 0.0f, 11, null);
            sFMiYaMK94T.rJCQt16(-1325844029);
            boolean zMTWLV7 = sFMiYaMK94T.mTWLV(aAnYcstEszJ2B0a) | sFMiYaMK94T.aNB31q(set) | sFMiYaMK94T.aNB31q(activity);
            if ((i12 & 896) == 256) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean z21114 = zMTWLV7 | z16;
            if ((57344 & i12) == 16384) {
                z17 = true;
            } else {
                z17 = false;
            }
            boolean z21115 = z21114 | z17;
            if ((i12 & 14) == 4) {
                z18 = true;
            } else {
                z18 = false;
            }
            boolean zOyaOvpOs7 = z21115 | z18 | sFMiYaMK94T.oyaOvpOs(fEszJ2B0a) | sFMiYaMK94T.oyaOvpOs(fEszJ2B0a2);
            if ((i12 & 112) == 32) {
                z19 = true;
            } else {
                z19 = false;
            }
            boolean z21116 = zOyaOvpOs7 | z19;
            if ((458752 & i12) == 131072) {
                z20 = true;
            } else {
                z20 = false;
            }
            boolean z21117 = z21116 | z20;
            if ((i12 & 7168) == 2048) {
                z21 = true;
            } else {
                z21 = false;
            }
            boolean z21118 = z21117 | z21;
            if ((3670016 & i12) != 1048576) {
                z15 = false;
            }
            z22 = z21118 | z15;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z22) {
                function10 = function7;
                function11 = function9;
                z23 = z13;
                function12 = function8;
                Function1 function117 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LNd998w.ivfTYNl(aAnYcstEszJ2B0a, set, activity, refreshNeeded, z23, categoryWithTab, fEszJ2B0a, fEszJ2B0a2, function11, function10, animateSound, function12, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(function117);
                objSgXstV2 = function117;
            } else {
                function10 = function7;
                function11 = function9;
                z23 = z13;
                function12 = function8;
                Function1 function118 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LNd998w.ivfTYNl(aAnYcstEszJ2B0a, set, activity, refreshNeeded, z23, categoryWithTab, fEszJ2B0a, fEszJ2B0a2, function11, function10, animateSound, function12, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(function118);
                objSgXstV2 = function118;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhUYRSwDm7, pGzD6265ELbhX59K7, q5YIoIvfTYNl7, false, null, null, null, false, (Function1) objSgXstV2, sFMiYa2, 0, 248);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function13 = function11;
            function14 = function10;
            function15 = function12;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LNd998w.dUI84(categoryWithTab, function13, refreshNeeded, animateSound, z23, function14, function15, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function4 {
        public final /* synthetic */ Function2 ca3iT;
        public final /* synthetic */ Function2 dNE3s;
        public final /* synthetic */ p658vi.MY3jR fdmP9GD;
        public final /* synthetic */ Activity gmzPK;
        public final /* synthetic */ Function1 i2VlO;
        public final /* synthetic */ net.one97.paytm.passbook.v2.util.AAnYcst njNibPNp;
        public final /* synthetic */ float pz7TsV;
        public final /* synthetic */ Set vo5p9AUA;
        public final /* synthetic */ float vskcqLTQ;
        public final /* synthetic */ boolean xINpNt2d;
        public final /* synthetic */ Function1 zYD7SXW6;
        public final /* synthetic */ Function1 zigsCJW;

        public AAnYcst(net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, Set set, Activity activity, Function1 function1, boolean z10, p658vi.MY3jR mY3jR, float f10, float f11, Function2 function2, Function1 function3, Function1 function4, Function2 function5) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = set;
            this.gmzPK = activity;
            this.zYD7SXW6 = function1;
            this.xINpNt2d = z10;
            this.fdmP9GD = mY3jR;
            this.vskcqLTQ = f10;
            this.pz7TsV = f11;
            this.dNE3s = function2;
            this.i2VlO = function3;
            this.zigsCJW = function4;
            this.ca3iT = function5;
        }

        public static final Unit dUI84(Activity activity, p658vi.RFQ3AA8 rfq3aa8, int i10, Function1 function1, boolean z10) {
            LNd998w.rjljd6i(activity, rfq3aa8.osx7Pl0E().getDeeplink(), rfq3aa8.osx7Pl0E(), DataTraceBuffer.STATUS_EMPTY, i10, function1, z10);
            return Unit.INSTANCE;
        }

        public static final Unit oZ7qYn(Activity activity, p658vi.RFQ3AA8 rfq3aa8, int i10, Function1 function1, boolean z10) {
            LNd998w.rjljd6i(activity, rfq3aa8.osx7Pl0E().getDeeplink(), rfq3aa8.osx7Pl0E(), DataTraceBuffer.STATUS_EMPTY, i10, function1, z10);
            return Unit.INSTANCE;
        }

        public static final Unit rjljd6i(Activity activity, p658vi.RFQ3AA8 rfq3aa8, int i10, Function1 function1, boolean z10) {
            Desc desc;
            Instrument instrumentOsx7Pl0E = rfq3aa8.osx7Pl0E();
            LNd998w.rjljd6i(activity, (instrumentOsx7Pl0E == null || (desc = instrumentOsx7Pl0E.getDesc()) == null) ? null : desc.getDeeplink(), rfq3aa8.osx7Pl0E(), "desc", i10, function1, z10);
            return Unit.INSTANCE;
        }

        public static final Unit zPJpxWz(Activity activity, p658vi.RFQ3AA8 rfq3aa8, int i10, Function1 function1, boolean z10) {
            Instrument instrumentOsx7Pl0E = rfq3aa8.osx7Pl0E();
            LNd998w.rjljd6i(activity, instrumentOsx7Pl0E != null ? instrumentOsx7Pl0E.getDeeplink() : null, rfq3aa8.osx7Pl0E(), DataTraceBuffer.STATUS_EMPTY, i10, function1, z10);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            osx7Pl0E((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        public final void osx7Pl0E(androidx.compose.foundation.lazy.RFQ3AA8 items, final int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            int i12;
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i11 & 6) == 0) {
                i12 = i11 | (sFMiYa.mTWLV(items) ? 4 : 2);
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= sFMiYa.n84TFkA9(i10) ? 32 : 16;
            }
            if ((i12 & 147) == 146 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1934807610, i12, -1, "net.one97.paytm.passbook.v2.home.ui.cardlist.AccountCardList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AccountCardList.kt:92)");
            }
            final p658vi.RFQ3AA8 rfq3aa8 = (p658vi.RFQ3AA8) this.njNibPNp.get(i10);
            Instrument instrumentOsx7Pl0E = rfq3aa8.osx7Pl0E();
            if (Intrinsics.areEqual("7", instrumentOsx7Pl0E != null ? instrumentOsx7Pl0E.getDesignId() : null)) {
                sFMiYa.rJCQt16(1654205291);
                androidx.compose.ui.JQAVH jqavhRjljd6i = Wg91SLQ.rjljd6i(Db8eU7XV.uYRSwDm(androidx.compose.foundation.lazy.RFQ3AA8.zDWsfFRp(items, androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_16, sFMiYa, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, sFMiYa, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_133dp, sFMiYa, 0));
                Instrument instrumentOsx7Pl0E2 = rfq3aa8.osx7Pl0E();
                boolean zContains = this.vo5p9AUA.contains(Integer.valueOf(i10));
                sFMiYa.rJCQt16(-2024829332);
                boolean zANB31q = sFMiYa.aNB31q(this.gmzPK) | sFMiYa.mTWLV(rfq3aa8) | ((i12 & 112) == 32) | sFMiYa.mTWLV(this.zYD7SXW6) | sFMiYa.rtsRj(this.xINpNt2d);
                final Activity activity = this.gmzPK;
                final Function1 function1 = this.zYD7SXW6;
                final boolean z10 = this.xINpNt2d;
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    Object obj = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LNd998w.AAnYcst.dUI84(activity, rfq3aa8, i10, function1, z10);
                        }
                    };
                    sFMiYa.z3luKc(obj);
                    objSgXstV = obj;
                }
                sFMiYa.uYRSwDm();
                net.one97.paytm.passbook.v2.home.ui.card.HicDZW.zPJpxWz(jqavhRjljd6i, instrumentOsx7Pl0E2, zContains, (Function0) objSgXstV, "carousel view", false, sFMiYa, 24576, 32);
                sFMiYa.uYRSwDm();
            } else {
                Instrument instrumentOsx7Pl0E3 = rfq3aa8.osx7Pl0E();
                if (Intrinsics.areEqual("4", instrumentOsx7Pl0E3 != null ? instrumentOsx7Pl0E3.getDesignId() : null)) {
                    sFMiYa.rJCQt16(1655483545);
                    sFMiYa.rJCQt16(-2024806332);
                    boolean zANB31q2 = sFMiYa.aNB31q(this.gmzPK) | sFMiYa.mTWLV(rfq3aa8) | ((i12 & 112) == 32) | sFMiYa.mTWLV(this.zYD7SXW6) | sFMiYa.rtsRj(this.xINpNt2d);
                    final Activity activity2 = this.gmzPK;
                    final Function1 function2 = this.zYD7SXW6;
                    final boolean z11 = this.xINpNt2d;
                    Object objSgXstV2 = sFMiYa.sgXstV();
                    if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        Object obj2 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.XbU7b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LNd998w.AAnYcst.oZ7qYn(activity2, rfq3aa8, i10, function2, z11);
                            }
                        };
                        sFMiYa.z3luKc(obj2);
                        objSgXstV2 = obj2;
                    }
                    Function0 function0 = (Function0) objSgXstV2;
                    sFMiYa.uYRSwDm();
                    p658vi.W7Cnq5 w7Cnq5IvfTYNl = this.fdmP9GD.ivfTYNl();
                    String strZDWsfFRp = w7Cnq5IvfTYNl != null ? w7Cnq5IvfTYNl.zDWsfFRp() : null;
                    net.one97.paytm.passbook.v2.home.ui.card.U080F.osx7Pl0E(null, rfq3aa8.osx7Pl0E(), this.vo5p9AUA.contains(Integer.valueOf(i10)), !(strZDWsfFRp == null || strZDWsfFRp.length() == 0), function0, sFMiYa, 0, 1);
                    sFMiYa.uYRSwDm();
                } else {
                    sFMiYa.rJCQt16(1656535437);
                    androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, i10 == 0 ? this.vskcqLTQ : this.pz7TsV, 0.0f, 0.0f, 0.0f, 14, null);
                    p658vi.W7Cnq5 w7Cnq5IvfTYNl2 = this.fdmP9GD.ivfTYNl();
                    String strZDWsfFRp2 = w7Cnq5IvfTYNl2 != null ? w7Cnq5IvfTYNl2.zDWsfFRp() : null;
                    boolean z12 = !(strZDWsfFRp2 == null || strZDWsfFRp2.length() == 0);
                    sFMiYa.rJCQt16(-2024765462);
                    int i13 = i12 & 112;
                    boolean zANB31q3 = sFMiYa.aNB31q(this.gmzPK) | sFMiYa.mTWLV(rfq3aa8) | (i13 == 32) | sFMiYa.mTWLV(this.zYD7SXW6) | sFMiYa.rtsRj(this.xINpNt2d);
                    final Activity activity3 = this.gmzPK;
                    final Function1 function3 = this.zYD7SXW6;
                    final boolean z13 = this.xINpNt2d;
                    Object objSgXstV3 = sFMiYa.sgXstV();
                    if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        Object obj3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.W7Cnq5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LNd998w.AAnYcst.rjljd6i(activity3, rfq3aa8, i10, function3, z13);
                            }
                        };
                        sFMiYa.z3luKc(obj3);
                        objSgXstV3 = obj3;
                    }
                    Function0 function4 = (Function0) objSgXstV3;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-2024749723);
                    boolean zANB31q4 = sFMiYa.aNB31q(this.gmzPK) | sFMiYa.mTWLV(rfq3aa8) | (i13 == 32) | sFMiYa.mTWLV(this.zYD7SXW6) | sFMiYa.rtsRj(this.xINpNt2d);
                    final Activity activity4 = this.gmzPK;
                    final Function1 function5 = this.zYD7SXW6;
                    final boolean z14 = this.xINpNt2d;
                    Object objSgXstV4 = sFMiYa.sgXstV();
                    if (zANB31q4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        Object obj4 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.GU39Hcg
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LNd998w.AAnYcst.zPJpxWz(activity4, rfq3aa8, i10, function5, z14);
                            }
                        };
                        sFMiYa.z3luKc(obj4);
                        objSgXstV4 = obj4;
                    }
                    Function0 function6 = (Function0) objSgXstV4;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-2024734133);
                    boolean zANB31q5 = sFMiYa.aNB31q(this.gmzPK) | sFMiYa.mTWLV(rfq3aa8) | (i13 == 32) | sFMiYa.mTWLV(this.zYD7SXW6) | sFMiYa.rtsRj(this.xINpNt2d);
                    final Activity activity5 = this.gmzPK;
                    final Function1 function7 = this.zYD7SXW6;
                    final boolean z15 = this.xINpNt2d;
                    Object objSgXstV5 = sFMiYa.sgXstV();
                    if (zANB31q5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        Object obj5 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.cardlist.HicDZW
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LNd998w.AAnYcst.qLLw0g(activity5, rfq3aa8, i10, function7, z15);
                            }
                        };
                        sFMiYa.z3luKc(obj5);
                        objSgXstV5 = obj5;
                    }
                    Function0 function8 = (Function0) objSgXstV5;
                    sFMiYa.uYRSwDm();
                    net.one97.paytm.passbook.v2.home.ui.card.H8UuVVi.rjljd6i(jqavhUYRSwDm, i10, rfq3aa8, this.vo5p9AUA.contains(Integer.valueOf(i10)), rfq3aa8.oZ7qYn(), rfq3aa8.rjljd6i(), rfq3aa8.ivfTYNl(), z12, rfq3aa8.zDWsfFRp() != null ? net.one97.paytm.passbook.v2.util.AAnYcst.vo5p9AUA.eszJ2B0a(rfq3aa8.zDWsfFRp()) : null, function4, function6, function8, this.dNE3s, this.i2VlO, this.zigsCJW, this.ca3iT, sFMiYa, i13, 0, 0);
                    sFMiYa.uYRSwDm();
                }
            }
            this.vo5p9AUA.add(Integer.valueOf(i10));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        public static final Unit qLLw0g(Activity activity, p658vi.RFQ3AA8 rfq3aa8, int i10, Function1 function1, boolean z10) {
            String deeplink;
            Info info;
            Instrument instrumentOsx7Pl0E = rfq3aa8.osx7Pl0E();
            if (instrumentOsx7Pl0E != null && (info = instrumentOsx7Pl0E.getInfo()) != null) {
                deeplink = info.getDeeplink();
            } else {
                deeplink = null;
            }
            LNd998w.rjljd6i(activity, deeplink, rfq3aa8.osx7Pl0E(), YiyAhAFssd.TwmM, i10, function1, z10);
            return Unit.INSTANCE;
        }
    }
}
