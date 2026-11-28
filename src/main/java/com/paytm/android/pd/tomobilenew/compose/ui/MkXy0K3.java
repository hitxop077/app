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
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class MkXy0K3 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ r4.PGzD6265.MY3jR njNibPNp;

        public AAnYcst(r4.PGzD6265.MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1748765947, i10, -1, "com.paytm.android.pd.tomobilenew.compose.ui.SuggestionGridCompose.<anonymous>.<anonymous>.<anonymous> (SuggestionGridCompose.kt:137)");
            }
            MkXy0K3.qLLw0g(androidx.compose.ui.JQAVH.eszJ2B0a, 0, this.njNibPNp, sFMiYa, 54);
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function4 {
        final /* synthetic */ eypyc9v.MY3jR $haptics$inlined;
        final /* synthetic */ List $items;
        final /* synthetic */ Function1 $onAction$inlined;
        final /* synthetic */ p524r4.PGzD6265 $section$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(List list, Function1 function1, p524r4.PGzD6265 pGzD6265, eypyc9v.MY3jR mY3jR) {
            super(4);
            this.$items = list;
            this.$onAction$inlined = function1;
            this.$section$inlined = pGzD6265;
            this.$haptics$inlined = mY3jR;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((androidx.compose.foundation.lazy.grid.U080F) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.lazy.grid.U080F u080f, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = i11 | (sFMiYa.mTWLV(u080f) ? 4 : 2);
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
                androidx.compose.runtime.Gyx10a.rrOpSI(1229287273, i12, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:498)");
            }
            r4.PGzD6265.MY3jR mY3jR = (r4.PGzD6265.MY3jR) this.$items.get(i10);
            sFMiYa.rJCQt16(-925002524);
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.lazy.grid.U080F.aXYSYCVY(u080f, androidx.compose.ui.JQAVH.eszJ2B0a, null, null, null, 7, null);
            sFMiYa.rJCQt16(-1969496042);
            int i13 = i12 & 112;
            int i14 = i13 ^ 48;
            boolean zMTWLV = sFMiYa.mTWLV(this.$onAction$inlined) | ((i14 > 32 && sFMiYa.n84TFkA9(i10)) || (i12 & 48) == 32) | sFMiYa.mTWLV(mY3jR);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new RFQ3AA8(this.$onAction$inlined, i10, mY3jR);
                sFMiYa.z3luKc(objSgXstV);
            }
            Function0 function0 = (Function0) objSgXstV;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(-1969489966);
            boolean zMTWLV2 = sFMiYa.mTWLV(this.$section$inlined) | sFMiYa.aNB31q(this.$haptics$inlined) | sFMiYa.mTWLV(this.$onAction$inlined) | ((i14 > 32 && sFMiYa.n84TFkA9(i10)) || (i12 & 48) == 32) | sFMiYa.mTWLV(mY3jR);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                Object lNd998w = new LNd998w(this.$section$inlined, this.$haptics$inlined, this.$onAction$inlined, i10, mY3jR);
                sFMiYa.z3luKc(lNd998w);
                objSgXstV2 = lNd998w;
            }
            sFMiYa.uYRSwDm();
            MkXy0K3.qLLw0g(S9Hj6Bxi.eszJ2B0a(com.paytm.android.pd.common.compose.RkdvoZ.zPJpxWz(jqavhAXYSYCVY, false, null, null, 0L, function0, (Function0) objSgXstV2, null, 79, null), "suggestionGridItem"), i10, mY3jR, sFMiYa, i13);
            sFMiYa.uYRSwDm();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function0 {
        public final /* synthetic */ Function1 gmzPK;
        public final /* synthetic */ p524r4.PGzD6265 njNibPNp;
        public final /* synthetic */ eypyc9v.MY3jR vo5p9AUA;
        public final /* synthetic */ r4.PGzD6265.MY3jR xINpNt2d;
        public final /* synthetic */ int zYD7SXW6;

        public LNd998w(p524r4.PGzD6265 pGzD6265, eypyc9v.MY3jR mY3jR, Function1 function1, int i10, r4.PGzD6265.MY3jR mY3jR2) {
            this.njNibPNp = pGzD6265;
            this.vo5p9AUA = mY3jR;
            this.gmzPK = function1;
            this.zYD7SXW6 = i10;
            this.xINpNt2d = mY3jR2;
        }

        public final void eszJ2B0a() {
            if (this.njNibPNp.osx7Pl0E()) {
                this.vo5p9AUA.eszJ2B0a(eypyc9v.AAnYcst.eszJ2B0a.eszJ2B0a());
                this.gmzPK.invoke(new r4.MY3jR.N1vNRFSd(this.zYD7SXW6, this.xINpNt2d));
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            eszJ2B0a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ QwG7ExJ njNibPNp;

        public MY3jR(QwG7ExJ qwG7ExJ) {
            this.njNibPNp = qwG7ExJ;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.RNKsLmd FlowRow, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(482207827, i10, -1, "com.paytm.android.pd.tomobilenew.compose.ui.SuggestionGridCompose.<anonymous>.<anonymous>.<anonymous> (SuggestionGridCompose.kt:117)");
            }
            int iZDWsfFRp = MkXy0K3.rJCQt16(this.njNibPNp).zDWsfFRp();
            for (int i11 = 0; i11 < iZDWsfFRp; i11++) {
                MkXy0K3.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, sFMiYa, 6);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.RNKsLmd) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ p524r4.PGzD6265 $section;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(p524r4.PGzD6265 pGzD6265, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$section = pGzD6265;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$section, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$section.eLbhX59K().invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function0 {
        public final /* synthetic */ r4.PGzD6265.MY3jR gmzPK;
        public final /* synthetic */ Function1 njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public RFQ3AA8(Function1 function1, int i10, r4.PGzD6265.MY3jR mY3jR) {
            this.njNibPNp = function1;
            this.vo5p9AUA = i10;
            this.gmzPK = mY3jR;
        }

        public final void eszJ2B0a() {
            this.njNibPNp.invoke(new r4.MY3jR.LNd998w(this.vo5p9AUA, this.gmzPK));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            eszJ2B0a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        final /* synthetic */ List $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(List list) {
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
    public static final class XbU7b extends Lambda implements Function1 {
        final /* synthetic */ List $items;
        final /* synthetic */ Function2 $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Function2 function2, List list) {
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

    public static final Object bsO5Vo(int i10, r4.PGzD6265.MY3jR item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getId();
    }

    public static final void c1pvtY(androidx.compose.runtime.FjjWA4N fjjWA4N, int i10) {
        fjjWA4N.setValue(Integer.valueOf(i10));
    }

    public static final Unit eImdmIyv(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.oyaOvpOs(semantics);
        return Unit.INSTANCE;
    }

    public static final Unit jAM6dcNA(androidx.compose.ui.JQAVH jqavh, p524r4.PGzD6265 pGzD6265, boolean z10, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        mTWLV(jqavh, pGzD6265, z10, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit mK94T(androidx.compose.ui.JQAVH jqavh, p524r4.PGzD6265 pGzD6265, boolean z10, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        mTWLV(jqavh, pGzD6265, z10, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0382  */
    /* JADX WARN: Code duplicated, block: B:105:0x038e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0392  */
    /* JADX WARN: Code duplicated, block: B:109:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:111:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:114:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:115:0x0423  */
    /* JADX WARN: Code duplicated, block: B:117:0x0447  */
    /* JADX WARN: Code duplicated, block: B:118:0x0456  */
    /* JADX WARN: Code duplicated, block: B:121:0x046d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0494  */
    /* JADX WARN: Code duplicated, block: B:126:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:130:0x0506  */
    /* JADX WARN: Code duplicated, block: B:131:0x0508  */
    /* JADX WARN: Code duplicated, block: B:134:0x0511  */
    /* JADX WARN: Code duplicated, block: B:135:0x0513  */
    /* JADX WARN: Code duplicated, block: B:138:0x0523  */
    /* JADX WARN: Code duplicated, block: B:140:0x0529  */
    /* JADX WARN: Code duplicated, block: B:143:0x055a  */
    /* JADX WARN: Code duplicated, block: B:145:0x0564  */
    /* JADX WARN: Code duplicated, block: B:146:0x0566  */
    /* JADX WARN: Code duplicated, block: B:149:0x056e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0574  */
    /* JADX WARN: Code duplicated, block: B:156:0x0594  */
    /* JADX WARN: Code duplicated, block: B:160:0x059f  */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x009b  */
    /* JADX WARN: Code duplicated, block: B:52:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x0195  */
    /* JADX WARN: Code duplicated, block: B:84:0x019d  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:94:0x0214  */
    /* JADX WARN: Code duplicated, block: B:96:0x0222  */
    /* JADX WARN: Code duplicated, block: B:99:0x0262  */
    public static final void mTWLV(final androidx.compose.ui.JQAVH modifier, final p524r4.PGzD6265 section, boolean z10, final Function1 onAction, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        boolean z11;
        int i13;
        boolean z12;
        int i14;
        final QwG7ExJ qwG7ExJELbhX59K;
        final eypyc9v.MY3jR mY3jR;
        boolean z13;
        float f10;
        androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR3;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        final fxz8mb.LNd998w lNd998w;
        Object objSgXstV2;
        boolean z14;
        final androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV3;
        r4.PGzD6265.MY3jR mY3jR4;
        boolean z15;
        int i15;
        boolean z16;
        boolean zANB31q;
        Object objSgXstV4;
        boolean z17;
        Object objSgXstV5;
        Object objSgXstV6;
        final boolean z18;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1952557593);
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
        int i16 = i11 & 4;
        if (i16 == 0) {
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
                if (i16 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1952557593, i12, -1, "com.paytm.android.pd.tomobilenew.compose.ui.SuggestionGridCompose (SuggestionGridCompose.kt:66)");
                }
                i14 = i12;
                qwG7ExJELbhX59K = androidx.lifecycle.compose.MY3jR.eLbhX59K(section.zDWsfFRp(), null, null, null, sFMiYaMK94T, 0, 7);
                mY3jR = (eypyc9v.MY3jR) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.zPJpxWz());
                sFMiYaMK94T.rJCQt16(1020464111);
                if (rJCQt16(qwG7ExJELbhX59K).ivfTYNl() && rJCQt16(qwG7ExJELbhX59K).eLbhX59K().isEmpty()) {
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, modifier);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a, mY3jR5.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp, mY3jR5.dUI84());
                    Function2 function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo2 != null) {
                        final boolean z19 = z12;
                        oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.HUx1xD
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return MkXy0K3.jAM6dcNA(modifier, section, z19, onAction, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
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
                n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR6.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR7.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR7.dUI84());
                function2AXYSYCVY = mY3jR7.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR7.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 1, null), "suggestionGridSectionTitle");
                sFMiYaMK94T.rJCQt16(-1044018494);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR3.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.HTDmd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MkXy0K3.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(section.ivfTYNl(), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a, false, (Function1) objSgXstV, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), 0L, fxz8mb.XR9Xco.rjljd6i(20), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null), sFMiYaMK94T, 0, 0, 65528);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
                float f13 = 18;
                androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(16));
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR6.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a3, mY3jR7.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp3, mY3jR7.dUI84());
                function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR7.osx7Pl0E());
                if (rJCQt16(qwG7ExJELbhX59K).ivfTYNl()) {
                    sFMiYaMK94T.rJCQt16(-1661110425);
                    androidx.compose.foundation.layout.AliKj1I.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), "suggestionShimmerGridList"), n1vNRFSd.osx7Pl0E(), n1vNRFSd.yxejkub(fxz8mb.GU39Hcg.qLLw0g(20)), 4, 0, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(482207827, true, new MY3jR(qwG7ExJELbhX59K), sFMiYaMK94T, 54), sFMiYaMK94T, 1576374, 48);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-1660614363);
                    lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(-1854683534);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                        z14 = false;
                        objSgXstV2 = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        z14 = false;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1854681122);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR3.eszJ2B0a()) {
                        objSgXstV3 = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.GJpNs6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MkXy0K3.rtsRj(lNd998w, qwG7ExJELbhX59K, fjjWA4N);
                            }
                        });
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    QwG7ExJ qwG7ExJ = (QwG7ExJ) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    mY3jR4 = (r4.PGzD6265.MY3jR) CollectionsKt.firstOrNull((List) rJCQt16(qwG7ExJELbhX59K).eLbhX59K());
                    sFMiYaMK94T.rJCQt16(-1854666411);
                    if (mY3jR4 != null) {
                        androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1748765947, true, new AAnYcst(mY3jR4), sFMiYaMK94T, 54);
                        sFMiYaMK94T.rJCQt16(-1854657994);
                        objSgXstV6 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV6 == mY3jR3.eszJ2B0a()) {
                            objSgXstV6 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.EfnyevO
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return MkXy0K3.oyaOvpOs(fjjWA4N, (androidx.compose.ui.layout.CuakH3s9) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV6);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        o4.RFQ3AA8.aXYSYCVY(mY3jRIvfTYNl, (Function1) objSgXstV6, sFMiYaMK94T, 54);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhQLLw0g2 = androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) qwG7ExJ.getValue()).rJCQt16() + fxz8mb.GU39Hcg.qLLw0g(300)), 1, null);
                    androidx.compose.foundation.lazy.grid.AAnYcst.MY3jR mY3jR8 = new androidx.compose.foundation.lazy.grid.AAnYcst.MY3jR(4);
                    androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bOsx7Pl0E = n1vNRFSd.osx7Pl0E();
                    androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = n1vNRFSd.yxejkub(fxz8mb.GU39Hcg.qLLw0g(20));
                    sFMiYaMK94T.rJCQt16(-1854642709);
                    boolean zMTWLV = sFMiYaMK94T.mTWLV(qwG7ExJELbhX59K);
                    if ((i14 & 7168) == 2048) {
                        z15 = true;
                    } else {
                        z15 = z14;
                    }
                    boolean z20 = zMTWLV | z15;
                    i15 = i14 & 112;
                    if (i15 == 32) {
                        z16 = true;
                    } else {
                        z16 = z14;
                    }
                    zANB31q = z20 | z16 | sFMiYaMK94T.aNB31q(mY3jR);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zANB31q || objSgXstV4 == mY3jR3.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.FOuNY
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MkXy0K3.n84TFkA9(qwG7ExJELbhX59K, onAction, section, mY3jR, (androidx.compose.foundation.lazy.grid.AliKj1I) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.lazy.grid.GU39Hcg.eszJ2B0a(mY3jR8, jqavhQLLw0g2, null, null, false, xbU7bYxejkub, xbU7bOsx7Pl0E, null, false, (Function1) objSgXstV4, sFMiYaMK94T, 1769472, 412);
                    sFMiYaMK94T = sFMiYaMK94T;
                    if (!rJCQt16(qwG7ExJELbhX59K).eLbhX59K().isEmpty()) {
                        Unit unit = Unit.INSTANCE;
                        sFMiYaMK94T.rJCQt16(-1854601521);
                        if (i15 == 32) {
                            z17 = true;
                        } else {
                            z17 = z14;
                        }
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (z17 || objSgXstV5 == mY3jR3.eszJ2B0a()) {
                            objSgXstV5 = new N1vNRFSd(section, null);
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV5, sFMiYaMK94T, 6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z18 = z13;
            } else {
                sFMiYaMK94T.qLLw0g();
                z18 = z11;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.C7hy1o
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MkXy0K3.mK94T(modifier, section, z18, onAction, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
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
            if (i16 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1952557593, i12, -1, "com.paytm.android.pd.tomobilenew.compose.ui.SuggestionGridCompose (SuggestionGridCompose.kt:66)");
            }
            i14 = i12;
            qwG7ExJELbhX59K = androidx.lifecycle.compose.MY3jR.eLbhX59K(section.zDWsfFRp(), null, null, null, sFMiYaMK94T, 0, 7);
            mY3jR = (eypyc9v.MY3jR) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.zPJpxWz());
            sFMiYaMK94T.rJCQt16(1020464111);
            if (rJCQt16(qwG7ExJELbhX59K).ivfTYNl()) {
            }
            z13 = z12;
            sFMiYaMK94T.uYRSwDm();
            if (z13) {
                f10 = 0;
            } else {
                f10 = 8;
            }
            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f10);
            float f14 = 12;
            float f15 = 8;
            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(modifier, fxz8mb.GU39Hcg.qLLw0g(f14), 0.0f, 2, null), 0.0f, fQLLw0g2, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f15), 5, null);
            n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR9 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR9.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR10.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR10.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR10.dUI84());
            function2AXYSYCVY = mY3jR10.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR10.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f15), 1, null), "suggestionGridSectionTitle");
            sFMiYaMK94T.rJCQt16(-1044018494);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR3.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.HTDmd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MkXy0K3.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(section.ivfTYNl(), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a2, false, (Function1) objSgXstV, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), 0L, fxz8mb.XR9Xco.rjljd6i(20), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null), sFMiYaMK94T, 0, 0, 65528);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f14)), sFMiYaMK94T, 6);
            float f16 = 18;
            androidx.compose.ui.JQAVH jqavhQLLw0g3 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f16))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f16))), fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(16));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR9.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g3);
            function0EszJ2B0a2 = mY3jR10.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a5, mY3jR10.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp5, mY3jR10.dUI84());
            function2AXYSYCVY2 = mY3jR10.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E5, mY3jR10.osx7Pl0E());
            if (rJCQt16(qwG7ExJELbhX59K).ivfTYNl()) {
                sFMiYaMK94T.rJCQt16(-1661110425);
                androidx.compose.foundation.layout.AliKj1I.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), "suggestionShimmerGridList"), n1vNRFSd.osx7Pl0E(), n1vNRFSd.yxejkub(fxz8mb.GU39Hcg.qLLw0g(20)), 4, 0, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(482207827, true, new MY3jR(qwG7ExJELbhX59K), sFMiYaMK94T, 54), sFMiYaMK94T, 1576374, 48);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-1660614363);
                lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                sFMiYaMK94T.rJCQt16(-1854683534);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                    z14 = false;
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    z14 = false;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1854681122);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR3.eszJ2B0a()) {
                    objSgXstV3 = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.GJpNs6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MkXy0K3.rtsRj(lNd998w, qwG7ExJELbhX59K, fjjWA4N);
                        }
                    });
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                QwG7ExJ qwG7ExJ2 = (QwG7ExJ) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                mY3jR4 = (r4.PGzD6265.MY3jR) CollectionsKt.firstOrNull((List) rJCQt16(qwG7ExJELbhX59K).eLbhX59K());
                sFMiYaMK94T.rJCQt16(-1854666411);
                if (mY3jR4 != null) {
                    androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl2 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1748765947, true, new AAnYcst(mY3jR4), sFMiYaMK94T, 54);
                    sFMiYaMK94T.rJCQt16(-1854657994);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == mY3jR3.eszJ2B0a()) {
                        objSgXstV6 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.EfnyevO
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MkXy0K3.oyaOvpOs(fjjWA4N, (androidx.compose.ui.layout.CuakH3s9) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    o4.RFQ3AA8.aXYSYCVY(mY3jRIvfTYNl2, (Function1) objSgXstV6, sFMiYaMK94T, 54);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQLLw0g4 = androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) qwG7ExJ2.getValue()).rJCQt16() + fxz8mb.GU39Hcg.qLLw0g(300)), 1, null);
                androidx.compose.foundation.lazy.grid.AAnYcst.MY3jR mY3jR11 = new androidx.compose.foundation.lazy.grid.AAnYcst.MY3jR(4);
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bOsx7Pl0E2 = n1vNRFSd.osx7Pl0E();
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub2 = n1vNRFSd.yxejkub(fxz8mb.GU39Hcg.qLLw0g(20));
                sFMiYaMK94T.rJCQt16(-1854642709);
                boolean zMTWLV2 = sFMiYaMK94T.mTWLV(qwG7ExJELbhX59K);
                if ((i14 & 7168) == 2048) {
                    z15 = true;
                } else {
                    z15 = z14;
                }
                boolean z21 = zMTWLV2 | z15;
                i15 = i14 & 112;
                if (i15 == 32) {
                    z16 = true;
                } else {
                    z16 = z14;
                }
                zANB31q = z21 | z16 | sFMiYaMK94T.aNB31q(mY3jR);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.FOuNY
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MkXy0K3.n84TFkA9(qwG7ExJELbhX59K, onAction, section, mY3jR, (androidx.compose.foundation.lazy.grid.AliKj1I) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.FOuNY
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MkXy0K3.n84TFkA9(qwG7ExJELbhX59K, onAction, section, mY3jR, (androidx.compose.foundation.lazy.grid.AliKj1I) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.lazy.grid.GU39Hcg.eszJ2B0a(mY3jR11, jqavhQLLw0g4, null, null, false, xbU7bYxejkub2, xbU7bOsx7Pl0E2, null, false, (Function1) objSgXstV4, sFMiYaMK94T, 1769472, 412);
                sFMiYaMK94T = sFMiYaMK94T;
                if (!rJCQt16(qwG7ExJELbhX59K).eLbhX59K().isEmpty()) {
                    Unit unit2 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(-1854601521);
                    if (i15 == 32) {
                        z17 = true;
                    } else {
                        z17 = z14;
                    }
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z17) {
                        objSgXstV5 = new N1vNRFSd(section, null);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new N1vNRFSd(section, null);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(unit2, (Function2) objSgXstV5, sFMiYaMK94T, 6);
                }
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z18 = z13;
        } else {
            if (i16 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1952557593, i12, -1, "com.paytm.android.pd.tomobilenew.compose.ui.SuggestionGridCompose (SuggestionGridCompose.kt:66)");
            }
            i14 = i12;
            qwG7ExJELbhX59K = androidx.lifecycle.compose.MY3jR.eLbhX59K(section.zDWsfFRp(), null, null, null, sFMiYaMK94T, 0, 7);
            mY3jR = (eypyc9v.MY3jR) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.zPJpxWz());
            sFMiYaMK94T.rJCQt16(1020464111);
            if (rJCQt16(qwG7ExJELbhX59K).ivfTYNl()) {
            }
            z13 = z12;
            sFMiYaMK94T.uYRSwDm();
            if (z13) {
                f10 = 0;
            } else {
                f10 = 8;
            }
            float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(f10);
            float f17 = 12;
            float f18 = 8;
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(modifier, fxz8mb.GU39Hcg.qLLw0g(f17), 0.0f, 2, null), 0.0f, fQLLw0g3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f18), 5, null);
            n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR12 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR12.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a6, mY3jR13.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR13.dUI84());
            function2AXYSYCVY = mY3jR13.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR13.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f18), 1, null), "suggestionGridSectionTitle");
            sFMiYaMK94T.rJCQt16(-1044018494);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR3.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.HTDmd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MkXy0K3.eImdmIyv((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(section.ivfTYNl(), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a3, false, (Function1) objSgXstV, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), 0L, fxz8mb.XR9Xco.rjljd6i(20), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null), sFMiYaMK94T, 0, 0, 65528);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f17)), sFMiYaMK94T, 6);
            float f19 = 18;
            androidx.compose.ui.JQAVH jqavhQLLw0g5 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f19))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f19))), fxz8mb.GU39Hcg.qLLw0g(f18), fxz8mb.GU39Hcg.qLLw0g(16));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR12.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g5);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a7, mY3jR13.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp7, mY3jR13.dUI84());
            function2AXYSYCVY2 = mY3jR13.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E7, mY3jR13.osx7Pl0E());
            if (rJCQt16(qwG7ExJELbhX59K).ivfTYNl()) {
                sFMiYaMK94T.rJCQt16(-1661110425);
                androidx.compose.foundation.layout.AliKj1I.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), "suggestionShimmerGridList"), n1vNRFSd.osx7Pl0E(), n1vNRFSd.yxejkub(fxz8mb.GU39Hcg.qLLw0g(20)), 4, 0, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(482207827, true, new MY3jR(qwG7ExJELbhX59K), sFMiYaMK94T, 54), sFMiYaMK94T, 1576374, 48);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-1660614363);
                lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                sFMiYaMK94T.rJCQt16(-1854683534);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                    z14 = false;
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    z14 = false;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1854681122);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR3.eszJ2B0a()) {
                    objSgXstV3 = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.GJpNs6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MkXy0K3.rtsRj(lNd998w, qwG7ExJELbhX59K, fjjWA4N);
                        }
                    });
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                QwG7ExJ qwG7ExJ3 = (QwG7ExJ) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                mY3jR4 = (r4.PGzD6265.MY3jR) CollectionsKt.firstOrNull((List) rJCQt16(qwG7ExJELbhX59K).eLbhX59K());
                sFMiYaMK94T.rJCQt16(-1854666411);
                if (mY3jR4 != null) {
                    androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl3 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1748765947, true, new AAnYcst(mY3jR4), sFMiYaMK94T, 54);
                    sFMiYaMK94T.rJCQt16(-1854657994);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == mY3jR3.eszJ2B0a()) {
                        objSgXstV6 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.EfnyevO
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MkXy0K3.oyaOvpOs(fjjWA4N, (androidx.compose.ui.layout.CuakH3s9) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    o4.RFQ3AA8.aXYSYCVY(mY3jRIvfTYNl3, (Function1) objSgXstV6, sFMiYaMK94T, 54);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQLLw0g6 = androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(((fxz8mb.GU39Hcg) qwG7ExJ3.getValue()).rJCQt16() + fxz8mb.GU39Hcg.qLLw0g(300)), 1, null);
                androidx.compose.foundation.lazy.grid.AAnYcst.MY3jR mY3jR14 = new androidx.compose.foundation.lazy.grid.AAnYcst.MY3jR(4);
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bOsx7Pl0E3 = n1vNRFSd.osx7Pl0E();
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub3 = n1vNRFSd.yxejkub(fxz8mb.GU39Hcg.qLLw0g(20));
                sFMiYaMK94T.rJCQt16(-1854642709);
                boolean zMTWLV3 = sFMiYaMK94T.mTWLV(qwG7ExJELbhX59K);
                if ((i14 & 7168) == 2048) {
                    z15 = true;
                } else {
                    z15 = z14;
                }
                boolean z22 = zMTWLV3 | z15;
                i15 = i14 & 112;
                if (i15 == 32) {
                    z16 = true;
                } else {
                    z16 = z14;
                }
                zANB31q = z22 | z16 | sFMiYaMK94T.aNB31q(mY3jR);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.FOuNY
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MkXy0K3.n84TFkA9(qwG7ExJELbhX59K, onAction, section, mY3jR, (androidx.compose.foundation.lazy.grid.AliKj1I) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.FOuNY
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MkXy0K3.n84TFkA9(qwG7ExJELbhX59K, onAction, section, mY3jR, (androidx.compose.foundation.lazy.grid.AliKj1I) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.lazy.grid.GU39Hcg.eszJ2B0a(mY3jR14, jqavhQLLw0g6, null, null, false, xbU7bYxejkub3, xbU7bOsx7Pl0E3, null, false, (Function1) objSgXstV4, sFMiYaMK94T, 1769472, 412);
                sFMiYaMK94T = sFMiYaMK94T;
                if (!rJCQt16(qwG7ExJELbhX59K).eLbhX59K().isEmpty()) {
                    Unit unit3 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(-1854601521);
                    if (i15 == 32) {
                        z17 = true;
                    } else {
                        z17 = z14;
                    }
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z17) {
                        objSgXstV5 = new N1vNRFSd(section, null);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new N1vNRFSd(section, null);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(unit3, (Function2) objSgXstV5, sFMiYaMK94T, 6);
                }
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z18 = z13;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.C7hy1o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MkXy0K3.mK94T(modifier, section, z18, onAction, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit n84TFkA9(QwG7ExJ qwG7ExJ, Function1 function1, p524r4.PGzD6265 pGzD6265, eypyc9v.MY3jR mY3jR, androidx.compose.foundation.lazy.grid.AliKj1I LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        ComposeList composeListELbhX59K = rJCQt16(qwG7ExJ).eLbhX59K();
        LazyVerticalGrid.oZ7qYn(composeListELbhX59K.size(), new XbU7b(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.MNBnd
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MkXy0K3.bsO5Vo(((Integer) obj).intValue(), (r4.PGzD6265.MY3jR) obj2);
            }
        }, composeListELbhX59K), null, new W7Cnq5(composeListELbhX59K), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1229287273, true, new GU39Hcg(composeListELbhX59K, function1, pGzD6265, mY3jR)));
        return Unit.INSTANCE;
    }

    public static final Unit oyaOvpOs(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.CuakH3s9 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        c1pvtY(fjjWA4N, it2.sxIF4R1());
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.INSTANCE;
    }

    public static final void qLLw0g(final androidx.compose.ui.JQAVH jqavh, final int i10, final r4.PGzD6265.MY3jR mY3jR, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-856440235);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(mY3jR) ? 256 : 128;
        }
        if ((i12 & 131) == 130 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-856440235, i12, -1, "com.paytm.android.pd.tomobilenew.compose.ui.GridItem (SuggestionGridCompose.kt:220)");
            }
            sFMiYaMK94T.rJCQt16(-675045651);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.XaeRKn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MkXy0K3.q1ORKN((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavh, true, (Function1) objSgXstV);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), mY3jR2.dUI84(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR4);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            com.paytm.android.pd.common.compose.BgOcqi.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(64)), mY3jR.getName(), mY3jR.getInitial(), mY3jR.getAvatarUrl(), 0.0f, null, 0L, true, null, null, sFMiYaMK94T, 12582918, 880);
            if (mY3jR.isFav()) {
                sFMiYaMK94T.rJCQt16(-1806163012);
                com.paytm.android.pd.common.compose.BgOcqi.ivfTYNl(S9Hj6Bxi.eszJ2B0a(bv3FS.dUI84(mY3jR4, mY3jR2.uYRSwDm()), "suggestionFavIcon"), fxz8mb.GU39Hcg.qLLw0g(20), fxz8mb.GU39Hcg.qLLw0g((float) 2.5d), null, sFMiYaMK94T, 3504);
                sFMiYaMK94T.uYRSwDm();
            } else if (mY3jR.getCanShowInwardTxnIcon()) {
                sFMiYaMK94T.rJCQt16(-1805748449);
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.ic_incoming_themed_v3, sFMiYaMK94T, 0), null, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bv3FS.dUI84(mY3jR4, mY3jR2.uYRSwDm()), fxz8mb.GU39Hcg.qLLw0g(20)), "suggestionIncomingPaymentIcon"), null, null, 0.0f, null, sFMiYaMK94T, 48, 120);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-1805385191);
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(mY3jR.getName(), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 2, null), "suggestionName"), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(12), null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 2, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), sFMiYaMK94T, 3120, 3072, 56816);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.F2eIDhA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MkXy0K3.uTIfLNK0(jqavh, i10, mY3jR, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final r4.PGzD6265.RFQ3AA8 rJCQt16(QwG7ExJ qwG7ExJ) {
        return (r4.PGzD6265.RFQ3AA8) qwG7ExJ.getValue();
    }

    public static final fxz8mb.GU39Hcg rtsRj(fxz8mb.LNd998w lNd998w, QwG7ExJ qwG7ExJ, androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return fxz8mb.GU39Hcg.oZ7qYn(lNd998w.n84TFkA9(((int) Math.ceil(((double) rJCQt16(qwG7ExJ).eLbhX59K().size()) / 4.0d)) * sMxPLer(fjjWA4N)));
    }

    public static final int sMxPLer(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Number) fjjWA4N.getValue()).intValue();
    }

    public static final Unit uTIfLNK0(androidx.compose.ui.JQAVH jqavh, int i10, r4.PGzD6265.MY3jR mY3jR, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        qLLw0g(jqavh, i10, mY3jR, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    public static final void uYRSwDm(final androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(962191767);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(962191767, i11, -1, "com.paytm.android.pd.tomobilenew.compose.ui.ShimmerGridItem (SuggestionGridCompose.kt:190)");
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 64;
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(com.paytm.android.pd.common.compose.RkdvoZ.ivfTYNl(mY3jR2, true, (56 & 2) != 0 ? androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E() : 0L, (56 & 4) != 0 ? r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(10)) : r11p5ikb.GU39Hcg.oZ7qYn(), (56 & 8) != 0 ? null : null, (56 & 16) != 0 ? com.paytm.android.pd.common.compose.RkdvoZ.AAnYcst.njNibPNp : null, (56 & 32) != 0 ? com.paytm.android.pd.common.compose.RkdvoZ.RFQ3AA8.njNibPNp : null), fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(com.paytm.android.pd.common.compose.RkdvoZ.ivfTYNl(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10)), fxz8mb.GU39Hcg.qLLw0g(16)), true, (56 & 2) != 0 ? androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E() : 0L, (56 & 4) != 0 ? r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(10)) : r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(4)), (56 & 8) != 0 ? null : null, (56 & 16) != 0 ? com.paytm.android.pd.common.compose.RkdvoZ.AAnYcst.njNibPNp : null, (56 & 32) != 0 ? com.paytm.android.pd.common.compose.RkdvoZ.RFQ3AA8.njNibPNp : null), sFMiYaMK94T, 0);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.compose.ui.CadWAic
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MkXy0K3.yxejkub(jqavh, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit yxejkub(androidx.compose.ui.JQAVH jqavh, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        uYRSwDm(jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
