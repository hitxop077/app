package com.paytm.android.chat.ui.components.chat;

import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.foundation.lazy.AliKj1I;
import androidx.compose.material.AL02fFI;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.font.ZKBAd;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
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
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Jg4Z0Io9 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ List<com.paytm.android.chat.contact.N1vNRFSd> $contacts;
        final /* synthetic */ Function1<List<? extends com.paytm.android.chat.contact.N1vNRFSd>, Unit> $visibleContacts;
        final /* synthetic */ List<Integer> $visibleItemIndexes;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ List<com.paytm.android.chat.contact.N1vNRFSd> $contacts;
            final /* synthetic */ Function1<List<? extends com.paytm.android.chat.contact.N1vNRFSd>, Unit> $visibleContacts;
            final /* synthetic */ List<Integer> $visibleItemIndexes;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(List<Integer> list, Function1<? super List<? extends com.paytm.android.chat.contact.N1vNRFSd>, Unit> function1, List<? extends com.paytm.android.chat.contact.N1vNRFSd> list2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$visibleItemIndexes = list;
                this.$visibleContacts = function1;
                this.$contacts = list2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$visibleItemIndexes, this.$visibleContacts, this.$contacts, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                List<Integer> list = this.$visibleItemIndexes;
                List<com.paytm.android.chat.contact.N1vNRFSd> list2 = this.$contacts;
                ArrayList arrayList = new ArrayList();
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    com.paytm.android.chat.contact.N1vNRFSd n1vNRFSd = (com.paytm.android.chat.contact.N1vNRFSd) CollectionsKt.getOrNull(list2, ((Number) it2.next()).intValue());
                    if (n1vNRFSd != null) {
                        arrayList.add(n1vNRFSd);
                    }
                }
                this.$visibleContacts.invoke(arrayList);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(List<Integer> list, Function1<? super List<? extends com.paytm.android.chat.contact.N1vNRFSd>, Unit> function1, List<? extends com.paytm.android.chat.contact.N1vNRFSd> list2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$visibleItemIndexes = list;
            this.$visibleContacts = function1;
            this.$contacts = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$visibleItemIndexes, this.$visibleContacts, this.$contacts, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UjGBKKw ujGBKKwEszJ2B0a = Q5YIo.eszJ2B0a();
                MY3jR mY3jR = new MY3jR(this.$visibleItemIndexes, this.$visibleContacts, this.$contacts, null);
                this.label = 1;
                if (kotlinx.coroutines.HicDZW.dUI84(ujGBKKwEszJ2B0a, mY3jR, this) == coroutine_suspended) {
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
    public static final class MY3jR implements Function0 {
        public final /* synthetic */ Function1 njNibPNp;
        public final /* synthetic */ com.paytm.android.chat.contact.N1vNRFSd vo5p9AUA;

        public MY3jR(Function1 function1, com.paytm.android.chat.contact.N1vNRFSd n1vNRFSd) {
            this.njNibPNp = function1;
            this.vo5p9AUA = n1vNRFSd;
        }

        public final void eszJ2B0a() {
            this.njNibPNp.invoke(this.vo5p9AUA);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            eszJ2B0a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function4 {
        final /* synthetic */ List $items;
        final /* synthetic */ Function1 $onClickItem$inlined;
        final /* synthetic */ String $searched$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(List list, String str, Function1 function1) {
            super(4);
            this.$items = list;
            this.$searched$inlined = str;
            this.$onClickItem$inlined = function1;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            int i12;
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            if ((i11 & 6) == 0) {
                i12 = i11 | (sFMiYa2.mTWLV(rfq3aa8) ? 4 : 2);
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= sFMiYa2.n84TFkA9(i10) ? 32 : 16;
            }
            if ((i12 & 147) == 146 && sFMiYa2.aXYSYCVY()) {
                sFMiYa2.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1091073711, i12, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            com.paytm.android.chat.contact.N1vNRFSd n1vNRFSd = (com.paytm.android.chat.contact.N1vNRFSd) this.$items.get(i10);
            sFMiYa2.rJCQt16(-957351210);
            if (n1vNRFSd instanceof com.paytm.android.chat.contact.N1vNRFSd.MY3jR) {
                sFMiYa2.rJCQt16(-957310136);
                HTDmd.aXYSYCVY(n1vNRFSd.eszJ2B0a(), Db8eU7XV.qLLw0g(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(4), fxz8mb.GU39Hcg.qLLw0g(8)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(AL02fFI.eszJ2B0a.eLbhX59K(sFMiYa2, AL02fFI.aXYSYCVY).zDWsfFRp(), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralMedium, sFMiYa2, 0), fxz8mb.XR9Xco.rjljd6i(12), ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYa, 48, 0, 65532);
                sFMiYa2 = sFMiYa;
                sFMiYa2.uYRSwDm();
            } else {
                if (!(n1vNRFSd instanceof com.paytm.android.chat.contact.N1vNRFSd.AAnYcst)) {
                    sFMiYa2.rJCQt16(-1970544947);
                    sFMiYa2.uYRSwDm();
                    throw new NoWhenBranchMatchedException();
                }
                sFMiYa2.rJCQt16(-956790421);
                com.paytm.android.chat.contact.N1vNRFSd.AAnYcst aAnYcst = (com.paytm.android.chat.contact.N1vNRFSd.AAnYcst) n1vNRFSd;
                androidx.compose.ui.JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 1, null);
                String strYeAakhkZ = p497q7.Lx1jI.yeAakhkZ(n1vNRFSd.eszJ2B0a());
                Intrinsics.checkNotNullExpressionValue(strYeAakhkZ, "getNameInitials(...)");
                String str = this.$searched$inlined;
                sFMiYa2.rJCQt16(-1633490746);
                boolean zMTWLV = sFMiYa2.mTWLV(this.$onClickItem$inlined) | sFMiYa2.mTWLV(n1vNRFSd);
                Object objSgXstV = sFMiYa2.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new MY3jR(this.$onClickItem$inlined, n1vNRFSd);
                    sFMiYa2.z3luKc(objSgXstV);
                }
                sFMiYa2.uYRSwDm();
                NUIvmoc.zDWsfFRp(aAnYcst, str, strYeAakhkZ, jqavhQ1ORKN, (Function0) objSgXstV, sFMiYa2, 3072, 0);
                sFMiYa2.uYRSwDm();
            }
            sFMiYa2.uYRSwDm();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 $listState;
        final /* synthetic */ int $scrollToIndex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(int i10, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$scrollToIndex = i10;
            this.$listState = pGzD6265;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$scrollToIndex, this.$listState, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
        
            if (androidx.compose.foundation.lazy.PGzD6265.uTIfLNK0(r4, r5, 0, r10, 2, null) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
        
            if (androidx.compose.foundation.lazy.PGzD6265.myMyVU(r1, r2, 0, r10, 2, null) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r11)
                r4 = r10
                goto L62
            L13:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1b:
                kotlin.ResultKt.throwOnFailure(r11)
                goto L62
            L1f:
                kotlin.ResultKt.throwOnFailure(r11)
                int r11 = r10.$scrollToIndex
                r1 = -1
                if (r11 == r1) goto L62
                androidx.compose.foundation.lazy.PGzD6265 r1 = r10.$listState
                int r1 = r1.rtsRj()
                int r11 = r11 - r1
                int r11 = java.lang.Math.abs(r11)
                r1 = 50
                if (r11 >= r1) goto L3e
                androidx.compose.foundation.lazy.PGzD6265 r11 = r10.$listState
                boolean r11 = r11.eszJ2B0a()
                if (r11 == 0) goto L40
            L3e:
                r4 = r10
                goto L52
            L40:
                androidx.compose.foundation.lazy.PGzD6265 r4 = r10.$listState
                int r5 = r10.$scrollToIndex
                r10.label = r2
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r10
                java.lang.Object r11 = androidx.compose.foundation.lazy.PGzD6265.uTIfLNK0(r4, r5, r6, r7, r8, r9)
                r4 = r7
                if (r11 != r0) goto L62
                goto L61
            L52:
                androidx.compose.foundation.lazy.PGzD6265 r1 = r4.$listState
                int r2 = r4.$scrollToIndex
                r4.label = r3
                r3 = 0
                r5 = 2
                r6 = 0
                java.lang.Object r11 = androidx.compose.foundation.lazy.PGzD6265.myMyVU(r1, r2, r3, r4, r5, r6)
                if (r11 != r0) goto L62
            L61:
                return r0
            L62:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.ui.components.chat.Jg4Z0Io9.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit dUI84(List list, Function1 function1, androidx.compose.ui.JQAVH jqavh, String str, Function1 function2, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zDWsfFRp(list, function1, jqavh, str, function2, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final int ivfTYNl() {
        return -1;
    }

    public static final Unit osx7Pl0E(List list, String str, Function1 function1, androidx.compose.foundation.lazy.LksRT6 LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyColumn.rjljd6i(list.size(), null, new LNd998w(list), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1091073711, true, new N1vNRFSd(list, str, function1)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0145  */
    /* JADX WARN: Code duplicated, block: B:104:0x0194 A[LOOP:0: B:102:0x018e->B:104:0x0194, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:116:0x0203  */
    /* JADX WARN: Code duplicated, block: B:118:0x020b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0222  */
    /* JADX WARN: Code duplicated, block: B:125:0x0230  */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00de  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x0103  */
    /* JADX WARN: Code duplicated, block: B:87:0x010b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0127  */
    /* JADX WARN: Code duplicated, block: B:91:0x012a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0132  */
    /* JADX WARN: Code duplicated, block: B:95:0x0135  */
    /* JADX WARN: Code duplicated, block: B:98:0x013d  */
    public static final void zDWsfFRp(final List contacts, final Function1 onClickItem, androidx.compose.ui.JQAVH jqavh, String str, final Function1 visibleContacts, Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        String str2;
        int i14;
        int i15;
        int i16;
        Function0 function1;
        int i17;
        androidx.compose.ui.JQAVH jqavh3;
        final String str3;
        Function0 function2;
        androidx.compose.foundation.lazy.PGzD6265 pGzD6265ELbhX59K;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        ArrayList arrayList;
        Iterator it2;
        boolean zANB31q;
        Object objSgXstV2;
        int iIntValue;
        boolean zN84TFkA9;
        Object objSgXstV3;
        final String str4;
        final Function0 function3;
        Object objSgXstV4;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(onClickItem, "onClickItem");
        Intrinsics.checkNotNullParameter(visibleContacts, "visibleContacts");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-5219275);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(contacts) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onClickItem) ? 32 : 16;
        }
        int i18 = i11 & 4;
        if (i18 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    str2 = str;
                    if (sFMiYaMK94T.mTWLV(str2)) {
                        i14 = 2048;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                if ((i11 & 16) != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    if (sFMiYaMK94T.aNB31q(visibleContacts)) {
                        i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i15 = 8192;
                    }
                    i12 |= i15;
                }
                i16 = i11 & 32;
                if (i16 != 0) {
                    if ((196608 & i10) == 0) {
                        function1 = function0;
                        if (sFMiYaMK94T.aNB31q(function1)) {
                            i17 = 131072;
                        } else {
                            i17 = 65536;
                        }
                        i12 |= i17;
                    }
                    if ((i12 & 74899) == 74898 || !sFMiYaMK94T.aXYSYCVY()) {
                        if (i18 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                        if (i16 != 0) {
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV4 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV4);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            function2 = (Function0) objSgXstV4;
                        } else {
                            function2 = function1;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
                        }
                        pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        boolean zANB31q2 = sFMiYaMK94T.aNB31q(contacts);
                        if ((i12 & 7168) == 2048) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean z13 = z10 | zANB31q2;
                        if ((i12 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = z13 | z11;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z12 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
                        jqavh2 = jqavh3;
                        sFMiYa2 = sFMiYaMK94T;
                        List listRjljd6i = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i, 10));
                        it2 = listRjljd6i.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
                        }
                        sFMiYa2.rJCQt16(-1746271574);
                        zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
                        iIntValue = ((Number) function2.invoke()).intValue();
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        sFMiYa2.rJCQt16(-1633490746);
                        zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
                        objSgXstV3 = sFMiYa2.sgXstV();
                        if (zN84TFkA9 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                            sFMiYa2.z3luKc(objSgXstV3);
                        }
                        sFMiYa2.uYRSwDm();
                        CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf, (Function2) objSgXstV3, sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        str4 = str3;
                        function3 = function2;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        sFMiYa2 = sFMiYaMK94T;
                        str4 = str2;
                        function3 = function1;
                    }
                    jqavh4 = jqavh2;
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.JmXmcSi
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Jg4Z0Io9.dUI84(contacts, onClickItem, jqavh4, str4, visibleContacts, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 196608;
                function1 = function0;
                if ((i12 & 74899) == 74898) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function0) objSgXstV4;
                    } else {
                        function2 = function1;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
                    }
                    pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q3 = sFMiYaMK94T.aNB31q(contacts);
                    if ((i12 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z14 = z10 | zANB31q3;
                    if ((i12 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z14 | z11;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
                    jqavh2 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                    List listRjljd6i2 = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i2, 10));
                    it2 = listRjljd6i2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
                    }
                    sFMiYa2.rJCQt16(-1746271574);
                    zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (zANB31q) {
                        objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                        sFMiYa2.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
                    iIntValue = ((Number) function2.invoke()).intValue();
                    Integer numValueOf2 = Integer.valueOf(iIntValue);
                    sFMiYa2.rJCQt16(-1633490746);
                    zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
                    objSgXstV3 = sFMiYa2.sgXstV();
                    if (zN84TFkA9) {
                        objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                        sFMiYa2.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                        sFMiYa2.z3luKc(objSgXstV3);
                    }
                    sFMiYa2.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf2, (Function2) objSgXstV3, sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str4 = str3;
                    function3 = function2;
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function0) objSgXstV4;
                    } else {
                        function2 = function1;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
                    }
                    pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q4 = sFMiYaMK94T.aNB31q(contacts);
                    if ((i12 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z15 = z10 | zANB31q4;
                    if ((i12 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z15 | z11;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
                    jqavh2 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                    List listRjljd6i3 = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i3, 10));
                    it2 = listRjljd6i3.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
                    }
                    sFMiYa2.rJCQt16(-1746271574);
                    zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (zANB31q) {
                        objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                        sFMiYa2.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
                    iIntValue = ((Number) function2.invoke()).intValue();
                    Integer numValueOf3 = Integer.valueOf(iIntValue);
                    sFMiYa2.rJCQt16(-1633490746);
                    zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
                    objSgXstV3 = sFMiYa2.sgXstV();
                    if (zN84TFkA9) {
                        objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                        sFMiYa2.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                        sFMiYa2.z3luKc(objSgXstV3);
                    }
                    sFMiYa2.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf3, (Function2) objSgXstV3, sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str4 = str3;
                    function3 = function2;
                }
                jqavh4 = jqavh2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.JmXmcSi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Jg4Z0Io9.dUI84(contacts, onClickItem, jqavh4, str4, visibleContacts, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            str2 = str;
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(visibleContacts)) {
                    i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i15 = 8192;
                }
                i12 |= i15;
            }
            i16 = i11 & 32;
            if (i16 != 0) {
                if ((196608 & i10) == 0) {
                    function1 = function0;
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i12 |= i17;
                }
                if ((i12 & 74899) == 74898) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function0) objSgXstV4;
                    } else {
                        function2 = function1;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
                    }
                    pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q5 = sFMiYaMK94T.aNB31q(contacts);
                    if ((i12 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z16 = z10 | zANB31q5;
                    if ((i12 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z16 | z11;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
                    jqavh2 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                    List listRjljd6i4 = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i4, 10));
                    it2 = listRjljd6i4.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
                    }
                    sFMiYa2.rJCQt16(-1746271574);
                    zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (zANB31q) {
                        objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                        sFMiYa2.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
                    iIntValue = ((Number) function2.invoke()).intValue();
                    Integer numValueOf4 = Integer.valueOf(iIntValue);
                    sFMiYa2.rJCQt16(-1633490746);
                    zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
                    objSgXstV3 = sFMiYa2.sgXstV();
                    if (zN84TFkA9) {
                        objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                        sFMiYa2.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                        sFMiYa2.z3luKc(objSgXstV3);
                    }
                    sFMiYa2.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf4, (Function2) objSgXstV3, sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str4 = str3;
                    function3 = function2;
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function0) objSgXstV4;
                    } else {
                        function2 = function1;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
                    }
                    pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q6 = sFMiYaMK94T.aNB31q(contacts);
                    if ((i12 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z17 = z10 | zANB31q6;
                    if ((i12 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z17 | z11;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
                    jqavh2 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                    List listRjljd6i5 = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i5, 10));
                    it2 = listRjljd6i5.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
                    }
                    sFMiYa2.rJCQt16(-1746271574);
                    zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (zANB31q) {
                        objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                        sFMiYa2.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
                    iIntValue = ((Number) function2.invoke()).intValue();
                    Integer numValueOf5 = Integer.valueOf(iIntValue);
                    sFMiYa2.rJCQt16(-1633490746);
                    zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
                    objSgXstV3 = sFMiYa2.sgXstV();
                    if (zN84TFkA9) {
                        objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                        sFMiYa2.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                        sFMiYa2.z3luKc(objSgXstV3);
                    }
                    sFMiYa2.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf5, (Function2) objSgXstV3, sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str4 = str3;
                    function3 = function2;
                }
                jqavh4 = jqavh2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.JmXmcSi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Jg4Z0Io9.dUI84(contacts, onClickItem, jqavh4, str4, visibleContacts, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 196608;
            function1 = function0;
            if ((i12 & 74899) == 74898) {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function0) objSgXstV4;
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
                }
                pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zANB31q7 = sFMiYaMK94T.aNB31q(contacts);
                if ((i12 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z18 = z10 | zANB31q7;
                if ((i12 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z18 | z11;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
                jqavh2 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                List listRjljd6i6 = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i6, 10));
                it2 = listRjljd6i6.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
                }
                sFMiYa2.rJCQt16(-1746271574);
                zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
                objSgXstV2 = sFMiYa2.sgXstV();
                if (zANB31q) {
                    objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                    sFMiYa2.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.uYRSwDm();
                CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
                iIntValue = ((Number) function2.invoke()).intValue();
                Integer numValueOf6 = Integer.valueOf(iIntValue);
                sFMiYa2.rJCQt16(-1633490746);
                zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
                objSgXstV3 = sFMiYa2.sgXstV();
                if (zN84TFkA9) {
                    objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                    sFMiYa2.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                    sFMiYa2.z3luKc(objSgXstV3);
                }
                sFMiYa2.uYRSwDm();
                CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf6, (Function2) objSgXstV3, sFMiYa2, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str4 = str3;
                function3 = function2;
            } else {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function0) objSgXstV4;
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
                }
                pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zANB31q8 = sFMiYaMK94T.aNB31q(contacts);
                if ((i12 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z19 = z10 | zANB31q8;
                if ((i12 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z19 | z11;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
                jqavh2 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                List listRjljd6i7 = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i7, 10));
                it2 = listRjljd6i7.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
                }
                sFMiYa2.rJCQt16(-1746271574);
                zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
                objSgXstV2 = sFMiYa2.sgXstV();
                if (zANB31q) {
                    objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                    sFMiYa2.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.uYRSwDm();
                CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
                iIntValue = ((Number) function2.invoke()).intValue();
                Integer numValueOf7 = Integer.valueOf(iIntValue);
                sFMiYa2.rJCQt16(-1633490746);
                zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
                objSgXstV3 = sFMiYa2.sgXstV();
                if (zN84TFkA9) {
                    objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                    sFMiYa2.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                    sFMiYa2.z3luKc(objSgXstV3);
                }
                sFMiYa2.uYRSwDm();
                CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf7, (Function2) objSgXstV3, sFMiYa2, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str4 = str3;
                function3 = function2;
            }
            jqavh4 = jqavh2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.JmXmcSi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Jg4Z0Io9.dUI84(contacts, onClickItem, jqavh4, str4, visibleContacts, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                str2 = str;
                if (sFMiYaMK94T.mTWLV(str2)) {
                    i14 = 2048;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(visibleContacts)) {
                    i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i15 = 8192;
                }
                i12 |= i15;
            }
            i16 = i11 & 32;
            if (i16 != 0) {
                if ((196608 & i10) == 0) {
                    function1 = function0;
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i17 = 131072;
                    } else {
                        i17 = 65536;
                    }
                    i12 |= i17;
                }
                if ((i12 & 74899) == 74898) {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function0) objSgXstV4;
                    } else {
                        function2 = function1;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
                    }
                    pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q9 = sFMiYaMK94T.aNB31q(contacts);
                    if ((i12 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z110 = z10 | zANB31q9;
                    if ((i12 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z110 | z11;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
                    jqavh2 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                    List listRjljd6i8 = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i8, 10));
                    it2 = listRjljd6i8.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
                    }
                    sFMiYa2.rJCQt16(-1746271574);
                    zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (zANB31q) {
                        objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                        sFMiYa2.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
                    iIntValue = ((Number) function2.invoke()).intValue();
                    Integer numValueOf8 = Integer.valueOf(iIntValue);
                    sFMiYa2.rJCQt16(-1633490746);
                    zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
                    objSgXstV3 = sFMiYa2.sgXstV();
                    if (zN84TFkA9) {
                        objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                        sFMiYa2.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                        sFMiYa2.z3luKc(objSgXstV3);
                    }
                    sFMiYa2.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf8, (Function2) objSgXstV3, sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str4 = str3;
                    function3 = function2;
                } else {
                    if (i18 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function2 = (Function0) objSgXstV4;
                    } else {
                        function2 = function1;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
                    }
                    pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    boolean zANB31q10 = sFMiYaMK94T.aNB31q(contacts);
                    if ((i12 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z111 = z10 | zANB31q10;
                    if ((i12 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = z111 | z11;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
                    jqavh2 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                    List listRjljd6i9 = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i9, 10));
                    it2 = listRjljd6i9.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
                    }
                    sFMiYa2.rJCQt16(-1746271574);
                    zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (zANB31q) {
                        objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                        sFMiYa2.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
                    iIntValue = ((Number) function2.invoke()).intValue();
                    Integer numValueOf9 = Integer.valueOf(iIntValue);
                    sFMiYa2.rJCQt16(-1633490746);
                    zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
                    objSgXstV3 = sFMiYa2.sgXstV();
                    if (zN84TFkA9) {
                        objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                        sFMiYa2.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                        sFMiYa2.z3luKc(objSgXstV3);
                    }
                    sFMiYa2.uYRSwDm();
                    CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf9, (Function2) objSgXstV3, sFMiYa2, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str4 = str3;
                    function3 = function2;
                }
                jqavh4 = jqavh2;
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.JmXmcSi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Jg4Z0Io9.dUI84(contacts, onClickItem, jqavh4, str4, visibleContacts, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 196608;
            function1 = function0;
            if ((i12 & 74899) == 74898) {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function0) objSgXstV4;
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
                }
                pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zANB31q11 = sFMiYaMK94T.aNB31q(contacts);
                if ((i12 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z112 = z10 | zANB31q11;
                if ((i12 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z112 | z11;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
                jqavh2 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                List listRjljd6i10 = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i10, 10));
                it2 = listRjljd6i10.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
                }
                sFMiYa2.rJCQt16(-1746271574);
                zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
                objSgXstV2 = sFMiYa2.sgXstV();
                if (zANB31q) {
                    objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                    sFMiYa2.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.uYRSwDm();
                CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
                iIntValue = ((Number) function2.invoke()).intValue();
                Integer numValueOf10 = Integer.valueOf(iIntValue);
                sFMiYa2.rJCQt16(-1633490746);
                zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
                objSgXstV3 = sFMiYa2.sgXstV();
                if (zN84TFkA9) {
                    objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                    sFMiYa2.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                    sFMiYa2.z3luKc(objSgXstV3);
                }
                sFMiYa2.uYRSwDm();
                CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf10, (Function2) objSgXstV3, sFMiYa2, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str4 = str3;
                function3 = function2;
            } else {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function0) objSgXstV4;
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
                }
                pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zANB31q12 = sFMiYaMK94T.aNB31q(contacts);
                if ((i12 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z113 = z10 | zANB31q12;
                if ((i12 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z113 | z11;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
                jqavh2 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                List listRjljd6i11 = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i11, 10));
                it2 = listRjljd6i11.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
                }
                sFMiYa2.rJCQt16(-1746271574);
                zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
                objSgXstV2 = sFMiYa2.sgXstV();
                if (zANB31q) {
                    objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                    sFMiYa2.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.uYRSwDm();
                CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
                iIntValue = ((Number) function2.invoke()).intValue();
                Integer numValueOf11 = Integer.valueOf(iIntValue);
                sFMiYa2.rJCQt16(-1633490746);
                zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
                objSgXstV3 = sFMiYa2.sgXstV();
                if (zN84TFkA9) {
                    objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                    sFMiYa2.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                    sFMiYa2.z3luKc(objSgXstV3);
                }
                sFMiYa2.uYRSwDm();
                CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf11, (Function2) objSgXstV3, sFMiYa2, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str4 = str3;
                function3 = function2;
            }
            jqavh4 = jqavh2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.JmXmcSi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Jg4Z0Io9.dUI84(contacts, onClickItem, jqavh4, str4, visibleContacts, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        str2 = str;
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (sFMiYaMK94T.aNB31q(visibleContacts)) {
                i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i15 = 8192;
            }
            i12 |= i15;
        }
        i16 = i11 & 32;
        if (i16 != 0) {
            if ((196608 & i10) == 0) {
                function1 = function0;
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i12 |= i17;
            }
            if ((i12 & 74899) == 74898) {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function0) objSgXstV4;
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
                }
                pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zANB31q13 = sFMiYaMK94T.aNB31q(contacts);
                if ((i12 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z114 = z10 | zANB31q13;
                if ((i12 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z114 | z11;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
                jqavh2 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                List listRjljd6i12 = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i12, 10));
                it2 = listRjljd6i12.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
                }
                sFMiYa2.rJCQt16(-1746271574);
                zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
                objSgXstV2 = sFMiYa2.sgXstV();
                if (zANB31q) {
                    objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                    sFMiYa2.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.uYRSwDm();
                CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
                iIntValue = ((Number) function2.invoke()).intValue();
                Integer numValueOf12 = Integer.valueOf(iIntValue);
                sFMiYa2.rJCQt16(-1633490746);
                zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
                objSgXstV3 = sFMiYa2.sgXstV();
                if (zN84TFkA9) {
                    objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                    sFMiYa2.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                    sFMiYa2.z3luKc(objSgXstV3);
                }
                sFMiYa2.uYRSwDm();
                CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf12, (Function2) objSgXstV3, sFMiYa2, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str4 = str3;
                function3 = function2;
            } else {
                if (i18 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function2 = (Function0) objSgXstV4;
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
                }
                pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                sFMiYaMK94T.rJCQt16(-1746271574);
                boolean zANB31q14 = sFMiYaMK94T.aNB31q(contacts);
                if ((i12 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z115 = z10 | zANB31q14;
                if ((i12 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z115 | z11;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
                jqavh2 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                List listRjljd6i13 = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i13, 10));
                it2 = listRjljd6i13.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
                }
                sFMiYa2.rJCQt16(-1746271574);
                zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
                objSgXstV2 = sFMiYa2.sgXstV();
                if (zANB31q) {
                    objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                    sFMiYa2.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.uYRSwDm();
                CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
                iIntValue = ((Number) function2.invoke()).intValue();
                Integer numValueOf13 = Integer.valueOf(iIntValue);
                sFMiYa2.rJCQt16(-1633490746);
                zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
                objSgXstV3 = sFMiYa2.sgXstV();
                if (zN84TFkA9) {
                    objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                    sFMiYa2.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                    sFMiYa2.z3luKc(objSgXstV3);
                }
                sFMiYa2.uYRSwDm();
                CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf13, (Function2) objSgXstV3, sFMiYa2, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str4 = str3;
                function3 = function2;
            }
            jqavh4 = jqavh2;
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.JmXmcSi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Jg4Z0Io9.dUI84(contacts, onClickItem, jqavh4, str4, visibleContacts, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 196608;
        function1 = function0;
        if ((i12 & 74899) == 74898) {
            if (i18 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i13 != 0) {
                str3 = "";
            } else {
                str3 = str2;
            }
            if (i16 != 0) {
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                function2 = (Function0) objSgXstV4;
            } else {
                function2 = function1;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
            }
            pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
            sFMiYaMK94T.rJCQt16(-1746271574);
            boolean zANB31q15 = sFMiYaMK94T.aNB31q(contacts);
            if ((i12 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z116 = z10 | zANB31q15;
            if ((i12 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z116 | z11;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
            jqavh2 = jqavh3;
            sFMiYa2 = sFMiYaMK94T;
            List listRjljd6i14 = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i14, 10));
            it2 = listRjljd6i14.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
            }
            sFMiYa2.rJCQt16(-1746271574);
            zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
            objSgXstV2 = sFMiYa2.sgXstV();
            if (zANB31q) {
                objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                sFMiYa2.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                sFMiYa2.z3luKc(objSgXstV2);
            }
            sFMiYa2.uYRSwDm();
            CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
            iIntValue = ((Number) function2.invoke()).intValue();
            Integer numValueOf14 = Integer.valueOf(iIntValue);
            sFMiYa2.rJCQt16(-1633490746);
            zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
            objSgXstV3 = sFMiYa2.sgXstV();
            if (zN84TFkA9) {
                objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                sFMiYa2.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                sFMiYa2.z3luKc(objSgXstV3);
            }
            sFMiYa2.uYRSwDm();
            CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf14, (Function2) objSgXstV3, sFMiYa2, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str4 = str3;
            function3 = function2;
        } else {
            if (i18 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i13 != 0) {
                str3 = "";
            } else {
                str3 = str2;
            }
            if (i16 != 0) {
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.chat.O5Z56VT6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(Jg4Z0Io9.ivfTYNl());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                function2 = (Function0) objSgXstV4;
            } else {
                function2 = function1;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-5219275, i12, -1, "com.paytm.android.chat.ui.components.chat.ContactList (ContactList.kt:35)");
            }
            pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
            sFMiYaMK94T.rJCQt16(-1746271574);
            boolean zANB31q16 = sFMiYaMK94T.aNB31q(contacts);
            if ((i12 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z117 = z10 | zANB31q16;
            if ((i12 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z117 | z11;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.AXWzg4r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Jg4Z0Io9.osx7Pl0E(contacts, str3, onClickItem, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavh3, pGzD6265ELbhX59K, null, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, (i12 >> 6) & 14, 252);
            jqavh2 = jqavh3;
            sFMiYa2 = sFMiYaMK94T;
            List listRjljd6i15 = pGzD6265ELbhX59K.c1pvtY().rjljd6i();
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listRjljd6i15, 10));
            it2 = listRjljd6i15.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(((androidx.compose.foundation.lazy.Bv3FS) it2.next()).getIndex()));
            }
            sFMiYa2.rJCQt16(-1746271574);
            zANB31q = sFMiYa2.aNB31q(arrayList) | sFMiYa2.aNB31q(contacts) | ((57344 & i12) == 16384);
            objSgXstV2 = sFMiYa2.sgXstV();
            if (zANB31q) {
                objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                sFMiYa2.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new AAnYcst(arrayList, visibleContacts, contacts, null);
                sFMiYa2.z3luKc(objSgXstV2);
            }
            sFMiYa2.uYRSwDm();
            CWlPQz9u.osx7Pl0E(arrayList, visibleContacts, (Function2) objSgXstV2, sFMiYa2, (i12 >> 9) & 112);
            iIntValue = ((Number) function2.invoke()).intValue();
            Integer numValueOf15 = Integer.valueOf(iIntValue);
            sFMiYa2.rJCQt16(-1633490746);
            zN84TFkA9 = sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(pGzD6265ELbhX59K);
            objSgXstV3 = sFMiYa2.sgXstV();
            if (zN84TFkA9) {
                objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                sFMiYa2.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new RFQ3AA8(iIntValue, pGzD6265ELbhX59K, null);
                sFMiYa2.z3luKc(objSgXstV3);
            }
            sFMiYa2.uYRSwDm();
            CWlPQz9u.osx7Pl0E(pGzD6265ELbhX59K, numValueOf15, (Function2) objSgXstV3, sFMiYa2, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str4 = str3;
            function3 = function2;
        }
        jqavh4 = jqavh2;
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.JmXmcSi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Jg4Z0Io9.dUI84(contacts, onClickItem, jqavh4, str4, visibleContacts, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
