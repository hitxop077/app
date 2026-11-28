package net.one97.paytm.common.entity.chat.moneytransfer;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatBankBeneficiaryWithAccRefId;", "Lnet/one97/paytm/common/entity/IJRDataModel;", HicDZW.KEY_ACC_REF_ID, "", "maskedAccNumber", "ifsc", Constants.EVENTS_BANK_NAME, "name", SFMiYa.NICKNAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccRefId", "()Ljava/lang/String;", "getMaskedAccNumber", "getIfsc", "getBankName", "getName", "getNickname", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChatBankBeneficiaryWithAccRefId implements IJRDataModel {

    @SerializedName(HicDZW.KEY_ACC_REF_ID)
    private final String accRefId;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private final String bankName;

    @SerializedName("ifsc")
    private final String ifsc;

    @SerializedName("maskedAccNo")
    private final String maskedAccNumber;

    @SerializedName("name")
    private final String name;

    @SerializedName("benefNickName")
    private final String nickname;

    public ChatBankBeneficiaryWithAccRefId(String accRefId, String maskedAccNumber, String ifsc, String bankName, String name, String nickname) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(maskedAccNumber, "maskedAccNumber");
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        this.accRefId = accRefId;
        this.maskedAccNumber = maskedAccNumber;
        this.ifsc = ifsc;
        this.bankName = bankName;
        this.name = name;
        this.nickname = nickname;
    }

    public static /* synthetic */ ChatBankBeneficiaryWithAccRefId copy$default(ChatBankBeneficiaryWithAccRefId chatBankBeneficiaryWithAccRefId, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = chatBankBeneficiaryWithAccRefId.accRefId;
        }
        if ((i10 & 2) != 0) {
            str2 = chatBankBeneficiaryWithAccRefId.maskedAccNumber;
        }
        if ((i10 & 4) != 0) {
            str3 = chatBankBeneficiaryWithAccRefId.ifsc;
        }
        if ((i10 & 8) != 0) {
            str4 = chatBankBeneficiaryWithAccRefId.bankName;
        }
        if ((i10 & 16) != 0) {
            str5 = chatBankBeneficiaryWithAccRefId.name;
        }
        if ((i10 & 32) != 0) {
            str6 = chatBankBeneficiaryWithAccRefId.nickname;
        }
        String str7 = str5;
        String str8 = str6;
        return chatBankBeneficiaryWithAccRefId.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccRefId() {
        return this.accRefId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMaskedAccNumber() {
        return this.maskedAccNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    public final ChatBankBeneficiaryWithAccRefId copy(String accRefId, String maskedAccNumber, String ifsc, String bankName, String name, String nickname) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(maskedAccNumber, "maskedAccNumber");
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        return new ChatBankBeneficiaryWithAccRefId(accRefId, maskedAccNumber, ifsc, bankName, name, nickname);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatBankBeneficiaryWithAccRefId)) {
            return false;
        }
        ChatBankBeneficiaryWithAccRefId chatBankBeneficiaryWithAccRefId = (ChatBankBeneficiaryWithAccRefId) other;
        return Intrinsics.areEqual(this.accRefId, chatBankBeneficiaryWithAccRefId.accRefId) && Intrinsics.areEqual(this.maskedAccNumber, chatBankBeneficiaryWithAccRefId.maskedAccNumber) && Intrinsics.areEqual(this.ifsc, chatBankBeneficiaryWithAccRefId.ifsc) && Intrinsics.areEqual(this.bankName, chatBankBeneficiaryWithAccRefId.bankName) && Intrinsics.areEqual(this.name, chatBankBeneficiaryWithAccRefId.name) && Intrinsics.areEqual(this.nickname, chatBankBeneficiaryWithAccRefId.nickname);
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getMaskedAccNumber() {
        return this.maskedAccNumber;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public int hashCode() {
        return (((((((((this.accRefId.hashCode() * 31) + this.maskedAccNumber.hashCode()) * 31) + this.ifsc.hashCode()) * 31) + this.bankName.hashCode()) * 31) + this.name.hashCode()) * 31) + this.nickname.hashCode();
    }

    public String toString() {
        return "ChatBankBeneficiaryWithAccRefId(accRefId=" + this.accRefId + ", maskedAccNumber=" + this.maskedAccNumber + ", ifsc=" + this.ifsc + ", bankName=" + this.bankName + ", name=" + this.name + ", nickname=" + this.nickname + ")";
    }
}
