package net.one97.storefront.view.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import androidx.fragment.app.UvR31Td;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.RedirectTrail;
import java.io.Serializable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.XaeRKn;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.IFragmentProvider;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.fragment.SFBaseFragment;
import net.one97.storefront.view.fragment.SFMenuItemFragment;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0003R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lnet/one97/storefront/view/activity/SFSliderActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "Lnet/one97/storefront/view/fragment/SFMenuItemFragment;", "getMenuFragment", "(Landroid/content/Intent;)Lnet/one97/storefront/view/fragment/SFMenuItemFragment;", "", "setStatusBar", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "finish", "", "url", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "screenName", "getScreenName", "setScreenName", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "getVerticalId", "()Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "setVerticalId", "(Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;)V", "", "isBackPressSFEnabled", "Z", "()Z", "setBackPressSFEnabled", "(Z)V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFSliderActivity extends PaytmActivity {
    public static final String CACHE_ENABLED = "cacheEnabled";
    public static final String CUSTOM_BOTTOM_SHEET = "CustomBottomSheet";
    public static final String SCREEN_NAME = "screen";
    public static final String URL_TYPE_SF_SLIDER = "sflandingslider";
    private boolean isBackPressSFEnabled = true;
    public String screenName;
    public String url;
    public CJRCommonNetworkCall.VerticalId verticalId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lnet/one97/storefront/view/activity/SFSliderActivity$Companion;", "", "<init>", "()V", "URL_TYPE_SF_SLIDER", "", "SCREEN_NAME", "CUSTOM_BOTTOM_SHEET", "CACHE_ENABLED", "getIntentForPreFetchedResponse", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "response", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent getIntentForPreFetchedResponse(Context context, HomeResponse response) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(response, "response");
            Intent intent = new Intent(context, (Class<?>) SFSliderActivity.class);
            intent.putExtra(SFConstants.PRE_FETCHED_RESPONSE, response);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finish$lambda$6(SFSliderActivity sFSliderActivity) {
        super.finish();
        sFSliderActivity.overridePendingTransition(0, 0);
    }

    private final SFMenuItemFragment getMenuFragment(Intent intent) {
        IFragmentProvider sliderFragmentProvider;
        String stringExtra = intent.getStringExtra(SFConstants.SF_BASE_VC_TAG);
        if (!StringUtils.isEmpty(stringExtra) && (sliderFragmentProvider = SFArtifact.getInstance().getCommunicationListener().getSliderFragmentProvider(stringExtra)) != null) {
            SFBaseFragment sFFragment = sliderFragmentProvider.getSFFragment();
            if (sFFragment instanceof SFMenuItemFragment) {
                LogUtils.d("SFSliderActivity", "getMenuFragment(): SFMenuItemFragment found for tag: " + stringExtra + " " + sFFragment);
                return (SFMenuItemFragment) sFFragment;
            }
            LogUtils.d("SFSliderActivity", "getMenuFragment(): SFMenuItemFragment not found for tag: " + stringExtra + ", using default SFMenuItemFragment, verticalfragment not a child of menuItemFragment " + sFFragment);
        }
        return new SFMenuItemFragment();
    }

    private final void setStatusBar() {
        Window window = getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.getDecorView().setSystemUiVisibility(RedirectTrail.MAX_SERIALIZED_LEN);
        window.setStatusBarColor(0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(SFArtifact.getInstance().getCommunicationListener().getBaseContext(newBase));
    }

    @Override // android.app.Activity
    public void finish() {
        new Handler().postDelayed(new Runnable() { // from class: net.one97.storefront.view.activity.RkdvoZ
            @Override // java.lang.Runnable
            public final void run() {
                SFSliderActivity.finish$lambda$6(this.njNibPNp);
            }
        }, 350L);
    }

    public final String getScreenName() {
        String str = this.screenName;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenName");
        return null;
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        Objects.toString(getIntent().getSerializableExtra("sf_menu_model"));
        return XaeRKn.NONE;
    }

    public final String getUrl() {
        String str = this.url;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("url");
        return null;
    }

    public final CJRCommonNetworkCall.VerticalId getVerticalId() {
        CJRCommonNetworkCall.VerticalId verticalId = this.verticalId;
        if (verticalId != null) {
            return verticalId;
        }
        Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
        return null;
    }

    /* JADX INFO: renamed from: isBackPressSFEnabled, reason: from getter */
    public final boolean getIsBackPressSFEnabled() {
        return this.isBackPressSFEnabled;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        ISFCommunicationListener communicationListener;
        boolean z10 = true;
        if (getIntent().getStringExtra("origin") == null || !StringsKt.equals$default(getIntent().getStringExtra("origin"), SFConstants.SF_MENU_WIDGET, false, 2, null)) {
            SFArtifact sFArtifact = SFArtifact.getInstance();
            Uc.AAnYcst.q1ORKN(this, (sFArtifact == null || (communicationListener = sFArtifact.getCommunicationListener()) == null || !communicationListener.isDarkThemeEnabled(this)) ? false : true, true);
            z10 = false;
        } else {
            Uc.AAnYcst.q1ORKN(this, getIntent().getBooleanExtra("is_dark", false), true);
        }
        try {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_sfslider);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            finish();
        }
        setStatusBar();
        if (!z10) {
            String stringExtra = getIntent().getStringExtra("deeplink");
            Serializable serializableExtra = getIntent().getSerializableExtra(SFConstants.PRE_FETCHED_RESPONSE);
            CustomBottomSheetDialog customBottomSheetDialog = new CustomBottomSheetDialog();
            Bundle bundle = new Bundle();
            bundle.putString("deeplink", stringExtra);
            bundle.putSerializable(SFConstants.PRE_FETCHED_RESPONSE, serializableExtra);
            customBottomSheetDialog.setArguments(bundle);
            customBottomSheetDialog.show(getSupportFragmentManager(), CUSTOM_BOTTOM_SHEET);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("sf_menu_model", getIntent().getSerializableExtra("sf_menu_model"));
        bundle2.putString(SFConstants.SF_BG_COLOR, getIntent().getStringExtra(SFConstants.SF_BG_COLOR));
        Objects.toString(getIntent().getSerializableExtra("sf_menu_model"));
        if (savedInstanceState == null) {
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            int i10 = R.id.root_view;
            Intent intent = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            SFMenuItemFragment menuFragment = getMenuFragment(intent);
            menuFragment.setArguments(bundle2);
            Unit unit = Unit.INSTANCE;
            uvR31TdRtsRj.n84TFkA9(i10, menuFragment, "sf_menu_model").q1ORKN();
        }
    }

    public final void setBackPressSFEnabled(boolean z10) {
        this.isBackPressSFEnabled = z10;
    }

    public final void setScreenName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenName = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final void setVerticalId(CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "<set-?>");
        this.verticalId = verticalId;
    }
}
