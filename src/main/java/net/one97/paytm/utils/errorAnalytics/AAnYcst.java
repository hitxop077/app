package net.one97.paytm.utils.errorAnalytics;

import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.eventflux.sdk.N1vNRFSd;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final C2075AAnYcst aXYSYCVY = new C2075AAnYcst();

    /* JADX INFO: renamed from: net.one97.paytm.utils.errorAnalytics.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2075AAnYcst implements Lx1jI {
        @Override // com.paytm.eventflux.sdk.Lx1jI
        public String getSubscriberName() {
            CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.JARVIS;
            CJRCommonNetworkCall.VerticalId verticalId2 = CJRCommonNetworkCall.VerticalId.ERROR_SDK;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(verticalId);
            sb2.append(verticalId2);
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ p289jd.RFQ3AA8 $data;
        final /* synthetic */ RFQ3AA8 $uploadInterface;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(RFQ3AA8 rfq3aa8, p289jd.RFQ3AA8 rfq3aa9, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$uploadInterface = rfq3aa8;
            this.$data = rfq3aa9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$uploadInterface, this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$uploadInterface.eszJ2B0a(String.valueOf(this.$data.eszJ2B0a()));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final boolean eLbhX59K(RFQ3AA8 rfq3aa8, com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event.eszJ2B0a() instanceof p289jd.RFQ3AA8)) {
            return true;
        }
        GU39Hcg gU39HcgEszJ2B0a = event.eszJ2B0a();
        Intrinsics.checkNotNull(gU39HcgEszJ2B0a, "null cannot be cast to non-null type net.one97.paytm.eventflux.model.CommonModel");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new MY3jR(rfq3aa8, (p289jd.RFQ3AA8) gU39HcgEszJ2B0a, null), 3, null);
        return true;
    }

    public final IDClkQ0 aXYSYCVY(final RFQ3AA8 uploadInterface) {
        Intrinsics.checkNotNullParameter(uploadInterface, "uploadInterface");
        return N1vNRFSd.jAM6dcNA(N1vNRFSd.eszJ2B0a, aXYSYCVY, EventType.HAWKEYE_UPLOADS, null, new Function1() { // from class: net.one97.paytm.utils.errorAnalytics.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AAnYcst.eLbhX59K(uploadInterface, (com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, 4, null);
    }
}
