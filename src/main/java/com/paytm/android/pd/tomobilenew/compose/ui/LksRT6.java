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
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class LksRT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function0 {
        public final /* synthetic */ r4.W7Cnq5.MY3jR gmzPK;
        public final /* synthetic */ Function1 njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public AAnYcst(Function1 function1, int i10, r4.W7Cnq5.MY3jR mY3jR) {
            this.njNibPNp = function1;
            this.vo5p9AUA = i10;
            this.gmzPK = mY3jR;
        }

        public final void eszJ2B0a() {
            this.njNibPNp.invoke(new r4.MY3jR.AAnYcst(this.vo5p9AUA, this.gmzPK));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            eszJ2B0a();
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
        public final /* synthetic */ r4.W7Cnq5.MY3jR njNibPNp;
        public final /* synthetic */ p524r4.W7Cnq5 vo5p9AUA;

        public MY3jR(r4.W7Cnq5.MY3jR mY3jR, p524r4.W7Cnq5 w7Cnq5) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = w7Cnq5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit eLbhX59K() {
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2002955552, i10, -1, "com.paytm.android.pd.tomobilenew.compose.ui.ContactSectionCompose.<anonymous>.<anonymous>.<anonymous> (ContactSectionCompose.kt:137)");
            }
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 2, null);
            r4.W7Cnq5.MY3jR mY3jR = this.njNibPNp;
            boolean zELbhX59K = this.vo5p9AUA.eLbhX59K();
            sFMiYa.rJCQt16(-32547974);
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.H8UuVVi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LksRT6.MY3jR.eLbhX59K();
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            com.paytm.android.pd.tomobilenew.compose.ui.N1vNRFSd.eLbhX59K(jqavhQ1ORKN, mY3jR, "", false, zELbhX59K, (Function0) objSgXstV, sFMiYa, 200070, 0);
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
        public final /* synthetic */ r4.W7Cnq5.MY3jR gmzPK;
        public final /* synthetic */ Function1 njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public RFQ3AA8(Function1 function1, int i10, r4.W7Cnq5.MY3jR mY3jR) {
            this.njNibPNp = function1;
            this.vo5p9AUA = i10;
            this.gmzPK = mY3jR;
        }

        public final void eszJ2B0a() {
            this.njNibPNp.invoke(new r4.MY3jR.AAnYcst(this.vo5p9AUA, this.gmzPK));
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
        final /* synthetic */ p524r4.W7Cnq5 $section$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(List list, Function1 function1, p524r4.W7Cnq5 w7Cnq5) {
            super(4);
            this.$items = list;
            this.$onAction$inlined = function1;
            this.$section$inlined = w7Cnq5;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (sFMiYa.mTWLV(rfq3aa8) ? 4 : 2) | i11;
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
            r4.W7Cnq5.MY3jR mY3jR = (r4.W7Cnq5.MY3jR) this.$items.get(i10);
            sFMiYa.rJCQt16(-747671121);
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYa.rJCQt16(-716852042);
            int i13 = (i12 & 112) ^ 48;
            boolean z10 = true;
            boolean zMTWLV = sFMiYa.mTWLV(this.$onAction$inlined) | ((i13 > 32 && sFMiYa.n84TFkA9(i10)) || (i12 & 48) == 32) | sFMiYa.mTWLV(mY3jR);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new AAnYcst(this.$onAction$inlined, i10, mY3jR);
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(mY3jR2, false, (Function0) objSgXstV, 1, null);
            boolean zELbhX59K = this.$section$inlined.eLbhX59K();
            sFMiYa.rJCQt16(-716840722);
            boolean zMTWLV2 = sFMiYa.mTWLV(this.$onAction$inlined);
            if ((i13 <= 32 || !sFMiYa.n84TFkA9(i10)) && (i12 & 48) != 32) {
                z10 = false;
            }
            boolean zMTWLV3 = zMTWLV2 | z10 | sFMiYa.mTWLV(mY3jR);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV3 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new RFQ3AA8(this.$onAction$inlined, i10, mY3jR);
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            com.paytm.android.pd.tomobilenew.compose.ui.N1vNRFSd.eLbhX59K(jqavhZDWsfFRp, mY3jR, "", true, zELbhX59K, (Function0) objSgXstV2, sFMiYa, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 0);
            sFMiYa.uYRSwDm();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    public static final Object bsO5Vo(int i10, r4.W7Cnq5.MY3jR item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.eLbhX59K();
    }

    public static final Unit c1pvtY(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.INSTANCE;
    }

    public static final Unit eImdmIyv(Function1 function1) {
        function1.invoke(r4.MY3jR.XbU7b.eszJ2B0a);
        return Unit.INSTANCE;
    }

    public static final Unit eTQUrp(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.oyaOvpOs(semantics);
        return Unit.INSTANCE;
    }

    public static final fxz8mb.GU39Hcg jAM6dcNA(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N, QwG7ExJ qwG7ExJ) {
        return fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(mTWLV(fjjWA4N) * uYRSwDm(qwG7ExJ).zDWsfFRp().size()));
    }

    public static final Unit mK94T(Function1 function1) {
        function1.invoke(p524r4.MY3jR.C2214MY3jR.eszJ2B0a);
        return Unit.INSTANCE;
    }

    public static final int mTWLV(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Number) fjjWA4N.getValue()).intValue();
    }

    public static final Unit n84TFkA9(QwG7ExJ qwG7ExJ, Function1 function1, p524r4.W7Cnq5 w7Cnq5, androidx.compose.foundation.lazy.LksRT6 LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        ComposeList composeListZDWsfFRp = uYRSwDm(qwG7ExJ).zDWsfFRp();
        LazyColumn.rjljd6i(composeListZDWsfFRp.size(), new LNd998w(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.SFMiYa
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LksRT6.bsO5Vo(((Integer) obj).intValue(), (r4.W7Cnq5.MY3jR) obj2);
            }
        }, composeListZDWsfFRp), new N1vNRFSd(composeListZDWsfFRp), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1091073711, true, new XbU7b(composeListZDWsfFRp, function1, w7Cnq5)));
        return Unit.INSTANCE;
    }

    public static final Unit nyeBEo(Function1 function1) {
        function1.invoke(r4.MY3jR.RFQ3AA8.eszJ2B0a);
        return Unit.INSTANCE;
    }

    public static final Unit oyaOvpOs(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.CuakH3s9 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        rJCQt16(fjjWA4N, it2.sxIF4R1());
        return Unit.INSTANCE;
    }

    public static final void rJCQt16(androidx.compose.runtime.FjjWA4N fjjWA4N, int i10) {
        fjjWA4N.setValue(Integer.valueOf(i10));
    }

    public static final float rtsRj(QwG7ExJ qwG7ExJ) {
        return ((fxz8mb.GU39Hcg) qwG7ExJ.getValue()).rJCQt16();
    }

    public static final Unit sMxPLer(Function1 function1) {
        function1.invoke(r4.MY3jR.JQAVH.eszJ2B0a);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0276  */
    /* JADX WARN: Code duplicated, block: B:103:0x027a  */
    /* JADX WARN: Code duplicated, block: B:106:0x029b  */
    /* JADX WARN: Code duplicated, block: B:108:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:111:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:114:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:116:0x03d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:121:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:125:0x0402  */
    /* JADX WARN: Code duplicated, block: B:127:0x0419  */
    /* JADX WARN: Code duplicated, block: B:128:0x041b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0422  */
    /* JADX WARN: Code duplicated, block: B:133:0x0428  */
    /* JADX WARN: Code duplicated, block: B:137:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:140:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:141:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:144:0x0506  */
    /* JADX WARN: Code duplicated, block: B:146:0x0514  */
    /* JADX WARN: Code duplicated, block: B:149:0x0533  */
    /* JADX WARN: Code duplicated, block: B:151:0x0553  */
    /* JADX WARN: Code duplicated, block: B:154:0x0575  */
    /* JADX WARN: Code duplicated, block: B:155:0x0584  */
    /* JADX WARN: Code duplicated, block: B:158:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:160:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:164:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:165:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:168:0x0607  */
    /* JADX WARN: Code duplicated, block: B:169:0x0609  */
    /* JADX WARN: Code duplicated, block: B:172:0x0611  */
    /* JADX WARN: Code duplicated, block: B:174:0x0617  */
    /* JADX WARN: Code duplicated, block: B:177:0x064f  */
    /* JADX WARN: Code duplicated, block: B:179:0x066d  */
    /* JADX WARN: Code duplicated, block: B:180:0x066f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0676  */
    /* JADX WARN: Code duplicated, block: B:185:0x067c  */
    /* JADX WARN: Code duplicated, block: B:188:0x069f  */
    /* JADX WARN: Code duplicated, block: B:191:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:194:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:195:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:198:0x0714  */
    /* JADX WARN: Code duplicated, block: B:200:0x0722  */
    /* JADX WARN: Code duplicated, block: B:203:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:205:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:206:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:209:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:211:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:214:0x0814  */
    /* JADX WARN: Code duplicated, block: B:215:0x0816  */
    /* JADX WARN: Code duplicated, block: B:218:0x081d  */
    /* JADX WARN: Code duplicated, block: B:220:0x0823  */
    /* JADX WARN: Code duplicated, block: B:224:0x084c  */
    /* JADX WARN: Code duplicated, block: B:228:0x0856  */
    /* JADX WARN: Code duplicated, block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x009e  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x0191  */
    /* JADX WARN: Code duplicated, block: B:84:0x0199  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:94:0x0210  */
    /* JADX WARN: Code duplicated, block: B:96:0x021e  */
    /* JADX WARN: Code duplicated, block: B:99:0x026a  */
    public static final void uTIfLNK0(final androidx.compose.ui.JQAVH modifier, final p524r4.W7Cnq5 section, boolean z10, final Function1 onAction, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        boolean z11;
        int i13;
        boolean z12;
        int i14;
        QwG7ExJ qwG7ExJELbhX59K;
        boolean z13;
        float f10;
        float f11;
        float f12;
        androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd;
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR;
        int iEszJ2B0a;
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6;
        androidx.compose.ui.JQAVH.MY3jR mY3jR3;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR4;
        int i15;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        boolean zBooleanValue;
        boolean zRtsRj;
        Object objSgXstV2;
        boolean z14;
        boolean zBooleanValue2;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        int i16;
        boolean z15;
        Object objSgXstV3;
        boolean z16;
        Object objSgXstV4;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        final boolean z17;
        final fxz8mb.LNd998w lNd998w;
        Object objSgXstV5;
        final androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV6;
        final QwG7ExJ qwG7ExJ;
        r4.W7Cnq5.MY3jR mY3jR5;
        int i17;
        boolean z18;
        boolean z19;
        boolean z20;
        Object objSgXstV7;
        boolean z21;
        Object objSgXstV8;
        Object objSgXstV9;
        int iEszJ2B0a4;
        Function0 function0EszJ2B0a4;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4;
        Function2 function2AXYSYCVY4;
        Object objSgXstV10;
        boolean z22;
        Object objSgXstV11;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2629195);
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
                    androidx.compose.runtime.Gyx10a.rrOpSI(2629195, i12, -1, "com.paytm.android.pd.tomobilenew.compose.ui.ContactSectionCompose (ContactSectionCompose.kt:60)");
                }
                i14 = i12;
                qwG7ExJELbhX59K = androidx.lifecycle.compose.MY3jR.eLbhX59K(section.zDWsfFRp(), null, null, null, sFMiYaMK94T, 0, 7);
                sFMiYaMK94T.rJCQt16(613866688);
                if (!uYRSwDm(qwG7ExJELbhX59K).eLbhX59K() && uYRSwDm(qwG7ExJELbhX59K).zDWsfFRp().isEmpty()) {
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, modifier);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a5 = mY3jR6.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdEszJ2B0a, mY3jR6.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp, mY3jR6.dUI84());
                    Function2 function2AXYSYCVY5 = mY3jR6.aXYSYCVY();
                    if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                        sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                        sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E, mY3jR6.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo2 != null) {
                        final boolean z23 = z12;
                        oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.Bv3FS
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return LksRT6.yxejkub(modifier, section, z23, onAction, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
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
                f11 = 12;
                f12 = 8;
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(modifier, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 2, null), 0.0f, fQLLw0g, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 5, null);
                n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
                mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
                function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp3, mY3jR2.dUI84());
                function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR2.osx7Pl0E());
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR3, 1.0f, false, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(2), 1, null), "contactSectionTitle");
                sFMiYaMK94T.rJCQt16(-1686029146);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR4.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.eTQUrp((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a, false, (Function1) objSgXstV, 1, null);
                String strIvfTYNl = section.ivfTYNl();
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), 0L, fxz8mb.XR9Xco.rjljd6i(20), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null);
                i15 = Kc.AAnYcst.textNeutralStrong;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(strIvfTYNl, jqavhZDWsfFRp, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i15, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 0, 65528);
                sFMiYa2 = sFMiYaMK94T;
                zBooleanValue = ((Boolean) sFMiYa2.gA0EO(androidx.compose.ui.platform.OhhnIqrf.eszJ2B0a())).booleanValue();
                sFMiYa2.rJCQt16(-1686010105);
                zRtsRj = sFMiYa2.rtsRj(zBooleanValue);
                objSgXstV2 = sFMiYa2.sgXstV();
                if (zRtsRj || objSgXstV2 == mY3jR4.eszJ2B0a()) {
                    if (!zBooleanValue || p760z3.RFQ3AA8.eszJ2B0a().oyaOvpOs().rrOpSI("tmContactsHeaderSearchIcon", true)) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    objSgXstV2 = Boolean.valueOf(z14);
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                zBooleanValue2 = ((Boolean) objSgXstV2).booleanValue();
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(-1686002737);
                if (zBooleanValue2) {
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(24));
                    sFMiYa2.rJCQt16(-1685998188);
                    if ((i14 & 7168) == 2048) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    objSgXstV11 = sFMiYa2.sgXstV();
                    if (z22 || objSgXstV11 == mY3jR4.eszJ2B0a()) {
                        objSgXstV11 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.Gyx10a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LksRT6.nyeBEo(onAction);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV11);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(p760z3.Lx1jI.pd_search, sFMiYa2, 0), yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_search, sFMiYa2, 0), S9Hj6Bxi.eszJ2B0a(com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhJAM6dcNA, false, (Function0) objSgXstV11, 1, null), "contactSectionSearchIcon"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa2, 0), 0, 2, null), sFMiYa2, 0, 56);
                    sFMiYa2 = sFMiYa2;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, 6);
                float f13 = 18;
                androidx.compose.ui.JQAVH jqavhQ1ORKN2 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR.qLLw0g(), sFMiYa2, 0);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhQ1ORKN2);
                function0EszJ2B0a3 = mY3jR2.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a3, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp4, mY3jR2.dUI84());
                function2AXYSYCVY3 = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E4, mY3jR2.osx7Pl0E());
                if (uYRSwDm(qwG7ExJELbhX59K).eLbhX59K()) {
                    sFMiYa2.rJCQt16(-725394339);
                    lNd998w = (fxz8mb.LNd998w) sFMiYa2.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                    sFMiYa2.rJCQt16(-1685968457);
                    objSgXstV5 = sFMiYa2.sgXstV();
                    if (objSgXstV5 == mY3jR4.eszJ2B0a()) {
                        objSgXstV5 = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                        sFMiYa2.z3luKc(objSgXstV5);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV5;
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.rJCQt16(-1685966145);
                    objSgXstV6 = sFMiYa2.sgXstV();
                    if (objSgXstV6 == mY3jR4.eszJ2B0a()) {
                        qwG7ExJ = qwG7ExJELbhX59K;
                        objSgXstV6 = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.NUIvmoc
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LksRT6.jAM6dcNA(lNd998w, fjjWA4N, qwG7ExJ);
                            }
                        });
                        sFMiYa2.z3luKc(objSgXstV6);
                    } else {
                        qwG7ExJ = qwG7ExJELbhX59K;
                    }
                    QwG7ExJ qwG7ExJ2 = (QwG7ExJ) objSgXstV6;
                    sFMiYa2.uYRSwDm();
                    mY3jR5 = (r4.W7Cnq5.MY3jR) CollectionsKt.firstOrNull((List) uYRSwDm(qwG7ExJ).zDWsfFRp());
                    sFMiYa2.rJCQt16(-1685958020);
                    if (mY3jR5 != null) {
                        androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2002955552, true, new MY3jR(mY3jR5, section), sFMiYa2, 54);
                        sFMiYa2.rJCQt16(-1685942690);
                        objSgXstV10 = sFMiYa2.sgXstV();
                        if (objSgXstV10 == mY3jR4.eszJ2B0a()) {
                            objSgXstV10 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.O5Z56VT6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LksRT6.oyaOvpOs(fjjWA4N, (androidx.compose.ui.layout.CuakH3s9) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV10);
                        }
                        sFMiYa2.uYRSwDm();
                        o4.RFQ3AA8.aXYSYCVY(mY3jRIvfTYNl, (Function1) objSgXstV10, sFMiYa2, 54);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(rtsRj(qwG7ExJ2) + fxz8mb.GU39Hcg.qLLw0g(300)), 1, null);
                    sFMiYa2.rJCQt16(-1685934031);
                    boolean zMTWLV = sFMiYa2.mTWLV(qwG7ExJ);
                    i17 = i14 & 7168;
                    if (i17 == 2048) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    boolean z24 = zMTWLV | z18;
                    if ((i14 & 112) == 32) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    z20 = z19 | z24;
                    objSgXstV7 = sFMiYa2.sgXstV();
                    if (z20 || objSgXstV7 == mY3jR4.eszJ2B0a()) {
                        objSgXstV7 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.AXWzg4r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.n84TFkA9(qwG7ExJ, onAction, section, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV7);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYa2;
                    androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhQLLw0g, null, null, false, null, null, null, false, (Function1) objSgXstV7, sFMiYa4, 0, 254);
                    sFMiYa3 = sFMiYa4;
                    if (!uYRSwDm(qwG7ExJ).zDWsfFRp().isEmpty()) {
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa3, 6);
                        androidx.compose.ui.JQAVH jqavhELbhX59K = o5z56vt6.eLbhX59K(mY3jR3, mY3jR.dUI84());
                        sFMiYa3.rJCQt16(-1685901971);
                        if (i17 == 2048) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        objSgXstV8 = sFMiYa3.sgXstV();
                        if (z21 || objSgXstV8 == mY3jR4.eszJ2B0a()) {
                            objSgXstV8 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.JmXmcSi
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return LksRT6.sMxPLer(onAction);
                                }
                            };
                            sFMiYa3.z3luKc(objSgXstV8);
                        }
                        sFMiYa3.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhELbhX59K, false, (Function0) objSgXstV8, 1, null);
                        sFMiYa3.rJCQt16(-1685898373);
                        objSgXstV9 = sFMiYa3.sgXstV();
                        if (objSgXstV9 == mY3jR4.eszJ2B0a()) {
                            objSgXstV9 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.Jg4Z0Io9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LksRT6.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa3.z3luKc(objSgXstV9);
                        }
                        sFMiYa3.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhQLLw0g2 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhZDWsfFRp2, true, (Function1) objSgXstV9), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(14));
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.aXYSYCVY(), mY3jR.rjljd6i(), sFMiYa3, 54);
                        iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYa3.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g2);
                        function0EszJ2B0a4 = mY3jR2.eszJ2B0a();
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
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY2, mY3jR2.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp5, mY3jR2.dUI84());
                        function2AXYSYCVY4 = mY3jR2.aXYSYCVY();
                        if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E5, mY3jR2.osx7Pl0E());
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_view_all, sFMiYa3, 0), S9Hj6Bxi.eszJ2B0a(mY3jR3, "seeAllContactText"), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i15, sFMiYa3, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa3, 48, 0, 65528);
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa3, 6);
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.chevron_right, sFMiYa3, 0), null, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(16)), "seeAllContactIcon"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa3, 0), 0, 2, null), sFMiYa3, 432, 56);
                        sFMiYa3 = sFMiYa3;
                        sFMiYa3.dUI84();
                    }
                    sFMiYa3.uYRSwDm();
                } else {
                    sFMiYa2.rJCQt16(-722068411);
                    boolean zOsx7Pl0E = uYRSwDm(qwG7ExJELbhX59K).osx7Pl0E();
                    boolean zDUI84 = uYRSwDm(qwG7ExJELbhX59K).dUI84();
                    sFMiYa2.rJCQt16(-1685850923);
                    i16 = i14 & 7168;
                    if (i16 == 2048) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    objSgXstV3 = sFMiYa2.sgXstV();
                    if (z15 || objSgXstV3 == mY3jR4.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.XR9Xco
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LksRT6.eImdmIyv(onAction);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV3);
                    }
                    Function0 function0 = (Function0) objSgXstV3;
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.rJCQt16(-1685846310);
                    if (i16 == 2048) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    objSgXstV4 = sFMiYa2.sgXstV();
                    if (z16 || objSgXstV4 == mY3jR4.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.VVpVRy
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LksRT6.mK94T(onAction);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYa2;
                    Lx1jI.osx7Pl0E(null, zOsx7Pl0E, false, zDUI84, function0, (Function0) objSgXstV4, sFMiYa5, 0, 5);
                    sFMiYa3 = sFMiYa5;
                    sFMiYa3.uYRSwDm();
                }
                sFMiYa3.dUI84();
                sFMiYa3.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z17 = z13;
            } else {
                sFMiYaMK94T.qLLw0g();
                z17 = z11;
                sFMiYa3 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.U080F
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LksRT6.wtGiK9b(modifier, section, z17, onAction, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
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
                androidx.compose.runtime.Gyx10a.rrOpSI(2629195, i12, -1, "com.paytm.android.pd.tomobilenew.compose.ui.ContactSectionCompose (ContactSectionCompose.kt:60)");
            }
            i14 = i12;
            qwG7ExJELbhX59K = androidx.lifecycle.compose.MY3jR.eLbhX59K(section.zDWsfFRp(), null, null, null, sFMiYaMK94T, 0, 7);
            sFMiYaMK94T.rJCQt16(613866688);
            if (!uYRSwDm(qwG7ExJELbhX59K).eLbhX59K()) {
            }
            z13 = z12;
            sFMiYaMK94T.uYRSwDm();
            if (z13) {
                f10 = 0;
            } else {
                f10 = 8;
            }
            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f10);
            f11 = 12;
            f12 = 8;
            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(modifier, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 2, null), 0.0f, fQLLw0g2, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 5, null);
            n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd.oZ7qYn();
            mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm2);
            mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR2.dUI84());
            function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR2.osx7Pl0E());
            o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN3 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN3);
            function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp7, mY3jR2.dUI84());
            function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E7, mY3jR2.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR3, 1.0f, false, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(2), 1, null), "contactSectionTitle");
            sFMiYaMK94T.rJCQt16(-1686029146);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR4.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LksRT6.eTQUrp((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a2, false, (Function1) objSgXstV, 1, null);
            String strIvfTYNl2 = section.ivfTYNl();
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl2 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), 0L, fxz8mb.XR9Xco.rjljd6i(20), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null);
            i15 = Kc.AAnYcst.textNeutralStrong;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strIvfTYNl2, jqavhZDWsfFRp3, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i15, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl2, sFMiYaMK94T, 0, 0, 65528);
            sFMiYa2 = sFMiYaMK94T;
            zBooleanValue = ((Boolean) sFMiYa2.gA0EO(androidx.compose.ui.platform.OhhnIqrf.eszJ2B0a())).booleanValue();
            sFMiYa2.rJCQt16(-1686010105);
            zRtsRj = sFMiYa2.rtsRj(zBooleanValue);
            objSgXstV2 = sFMiYa2.sgXstV();
            if (zRtsRj) {
                if (zBooleanValue) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                objSgXstV2 = Boolean.valueOf(z14);
                sFMiYa2.z3luKc(objSgXstV2);
            } else {
                if (zBooleanValue) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                objSgXstV2 = Boolean.valueOf(z14);
                sFMiYa2.z3luKc(objSgXstV2);
            }
            zBooleanValue2 = ((Boolean) objSgXstV2).booleanValue();
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-1686002737);
            if (zBooleanValue2) {
                androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(24));
                sFMiYa2.rJCQt16(-1685998188);
                if ((i14 & 7168) == 2048) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                objSgXstV11 = sFMiYa2.sgXstV();
                if (z22) {
                    objSgXstV11 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.Gyx10a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.nyeBEo(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV11);
                } else {
                    objSgXstV11 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.Gyx10a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.nyeBEo(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV11);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(p760z3.Lx1jI.pd_search, sFMiYa2, 0), yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_search, sFMiYa2, 0), S9Hj6Bxi.eszJ2B0a(com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhJAM6dcNA2, false, (Function0) objSgXstV11, 1, null), "contactSectionSearchIcon"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa2, 0), 0, 2, null), sFMiYa2, 0, 56);
                sFMiYa2 = sFMiYa2;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, 6);
            float f14 = 18;
            androidx.compose.ui.JQAVH jqavhQ1ORKN4 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR.qLLw0g(), sFMiYa2, 0);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhQ1ORKN4);
            function0EszJ2B0a3 = mY3jR2.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a5, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp8, mY3jR2.dUI84());
            function2AXYSYCVY3 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E8, mY3jR2.osx7Pl0E());
            if (uYRSwDm(qwG7ExJELbhX59K).eLbhX59K()) {
                sFMiYa2.rJCQt16(-725394339);
                lNd998w = (fxz8mb.LNd998w) sFMiYa2.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                sFMiYa2.rJCQt16(-1685968457);
                objSgXstV5 = sFMiYa2.sgXstV();
                if (objSgXstV5 == mY3jR4.eszJ2B0a()) {
                    objSgXstV5 = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                    sFMiYa2.z3luKc(objSgXstV5);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV5;
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(-1685966145);
                objSgXstV6 = sFMiYa2.sgXstV();
                if (objSgXstV6 == mY3jR4.eszJ2B0a()) {
                    qwG7ExJ = qwG7ExJELbhX59K;
                    objSgXstV6 = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.NUIvmoc
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.jAM6dcNA(lNd998w, fjjWA4N, qwG7ExJ);
                        }
                    });
                    sFMiYa2.z3luKc(objSgXstV6);
                } else {
                    qwG7ExJ = qwG7ExJELbhX59K;
                }
                QwG7ExJ qwG7ExJ3 = (QwG7ExJ) objSgXstV6;
                sFMiYa2.uYRSwDm();
                mY3jR5 = (r4.W7Cnq5.MY3jR) CollectionsKt.firstOrNull((List) uYRSwDm(qwG7ExJ).zDWsfFRp());
                sFMiYa2.rJCQt16(-1685958020);
                if (mY3jR5 != null) {
                    androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl2 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2002955552, true, new MY3jR(mY3jR5, section), sFMiYa2, 54);
                    sFMiYa2.rJCQt16(-1685942690);
                    objSgXstV10 = sFMiYa2.sgXstV();
                    if (objSgXstV10 == mY3jR4.eszJ2B0a()) {
                        objSgXstV10 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.O5Z56VT6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.oyaOvpOs(fjjWA4N, (androidx.compose.ui.layout.CuakH3s9) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV10);
                    }
                    sFMiYa2.uYRSwDm();
                    o4.RFQ3AA8.aXYSYCVY(mY3jRIvfTYNl2, (Function1) objSgXstV10, sFMiYa2, 54);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQLLw0g3 = androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(rtsRj(qwG7ExJ3) + fxz8mb.GU39Hcg.qLLw0g(300)), 1, null);
                sFMiYa2.rJCQt16(-1685934031);
                boolean zMTWLV2 = sFMiYa2.mTWLV(qwG7ExJ);
                i17 = i14 & 7168;
                if (i17 == 2048) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean z25 = zMTWLV2 | z18;
                if ((i14 & 112) == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                z20 = z19 | z25;
                objSgXstV7 = sFMiYa2.sgXstV();
                if (z20) {
                    objSgXstV7 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.n84TFkA9(qwG7ExJ, onAction, section, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.n84TFkA9(qwG7ExJ, onAction, section, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV7);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYa2;
                androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhQLLw0g3, null, null, false, null, null, null, false, (Function1) objSgXstV7, sFMiYa6, 0, 254);
                sFMiYa3 = sFMiYa6;
                if (!uYRSwDm(qwG7ExJ).zDWsfFRp().isEmpty()) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa3, 6);
                    androidx.compose.ui.JQAVH jqavhELbhX59K2 = o5z56vt6.eLbhX59K(mY3jR3, mY3jR.dUI84());
                    sFMiYa3.rJCQt16(-1685901971);
                    if (i17 == 2048) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    objSgXstV8 = sFMiYa3.sgXstV();
                    if (z21) {
                        objSgXstV8 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.JmXmcSi
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LksRT6.sMxPLer(onAction);
                            }
                        };
                        sFMiYa3.z3luKc(objSgXstV8);
                    } else {
                        objSgXstV8 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.JmXmcSi
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LksRT6.sMxPLer(onAction);
                            }
                        };
                        sFMiYa3.z3luKc(objSgXstV8);
                    }
                    sFMiYa3.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhELbhX59K2, false, (Function0) objSgXstV8, 1, null);
                    sFMiYa3.rJCQt16(-1685898373);
                    objSgXstV9 = sFMiYa3.sgXstV();
                    if (objSgXstV9 == mY3jR4.eszJ2B0a()) {
                        objSgXstV9 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.Jg4Z0Io9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYa3.z3luKc(objSgXstV9);
                    }
                    sFMiYa3.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhQLLw0g4 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhZDWsfFRp4, true, (Function1) objSgXstV9), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(14));
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.aXYSYCVY(), mY3jR.rjljd6i(), sFMiYa3, 54);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYa3.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g4);
                    function0EszJ2B0a4 = mY3jR2.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY4, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp9, mY3jR2.dUI84());
                    function2AXYSYCVY4 = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E9, mY3jR2.osx7Pl0E());
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_view_all, sFMiYa3, 0), S9Hj6Bxi.eszJ2B0a(mY3jR3, "seeAllContactText"), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i15, sFMiYa3, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa3, 48, 0, 65528);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa3, 6);
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.chevron_right, sFMiYa3, 0), null, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(16)), "seeAllContactIcon"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa3, 0), 0, 2, null), sFMiYa3, 432, 56);
                    sFMiYa3 = sFMiYa3;
                    sFMiYa3.dUI84();
                }
                sFMiYa3.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(-722068411);
                boolean zOsx7Pl0E2 = uYRSwDm(qwG7ExJELbhX59K).osx7Pl0E();
                boolean zDUI85 = uYRSwDm(qwG7ExJELbhX59K).dUI84();
                sFMiYa2.rJCQt16(-1685850923);
                i16 = i14 & 7168;
                if (i16 == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objSgXstV3 = sFMiYa2.sgXstV();
                if (z15) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.XR9Xco
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.eImdmIyv(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.XR9Xco
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.eImdmIyv(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV3);
                }
                Function0 function1 = (Function0) objSgXstV3;
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(-1685846310);
                if (i16 == 2048) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                objSgXstV4 = sFMiYa2.sgXstV();
                if (z16) {
                    objSgXstV4 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.VVpVRy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.mK94T(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.VVpVRy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.mK94T(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa7 = sFMiYa2;
                Lx1jI.osx7Pl0E(null, zOsx7Pl0E2, false, zDUI85, function1, (Function0) objSgXstV4, sFMiYa7, 0, 5);
                sFMiYa3 = sFMiYa7;
                sFMiYa3.uYRSwDm();
            }
            sFMiYa3.dUI84();
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z17 = z13;
        } else {
            if (i18 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2629195, i12, -1, "com.paytm.android.pd.tomobilenew.compose.ui.ContactSectionCompose (ContactSectionCompose.kt:60)");
            }
            i14 = i12;
            qwG7ExJELbhX59K = androidx.lifecycle.compose.MY3jR.eLbhX59K(section.zDWsfFRp(), null, null, null, sFMiYaMK94T, 0, 7);
            sFMiYaMK94T.rJCQt16(613866688);
            if (!uYRSwDm(qwG7ExJELbhX59K).eLbhX59K()) {
            }
            z13 = z12;
            sFMiYaMK94T.uYRSwDm();
            if (z13) {
                f10 = 0;
            } else {
                f10 = 8;
            }
            float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(f10);
            f11 = 12;
            f12 = 8;
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(modifier, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 2, null), 0.0f, fQLLw0g3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 5, null);
            n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd.oZ7qYn();
            mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm3);
            mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a6, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR2.dUI84());
            function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E10, mY3jR2.osx7Pl0E());
            o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN5 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN5);
            function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY5, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11, mY3jR2.dUI84());
            function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11, mY3jR2.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR3, 1.0f, false, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(2), 1, null), "contactSectionTitle");
            sFMiYaMK94T.rJCQt16(-1686029146);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR4.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LksRT6.eTQUrp((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a3, false, (Function1) objSgXstV, 1, null);
            String strIvfTYNl3 = section.ivfTYNl();
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl3 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), 0L, fxz8mb.XR9Xco.rjljd6i(20), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null);
            i15 = Kc.AAnYcst.textNeutralStrong;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strIvfTYNl3, jqavhZDWsfFRp5, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i15, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl3, sFMiYaMK94T, 0, 0, 65528);
            sFMiYa2 = sFMiYaMK94T;
            zBooleanValue = ((Boolean) sFMiYa2.gA0EO(androidx.compose.ui.platform.OhhnIqrf.eszJ2B0a())).booleanValue();
            sFMiYa2.rJCQt16(-1686010105);
            zRtsRj = sFMiYa2.rtsRj(zBooleanValue);
            objSgXstV2 = sFMiYa2.sgXstV();
            if (zRtsRj) {
                if (zBooleanValue) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                objSgXstV2 = Boolean.valueOf(z14);
                sFMiYa2.z3luKc(objSgXstV2);
            } else {
                if (zBooleanValue) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                objSgXstV2 = Boolean.valueOf(z14);
                sFMiYa2.z3luKc(objSgXstV2);
            }
            zBooleanValue2 = ((Boolean) objSgXstV2).booleanValue();
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-1686002737);
            if (zBooleanValue2) {
                androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(24));
                sFMiYa2.rJCQt16(-1685998188);
                if ((i14 & 7168) == 2048) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                objSgXstV11 = sFMiYa2.sgXstV();
                if (z22) {
                    objSgXstV11 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.Gyx10a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.nyeBEo(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV11);
                } else {
                    objSgXstV11 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.Gyx10a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.nyeBEo(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV11);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(p760z3.Lx1jI.pd_search, sFMiYa2, 0), yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_search, sFMiYa2, 0), S9Hj6Bxi.eszJ2B0a(com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhJAM6dcNA3, false, (Function0) objSgXstV11, 1, null), "contactSectionSearchIcon"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa2, 0), 0, 2, null), sFMiYa2, 0, 56);
                sFMiYa2 = sFMiYa2;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, 6);
            float f15 = 18;
            androidx.compose.ui.JQAVH jqavhQ1ORKN6 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f15))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f15))), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR.qLLw0g(), sFMiYa2, 0);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhQ1ORKN6);
            function0EszJ2B0a3 = mY3jR2.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a7, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp12, mY3jR2.dUI84());
            function2AXYSYCVY3 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E12, mY3jR2.osx7Pl0E());
            if (uYRSwDm(qwG7ExJELbhX59K).eLbhX59K()) {
                sFMiYa2.rJCQt16(-725394339);
                lNd998w = (fxz8mb.LNd998w) sFMiYa2.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                sFMiYa2.rJCQt16(-1685968457);
                objSgXstV5 = sFMiYa2.sgXstV();
                if (objSgXstV5 == mY3jR4.eszJ2B0a()) {
                    objSgXstV5 = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                    sFMiYa2.z3luKc(objSgXstV5);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV5;
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(-1685966145);
                objSgXstV6 = sFMiYa2.sgXstV();
                if (objSgXstV6 == mY3jR4.eszJ2B0a()) {
                    qwG7ExJ = qwG7ExJELbhX59K;
                    objSgXstV6 = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.NUIvmoc
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.jAM6dcNA(lNd998w, fjjWA4N, qwG7ExJ);
                        }
                    });
                    sFMiYa2.z3luKc(objSgXstV6);
                } else {
                    qwG7ExJ = qwG7ExJELbhX59K;
                }
                QwG7ExJ qwG7ExJ4 = (QwG7ExJ) objSgXstV6;
                sFMiYa2.uYRSwDm();
                mY3jR5 = (r4.W7Cnq5.MY3jR) CollectionsKt.firstOrNull((List) uYRSwDm(qwG7ExJ).zDWsfFRp());
                sFMiYa2.rJCQt16(-1685958020);
                if (mY3jR5 != null) {
                    androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl3 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2002955552, true, new MY3jR(mY3jR5, section), sFMiYa2, 54);
                    sFMiYa2.rJCQt16(-1685942690);
                    objSgXstV10 = sFMiYa2.sgXstV();
                    if (objSgXstV10 == mY3jR4.eszJ2B0a()) {
                        objSgXstV10 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.O5Z56VT6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.oyaOvpOs(fjjWA4N, (androidx.compose.ui.layout.CuakH3s9) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV10);
                    }
                    sFMiYa2.uYRSwDm();
                    o4.RFQ3AA8.aXYSYCVY(mY3jRIvfTYNl3, (Function1) objSgXstV10, sFMiYa2, 54);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQLLw0g5 = androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(rtsRj(qwG7ExJ4) + fxz8mb.GU39Hcg.qLLw0g(300)), 1, null);
                sFMiYa2.rJCQt16(-1685934031);
                boolean zMTWLV3 = sFMiYa2.mTWLV(qwG7ExJ);
                i17 = i14 & 7168;
                if (i17 == 2048) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean z26 = zMTWLV3 | z18;
                if ((i14 & 112) == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                z20 = z19 | z26;
                objSgXstV7 = sFMiYa2.sgXstV();
                if (z20) {
                    objSgXstV7 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.n84TFkA9(qwG7ExJ, onAction, section, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.n84TFkA9(qwG7ExJ, onAction, section, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV7);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa8 = sFMiYa2;
                androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhQLLw0g5, null, null, false, null, null, null, false, (Function1) objSgXstV7, sFMiYa8, 0, 254);
                sFMiYa3 = sFMiYa8;
                if (!uYRSwDm(qwG7ExJ).zDWsfFRp().isEmpty()) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa3, 6);
                    androidx.compose.ui.JQAVH jqavhELbhX59K3 = o5z56vt6.eLbhX59K(mY3jR3, mY3jR.dUI84());
                    sFMiYa3.rJCQt16(-1685901971);
                    if (i17 == 2048) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    objSgXstV8 = sFMiYa3.sgXstV();
                    if (z21) {
                        objSgXstV8 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.JmXmcSi
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LksRT6.sMxPLer(onAction);
                            }
                        };
                        sFMiYa3.z3luKc(objSgXstV8);
                    } else {
                        objSgXstV8 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.JmXmcSi
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return LksRT6.sMxPLer(onAction);
                            }
                        };
                        sFMiYa3.z3luKc(objSgXstV8);
                    }
                    sFMiYa3.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhELbhX59K3, false, (Function0) objSgXstV8, 1, null);
                    sFMiYa3.rJCQt16(-1685898373);
                    objSgXstV9 = sFMiYa3.sgXstV();
                    if (objSgXstV9 == mY3jR4.eszJ2B0a()) {
                        objSgXstV9 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.Jg4Z0Io9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.c1pvtY((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYa3.z3luKc(objSgXstV9);
                    }
                    sFMiYa3.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhQLLw0g6 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhZDWsfFRp6, true, (Function1) objSgXstV9), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(14));
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.aXYSYCVY(), mY3jR.rjljd6i(), sFMiYa3, 54);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYa3.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhQLLw0g6);
                    function0EszJ2B0a4 = mY3jR2.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY6, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp13, mY3jR2.dUI84());
                    function2AXYSYCVY4 = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E13, mY3jR2.osx7Pl0E());
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_view_all, sFMiYa3, 0), S9Hj6Bxi.eszJ2B0a(mY3jR3, "seeAllContactText"), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i15, sFMiYa3, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa3, 48, 0, 65528);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa3, 6);
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.chevron_right, sFMiYa3, 0), null, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(16)), "seeAllContactIcon"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa3, 0), 0, 2, null), sFMiYa3, 432, 56);
                    sFMiYa3 = sFMiYa3;
                    sFMiYa3.dUI84();
                }
                sFMiYa3.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(-722068411);
                boolean zOsx7Pl0E3 = uYRSwDm(qwG7ExJELbhX59K).osx7Pl0E();
                boolean zDUI86 = uYRSwDm(qwG7ExJELbhX59K).dUI84();
                sFMiYa2.rJCQt16(-1685850923);
                i16 = i14 & 7168;
                if (i16 == 2048) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                objSgXstV3 = sFMiYa2.sgXstV();
                if (z15) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.XR9Xco
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.eImdmIyv(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.XR9Xco
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.eImdmIyv(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV3);
                }
                Function0 function2 = (Function0) objSgXstV3;
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(-1685846310);
                if (i16 == 2048) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                objSgXstV4 = sFMiYa2.sgXstV();
                if (z16) {
                    objSgXstV4 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.VVpVRy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.mK94T(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.VVpVRy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.mK94T(onAction);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa9 = sFMiYa2;
                Lx1jI.osx7Pl0E(null, zOsx7Pl0E3, false, zDUI86, function2, (Function0) objSgXstV4, sFMiYa9, 0, 5);
                sFMiYa3 = sFMiYa9;
                sFMiYa3.uYRSwDm();
            }
            sFMiYa3.dUI84();
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z17 = z13;
        }
        oTtpwHNyeBEo = sFMiYa3.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.U080F
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LksRT6.wtGiK9b(modifier, section, z17, onAction, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final r4.W7Cnq5.AAnYcst uYRSwDm(QwG7ExJ qwG7ExJ) {
        return (r4.W7Cnq5.AAnYcst) qwG7ExJ.getValue();
    }

    public static final Unit wtGiK9b(androidx.compose.ui.JQAVH jqavh, p524r4.W7Cnq5 w7Cnq5, boolean z10, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        uTIfLNK0(jqavh, w7Cnq5, z10, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(androidx.compose.ui.JQAVH jqavh, p524r4.W7Cnq5 w7Cnq5, boolean z10, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        uTIfLNK0(jqavh, w7Cnq5, z10, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
