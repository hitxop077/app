package net.one97.paytm.passbook.v2.util;

import androidx.compose.animation.core.ZKBAd;
import androidx.compose.foundation.CPitRVD;
import androidx.compose.foundation.VaiTyLF;
import androidx.compose.material.IDClkQ0;
import androidx.compose.runtime.AliKj1I;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.layout.BcXKTU;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import androidx.compose.ui.layout.Wg91SLQ;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class U080F {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(90);
    public static final androidx.compose.animation.core.HicDZW aXYSYCVY = androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, ZKBAd.zDWsfFRp(), 2, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ int fdmP9GD;
        public final /* synthetic */ Function2 gmzPK;
        public final /* synthetic */ float njNibPNp;
        public final /* synthetic */ float vo5p9AUA;
        public final /* synthetic */ Function3 xINpNt2d;
        public final /* synthetic */ Function2 zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ Function3 njNibPNp;
            public final /* synthetic */ List vo5p9AUA;

            public MY3jR(Function3 function3, List list) {
                this.njNibPNp = function3;
                this.vo5p9AUA = list;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1909688215, i10, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PassbookCustomScrollableTabRow.kt:131)");
                }
                this.njNibPNp.invoke(this.vo5p9AUA, sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public AAnYcst(float f10, float f11, Function2 function2, Function2 function3, Function3 function4, int i10) {
            this.njNibPNp = f10;
            this.vo5p9AUA = f11;
            this.gmzPK = function2;
            this.zYD7SXW6 = function3;
            this.xINpNt2d = function4;
            this.fdmP9GD = i10;
        }

        public static final Unit ivfTYNl(int i10, List list, Wg91SLQ wg91SLQ, Function2 function2, NUIvmoc nUIvmoc, int i11, fxz8mb.AAnYcst aAnYcst, Ref.IntRef intRef, Ref.IntRef intRef2, Function3 function3, CuakH3s9.MY3jR mY3jR) {
            CuakH3s9.MY3jR layout = mY3jR;
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            int iYeAakhkZ = i10;
            while (it2.hasNext()) {
                CuakH3s9 cuakH3s9 = (CuakH3s9) it2.next();
                CuakH3s9.MY3jR.uTIfLNK0(layout, cuakH3s9, iYeAakhkZ, 0, 0.0f, 4, null);
                arrayList.add(new O5Z56VT6(wg91SLQ.n84TFkA9(iYeAakhkZ), wg91SLQ.n84TFkA9(cuakH3s9.yeAakhkZ()), null));
                iYeAakhkZ += cuakH3s9.yeAakhkZ();
                layout = mY3jR;
            }
            for (QChIE25g qChIE25g : wg91SLQ.tV9jQB5(XR9Xco.Divider, function2)) {
                long jJAM6dcNA = aAnYcst.jAM6dcNA();
                int i12 = intRef.element;
                CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.AAnYcst.zDWsfFRp(jJAM6dcNA, i12, i12, 0, 0, 8, null));
                CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s9PIeOLUO0, 0, intRef2.element - cuakH3s9PIeOLUO0.sxIF4R1(), 0.0f, 4, null);
            }
            Iterator it3 = wg91SLQ.tV9jQB5(XR9Xco.Indicator, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1909688215, true, new MY3jR(function3, arrayList))).iterator();
            while (it3.hasNext()) {
                CuakH3s9.MY3jR.uTIfLNK0(mY3jR, ((QChIE25g) it3.next()).pIeOLUO0(fxz8mb.AAnYcst.aXYSYCVY.eLbhX59K(intRef.element, intRef2.element)), 0, 0, 0.0f, 4, null);
            }
            nUIvmoc.eLbhX59K(wg91SLQ, i10, arrayList, i11);
            return Unit.INSTANCE;
        }

        public static final O0DWnU zDWsfFRp(float f10, float f11, Function2 function2, final Function2 function3, final NUIvmoc nUIvmoc, final int i10, final Function3 function4, final Wg91SLQ SubcomposeLayout, final fxz8mb.AAnYcst aAnYcst) {
            Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
            int iE0iijGfH = SubcomposeLayout.e0iijGfH(f10);
            final int iE0iijGfH2 = SubcomposeLayout.e0iijGfH(f11);
            long jZDWsfFRp = fxz8mb.AAnYcst.zDWsfFRp(aAnYcst.jAM6dcNA(), iE0iijGfH, 0, 0, 0, 14, null);
            List listTV9jQB5 = SubcomposeLayout.tV9jQB5(XR9Xco.Tabs, function2);
            final ArrayList<CuakH3s9> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTV9jQB5, 10));
            Iterator it2 = listTV9jQB5.iterator();
            while (it2.hasNext()) {
                arrayList.add(((QChIE25g) it2.next()).pIeOLUO0(jZDWsfFRp));
            }
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = iE0iijGfH2 * 2;
            final Ref.IntRef intRef2 = new Ref.IntRef();
            for (CuakH3s9 cuakH3s9 : arrayList) {
                intRef.element += cuakH3s9.yeAakhkZ();
                intRef2.element = Math.max(intRef2.element, cuakH3s9.sxIF4R1());
            }
            return QLaNltKD.fJF5ikJ(SubcomposeLayout, intRef.element, intRef2.element, null, new Function1() { // from class: net.one97.paytm.passbook.v2.util.Gyx10a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return U080F.AAnYcst.ivfTYNl(iE0iijGfH2, arrayList, SubcomposeLayout, function3, nUIvmoc, i10, aAnYcst, intRef, intRef2, function4, (CuakH3s9.MY3jR) obj);
                }
            }, 4, null);
        }

        public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2036093232, i10, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow.<anonymous> (PassbookCustomScrollableTabRow.kt:75)");
            }
            CPitRVD cPitRVDELbhX59K = VaiTyLF.eLbhX59K(0, sFMiYa, 0, 1);
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                Object aliKj1I = new AliKj1I(CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYa));
                sFMiYa.z3luKc(aliKj1I);
                objSgXstV = aliKj1I;
            }
            kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((AliKj1I) objSgXstV).eszJ2B0a();
            sFMiYa.rJCQt16(301944662);
            boolean zMTWLV = sFMiYa.mTWLV(cPitRVDELbhX59K) | sFMiYa.mTWLV(qLaNltKDEszJ2B0a);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new NUIvmoc(cPitRVDELbhX59K, qLaNltKDEszJ2B0a);
                sFMiYa.z3luKc(objSgXstV2);
            }
            final NUIvmoc nUIvmoc = (NUIvmoc) objSgXstV2;
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.ui.draw.GU39Hcg.aXYSYCVY(androidx.compose.foundation.selection.MY3jR.eszJ2B0a(VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.oZ7qYn(), false, 2, null), cPitRVDELbhX59K, false, null, false, 14, null)));
            sFMiYa.rJCQt16(301960791);
            boolean zOyaOvpOs = sFMiYa.oyaOvpOs(this.njNibPNp) | sFMiYa.oyaOvpOs(this.vo5p9AUA) | sFMiYa.mTWLV(this.gmzPK) | sFMiYa.mTWLV(this.zYD7SXW6) | sFMiYa.mTWLV(this.xINpNt2d) | sFMiYa.aNB31q(nUIvmoc) | sFMiYa.n84TFkA9(this.fdmP9GD);
            final float f10 = this.njNibPNp;
            final float f11 = this.vo5p9AUA;
            final Function2 function2 = this.gmzPK;
            final Function2 function3 = this.zYD7SXW6;
            final int i11 = this.fdmP9GD;
            final Function3 function4 = this.xINpNt2d;
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zOyaOvpOs || objSgXstV3 == mY3jR.eszJ2B0a()) {
                Object obj = new Function2() { // from class: net.one97.paytm.passbook.v2.util.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return U080F.AAnYcst.zDWsfFRp(f10, f11, function2, function3, nUIvmoc, i11, function4, (Wg91SLQ) obj2, (fxz8mb.AAnYcst) obj3);
                    }
                };
                sFMiYa.z3luKc(obj);
                objSgXstV3 = obj;
            }
            sFMiYa.uYRSwDm();
            BcXKTU.eszJ2B0a(jqavhAXYSYCVY, (Function2) objSgXstV3, sFMiYa, 0, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eLbhX59K((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ int njNibPNp;

        public MY3jR(int i10) {
            this.njNibPNp = i10;
        }

        public final void eszJ2B0a(List tabPositions, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2089306503, i10, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow.<anonymous> (PassbookCustomScrollableTabRow.kt:56)");
            }
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            jg4Z0Io9.ivfTYNl(jg4Z0Io9.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, (O5Z56VT6) tabPositions.get(this.njNibPNp)), 0.0f, 0L, sFMiYa, 3072, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((List) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0134  */
    /* JADX WARN: Code duplicated, block: B:106:0x013f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0178  */
    /* JADX WARN: Code duplicated, block: B:116:0x017d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0182  */
    /* JADX WARN: Code duplicated, block: B:119:0x0189  */
    /* JADX WARN: Code duplicated, block: B:122:0x018e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0199  */
    /* JADX WARN: Code duplicated, block: B:125:0x019d  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:131:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:136:0x01de  */
    /* JADX WARN: Code duplicated, block: B:139:0x0220  */
    /* JADX WARN: Code duplicated, block: B:143:0x0232  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:91:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x0105  */
    /* JADX WARN: Code duplicated, block: B:95:0x010b  */
    /* JADX WARN: Code duplicated, block: B:96:0x010e  */
    public static final void aXYSYCVY(final int i10, androidx.compose.ui.JQAVH jqavh, float f10, long j10, long j11, float f11, Function3 function3, Function2 function2, final Function2 tabs, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        int i14;
        float f12;
        int i15;
        int i16;
        long j12;
        int i17;
        long jAXYSYCVY;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        long jIvfTYNl;
        int i26;
        float fDUI84;
        Function3 function3IvfTYNl;
        Function2 function2EszJ2B0a;
        long j13;
        int i27;
        long j14;
        androidx.compose.ui.JQAVH jqavh3;
        int i28;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final Function2 function4;
        final float f13;
        final Function3 function5;
        final float f14;
        final androidx.compose.ui.JQAVH jqavh4;
        final long j15;
        final long j16;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1986718740);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.n84TFkA9(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i29 = i12 & 2;
        if (i29 == 0) {
            if ((i11 & 48) == 0) {
                jqavh2 = jqavh;
                i13 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 != 0) {
                if ((i11 & 384) == 0) {
                    f12 = f10;
                    if (sFMiYaMK94T.oyaOvpOs(f12)) {
                        i15 = 256;
                    } else {
                        i15 = 128;
                    }
                    i13 |= i15;
                }
                i16 = i12 & 8;
                if (i16 != 0) {
                    if ((i11 & 3072) == 0) {
                        j12 = j10;
                        if (sFMiYaMK94T.bsO5Vo(j12)) {
                            i17 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i17 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i13 |= i17;
                    }
                    if ((i11 & 24576) == 0) {
                        if ((i12 & 16) == 0) {
                            jAXYSYCVY = j11;
                            int i30 = sFMiYaMK94T.bsO5Vo(jAXYSYCVY) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                            i13 |= i30;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        i13 |= i30;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    i18 = i12 & 32;
                    if (i18 != 0) {
                        i13 |= 196608;
                    } else if ((i11 & 196608) == 0) {
                        if (sFMiYaMK94T.oyaOvpOs(f11)) {
                            i19 = 131072;
                        } else {
                            i19 = 65536;
                        }
                        i13 |= i19;
                    }
                    i20 = i12 & 64;
                    if (i20 != 0) {
                        i13 |= 1572864;
                    } else if ((i11 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(function3)) {
                            i21 = 1048576;
                        } else {
                            i21 = 524288;
                        }
                        i13 |= i21;
                    }
                    i22 = i12 & 128;
                    if (i22 != 0) {
                        if ((i11 & 12582912) == 0) {
                            if (sFMiYaMK94T.aNB31q(function2)) {
                                i23 = 8388608;
                            } else {
                                i23 = 4194304;
                            }
                            i13 |= i23;
                        }
                        if ((i12 & 256) != 0) {
                            i13 |= 100663296;
                        } else if ((i11 & 100663296) == 0) {
                            if (sFMiYaMK94T.aNB31q(tabs)) {
                                i24 = 67108864;
                            } else {
                                i24 = 33554432;
                            }
                            i13 |= i24;
                        }
                        i25 = i13;
                        if ((38347923 & i13) == 38347922 || !sFMiYaMK94T.aXYSYCVY()) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i11 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                                if (i29 != 0) {
                                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                }
                                if (i14 != 0) {
                                    f12 = eszJ2B0a;
                                }
                                if (i16 != 0) {
                                    jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                                } else {
                                    jIvfTYNl = j12;
                                }
                                if ((i12 & 16) != 0) {
                                    jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                    i26 = i25 & (-57345);
                                } else {
                                    i26 = i25;
                                }
                                if (i18 != 0) {
                                    fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                                } else {
                                    fDUI84 = f11;
                                }
                                if (i20 != 0) {
                                    function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                                } else {
                                    function3IvfTYNl = function3;
                                }
                                if (i22 != 0) {
                                    function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                                } else {
                                    function2EszJ2B0a = function2;
                                }
                                j13 = jIvfTYNl;
                                i27 = -1986718740;
                                j14 = jAXYSYCVY;
                                jqavh3 = jqavh2;
                                i28 = i26;
                            } else {
                                sFMiYaMK94T.qLLw0g();
                                if ((i12 & 16) != 0) {
                                    fDUI84 = f11;
                                    function3IvfTYNl = function3;
                                    j13 = j12;
                                    i27 = -1986718740;
                                    j14 = jAXYSYCVY;
                                    jqavh3 = jqavh2;
                                    i28 = i25 & (-57345);
                                    function2EszJ2B0a = function2;
                                } else {
                                    fDUI84 = f11;
                                    function3IvfTYNl = function3;
                                    function2EszJ2B0a = function2;
                                    j13 = j12;
                                    i27 = -1986718740;
                                    j14 = jAXYSYCVY;
                                    jqavh3 = jqavh2;
                                    i28 = i25;
                                }
                            }
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                            }
                            int i31 = i28 >> 3;
                            sFMiYa2 = sFMiYaMK94T;
                            IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i31 & 14) | 1572864 | (i31 & 896) | (i31 & 7168), 50);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            function4 = function2EszJ2B0a;
                            f13 = fDUI84;
                            function5 = function3IvfTYNl;
                            f14 = f12;
                            jqavh4 = jqavh3;
                            j15 = j13;
                            j16 = j14;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            f13 = f11;
                            sFMiYa2 = sFMiYaMK94T;
                            jqavh4 = jqavh2;
                            f14 = f12;
                            j15 = j12;
                            j16 = jAXYSYCVY;
                            function5 = function3;
                            function4 = function2;
                        }
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 12582912;
                    if ((i12 & 256) != 0) {
                        i13 |= 100663296;
                    } else if ((i11 & 100663296) == 0) {
                        if (sFMiYaMK94T.aNB31q(tabs)) {
                            i24 = 67108864;
                        } else {
                            i24 = 33554432;
                        }
                        i13 |= i24;
                    }
                    i25 = i13;
                    if ((38347923 & i13) == 38347922) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i11 & 1) != 0) {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        } else {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                        }
                        int i32 = i28 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i32 & 14) | 1572864 | (i32 & 896) | (i32 & 7168), 50);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function4 = function2EszJ2B0a;
                        f13 = fDUI84;
                        function5 = function3IvfTYNl;
                        f14 = f12;
                        jqavh4 = jqavh3;
                        j15 = j13;
                        j16 = j14;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i11 & 1) != 0) {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        } else {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                        }
                        int i33 = i28 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i33 & 14) | 1572864 | (i33 & 896) | (i33 & 7168), 50);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function4 = function2EszJ2B0a;
                        f13 = fDUI84;
                        function5 = function3IvfTYNl;
                        f14 = f12;
                        jqavh4 = jqavh3;
                        j15 = j13;
                        j16 = j14;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 3072;
                j12 = j10;
                if ((i11 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        jAXYSYCVY = j11;
                        if (sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) {
                        }
                        i13 |= i30;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    i13 |= i30;
                } else {
                    jAXYSYCVY = j11;
                }
                i18 = i12 & 32;
                if (i18 != 0) {
                    i13 |= 196608;
                } else if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f11)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i13 |= i19;
                }
                i20 = i12 & 64;
                if (i20 != 0) {
                    i13 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i13 |= i21;
                }
                i22 = i12 & 128;
                if (i22 != 0) {
                    if ((i11 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i23 = 8388608;
                        } else {
                            i23 = 4194304;
                        }
                        i13 |= i23;
                    }
                    if ((i12 & 256) != 0) {
                        i13 |= 100663296;
                    } else if ((i11 & 100663296) == 0) {
                        if (sFMiYaMK94T.aNB31q(tabs)) {
                            i24 = 67108864;
                        } else {
                            i24 = 33554432;
                        }
                        i13 |= i24;
                    }
                    i25 = i13;
                    if ((38347923 & i13) == 38347922) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i11 & 1) != 0) {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        } else {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                        }
                        int i34 = i28 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i34 & 14) | 1572864 | (i34 & 896) | (i34 & 7168), 50);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function4 = function2EszJ2B0a;
                        f13 = fDUI84;
                        function5 = function3IvfTYNl;
                        f14 = f12;
                        jqavh4 = jqavh3;
                        j15 = j13;
                        j16 = j14;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i11 & 1) != 0) {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        } else {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                        }
                        int i35 = i28 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i35 & 14) | 1572864 | (i35 & 896) | (i35 & 7168), 50);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function4 = function2EszJ2B0a;
                        f13 = fDUI84;
                        function5 = function3IvfTYNl;
                        f14 = f12;
                        jqavh4 = jqavh3;
                        j15 = j13;
                        j16 = j14;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 12582912;
                if ((i12 & 256) != 0) {
                    i13 |= 100663296;
                } else if ((i11 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(tabs)) {
                        i24 = 67108864;
                    } else {
                        i24 = 33554432;
                    }
                    i13 |= i24;
                }
                i25 = i13;
                if ((38347923 & i13) == 38347922) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    } else {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                    }
                    int i36 = i28 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i36 & 14) | 1572864 | (i36 & 896) | (i36 & 7168), 50);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function2EszJ2B0a;
                    f13 = fDUI84;
                    function5 = function3IvfTYNl;
                    f14 = f12;
                    jqavh4 = jqavh3;
                    j15 = j13;
                    j16 = j14;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    } else {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                    }
                    int i37 = i28 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i37 & 14) | 1572864 | (i37 & 896) | (i37 & 7168), 50);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function2EszJ2B0a;
                    f13 = fDUI84;
                    function5 = function3IvfTYNl;
                    f14 = f12;
                    jqavh4 = jqavh3;
                    j15 = j13;
                    j16 = j14;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 384;
            f12 = f10;
            i16 = i12 & 8;
            if (i16 != 0) {
                if ((i11 & 3072) == 0) {
                    j12 = j10;
                    if (sFMiYaMK94T.bsO5Vo(j12)) {
                        i17 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i17 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i13 |= i17;
                }
                if ((i11 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        jAXYSYCVY = j11;
                        if (sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) {
                        }
                        i13 |= i30;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    i13 |= i30;
                } else {
                    jAXYSYCVY = j11;
                }
                i18 = i12 & 32;
                if (i18 != 0) {
                    i13 |= 196608;
                } else if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f11)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i13 |= i19;
                }
                i20 = i12 & 64;
                if (i20 != 0) {
                    i13 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i13 |= i21;
                }
                i22 = i12 & 128;
                if (i22 != 0) {
                    if ((i11 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i23 = 8388608;
                        } else {
                            i23 = 4194304;
                        }
                        i13 |= i23;
                    }
                    if ((i12 & 256) != 0) {
                        i13 |= 100663296;
                    } else if ((i11 & 100663296) == 0) {
                        if (sFMiYaMK94T.aNB31q(tabs)) {
                            i24 = 67108864;
                        } else {
                            i24 = 33554432;
                        }
                        i13 |= i24;
                    }
                    i25 = i13;
                    if ((38347923 & i13) == 38347922) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i11 & 1) != 0) {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        } else {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                        }
                        int i38 = i28 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i38 & 14) | 1572864 | (i38 & 896) | (i38 & 7168), 50);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function4 = function2EszJ2B0a;
                        f13 = fDUI84;
                        function5 = function3IvfTYNl;
                        f14 = f12;
                        jqavh4 = jqavh3;
                        j15 = j13;
                        j16 = j14;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i11 & 1) != 0) {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        } else {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                        }
                        int i39 = i28 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i39 & 14) | 1572864 | (i39 & 896) | (i39 & 7168), 50);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function4 = function2EszJ2B0a;
                        f13 = fDUI84;
                        function5 = function3IvfTYNl;
                        f14 = f12;
                        jqavh4 = jqavh3;
                        j15 = j13;
                        j16 = j14;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 12582912;
                if ((i12 & 256) != 0) {
                    i13 |= 100663296;
                } else if ((i11 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(tabs)) {
                        i24 = 67108864;
                    } else {
                        i24 = 33554432;
                    }
                    i13 |= i24;
                }
                i25 = i13;
                if ((38347923 & i13) == 38347922) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    } else {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                    }
                    int i310 = i28 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i310 & 14) | 1572864 | (i310 & 896) | (i310 & 7168), 50);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function2EszJ2B0a;
                    f13 = fDUI84;
                    function5 = function3IvfTYNl;
                    f14 = f12;
                    jqavh4 = jqavh3;
                    j15 = j13;
                    j16 = j14;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    } else {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                    }
                    int i311 = i28 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i311 & 14) | 1572864 | (i311 & 896) | (i311 & 7168), 50);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function2EszJ2B0a;
                    f13 = fDUI84;
                    function5 = function3IvfTYNl;
                    f14 = f12;
                    jqavh4 = jqavh3;
                    j15 = j13;
                    j16 = j14;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 3072;
            j12 = j10;
            if ((i11 & 24576) == 0) {
                if ((i12 & 16) == 0) {
                    jAXYSYCVY = j11;
                    if (sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) {
                    }
                    i13 |= i30;
                } else {
                    jAXYSYCVY = j11;
                }
                i13 |= i30;
            } else {
                jAXYSYCVY = j11;
            }
            i18 = i12 & 32;
            if (i18 != 0) {
                i13 |= 196608;
            } else if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f11)) {
                    i19 = 131072;
                } else {
                    i19 = 65536;
                }
                i13 |= i19;
            }
            i20 = i12 & 64;
            if (i20 != 0) {
                i13 |= 1572864;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function3)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i13 |= i21;
            }
            i22 = i12 & 128;
            if (i22 != 0) {
                if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i13 |= i23;
                }
                if ((i12 & 256) != 0) {
                    i13 |= 100663296;
                } else if ((i11 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(tabs)) {
                        i24 = 67108864;
                    } else {
                        i24 = 33554432;
                    }
                    i13 |= i24;
                }
                i25 = i13;
                if ((38347923 & i13) == 38347922) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    } else {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                    }
                    int i312 = i28 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i312 & 14) | 1572864 | (i312 & 896) | (i312 & 7168), 50);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function2EszJ2B0a;
                    f13 = fDUI84;
                    function5 = function3IvfTYNl;
                    f14 = f12;
                    jqavh4 = jqavh3;
                    j15 = j13;
                    j16 = j14;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    } else {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                    }
                    int i313 = i28 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i313 & 14) | 1572864 | (i313 & 896) | (i313 & 7168), 50);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function2EszJ2B0a;
                    f13 = fDUI84;
                    function5 = function3IvfTYNl;
                    f14 = f12;
                    jqavh4 = jqavh3;
                    j15 = j13;
                    j16 = j14;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 12582912;
            if ((i12 & 256) != 0) {
                i13 |= 100663296;
            } else if ((i11 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(tabs)) {
                    i24 = 67108864;
                } else {
                    i24 = 33554432;
                }
                i13 |= i24;
            }
            i25 = i13;
            if ((38347923 & i13) == 38347922) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                } else {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                }
                int i314 = i28 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i314 & 14) | 1572864 | (i314 & 896) | (i314 & 7168), 50);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function2EszJ2B0a;
                f13 = fDUI84;
                function5 = function3IvfTYNl;
                f14 = f12;
                jqavh4 = jqavh3;
                j15 = j13;
                j16 = j14;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                } else {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                }
                int i315 = i28 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i315 & 14) | 1572864 | (i315 & 896) | (i315 & 7168), 50);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function2EszJ2B0a;
                f13 = fDUI84;
                function5 = function3IvfTYNl;
                f14 = f12;
                jqavh4 = jqavh3;
                j15 = j13;
                j16 = j14;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 48;
        jqavh2 = jqavh;
        i14 = i12 & 4;
        if (i14 != 0) {
            if ((i11 & 384) == 0) {
                f12 = f10;
                if (sFMiYaMK94T.oyaOvpOs(f12)) {
                    i15 = 256;
                } else {
                    i15 = 128;
                }
                i13 |= i15;
            }
            i16 = i12 & 8;
            if (i16 != 0) {
                if ((i11 & 3072) == 0) {
                    j12 = j10;
                    if (sFMiYaMK94T.bsO5Vo(j12)) {
                        i17 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i17 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i13 |= i17;
                }
                if ((i11 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        jAXYSYCVY = j11;
                        if (sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) {
                        }
                        i13 |= i30;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    i13 |= i30;
                } else {
                    jAXYSYCVY = j11;
                }
                i18 = i12 & 32;
                if (i18 != 0) {
                    i13 |= 196608;
                } else if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f11)) {
                        i19 = 131072;
                    } else {
                        i19 = 65536;
                    }
                    i13 |= i19;
                }
                i20 = i12 & 64;
                if (i20 != 0) {
                    i13 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function3)) {
                        i21 = 1048576;
                    } else {
                        i21 = 524288;
                    }
                    i13 |= i21;
                }
                i22 = i12 & 128;
                if (i22 != 0) {
                    if ((i11 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i23 = 8388608;
                        } else {
                            i23 = 4194304;
                        }
                        i13 |= i23;
                    }
                    if ((i12 & 256) != 0) {
                        i13 |= 100663296;
                    } else if ((i11 & 100663296) == 0) {
                        if (sFMiYaMK94T.aNB31q(tabs)) {
                            i24 = 67108864;
                        } else {
                            i24 = 33554432;
                        }
                        i13 |= i24;
                    }
                    i25 = i13;
                    if ((38347923 & i13) == 38347922) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i11 & 1) != 0) {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        } else {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                        }
                        int i316 = i28 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i316 & 14) | 1572864 | (i316 & 896) | (i316 & 7168), 50);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function4 = function2EszJ2B0a;
                        f13 = fDUI84;
                        function5 = function3IvfTYNl;
                        f14 = f12;
                        jqavh4 = jqavh3;
                        j15 = j13;
                        j16 = j14;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i11 & 1) != 0) {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        } else {
                            if (i29 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                f12 = eszJ2B0a;
                            }
                            if (i16 != 0) {
                                jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                            } else {
                                jIvfTYNl = j12;
                            }
                            if ((i12 & 16) != 0) {
                                jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                                i26 = i25 & (-57345);
                            } else {
                                i26 = i25;
                            }
                            if (i18 != 0) {
                                fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                            } else {
                                fDUI84 = f11;
                            }
                            if (i20 != 0) {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                            } else {
                                function3IvfTYNl = function3;
                            }
                            if (i22 != 0) {
                                function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            j13 = jIvfTYNl;
                            i27 = -1986718740;
                            j14 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            i28 = i26;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                        }
                        int i317 = i28 >> 3;
                        sFMiYa2 = sFMiYaMK94T;
                        IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i317 & 14) | 1572864 | (i317 & 896) | (i317 & 7168), 50);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function4 = function2EszJ2B0a;
                        f13 = fDUI84;
                        function5 = function3IvfTYNl;
                        f14 = f12;
                        jqavh4 = jqavh3;
                        j15 = j13;
                        j16 = j14;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 12582912;
                if ((i12 & 256) != 0) {
                    i13 |= 100663296;
                } else if ((i11 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(tabs)) {
                        i24 = 67108864;
                    } else {
                        i24 = 33554432;
                    }
                    i13 |= i24;
                }
                i25 = i13;
                if ((38347923 & i13) == 38347922) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    } else {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                    }
                    int i318 = i28 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i318 & 14) | 1572864 | (i318 & 896) | (i318 & 7168), 50);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function2EszJ2B0a;
                    f13 = fDUI84;
                    function5 = function3IvfTYNl;
                    f14 = f12;
                    jqavh4 = jqavh3;
                    j15 = j13;
                    j16 = j14;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    } else {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                    }
                    int i319 = i28 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i319 & 14) | 1572864 | (i319 & 896) | (i319 & 7168), 50);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function2EszJ2B0a;
                    f13 = fDUI84;
                    function5 = function3IvfTYNl;
                    f14 = f12;
                    jqavh4 = jqavh3;
                    j15 = j13;
                    j16 = j14;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 3072;
            j12 = j10;
            if ((i11 & 24576) == 0) {
                if ((i12 & 16) == 0) {
                    jAXYSYCVY = j11;
                    if (sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) {
                    }
                    i13 |= i30;
                } else {
                    jAXYSYCVY = j11;
                }
                i13 |= i30;
            } else {
                jAXYSYCVY = j11;
            }
            i18 = i12 & 32;
            if (i18 != 0) {
                i13 |= 196608;
            } else if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f11)) {
                    i19 = 131072;
                } else {
                    i19 = 65536;
                }
                i13 |= i19;
            }
            i20 = i12 & 64;
            if (i20 != 0) {
                i13 |= 1572864;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function3)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i13 |= i21;
            }
            i22 = i12 & 128;
            if (i22 != 0) {
                if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i13 |= i23;
                }
                if ((i12 & 256) != 0) {
                    i13 |= 100663296;
                } else if ((i11 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(tabs)) {
                        i24 = 67108864;
                    } else {
                        i24 = 33554432;
                    }
                    i13 |= i24;
                }
                i25 = i13;
                if ((38347923 & i13) == 38347922) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    } else {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                    }
                    int i3110 = i28 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i3110 & 14) | 1572864 | (i3110 & 896) | (i3110 & 7168), 50);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function2EszJ2B0a;
                    f13 = fDUI84;
                    function5 = function3IvfTYNl;
                    f14 = f12;
                    jqavh4 = jqavh3;
                    j15 = j13;
                    j16 = j14;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    } else {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                    }
                    int i3111 = i28 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i3111 & 14) | 1572864 | (i3111 & 896) | (i3111 & 7168), 50);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function2EszJ2B0a;
                    f13 = fDUI84;
                    function5 = function3IvfTYNl;
                    f14 = f12;
                    jqavh4 = jqavh3;
                    j15 = j13;
                    j16 = j14;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 12582912;
            if ((i12 & 256) != 0) {
                i13 |= 100663296;
            } else if ((i11 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(tabs)) {
                    i24 = 67108864;
                } else {
                    i24 = 33554432;
                }
                i13 |= i24;
            }
            i25 = i13;
            if ((38347923 & i13) == 38347922) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                } else {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                }
                int i3112 = i28 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i3112 & 14) | 1572864 | (i3112 & 896) | (i3112 & 7168), 50);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function2EszJ2B0a;
                f13 = fDUI84;
                function5 = function3IvfTYNl;
                f14 = f12;
                jqavh4 = jqavh3;
                j15 = j13;
                j16 = j14;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                } else {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                }
                int i3113 = i28 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i3113 & 14) | 1572864 | (i3113 & 896) | (i3113 & 7168), 50);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function2EszJ2B0a;
                f13 = fDUI84;
                function5 = function3IvfTYNl;
                f14 = f12;
                jqavh4 = jqavh3;
                j15 = j13;
                j16 = j14;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 384;
        f12 = f10;
        i16 = i12 & 8;
        if (i16 != 0) {
            if ((i11 & 3072) == 0) {
                j12 = j10;
                if (sFMiYaMK94T.bsO5Vo(j12)) {
                    i17 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i17 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i13 |= i17;
            }
            if ((i11 & 24576) == 0) {
                if ((i12 & 16) == 0) {
                    jAXYSYCVY = j11;
                    if (sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) {
                    }
                    i13 |= i30;
                } else {
                    jAXYSYCVY = j11;
                }
                i13 |= i30;
            } else {
                jAXYSYCVY = j11;
            }
            i18 = i12 & 32;
            if (i18 != 0) {
                i13 |= 196608;
            } else if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f11)) {
                    i19 = 131072;
                } else {
                    i19 = 65536;
                }
                i13 |= i19;
            }
            i20 = i12 & 64;
            if (i20 != 0) {
                i13 |= 1572864;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function3)) {
                    i21 = 1048576;
                } else {
                    i21 = 524288;
                }
                i13 |= i21;
            }
            i22 = i12 & 128;
            if (i22 != 0) {
                if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i13 |= i23;
                }
                if ((i12 & 256) != 0) {
                    i13 |= 100663296;
                } else if ((i11 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(tabs)) {
                        i24 = 67108864;
                    } else {
                        i24 = 33554432;
                    }
                    i13 |= i24;
                }
                i25 = i13;
                if ((38347923 & i13) == 38347922) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    } else {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                    }
                    int i3114 = i28 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i3114 & 14) | 1572864 | (i3114 & 896) | (i3114 & 7168), 50);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function2EszJ2B0a;
                    f13 = fDUI84;
                    function5 = function3IvfTYNl;
                    f14 = f12;
                    jqavh4 = jqavh3;
                    j15 = j13;
                    j16 = j14;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    } else {
                        if (i29 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            f12 = eszJ2B0a;
                        }
                        if (i16 != 0) {
                            jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                        } else {
                            jIvfTYNl = j12;
                        }
                        if ((i12 & 16) != 0) {
                            jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                            i26 = i25 & (-57345);
                        } else {
                            i26 = i25;
                        }
                        if (i18 != 0) {
                            fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                        } else {
                            fDUI84 = f11;
                        }
                        if (i20 != 0) {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                        } else {
                            function3IvfTYNl = function3;
                        }
                        if (i22 != 0) {
                            function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        j13 = jIvfTYNl;
                        i27 = -1986718740;
                        j14 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        i28 = i26;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                    }
                    int i3115 = i28 >> 3;
                    sFMiYa2 = sFMiYaMK94T;
                    IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i3115 & 14) | 1572864 | (i3115 & 896) | (i3115 & 7168), 50);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function2EszJ2B0a;
                    f13 = fDUI84;
                    function5 = function3IvfTYNl;
                    f14 = f12;
                    jqavh4 = jqavh3;
                    j15 = j13;
                    j16 = j14;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 12582912;
            if ((i12 & 256) != 0) {
                i13 |= 100663296;
            } else if ((i11 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(tabs)) {
                    i24 = 67108864;
                } else {
                    i24 = 33554432;
                }
                i13 |= i24;
            }
            i25 = i13;
            if ((38347923 & i13) == 38347922) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                } else {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                }
                int i3116 = i28 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i3116 & 14) | 1572864 | (i3116 & 896) | (i3116 & 7168), 50);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function2EszJ2B0a;
                f13 = fDUI84;
                function5 = function3IvfTYNl;
                f14 = f12;
                jqavh4 = jqavh3;
                j15 = j13;
                j16 = j14;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                } else {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                }
                int i3117 = i28 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i3117 & 14) | 1572864 | (i3117 & 896) | (i3117 & 7168), 50);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function2EszJ2B0a;
                f13 = fDUI84;
                function5 = function3IvfTYNl;
                f14 = f12;
                jqavh4 = jqavh3;
                j15 = j13;
                j16 = j14;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 3072;
        j12 = j10;
        if ((i11 & 24576) == 0) {
            if ((i12 & 16) == 0) {
                jAXYSYCVY = j11;
                if (sFMiYaMK94T.bsO5Vo(jAXYSYCVY)) {
                }
                i13 |= i30;
            } else {
                jAXYSYCVY = j11;
            }
            i13 |= i30;
        } else {
            jAXYSYCVY = j11;
        }
        i18 = i12 & 32;
        if (i18 != 0) {
            i13 |= 196608;
        } else if ((i11 & 196608) == 0) {
            if (sFMiYaMK94T.oyaOvpOs(f11)) {
                i19 = 131072;
            } else {
                i19 = 65536;
            }
            i13 |= i19;
        }
        i20 = i12 & 64;
        if (i20 != 0) {
            i13 |= 1572864;
        } else if ((i11 & 1572864) == 0) {
            if (sFMiYaMK94T.aNB31q(function3)) {
                i21 = 1048576;
            } else {
                i21 = 524288;
            }
            i13 |= i21;
        }
        i22 = i12 & 128;
        if (i22 != 0) {
            if ((i11 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i13 |= i23;
            }
            if ((i12 & 256) != 0) {
                i13 |= 100663296;
            } else if ((i11 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(tabs)) {
                    i24 = 67108864;
                } else {
                    i24 = 33554432;
                }
                i13 |= i24;
            }
            i25 = i13;
            if ((38347923 & i13) == 38347922) {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                } else {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                }
                int i3118 = i28 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i3118 & 14) | 1572864 | (i3118 & 896) | (i3118 & 7168), 50);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function2EszJ2B0a;
                f13 = fDUI84;
                function5 = function3IvfTYNl;
                f14 = f12;
                jqavh4 = jqavh3;
                j15 = j13;
                j16 = j14;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                } else {
                    if (i29 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        f12 = eszJ2B0a;
                    }
                    if (i16 != 0) {
                        jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                    } else {
                        jIvfTYNl = j12;
                    }
                    if ((i12 & 16) != 0) {
                        jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                        i26 = i25 & (-57345);
                    } else {
                        i26 = i25;
                    }
                    if (i18 != 0) {
                        fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                    } else {
                        fDUI84 = f11;
                    }
                    if (i20 != 0) {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                    } else {
                        function3IvfTYNl = function3;
                    }
                    if (i22 != 0) {
                        function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    j13 = jIvfTYNl;
                    i27 = -1986718740;
                    j14 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    i28 = i26;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
                }
                int i3119 = i28 >> 3;
                sFMiYa2 = sFMiYaMK94T;
                IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i3119 & 14) | 1572864 | (i3119 & 896) | (i3119 & 7168), 50);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function2EszJ2B0a;
                f13 = fDUI84;
                function5 = function3IvfTYNl;
                f14 = f12;
                jqavh4 = jqavh3;
                j15 = j13;
                j16 = j14;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 12582912;
        if ((i12 & 256) != 0) {
            i13 |= 100663296;
        } else if ((i11 & 100663296) == 0) {
            if (sFMiYaMK94T.aNB31q(tabs)) {
                i24 = 67108864;
            } else {
                i24 = 33554432;
            }
            i13 |= i24;
        }
        i25 = i13;
        if ((38347923 & i13) == 38347922) {
            sFMiYaMK94T.fIz14cTt();
            if ((i11 & 1) != 0) {
                if (i29 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i14 != 0) {
                    f12 = eszJ2B0a;
                }
                if (i16 != 0) {
                    jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                } else {
                    jIvfTYNl = j12;
                }
                if ((i12 & 16) != 0) {
                    jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                    i26 = i25 & (-57345);
                } else {
                    i26 = i25;
                }
                if (i18 != 0) {
                    fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                } else {
                    fDUI84 = f11;
                }
                if (i20 != 0) {
                    function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                } else {
                    function3IvfTYNl = function3;
                }
                if (i22 != 0) {
                    function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                } else {
                    function2EszJ2B0a = function2;
                }
                j13 = jIvfTYNl;
                i27 = -1986718740;
                j14 = jAXYSYCVY;
                jqavh3 = jqavh2;
                i28 = i26;
            } else {
                if (i29 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i14 != 0) {
                    f12 = eszJ2B0a;
                }
                if (i16 != 0) {
                    jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                } else {
                    jIvfTYNl = j12;
                }
                if ((i12 & 16) != 0) {
                    jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                    i26 = i25 & (-57345);
                } else {
                    i26 = i25;
                }
                if (i18 != 0) {
                    fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                } else {
                    fDUI84 = f11;
                }
                if (i20 != 0) {
                    function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                } else {
                    function3IvfTYNl = function3;
                }
                if (i22 != 0) {
                    function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                } else {
                    function2EszJ2B0a = function2;
                }
                j13 = jIvfTYNl;
                i27 = -1986718740;
                j14 = jAXYSYCVY;
                jqavh3 = jqavh2;
                i28 = i26;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
            }
            int i31110 = i28 >> 3;
            sFMiYa2 = sFMiYaMK94T;
            IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i31110 & 14) | 1572864 | (i31110 & 896) | (i31110 & 7168), 50);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function4 = function2EszJ2B0a;
            f13 = fDUI84;
            function5 = function3IvfTYNl;
            f14 = f12;
            jqavh4 = jqavh3;
            j15 = j13;
            j16 = j14;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i11 & 1) != 0) {
                if (i29 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i14 != 0) {
                    f12 = eszJ2B0a;
                }
                if (i16 != 0) {
                    jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                } else {
                    jIvfTYNl = j12;
                }
                if ((i12 & 16) != 0) {
                    jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                    i26 = i25 & (-57345);
                } else {
                    i26 = i25;
                }
                if (i18 != 0) {
                    fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                } else {
                    fDUI84 = f11;
                }
                if (i20 != 0) {
                    function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                } else {
                    function3IvfTYNl = function3;
                }
                if (i22 != 0) {
                    function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                } else {
                    function2EszJ2B0a = function2;
                }
                j13 = jIvfTYNl;
                i27 = -1986718740;
                j14 = jAXYSYCVY;
                jqavh3 = jqavh2;
                i28 = i26;
            } else {
                if (i29 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i14 != 0) {
                    f12 = eszJ2B0a;
                }
                if (i16 != 0) {
                    jIvfTYNl = ANa7XE.aXYSYCVY.ivfTYNl();
                } else {
                    jIvfTYNl = j12;
                }
                if ((i12 & 16) != 0) {
                    jAXYSYCVY = androidx.compose.material.Lx1jI.aXYSYCVY(jIvfTYNl, sFMiYaMK94T, (i25 >> 9) & 14);
                    i26 = i25 & (-57345);
                } else {
                    i26 = i25;
                }
                if (i18 != 0) {
                    fDUI84 = Jg4Z0Io9.eszJ2B0a.dUI84();
                } else {
                    fDUI84 = f11;
                }
                if (i20 != 0) {
                    function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2089306503, true, new MY3jR(i10), sFMiYaMK94T, 54);
                } else {
                    function3IvfTYNl = function3;
                }
                if (i22 != 0) {
                    function2EszJ2B0a = net.one97.paytm.passbook.v2.util.MY3jR.eszJ2B0a.eszJ2B0a();
                } else {
                    function2EszJ2B0a = function2;
                }
                j13 = jIvfTYNl;
                i27 = -1986718740;
                j14 = jAXYSYCVY;
                jqavh3 = jqavh2;
                i28 = i26;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(i27, i28, -1, "net.one97.paytm.passbook.v2.util.PassbookCustomScrollableTabRow (PassbookCustomScrollableTabRow.kt:69)");
            }
            int i31111 = i28 >> 3;
            sFMiYa2 = sFMiYaMK94T;
            IDClkQ0.eszJ2B0a(jqavh3, null, j13, j14, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2036093232, true, new AAnYcst(f12, fDUI84, tabs, function2EszJ2B0a, function3IvfTYNl, i10), sFMiYaMK94T, 54), sFMiYa2, (i31111 & 14) | 1572864 | (i31111 & 896) | (i31111 & 7168), 50);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function4 = function2EszJ2B0a;
            f13 = fDUI84;
            function5 = function3IvfTYNl;
            f14 = f12;
            jqavh4 = jqavh3;
            j15 = j13;
            j16 = j14;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.util.SFMiYa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return U080F.eLbhX59K(i10, jqavh4, f14, j15, j16, f13, function5, function4, tabs, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(int i10, androidx.compose.ui.JQAVH jqavh, float f10, long j10, long j11, float f11, Function3 function3, Function2 function2, Function2 function4, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        aXYSYCVY(i10, jqavh, f10, j10, j11, f11, function3, function2, function4, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }
}
