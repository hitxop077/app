package net.one97.paytm.passbook.common.compose.monthlist;

import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.Q5YIo;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.foundation.lazy.AliKj1I;
import androidx.compose.foundation.lazy.Gyx10a;
import androidx.compose.foundation.lazy.LksRT6;
import androidx.compose.foundation.lazy.PGzD6265;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.design.v3.components.compose.XR9Xco;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class SFMiYa {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function0 {
        public final /* synthetic */ ah.AAnYcst.MY3jR gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ Function1 vo5p9AUA;

        public AAnYcst(boolean z10, Function1 function1, ah.AAnYcst.MY3jR mY3jR) {
            this.njNibPNp = z10;
            this.vo5p9AUA = function1;
            this.gmzPK = mY3jR;
        }

        public final void eszJ2B0a() {
            if (this.njNibPNp) {
                return;
            }
            this.vo5p9AUA.invoke(this.gmzPK);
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
        final /* synthetic */ PGzD6265 $listState;
        final /* synthetic */ int $selectedIndex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, PGzD6265 pGzD6265, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$selectedIndex = i10;
            this.$listState = pGzD6265;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$selectedIndex, this.$listState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$selectedIndex < 0) {
                    return Unit.INSTANCE;
                }
                Gyx10a gyx10aC1pvtY = this.$listState.c1pvtY();
                List listRjljd6i = gyx10aC1pvtY.rjljd6i();
                int i11 = this.$selectedIndex;
                Iterator it2 = listRjljd6i.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (((androidx.compose.foundation.lazy.Bv3FS) next).getIndex() != i11);
                androidx.compose.foundation.lazy.Bv3FS bv3FS = (androidx.compose.foundation.lazy.Bv3FS) next;
                if (bv3FS == null || bv3FS.eszJ2B0a() < gyx10aC1pvtY.zDWsfFRp() || bv3FS.eszJ2B0a() + bv3FS.aXYSYCVY() > gyx10aC1pvtY.ivfTYNl()) {
                    PGzD6265 pGzD6265 = this.$listState;
                    int i12 = this.$selectedIndex;
                    this.label = 1;
                    if (PGzD6265.uTIfLNK0(pGzD6265, i12, 0, this, 2, null) == coroutine_suspended) {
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
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function4 {
        final /* synthetic */ List $items;
        final /* synthetic */ List $months$inlined;
        final /* synthetic */ Function1 $onMonthSelected$inlined;
        final /* synthetic */ ah.AAnYcst.MY3jR $selectedMonth$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(List list, List list2, ah.AAnYcst.MY3jR mY3jR, Function1 function1) {
            super(4);
            this.$items = list;
            this.$months$inlined = list2;
            this.$selectedMonth$inlined = mY3jR;
            this.$onMonthSelected$inlined = function1;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            int i12;
            String strAXYSYCVY;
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
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1091073711, i12, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            ah.AAnYcst.MY3jR mY3jR = (ah.AAnYcst.MY3jR) this.$items.get(i10);
            sFMiYa.rJCQt16(-922728556);
            ah.AAnYcst.MY3jR mY3jR2 = (ah.AAnYcst.MY3jR) CollectionsKt.getOrNull(this.$months$inlined, i10 - 1);
            if (mY3jR2 == null || !Intrinsics.areEqual(mY3jR2.osx7Pl0E(), mY3jR.osx7Pl0E())) {
                strAXYSYCVY = mY3jR.aXYSYCVY() + " " + SFMiYa.rjljd6i(mY3jR.osx7Pl0E());
            } else {
                strAXYSYCVY = mY3jR.aXYSYCVY();
            }
            boolean zAreEqual = Intrinsics.areEqual(mY3jR, this.$selectedMonth$inlined);
            if (zAreEqual) {
                rfq3aa9 = new net.one97.paytm.design.v3.components.compose.RFQ3AA8(Integer.valueOf(Kc.AAnYcst.backgroundOffset2Medium), Integer.valueOf(Kc.AAnYcst.textNeutralStrong), null, Integer.valueOf(Kc.AAnYcst.borderOffset2Strong), 4, null);
            } else {
                rfq3aa9 = new net.one97.paytm.design.v3.components.compose.RFQ3AA8(Integer.valueOf(Kc.AAnYcst.backgroundNeutralInverse), Integer.valueOf(Kc.AAnYcst.textNeutralModerate), null, Integer.valueOf(Kc.AAnYcst.borderOffset1Strong), 4, null);
            }
            net.one97.paytm.design.v3.components.compose.RFQ3AA8 rfq3aa10 = rfq3aa9;
            sFMiYa.rJCQt16(385913885);
            boolean zRtsRj = sFMiYa.rtsRj(zAreEqual) | sFMiYa.mTWLV(this.$onMonthSelected$inlined) | sFMiYa.mTWLV(mY3jR);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zRtsRj || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new AAnYcst(zAreEqual, this.$onMonthSelected$inlined, mY3jR);
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            XR9Xco.zDWsfFRp(strAXYSYCVY, 0, 1, null, 0, null, false, zAreEqual, false, rfq3aa10, (Function0) objSgXstV, S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, "net.one97.paytm:id/month-year-tab-v2"), sFMiYa, (net.one97.paytm.design.v3.components.compose.RFQ3AA8.ivfTYNl << 27) | 432, 48, 376);
            sFMiYa.uYRSwDm();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ List $items;
        final /* synthetic */ Function2 $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Function2 function2, List list) {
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

    public static final Unit dUI84(net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, ah.AAnYcst.MY3jR mY3jR, Function1 function1, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zDWsfFRp(aAnYcst, mY3jR, function1, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Object osx7Pl0E(int i10, ah.AAnYcst.MY3jR m10) {
        Intrinsics.checkNotNullParameter(m10, "m");
        return m10.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + m10.osx7Pl0E();
    }

    public static final String rjljd6i(String str) {
        if (str.length() < 2) {
            return str;
        }
        return "'" + StringsKt.takeLast(str, 2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6 A[LOOP:1: B:63:0x00c2->B:68:0x00d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:73:0x0101  */
    /* JADX WARN: Code duplicated, block: B:76:0x0149  */
    /* JADX WARN: Code duplicated, block: B:77:0x014b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0153  */
    /* JADX WARN: Code duplicated, block: B:83:0x015c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0164  */
    /* JADX WARN: Code duplicated, block: B:88:0x0188  */
    /* JADX WARN: Code duplicated, block: B:92:0x0192  */
    /* JADX WARN: Code duplicated, block: B:95:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00aa A[SYNTHETIC] */
    public static final void zDWsfFRp(final net.one97.paytm.passbook.v2.util.AAnYcst items, final ah.AAnYcst.MY3jR mY3jR, final Function1 onMonthSelected, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        int i13;
        final ArrayList arrayList;
        Iterator it2;
        int i14;
        PGzD6265 pGzD6265ELbhX59K;
        boolean zN84TFkA9;
        Object objSgXstV;
        boolean z10;
        boolean z11;
        Object objSgXstV2;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onMonthSelected, "onMonthSelected");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-556786223);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(items) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(mY3jR) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onMonthSelected) ? 256 : 128;
        }
        int i15 = i11 & 8;
        if (i15 == 0) {
            if ((i10 & 3072) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                i13 = -1;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-556786223, i12, -1, "net.one97.paytm.passbook.common.compose.monthlist.MonthYearTabV2 (MonthYearTabV2.kt:39)");
                }
                arrayList = new ArrayList();
                for (Object obj : items) {
                    if (obj instanceof ah.AAnYcst.MY3jR) {
                        arrayList.add(obj);
                    }
                }
                it2 = arrayList.iterator();
                i14 = 0;
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual((ah.AAnYcst.MY3jR) it2.next(), mY3jR)) {
                        i13 = i14;
                        break;
                    }
                    i14++;
                }
                pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                Integer numValueOf = Integer.valueOf(i13);
                sFMiYaMK94T.rJCQt16(1102560027);
                zN84TFkA9 = sFMiYaMK94T.n84TFkA9(i13) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zN84TFkA9 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new MY3jR(i13, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(numValueOf, (Function2) objSgXstV, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "net.one97.paytm:id/month-tab-row-v2");
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(8));
                Q5YIo q5YIoAXYSYCVY = Db8eU7XV.aXYSYCVY(fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(6));
                sFMiYaMK94T.rJCQt16(1102585082);
                boolean zANB31q = sFMiYaMK94T.aNB31q(arrayList);
                if ((i12 & 112) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z10 | zANB31q | ((i12 & 896) == 256);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z11 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.monthlist.Lx1jI
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return SFMiYa.ivfTYNl(arrayList, mY3jR, onMonthSelected, (LksRT6) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhEszJ2B0a, pGzD6265ELbhX59K, q5YIoAXYSYCVY, false, xbU7bYxejkub, null, null, false, (Function1) objSgXstV2, sFMiYaMK94T, 24960, 232);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.monthlist.Bv3FS
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return SFMiYa.dUI84(items, mY3jR, onMonthSelected, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        jqavh2 = jqavh;
        if ((i12 & 1171) == 1170) {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            i13 = -1;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-556786223, i12, -1, "net.one97.paytm.passbook.common.compose.monthlist.MonthYearTabV2 (MonthYearTabV2.kt:39)");
            }
            arrayList = new ArrayList();
            while (r10.hasNext()) {
                if (obj instanceof ah.AAnYcst.MY3jR) {
                    arrayList.add(obj);
                }
            }
            it2 = arrayList.iterator();
            i14 = 0;
            while (it2.hasNext()) {
                if (Intrinsics.areEqual((ah.AAnYcst.MY3jR) it2.next(), mY3jR)) {
                    i13 = i14;
                    break;
                }
                i14++;
            }
            pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
            Integer numValueOf2 = Integer.valueOf(i13);
            sFMiYaMK94T.rJCQt16(1102560027);
            zN84TFkA9 = sFMiYaMK94T.n84TFkA9(i13) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zN84TFkA9) {
                objSgXstV = new MY3jR(i13, pGzD6265ELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(i13, pGzD6265ELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(numValueOf2, (Function2) objSgXstV, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "net.one97.paytm:id/month-tab-row-v2");
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(8));
            Q5YIo q5YIoAXYSYCVY2 = Db8eU7XV.aXYSYCVY(fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(6));
            sFMiYaMK94T.rJCQt16(1102585082);
            boolean zANB31q2 = sFMiYaMK94T.aNB31q(arrayList);
            if ((i12 & 112) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = z10 | zANB31q2 | ((i12 & 896) == 256);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.monthlist.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SFMiYa.ivfTYNl(arrayList, mY3jR, onMonthSelected, (LksRT6) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.monthlist.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SFMiYa.ivfTYNl(arrayList, mY3jR, onMonthSelected, (LksRT6) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhEszJ2B0a2, pGzD6265ELbhX59K, q5YIoAXYSYCVY2, false, xbU7bYxejkub2, null, null, false, (Function1) objSgXstV2, sFMiYaMK94T, 24960, 232);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh6;
        } else {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            i13 = -1;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-556786223, i12, -1, "net.one97.paytm.passbook.common.compose.monthlist.MonthYearTabV2 (MonthYearTabV2.kt:39)");
            }
            arrayList = new ArrayList();
            while (r10.hasNext()) {
                if (obj instanceof ah.AAnYcst.MY3jR) {
                    arrayList.add(obj);
                }
            }
            it2 = arrayList.iterator();
            i14 = 0;
            while (it2.hasNext()) {
                if (Intrinsics.areEqual((ah.AAnYcst.MY3jR) it2.next(), mY3jR)) {
                    i13 = i14;
                    break;
                }
                i14++;
            }
            pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
            Integer numValueOf3 = Integer.valueOf(i13);
            sFMiYaMK94T.rJCQt16(1102560027);
            zN84TFkA9 = sFMiYaMK94T.n84TFkA9(i13) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zN84TFkA9) {
                objSgXstV = new MY3jR(i13, pGzD6265ELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new MY3jR(i13, pGzD6265ELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(numValueOf3, (Function2) objSgXstV, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "net.one97.paytm:id/month-tab-row-v2");
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(8));
            Q5YIo q5YIoAXYSYCVY3 = Db8eU7XV.aXYSYCVY(fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(6));
            sFMiYaMK94T.rJCQt16(1102585082);
            boolean zANB31q3 = sFMiYaMK94T.aNB31q(arrayList);
            if ((i12 & 112) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = z10 | zANB31q3 | ((i12 & 896) == 256);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.monthlist.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SFMiYa.ivfTYNl(arrayList, mY3jR, onMonthSelected, (LksRT6) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.monthlist.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SFMiYa.ivfTYNl(arrayList, mY3jR, onMonthSelected, (LksRT6) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhEszJ2B0a3, pGzD6265ELbhX59K, q5YIoAXYSYCVY3, false, xbU7bYxejkub3, null, null, false, (Function1) objSgXstV2, sFMiYaMK94T, 24960, 232);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.monthlist.Bv3FS
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SFMiYa.dUI84(items, mY3jR, onMonthSelected, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(List list, ah.AAnYcst.MY3jR mY3jR, Function1 function1, LksRT6 lksRT6) {
        Intrinsics.checkNotNullParameter(lksRT6, unxpZGuGQEiNMG.UxsXPnbHGLS);
        lksRT6.rjljd6i(list.size(), new RFQ3AA8(new Function2() { // from class: net.one97.paytm.passbook.common.compose.monthlist.VVpVRy
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SFMiYa.osx7Pl0E(((Integer) obj).intValue(), (ah.AAnYcst.MY3jR) obj2);
            }
        }, list), new LNd998w(list), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1091073711, true, new N1vNRFSd(list, list, mY3jR, function1)));
        return Unit.INSTANCE;
    }
}
