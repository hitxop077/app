package com.paytmmoney.lite.mod;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.paytmmoney.lite.mod.helper.IMoneyListener;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0013J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\fJ\u0010\u0010 \u001a\u00020\u001f2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0017\u0010!\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0002\u0010\"J<\u0010#\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00132\b\u0010(\u001a\u0004\u0018\u00010\u00132\b\u0010)\u001a\u0004\u0018\u00010*J\u001a\u0010+\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010$2\b\u0010(\u001a\u0004\u0018\u00010\u0013J\u0016\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020/J\u0010\u00100\u001a\u00020\u001f2\b\u0010-\u001a\u0004\u0018\u00010$J@\u00101\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u00068"}, d2 = {"Lcom/paytmmoney/lite/mod/PaytmMoneyManager;", "", "()V", "application", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "setApplication", "(Landroid/app/Application;)V", "genericListener", "Lcom/paytmmoney/lite/mod/helper/IMoneyListener;", "isInitCalled", "", "()Z", "setInitCalled", "(Z)V", "isLoggable", "setLoggable", "getAppVersion", "", "getAuthValue", "getBuildType", "getClientId", "getGtmValue", "context", "Landroid/content/Context;", "key", "getSsoToken", "getUserId", "getUserPancard", "init", "", "initListeners", "isUserSignedIn", "(Landroid/content/Context;)Ljava/lang/Boolean;", "openH5Container", "Landroid/app/Activity;", "verticalName", "appUniqueId", "url", p497q7.SFMiYa.DEEP_LINK_URL, ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "openH5Deeplink", "openH5InitActivity", "activity", "pageIntent", "Landroid/content/Intent;", "openPaytmAuthActivity", "sendPulseEvent", "screenName", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "eventLabel", "eventLabel2", "eventLabel3", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PaytmMoneyManager {
    public static final PaytmMoneyManager INSTANCE = new PaytmMoneyManager();
    public static Application application;
    private static IMoneyListener genericListener;
    private static boolean isInitCalled;
    private static boolean isLoggable;

    private PaytmMoneyManager() {
    }

    public final String getAppVersion() {
        IMoneyListener iMoneyListener = genericListener;
        if (iMoneyListener != null) {
            return iMoneyListener.getAppVersion();
        }
        return null;
    }

    public final Application getApplication() {
        Application application2 = application;
        if (application2 != null) {
            return application2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("application");
        return null;
    }

    public final String getAuthValue() {
        IMoneyListener iMoneyListener = genericListener;
        if (iMoneyListener != null) {
            iMoneyListener.getAuthValue();
        }
        IMoneyListener iMoneyListener2 = genericListener;
        if (iMoneyListener2 != null) {
            return iMoneyListener2.getAuthValue();
        }
        return null;
    }

    public final String getBuildType() {
        IMoneyListener iMoneyListener = genericListener;
        if (iMoneyListener != null) {
            return iMoneyListener.getBuildType();
        }
        return null;
    }

    public final String getClientId() {
        IMoneyListener iMoneyListener = genericListener;
        if (iMoneyListener != null) {
            return iMoneyListener.getClientId();
        }
        return null;
    }

    public final Object getGtmValue(Context context, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        IMoneyListener iMoneyListener = genericListener;
        if (iMoneyListener != null) {
            return iMoneyListener.getGtmValue(context, key);
        }
        return null;
    }

    public final String getSsoToken(Context context) {
        IMoneyListener iMoneyListener = genericListener;
        if (iMoneyListener != null) {
            return iMoneyListener.getSSOToken(context);
        }
        return null;
    }

    public final String getUserId(Context context) {
        IMoneyListener iMoneyListener = genericListener;
        if (iMoneyListener != null) {
            return iMoneyListener.getUserId(context);
        }
        return null;
    }

    public final String getUserPancard(Context context) {
        IMoneyListener iMoneyListener = genericListener;
        if (iMoneyListener != null) {
            return iMoneyListener.getUserPancard(context);
        }
        return null;
    }

    public final synchronized void init(Application application2, boolean isLoggable2) {
        Intrinsics.checkNotNullParameter(application2, "application");
        if (!isInitCalled) {
            setApplication(application2);
            isLoggable = isLoggable2;
            isInitCalled = true;
        }
    }

    public final synchronized void initListeners(IMoneyListener genericListener2) {
        Objects.toString(genericListener2);
        genericListener = genericListener2;
    }

    public final boolean isInitCalled() {
        return isInitCalled;
    }

    public final boolean isLoggable() {
        return isLoggable;
    }

    public final Boolean isUserSignedIn(Context context) {
        IMoneyListener iMoneyListener = genericListener;
        if (iMoneyListener == null) {
            return Boolean.FALSE;
        }
        if (iMoneyListener != null) {
            return Boolean.valueOf(iMoneyListener.isUserSignedIn(context));
        }
        return null;
    }

    public final void openH5Container(Activity context, String verticalName, String appUniqueId, String url, String deepLinkUrl, Bundle bundle) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(url, "url");
        Objects.toString(bundle);
        IMoneyListener iMoneyListener = genericListener;
        if (iMoneyListener != null) {
            iMoneyListener.loadPage(context, verticalName, appUniqueId, url, deepLinkUrl, bundle);
        }
    }

    public final void openH5Deeplink(Activity context, String deepLinkUrl) {
        IMoneyListener iMoneyListener = genericListener;
        if (iMoneyListener != null) {
            iMoneyListener.loadh5Deeplink(context, deepLinkUrl);
        }
    }

    public final void openH5InitActivity(Activity activity, Intent pageIntent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pageIntent, "pageIntent");
        Intent intent = new Intent(activity, (Class<?>) H5MoneyActivity.class);
        intent.putExtras(pageIntent);
        activity.startActivity(intent);
    }

    public final void openPaytmAuthActivity(Activity activity) {
        IMoneyListener iMoneyListener = genericListener;
        if (iMoneyListener != null) {
            iMoneyListener.openPaytmAuth(activity);
        }
    }

    public final void sendPulseEvent(Context context, String screenName, String eventCategory, String eventAction, String eventLabel, String eventLabel2, String eventLabel3) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(eventLabel2, "eventLabel2");
        Intrinsics.checkNotNullParameter(eventLabel3, "eventLabel3");
        IMoneyListener iMoneyListener = genericListener;
        if (iMoneyListener != null) {
            iMoneyListener.sendAnalytics(context, screenName, eventCategory, eventAction, eventLabel, eventLabel2, eventLabel3);
        }
    }

    public final void setApplication(Application application2) {
        Intrinsics.checkNotNullParameter(application2, "<set-?>");
        application = application2;
    }

    public final void setInitCalled(boolean z10) {
        isInitCalled = z10;
    }

    public final void setLoggable(boolean z10) {
        isLoggable = z10;
    }
}
