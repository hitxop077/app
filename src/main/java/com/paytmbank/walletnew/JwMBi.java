package com.paytmbank.walletnew;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class JwMBi {
    public static final NhWfWlu eszJ2B0a(Context context, int i10, AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (i10 == PassbookType.PAYTM_WALLET.getValue()) {
            return new VVpVRy(context, activity);
        }
        return (i10 == PassbookType.LOYALTY_WALLET_TYPE_7.getValue() || i10 == PassbookType.LOYALTY_WALLET.getValue() || i10 == PassbookType.ALLOWALANCE_WALLET.getValue() || i10 == PassbookType.FOOD_WALLET.getValue() || i10 == PassbookType.GIFT_VOUCHER.getValue() || i10 == PassbookType.TOLL.getValue()) ? new A1EmNsWL(context, activity, i10) : new A1EmNsWL(context, activity, i10);
    }
}
