package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b/\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BÝ\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010\u001cJ\u0012\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b#\u0010\u001cJ\u0012\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b$\u0010\u001cJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b%\u0010\u001cJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b&\u0010\u001cJ\u0012\u0010'\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b+\u0010\u001cJ\u0012\u0010,\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b.\u0010\u001cJ\u0012\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b/\u0010\u001cJ\u0012\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b0\u0010\u001cJæ\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b3\u0010\u001cJ\u0010\u00105\u001a\u000204HÖ\u0001¢\u0006\u0004\b5\u00106J\u001a\u0010:\u001a\u0002092\b\u00108\u001a\u0004\u0018\u000107HÖ\u0003¢\u0006\u0004\b:\u0010;R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010<\u001a\u0004\b=\u0010\u001c\"\u0004\b>\u0010?R$\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010<\u001a\u0004\b@\u0010\u001c\"\u0004\bA\u0010?R$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010<\u001a\u0004\bB\u0010\u001c\"\u0004\bC\u0010?R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010<\u001a\u0004\bD\u0010\u001c\"\u0004\bE\u0010?R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010<\u001a\u0004\bF\u0010\u001c\"\u0004\bG\u0010?R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010<\u001a\u0004\bH\u0010\u001c\"\u0004\bI\u0010?R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010<\u001a\u0004\bJ\u0010\u001c\"\u0004\bK\u0010?R$\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010<\u001a\u0004\bL\u0010\u001c\"\u0004\bM\u0010?R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010<\u001a\u0004\bN\u0010\u001c\"\u0004\bO\u0010?R$\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010<\u001a\u0004\bP\u0010\u001c\"\u0004\bQ\u0010?R$\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010<\u001a\u0004\bR\u0010\u001c\"\u0004\bS\u0010?R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010T\u001a\u0004\bU\u0010(\"\u0004\bV\u0010WR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010X\u001a\u0004\bY\u0010*\"\u0004\bZ\u0010[R\"\u0010\u0013\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010<\u001a\u0004\b\\\u0010\u001c\"\u0004\b]\u0010?R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010^\u001a\u0004\b_\u0010-\"\u0004\b`\u0010aR$\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010<\u001a\u0004\bb\u0010\u001c\"\u0004\bc\u0010?R$\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010<\u001a\u0004\bd\u0010\u001c\"\u0004\be\u0010?R$\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010<\u001a\u0004\bf\u0010\u001c\"\u0004\bg\u0010?¨\u0006h"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/XbU7b;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "", "verifiedName", "verifiedNameMessage", "nameSubHeader", "bankAccountNumber", "ifscCode", "ppsSubtitle", Constants.EVENTS_BANK_NAME, ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE, p524r4.HicDZW.KEY_ACC_REF_ID, "pspName", "vpaId", "Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;", "destinationDetails", "Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;", "destinationInfoMsg", "destinationPaymentIdentifier", "Lnet/one97/paytm/pluginupi/common/model/transaction/U080F;", "destinationMetaDetails", "logoUrl", "cmId", "paymentInstrumentStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/U080F;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;", "component13", "()Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;", "component14", "component15", "()Lnet/one97/paytm/pluginupi/common/model/transaction/U080F;", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;Ljava/lang/String;Lnet/one97/paytm/pluginupi/common/model/transaction/U080F;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/pluginupi/common/model/transaction/XbU7b;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVerifiedName", "setVerifiedName", "(Ljava/lang/String;)V", "getVerifiedNameMessage", "setVerifiedNameMessage", "getNameSubHeader", "setNameSubHeader", "getBankAccountNumber", "setBankAccountNumber", "getIfscCode", "setIfscCode", "getPpsSubtitle", "setPpsSubtitle", "getBankName", "setBankName", "getPaymentType", "setPaymentType", "getAccRefId", "setAccRefId", "getPspName", "setPspName", "getVpaId", "setVpaId", "Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;", "getDestinationDetails", "setDestinationDetails", "(Lnet/one97/paytm/pluginupi/common/model/transaction/JQAVH;)V", "Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;", "getDestinationInfoMsg", "setDestinationInfoMsg", "(Lnet/one97/paytm/pluginupi/common/model/transaction/Lx1jI;)V", "getDestinationPaymentIdentifier", "setDestinationPaymentIdentifier", "Lnet/one97/paytm/pluginupi/common/model/transaction/U080F;", "getDestinationMetaDetails", "setDestinationMetaDetails", "(Lnet/one97/paytm/pluginupi/common/model/transaction/U080F;)V", "getLogoUrl", "setLogoUrl", "getCmId", "setCmId", "getPaymentInstrumentStatus", "setPaymentInstrumentStatus", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DestinationPayment extends net.one97.paytm.pluginupi.common.model.SFMiYa implements Cloneable {
    public static final int $stable = 8;

    @SerializedName(p524r4.HicDZW.KEY_ACC_REF_ID)
    private String accRefId;

    @SerializedName("bankAccountNumber")
    private String bankAccountNumber;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("cmId")
    private String cmId;

    @SerializedName("destinationDetails")
    private InstrumentDetailsDTO destinationDetails;

    @SerializedName("destinationInfoMessage")
    private InstrumentInfoDTO destinationInfoMsg;

    @SerializedName("destinationMeta")
    private MetaDetails destinationMetaDetails;

    @SerializedName("destinationPaymentIdentifier")
    private String destinationPaymentIdentifier;

    @SerializedName("ifscCode")
    private String ifscCode;

    @SerializedName("bankLogoUrl")
    private String logoUrl;

    @SerializedName("nameSubHeader")
    private String nameSubHeader;

    @SerializedName("paymentInstrumentStatus")
    private String paymentInstrumentStatus;

    @SerializedName(ScanNPayPaymentsConstants.KEY_PAYMENT_TYPE)
    private String paymentType;

    @SerializedName("ppsSubtitle")
    private String ppsSubtitle;

    @SerializedName("pspName")
    private String pspName;

    @SerializedName("verifiedName")
    private String verifiedName;

    @SerializedName("nameInfoMessage")
    private String verifiedNameMessage;

    @SerializedName("vpaId")
    private String vpaId;

    public DestinationPayment() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public static /* synthetic */ DestinationPayment copy$default(DestinationPayment destinationPayment, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, InstrumentDetailsDTO instrumentDetailsDTO, InstrumentInfoDTO instrumentInfoDTO, String str12, MetaDetails metaDetails, String str13, String str14, String str15, int i10, Object obj) {
        String str16;
        String str17;
        String str18 = (i10 & 1) != 0 ? destinationPayment.verifiedName : str;
        String str19 = (i10 & 2) != 0 ? destinationPayment.verifiedNameMessage : str2;
        String str20 = (i10 & 4) != 0 ? destinationPayment.nameSubHeader : str3;
        String str21 = (i10 & 8) != 0 ? destinationPayment.bankAccountNumber : str4;
        String str22 = (i10 & 16) != 0 ? destinationPayment.ifscCode : str5;
        String str23 = (i10 & 32) != 0 ? destinationPayment.ppsSubtitle : str6;
        String str24 = (i10 & 64) != 0 ? destinationPayment.bankName : str7;
        String str25 = (i10 & 128) != 0 ? destinationPayment.paymentType : str8;
        String str26 = (i10 & 256) != 0 ? destinationPayment.accRefId : str9;
        String str27 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? destinationPayment.pspName : str10;
        String str28 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? destinationPayment.vpaId : str11;
        InstrumentDetailsDTO instrumentDetailsDTO2 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? destinationPayment.destinationDetails : instrumentDetailsDTO;
        InstrumentInfoDTO instrumentInfoDTO2 = (i10 & 4096) != 0 ? destinationPayment.destinationInfoMsg : instrumentInfoDTO;
        String str29 = (i10 & 8192) != 0 ? destinationPayment.destinationPaymentIdentifier : str12;
        String str30 = str18;
        MetaDetails metaDetails2 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? destinationPayment.destinationMetaDetails : metaDetails;
        String str31 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? destinationPayment.logoUrl : str13;
        String str32 = (i10 & 65536) != 0 ? destinationPayment.cmId : str14;
        if ((i10 & 131072) != 0) {
            str17 = str32;
            str16 = destinationPayment.paymentInstrumentStatus;
        } else {
            str16 = str15;
            str17 = str32;
        }
        return destinationPayment.copy(str30, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, instrumentDetailsDTO2, instrumentInfoDTO2, str29, metaDetails2, str31, str17, str16);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVerifiedName() {
        return this.verifiedName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPspName() {
        return this.pspName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getVpaId() {
        return this.vpaId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final InstrumentDetailsDTO getDestinationDetails() {
        return this.destinationDetails;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final InstrumentInfoDTO getDestinationInfoMsg() {
        return this.destinationInfoMsg;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDestinationPaymentIdentifier() {
        return this.destinationPaymentIdentifier;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final MetaDetails getDestinationMetaDetails() {
        return this.destinationMetaDetails;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getCmId() {
        return this.cmId;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPaymentInstrumentStatus() {
        return this.paymentInstrumentStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVerifiedNameMessage() {
        return this.verifiedNameMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNameSubHeader() {
        return this.nameSubHeader;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBankAccountNumber() {
        return this.bankAccountNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIfscCode() {
        return this.ifscCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPpsSubtitle() {
        return this.ppsSubtitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPaymentType() {
        return this.paymentType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    public final DestinationPayment copy(String verifiedName, String verifiedNameMessage, String nameSubHeader, String bankAccountNumber, String ifscCode, String ppsSubtitle, String bankName, String paymentType, String accRefId, String pspName, String vpaId, InstrumentDetailsDTO destinationDetails, InstrumentInfoDTO destinationInfoMsg, String destinationPaymentIdentifier, MetaDetails destinationMetaDetails, String logoUrl, String cmId, String paymentInstrumentStatus) {
        Intrinsics.checkNotNullParameter(destinationPaymentIdentifier, "destinationPaymentIdentifier");
        return new DestinationPayment(verifiedName, verifiedNameMessage, nameSubHeader, bankAccountNumber, ifscCode, ppsSubtitle, bankName, paymentType, accRefId, pspName, vpaId, destinationDetails, destinationInfoMsg, destinationPaymentIdentifier, destinationMetaDetails, logoUrl, cmId, paymentInstrumentStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationPayment)) {
            return false;
        }
        DestinationPayment destinationPayment = (DestinationPayment) other;
        return Intrinsics.areEqual(this.verifiedName, destinationPayment.verifiedName) && Intrinsics.areEqual(this.verifiedNameMessage, destinationPayment.verifiedNameMessage) && Intrinsics.areEqual(this.nameSubHeader, destinationPayment.nameSubHeader) && Intrinsics.areEqual(this.bankAccountNumber, destinationPayment.bankAccountNumber) && Intrinsics.areEqual(this.ifscCode, destinationPayment.ifscCode) && Intrinsics.areEqual(this.ppsSubtitle, destinationPayment.ppsSubtitle) && Intrinsics.areEqual(this.bankName, destinationPayment.bankName) && Intrinsics.areEqual(this.paymentType, destinationPayment.paymentType) && Intrinsics.areEqual(this.accRefId, destinationPayment.accRefId) && Intrinsics.areEqual(this.pspName, destinationPayment.pspName) && Intrinsics.areEqual(this.vpaId, destinationPayment.vpaId) && Intrinsics.areEqual(this.destinationDetails, destinationPayment.destinationDetails) && Intrinsics.areEqual(this.destinationInfoMsg, destinationPayment.destinationInfoMsg) && Intrinsics.areEqual(this.destinationPaymentIdentifier, destinationPayment.destinationPaymentIdentifier) && Intrinsics.areEqual(this.destinationMetaDetails, destinationPayment.destinationMetaDetails) && Intrinsics.areEqual(this.logoUrl, destinationPayment.logoUrl) && Intrinsics.areEqual(this.cmId, destinationPayment.cmId) && Intrinsics.areEqual(this.paymentInstrumentStatus, destinationPayment.paymentInstrumentStatus);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getBankAccountNumber() {
        return this.bankAccountNumber;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getCmId() {
        return this.cmId;
    }

    public final InstrumentDetailsDTO getDestinationDetails() {
        return this.destinationDetails;
    }

    public final InstrumentInfoDTO getDestinationInfoMsg() {
        return this.destinationInfoMsg;
    }

    public final MetaDetails getDestinationMetaDetails() {
        return this.destinationMetaDetails;
    }

    public final String getDestinationPaymentIdentifier() {
        return this.destinationPaymentIdentifier;
    }

    public final String getIfscCode() {
        return this.ifscCode;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getNameSubHeader() {
        return this.nameSubHeader;
    }

    public final String getPaymentInstrumentStatus() {
        return this.paymentInstrumentStatus;
    }

    public final String getPaymentType() {
        return this.paymentType;
    }

    public final String getPpsSubtitle() {
        return this.ppsSubtitle;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final String getVerifiedName() {
        return this.verifiedName;
    }

    public final String getVerifiedNameMessage() {
        return this.verifiedNameMessage;
    }

    public final String getVpaId() {
        return this.vpaId;
    }

    public int hashCode() {
        String str = this.verifiedName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.verifiedNameMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nameSubHeader;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bankAccountNumber;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ifscCode;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ppsSubtitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.bankName;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.paymentType;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.accRefId;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.pspName;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.vpaId;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        InstrumentDetailsDTO instrumentDetailsDTO = this.destinationDetails;
        int iHashCode12 = (iHashCode11 + (instrumentDetailsDTO == null ? 0 : instrumentDetailsDTO.hashCode())) * 31;
        InstrumentInfoDTO instrumentInfoDTO = this.destinationInfoMsg;
        int iHashCode13 = (((iHashCode12 + (instrumentInfoDTO == null ? 0 : instrumentInfoDTO.hashCode())) * 31) + this.destinationPaymentIdentifier.hashCode()) * 31;
        MetaDetails metaDetails = this.destinationMetaDetails;
        int iHashCode14 = (iHashCode13 + (metaDetails == null ? 0 : metaDetails.hashCode())) * 31;
        String str12 = this.logoUrl;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.cmId;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.paymentInstrumentStatus;
        return iHashCode16 + (str14 != null ? str14.hashCode() : 0);
    }

    public final void setAccRefId(String str) {
        this.accRefId = str;
    }

    public final void setBankAccountNumber(String str) {
        this.bankAccountNumber = str;
    }

    public final void setBankName(String str) {
        this.bankName = str;
    }

    public final void setCmId(String str) {
        this.cmId = str;
    }

    public final void setDestinationDetails(InstrumentDetailsDTO instrumentDetailsDTO) {
        this.destinationDetails = instrumentDetailsDTO;
    }

    public final void setDestinationInfoMsg(InstrumentInfoDTO instrumentInfoDTO) {
        this.destinationInfoMsg = instrumentInfoDTO;
    }

    public final void setDestinationMetaDetails(MetaDetails metaDetails) {
        this.destinationMetaDetails = metaDetails;
    }

    public final void setDestinationPaymentIdentifier(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.destinationPaymentIdentifier = str;
    }

    public final void setIfscCode(String str) {
        this.ifscCode = str;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setNameSubHeader(String str) {
        this.nameSubHeader = str;
    }

    public final void setPaymentInstrumentStatus(String str) {
        this.paymentInstrumentStatus = str;
    }

    public final void setPaymentType(String str) {
        this.paymentType = str;
    }

    public final void setPpsSubtitle(String str) {
        this.ppsSubtitle = str;
    }

    public final void setPspName(String str) {
        this.pspName = str;
    }

    public final void setVerifiedName(String str) {
        this.verifiedName = str;
    }

    public final void setVerifiedNameMessage(String str) {
        this.verifiedNameMessage = str;
    }

    public final void setVpaId(String str) {
        this.vpaId = str;
    }

    public String toString() {
        return "DestinationPayment(verifiedName=" + this.verifiedName + ", verifiedNameMessage=" + this.verifiedNameMessage + ", nameSubHeader=" + this.nameSubHeader + ", bankAccountNumber=" + this.bankAccountNumber + ", ifscCode=" + this.ifscCode + ", ppsSubtitle=" + this.ppsSubtitle + ", bankName=" + this.bankName + ", paymentType=" + this.paymentType + ", accRefId=" + this.accRefId + ", pspName=" + this.pspName + ", vpaId=" + this.vpaId + ", destinationDetails=" + this.destinationDetails + ", destinationInfoMsg=" + this.destinationInfoMsg + ", destinationPaymentIdentifier=" + this.destinationPaymentIdentifier + ", destinationMetaDetails=" + this.destinationMetaDetails + ", logoUrl=" + this.logoUrl + ", cmId=" + this.cmId + ", paymentInstrumentStatus=" + this.paymentInstrumentStatus + ")";
    }

    public /* synthetic */ DestinationPayment(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, InstrumentDetailsDTO instrumentDetailsDTO, InstrumentInfoDTO instrumentInfoDTO, String str12, MetaDetails metaDetails, String str13, String str14, String str15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : instrumentDetailsDTO, (i10 & 4096) != 0 ? null : instrumentInfoDTO, (i10 & 8192) != 0 ? "" : str12, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : metaDetails, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str13, (i10 & 65536) != 0 ? null : str14, (i10 & 131072) != 0 ? "ENABLED" : str15);
    }

    public DestinationPayment(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, InstrumentDetailsDTO instrumentDetailsDTO, InstrumentInfoDTO instrumentInfoDTO, String destinationPaymentIdentifier, MetaDetails metaDetails, String str12, String str13, String str14) {
        Intrinsics.checkNotNullParameter(destinationPaymentIdentifier, "destinationPaymentIdentifier");
        this.verifiedName = str;
        this.verifiedNameMessage = str2;
        this.nameSubHeader = str3;
        this.bankAccountNumber = str4;
        this.ifscCode = str5;
        this.ppsSubtitle = str6;
        this.bankName = str7;
        this.paymentType = str8;
        this.accRefId = str9;
        this.pspName = str10;
        this.vpaId = str11;
        this.destinationDetails = instrumentDetailsDTO;
        this.destinationInfoMsg = instrumentInfoDTO;
        this.destinationPaymentIdentifier = destinationPaymentIdentifier;
        this.destinationMetaDetails = metaDetails;
        this.logoUrl = str12;
        this.cmId = str13;
        this.paymentInstrumentStatus = str14;
    }
}
