package Hf;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.postpaymentsdk.model.p002enum.PPSTxnChannel;
import p289jd.PassbookEventFluxBankModel;
import p289jd.VI3TfJlk;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 implements IJRDataModel {
    public static final int $stable = 8;
    private String amount;
    private String instrumentImgUrl;
    private VI3TfJlk instrumentType;
    private boolean isInternationalTxn;
    private boolean isSelfTransfer;
    private PassbookEventFluxBankModel receiverBankDetails;
    private String receiverIdentifier;
    private String receiverImgUrl;
    private String receiverName;
    private String receiverPhoneNo;
    private String receiverType;
    private String receiverVPA;
    private String senderName;
    private String senderVPA;
    private PPSTxnChannel txnChannel;
    private String txnID;
    private String txnNote;

    public RFQ3AA8(String receiverName, String str, String str2, String senderName, String str3, String amount, String txnID, VI3TfJlk vI3TfJlk, String str4, String str5, boolean z10, String str6, String str7, PassbookEventFluxBankModel passbookEventFluxBankModel, String str8, PPSTxnChannel txnChannel, boolean z11) {
        Intrinsics.checkNotNullParameter(receiverName, "receiverName");
        Intrinsics.checkNotNullParameter(senderName, "senderName");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(txnID, "txnID");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
        this.receiverName = receiverName;
        this.receiverPhoneNo = str;
        this.receiverVPA = str2;
        this.senderName = senderName;
        this.senderVPA = str3;
        this.amount = amount;
        this.txnID = txnID;
        this.instrumentType = vI3TfJlk;
        this.instrumentImgUrl = str4;
        this.receiverImgUrl = str5;
        this.isSelfTransfer = z10;
        this.receiverType = str6;
        this.receiverIdentifier = str7;
        this.receiverBankDetails = passbookEventFluxBankModel;
        this.txnNote = str8;
        this.txnChannel = txnChannel;
        this.isInternationalTxn = z11;
    }

    public static /* synthetic */ RFQ3AA8 copy$default(RFQ3AA8 rfq3aa8, String str, String str2, String str3, String str4, String str5, String str6, String str7, VI3TfJlk vI3TfJlk, String str8, String str9, boolean z10, String str10, String str11, PassbookEventFluxBankModel passbookEventFluxBankModel, String str12, PPSTxnChannel pPSTxnChannel, boolean z11, int i10, Object obj) {
        boolean z12;
        PPSTxnChannel pPSTxnChannel2;
        String str13 = (i10 & 1) != 0 ? rfq3aa8.receiverName : str;
        String str14 = (i10 & 2) != 0 ? rfq3aa8.receiverPhoneNo : str2;
        String str15 = (i10 & 4) != 0 ? rfq3aa8.receiverVPA : str3;
        String str16 = (i10 & 8) != 0 ? rfq3aa8.senderName : str4;
        String str17 = (i10 & 16) != 0 ? rfq3aa8.senderVPA : str5;
        String str18 = (i10 & 32) != 0 ? rfq3aa8.amount : str6;
        String str19 = (i10 & 64) != 0 ? rfq3aa8.txnID : str7;
        VI3TfJlk vI3TfJlk2 = (i10 & 128) != 0 ? rfq3aa8.instrumentType : vI3TfJlk;
        String str20 = (i10 & 256) != 0 ? rfq3aa8.instrumentImgUrl : str8;
        String str21 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? rfq3aa8.receiverImgUrl : str9;
        boolean z13 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? rfq3aa8.isSelfTransfer : z10;
        String str22 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? rfq3aa8.receiverType : str10;
        String str23 = (i10 & 4096) != 0 ? rfq3aa8.receiverIdentifier : str11;
        PassbookEventFluxBankModel passbookEventFluxBankModel2 = (i10 & 8192) != 0 ? rfq3aa8.receiverBankDetails : passbookEventFluxBankModel;
        String str24 = str13;
        String str25 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? rfq3aa8.txnNote : str12;
        PPSTxnChannel pPSTxnChannel3 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? rfq3aa8.txnChannel : pPSTxnChannel;
        if ((i10 & 65536) != 0) {
            pPSTxnChannel2 = pPSTxnChannel3;
            z12 = rfq3aa8.isInternationalTxn;
        } else {
            z12 = z11;
            pPSTxnChannel2 = pPSTxnChannel3;
        }
        return rfq3aa8.copy(str24, str14, str15, str16, str17, str18, str19, vI3TfJlk2, str20, str21, z13, str22, str23, passbookEventFluxBankModel2, str25, pPSTxnChannel2, z12);
    }

    public final String component1() {
        return this.receiverName;
    }

    public final String component10() {
        return this.receiverImgUrl;
    }

    public final boolean component11() {
        return this.isSelfTransfer;
    }

    public final String component12() {
        return this.receiverType;
    }

    public final String component13() {
        return this.receiverIdentifier;
    }

    public final PassbookEventFluxBankModel component14() {
        return this.receiverBankDetails;
    }

    public final String component15() {
        return this.txnNote;
    }

    public final PPSTxnChannel component16() {
        return this.txnChannel;
    }

    public final boolean component17() {
        return this.isInternationalTxn;
    }

    public final String component2() {
        return this.receiverPhoneNo;
    }

    public final String component3() {
        return this.receiverVPA;
    }

    public final String component4() {
        return this.senderName;
    }

    public final String component5() {
        return this.senderVPA;
    }

    public final String component6() {
        return this.amount;
    }

    public final String component7() {
        return this.txnID;
    }

    public final VI3TfJlk component8() {
        return this.instrumentType;
    }

    public final String component9() {
        return this.instrumentImgUrl;
    }

    public final RFQ3AA8 copy(String receiverName, String str, String str2, String senderName, String str3, String amount, String txnID, VI3TfJlk vI3TfJlk, String str4, String str5, boolean z10, String str6, String str7, PassbookEventFluxBankModel passbookEventFluxBankModel, String str8, PPSTxnChannel txnChannel, boolean z11) {
        Intrinsics.checkNotNullParameter(receiverName, "receiverName");
        Intrinsics.checkNotNullParameter(senderName, "senderName");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(txnID, "txnID");
        Intrinsics.checkNotNullParameter(txnChannel, "txnChannel");
        return new RFQ3AA8(receiverName, str, str2, senderName, str3, amount, txnID, vI3TfJlk, str4, str5, z10, str6, str7, passbookEventFluxBankModel, str8, txnChannel, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.receiverName, rfq3aa8.receiverName) && Intrinsics.areEqual(this.receiverPhoneNo, rfq3aa8.receiverPhoneNo) && Intrinsics.areEqual(this.receiverVPA, rfq3aa8.receiverVPA) && Intrinsics.areEqual(this.senderName, rfq3aa8.senderName) && Intrinsics.areEqual(this.senderVPA, rfq3aa8.senderVPA) && Intrinsics.areEqual(this.amount, rfq3aa8.amount) && Intrinsics.areEqual(this.txnID, rfq3aa8.txnID) && Intrinsics.areEqual(this.instrumentType, rfq3aa8.instrumentType) && Intrinsics.areEqual(this.instrumentImgUrl, rfq3aa8.instrumentImgUrl) && Intrinsics.areEqual(this.receiverImgUrl, rfq3aa8.receiverImgUrl) && this.isSelfTransfer == rfq3aa8.isSelfTransfer && Intrinsics.areEqual(this.receiverType, rfq3aa8.receiverType) && Intrinsics.areEqual(this.receiverIdentifier, rfq3aa8.receiverIdentifier) && Intrinsics.areEqual(this.receiverBankDetails, rfq3aa8.receiverBankDetails) && Intrinsics.areEqual(this.txnNote, rfq3aa8.txnNote) && this.txnChannel == rfq3aa8.txnChannel && this.isInternationalTxn == rfq3aa8.isInternationalTxn;
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getInstrumentImgUrl() {
        return this.instrumentImgUrl;
    }

    public final VI3TfJlk getInstrumentType() {
        return this.instrumentType;
    }

    public final PassbookEventFluxBankModel getReceiverBankDetails() {
        return this.receiverBankDetails;
    }

    public final String getReceiverIdentifier() {
        return this.receiverIdentifier;
    }

    public final String getReceiverImgUrl() {
        return this.receiverImgUrl;
    }

    public final String getReceiverName() {
        return this.receiverName;
    }

    public final String getReceiverPhoneNo() {
        return this.receiverPhoneNo;
    }

    public final String getReceiverType() {
        return this.receiverType;
    }

    public final String getReceiverVPA() {
        return this.receiverVPA;
    }

    public final String getSenderName() {
        return this.senderName;
    }

    public final String getSenderVPA() {
        return this.senderVPA;
    }

    public final PPSTxnChannel getTxnChannel() {
        return this.txnChannel;
    }

    public final String getTxnID() {
        return this.txnID;
    }

    public final String getTxnNote() {
        return this.txnNote;
    }

    public int hashCode() {
        int iHashCode = this.receiverName.hashCode() * 31;
        String str = this.receiverPhoneNo;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.receiverVPA;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.senderName.hashCode()) * 31;
        String str3 = this.senderVPA;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.amount.hashCode()) * 31) + this.txnID.hashCode()) * 31;
        VI3TfJlk vI3TfJlk = this.instrumentType;
        int iHashCode5 = (iHashCode4 + (vI3TfJlk == null ? 0 : vI3TfJlk.hashCode())) * 31;
        String str4 = this.instrumentImgUrl;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.receiverImgUrl;
        int iHashCode7 = (((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.isSelfTransfer)) * 31;
        String str6 = this.receiverType;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.receiverIdentifier;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        PassbookEventFluxBankModel passbookEventFluxBankModel = this.receiverBankDetails;
        int iHashCode10 = (iHashCode9 + (passbookEventFluxBankModel == null ? 0 : passbookEventFluxBankModel.hashCode())) * 31;
        String str8 = this.txnNote;
        return ((((iHashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.txnChannel.hashCode()) * 31) + Boolean.hashCode(this.isInternationalTxn);
    }

    public final boolean isInternationalTxn() {
        return this.isInternationalTxn;
    }

    public final boolean isSelfTransfer() {
        return this.isSelfTransfer;
    }

    public final void setAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amount = str;
    }

    public final void setInstrumentImgUrl(String str) {
        this.instrumentImgUrl = str;
    }

    public final void setInstrumentType(VI3TfJlk vI3TfJlk) {
        this.instrumentType = vI3TfJlk;
    }

    public final void setInternationalTxn(boolean z10) {
        this.isInternationalTxn = z10;
    }

    public final void setReceiverBankDetails(PassbookEventFluxBankModel passbookEventFluxBankModel) {
        this.receiverBankDetails = passbookEventFluxBankModel;
    }

    public final void setReceiverIdentifier(String str) {
        this.receiverIdentifier = str;
    }

    public final void setReceiverImgUrl(String str) {
        this.receiverImgUrl = str;
    }

    public final void setReceiverName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.receiverName = str;
    }

    public final void setReceiverPhoneNo(String str) {
        this.receiverPhoneNo = str;
    }

    public final void setReceiverType(String str) {
        this.receiverType = str;
    }

    public final void setReceiverVPA(String str) {
        this.receiverVPA = str;
    }

    public final void setSelfTransfer(boolean z10) {
        this.isSelfTransfer = z10;
    }

    public final void setSenderName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.senderName = str;
    }

    public final void setSenderVPA(String str) {
        this.senderVPA = str;
    }

    public final void setTxnChannel(PPSTxnChannel pPSTxnChannel) {
        Intrinsics.checkNotNullParameter(pPSTxnChannel, "<set-?>");
        this.txnChannel = pPSTxnChannel;
    }

    public final void setTxnID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.txnID = str;
    }

    public final void setTxnNote(String str) {
        this.txnNote = str;
    }

    public String toString() {
        return "OfflineEventModel(receiverName=" + this.receiverName + ", receiverPhoneNo=" + this.receiverPhoneNo + ", receiverVPA=" + this.receiverVPA + ", senderName=" + this.senderName + ", senderVPA=" + this.senderVPA + ", amount=" + this.amount + ", txnID=" + this.txnID + ", instrumentType=" + this.instrumentType + ", instrumentImgUrl=" + this.instrumentImgUrl + ", receiverImgUrl=" + this.receiverImgUrl + ", isSelfTransfer=" + this.isSelfTransfer + ", receiverType=" + this.receiverType + ", receiverIdentifier=" + this.receiverIdentifier + ", receiverBankDetails=" + this.receiverBankDetails + ", txnNote=" + this.txnNote + ", txnChannel=" + this.txnChannel + ", isInternationalTxn=" + this.isInternationalTxn + ")";
    }

    public final void updateTxnId(String txnId) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        this.txnID = txnId;
    }

    public /* synthetic */ RFQ3AA8(String str, String str2, String str3, String str4, String str5, String str6, String str7, VI3TfJlk vI3TfJlk, String str8, String str9, boolean z10, String str10, String str11, PassbookEventFluxBankModel passbookEventFluxBankModel, String str12, PPSTxnChannel pPSTxnChannel, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, vI3TfJlk, str8, str9, z10, str10, (i10 & 4096) != 0 ? null : str11, (i10 & 8192) != 0 ? null : passbookEventFluxBankModel, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str12, (32768 & i10) != 0 ? PPSTxnChannel.UNKNOWN : pPSTxnChannel, (i10 & 65536) != 0 ? false : z11);
    }
}
