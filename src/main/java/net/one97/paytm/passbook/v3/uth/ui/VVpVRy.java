package net.one97.paytm.passbook.v3.uth.ui;

import Jg.UthFilterValue;
import android.content.Context;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.Q5YIo;
import androidx.compose.foundation.lazy.AliKj1I;
import androidx.compose.foundation.lazy.LksRT6;
import androidx.compose.foundation.lazy.PGzD6265;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.design.v3.components.compose.XR9Xco;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VVpVRy {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ net.one97.paytm.passbook.v2.util.AAnYcst $filters;
        final /* synthetic */ PGzD6265 $listState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, PGzD6265 pGzD6265, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$filters = aAnYcst;
            this.$listState = pGzD6265;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$filters, this.$listState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.$filters.isEmpty() && ((UthFilterValue) this.$filters.get(0)).getSelected()) {
                    PGzD6265 pGzD6265 = this.$listState;
                    this.label = 1;
                    if (PGzD6265.uTIfLNK0(pGzD6265, 0, 0, this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ List $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(List list) {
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
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ net.one97.paytm.passbook.v2.util.AAnYcst $filters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$filters = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$context, this.$filters, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.passbook.v2.util.JQAVH.uTIfLNK0(this.$context, "listing_uth_filter_chip_visible", CollectionsKt.arrayListOf(String.valueOf(this.$filters.size())));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function4 {
        final /* synthetic */ Context $context$inlined;
        final /* synthetic */ List $items;
        final /* synthetic */ Function1 $onQuickFilterClick$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(List list, Function1 function1, Context context) {
            super(4);
            this.$items = list;
            this.$onQuickFilterClick$inlined = function1;
            this.$context$inlined = context;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, int i10, SFMiYa sFMiYa, int i11) {
            int i12;
            net.one97.paytm.design.v3.components.compose.RFQ3AA8 rfq3aa9;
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
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1091073711, i12, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            UthFilterValue uthFilterValue = (UthFilterValue) this.$items.get(i10);
            sFMiYa.rJCQt16(1502548947);
            boolean selected = uthFilterValue.getSelected();
            if (selected) {
                rfq3aa9 = new net.one97.paytm.design.v3.components.compose.RFQ3AA8(Integer.valueOf(Kc.AAnYcst.backgroundOffset2Medium), Integer.valueOf(Kc.AAnYcst.textNeutralStrong), null, Integer.valueOf(Kc.AAnYcst.borderOffset2Strong), 4, null);
            } else {
                rfq3aa9 = new net.one97.paytm.design.v3.components.compose.RFQ3AA8(Integer.valueOf(Kc.AAnYcst.backgroundNeutralInverse), Integer.valueOf(Kc.AAnYcst.textNeutralModerate), null, Integer.valueOf(Kc.AAnYcst.borderOffset1Strong), 4, null);
            }
            net.one97.paytm.design.v3.components.compose.RFQ3AA8 rfq3aa10 = rfq3aa9;
            String displayName = uthFilterValue.getDisplayName();
            if (displayName == null) {
                displayName = "";
            }
            String str = displayName;
            sFMiYa.rJCQt16(-782785702);
            boolean zRtsRj = ((((i12 & 112) ^ 48) > 32 && sFMiYa.n84TFkA9(i10)) || (i12 & 48) == 32) | sFMiYa.rtsRj(selected) | sFMiYa.mTWLV(this.$onQuickFilterClick$inlined) | sFMiYa.aNB31q(uthFilterValue) | sFMiYa.aNB31q(this.$context$inlined);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zRtsRj || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                Object rfq3aa11 = new RFQ3AA8(selected, this.$onQuickFilterClick$inlined, uthFilterValue, this.$context$inlined, i10);
                sFMiYa.z3luKc(rfq3aa11);
                objSgXstV = rfq3aa11;
            }
            sFMiYa.uYRSwDm();
            XR9Xco.zDWsfFRp(str, 0, 1, null, 0, null, false, selected, true, rfq3aa10, (Function0) objSgXstV, null, sFMiYa, (net.one97.paytm.design.v3.components.compose.RFQ3AA8.ivfTYNl << 27) | 100663728, 0, 2168);
            sFMiYa.uYRSwDm();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function0 {
        public final /* synthetic */ UthFilterValue gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ Function1 vo5p9AUA;
        public final /* synthetic */ int xINpNt2d;
        public final /* synthetic */ Context zYD7SXW6;

        public RFQ3AA8(boolean z10, Function1 function1, UthFilterValue uthFilterValue, Context context, int i10) {
            this.njNibPNp = z10;
            this.vo5p9AUA = function1;
            this.gmzPK = uthFilterValue;
            this.zYD7SXW6 = context;
            this.xINpNt2d = i10;
        }

        public final void eszJ2B0a() {
            if (this.njNibPNp) {
                return;
            }
            Function1 function1 = this.vo5p9AUA;
            if (function1 != null) {
                function1.invoke(this.gmzPK);
            }
            net.one97.paytm.passbook.v2.util.JQAVH.uTIfLNK0(this.zYD7SXW6, "listing_uth_filter_chip_clicked", CollectionsKt.arrayListOf(String.valueOf(this.xINpNt2d)));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            eszJ2B0a();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:75:0x0107  */
    /* JADX WARN: Code duplicated, block: B:76:0x010a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0116  */
    /* JADX WARN: Code duplicated, block: B:81:0x011e  */
    /* JADX WARN: Code duplicated, block: B:84:0x014c  */
    /* JADX WARN: Code duplicated, block: B:85:0x014f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0156  */
    /* JADX WARN: Code duplicated, block: B:89:0x0159  */
    /* JADX WARN: Code duplicated, block: B:92:0x0166  */
    /* JADX WARN: Code duplicated, block: B:94:0x016e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0198  */
    public static final void eLbhX59K(androidx.compose.ui.JQAVH jqavh, final net.one97.paytm.passbook.v2.util.AAnYcst filters, float f10, Function1 function1, SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        float f11;
        int i13;
        Function1 function2;
        int i14;
        androidx.compose.ui.JQAVH jqavh3;
        float fQLLw0g;
        final Function1 function3;
        final Context context;
        PGzD6265 pGzD6265ELbhX59K;
        int i15;
        boolean z10;
        boolean z11;
        Object objSgXstV;
        boolean z12;
        boolean zMTWLV;
        Object objSgXstV2;
        boolean z13;
        boolean z14;
        boolean zANB31q;
        Object objSgXstV3;
        final float f12;
        final androidx.compose.ui.JQAVH jqavh4;
        final Function1 function4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(filters, "filters");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(195378376);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(filters) ? 32 : 16;
        }
        int i17 = i11 & 4;
        if (i17 == 0) {
            if ((i10 & 384) == 0) {
                f11 = f10;
                i12 |= sFMiYaMK94T.oyaOvpOs(f11) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    function2 = function1;
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i16 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i17 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(12);
                    } else {
                        fQLLw0g = f11;
                    }
                    if (i13 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(195378376, i12, -1, "net.one97.paytm.passbook.v3.uth.ui.QuickFilters (QuickFilters.kt:27)");
                    }
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    Unit unit = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(1054729298);
                    boolean zANB31q2 = sFMiYaMK94T.aNB31q(context);
                    i15 = i12 & 112;
                    if (i15 == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zANB31q2 | z10;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z11 || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new MY3jR(context, filters, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(unit, (Function2) objSgXstV, sFMiYaMK94T, 6);
                    sFMiYaMK94T.rJCQt16(1054737366);
                    if (i15 == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zMTWLV = z12 | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV || objSgXstV2 == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new AAnYcst(filters, pGzD6265ELbhX59K, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(filters, (Function2) objSgXstV2, sFMiYaMK94T, (i12 >> 3) & 14);
                    androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(8));
                    Q5YIo q5YIoELbhX59K = Db8eU7XV.eLbhX59K(fQLLw0g, 0.0f, 2, null);
                    sFMiYaMK94T.rJCQt16(1054752484);
                    if (i15 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((i12 & 7168) == 2048) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    zANB31q = z13 | z14 | sFMiYaMK94T.aNB31q(context);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zANB31q || objSgXstV3 == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.Lx1jI
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VVpVRy.zDWsfFRp(filters, function3, context, (LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i18 = (i12 & 14) | 24576;
                    Function1 function5 = function3;
                    androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                    androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavh5, pGzD6265ELbhX59K, q5YIoELbhX59K, false, xbU7bYxejkub, null, null, false, (Function1) objSgXstV3, sFMiYaMK94T, i18, 232);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    f12 = fQLLw0g;
                    jqavh4 = jqavh5;
                    function4 = function5;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh4 = jqavh2;
                    f12 = f11;
                    function4 = function2;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v3.uth.ui.Bv3FS
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VVpVRy.ivfTYNl(jqavh4, filters, f12, function4, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            function2 = function1;
            if ((i12 & 1171) == 1170) {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i17 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(12);
                } else {
                    fQLLw0g = f11;
                }
                if (i13 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(195378376, i12, -1, "net.one97.paytm.passbook.v3.uth.ui.QuickFilters (QuickFilters.kt:27)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                Unit unit2 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(1054729298);
                boolean zANB31q3 = sFMiYaMK94T.aNB31q(context);
                i15 = i12 & 112;
                if (i15 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zANB31q3 | z10;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV = new MY3jR(context, filters, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(context, filters, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(unit2, (Function2) objSgXstV, sFMiYaMK94T, 6);
                sFMiYaMK94T.rJCQt16(1054737366);
                if (i15 == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zMTWLV = z12 | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = new AAnYcst(filters, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new AAnYcst(filters, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(filters, (Function2) objSgXstV2, sFMiYaMK94T, (i12 >> 3) & 14);
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(8));
                Q5YIo q5YIoELbhX59K2 = Db8eU7XV.eLbhX59K(fQLLw0g, 0.0f, 2, null);
                sFMiYaMK94T.rJCQt16(1054752484);
                if (i15 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                zANB31q = z13 | z14 | sFMiYaMK94T.aNB31q(context);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.Lx1jI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VVpVRy.zDWsfFRp(filters, function3, context, (LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.Lx1jI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VVpVRy.zDWsfFRp(filters, function3, context, (LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                int i19 = (i12 & 14) | 24576;
                Function1 function6 = function3;
                androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavh6, pGzD6265ELbhX59K, q5YIoELbhX59K2, false, xbU7bYxejkub2, null, null, false, (Function1) objSgXstV3, sFMiYaMK94T, i19, 232);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                f12 = fQLLw0g;
                jqavh4 = jqavh6;
                function4 = function6;
            } else {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i17 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(12);
                } else {
                    fQLLw0g = f11;
                }
                if (i13 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(195378376, i12, -1, "net.one97.paytm.passbook.v3.uth.ui.QuickFilters (QuickFilters.kt:27)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                Unit unit3 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(1054729298);
                boolean zANB31q4 = sFMiYaMK94T.aNB31q(context);
                i15 = i12 & 112;
                if (i15 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zANB31q4 | z10;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV = new MY3jR(context, filters, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(context, filters, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(unit3, (Function2) objSgXstV, sFMiYaMK94T, 6);
                sFMiYaMK94T.rJCQt16(1054737366);
                if (i15 == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zMTWLV = z12 | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = new AAnYcst(filters, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new AAnYcst(filters, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(filters, (Function2) objSgXstV2, sFMiYaMK94T, (i12 >> 3) & 14);
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(8));
                Q5YIo q5YIoELbhX59K3 = Db8eU7XV.eLbhX59K(fQLLw0g, 0.0f, 2, null);
                sFMiYaMK94T.rJCQt16(1054752484);
                if (i15 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                zANB31q = z13 | z14 | sFMiYaMK94T.aNB31q(context);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.Lx1jI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VVpVRy.zDWsfFRp(filters, function3, context, (LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.Lx1jI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VVpVRy.zDWsfFRp(filters, function3, context, (LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                int i110 = (i12 & 14) | 24576;
                Function1 function7 = function3;
                androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavh7, pGzD6265ELbhX59K, q5YIoELbhX59K3, false, xbU7bYxejkub3, null, null, false, (Function1) objSgXstV3, sFMiYaMK94T, i110, 232);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                f12 = fQLLw0g;
                jqavh4 = jqavh7;
                function4 = function7;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v3.uth.ui.Bv3FS
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VVpVRy.ivfTYNl(jqavh4, filters, f12, function4, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        f11 = f10;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                function2 = function1;
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i12 & 1171) == 1170) {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i17 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(12);
                } else {
                    fQLLw0g = f11;
                }
                if (i13 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(195378376, i12, -1, "net.one97.paytm.passbook.v3.uth.ui.QuickFilters (QuickFilters.kt:27)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                Unit unit4 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(1054729298);
                boolean zANB31q5 = sFMiYaMK94T.aNB31q(context);
                i15 = i12 & 112;
                if (i15 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zANB31q5 | z10;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV = new MY3jR(context, filters, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(context, filters, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(unit4, (Function2) objSgXstV, sFMiYaMK94T, 6);
                sFMiYaMK94T.rJCQt16(1054737366);
                if (i15 == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zMTWLV = z12 | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = new AAnYcst(filters, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new AAnYcst(filters, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(filters, (Function2) objSgXstV2, sFMiYaMK94T, (i12 >> 3) & 14);
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub4 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(8));
                Q5YIo q5YIoELbhX59K4 = Db8eU7XV.eLbhX59K(fQLLw0g, 0.0f, 2, null);
                sFMiYaMK94T.rJCQt16(1054752484);
                if (i15 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                zANB31q = z13 | z14 | sFMiYaMK94T.aNB31q(context);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.Lx1jI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VVpVRy.zDWsfFRp(filters, function3, context, (LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.Lx1jI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VVpVRy.zDWsfFRp(filters, function3, context, (LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                int i111 = (i12 & 14) | 24576;
                Function1 function8 = function3;
                androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavh8, pGzD6265ELbhX59K, q5YIoELbhX59K4, false, xbU7bYxejkub4, null, null, false, (Function1) objSgXstV3, sFMiYaMK94T, i111, 232);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                f12 = fQLLw0g;
                jqavh4 = jqavh8;
                function4 = function8;
            } else {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i17 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(12);
                } else {
                    fQLLw0g = f11;
                }
                if (i13 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(195378376, i12, -1, "net.one97.paytm.passbook.v3.uth.ui.QuickFilters (QuickFilters.kt:27)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                Unit unit5 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(1054729298);
                boolean zANB31q6 = sFMiYaMK94T.aNB31q(context);
                i15 = i12 & 112;
                if (i15 == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zANB31q6 | z10;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV = new MY3jR(context, filters, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new MY3jR(context, filters, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(unit5, (Function2) objSgXstV, sFMiYaMK94T, 6);
                sFMiYaMK94T.rJCQt16(1054737366);
                if (i15 == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zMTWLV = z12 | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = new AAnYcst(filters, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new AAnYcst(filters, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(filters, (Function2) objSgXstV2, sFMiYaMK94T, (i12 >> 3) & 14);
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub5 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(8));
                Q5YIo q5YIoELbhX59K5 = Db8eU7XV.eLbhX59K(fQLLw0g, 0.0f, 2, null);
                sFMiYaMK94T.rJCQt16(1054752484);
                if (i15 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                zANB31q = z13 | z14 | sFMiYaMK94T.aNB31q(context);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.Lx1jI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VVpVRy.zDWsfFRp(filters, function3, context, (LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.Lx1jI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VVpVRy.zDWsfFRp(filters, function3, context, (LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                int i112 = (i12 & 14) | 24576;
                Function1 function9 = function3;
                androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavh9, pGzD6265ELbhX59K, q5YIoELbhX59K5, false, xbU7bYxejkub5, null, null, false, (Function1) objSgXstV3, sFMiYaMK94T, i112, 232);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                f12 = fQLLw0g;
                jqavh4 = jqavh9;
                function4 = function9;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v3.uth.ui.Bv3FS
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VVpVRy.ivfTYNl(jqavh4, filters, f12, function4, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        function2 = function1;
        if ((i12 & 1171) == 1170) {
            if (i16 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i17 != 0) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(12);
            } else {
                fQLLw0g = f11;
            }
            if (i13 != 0) {
                function3 = null;
            } else {
                function3 = function2;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(195378376, i12, -1, "net.one97.paytm.passbook.v3.uth.ui.QuickFilters (QuickFilters.kt:27)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
            Unit unit6 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(1054729298);
            boolean zANB31q7 = sFMiYaMK94T.aNB31q(context);
            i15 = i12 & 112;
            if (i15 == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zANB31q7 | z10;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV = new MY3jR(context, filters, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(context, filters, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(unit6, (Function2) objSgXstV, sFMiYaMK94T, 6);
            sFMiYaMK94T.rJCQt16(1054737366);
            if (i15 == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            zMTWLV = z12 | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = new AAnYcst(filters, pGzD6265ELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new AAnYcst(filters, pGzD6265ELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(filters, (Function2) objSgXstV2, sFMiYaMK94T, (i12 >> 3) & 14);
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub6 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(8));
            Q5YIo q5YIoELbhX59K6 = Db8eU7XV.eLbhX59K(fQLLw0g, 0.0f, 2, null);
            sFMiYaMK94T.rJCQt16(1054752484);
            if (i15 == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            if ((i12 & 7168) == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            zANB31q = z13 | z14 | sFMiYaMK94T.aNB31q(context);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VVpVRy.zDWsfFRp(filters, function3, context, (LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VVpVRy.zDWsfFRp(filters, function3, context, (LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            int i113 = (i12 & 14) | 24576;
            Function1 function10 = function3;
            androidx.compose.ui.JQAVH jqavh10 = jqavh3;
            androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavh10, pGzD6265ELbhX59K, q5YIoELbhX59K6, false, xbU7bYxejkub6, null, null, false, (Function1) objSgXstV3, sFMiYaMK94T, i113, 232);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            f12 = fQLLw0g;
            jqavh4 = jqavh10;
            function4 = function10;
        } else {
            if (i16 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i17 != 0) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(12);
            } else {
                fQLLw0g = f11;
            }
            if (i13 != 0) {
                function3 = null;
            } else {
                function3 = function2;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(195378376, i12, -1, "net.one97.paytm.passbook.v3.uth.ui.QuickFilters (QuickFilters.kt:27)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
            Unit unit7 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(1054729298);
            boolean zANB31q8 = sFMiYaMK94T.aNB31q(context);
            i15 = i12 & 112;
            if (i15 == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zANB31q8 | z10;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV = new MY3jR(context, filters, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(context, filters, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(unit7, (Function2) objSgXstV, sFMiYaMK94T, 6);
            sFMiYaMK94T.rJCQt16(1054737366);
            if (i15 == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            zMTWLV = z12 | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = new AAnYcst(filters, pGzD6265ELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new AAnYcst(filters, pGzD6265ELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(filters, (Function2) objSgXstV2, sFMiYaMK94T, (i12 >> 3) & 14);
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub7 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(8));
            Q5YIo q5YIoELbhX59K7 = Db8eU7XV.eLbhX59K(fQLLw0g, 0.0f, 2, null);
            sFMiYaMK94T.rJCQt16(1054752484);
            if (i15 == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            if ((i12 & 7168) == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            zANB31q = z13 | z14 | sFMiYaMK94T.aNB31q(context);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VVpVRy.zDWsfFRp(filters, function3, context, (LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v3.uth.ui.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VVpVRy.zDWsfFRp(filters, function3, context, (LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            int i114 = (i12 & 14) | 24576;
            Function1 function11 = function3;
            androidx.compose.ui.JQAVH jqavh11 = jqavh3;
            androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavh11, pGzD6265ELbhX59K, q5YIoELbhX59K7, false, xbU7bYxejkub7, null, null, false, (Function1) objSgXstV3, sFMiYaMK94T, i114, 232);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            f12 = fQLLw0g;
            jqavh4 = jqavh11;
            function4 = function11;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v3.uth.ui.Bv3FS
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VVpVRy.ivfTYNl(jqavh4, filters, f12, function4, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(androidx.compose.ui.JQAVH jqavh, net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, float f10, Function1 function1, int i10, int i11, SFMiYa sFMiYa, int i12) {
        eLbhX59K(jqavh, aAnYcst, f10, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, Function1 function1, Context context, LksRT6 LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        LazyRow.rjljd6i(aAnYcst.size(), null, new LNd998w(aAnYcst), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1091073711, true, new N1vNRFSd(aAnYcst, function1, context)));
        return Unit.INSTANCE;
    }
}
