package com.paytmbank.walletnew;

import android.content.Context;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MA7Mj extends GSI43m {
    public MA7Mj() {
        super(KOcix7AQ.wallet_passbook_loyalty_wallet, KOcix7AQ.wallet_passbook_paytm_loyalty_wallet, KOcix7AQ.wallet_passbook_loyalty_wallet_generic_detail, Integer.valueOf(VxC6IxVA.wallet_pass_loyality_detail_icon), OSWQdga.wallet_passbook_loyalty_wallet_generic_how_it_works_points);
    }

    @Override // com.paytmbank.walletnew.GSI43m
    public String aXYSYCVY(Context context, String... placeholderString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placeholderString, "placeholderString");
        return super.aXYSYCVY(context, (String[]) Arrays.copyOf(placeholderString, placeholderString.length));
    }
}
