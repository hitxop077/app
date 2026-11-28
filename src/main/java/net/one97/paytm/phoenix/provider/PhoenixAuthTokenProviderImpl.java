package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.phoenix.fragmented.Db8eU7XV;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJC\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0010j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0011`\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016JC\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0010j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0011`\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0017J1\u0010\u0019\u001a\u00020\u00182\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0010j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0011`\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\bJ\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\b¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixAuthTokenProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixAuthTokenProvider;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "getAuthToken", "(Landroid/app/Activity;)Ljava/lang/String;", "Landroid/content/Intent;", "login", "(Landroid/app/Activity;)Landroid/content/Intent;", "LOi/MY3jR;", "phoenixContainerUiProvider", "", CJRWalletConstants.REQUEST_CODE, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "additionalData", "", "refreshToken", "(LOi/MY3jR;ILjava/util/HashMap;)V", "(Landroid/app/Activity;ILjava/util/HashMap;)V", "Landroid/os/Bundle;", "getBundleForRefreshToken", "(Ljava/util/HashMap;)Landroid/os/Bundle;", "context", "getWalletSSOToken", "getAuthorizationValue", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixAuthTokenProviderImpl implements PhoenixAuthTokenProvider {
    public static final int $stable = 0;

    @Override // net.one97.paytm.phoenix.provider.PhoenixAuthTokenProvider
    public String getAuthToken(Activity activity) {
        return UjGBKKw.uTIfLNK0(activity);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAuthTokenProvider
    public String getAuthorizationValue(Activity context) {
        return UjGBKKw.oZ7qYn(context);
    }

    public final Bundle getBundleForRefreshToken(HashMap<String, Object> additionalData) {
        Intrinsics.checkNotNullParameter(additionalData, "additionalData");
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        if (additionalData.containsKey("deeplink") && (additionalData.get("deeplink") instanceof String)) {
            Object obj = additionalData.get("deeplink");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            bundle2.putString("custom_message", (String) obj);
        }
        if (additionalData.containsKey("containerUrl") && (additionalData.get("containerUrl") instanceof String)) {
            Object obj2 = additionalData.get("containerUrl");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            bundle2.putString("custom_message_1", (String) obj2);
        }
        if (additionalData.containsKey("aid") && (additionalData.get("aid") instanceof String)) {
            Object obj3 = additionalData.get("aid");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            bundle2.putString(p497q7.SFMiYa.SOURCE_ID_KEY, (String) obj3);
        }
        bundle.putBundle("source", bundle2);
        Object obj4 = additionalData.get("showLoading");
        if (obj4 != null && Intrinsics.areEqual(obj4, Boolean.FALSE)) {
            bundle.putBoolean("extra_show_circular_progress", false);
        }
        return bundle;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAuthTokenProvider
    public String getWalletSSOToken(Activity context) {
        return O0DWnU.rjljd6i(context);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAuthTokenProvider
    public Intent login(Activity activity) {
        if (activity != null) {
            return new Intent(activity, (Class<?>) AJRAuthActivity.class);
        }
        return null;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAuthTokenProvider
    public void refreshToken(Oi.MY3jR phoenixContainerUiProvider, int requestCode, HashMap<String, Object> additionalData) {
        Intrinsics.checkNotNullParameter(phoenixContainerUiProvider, "phoenixContainerUiProvider");
        Intrinsics.checkNotNullParameter(additionalData, "additionalData");
        Db8eU7XV db8eU7XVJZtQfzH = phoenixContainerUiProvider.jZtQfzH();
        if (db8eU7XVJZtQfzH != null) {
            UvR31Td.uYRSwDm(phoenixContainerUiProvider.getContainerActivity(), db8eU7XVJZtQfzH, null, getBundleForRefreshToken(additionalData), new NetworkCustomError(), false, true);
        } else {
            UvR31Td.jdF33N(phoenixContainerUiProvider.getContainerActivity(), null, getBundleForRefreshToken(additionalData), new NetworkCustomError(), false, true, requestCode);
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixAuthTokenProvider
    public void refreshToken(Activity activity, int requestCode, HashMap<String, Object> additionalData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(additionalData, "additionalData");
        YcaGN.eszJ2B0a.eszJ2B0a("authHandlerLogs", "refresh token: requestCode: " + requestCode);
        UvR31Td.jdF33N(activity, null, getBundleForRefreshToken(additionalData), new NetworkCustomError(), false, true, requestCode);
    }
}
