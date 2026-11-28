package net.one97.paytm.common.entity.moneytransfer;

import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0004\u0010\u0011\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\r\u001a\b\u0018\u00010\u0005R\u00020\u0000J\f\u0010\u000e\u001a\b\u0018\u00010\u0007R\u00020\u0000J\f\u0010\u000f\u001a\b\u0018\u00010\tR\u00020\u0000R\u0014\u0010\u0004\u001a\b\u0018\u00010\u0005R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0018\u00010\u0007R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0018\u00010\tR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/PPBCurrentAccountModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "ica", "Lnet/one97/paytm/common/entity/moneytransfer/PPBCurrentAccountModel$Ica;", "vdc", "Lnet/one97/paytm/common/entity/moneytransfer/PPBCurrentAccountModel$Vdc;", "pdc", "Lnet/one97/paytm/common/entity/moneytransfer/PPBCurrentAccountModel$Pdc;", "chequeBook", "", "Ljava/lang/Boolean;", "getIca", "getVdc", "getPdc", "Ica", "Nominees", "Vdc", "Pdc", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PPBCurrentAccountModel extends IJRPaytmDataModel {
    private final Boolean chequeBook;
    private final Ica ica;
    private final Pdc pdc;
    private final Vdc vdc;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b/\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0013\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0013\u0010$\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0013\u0010&\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0013\u0010(\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0013\u0010*\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0013\u0010,\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0013\u0010.\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0013\u00100\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0013\u00102\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R\u001d\u00104\u001a\u000e\u0012\b\u0012\u000606R\u000207\u0018\u000105¢\u0006\b\n\u0000\u001a\u0004\b8\u00109¨\u0006:"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/PPBCurrentAccountModel$Ica;", "", "<init>", "(Lnet/one97/paytm/common/entity/moneytransfer/PPBCurrentAccountModel;)V", "status", "", "getStatus", "()Ljava/lang/String;", "accountNumber", "getAccountNumber", "productType", "getProductType", "productTypeDescription", "getProductTypeDescription", "ifscCode", "getIfscCode", "updatedBy", "getUpdatedBy", "updatedAt", "getUpdatedAt", "closeReason", "getCloseReason", "remark", "getRemark", PaymentBankConstants.PB_ACCOUNT_STATUS, "getAccountStatus", "custId", "getCustId", "caId", "getCaId", "cifNumber", "getCifNumber", "orgId", "getOrgId", "branchId", "getBranchId", SFMiYa.KEY_SIGN_UP_FIRST_NAME, "getFirstName", SFMiYa.KEY_SIGN_UP_LAST_NAME, "getLastName", "limit", "getLimit", "purpose", "getPurpose", "createdBy", "getCreatedBy", PayUtility.CREATED_AT, "getCreatedAt", "pdcpinSet", "getPdcpinSet", "pdcissued", "getPdcissued", "nominees", "", "Lnet/one97/paytm/common/entity/moneytransfer/PPBCurrentAccountModel$Nominees;", "Lnet/one97/paytm/common/entity/moneytransfer/PPBCurrentAccountModel;", "getNominees", "()Ljava/util/List;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class Ica {
        private final String accountNumber;
        private final String accountStatus;
        private final String branchId;
        private final String caId;
        private final String cifNumber;
        private final String closeReason;
        private final String createdAt;
        private final String createdBy;
        private final String custId;
        private final String firstName;
        private final String ifscCode;
        private final String lastName;
        private final String limit;
        private final List<Nominees> nominees;
        private final String orgId;
        private final String pdcissued;
        private final String pdcpinSet;
        private final String productType;
        private final String productTypeDescription;
        private final String purpose;
        private final String remark;
        private final String status;
        private final String updatedAt;
        private final String updatedBy;

        public Ica() {
        }

        public final String getAccountNumber() {
            return this.accountNumber;
        }

        public final String getAccountStatus() {
            return this.accountStatus;
        }

        public final String getBranchId() {
            return this.branchId;
        }

        public final String getCaId() {
            return this.caId;
        }

        public final String getCifNumber() {
            return this.cifNumber;
        }

        public final String getCloseReason() {
            return this.closeReason;
        }

        public final String getCreatedAt() {
            return this.createdAt;
        }

        public final String getCreatedBy() {
            return this.createdBy;
        }

        public final String getCustId() {
            return this.custId;
        }

        public final String getFirstName() {
            return this.firstName;
        }

        public final String getIfscCode() {
            return this.ifscCode;
        }

        public final String getLastName() {
            return this.lastName;
        }

        public final String getLimit() {
            return this.limit;
        }

        public final List<Nominees> getNominees() {
            return this.nominees;
        }

        public final String getOrgId() {
            return this.orgId;
        }

        public final String getPdcissued() {
            return this.pdcissued;
        }

        public final String getPdcpinSet() {
            return this.pdcpinSet;
        }

        public final String getProductType() {
            return this.productType;
        }

        public final String getProductTypeDescription() {
            return this.productTypeDescription;
        }

        public final String getPurpose() {
            return this.purpose;
        }

        public final String getRemark() {
            return this.remark;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getUpdatedAt() {
            return this.updatedAt;
        }

        public final String getUpdatedBy() {
            return this.updatedBy;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007¨\u0006 "}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/PPBCurrentAccountModel$Nominees;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "(Lnet/one97/paytm/common/entity/moneytransfer/PPBCurrentAccountModel;)V", "name", "", "getName", "()Ljava/lang/String;", "dob", "getDob", "email", "getEmail", "nomineeId", "getNomineeId", SFMiYa.KEY_HOUSE_NO, "getHouseNo", SFMiYa.KEY_STREET_NAME, "getStreetName", "areaName", "getAreaName", "pinCode", "getPinCode", "city", "getCity", "state", "getState", "latitude", "getLatitude", "percentage", "getPercentage", SFMiYa.RELATIONSHIP, "getRelationship", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class Nominees extends IJRPaytmDataModel {
        private final String areaName;
        private final String city;
        private final String dob;
        private final String email;
        private final String houseNo;
        private final String latitude;
        private final String name;
        private final String nomineeId;
        private final String percentage;
        private final String pinCode;
        private final String relationship;
        private final String state;
        private final String streetName;

        public Nominees() {
        }

        public final String getAreaName() {
            return this.areaName;
        }

        public final String getCity() {
            return this.city;
        }

        public final String getDob() {
            return this.dob;
        }

        public final String getEmail() {
            return this.email;
        }

        public final String getHouseNo() {
            return this.houseNo;
        }

        public final String getLatitude() {
            return this.latitude;
        }

        public final String getName() {
            return this.name;
        }

        public final String getNomineeId() {
            return this.nomineeId;
        }

        public final String getPercentage() {
            return this.percentage;
        }

        public final String getPinCode() {
            return this.pinCode;
        }

        public final String getRelationship() {
            return this.relationship;
        }

        public final String getState() {
            return this.state;
        }

        public final String getStreetName() {
            return this.streetName;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/PPBCurrentAccountModel$Pdc;", "", "<init>", "(Lnet/one97/paytm/common/entity/moneytransfer/PPBCurrentAccountModel;)V", "status", "", "getStatus", "()Ljava/lang/String;", "maskedCardNumber", "getMaskedCardNumber", "cardAlias", "getCardAlias", "cardStatus", "getCardStatus", "imageId", "getImageId", "walletQRCode", "getWalletQRCode", "orderId", "getOrderId", "custId", "getCustId", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class Pdc {
        private final String cardAlias;
        private final String cardStatus;
        private final String custId;
        private final String imageId;
        private final String maskedCardNumber;
        private final String orderId;
        private final String status;
        private final String walletQRCode;

        public Pdc() {
        }

        public final String getCardAlias() {
            return this.cardAlias;
        }

        public final String getCardStatus() {
            return this.cardStatus;
        }

        public final String getCustId() {
            return this.custId;
        }

        public final String getImageId() {
            return this.imageId;
        }

        public final String getMaskedCardNumber() {
            return this.maskedCardNumber;
        }

        public final String getOrderId() {
            return this.orderId;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getWalletQRCode() {
            return this.walletQRCode;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/common/entity/moneytransfer/PPBCurrentAccountModel$Vdc;", "", "<init>", "(Lnet/one97/paytm/common/entity/moneytransfer/PPBCurrentAccountModel;)V", "maskedCardNumber", "", "getMaskedCardNumber", "()Ljava/lang/String;", "cardAlias", "getCardAlias", "cardStatus", "getCardStatus", "cardType", "getCardType", "status", "getStatus", "custId", "getCustId", "processId", "getProcessId", "cardDcmsCode", "getCardDcmsCode", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class Vdc {
        private final String cardAlias;
        private final String cardDcmsCode;
        private final String cardStatus;
        private final String cardType;
        private final String custId;
        private final String maskedCardNumber;
        private final String processId;
        private final String status;

        public Vdc() {
        }

        public final String getCardAlias() {
            return this.cardAlias;
        }

        public final String getCardDcmsCode() {
            return this.cardDcmsCode;
        }

        public final String getCardStatus() {
            return this.cardStatus;
        }

        public final String getCardType() {
            return this.cardType;
        }

        public final String getCustId() {
            return this.custId;
        }

        public final String getMaskedCardNumber() {
            return this.maskedCardNumber;
        }

        public final String getProcessId() {
            return this.processId;
        }

        public final String getStatus() {
            return this.status;
        }
    }

    public final Ica getIca() {
        return this.ica;
    }

    public final Pdc getPdc() {
        return this.pdc;
    }

    public final Vdc getVdc() {
        return this.vdc;
    }
}
