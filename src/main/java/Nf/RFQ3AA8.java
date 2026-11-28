package Nf;

import Mj.UpiBankPspDetail;
import Mj.UpiSinglePspBankAccount;
import com.paytm.network.utils.RedirectTrail;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class RFQ3AA8 {
    public static final AAnYcst aXYSYCVY(UpiSinglePspBankAccount bankAccount) {
        Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
        String derivedAccRefId = bankAccount.getDerivedAccRefId();
        String str = bankAccount.getBank() + " " + ((bankAccount.getDisplayAccountNumber() == null || StringsKt.equals(bankAccount.getDisplayAccountNumber(), SFMiYa.ORDER_SUMMARY_STATUS_NULL, true)) ? "" : bankAccount.getDisplayAccountNumber());
        String accountType = bankAccount.getAccountType();
        String logoUrl = bankAccount.getLogoUrl();
        String branchAddress = bankAccount.getBranchAddress();
        String name = bankAccount.getName();
        String ifsc = bankAccount.getIfsc();
        UpiBankPspDetail pspLinkedAccount = bankAccount.getPspLinkedAccount();
        boolean zEquals = StringsKt.equals(pspLinkedAccount != null ? pspLinkedAccount.getMpinSet() : null, "y", true);
        UpiBankPspDetail pspLinkedAccount2 = bankAccount.getPspLinkedAccount();
        return new AAnYcst(derivedAccRefId, str, accountType, logoUrl, branchAddress, name, ifsc, zEquals, pspLinkedAccount2 != null ? pspLinkedAccount2.getVpa() : null, 1, null, RedirectTrail.MAX_SERIALIZED_LEN, null);
    }

    public static final AAnYcst eszJ2B0a() {
        return new AAnYcst(null, null, null, null, null, null, null, false, null, 3, null, 1535, null);
    }
}
