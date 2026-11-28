package net.one97.paytm.common.entity.chat.moneytransfer;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatBankBeneficiary;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "accountNumber", "", "ifsc", Constants.EVENTS_BANK_NAME, "name", SFMiYa.NICKNAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccountNumber", "()Ljava/lang/String;", "getIfsc", "getBankName", "getName", "getNickname", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChatBankBeneficiary implements IJRDataModel {

    @SerializedName("accNo")
    private final String accountNumber;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private final String bankName;

    @SerializedName("ifsc")
    private final String ifsc;

    @SerializedName("name")
    private final String name;

    @SerializedName("benefNickName")
    private final String nickname;

    public ChatBankBeneficiary(String accountNumber, String ifsc, String bankName, String name, String str) {
        Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(name, "name");
        this.accountNumber = accountNumber;
        this.ifsc = ifsc;
        this.bankName = bankName;
        this.name = name;
        this.nickname = str;
    }

    public static /* synthetic */ ChatBankBeneficiary copy$default(ChatBankBeneficiary chatBankBeneficiary, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = chatBankBeneficiary.accountNumber;
        }
        if ((i10 & 2) != 0) {
            str2 = chatBankBeneficiary.ifsc;
        }
        if ((i10 & 4) != 0) {
            str3 = chatBankBeneficiary.bankName;
        }
        if ((i10 & 8) != 0) {
            str4 = chatBankBeneficiary.name;
        }
        if ((i10 & 16) != 0) {
            str5 = chatBankBeneficiary.nickname;
        }
        String str6 = str5;
        String str7 = str3;
        return chatBankBeneficiary.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccountNumber() {
        return this.accountNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIfsc() {
        return this.ifsc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    public final ChatBankBeneficiary copy(String accountNumber, String ifsc, String bankName, String name, String nickname) {
        Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(name, "name");
        return new ChatBankBeneficiary(accountNumber, ifsc, bankName, name, nickname);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatBankBeneficiary)) {
            return false;
        }
        ChatBankBeneficiary chatBankBeneficiary = (ChatBankBeneficiary) other;
        return Intrinsics.areEqual(this.accountNumber, chatBankBeneficiary.accountNumber) && Intrinsics.areEqual(this.ifsc, chatBankBeneficiary.ifsc) && Intrinsics.areEqual(this.bankName, chatBankBeneficiary.bankName) && Intrinsics.areEqual(this.name, chatBankBeneficiary.name) && Intrinsics.areEqual(this.nickname, chatBankBeneficiary.nickname);
    }

    public final String getAccountNumber() {
        return this.accountNumber;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public int hashCode() {
        int iHashCode = ((((((this.accountNumber.hashCode() * 31) + this.ifsc.hashCode()) * 31) + this.bankName.hashCode()) * 31) + this.name.hashCode()) * 31;
        String str = this.nickname;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ChatBankBeneficiary(accountNumber=" + this.accountNumber + ", ifsc=" + this.ifsc + ", bankName=" + this.bankName + ", name=" + this.name + ", nickname=" + this.nickname + ")";
    }
}
