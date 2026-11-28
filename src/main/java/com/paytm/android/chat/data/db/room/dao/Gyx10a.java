package com.paytm.android.chat.data.db.room.dao;

import com.paytm.android.chat.bean.BehaviourType;
import com.paytm.android.chat.bean.DBPinnedChannelData;
import com.paytm.android.chat.data.db.room.entry.MarkAsReadUpdateState;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Gyx10a {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Gyx10a.sVizei(Gyx10a.this, null, null, 0, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Gyx10a.myMyVU(Gyx10a.this, 0, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Gyx10a.hOK23P5(Gyx10a.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static /* synthetic */ Object hOK23P5(Gyx10a gyx10a, List list, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        Gyx10a gyx10a2;
        Iterator it2;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = gyx10a.new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = gyx10a.new RFQ3AA8(continuation);
        }
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Iterator it3 = list.iterator();
            gyx10a2 = gyx10a;
            it2 = it3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) rfq3aa8.L$1;
            gyx10a2 = (Gyx10a) rfq3aa8.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (it2.hasNext()) {
            DBPinnedChannelData dBPinnedChannelData = (DBPinnedChannelData) it2.next();
            String channelUrl = dBPinnedChannelData.getChannelUrl();
            boolean isPinned = dBPinnedChannelData.getIsPinned();
            Long channelPinnedAt = dBPinnedChannelData.getChannelPinnedAt();
            rfq3aa8.L$0 = gyx10a2;
            rfq3aa8.L$1 = it2;
            rfq3aa8.label = 1;
            if (gyx10a2.yiLiUsMh(channelUrl, isPinned, channelPinnedAt, rfq3aa8) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008e, code lost:
    
        if (r8.fk0tr(r7, r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object myMyVU(com.paytm.android.chat.data.db.room.dao.Gyx10a r7, int r8, java.lang.Long r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof com.paytm.android.chat.data.db.room.dao.Gyx10a.MY3jR
            if (r0 == 0) goto L13
            r0 = r10
            com.paytm.android.chat.data.db.room.dao.Gyx10a$MY3jR r0 = (com.paytm.android.chat.data.db.room.dao.Gyx10a.MY3jR) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.data.db.room.dao.Gyx10a$MY3jR r0 = new com.paytm.android.chat.data.db.room.dao.Gyx10a$MY3jR
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L50
            if (r2 == r5) goto L43
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r10)
            goto L91
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            java.lang.Object r7 = r0.L$1
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r0.L$0
            com.paytm.android.chat.data.db.room.dao.Gyx10a r8 = (com.paytm.android.chat.data.db.room.dao.Gyx10a) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L73
        L43:
            java.lang.Object r7 = r0.L$1
            r9 = r7
            java.lang.Long r9 = (java.lang.Long) r9
            java.lang.Object r7 = r0.L$0
            com.paytm.android.chat.data.db.room.dao.Gyx10a r7 = (com.paytm.android.chat.data.db.room.dao.Gyx10a) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L60
        L50:
            kotlin.ResultKt.throwOnFailure(r10)
            r0.L$0 = r7
            r0.L$1 = r9
            r0.label = r5
            java.lang.Object r10 = r7.qLLw0g(r9, r8, r0)
            if (r10 != r1) goto L60
            goto L90
        L60:
            r8 = r10
            java.util.List r8 = (java.util.List) r8
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r10 = r7.zPJpxWz(r9, r0)
            if (r10 != r1) goto L70
            goto L90
        L70:
            r6 = r8
            r8 = r7
            r7 = r6
        L73:
            java.util.List r10 = (java.util.List) r10
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Set r7 = kotlin.collections.CollectionsKt.union(r7, r10)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.List r7 = kotlin.collections.CollectionsKt.toList(r7)
            r9 = 0
            r0.L$0 = r9
            r0.L$1 = r9
            r0.label = r3
            java.lang.Object r7 = r8.fk0tr(r7, r0)
            if (r7 != r1) goto L91
        L90:
            return r1
        L91:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.db.room.dao.Gyx10a.myMyVU(com.paytm.android.chat.data.db.room.dao.Gyx10a, int, java.lang.Long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r5.f4bPf(r8, r6, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object sVizei(com.paytm.android.chat.data.db.room.dao.Gyx10a r5, java.util.List r6, java.lang.Long r7, int r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof com.paytm.android.chat.data.db.room.dao.Gyx10a.AAnYcst
            if (r0 == 0) goto L13
            r0 = r9
            com.paytm.android.chat.data.db.room.dao.Gyx10a$AAnYcst r0 = (com.paytm.android.chat.data.db.room.dao.Gyx10a.AAnYcst) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.data.db.room.dao.Gyx10a$AAnYcst r0 = new com.paytm.android.chat.data.db.room.dao.Gyx10a$AAnYcst
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r9)
            goto L62
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            int r8 = r0.I$0
            java.lang.Object r5 = r0.L$0
            com.paytm.android.chat.data.db.room.dao.Gyx10a r5 = (com.paytm.android.chat.data.db.room.dao.Gyx10a) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4e
        L3e:
            kotlin.ResultKt.throwOnFailure(r9)
            r0.L$0 = r5
            r0.I$0 = r8
            r0.label = r4
            java.lang.Object r6 = r5.m7KrVcu(r6, r7, r0)
            if (r6 != r1) goto L4e
            goto L61
        L4e:
            long r6 = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a()
            java.lang.Long r6 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r6)
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r5 = r5.f4bPf(r8, r6, r0)
            if (r5 != r1) goto L62
        L61:
            return r1
        L62:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.data.db.room.dao.Gyx10a.sVizei(com.paytm.android.chat.data.db.room.dao.Gyx10a, java.util.List, java.lang.Long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract Object aNB31q(long j10, long j11, Continuation continuation);

    public abstract Object aXYSYCVY(Continuation continuation);

    public abstract Object bsO5Vo(Continuation continuation);

    public abstract Object c1pvtY(Continuation continuation);

    public androidx.paging.ECK8f ceTXybVl(List customChannelTypes, List excludedCustomTypes, String query, String str, int i10, boolean z10, List excludedStatuses, long j10, boolean z11, boolean z12, boolean z13, Map payStatusPriorityMap, boolean z14, Map customTypeWithWeights, List filterUsersFromContactSearch, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(customChannelTypes, "customChannelTypes");
        Intrinsics.checkNotNullParameter(excludedCustomTypes, "excludedCustomTypes");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(excludedStatuses, "excludedStatuses");
        Intrinsics.checkNotNullParameter(payStatusPriorityMap, "payStatusPriorityMap");
        Intrinsics.checkNotNullParameter(customTypeWithWeights, "customTypeWithWeights");
        Intrinsics.checkNotNullParameter(filterUsersFromContactSearch, "filterUsersFromContactSearch");
        return d3penA(new pg42gf77.MY3jR(U080F.eszJ2B0a.uYRSwDm(customChannelTypes, excludedCustomTypes, query, str, i10, z10, excludedStatuses, j10, z11, z12, z13, payStatusPriorityMap, z14, customTypeWithWeights, filterUsersFromContactSearch, z15, z16)));
    }

    public abstract androidx.paging.ECK8f d3penA(pg42gf77.XbU7b xbU7b);

    public androidx.paging.ECK8f dUI84(List customChannelTypes, List excludedCustomTypes, int i10, boolean z10, List excludedStatuses, long j10, boolean z11, boolean z12, Map mapOfOrderByCustomType, Map customTypeWithWeights, boolean z13) {
        Intrinsics.checkNotNullParameter(customChannelTypes, "customChannelTypes");
        Intrinsics.checkNotNullParameter(excludedCustomTypes, "excludedCustomTypes");
        Intrinsics.checkNotNullParameter(excludedStatuses, "excludedStatuses");
        Intrinsics.checkNotNullParameter(mapOfOrderByCustomType, "mapOfOrderByCustomType");
        Intrinsics.checkNotNullParameter(customTypeWithWeights, "customTypeWithWeights");
        return oZ7qYn(new pg42gf77.MY3jR(U080F.eszJ2B0a.rjljd6i(customChannelTypes, excludedCustomTypes, i10, z10, excludedStatuses, j10, z11, z12, mapOfOrderByCustomType, customTypeWithWeights, z13)));
    }

    public abstract Object eImdmIyv(Continuation continuation);

    public abstract Object eLbhX59K(String str, Continuation continuation);

    public abstract Object eTQUrp(String str, Continuation continuation);

    public abstract kotlinx.coroutines.flow.HicDZW egsKh(pg42gf77.XbU7b xbU7b);

    public abstract Object eszJ2B0a(Continuation continuation);

    public Object f4bPf(int i10, Long l10, Continuation continuation) {
        return myMyVU(this, i10, l10, continuation);
    }

    public Object fIz14cTt(List list, Long l10, int i10, Continuation continuation) {
        return sVizei(this, list, l10, i10, continuation);
    }

    public abstract Object fk0tr(List list, Continuation continuation);

    public abstract kotlinx.coroutines.flow.HicDZW gA0EO(String str);

    public abstract Object gOqrBax(p582t2.AAnYcst aAnYcst, Continuation continuation);

    public kotlinx.coroutines.flow.HicDZW ivfTYNl(List customChannelTypes, List excludedCustomTypes, int i10, boolean z10, List excludedStatuses, long j10, boolean z11, boolean z12, Map mapOfOrderByCustomType, Map customTypeWithWeights, boolean z13) {
        Intrinsics.checkNotNullParameter(customChannelTypes, "customChannelTypes");
        Intrinsics.checkNotNullParameter(excludedCustomTypes, "excludedCustomTypes");
        Intrinsics.checkNotNullParameter(excludedStatuses, "excludedStatuses");
        Intrinsics.checkNotNullParameter(mapOfOrderByCustomType, "mapOfOrderByCustomType");
        Intrinsics.checkNotNullParameter(customTypeWithWeights, "customTypeWithWeights");
        return osx7Pl0E(new pg42gf77.MY3jR(U080F.eszJ2B0a.rjljd6i(customChannelTypes, excludedCustomTypes, i10, z10, excludedStatuses, j10, z11, z12, mapOfOrderByCustomType, customTypeWithWeights, z13)));
    }

    public abstract Object jAM6dcNA(long j10, Continuation continuation);

    public abstract kotlinx.coroutines.flow.HicDZW jdF33N(String str);

    public abstract Object m7KrVcu(List list, Long l10, Continuation continuation);

    public abstract kotlinx.coroutines.flow.HicDZW mK94T(List list);

    public abstract Object mTWLV(String str, Continuation continuation);

    public abstract Object n84TFkA9(List list, Continuation continuation);

    public abstract Object nyeBEo(p582t2.MY3jR mY3jR, Continuation continuation);

    public abstract androidx.paging.ECK8f oZ7qYn(pg42gf77.XbU7b xbU7b);

    public abstract kotlinx.coroutines.flow.HicDZW osx7Pl0E(pg42gf77.XbU7b xbU7b);

    public abstract List oyaOvpOs(List list);

    public abstract Object q1ORKN(String str, String str2, Continuation continuation);

    public abstract Object qLLw0g(Long l10, int i10, Continuation continuation);

    public abstract Object rJCQt16(BehaviourType behaviourType, Continuation continuation);

    public abstract kotlinx.coroutines.flow.HicDZW rjljd6i(CPCSyncState cPCSyncState);

    public Object rrOpSI(List list, Continuation continuation) {
        return hOK23P5(this, list, continuation);
    }

    public abstract kotlinx.coroutines.flow.HicDZW rtsRj(List list);

    public kotlinx.coroutines.flow.HicDZW sMxPLer(List channelCustomTypes, int i10) {
        Intrinsics.checkNotNullParameter(channelCustomTypes, "channelCustomTypes");
        return egsKh(new pg42gf77.MY3jR(U080F.eszJ2B0a.q1ORKN(channelCustomTypes, i10)));
    }

    public abstract Object sgXstV(p582t2.MY3jR mY3jR, Continuation continuation);

    public abstract Object uTIfLNK0(String str, Continuation continuation);

    public abstract Object uYRSwDm(List list, Continuation continuation);

    public abstract Object wtGiK9b(List list, MarkAsReadUpdateState markAsReadUpdateState, Continuation continuation);

    public abstract Object ydGaB1bU(String str, Integer num, Continuation continuation);

    public abstract Object yiLiUsMh(String str, boolean z10, Long l10, Continuation continuation);

    public abstract Object yxejkub(List list, Continuation continuation);

    public kotlinx.coroutines.flow.HicDZW z3luKc(List customChannelTypes, List excludedCustomTypes, String query, String str, int i10, boolean z10, List excludedStatuses, long j10, boolean z11, boolean z12, boolean z13, Map mapOfOrderByCustomType, boolean z14, Map customTypeWithWeights, List filterUsersFromContactSearch, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(customChannelTypes, "customChannelTypes");
        Intrinsics.checkNotNullParameter(excludedCustomTypes, "excludedCustomTypes");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(excludedStatuses, "excludedStatuses");
        Intrinsics.checkNotNullParameter(mapOfOrderByCustomType, "mapOfOrderByCustomType");
        Intrinsics.checkNotNullParameter(customTypeWithWeights, "customTypeWithWeights");
        Intrinsics.checkNotNullParameter(filterUsersFromContactSearch, "filterUsersFromContactSearch");
        return egsKh(new pg42gf77.MY3jR(U080F.eszJ2B0a.uYRSwDm(customChannelTypes, excludedCustomTypes, query, str, i10, z10, excludedStatuses, j10, z11, z12, z13, mapOfOrderByCustomType, z14, customTypeWithWeights, filterUsersFromContactSearch, z15, z16)));
    }

    public abstract Object zDWsfFRp(p582t2.AAnYcst aAnYcst, Continuation continuation);

    public abstract Object zPJpxWz(Long l10, Continuation continuation);
}
