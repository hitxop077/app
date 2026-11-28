package com.paytm.sprint.sdk;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.PxxW8Q1;
import androidx.fragment.app.FragmentManager;
import com.paytm.sprint.sdk.color.SprintColorDelegate;
import com.paytm.sprint.sdk.sdui.actions.DataConfig;
import com.paytm.sprint.sdk.sdui.actions.LayoutConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0017\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/SprintActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "preOnCreate", "postOnCreate", "outState", "onSaveInstanceState", "", "containerId", "I", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SprintActivity extends PaytmActivity {
    public static final String DEFAULT_SPRINT_SDK_INITIALIZER_CLASS = "net.one97.paytm.sprintSdk.SprintSDKInitializer";
    private static final String EXTRA_MODEL = "sprint_model";
    private static final String KEY_CONTAINER_ID = "sprint_container_id";
    private int containerId = -1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    public static String hostSprintSdkInitializerClassName = "";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJX\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0015R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/SprintActivity$Companion;", "", "<init>", "()V", "hostSprintSdkInitializerClassName", "", "DEFAULT_SPRINT_SDK_INITIALIZER_CLASS", "EXTRA_MODEL", "KEY_CONTAINER_ID", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "model", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "layoutUrl", "dataUrl", p497q7.SFMiYa.EXTRA_LAYOUT_TYPE, "dataType", "title", p497q7.SFMiYa.EXTRAS, "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, String str, String str2, String str3, String str4, String str5, Map map, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                str3 = null;
            }
            if ((i10 & 16) != 0) {
                str4 = null;
            }
            if ((i10 & 32) != 0) {
                str5 = null;
            }
            if ((i10 & 64) != 0) {
                map = MapsKt.emptyMap();
            }
            return companion.createIntent(context, str, str2, str3, str4, str5, map);
        }

        public final Intent createIntent(Context context, SprintModelParcelable model) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(model, "model");
            Intent intent = new Intent(context, SprintAndroidPresentationHooksKt.resolveSprintActivityClass(model));
            intent.putExtra("sprint_model", model);
            return intent;
        }

        private Companion() {
        }

        public final Intent createIntent(Context context, String layoutUrl, String dataUrl, String layoutType, String dataType, String title, Map<String, String> extras) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(layoutUrl, "layoutUrl");
            Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
            Intrinsics.checkNotNullParameter(extras, "extras");
            String str = null;
            String str2 = null;
            return createIntent(context, SprintModelParcelable.INSTANCE.fromSprintModel(new SprintModel(new LayoutConfig(layoutUrl, str, layoutType, str2, MapsKt.emptyMap(), 2, (DefaultConstructorMarker) null), new DataConfig(dataUrl, str, dataType, str2, MapsKt.emptyMap(), null, 34, null), title, extras, null, null, null, null, null, 496, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.core.view.HTDmd onCreate$lambda$4(View v10, androidx.core.view.HTDmd windowInsets) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = windowInsets.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.osx7Pl0E());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = n1vNRFSdOsx7Pl0E.zDWsfFRp;
        v10.setLayoutParams(marginLayoutParams);
        return windowInsets;
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public net.one97.paytm.utils.XaeRKn getSystemBarInsetMode() {
        return net.one97.paytm.utils.XaeRKn.NAVIGATION_BAR;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        SprintColorDelegate colorDelegate;
        preOnCreate();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 35) {
            androidx.activity.NUIvmoc.eLbhX59K(this, null, null, 3, null);
        }
        super.onCreate(savedInstanceState);
        SprintSDK sprintSDK = SprintSDK.INSTANCE;
        if (!sprintSDK.isInitialized()) {
            SprintActivityKt.invokeHostSprintSdkInitializerIfPresent(this);
        }
        if (!sprintSDK.isInitialized()) {
            throw new IllegalArgumentException("SprintSDK must be initialized before using SprintActivity. Call SprintSDK.init(context, config) in Application.onCreate(), or ensure host SprintSDKInitializer.init calls SprintSDK.init. See logcat tag SprintActivity for reflection errors.");
        }
        SprintModelParcelable sprintModelParcelable = (SprintModelParcelable) getIntent().getParcelableExtra("sprint_model");
        if (sprintModelParcelable == null) {
            finish();
            return;
        }
        String title = sprintModelParcelable.getTitle();
        if (title != null) {
            setTitle(title);
        }
        int iIntValue = -1;
        int i11 = savedInstanceState != null ? savedInstanceState.getInt(KEY_CONTAINER_ID, -1) : -1;
        this.containerId = i11;
        if (i11 == -1) {
            this.containerId = View.generateViewId();
        }
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setId(this.containerId);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setContentView(frameLayout);
        if (i10 < 35) {
            androidx.core.view.B7egvu.oG3PNj(frameLayout, new androidx.core.view.RNKsLmd() { // from class: com.paytm.sprint.sdk.W7Cnq5
                @Override // androidx.core.view.RNKsLmd
                public final androidx.core.view.HTDmd onApplyWindowInsets(View view, androidx.core.view.HTDmd hTDmd) {
                    return SprintActivity.onCreate$lambda$4(view, hTDmd);
                }
            });
        }
        SprintConfig config = sprintSDK.getConfig();
        boolean zIsDarkMode = (config == null || (colorDelegate = config.getColorDelegate()) == null) ? false : colorDelegate.isDarkMode();
        Integer numResolveNavBarColorArgb = NavBarColorKt.resolveNavBarColorArgb(sprintModelParcelable.getExtras());
        if (numResolveNavBarColorArgb != null) {
            iIntValue = numResolveNavBarColorArgb.intValue();
        } else if (zIsDarkMode) {
            iIntValue = p497q7.SFMiYa.QR_KEY_BLACK;
        }
        getWindow().setNavigationBarColor(iIntValue);
        getWindow().setBackgroundDrawable(new ColorDrawable(iIntValue));
        PxxW8Q1 pxxW8Q1AXYSYCVY = androidx.core.view.ZIAa4n.aXYSYCVY(getWindow(), getWindow().getDecorView());
        pxxW8Q1AXYSYCVY.ivfTYNl(!zIsDarkMode);
        pxxW8Q1AXYSYCVY.zDWsfFRp(!zIsDarkMode);
        if (savedInstanceState == null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            androidx.fragment.app.UvR31Td uvR31TdRtsRj = supportFragmentManager.rtsRj();
            uvR31TdRtsRj.oyaOvpOs(frameLayout.getId(), SprintAndroidPresentationHooksKt.createSprintFragmentForPresentation(SprintActivitySafeAreaKt.withStatusBarSafeArea(sprintModelParcelable, this)));
            uvR31TdRtsRj.zPJpxWz();
        }
        postOnCreate();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_CONTAINER_ID, this.containerId);
    }

    public void postOnCreate() {
    }

    public void preOnCreate() {
    }
}
