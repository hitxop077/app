package net.one97.paytm.upi.onboarding.profile.viewmodel;

import Mj.UpiBankPspDetail;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.setmpin.usecases.UpiPluginChangePinUseCase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u000278B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020 0$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\"R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020*0$8\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(R\"\u00106\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00069"}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/viewmodel/UpiSetMPINViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/pluginupi/setmpin/usecases/UpiPluginChangePinUseCase;", "changePinUseCase", "<init>", "(Lnet/one97/paytm/pluginupi/setmpin/usecases/UpiPluginChangePinUseCase;)V", "LMj/AXWzg4r;", "selectedBankAccount", "", "flowName", "sourceScreenName", "", "vZ7b2", "(LMj/AXWzg4r;Ljava/lang/String;Ljava/lang/String;)Z", "selectedAccRefId", "", "vY04b", "(Ljava/lang/String;)V", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "response", "ueK9oLv", "(Lnet/one97/paytm/pluginupi/common/model/SFMiYa;Ljava/lang/String;)V", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "upiDetails", "n40GqHTQ", "(Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;)V", "njNibPNp", "Lnet/one97/paytm/pluginupi/setmpin/usecases/UpiPluginChangePinUseCase;", "vo5p9AUA", "Ljava/lang/String;", "UPI_SET_PIN_PAGE_API_TAG", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lnet/one97/paytm/upi/onboarding/profile/viewmodel/UpiSetMPINViewModel$AAnYcst;", "gmzPK", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_fetchBankDetails", "Lkotlinx/coroutines/flow/CWlPQz9u;", "zYD7SXW6", "Lkotlinx/coroutines/flow/CWlPQz9u;", "pRC4y", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "fetchBankDetails", "Lnet/one97/paytm/upi/onboarding/profile/viewmodel/UpiSetMPINViewModel$MY3jR;", "xINpNt2d", "_changePinState", "fdmP9GD", "mdZSo", "changePinState", "vskcqLTQ", "Z", "i8UtiT", "()Z", "hk3cm", "(Z)V", "isResponseReceived", "AAnYcst", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiSetMPINViewModel extends Q5YIo {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final CWlPQz9u changePinState;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final ItX6BnZf _fetchBankDetails;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final UpiPluginChangePinUseCase changePinUseCase;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String UPI_SET_PIN_PAGE_API_TAG;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isResponseReceived;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final ItX6BnZf _changePinState;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final CWlPQz9u fetchBankDetails;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {

        /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.viewmodel.UpiSetMPINViewModel$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2059AAnYcst extends AAnYcst {
            public final N1vNRFSd eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2059AAnYcst(N1vNRFSd error) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.eszJ2B0a = error;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C2059AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((C2059AAnYcst) obj).eszJ2B0a);
            }

            public final N1vNRFSd eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Error(error=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AAnYcst {
            public final String aXYSYCVY;
            public final UpiSinglePspBankAccount eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UpiSinglePspBankAccount bank, String vpa) {
                super(null);
                Intrinsics.checkNotNullParameter(bank, "bank");
                Intrinsics.checkNotNullParameter(vpa, "vpa");
                this.eszJ2B0a = bank;
                this.aXYSYCVY = vpa;
            }

            public final String aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MY3jR)) {
                    return false;
                }
                MY3jR mY3jR = (MY3jR) obj;
                return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
            }

            public final UpiSinglePspBankAccount eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
            }

            public String toString() {
                return "BankDetailsFound(bank=" + this.eszJ2B0a + ", vpa=" + this.aXYSYCVY + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends AAnYcst {
            public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

            public RFQ3AA8() {
                super(null);
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements JQAVH {
        public final /* synthetic */ String aXYSYCVY;

        public LNd998w(String str) {
            this.aXYSYCVY = str;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (UpiSetMPINViewModel.this.getIsResponseReceived()) {
                return;
            }
            UpiSetMPINViewModel.this.hk3cm(true);
            UpiSetMPINViewModel.this.ueK9oLv(sFMiYa, this.aXYSYCVY);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(N1vNRFSd n1vNRFSd) {
            if (UpiSetMPINViewModel.this.getIsResponseReceived()) {
                return;
            }
            UpiSetMPINViewModel.this.hk3cm(true);
            ItX6BnZf itX6BnZf = UpiSetMPINViewModel.this._fetchBankDetails;
            if (n1vNRFSd == null) {
                n1vNRFSd = new N1vNRFSd();
            }
            itX6BnZf.setValue(new AAnYcst.C2059AAnYcst(n1vNRFSd));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends MY3jR {
            public static final AAnYcst eszJ2B0a = new AAnYcst();

            public AAnYcst() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends MY3jR {
            public static final LNd998w eszJ2B0a = new LNd998w();

            public LNd998w() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.viewmodel.UpiSetMPINViewModel$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2060MY3jR extends MY3jR {
            public static final C2060MY3jR eszJ2B0a = new C2060MY3jR();

            public C2060MY3jR() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends MY3jR {
            public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

            public N1vNRFSd() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends MY3jR {
            public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.eszJ2B0a = error;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
            }

            public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public int hashCode() {
                return this.eszJ2B0a.hashCode();
            }

            public String toString() {
                return "Error(error=" + this.eszJ2B0a + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends MY3jR {
            public static final XbU7b eszJ2B0a = new XbU7b();

            public XbU7b() {
                super(null);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ net.one97.paytm.pluginupi.common.model.ItX6BnZf $upiDetails;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$upiDetails = itX6BnZf;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UpiSetMPINViewModel.this.new RFQ3AA8(this.$upiDetails, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object rfq3aa8;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UpiPluginChangePinUseCase upiPluginChangePinUseCase = UpiSetMPINViewModel.this.changePinUseCase;
                net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf = this.$upiDetails;
                this.label = 1;
                obj = upiPluginChangePinUseCase.rjljd6i(itX6BnZf, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            net.one97.paytm.pluginupi.common.network.JQAVH jqavh = (net.one97.paytm.pluginupi.common.network.JQAVH) obj;
            if (jqavh instanceof net.one97.paytm.pluginupi.common.network.JQAVH.AAnYcst) {
                UpiSetMPINViewModel.this._changePinState.setValue(MY3jR.N1vNRFSd.eszJ2B0a);
            } else if (jqavh instanceof net.one97.paytm.pluginupi.common.network.JQAVH.RFQ3AA8) {
                Boolean bool = (Boolean) ((net.one97.paytm.pluginupi.common.network.JQAVH.RFQ3AA8) jqavh).eszJ2B0a();
                if (bool != null ? bool.booleanValue() : false) {
                    UpiSetMPINViewModel.this._changePinState.setValue(MY3jR.XbU7b.eszJ2B0a);
                } else {
                    UpiSetMPINViewModel.this._changePinState.setValue(new MY3jR.RFQ3AA8(new N1vNRFSd()));
                }
            } else {
                if (!(jqavh instanceof net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR)) {
                    throw new NoWhenBranchMatchedException();
                }
                net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR mY3jR = (net.one97.paytm.pluginupi.common.network.JQAVH.MY3jR) jqavh;
                N1vNRFSd n1vNRFSdAXYSYCVY = mY3jR.aXYSYCVY();
                String str = n1vNRFSdAXYSYCVY != null ? n1vNRFSdAXYSYCVY.getmErrorCode() : null;
                ItX6BnZf itX6BnZf2 = UpiSetMPINViewModel.this._changePinState;
                if (Boxing.boxInt(1006).equals(str)) {
                    rfq3aa8 = MY3jR.AAnYcst.eszJ2B0a;
                } else {
                    if (str == null) {
                        str = "";
                    }
                    if (Gyx10a.ydGaB1bU(str)) {
                        rfq3aa8 = MY3jR.C2060MY3jR.eszJ2B0a;
                    } else {
                        N1vNRFSd n1vNRFSdAXYSYCVY2 = mY3jR.aXYSYCVY();
                        if (n1vNRFSdAXYSYCVY2 == null) {
                            n1vNRFSdAXYSYCVY2 = new N1vNRFSd();
                        }
                        rfq3aa8 = new MY3jR.RFQ3AA8(n1vNRFSdAXYSYCVY2);
                    }
                }
                itX6BnZf2.setValue(rfq3aa8);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public UpiSetMPINViewModel(UpiPluginChangePinUseCase changePinUseCase) {
        Intrinsics.checkNotNullParameter(changePinUseCase, "changePinUseCase");
        this.changePinUseCase = changePinUseCase;
        this.UPI_SET_PIN_PAGE_API_TAG = "SetMPINPage";
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(AAnYcst.RFQ3AA8.eszJ2B0a);
        this._fetchBankDetails = itX6BnZfEszJ2B0a;
        this.fetchBankDetails = itX6BnZfEszJ2B0a;
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(MY3jR.LNd998w.eszJ2B0a);
        this._changePinState = itX6BnZfEszJ2B0a2;
        this.changePinState = itX6BnZfEszJ2B0a2;
    }

    public final void hk3cm(boolean z10) {
        this.isResponseReceived = z10;
    }

    /* JADX INFO: renamed from: i8UtiT, reason: from getter */
    public final boolean getIsResponseReceived() {
        return this.isResponseReceived;
    }

    /* JADX INFO: renamed from: mdZSo, reason: from getter */
    public final CWlPQz9u getChangePinState() {
        return this.changePinState;
    }

    public final void n40GqHTQ(net.one97.paytm.pluginupi.common.model.ItX6BnZf upiDetails) {
        Intrinsics.checkNotNullParameter(upiDetails, "upiDetails");
        O0DWnU.eszJ2B0a("ChangePinTag", "handleChangePin");
        this._changePinState.setValue(MY3jR.N1vNRFSd.eszJ2B0a);
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new RFQ3AA8(upiDetails, null), 2, null);
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final CWlPQz9u getFetchBankDetails() {
        return this.fetchBankDetails;
    }

    public final void ueK9oLv(SFMiYa response, String selectedAccRefId) {
        String vpa;
        UpiProfileDetail upiProfileDetail;
        UpiSinglePspBankAccount primaryInstrument;
        UpiBankPspDetail pspLinkedAccount;
        UpiProfileDetail upiProfileDetail2;
        Intrinsics.checkNotNullParameter(selectedAccRefId, "selectedAccRefId");
        if (!(response instanceof UpiMultiPspProfileResponse)) {
            this._fetchBankDetails.setValue(new AAnYcst.C2059AAnYcst(new N1vNRFSd("Profile Api Response is Invalid")));
            return;
        }
        UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) response;
        if (!StringsKt.equals("success", upiMultiPspProfileResponse.getStatus(), true)) {
            this._fetchBankDetails.setValue(new AAnYcst.C2059AAnYcst(new N1vNRFSd("Profile Api Response is Null")));
            return;
        }
        if (upiMultiPspProfileResponse.getUpiRespDetails() == null) {
            this._fetchBankDetails.setValue(new AAnYcst.C2059AAnYcst(new N1vNRFSd("Bank Not Found")));
            return;
        }
        UpiRespDetails upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails();
        UpiSinglePspBankAccount singlePspInstrumentByAccRefId = (upiRespDetails == null || (upiProfileDetail2 = upiRespDetails.getUpiProfileDetail()) == null) ? null : upiProfileDetail2.getSinglePspInstrumentByAccRefId(selectedAccRefId);
        UpiRespDetails upiRespDetails2 = upiMultiPspProfileResponse.getUpiRespDetails();
        if (upiRespDetails2 == null || (upiProfileDetail = upiRespDetails2.getUpiProfileDetail()) == null || (primaryInstrument = upiProfileDetail.getPrimaryInstrument()) == null || (pspLinkedAccount = primaryInstrument.getPspLinkedAccount()) == null || (vpa = pspLinkedAccount.getVpa()) == null) {
            vpa = "";
        }
        if (singlePspInstrumentByAccRefId != null) {
            this._fetchBankDetails.setValue(new AAnYcst.MY3jR(singlePspInstrumentByAccRefId, vpa));
        } else {
            this._fetchBankDetails.setValue(new AAnYcst.C2059AAnYcst(new N1vNRFSd("Bank Not Found")));
        }
    }

    public final void vY04b(String selectedAccRefId) {
        Intrinsics.checkNotNullParameter(selectedAccRefId, "selectedAccRefId");
        this.isResponseReceived = false;
        Vj.MY3jR.zDWsfFRp(null, null).dUI84();
        Vj.MY3jR.zDWsfFRp(null, null).oZ7qYn(new LNd998w(selectedAccRefId), this.UPI_SET_PIN_PAGE_API_TAG, "");
    }

    public final boolean vZ7b2(UpiSinglePspBankAccount selectedBankAccount, String flowName, String sourceScreenName) {
        UpiBankPspDetail pspLinkedAccount;
        String pspName;
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(sourceScreenName, "sourceScreenName");
        if (selectedBankAccount == null || (pspLinkedAccount = selectedBankAccount.getPspLinkedAccount()) == null || (pspName = pspLinkedAccount.getPspName()) == null) {
            return false;
        }
        return Intrinsics.areEqual(Zj.LNd998w.eszJ2B0a.ivfTYNl(pspName, flowName, sourceScreenName), Boolean.TRUE);
    }
}
