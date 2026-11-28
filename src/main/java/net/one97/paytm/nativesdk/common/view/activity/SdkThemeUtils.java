package net.one97.paytm.nativesdk.common.view.activity;

import Kc.AAnYcst;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import androidx.core.view.ZIAa4n;
import androidx.core.widget.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import z6zhp7pd.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0007J\u001c\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\u0005H\u0007J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0003\u0010\f\u001a\u00020\u0005H\u0007J\b\u0010\u0011\u001a\u00020\u0005H\u0007J\u001c\u0010\u0012\u001a\u00020\u00052\b\b\u0001\u0010\u0013\u001a\u00020\u00052\b\b\u0001\u0010\u0014\u001a\u00020\u0005H\u0007J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J.\u0010\u0018\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0007¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/activity/SdkThemeUtils;", "", "<init>", "()V", "paytmThemeResId", "", "wrapWithTheme", "Landroid/content/Context;", "context", "wrapWithCleanTheme", "getDrawable", "Landroid/graphics/drawable/Drawable;", "drawableRes", "applyThemedCompoundButtonDrawable", "", "button", "Landroid/widget/CompoundButton;", "activityThemeRes", "themedDrawableRes", "lightRes", "darkRes", "applyStatusBar", "activity", "Landroid/app/Activity;", "inflateSafely", "Landroid/view/View;", "layoutRes", "parent", "Landroid/view/ViewGroup;", "attachToRoot", "", "PaytmThemedContext", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SdkThemeUtils {
    public static final int $stable = 0;
    public static final SdkThemeUtils INSTANCE = new SdkThemeUtils();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/activity/SdkThemeUtils$PaytmThemedContext;", "Landroid/view/ContextThemeWrapper;", "base", "Landroid/content/Context;", "themeResId", "", "<init>", "(Landroid/content/Context;I)V", "getResources", "Landroid/content/res/Resources;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PaytmThemedContext extends ContextThemeWrapper {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaytmThemedContext(Context base, int i10) {
            super(base, i10);
            Intrinsics.checkNotNullParameter(base, "base");
        }

        @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
        public Resources getResources() {
            Resources resources = getBaseContext().getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            return resources;
        }
    }

    private SdkThemeUtils() {
    }

    @JvmStatic
    public static final int activityThemeRes() {
        return PaytmSDK.isIsDarkModeEnabled() ? R.style.Theme_Paytm_Dark_NoActionBar_v3_Pg : R.style.Theme_Paytm_Light_NoActionBar_v3_Pg;
    }

    @JvmStatic
    public static final void applyStatusBar(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        if (window == null) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        View decorView = window.getDecorView();
        if (decorView == null) {
            return;
        }
        boolean zIsIsDarkModeEnabled = PaytmSDK.isIsDarkModeEnabled();
        ZIAa4n.aXYSYCVY(window, decorView).ivfTYNl(!zIsIsDarkModeEnabled);
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(zIsIsDarkModeEnabled ? systemUiVisibility & (-8193) : systemUiVisibility | 8192);
        window.setStatusBarColor(SafeColors.color(activity, AAnYcst.surface1, R.color.pg_surface_1));
    }

    @JvmStatic
    public static final void applyThemedCompoundButtonDrawable(CompoundButton button, int drawableRes) {
        Intrinsics.checkNotNullParameter(button, "button");
        RFQ3AA8.zDWsfFRp(button, null);
        button.setButtonTintList(null);
        Context context = button.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable drawable = getDrawable(context, drawableRes);
        if (drawable != null) {
            button.setButtonDrawable(drawable.mutate());
        }
        RFQ3AA8.zDWsfFRp(button, null);
        button.setButtonTintList(null);
    }

    public static /* synthetic */ void applyThemedCompoundButtonDrawable$default(CompoundButton compoundButton, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = R.drawable.radio_drawable;
        }
        applyThemedCompoundButtonDrawable(compoundButton, i10);
    }

    @JvmStatic
    public static final Drawable getDrawable(Context context, int drawableRes) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context contextWrapWithTheme = wrapWithTheme(context);
        return GU39Hcg.ivfTYNl(contextWrapWithTheme.getResources(), drawableRes, contextWrapWithTheme.getTheme());
    }

    @JvmStatic
    public static final View inflateSafely(Context context, int layoutRes, ViewGroup parent, boolean attachToRoot) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            View viewInflate2 = LayoutInflater.from(context).inflate(layoutRes, parent, attachToRoot);
            Intrinsics.checkNotNull(viewInflate2);
            return viewInflate2;
        } catch (RuntimeException e10) {
            LogUtility.printStackTrace("SdkThemeUtils", e10);
            try {
                viewInflate = LayoutInflater.from(wrapWithTheme(context)).inflate(layoutRes, parent, attachToRoot);
            } catch (RuntimeException e11) {
                LogUtility.printStackTrace("SdkThemeUtils", e11);
                viewInflate = LayoutInflater.from(wrapWithCleanTheme(context)).inflate(layoutRes, parent, attachToRoot);
            }
            Intrinsics.checkNotNull(viewInflate);
            return viewInflate;
        }
    }

    public static /* synthetic */ View inflateSafely$default(Context context, int i10, ViewGroup viewGroup, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            viewGroup = null;
        }
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        return inflateSafely(context, i10, viewGroup, z10);
    }

    @JvmStatic
    public static final int paytmThemeResId() {
        return PaytmSDK.isIsDarkModeEnabled() ? R.style.Theme_Paytm_Dark_NoActionBar_v3_Pg : R.style.Theme_Paytm_Light_NoActionBar_v3_Pg;
    }

    @JvmStatic
    public static final int themedDrawableRes(int lightRes, int darkRes) {
        return PaytmSDK.isIsDarkModeEnabled() ? darkRes : lightRes;
    }

    @JvmStatic
    public static final Context wrapWithCleanTheme(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new ContextThemeWrapper(context, paytmThemeResId());
    }

    @JvmStatic
    public static final Context wrapWithTheme(Context context) {
        Context baseContext;
        Intrinsics.checkNotNullParameter(context, "context");
        PaytmSDKCallbackListener callbackListener = PaytmSDK.getCallbackListener();
        if (callbackListener != null && (baseContext = callbackListener.getBaseContext(context)) != null) {
            context = baseContext;
        }
        return new PaytmThemedContext(context, paytmThemeResId());
    }
}
