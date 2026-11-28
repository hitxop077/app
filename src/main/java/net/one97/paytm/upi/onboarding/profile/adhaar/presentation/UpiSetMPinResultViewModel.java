package net.one97.paytm.upi.onboarding.profile.adhaar.presentation;

import Tm.Ulw.WLAGPlVMjw;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.setmpin.model.UpiPluginAOTPSupportDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011JC\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/UpiSetMPinResultViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "mUpiProfileRepository", "<init>", "(Lnet/one97/paytm/pluginupi/common/repository/HicDZW;)V", "Lnet/one97/paytm/pluginupi/setmpin/model/UpiPluginAOTPSupportDataModel;", "aotpSupportDataModel", "", "format", "timestamp", "LEj/N1vNRFSd;", "mPinDetails", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "userUpiDetails", "", "wsnPLH", "(Lnet/one97/paytm/pluginupi/setmpin/model/UpiPluginAOTPSupportDataModel;Ljava/lang/String;Ljava/lang/String;LEj/N1vNRFSd;Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;)V", "Lkotlinx/coroutines/flow/HicDZW;", "Lnet/one97/paytm/upi/onboarding/profile/setpin/model/viewmodel/AAnYcst;", "Lnet/one97/paytm/pluginupi/common/model/AAnYcst;", "mdZSo", "(Lnet/one97/paytm/pluginupi/setmpin/model/UpiPluginAOTPSupportDataModel;LEj/N1vNRFSd;Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/HicDZW;", "njNibPNp", "Lnet/one97/paytm/pluginupi/common/repository/HicDZW;", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/ROakya;", "vo5p9AUA", "Landroidx/lifecycle/AfGFIA;", "_state", "Landroidx/lifecycle/ZKBAd;", "gmzPK", "Landroidx/lifecycle/ZKBAd;", "pRC4y", "()Landroidx/lifecycle/ZKBAd;", "state", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiSetMPinResultViewModel extends androidx.lifecycle.Q5YIo {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd state;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final net.one97.paytm.pluginupi.common.repository.HicDZW mUpiProfileRepository;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _state;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UpiSetMPinResultViewModel.this.new AAnYcst(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                UpiSetMPinResultViewModel.this._state.postValue(ROakya.MY3jR.eszJ2B0a);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException(WLAGPlVMjw.YYzZpKpD);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = UpiSetMPinResultViewModel.this.new MY3jR(continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst aAnYcst = (net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst) this.L$0;
            if (aAnYcst instanceof net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.RFQ3AA8) {
                UpiSetMPinResultViewModel.this._state.setValue(ROakya.RFQ3AA8.eszJ2B0a);
            } else {
                if (aAnYcst instanceof net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.C2054AAnYcst) {
                    androidx.lifecycle.AfGFIA afGFIA = UpiSetMPinResultViewModel.this._state;
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY = ((net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.C2054AAnYcst) aAnYcst).aXYSYCVY();
                    afGFIA.setValue(n1vNRFSdAXYSYCVY != null ? new ROakya.AAnYcst(n1vNRFSdAXYSYCVY) : null);
                } else {
                    if (!(aAnYcst instanceof net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.MY3jR)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    androidx.lifecycle.AfGFIA afGFIA2 = UpiSetMPinResultViewModel.this._state;
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY2 = ((net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.MY3jR) aAnYcst).aXYSYCVY();
                    afGFIA2.setValue(n1vNRFSdAXYSYCVY2 != null ? new ROakya.AAnYcst(n1vNRFSdAXYSYCVY2) : null);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ UpiPluginAOTPSupportDataModel $aotpSupportDataModel;
        final /* synthetic */ String $format;
        final /* synthetic */ Ej.N1vNRFSd $mPinDetails;
        final /* synthetic */ String $timestamp;
        final /* synthetic */ net.one97.paytm.pluginupi.common.model.ItX6BnZf $userUpiDetails;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR {
            public final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi eszJ2B0a;

            public MY3jR(kotlinx.coroutines.channels.JmXmcSi jmXmcSi) {
                this.eszJ2B0a = jmXmcSi;
            }

            @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa response) {
                Intrinsics.checkNotNullParameter(response, "response");
                if (response instanceof net.one97.paytm.pluginupi.common.model.AAnYcst) {
                    net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) response;
                    if (aAnYcst.isSuccess() && StringsKt.equals(aAnYcst.getResponse(), "0", true)) {
                        this.eszJ2B0a.eLbhX59K(new net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.RFQ3AA8(response));
                    } else {
                        this.eszJ2B0a.eLbhX59K(new net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.C2054AAnYcst(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(aAnYcst.getResponse(), aAnYcst.getMessage())));
                    }
                }
                kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(this.eszJ2B0a.getChannel(), null, 1, null);
            }

            @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.eszJ2B0a.eLbhX59K(new net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.MY3jR(error));
                kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(this.eszJ2B0a.getChannel(), null, 1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel, String str, String str2, Ej.N1vNRFSd n1vNRFSd, net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$aotpSupportDataModel = upiPluginAOTPSupportDataModel;
            this.$format = str;
            this.$timestamp = str2;
            this.$mPinDetails = n1vNRFSd;
            this.$userUpiDetails = itX6BnZf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(kotlinx.coroutines.channels.JmXmcSi jmXmcSi) {
            kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi.getChannel(), null, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = UpiSetMPinResultViewModel.this.new RFQ3AA8(this.$aotpSupportDataModel, this.$format, this.$timestamp, this.$mPinDetails, this.$userUpiDetails, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final kotlinx.coroutines.channels.JmXmcSi jmXmcSi;
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd("Something went wrong, please try again after some time");
                try {
                    UpiSetMPinResultViewModel.this.mUpiProfileRepository.bsO5Vo(this.$aotpSupportDataModel.getAotpRequestId(), this.$aotpSupportDataModel.getSetPinRequestId(), this.$format, this.$timestamp, this.$mPinDetails, this.$userUpiDetails, new MY3jR(jmXmcSi), "");
                    Function0 function0 = new Function0() { // from class: net.one97.paytm.upi.onboarding.profile.adhaar.presentation.VaiTyLF
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UpiSetMPinResultViewModel.RFQ3AA8.invokeSuspend$lambda$0(jmXmcSi);
                        }
                    };
                    this.L$0 = jmXmcSi;
                    this.L$1 = n1vNRFSd2;
                    this.label = 1;
                    if (kotlinx.coroutines.channels.O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception unused) {
                    n1vNRFSd = n1vNRFSd2;
                    jmXmcSi.eLbhX59K(new net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.MY3jR(n1vNRFSd));
                    kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi.getChannel(), null, 1, null);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) this.L$1;
                jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception unused2) {
                    jmXmcSi.eLbhX59K(new net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.MY3jR(n1vNRFSd));
                    kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi.getChannel(), null, 1, null);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public UpiSetMPinResultViewModel(net.one97.paytm.pluginupi.common.repository.HicDZW mUpiProfileRepository) {
        Intrinsics.checkNotNullParameter(mUpiProfileRepository, "mUpiProfileRepository");
        this.mUpiProfileRepository = mUpiProfileRepository;
        androidx.lifecycle.AfGFIA afGFIA = new androidx.lifecycle.AfGFIA();
        this._state = afGFIA;
        this.state = afGFIA;
    }

    public final kotlinx.coroutines.flow.HicDZW mdZSo(UpiPluginAOTPSupportDataModel aotpSupportDataModel, Ej.N1vNRFSd mPinDetails, net.one97.paytm.pluginupi.common.model.ItX6BnZf userUpiDetails, String format, String timestamp) {
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new RFQ3AA8(aotpSupportDataModel, format, timestamp, mPinDetails, userUpiDetails, null));
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final androidx.lifecycle.ZKBAd getState() {
        return this.state;
    }

    public final void wsnPLH(UpiPluginAOTPSupportDataModel aotpSupportDataModel, String format, String timestamp, Ej.N1vNRFSd mPinDetails, net.one97.paytm.pluginupi.common.model.ItX6BnZf userUpiDetails) {
        Intrinsics.checkNotNullParameter(aotpSupportDataModel, "aotpSupportDataModel");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(mPinDetails, "mPinDetails");
        if (userUpiDetails != null) {
            userUpiDetails.setVpa(aotpSupportDataModel.getVpa());
        }
        if (userUpiDetails != null) {
            kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.hOK23P5(kotlinx.coroutines.flow.Lx1jI.rrOpSI(mdZSo(aotpSupportDataModel, mPinDetails, userUpiDetails, format, timestamp), new MY3jR(null)), new AAnYcst(null)), androidx.lifecycle.CuakH3s9.eszJ2B0a(this));
        }
    }
}
