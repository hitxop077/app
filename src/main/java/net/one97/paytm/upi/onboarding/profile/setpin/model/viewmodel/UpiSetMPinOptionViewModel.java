package net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel;

import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import Nj.UpiRefreshAccountResponse;
import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.JQAVH;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.ItX6BnZf;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pluginupi.setmpin.model.UpiPluginAOTPSupportDataModel;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.Lx1jI;
import net.one97.paytm.upi.common.util.UpiSetPinHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ;2\u00020\u0001:\u0001<B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010 \u001a\u00020\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b \u0010!J9\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001a2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00102\b\u0010$\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020%2\u0006\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020%2\u0006\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010)J\u0017\u0010+\u001a\u00020%2\u0006\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R(\u0010:\u001a\b\u0012\u0004\u0012\u00020/038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006="}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/setpin/model/viewmodel/UpiSetMPinOptionViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/upi/onboarding/profile/setpin/model/usecase/MY3jR;", "setMPinOptionUseCases", "<init>", "(Lnet/one97/paytm/upi/onboarding/profile/setpin/model/usecase/MY3jR;)V", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "userUpiDetails", "", "operationType", "", "wsnPLH", "(Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "format", "", "isRememberOldPinFlow", "pRC4y", "(Landroid/content/Context;Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;Ljava/lang/String;Z)V", "upiDetails", "pYrsb", "(Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;)V", "maskedAccountNumber", "ueK9oLv", "(Ljava/lang/String;)Ljava/lang/String;", "", "Lnet/one97/paytm/pluginupi/common/model/Gyx10a;", "credentialsList", "Lnet/one97/paytm/pluginupi/setmpin/model/UpiPluginAOTPSupportDataModel;", "aotpSupportDataModel", "mUserUpiDetails", "mdZSo", "(Ljava/util/List;Lnet/one97/paytm/pluginupi/setmpin/model/UpiPluginAOTPSupportDataModel;Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;)V", Constants.EVENTS_BANK_NAME, "debitCardFlag", "aadharFlag", "Lbo/MY3jR;", "hk3cm", "(Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/util/List;", "vY04b", "(Ljava/lang/String;)Lbo/MY3jR;", "vZ7b2", "i8UtiT", "njNibPNp", "Lnet/one97/paytm/upi/onboarding/profile/setpin/model/usecase/MY3jR;", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/upi/onboarding/profile/setpin/model/viewmodel/MY3jR;", "vo5p9AUA", "Landroidx/lifecycle/AfGFIA;", "_optionScreenEvent", "Landroidx/lifecycle/ZKBAd;", "gmzPK", "Landroidx/lifecycle/ZKBAd;", "p5ixf7A", "()Landroidx/lifecycle/ZKBAd;", "setOptionScreenEvent", "(Landroidx/lifecycle/ZKBAd;)V", "optionScreenEvent", "zYD7SXW6", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiSetMPinOptionViewModel extends Q5YIo {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ZKBAd optionScreenEvent;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final net.one97.paytm.upi.onboarding.profile.setpin.model.usecase.MY3jR setMPinOptionUseCases;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AfGFIA _optionScreenEvent;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = UpiSetMPinOptionViewModel.this.new AAnYcst(continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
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
                AfGFIA afGFIA = UpiSetMPinOptionViewModel.this._optionScreenEvent;
                UpiRefreshAccountResponse upiRefreshAccountResponse = (UpiRefreshAccountResponse) ((net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.RFQ3AA8) aAnYcst).eszJ2B0a();
                afGFIA.setValue(upiRefreshAccountResponse != null ? new MY3jR.RFQ3AA8(upiRefreshAccountResponse) : null);
            } else if (aAnYcst instanceof net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.C2054AAnYcst) {
                AfGFIA afGFIA2 = UpiSetMPinOptionViewModel.this._optionScreenEvent;
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY = ((net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.C2054AAnYcst) aAnYcst).aXYSYCVY();
                afGFIA2.setValue(n1vNRFSdAXYSYCVY != null ? new MY3jR.XbU7b(n1vNRFSdAXYSYCVY) : null);
            } else {
                if (!(aAnYcst instanceof net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.MY3jR)) {
                    throw new NoWhenBranchMatchedException();
                }
                AfGFIA afGFIA3 = UpiSetMPinOptionViewModel.this._optionScreenEvent;
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY2 = ((net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst.MY3jR) aAnYcst).aXYSYCVY();
                afGFIA3.setValue(n1vNRFSdAXYSYCVY2 != null ? new MY3jR.XbU7b(n1vNRFSdAXYSYCVY2) : null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(net.one97.paytm.upi.onboarding.profile.setpin.model.viewmodel.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function3 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UpiSetMPinOptionViewModel.this._optionScreenEvent.postValue(new MY3jR.LNd998w(false));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            return UpiSetMPinOptionViewModel.this.new LNd998w(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements GU39Hcg.MY3jR {
        public N1vNRFSd() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa response) {
            Intrinsics.checkNotNullParameter(response, "response");
            UpiSetMPinOptionViewModel.this._optionScreenEvent.setValue(new MY3jR.LNd998w(false));
            O0DWnU.aXYSYCVY("CHANGE_PIN_L", "PIN CHange successfull");
            if (!(response instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                O0DWnU.aXYSYCVY("CHANGE_PIN_L", "PIN CHange FAIL");
                UpiSetMPinOptionViewModel.this._optionScreenEvent.setValue(new MY3jR.C2055MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("", "")));
                return;
            }
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) response;
            if (aAnYcst.isSuccess() && Intrinsics.areEqual("0", aAnYcst.getResponse())) {
                O0DWnU.aXYSYCVY("CHANGE_PIN_L", "PIN CHange successfull");
                UpiSetMPinOptionViewModel.this._optionScreenEvent.setValue(MY3jR.AAnYcst.eszJ2B0a);
            } else {
                O0DWnU.aXYSYCVY("CHANGE_PIN_L", "PIN CHange FAIL");
                UpiSetMPinOptionViewModel.this._optionScreenEvent.setValue(new MY3jR.C2055MY3jR(new net.one97.paytm.pluginupi.common.network.N1vNRFSd(aAnYcst.getResponse(), aAnYcst.getMessage())));
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
            Intrinsics.checkNotNullParameter(error, "error");
            O0DWnU.aXYSYCVY("CHANGE_PIN_L", "PIN CHange FAIL ERROR");
            UpiSetMPinOptionViewModel.this._optionScreenEvent.setValue(new MY3jR.LNd998w(false));
            UpiSetMPinOptionViewModel.this._optionScreenEvent.setValue(new MY3jR.C2055MY3jR(error));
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
            return UpiSetMPinOptionViewModel.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UpiSetMPinOptionViewModel.this._optionScreenEvent.postValue(new MY3jR.LNd998w(true));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public UpiSetMPinOptionViewModel(net.one97.paytm.upi.onboarding.profile.setpin.model.usecase.MY3jR setMPinOptionUseCases) {
        Intrinsics.checkNotNullParameter(setMPinOptionUseCases, "setMPinOptionUseCases");
        this.setMPinOptionUseCases = setMPinOptionUseCases;
        AfGFIA afGFIA = new AfGFIA();
        this._optionScreenEvent = afGFIA;
        this.optionScreenEvent = afGFIA;
    }

    public static /* synthetic */ void n40GqHTQ(UpiSetMPinOptionViewModel upiSetMPinOptionViewModel, Context context, ItX6BnZf itX6BnZf, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        upiSetMPinOptionViewModel.pRC4y(context, itX6BnZf, str, z10);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    public final List hk3cm(String bankName, ItX6BnZf userUpiDetails, Boolean debitCardFlag, Boolean aadharFlag) {
        UpiSinglePspBankAccount selectedBankAccount;
        List listPfHToxF = UpiGTMLoader.pv6OM().pfHToxF("upi_plugin_set_pin_option_order", CollectionsKt.listOf((Object[]) new String[]{"DEBIT_CARD", "AADHAAR"}));
        ArrayList arrayList = new ArrayList();
        if (!listPfHToxF.contains("AADHAAR") || !listPfHToxF.contains("DEBIT_CARD")) {
            listPfHToxF.clear();
            listPfHToxF.addAll(CollectionsKt.listOf((Object[]) new String[]{"DEBIT_CARD", "AADHAAR"}));
        }
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.areEqual(aadharFlag, bool) && Intrinsics.areEqual(debitCardFlag, bool)) {
            listPfHToxF.clear();
            listPfHToxF.addAll(CollectionsKt.listOf((Object[]) new String[]{"DEBIT_CARD", "AADHAAR"}));
        }
        int size = listPfHToxF.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = (String) listPfHToxF.get(i10);
            if (Intrinsics.areEqual(str, "AADHAAR")) {
                arrayList.add(vY04b(bankName));
            } else if (Intrinsics.areEqual(str, "DEBIT_CARD")) {
                if (debitCardFlag == null) {
                    UpiSinglePspBankAccount selectedBankAccount2 = userUpiDetails.getSelectedBankAccount();
                    if (Intrinsics.areEqual(selectedBankAccount2 != null ? selectedBankAccount2.getAccountType() : null, "CREDIT")) {
                        arrayList.add(i8UtiT(bankName));
                    } else {
                        arrayList.add(vZ7b2(bankName));
                    }
                } else if (debitCardFlag.booleanValue()) {
                    selectedBankAccount = userUpiDetails.getSelectedBankAccount();
                    if (Intrinsics.areEqual(selectedBankAccount != null ? selectedBankAccount.getAccountType() : null, "CREDIT")) {
                        arrayList.add(i8UtiT(bankName));
                    } else {
                        arrayList.add(vZ7b2(bankName));
                    }
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    if (Intrinsics.areEqual(aadharFlag, bool2) && Intrinsics.areEqual(debitCardFlag, bool2)) {
                        selectedBankAccount = userUpiDetails.getSelectedBankAccount();
                        if (Intrinsics.areEqual(selectedBankAccount != null ? selectedBankAccount.getAccountType() : null, "CREDIT")) {
                            arrayList.add(i8UtiT(bankName));
                        } else {
                            arrayList.add(vZ7b2(bankName));
                        }
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            ((p057bo.MY3jR) arrayList.get(0)).dUI84(UpiGTMLoader.pv6OM().tLvuDX9().booleanValue());
        }
        return arrayList;
    }

    public final p057bo.MY3jR i8UtiT(String bankName) {
        return new p057bo.MY3jR(Gyx10a.option_3_header, Gyx10a.option_3_details_cc, Lx1jI.ic_debit_card_aotp, false, p057bo.AAnYcst.CREDIT_CARD, bankName, 8, null);
    }

    public final void mdZSo(List credentialsList, UpiPluginAOTPSupportDataModel aotpSupportDataModel, ItX6BnZf mUserUpiDetails) {
        Ej.N1vNRFSd n1vNRFSd = new Ej.N1vNRFSd();
        Iterator it2 = credentialsList.iterator();
        while (it2.hasNext()) {
            net.one97.paytm.pluginupi.common.model.Gyx10a gyx10a = (net.one97.paytm.pluginupi.common.model.Gyx10a) it2.next();
            if (StringsKt.equals(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN, gyx10a.getSubtype(), true)) {
                n1vNRFSd.setOldMpin(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
            } else if (StringsKt.equals("NMPIN", gyx10a.getSubtype(), true)) {
                n1vNRFSd.setNewMpin(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
            }
        }
        this.setMPinOptionUseCases.aXYSYCVY().oZ7qYn(aotpSupportDataModel.getSetPinRequestId(), n1vNRFSd, mUserUpiDetails, new N1vNRFSd(), "", "");
    }

    /* JADX INFO: renamed from: p5ixf7A, reason: from getter */
    public final ZKBAd getOptionScreenEvent() {
        return this.optionScreenEvent;
    }

    public final void pRC4y(Context context, ItX6BnZf userUpiDetails, String format, boolean isRememberOldPinFlow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(format, "format");
        UpiSetPinHelper upiSetPinHelperEszJ2B0a = new UpiSetPinHelper.AAnYcst(context, new XbU7b(userUpiDetails)).eLbhX59K(UpiSetMPinOptionViewModel.class.getName()).zDWsfFRp(UpiSetMPinOptionViewModel.class.getName()).ivfTYNl(userUpiDetails).aXYSYCVY(1).eszJ2B0a();
        String strFIz14cTt = ZTkvew3.fIz14cTt();
        String strMTWLV = UpiUtilsKT.mTWLV(System.currentTimeMillis());
        Intrinsics.checkNotNull(strFIz14cTt);
        upiSetPinHelperEszJ2B0a.sMxPLer(new UpiPluginAOTPSupportDataModel(format, "", SDKConstants.TYPE_BANK, strMTWLV, strFIz14cTt, "", false, false, "", isRememberOldPinFlow, 192, null));
    }

    public final void pYrsb(ItX6BnZf upiDetails) {
        UpiBankPspDetail pspLinkedAccount;
        Boolean boolIsAOTPSupportedOnBank;
        Boolean setMpinViaDebit;
        UpiBankPspDetail pspLinkedAccount2;
        Intrinsics.checkNotNullParameter(upiDetails, "upiDetails");
        UpiSinglePspBankAccount selectedBankAccount = upiDetails.getSelectedBankAccount();
        String bank = selectedBankAccount != null ? selectedBankAccount.getBank() : null;
        if (bank == null) {
            bank = "";
        }
        String str = bank;
        UpiSinglePspBankAccount selectedBankAccount2 = upiDetails.getSelectedBankAccount();
        String strUeK9oLv = ueK9oLv(selectedBankAccount2 != null ? selectedBankAccount2.getMaskedAccountNumber() : null);
        UpiSinglePspBankAccount selectedBankAccount3 = upiDetails.getSelectedBankAccount();
        boolean zBooleanValue = false;
        boolean zIsMpinSet = (selectedBankAccount3 == null || (pspLinkedAccount2 = selectedBankAccount3.getPspLinkedAccount()) == null) ? false : pspLinkedAccount2.isMpinSet();
        Boolean boolAkPTh9t = UpiGTMLoader.pv6OM().akPTh9t();
        UpiSinglePspBankAccount selectedBankAccount4 = upiDetails.getSelectedBankAccount();
        if (selectedBankAccount4 != null) {
            selectedBankAccount4.getMaskedAccountNumber();
        }
        if (!boolAkPTh9t.booleanValue()) {
            List listHk3cm = hk3cm(str, upiDetails, null, null);
            this._optionScreenEvent.setValue(new MY3jR.N1vNRFSd(str, strUeK9oLv, listHk3cm, (p057bo.MY3jR) CollectionsKt.first(listHk3cm), zIsMpinSet));
            return;
        }
        UpiSinglePspBankAccount selectedBankAccount5 = upiDetails.getSelectedBankAccount();
        boolean zBooleanValue2 = (selectedBankAccount5 == null || (setMpinViaDebit = selectedBankAccount5.getSetMpinViaDebit()) == null) ? false : setMpinViaDebit.booleanValue();
        UpiSinglePspBankAccount selectedBankAccount6 = upiDetails.getSelectedBankAccount();
        if (selectedBankAccount6 != null && (pspLinkedAccount = selectedBankAccount6.getPspLinkedAccount()) != null && (boolIsAOTPSupportedOnBank = pspLinkedAccount.isAOTPSupportedOnBank()) != null) {
            zBooleanValue = boolIsAOTPSupportedOnBank.booleanValue();
        }
        List listHk3cm2 = hk3cm(str, upiDetails, Boolean.valueOf(zBooleanValue2), Boolean.valueOf(zBooleanValue));
        this._optionScreenEvent.setValue(new MY3jR.N1vNRFSd(str, strUeK9oLv, listHk3cm2, (p057bo.MY3jR) CollectionsKt.first(listHk3cm2), zIsMpinSet));
    }

    public final String ueK9oLv(String maskedAccountNumber) {
        if (maskedAccountNumber == null) {
            maskedAccountNumber = "";
        }
        String strTakeLast = StringsKt.takeLast(maskedAccountNumber, 4);
        if (strTakeLast.length() != 4) {
            return maskedAccountNumber;
        }
        for (int i10 = 0; i10 < strTakeLast.length(); i10++) {
            if (!Character.isDigit(strTakeLast.charAt(i10))) {
                return maskedAccountNumber;
            }
        }
        return "- " + strTakeLast;
    }

    public final p057bo.MY3jR vY04b(String bankName) {
        return new p057bo.MY3jR(Gyx10a.option_1_header, Gyx10a.option_1_details, Lx1jI.ic_upi_aotp_aadhar, false, p057bo.AAnYcst.AADHAAR, bankName, 8, null);
    }

    public final p057bo.MY3jR vZ7b2(String bankName) {
        return new p057bo.MY3jR(Gyx10a.option_2_header, Gyx10a.option_2_details, Lx1jI.ic_debit_card_aotp, false, p057bo.AAnYcst.DEBIT_CARD, bankName, 8, null);
    }

    public final void wsnPLH(ItX6BnZf userUpiDetails, String operationType) {
        Intrinsics.checkNotNullParameter(userUpiDetails, "userUpiDetails");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        O0DWnU.eszJ2B0a("AOTP:PinResetOptionViewModel", "callRefreshAccountApi with operationType: " + operationType);
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.m7KrVcu(kotlinx.coroutines.flow.Lx1jI.hOK23P5(kotlinx.coroutines.flow.Lx1jI.rrOpSI(this.setMPinOptionUseCases.eszJ2B0a(userUpiDetails, operationType), new AAnYcst(null)), new RFQ3AA8(null)), new LNd998w(null)), CuakH3s9.eszJ2B0a(this));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements net.one97.paytm.upi.common.util.ZKBAd {
        public final /* synthetic */ ItX6BnZf aXYSYCVY;

        public XbU7b(ItX6BnZf itX6BnZf) {
            this.aXYSYCVY = itX6BnZf;
        }

        @Override // net.one97.paytm.upi.common.util.ZKBAd
        public void aXYSYCVY() {
            UpiSetMPinOptionViewModel.this._optionScreenEvent.setValue(new MY3jR.LNd998w(false));
        }

        @Override // net.one97.paytm.upi.common.util.ZKBAd
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
            Intrinsics.checkNotNullParameter(error, "error");
        }

        @Override // net.one97.paytm.upi.common.util.ZKBAd
        public void onRequestStart() {
            UpiSetMPinOptionViewModel.this._optionScreenEvent.setValue(new MY3jR.LNd998w(true));
        }

        @Override // net.one97.paytm.upi.common.util.ZKBAd
        public void zDWsfFRp(List credentialsList, UpiPluginAOTPSupportDataModel aotpSupportDataModel) {
            Intrinsics.checkNotNullParameter(credentialsList, "credentialsList");
            Intrinsics.checkNotNullParameter(aotpSupportDataModel, "aotpSupportDataModel");
            UpiSetMPinOptionViewModel.this._optionScreenEvent.setValue(new MY3jR.LNd998w(true));
            UpiSetMPinOptionViewModel.this.mdZSo(credentialsList, aotpSupportDataModel, this.aXYSYCVY);
        }

        @Override // net.one97.paytm.upi.common.util.ZKBAd
        public void eLbhX59K() {
        }

        @Override // net.one97.paytm.upi.common.util.ZKBAd
        public void eszJ2B0a() {
        }
    }
}
