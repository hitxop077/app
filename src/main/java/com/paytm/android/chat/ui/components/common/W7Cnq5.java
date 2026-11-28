package com.paytm.android.chat.ui.components.common;

import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import com.paytm.android.chat.ui.screen.Ncz6mJ;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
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
import kotlin.math.MathKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ char $item;
        final /* synthetic */ Function1<Character, Unit> $onSelectItem;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function1<? super Character, Unit> function1, char c10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$onSelectItem = function1;
            this.$item = c10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Function1 function1, char c10, fu36n3.W7Cnq5 w7Cnq5) {
            function1.invoke(Character.valueOf(c10));
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$onSelectItem, this.$item, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                final Function1<Character, Unit> function1 = this.$onSelectItem;
                final char c10 = this.$item;
                Function1 function2 = new Function1() { // from class: com.paytm.android.chat.ui.components.common.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return W7Cnq5.AAnYcst.invokeSuspend$lambda$0(function1, c10, (fu36n3.W7Cnq5) obj2);
                    }
                };
                this.label = 1;
                if (androidx.compose.foundation.gestures.YcaGN.zPJpxWz(rNKsLmd, null, null, null, function2, this, 7, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Character> $items;
        final /* synthetic */ Function1<Character, Unit> $onSelectItem;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(List<Character> list, Function1<? super Character, Unit> function1, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$items = list;
            this.$onSelectItem = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(List list, Function1 function1, fu36n3.W7Cnq5 w7Cnq5, fu36n3.W7Cnq5 w7Cnq6, float f10, float f11) {
            Character ch2;
            int iRoundToInt = MathKt.roundToInt(((double) fu36n3.W7Cnq5.uYRSwDm(w7Cnq5.bsO5Vo())) / 51.0d);
            if (iRoundToInt <= 0) {
                ch2 = (Character) CollectionsKt.firstOrNull(list);
            } else {
                ch2 = iRoundToInt >= list.size() + (-1) ? (Character) CollectionsKt.lastOrNull(list) : (Character) CollectionsKt.getOrNull(list, iRoundToInt);
            }
            if (ch2 != null) {
                function1.invoke(ch2);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$items, this.$onSelectItem, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                final List<Character> list = this.$items;
                final Function1<Character, Unit> function1 = this.$onSelectItem;
                Function4 function4 = new Function4() { // from class: com.paytm.android.chat.ui.components.common.XbU7b
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        return W7Cnq5.MY3jR.invokeSuspend$lambda$0(list, function1, (fu36n3.W7Cnq5) obj2, (fu36n3.W7Cnq5) obj3, ((Float) obj4).floatValue(), ((Float) obj5).floatValue());
                    }
                };
                this.label = 1;
                if (androidx.compose.foundation.gestures.Kuh1mAB7.oZ7qYn(rNKsLmd, false, function4, this, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x020a  */
    /* JADX WARN: Code duplicated, block: B:103:0x020c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0218  */
    /* JADX WARN: Code duplicated, block: B:110:0x0223  */
    /* JADX WARN: Code duplicated, block: B:114:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:118:0x0305  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x009c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3 A[PHI: r9 r11
  0x00b3: PHI (r9v22 int) = (r9v14 int), (r9v13 int), (r9v24 int) binds: [B:63:0x00c6, B:57:0x00af, B:58:0x00b1] A[DONT_GENERATE, DONT_INLINE]
  0x00b3: PHI (r11v11 java.util.List) = (r11v3 java.util.List), (r11v2 java.util.List), (r11v2 java.util.List) binds: [B:63:0x00c6, B:57:0x00af, B:58:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:73:0x011d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0120  */
    /* JADX WARN: Code duplicated, block: B:77:0x012b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0131  */
    /* JADX WARN: Code duplicated, block: B:82:0x0164  */
    /* JADX WARN: Code duplicated, block: B:85:0x0170  */
    /* JADX WARN: Code duplicated, block: B:86:0x0174  */
    /* JADX WARN: Code duplicated, block: B:89:0x0193  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:95:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:97:0x01db  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ed  */
    public static final void eLbhX59K(final List items, List list, final Function1 onSelectItem, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        List listListOf;
        androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        List list2;
        int i13;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.ui.JQAVH jqavh4;
        int i14;
        int i15;
        int i16;
        boolean z10;
        boolean z11;
        Object objSgXstV2;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        Iterator it2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final List list3;
        final androidx.compose.ui.JQAVH jqavh5;
        Character ch2;
        char cCharValue;
        long jRtsRj;
        int i17;
        int i18;
        Object objSgXstV3;
        Object obj;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onSelectItem, "onSelectItem");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1310745462);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(items) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                listListOf = list;
                int i19 = sFMiYaMK94T.aNB31q(listListOf) ? 32 : 16;
                i12 |= i19;
            } else {
                listListOf = list;
            }
            i12 |= i19;
        } else {
            listListOf = list;
        }
        int i20 = 256;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onSelectItem) ? 256 : 128;
        }
        int i21 = i11 & 8;
        if (i21 == 0) {
            if ((i10 & 3072) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                        listListOf = CollectionsKt.listOf(CollectionsKt.first(items));
                    }
                    if (i21 != 0) {
                        int i22 = i12;
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        list2 = listListOf;
                        i13 = i22;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1310745462, i13, -1, "com.paytm.android.chat.ui.components.common.FastScroller (FastScroller.kt:44)");
                    }
                    androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84();
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.LNd998w
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return W7Cnq5.zDWsfFRp((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavh3, (Function1) objSgXstV);
                    Unit unit = Unit.INSTANCE;
                    jqavh4 = jqavh3;
                    i14 = -1633490746;
                    sFMiYaMK94T.rJCQt16(-1633490746);
                    boolean zANB31q = sFMiYaMK94T.aNB31q(items);
                    i15 = i13 & 896;
                    i16 = 0;
                    if (i15 == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z11 = zANB31q | z10;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z11 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new MY3jR(items, onSelectItem, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(jqavhEszJ2B0a, unit, (Function2) objSgXstV2);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), aAnYcstDUI84, sFMiYaMK94T, 48);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-2140874648);
                    it2 = items.iterator();
                    while (it2.hasNext()) {
                        ch2 = (Character) it2.next();
                        cCharValue = ch2.charValue();
                        if (list2.contains(ch2)) {
                            sFMiYaMK94T.rJCQt16(1153096775);
                            jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.iconPrimaryMedium, sFMiYaMK94T, i16);
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(1153099527);
                            jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, i16);
                            sFMiYaMK94T.uYRSwDm();
                        }
                        long j10 = jRtsRj;
                        String strValueOf = String.valueOf(cCharValue);
                        androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        Unit unit2 = Unit.INSTANCE;
                        sFMiYaMK94T.rJCQt16(i14);
                        if (i15 == i20) {
                            i17 = 1;
                        } else {
                            i17 = i16;
                        }
                        i18 = i17 | (sFMiYaMK94T.sMxPLer(cCharValue) ? 1 : 0);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (i18 == 0 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            obj = null;
                            objSgXstV3 = new AAnYcst(onSelectItem, cCharValue, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        } else {
                            obj = null;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYaMK94T;
                        HTDmd.aXYSYCVY(strValueOf, androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(Db8eU7XV.qLLw0g(androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(mY3jR3, unit2, (Function2) objSgXstV3), fxz8mb.GU39Hcg.qLLw0g(4), fxz8mb.GU39Hcg.qLLw0g(1)), androidx.compose.foundation.layout.FsJiNjAN.Max), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(j10, osx7Pl0E(9, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYa3, 0, 0, 65532);
                        i20 = i20;
                        i14 = i14;
                        sFMiYaMK94T = sFMiYa3;
                        jqavh4 = jqavh4;
                        i15 = i15;
                        i16 = i16;
                    }
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.ui.JQAVH jqavh6 = jqavh4;
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    list3 = list2;
                    jqavh5 = jqavh6;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                }
                list2 = listListOf;
                i13 = i12;
                jqavh3 = jqavh2;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1310745462, i13, -1, "com.paytm.android.chat.ui.components.common.FastScroller (FastScroller.kt:44)");
                }
                androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI85 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84();
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return W7Cnq5.zDWsfFRp((androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavh3, (Function1) objSgXstV);
                Unit unit3 = Unit.INSTANCE;
                jqavh4 = jqavh3;
                i14 = -1633490746;
                sFMiYaMK94T.rJCQt16(-1633490746);
                boolean zANB31q2 = sFMiYaMK94T.aNB31q(items);
                i15 = i13 & 896;
                i16 = 0;
                if (i15 == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = zANB31q2 | z10;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV2 = new MY3jR(items, onSelectItem, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(items, onSelectItem, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(jqavhEszJ2B0a2, unit3, (Function2) objSgXstV2);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), aAnYcstDUI85, sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-2140874648);
                it2 = items.iterator();
                while (it2.hasNext()) {
                    ch2 = (Character) it2.next();
                    cCharValue = ch2.charValue();
                    if (list2.contains(ch2)) {
                        sFMiYaMK94T.rJCQt16(1153096775);
                        jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.iconPrimaryMedium, sFMiYaMK94T, i16);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(1153099527);
                        jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, i16);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    long j11 = jRtsRj;
                    String strValueOf2 = String.valueOf(cCharValue);
                    androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    Unit unit4 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(i14);
                    if (i15 == i20) {
                        i17 = 1;
                    } else {
                        i17 = i16;
                    }
                    i18 = i17 | (sFMiYaMK94T.sMxPLer(cCharValue) ? 1 : 0);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (i18 == 0) {
                        obj = null;
                        objSgXstV3 = new AAnYcst(onSelectItem, cCharValue, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        obj = null;
                        objSgXstV3 = new AAnYcst(onSelectItem, cCharValue, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYaMK94T;
                    HTDmd.aXYSYCVY(strValueOf2, androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(Db8eU7XV.qLLw0g(androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(mY3jR5, unit4, (Function2) objSgXstV3), fxz8mb.GU39Hcg.qLLw0g(4), fxz8mb.GU39Hcg.qLLw0g(1)), androidx.compose.foundation.layout.FsJiNjAN.Max), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(j11, osx7Pl0E(9, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYa4, 0, 0, 65532);
                    i20 = i20;
                    i14 = i14;
                    sFMiYaMK94T = sFMiYa4;
                    jqavh4 = jqavh4;
                    i15 = i15;
                    i16 = i16;
                }
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavh7 = jqavh4;
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                list3 = list2;
                jqavh5 = jqavh7;
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
                list3 = listListOf;
                jqavh5 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return W7Cnq5.ivfTYNl(items, list3, onSelectItem, jqavh5, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        jqavh2 = jqavh;
        if ((i12 & 1171) == 1170) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                    listListOf = CollectionsKt.listOf(CollectionsKt.first(items));
                }
                if (i21 != 0) {
                    int i23 = i12;
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    list2 = listListOf;
                    i13 = i23;
                } else {
                    list2 = listListOf;
                    i13 = i12;
                    jqavh3 = jqavh2;
                }
            } else {
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                    listListOf = CollectionsKt.listOf(CollectionsKt.first(items));
                }
                if (i21 != 0) {
                    int i24 = i12;
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    list2 = listListOf;
                    i13 = i24;
                } else {
                    list2 = listListOf;
                    i13 = i12;
                    jqavh3 = jqavh2;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1310745462, i13, -1, "com.paytm.android.chat.ui.components.common.FastScroller (FastScroller.kt:44)");
            }
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI86 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84();
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return W7Cnq5.zDWsfFRp((androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavh3, (Function1) objSgXstV);
            Unit unit5 = Unit.INSTANCE;
            jqavh4 = jqavh3;
            i14 = -1633490746;
            sFMiYaMK94T.rJCQt16(-1633490746);
            boolean zANB31q3 = sFMiYaMK94T.aNB31q(items);
            i15 = i13 & 896;
            i16 = 0;
            if (i15 == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zANB31q3 | z10;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV2 = new MY3jR(items, onSelectItem, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new MY3jR(items, onSelectItem, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(jqavhEszJ2B0a3, unit5, (Function2) objSgXstV2);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), aAnYcstDUI86, sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR6.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR6.dUI84());
            function2AXYSYCVY = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR6.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-2140874648);
            it2 = items.iterator();
            while (it2.hasNext()) {
                ch2 = (Character) it2.next();
                cCharValue = ch2.charValue();
                if (list2.contains(ch2)) {
                    sFMiYaMK94T.rJCQt16(1153096775);
                    jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.iconPrimaryMedium, sFMiYaMK94T, i16);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1153099527);
                    jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, i16);
                    sFMiYaMK94T.uYRSwDm();
                }
                long j12 = jRtsRj;
                String strValueOf3 = String.valueOf(cCharValue);
                androidx.compose.ui.JQAVH.MY3jR mY3jR7 = androidx.compose.ui.JQAVH.eszJ2B0a;
                Unit unit6 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(i14);
                if (i15 == i20) {
                    i17 = 1;
                } else {
                    i17 = i16;
                }
                i18 = i17 | (sFMiYaMK94T.sMxPLer(cCharValue) ? 1 : 0);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (i18 == 0) {
                    obj = null;
                    objSgXstV3 = new AAnYcst(onSelectItem, cCharValue, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    obj = null;
                    objSgXstV3 = new AAnYcst(onSelectItem, cCharValue, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(strValueOf3, androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(Db8eU7XV.qLLw0g(androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(mY3jR7, unit6, (Function2) objSgXstV3), fxz8mb.GU39Hcg.qLLw0g(4), fxz8mb.GU39Hcg.qLLw0g(1)), androidx.compose.foundation.layout.FsJiNjAN.Max), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(j12, osx7Pl0E(9, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYa5, 0, 0, 65532);
                i20 = i20;
                i14 = i14;
                sFMiYaMK94T = sFMiYa5;
                jqavh4 = jqavh4;
                i15 = i15;
                i16 = i16;
            }
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh8 = jqavh4;
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            list3 = list2;
            jqavh5 = jqavh8;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                    listListOf = CollectionsKt.listOf(CollectionsKt.first(items));
                }
                if (i21 != 0) {
                    int i25 = i12;
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    list2 = listListOf;
                    i13 = i25;
                } else {
                    list2 = listListOf;
                    i13 = i12;
                    jqavh3 = jqavh2;
                }
            } else {
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                    listListOf = CollectionsKt.listOf(CollectionsKt.first(items));
                }
                if (i21 != 0) {
                    int i26 = i12;
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    list2 = listListOf;
                    i13 = i26;
                } else {
                    list2 = listListOf;
                    i13 = i12;
                    jqavh3 = jqavh2;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1310745462, i13, -1, "com.paytm.android.chat.ui.components.common.FastScroller (FastScroller.kt:44)");
            }
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI87 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84();
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return W7Cnq5.zDWsfFRp((androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavh3, (Function1) objSgXstV);
            Unit unit7 = Unit.INSTANCE;
            jqavh4 = jqavh3;
            i14 = -1633490746;
            sFMiYaMK94T.rJCQt16(-1633490746);
            boolean zANB31q4 = sFMiYaMK94T.aNB31q(items);
            i15 = i13 & 896;
            i16 = 0;
            if (i15 == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            z11 = zANB31q4 | z10;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z11) {
                objSgXstV2 = new MY3jR(items, onSelectItem, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new MY3jR(items, onSelectItem, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(jqavhEszJ2B0a4, unit7, (Function2) objSgXstV2);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), aAnYcstDUI87, sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp4);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-2140874648);
            it2 = items.iterator();
            while (it2.hasNext()) {
                ch2 = (Character) it2.next();
                cCharValue = ch2.charValue();
                if (list2.contains(ch2)) {
                    sFMiYaMK94T.rJCQt16(1153096775);
                    jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.iconPrimaryMedium, sFMiYaMK94T, i16);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1153099527);
                    jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, i16);
                    sFMiYaMK94T.uYRSwDm();
                }
                long j13 = jRtsRj;
                String strValueOf4 = String.valueOf(cCharValue);
                androidx.compose.ui.JQAVH.MY3jR mY3jR9 = androidx.compose.ui.JQAVH.eszJ2B0a;
                Unit unit8 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(i14);
                if (i15 == i20) {
                    i17 = 1;
                } else {
                    i17 = i16;
                }
                i18 = i17 | (sFMiYaMK94T.sMxPLer(cCharValue) ? 1 : 0);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (i18 == 0) {
                    obj = null;
                    objSgXstV3 = new AAnYcst(onSelectItem, cCharValue, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    obj = null;
                    objSgXstV3 = new AAnYcst(onSelectItem, cCharValue, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(strValueOf4, androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(Db8eU7XV.qLLw0g(androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(mY3jR9, unit8, (Function2) objSgXstV3), fxz8mb.GU39Hcg.qLLw0g(4), fxz8mb.GU39Hcg.qLLw0g(1)), androidx.compose.foundation.layout.FsJiNjAN.Max), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(j13, osx7Pl0E(9, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYa6, 0, 0, 65532);
                i20 = i20;
                i14 = i14;
                sFMiYaMK94T = sFMiYa6;
                jqavh4 = jqavh4;
                i15 = i15;
                i16 = i16;
            }
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh9 = jqavh4;
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            list3 = list2;
            jqavh5 = jqavh9;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.N1vNRFSd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return W7Cnq5.ivfTYNl(items, list3, onSelectItem, jqavh5, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(List list, List list2, Function1 function1, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(list, list2, function1, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final long osx7Pl0E(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(68135055);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(68135055, i11, -1, "com.paytm.android.chat.ui.components.common.<get-scaledSp> (FastScroller.kt:85)");
        }
        long jM7KrVcu = Ncz6mJ.m7KrVcu(i10, sFMiYa, i11 & 14);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jM7KrVcu;
    }

    public static final Unit zDWsfFRp(androidx.compose.ui.semantics.XR9Xco clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }
}
