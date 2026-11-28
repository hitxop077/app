package net.one97.paytm.passbook.tagsummary.presentation.viewmodel;

import Mg.PaymentHistoryTransactionItems;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public final String eszJ2B0a;

        public AAnYcst(String str) {
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements MY3jR {
        public final String eszJ2B0a;

        public LNd998w(String str) {
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "PlayAnimation(txnId=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.tagsummary.presentation.viewmodel.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1771MY3jR implements MY3jR {
        public final PaymentHistoryTransactionItems eszJ2B0a;

        public C1771MY3jR(PaymentHistoryTransactionItems transaction) {
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            this.eszJ2B0a = transaction;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1771MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((C1771MY3jR) obj).eszJ2B0a);
        }

        public final PaymentHistoryTransactionItems eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "DismissSheet(transaction=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements MY3jR {
        public final String eszJ2B0a;

        public N1vNRFSd(String str) {
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.eszJ2B0a, ((N1vNRFSd) obj).eszJ2B0a);
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "Removed(txnId=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements MY3jR {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RFQ3AA8);
        }

        public int hashCode() {
            return 145004613;
        }

        public String toString() {
            return "Idle";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements MY3jR {
        public final PaymentHistoryTransactionItems eszJ2B0a;

        public W7Cnq5(PaymentHistoryTransactionItems transaction) {
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            this.eszJ2B0a = transaction;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof W7Cnq5) && Intrinsics.areEqual(this.eszJ2B0a, ((W7Cnq5) obj).eszJ2B0a);
        }

        public final PaymentHistoryTransactionItems eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ShowSessionAutoHide(transaction=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements MY3jR {
        public final PaymentHistoryTransactionItems eszJ2B0a;

        public XbU7b(PaymentHistoryTransactionItems transaction) {
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            this.eszJ2B0a = transaction;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof XbU7b) && Intrinsics.areEqual(this.eszJ2B0a, ((XbU7b) obj).eszJ2B0a);
        }

        public final PaymentHistoryTransactionItems eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ShowConfirmation(transaction=" + this.eszJ2B0a + ")";
        }
    }
}
