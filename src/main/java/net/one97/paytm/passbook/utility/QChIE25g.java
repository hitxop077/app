package net.one97.paytm.passbook.utility;

import dagger.hilt.android.EntryPointAccessors;
import java.util.List;
import java.util.Objects;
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
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.H5MapperUpiEventModel;
import net.one97.paytm.eventflux.model.PassbookEventFluxGenericModel;
import net.one97.paytm.eventflux.model.UpiProfileEventFluxModel;
import net.one97.paytm.eventflux.model.passbook.OfflineTransactionStatusUpdate;
import net.one97.paytm.eventflux.model.passbook.PassbookTagUpdate;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class QChIE25g implements com.paytm.eventflux.sdk.Lx1jI {
    public static IDClkQ0 fdmP9GD;
    public static final Bh.MY3jR gmzPK;
    public static final QChIE25g njNibPNp = new QChIE25g();
    public static final net.one97.paytm.passbook.ptl.domain.LNd998w vo5p9AUA;
    public static final int vskcqLTQ;
    public static final List xINpNt2d;
    public static final net.one97.paytm.passbook.ptl.domain.RFQ3AA8 zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ com.paytm.eventflux.sdk.GU39Hcg $eventData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(com.paytm.eventflux.sdk.GU39Hcg gU39Hcg, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$eventData = gU39Hcg;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$eventData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.v2.util.H8UuVVi h8UuVVi = net.one97.paytm.passbook.v2.util.H8UuVVi.eszJ2B0a;
                boolean upiProfileUpdated = ((UpiProfileEventFluxModel) this.$eventData).getUpiProfileUpdated();
                this.label = 1;
                if (h8UuVVi.eszJ2B0a(upiProfileUpdated, this) == coroutine_suspended) {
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
    /* JADX INFO: loaded from: classes10.dex */
    public static final class MY3jR implements com.paytm.eventflux.sdk.JQAVH {
        public static final MY3jR njNibPNp = new MY3jR();

        @Override // com.paytm.eventflux.sdk.JQAVH
        public String getPublisherName() {
            return "PASSBOOk";
        }
    }

    static {
        VVpVRy vVpVRy = (VVpVRy) EntryPointAccessors.fromApplication(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext(), VVpVRy.class);
        vo5p9AUA = vVpVRy.getPpsEventHandler();
        gmzPK = vVpVRy.getPassbookRolloutManager();
        zYD7SXW6 = vVpVRy.getOfflineTxnStatusEventHandler();
        xINpNt2d = CollectionsKt.listOf((Object[]) new EventType[]{EventType.PPS_TO_PASSBOOK_EVENT, EventType.UPI_PROFILE_CHANGE_EVENT, EventType.H5_TO_ONBOARDING_FOR_MAPPER, EventType.MT_OFFLINE_TRANSACTION_STATUS_EVENT});
        vskcqLTQ = 8;
    }

    public static final boolean dUI84(com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a = event.eszJ2B0a();
        if (gU39HcgEszJ2B0a instanceof PassbookEventFluxGenericModel) {
            if (event.eLbhX59K() != EventType.PPS_TO_PASSBOOK_EVENT) {
                return true;
            }
            p686wh.MY3jR.eszJ2B0a.eLbhX59K((PassbookEventFluxGenericModel) gU39HcgEszJ2B0a);
            if (!njNibPNp.eLbhX59K()) {
                return true;
            }
            vo5p9AUA.eLbhX59K(event.eszJ2B0a());
            return true;
        }
        if (gU39HcgEszJ2B0a instanceof UpiProfileEventFluxModel) {
            ((UpiProfileEventFluxModel) gU39HcgEszJ2B0a).getUpiProfileUpdated();
            Objects.toString(event.eLbhX59K());
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new AAnYcst(gU39HcgEszJ2B0a, null), 3, null);
            return true;
        }
        if (gU39HcgEszJ2B0a instanceof H5MapperUpiEventModel) {
            ((H5MapperUpiEventModel) gU39HcgEszJ2B0a).getIsSeeded();
            net.one97.paytm.passbook.ptl.domain.MY3jR.eszJ2B0a.eszJ2B0a();
            return true;
        }
        if (!(gU39HcgEszJ2B0a instanceof OfflineTransactionStatusUpdate)) {
            return true;
        }
        ((OfflineTransactionStatusUpdate) gU39HcgEszJ2B0a).getJsonString();
        zYD7SXW6.eLbhX59K(gU39HcgEszJ2B0a);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean osx7Pl0E(com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public final boolean eLbhX59K() {
        return gmzPK.aXYSYCVY("PPSEventFeatureV2");
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return BgOcqi.eszJ2B0a.ivfTYNl().name();
    }

    public final IDClkQ0 ivfTYNl() {
        IDClkQ0 iDClkQ0 = fdmP9GD;
        if (iDClkQ0 != null) {
            Intrinsics.checkNotNull(iDClkQ0, "null cannot be cast to non-null type kotlinx.coroutines.Job");
            return iDClkQ0;
        }
        IDClkQ0 iDClkQ0RJCQt16 = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.rJCQt16(this, xINpNt2d, new Function1() { // from class: net.one97.paytm.passbook.utility.I1KGSb0S
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(QChIE25g.osx7Pl0E((com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, new Function1() { // from class: net.one97.paytm.passbook.utility.UjGBKKw
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(QChIE25g.dUI84((com.paytm.eventflux.sdk.MY3jR) obj));
            }
        });
        fdmP9GD = iDClkQ0RJCQt16;
        return iDClkQ0RJCQt16;
    }

    public final void zDWsfFRp() {
        com.paytm.eventflux.sdk.N1vNRFSd n1vNRFSd = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a;
        MY3jR mY3jR = MY3jR.njNibPNp;
        EventType eventType = EventType.PB_TAG_UPDATE;
        n1vNRFSd.yxejkub(mY3jR, CollectionsKt.arrayListOf(eventType));
        n1vNRFSd.uTIfLNK0(mY3jR, eventType, new PassbookTagUpdate(true));
        n1vNRFSd.bsO5Vo(mY3jR);
    }
}
