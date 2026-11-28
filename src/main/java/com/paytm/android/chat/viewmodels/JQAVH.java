package com.paytm.android.chat.viewmodels;

import com.paytm.android.chat.data.models.messages.SplitStatus;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JQAVH implements HicDZW {
    public final List aXYSYCVY;
    public final kotlinx.coroutines.flow.HicDZW dUI84;
    public final kotlinx.coroutines.UjGBKKw eLbhX59K;
    public final double eszJ2B0a;
    public List ivfTYNl;
    public final kotlinx.coroutines.flow.AliKj1I osx7Pl0E;
    public final double zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JQAVH.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = JQAVH.this.osx7Pl0E;
                GU39Hcg gU39HcgRJCQt16 = JQAVH.this.rJCQt16();
                this.label = 1;
                if (aliKj1I.emit(gU39HcgRJCQt16, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isAutoSplitEnabled;
        final /* synthetic */ double $newSplitAmount;
        final /* synthetic */ B2.XbU7b $splitModel;
        int label;
        final /* synthetic */ JQAVH this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(boolean z10, JQAVH jqavh, double d10, B2.XbU7b xbU7b, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$isAutoSplitEnabled = z10;
            this.this$0 = jqavh;
            this.$newSplitAmount = d10;
            this.$splitModel = xbU7b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$isAutoSplitEnabled, this.this$0, this.$newSplitAmount, this.$splitModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                GU39Hcg gU39HcgRtsRj = this.$isAutoSplitEnabled ? this.this$0.rtsRj(this.$newSplitAmount, this.$splitModel) : this.this$0.jAM6dcNA(this.$newSplitAmount, this.$splitModel);
                this.this$0.ivfTYNl = gU39HcgRtsRj.eLbhX59K();
                kotlinx.coroutines.flow.AliKj1I aliKj1I = this.this$0.osx7Pl0E;
                this.label = 1;
                if (aliKj1I.emit(gU39HcgRtsRj, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JQAVH.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.IntRef intRef = new Ref.IntRef();
                Ref.DoubleRef doubleRef = new Ref.DoubleRef();
                List list = JQAVH.this.ivfTYNl;
                ArrayList<B2.XbU7b> arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof B2.XbU7b) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                for (B2.XbU7b xbU7b : arrayList) {
                    if (xbU7b.bsO5Vo()) {
                        intRef.element++;
                    }
                    B2.XbU7b xbU7bDUI84 = B2.XbU7b.dUI84(xbU7b, null, null, null, null, null, null, 0.0d, null, false, true, false, false, false, false, false, null, false, true, null, false, null, 1965567, null);
                    doubleRef.element += xbU7bDUI84.jAM6dcNA();
                    arrayList2.add(xbU7bDUI84);
                }
                B2.XbU7b xbU7b2 = (B2.XbU7b) CollectionsKt.lastOrNull((List) arrayList2);
                if (xbU7b2 != null) {
                    xbU7b2.gA0EO(false);
                }
                JQAVH.this.ivfTYNl = arrayList2;
                kotlinx.coroutines.flow.AliKj1I aliKj1I = JQAVH.this.osx7Pl0E;
                GU39Hcg gU39Hcg = new GU39Hcg(false, intRef.element, arrayList2, com.paytm.android.chat.utils.ItX6BnZf.ivfTYNl(Boxing.boxDouble(JQAVH.this.eszJ2B0a - doubleRef.element), 0, RoundingMode.HALF_UP, 1, null), 1, null);
                this.label = 1;
                if (aliKj1I.emit(gU39Hcg, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JQAVH.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = JQAVH.this.osx7Pl0E;
                GU39Hcg gU39HcgRJCQt16 = JQAVH.this.rJCQt16();
                this.label = 1;
                if (aliKj1I.emit(gU39HcgRJCQt16, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public JQAVH(double d10, List membersList, kotlinx.coroutines.UjGBKKw dispatcher) {
        Intrinsics.checkNotNullParameter(membersList, "membersList");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.eszJ2B0a = d10;
        this.aXYSYCVY = membersList;
        this.eLbhX59K = dispatcher;
        this.zDWsfFRp = 1.0d;
        this.ivfTYNl = CollectionsKt.emptyList();
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
        this.osx7Pl0E = aliKj1IAXYSYCVY;
        this.dUI84 = aliKj1IAXYSYCVY;
    }

    @Override // com.paytm.android.chat.viewmodels.HicDZW
    public void aXYSYCVY(Map groupMembersMap) {
        Intrinsics.checkNotNullParameter(groupMembersMap, "groupMembersMap");
        List<Object> list = this.ivfTYNl;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Object objDUI84 : list) {
            if (objDUI84 instanceof B2.XbU7b) {
                B2.XbU7b xbU7b = (B2.XbU7b) objDUI84;
                if (!xbU7b.eTQUrp()) {
                    G2.VI3TfJlk vI3TfJlk = (G2.VI3TfJlk) groupMembersMap.get(xbU7b.uYRSwDm());
                    String strAXYSYCVY = vI3TfJlk != null ? vI3TfJlk.aXYSYCVY() : null;
                    String strUYRSwDm = xbU7b.uYRSwDm();
                    if (strAXYSYCVY == null) {
                        strAXYSYCVY = "";
                    }
                    objDUI84 = B2.XbU7b.dUI84(xbU7b, strUYRSwDm, strAXYSYCVY, null, null, null, null, 0.0d, null, false, false, false, false, false, false, false, null, false, false, null, false, null, 2097148, null);
                }
            }
            arrayList.add(objDUI84);
        }
        this.ivfTYNl = arrayList;
    }

    @Override // com.paytm.android.chat.viewmodels.HicDZW
    public List dUI84(String currentUserId) {
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        List list = this.ivfTYNl;
        ArrayList<B2.XbU7b> arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof B2.XbU7b) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (B2.XbU7b xbU7b : arrayList) {
            arrayList2.add(new p340l2.MY3jR(xbU7b.zPJpxWz(), String.valueOf(xbU7b.jAM6dcNA()), Integer.valueOf((Intrinsics.areEqual(xbU7b.zPJpxWz(), currentUserId) ? SplitStatus.PAID : SplitStatus.PENDING).getValue())));
        }
        return arrayList2;
    }

    @Override // com.paytm.android.chat.viewmodels.HicDZW
    public Object eLbhX59K(boolean z10, double d10, B2.XbU7b xbU7b, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new LNd998w(z10, this, d10, xbU7b, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.viewmodels.HicDZW
    public boolean eszJ2B0a() {
        for (B2.LNd998w lNd998w : this.ivfTYNl) {
            if ((lNd998w instanceof B2.XbU7b) && !mTWLV(((B2.XbU7b) lNd998w).jAM6dcNA())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.paytm.android.chat.viewmodels.HicDZW
    public Object ivfTYNl(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new RFQ3AA8(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final GU39Hcg jAM6dcNA(double d10, B2.XbU7b xbU7b) {
        List list = this.ivfTYNl;
        ArrayList<B2.XbU7b> arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof B2.XbU7b) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        double dJAM6dcNA = 0.0d;
        int i10 = 0;
        for (B2.XbU7b xbU7bDUI84 : arrayList) {
            if (Intrinsics.areEqual(xbU7b.rtsRj(), xbU7bDUI84.rtsRj())) {
                xbU7bDUI84 = B2.XbU7b.dUI84(xbU7bDUI84, null, null, null, null, null, null, d10, null, false, false, true, false, false, false, false, null, false, false, null, false, null, 2096063, null);
            }
            if (xbU7bDUI84.bsO5Vo()) {
                i10++;
            }
            dJAM6dcNA += xbU7bDUI84.jAM6dcNA();
            arrayList2.add(xbU7bDUI84);
        }
        B2.XbU7b xbU7b2 = (B2.XbU7b) CollectionsKt.lastOrNull((List) arrayList2);
        if (xbU7b2 != null) {
            xbU7b2.gA0EO(false);
        }
        return new GU39Hcg(false, i10, arrayList2, this.eszJ2B0a - dJAM6dcNA, 1, null);
    }

    public final boolean mTWLV(double d10) {
        return d10 >= this.zDWsfFRp || d10 == 0.0d;
    }

    @Override // com.paytm.android.chat.viewmodels.HicDZW
    public Object oZ7qYn(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new AAnYcst(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    @Override // com.paytm.android.chat.viewmodels.HicDZW
    public double osx7Pl0E(String uniqueId, double d10) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        List list = this.ivfTYNl;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof B2.XbU7b) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!Intrinsics.areEqual(uniqueId, ((B2.XbU7b) obj2).rtsRj())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        double dJAM6dcNA = 0.0d;
        while (it2.hasNext()) {
            dJAM6dcNA += ((B2.XbU7b) it2.next()).jAM6dcNA();
            arrayList3.add(Unit.INSTANCE);
        }
        return com.paytm.android.chat.utils.ItX6BnZf.ivfTYNl(Double.valueOf(this.eszJ2B0a - (dJAM6dcNA + d10)), 0, RoundingMode.HALF_UP, 1, null);
    }

    public GU39Hcg rJCQt16() {
        p279j3.AAnYcst aAnYcst = new p279j3.AAnYcst(this.eszJ2B0a, this.aXYSYCVY.size(), 0, 4, null);
        double dEszJ2B0a = aAnYcst.eszJ2B0a();
        double dAXYSYCVY = aAnYcst.aXYSYCVY();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            ArrayList arrayList2 = arrayList;
            arrayList2.add(B2.XbU7b.dUI84((B2.XbU7b) it2.next(), null, null, null, null, null, null, dEszJ2B0a, null, false, false, false, false, false, false, false, null, false, false, null, false, null, 2097087, null));
            arrayList = arrayList2;
            dAXYSYCVY = dAXYSYCVY;
        }
        double d10 = dAXYSYCVY;
        ArrayList arrayList3 = arrayList;
        B2.XbU7b xbU7b = (B2.XbU7b) CollectionsKt.lastOrNull((List) arrayList3);
        if (xbU7b != null) {
            xbU7b.ceTXybVl(d10);
        }
        if (xbU7b != null) {
            xbU7b.gA0EO(false);
        }
        this.ivfTYNl = arrayList3;
        return new GU39Hcg(false, 0, this.ivfTYNl, 0.0d, 3, null);
    }

    @Override // com.paytm.android.chat.viewmodels.HicDZW
    public Object rjljd6i(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new MY3jR(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final GU39Hcg rtsRj(double d10, B2.XbU7b xbU7b) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        double dJAM6dcNA = 0.0d;
        int i10 = 0;
        for (B2.LNd998w lNd998w : this.ivfTYNl) {
            if (lNd998w instanceof B2.XbU7b) {
                B2.XbU7b xbU7bDUI84 = B2.XbU7b.dUI84((B2.XbU7b) lNd998w, null, null, null, null, null, null, 0.0d, null, false, false, false, false, false, false, false, null, false, false, null, false, null, 2097151, null);
                if (Intrinsics.areEqual(xbU7bDUI84.rtsRj(), xbU7b.rtsRj())) {
                    xbU7bDUI84.ceTXybVl(d10);
                    xbU7bDUI84.fk0tr(true);
                }
                xbU7bDUI84.gA0EO(true);
                if (xbU7bDUI84.bsO5Vo()) {
                    i10++;
                    dJAM6dcNA += xbU7bDUI84.jAM6dcNA();
                    arrayList.add(xbU7bDUI84);
                } else {
                    arrayList2.add(xbU7bDUI84);
                }
            }
        }
        double d11 = this.eszJ2B0a - dJAM6dcNA;
        int size = arrayList2.size();
        p279j3.AAnYcst aAnYcst = new p279j3.AAnYcst(d11, size, 0, 4, null);
        double dEszJ2B0a = aAnYcst.eszJ2B0a();
        double dAXYSYCVY = aAnYcst.aXYSYCVY();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((B2.XbU7b) it2.next()).ceTXybVl(dEszJ2B0a);
        }
        B2.XbU7b xbU7b2 = (B2.XbU7b) CollectionsKt.lastOrNull((List) arrayList2);
        if (xbU7b2 != null) {
            xbU7b2.ceTXybVl(dAXYSYCVY);
        }
        double d12 = (((double) (size - 1)) * dEszJ2B0a) + dAXYSYCVY;
        B2.XbU7b xbU7b3 = (B2.XbU7b) CollectionsKt.lastOrNull((List) arrayList);
        if (xbU7b3 != null) {
            xbU7b3.gA0EO(false);
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(arrayList);
        if (!arrayList2.isEmpty()) {
            arrayList3.add(B2.MY3jR.njNibPNp);
        }
        arrayList3.addAll(arrayList2);
        B2.XbU7b xbU7b4 = (B2.XbU7b) CollectionsKt.lastOrNull((List) arrayList2);
        if (xbU7b4 != null) {
            xbU7b4.gA0EO(false);
        }
        return new GU39Hcg(arrayList2.isEmpty(), i10, arrayList3, com.paytm.android.chat.utils.ItX6BnZf.ivfTYNl(Double.valueOf(this.eszJ2B0a - (d12 + dJAM6dcNA)), 0, RoundingMode.HALF_UP, 1, null));
    }

    @Override // com.paytm.android.chat.viewmodels.HicDZW
    public kotlinx.coroutines.flow.HicDZW zDWsfFRp() {
        return this.dUI84;
    }
}
