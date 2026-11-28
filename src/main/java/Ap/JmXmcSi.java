package Ap;

import android.content.Context;
import android.graphics.Color;
import androidx.compose.animation.core.O0DWnU;
import androidx.compose.animation.core.QChIE25g;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VX4rr;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.IvVqPzQ;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CuakH3s9;
import androidx.compose.ui.platform.S9Hj6Bxi;
import androidx.compose.ui.text.EY5bX;
import androidx.compose.ui.text.QLaNltKD;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.font.RNKsLmd;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.SFJsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class JmXmcSi {
    public static final long bsO5Vo;
    public static final long c1pvtY;
    public static final float eLbhX59K;
    public static final float ivfTYNl;
    public static final r11p5ikb.W7Cnq5 jAM6dcNA;
    public static final long mTWLV;
    public static final long n84TFkA9;
    public static final float oyaOvpOs;
    public static final float q1ORKN;
    public static final float qLLw0g;
    public static final long rJCQt16;
    public static final float rjljd6i;
    public static final r11p5ikb.W7Cnq5 rtsRj;
    public static final long sMxPLer;
    public static final float uTIfLNK0;
    public static final float uYRSwDm;
    public static final long yxejkub;
    public static final float zDWsfFRp;
    public static final float zPJpxWz;
    public static final r11p5ikb.W7Cnq5 eszJ2B0a = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(24));
    public static final float aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(120);
    public static final float osx7Pl0E = fxz8mb.GU39Hcg.qLLw0g(4);
    public static final r11p5ikb.W7Cnq5 dUI84 = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(40));
    public static final float oZ7qYn = fxz8mb.GU39Hcg.qLLw0g(78);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ long bBHqyf;
        public final /* synthetic */ Function0 cOkM2;
        public final /* synthetic */ long ca3iT;
        public final /* synthetic */ String dNE3s;
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ long gmzPK;
        public final /* synthetic */ fxz8mb.LNd998w i2VlO;
        public final /* synthetic */ float njNibPNp;
        public final /* synthetic */ long pz7TsV;
        public final /* synthetic */ FjjWA4N sRtu3PUY;
        public final /* synthetic */ long vo5p9AUA;
        public final /* synthetic */ long vskcqLTQ;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ long xnFvJEz;
        public final /* synthetic */ long zYD7SXW6;
        public final /* synthetic */ String zigsCJW;

        public MY3jR(float f10, long j10, long j11, long j12, String str, String str2, long j13, long j14, String str3, fxz8mb.LNd998w lNd998w, String str4, long j15, long j16, long j17, Function0 function0, FjjWA4N fjjWA4N) {
            this.njNibPNp = f10;
            this.vo5p9AUA = j10;
            this.gmzPK = j11;
            this.zYD7SXW6 = j12;
            this.xINpNt2d = str;
            this.fdmP9GD = str2;
            this.vskcqLTQ = j13;
            this.pz7TsV = j14;
            this.dNE3s = str3;
            this.i2VlO = lNd998w;
            this.zigsCJW = str4;
            this.ca3iT = j15;
            this.bBHqyf = j16;
            this.xnFvJEz = j17;
            this.cOkM2 = function0;
            this.sRtu3PUY = fjjWA4N;
        }

        public static final Unit ivfTYNl(fxz8mb.LNd998w lNd998w, float f10, FjjWA4N fjjWA4N, QLaNltKD result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.uYRSwDm() <= 0) {
                return Unit.INSTANCE;
            }
            JmXmcSi.fk0tr(fjjWA4N, fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) RangesKt.coerceAtLeast((fxz8mb.GU39Hcg) RangesKt.coerceAtMost(fxz8mb.GU39Hcg.oZ7qYn(lNd998w.u4hrVG5i(result.oyaOvpOs(0) - result.rtsRj(0))), fxz8mb.GU39Hcg.oZ7qYn(f10)), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(80)))).rJCQt16() * 0.8f));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit zDWsfFRp(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.oyaOvpOs(semantics);
            return Unit.INSTANCE;
        }

        public final void eLbhX59K(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            long j10;
            FjjWA4N fjjWA4N;
            String str;
            int i12;
            long j11;
            float f10;
            androidx.compose.ui.JQAVH.MY3jR mY3jR;
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa2.mTWLV(BoxWithConstraints) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa2.aXYSYCVY()) {
                sFMiYa2.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-545728567, i11, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.InProgressLayout.<anonymous> (GmvStreakCard.kt:462)");
            }
            final float fRJCQt16 = ((fxz8mb.GU39Hcg) RangesKt.coerceAtLeast(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() - JmXmcSi.oqgjooY())), fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(80)))).rJCQt16();
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, 1, null);
            float f11 = this.njNibPNp;
            long j12 = this.vo5p9AUA;
            long j13 = this.gmzPK;
            long j14 = this.zYD7SXW6;
            String str2 = this.xINpNt2d;
            String str3 = this.fdmP9GD;
            long j15 = this.vskcqLTQ;
            long j16 = this.pz7TsV;
            String str4 = this.dNE3s;
            long j17 = j16;
            final fxz8mb.LNd998w lNd998w = this.i2VlO;
            String str5 = this.zigsCJW;
            long j18 = this.ca3iT;
            long j19 = this.bBHqyf;
            long j20 = this.xnFvJEz;
            Function0 function0 = this.cOkM2;
            final FjjWA4N fjjWA4N2 = this.sRtu3PUY;
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR3.qLLw0g(), sFMiYa2, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
            Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR3.q1ORKN(), sFMiYa2, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhOZ7qYn);
            Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            if (StringsKt.isBlank(str4)) {
                j10 = j14;
                fjjWA4N = fjjWA4N2;
                str = str2;
                i12 = 0;
                j11 = j15;
                f10 = f11;
                sFMiYa2.rJCQt16(-600783143);
                mY3jR = mY3jR2;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null), sFMiYa2, 0);
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(-601814730);
                RNKsLmd rNKsLmdZDWsfFRp = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp();
                androidx.compose.ui.text.font.ZKBAd zKBAdAXYSYCVY = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY();
                long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                long jRjljd6i2 = fxz8mb.XR9Xco.rjljd6i(20);
                int iAXYSYCVY = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
                j10 = j14;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null), "gmv_streak_name");
                sFMiYa2.rJCQt16(-1681949808);
                Object objSgXstV = sFMiYa2.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR5 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR5.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: Ap.O5Z56VT6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.MY3jR.zDWsfFRp((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a, false, (Function1) objSgXstV, 1, null);
                sFMiYa2.rJCQt16(-1681969118);
                boolean zMTWLV = sFMiYa2.mTWLV(lNd998w) | sFMiYa2.oyaOvpOs(fRJCQt16);
                Object objSgXstV2 = sFMiYa2.sgXstV();
                if (zMTWLV || objSgXstV2 == mY3jR5.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: Ap.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.MY3jR.ivfTYNl(lNd998w, fRJCQt16, fjjWA4N2, (QLaNltKD) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.uYRSwDm();
                fjjWA4N = fjjWA4N2;
                str = str2;
                f10 = f11;
                i12 = 0;
                j11 = j15;
                IvVqPzQ.aXYSYCVY(str4, jqavhZDWsfFRp2, j17, jRjljd6i, null, zKBAdAXYSYCVY, rNKsLmdZDWsfFRp, 0L, null, null, jRjljd6i2, iAXYSYCVY, false, 2, 0, (Function1) objSgXstV2, null, sFMiYa2, 199680, 3126, 86928);
                j17 = j17;
                sFMiYa2 = sFMiYa2;
                sFMiYa2.uYRSwDm();
                mY3jR = mY3jR2;
            }
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYa2, 6);
            JmXmcSi.aNB31q(str5, j18, j19, j20, function0, sFMiYa2, 0);
            sFMiYa2.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.qLLw0g(androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, mY3jR, 1.0f, false, 2, null), JmXmcSi.osx7Pl0E, 0.0f, 2, null), sFMiYa2, i12);
            JmXmcSi.c1pvtY(JmXmcSi.gA0EO(fjjWA4N), f10, j12, j13, j10, str, str3, j11, j17, sFMiYa2, 3072, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eLbhX59K((androidx.compose.foundation.layout.SFMiYa) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        float f10 = 16;
        eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(f10);
        float f11 = 12;
        zDWsfFRp = fxz8mb.GU39Hcg.qLLw0g(f11);
        ivfTYNl = fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(f10) * 0.7f);
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(39);
        rjljd6i = fQLLw0g;
        float f12 = 8;
        zPJpxWz = fxz8mb.GU39Hcg.qLLw0g(f12);
        qLLw0g = fxz8mb.GU39Hcg.qLLw0g(6);
        float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f11);
        q1ORKN = fQLLw0g2;
        uTIfLNK0 = fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fQLLw0g - fQLLw0g2) / 2);
        uYRSwDm = fxz8mb.GU39Hcg.qLLw0g(f12);
        yxejkub = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4282231388L);
        mTWLV = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4279990853L);
        rJCQt16 = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293454056L);
        jAM6dcNA = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(100));
        rtsRj = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12));
        oyaOvpOs = fxz8mb.GU39Hcg.qLLw0g(72);
        n84TFkA9 = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4294309365L);
        bsO5Vo = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293454056L);
        sMxPLer = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4281019179L);
        c1pvtY = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4282006074L);
    }

    public static final void aNB31q(final String str, final long j10, final long j11, final long j12, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        long j13;
        Function0 function1;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(602386188);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            j13 = j12;
            i11 |= sFMiYaMK94T.bsO5Vo(j13) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        } else {
            j13 = j12;
        }
        if ((i10 & 24576) == 0) {
            function1 = function0;
            i11 |= sFMiYaMK94T.aNB31q(function1) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            function1 = function0;
        }
        if ((i11 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(602386188, i11, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.TonalCta (GmvStreakCard.kt:599)");
            }
            if (StringsKt.isBlank(str)) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final long j14 = j13;
                    final Function0 function2 = function1;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ap.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JmXmcSi.fIz14cTt(str, j10, j11, j14, function2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            androidx.compose.ui.JQAVH jqavhRjljd6i = Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(32));
            r11p5ikb.W7Cnq5 w7Cnq5 = dUI84;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(Db8eU7XV.q1ORKN(androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavhRjljd6i, w7Cnq5), j10, null, 2, null), fxz8mb.GU39Hcg.qLLw0g(1), j11, w7Cnq5), false, null, null, function0, 7, null), fxz8mb.GU39Hcg.qLLw0g(12), 0.0f, 2, null), "gmv_streak_cta");
            sFMiYaMK94T.rJCQt16(-1991038854);
            int i12 = i11 & 14;
            boolean z10 = i12 == 4;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: Ap.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.sVizei(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a, false, (Function1) objSgXstV, 1, null);
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYa2 = sFMiYaMK94T;
            IvVqPzQ.aXYSYCVY(str, null, j12, fxz8mb.XR9Xco.rjljd6i(12), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), 0L, null, null, fxz8mb.XR9Xco.rjljd6i(16), 0, false, 1, 0, null, null, sFMiYa2, i12 | 199680 | ((i11 >> 3) & 896), 3078, 121746);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo2 = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: Ap.N1vNRFSd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.m7KrVcu(str, j10, j11, j12, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final ANa7XE akPTh9t(String str) {
        if (str != null && !StringsKt.isBlank(str)) {
            String string = StringsKt.trim((CharSequence) str).toString();
            if (!StringsKt.startsWith$default(string, "#", false, 2, (Object) null)) {
                return null;
            }
            if (string.length() != 7 && string.length() != 9) {
                return null;
            }
            try {
                return ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(((long) Color.parseColor(string)) & 4294967295L));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static final Float baBvqf(MatchResult it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return StringsKt.toFloatOrNull(it2.getValue());
    }

    public static final Unit bsO5Vo(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0141 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0143  */
    /* JADX WARN: Code duplicated, block: B:107:0x0146  */
    /* JADX WARN: Code duplicated, block: B:109:0x0149  */
    /* JADX WARN: Code duplicated, block: B:110:0x0152  */
    /* JADX WARN: Code duplicated, block: B:112:0x0156  */
    /* JADX WARN: Code duplicated, block: B:115:0x0162  */
    /* JADX WARN: Code duplicated, block: B:118:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:127:0x01df  */
    /* JADX WARN: Code duplicated, block: B:130:0x0224  */
    /* JADX WARN: Code duplicated, block: B:133:0x0230  */
    /* JADX WARN: Code duplicated, block: B:134:0x0234  */
    /* JADX WARN: Code duplicated, block: B:137:0x0253  */
    /* JADX WARN: Code duplicated, block: B:139:0x0261  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:145:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:146:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:149:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:151:0x0305  */
    /* JADX WARN: Code duplicated, block: B:154:0x0324  */
    /* JADX WARN: Code duplicated, block: B:157:0x0385  */
    /* JADX WARN: Code duplicated, block: B:160:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:161:0x0453  */
    /* JADX WARN: Code duplicated, block: B:164:0x0463  */
    /* JADX WARN: Code duplicated, block: B:168:0x0470  */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:60:0x00af  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00df  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x0108  */
    /* JADX WARN: Code duplicated, block: B:91:0x010c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0116  */
    /* JADX WARN: Code duplicated, block: B:94:0x0119  */
    /* JADX WARN: Code duplicated, block: B:97:0x0120  */
    public static final void c1pvtY(final float f10, final float f11, final long j10, final long j11, final long j12, final String str, String str2, long j13, long j14, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        String str3;
        int i19;
        int i20;
        int i21;
        int i22;
        long jOsx7Pl0E;
        int i23;
        int i24;
        String str4;
        long jOsx7Pl0E2;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2;
        int i25;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        float f12;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        androidx.compose.foundation.layout.Bv3FS bv3FS;
        r11p5ikb.W7Cnq5 w7Cnq5;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final String str5;
        final long j15;
        final long j16;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1665548339);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.oyaOvpOs(f10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((2 & i11) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.oyaOvpOs(f11) ? 32 : 16;
        }
        if ((i11 & 4) == 0) {
            if ((i10 & 384) == 0) {
                i12 |= sFMiYaMK94T.bsO5Vo(j10) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 3072) == 0) {
                    i13 = 16;
                    if (sFMiYaMK94T.bsO5Vo(j11)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                if ((i13 & i11) != 0) {
                    i15 = i12 | 24576;
                } else {
                    i15 = i12;
                    if ((i10 & 24576) == 0) {
                        if (sFMiYaMK94T.bsO5Vo(j12)) {
                            i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i16 = 8192;
                        }
                        i15 |= i16;
                    }
                }
                if ((i11 & 32) != 0) {
                    i15 |= 196608;
                } else if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.mTWLV(str)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i15 |= i17;
                }
                i18 = i11 & 64;
                if (i18 != 0) {
                    i15 |= 1572864;
                    str3 = str2;
                } else {
                    str3 = str2;
                    if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(str3)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i15 |= i19;
                    }
                }
                i20 = 128 & i11;
                if (i20 != 0) {
                    i15 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.bsO5Vo(j13)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i15 |= i21;
                }
                i22 = 256 & i11;
                if (i22 != 0) {
                    i20 = i20;
                    i23 = i15 | 100663296;
                    jOsx7Pl0E = j14;
                } else {
                    if ((i10 & 100663296) == 0) {
                        jOsx7Pl0E = j14;
                        if (sFMiYaMK94T.bsO5Vo(jOsx7Pl0E)) {
                            i24 = 67108864;
                        } else {
                            i24 = 33554432;
                        }
                        i15 |= i24;
                    } else {
                        jOsx7Pl0E = j14;
                    }
                    i23 = i15;
                }
                if ((i23 & 38347923) == 38347922 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i18 != 0) {
                        str4 = "";
                    } else {
                        str4 = str3;
                    }
                    if (i20 != 0) {
                        jOsx7Pl0E2 = ANa7XE.aXYSYCVY.osx7Pl0E();
                    } else {
                        jOsx7Pl0E2 = j13;
                    }
                    if (i22 != 0) {
                        jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1665548339, i23, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.GmvStreakProgressBar (GmvStreakCard.kt:532)");
                    }
                    mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhSMxPLer = Wg91SLQ.sMxPLer(mY3jR, htsFy(f10));
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                    mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    i25 = i23;
                    UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhSMxPLer);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                    f12 = rjljd6i;
                    androidx.compose.ui.JQAVH jqavhRjljd6i = Wg91SLQ.rjljd6i(jqavhOZ7qYn, f12);
                    UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i);
                    function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                    bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhRjljd6i2 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(bv3FS.dUI84(mY3jR, mY3jR2.oZ7qYn()), f10), q1ORKN);
                    w7Cnq5 = jAM6dcNA;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavhRjljd6i2, w7Cnq5), j10, null, 2, null), "gmv_streak_progress");
                    UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                    function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                    function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                    sFMiYaMK94T.rJCQt16(-568783250);
                    if (f11 > 0.0f) {
                        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.dUI84(Wg91SLQ.zDWsfFRp(mY3jR, 0.0f, 1, null), RangesKt.coerceIn(f11, 0.0f, 1.0f)), w7Cnq5), androidx.compose.ui.graphics.BcXKTU.MY3jR.eLbhX59K(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(j11), ANa7XE.rjljd6i(j12)}), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.rJCQt16(2064582926);
                    if (!StringsKt.isBlank(str)) {
                        f4bPf(str, Wg91SLQ.oyaOvpOs(bv3FS.dUI84(mY3jR, mY3jR2.osx7Pl0E()), oZ7qYn, f12), sFMiYaMK94T, (i25 >> 15) & 14, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.rJCQt16(-231134504);
                    if (StringsKt.isBlank(str4)) {
                        sFMiYa2 = sFMiYaMK94T;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        IvVqPzQ.eLbhX59K(gbFHS2(str4, ANa7XE.uTIfLNK0(jOsx7Pl0E2, 0.7f, 0.0f, 0.0f, 0.0f, 14, null), jOsx7Pl0E), S9Hj6Bxi.eszJ2B0a(VX4rr.eLbhX59K(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(uYRSwDm - uTIfLNK0), 1, null), "gmv_streak_subtitle"), 0L, 0L, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, new ZTkvew3(0L, fxz8mb.XR9Xco.rjljd6i(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.rjljd6i(18), null, new androidx.compose.ui.text.GMtmhHQ(true), null, 0, 0, null, 16121853, null), sFMiYa2, 48, 3120, 120764);
                    }
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str5 = str4;
                    j15 = jOsx7Pl0E2;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    sFMiYa2 = sFMiYaMK94T;
                    str5 = str3;
                    j15 = j13;
                }
                j16 = jOsx7Pl0E;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ap.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JmXmcSi.eImdmIyv(f10, f11, j10, j11, j12, str, str5, j15, j16, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            i13 = 16;
            if ((i13 & i11) != 0) {
                i15 = i12 | 24576;
            } else {
                i15 = i12;
                if ((i10 & 24576) == 0) {
                    if (sFMiYaMK94T.bsO5Vo(j12)) {
                        i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i16 = 8192;
                    }
                    i15 |= i16;
                }
            }
            if ((i11 & 32) != 0) {
                i15 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.mTWLV(str)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i15 |= i17;
            }
            i18 = i11 & 64;
            if (i18 != 0) {
                i15 |= 1572864;
                str3 = str2;
            } else {
                str3 = str2;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(str3)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i15 |= i19;
                }
            }
            i20 = 128 & i11;
            if (i20 != 0) {
                i15 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.bsO5Vo(j13)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i15 |= i21;
            }
            i22 = 256 & i11;
            if (i22 != 0) {
                i20 = i20;
                i23 = i15 | 100663296;
                jOsx7Pl0E = j14;
            } else {
                if ((i10 & 100663296) == 0) {
                    jOsx7Pl0E = j14;
                    if (sFMiYaMK94T.bsO5Vo(jOsx7Pl0E)) {
                        i24 = 67108864;
                    } else {
                        i24 = 33554432;
                    }
                    i15 |= i24;
                } else {
                    jOsx7Pl0E = j14;
                }
                i23 = i15;
            }
            if ((i23 & 38347923) == 38347922) {
                if (i18 != 0) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                if (i20 != 0) {
                    jOsx7Pl0E2 = ANa7XE.aXYSYCVY.osx7Pl0E();
                } else {
                    jOsx7Pl0E2 = j13;
                }
                if (i22 != 0) {
                    jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1665548339, i23, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.GmvStreakProgressBar (GmvStreakCard.kt:532)");
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhSMxPLer2 = Wg91SLQ.sMxPLer(mY3jR, htsFy(f10));
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                i25 = i23;
                UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhSMxPLer2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR4.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR4.dUI84());
                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                f12 = rjljd6i;
                androidx.compose.ui.JQAVH jqavhRjljd6i3 = Wg91SLQ.rjljd6i(jqavhOZ7qYn2, f12);
                UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i3);
                function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn3, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp5, mY3jR4.dUI84());
                function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E5, mY3jR4.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhRjljd6i4 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(bv3FS.dUI84(mY3jR, mY3jR2.oZ7qYn()), f10), q1ORKN);
                w7Cnq5 = jAM6dcNA;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavhRjljd6i4, w7Cnq5), j10, null, 2, null), "gmv_streak_progress");
                UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn4, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp6, mY3jR4.dUI84());
                function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E6, mY3jR4.osx7Pl0E());
                sFMiYaMK94T.rJCQt16(-568783250);
                if (f11 > 0.0f) {
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.dUI84(Wg91SLQ.zDWsfFRp(mY3jR, 0.0f, 1, null), RangesKt.coerceIn(f11, 0.0f, 1.0f)), w7Cnq5), androidx.compose.ui.graphics.BcXKTU.MY3jR.eLbhX59K(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(j11), ANa7XE.rjljd6i(j12)}), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(2064582926);
                if (!StringsKt.isBlank(str)) {
                    f4bPf(str, Wg91SLQ.oyaOvpOs(bv3FS.dUI84(mY3jR, mY3jR2.osx7Pl0E()), oZ7qYn, f12), sFMiYaMK94T, (i25 >> 15) & 14, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(-231134504);
                if (StringsKt.isBlank(str4)) {
                    sFMiYa2 = sFMiYaMK94T;
                    IvVqPzQ.eLbhX59K(gbFHS2(str4, ANa7XE.uTIfLNK0(jOsx7Pl0E2, 0.7f, 0.0f, 0.0f, 0.0f, 14, null), jOsx7Pl0E), S9Hj6Bxi.eszJ2B0a(VX4rr.eLbhX59K(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(uYRSwDm - uTIfLNK0), 1, null), "gmv_streak_subtitle"), 0L, 0L, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, new ZTkvew3(0L, fxz8mb.XR9Xco.rjljd6i(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.rjljd6i(18), null, new androidx.compose.ui.text.GMtmhHQ(true), null, 0, 0, null, 16121853, null), sFMiYa2, 48, 3120, 120764);
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str5 = str4;
                j15 = jOsx7Pl0E2;
            } else {
                if (i18 != 0) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                if (i20 != 0) {
                    jOsx7Pl0E2 = ANa7XE.aXYSYCVY.osx7Pl0E();
                } else {
                    jOsx7Pl0E2 = j13;
                }
                if (i22 != 0) {
                    jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1665548339, i23, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.GmvStreakProgressBar (GmvStreakCard.kt:532)");
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhSMxPLer3 = Wg91SLQ.sMxPLer(mY3jR, htsFy(f10));
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                i25 = i23;
                UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhSMxPLer3);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR5.dUI84());
                function2AXYSYCVY = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR5.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                f12 = rjljd6i;
                androidx.compose.ui.JQAVH jqavhRjljd6i5 = Wg91SLQ.rjljd6i(jqavhOZ7qYn3, f12);
                UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i5);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn5, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR5.dUI84());
                function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR5.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhRjljd6i6 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(bv3FS.dUI84(mY3jR, mY3jR2.oZ7qYn()), f10), q1ORKN);
                w7Cnq5 = jAM6dcNA;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavhRjljd6i6, w7Cnq5), j10, null, 2, null), "gmv_streak_progress");
                UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn6, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp9, mY3jR5.dUI84());
                function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E9, mY3jR5.osx7Pl0E());
                sFMiYaMK94T.rJCQt16(-568783250);
                if (f11 > 0.0f) {
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.dUI84(Wg91SLQ.zDWsfFRp(mY3jR, 0.0f, 1, null), RangesKt.coerceIn(f11, 0.0f, 1.0f)), w7Cnq5), androidx.compose.ui.graphics.BcXKTU.MY3jR.eLbhX59K(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(j11), ANa7XE.rjljd6i(j12)}), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(2064582926);
                if (!StringsKt.isBlank(str)) {
                    f4bPf(str, Wg91SLQ.oyaOvpOs(bv3FS.dUI84(mY3jR, mY3jR2.osx7Pl0E()), oZ7qYn, f12), sFMiYaMK94T, (i25 >> 15) & 14, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(-231134504);
                if (StringsKt.isBlank(str4)) {
                    sFMiYa2 = sFMiYaMK94T;
                    IvVqPzQ.eLbhX59K(gbFHS2(str4, ANa7XE.uTIfLNK0(jOsx7Pl0E2, 0.7f, 0.0f, 0.0f, 0.0f, 14, null), jOsx7Pl0E), S9Hj6Bxi.eszJ2B0a(VX4rr.eLbhX59K(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(uYRSwDm - uTIfLNK0), 1, null), "gmv_streak_subtitle"), 0L, 0L, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, new ZTkvew3(0L, fxz8mb.XR9Xco.rjljd6i(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.rjljd6i(18), null, new androidx.compose.ui.text.GMtmhHQ(true), null, 0, 0, null, 16121853, null), sFMiYa2, 48, 3120, 120764);
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str5 = str4;
                j15 = jOsx7Pl0E2;
            }
            j16 = jOsx7Pl0E;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ap.HicDZW
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JmXmcSi.eImdmIyv(f10, f11, j10, j11, j12, str, str5, j15, j16, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        if ((i11 & 8) != 0) {
            if ((i10 & 3072) == 0) {
                i13 = 16;
                if (sFMiYaMK94T.bsO5Vo(j11)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i13 & i11) != 0) {
                i15 = i12 | 24576;
            } else {
                i15 = i12;
                if ((i10 & 24576) == 0) {
                    if (sFMiYaMK94T.bsO5Vo(j12)) {
                        i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i16 = 8192;
                    }
                    i15 |= i16;
                }
            }
            if ((i11 & 32) != 0) {
                i15 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.mTWLV(str)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i15 |= i17;
            }
            i18 = i11 & 64;
            if (i18 != 0) {
                i15 |= 1572864;
                str3 = str2;
            } else {
                str3 = str2;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(str3)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i15 |= i19;
                }
            }
            i20 = 128 & i11;
            if (i20 != 0) {
                i15 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.bsO5Vo(j13)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i15 |= i21;
            }
            i22 = 256 & i11;
            if (i22 != 0) {
                i20 = i20;
                i23 = i15 | 100663296;
                jOsx7Pl0E = j14;
            } else {
                if ((i10 & 100663296) == 0) {
                    jOsx7Pl0E = j14;
                    if (sFMiYaMK94T.bsO5Vo(jOsx7Pl0E)) {
                        i24 = 67108864;
                    } else {
                        i24 = 33554432;
                    }
                    i15 |= i24;
                } else {
                    jOsx7Pl0E = j14;
                }
                i23 = i15;
            }
            if ((i23 & 38347923) == 38347922) {
                if (i18 != 0) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                if (i20 != 0) {
                    jOsx7Pl0E2 = ANa7XE.aXYSYCVY.osx7Pl0E();
                } else {
                    jOsx7Pl0E2 = j13;
                }
                if (i22 != 0) {
                    jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1665548339, i23, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.GmvStreakProgressBar (GmvStreakCard.kt:532)");
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhSMxPLer4 = Wg91SLQ.sMxPLer(mY3jR, htsFy(f10));
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn4 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                i25 = i23;
                UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn4, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhSMxPLer4);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR6.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR6.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR6.dUI84());
                function2AXYSYCVY = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E10, mY3jR6.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn4 = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                f12 = rjljd6i;
                androidx.compose.ui.JQAVH jqavhRjljd6i7 = Wg91SLQ.rjljd6i(jqavhOZ7qYn4, f12);
                UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i7);
                function0EszJ2B0a2 = mY3jR6.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn7, mY3jR6.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11, mY3jR6.dUI84());
                function2AXYSYCVY2 = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11, mY3jR6.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhRjljd6i8 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(bv3FS.dUI84(mY3jR, mY3jR2.oZ7qYn()), f10), q1ORKN);
                w7Cnq5 = jAM6dcNA;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavhRjljd6i8, w7Cnq5), j10, null, 2, null), "gmv_streak_progress");
                UvR31Td uvR31TdOZ7qYn8 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
                function0EszJ2B0a3 = mY3jR6.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn8, mY3jR6.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp12, mY3jR6.dUI84());
                function2AXYSYCVY3 = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E12, mY3jR6.osx7Pl0E());
                sFMiYaMK94T.rJCQt16(-568783250);
                if (f11 > 0.0f) {
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.dUI84(Wg91SLQ.zDWsfFRp(mY3jR, 0.0f, 1, null), RangesKt.coerceIn(f11, 0.0f, 1.0f)), w7Cnq5), androidx.compose.ui.graphics.BcXKTU.MY3jR.eLbhX59K(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(j11), ANa7XE.rjljd6i(j12)}), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(2064582926);
                if (!StringsKt.isBlank(str)) {
                    f4bPf(str, Wg91SLQ.oyaOvpOs(bv3FS.dUI84(mY3jR, mY3jR2.osx7Pl0E()), oZ7qYn, f12), sFMiYaMK94T, (i25 >> 15) & 14, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(-231134504);
                if (StringsKt.isBlank(str4)) {
                    sFMiYa2 = sFMiYaMK94T;
                    IvVqPzQ.eLbhX59K(gbFHS2(str4, ANa7XE.uTIfLNK0(jOsx7Pl0E2, 0.7f, 0.0f, 0.0f, 0.0f, 14, null), jOsx7Pl0E), S9Hj6Bxi.eszJ2B0a(VX4rr.eLbhX59K(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(uYRSwDm - uTIfLNK0), 1, null), "gmv_streak_subtitle"), 0L, 0L, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, new ZTkvew3(0L, fxz8mb.XR9Xco.rjljd6i(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.rjljd6i(18), null, new androidx.compose.ui.text.GMtmhHQ(true), null, 0, 0, null, 16121853, null), sFMiYa2, 48, 3120, 120764);
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str5 = str4;
                j15 = jOsx7Pl0E2;
            } else {
                if (i18 != 0) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                if (i20 != 0) {
                    jOsx7Pl0E2 = ANa7XE.aXYSYCVY.osx7Pl0E();
                } else {
                    jOsx7Pl0E2 = j13;
                }
                if (i22 != 0) {
                    jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1665548339, i23, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.GmvStreakProgressBar (GmvStreakCard.kt:532)");
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhSMxPLer5 = Wg91SLQ.sMxPLer(mY3jR, htsFy(f10));
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn5 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                i25 = i23;
                UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn5, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhSMxPLer5);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR7.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR7.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR7.dUI84());
                function2AXYSYCVY = mY3jR7.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR7.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn5 = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                f12 = rjljd6i;
                androidx.compose.ui.JQAVH jqavhRjljd6i9 = Wg91SLQ.rjljd6i(jqavhOZ7qYn5, f12);
                UvR31Td uvR31TdOZ7qYn9 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i9);
                function0EszJ2B0a2 = mY3jR7.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn9, mY3jR7.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR7.dUI84());
                function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR7.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhRjljd6i10 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(bv3FS.dUI84(mY3jR, mY3jR2.oZ7qYn()), f10), q1ORKN);
                w7Cnq5 = jAM6dcNA;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavhRjljd6i10, w7Cnq5), j10, null, 2, null), "gmv_streak_progress");
                UvR31Td uvR31TdOZ7qYn10 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a5);
                function0EszJ2B0a3 = mY3jR7.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn10, mY3jR7.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp15, mY3jR7.dUI84());
                function2AXYSYCVY3 = mY3jR7.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E15, mY3jR7.osx7Pl0E());
                sFMiYaMK94T.rJCQt16(-568783250);
                if (f11 > 0.0f) {
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.dUI84(Wg91SLQ.zDWsfFRp(mY3jR, 0.0f, 1, null), RangesKt.coerceIn(f11, 0.0f, 1.0f)), w7Cnq5), androidx.compose.ui.graphics.BcXKTU.MY3jR.eLbhX59K(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(j11), ANa7XE.rjljd6i(j12)}), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(2064582926);
                if (!StringsKt.isBlank(str)) {
                    f4bPf(str, Wg91SLQ.oyaOvpOs(bv3FS.dUI84(mY3jR, mY3jR2.osx7Pl0E()), oZ7qYn, f12), sFMiYaMK94T, (i25 >> 15) & 14, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(-231134504);
                if (StringsKt.isBlank(str4)) {
                    sFMiYa2 = sFMiYaMK94T;
                    IvVqPzQ.eLbhX59K(gbFHS2(str4, ANa7XE.uTIfLNK0(jOsx7Pl0E2, 0.7f, 0.0f, 0.0f, 0.0f, 14, null), jOsx7Pl0E), S9Hj6Bxi.eszJ2B0a(VX4rr.eLbhX59K(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(uYRSwDm - uTIfLNK0), 1, null), "gmv_streak_subtitle"), 0L, 0L, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, new ZTkvew3(0L, fxz8mb.XR9Xco.rjljd6i(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.rjljd6i(18), null, new androidx.compose.ui.text.GMtmhHQ(true), null, 0, 0, null, 16121853, null), sFMiYa2, 48, 3120, 120764);
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str5 = str4;
                j15 = jOsx7Pl0E2;
            }
            j16 = jOsx7Pl0E;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ap.HicDZW
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JmXmcSi.eImdmIyv(f10, f11, j10, j11, j12, str, str5, j15, j16, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        i13 = 16;
        if ((i13 & i11) != 0) {
            i15 = i12 | 24576;
        } else {
            i15 = i12;
            if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.bsO5Vo(j12)) {
                    i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i16 = 8192;
                }
                i15 |= i16;
            }
        }
        if ((i11 & 32) != 0) {
            i15 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (sFMiYaMK94T.mTWLV(str)) {
                i17 = 131072;
            } else {
                i17 = 65536;
            }
            i15 |= i17;
        }
        i18 = i11 & 64;
        if (i18 != 0) {
            i15 |= 1572864;
            str3 = str2;
        } else {
            str3 = str2;
            if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(str3)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i15 |= i19;
            }
        }
        i20 = 128 & i11;
        if (i20 != 0) {
            i15 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            if (sFMiYaMK94T.bsO5Vo(j13)) {
                i21 = 8388608;
            } else {
                i21 = 4194304;
            }
            i15 |= i21;
        }
        i22 = 256 & i11;
        if (i22 != 0) {
            i20 = i20;
            i23 = i15 | 100663296;
            jOsx7Pl0E = j14;
        } else {
            if ((i10 & 100663296) == 0) {
                jOsx7Pl0E = j14;
                if (sFMiYaMK94T.bsO5Vo(jOsx7Pl0E)) {
                    i24 = 67108864;
                } else {
                    i24 = 33554432;
                }
                i15 |= i24;
            } else {
                jOsx7Pl0E = j14;
            }
            i23 = i15;
        }
        if ((i23 & 38347923) == 38347922) {
            if (i18 != 0) {
                str4 = "";
            } else {
                str4 = str3;
            }
            if (i20 != 0) {
                jOsx7Pl0E2 = ANa7XE.aXYSYCVY.osx7Pl0E();
            } else {
                jOsx7Pl0E2 = j13;
            }
            if (i22 != 0) {
                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1665548339, i23, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.GmvStreakProgressBar (GmvStreakCard.kt:532)");
            }
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhSMxPLer6 = Wg91SLQ.sMxPLer(mY3jR, htsFy(f10));
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn6 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
            mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            i25 = i23;
            UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn6, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp16 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhSMxPLer6);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR8.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a6, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp16, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E16, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn6 = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            f12 = rjljd6i;
            androidx.compose.ui.JQAVH jqavhRjljd6i11 = Wg91SLQ.rjljd6i(jqavhOZ7qYn6, f12);
            UvR31Td uvR31TdOZ7qYn11 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp17 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i11);
            function0EszJ2B0a2 = mY3jR8.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn11, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp17, mY3jR8.dUI84());
            function2AXYSYCVY2 = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E17, mY3jR8.osx7Pl0E());
            bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhRjljd6i12 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(bv3FS.dUI84(mY3jR, mY3jR2.oZ7qYn()), f10), q1ORKN);
            w7Cnq5 = jAM6dcNA;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavhRjljd6i12, w7Cnq5), j10, null, 2, null), "gmv_streak_progress");
            UvR31Td uvR31TdOZ7qYn12 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp18 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E18 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a6);
            function0EszJ2B0a3 = mY3jR8.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn12, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp18, mY3jR8.dUI84());
            function2AXYSYCVY3 = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E18, mY3jR8.osx7Pl0E());
            sFMiYaMK94T.rJCQt16(-568783250);
            if (f11 > 0.0f) {
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.dUI84(Wg91SLQ.zDWsfFRp(mY3jR, 0.0f, 1, null), RangesKt.coerceIn(f11, 0.0f, 1.0f)), w7Cnq5), androidx.compose.ui.graphics.BcXKTU.MY3jR.eLbhX59K(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(j11), ANa7XE.rjljd6i(j12)}), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(2064582926);
            if (!StringsKt.isBlank(str)) {
                f4bPf(str, Wg91SLQ.oyaOvpOs(bv3FS.dUI84(mY3jR, mY3jR2.osx7Pl0E()), oZ7qYn, f12), sFMiYaMK94T, (i25 >> 15) & 14, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(-231134504);
            if (StringsKt.isBlank(str4)) {
                sFMiYa2 = sFMiYaMK94T;
                IvVqPzQ.eLbhX59K(gbFHS2(str4, ANa7XE.uTIfLNK0(jOsx7Pl0E2, 0.7f, 0.0f, 0.0f, 0.0f, 14, null), jOsx7Pl0E), S9Hj6Bxi.eszJ2B0a(VX4rr.eLbhX59K(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(uYRSwDm - uTIfLNK0), 1, null), "gmv_streak_subtitle"), 0L, 0L, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, new ZTkvew3(0L, fxz8mb.XR9Xco.rjljd6i(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.rjljd6i(18), null, new androidx.compose.ui.text.GMtmhHQ(true), null, 0, 0, null, 16121853, null), sFMiYa2, 48, 3120, 120764);
            } else {
                sFMiYa2 = sFMiYaMK94T;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str5 = str4;
            j15 = jOsx7Pl0E2;
        } else {
            if (i18 != 0) {
                str4 = "";
            } else {
                str4 = str3;
            }
            if (i20 != 0) {
                jOsx7Pl0E2 = ANa7XE.aXYSYCVY.osx7Pl0E();
            } else {
                jOsx7Pl0E2 = j13;
            }
            if (i22 != 0) {
                jOsx7Pl0E = ANa7XE.aXYSYCVY.osx7Pl0E();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1665548339, i23, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.GmvStreakProgressBar (GmvStreakCard.kt:532)");
            }
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhSMxPLer7 = Wg91SLQ.sMxPLer(mY3jR, htsFy(f10));
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn7 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
            mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            i25 = i23;
            UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn7, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp19 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E19 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhSMxPLer7);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR9.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp19, mY3jR9.dUI84());
            function2AXYSYCVY = mY3jR9.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E19, mY3jR9.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt12 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn7 = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            f12 = rjljd6i;
            androidx.compose.ui.JQAVH jqavhRjljd6i13 = Wg91SLQ.rjljd6i(jqavhOZ7qYn7, f12);
            UvR31Td uvR31TdOZ7qYn13 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp110 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i13);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn13, mY3jR9.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp110, mY3jR9.dUI84());
            function2AXYSYCVY2 = mY3jR9.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E110, mY3jR9.osx7Pl0E());
            bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhRjljd6i14 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(bv3FS.dUI84(mY3jR, mY3jR2.oZ7qYn()), f10), q1ORKN);
            w7Cnq5 = jAM6dcNA;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavhRjljd6i14, w7Cnq5), j10, null, 2, null), "gmv_streak_progress");
            UvR31Td uvR31TdOZ7qYn14 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a7);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn14, mY3jR9.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp111, mY3jR9.dUI84());
            function2AXYSYCVY3 = mY3jR9.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E111, mY3jR9.osx7Pl0E());
            sFMiYaMK94T.rJCQt16(-568783250);
            if (f11 > 0.0f) {
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.dUI84(Wg91SLQ.zDWsfFRp(mY3jR, 0.0f, 1, null), RangesKt.coerceIn(f11, 0.0f, 1.0f)), w7Cnq5), androidx.compose.ui.graphics.BcXKTU.MY3jR.eLbhX59K(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(j11), ANa7XE.rjljd6i(j12)}), 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(2064582926);
            if (!StringsKt.isBlank(str)) {
                f4bPf(str, Wg91SLQ.oyaOvpOs(bv3FS.dUI84(mY3jR, mY3jR2.osx7Pl0E()), oZ7qYn, f12), sFMiYaMK94T, (i25 >> 15) & 14, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(-231134504);
            if (StringsKt.isBlank(str4)) {
                sFMiYa2 = sFMiYaMK94T;
                IvVqPzQ.eLbhX59K(gbFHS2(str4, ANa7XE.uTIfLNK0(jOsx7Pl0E2, 0.7f, 0.0f, 0.0f, 0.0f, 14, null), jOsx7Pl0E), S9Hj6Bxi.eszJ2B0a(VX4rr.eLbhX59K(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(uYRSwDm - uTIfLNK0), 1, null), "gmv_streak_subtitle"), 0L, 0L, null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, new ZTkvew3(0L, fxz8mb.XR9Xco.rjljd6i(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.rjljd6i(18), null, new androidx.compose.ui.text.GMtmhHQ(true), null, 0, 0, null, 16121853, null), sFMiYa2, 48, 3120, 120764);
            } else {
                sFMiYa2 = sFMiYaMK94T;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str5 = str4;
            j15 = jOsx7Pl0E2;
        }
        j16 = jOsx7Pl0E;
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ap.HicDZW
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.eImdmIyv(f10, f11, j10, j11, j12, str, str5, j15, j16, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ceTXybVl(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.oyaOvpOs(semantics);
        return Unit.INSTANCE;
    }

    public static final Unit d3penA(String str, long j10, String str2, long j11, String str3, String str4, long j12, long j13, long j14, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        egsKh(str, j10, str2, j11, str3, str4, j12, j13, j14, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final float dhljW(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        SFJsonObject customProperties = item.getCustomProperties();
        Object obj = customProperties.get("TOTAL_SUCCESS_TXN_VALUE");
        String string = obj != null ? obj.toString() : null;
        Object obj2 = customProperties.get("TOTAL_REQUIRED_TXN_VALUE");
        Float fZlPyDfl = zlPyDfl(string, obj2 != null ? obj2.toString() : null);
        return fZlPyDfl != null ? fZlPyDfl.floatValue() : pXVfQS(item.getItemSubtitle());
    }

    public static final Unit eImdmIyv(float f10, float f11, long j10, long j11, long j12, String str, String str2, long j13, long j14, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        c1pvtY(f10, f11, j10, j11, j12, str, str2, j13, j14, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final float eTQUrp(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final void egsKh(final String str, final long j10, final String str2, final long j11, final String str3, final String str4, final long j12, final long j13, final long j14, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        String str5;
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        boolean z10;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int i12;
        Object obj;
        int i13;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-987340070);
        if ((i10 & 6) == 0) {
            str5 = str;
            i11 = (sFMiYaMK94T.mTWLV(str5) ? 4 : 2) | i10;
        } else {
            str5 = str;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j11) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str3) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str4) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j12) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j13) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j14) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 536870912 : 268435456;
        }
        if ((i11 & 306783379) == 306783378 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa3 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-987340070, i11, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.InactiveLayout (GmvStreakCard.kt:336)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = Db8eU7XV.uTIfLNK0(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10));
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR3.rjljd6i();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
            Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            f4bPf(str3, Wg91SLQ.oyaOvpOs(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(76), fxz8mb.GU39Hcg.qLLw0g(68)), sFMiYaMK94T, ((i11 >> 12) & 14) | 48, 0);
            sFMiYaMK94T.rJCQt16(147266017);
            if (!StringsKt.isBlank(str3)) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(20)), sFMiYaMK94T, 6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null);
            UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.yxejkub(fxz8mb.GU39Hcg.qLLw0g(2)), mY3jR3.qLLw0g(), sFMiYaMK94T, 6);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
            Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1222089549);
            if (StringsKt.isBlank(str5)) {
                sFMiYa2 = sFMiYaMK94T;
                z10 = false;
                mY3jR = mY3jR2;
                i12 = 1;
                obj = null;
                i13 = 16;
            } else {
                RNKsLmd rNKsLmdZDWsfFRp = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp();
                mY3jR = mY3jR2;
                obj = null;
                z10 = false;
                i12 = 1;
                i13 = 16;
                IvVqPzQ.aXYSYCVY(str5, S9Hj6Bxi.eszJ2B0a(mY3jR2, "gmv_streak_name"), j10, fxz8mb.XR9Xco.rjljd6i(14), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E(), rNKsLmdZDWsfFRp, 0L, null, null, fxz8mb.XR9Xco.rjljd6i(22), androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYaMK94T, (i11 & 14) | 199728 | ((i11 << 3) & 896), 3126, 119696);
                sFMiYa2 = sFMiYaMK94T;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(1222105925);
            if (!StringsKt.isBlank(str2)) {
                RNKsLmd rNKsLmdZDWsfFRp2 = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp();
                androidx.compose.ui.text.font.ZKBAd zKBAdAXYSYCVY = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY();
                long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(i13);
                long jRjljd6i2 = fxz8mb.XR9Xco.rjljd6i(20);
                int iAXYSYCVY = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(mY3jR, "gmv_streak_subtitle");
                sFMiYa2.rJCQt16(1222122570);
                Object objSgXstV = sFMiYa2.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: Ap.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return JmXmcSi.ceTXybVl((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYa2;
                IvVqPzQ.aXYSYCVY(str2, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a, z10, (Function1) objSgXstV, i12, obj), j11, jRjljd6i, null, zKBAdAXYSYCVY, rNKsLmdZDWsfFRp2, 0L, null, null, jRjljd6i2, iAXYSYCVY, false, 1, 0, null, null, sFMiYa4, ((i11 >> 6) & 14) | 199680 | ((i11 >> 3) & 896), 3126, 119696);
                sFMiYa2 = sFMiYa4;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYa2, 6);
            androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYa2;
            aNB31q(str4, j12, j13, j14, function0, sFMiYa5, (i11 >> 15) & 65534);
            sFMiYa3 = sFMiYa5;
            sFMiYa3.dUI84();
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa3.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ap.SFMiYa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return JmXmcSi.d3penA(str, j10, str2, j11, str3, str4, j12, j13, j14, function0, i10, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x0094  */
    /* JADX WARN: Code duplicated, block: B:51:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void f4bPf(final String str, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        final androidx.compose.ui.JQAVH jqavh3;
        int i13;
        boolean z10;
        Object objSgXstV;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        OTtpwH oTtpwHNyeBEo2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1507897530);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i12 & 19) == 18 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1507897530, i12, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.SfImage (GmvStreakCard.kt:629)");
                }
                if (StringsKt.isBlank(str)) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ap.XbU7b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return JmXmcSi.myMyVU(str, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 = i12;
                com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-2109388130);
                if ((i13 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: Ap.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.sgXstV(str, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(jqavh3, "gmv_streak_image");
                Ap.MY3jR mY3jR = Ap.MY3jR.eszJ2B0a;
                jqavh4 = jqavh3;
                hicDZW.mTWLV((Function1) objSgXstV, "", jqavhEszJ2B0a, mY3jR.eszJ2B0a(), mY3jR.aXYSYCVY(), null, null, 0.0f, null, null, sFMiYaMK94T, 27696, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY, 992);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo2 != null) {
                oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: Ap.GU39Hcg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JmXmcSi.ydGaB1bU(str, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i12 & 19) == 18) {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1507897530, i12, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.SfImage (GmvStreakCard.kt:629)");
            }
            if (StringsKt.isBlank(str)) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ap.XbU7b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JmXmcSi.myMyVU(str, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 = i12;
            com.paytm.utility.imagelib.compose.HicDZW hicDZW2 = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-2109388130);
            if ((i13 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new Function1() { // from class: Ap.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.sgXstV(str, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: Ap.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.sgXstV(str, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(jqavh3, "gmv_streak_image");
            Ap.MY3jR mY3jR2 = Ap.MY3jR.eszJ2B0a;
            jqavh4 = jqavh3;
            hicDZW2.mTWLV((Function1) objSgXstV, "", jqavhEszJ2B0a2, mY3jR2.eszJ2B0a(), mY3jR2.aXYSYCVY(), null, null, 0.0f, null, null, sFMiYaMK94T, 27696, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY, 992);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1507897530, i12, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.SfImage (GmvStreakCard.kt:629)");
            }
            if (StringsKt.isBlank(str)) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ap.XbU7b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JmXmcSi.myMyVU(str, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 = i12;
            com.paytm.utility.imagelib.compose.HicDZW hicDZW3 = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-2109388130);
            if ((i13 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new Function1() { // from class: Ap.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.sgXstV(str, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: Ap.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.sgXstV(str, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(jqavh3, "gmv_streak_image");
            Ap.MY3jR mY3jR3 = Ap.MY3jR.eszJ2B0a;
            jqavh4 = jqavh3;
            hicDZW3.mTWLV((Function1) objSgXstV, "", jqavhEszJ2B0a3, mY3jR3.eszJ2B0a(), mY3jR3.aXYSYCVY(), null, null, 0.0f, null, null, sFMiYaMK94T, 27696, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY, 992);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: Ap.GU39Hcg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.ydGaB1bU(str, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit fIz14cTt(String str, long j10, long j11, long j12, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        aNB31q(str, j10, j11, j12, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void fk0tr(FjjWA4N fjjWA4N, float f10) {
        fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
    }

    public static final float gA0EO(FjjWA4N fjjWA4N) {
        return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
    }

    public static final androidx.compose.ui.text.LNd998w gbFHS2(String subtitle, long j10, long j11) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) subtitle, '/', 0, false, 6, (Object) null);
        if (iIndexOf$default > 0) {
            androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR2 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
            int iMTWLV = mY3jR.mTWLV(new EY5bX(j10, 0L, mY3jR2.oZ7qYn(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65530, (DefaultConstructorMarker) null));
            try {
                String strSubstring = subtitle.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                mY3jR.zPJpxWz(strSubstring);
                Unit unit = Unit.INSTANCE;
                mY3jR.uTIfLNK0(iMTWLV);
                int iMTWLV2 = mY3jR.mTWLV(new EY5bX(j11, 0L, mY3jR2.aXYSYCVY(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65530, (DefaultConstructorMarker) null));
                try {
                    String strSubstring2 = subtitle.substring(iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    mY3jR.zPJpxWz(strSubstring2);
                } finally {
                    mY3jR.uTIfLNK0(iMTWLV2);
                }
            } catch (Throwable th2) {
                mY3jR.uTIfLNK0(iMTWLV);
                throw th2;
            }
        } else {
            int iMTWLV3 = mY3jR.mTWLV(new EY5bX(j10, 0L, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65530, (DefaultConstructorMarker) null));
            try {
                mY3jR.zPJpxWz(subtitle);
                Unit unit2 = Unit.INSTANCE;
            } finally {
                mY3jR.uTIfLNK0(iMTWLV3);
            }
        }
        return mY3jR.rJCQt16();
    }

    public static final float htsFy(float f10) {
        return fxz8mb.GU39Hcg.qLLw0g(f10 + oqgjooY());
    }

    public static final void jAM6dcNA(final String str, final long j10, String str2, final String str3, final long j11, final long j12, final long j13, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        long j14;
        Function0 function1;
        final String str4;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1445540522);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str3) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            j14 = j11;
            i11 |= sFMiYaMK94T.bsO5Vo(j14) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            j14 = j11;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j12) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j13) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            function1 = function0;
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 8388608 : 4194304;
        } else {
            function1 = function0;
        }
        if ((4793491 & i11) == 4793490 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            str4 = str2;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1445540522, i11, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.ActivatedLayout (GmvStreakCard.kt:395)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = Db8eU7XV.zPJpxWz(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10));
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR2.rjljd6i();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            int i12 = i11;
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            str4 = str2;
            f4bPf(str4, Wg91SLQ.oyaOvpOs(mY3jR, fxz8mb.GU39Hcg.qLLw0g(70), fxz8mb.GU39Hcg.qLLw0g(72)), sFMiYaMK94T, ((i12 >> 6) & 14) | 48, 0);
            sFMiYaMK94T.rJCQt16(-1553837421);
            if (!StringsKt.isBlank(str4)) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null);
            UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.yxejkub(fxz8mb.GU39Hcg.qLLw0g(8)), mY3jR2.qLLw0g(), sFMiYaMK94T, 6);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1794599239);
            if (StringsKt.isBlank(str)) {
                sFMiYa2 = sFMiYaMK94T;
            } else {
                RNKsLmd rNKsLmdZDWsfFRp = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp();
                androidx.compose.ui.text.font.ZKBAd zKBAdAXYSYCVY = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY();
                long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                long jRjljd6i2 = fxz8mb.XR9Xco.rjljd6i(20);
                int iAXYSYCVY = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(mY3jR, "gmv_streak_name");
                sFMiYaMK94T.rJCQt16(1794615388);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: Ap.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.rtsRj((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                IvVqPzQ.aXYSYCVY(str, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a, false, (Function1) objSgXstV, 1, null), j10, jRjljd6i, null, zKBAdAXYSYCVY, rNKsLmdZDWsfFRp, 0L, null, null, jRjljd6i2, iAXYSYCVY, false, 2, 0, null, null, sFMiYa2, (i12 & 14) | 199680 | ((i12 << 3) & 896), 3126, 119696);
            }
            sFMiYa2.uYRSwDm();
            aNB31q(str3, j14, j12, j13, function1, sFMiYa2, (i12 >> 9) & 65534);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ap.Gyx10a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.oyaOvpOs(str, j10, str4, str3, j11, j12, j13, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void jdF33N(final String str, final long j10, final String str2, final long j11, final String str3, final String str4, final long j12, final long j13, final long j14, final float f10, final long j15, final long j16, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        String str5;
        int i13;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-274368161);
        if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.bsO5Vo(j10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.bsO5Vo(j11) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            str5 = str3;
            i12 |= sFMiYaMK94T.mTWLV(str5) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            str5 = str3;
        }
        if ((i10 & 196608) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str4) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= sFMiYaMK94T.bsO5Vo(j12) ? 1048576 : 524288;
        }
        int i14 = i12;
        if ((i10 & 12582912) == 0) {
            i14 |= sFMiYaMK94T.bsO5Vo(j13) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i14 |= sFMiYaMK94T.bsO5Vo(j14) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i14 |= sFMiYaMK94T.oyaOvpOs(f10) ? 536870912 : 268435456;
        }
        int i15 = i14;
        if ((i11 & 6) == 0) {
            i13 = i11 | (sFMiYaMK94T.bsO5Vo(j15) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= sFMiYaMK94T.bsO5Vo(j16) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function0) ? 256 : 128;
        }
        int i16 = i13;
        if ((i15 & 306783379) == 306783378 && (i16 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-274368161, i15, i16, "net.one97.paytm.v2.features.composewidgets.gmvstreak.InProgressLayout (GmvStreakCard.kt:445)");
            }
            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
            sFMiYaMK94T.rJCQt16(305864297);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(Constants.ACTION_NB_PREVIOUS_BTN_CLICKED)), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            long j17 = mTWLV;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, 1, null);
            float f11 = eLbhX59K;
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(Db8eU7XV.uTIfLNK0(jqavhZDWsfFRp, f11, zDWsfFRp, f11, ivfTYNl), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-545728567, true, new MY3jR(f10, j16, j17, j15, str5, str2, j11, j10, str, lNd998w, str4, j12, j13, j14, function0, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ap.NUIvmoc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.z3luKc(str, j10, str2, j11, str3, str4, j12, j13, j14, f10, j15, j16, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean kOOHmYh() {
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                return hicDZWELbhX59K.isDarkModeEnabled();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final Unit m7KrVcu(String str, long j10, long j11, long j12, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        aNB31q(str, j10, j11, j12, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void mK94T(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        final androidx.compose.ui.JQAVH jqavh2;
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-522318496);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i12 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            androidx.compose.ui.JQAVH jqavh3 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-522318496, i12, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.GmvStreakShimmer (GmvStreakCard.kt:668)");
            }
            boolean zKOOHmYh = kOOHmYh();
            long j10 = zKOOHmYh ? sMxPLer : n84TFkA9;
            long j11 = zKOOHmYh ? c1pvtY : bsO5Vo;
            QwG7ExJ qwG7ExJEszJ2B0a = O0DWnU.eszJ2B0a(O0DWnU.eLbhX59K("gmv_streak_shimmer", sFMiYaMK94T, 6, 0), 0.0f, 1.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), androidx.compose.animation.core.VX4rr.Restart, 0L, 4, null), "gmv_streak_shimmer_shift", sFMiYaMK94T, androidx.compose.animation.core.UvR31Td.osx7Pl0E | 25008 | (QChIE25g.zDWsfFRp << 9), 0);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), oyaOvpOs), rtsRj), androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(j10), ANa7XE.rjljd6i(j11), ANa7XE.rjljd6i(j10)}), fu36n3.GU39Hcg.eszJ2B0a((eTQUrp(qwG7ExJEszJ2B0a) * 400.0f) - 200.0f, 0.0f), fu36n3.GU39Hcg.eszJ2B0a((eTQUrp(qwG7ExJEszJ2B0a) * 400.0f) + 200.0f, 0.0f), 0, 8, null), null, 0.0f, 6, null), "gmv_streak_shimmer");
            sFMiYaMK94T.rJCQt16(-2009038113);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: Ap.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.nyeBEo((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a, false, (Function1) objSgXstV, 1, null), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh3;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ap.JQAVH
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.wtGiK9b(jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit myMyVU(String str, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        f4bPf(str, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0161  */
    /* JADX WARN: Code duplicated, block: B:104:0x0166  */
    /* JADX WARN: Code duplicated, block: B:107:0x017c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0186  */
    /* JADX WARN: Code duplicated, block: B:111:0x018b  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01da  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:130:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:134:0x0204  */
    /* JADX WARN: Code duplicated, block: B:135:0x0209  */
    /* JADX WARN: Code duplicated, block: B:138:0x021f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0227 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x0229  */
    /* JADX WARN: Code duplicated, block: B:142:0x022e  */
    /* JADX WARN: Code duplicated, block: B:146:0x0247  */
    /* JADX WARN: Code duplicated, block: B:147:0x024c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0262  */
    /* JADX WARN: Code duplicated, block: B:152:0x026a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x026c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0271  */
    /* JADX WARN: Code duplicated, block: B:158:0x028a  */
    /* JADX WARN: Code duplicated, block: B:159:0x028f  */
    /* JADX WARN: Code duplicated, block: B:162:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:164:0x02ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x02af  */
    /* JADX WARN: Code duplicated, block: B:166:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:170:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:171:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:174:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:177:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:178:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:180:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:181:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:183:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:187:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:191:0x031c  */
    /* JADX WARN: Code duplicated, block: B:196:0x038c  */
    /* JADX WARN: Code duplicated, block: B:198:0x0394  */
    /* JADX WARN: Code duplicated, block: B:201:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:204:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:205:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:208:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:210:0x0406  */
    /* JADX WARN: Code duplicated, block: B:213:0x041f  */
    /* JADX WARN: Code duplicated, block: B:214:0x045c  */
    /* JADX WARN: Code duplicated, block: B:216:0x047e  */
    /* JADX WARN: Code duplicated, block: B:217:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:220:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:224:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:226:0x032a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0316 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    /* JADX WARN: Code duplicated, block: B:51:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00da  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:83:0x0108  */
    /* JADX WARN: Code duplicated, block: B:84:0x010d  */
    /* JADX WARN: Code duplicated, block: B:87:0x011c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0122  */
    /* JADX WARN: Code duplicated, block: B:95:0x0139  */
    /* JADX WARN: Code duplicated, block: B:97:0x0141 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0143  */
    /* JADX WARN: Code duplicated, block: B:99:0x0148  */
    public static final void n84TFkA9(final Item item, final Function0 onCtaClick, final Function0 onItemClick, androidx.compose.ui.JQAVH jqavh, String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.JQAVH jqavh2;
        String str2;
        androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.ui.JQAVH jqavh4;
        String strRJCQt16;
        int i13;
        Context context;
        Item.LayoutData layout;
        ItemCTA cta;
        String bgColor;
        boolean zMTWLV;
        Object objSgXstV;
        String bgColor2;
        String nameTextColor;
        boolean zMTWLV2;
        Object objSgXstV2;
        String nameTextColor2;
        long jSMxPLer;
        String titleTextColor;
        boolean zMTWLV3;
        Object objSgXstV3;
        String nameTextColor3;
        long jSMxPLer2;
        String bgColor3;
        boolean zMTWLV4;
        Object objSgXstV4;
        String bgColor4;
        long jSMxPLer3;
        String borderColor;
        boolean zMTWLV5;
        Object objSgXstV5;
        String borderColor2;
        long jSMxPLer4;
        String labelTextColor;
        boolean zMTWLV6;
        Object objSgXstV6;
        String labelTextColor2;
        long jSMxPLer5;
        String str3;
        String str4;
        String itemSubtitle;
        String str5;
        String str6;
        String label;
        boolean zEquals;
        ArrayList arrayList;
        final String strJoinToString$default;
        String str7;
        String str8;
        String str9;
        boolean zMTWLV7;
        Object objSgXstV7;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        String str10;
        String str11;
        String str12;
        androidx.compose.ui.JQAVH jqavh5;
        final String str13;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1042521119);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(item) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onCtaClick) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onItemClick) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 == 0) {
            if ((i10 & 3072) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    str2 = str;
                    int i15 = sFMiYaMK94T.mTWLV(str2) ? 16384 : 8192;
                    i12 |= i15;
                } else {
                    str2 = str;
                }
                i12 |= i15;
            } else {
                str2 = str;
            }
            if ((i12 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 16) != 0) {
                        jqavh4 = jqavh3;
                        strRJCQt16 = GMtmhHQ.rJCQt16(item);
                        i13 = i12 & (-57345);
                    } else {
                        jqavh4 = jqavh3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1042521119, i13, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.GmvStreakCard (GmvStreakCard.kt:232)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    layout = item.getLayout();
                    cta = item.getCta();
                    if (layout != null) {
                        bgColor = layout.getBgColor();
                    } else {
                        bgColor = null;
                    }
                    sFMiYaMK94T.rJCQt16(-799812308);
                    zMTWLV = sFMiYaMK94T.mTWLV(bgColor) | ((((57344 & i13) ^ 24576) <= 16384 && sFMiYaMK94T.mTWLV(strRJCQt16)) || (i13 & 24576) == 16384) | sFMiYaMK94T.mTWLV(context);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        if (layout != null) {
                            bgColor2 = layout.getBgColor();
                        } else {
                            bgColor2 = null;
                        }
                        objSgXstV = ANa7XE.rjljd6i(oFBLnx7(context, bgColor2, Mp.RFQ3AA8.surface1));
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    long jSMxPLer6 = ((ANa7XE) objSgXstV).sMxPLer();
                    sFMiYaMK94T.uYRSwDm();
                    if (layout != null) {
                        nameTextColor = layout.getNameTextColor();
                    } else {
                        nameTextColor = null;
                    }
                    sFMiYaMK94T.rJCQt16(-799807787);
                    zMTWLV2 = sFMiYaMK94T.mTWLV(nameTextColor) | sFMiYaMK94T.mTWLV(context);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        if (layout != null) {
                            nameTextColor2 = layout.getNameTextColor();
                        } else {
                            nameTextColor2 = null;
                        }
                        objSgXstV2 = ANa7XE.rjljd6i(oFBLnx7(context, nameTextColor2, Mp.RFQ3AA8.textNeutralStrong));
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    jSMxPLer = ((ANa7XE) objSgXstV2).sMxPLer();
                    sFMiYaMK94T.uYRSwDm();
                    String subTitleColor = item.getSubTitleColor();
                    if (layout != null) {
                        titleTextColor = layout.getTitleTextColor();
                    } else {
                        titleTextColor = null;
                    }
                    sFMiYaMK94T.rJCQt16(-799802733);
                    zMTWLV3 = sFMiYaMK94T.mTWLV(subTitleColor) | sFMiYaMK94T.mTWLV(titleTextColor) | sFMiYaMK94T.mTWLV(context);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        nameTextColor3 = item.getLayout().getNameTextColor();
                        if (nameTextColor3 != null) {
                            if (StringsKt.isBlank(nameTextColor3)) {
                                nameTextColor3 = null;
                            }
                            if (nameTextColor3 == null) {
                                if (layout != null) {
                                    nameTextColor3 = layout.getTitleTextColor();
                                } else {
                                    nameTextColor3 = null;
                                }
                            }
                        } else if (layout != null) {
                            nameTextColor3 = layout.getTitleTextColor();
                        } else {
                            nameTextColor3 = null;
                        }
                        objSgXstV3 = ANa7XE.rjljd6i(oFBLnx7(context, nameTextColor3, Mp.RFQ3AA8.textNeutralStrong));
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    jSMxPLer2 = ((ANa7XE) objSgXstV3).sMxPLer();
                    sFMiYaMK94T.uYRSwDm();
                    if (cta != null) {
                        bgColor3 = cta.getBgColor();
                    } else {
                        bgColor3 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-799794169);
                    zMTWLV4 = sFMiYaMK94T.mTWLV(bgColor3) | sFMiYaMK94T.mTWLV(context);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        if (cta != null) {
                            bgColor4 = cta.getBgColor();
                        } else {
                            bgColor4 = null;
                        }
                        objSgXstV4 = ANa7XE.rjljd6i(oFBLnx7(context, bgColor4, Mp.RFQ3AA8.backgroundPrimaryWeak));
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    jSMxPLer3 = ((ANa7XE) objSgXstV4).sMxPLer();
                    sFMiYaMK94T.uYRSwDm();
                    if (cta != null) {
                        borderColor = cta.getBorderColor();
                    } else {
                        borderColor = null;
                    }
                    sFMiYaMK94T.rJCQt16(-799789811);
                    zMTWLV5 = sFMiYaMK94T.mTWLV(borderColor) | sFMiYaMK94T.mTWLV(context);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        if (cta != null) {
                            borderColor2 = cta.getBorderColor();
                        } else {
                            borderColor2 = null;
                        }
                        objSgXstV5 = ANa7XE.rjljd6i(oFBLnx7(context, borderColor2, Mp.RFQ3AA8.borderPrimaryMedium));
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    jSMxPLer4 = ((ANa7XE) objSgXstV5).sMxPLer();
                    sFMiYaMK94T.uYRSwDm();
                    if (cta != null) {
                        labelTextColor = cta.getLabelTextColor();
                    } else {
                        labelTextColor = null;
                    }
                    sFMiYaMK94T.rJCQt16(-799785135);
                    zMTWLV6 = sFMiYaMK94T.mTWLV(labelTextColor) | sFMiYaMK94T.mTWLV(context);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV6 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        if (cta != null) {
                            labelTextColor2 = cta.getLabelTextColor();
                        } else {
                            labelTextColor2 = null;
                        }
                        objSgXstV6 = ANa7XE.rjljd6i(oFBLnx7(context, labelTextColor2, Mp.RFQ3AA8.textPrimaryStrong));
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    jSMxPLer5 = ((ANa7XE) objSgXstV6).sMxPLer();
                    sFMiYaMK94T.uYRSwDm();
                    str3 = item.getmName();
                    if (str3 == null) {
                        str4 = "";
                    } else {
                        str4 = str3;
                    }
                    itemSubtitle = item.getItemSubtitle();
                    if (itemSubtitle == null) {
                        itemSubtitle = "";
                    }
                    str5 = item.getmImageUrl();
                    if (str5 == null) {
                        str6 = "";
                    } else {
                        str6 = str5;
                    }
                    if (cta != null) {
                        label = cta.getLabel();
                    } else {
                        label = null;
                    }
                    if (label == null) {
                        label = "";
                    }
                    String tag = item.getTag();
                    String str14 = tag != null ? tag : "";
                    zEquals = StringsKt.equals(str14, CJRConstants.IN_PROGRESS, true);
                    float f10 = aXYSYCVY;
                    List listListOf = CollectionsKt.listOf((Object[]) new String[]{str4, itemSubtitle, label});
                    arrayList = new ArrayList();
                    for (Object obj : listListOf) {
                        if (!StringsKt.isBlank((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), f10), eszJ2B0a), jSMxPLer6, null, 2, null);
                    str7 = str14;
                    str8 = label;
                    str9 = itemSubtitle;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp, false, null, null, onItemClick, 7, null), "gmv_streak_card");
                    sFMiYaMK94T.rJCQt16(-799757071);
                    zMTWLV7 = sFMiYaMK94T.mTWLV(strJoinToString$default);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV7 || objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV7 = new Function1() { // from class: Ap.Lx1jI
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return JmXmcSi.bsO5Vo(strJoinToString$default, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhEszJ2B0a, true, (Function1) objSgXstV7);
                    UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                    function2AXYSYCVY = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    if (zEquals) {
                        sFMiYaMK94T.rJCQt16(-691155116);
                        str12 = strRJCQt16;
                        jqavh5 = jqavh4;
                        jdF33N(str4, jSMxPLer, str9, jSMxPLer2, str6, str8, jSMxPLer3, jSMxPLer4, jSMxPLer5, dhljW(item), yxejkub, rJCQt16, onCtaClick, sFMiYaMK94T, 0, ((i13 << 3) & 896) | 54);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        str10 = str4;
                        str11 = str6;
                        str12 = strRJCQt16;
                        jqavh5 = jqavh4;
                        if (StringsKt.equals(str7, "activated", true)) {
                            sFMiYaMK94T.rJCQt16(-691133123);
                            jAM6dcNA(str10, jSMxPLer, str11, str8, jSMxPLer3, jSMxPLer4, jSMxPLer5, onCtaClick, sFMiYaMK94T, (i13 << 18) & 29360128);
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(-691121808);
                            egsKh(str10, jSMxPLer, str9, jSMxPLer2, str11, str8, jSMxPLer3, jSMxPLer4, jSMxPLer5, onCtaClick, sFMiYaMK94T, (i13 << 24) & 1879048192);
                            sFMiYaMK94T = sFMiYaMK94T;
                            sFMiYaMK94T.uYRSwDm();
                        }
                    }
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str13 = str12;
                    jqavh2 = jqavh5;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                    }
                    jqavh4 = jqavh2;
                }
                i13 = i12;
                strRJCQt16 = str2;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1042521119, i13, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.GmvStreakCard (GmvStreakCard.kt:232)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                layout = item.getLayout();
                cta = item.getCta();
                if (layout != null) {
                    bgColor = layout.getBgColor();
                } else {
                    bgColor = null;
                }
                sFMiYaMK94T.rJCQt16(-799812308);
                zMTWLV = sFMiYaMK94T.mTWLV(bgColor) | ((((57344 & i13) ^ 24576) <= 16384 && sFMiYaMK94T.mTWLV(strRJCQt16)) || (i13 & 24576) == 16384) | sFMiYaMK94T.mTWLV(context);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    if (layout != null) {
                        bgColor2 = layout.getBgColor();
                    } else {
                        bgColor2 = null;
                    }
                    objSgXstV = ANa7XE.rjljd6i(oFBLnx7(context, bgColor2, Mp.RFQ3AA8.surface1));
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    if (layout != null) {
                        bgColor2 = layout.getBgColor();
                    } else {
                        bgColor2 = null;
                    }
                    objSgXstV = ANa7XE.rjljd6i(oFBLnx7(context, bgColor2, Mp.RFQ3AA8.surface1));
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                long jSMxPLer7 = ((ANa7XE) objSgXstV).sMxPLer();
                sFMiYaMK94T.uYRSwDm();
                if (layout != null) {
                    nameTextColor = layout.getNameTextColor();
                } else {
                    nameTextColor = null;
                }
                sFMiYaMK94T.rJCQt16(-799807787);
                zMTWLV2 = sFMiYaMK94T.mTWLV(nameTextColor) | sFMiYaMK94T.mTWLV(context);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    if (layout != null) {
                        nameTextColor2 = layout.getNameTextColor();
                    } else {
                        nameTextColor2 = null;
                    }
                    objSgXstV2 = ANa7XE.rjljd6i(oFBLnx7(context, nameTextColor2, Mp.RFQ3AA8.textNeutralStrong));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    if (layout != null) {
                        nameTextColor2 = layout.getNameTextColor();
                    } else {
                        nameTextColor2 = null;
                    }
                    objSgXstV2 = ANa7XE.rjljd6i(oFBLnx7(context, nameTextColor2, Mp.RFQ3AA8.textNeutralStrong));
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                jSMxPLer = ((ANa7XE) objSgXstV2).sMxPLer();
                sFMiYaMK94T.uYRSwDm();
                String subTitleColor2 = item.getSubTitleColor();
                if (layout != null) {
                    titleTextColor = layout.getTitleTextColor();
                } else {
                    titleTextColor = null;
                }
                sFMiYaMK94T.rJCQt16(-799802733);
                zMTWLV3 = sFMiYaMK94T.mTWLV(subTitleColor2) | sFMiYaMK94T.mTWLV(titleTextColor) | sFMiYaMK94T.mTWLV(context);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV3) {
                    nameTextColor3 = item.getLayout().getNameTextColor();
                    if (nameTextColor3 != null) {
                        if (StringsKt.isBlank(nameTextColor3)) {
                            nameTextColor3 = null;
                        }
                        if (nameTextColor3 == null) {
                            if (layout != null) {
                                nameTextColor3 = layout.getTitleTextColor();
                            } else {
                                nameTextColor3 = null;
                            }
                        }
                    } else if (layout != null) {
                        nameTextColor3 = layout.getTitleTextColor();
                    } else {
                        nameTextColor3 = null;
                    }
                    objSgXstV3 = ANa7XE.rjljd6i(oFBLnx7(context, nameTextColor3, Mp.RFQ3AA8.textNeutralStrong));
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    nameTextColor3 = item.getLayout().getNameTextColor();
                    if (nameTextColor3 != null) {
                        if (StringsKt.isBlank(nameTextColor3)) {
                            nameTextColor3 = null;
                        }
                        if (nameTextColor3 == null) {
                            if (layout != null) {
                                nameTextColor3 = layout.getTitleTextColor();
                            } else {
                                nameTextColor3 = null;
                            }
                        }
                    } else if (layout != null) {
                        nameTextColor3 = layout.getTitleTextColor();
                    } else {
                        nameTextColor3 = null;
                    }
                    objSgXstV3 = ANa7XE.rjljd6i(oFBLnx7(context, nameTextColor3, Mp.RFQ3AA8.textNeutralStrong));
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                jSMxPLer2 = ((ANa7XE) objSgXstV3).sMxPLer();
                sFMiYaMK94T.uYRSwDm();
                if (cta != null) {
                    bgColor3 = cta.getBgColor();
                } else {
                    bgColor3 = null;
                }
                sFMiYaMK94T.rJCQt16(-799794169);
                zMTWLV4 = sFMiYaMK94T.mTWLV(bgColor3) | sFMiYaMK94T.mTWLV(context);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV4) {
                    if (cta != null) {
                        bgColor4 = cta.getBgColor();
                    } else {
                        bgColor4 = null;
                    }
                    objSgXstV4 = ANa7XE.rjljd6i(oFBLnx7(context, bgColor4, Mp.RFQ3AA8.backgroundPrimaryWeak));
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    if (cta != null) {
                        bgColor4 = cta.getBgColor();
                    } else {
                        bgColor4 = null;
                    }
                    objSgXstV4 = ANa7XE.rjljd6i(oFBLnx7(context, bgColor4, Mp.RFQ3AA8.backgroundPrimaryWeak));
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                jSMxPLer3 = ((ANa7XE) objSgXstV4).sMxPLer();
                sFMiYaMK94T.uYRSwDm();
                if (cta != null) {
                    borderColor = cta.getBorderColor();
                } else {
                    borderColor = null;
                }
                sFMiYaMK94T.rJCQt16(-799789811);
                zMTWLV5 = sFMiYaMK94T.mTWLV(borderColor) | sFMiYaMK94T.mTWLV(context);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (zMTWLV5) {
                    if (cta != null) {
                        borderColor2 = cta.getBorderColor();
                    } else {
                        borderColor2 = null;
                    }
                    objSgXstV5 = ANa7XE.rjljd6i(oFBLnx7(context, borderColor2, Mp.RFQ3AA8.borderPrimaryMedium));
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    if (cta != null) {
                        borderColor2 = cta.getBorderColor();
                    } else {
                        borderColor2 = null;
                    }
                    objSgXstV5 = ANa7XE.rjljd6i(oFBLnx7(context, borderColor2, Mp.RFQ3AA8.borderPrimaryMedium));
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                jSMxPLer4 = ((ANa7XE) objSgXstV5).sMxPLer();
                sFMiYaMK94T.uYRSwDm();
                if (cta != null) {
                    labelTextColor = cta.getLabelTextColor();
                } else {
                    labelTextColor = null;
                }
                sFMiYaMK94T.rJCQt16(-799785135);
                zMTWLV6 = sFMiYaMK94T.mTWLV(labelTextColor) | sFMiYaMK94T.mTWLV(context);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (zMTWLV6) {
                    if (cta != null) {
                        labelTextColor2 = cta.getLabelTextColor();
                    } else {
                        labelTextColor2 = null;
                    }
                    objSgXstV6 = ANa7XE.rjljd6i(oFBLnx7(context, labelTextColor2, Mp.RFQ3AA8.textPrimaryStrong));
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    if (cta != null) {
                        labelTextColor2 = cta.getLabelTextColor();
                    } else {
                        labelTextColor2 = null;
                    }
                    objSgXstV6 = ANa7XE.rjljd6i(oFBLnx7(context, labelTextColor2, Mp.RFQ3AA8.textPrimaryStrong));
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                jSMxPLer5 = ((ANa7XE) objSgXstV6).sMxPLer();
                sFMiYaMK94T.uYRSwDm();
                str3 = item.getmName();
                if (str3 == null) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                itemSubtitle = item.getItemSubtitle();
                if (itemSubtitle == null) {
                    itemSubtitle = "";
                }
                str5 = item.getmImageUrl();
                if (str5 == null) {
                    str6 = "";
                } else {
                    str6 = str5;
                }
                if (cta != null) {
                    label = cta.getLabel();
                } else {
                    label = null;
                }
                if (label == null) {
                    label = "";
                }
                String tag2 = item.getTag();
                if (tag2 != null) {
                }
                zEquals = StringsKt.equals(str14, CJRConstants.IN_PROGRESS, true);
                float f11 = aXYSYCVY;
                List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{str4, itemSubtitle, label});
                arrayList = new ArrayList();
                while (r8.hasNext()) {
                    if (!StringsKt.isBlank((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), f11), eszJ2B0a), jSMxPLer7, null, 2, null);
                str7 = str14;
                str8 = label;
                str9 = itemSubtitle;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp2, false, null, null, onItemClick, 7, null), "gmv_streak_card");
                sFMiYaMK94T.rJCQt16(-799757071);
                zMTWLV7 = sFMiYaMK94T.mTWLV(strJoinToString$default);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (zMTWLV7) {
                    objSgXstV7 = new Function1() { // from class: Ap.Lx1jI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return JmXmcSi.bsO5Vo(strJoinToString$default, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new Function1() { // from class: Ap.Lx1jI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return JmXmcSi.bsO5Vo(strJoinToString$default, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhEszJ2B0a2, true, (Function1) objSgXstV7);
                UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                if (zEquals) {
                    sFMiYaMK94T.rJCQt16(-691155116);
                    str12 = strRJCQt16;
                    jqavh5 = jqavh4;
                    jdF33N(str4, jSMxPLer, str9, jSMxPLer2, str6, str8, jSMxPLer3, jSMxPLer4, jSMxPLer5, dhljW(item), yxejkub, rJCQt16, onCtaClick, sFMiYaMK94T, 0, ((i13 << 3) & 896) | 54);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    str10 = str4;
                    str11 = str6;
                    str12 = strRJCQt16;
                    jqavh5 = jqavh4;
                    if (StringsKt.equals(str7, "activated", true)) {
                        sFMiYaMK94T.rJCQt16(-691133123);
                        jAM6dcNA(str10, jSMxPLer, str11, str8, jSMxPLer3, jSMxPLer4, jSMxPLer5, onCtaClick, sFMiYaMK94T, (i13 << 18) & 29360128);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-691121808);
                        egsKh(str10, jSMxPLer, str9, jSMxPLer2, str11, str8, jSMxPLer3, jSMxPLer4, jSMxPLer5, onCtaClick, sFMiYaMK94T, (i13 << 24) & 1879048192);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str13 = str12;
                jqavh2 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                str13 = str2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ap.Bv3FS
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return JmXmcSi.sMxPLer(item, onCtaClick, onItemClick, jqavh2, str13, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        jqavh2 = jqavh;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                str2 = str;
                if (sFMiYaMK94T.mTWLV(str2)) {
                }
                i12 |= i15;
            } else {
                str2 = str;
            }
            i12 |= i15;
        } else {
            str2 = str;
        }
        if ((i12 & 9363) == 9362) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 16) != 0) {
                    jqavh4 = jqavh3;
                    strRJCQt16 = GMtmhHQ.rJCQt16(item);
                    i13 = i12 & (-57345);
                } else {
                    jqavh4 = jqavh3;
                    i13 = i12;
                    strRJCQt16 = str2;
                }
            } else {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 16) != 0) {
                    jqavh4 = jqavh3;
                    strRJCQt16 = GMtmhHQ.rJCQt16(item);
                    i13 = i12 & (-57345);
                } else {
                    jqavh4 = jqavh3;
                    i13 = i12;
                    strRJCQt16 = str2;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1042521119, i13, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.GmvStreakCard (GmvStreakCard.kt:232)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            layout = item.getLayout();
            cta = item.getCta();
            if (layout != null) {
                bgColor = layout.getBgColor();
            } else {
                bgColor = null;
            }
            sFMiYaMK94T.rJCQt16(-799812308);
            zMTWLV = sFMiYaMK94T.mTWLV(bgColor) | ((((57344 & i13) ^ 24576) <= 16384 && sFMiYaMK94T.mTWLV(strRJCQt16)) || (i13 & 24576) == 16384) | sFMiYaMK94T.mTWLV(context);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                if (layout != null) {
                    bgColor2 = layout.getBgColor();
                } else {
                    bgColor2 = null;
                }
                objSgXstV = ANa7XE.rjljd6i(oFBLnx7(context, bgColor2, Mp.RFQ3AA8.surface1));
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                if (layout != null) {
                    bgColor2 = layout.getBgColor();
                } else {
                    bgColor2 = null;
                }
                objSgXstV = ANa7XE.rjljd6i(oFBLnx7(context, bgColor2, Mp.RFQ3AA8.surface1));
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            long jSMxPLer8 = ((ANa7XE) objSgXstV).sMxPLer();
            sFMiYaMK94T.uYRSwDm();
            if (layout != null) {
                nameTextColor = layout.getNameTextColor();
            } else {
                nameTextColor = null;
            }
            sFMiYaMK94T.rJCQt16(-799807787);
            zMTWLV2 = sFMiYaMK94T.mTWLV(nameTextColor) | sFMiYaMK94T.mTWLV(context);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2) {
                if (layout != null) {
                    nameTextColor2 = layout.getNameTextColor();
                } else {
                    nameTextColor2 = null;
                }
                objSgXstV2 = ANa7XE.rjljd6i(oFBLnx7(context, nameTextColor2, Mp.RFQ3AA8.textNeutralStrong));
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                if (layout != null) {
                    nameTextColor2 = layout.getNameTextColor();
                } else {
                    nameTextColor2 = null;
                }
                objSgXstV2 = ANa7XE.rjljd6i(oFBLnx7(context, nameTextColor2, Mp.RFQ3AA8.textNeutralStrong));
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            jSMxPLer = ((ANa7XE) objSgXstV2).sMxPLer();
            sFMiYaMK94T.uYRSwDm();
            String subTitleColor3 = item.getSubTitleColor();
            if (layout != null) {
                titleTextColor = layout.getTitleTextColor();
            } else {
                titleTextColor = null;
            }
            sFMiYaMK94T.rJCQt16(-799802733);
            zMTWLV3 = sFMiYaMK94T.mTWLV(subTitleColor3) | sFMiYaMK94T.mTWLV(titleTextColor) | sFMiYaMK94T.mTWLV(context);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV3) {
                nameTextColor3 = item.getLayout().getNameTextColor();
                if (nameTextColor3 != null) {
                    if (StringsKt.isBlank(nameTextColor3)) {
                        nameTextColor3 = null;
                    }
                    if (nameTextColor3 == null) {
                        if (layout != null) {
                            nameTextColor3 = layout.getTitleTextColor();
                        } else {
                            nameTextColor3 = null;
                        }
                    }
                } else if (layout != null) {
                    nameTextColor3 = layout.getTitleTextColor();
                } else {
                    nameTextColor3 = null;
                }
                objSgXstV3 = ANa7XE.rjljd6i(oFBLnx7(context, nameTextColor3, Mp.RFQ3AA8.textNeutralStrong));
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                nameTextColor3 = item.getLayout().getNameTextColor();
                if (nameTextColor3 != null) {
                    if (StringsKt.isBlank(nameTextColor3)) {
                        nameTextColor3 = null;
                    }
                    if (nameTextColor3 == null) {
                        if (layout != null) {
                            nameTextColor3 = layout.getTitleTextColor();
                        } else {
                            nameTextColor3 = null;
                        }
                    }
                } else if (layout != null) {
                    nameTextColor3 = layout.getTitleTextColor();
                } else {
                    nameTextColor3 = null;
                }
                objSgXstV3 = ANa7XE.rjljd6i(oFBLnx7(context, nameTextColor3, Mp.RFQ3AA8.textNeutralStrong));
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            jSMxPLer2 = ((ANa7XE) objSgXstV3).sMxPLer();
            sFMiYaMK94T.uYRSwDm();
            if (cta != null) {
                bgColor3 = cta.getBgColor();
            } else {
                bgColor3 = null;
            }
            sFMiYaMK94T.rJCQt16(-799794169);
            zMTWLV4 = sFMiYaMK94T.mTWLV(bgColor3) | sFMiYaMK94T.mTWLV(context);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV4) {
                if (cta != null) {
                    bgColor4 = cta.getBgColor();
                } else {
                    bgColor4 = null;
                }
                objSgXstV4 = ANa7XE.rjljd6i(oFBLnx7(context, bgColor4, Mp.RFQ3AA8.backgroundPrimaryWeak));
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                if (cta != null) {
                    bgColor4 = cta.getBgColor();
                } else {
                    bgColor4 = null;
                }
                objSgXstV4 = ANa7XE.rjljd6i(oFBLnx7(context, bgColor4, Mp.RFQ3AA8.backgroundPrimaryWeak));
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            jSMxPLer3 = ((ANa7XE) objSgXstV4).sMxPLer();
            sFMiYaMK94T.uYRSwDm();
            if (cta != null) {
                borderColor = cta.getBorderColor();
            } else {
                borderColor = null;
            }
            sFMiYaMK94T.rJCQt16(-799789811);
            zMTWLV5 = sFMiYaMK94T.mTWLV(borderColor) | sFMiYaMK94T.mTWLV(context);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zMTWLV5) {
                if (cta != null) {
                    borderColor2 = cta.getBorderColor();
                } else {
                    borderColor2 = null;
                }
                objSgXstV5 = ANa7XE.rjljd6i(oFBLnx7(context, borderColor2, Mp.RFQ3AA8.borderPrimaryMedium));
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                if (cta != null) {
                    borderColor2 = cta.getBorderColor();
                } else {
                    borderColor2 = null;
                }
                objSgXstV5 = ANa7XE.rjljd6i(oFBLnx7(context, borderColor2, Mp.RFQ3AA8.borderPrimaryMedium));
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            jSMxPLer4 = ((ANa7XE) objSgXstV5).sMxPLer();
            sFMiYaMK94T.uYRSwDm();
            if (cta != null) {
                labelTextColor = cta.getLabelTextColor();
            } else {
                labelTextColor = null;
            }
            sFMiYaMK94T.rJCQt16(-799785135);
            zMTWLV6 = sFMiYaMK94T.mTWLV(labelTextColor) | sFMiYaMK94T.mTWLV(context);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (zMTWLV6) {
                if (cta != null) {
                    labelTextColor2 = cta.getLabelTextColor();
                } else {
                    labelTextColor2 = null;
                }
                objSgXstV6 = ANa7XE.rjljd6i(oFBLnx7(context, labelTextColor2, Mp.RFQ3AA8.textPrimaryStrong));
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                if (cta != null) {
                    labelTextColor2 = cta.getLabelTextColor();
                } else {
                    labelTextColor2 = null;
                }
                objSgXstV6 = ANa7XE.rjljd6i(oFBLnx7(context, labelTextColor2, Mp.RFQ3AA8.textPrimaryStrong));
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            jSMxPLer5 = ((ANa7XE) objSgXstV6).sMxPLer();
            sFMiYaMK94T.uYRSwDm();
            str3 = item.getmName();
            if (str3 == null) {
                str4 = "";
            } else {
                str4 = str3;
            }
            itemSubtitle = item.getItemSubtitle();
            if (itemSubtitle == null) {
                itemSubtitle = "";
            }
            str5 = item.getmImageUrl();
            if (str5 == null) {
                str6 = "";
            } else {
                str6 = str5;
            }
            if (cta != null) {
                label = cta.getLabel();
            } else {
                label = null;
            }
            if (label == null) {
                label = "";
            }
            String tag3 = item.getTag();
            if (tag3 != null) {
            }
            zEquals = StringsKt.equals(str14, CJRConstants.IN_PROGRESS, true);
            float f12 = aXYSYCVY;
            List listListOf3 = CollectionsKt.listOf((Object[]) new String[]{str4, itemSubtitle, label});
            arrayList = new ArrayList();
            while (r8.hasNext()) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null);
            androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), f12), eszJ2B0a), jSMxPLer8, null, 2, null);
            str7 = str14;
            str8 = label;
            str9 = itemSubtitle;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp3, false, null, null, onItemClick, 7, null), "gmv_streak_card");
            sFMiYaMK94T.rJCQt16(-799757071);
            zMTWLV7 = sFMiYaMK94T.mTWLV(strJoinToString$default);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (zMTWLV7) {
                objSgXstV7 = new Function1() { // from class: Ap.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return JmXmcSi.bsO5Vo(strJoinToString$default, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV7);
            } else {
                objSgXstV7 = new Function1() { // from class: Ap.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return JmXmcSi.bsO5Vo(strJoinToString$default, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhEszJ2B0a3, true, (Function1) objSgXstV7);
            UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            if (zEquals) {
                sFMiYaMK94T.rJCQt16(-691155116);
                str12 = strRJCQt16;
                jqavh5 = jqavh4;
                jdF33N(str4, jSMxPLer, str9, jSMxPLer2, str6, str8, jSMxPLer3, jSMxPLer4, jSMxPLer5, dhljW(item), yxejkub, rJCQt16, onCtaClick, sFMiYaMK94T, 0, ((i13 << 3) & 896) | 54);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.uYRSwDm();
            } else {
                str10 = str4;
                str11 = str6;
                str12 = strRJCQt16;
                jqavh5 = jqavh4;
                if (StringsKt.equals(str7, "activated", true)) {
                    sFMiYaMK94T.rJCQt16(-691133123);
                    jAM6dcNA(str10, jSMxPLer, str11, str8, jSMxPLer3, jSMxPLer4, jSMxPLer5, onCtaClick, sFMiYaMK94T, (i13 << 18) & 29360128);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-691121808);
                    egsKh(str10, jSMxPLer, str9, jSMxPLer2, str11, str8, jSMxPLer3, jSMxPLer4, jSMxPLer5, onCtaClick, sFMiYaMK94T, (i13 << 24) & 1879048192);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                }
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str13 = str12;
            jqavh2 = jqavh5;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 16) != 0) {
                    jqavh4 = jqavh3;
                    strRJCQt16 = GMtmhHQ.rJCQt16(item);
                    i13 = i12 & (-57345);
                } else {
                    jqavh4 = jqavh3;
                    i13 = i12;
                    strRJCQt16 = str2;
                }
            } else {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 16) != 0) {
                    jqavh4 = jqavh3;
                    strRJCQt16 = GMtmhHQ.rJCQt16(item);
                    i13 = i12 & (-57345);
                } else {
                    jqavh4 = jqavh3;
                    i13 = i12;
                    strRJCQt16 = str2;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1042521119, i13, -1, "net.one97.paytm.v2.features.composewidgets.gmvstreak.GmvStreakCard (GmvStreakCard.kt:232)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            layout = item.getLayout();
            cta = item.getCta();
            if (layout != null) {
                bgColor = layout.getBgColor();
            } else {
                bgColor = null;
            }
            sFMiYaMK94T.rJCQt16(-799812308);
            zMTWLV = sFMiYaMK94T.mTWLV(bgColor) | ((((57344 & i13) ^ 24576) <= 16384 && sFMiYaMK94T.mTWLV(strRJCQt16)) || (i13 & 24576) == 16384) | sFMiYaMK94T.mTWLV(context);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                if (layout != null) {
                    bgColor2 = layout.getBgColor();
                } else {
                    bgColor2 = null;
                }
                objSgXstV = ANa7XE.rjljd6i(oFBLnx7(context, bgColor2, Mp.RFQ3AA8.surface1));
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                if (layout != null) {
                    bgColor2 = layout.getBgColor();
                } else {
                    bgColor2 = null;
                }
                objSgXstV = ANa7XE.rjljd6i(oFBLnx7(context, bgColor2, Mp.RFQ3AA8.surface1));
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            long jSMxPLer9 = ((ANa7XE) objSgXstV).sMxPLer();
            sFMiYaMK94T.uYRSwDm();
            if (layout != null) {
                nameTextColor = layout.getNameTextColor();
            } else {
                nameTextColor = null;
            }
            sFMiYaMK94T.rJCQt16(-799807787);
            zMTWLV2 = sFMiYaMK94T.mTWLV(nameTextColor) | sFMiYaMK94T.mTWLV(context);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2) {
                if (layout != null) {
                    nameTextColor2 = layout.getNameTextColor();
                } else {
                    nameTextColor2 = null;
                }
                objSgXstV2 = ANa7XE.rjljd6i(oFBLnx7(context, nameTextColor2, Mp.RFQ3AA8.textNeutralStrong));
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                if (layout != null) {
                    nameTextColor2 = layout.getNameTextColor();
                } else {
                    nameTextColor2 = null;
                }
                objSgXstV2 = ANa7XE.rjljd6i(oFBLnx7(context, nameTextColor2, Mp.RFQ3AA8.textNeutralStrong));
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            jSMxPLer = ((ANa7XE) objSgXstV2).sMxPLer();
            sFMiYaMK94T.uYRSwDm();
            String subTitleColor4 = item.getSubTitleColor();
            if (layout != null) {
                titleTextColor = layout.getTitleTextColor();
            } else {
                titleTextColor = null;
            }
            sFMiYaMK94T.rJCQt16(-799802733);
            zMTWLV3 = sFMiYaMK94T.mTWLV(subTitleColor4) | sFMiYaMK94T.mTWLV(titleTextColor) | sFMiYaMK94T.mTWLV(context);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV3) {
                nameTextColor3 = item.getLayout().getNameTextColor();
                if (nameTextColor3 != null) {
                    if (StringsKt.isBlank(nameTextColor3)) {
                        nameTextColor3 = null;
                    }
                    if (nameTextColor3 == null) {
                        if (layout != null) {
                            nameTextColor3 = layout.getTitleTextColor();
                        } else {
                            nameTextColor3 = null;
                        }
                    }
                } else if (layout != null) {
                    nameTextColor3 = layout.getTitleTextColor();
                } else {
                    nameTextColor3 = null;
                }
                objSgXstV3 = ANa7XE.rjljd6i(oFBLnx7(context, nameTextColor3, Mp.RFQ3AA8.textNeutralStrong));
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                nameTextColor3 = item.getLayout().getNameTextColor();
                if (nameTextColor3 != null) {
                    if (StringsKt.isBlank(nameTextColor3)) {
                        nameTextColor3 = null;
                    }
                    if (nameTextColor3 == null) {
                        if (layout != null) {
                            nameTextColor3 = layout.getTitleTextColor();
                        } else {
                            nameTextColor3 = null;
                        }
                    }
                } else if (layout != null) {
                    nameTextColor3 = layout.getTitleTextColor();
                } else {
                    nameTextColor3 = null;
                }
                objSgXstV3 = ANa7XE.rjljd6i(oFBLnx7(context, nameTextColor3, Mp.RFQ3AA8.textNeutralStrong));
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            jSMxPLer2 = ((ANa7XE) objSgXstV3).sMxPLer();
            sFMiYaMK94T.uYRSwDm();
            if (cta != null) {
                bgColor3 = cta.getBgColor();
            } else {
                bgColor3 = null;
            }
            sFMiYaMK94T.rJCQt16(-799794169);
            zMTWLV4 = sFMiYaMK94T.mTWLV(bgColor3) | sFMiYaMK94T.mTWLV(context);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV4) {
                if (cta != null) {
                    bgColor4 = cta.getBgColor();
                } else {
                    bgColor4 = null;
                }
                objSgXstV4 = ANa7XE.rjljd6i(oFBLnx7(context, bgColor4, Mp.RFQ3AA8.backgroundPrimaryWeak));
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                if (cta != null) {
                    bgColor4 = cta.getBgColor();
                } else {
                    bgColor4 = null;
                }
                objSgXstV4 = ANa7XE.rjljd6i(oFBLnx7(context, bgColor4, Mp.RFQ3AA8.backgroundPrimaryWeak));
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            jSMxPLer3 = ((ANa7XE) objSgXstV4).sMxPLer();
            sFMiYaMK94T.uYRSwDm();
            if (cta != null) {
                borderColor = cta.getBorderColor();
            } else {
                borderColor = null;
            }
            sFMiYaMK94T.rJCQt16(-799789811);
            zMTWLV5 = sFMiYaMK94T.mTWLV(borderColor) | sFMiYaMK94T.mTWLV(context);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zMTWLV5) {
                if (cta != null) {
                    borderColor2 = cta.getBorderColor();
                } else {
                    borderColor2 = null;
                }
                objSgXstV5 = ANa7XE.rjljd6i(oFBLnx7(context, borderColor2, Mp.RFQ3AA8.borderPrimaryMedium));
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                if (cta != null) {
                    borderColor2 = cta.getBorderColor();
                } else {
                    borderColor2 = null;
                }
                objSgXstV5 = ANa7XE.rjljd6i(oFBLnx7(context, borderColor2, Mp.RFQ3AA8.borderPrimaryMedium));
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            jSMxPLer4 = ((ANa7XE) objSgXstV5).sMxPLer();
            sFMiYaMK94T.uYRSwDm();
            if (cta != null) {
                labelTextColor = cta.getLabelTextColor();
            } else {
                labelTextColor = null;
            }
            sFMiYaMK94T.rJCQt16(-799785135);
            zMTWLV6 = sFMiYaMK94T.mTWLV(labelTextColor) | sFMiYaMK94T.mTWLV(context);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (zMTWLV6) {
                if (cta != null) {
                    labelTextColor2 = cta.getLabelTextColor();
                } else {
                    labelTextColor2 = null;
                }
                objSgXstV6 = ANa7XE.rjljd6i(oFBLnx7(context, labelTextColor2, Mp.RFQ3AA8.textPrimaryStrong));
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                if (cta != null) {
                    labelTextColor2 = cta.getLabelTextColor();
                } else {
                    labelTextColor2 = null;
                }
                objSgXstV6 = ANa7XE.rjljd6i(oFBLnx7(context, labelTextColor2, Mp.RFQ3AA8.textPrimaryStrong));
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            jSMxPLer5 = ((ANa7XE) objSgXstV6).sMxPLer();
            sFMiYaMK94T.uYRSwDm();
            str3 = item.getmName();
            if (str3 == null) {
                str4 = "";
            } else {
                str4 = str3;
            }
            itemSubtitle = item.getItemSubtitle();
            if (itemSubtitle == null) {
                itemSubtitle = "";
            }
            str5 = item.getmImageUrl();
            if (str5 == null) {
                str6 = "";
            } else {
                str6 = str5;
            }
            if (cta != null) {
                label = cta.getLabel();
            } else {
                label = null;
            }
            if (label == null) {
                label = "";
            }
            String tag4 = item.getTag();
            if (tag4 != null) {
            }
            zEquals = StringsKt.equals(str14, CJRConstants.IN_PROGRESS, true);
            float f13 = aXYSYCVY;
            List listListOf4 = CollectionsKt.listOf((Object[]) new String[]{str4, itemSubtitle, label});
            arrayList = new ArrayList();
            while (r8.hasNext()) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null);
            androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), f13), eszJ2B0a), jSMxPLer9, null, 2, null);
            str7 = str14;
            str8 = label;
            str9 = itemSubtitle;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp4, false, null, null, onItemClick, 7, null), "gmv_streak_card");
            sFMiYaMK94T.rJCQt16(-799757071);
            zMTWLV7 = sFMiYaMK94T.mTWLV(strJoinToString$default);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (zMTWLV7) {
                objSgXstV7 = new Function1() { // from class: Ap.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return JmXmcSi.bsO5Vo(strJoinToString$default, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV7);
            } else {
                objSgXstV7 = new Function1() { // from class: Ap.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return JmXmcSi.bsO5Vo(strJoinToString$default, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K4 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhEszJ2B0a4, true, (Function1) objSgXstV7);
            UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K4);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR4.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR4.dUI84());
            function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            if (zEquals) {
                sFMiYaMK94T.rJCQt16(-691155116);
                str12 = strRJCQt16;
                jqavh5 = jqavh4;
                jdF33N(str4, jSMxPLer, str9, jSMxPLer2, str6, str8, jSMxPLer3, jSMxPLer4, jSMxPLer5, dhljW(item), yxejkub, rJCQt16, onCtaClick, sFMiYaMK94T, 0, ((i13 << 3) & 896) | 54);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.uYRSwDm();
            } else {
                str10 = str4;
                str11 = str6;
                str12 = strRJCQt16;
                jqavh5 = jqavh4;
                if (StringsKt.equals(str7, "activated", true)) {
                    sFMiYaMK94T.rJCQt16(-691133123);
                    jAM6dcNA(str10, jSMxPLer, str11, str8, jSMxPLer3, jSMxPLer4, jSMxPLer5, onCtaClick, sFMiYaMK94T, (i13 << 18) & 29360128);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-691121808);
                    egsKh(str10, jSMxPLer, str9, jSMxPLer2, str11, str8, jSMxPLer3, jSMxPLer4, jSMxPLer5, onCtaClick, sFMiYaMK94T, (i13 << 24) & 1879048192);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                }
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str13 = str12;
            jqavh2 = jqavh5;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ap.Bv3FS
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return JmXmcSi.sMxPLer(item, onCtaClick, onItemClick, jqavh2, str13, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit nyeBEo(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, "Loading");
        return Unit.INSTANCE;
    }

    public static final long oFBLnx7(Context context, String str, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        ANa7XE aNa7XEAkPTh9t = akPTh9t(str);
        if (aNa7XEAkPTh9t != null) {
            return aNa7XEAkPTh9t.sMxPLer();
        }
        try {
            return androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(((long) Yc.XbU7b.eszJ2B0a.aXYSYCVY(context, i10, "")) & 4294967295L);
        } catch (Throwable unused) {
            return ANa7XE.aXYSYCVY.osx7Pl0E();
        }
    }

    public static final float oqgjooY() {
        return fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(oZ7qYn / 2) + qLLw0g) + zPJpxWz);
    }

    public static final Unit oyaOvpOs(String str, long j10, String str2, String str3, long j11, long j12, long j13, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        jAM6dcNA(str, j10, str2, str3, j11, j12, j13, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final float pXVfQS(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return 0.0f;
        }
        List list = SequencesKt.toList(SequencesKt.mapNotNull(Regex.findAll$default(new Regex("[\\d,]+(?:\\.\\d+)?"), StringsKt.replace$default(str, ",", "", false, 4, (Object) null), 0, 2, null), new Function1() { // from class: Ap.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JmXmcSi.baBvqf((MatchResult) obj);
            }
        }));
        if (list.size() < 2) {
            return 0.0f;
        }
        float fFloatValue = ((Number) list.get(1)).floatValue();
        if (fFloatValue <= 0.0f) {
            return 0.0f;
        }
        return RangesKt.coerceIn(((Number) list.get(0)).floatValue() / fFloatValue, 0.0f, 1.0f);
    }

    public static final Unit rtsRj(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.oyaOvpOs(semantics);
        return Unit.INSTANCE;
    }

    public static final Unit sMxPLer(Item item, Function0 function0, Function0 function1, androidx.compose.ui.JQAVH jqavh, String str, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        n84TFkA9(item, function0, function1, jqavh, str, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit sVizei(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR sgXstV(String str, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context).aXYSYCVY(), str, null, 2, null).pwNLHN6(false);
    }

    public static final Float wZvYQ(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return StringsKt.toFloatOrNull(StringsKt.trim((CharSequence) StringsKt.replace$default(str, ",", "", false, 4, (Object) null)).toString());
    }

    public static final Unit wtGiK9b(androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        mK94T(jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit ydGaB1bU(String str, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        f4bPf(str, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit z3luKc(String str, long j10, String str2, long j11, String str3, String str4, long j12, long j13, long j14, float f10, long j15, long j16, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        jdF33N(str, j10, str2, j11, str3, str4, j12, j13, j14, f10, j15, j16, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), FOuNY.eszJ2B0a(i11));
        return Unit.INSTANCE;
    }

    public static final Float zlPyDfl(String str, String str2) {
        Float fWZvYQ = wZvYQ(str);
        if (fWZvYQ != null) {
            float fFloatValue = fWZvYQ.floatValue();
            Float fWZvYQ2 = wZvYQ(str2);
            if (fWZvYQ2 != null) {
                float fFloatValue2 = fWZvYQ2.floatValue();
                if (fFloatValue2 <= 0.0f) {
                    return null;
                }
                return Float.valueOf(RangesKt.coerceIn(fFloatValue / fFloatValue2, 0.0f, 1.0f));
            }
        }
        return null;
    }
}
