package net.one97.paytm.common.entity.chat.moneytransfer;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BankOTPPageRedirection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "bankingInfo", "Lnet/one97/paytm/common/entity/chat/moneytransfer/BankingInfo;", "getBankingInfo", "()Lnet/one97/paytm/common/entity/chat/moneytransfer/BankingInfo;", "UpiId", "Vpa", BankOTPPageRedirection.Other, "Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails$Other;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails$UpiId;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails$Vpa;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SubTitleDetails implements IJRDataModel {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails$Other;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails;", "bankingInfo", "Lnet/one97/paytm/common/entity/chat/moneytransfer/BankingInfo;", "contactName", "", "contactNumber", "<init>", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/BankingInfo;Ljava/lang/String;Ljava/lang/String;)V", "getBankingInfo", "()Lnet/one97/paytm/common/entity/chat/moneytransfer/BankingInfo;", "getContactName", "()Ljava/lang/String;", "getContactNumber", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Other extends SubTitleDetails {
        private final BankingInfo bankingInfo;
        private final String contactName;
        private final String contactNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Other(BankingInfo bankingInfo, String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(bankingInfo, "bankingInfo");
            this.bankingInfo = bankingInfo;
            this.contactName = str;
            this.contactNumber = str2;
        }

        public static /* synthetic */ Other copy$default(Other other, BankingInfo bankingInfo, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bankingInfo = other.bankingInfo;
            }
            if ((i10 & 2) != 0) {
                str = other.contactName;
            }
            if ((i10 & 4) != 0) {
                str2 = other.contactNumber;
            }
            return other.copy(bankingInfo, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BankingInfo getBankingInfo() {
            return this.bankingInfo;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContactName() {
            return this.contactName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getContactNumber() {
            return this.contactNumber;
        }

        public final Other copy(BankingInfo bankingInfo, String contactName, String contactNumber) {
            Intrinsics.checkNotNullParameter(bankingInfo, "bankingInfo");
            return new Other(bankingInfo, contactName, contactNumber);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Other)) {
                return false;
            }
            Other other2 = (Other) other;
            return Intrinsics.areEqual(this.bankingInfo, other2.bankingInfo) && Intrinsics.areEqual(this.contactName, other2.contactName) && Intrinsics.areEqual(this.contactNumber, other2.contactNumber);
        }

        @Override // net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails
        public BankingInfo getBankingInfo() {
            return this.bankingInfo;
        }

        public final String getContactName() {
            return this.contactName;
        }

        public final String getContactNumber() {
            return this.contactNumber;
        }

        public int hashCode() {
            int iHashCode = this.bankingInfo.hashCode() * 31;
            String str = this.contactName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.contactNumber;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Other(bankingInfo=" + this.bankingInfo + ", contactName=" + this.contactName + ", contactNumber=" + this.contactNumber + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails$UpiId;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails;", "id", "", "bankingInfo", "Lnet/one97/paytm/common/entity/chat/moneytransfer/BankingInfo;", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/moneytransfer/BankingInfo;)V", "getId", "()Ljava/lang/String;", "getBankingInfo", "()Lnet/one97/paytm/common/entity/chat/moneytransfer/BankingInfo;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UpiId extends SubTitleDetails {
        private final BankingInfo bankingInfo;
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpiId(String id2, BankingInfo bankingInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(bankingInfo, "bankingInfo");
            this.id = id2;
            this.bankingInfo = bankingInfo;
        }

        public static /* synthetic */ UpiId copy$default(UpiId upiId, String str, BankingInfo bankingInfo, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = upiId.id;
            }
            if ((i10 & 2) != 0) {
                bankingInfo = upiId.bankingInfo;
            }
            return upiId.copy(str, bankingInfo);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BankingInfo getBankingInfo() {
            return this.bankingInfo;
        }

        public final UpiId copy(String id2, BankingInfo bankingInfo) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(bankingInfo, "bankingInfo");
            return new UpiId(id2, bankingInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpiId)) {
                return false;
            }
            UpiId upiId = (UpiId) other;
            return Intrinsics.areEqual(this.id, upiId.id) && Intrinsics.areEqual(this.bankingInfo, upiId.bankingInfo);
        }

        @Override // net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails
        public BankingInfo getBankingInfo() {
            return this.bankingInfo;
        }

        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.bankingInfo.hashCode();
        }

        public String toString() {
            return "UpiId(id=" + this.id + ", bankingInfo=" + this.bankingInfo + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails$Vpa;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails;", "vpa", "", "bankingInfo", "Lnet/one97/paytm/common/entity/chat/moneytransfer/BankingInfo;", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/moneytransfer/BankingInfo;)V", "getVpa", "()Ljava/lang/String;", "getBankingInfo", "()Lnet/one97/paytm/common/entity/chat/moneytransfer/BankingInfo;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Vpa extends SubTitleDetails {
        private final BankingInfo bankingInfo;
        private final String vpa;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Vpa(String vpa, BankingInfo bankingInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(vpa, "vpa");
            Intrinsics.checkNotNullParameter(bankingInfo, "bankingInfo");
            this.vpa = vpa;
            this.bankingInfo = bankingInfo;
        }

        public static /* synthetic */ Vpa copy$default(Vpa vpa, String str, BankingInfo bankingInfo, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = vpa.vpa;
            }
            if ((i10 & 2) != 0) {
                bankingInfo = vpa.bankingInfo;
            }
            return vpa.copy(str, bankingInfo);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVpa() {
            return this.vpa;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BankingInfo getBankingInfo() {
            return this.bankingInfo;
        }

        public final Vpa copy(String vpa, BankingInfo bankingInfo) {
            Intrinsics.checkNotNullParameter(vpa, "vpa");
            Intrinsics.checkNotNullParameter(bankingInfo, "bankingInfo");
            return new Vpa(vpa, bankingInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Vpa)) {
                return false;
            }
            Vpa vpa = (Vpa) other;
            return Intrinsics.areEqual(this.vpa, vpa.vpa) && Intrinsics.areEqual(this.bankingInfo, vpa.bankingInfo);
        }

        @Override // net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails
        public BankingInfo getBankingInfo() {
            return this.bankingInfo;
        }

        public final String getVpa() {
            return this.vpa;
        }

        public int hashCode() {
            return (this.vpa.hashCode() * 31) + this.bankingInfo.hashCode();
        }

        public String toString() {
            return "Vpa(vpa=" + this.vpa + ", bankingInfo=" + this.bankingInfo + ")";
        }
    }

    public /* synthetic */ SubTitleDetails(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract BankingInfo getBankingInfo();

    private SubTitleDetails() {
    }
}
