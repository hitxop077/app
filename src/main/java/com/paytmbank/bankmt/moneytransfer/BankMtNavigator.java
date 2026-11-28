package com.paytmbank.bankmt.moneytransfer;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.paytmbank.bankmt.Gyx10a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.deeplink.DeepLinkData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u00060\u000bj\u0002`\fJ\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u00060\u000bj\u0002`\fJ\u001a\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014¨\u0006\u0015"}, d2 = {"Lcom/paytmbank/bankmt/moneytransfer/BankMtNavigator;", "", "<init>", "()V", "startMoneyTransferActivityForResult", "", "activity", "Landroid/app/Activity;", "flag", "", "response", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "getIntentForMoneyTransfer", "Landroid/content/Intent;", "startMTFromDeeplink", "context", "Landroid/content/Context;", "deepLinkData", "Lnet/one97/paytm/deeplink/DeepLinkData;", "Lcom/paytmbank/bankmt/libalias/MTDeepLinkData;", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankMtNavigator {
    public static final BankMtNavigator INSTANCE = new BankMtNavigator();

    private BankMtNavigator() {
    }

    public final Intent getIntentForMoneyTransfer(Activity activity, int flag, IJRDataModel response) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(response, "response");
        return BankMoneyTransferEnterAmountActivity.INSTANCE.aXYSYCVY(activity, flag, response, Gyx10a.AAnYcst.f1202a);
    }

    public final void startMTFromDeeplink(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Intent intentEszJ2B0a = BankMoneyTransferEnterAmountActivity.INSTANCE.eszJ2B0a(context);
        intentEszJ2B0a.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        context.startActivity(intentEszJ2B0a);
    }

    public final void startMoneyTransferActivityForResult(Activity activity, int flag, IJRDataModel response) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            try {
                activity.startActivityForResult(BankMoneyTransferEnterAmountActivity.INSTANCE.aXYSYCVY(activity, flag, response, Gyx10a.AAnYcst.f1202a), flag);
            } catch (Exception unused) {
                Toast.makeText(activity, "wrong", 0).show();
            }
        } catch (Exception unused2) {
        }
    }
}
