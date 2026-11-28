package net.one97.paytm.pd;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.H5MapperUpiEventModel;
import net.one97.paytm.eventflux.model.H5ToDiscoveryModel;
import net.one97.paytm.eventflux.model.PassbookEventFluxGenericModel;
import net.one97.paytm.eventflux.model.ProfileState;
import net.one97.paytm.eventflux.model.RefreshSuggestionModel;
import net.one97.paytm.eventflux.model.UpiProfileEventFluxModel;
import net.one97.paytm.eventflux.model.chat.ChatEnrichedData;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.eventflux.model.chat.ChatPaymentEventEnrichData;
import net.one97.paytm.utils.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 implements com.paytm.eventflux.sdk.Lx1jI {
    public final O3.RFQ3AA8 njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0(RFQ3AA8 rfq3aa8, kotlinx.coroutines.channels.JmXmcSi jmXmcSi, com.paytm.eventflux.sdk.MY3jR mY3jR) {
            com.paytm.eventflux.sdk.GU39Hcg gU39HcgEszJ2B0a = mY3jR.eszJ2B0a();
            if (gU39HcgEszJ2B0a instanceof UpiProfileEventFluxModel) {
                rfq3aa8.uYRSwDm(jmXmcSi, (UpiProfileEventFluxModel) gU39HcgEszJ2B0a);
                return true;
            }
            if (gU39HcgEszJ2B0a instanceof p289jd.N1vNRFSd) {
                rfq3aa8.zPJpxWz(jmXmcSi, (p289jd.N1vNRFSd) gU39HcgEszJ2B0a);
                return true;
            }
            if (gU39HcgEszJ2B0a instanceof H5MapperUpiEventModel) {
                rfq3aa8.qLLw0g(jmXmcSi, (H5MapperUpiEventModel) gU39HcgEszJ2B0a);
                return true;
            }
            if (gU39HcgEszJ2B0a instanceof ChatEventModel) {
                rfq3aa8.rjljd6i(jmXmcSi, (ChatEventModel) gU39HcgEszJ2B0a);
                return true;
            }
            if (gU39HcgEszJ2B0a instanceof H5ToDiscoveryModel) {
                rfq3aa8.oZ7qYn(jmXmcSi, (H5ToDiscoveryModel) gU39HcgEszJ2B0a);
                return true;
            }
            if (gU39HcgEszJ2B0a instanceof RefreshSuggestionModel) {
                rfq3aa8.uTIfLNK0(jmXmcSi, (RefreshSuggestionModel) gU39HcgEszJ2B0a);
                return true;
            }
            if (!(gU39HcgEszJ2B0a instanceof PassbookEventFluxGenericModel)) {
                return true;
            }
            PassbookEventFluxGenericModel passbookEventFluxGenericModel = (PassbookEventFluxGenericModel) gU39HcgEszJ2B0a;
            passbookEventFluxGenericModel.getSecondPartyIdentifier();
            passbookEventFluxGenericModel.getSecondPartyIdentifierType();
            passbookEventFluxGenericModel.getSecondPartyVpa();
            rfq3aa8.q1ORKN(jmXmcSi, passbookEventFluxGenericModel);
            return true;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = RFQ3AA8.this.new MY3jR(continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final kotlinx.coroutines.channels.JmXmcSi jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                com.paytm.eventflux.sdk.N1vNRFSd n1vNRFSd = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a;
                RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                List listListOf = CollectionsKt.listOf((Object[]) new EventType[]{EventType.UPI_PROFILE_CHANGE_EVENT, EventType.HOME_EVENT, EventType.H5_TO_ONBOARDING_FOR_MAPPER, EventType.CHAT_EVENT, EventType.H5_TO_DISCOVERY, EventType.SUGGESTION_REFRESH, EventType.PPS_TO_PASSBOOK_EVENT});
                final RFQ3AA8 rfq3aa9 = RFQ3AA8.this;
                com.paytm.eventflux.sdk.N1vNRFSd.rtsRj(n1vNRFSd, rfq3aa8, listListOf, null, new Function1() { // from class: net.one97.paytm.pd.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(RFQ3AA8.MY3jR.invokeSuspend$lambda$0(rfq3aa9, jmXmcSi, (com.paytm.eventflux.sdk.MY3jR) obj2));
                    }
                }, 4, null);
                Function0 function0 = new Function0() { // from class: net.one97.paytm.pd.AAnYcst
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (kotlinx.coroutines.channels.O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RFQ3AA8(O3.RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.njNibPNp = communicator;
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return "PAYTM_DISCOVERY";
    }

    public final void oZ7qYn(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, H5ToDiscoveryModel h5ToDiscoveryModel) {
        String data = h5ToDiscoveryModel.getData();
        String type = h5ToDiscoveryModel.getType();
        if (type == null || type.length() == 0 || data == null || data.length() == 0 || !Intrinsics.areEqual(type, "add_reminder")) {
            return;
        }
        jmXmcSi.eLbhX59K(new O3.MY3jR.AAnYcst.C0134MY3jR(data));
    }

    public final void q1ORKN(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, PassbookEventFluxGenericModel passbookEventFluxGenericModel) {
        jmXmcSi.eLbhX59K(new O3.MY3jR.N1vNRFSd.C0138MY3jR(passbookEventFluxGenericModel));
    }

    public final void qLLw0g(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, H5MapperUpiEventModel h5MapperUpiEventModel) {
        jmXmcSi.eLbhX59K(new O3.MY3jR.LNd998w.C0135MY3jR(h5MapperUpiEventModel.getIsSeeded(), h5MapperUpiEventModel.getExitSeedingFlow()));
    }

    public final void rjljd6i(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, ChatEventModel chatEventModel) {
        ChatPaymentEventEnrichData paymentEventEnrichData;
        ChatPaymentEventEnrichData paymentEventEnrichData2;
        chatEventModel.toString();
        if (FsJiNjAN.eszJ2B0a(chatEventModel)) {
            ChatEnrichedData enrichedData = chatEventModel.getEnrichedData();
            String txnUniqueKey = null;
            String name = enrichedData != null ? enrichedData.getName() : null;
            ChatEnrichedData enrichedData2 = chatEventModel.getEnrichedData();
            String amount = (enrichedData2 == null || (paymentEventEnrichData2 = enrichedData2.getPaymentEventEnrichData()) == null) ? null : paymentEventEnrichData2.getAmount();
            ChatEnrichedData enrichedData3 = chatEventModel.getEnrichedData();
            if (enrichedData3 != null && (paymentEventEnrichData = enrichedData3.getPaymentEventEnrichData()) != null) {
                txnUniqueKey = paymentEventEnrichData.getTxnUniqueKey();
            }
            if (name == null || amount == null || txnUniqueKey == null) {
                return;
            }
            jmXmcSi.eLbhX59K(new O3.MY3jR.XbU7b.C0141MY3jR(name, amount, txnUniqueKey, chatEventModel.getSource()));
        }
    }

    public final void uTIfLNK0(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, RefreshSuggestionModel refreshSuggestionModel) {
        jmXmcSi.eLbhX59K(new O3.MY3jR.W7Cnq5.C0140MY3jR(refreshSuggestionModel));
    }

    public final void uYRSwDm(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, UpiProfileEventFluxModel upiProfileEventFluxModel) {
        ProfileState profileState = upiProfileEventFluxModel.getProfileState();
        if (profileState instanceof ProfileState.BankAccountAdded) {
            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(jmXmcSi.eLbhX59K(new O3.MY3jR.AbstractC0136MY3jR.C0137MY3jR(((ProfileState.BankAccountAdded) profileState).getValue())));
            return;
        }
        if (profileState instanceof ProfileState.BankAccountRemoved) {
            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(jmXmcSi.eLbhX59K(new O3.MY3jR.AbstractC0136MY3jR.AAnYcst(((ProfileState.BankAccountRemoved) profileState).getValue())));
            return;
        }
        if (profileState instanceof ProfileState.DefaultAccountUpdated) {
            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(jmXmcSi.eLbhX59K(new O3.MY3jR.AbstractC0136MY3jR.RFQ3AA8(((ProfileState.DefaultAccountUpdated) profileState).getValue())));
            return;
        }
        if (profileState instanceof ProfileState.IsDeviceBinded) {
            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(jmXmcSi.eLbhX59K(new O3.MY3jR.AbstractC0136MY3jR.LNd998w(((ProfileState.IsDeviceBinded) profileState).getValue())));
            return;
        }
        if (profileState instanceof ProfileState.MPinChange) {
            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(jmXmcSi.eLbhX59K(new O3.MY3jR.AbstractC0136MY3jR.N1vNRFSd(((ProfileState.MPinChange) profileState).getValue())));
            return;
        }
        if (profileState instanceof ProfileState.MPinSet) {
            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(jmXmcSi.eLbhX59K(new O3.MY3jR.AbstractC0136MY3jR.XbU7b(((ProfileState.MPinSet) profileState).getValue())));
            return;
        }
        if (profileState instanceof ProfileState.ProfileDeactivated) {
            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(jmXmcSi.eLbhX59K(new O3.MY3jR.AbstractC0136MY3jR.W7Cnq5(((ProfileState.ProfileDeactivated) profileState).getValue())));
            return;
        }
        if (profileState instanceof ProfileState.ProfileReactivated) {
            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(jmXmcSi.eLbhX59K(new O3.MY3jR.AbstractC0136MY3jR.GU39Hcg(((ProfileState.ProfileReactivated) profileState).getValue())));
            return;
        }
        if (profileState instanceof ProfileState.UpiWalletAdded) {
            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(jmXmcSi.eLbhX59K(new O3.MY3jR.AbstractC0136MY3jR.HicDZW(((ProfileState.UpiWalletAdded) profileState).getValue())));
            return;
        }
        if (profileState instanceof ProfileState.UpiWalletRemoved) {
            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(jmXmcSi.eLbhX59K(new O3.MY3jR.AbstractC0136MY3jR.JQAVH(((ProfileState.UpiWalletRemoved) profileState).getValue())));
        } else if (profileState instanceof ProfileState.VpaUpdated) {
            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(jmXmcSi.eLbhX59K(new O3.MY3jR.AbstractC0136MY3jR.Lx1jI(((ProfileState.VpaUpdated) profileState).getValue())));
        } else {
            Unit unit = Unit.INSTANCE;
        }
    }

    public final kotlinx.coroutines.flow.HicDZW yxejkub() {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new MY3jR(null));
    }

    public final void zPJpxWz(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, p289jd.N1vNRFSd n1vNRFSd) {
        p289jd.XbU7b xbU7bEszJ2B0a = n1vNRFSd.eszJ2B0a();
        if (Intrinsics.areEqual(xbU7bEszJ2B0a, jd.XbU7b.MY3jR.aXYSYCVY) || Intrinsics.areEqual(xbU7bEszJ2B0a, jd.XbU7b.AAnYcst.aXYSYCVY) || Intrinsics.areEqual(xbU7bEszJ2B0a, jd.XbU7b.RFQ3AA8.aXYSYCVY) || Intrinsics.areEqual(xbU7bEszJ2B0a, jd.XbU7b.LNd998w.aXYSYCVY) || Intrinsics.areEqual(xbU7bEszJ2B0a, jd.XbU7b.N1vNRFSd.aXYSYCVY) || Intrinsics.areEqual(xbU7bEszJ2B0a, p289jd.XbU7b.C1474XbU7b.aXYSYCVY) || Intrinsics.areEqual(xbU7bEszJ2B0a, jd.XbU7b.W7Cnq5.aXYSYCVY)) {
            return;
        }
        if (Intrinsics.areEqual(xbU7bEszJ2B0a, jd.XbU7b.GU39Hcg.aXYSYCVY)) {
            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(jmXmcSi.eLbhX59K(new O3.MY3jR.RFQ3AA8.C0139MY3jR()));
        } else {
            if (Intrinsics.areEqual(xbU7bEszJ2B0a, jd.XbU7b.HicDZW.aXYSYCVY) || Intrinsics.areEqual(xbU7bEszJ2B0a, jd.XbU7b.JQAVH.aXYSYCVY)) {
                return;
            }
            Intrinsics.areEqual(xbU7bEszJ2B0a, jd.XbU7b.Lx1jI.aXYSYCVY);
        }
    }
}
