package net.one97.paytm.common.entity.chat.moneytransfer;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0013\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005\u0082\u0001\b\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode;", "Ljava/io/Serializable;", "userType", "", "<init>", "(Ljava/lang/String;)V", "getUserType", "()Ljava/lang/String;", "setUserType", "CustomerID", "CustomerIDWithVPA", "MobileNumber", "BankAccountWithAccRefId", "BankAccountWithAccountIFSC", "VPA", "Merchant", "QrCode", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$BankAccountWithAccRefId;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$BankAccountWithAccountIFSC;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$CustomerID;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$CustomerIDWithVPA;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$Merchant;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$MobileNumber;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$QrCode;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$VPA;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class MTPaymentTransactionMode implements Serializable {
    private String userType;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$BankAccountWithAccRefId;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode;", HicDZW.KEY_ACC_REF_ID, "", "userType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccRefId", "()Ljava/lang/String;", "setAccRefId", "(Ljava/lang/String;)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BankAccountWithAccRefId extends MTPaymentTransactionMode {
        private String accRefId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BankAccountWithAccRefId(String accRefId, String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(accRefId, "accRefId");
            this.accRefId = accRefId;
        }

        public final String getAccRefId() {
            return this.accRefId;
        }

        public final void setAccRefId(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.accRefId = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$BankAccountWithAccountIFSC;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode;", "bankAccount", "", "ifsc", "userType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBankAccount", "()Ljava/lang/String;", "setBankAccount", "(Ljava/lang/String;)V", "getIfsc", "setIfsc", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BankAccountWithAccountIFSC extends MTPaymentTransactionMode {
        private String bankAccount;
        private String ifsc;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BankAccountWithAccountIFSC(String bankAccount, String ifsc, String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
            Intrinsics.checkNotNullParameter(ifsc, "ifsc");
            this.bankAccount = bankAccount;
            this.ifsc = ifsc;
        }

        public final String getBankAccount() {
            return this.bankAccount;
        }

        public final String getIfsc() {
            return this.ifsc;
        }

        public final void setBankAccount(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.bankAccount = str;
        }

        public final void setIfsc(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.ifsc = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$CustomerID;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode;", "customerID", "", "userType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCustomerID", "()Ljava/lang/String;", "setCustomerID", "(Ljava/lang/String;)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CustomerID extends MTPaymentTransactionMode {
        private String customerID;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomerID(String customerID, String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(customerID, "customerID");
            this.customerID = customerID;
        }

        public final String getCustomerID() {
            return this.customerID;
        }

        public final void setCustomerID(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.customerID = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$CustomerIDWithVPA;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode;", "customerID", "", "vpa", "userType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCustomerID", "()Ljava/lang/String;", "setCustomerID", "(Ljava/lang/String;)V", "getVpa", "setVpa", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CustomerIDWithVPA extends MTPaymentTransactionMode {
        private String customerID;
        private String vpa;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomerIDWithVPA(String customerID, String vpa, String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(customerID, "customerID");
            Intrinsics.checkNotNullParameter(vpa, "vpa");
            this.customerID = customerID;
            this.vpa = vpa;
        }

        public final String getCustomerID() {
            return this.customerID;
        }

        public final String getVpa() {
            return this.vpa;
        }

        public final void setCustomerID(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.customerID = str;
        }

        public final void setVpa(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.vpa = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$Merchant;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode;", "mid", "", "<init>", "(Ljava/lang/String;)V", "getMid", "()Ljava/lang/String;", "setMid", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Merchant extends MTPaymentTransactionMode {
        private String mid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Merchant(String mid) {
            super(null, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(mid, "mid");
            this.mid = mid;
        }

        public final String getMid() {
            return this.mid;
        }

        public final void setMid(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.mid = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$MobileNumber;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode;", "phoneNumber", "", "userType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPhoneNumber", "()Ljava/lang/String;", "setPhoneNumber", "(Ljava/lang/String;)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class MobileNumber extends MTPaymentTransactionMode {
        private String phoneNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MobileNumber(String phoneNumber, String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
            this.phoneNumber = phoneNumber;
        }

        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        public final void setPhoneNumber(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.phoneNumber = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0006\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u000e\"\u0004\b\u0015\u0010\u0010¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$QrCode;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode;", "qrCode", "", "isPaytmQrCode", "", "isFromGalleryScan", "isProprietaryQr", "<init>", "(Ljava/lang/String;ZLjava/lang/Boolean;Z)V", "getQrCode", "()Ljava/lang/String;", "setQrCode", "(Ljava/lang/String;)V", "()Z", "setPaytmQrCode", "(Z)V", "()Ljava/lang/Boolean;", "setFromGalleryScan", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setProprietaryQr", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class QrCode extends MTPaymentTransactionMode {
        private Boolean isFromGalleryScan;
        private boolean isPaytmQrCode;
        private boolean isProprietaryQr;
        private String qrCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QrCode(String qrCode, boolean z10, Boolean bool, boolean z11) {
            super(null, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(qrCode, "qrCode");
            this.qrCode = qrCode;
            this.isPaytmQrCode = z10;
            this.isFromGalleryScan = bool;
            this.isProprietaryQr = z11;
        }

        public final String getQrCode() {
            return this.qrCode;
        }

        /* JADX INFO: renamed from: isFromGalleryScan, reason: from getter */
        public final Boolean getIsFromGalleryScan() {
            return this.isFromGalleryScan;
        }

        /* JADX INFO: renamed from: isPaytmQrCode, reason: from getter */
        public final boolean getIsPaytmQrCode() {
            return this.isPaytmQrCode;
        }

        /* JADX INFO: renamed from: isProprietaryQr, reason: from getter */
        public final boolean getIsProprietaryQr() {
            return this.isProprietaryQr;
        }

        public final void setFromGalleryScan(Boolean bool) {
            this.isFromGalleryScan = bool;
        }

        public final void setPaytmQrCode(boolean z10) {
            this.isPaytmQrCode = z10;
        }

        public final void setProprietaryQr(boolean z10) {
            this.isProprietaryQr = z10;
        }

        public final void setQrCode(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.qrCode = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode$VPA;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode;", "vpa", "", "isVpaEntered", "", "userType", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getVpa", "()Ljava/lang/String;", "setVpa", "(Ljava/lang/String;)V", "()Z", "setVpaEntered", "(Z)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class VPA extends MTPaymentTransactionMode {
        private boolean isVpaEntered;
        private String vpa;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VPA(String vpa, boolean z10, String str) {
            super(str, null);
            Intrinsics.checkNotNullParameter(vpa, "vpa");
            this.vpa = vpa;
            this.isVpaEntered = z10;
        }

        public final String getVpa() {
            return this.vpa;
        }

        /* JADX INFO: renamed from: isVpaEntered, reason: from getter */
        public final boolean getIsVpaEntered() {
            return this.isVpaEntered;
        }

        public final void setVpa(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.vpa = str;
        }

        public final void setVpaEntered(boolean z10) {
            this.isVpaEntered = z10;
        }
    }

    public /* synthetic */ MTPaymentTransactionMode(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String getUserType() {
        return this.userType;
    }

    public final void setUserType(String str) {
        this.userType = str;
    }

    private MTPaymentTransactionMode(String str) {
        this.userType = str;
    }
}
