package net.one97.paytm.passbook.ptl.domain;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.common.entity.passbook.PTLTxnIndicator;
import net.one97.paytm.common.entity.passbook.PTLUthQueryBuilder;
import net.one97.paytm.common.entity.passbook.PTLUthQueryResultState;
import net.one97.paytm.common.entity.passbook.PassbookAccountType;
import net.one97.paytm.common.entity.passbook.model.PTLUthTransactionItem;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;
import net.one97.paytm.passbook.caching.db.uthListing.ROakya;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.RNKsLmd;
import p289jd.UTHInstrument;
import p289jd.VI3TfJlk;
import p627uh.UthInstrumentItemConvertorUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class PTLQueryHandler {
    public static final PTLQueryHandler eszJ2B0a = new PTLQueryHandler();
    public static final int aXYSYCVY = GTMLoader.eszJ2B0a.jNLC3lHE();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PTLQueryHandler.this.dUI84(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ PTLUthQueryBuilder $query;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(PTLUthQueryBuilder pTLUthQueryBuilder, CJRCommonNetworkCall.VerticalId verticalId, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$query = pTLUthQueryBuilder;
            this.$verticalId = verticalId;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$query, this.$verticalId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PTLQueryHandler.eszJ2B0a.uTIfLNK0(this.$query, this.$verticalId, "Query search flow started");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p715xh.AAnYcst.values().length];
            try {
                iArr[p715xh.AAnYcst.WITHOUT_INSTRUMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p715xh.AAnYcst.WITH_INSTRUMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function3 {
        final /* synthetic */ PTLUthQueryBuilder $query;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(PTLUthQueryBuilder pTLUthQueryBuilder, CJRCommonNetworkCall.VerticalId verticalId, Continuation<? super N1vNRFSd> continuation) {
            super(3, continuation);
            this.$query = pTLUthQueryBuilder;
            this.$verticalId = verticalId;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PTLQueryHandler.eszJ2B0a.uTIfLNK0(this.$query, this.$verticalId, "Unsubscribed | Flow");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            return new N1vNRFSd(this.$query, this.$verticalId, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ PTLUthQueryBuilder $query;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(PTLUthQueryBuilder pTLUthQueryBuilder, CJRCommonNetworkCall.VerticalId verticalId, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$query = pTLUthQueryBuilder;
            this.$verticalId = verticalId;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$query, this.$verticalId, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x006e, code lost:
        
            if (r1.emit(r3, r12) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r13)
                r11 = r12
                goto L71
            L13:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L1b:
                java.lang.Object r1 = r12.L$0
                kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                kotlin.ResultKt.throwOnFailure(r13)
                r11 = r12
                goto L5e
            L24:
                kotlin.ResultKt.throwOnFailure(r13)
                java.lang.Object r13 = r12.L$0
                r1 = r13
                kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                net.one97.paytm.passbook.ptl.domain.PTLQueryHandler r4 = net.one97.paytm.passbook.ptl.domain.PTLQueryHandler.eszJ2B0a
                net.one97.paytm.common.entity.passbook.PTLUthQueryBuilder r13 = r12.$query
                jd.VI3TfJlk r5 = r13.getUthInstrumentType()
                net.one97.paytm.common.entity.passbook.PTLUthQueryBuilder r13 = r12.$query
                java.lang.Integer r6 = r13.getLimit()
                net.one97.paytm.common.entity.passbook.PTLUthQueryBuilder r13 = r12.$query
                java.lang.Long r7 = r13.getFromTimestamp()
                net.one97.paytm.common.entity.passbook.PTLUthQueryBuilder r13 = r12.$query
                net.one97.paytm.common.entity.passbook.PTLTxnIndicator r8 = r13.getTxnIndicator()
                net.one97.paytm.common.entity.passbook.PTLUthQueryBuilder r13 = r12.$query
                java.util.List r9 = r13.getTxnTypeList()
                com.paytm.network.CJRCommonNetworkCall$VerticalId r13 = r12.$verticalId
                java.lang.String r10 = r13.name()
                r12.L$0 = r1
                r12.label = r3
                r11 = r12
                java.lang.Object r13 = net.one97.paytm.passbook.ptl.domain.PTLQueryHandler.eszJ2B0a(r4, r5, r6, r7, r8, r9, r10, r11)
                if (r13 != r0) goto L5e
                goto L70
            L5e:
                java.util.List r13 = (java.util.List) r13
                net.one97.paytm.common.entity.passbook.PTLUthQueryResultState$Success r3 = new net.one97.paytm.common.entity.passbook.PTLUthQueryResultState$Success
                r3.<init>(r13)
                r13 = 0
                r11.L$0 = r13
                r11.label = r2
                java.lang.Object r13 = r1.emit(r3, r12)
                if (r13 != r0) goto L71
            L70:
                return r0
            L71:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.ptl.domain.PTLQueryHandler.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function3 {
        final /* synthetic */ PTLUthQueryBuilder $query;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(PTLUthQueryBuilder pTLUthQueryBuilder, CJRCommonNetworkCall.VerticalId verticalId, Continuation<? super XbU7b> continuation) {
            super(3, continuation);
            this.$query = pTLUthQueryBuilder;
            this.$verticalId = verticalId;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JQAVH jqavh = (JQAVH) this.L$0;
                Throwable th2 = (Throwable) this.L$1;
                PTLQueryHandler.eszJ2B0a.uTIfLNK0(this.$query, this.$verticalId, "Something went wrong while querying " + th2.getMessage());
                PTLUthQueryResultState.Failure failure = new PTLUthQueryResultState.Failure(th2);
                this.L$0 = null;
                this.label = 1;
                if (jqavh.emit(failure, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            XbU7b xbU7b = new XbU7b(this.$query, this.$verticalId, continuation);
            xbU7b.L$0 = jqavh;
            xbU7b.L$1 = th2;
            return xbU7b.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object dUI84(VI3TfJlk vI3TfJlk, Integer num, Long l10, PTLTxnIndicator pTLTxnIndicator, List list, String str, Continuation continuation) {
        AAnYcst aAnYcst;
        List list2;
        PTLQueryHandler pTLQueryHandler;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        AAnYcst aAnYcst2 = aAnYcst;
        Object objRtsRj = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objRtsRj);
            String txnIndicator = pTLTxnIndicator.getTxnIndicator();
            int i12 = MY3jR.eszJ2B0a[ivfTYNl(vI3TfJlk).ordinal()];
            list2 = null;
            if (i12 == 1) {
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcstQ1ORKN = q1ORKN();
                if (aAnYcstQ1ORKN != null) {
                    int iIntValue = num != null ? num.intValue() : aXYSYCVY;
                    aAnYcst2.L$0 = this;
                    aAnYcst2.L$1 = vI3TfJlk;
                    aAnYcst2.label = 1;
                    objRtsRj = aAnYcstQ1ORKN.rtsRj(iIntValue, l10, txnIndicator, list, aAnYcst2);
                    if (objRtsRj != coroutine_suspended) {
                        pTLQueryHandler = this;
                        list2 = (List) objRtsRj;
                    }
                    return coroutine_suspended;
                }
                pTLQueryHandler = this;
            } else {
                if (i12 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                if (vI3TfJlk != null) {
                    PTLQueryHandler pTLQueryHandler2 = eszJ2B0a;
                    aAnYcst2.L$0 = this;
                    aAnYcst2.L$1 = vI3TfJlk;
                    aAnYcst2.label = 2;
                    objRtsRj = pTLQueryHandler2.zDWsfFRp(vI3TfJlk, num, l10, txnIndicator, list, aAnYcst2);
                    if (objRtsRj != coroutine_suspended) {
                        pTLQueryHandler = this;
                        list2 = (List) objRtsRj;
                    }
                    return coroutine_suspended;
                }
                pTLQueryHandler = this;
            }
        } else if (i11 == 1) {
            vI3TfJlk = (VI3TfJlk) aAnYcst2.L$1;
            pTLQueryHandler = (PTLQueryHandler) aAnYcst2.L$0;
            ResultKt.throwOnFailure(objRtsRj);
            list2 = (List) objRtsRj;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vI3TfJlk = (VI3TfJlk) aAnYcst2.L$1;
            pTLQueryHandler = (PTLQueryHandler) aAnYcst2.L$0;
            ResultKt.throwOnFailure(objRtsRj);
            list2 = (List) objRtsRj;
        }
        return pTLQueryHandler.osx7Pl0E(list2, vI3TfJlk);
    }

    public final Object eLbhX59K(int i10, Integer num, Integer num2, Long l10, String str, List list, Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcstQ1ORKN = q1ORKN();
        if (aAnYcstQ1ORKN == null) {
            return null;
        }
        Object objJAM6dcNA = aAnYcstQ1ORKN.jAM6dcNA(num2 != null ? num2.intValue() : aXYSYCVY, i10, num, l10, str, list, continuation);
        return objJAM6dcNA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJAM6dcNA : (List) objJAM6dcNA;
    }

    public final p715xh.AAnYcst ivfTYNl(VI3TfJlk vI3TfJlk) {
        return vI3TfJlk == null ? p715xh.AAnYcst.WITHOUT_INSTRUMENT : p715xh.AAnYcst.WITH_INSTRUMENT;
    }

    public final Object oZ7qYn(int i10, Integer num, String str, Integer num2, Long l10, String str2, List list, Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcstQ1ORKN = q1ORKN();
        if (aAnYcstQ1ORKN == null) {
            return null;
        }
        Object objRJCQt16 = net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.rJCQt16(aAnYcstQ1ORKN, num2 != null ? num2.intValue() : aXYSYCVY, i10, num, str, l10, str2, null, list, continuation, 64, null);
        return objRJCQt16 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRJCQt16 : (List) objRJCQt16;
    }

    public final List osx7Pl0E(List list, VI3TfJlk vI3TfJlk) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ROakya rOakya = (ROakya) it2.next();
                List listZPJpxWz = eszJ2B0a.zPJpxWz(rOakya.fIz14cTt(), rOakya.jdF33N(), vI3TfJlk);
                if (listZPJpxWz != null) {
                    Long lValueOf = Long.valueOf(rOakya.d3penA());
                    Double dEszJ2B0a = rOakya.eszJ2B0a();
                    arrayList.add(new PTLUthTransactionItem(listZPJpxWz, lValueOf, String.valueOf(dEszJ2B0a != null ? dEszJ2B0a.doubleValue() : 0.0d), String.valueOf(rOakya.myMyVU()), rOakya.jdF33N(), String.valueOf(rOakya.gA0EO()), rOakya.fk0tr(), rOakya.aNB31q()));
                }
            }
        }
        return arrayList;
    }

    public final net.one97.paytm.passbook.caching.db.uthListing.AAnYcst q1ORKN() {
        return net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.aXYSYCVY.eszJ2B0a(PassbookCacheDB.INSTANCE.eLbhX59K(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()));
    }

    public final VI3TfJlk qLLw0g(Integer num, Integer num2, String str, String str2) {
        PassbookAccountType passbookAccountType;
        if (num == null || num.intValue() != 3) {
            if (num != null && num.intValue() == 5) {
                return VI3TfJlk.MY3jR.eszJ2B0a;
            }
            return null;
        }
        if (num2 != null && num2.intValue() == 10) {
            return VI3TfJlk.N1vNRFSd.eszJ2B0a;
        }
        if (num2 != null && num2.intValue() == 12) {
            if (str == null) {
                str = "";
            }
            return new VI3TfJlk.LNd998w(str);
        }
        if (str2 == null || (passbookAccountType = PassbookAccountType.INSTANCE.getPassbookAccountType(str2)) == null) {
            return null;
        }
        return new VI3TfJlk.AAnYcst("", "", passbookAccountType);
    }

    public final Object rjljd6i(int i10, Integer num, String str, String str2, Integer num2, Long l10, String str3, String str4, List list, Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcstQ1ORKN = q1ORKN();
        if (aAnYcstQ1ORKN == null) {
            return null;
        }
        int iIntValue = num2 != null ? num2.intValue() : aXYSYCVY;
        Object objMTWLV = aAnYcstQ1ORKN.mTWLV(iIntValue, i10, num, StringsKt.takeLast(str2, 4) + "_" + str, l10, str3, str4, list, continuation);
        return objMTWLV == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMTWLV : (List) objMTWLV;
    }

    public final void uTIfLNK0(PTLUthQueryBuilder pTLUthQueryBuilder, CJRCommonNetworkCall.VerticalId verticalId, String str) {
        try {
            RNKsLmd.eszJ2B0a.zgyCN88q().toJson(pTLUthQueryBuilder);
        } catch (Exception unused) {
        }
        VI3TfJlk uthInstrumentType = pTLUthQueryBuilder.getUthInstrumentType();
        if (uthInstrumentType != null) {
            uthInstrumentType.eszJ2B0a();
        }
        VI3TfJlk uthInstrumentType2 = pTLUthQueryBuilder.getUthInstrumentType();
        if (uthInstrumentType2 != null) {
            uthInstrumentType2.aXYSYCVY();
        }
        Objects.toString(verticalId);
    }

    public final HicDZW uYRSwDm(CJRCommonNetworkCall.VerticalId verticalId, PTLUthQueryBuilder query) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(query, "query");
        return Lx1jI.dUI84(Lx1jI.sgXstV(Lx1jI.m7KrVcu(Lx1jI.hOK23P5(Lx1jI.rJCQt16(Lx1jI.egsKh(new RFQ3AA8(query, verticalId, null))), new LNd998w(query, verticalId, null)), new N1vNRFSd(query, verticalId, null)), p467p7.AAnYcst.eszJ2B0a.eszJ2B0a()), new XbU7b(query, verticalId, null));
    }

    public final Object zDWsfFRp(VI3TfJlk vI3TfJlk, Integer num, Long l10, String str, List list, Continuation continuation) {
        if (vI3TfJlk instanceof VI3TfJlk.AAnYcst) {
            VI3TfJlk.AAnYcst aAnYcst = (VI3TfJlk.AAnYcst) vI3TfJlk;
            return rjljd6i(aAnYcst.eszJ2B0a(), aAnYcst.aXYSYCVY(), aAnYcst.zDWsfFRp(), aAnYcst.eLbhX59K(), num, l10, str, aAnYcst.ivfTYNl().getAccountName(), list, continuation);
        }
        if (!(vI3TfJlk instanceof VI3TfJlk.LNd998w)) {
            return eLbhX59K(vI3TfJlk.eszJ2B0a(), vI3TfJlk.aXYSYCVY(), num, l10, str, list, continuation);
        }
        VI3TfJlk.LNd998w lNd998w = (VI3TfJlk.LNd998w) vI3TfJlk;
        return oZ7qYn(lNd998w.eszJ2B0a(), lNd998w.aXYSYCVY(), lNd998w.eLbhX59K(), num, l10, str, list, continuation);
    }

    public final List zPJpxWz(String str, String str2, VI3TfJlk vI3TfJlk) {
        ArrayList arrayList = new ArrayList();
        try {
            List<UthInstrumentItemConvertorUtility> list = (List) new Gson().fromJson(str, new TypeToken<List<? extends UthInstrumentItemConvertorUtility>>() { // from class: net.one97.paytm.passbook.ptl.domain.PTLQueryHandler$getUthInstrumentItem$uthInstrumentEntityList$listType$1
            }.getType());
            if (list != null) {
                for (UthInstrumentItemConvertorUtility uthInstrumentItemConvertorUtility : list) {
                    VI3TfJlk vI3TfJlkQLLw0g = eszJ2B0a.qLLw0g(uthInstrumentItemConvertorUtility.getInstrumentType(), uthInstrumentItemConvertorUtility.getSubInstrumentType(), uthInstrumentItemConvertorUtility.getIdentifier(), uthInstrumentItemConvertorUtility.getAccountType());
                    if (vI3TfJlkQLLw0g != null) {
                        arrayList.add(new UTHInstrument(null, uthInstrumentItemConvertorUtility.getErrorCode(), vI3TfJlkQLLw0g, 1, null));
                    }
                }
            }
            return arrayList;
        } catch (Exception e10) {
            p715xh.MY3jR.eszJ2B0a.eszJ2B0a(e10.getMessage(), str2, vI3TfJlk);
            return null;
        }
    }
}
