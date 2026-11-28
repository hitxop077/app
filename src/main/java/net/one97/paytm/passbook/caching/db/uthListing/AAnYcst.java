package net.one97.paytm.passbook.caching.db.uthListing;

import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.beans.uth.MonthlyHeaderSpendTotals;
import net.one97.paytm.passbook.beans.uth.TotalExpenses;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;
import net.one97.paytm.passbook.uthlisting.utility.UthFilterIdentifierOfflineMapper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public static volatile AAnYcst zDWsfFRp;
    public PassbookCacheDB eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.caching.db.uthListing.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C1732AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C1732AAnYcst(Continuation<? super C1732AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eLbhX59K(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class AXWzg4r extends SuspendLambda implements Function1 {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AXWzg4r(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super AXWzg4r> continuation) {
            super(1, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AXWzg4r(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super Unit>, Object> function1 = this.$block;
                this.label = 1;
                if (function1.invoke(this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AXWzg4r) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class Bv3FS extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.fk0tr(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class GU39Hcg extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eImdmIyv(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class Gyx10a extends SuspendLambda implements Function1 {
        final /* synthetic */ List<UthInstrumentEntity> $uthInstrumentEntityList;
        final /* synthetic */ List<ROakya> $uthListingEntity;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(List<ROakya> list, List<UthInstrumentEntity> list2, Continuation<? super Gyx10a> continuation) {
            super(1, continuation);
            this.$uthListingEntity = list;
            this.$uthInstrumentEntityList = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AAnYcst.this.new Gyx10a(this.$uthListingEntity, this.$uthInstrumentEntityList, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list;
            List<UthInstrumentEntity> list2;
            PassbookCacheDB passbookCacheDBQ1ORKN;
            net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
            net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            List list3 = null;
            try {
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        PassbookCacheDB passbookCacheDBQ1ORKN2 = AAnYcst.this.q1ORKN();
                        if (passbookCacheDBQ1ORKN2 == null || (rfq3aa8BsO5Vo2 = passbookCacheDBQ1ORKN2.bsO5Vo()) == null) {
                            list2 = this.$uthInstrumentEntityList;
                            if (list2 != null || (passbookCacheDBQ1ORKN = AAnYcst.this.q1ORKN()) == null || (rfq3aa8BsO5Vo = passbookCacheDBQ1ORKN.bsO5Vo()) == null) {
                                return list3;
                            }
                            this.L$0 = list3;
                            this.label = 2;
                            obj = rfq3aa8BsO5Vo.gA0EO(list2, this);
                            if (obj != coroutine_suspended) {
                                list = list3;
                                return list;
                            }
                        } else {
                            List<ROakya> list4 = this.$uthListingEntity;
                            this.label = 1;
                            obj = rfq3aa8BsO5Vo2.zlPyDfl(list4, this);
                            if (obj == coroutine_suspended) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list = (List) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (Exception e10) {
                            e = e10;
                            e.getMessage();
                        }
                        return list;
                    }
                    ResultKt.throwOnFailure(obj);
                    list2 = this.$uthInstrumentEntityList;
                    return list2 != null ? list3 : list3;
                } catch (Exception e11) {
                    e = e11;
                    list = list3;
                    e.getMessage();
                }
                list3 = (List) obj;
            } catch (Exception e12) {
                e12.getMessage();
            }
            return list;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super List<Long>> continuation) {
            return ((Gyx10a) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class HicDZW extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eTQUrp(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class JQAVH extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.nyeBEo(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class JmXmcSi extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public JmXmcSi(Continuation<? super JmXmcSi> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.m7KrVcu(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class LNd998w extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.uTIfLNK0(0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class Lx1jI extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.gA0EO(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(PassbookCacheDB passbookCacheDB) {
            if (AAnYcst.zDWsfFRp == null) {
                synchronized (Reflection.getOrCreateKotlinClass(AAnYcst.class)) {
                    try {
                        if (AAnYcst.zDWsfFRp == null) {
                            AAnYcst.zDWsfFRp = new AAnYcst(passbookCacheDB);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            Objects.toString(AAnYcst.zDWsfFRp);
            return AAnYcst.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class N1vNRFSd extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.yxejkub(null, false, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class NUIvmoc extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public NUIvmoc(Continuation<? super NUIvmoc> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.ydGaB1bU(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class O5Z56VT6 extends SuspendLambda implements Function1 {
        final /* synthetic */ List<UthInstrumentEntity> $uthInstrumentEntity;
        final /* synthetic */ ROakya $uthListingEntity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(ROakya rOakya, List<UthInstrumentEntity> list, Continuation<? super O5Z56VT6> continuation) {
            super(1, continuation);
            this.$uthListingEntity = rOakya;
            this.$uthInstrumentEntity = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AAnYcst.this.new O5Z56VT6(this.$uthListingEntity, this.$uthInstrumentEntity, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
        
            if (r5 == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0055, code lost:
        
            if (r5 == r0) goto L26;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L58
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L3a
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst r5 = net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.this
                net.one97.paytm.passbook.caching.db.PassbookCacheDB r5 = r5.q1ORKN()
                if (r5 == 0) goto L3c
                net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 r5 = r5.bsO5Vo()
                if (r5 == 0) goto L3c
                net.one97.paytm.passbook.caching.db.uthListing.ROakya r1 = r4.$uthListingEntity
                r4.label = r3
                java.lang.Object r5 = r5.rrOpSI(r1, r4)
                if (r5 != r0) goto L3a
                goto L57
            L3a:
                java.lang.Long r5 = (java.lang.Long) r5
            L3c:
                java.util.List<net.one97.paytm.passbook.caching.db.uthListing.MY3jR> r5 = r4.$uthInstrumentEntity
                r1 = 0
                if (r5 == 0) goto L5b
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst r3 = net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.this
                net.one97.paytm.passbook.caching.db.PassbookCacheDB r3 = r3.q1ORKN()
                if (r3 == 0) goto L5b
                net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 r3 = r3.bsO5Vo()
                if (r3 == 0) goto L5b
                r4.label = r2
                java.lang.Object r5 = r3.gA0EO(r5, r4)
                if (r5 != r0) goto L58
            L57:
                return r0
            L58:
                java.util.List r5 = (java.util.List) r5
                return r5
            L5b:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.O5Z56VT6.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super List<Long>> continuation) {
            return ((O5Z56VT6) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.osx7Pl0E(0, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class SFMiYa extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public SFMiYa(Continuation<? super SFMiYa> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.ceTXybVl(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class U080F extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public U080F(Continuation<? super U080F> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.d3penA(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class VI3TfJlk extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public VI3TfJlk(Continuation<? super VI3TfJlk> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.f4bPf(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class VVpVRy extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.z3luKc(0L, 0L, null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class W7Cnq5 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.c1pvtY(0L, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class XbU7b extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.n84TFkA9(this);
        }
    }

    public AAnYcst(PassbookCacheDB passbookCacheDB) {
        this.eszJ2B0a = passbookCacheDB;
    }

    public static /* synthetic */ Object rJCQt16(AAnYcst aAnYcst, int i10, int i11, Integer num, String str, Long l10, String str2, String str3, List list, Continuation continuation, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            l10 = null;
        }
        if ((i12 & 64) != 0) {
            str3 = null;
        }
        if ((i12 & 128) != 0) {
            list = CollectionsKt.emptyList();
        }
        return aAnYcst.mTWLV(i10, i11, num, str, l10, str2, str3, list, continuation);
    }

    public final Object aNB31q(List list, Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return null;
        }
        return rfq3aa8BsO5Vo.q1ORKN(list, continuation);
    }

    public final Object bsO5Vo(Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return null;
        }
        return rfq3aa8BsO5Vo.eLbhX59K(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c1pvtY(long j10, long j11, String str, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        W7Cnq5 w7Cnq6 = w7Cnq5;
        Object objZPJpxWz = w7Cnq6.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq6.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objZPJpxWz);
                PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
                if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                    return null;
                }
                w7Cnq6.label = 1;
                objZPJpxWz = rfq3aa8BsO5Vo.zPJpxWz(j10, j11, str, w7Cnq6);
                if (objZPJpxWz == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objZPJpxWz);
            }
            return (MonthlyHeaderSpendTotals) objZPJpxWz;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object ceTXybVl(long j10, long j11, Continuation continuation) {
        SFMiYa sFMiYa;
        int iIntValue;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        if (continuation instanceof SFMiYa) {
            sFMiYa = (SFMiYa) continuation;
            int i10 = sFMiYa.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sFMiYa.label = i10 - Integer.MIN_VALUE;
            } else {
                sFMiYa = new SFMiYa(continuation);
            }
        } else {
            sFMiYa = new SFMiYa(continuation);
        }
        SFMiYa sFMiYa2 = sFMiYa;
        Object objBaBvqf = sFMiYa2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = sFMiYa2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objBaBvqf);
            PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
            if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                iIntValue = 0;
            } else {
                sFMiYa2.label = 1;
                objBaBvqf = rfq3aa8BsO5Vo.baBvqf(j10, j11, sFMiYa2);
                if (objBaBvqf == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxInt(iIntValue);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objBaBvqf);
        iIntValue = ((Number) objBaBvqf).intValue();
        return Boxing.boxInt(iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d3penA(long j10, long j11, Continuation continuation) {
        U080F u080f;
        int iIntValue;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        if (continuation instanceof U080F) {
            u080f = (U080F) continuation;
            int i10 = u080f.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                u080f.label = i10 - Integer.MIN_VALUE;
            } else {
                u080f = new U080F(continuation);
            }
        } else {
            u080f = new U080F(continuation);
        }
        U080F u080f2 = u080f;
        Object objETQUrp = u080f2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = u080f2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objETQUrp);
            PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
            if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                iIntValue = 0;
            } else {
                u080f2.label = 1;
                objETQUrp = rfq3aa8BsO5Vo.eTQUrp(j10, j11, u080f2);
                if (objETQUrp == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxInt(iIntValue);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objETQUrp);
        iIntValue = ((Number) objETQUrp).intValue();
        return Boxing.boxInt(iIntValue);
    }

    public final Object dUI84(Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return Unit.INSTANCE;
        }
        Object objOsx7Pl0E = rfq3aa8BsO5Vo.osx7Pl0E(continuation);
        return objOsx7Pl0E == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOsx7Pl0E : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eImdmIyv(Continuation continuation) {
        GU39Hcg gU39Hcg;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        if (continuation instanceof GU39Hcg) {
            gU39Hcg = (GU39Hcg) continuation;
            int i10 = gU39Hcg.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gU39Hcg.label = i10 - Integer.MIN_VALUE;
            } else {
                gU39Hcg = new GU39Hcg(continuation);
            }
        } else {
            gU39Hcg = new GU39Hcg(continuation);
        }
        Object objANB31q = gU39Hcg.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objANB31q);
            PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
            if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                return "";
            }
            gU39Hcg.label = 1;
            objANB31q = rfq3aa8BsO5Vo.aNB31q(gU39Hcg);
            if (objANB31q == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objANB31q);
        }
        String str = (String) objANB31q;
        return str != null ? str : "";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(Continuation continuation) {
        C1732AAnYcst c1732AAnYcst;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        if (continuation instanceof C1732AAnYcst) {
            c1732AAnYcst = (C1732AAnYcst) continuation;
            int i10 = c1732AAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1732AAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                c1732AAnYcst = new C1732AAnYcst(continuation);
            }
        } else {
            c1732AAnYcst = new C1732AAnYcst(continuation);
        }
        Object objJNLC3lHE = c1732AAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1732AAnYcst.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objJNLC3lHE);
                PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
                if (passbookCacheDB != null && (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) != null) {
                    c1732AAnYcst.label = 1;
                    objJNLC3lHE = rfq3aa8BsO5Vo.jNLC3lHE(c1732AAnYcst);
                    if (objJNLC3lHE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJNLC3lHE);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eTQUrp(Continuation continuation) {
        HicDZW hicDZW;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        long jLongValue;
        if (continuation instanceof HicDZW) {
            hicDZW = (HicDZW) continuation;
            int i10 = hicDZW.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hicDZW.label = i10 - Integer.MIN_VALUE;
            } else {
                hicDZW = new HicDZW(continuation);
            }
        } else {
            hicDZW = new HicDZW(continuation);
        }
        Object objIvfTYNl = hicDZW.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = hicDZW.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objIvfTYNl);
            PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
            if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                jLongValue = 0;
            } else {
                hicDZW.label = 1;
                objIvfTYNl = rfq3aa8BsO5Vo.ivfTYNl(hicDZW);
                if (objIvfTYNl == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxLong(jLongValue);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objIvfTYNl);
        Long l10 = (Long) objIvfTYNl;
        if (l10 != null) {
            jLongValue = l10.longValue();
        } else {
            jLongValue = 0;
        }
        return Boxing.boxLong(jLongValue);
    }

    public final Object egsKh(Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return null;
        }
        return rfq3aa8BsO5Vo.wZvYQ(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f4bPf(Continuation continuation) {
        VI3TfJlk vI3TfJlk;
        int iIntValue;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        if (continuation instanceof VI3TfJlk) {
            vI3TfJlk = (VI3TfJlk) continuation;
            int i10 = vI3TfJlk.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vI3TfJlk.label = i10 - Integer.MIN_VALUE;
            } else {
                vI3TfJlk = new VI3TfJlk(continuation);
            }
        } else {
            vI3TfJlk = new VI3TfJlk(continuation);
        }
        Object objEszJ2B0a = vI3TfJlk.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vI3TfJlk.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
            if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                iIntValue = 0;
            } else {
                vI3TfJlk.label = 1;
                objEszJ2B0a = rfq3aa8BsO5Vo.eszJ2B0a(vI3TfJlk);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxInt(iIntValue);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objEszJ2B0a);
        iIntValue = ((Number) objEszJ2B0a).intValue();
        return Boxing.boxInt(iIntValue);
    }

    public final Object fIz14cTt(Function1 function1, Continuation continuation) {
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null) {
            return Unit.INSTANCE;
        }
        Object objIvfTYNl = androidx.room.AfGFIA.ivfTYNl(passbookCacheDB, new AXWzg4r(function1, null), continuation);
        return objIvfTYNl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIvfTYNl : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object fk0tr(long j10, long j11, Continuation continuation) {
        Bv3FS bv3FS;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        if (continuation instanceof Bv3FS) {
            bv3FS = (Bv3FS) continuation;
            int i10 = bv3FS.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bv3FS.label = i10 - Integer.MIN_VALUE;
            } else {
                bv3FS = new Bv3FS(continuation);
            }
        } else {
            bv3FS = new Bv3FS(continuation);
        }
        Bv3FS bv3FS2 = bv3FS;
        Object objAXYSYCVY = bv3FS2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = bv3FS2.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objAXYSYCVY);
                PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
                if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                    return null;
                }
                bv3FS2.label = 1;
                objAXYSYCVY = rfq3aa8BsO5Vo.aXYSYCVY(j10, j11, bv3FS2);
                if (objAXYSYCVY == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAXYSYCVY);
            }
            return (TotalExpenses) objAXYSYCVY;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0054 A[Catch: Exception -> 0x002b, TRY_LEAVE, TryCatch #0 {Exception -> 0x002b, blocks: (B:12:0x0027, B:26:0x004e, B:29:0x0054, B:19:0x0039, B:21:0x003d, B:23:0x0043), top: B:34:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object gA0EO(long j10, long j11, Continuation continuation) {
        Lx1jI lx1jI;
        List list;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        if (continuation instanceof Lx1jI) {
            lx1jI = (Lx1jI) continuation;
            int i10 = lx1jI.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lx1jI.label = i10 - Integer.MIN_VALUE;
            } else {
                lx1jI = new Lx1jI(continuation);
            }
        } else {
            lx1jI = new Lx1jI(continuation);
        }
        Lx1jI lx1jI2 = lx1jI;
        Object objDUI84 = lx1jI2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lx1jI2.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objDUI84);
                PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
                if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                    list = null;
                } else {
                    lx1jI2.label = 1;
                    objDUI84 = rfq3aa8BsO5Vo.dUI84(j10, j11, lx1jI2);
                    if (objDUI84 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (list == null) {
                    return CollectionsKt.emptyList();
                }
                return list;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
            list = (List) objDUI84;
            if (list == null) {
                return CollectionsKt.emptyList();
            }
            return list;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return CollectionsKt.emptyList();
        }
    }

    public final Object ivfTYNl(ROakya rOakya, Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return Unit.INSTANCE;
        }
        Object objRJCQt16 = rfq3aa8BsO5Vo.rJCQt16(rOakya, continuation);
        return objRJCQt16 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRJCQt16 : Unit.INSTANCE;
    }

    public final Object jAM6dcNA(int i10, int i11, Integer num, Long l10, String str, List list, Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return CollectionsKt.emptyList();
        }
        List list2 = !list.isEmpty() ? list : null;
        if (list2 == null) {
            if (str != null) {
                return l10 != null ? rfq3aa8BsO5Vo.bzHsCEa(i10, i11, l10.longValue(), num, StringsKt.toIntOrNull(str), continuation) : rfq3aa8BsO5Vo.rtsRj(i10, i11, num, StringsKt.toIntOrNull(str), continuation);
            }
            return l10 != null ? rfq3aa8BsO5Vo.gbFHS2(i10, i11, l10.longValue(), num, continuation) : rfq3aa8BsO5Vo.pXVfQS(i10, i11, num, continuation);
        }
        Integer intOrNull = str != null ? StringsKt.toIntOrNull(str) : null;
        if (str != null && l10 != null) {
            Object objJdF33N = rfq3aa8BsO5Vo.jdF33N(i10, i11, l10.longValue(), num, intOrNull, list2, continuation);
            return objJdF33N == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJdF33N : (List) objJdF33N;
        }
        if (str != null) {
            Object objM7KrVcu = rfq3aa8BsO5Vo.m7KrVcu(i10, i11, num, intOrNull, list2, continuation);
            return objM7KrVcu == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM7KrVcu : (List) objM7KrVcu;
        }
        if (l10 != null) {
            Object objF4bPf = rfq3aa8BsO5Vo.f4bPf(i10, i11, l10.longValue(), num, list2, continuation);
            return objF4bPf == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objF4bPf : (List) objF4bPf;
        }
        Object objUYRSwDm = rfq3aa8BsO5Vo.uYRSwDm(i10, i11, num, list2, continuation);
        return objUYRSwDm == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUYRSwDm : (List) objUYRSwDm;
    }

    public final Object jdF33N(String str, Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return null;
        }
        return rfq3aa8BsO5Vo.kOOHmYh(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object m7KrVcu(String str, String str2, String str3, String str4, Continuation continuation) {
        JmXmcSi jmXmcSi;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        if (continuation instanceof JmXmcSi) {
            jmXmcSi = (JmXmcSi) continuation;
            int i10 = jmXmcSi.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jmXmcSi.label = i10 - Integer.MIN_VALUE;
            } else {
                jmXmcSi = new JmXmcSi(continuation);
            }
        } else {
            jmXmcSi = new JmXmcSi(continuation);
        }
        JmXmcSi jmXmcSi2 = jmXmcSi;
        Object objMTWLV = jmXmcSi2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = jmXmcSi2.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objMTWLV);
                PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
                if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                    return null;
                }
                jmXmcSi2.L$0 = str;
                jmXmcSi2.label = 1;
                objMTWLV = rfq3aa8BsO5Vo.mTWLV(str, str2, str3, str4, jmXmcSi2);
                if (objMTWLV == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objMTWLV);
            }
            return (Integer) objMTWLV;
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    public final Object mK94T(Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return null;
        }
        return rfq3aa8BsO5Vo.oZ7qYn(continuation);
    }

    public final Object mTWLV(int i10, int i11, Integer num, String str, Long l10, String str2, String str3, List list, Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return CollectionsKt.emptyList();
        }
        List list2 = !list.isEmpty() ? list : null;
        if (list2 == null) {
            if (str2 != null) {
                return l10 != null ? rfq3aa8BsO5Vo.gOqrBax(i10, i11, num, str, l10.longValue(), StringsKt.toIntOrNull(str2), str3, continuation) : rfq3aa8BsO5Vo.oFBLnx7(i10, i11, num, str, StringsKt.toIntOrNull(str2), str3, continuation);
            }
            return l10 != null ? rfq3aa8BsO5Vo.sMxPLer(i10, i11, num, str, l10.longValue(), str3, continuation) : rfq3aa8BsO5Vo.sVizei(i10, i11, num, str, str3, continuation);
        }
        Integer intOrNull = str2 != null ? StringsKt.toIntOrNull(str2) : null;
        if (str2 != null && l10 != null) {
            Object objCeTXybVl = rfq3aa8BsO5Vo.ceTXybVl(i10, i11, num, str, l10.longValue(), intOrNull, str3, list2, continuation);
            return objCeTXybVl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCeTXybVl : (List) objCeTXybVl;
        }
        List list3 = list2;
        if (str2 != null) {
            Object objAkPTh9t = rfq3aa8BsO5Vo.akPTh9t(i10, i11, num, str, intOrNull, str3, list3, continuation);
            return objAkPTh9t == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAkPTh9t : (List) objAkPTh9t;
        }
        if (l10 != null) {
            Object objYiLiUsMh = rfq3aa8BsO5Vo.yiLiUsMh(i10, i11, num, str, l10.longValue(), str3, list3, continuation);
            return objYiLiUsMh == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objYiLiUsMh : (List) objYiLiUsMh;
        }
        Object objMK94T = rfq3aa8BsO5Vo.mK94T(i10, i11, num, str, str3, list3, continuation);
        return objMK94T == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMK94T : (List) objMK94T;
    }

    public final Object myMyVU(Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return null;
        }
        Object objRjljd6i = rfq3aa8BsO5Vo.rjljd6i(continuation);
        return objRjljd6i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRjljd6i : (Integer) objRjljd6i;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n84TFkA9(Continuation continuation) {
        XbU7b xbU7b;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        long jD3penA;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i10 = xbU7b.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(continuation);
            }
        } else {
            xbU7b = new XbU7b(continuation);
        }
        Object objYdGaB1bU = xbU7b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objYdGaB1bU);
            PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
            if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                jD3penA = 0;
            } else {
                xbU7b.label = 1;
                objYdGaB1bU = rfq3aa8BsO5Vo.ydGaB1bU(xbU7b);
                if (objYdGaB1bU == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxLong(jD3penA);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objYdGaB1bU);
        ROakya rOakya = (ROakya) objYdGaB1bU;
        if (rOakya != null) {
            jD3penA = rOakya.d3penA();
        } else {
            jD3penA = 0;
        }
        return Boxing.boxLong(jD3penA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object nyeBEo(Continuation continuation) {
        JQAVH jqavh;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        if (continuation instanceof JQAVH) {
            jqavh = (JQAVH) continuation;
            int i10 = jqavh.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jqavh.label = i10 - Integer.MIN_VALUE;
            } else {
                jqavh = new JQAVH(continuation);
            }
        } else {
            jqavh = new JQAVH(continuation);
        }
        Object objFIz14cTt = jqavh.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = jqavh.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objFIz14cTt);
            PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
            if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                return Boxing.boxInt(0);
            }
            jqavh.label = 1;
            objFIz14cTt = rfq3aa8BsO5Vo.fIz14cTt(jqavh);
            if (objFIz14cTt == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFIz14cTt);
        }
        return Boxing.boxInt(((Number) objFIz14cTt).intValue());
    }

    public final Object oZ7qYn(int i10, int i11, Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return null;
        }
        Object objHOK23P5 = rfq3aa8BsO5Vo.hOK23P5(i10, i11, continuation);
        return objHOK23P5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHOK23P5 : (List) objHOK23P5;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object osx7Pl0E(int i10, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        int iIntValue;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i11 = rfq3aa8.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i11 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objQLLw0g = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = rfq3aa8.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(objQLLw0g);
            PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
            if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                iIntValue = 0;
            } else {
                rfq3aa8.label = 1;
                objQLLw0g = rfq3aa8BsO5Vo.qLLw0g(i10, rfq3aa8);
                if (objQLLw0g == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxInt(iIntValue);
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objQLLw0g);
        iIntValue = ((Number) objQLLw0g).intValue();
        return Boxing.boxInt(iIntValue);
    }

    public final Pair oyaOvpOs(Map finalParam, boolean z10) {
        Intrinsics.checkNotNullParameter(finalParam, "finalParam");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String str = (String) finalParam.get("upiIdentifier");
        if (str != null && str.length() != 0) {
            arrayList2.addAll(StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null));
            if (z10) {
                for (String str2 : StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null)) {
                    String strSVizei = sVizei(str2);
                    if (!Intrinsics.areEqual(strSVizei, str2)) {
                        arrayList.add(strSVizei);
                    }
                }
            }
        }
        return new Pair(arrayList, arrayList2);
    }

    public final PassbookCacheDB q1ORKN() {
        return this.eszJ2B0a;
    }

    public final Object qLLw0g(Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return null;
        }
        Object objFk0tr = rfq3aa8BsO5Vo.fk0tr(continuation);
        return objFk0tr == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFk0tr : (List) objFk0tr;
    }

    public final Object rjljd6i(String str, Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return null;
        }
        return rfq3aa8BsO5Vo.nyeBEo(str, continuation);
    }

    public final Object rrOpSI(String str, boolean z10, Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return Unit.INSTANCE;
        }
        Object objEgsKh = rfq3aa8BsO5Vo.egsKh(str, z10, continuation);
        return objEgsKh == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEgsKh : Unit.INSTANCE;
    }

    public final Object rtsRj(int i10, Long l10, String str, List list, Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return CollectionsKt.emptyList();
        }
        List list2 = !list.isEmpty() ? list : null;
        if (list2 == null) {
            if (str != null) {
                return l10 != null ? rfq3aa8BsO5Vo.jAM6dcNA(i10, l10.longValue(), StringsKt.toIntOrNull(str), continuation) : rfq3aa8BsO5Vo.d3penA(i10, StringsKt.toIntOrNull(str), continuation);
            }
            return l10 != null ? rfq3aa8BsO5Vo.dhljW(i10, l10.longValue(), continuation) : rfq3aa8BsO5Vo.wtGiK9b(i10, continuation);
        }
        Integer intOrNull = str != null ? StringsKt.toIntOrNull(str) : null;
        if (str != null && l10 != null) {
            Object objC1pvtY = rfq3aa8BsO5Vo.c1pvtY(i10, l10.longValue(), intOrNull, list2, continuation);
            return objC1pvtY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC1pvtY : (List) objC1pvtY;
        }
        Integer num = intOrNull;
        if (str != null) {
            Object objOqgjooY = rfq3aa8BsO5Vo.oqgjooY(i10, num, list2, continuation);
            return objOqgjooY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOqgjooY : (List) objOqgjooY;
        }
        if (l10 != null) {
            Object objZ3luKc = rfq3aa8BsO5Vo.z3luKc(i10, l10.longValue(), list2, continuation);
            return objZ3luKc == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZ3luKc : (List) objZ3luKc;
        }
        Object objHtsFy = rfq3aa8BsO5Vo.htsFy(i10, list2, continuation);
        return objHtsFy == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHtsFy : (List) objHtsFy;
    }

    public final List sMxPLer(Map map, String str) {
        List listSplit$default;
        String str2 = (String) map.get(str);
        if (str2 != null) {
            if (str2.length() <= 0) {
                str2 = null;
            }
            String str3 = str2;
            if (str3 != null && (listSplit$default = StringsKt.split$default((CharSequence) str3, new String[]{","}, false, 0, 6, (Object) null)) != null) {
                return listSplit$default;
            }
        }
        return CollectionsKt.emptyList();
    }

    public final String sVizei(String identifier) {
        String str;
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        try {
            str = identifier;
            try {
                List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null);
                if (listSplit$default.size() != 2) {
                    return str;
                }
                String str2 = (String) listSplit$default.get(0);
                String str3 = (String) listSplit$default.get(1);
                return StringsKt.takeLast(str2, 2) + "_" + str3;
            } catch (Exception e10) {
                e = e10;
                Ac.HicDZW.zDWsfFRp(e);
                return str;
            }
        } catch (Exception e11) {
            e = e11;
            str = identifier;
        }
    }

    public final Object sgXstV(List list, List list2, Continuation continuation) {
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB != null) {
            return androidx.room.AfGFIA.ivfTYNl(passbookCacheDB, new Gyx10a(list, list2, null), continuation);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object uTIfLNK0(long j10, Continuation continuation) {
        LNd998w lNd998w;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        LNd998w lNd998w2 = lNd998w;
        Object objEszJ2B0a = lNd998w2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
            if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                return null;
            }
            lNd998w2.label = 1;
            objEszJ2B0a = net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8.MY3jR.eszJ2B0a(rfq3aa8BsO5Vo, j10, 0, lNd998w2, 2, null);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objEszJ2B0a);
        }
        Long l10 = (Long) objEszJ2B0a;
        if (l10 != null) {
            return l10.toString();
        }
        return null;
    }

    public final Object uYRSwDm(HashMap map, boolean z10, Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        Pair pairOyaOvpOs = oyaOvpOs(map, z10);
        ArrayList arrayList = (ArrayList) pairOyaOvpOs.component1();
        ArrayList arrayList2 = (ArrayList) pairOyaOvpOs.component2();
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return null;
        }
        Object objOyaOvpOs = rfq3aa8BsO5Vo.oyaOvpOs(arrayList, arrayList.size(), arrayList2, arrayList2.size(), continuation);
        return objOyaOvpOs == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOyaOvpOs : (List) objOyaOvpOs;
    }

    public final Object wtGiK9b(Map map, int i10, int i11, long j10, int i12, boolean z10, Continuation continuation) {
        Long lBoxLong;
        Long lBoxLong2;
        String str;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        String.valueOf(map);
        UthFilterIdentifierOfflineMapper.eszJ2B0a.eszJ2B0a(map);
        List listSMxPLer = sMxPLer(map, p524r4.HicDZW.KEY_TXN_CATEGORY);
        List listSMxPLer2 = sMxPLer(map, "status");
        List listSMxPLer3 = sMxPLer(map, "instruments");
        List listSMxPLer4 = sMxPLer(map, "subInstruments");
        List listSMxPLer5 = sMxPLer(map, "amountRange");
        String str2 = (String) CollectionsKt.getOrNull(listSMxPLer5, 0);
        String str3 = (String) CollectionsKt.getOrNull(listSMxPLer5, 1);
        Pair pairOyaOvpOs = oyaOvpOs(map, z10);
        List listSplit$default = StringsKt.split$default((CharSequence) map.getOrDefault("date", ""), new String[]{Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER}, false, 0, 6, (Object) null);
        if (Intrinsics.areEqual(listSplit$default.get(0), "dateRange")) {
            listSplit$default = StringsKt.split$default((CharSequence) map.getOrDefault("dateRangeValue", ""), new String[]{","}, false, 0, 6, (Object) null);
        }
        String str4 = (String) CollectionsKt.getOrNull(listSplit$default, 0);
        if (str4 != null) {
            lBoxLong = str4.length() > 0 ? Boxing.boxLong(Long.parseLong(str4)) : null;
        } else {
            lBoxLong = null;
        }
        String str5 = (String) CollectionsKt.getOrNull(listSplit$default, 1);
        if (str5 != null) {
            lBoxLong2 = str5.length() > 0 ? Boxing.boxLong(Long.parseLong(str5)) : null;
        } else {
            lBoxLong2 = null;
        }
        String str6 = (String) map.getOrDefault(p497q7.SFMiYa.INTENT_QUERY, null);
        if (str6 == null || StringsKt.isBlank(str6)) {
            str = null;
        } else {
            str = "%,%" + StringsKt.replace$default(str6, ",", "", false, 4, (Object) null) + "%,%";
        }
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return null;
        }
        Object objBsO5Vo = rfq3aa8BsO5Vo.bsO5Vo(listSMxPLer3, listSMxPLer3.size(), listSMxPLer4, listSMxPLer4.size(), (List) pairOyaOvpOs.getFirst(), ((ArrayList) pairOyaOvpOs.getFirst()).size(), (List) pairOyaOvpOs.getSecond(), ((ArrayList) pairOyaOvpOs.getSecond()).size(), listSMxPLer, listSMxPLer.size(), listSMxPLer2, listSMxPLer2.size(), lBoxLong, lBoxLong2, str2, str3, i10, i11, str, j10, i12, continuation);
        return objBsO5Vo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBsO5Vo : (List) objBsO5Vo;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ydGaB1bU(ROakya rOakya, List list, Continuation continuation) {
        NUIvmoc nUIvmoc;
        AAnYcst aAnYcst;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        String strSVizei;
        PassbookCacheDB passbookCacheDB;
        Object objIvfTYNl;
        if (continuation instanceof NUIvmoc) {
            nUIvmoc = (NUIvmoc) continuation;
            int i10 = nUIvmoc.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nUIvmoc.label = i10 - Integer.MIN_VALUE;
            } else {
                nUIvmoc = new NUIvmoc(continuation);
            }
        } else {
            nUIvmoc = new NUIvmoc(continuation);
        }
        Object objNyeBEo = nUIvmoc.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = nUIvmoc.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objNyeBEo);
            PassbookCacheDB passbookCacheDB2 = this.eszJ2B0a;
            if (passbookCacheDB2 == null || (rfq3aa8BsO5Vo = passbookCacheDB2.bsO5Vo()) == null) {
                aAnYcst = this;
                if (!Intrinsics.areEqual(strSVizei, net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().name()) || (passbookCacheDB = aAnYcst.eszJ2B0a) == null) {
                    return null;
                }
                O5Z56VT6 o5z56vt6 = aAnYcst.new O5Z56VT6(rOakya, list, null);
                nUIvmoc.L$0 = null;
                nUIvmoc.L$1 = null;
                nUIvmoc.L$2 = null;
                nUIvmoc.label = 2;
                objIvfTYNl = androidx.room.AfGFIA.ivfTYNl(passbookCacheDB, o5z56vt6, nUIvmoc);
                if (objIvfTYNl != coroutine_suspended) {
                    return objIvfTYNl;
                }
            } else {
                String strJdF33N = rOakya.jdF33N();
                nUIvmoc.L$0 = this;
                nUIvmoc.L$1 = rOakya;
                nUIvmoc.L$2 = list;
                nUIvmoc.label = 1;
                objNyeBEo = rfq3aa8BsO5Vo.nyeBEo(strJdF33N, nUIvmoc);
                if (objNyeBEo != coroutine_suspended) {
                    aAnYcst = this;
                }
            }
            return coroutine_suspended;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objNyeBEo);
            return objNyeBEo;
        }
        list = (List) nUIvmoc.L$2;
        rOakya = (ROakya) nUIvmoc.L$1;
        aAnYcst = (AAnYcst) nUIvmoc.L$0;
        ResultKt.throwOnFailure(objNyeBEo);
        ROakya rOakya2 = (ROakya) objNyeBEo;
        strSVizei = rOakya2 != null ? rOakya2.sVizei() : null;
        if (!Intrinsics.areEqual(strSVizei, net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().name())) {
            return null;
        }
        O5Z56VT6 o5z56vt7 = aAnYcst.new O5Z56VT6(rOakya, list, null);
        nUIvmoc.L$0 = null;
        nUIvmoc.L$1 = null;
        nUIvmoc.L$2 = null;
        nUIvmoc.label = 2;
        objIvfTYNl = androidx.room.AfGFIA.ivfTYNl(passbookCacheDB, o5z56vt7, nUIvmoc);
        if (objIvfTYNl != coroutine_suspended) {
            return coroutine_suspended;
        }
        return objIvfTYNl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object yxejkub(HashMap map, boolean z10, long j10, CJRCommonNetworkCall.VerticalId verticalId, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        int iIntValue;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object objUTIfLNK0 = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objUTIfLNK0);
            String.valueOf(map);
            UthFilterIdentifierOfflineMapper.eszJ2B0a.eszJ2B0a(map);
            List listSMxPLer = sMxPLer(map, "instruments");
            List listSMxPLer2 = sMxPLer(map, "subInstruments");
            Pair pairOyaOvpOs = oyaOvpOs(map, z10);
            PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
            if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                iIntValue = 0;
            } else {
                int size = listSMxPLer.size();
                int size2 = listSMxPLer2.size();
                List list = (List) pairOyaOvpOs.getFirst();
                int size3 = ((ArrayList) pairOyaOvpOs.getFirst()).size();
                List list2 = (List) pairOyaOvpOs.getSecond();
                int size4 = ((ArrayList) pairOyaOvpOs.getSecond()).size();
                String strName = verticalId != null ? verticalId.name() : null;
                n1vNRFSd.label = 1;
                objUTIfLNK0 = rfq3aa8BsO5Vo.uTIfLNK0(listSMxPLer, size, listSMxPLer2, size2, list, size3, list2, size4, j10, strName, n1vNRFSd);
                if (objUTIfLNK0 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxInt(iIntValue);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objUTIfLNK0);
        iIntValue = ((Number) objUTIfLNK0).intValue();
        return Boxing.boxInt(iIntValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object z3luKc(long j10, long j11, HashMap map, boolean z10, Continuation continuation) {
        VVpVRy vVpVRy;
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        if (continuation instanceof VVpVRy) {
            vVpVRy = (VVpVRy) continuation;
            int i10 = vVpVRy.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vVpVRy.label = i10 - Integer.MIN_VALUE;
            } else {
                vVpVRy = new VVpVRy(continuation);
            }
        } else {
            vVpVRy = new VVpVRy(continuation);
        }
        Object objSgXstV = vVpVRy.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vVpVRy.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objSgXstV);
                UthFilterIdentifierOfflineMapper.eszJ2B0a.eszJ2B0a(map);
                List listSMxPLer = sMxPLer(map, "instruments");
                List listSMxPLer2 = sMxPLer(map, "subInstruments");
                Pair pairOyaOvpOs = oyaOvpOs(map, z10);
                PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
                if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
                    return null;
                }
                int size = listSMxPLer.size();
                int size2 = listSMxPLer2.size();
                List list = (List) pairOyaOvpOs.getFirst();
                int size3 = ((ArrayList) pairOyaOvpOs.getFirst()).size();
                List list2 = (List) pairOyaOvpOs.getSecond();
                int size4 = ((ArrayList) pairOyaOvpOs.getSecond()).size();
                vVpVRy.label = 1;
                objSgXstV = rfq3aa8BsO5Vo.sgXstV(j10, j11, listSMxPLer, size, listSMxPLer2, size2, list, size3, list2, size4, vVpVRy);
                if (objSgXstV == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSgXstV);
            }
            return (List) objSgXstV;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    public final Object zDWsfFRp(Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return Unit.INSTANCE;
        }
        Object objN84TFkA9 = rfq3aa8BsO5Vo.n84TFkA9(continuation);
        return objN84TFkA9 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objN84TFkA9 : Unit.INSTANCE;
    }

    public final Object zPJpxWz(Continuation continuation) {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8BsO5Vo;
        PassbookCacheDB passbookCacheDB = this.eszJ2B0a;
        if (passbookCacheDB == null || (rfq3aa8BsO5Vo = passbookCacheDB.bsO5Vo()) == null) {
            return null;
        }
        Object objZDWsfFRp = rfq3aa8BsO5Vo.zDWsfFRp(continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : (List) objZDWsfFRp;
    }
}
