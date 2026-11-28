package net.one97.paytm.moneytransfer.eas.helper;

import Vn.PYiNAdIe;
import android.os.Bundle;
import com.google.gson.Gson;
import com.paytm.network.utils.RedirectTrail;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCPulseFlow;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKTransferDetail;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel;
import net.one97.paytm.moneytransfer.eas.model.ContactDetail;
import net.one97.paytm.moneytransfer.eas.model.VPADetails;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.model.transaction.PaymentCombinationAPIResponse;
import net.one97.paytm.pluginupi.common.model.transaction.QChIE25g;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import org.json.JSONObject;
import p664vo.MTRequesterWrapper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(net.one97.paytm.moneytransfer.eas.model.SFMiYa sFMiYa);

        void eszJ2B0a(net.one97.paytm.moneytransfer.eas.model.SFMiYa sFMiYa);
    }

    public static /* synthetic */ BeneficiaryContactPaymentModel dUI84(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, boolean z11, boolean z12, String str7, String str8, boolean z13, String str9, ZTkvew3.AAnYcst aAnYcst, String str10, String str11, String str12, Boolean bool, Integer num, Boolean bool2, Boolean bool3, int i10, Object obj) {
        return eLbhX59K(str, str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "" : str6, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? false : z11, (i10 & 256) != 0 ? false : z12, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str7, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str8, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) == 0 ? z13 : false, (i10 & 4096) != 0 ? null : str9, (i10 & 8192) != 0 ? null : aAnYcst, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) == 0 ? str10 : "", (32768 & i10) != 0 ? null : str11, (i10 & 65536) != 0 ? null : str12, (i10 & 131072) != 0 ? null : bool, (i10 & 262144) != 0 ? null : num, (i10 & 524288) != 0 ? null : bool2, (i10 & 1048576) != 0 ? null : bool3);
    }

    public static final BeneficiaryContactPaymentModel eLbhX59K(String str, String str2, String str3, String str4, String str5, String payeeMobile, boolean z10, boolean z11, boolean z12, String str6, String str7, boolean z13, String str8, ZTkvew3.AAnYcst aAnYcst, String str9, String str10, String str11, Boolean bool, Integer num, Boolean bool2, Boolean bool3) {
        Intrinsics.checkNotNullParameter(payeeMobile, "payeeMobile");
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModel = new BeneficiaryContactPaymentModel();
        String str12 = (str == null || !(StringsKt.contains$default((CharSequence) str, (CharSequence) "@", false, 2, (Object) null) ^ true)) ? null : str;
        if (num != null) {
            beneficiaryContactPaymentModel.rE2D9ww(num.intValue());
        }
        beneficiaryContactPaymentModel.bzHsCEa(new PaymentData(null, null, str6, str7, null, null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, 134217715, null));
        String str13 = null;
        beneficiaryContactPaymentModel.yiLiUsMh(new InstrumentData(null, (str == null || !StringsKt.contains$default((CharSequence) str, (CharSequence) "@", false, 2, (Object) null)) ? null : str, str4, str12, str3, null, 0, str9, str10, str13, null, null, null, null, null, 32353, null));
        beneficiaryContactPaymentModel.oqgjooY(new ReceiverData(str2, str3, str5, null, null, ZTkvew3.egsKh(str2), payeeMobile, null, null, null, null, str11, bool, null, null, null, null, null, null, null, null, null, null, null, null, null, 67102616, null));
        ExtraDataPlugin extraDataPlugin = new ExtraDataPlugin(null, null, false, z13, false, false, null, bool2, null, null, null, null, 0 == true ? 1 : 0, null, null, null, str13, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 2097015, null);
        extraDataPlugin.setDisplayName(str2);
        Boolean bool4 = Boolean.TRUE;
        extraDataPlugin.setVpaEntered(Boolean.valueOf(Intrinsics.areEqual(bool3, bool4)));
        beneficiaryContactPaymentModel.rrOpSI(extraDataPlugin);
        beneficiaryContactPaymentModel.sgCXktTD(Boolean.valueOf(z10));
        beneficiaryContactPaymentModel.gGesuy64(Boolean.valueOf(z11));
        beneficiaryContactPaymentModel.u4hrVG5i(Boolean.valueOf(z12));
        beneficiaryContactPaymentModel.jwHWK(str8);
        beneficiaryContactPaymentModel.oG3PNj(aAnYcst);
        beneficiaryContactPaymentModel.dhljW(Intrinsics.areEqual(bool, bool4));
        return beneficiaryContactPaymentModel;
    }

    public static final BeneficiaryContactPaymentModel eszJ2B0a(PaymentBaseClass paymentBaseClass, Bundle bundle) {
        Integer numZgyCN88q;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModel = new BeneficiaryContactPaymentModel();
        beneficiaryContactPaymentModel.aNB31q(paymentBaseClass, true);
        beneficiaryContactPaymentModel.gGesuy64(Boolean.valueOf(bundle.getBoolean("post_txn_scan_flow")));
        beneficiaryContactPaymentModel.u4hrVG5i(Boolean.valueOf(bundle.getBoolean("post_txn_collect_flow")));
        beneficiaryContactPaymentModel.jwHWK(bundle.getString("selected_payment_mode_identifier"));
        Serializable serializable = bundle.getSerializable("post_txn_flow_identifier");
        beneficiaryContactPaymentModel.oG3PNj(serializable instanceof ZTkvew3.AAnYcst ? (ZTkvew3.AAnYcst) serializable : null);
        beneficiaryContactPaymentModel.r5PETn(bundle.getString("txnErrorCode"));
        beneficiaryContactPaymentModel.sgCXktTD(Boolean.valueOf(ZTkvew3.AAnYcst.ERROR_ON_EAS == beneficiaryContactPaymentModel.getPostTxnFlowIdentifier()));
        beneficiaryContactPaymentModel.dhljW(paymentBaseClass.ceTXybVl());
        ReceiverData receiverDataMK94T = beneficiaryContactPaymentModel.getReceiverData();
        if (receiverDataMK94T != null) {
            receiverDataMK94T.egsKh(Boolean.valueOf(beneficiaryContactPaymentModel.ceTXybVl()));
        }
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModel2 = paymentBaseClass instanceof BeneficiaryContactPaymentModel ? (BeneficiaryContactPaymentModel) paymentBaseClass : null;
        if (beneficiaryContactPaymentModel2 != null && (numZgyCN88q = beneficiaryContactPaymentModel2.getP2pEASMode()) != null) {
            beneficiaryContactPaymentModel.rE2D9ww(numZgyCN88q.intValue());
        }
        return beneficiaryContactPaymentModel;
    }

    public final CollectPaymentModelClass aXYSYCVY(QChIE25g upiPendingRequestModel) {
        Intrinsics.checkNotNullParameter(upiPendingRequestModel, "upiPendingRequestModel");
        return new CollectPaymentModelClass().asrpyB(upiPendingRequestModel);
    }

    public final BeneficiaryContactPaymentModel ivfTYNl(VPADetails vpaDetails) {
        Intrinsics.checkNotNullParameter(vpaDetails, "vpaDetails");
        return dUI84(vpaDetails.getVpa(), vpaDetails.getName(), null, null, null, null, false, false, false, null, null, false, null, null, null, null, null, null, null, null, null, 2097148, null);
    }

    public final p751yo.LNd998w oZ7qYn(MPCChatSourceTracker chatTracker) {
        Intrinsics.checkNotNullParameter(chatTracker, "chatTracker");
        p751yo.LNd998w lNd998w = new p751yo.LNd998w(chatTracker.getName(), chatTracker.getVerticalID());
        MPCPulseFlow pulseFlow = chatTracker.getPulseFlow(PYiNAdIe.eszJ2B0a.x35p4());
        lNd998w.setCategory(pulseFlow.getEventCategory());
        lNd998w.setExtraInfo(chatTracker.getExtraInfo());
        String label1 = pulseFlow.getLabel1();
        if (label1 != null) {
            lNd998w.addLabel(1, label1);
        }
        String label2 = pulseFlow.getLabel2();
        if (label2 != null) {
            lNd998w.addLabel(2, label2);
        }
        String label3 = pulseFlow.getLabel3();
        if (label3 != null) {
            lNd998w.addLabel(3, label3);
        }
        String label4 = pulseFlow.getLabel4();
        if (label4 != null) {
            lNd998w.addLabel(4, label4);
        }
        String label5 = pulseFlow.getLabel5();
        if (label5 != null) {
            lNd998w.addLabel(5, label5);
        }
        String label6 = pulseFlow.getLabel6();
        if (label6 != null) {
            lNd998w.addLabel(6, label6);
        }
        String label7 = pulseFlow.getLabel7();
        if (label7 != null) {
            lNd998w.addLabel(7, label7);
        }
        String label8 = pulseFlow.getLabel8();
        if (label8 != null) {
            lNd998w.addLabel(8, label8);
        }
        return lNd998w;
    }

    /* JADX WARN: Code duplicated, block: B:211:0x040a  */
    /* JADX WARN: Code duplicated, block: B:248:0x0489  */
    public final BeneficiaryContactPaymentModel osx7Pl0E(MTRequesterWrapper requestWrapper, PaymentBaseClass paymentBaseClass) {
        MTSDKTransferDetail transferDetail;
        String customerId;
        String accRefId;
        String mcc;
        String cmId;
        PaymentData paymentDataBsO5Vo;
        ReceiverData receiverData;
        Boolean isSelfTransfer;
        String str;
        String str2;
        boolean z10;
        String vpa;
        ExtraDataPlugin extraDataPluginYxejkub;
        ExtraDataPlugin extraDataPluginYxejkub2;
        PaymentData paymentDataBsO5Vo2;
        InstrumentData instrumentDataMTWLV;
        InstrumentData instrumentDataMTWLV2;
        InstrumentData instrumentDataMTWLV3;
        InstrumentData instrumentDataMTWLV4;
        InstrumentData instrumentDataMTWLV5;
        InstrumentData instrumentDataMTWLV6;
        InstrumentData instrumentDataMTWLV7;
        InstrumentData instrumentDataMTWLV8;
        InstrumentData instrumentDataMTWLV9;
        InstrumentData instrumentDataMTWLV10;
        ReceiverData receiverDataMK94T;
        ReceiverData receiverDataMK94T2;
        ReceiverData receiverDataMK94T3;
        ReceiverData receiverDataMK94T4;
        PaymentData paymentDataBsO5Vo3;
        Intrinsics.checkNotNullParameter(requestWrapper, "requestWrapper");
        MTSDKReceiverDetail receiverDetail = requestWrapper.getReceiverDetail();
        IJRDataModel paymentOption = receiverDetail.getPaymentOption();
        p078cf.MY3jR.MTSDKPaymentInformation c0787MY3jR = paymentOption instanceof p078cf.MY3jR.MTSDKPaymentInformation ? (p078cf.MY3jR.MTSDKPaymentInformation) paymentOption : null;
        if (c0787MY3jR != null) {
            transferDetail = c0787MY3jR.getTransferDetail();
            customerId = transferDetail.getCustomerId();
            if (customerId == null) {
                customerId = "";
            }
            accRefId = transferDetail.getAccRefId();
            cmId = c0787MY3jR.getCmId();
            mcc = (paymentBaseClass == null || (paymentDataBsO5Vo3 = paymentBaseClass.getPaymentData()) == null) ? null : paymentDataBsO5Vo3.getMcc();
        } else {
            transferDetail = receiverDetail.getTransferDetail();
            String customerId2 = receiverDetail.getTransferDetail().getCustomerId();
            customerId = customerId2 == null ? "" : customerId2;
            accRefId = receiverDetail.getTransferDetail().getAccRefId();
            mcc = (paymentBaseClass == null || (paymentDataBsO5Vo = paymentBaseClass.getPaymentData()) == null) ? null : paymentDataBsO5Vo.getMcc();
            cmId = null;
        }
        String str3 = customerId;
        String str4 = mcc;
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModel = new BeneficiaryContactPaymentModel();
        if (paymentBaseClass == null || (receiverData = paymentBaseClass.getReceiverData()) == null) {
            receiverData = new ReceiverData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108863, null);
        }
        beneficiaryContactPaymentModel.rE2D9ww(transferDetail.getTransferMode());
        receiverData.wtGiK9b(receiverDetail.getDisplayName());
        String userVerifiedName = receiverData.getUserVerifiedName();
        if (userVerifiedName == null) {
            userVerifiedName = receiverDetail.getBankingName();
        }
        receiverData.aNB31q(userVerifiedName);
        String bankName = receiverData.getBankName();
        receiverData.rtsRj((bankName == null && (bankName = requestWrapper.getBankName()) == null && (bankName = transferDetail.getBankName()) == null) ? "" : bankName);
        String logo = receiverDetail.getLogo();
        if (logo == null) {
            logo = receiverData.getImageURL();
        }
        receiverData.eImdmIyv(logo);
        receiverData.myMyVU(ZTkvew3.egsKh(receiverDetail.getDisplayName()));
        receiverData.gA0EO(transferDetail.getMobileNumber());
        receiverData.nyeBEo(receiverDetail.isMobileNumberMasked());
        receiverData.n84TFkA9(receiverDetail.getContactBookName());
        if (paymentBaseClass == null || (receiverDataMK94T4 = paymentBaseClass.getReceiverData()) == null || (isSelfTransfer = receiverDataMK94T4.getIsSelfTransfer()) == null) {
            isSelfTransfer = Boolean.FALSE;
        }
        receiverData.egsKh(isSelfTransfer);
        receiverData.z3luKc((paymentBaseClass == null || (receiverDataMK94T3 = paymentBaseClass.getReceiverData()) == null) ? null : receiverDataMK94T3.getReceiverMaxLimit());
        receiverData.fk0tr((paymentBaseClass == null || (receiverDataMK94T2 = paymentBaseClass.getReceiverData()) == null) ? null : receiverDataMK94T2.getReceiverLimitBreachMsg());
        receiverData.sVizei((paymentBaseClass == null || (receiverDataMK94T = paymentBaseClass.getReceiverData()) == null) ? null : receiverDataMK94T.getVerifiedTag());
        String vpa2 = transferDetail.getVpa();
        if (vpa2 == null) {
            vpa2 = (paymentBaseClass == null || (instrumentDataMTWLV10 = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentDataMTWLV10.getReceiverVPA();
        }
        String accountNumber = requestWrapper.getAccountNumber();
        if (accountNumber != null) {
            str = accountNumber;
        } else if (paymentBaseClass == null || (instrumentDataMTWLV9 = paymentBaseClass.getInstrumentData()) == null) {
            str = null;
        } else {
            accountNumber = instrumentDataMTWLV9.getReceiverAccountNumber();
            str = accountNumber;
        }
        String ifsc = requestWrapper.getIfsc();
        if (ifsc == null && (ifsc = transferDetail.getIfsc()) == null) {
            ifsc = (paymentBaseClass == null || (instrumentDataMTWLV8 = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentDataMTWLV8.getReceiverIfsc();
        }
        String bankName2 = requestWrapper.getBankName();
        if (bankName2 == null && (bankName2 = transferDetail.getBankName()) == null) {
            bankName2 = (paymentBaseClass == null || (instrumentDataMTWLV7 = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentDataMTWLV7.getReceiverBankName();
        }
        if (accRefId != null) {
            str2 = accRefId;
        } else if (paymentBaseClass == null || (instrumentDataMTWLV6 = paymentBaseClass.getInstrumentData()) == null) {
            str2 = null;
        } else {
            accRefId = instrumentDataMTWLV6.getReceiverAccountRefId();
            str2 = accRefId;
        }
        ReceiverData receiverData2 = receiverData;
        InstrumentData instrumentData = new InstrumentData(null, vpa2, ifsc, str, bankName2, (paymentBaseClass == null || (instrumentDataMTWLV4 = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentDataMTWLV4.getSelectedSenderInstrument(), 0, str2, str3, null, (paymentBaseClass == null || (instrumentDataMTWLV3 = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentDataMTWLV3.getSelectedReceiverInstrument(), (paymentBaseClass == null || (instrumentDataMTWLV5 = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentDataMTWLV5.getSourceInstruments(), (paymentBaseClass == null || (instrumentDataMTWLV2 = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentDataMTWLV2.getDestinationInstruments(), null, transferDetail.getMerchantId(), 8769, null);
        instrumentData.getReceiverVPA();
        if (paymentBaseClass != null && (instrumentDataMTWLV = paymentBaseClass.getInstrumentData()) != null) {
            instrumentDataMTWLV.getReceiverVPA();
        }
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        PaymentData paymentData = new PaymentData(null, Double.valueOf(upiUtilsKT.zlPyDfl(receiverDetail.getAmount())), String.valueOf(upiUtilsKT.zlPyDfl(receiverDetail.getAmount())), receiverDetail.getComment(), str4, null, null, null, null, null, null, 0L, 0L, 0L, null, null, null, null, (paymentBaseClass == null || (paymentDataBsO5Vo2 = paymentBaseClass.getPaymentData()) == null) ? null : paymentDataBsO5Vo2.getPromoOfferInfo(), null, null, null, null, null, null, null, null, 133955553, null);
        beneficiaryContactPaymentModel.yiLiUsMh(instrumentData);
        beneficiaryContactPaymentModel.oqgjooY(receiverData2);
        beneficiaryContactPaymentModel.bzHsCEa(paymentData);
        beneficiaryContactPaymentModel.htsFy(paymentBaseClass != null ? paymentBaseClass.getSelectedCombination() : null);
        beneficiaryContactPaymentModel.ydGaB1bU(paymentBaseClass != null ? paymentBaseClass.getCombinationMatrix() : null);
        beneficiaryContactPaymentModel.oFBLnx7(paymentBaseClass != null ? paymentBaseClass.getTransactionMatrix() : null);
        beneficiaryContactPaymentModel.pXVfQS(paymentBaseClass != null ? paymentBaseClass.getSourceTopHeaderInfo() : null);
        beneficiaryContactPaymentModel.kOOHmYh(paymentBaseClass != null ? paymentBaseClass.getPreSelectionBottomSheetData() : null);
        beneficiaryContactPaymentModel.baBvqf(paymentBaseClass != null ? paymentBaseClass.getSuggestedTags() : null);
        beneficiaryContactPaymentModel.jNLC3lHE(paymentBaseClass != null ? paymentBaseClass.getPostSelectionBottomSheetData() : null);
        beneficiaryContactPaymentModel.gOqrBax(paymentBaseClass != null ? paymentBaseClass.getInstrumentSheetLabel() : null);
        beneficiaryContactPaymentModel.hOK23P5(paymentBaseClass != null ? paymentBaseClass.getIsFromCache() : false);
        beneficiaryContactPaymentModel.cNOKsX(cmId);
        String comment = requestWrapper.getReceiverDetail().getComment();
        if (comment != null && !StringsKt.isBlank(comment)) {
            beneficiaryContactPaymentModel.aB0u11(false);
        }
        if (upiUtilsKT.zlPyDfl(receiverDetail.getAmount()) > 0.0d) {
            Boolean boolIsAmountEditable = requestWrapper.getReceiverDetail().isAmountEditable();
            beneficiaryContactPaymentModel.pIeOLUO0(boolIsAmountEditable != null ? boolIsAmountEditable.booleanValue() : true);
        }
        String amount = receiverDetail.getAmount();
        String comment2 = receiverDetail.getComment();
        Boolean boolIsAmountEditable2 = receiverDetail.isAmountEditable();
        Boolean boolIsCommentEditable = receiverDetail.isCommentEditable();
        boolean zBooleanValue = boolIsCommentEditable != null ? boolIsCommentEditable.booleanValue() : false;
        String displayName = receiverDetail.getDisplayName();
        String bankingName = receiverDetail.getBankingName();
        ExtraDataPlugin extraDataPlugin = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
        extraDataPlugin.setAmount(receiverDetail.getAmount());
        extraDataPlugin.setComment(receiverDetail.getComment());
        Boolean boolIsAmountEditable3 = receiverDetail.isAmountEditable();
        extraDataPlugin.setAmountEditable(boolIsAmountEditable3 != null ? boolIsAmountEditable3.booleanValue() : true);
        extraDataPlugin.setDisplayName(displayName);
        extraDataPlugin.setBankingName(bankingName);
        extraDataPlugin.setMobileNo(receiverDetail.getTransferDetail().getMobileNumber());
        extraDataPlugin.setVpa(receiverDetail.getTransferDetail().getVpa());
        extraDataPlugin.setDisplayColorHex(extraDataPlugin.getDisplayColorHex());
        extraDataPlugin.setContactBookName(receiverDetail.getContactBookName());
        extraDataPlugin.setMobileNumberMasked(receiverDetail.isMobileNumberMasked());
        Boolean boolIsVpaEntered = receiverDetail.isVpaEntered();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolIsVpaEntered, bool)) {
            z10 = true;
        } else {
            if ((paymentBaseClass == null || (extraDataPluginYxejkub2 = paymentBaseClass.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String()) == null) ? false : Intrinsics.areEqual(extraDataPluginYxejkub2.isVpaEntered(), bool)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        extraDataPlugin.setVpaEntered(Boolean.valueOf(z10));
        extraDataPlugin.setBankName(transferDetail.getBankName());
        extraDataPlugin.setMaskedAccountNumber(transferDetail.getMaskedAccNo());
        extraDataPlugin.setMpcChatSourceTracker((paymentBaseClass == null || (extraDataPluginYxejkub = paymentBaseClass.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String()) == null) ? null : extraDataPluginYxejkub.getMpcChatSourceTracker());
        ReceiverData receiverDataMK94T5 = beneficiaryContactPaymentModel.getReceiverData();
        if (receiverDataMK94T5 != null) {
            String mobileNo = extraDataPlugin.getMobileNo();
            if (mobileNo == null || StringsKt.isBlank(mobileNo)) {
                String vpa3 = extraDataPlugin.getVpa();
                if (vpa3 == null || StringsKt.isBlank(vpa3)) {
                    vpa = null;
                } else {
                    InstrumentData instrumentDataMTWLV11 = beneficiaryContactPaymentModel.getInstrumentData();
                    if (instrumentDataMTWLV11 != null && instrumentDataMTWLV11.oyaOvpOs()) {
                        vpa = null;
                    } else {
                        vpa = extraDataPlugin.getVpa();
                    }
                }
            } else {
                vpa = Intrinsics.areEqual(receiverDetail.isMobileNumberMasked(), bool) ? upiUtilsKT.u4hrVG5i(extraDataPlugin.getMobileNo()) : extraDataPlugin.getMobileNo();
            }
            receiverDataMK94T5.jdF33N(vpa);
            Unit unit = Unit.INSTANCE;
        }
        if (!(amount == null || amount.length() == 0)) {
            extraDataPlugin.setAmount(amount);
            extraDataPlugin.setAmountEditable(boolIsAmountEditable2 != null ? boolIsAmountEditable2.booleanValue() : false);
        }
        if (!(comment2 == null || comment2.length() == 0)) {
            extraDataPlugin.setComment(comment2);
            extraDataPlugin.setCommentEditable(zBooleanValue);
        }
        beneficiaryContactPaymentModel.rrOpSI(extraDataPlugin);
        beneficiaryContactPaymentModel.m7KrVcu(paymentBaseClass != null ? paymentBaseClass.getExtendedInfo() : null);
        beneficiaryContactPaymentModel.sgXstV(paymentBaseClass != null ? paymentBaseClass.getCampaignInfo() : null);
        return beneficiaryContactPaymentModel;
    }

    public final void rjljd6i(PaymentCombinationAPIResponse response, MY3jR listener) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (UhFXwfhx.pOWyalWZ.q1ORKN().bHQIPFRl() && Intrinsics.areEqual(response.isIntermediateScreenEnabled(), Boolean.TRUE)) {
            listener.aXYSYCVY(new net.one97.paytm.moneytransfer.eas.model.SFMiYa.PaymentCombination(response));
        } else {
            listener.eszJ2B0a(new net.one97.paytm.moneytransfer.eas.model.SFMiYa.PaymentCombination(response));
        }
    }

    public final BeneficiaryContactPaymentModel zDWsfFRp(ContactDetail contactsResponse) {
        Intrinsics.checkNotNullParameter(contactsResponse, "contactsResponse");
        HashSet<net.one97.paytm.moneytransfer.eas.model.U080F> paymentInstrument = contactsResponse.getPaymentInstrument();
        if (paymentInstrument == null || paymentInstrument.isEmpty()) {
            return new BeneficiaryContactPaymentModel();
        }
        HashSet<net.one97.paytm.moneytransfer.eas.model.U080F> paymentInstrument2 = contactsResponse.getPaymentInstrument();
        Intrinsics.checkNotNull(paymentInstrument2);
        Object meta = ((net.one97.paytm.moneytransfer.eas.model.U080F) CollectionsKt.elementAt(paymentInstrument2, 0)).getMeta();
        Intrinsics.checkNotNull(meta, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        android.support.v4.media.MY3jR.eszJ2B0a(new Gson().fromJson(new JSONObject((Map) meta).toString(), net.one97.paytm.moneytransfer.eas.model.Lx1jI.class));
        contactsResponse.getImageUrl();
        new BeneficiaryContactPaymentModel().cNOKsX(contactsResponse.getCmId());
        contactsResponse.getContactName();
        contactsResponse.getBankingName();
        throw null;
    }
}
