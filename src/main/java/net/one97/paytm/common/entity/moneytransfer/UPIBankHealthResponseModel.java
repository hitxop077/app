package net.one97.paytm.common.entity.moneytransfer;

import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\u0093\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006?"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/UPIBankHealthResponseModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "status", "", "respCode", "respMessage", SDKConstants.SEQUENCE_NUMBER, "action", "category", "bankDown", "msg", "note", "npciHealthCategory", "suggestedBank", "", "Lnet/one97/paytm/common/entity/moneytransfer/UPISuggestedBankModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "getRespCode", "setRespCode", "getRespMessage", "setRespMessage", "getSeqNo", "setSeqNo", "getAction", "setAction", "getCategory", "setCategory", "getBankDown", "setBankDown", "getMsg", "setMsg", "getNote", "setNote", "getNpciHealthCategory", "setNpciHealthCategory", "getSuggestedBank", "()Ljava/util/List;", "setSuggestedBank", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UPIBankHealthResponseModel extends IJRPaytmDataModel {
    private String action;
    private String bankDown;
    private String category;
    private String msg;
    private String note;
    private String npciHealthCategory;
    private String respCode;
    private String respMessage;
    private String seqNo;
    private String status;
    private List<UPISuggestedBankModel> suggestedBank;

    public UPIBankHealthResponseModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List<UPISuggestedBankModel> list) {
        this.status = str;
        this.respCode = str2;
        this.respMessage = str3;
        this.seqNo = str4;
        this.action = str5;
        this.category = str6;
        this.bankDown = str7;
        this.msg = str8;
        this.note = str9;
        this.npciHealthCategory = str10;
        this.suggestedBank = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UPIBankHealthResponseModel copy$default(UPIBankHealthResponseModel uPIBankHealthResponseModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = uPIBankHealthResponseModel.status;
        }
        if ((i10 & 2) != 0) {
            str2 = uPIBankHealthResponseModel.respCode;
        }
        if ((i10 & 4) != 0) {
            str3 = uPIBankHealthResponseModel.respMessage;
        }
        if ((i10 & 8) != 0) {
            str4 = uPIBankHealthResponseModel.seqNo;
        }
        if ((i10 & 16) != 0) {
            str5 = uPIBankHealthResponseModel.action;
        }
        if ((i10 & 32) != 0) {
            str6 = uPIBankHealthResponseModel.category;
        }
        if ((i10 & 64) != 0) {
            str7 = uPIBankHealthResponseModel.bankDown;
        }
        if ((i10 & 128) != 0) {
            str8 = uPIBankHealthResponseModel.msg;
        }
        if ((i10 & 256) != 0) {
            str9 = uPIBankHealthResponseModel.note;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str10 = uPIBankHealthResponseModel.npciHealthCategory;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            list = uPIBankHealthResponseModel.suggestedBank;
        }
        String str11 = str10;
        List list2 = list;
        String str12 = str8;
        String str13 = str9;
        String str14 = str6;
        String str15 = str7;
        String str16 = str5;
        String str17 = str3;
        return uPIBankHealthResponseModel.copy(str, str2, str17, str4, str16, str14, str15, str12, str13, str11, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getNpciHealthCategory() {
        return this.npciHealthCategory;
    }

    public final List<UPISuggestedBankModel> component11() {
        return this.suggestedBank;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRespMessage() {
        return this.respMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSeqNo() {
        return this.seqNo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBankDown() {
        return this.bankDown;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    public final UPIBankHealthResponseModel copy(String status, String respCode, String respMessage, String seqNo, String action, String category, String bankDown, String msg, String note, String npciHealthCategory, List<UPISuggestedBankModel> suggestedBank) {
        return new UPIBankHealthResponseModel(status, respCode, respMessage, seqNo, action, category, bankDown, msg, note, npciHealthCategory, suggestedBank);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UPIBankHealthResponseModel)) {
            return false;
        }
        UPIBankHealthResponseModel uPIBankHealthResponseModel = (UPIBankHealthResponseModel) other;
        return Intrinsics.areEqual(this.status, uPIBankHealthResponseModel.status) && Intrinsics.areEqual(this.respCode, uPIBankHealthResponseModel.respCode) && Intrinsics.areEqual(this.respMessage, uPIBankHealthResponseModel.respMessage) && Intrinsics.areEqual(this.seqNo, uPIBankHealthResponseModel.seqNo) && Intrinsics.areEqual(this.action, uPIBankHealthResponseModel.action) && Intrinsics.areEqual(this.category, uPIBankHealthResponseModel.category) && Intrinsics.areEqual(this.bankDown, uPIBankHealthResponseModel.bankDown) && Intrinsics.areEqual(this.msg, uPIBankHealthResponseModel.msg) && Intrinsics.areEqual(this.note, uPIBankHealthResponseModel.note) && Intrinsics.areEqual(this.npciHealthCategory, uPIBankHealthResponseModel.npciHealthCategory) && Intrinsics.areEqual(this.suggestedBank, uPIBankHealthResponseModel.suggestedBank);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getBankDown() {
        return this.bankDown;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getNpciHealthCategory() {
        return this.npciHealthCategory;
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final String getRespMessage() {
        return this.respMessage;
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final String getStatus() {
        return this.status;
    }

    public final List<UPISuggestedBankModel> getSuggestedBank() {
        return this.suggestedBank;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.respCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.respMessage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.seqNo;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.action;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.category;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.bankDown;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.msg;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.note;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.npciHealthCategory;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List<UPISuggestedBankModel> list = this.suggestedBank;
        return iHashCode10 + (list != null ? list.hashCode() : 0);
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setBankDown(String str) {
        this.bankDown = str;
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setNote(String str) {
        this.note = str;
    }

    public final void setNpciHealthCategory(String str) {
        this.npciHealthCategory = str;
    }

    public final void setRespCode(String str) {
        this.respCode = str;
    }

    public final void setRespMessage(String str) {
        this.respMessage = str;
    }

    public final void setSeqNo(String str) {
        this.seqNo = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setSuggestedBank(List<UPISuggestedBankModel> list) {
        this.suggestedBank = list;
    }

    public String toString() {
        return "UPIBankHealthResponseModel(status=" + this.status + ", respCode=" + this.respCode + ", respMessage=" + this.respMessage + ", seqNo=" + this.seqNo + ", action=" + this.action + ", category=" + this.category + ", bankDown=" + this.bankDown + ", msg=" + this.msg + ", note=" + this.note + ", npciHealthCategory=" + this.npciHealthCategory + ", suggestedBank=" + this.suggestedBank + ")";
    }
}
