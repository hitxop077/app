package net.one97.paytm.passbook.tagsummary.presentation.viewmodel;

import Mg.PaymentHistoryTransactionItems;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface AAnYcst {

    /* JADX INFO: renamed from: net.one97.paytm.passbook.tagsummary.presentation.viewmodel.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1770AAnYcst implements AAnYcst {
        public final String eszJ2B0a;

        public C1770AAnYcst(String deeplink) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            this.eszJ2B0a = deeplink;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1770AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((C1770AAnYcst) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "PayAgain(deeplink=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AAnYcst {
        public final PaymentHistoryTransactionItems eszJ2B0a;

        public MY3jR(PaymentHistoryTransactionItems transaction) {
            Intrinsics.checkNotNullParameter(transaction, "transaction");
            this.eszJ2B0a = transaction;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final PaymentHistoryTransactionItems eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "EditTag(transaction=" + this.eszJ2B0a + ")";
        }
    }
}
