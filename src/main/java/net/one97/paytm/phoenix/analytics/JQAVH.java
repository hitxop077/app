package net.one97.paytm.phoenix.analytics;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.util.PhoenixConfigUtils;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.analytics.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return JQAVH.eLbhX59K();
        }
    });
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ W7Cnq5 $phoenixPulseAnalyticsData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(W7Cnq5 w7Cnq5, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$phoenixPulseAnalyticsData = w7Cnq5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$phoenixPulseAnalyticsData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixAnalyticsManager", "final sendEvent data : " + this.$phoenixPulseAnalyticsData);
            PhoenixAnalyticsEventProvider phoenixAnalyticsEventProviderOsx7Pl0E = JQAVH.eszJ2B0a.osx7Pl0E();
            if (phoenixAnalyticsEventProviderOsx7Pl0E != null) {
                phoenixAnalyticsEventProviderOsx7Pl0E.sendMiniAppsAnalytics(this.$phoenixPulseAnalyticsData.gA0EO(), this.$phoenixPulseAnalyticsData.fk0tr(), this.$phoenixPulseAnalyticsData.ceTXybVl());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final String eLbhX59K() {
        return eszJ2B0a.zDWsfFRp();
    }

    public final void dUI84(W7Cnq5 phoenixPulseAnalyticsData) {
        Intrinsics.checkNotNullParameter(phoenixPulseAnalyticsData, "phoenixPulseAnalyticsData");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(phoenixPulseAnalyticsData, null), 3, null);
    }

    public final String ivfTYNl() {
        return (String) aXYSYCVY.getValue();
    }

    public final void oZ7qYn(boolean z10, W7Cnq5 phoenixPulseAnalyticsData) {
        Intrinsics.checkNotNullParameter(phoenixPulseAnalyticsData, "phoenixPulseAnalyticsData");
        if (z10 && PhoenixConfigUtils.eszJ2B0a.yxejkub("merchant_analytics_enable")) {
            dUI84(phoenixPulseAnalyticsData);
        } else {
            if (z10) {
                return;
            }
            dUI84(phoenixPulseAnalyticsData);
        }
    }

    public final PhoenixAnalyticsEventProvider osx7Pl0E() {
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAnalyticsEventProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return (PhoenixAnalyticsEventProvider) jqavhAXYSYCVY.eszJ2B0a(name);
    }

    public final String zDWsfFRp() {
        String deviceIdSessionId;
        PhoenixAnalyticsEventProvider phoenixAnalyticsEventProviderOsx7Pl0E = osx7Pl0E();
        if (phoenixAnalyticsEventProviderOsx7Pl0E == null || (deviceIdSessionId = phoenixAnalyticsEventProviderOsx7Pl0E.getDeviceIdSessionId()) == null) {
            return null;
        }
        return deviceIdSessionId;
    }
}
