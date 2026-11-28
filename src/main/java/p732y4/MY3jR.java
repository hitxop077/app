package p732y4;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import p554s4.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class MY3jR {
    public static final Pair eszJ2B0a(O5Z56VT6 selection) {
        Intrinsics.checkNotNullParameter(selection, "selection");
        if (selection instanceof O5Z56VT6.MY3jR) {
            O5Z56VT6.MY3jR mY3jR = (O5Z56VT6.MY3jR) selection;
            return new Pair(mY3jR.getType(), mY3jR.getBankData().getPayeeAccountRefId());
        }
        if (selection instanceof O5Z56VT6.RFQ3AA8) {
            O5Z56VT6.RFQ3AA8 rfq3aa8 = (O5Z56VT6.RFQ3AA8) selection;
            return new Pair(rfq3aa8.getType(), rfq3aa8.getCustIdData().getPayeeUserId());
        }
        if (selection instanceof O5Z56VT6.LNd998w) {
            O5Z56VT6.LNd998w lNd998w = (O5Z56VT6.LNd998w) selection;
            return new Pair(lNd998w.getType(), lNd998w.getMIdData().getPayeeMid());
        }
        if (selection instanceof O5Z56VT6.N1vNRFSd) {
            O5Z56VT6.N1vNRFSd n1vNRFSd = (O5Z56VT6.N1vNRFSd) selection;
            return new Pair(n1vNRFSd.getType(), n1vNRFSd.getReminderDetails().getRecPayId());
        }
        if (selection instanceof O5Z56VT6.XbU7b) {
            O5Z56VT6.XbU7b xbU7b = (O5Z56VT6.XbU7b) selection;
            return new Pair(xbU7b.getType(), xbU7b.getVpaData().getPayeeVpa());
        }
        if (!(selection instanceof O5Z56VT6.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        O5Z56VT6.AAnYcst aAnYcst = (O5Z56VT6.AAnYcst) selection;
        return new Pair(aAnYcst.getType(), aAnYcst.getContactDetails().getPayeeMobileNo());
    }
}
