package Ob;

import com.paytmbank.walletnew.provider.BankDeepLinkResult;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.deeplink.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public final JmXmcSi eszJ2B0a(BankDeepLinkResult bankDeepLinkResult) {
        Intrinsics.checkNotNullParameter(bankDeepLinkResult, "bankDeepLinkResult");
        if (bankDeepLinkResult instanceof BankDeepLinkResult.Success) {
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (bankDeepLinkResult instanceof BankDeepLinkResult.Error) {
            return new JmXmcSi.MY3jR(((BankDeepLinkResult.Error) bankDeepLinkResult).getMessage());
        }
        throw new NoWhenBranchMatchedException();
    }
}
