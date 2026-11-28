package net.one97.paytm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Spinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class ActivitySfHomeDebugBinding extends VI3TfJlk {
    public final SwitchCompat DarkModeUIDebug;
    public final SwitchCompat EnforceDeeplinkUrlAllowlist;
    public final SwitchCompat IgnoreDarkBottomTab;
    public final SwitchCompat IgnoreJsFileInOmSDK;
    public final SwitchCompat IgnoreLightBottomTab;
    public final AppCompatTextView addReminderData;
    public final AppCompatTextView addSFVerticalCache;
    public final SwitchCompat collectRequestV1;
    public final SwitchCompat disableLighterApiCallPush;
    public final SwitchCompat disablePaytmTrueTime;
    public final SwitchCompat disableReccoInsertionFromChatSendBird;
    public final SwitchCompat homePageMockUrl;
    public final SwitchCompat homePageTestUrl;
    public final Spinner mockDarkLandingScreenSpinner;
    public final AppCompatTextView mockHomePageUrl;
    public final AppCompatTextView removeSFVerticalCache;
    public final Toolbar toolbar;
    public final AppCompatTextView updateIslandPopupDismissTime;

    public ActivitySfHomeDebugBinding(Object obj, View view, int i10, SwitchCompat switchCompat, SwitchCompat switchCompat2, SwitchCompat switchCompat3, SwitchCompat switchCompat4, SwitchCompat switchCompat5, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, SwitchCompat switchCompat6, SwitchCompat switchCompat7, SwitchCompat switchCompat8, SwitchCompat switchCompat9, SwitchCompat switchCompat10, SwitchCompat switchCompat11, Spinner spinner, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, Toolbar toolbar, AppCompatTextView appCompatTextView5) {
        super(obj, view, i10);
        this.DarkModeUIDebug = switchCompat;
        this.EnforceDeeplinkUrlAllowlist = switchCompat2;
        this.IgnoreDarkBottomTab = switchCompat3;
        this.IgnoreJsFileInOmSDK = switchCompat4;
        this.IgnoreLightBottomTab = switchCompat5;
        this.addReminderData = appCompatTextView;
        this.addSFVerticalCache = appCompatTextView2;
        this.collectRequestV1 = switchCompat6;
        this.disableLighterApiCallPush = switchCompat7;
        this.disablePaytmTrueTime = switchCompat8;
        this.disableReccoInsertionFromChatSendBird = switchCompat9;
        this.homePageMockUrl = switchCompat10;
        this.homePageTestUrl = switchCompat11;
        this.mockDarkLandingScreenSpinner = spinner;
        this.mockHomePageUrl = appCompatTextView3;
        this.removeSFVerticalCache = appCompatTextView4;
        this.toolbar = toolbar;
        this.updateIslandPopupDismissTime = appCompatTextView5;
    }

    public static ActivitySfHomeDebugBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ActivitySfHomeDebugBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ActivitySfHomeDebugBinding bind(View view, Object obj) {
        return (ActivitySfHomeDebugBinding) VI3TfJlk.bind(obj, view, R.layout.activity_sf_home_debug);
    }

    @Deprecated
    public static ActivitySfHomeDebugBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ActivitySfHomeDebugBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_sf_home_debug, viewGroup, z10, obj);
    }

    public static ActivitySfHomeDebugBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ActivitySfHomeDebugBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivitySfHomeDebugBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_sf_home_debug, null, false, obj);
    }
}
