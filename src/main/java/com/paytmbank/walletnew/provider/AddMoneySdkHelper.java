package com.paytmbank.walletnew.provider;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/paytmbank/walletnew/provider/AddMoneySdkHelper;", "", "<init>", "()V", "Companion", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMoneySdkHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0007¨\u0006\u0014"}, d2 = {"Lcom/paytmbank/walletnew/provider/AddMoneySdkHelper$Companion;", "", "<init>", "()V", "launchAddMoneyActivity", "", "context", "Landroid/app/Activity;", AddMoneyConstants.KEY_IS_CALLBACK_NEED, "", CJRWalletConstants.REQUEST_CODE, "", "amount", "", "doneBtnText", "", "getGvOrAddMoneyIntent", "Landroid/content/Intent;", "Landroid/content/Context;", "tab", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Intent getGvOrAddMoneyIntent(Context context, String tab) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) AddMoneyNewActivity.class);
            if (tab != null) {
                intent.putExtra("tab", tab);
            }
            return intent;
        }

        @JvmStatic
        public final void launchAddMoneyActivity(Activity context, boolean isCallbackRequired, int requestCode, double amount, String doneBtnText) {
            if (context != null) {
                Intent gvOrAddMoneyIntent = AddMoneySdkHelper.INSTANCE.getGvOrAddMoneyIntent(context, AddMoneyDeepLinkConstant.INSTANCE.getWALLET_TAB());
                if (gvOrAddMoneyIntent != null) {
                    gvOrAddMoneyIntent.putExtra("amount", amount);
                }
                if (doneBtnText != null && gvOrAddMoneyIntent != null) {
                    gvOrAddMoneyIntent.putExtra(AddMoneyConstants.EXTRA_DONE_BUTTON_TEXT, doneBtnText);
                }
                if (gvOrAddMoneyIntent != null) {
                    gvOrAddMoneyIntent.putExtra(CJRWalletConstants.INTENT_EXTRA_WALLET_IS_STO_CB_H5, true);
                }
                if (!isCallbackRequired) {
                    context.startActivity(gvOrAddMoneyIntent);
                    return;
                }
                if (gvOrAddMoneyIntent != null) {
                    gvOrAddMoneyIntent.putExtra(AddMoneyConstants.KEY_IS_CALLBACK_NEED, isCallbackRequired);
                }
                context.startActivityForResult(gvOrAddMoneyIntent, requestCode);
            }
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final Intent getGvOrAddMoneyIntent(Context context, String str) {
        return INSTANCE.getGvOrAddMoneyIntent(context, str);
    }

    @JvmStatic
    public static final void launchAddMoneyActivity(Activity activity, boolean z10, int i10, double d10, String str) {
        INSTANCE.launchAddMoneyActivity(activity, z10, i10, d10, str);
    }
}
