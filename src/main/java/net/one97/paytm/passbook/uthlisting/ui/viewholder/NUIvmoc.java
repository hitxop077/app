package net.one97.paytm.passbook.uthlisting.ui.viewholder;

import Mg.PaymentHistoryTransactionItems;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface NUIvmoc {
    void aXYSYCVY(String str, ArrayList arrayList);

    void dUI84(String str, int i10, long j10);

    void eLbhX59K(String str, String str2);

    void eszJ2B0a(int i10, PaymentHistoryTransactionItems paymentHistoryTransactionItems, ArrayList arrayList);

    FragmentActivity getContainerActivity();

    void ivfTYNl(PaymentHistoryTransactionItems paymentHistoryTransactionItems, int i10);

    void oZ7qYn(Mg.U080F u080f, int i10, Function0 function0);

    void osx7Pl0E(Mg.U080F u080f);

    List rjljd6i();

    String zDWsfFRp();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ void aXYSYCVY(NUIvmoc nUIvmoc, String str, ArrayList arrayList, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fireCustomEvents");
            }
            if ((i10 & 2) != 0) {
                arrayList = null;
            }
            nUIvmoc.aXYSYCVY(str, arrayList);
        }

        public static String eLbhX59K(NUIvmoc nUIvmoc) {
            return null;
        }

        public static /* synthetic */ void ivfTYNl(NUIvmoc nUIvmoc, Mg.U080F u080f, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeItem");
            }
            if ((i10 & 1) != 0) {
                u080f = null;
            }
            nUIvmoc.osx7Pl0E(u080f);
        }

        public static void osx7Pl0E(NUIvmoc nUIvmoc, String sourceTxnId, String tag) {
            Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
            Intrinsics.checkNotNullParameter(tag, "tag");
        }

        public static List zDWsfFRp(NUIvmoc nUIvmoc) {
            return null;
        }

        public static void eszJ2B0a(NUIvmoc nUIvmoc, int i10, PaymentHistoryTransactionItems paymentHistoryTransactionItems, ArrayList arrayList) {
        }
    }
}
