package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import android.content.Intent;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\tJC\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001`\rH&¢\u0006\u0004\b\u0010\u0010\u0011JC\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001`\rH&¢\u0006\u0004\b\u0010\u0010\u0014J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0016\u0010\u0006J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0017\u0010\u0006¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixAuthTokenProvider;", "", "Landroid/app/Activity;", "activity", "", "getAuthToken", "(Landroid/app/Activity;)Ljava/lang/String;", "Landroid/content/Intent;", "login", "(Landroid/app/Activity;)Landroid/content/Intent;", "", CJRWalletConstants.REQUEST_CODE, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "additionalData", "", "refreshToken", "(Landroid/app/Activity;ILjava/util/HashMap;)V", "LOi/MY3jR;", "phoenixContainerUiProvider", "(LOi/MY3jR;ILjava/util/HashMap;)V", "context", "getWalletSSOToken", "getAuthorizationValue", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixAuthTokenProvider {
    String getAuthToken(Activity activity);

    String getAuthorizationValue(Activity context);

    String getWalletSSOToken(Activity context);

    Intent login(Activity activity);

    void refreshToken(Oi.MY3jR phoenixContainerUiProvider, int requestCode, HashMap<String, Object> additionalData);

    void refreshToken(Activity activity, int requestCode, HashMap<String, Object> additionalData);
}
