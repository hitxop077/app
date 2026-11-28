package net.one97.paytm.passbook.consolidatedtags.domain.usecase;

import Ac.HicDZW;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public final JQAVH eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.consolidatedtags.domain.usecase.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1740MY3jR extends ContinuationImpl {
        long J$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C1740MY3jR(Continuation<? super C1740MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eszJ2B0a(0L, false, this);
        }
    }

    public MY3jR(JQAVH metadataUseCase) {
        Intrinsics.checkNotNullParameter(metadataUseCase, "metadataUseCase");
        this.eszJ2B0a = metadataUseCase;
    }

    public static /* synthetic */ Object aXYSYCVY(MY3jR mY3jR, long j10, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return mY3jR.eszJ2B0a(j10, z10, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d7 A[Catch: Exception -> 0x0035, TryCatch #0 {Exception -> 0x0035, blocks: (B:12:0x0031, B:23:0x0064, B:25:0x0068, B:36:0x0088, B:37:0x009b, B:39:0x00a7, B:41:0x00ba, B:43:0x00c2, B:46:0x00df, B:48:0x0101, B:51:0x011d, B:58:0x0138, B:50:0x0116, B:45:0x00d7, B:35:0x0084, B:19:0x0043), top: B:63:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object eszJ2B0a(long j10, boolean z10, Continuation continuation) {
        C1740MY3jR c1740MY3jR;
        List list;
        long j11;
        boolean z11;
        String strValueOf;
        if (continuation instanceof C1740MY3jR) {
            c1740MY3jR = (C1740MY3jR) continuation;
            int i10 = c1740MY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1740MY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                c1740MY3jR = new C1740MY3jR(continuation);
            }
        } else {
            c1740MY3jR = new C1740MY3jR(continuation);
        }
        Object obj = c1740MY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1740MY3jR.label;
        int i12 = 1;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                net.one97.paytm.passbook.metadata.RFQ3AA8 rfq3aa8 = net.one97.paytm.passbook.metadata.RFQ3AA8.eszJ2B0a;
                JQAVH jqavh = this.eszJ2B0a;
                c1740MY3jR.L$0 = arrayList;
                c1740MY3jR.J$0 = j10;
                c1740MY3jR.Z$0 = z10;
                c1740MY3jR.label = 1;
                Object objMTWLV = rfq3aa8.mTWLV(jqavh, c1740MY3jR);
                if (objMTWLV == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = arrayList;
                obj = objMTWLV;
                j11 = j10;
                z11 = z10;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z11 = c1740MY3jR.Z$0;
                j11 = c1740MY3jR.J$0;
                list = (List) c1740MY3jR.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Long l10 = (Long) obj;
            if (l10 != null) {
                long jLongValue = l10.longValue();
                if (jLongValue > 0 && (j11 == -1 || jLongValue <= j11 || z11)) {
                    long jMin = j11 == -1 ? jLongValue : Math.min(j11, jLongValue);
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(BgOcqi.eszJ2B0a.eszJ2B0a());
                    Calendar calendarPGHyP = RNKsLmd.eszJ2B0a.pGHyP(jMin);
                    while (calendar.getTimeInMillis() >= calendarPGHyP.getTimeInMillis()) {
                        String strValueOf2 = String.valueOf(calendar.get(i12));
                        int i13 = calendar.get(2);
                        if (list.isEmpty()) {
                            list.add(new p020ah.AAnYcst.C0273AAnYcst(strValueOf2));
                        } else if (CollectionsKt.last(list) instanceof ah.AAnYcst.MY3jR) {
                            Object objLast = CollectionsKt.last((List<? extends Object>) list);
                            Intrinsics.checkNotNull(objLast, "null cannot be cast to non-null type net.one97.paytm.passbook.common.model.MonthYearItem.Month");
                            if (!Intrinsics.areEqual(((ah.AAnYcst.MY3jR) objLast).osx7Pl0E(), strValueOf2)) {
                                list.add(new p020ah.AAnYcst.C0273AAnYcst(strValueOf2));
                            }
                        }
                        Pair pairAsrpyB = RNKsLmd.eszJ2B0a.asrpyB(calendar.getTimeInMillis());
                        long jLongValue2 = ((Number) pairAsrpyB.component1()).longValue();
                        long jLongValue3 = ((Number) pairAsrpyB.component2()).longValue();
                        if (i13 < 9) {
                            strValueOf = "0" + (i13 + 1);
                        } else {
                            strValueOf = String.valueOf(i13 + 1);
                        }
                        list.add(new ah.AAnYcst.MY3jR(net.one97.paytm.passbook.utility.JQAVH.rtsRj.cD2sVQK(calendar.getTimeInMillis(), "MMM"), strValueOf, strValueOf2, jLongValue2, jLongValue3, j11 == -1 || jLongValue2 >= jLongValue));
                        calendar.add(2, -1);
                        i12 = 1;
                    }
                }
            }
            return list;
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            return CollectionsKt.emptyList();
        }
    }
}
