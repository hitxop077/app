package p554s4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class O5Z56VT6 implements IJRDataModel {
    public static final int $stable = 8;
    private final NUIvmoc searchSelectionData;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends O5Z56VT6 {
        public static final int $stable = 0;
        private final ContactDetails contactDetails;
        private final String type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(ContactDetails contactDetails) {
            super(contactDetails, null);
            Intrinsics.checkNotNullParameter(contactDetails, "contactDetails");
            this.contactDetails = contactDetails;
            this.type = "MOBILE_NUMBER";
        }

        public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, ContactDetails contactDetails, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                contactDetails = aAnYcst.contactDetails;
            }
            return aAnYcst.copy(contactDetails);
        }

        public final ContactDetails component1() {
            return this.contactDetails;
        }

        public final AAnYcst copy(ContactDetails contactDetails) {
            Intrinsics.checkNotNullParameter(contactDetails, "contactDetails");
            return new AAnYcst(contactDetails);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.contactDetails, ((AAnYcst) obj).contactDetails);
        }

        public final ContactDetails getContactDetails() {
            return this.contactDetails;
        }

        @Override // p554s4.O5Z56VT6
        public String getType() {
            return this.type;
        }

        public int hashCode() {
            return this.contactDetails.hashCode();
        }

        public String toString() {
            return "ContactSelected(contactDetails=" + this.contactDetails + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends O5Z56VT6 {
        public static final int $stable = 0;
        private final MidDetails mIdData;
        private final String type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(MidDetails mIdData) {
            super(mIdData, null);
            Intrinsics.checkNotNullParameter(mIdData, "mIdData");
            this.mIdData = mIdData;
            this.type = "MERCHANT";
        }

        public static /* synthetic */ LNd998w copy$default(LNd998w lNd998w, MidDetails midDetails, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                midDetails = lNd998w.mIdData;
            }
            return lNd998w.copy(midDetails);
        }

        public final MidDetails component1() {
            return this.mIdData;
        }

        public final LNd998w copy(MidDetails mIdData) {
            Intrinsics.checkNotNullParameter(mIdData, "mIdData");
            return new LNd998w(mIdData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && Intrinsics.areEqual(this.mIdData, ((LNd998w) obj).mIdData);
        }

        public final MidDetails getMIdData() {
            return this.mIdData;
        }

        @Override // p554s4.O5Z56VT6
        public String getType() {
            return this.type;
        }

        public int hashCode() {
            return this.mIdData.hashCode();
        }

        public String toString() {
            return "MidSelected(mIdData=" + this.mIdData + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends O5Z56VT6 {
        public static final int $stable = 0;
        private final BankDetails bankData;
        private final String type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(BankDetails bankData) {
            super(bankData, null);
            Intrinsics.checkNotNullParameter(bankData, "bankData");
            this.bankData = bankData;
            this.type = SDKConstants.TYPE_BANK;
        }

        public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, BankDetails bankDetails, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bankDetails = mY3jR.bankData;
            }
            return mY3jR.copy(bankDetails);
        }

        public final BankDetails component1() {
            return this.bankData;
        }

        public final MY3jR copy(BankDetails bankData) {
            Intrinsics.checkNotNullParameter(bankData, "bankData");
            return new MY3jR(bankData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.bankData, ((MY3jR) obj).bankData);
        }

        public final BankDetails getBankData() {
            return this.bankData;
        }

        @Override // p554s4.O5Z56VT6
        public String getType() {
            return this.type;
        }

        public int hashCode() {
            return this.bankData.hashCode();
        }

        public String toString() {
            return "BankSelected(bankData=" + this.bankData + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends O5Z56VT6 {
        public static final int $stable = 0;
        private final ReminderDetails reminderDetails;
        private final String type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(ReminderDetails reminderDetails) {
            super(reminderDetails, null);
            Intrinsics.checkNotNullParameter(reminderDetails, "reminderDetails");
            this.reminderDetails = reminderDetails;
            this.type = "Suggestion";
        }

        public static /* synthetic */ N1vNRFSd copy$default(N1vNRFSd n1vNRFSd, ReminderDetails reminderDetails, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                reminderDetails = n1vNRFSd.reminderDetails;
            }
            return n1vNRFSd.copy(reminderDetails);
        }

        public final ReminderDetails component1() {
            return this.reminderDetails;
        }

        public final N1vNRFSd copy(ReminderDetails reminderDetails) {
            Intrinsics.checkNotNullParameter(reminderDetails, "reminderDetails");
            return new N1vNRFSd(reminderDetails);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.reminderDetails, ((N1vNRFSd) obj).reminderDetails);
        }

        public final ReminderDetails getReminderDetails() {
            return this.reminderDetails;
        }

        @Override // p554s4.O5Z56VT6
        public String getType() {
            return this.type;
        }

        public int hashCode() {
            return this.reminderDetails.hashCode();
        }

        public String toString() {
            return "SuggestionSelected(reminderDetails=" + this.reminderDetails + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends O5Z56VT6 {
        public static final int $stable = 0;
        private final CustIdDetails custIdData;
        private final String type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(CustIdDetails custIdData) {
            super(custIdData, null);
            Intrinsics.checkNotNullParameter(custIdData, "custIdData");
            this.custIdData = custIdData;
            this.type = "CUSTOMER";
        }

        public static /* synthetic */ RFQ3AA8 copy$default(RFQ3AA8 rfq3aa8, CustIdDetails custIdDetails, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                custIdDetails = rfq3aa8.custIdData;
            }
            return rfq3aa8.copy(custIdDetails);
        }

        public final CustIdDetails component1() {
            return this.custIdData;
        }

        public final RFQ3AA8 copy(CustIdDetails custIdData) {
            Intrinsics.checkNotNullParameter(custIdData, "custIdData");
            return new RFQ3AA8(custIdData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.custIdData, ((RFQ3AA8) obj).custIdData);
        }

        public final CustIdDetails getCustIdData() {
            return this.custIdData;
        }

        @Override // p554s4.O5Z56VT6
        public String getType() {
            return this.type;
        }

        public int hashCode() {
            return this.custIdData.hashCode();
        }

        public String toString() {
            return "CustIdSelected(custIdData=" + this.custIdData + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends O5Z56VT6 {
        public static final int $stable = 0;
        private final String type;
        private final Jg4Z0Io9 vpaData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Jg4Z0Io9 vpaData) {
            super(vpaData, null);
            Intrinsics.checkNotNullParameter(vpaData, "vpaData");
            this.vpaData = vpaData;
            this.type = "VPA";
        }

        public static /* synthetic */ XbU7b copy$default(XbU7b xbU7b, Jg4Z0Io9 jg4Z0Io9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                jg4Z0Io9 = xbU7b.vpaData;
            }
            return xbU7b.copy(jg4Z0Io9);
        }

        public final Jg4Z0Io9 component1() {
            return this.vpaData;
        }

        public final XbU7b copy(Jg4Z0Io9 vpaData) {
            Intrinsics.checkNotNullParameter(vpaData, "vpaData");
            return new XbU7b(vpaData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof XbU7b) && Intrinsics.areEqual(this.vpaData, ((XbU7b) obj).vpaData);
        }

        @Override // p554s4.O5Z56VT6
        public String getType() {
            return this.type;
        }

        public final Jg4Z0Io9 getVpaData() {
            return this.vpaData;
        }

        public int hashCode() {
            return this.vpaData.hashCode();
        }

        public String toString() {
            return "VpaSelected(vpaData=" + this.vpaData + ")";
        }
    }

    public /* synthetic */ O5Z56VT6(NUIvmoc nUIvmoc, DefaultConstructorMarker defaultConstructorMarker) {
        this(nUIvmoc);
    }

    public final NUIvmoc getSearchSelectionData() {
        return this.searchSelectionData;
    }

    public abstract String getType();

    private O5Z56VT6(NUIvmoc nUIvmoc) {
        this.searchSelectionData = nUIvmoc;
    }
}
