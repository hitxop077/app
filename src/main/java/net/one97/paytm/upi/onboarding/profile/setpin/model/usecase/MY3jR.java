package net.one97.paytm.upi.onboarding.profile.setpin.model.usecase;

import Nj.UpiRefreshAccountResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.H8UuVVi;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.repository.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR {
    public static final C2053MY3jR aXYSYCVY = new C2053MY3jR(null);
    public final HicDZW eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $operationType;
        final /* synthetic */ ItX6BnZf $userUpiDetails;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.setpin.model.usecase.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2052MY3jR implements GU39Hcg.MY3jR {
            public final /* synthetic */ JmXmcSi eszJ2B0a;

            public C2052MY3jR(JmXmcSi jmXmcSi) {
                this.eszJ2B0a = jmXmcSi;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
            public void eszJ2B0a(SFMiYa response) {
                Intrinsics.checkNotNullParameter(response, "response");
                if (response instanceof UpiRefreshAccountResponse) {
                    UpiRefreshAccountResponse upiRefreshAccountResponse = (UpiRefreshAccountResponse) response;
                    if (StringsKt.equals(upiRefreshAccountResponse.getStatus(), "SUCCESS", true) && StringsKt.equals(upiRefreshAccountResponse.getRespCode(), "0", true)) {
                        this.eszJ2B0a.eLbhX59K(new net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.RFQ3AA8(response));
                    } else {
                        this.eszJ2B0a.eLbhX59K(new net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.C2054AAnYcst(new N1vNRFSd(upiRefreshAccountResponse.getRespCode(), upiRefreshAccountResponse.getRespMessage())));
                    }
                }
                H8UuVVi.MY3jR.eszJ2B0a(this.eszJ2B0a.getChannel(), null, 1, null);
            }

            @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
            public void onError(N1vNRFSd error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.eszJ2B0a.eLbhX59K(new net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.MY3jR(error));
                H8UuVVi.MY3jR.eszJ2B0a(this.eszJ2B0a.getChannel(), null, 1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(ItX6BnZf itX6BnZf, String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$userUpiDetails = itX6BnZf;
            this.$operationType = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(JmXmcSi jmXmcSi) {
            H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi.getChannel(), null, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = MY3jR.this.new AAnYcst(this.$userUpiDetails, this.$operationType, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final JmXmcSi jmXmcSi;
            N1vNRFSd n1vNRFSd;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                jmXmcSi = (JmXmcSi) this.L$0;
                N1vNRFSd n1vNRFSd2 = new N1vNRFSd("Something went wrong, please try again after some time");
                try {
                    MY3jR.this.aXYSYCVY().n84TFkA9(this.$userUpiDetails, this.$operationType, new C2052MY3jR(jmXmcSi), "", "");
                    Function0 function0 = new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.setpin.model.usecase.AAnYcst
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MY3jR.AAnYcst.invokeSuspend$lambda$0(jmXmcSi);
                        }
                    };
                    this.L$0 = jmXmcSi;
                    this.L$1 = n1vNRFSd2;
                    this.label = 1;
                    if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception unused) {
                    n1vNRFSd = n1vNRFSd2;
                    jmXmcSi.eLbhX59K(new net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.MY3jR(n1vNRFSd));
                    H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi.getChannel(), null, 1, null);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n1vNRFSd = (N1vNRFSd) this.L$1;
                jmXmcSi = (JmXmcSi) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception unused2) {
                    jmXmcSi.eLbhX59K(new net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.MY3jR(n1vNRFSd));
                    H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi.getChannel(), null, 1, null);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.setpin.model.usecase.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2053MY3jR {
        public /* synthetic */ C2053MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2053MY3jR() {
        }
    }

    public MY3jR(HicDZW profileRepository) {
        Intrinsics.checkNotNullParameter(profileRepository, "profileRepository");
        this.eszJ2B0a = profileRepository;
    }

    public final HicDZW aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final kotlinx.coroutines.flow.HicDZW eszJ2B0a(ItX6BnZf userUpiDetails, String operationType) {
        Intrinsics.checkNotNullParameter(userUpiDetails, "userUpiDetails");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        return Lx1jI.ivfTYNl(new AAnYcst(userUpiDetails, operationType, null));
    }
}
