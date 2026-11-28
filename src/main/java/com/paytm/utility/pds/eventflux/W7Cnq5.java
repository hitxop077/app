package com.paytm.utility.pds.eventflux;

import M7.JQAVH;
import M7.U080F;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.O5Z56VT6;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import com.paytm.eventflux.sdk.Lx1jI;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 implements Lx1jI, androidx.lifecycle.N1vNRFSd {
    public String gmzPK;
    public final String njNibPNp;
    public WeakReference vo5p9AUA;
    public IDClkQ0 zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<HicDZW, Unit> $collectError;
        final /* synthetic */ com.paytm.utility.pds.eventflux.AAnYcst $model;
        final /* synthetic */ M7.LNd998w $subscriberPopupId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function1<? super HicDZW, Unit> function1, M7.LNd998w lNd998w, com.paytm.utility.pds.eventflux.AAnYcst aAnYcst, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$collectError = function1;
            this.$subscriberPopupId = lNd998w;
            this.$model = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$collectError, this.$subscriberPopupId, this.$model, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$collectError.invoke(new HicDZW(GU39Hcg.POPUP_FORCE_CLOSE_EVENT, this.$subscriberPopupId, this.$model.zDWsfFRp(), M7.HicDZW.eszJ2B0a.ivfTYNl(this.$model.eszJ2B0a(), this.$subscriberPopupId), U080F.eszJ2B0a.oZ7qYn(), false, 32, null));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<HicDZW, Unit> $collectSuccess;
        final /* synthetic */ com.paytm.utility.pds.eventflux.AAnYcst $model;
        final /* synthetic */ M7.LNd998w $subscriberPopupId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Function1<? super HicDZW, Unit> function1, com.paytm.utility.pds.eventflux.AAnYcst aAnYcst, M7.LNd998w lNd998w, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$collectSuccess = function1;
            this.$model = aAnYcst;
            this.$subscriberPopupId = lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$collectSuccess, this.$model, this.$subscriberPopupId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function1<HicDZW, Unit> function1 = this.$collectSuccess;
            GU39Hcg gU39Hcg = GU39Hcg.POPUP_SHOW_EVENT;
            M7.LNd998w lNd998wZDWsfFRp = this.$model.zDWsfFRp();
            int iOZ7qYn = U080F.eszJ2B0a.oZ7qYn();
            function1.invoke(new HicDZW(gU39Hcg, this.$subscriberPopupId, lNd998wZDWsfFRp, M7.HicDZW.eszJ2B0a.ivfTYNl(this.$model.eszJ2B0a(), this.$subscriberPopupId), iOZ7qYn, false, 32, null));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[EventType.values().length];
            try {
                iArr[EventType.POPUP_SHOW_OR_DISCARD_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EventType.POPUP_FORCE_CLOSE_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<HicDZW, Unit> $collectError;
        final /* synthetic */ com.paytm.utility.pds.eventflux.AAnYcst $model;
        final /* synthetic */ M7.LNd998w $subscriberPopupId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function1<? super HicDZW, Unit> function1, com.paytm.utility.pds.eventflux.AAnYcst aAnYcst, M7.LNd998w lNd998w, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$collectError = function1;
            this.$model = aAnYcst;
            this.$subscriberPopupId = lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$collectError, this.$model, this.$subscriberPopupId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function1<HicDZW, Unit> function1 = this.$collectError;
            GU39Hcg gU39Hcg = GU39Hcg.POPUP_DISCARD_EVENT;
            M7.LNd998w lNd998wZDWsfFRp = this.$model.zDWsfFRp();
            int iOZ7qYn = U080F.eszJ2B0a.oZ7qYn();
            boolean zAXYSYCVY = this.$model.aXYSYCVY();
            function1.invoke(new HicDZW(gU39Hcg, this.$subscriberPopupId, lNd998wZDWsfFRp, M7.HicDZW.eszJ2B0a.ivfTYNl(this.$model.eszJ2B0a(), this.$subscriberPopupId), iOZ7qYn, zAXYSYCVY));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public W7Cnq5(String subscriberName, RkdvoZ owner) {
        VI3TfJlk lifecycle;
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        Intrinsics.checkNotNullParameter(owner, "owner");
        String simpleName = W7Cnq5.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.njNibPNp = simpleName;
        this.vo5p9AUA = new WeakReference(owner);
        this.gmzPK = subscriberName;
        RkdvoZ rkdvoZOsx7Pl0E = osx7Pl0E();
        if (rkdvoZOsx7Pl0E == null || (lifecycle = rkdvoZOsx7Pl0E.getLifecycle()) == null) {
            return;
        }
        lifecycle.eszJ2B0a(this);
    }

    private final RkdvoZ osx7Pl0E() {
        WeakReference weakReference = this.vo5p9AUA;
        if (weakReference != null) {
            return (RkdvoZ) weakReference.get();
        }
        return null;
    }

    public static final boolean qLLw0g(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean uYRSwDm(W7Cnq5 w7Cnq5, JQAVH jqavh, com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String str = w7Cnq5.njNibPNp;
        U080F u080f = U080F.eszJ2B0a;
        Objects.toString(u080f.dUI84());
        Objects.toString(jqavh);
        return u080f.dUI84() == jqavh;
    }

    public static final boolean yxejkub(W7Cnq5 w7Cnq5, M7.LNd998w lNd998w, String str, String str2, Function1 function1, Function1 function2, com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a = it2.eszJ2B0a();
        Intrinsics.checkNotNull(gU39HcgEszJ2B0a, "null cannot be cast to non-null type com.paytm.utility.pds.eventflux.PDSEventModel");
        com.paytm.utility.pds.eventflux.AAnYcst aAnYcst = (com.paytm.utility.pds.eventflux.AAnYcst) gU39HcgEszJ2B0a;
        String str3 = w7Cnq5.njNibPNp;
        EventType eventTypeELbhX59K = aAnYcst.eLbhX59K();
        Objects.toString(lNd998w);
        Objects.toString(eventTypeELbhX59K);
        int i10 = MY3jR.eszJ2B0a[aAnYcst.eLbhX59K().ordinal()];
        if (i10 == 1) {
            w7Cnq5.q1ORKN(aAnYcst, lNd998w, str, str2, function1, function2);
        } else if (i10 == 2) {
            w7Cnq5.dUI84(lNd998w, aAnYcst, str, str2, function2);
        }
        return true;
    }

    public static final boolean zPJpxWz(com.paytm.utility.pds.eventflux.AAnYcst aAnYcst, M7.AAnYcst aAnYcst2) {
        return aAnYcst2.eLbhX59K() == aAnYcst.zDWsfFRp();
    }

    public final void dUI84(M7.LNd998w lNd998w, com.paytm.utility.pds.eventflux.AAnYcst aAnYcst, String str, String str2, Function1 function1) {
        VI3TfJlk lifecycle;
        VI3TfJlk.AAnYcst aAnYcstAXYSYCVY;
        O5Z56VT6 o5z56vt6EszJ2B0a;
        Objects.toString(lNd998w);
        RkdvoZ rkdvoZOsx7Pl0E = osx7Pl0E();
        if (rkdvoZOsx7Pl0E == null || (lifecycle = rkdvoZOsx7Pl0E.getLifecycle()) == null || (aAnYcstAXYSYCVY = lifecycle.aXYSYCVY()) == null || !aAnYcstAXYSYCVY.isAtLeast(VI3TfJlk.AAnYcst.CREATED)) {
            Objects.toString(lNd998w);
            return;
        }
        Objects.toString(lNd998w);
        M7.HicDZW.MY3jR.dUI84(M7.HicDZW.eszJ2B0a, "pds_popup_suppressed", str2, str, this.gmzPK, lNd998w.toString(), aAnYcst.eszJ2B0a(), U080F.eszJ2B0a.oZ7qYn(), null, 128, null);
        RkdvoZ rkdvoZOsx7Pl0E2 = osx7Pl0E();
        if (rkdvoZOsx7Pl0E2 == null || (o5z56vt6EszJ2B0a = IMpOqqn.eszJ2B0a(rkdvoZOsx7Pl0E2)) == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, null, null, new AAnYcst(function1, lNd998w, aAnYcst, null), 3, null);
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return this.gmzPK;
    }

    public final void oZ7qYn(com.paytm.utility.pds.eventflux.AAnYcst aAnYcst, M7.LNd998w lNd998w, String str, String str2, Function1 function1) {
        O5Z56VT6 o5z56vt6EszJ2B0a;
        Objects.toString(lNd998w);
        IDClkQ0 iDClkQ0 = this.zYD7SXW6;
        if (iDClkQ0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscriberJob");
            iDClkQ0 = null;
        }
        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        M7.HicDZW.eszJ2B0a.osx7Pl0E("pds_popup_discarded", str2, str, this.gmzPK, lNd998w.toString(), aAnYcst.eszJ2B0a(), U080F.eszJ2B0a.oZ7qYn(), String.valueOf(aAnYcst.aXYSYCVY()));
        RkdvoZ rkdvoZOsx7Pl0E = osx7Pl0E();
        if (rkdvoZOsx7Pl0E == null || (o5z56vt6EszJ2B0a = IMpOqqn.eszJ2B0a(rkdvoZOsx7Pl0E)) == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, null, null, new RFQ3AA8(function1, aAnYcst, lNd998w, null), 3, null);
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onDestroy(RkdvoZ owner) {
        VI3TfJlk lifecycle;
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onDestroy(owner);
        IDClkQ0 iDClkQ0 = this.zYD7SXW6;
        if (iDClkQ0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscriberJob");
            iDClkQ0 = null;
        }
        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        RkdvoZ rkdvoZOsx7Pl0E = osx7Pl0E();
        if (rkdvoZOsx7Pl0E != null && (lifecycle = rkdvoZOsx7Pl0E.getLifecycle()) != null) {
            lifecycle.zDWsfFRp(this);
        }
        WeakReference weakReference = this.vo5p9AUA;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.vo5p9AUA = null;
    }

    public final void q1ORKN(com.paytm.utility.pds.eventflux.AAnYcst aAnYcst, M7.LNd998w lNd998w, String str, String str2, Function1 function1, Function1 function2) {
        Exception exc;
        VI3TfJlk lifecycle;
        VI3TfJlk.AAnYcst aAnYcstAXYSYCVY;
        Objects.toString(lNd998w);
        try {
            RkdvoZ rkdvoZOsx7Pl0E = osx7Pl0E();
            Object obj = null;
            try {
                if (rkdvoZOsx7Pl0E == null || (lifecycle = rkdvoZOsx7Pl0E.getLifecycle()) == null || (aAnYcstAXYSYCVY = lifecycle.aXYSYCVY()) == null || !aAnYcstAXYSYCVY.isAtLeast(VI3TfJlk.AAnYcst.CREATED)) {
                    IDClkQ0 iDClkQ0 = this.zYD7SXW6;
                    if (iDClkQ0 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("subscriberJob");
                        iDClkQ0 = null;
                    }
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                    Objects.toString(lNd998w);
                    return;
                }
                try {
                    if (aAnYcst.zDWsfFRp() == lNd998w) {
                        rjljd6i(aAnYcst, lNd998w, str, str2, function1);
                        return;
                    }
                    List listMTWLV = U080F.eszJ2B0a.mTWLV();
                    Intrinsics.checkNotNullExpressionValue(listMTWLV, "<get-winnerPdsDataModelList>(...)");
                    for (Object obj2 : listMTWLV) {
                        if (((M7.AAnYcst) obj2).eLbhX59K() == lNd998w) {
                            obj = obj2;
                            break;
                        }
                    }
                    if (obj == null) {
                        oZ7qYn(aAnYcst, lNd998w, str, str2, function2);
                        return;
                    } else {
                        Objects.toString(lNd998w);
                        return;
                    }
                } catch (Exception e10) {
                    exc = e10;
                }
            } catch (Exception e11) {
                e = e11;
                exc = e;
            }
        } catch (Exception e12) {
            e = e12;
        }
        exc = e;
        exc.getMessage();
        Ac.HicDZW.zDWsfFRp(exc);
    }

    public final void rjljd6i(final com.paytm.utility.pds.eventflux.AAnYcst aAnYcst, M7.LNd998w lNd998w, String str, String str2, Function1 function1) {
        O5Z56VT6 o5z56vt6EszJ2B0a;
        Objects.toString(aAnYcst.zDWsfFRp());
        U080F u080f = U080F.eszJ2B0a;
        IDClkQ0 iDClkQ0 = this.zYD7SXW6;
        if (iDClkQ0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subscriberJob");
            iDClkQ0 = null;
        }
        u080f.wtGiK9b(iDClkQ0);
        Objects.toString(u080f.mTWLV());
        List listMTWLV = u080f.mTWLV();
        final Function1 function2 = new Function1() { // from class: com.paytm.utility.pds.eventflux.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(W7Cnq5.zPJpxWz(aAnYcst, (M7.AAnYcst) obj));
            }
        };
        listMTWLV.removeIf(new Predicate() { // from class: com.paytm.utility.pds.eventflux.XbU7b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return W7Cnq5.qLLw0g(function2, obj);
            }
        });
        M7.HicDZW.MY3jR.dUI84(M7.HicDZW.eszJ2B0a, "pds_popup_served", str2, str, this.gmzPK, lNd998w.toString(), aAnYcst.eszJ2B0a(), u080f.oZ7qYn(), null, 128, null);
        RkdvoZ rkdvoZOsx7Pl0E = osx7Pl0E();
        if (rkdvoZOsx7Pl0E == null || (o5z56vt6EszJ2B0a = IMpOqqn.eszJ2B0a(rkdvoZOsx7Pl0E)) == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, null, null, new LNd998w(function1, aAnYcst, lNd998w, null), 3, null);
    }

    public final IDClkQ0 uTIfLNK0(final M7.LNd998w subscriberPopupId, final JQAVH hostActivity, final String screenName, final String str, final Function1 collectSuccess, final Function1 collectError) {
        Intrinsics.checkNotNullParameter(subscriberPopupId, "subscriberPopupId");
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(collectSuccess, "collectSuccess");
        Intrinsics.checkNotNullParameter(collectError, "collectError");
        Objects.toString(subscriberPopupId);
        IDClkQ0 iDClkQ0RJCQt16 = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.rJCQt16(this, CollectionsKt.listOf((Object[]) new EventType[]{EventType.POPUP_SHOW_OR_DISCARD_EVENT, EventType.POPUP_FORCE_CLOSE_EVENT}), new Function1() { // from class: com.paytm.utility.pds.eventflux.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(W7Cnq5.uYRSwDm(this.njNibPNp, hostActivity, (com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, new Function1() { // from class: com.paytm.utility.pds.eventflux.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(W7Cnq5.yxejkub(this.njNibPNp, subscriberPopupId, screenName, str, collectSuccess, collectError, (com.paytm.eventflux.sdk.MY3jR) obj));
            }
        });
        this.zYD7SXW6 = iDClkQ0RJCQt16;
        if (iDClkQ0RJCQt16 != null) {
            return iDClkQ0RJCQt16;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subscriberJob");
        return null;
    }
}
