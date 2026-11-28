package com.paytm.android.pd.tomobilenew.compose.ui;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.android.pd.tobank.states.ComposeList;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ZTkvew3 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ p098d4.AAnYcst gmzPK;
        public final /* synthetic */ Function1 njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public AAnYcst(Function1 function1, int i10, p098d4.AAnYcst aAnYcst) {
            this.njNibPNp = function1;
            this.vo5p9AUA = i10;
            this.gmzPK = aAnYcst;
        }

        public final void eszJ2B0a(int i10, p098d4.AAnYcst aAnYcst) {
            Intrinsics.checkNotNullParameter(aAnYcst, "<unused var>");
            this.njNibPNp.invoke(new r4.MY3jR.W7Cnq5(this.vo5p9AUA, this.gmzPK));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a(((Number) obj).intValue(), (p098d4.AAnYcst) obj2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ List $items;
        final /* synthetic */ Function2 $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Function2 function2, List list) {
            super(1);
            this.$key = function2;
            this.$items = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Object invoke(int i10) {
            return this.$key.invoke(Integer.valueOf(i10), this.$items.get(i10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ p098d4.AAnYcst njNibPNp;
        public final /* synthetic */ p524r4.NUIvmoc vo5p9AUA;

        public MY3jR(p098d4.AAnYcst aAnYcst, p524r4.NUIvmoc nUIvmoc) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = nUIvmoc;
        }

        public static final Unit eLbhX59K(int i10, p098d4.AAnYcst aAnYcst) {
            Intrinsics.checkNotNullParameter(aAnYcst, "<unused var>");
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1553693204, i10, -1, "com.paytm.android.pd.tomobilenew.compose.ui.RecentSectionCompose.<anonymous>.<anonymous>.<anonymous> (RecentSectionCompose.kt:137)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            p098d4.AAnYcst aAnYcst = this.njNibPNp;
            boolean zELbhX59K = this.vo5p9AUA.eLbhX59K();
            sFMiYa.rJCQt16(-1792475454);
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.ECK8f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ZTkvew3.MY3jR.eLbhX59K(((Integer) obj).intValue(), (p098d4.AAnYcst) obj2);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            com.paytm.android.pd.common.compose.UvR31Td.oZ7qYn(jqavhOZ7qYn, "", 0, aAnYcst, false, zELbhX59K, (Function2) objSgXstV, null, sFMiYa, 1597878, 128);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ List $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(List list) {
            super(1);
            this.$items = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Object invoke(int i10) {
            this.$items.get(i10);
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function0 {
        public final /* synthetic */ p098d4.AAnYcst gmzPK;
        public final /* synthetic */ Function1 njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public RFQ3AA8(Function1 function1, int i10, p098d4.AAnYcst aAnYcst) {
            this.njNibPNp = function1;
            this.vo5p9AUA = i10;
            this.gmzPK = aAnYcst;
        }

        public final void eszJ2B0a() {
            this.njNibPNp.invoke(new r4.MY3jR.GU39Hcg(this.vo5p9AUA, this.gmzPK));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            eszJ2B0a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function4 {
        final /* synthetic */ List $items;
        final /* synthetic */ Function1 $onAction$inlined;
        final /* synthetic */ p524r4.NUIvmoc $section$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(List list, p524r4.NUIvmoc nUIvmoc, Function1 function1) {
            super(4);
            this.$items = list;
            this.$section$inlined = nUIvmoc;
            this.$onAction$inlined = function1;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            int i12;
            Function0 function0;
            if ((i11 & 6) == 0) {
                i12 = i11 | (sFMiYa.mTWLV(rfq3aa8) ? 4 : 2);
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-1091073711, i12, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            int i13 = i12 & 126;
            p098d4.AAnYcst aAnYcst = (p098d4.AAnYcst) this.$items.get(i10);
            sFMiYa.rJCQt16(-534628201);
            boolean z10 = true;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.lazy.RFQ3AA8.aXYSYCVY(rfq3aa8, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, null, null, 7, null);
            boolean zELbhX59K = this.$section$inlined.eLbhX59K();
            sFMiYa.rJCQt16(-987066380);
            int i14 = (i12 & 112) ^ 48;
            boolean zMTWLV = sFMiYa.mTWLV(this.$onAction$inlined) | ((i14 > 32 && sFMiYa.n84TFkA9(i10)) || (i12 & 48) == 32) | sFMiYa.mTWLV(aAnYcst);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new AAnYcst(this.$onAction$inlined, i10, aAnYcst);
                sFMiYa.z3luKc(objSgXstV);
            }
            Function2 function2 = (Function2) objSgXstV;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(-987060936);
            if (this.$section$inlined.osx7Pl0E()) {
                sFMiYa.rJCQt16(-987059106);
                boolean zMTWLV2 = sFMiYa.mTWLV(this.$onAction$inlined);
                if ((i14 <= 32 || !sFMiYa.n84TFkA9(i10)) && (i12 & 48) != 32) {
                    z10 = false;
                }
                boolean zMTWLV3 = zMTWLV2 | z10 | sFMiYa.mTWLV(aAnYcst);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zMTWLV3 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new RFQ3AA8(this.$onAction$inlined, i10, aAnYcst);
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                function0 = (Function0) objSgXstV2;
            } else {
                function0 = null;
            }
            sFMiYa.uYRSwDm();
            com.paytm.android.pd.common.compose.UvR31Td.oZ7qYn(jqavhAXYSYCVY, "", i10, aAnYcst, true, zELbhX59K, function2, function0, sFMiYa, ((i13 << 3) & 896) | 24624, 0);
            sFMiYa.uYRSwDm();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    public static final Unit bsO5Vo(androidx.compose.ui.JQAVH jqavh, p524r4.NUIvmoc nUIvmoc, boolean z10, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        qLLw0g(jqavh, nUIvmoc, z10, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final float c1pvtY(QwG7ExJ qwG7ExJ) {
        return ((fxz8mb.GU39Hcg) qwG7ExJ.getValue()).rJCQt16();
    }

    public static final Unit eImdmIyv(androidx.compose.ui.JQAVH jqavh, p524r4.NUIvmoc nUIvmoc, boolean z10, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        qLLw0g(jqavh, nUIvmoc, z10, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit jAM6dcNA(QwG7ExJ qwG7ExJ, p524r4.NUIvmoc nUIvmoc, Function1 function1, androidx.compose.foundation.lazy.LksRT6 LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        ComposeList composeListAXYSYCVY = q1ORKN(qwG7ExJ).aXYSYCVY();
        LazyColumn.rjljd6i(composeListAXYSYCVY.size(), new LNd998w(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ZTkvew3.rtsRj(((Integer) obj).intValue(), (p098d4.AAnYcst) obj2);
            }
        }, composeListAXYSYCVY), new N1vNRFSd(composeListAXYSYCVY), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1091073711, true, new XbU7b(composeListAXYSYCVY, nUIvmoc, function1)));
        return Unit.INSTANCE;
    }

    public static final Unit mTWLV(Function1 function1) {
        function1.invoke(r4.MY3jR.HicDZW.eszJ2B0a);
        return Unit.INSTANCE;
    }

    public static final Unit n84TFkA9(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.INSTANCE;
    }

    public static final Unit oyaOvpOs(Function1 function1) {
        function1.invoke(r4.MY3jR.Lx1jI.eszJ2B0a);
        return Unit.INSTANCE;
    }

    public static final r4.NUIvmoc.MY3jR q1ORKN(QwG7ExJ qwG7ExJ) {
        return (r4.NUIvmoc.MY3jR) qwG7ExJ.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0268  */
    /* JADX WARN: Code duplicated, block: B:103:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:106:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:110:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:112:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:115:0x033b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0418  */
    /* JADX WARN: Code duplicated, block: B:120:0x041e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0420  */
    /* JADX WARN: Code duplicated, block: B:125:0x0434  */
    /* JADX WARN: Code duplicated, block: B:129:0x044d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0466  */
    /* JADX WARN: Code duplicated, block: B:132:0x0468  */
    /* JADX WARN: Code duplicated, block: B:135:0x046f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0475  */
    /* JADX WARN: Code duplicated, block: B:139:0x04be  */
    /* JADX WARN: Code duplicated, block: B:142:0x0524  */
    /* JADX WARN: Code duplicated, block: B:145:0x0530  */
    /* JADX WARN: Code duplicated, block: B:146:0x0534  */
    /* JADX WARN: Code duplicated, block: B:149:0x0553  */
    /* JADX WARN: Code duplicated, block: B:151:0x0561  */
    /* JADX WARN: Code duplicated, block: B:154:0x058e  */
    /* JADX WARN: Code duplicated, block: B:156:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:160:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:161:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:164:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:165:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:168:0x0601  */
    /* JADX WARN: Code duplicated, block: B:170:0x0607  */
    /* JADX WARN: Code duplicated, block: B:173:0x0652  */
    /* JADX WARN: Code duplicated, block: B:174:0x0654  */
    /* JADX WARN: Code duplicated, block: B:177:0x065b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0661  */
    /* JADX WARN: Code duplicated, block: B:182:0x0684  */
    /* JADX WARN: Code duplicated, block: B:185:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:188:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:189:0x06da  */
    /* JADX WARN: Code duplicated, block: B:192:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:194:0x0707  */
    /* JADX WARN: Code duplicated, block: B:197:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:201:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:62:0x010c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0133  */
    /* JADX WARN: Code duplicated, block: B:67:0x015d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0169  */
    /* JADX WARN: Code duplicated, block: B:71:0x016d  */
    /* JADX WARN: Code duplicated, block: B:74:0x018c  */
    /* JADX WARN: Code duplicated, block: B:76:0x019a  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:91:0x022b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0237  */
    /* JADX WARN: Code duplicated, block: B:95:0x023b  */
    /* JADX WARN: Code duplicated, block: B:98:0x025a  */
    public static final void qLLw0g(final androidx.compose.ui.JQAVH modifier, final p524r4.NUIvmoc section, boolean z10, final Function1 onAction, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        boolean z11;
        int i13;
        boolean z12;
        int i14;
        final QwG7ExJ qwG7ExJELbhX59K;
        final fxz8mb.LNd998w lNd998w;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV2;
        QwG7ExJ qwG7ExJ;
        boolean z13;
        float f10;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        Object objSgXstV3;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        boolean zBooleanValue;
        boolean zRtsRj;
        Object objSgXstV4;
        boolean z14;
        boolean zBooleanValue2;
        int i15;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        p098d4.AAnYcst aAnYcst;
        int i16;
        boolean z15;
        int i17;
        boolean z16;
        boolean z17;
        Object objSgXstV5;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        boolean z18;
        Object objSgXstV6;
        Object objSgXstV7;
        int iEszJ2B0a4;
        Function0 function0EszJ2B0a4;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4;
        Function2 function2AXYSYCVY4;
        androidx.compose.runtime.SFMiYa sFMiYa4;
        final boolean z19;
        Object objSgXstV8;
        boolean z20;
        Object objSgXstV9;
        int iEszJ2B0a5;
        Function0 function0EszJ2B0a5;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5;
        Function2 function2AXYSYCVY5;
        OTtpwH oTtpwHNyeBEo;
        OTtpwH oTtpwHNyeBEo2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-124466780);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(section) ? 32 : 16;
        }
        int i18 = i11 & 4;
        if (i18 == 0) {
            if ((i10 & 384) == 0) {
                z11 = z10;
                i12 |= sFMiYaMK94T.rtsRj(z11) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(onAction)) {
                    i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i13 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i13;
            }
            if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i18 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-124466780, i12, -1, "com.paytm.android.pd.tomobilenew.compose.ui.RecentSectionCompose (RecentSectionCompose.kt:64)");
                }
                i14 = i12;
                qwG7ExJELbhX59K = androidx.lifecycle.compose.MY3jR.eLbhX59K(section.zDWsfFRp(), null, null, null, sFMiYaMK94T, 0, 7);
                lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                sFMiYaMK94T.rJCQt16(-1387856904);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1387854914);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.UjGBKKw
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZTkvew3.sMxPLer(lNd998w, fjjWA4N, qwG7ExJELbhX59K);
                        }
                    });
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                qwG7ExJ = (QwG7ExJ) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1387841088);
                if (q1ORKN(qwG7ExJELbhX59K).aXYSYCVY().isEmpty()) {
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, modifier);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a5 = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a5 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                    function2AXYSYCVY5 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                        sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                        sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final boolean z21 = z12;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.QChIE25g
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ZTkvew3.eImdmIyv(modifier, section, z21, onAction, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                z13 = z12;
                sFMiYaMK94T.uYRSwDm();
                if (z13) {
                    f10 = 0;
                } else {
                    f10 = 8;
                }
                float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f10);
                float f11 = 12;
                float f12 = 8;
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(modifier, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 2, null), 0.0f, fQLLw0g, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 5, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
                function2AXYSYCVY = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR4.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
                function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
                float f13 = 4;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR2, 1.0f, false, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f13), 1, null), "recentSectionTitle");
                sFMiYaMK94T.rJCQt16(1787437285);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.UvR31Td
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZTkvew3.yxejkub((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a, false, (Function1) objSgXstV3, 1, null);
                String strIvfTYNl = section.ivfTYNl();
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), 0L, fxz8mb.XR9Xco.rjljd6i(20), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null);
                int i19 = Kc.AAnYcst.textNeutralStrong;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strIvfTYNl, jqavhZDWsfFRp, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i19, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 0, 65528);
                sFMiYa2 = sFMiYaMK94T;
                zBooleanValue = ((Boolean) sFMiYa2.gA0EO(androidx.compose.ui.platform.OhhnIqrf.eszJ2B0a())).booleanValue();
                sFMiYa2.rJCQt16(1787456229);
                zRtsRj = sFMiYa2.rtsRj(zBooleanValue);
                objSgXstV4 = sFMiYa2.sgXstV();
                if (zRtsRj || objSgXstV4 == mY3jR.eszJ2B0a()) {
                    if (!zBooleanValue || p760z3.RFQ3AA8.eszJ2B0a().oyaOvpOs().rrOpSI("tmRecentsHeaderSearchIcon", true)) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objSgXstV4 = Boolean.valueOf(z14);
                    sFMiYa2.z3luKc(objSgXstV4);
                }
                zBooleanValue2 = ((Boolean) objSgXstV4).booleanValue();
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(1787463563);
                if (zBooleanValue2) {
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(24));
                    sFMiYa2.rJCQt16(1787468082);
                    if ((i14 & 7168) == 2048) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    objSgXstV9 = sFMiYa2.sgXstV();
                    if (z20 || objSgXstV9 == mY3jR.eszJ2B0a()) {
                        objSgXstV9 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.O0DWnU
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZTkvew3.mTWLV(onAction);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV9);
                    }
                    sFMiYa2.uYRSwDm();
                    i15 = i14;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(p760z3.Lx1jI.pd_search, sFMiYa2, 0), yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_search, sFMiYa2, 0), S9Hj6Bxi.eszJ2B0a(com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhJAM6dcNA, false, (Function0) objSgXstV9, 1, null), "recentSectionSearchIcon"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa2, 0), 0, 2, null), sFMiYa2, 0, 56);
                    sFMiYa2 = sFMiYa2;
                } else {
                    i15 = i14;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, 6);
                float f14 = 18;
                androidx.compose.ui.JQAVH jqavhQ1ORKN2 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYa2, 0);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhQ1ORKN2);
                function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a3, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
                function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
                aAnYcst = (p098d4.AAnYcst) CollectionsKt.firstOrNull((List) q1ORKN(qwG7ExJELbhX59K).aXYSYCVY());
                sFMiYa2.rJCQt16(1787496588);
                if (aAnYcst != null) {
                    androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1553693204, true, new MY3jR(aAnYcst, section), sFMiYa2, 54);
                    sFMiYa2.rJCQt16(1787512476);
                    objSgXstV8 = sFMiYa2.sgXstV();
                    if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                        objSgXstV8 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.QLaNltKD
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZTkvew3.rJCQt16(fjjWA4N, (androidx.compose.ui.layout.CuakH3s9) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV8);
                    }
                    sFMiYa2.uYRSwDm();
                    o4.RFQ3AA8.aXYSYCVY(mY3jRIvfTYNl, (Function1) objSgXstV8, sFMiYa2, 54);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(c1pvtY(qwG7ExJ) + fxz8mb.GU39Hcg.qLLw0g(300)), 1, null);
                sFMiYa2.rJCQt16(1787521281);
                boolean zMTWLV = sFMiYa2.mTWLV(qwG7ExJELbhX59K);
                i16 = i15;
                if ((i16 & 112) == 32) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                boolean z22 = zMTWLV | z15;
                i17 = i16 & 7168;
                if (i17 == 2048) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z17 = z22 | z16;
                objSgXstV5 = sFMiYa2.sgXstV();
                if (z17 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.YcaGN
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZTkvew3.jAM6dcNA(qwG7ExJELbhX59K, section, onAction, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                }
                sFMiYa2.uYRSwDm();
                sFMiYa3 = sFMiYa2;
                androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhQLLw0g, null, null, false, null, null, null, false, (Function1) objSgXstV5, sFMiYa3, 0, 254);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa3, 6);
                androidx.compose.ui.JQAVH jqavhELbhX59K = o5z56vt7.eLbhX59K(mY3jR2, mY3jR4.dUI84());
                sFMiYa3.rJCQt16(1787557547);
                if (i17 == 2048) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                objSgXstV6 = sFMiYa3.sgXstV();
                if (z18 || objSgXstV6 == mY3jR.eszJ2B0a()) {
                    objSgXstV6 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.CWlPQz9u
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZTkvew3.oyaOvpOs(onAction);
                        }
                    };
                    sFMiYa3.z3luKc(objSgXstV6);
                }
                sFMiYa3.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhELbhX59K, false, (Function0) objSgXstV6, 1, null);
                sFMiYa3.rJCQt16(1787560986);
                objSgXstV7 = sFMiYa3.sgXstV();
                if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.BgOcqi
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZTkvew3.n84TFkA9((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYa3.z3luKc(objSgXstV7);
                }
                sFMiYa3.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQLLw0g2 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhZDWsfFRp2, true, (Function1) objSgXstV7), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(14));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.aXYSYCVY(), mY3jR4.rjljd6i(), sFMiYa3, 54);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYa3.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g2);
                function0EszJ2B0a4 = mY3jR5.eszJ2B0a();
                if (sFMiYa3.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa3.rjljd6i();
                if (sFMiYa3.eImdmIyv()) {
                    sFMiYa3.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYa3.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYa3);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp5, mY3jR5.dUI84());
                function2AXYSYCVY4 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E5, mY3jR5.osx7Pl0E());
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(mY3jR2, "seeAllRecentText");
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_view_all, sFMiYa3, 0);
                androidx.compose.ui.text.ZTkvew3 zTkvew3EgsKh = ((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh();
                long jDUI84 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i19, sFMiYa3, 0);
                sFMiYa4 = sFMiYa3;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY, jqavhEszJ2B0a2, jDUI84, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3EgsKh, sFMiYa4, 48, 0, 65528);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f13)), sFMiYa4, 6);
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.chevron_right, sFMiYa4, 0), null, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(16)), "seeAllRecentIcon"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa4, 0), 0, 2, null), sFMiYa4, 432, 56);
                sFMiYa4.dUI84();
                sFMiYa4.dUI84();
                sFMiYa4.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z19 = z13;
            } else {
                sFMiYaMK94T.qLLw0g();
                z19 = z11;
                sFMiYa4 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo2 = sFMiYa4.nyeBEo();
            if (oTtpwHNyeBEo2 != null) {
                oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.FsJiNjAN
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ZTkvew3.bsO5Vo(modifier, section, z19, onAction, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        z11 = z10;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(onAction)) {
                i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i13 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i13;
        }
        if ((i12 & 1171) == 1170) {
            if (i18 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-124466780, i12, -1, "com.paytm.android.pd.tomobilenew.compose.ui.RecentSectionCompose (RecentSectionCompose.kt:64)");
            }
            i14 = i12;
            qwG7ExJELbhX59K = androidx.lifecycle.compose.MY3jR.eLbhX59K(section.zDWsfFRp(), null, null, null, sFMiYaMK94T, 0, 7);
            lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            sFMiYaMK94T.rJCQt16(-1387856904);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1387854914);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.UjGBKKw
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZTkvew3.sMxPLer(lNd998w, fjjWA4N, qwG7ExJELbhX59K);
                    }
                });
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            qwG7ExJ = (QwG7ExJ) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1387841088);
            if (q1ORKN(qwG7ExJELbhX59K).aXYSYCVY().isEmpty()) {
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, modifier);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a5 = mY3jR6.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a5 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdEszJ2B0a4, mY3jR6.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp6, mY3jR6.dUI84());
                function2AXYSYCVY5 = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a5.eImdmIyv()) {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                } else {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E6, mY3jR6.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.uYRSwDm();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final boolean z23 = z12;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.QChIE25g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ZTkvew3.eImdmIyv(modifier, section, z23, onAction, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            z13 = z12;
            sFMiYaMK94T.uYRSwDm();
            if (z13) {
                f10 = 0;
            } else {
                f10 = 8;
            }
            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f10);
            float f15 = 12;
            float f16 = 8;
            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(modifier, fxz8mb.GU39Hcg.qLLw0g(f15), 0.0f, 2, null), 0.0f, fQLLw0g2, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f16), 5, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR7 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR7.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm2);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN3 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f16), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR7.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR8.dUI84());
            function2AXYSYCVY2 = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR8.osx7Pl0E());
            float f17 = 4;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR2, 1.0f, false, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f17), 1, null), "recentSectionTitle");
            sFMiYaMK94T.rJCQt16(1787437285);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.UvR31Td
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZTkvew3.yxejkub((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a3, false, (Function1) objSgXstV3, 1, null);
            String strIvfTYNl2 = section.ivfTYNl();
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl2 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), 0L, fxz8mb.XR9Xco.rjljd6i(20), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null);
            int i110 = Kc.AAnYcst.textNeutralStrong;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strIvfTYNl2, jqavhZDWsfFRp3, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i110, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl2, sFMiYaMK94T, 0, 0, 65528);
            sFMiYa2 = sFMiYaMK94T;
            zBooleanValue = ((Boolean) sFMiYa2.gA0EO(androidx.compose.ui.platform.OhhnIqrf.eszJ2B0a())).booleanValue();
            sFMiYa2.rJCQt16(1787456229);
            zRtsRj = sFMiYa2.rtsRj(zBooleanValue);
            objSgXstV4 = sFMiYa2.sgXstV();
            if (zRtsRj) {
                if (zBooleanValue) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                objSgXstV4 = Boolean.valueOf(z14);
                sFMiYa2.z3luKc(objSgXstV4);
            } else {
                if (zBooleanValue) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                objSgXstV4 = Boolean.valueOf(z14);
                sFMiYa2.z3luKc(objSgXstV4);
            }
            zBooleanValue2 = ((Boolean) objSgXstV4).booleanValue();
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(1787463563);
            if (zBooleanValue2) {
                androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(24));
                sFMiYa2.rJCQt16(1787468082);
                if ((i14 & 7168) == 2048) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                objSgXstV9 = sFMiYa2.sgXstV();
                if (z20) {
                    objSgXstV9 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.O0DWnU
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZTkvew3.mTWLV(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV9);
                } else {
                    objSgXstV9 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.O0DWnU
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZTkvew3.mTWLV(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV9);
                }
                sFMiYa2.uYRSwDm();
                i15 = i14;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(p760z3.Lx1jI.pd_search, sFMiYa2, 0), yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_search, sFMiYa2, 0), S9Hj6Bxi.eszJ2B0a(com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhJAM6dcNA2, false, (Function0) objSgXstV9, 1, null), "recentSectionSearchIcon"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa2, 0), 0, 2, null), sFMiYa2, 0, 56);
                sFMiYa2 = sFMiYa2;
            } else {
                i15 = i14;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f16)), sFMiYa2, 6);
            float f18 = 18;
            androidx.compose.ui.JQAVH jqavhQ1ORKN4 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f18))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f18))), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f16), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR7.qLLw0g(), sFMiYa2, 0);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhQ1ORKN4);
            function0EszJ2B0a3 = mY3jR8.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a6, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp9, mY3jR8.dUI84());
            function2AXYSYCVY3 = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E9, mY3jR8.osx7Pl0E());
            aAnYcst = (p098d4.AAnYcst) CollectionsKt.firstOrNull((List) q1ORKN(qwG7ExJELbhX59K).aXYSYCVY());
            sFMiYa2.rJCQt16(1787496588);
            if (aAnYcst != null) {
                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl2 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1553693204, true, new MY3jR(aAnYcst, section), sFMiYa2, 54);
                sFMiYa2.rJCQt16(1787512476);
                objSgXstV8 = sFMiYa2.sgXstV();
                if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                    objSgXstV8 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.QLaNltKD
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZTkvew3.rJCQt16(fjjWA4N, (androidx.compose.ui.layout.CuakH3s9) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV8);
                }
                sFMiYa2.uYRSwDm();
                o4.RFQ3AA8.aXYSYCVY(mY3jRIvfTYNl2, (Function1) objSgXstV8, sFMiYa2, 54);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQLLw0g3 = androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(c1pvtY(qwG7ExJ) + fxz8mb.GU39Hcg.qLLw0g(300)), 1, null);
            sFMiYa2.rJCQt16(1787521281);
            boolean zMTWLV2 = sFMiYa2.mTWLV(qwG7ExJELbhX59K);
            i16 = i15;
            if ((i16 & 112) == 32) {
                z15 = true;
            } else {
                z15 = false;
            }
            boolean z24 = zMTWLV2 | z15;
            i17 = i16 & 7168;
            if (i17 == 2048) {
                z16 = true;
            } else {
                z16 = false;
            }
            z17 = z24 | z16;
            objSgXstV5 = sFMiYa2.sgXstV();
            if (z17) {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.YcaGN
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZTkvew3.jAM6dcNA(qwG7ExJELbhX59K, section, onAction, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.YcaGN
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZTkvew3.jAM6dcNA(qwG7ExJELbhX59K, section, onAction, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV5);
            }
            sFMiYa2.uYRSwDm();
            sFMiYa3 = sFMiYa2;
            androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhQLLw0g3, null, null, false, null, null, null, false, (Function1) objSgXstV5, sFMiYa3, 0, 254);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f16)), sFMiYa3, 6);
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = o5z56vt9.eLbhX59K(mY3jR2, mY3jR7.dUI84());
            sFMiYa3.rJCQt16(1787557547);
            if (i17 == 2048) {
                z18 = true;
            } else {
                z18 = false;
            }
            objSgXstV6 = sFMiYa3.sgXstV();
            if (z18) {
                objSgXstV6 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZTkvew3.oyaOvpOs(onAction);
                    }
                };
                sFMiYa3.z3luKc(objSgXstV6);
            } else {
                objSgXstV6 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZTkvew3.oyaOvpOs(onAction);
                    }
                };
                sFMiYa3.z3luKc(objSgXstV6);
            }
            sFMiYa3.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhELbhX59K2, false, (Function0) objSgXstV6, 1, null);
            sFMiYa3.rJCQt16(1787560986);
            objSgXstV7 = sFMiYa3.sgXstV();
            if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                objSgXstV7 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.BgOcqi
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZTkvew3.n84TFkA9((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa3.z3luKc(objSgXstV7);
            }
            sFMiYa3.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQLLw0g4 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhZDWsfFRp4, true, (Function1) objSgXstV7), fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(14));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.aXYSYCVY(), mY3jR7.rjljd6i(), sFMiYa3, 54);
            iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYa3.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g4);
            function0EszJ2B0a4 = mY3jR8.eszJ2B0a();
            if (sFMiYa3.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa3.rjljd6i();
            if (sFMiYa3.eImdmIyv()) {
                sFMiYa3.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYa3.ivfTYNl();
            }
            sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYa3);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY4, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp10, mY3jR8.dUI84());
            function2AXYSYCVY4 = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            } else {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E10, mY3jR8.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(mY3jR2, "seeAllRecentText");
            String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_view_all, sFMiYa3, 0);
            androidx.compose.ui.text.ZTkvew3 zTkvew3EgsKh2 = ((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh();
            long jDUI85 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i110, sFMiYa3, 0);
            sFMiYa4 = sFMiYa3;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY2, jqavhEszJ2B0a4, jDUI85, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3EgsKh2, sFMiYa4, 48, 0, 65528);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f17)), sFMiYa4, 6);
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.chevron_right, sFMiYa4, 0), null, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(16)), "seeAllRecentIcon"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa4, 0), 0, 2, null), sFMiYa4, 432, 56);
            sFMiYa4.dUI84();
            sFMiYa4.dUI84();
            sFMiYa4.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z19 = z13;
        } else {
            if (i18 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-124466780, i12, -1, "com.paytm.android.pd.tomobilenew.compose.ui.RecentSectionCompose (RecentSectionCompose.kt:64)");
            }
            i14 = i12;
            qwG7ExJELbhX59K = androidx.lifecycle.compose.MY3jR.eLbhX59K(section.zDWsfFRp(), null, null, null, sFMiYaMK94T, 0, 7);
            lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            sFMiYaMK94T.rJCQt16(-1387856904);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1387854914);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.UjGBKKw
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZTkvew3.sMxPLer(lNd998w, fjjWA4N, qwG7ExJELbhX59K);
                    }
                });
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            qwG7ExJ = (QwG7ExJ) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1387841088);
            if (q1ORKN(qwG7ExJELbhX59K).aXYSYCVY().isEmpty()) {
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, modifier);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a5 = mY3jR9.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a5 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdEszJ2B0a7, mY3jR9.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp11, mY3jR9.dUI84());
                function2AXYSYCVY5 = mY3jR9.aXYSYCVY();
                if (sFMiYaEszJ2B0a5.eImdmIyv()) {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                } else {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E11, mY3jR9.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.uYRSwDm();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final boolean z25 = z12;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.QChIE25g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ZTkvew3.eImdmIyv(modifier, section, z25, onAction, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            z13 = z12;
            sFMiYaMK94T.uYRSwDm();
            if (z13) {
                f10 = 0;
            } else {
                f10 = 8;
            }
            float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(f10);
            float f19 = 12;
            float f110 = 8;
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(modifier, fxz8mb.GU39Hcg.qLLw0g(f19), 0.0f, 2, null), 0.0f, fQLLw0g3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f110), 5, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR10 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a8 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR10.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR11.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a8, mY3jR11.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp12, mY3jR11.dUI84());
            function2AXYSYCVY = mY3jR11.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E12, mY3jR11.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN5 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f110), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), mY3jR10.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN5);
            function0EszJ2B0a2 = mY3jR11.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY5, mY3jR11.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp13, mY3jR11.dUI84());
            function2AXYSYCVY2 = mY3jR11.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E13, mY3jR11.osx7Pl0E());
            float f111 = 4;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR2, 1.0f, false, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f111), 1, null), "recentSectionTitle");
            sFMiYaMK94T.rJCQt16(1787437285);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.UvR31Td
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZTkvew3.yxejkub((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a5, false, (Function1) objSgXstV3, 1, null);
            String strIvfTYNl3 = section.ivfTYNl();
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl3 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), 0L, fxz8mb.XR9Xco.rjljd6i(20), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null);
            int i111 = Kc.AAnYcst.textNeutralStrong;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strIvfTYNl3, jqavhZDWsfFRp5, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i111, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl3, sFMiYaMK94T, 0, 0, 65528);
            sFMiYa2 = sFMiYaMK94T;
            zBooleanValue = ((Boolean) sFMiYa2.gA0EO(androidx.compose.ui.platform.OhhnIqrf.eszJ2B0a())).booleanValue();
            sFMiYa2.rJCQt16(1787456229);
            zRtsRj = sFMiYa2.rtsRj(zBooleanValue);
            objSgXstV4 = sFMiYa2.sgXstV();
            if (zRtsRj) {
                if (zBooleanValue) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                objSgXstV4 = Boolean.valueOf(z14);
                sFMiYa2.z3luKc(objSgXstV4);
            } else {
                if (zBooleanValue) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                objSgXstV4 = Boolean.valueOf(z14);
                sFMiYa2.z3luKc(objSgXstV4);
            }
            zBooleanValue2 = ((Boolean) objSgXstV4).booleanValue();
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(1787463563);
            if (zBooleanValue2) {
                androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(24));
                sFMiYa2.rJCQt16(1787468082);
                if ((i14 & 7168) == 2048) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                objSgXstV9 = sFMiYa2.sgXstV();
                if (z20) {
                    objSgXstV9 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.O0DWnU
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZTkvew3.mTWLV(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV9);
                } else {
                    objSgXstV9 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.O0DWnU
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZTkvew3.mTWLV(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV9);
                }
                sFMiYa2.uYRSwDm();
                i15 = i14;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(p760z3.Lx1jI.pd_search, sFMiYa2, 0), yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_search, sFMiYa2, 0), S9Hj6Bxi.eszJ2B0a(com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhJAM6dcNA3, false, (Function0) objSgXstV9, 1, null), "recentSectionSearchIcon"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa2, 0), 0, 2, null), sFMiYa2, 0, 56);
                sFMiYa2 = sFMiYa2;
            } else {
                i15 = i14;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f110)), sFMiYa2, 6);
            float f112 = 18;
            androidx.compose.ui.JQAVH jqavhQ1ORKN6 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f112))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f112))), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f110), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a9 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd3.oZ7qYn(), mY3jR10.qLLw0g(), sFMiYa2, 0);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhQ1ORKN6);
            function0EszJ2B0a3 = mY3jR11.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a9, mY3jR11.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp14, mY3jR11.dUI84());
            function2AXYSYCVY3 = mY3jR11.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E14, mY3jR11.osx7Pl0E());
            aAnYcst = (p098d4.AAnYcst) CollectionsKt.firstOrNull((List) q1ORKN(qwG7ExJELbhX59K).aXYSYCVY());
            sFMiYa2.rJCQt16(1787496588);
            if (aAnYcst != null) {
                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl3 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1553693204, true, new MY3jR(aAnYcst, section), sFMiYa2, 54);
                sFMiYa2.rJCQt16(1787512476);
                objSgXstV8 = sFMiYa2.sgXstV();
                if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                    objSgXstV8 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.QLaNltKD
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZTkvew3.rJCQt16(fjjWA4N, (androidx.compose.ui.layout.CuakH3s9) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV8);
                }
                sFMiYa2.uYRSwDm();
                o4.RFQ3AA8.aXYSYCVY(mY3jRIvfTYNl3, (Function1) objSgXstV8, sFMiYa2, 54);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQLLw0g5 = androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(c1pvtY(qwG7ExJ) + fxz8mb.GU39Hcg.qLLw0g(300)), 1, null);
            sFMiYa2.rJCQt16(1787521281);
            boolean zMTWLV3 = sFMiYa2.mTWLV(qwG7ExJELbhX59K);
            i16 = i15;
            if ((i16 & 112) == 32) {
                z15 = true;
            } else {
                z15 = false;
            }
            boolean z26 = zMTWLV3 | z15;
            i17 = i16 & 7168;
            if (i17 == 2048) {
                z16 = true;
            } else {
                z16 = false;
            }
            z17 = z26 | z16;
            objSgXstV5 = sFMiYa2.sgXstV();
            if (z17) {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.YcaGN
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZTkvew3.jAM6dcNA(qwG7ExJELbhX59K, section, onAction, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.YcaGN
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZTkvew3.jAM6dcNA(qwG7ExJELbhX59K, section, onAction, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV5);
            }
            sFMiYa2.uYRSwDm();
            sFMiYa3 = sFMiYa2;
            androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhQLLw0g5, null, null, false, null, null, null, false, (Function1) objSgXstV5, sFMiYa3, 0, 254);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f110)), sFMiYa3, 6);
            androidx.compose.ui.JQAVH jqavhELbhX59K3 = o5z56vt11.eLbhX59K(mY3jR2, mY3jR10.dUI84());
            sFMiYa3.rJCQt16(1787557547);
            if (i17 == 2048) {
                z18 = true;
            } else {
                z18 = false;
            }
            objSgXstV6 = sFMiYa3.sgXstV();
            if (z18) {
                objSgXstV6 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZTkvew3.oyaOvpOs(onAction);
                    }
                };
                sFMiYa3.z3luKc(objSgXstV6);
            } else {
                objSgXstV6 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZTkvew3.oyaOvpOs(onAction);
                    }
                };
                sFMiYa3.z3luKc(objSgXstV6);
            }
            sFMiYa3.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhELbhX59K3, false, (Function0) objSgXstV6, 1, null);
            sFMiYa3.rJCQt16(1787560986);
            objSgXstV7 = sFMiYa3.sgXstV();
            if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                objSgXstV7 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.BgOcqi
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZTkvew3.n84TFkA9((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa3.z3luKc(objSgXstV7);
            }
            sFMiYa3.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQLLw0g6 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhZDWsfFRp6, true, (Function1) objSgXstV7), fxz8mb.GU39Hcg.qLLw0g(f19), fxz8mb.GU39Hcg.qLLw0g(14));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.aXYSYCVY(), mY3jR10.rjljd6i(), sFMiYa3, 54);
            iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYa3.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g6);
            function0EszJ2B0a4 = mY3jR11.eszJ2B0a();
            if (sFMiYa3.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa3.rjljd6i();
            if (sFMiYa3.eImdmIyv()) {
                sFMiYa3.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYa3.ivfTYNl();
            }
            sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYa3);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY6, mY3jR11.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp15, mY3jR11.dUI84());
            function2AXYSYCVY4 = mY3jR11.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            } else {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E15, mY3jR11.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = S9Hj6Bxi.eszJ2B0a(mY3jR2, "seeAllRecentText");
            String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_view_all, sFMiYa3, 0);
            androidx.compose.ui.text.ZTkvew3 zTkvew3EgsKh3 = ((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh();
            long jDUI86 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i111, sFMiYa3, 0);
            sFMiYa4 = sFMiYa3;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY3, jqavhEszJ2B0a6, jDUI86, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3EgsKh3, sFMiYa4, 48, 0, 65528);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f111)), sFMiYa4, 6);
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.chevron_right, sFMiYa4, 0), null, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(16)), "seeAllRecentIcon"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa4, 0), 0, 2, null), sFMiYa4, 432, 56);
            sFMiYa4.dUI84();
            sFMiYa4.dUI84();
            sFMiYa4.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z19 = z13;
        }
        oTtpwHNyeBEo2 = sFMiYa4.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.FsJiNjAN
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZTkvew3.bsO5Vo(modifier, section, z19, onAction, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rJCQt16(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.CuakH3s9 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        uYRSwDm(fjjWA4N, it2.sxIF4R1());
        return Unit.INSTANCE;
    }

    public static final Object rtsRj(int i10, p098d4.AAnYcst item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.eLbhX59K().channelUrl;
    }

    public static final fxz8mb.GU39Hcg sMxPLer(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N, QwG7ExJ qwG7ExJ) {
        return fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(uTIfLNK0(fjjWA4N) * q1ORKN(qwG7ExJ).aXYSYCVY().size()));
    }

    public static final int uTIfLNK0(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Number) fjjWA4N.getValue()).intValue();
    }

    public static final void uYRSwDm(androidx.compose.runtime.FjjWA4N fjjWA4N, int i10) {
        fjjWA4N.setValue(Integer.valueOf(i10));
    }

    public static final Unit yxejkub(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.oyaOvpOs(semantics);
        return Unit.INSTANCE;
    }
}
