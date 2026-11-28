package com.paytm.android.emqx.provider;

import Ac.HicDZW;
import It.JQAVH;
import It.N1vNRFSd;
import It.XbU7b;
import Jt.VVpVRy;
import St.Lx1jI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class LNd998w implements com.paytm.android.emqx.provider.MY3jR, N1vNRFSd {
    public final p644v3.AAnYcst aXYSYCVY;
    public final UjGBKKw eLbhX59K;
    public final p673w3.MY3jR eszJ2B0a;
    public final Lazy ivfTYNl;
    public final AliKj1I zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ p702x3.AAnYcst $connOption;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(p702x3.AAnYcst aAnYcst, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$connOption = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new AAnYcst(this.$connOption, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LNd998w.this.yxejkub().eszJ2B0a(LNd998w.this.rtsRj(this.$connOption));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.emqx.provider.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C1074LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ List<p702x3.LNd998w> $topics;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1074LNd998w(List<p702x3.LNd998w> list, Continuation<? super C1074LNd998w> continuation) {
            super(2, continuation);
            this.$topics = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new C1074LNd998w(this.$topics, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            XbU7b xbU7bYxejkub = LNd998w.this.yxejkub();
            List<p702x3.LNd998w> list = this.$topics;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((p702x3.LNd998w) it2.next()).aXYSYCVY());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            List<p702x3.LNd998w> list2 = this.$topics;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it3 = list2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(Boxing.boxInt(((p702x3.LNd998w) it3.next()).eszJ2B0a()));
            }
            xbU7bYxejkub.oZ7qYn(strArr, CollectionsKt.toIntArray(arrayList2));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1074LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LNd998w.rJCQt16(LNd998w.this, "disconnect", null, 2, null);
            LNd998w.this.yxejkub().aXYSYCVY();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LNd998w(p673w3.MY3jR configStore, p644v3.AAnYcst communicator, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = configStore;
        this.aXYSYCVY = communicator;
        this.eLbhX59K = ioDispatcher;
        this.zDWsfFRp = RNKsLmd.aXYSYCVY(0, 10, null, 5, null);
        this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: com.paytm.android.emqx.provider.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.jAM6dcNA(this.njNibPNp);
            }
        });
    }

    public static final XbU7b jAM6dcNA(LNd998w lNd998w) {
        Object objM429constructorimpl;
        String strELbhX59K = lNd998w.eszJ2B0a.eLbhX59K();
        try {
            Result.Companion companion = Result.INSTANCE;
            VVpVRy.zDWsfFRp(strELbhX59K);
            objM429constructorimpl = Result.m429constructorimpl(strELbhX59K);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            lNd998w.mTWLV("Invalid broker url scheme: " + strELbhX59K + ", defaulting to wss", thM432exceptionOrNullimpl);
            HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
            objM429constructorimpl = "wss://" + strELbhX59K;
        }
        XbU7b xbU7b = new XbU7b((String) objM429constructorimpl, lNd998w.aXYSYCVY.eszJ2B0a(), new Lt.MY3jR());
        xbU7b.ivfTYNl(lNd998w);
        return xbU7b;
    }

    public static /* synthetic */ void rJCQt16(LNd998w lNd998w, String str, Throwable th2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        lNd998w.mTWLV(str, th2);
    }

    @Override // It.N1vNRFSd
    public void aXYSYCVY(It.AAnYcst aAnYcst) {
        rJCQt16(this, "deliveryComplete token " + aAnYcst, null, 2, null);
    }

    @Override // com.paytm.android.emqx.provider.MY3jR
    public Object dUI84(p702x3.AAnYcst aAnYcst, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new AAnYcst(aAnYcst, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    @Override // com.paytm.android.emqx.provider.MY3jR
    public Object eLbhX59K(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new RFQ3AA8(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    @Override // com.paytm.android.emqx.provider.MY3jR
    public boolean eszJ2B0a() {
        boolean zZDWsfFRp = yxejkub().zDWsfFRp();
        rJCQt16(this, "isConnected : " + zZDWsfFRp, null, 2, null);
        return zZDWsfFRp;
    }

    @Override // It.N1vNRFSd
    public void ivfTYNl(JQAVH jqavh) {
        rJCQt16(this, "disconnected disconnectResponse " + jqavh, null, 2, null);
    }

    @Override // It.N1vNRFSd
    public void oZ7qYn(Rt.AAnYcst aAnYcst) {
        rJCQt16(this, "mqttErrorOccurred exception " + aAnYcst, null, 2, null);
    }

    @Override // It.N1vNRFSd
    public void osx7Pl0E(int i10, Lx1jI lx1jI) {
        rJCQt16(this, "authPacketArrived reasonCode " + i10 + ", properties " + lx1jI, null, 2, null);
    }

    @Override // com.paytm.android.emqx.provider.MY3jR
    public kotlinx.coroutines.flow.HicDZW qLLw0g() {
        return kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(this.zDWsfFRp);
    }

    @Override // It.N1vNRFSd
    public void rjljd6i(String str, Rt.RFQ3AA8 rfq3aa8) {
        rJCQt16(this, "messageArrived " + str + ", message " + rfq3aa8, null, 2, null);
        if (str == null || rfq3aa8 == null) {
            return;
        }
        byte[] bArrAXYSYCVY = rfq3aa8.aXYSYCVY();
        Intrinsics.checkNotNullExpressionValue(bArrAXYSYCVY, "getPayload(...)");
        this.zDWsfFRp.eLbhX59K(new com.paytm.android.emqx.provider.AAnYcst.C1073AAnYcst(new p702x3.RFQ3AA8(str, new String(bArrAXYSYCVY, Charsets.UTF_8))));
    }

    public final It.HicDZW rtsRj(p702x3.AAnYcst aAnYcst) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        It.HicDZW hicDZW = new It.HicDZW();
        hicDZW.egsKh(aAnYcst.uTIfLNK0());
        byte[] bytes = aAnYcst.zPJpxWz().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        hicDZW.gA0EO(bytes);
        if (aAnYcst.eszJ2B0a() != null) {
            hicDZW.sMxPLer(aAnYcst.eszJ2B0a().booleanValue());
        } else {
            hicDZW.sMxPLer(true);
        }
        if (aAnYcst.zDWsfFRp() != null) {
            hicDZW.eImdmIyv(aAnYcst.zDWsfFRp().booleanValue());
        } else {
            hicDZW.eImdmIyv(true);
        }
        Integer numELbhX59K = aAnYcst.eLbhX59K();
        if (numELbhX59K != null) {
            int iIntValue4 = numELbhX59K.intValue();
            Integer numAXYSYCVY = aAnYcst.aXYSYCVY();
            if (numAXYSYCVY != null) {
                hicDZW.c1pvtY(iIntValue4, numAXYSYCVY.intValue());
            }
        }
        Integer numDUI84 = aAnYcst.dUI84();
        if (numDUI84 != null && (iIntValue3 = numDUI84.intValue()) >= 0) {
            hicDZW.nyeBEo(iIntValue3);
        }
        Integer numIvfTYNl = aAnYcst.ivfTYNl();
        if (numIvfTYNl != null && (iIntValue2 = numIvfTYNl.intValue()) >= 0) {
            hicDZW.mK94T(iIntValue2);
        }
        Integer numOZ7qYn = aAnYcst.oZ7qYn();
        if (numOZ7qYn != null) {
            hicDZW.wtGiK9b(numOZ7qYn.intValue());
        }
        Long lQ1ORKN = aAnYcst.q1ORKN();
        if (lQ1ORKN != null) {
            hicDZW.z3luKc(Long.valueOf(lQ1ORKN.longValue()));
        }
        Integer numQLLw0g = aAnYcst.qLLw0g();
        if (numQLLw0g != null && (iIntValue = numQLLw0g.intValue()) >= 0 && iIntValue < 65535) {
            hicDZW.fk0tr(Integer.valueOf(iIntValue));
        }
        Long lRjljd6i = aAnYcst.rjljd6i();
        if (lRjljd6i != null) {
            hicDZW.jdF33N(Long.valueOf(lRjljd6i.longValue()));
        }
        Map mapOsx7Pl0E = aAnYcst.osx7Pl0E();
        if (mapOsx7Pl0E != null) {
            hicDZW.eTQUrp(mapOsx7Pl0E);
        }
        rJCQt16(this, "Connection Config : " + hicDZW, null, 2, null);
        return hicDZW;
    }

    public final XbU7b yxejkub() {
        return (XbU7b) this.ivfTYNl.getValue();
    }

    @Override // It.N1vNRFSd
    public void zDWsfFRp(boolean z10, String str) {
        rJCQt16(this, "connectComplete reconnect " + z10 + ", serverURI " + str, null, 2, null);
        this.zDWsfFRp.eLbhX59K(new com.paytm.android.emqx.provider.AAnYcst.MY3jR(z10, str));
    }

    @Override // com.paytm.android.emqx.provider.MY3jR
    public Object zPJpxWz(List list, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new C1074LNd998w(list, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void mTWLV(String str, Throwable th2) {
        p644v3.RFQ3AA8.eszJ2B0a.eszJ2B0a(RMYshdd.rUsBcSS, str, th2);
    }
}
