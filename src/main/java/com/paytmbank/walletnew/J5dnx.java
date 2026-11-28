package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import java.io.Serializable;
import java.util.List;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class J5dnx {
    public final Context eszJ2B0a;

    public J5dnx(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public final String aXYSYCVY(String mTotalBalance) {
        Intrinsics.checkNotNullParameter(mTotalBalance, "mTotalBalance");
        if (!StringsKt.startsWith$default(mTotalBalance, ".", false, 2, (Object) null)) {
            return mTotalBalance;
        }
        return "0" + mTotalBalance;
    }

    public final double eszJ2B0a(DztMZac dztMZac, Integer num) {
        FgkUs1 fgkUs1;
        WEiZIW wEiZIWA;
        List<CJRSubWallet> listA;
        double mBalance = 0.0d;
        if (dztMZac != null && (fgkUs1 = (FgkUs1) dztMZac.eszJ2B0a()) != null && (wEiZIWA = fgkUs1.a()) != null && (listA = wEiZIWA.a()) != null) {
            for (CJRSubWallet cJRSubWallet : listA) {
                int mSubWalletType = cJRSubWallet.getMSubWalletType();
                if (num != null && mSubWalletType == num.intValue()) {
                    mBalance += cJRSubWallet.getMBalance();
                }
            }
        }
        return mBalance;
    }

    public final void ivfTYNl(int i10) {
        String str;
        String str2;
        String str3;
        String str4;
        if (i10 == PassbookType.SAVINGS_ACCOUNT.getValue()) {
            str3 = "/passbook/ppb";
            str4 = BaseViewModel.PaymentType.PPB;
        } else {
            if (i10 != PassbookType.PAYTM_WALLET.getValue()) {
                if (i10 == PassbookType.LOYALTY_WALLET_TYPE_7.getValue()) {
                    Context context = this.eszJ2B0a;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    Intent intent = ((Activity) context).getIntent();
                    Serializable serializableExtra = intent != null ? intent.getSerializableExtra(CJRConstants.PASS_FIRST_GAMES_KEY) : null;
                    if ((serializableExtra instanceof PassbookType ? (PassbookType) serializableExtra : null) == PassbookType.PAYTM_FIRST_GAMES_WALLET) {
                        str3 = "/passbook/first-games";
                        str4 = "paytm first games";
                    } else {
                        str3 = "/passbook/loyalty-wallet";
                        str4 = "loyalty wallet";
                    }
                } else {
                    str = null;
                    str2 = null;
                }
                PassbookHelper.getImplListener().sendCustomGTMEvents(this.eszJ2B0a, "passbook", "filter_clicked", str, "", str2, "WALLET");
            }
            str3 = "/passbook/wallet";
            str4 = "wallet";
        }
        str2 = str3;
        str = str4;
        PassbookHelper.getImplListener().sendCustomGTMEvents(this.eszJ2B0a, "passbook", "filter_clicked", str, "", str2, "WALLET");
    }

    public final String zDWsfFRp(DztMZac dztMZac, Integer num) {
        FgkUs1 fgkUs1;
        WEiZIW wEiZIWA;
        List<CJRSubWallet> listA;
        if (dztMZac != null && (fgkUs1 = (FgkUs1) dztMZac.eszJ2B0a()) != null && (wEiZIWA = fgkUs1.a()) != null && (listA = wEiZIWA.a()) != null) {
            for (CJRSubWallet cJRSubWallet : listA) {
                int mSubWalletType = cJRSubWallet.getMSubWalletType();
                if (num != null && mSubWalletType == num.intValue()) {
                    String displayName = cJRSubWallet.getDisplayName();
                    return displayName == null ? "" : displayName;
                }
            }
        }
        return "";
    }

    public final void eLbhX59K(int i10) {
        String str;
        String str2;
        String str3;
        if (i10 == PassbookType.SAVINGS_ACCOUNT.getValue()) {
            str2 = "ppb_passbook_filter_applied";
            str3 = pdEt.qCGZdVwRKeqwv;
            str = "passbook_ppb";
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        F2eIDhA8.ivfTYNl(this.eszJ2B0a, str, str2, null, null, str3);
    }
}
