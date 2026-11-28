package net.one97.paytm.oauth.h5;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class JmXmcSi {
    public static MY3jR aXYSYCVY;
    public static Application eLbhX59K;
    public static final JmXmcSi eszJ2B0a = new JmXmcSi();
    public static final int ivfTYNl = 8;
    public static Application.ActivityLifecycleCallbacks zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Application.ActivityLifecycleCallbacks {
        public final /* synthetic */ Activity njNibPNp;

        public AAnYcst(Activity activity) {
            this.njNibPNp = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity a10, Bundle bundle) {
            Intrinsics.checkNotNullParameter(a10, "a");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity a10) {
            Intrinsics.checkNotNullParameter(a10, "a");
            if (a10 == this.njNibPNp) {
                JmXmcSi.eszJ2B0a.aXYSYCVY(0);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity a10) {
            Intrinsics.checkNotNullParameter(a10, "a");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity a10) {
            Intrinsics.checkNotNullParameter(a10, "a");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity a10, Bundle outState) {
            Intrinsics.checkNotNullParameter(a10, "a");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity a10) {
            Intrinsics.checkNotNullParameter(a10, "a");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity a10) {
            Intrinsics.checkNotNullParameter(a10, "a");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final int eLbhX59K;
        public final Jg4Z0Io9 eszJ2B0a;
        public final WeakReference ivfTYNl;
        public final String zDWsfFRp;

        public MY3jR(Jg4Z0Io9 bridgeRequest, String panelType, int i10, String launchPath, WeakReference activityRef) {
            Intrinsics.checkNotNullParameter(bridgeRequest, "bridgeRequest");
            Intrinsics.checkNotNullParameter(panelType, "panelType");
            Intrinsics.checkNotNullParameter(launchPath, "launchPath");
            Intrinsics.checkNotNullParameter(activityRef, "activityRef");
            this.eszJ2B0a = bridgeRequest;
            this.aXYSYCVY = panelType;
            this.eLbhX59K = i10;
            this.zDWsfFRp = launchPath;
            this.ivfTYNl = activityRef;
        }

        public final Jg4Z0Io9 aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && this.eLbhX59K == mY3jR.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl);
        }

        public final WeakReference eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            return (((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
        }

        public final int ivfTYNl() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "PendingSettingsPanelRequest(bridgeRequest=" + this.eszJ2B0a + ", panelType=" + this.aXYSYCVY + ", subscriptionId=" + this.eLbhX59K + ", launchPath=" + this.zDWsfFRp + ", activityRef=" + this.ivfTYNl + ")";
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    public static final Unit osx7Pl0E(Bundle bundle, Context context, String str, boolean z10, boolean z11, boolean z12, boolean z13) {
        bundle.putBoolean("is_mobile_data_on", z13);
        bundle.putBoolean("mobile_data_enabled_for_sub_id", z12);
        bundle.putInt("default_data_subscription_id", NUIvmoc.eszJ2B0a.eszJ2B0a(context));
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        O5Z56VT6.oZ7qYn(o5z56vt6, CollectionsKt.listOf((Object[]) new String[]{str, "is_wifi_on=" + z10, "is_mobile_data_on=" + z13, "is_user_cancelled=" + z11, o5z56vt6.eszJ2B0a()}), null, null, 6, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void rtsRj(JmXmcSi jmXmcSi, Jg4Z0Io9 jg4Z0Io9, AfGFIA.MY3jR mY3jR, Bundle bundle, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            bundle = jmXmcSi.oZ7qYn(mY3jR);
        }
        jmXmcSi.jAM6dcNA(jg4Z0Io9, mY3jR, bundle);
    }

    public final void aXYSYCVY(int i10) {
        MY3jR mY3jROyaOvpOs = oyaOvpOs();
        if (mY3jROyaOvpOs == null) {
            return;
        }
        rjljd6i(mY3jROyaOvpOs, i10);
    }

    public final Bundle dUI84(Context context, MY3jR mY3jR, int i10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("success", true);
        bundle.putBoolean("panel_supported", true);
        bundle.putBoolean("fallback_required", false);
        bundle.putString("launch_path", mY3jR.eLbhX59K());
        bundle.putString("panel_type", mY3jR.zDWsfFRp());
        bundle.putInt("activity_result_code", i10);
        boolean z10 = i10 != -1;
        bundle.putBoolean("is_user_cancelled", z10);
        String strZDWsfFRp = mY3jR.zDWsfFRp();
        if (!Intrinsics.areEqual(strZDWsfFRp, "wifi")) {
            if (Intrinsics.areEqual(strZDWsfFRp, "internet_connectivity")) {
                boolean zMTWLV = mTWLV(context);
                bundle.putBoolean("is_wifi_on", zMTWLV);
                ivfTYNl(context, mY3jR.ivfTYNl(), bundle, mY3jR.zDWsfFRp(), zMTWLV, z10);
            }
            return bundle;
        }
        boolean zMTWLV2 = mTWLV(context);
        bundle.putBoolean("is_wifi_on", zMTWLV2);
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        O5Z56VT6.oZ7qYn(o5z56vt6, CollectionsKt.listOf((Object[]) new String[]{mY3jR.zDWsfFRp(), "is_wifi_on=" + zMTWLV2, "is_mobile_data_on=unknown", "is_user_cancelled=" + z10, o5z56vt6.eszJ2B0a()}), null, null, 6, null);
        return bundle;
    }

    public final void ivfTYNl(final Context context, int i10, final Bundle bundle, final String str, final boolean z10, final boolean z11) {
        if (i10 == -1) {
            i10 = 0;
        }
        NUIvmoc.eszJ2B0a.eLbhX59K(context, i10, new Function2() { // from class: net.one97.paytm.oauth.h5.AXWzg4r
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return JmXmcSi.osx7Pl0E(bundle, context, str, z10, z11, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
            }
        });
    }

    public final void jAM6dcNA(Jg4Z0Io9 jg4Z0Io9, AfGFIA.MY3jR mY3jR, Bundle bundle) {
        if (mY3jR instanceof AfGFIA.MY3jR.RFQ3AA8) {
            XR9Xco xR9XcoAXYSYCVY = jg4Z0Io9.aXYSYCVY();
            if (xR9XcoAXYSYCVY != null) {
                xR9XcoAXYSYCVY.onSuccess(bundle);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(mY3jR, AfGFIA.MY3jR.C1700MY3jR.eszJ2B0a)) {
            XR9Xco xR9XcoAXYSYCVY2 = jg4Z0Io9.aXYSYCVY();
            if (xR9XcoAXYSYCVY2 != null) {
                xR9XcoAXYSYCVY2.eszJ2B0a(bundle);
                return;
            }
            return;
        }
        if (!(mY3jR instanceof AfGFIA.MY3jR.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        XR9Xco xR9XcoAXYSYCVY3 = jg4Z0Io9.aXYSYCVY();
        if (xR9XcoAXYSYCVY3 != null) {
            xR9XcoAXYSYCVY3.eszJ2B0a(bundle);
        }
    }

    public final boolean mTWLV(Context context) {
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        return ((WifiManager) systemService).isWifiEnabled();
    }

    public final void n84TFkA9() {
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = zDWsfFRp;
        if (activityLifecycleCallbacks == null) {
            return;
        }
        Application application = eLbhX59K;
        zDWsfFRp = null;
        eLbhX59K = null;
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    public final Bundle oZ7qYn(AfGFIA.MY3jR mY3jR) {
        Bundle bundle = new Bundle();
        if (mY3jR instanceof AfGFIA.MY3jR.RFQ3AA8) {
            bundle.putBoolean("success", true);
            bundle.putBoolean("fallback_required", false);
            bundle.putString("launch_path", ((AfGFIA.MY3jR.RFQ3AA8) mY3jR).eszJ2B0a());
            return bundle;
        }
        if (Intrinsics.areEqual(mY3jR, AfGFIA.MY3jR.C1700MY3jR.eszJ2B0a)) {
            bundle.putBoolean("success", false);
            bundle.putBoolean("fallback_required", true);
            return bundle;
        }
        if (!(mY3jR instanceof AfGFIA.MY3jR.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        bundle.putBoolean("success", false);
        bundle.putBoolean("fallback_required", true);
        zDWsfFRp(bundle, ((AfGFIA.MY3jR.AAnYcst) mY3jR).eszJ2B0a());
        return bundle;
    }

    public final MY3jR oyaOvpOs() {
        MY3jR mY3jR = aXYSYCVY;
        if (mY3jR == null) {
            return null;
        }
        aXYSYCVY = null;
        n84TFkA9();
        return mY3jR;
    }

    public final void q1ORKN(Activity activity, Jg4Z0Io9 h5BridgeRequest, Bundle bundle) {
        AfGFIA.MY3jR mY3jROsx7Pl0E;
        String string;
        Intrinsics.checkNotNullParameter(h5BridgeRequest, "h5BridgeRequest");
        String string2 = (bundle == null || (string = bundle.getString("panel_type")) == null) ? null : StringsKt.trim((CharSequence) string).toString();
        if (string2 == null) {
            string2 = "";
        }
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        O5Z56VT6.zDWsfFRp(o5z56vt6, "deb_connectivity_settings_panel", "deb_connectivity_panel_launched", CollectionsKt.listOf((Object[]) new String[]{string2, o5z56vt6.eszJ2B0a()}), null, 8, null);
        if (Build.VERSION.SDK_INT < 29) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("success", false);
            bundle2.putBoolean("panel_supported", false);
            bundle2.putBoolean("fallback_required", true);
            O5Z56VT6.osx7Pl0E(o5z56vt6, "deb_connectivity_settings_panel", "deb_connectivity_panel_launched", CollectionsKt.listOf((Object[]) new String[]{string2, "panel_supported=false", "fallback_required=true", "success=false", o5z56vt6.eszJ2B0a()}), "panel_unsupported_api", null, 16, null);
            XR9Xco xR9XcoAXYSYCVY = h5BridgeRequest.aXYSYCVY();
            if (xR9XcoAXYSYCVY != null) {
                xR9XcoAXYSYCVY.onSuccess(bundle2);
            }
        } else {
            int i10 = bundle != null ? bundle.getInt(SDKConstants.GA_SUBS_ID, -1) : -1;
            if (activity == null || string2.length() == 0) {
                o5z56vt6.ivfTYNl("deb_connectivity_settings_panel", "deb_connectivity_panel_launched", CollectionsKt.listOf((Object[]) new String[]{string2, "success=false", "invalid_param", o5z56vt6.eszJ2B0a()}), "invalid_param", "invalid_or_missing_input");
                AliKj1I.eImdmIyv(h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
                return;
            }
            if (!yxejkub()) {
                if (Intrinsics.areEqual(string2, "wifi")) {
                    mY3jROsx7Pl0E = AfGFIA.eszJ2B0a.uYRSwDm(activity);
                } else {
                    if (!Intrinsics.areEqual(string2, "internet_connectivity")) {
                        o5z56vt6.ivfTYNl("deb_connectivity_settings_panel", "deb_connectivity_panel_launched", CollectionsKt.listOf((Object[]) new String[]{string2, "success=false", "invalid_panel_type", o5z56vt6.eszJ2B0a()}), "invalid_panel_type", "invalid_panel_type");
                        AliKj1I.eImdmIyv(h5BridgeRequest, "Invalid panel_type", 1002);
                        return;
                    }
                    mY3jROsx7Pl0E = AfGFIA.eszJ2B0a.osx7Pl0E(activity);
                }
                AfGFIA.MY3jR mY3jR = mY3jROsx7Pl0E;
                Bundle bundleOZ7qYn = oZ7qYn(mY3jR);
                bundleOZ7qYn.putBoolean("panel_supported", true);
                boolean z10 = mY3jR instanceof AfGFIA.MY3jR.RFQ3AA8;
                String str = "success=" + z10;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("fallback_required=");
                sb2.append(!z10);
                o5z56vt6.ivfTYNl("deb_connectivity_settings_panel", "deb_connectivity_panel_launched", CollectionsKt.listOf((Object[]) new String[]{string2, "panel_supported=true", str, sb2.toString(), o5z56vt6.eszJ2B0a()}), z10 ? "launched" : "launch_failed", z10 ? "" : "fallback_required");
                if (z10) {
                    Intrinsics.checkNotNull(mY3jR, "null cannot be cast to non-null type net.one97.paytm.oauth.h5.SettingsConnectivityLauncher.LaunchResult.Success");
                    aXYSYCVY = new MY3jR(h5BridgeRequest, string2, i10, ((AfGFIA.MY3jR.RFQ3AA8) mY3jR).eszJ2B0a(), new WeakReference(activity));
                    rJCQt16(activity);
                    return;
                } else {
                    XR9Xco xR9XcoAXYSYCVY2 = h5BridgeRequest.aXYSYCVY();
                    if (xR9XcoAXYSYCVY2 != null) {
                        xR9XcoAXYSYCVY2.eszJ2B0a(bundleOZ7qYn);
                        return;
                    }
                    return;
                }
            }
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean("success", false);
            bundle3.putBoolean("panel_supported", true);
            bundle3.putBoolean("fallback_required", false);
            bundle3.putString("reason", "Settings panel already in progress");
            o5z56vt6.ivfTYNl("deb_connectivity_settings_panel", "deb_connectivity_panel_launched", CollectionsKt.listOf((Object[]) new String[]{string2, "success=false", "settings_panel_already_in_progress", "panel_supported=true", o5z56vt6.eszJ2B0a()}), "already_in_progress", "settings_panel_already_in_progress");
            XR9Xco xR9XcoAXYSYCVY3 = h5BridgeRequest.aXYSYCVY();
            if (xR9XcoAXYSYCVY3 != null) {
                xR9XcoAXYSYCVY3.eszJ2B0a(bundle3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:51:0x0104  */
    /* JADX WARN: Code duplicated, block: B:54:0x0137  */
    /* JADX WARN: Code duplicated, block: B:56:0x013b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0142  */
    public final void qLLw0g(Activity activity, Jg4Z0Io9 h5BridgeRequest, Bundle bundle) {
        AfGFIA.MY3jR mY3jRDUI84;
        boolean z10;
        AfGFIA.MY3jR.RFQ3AA8 rfq3aa8;
        String strEszJ2B0a;
        String str;
        String string;
        Intrinsics.checkNotNullParameter(h5BridgeRequest, "h5BridgeRequest");
        String string2 = (bundle == null || (string = bundle.getString("settings_target")) == null) ? null : StringsKt.trim((CharSequence) string).toString();
        if (string2 == null) {
            string2 = "";
        }
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        O5Z56VT6.zDWsfFRp(o5z56vt6, "deb_connectivity_full_settings", "deb_connectivity_settings_launched", CollectionsKt.listOf((Object[]) new String[]{string2, o5z56vt6.eszJ2B0a()}), null, 8, null);
        if (string2.length() == 0) {
            o5z56vt6.ivfTYNl("deb_connectivity_full_settings", "deb_connectivity_settings_launched", CollectionsKt.listOf((Object[]) new String[]{string2, "success=false", "invalid_param", o5z56vt6.eszJ2B0a()}), "invalid_param", "invalid_or_missing_input");
            AliKj1I.eImdmIyv(h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
            return;
        }
        if (activity == null) {
            o5z56vt6.ivfTYNl("deb_connectivity_full_settings", "deb_connectivity_settings_launched", CollectionsKt.listOf((Object[]) new String[]{string2, "success=false", "invalid_param", o5z56vt6.eszJ2B0a()}), "invalid_param", "activity_null");
            AliKj1I.eImdmIyv(h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
            return;
        }
        int i10 = bundle != null ? bundle.getInt(SDKConstants.GA_SUBS_ID, -1) : -1;
        int iHashCode = string2.hashCode();
        if (iHashCode == -1314247385) {
            if (string2.equals("mobile_data")) {
                mY3jRDUI84 = AfGFIA.eszJ2B0a.dUI84(activity);
                z10 = mY3jRDUI84 instanceof AfGFIA.MY3jR.RFQ3AA8;
                if (z10) {
                    rfq3aa8 = (AfGFIA.MY3jR.RFQ3AA8) mY3jRDUI84;
                } else {
                    rfq3aa8 = null;
                }
                if (rfq3aa8 != null) {
                }
                if (strEszJ2B0a == null) {
                    strEszJ2B0a = "";
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("fallback_required=");
                sb2.append(!z10);
                List listListOf = CollectionsKt.listOf((Object[]) new String[]{string2, "success=" + z10, sb2.toString(), strEszJ2B0a, o5z56vt6.eszJ2B0a()});
                if (z10) {
                    str = "launched";
                } else {
                    str = "launch_failed";
                }
                o5z56vt6.ivfTYNl("deb_connectivity_full_settings", "deb_connectivity_settings_launched", listListOf, str, z10 ? "" : "fallback_required");
                rtsRj(this, h5BridgeRequest, mY3jRDUI84, null, 4, null);
                return;
            }
            o5z56vt6.ivfTYNl("deb_connectivity_full_settings", "deb_connectivity_settings_launched", CollectionsKt.listOf((Object[]) new String[]{string2, "success=false", "invalid_settings_target", o5z56vt6.eszJ2B0a()}), "invalid_settings_target", "invalid_settings_target");
            AliKj1I.eImdmIyv(h5BridgeRequest, "Invalid settings_target", 1002);
        }
        if (iHashCode == 3649301) {
            if (string2.equals("wifi")) {
                mY3jRDUI84 = AfGFIA.eszJ2B0a.uTIfLNK0(activity);
                z10 = mY3jRDUI84 instanceof AfGFIA.MY3jR.RFQ3AA8;
                if (z10) {
                    rfq3aa8 = (AfGFIA.MY3jR.RFQ3AA8) mY3jRDUI84;
                } else {
                    rfq3aa8 = null;
                }
                if (rfq3aa8 != null) {
                }
                if (strEszJ2B0a == null) {
                    strEszJ2B0a = "";
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append("fallback_required=");
                sb3.append(!z10);
                List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{string2, "success=" + z10, sb3.toString(), strEszJ2B0a, o5z56vt6.eszJ2B0a()});
                if (z10) {
                    str = "launched";
                } else {
                    str = "launch_failed";
                }
                o5z56vt6.ivfTYNl("deb_connectivity_full_settings", "deb_connectivity_settings_launched", listListOf2, str, z10 ? "" : "fallback_required");
                rtsRj(this, h5BridgeRequest, mY3jRDUI84, null, 4, null);
                return;
            }
            o5z56vt6.ivfTYNl("deb_connectivity_full_settings", "deb_connectivity_settings_launched", CollectionsKt.listOf((Object[]) new String[]{string2, "success=false", "invalid_settings_target", o5z56vt6.eszJ2B0a()}), "invalid_settings_target", "invalid_settings_target");
            AliKj1I.eImdmIyv(h5BridgeRequest, "Invalid settings_target", 1002);
        }
        if (iHashCode == 578408337 && string2.equals("mobile_network")) {
            mY3jRDUI84 = i10 != -1 ? AfGFIA.eszJ2B0a.rjljd6i(activity, i10) : AfGFIA.eszJ2B0a.oZ7qYn(activity);
            z10 = mY3jRDUI84 instanceof AfGFIA.MY3jR.RFQ3AA8;
            if (z10) {
                rfq3aa8 = (AfGFIA.MY3jR.RFQ3AA8) mY3jRDUI84;
            } else {
                rfq3aa8 = null;
            }
            strEszJ2B0a = rfq3aa8 != null ? rfq3aa8.eszJ2B0a() : null;
            if (strEszJ2B0a == null) {
                strEszJ2B0a = "";
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append("fallback_required=");
            sb4.append(!z10);
            List listListOf3 = CollectionsKt.listOf((Object[]) new String[]{string2, "success=" + z10, sb4.toString(), strEszJ2B0a, o5z56vt6.eszJ2B0a()});
            if (z10) {
                str = "launched";
            } else {
                str = "launch_failed";
            }
            o5z56vt6.ivfTYNl("deb_connectivity_full_settings", "deb_connectivity_settings_launched", listListOf3, str, z10 ? "" : "fallback_required");
            rtsRj(this, h5BridgeRequest, mY3jRDUI84, null, 4, null);
            return;
        }
        o5z56vt6.ivfTYNl("deb_connectivity_full_settings", "deb_connectivity_settings_launched", CollectionsKt.listOf((Object[]) new String[]{string2, "success=false", "invalid_settings_target", o5z56vt6.eszJ2B0a()}), "invalid_settings_target", "invalid_settings_target");
        AliKj1I.eImdmIyv(h5BridgeRequest, "Invalid settings_target", 1002);
    }

    public final void rJCQt16(Activity activity) {
        n84TFkA9();
        Application application = activity.getApplication();
        AAnYcst aAnYcst = new AAnYcst(activity);
        eLbhX59K = application;
        zDWsfFRp = aAnYcst;
        application.registerActivityLifecycleCallbacks(aAnYcst);
    }

    public final void rjljd6i(MY3jR mY3jR, int i10) {
        Bundle bundleDUI84 = dUI84(OauthModule.uTIfLNK0().getApplicationContext(), mY3jR, i10);
        XR9Xco xR9XcoAXYSYCVY = mY3jR.aXYSYCVY().aXYSYCVY();
        if (xR9XcoAXYSYCVY != null) {
            xR9XcoAXYSYCVY.onSuccess(bundleDUI84);
        }
    }

    public final void uTIfLNK0(Activity activity, Jg4Z0Io9 h5BridgeRequest, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(h5BridgeRequest, "h5BridgeRequest");
        String string2 = (bundle == null || (string = bundle.getString("component_class")) == null) ? null : StringsKt.trim((CharSequence) string).toString();
        if (string2 == null) {
            string2 = "";
        }
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        String strQLLw0g = o5z56vt6.qLLw0g(string2);
        O5Z56VT6.zDWsfFRp(o5z56vt6, "deb_connectivity_sim_manager", "deb_connectivity_sim_manager_launched", CollectionsKt.listOf((Object[]) new String[]{strQLLw0g, o5z56vt6.eszJ2B0a()}), null, 8, null);
        if (string2.length() != 0) {
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            if (afGFIA.yxejkub(string2) != null) {
                if (activity == null) {
                    o5z56vt6.ivfTYNl("deb_connectivity_sim_manager", "deb_connectivity_sim_manager_launched", CollectionsKt.listOf((Object[]) new String[]{strQLLw0g, "success=false", "invalid_param", o5z56vt6.eszJ2B0a()}), "invalid_param", "activity_null");
                    AliKj1I.eImdmIyv(h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
                    return;
                }
                int i10 = bundle != null ? bundle.getInt(SDKConstants.GA_SUBS_ID, -1) : -1;
                String string3 = bundle != null ? bundle.getString("spa_destination") : null;
                Intent intent = new Intent();
                intent.setComponent(afGFIA.yxejkub(string2));
                if (i10 != -1) {
                    intent.putExtra("android.provider.extra.SUB_ID", i10);
                }
                if (string3 != null) {
                    intent.putExtra("spaActivityDestination", string3);
                }
                boolean zELbhX59K = afGFIA.eLbhX59K(activity, intent);
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("activity_found", zELbhX59K);
                if (!zELbhX59K) {
                    bundle2.putBoolean("success", false);
                    bundle2.putBoolean("fallback_required", true);
                    o5z56vt6.ivfTYNl("deb_connectivity_sim_manager", "deb_connectivity_sim_manager_launched", CollectionsKt.listOf((Object[]) new String[]{strQLLw0g, "activity_found=false", "success=false", "fallback_required=true", o5z56vt6.eszJ2B0a()}), "activity_not_found", "fallback_required");
                    XR9Xco xR9XcoAXYSYCVY = h5BridgeRequest.aXYSYCVY();
                    if (xR9XcoAXYSYCVY != null) {
                        xR9XcoAXYSYCVY.eszJ2B0a(bundle2);
                        return;
                    }
                    return;
                }
                AfGFIA.MY3jR mY3jRQ1ORKN = afGFIA.q1ORKN(activity, string2, i10, string3);
                Bundle bundleOZ7qYn = oZ7qYn(mY3jRQ1ORKN);
                bundleOZ7qYn.putBoolean("activity_found", true);
                boolean z10 = mY3jRQ1ORKN instanceof AfGFIA.MY3jR.RFQ3AA8;
                String str = "success=" + z10;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("fallback_required=");
                sb2.append(!z10);
                o5z56vt6.ivfTYNl("deb_connectivity_sim_manager", "deb_connectivity_sim_manager_launched", CollectionsKt.listOf((Object[]) new String[]{strQLLw0g, "activity_found=true", str, sb2.toString(), o5z56vt6.eszJ2B0a()}), z10 ? "launched" : "launch_failed", z10 ? "" : "fallback_required");
                jAM6dcNA(h5BridgeRequest, mY3jRQ1ORKN, bundleOZ7qYn);
                return;
            }
        }
        o5z56vt6.ivfTYNl("deb_connectivity_sim_manager", "deb_connectivity_sim_manager_launched", CollectionsKt.listOf((Object[]) new String[]{strQLLw0g, "success=false", "activity_found=false", "invalid_param", o5z56vt6.eszJ2B0a()}), "invalid_param", "invalid_component_class");
        AliKj1I.eImdmIyv(h5BridgeRequest, "Invalid or missing component_class", 1002);
    }

    public final boolean uYRSwDm(int i10, int i11, Intent intent) {
        int i12;
        MY3jR mY3jROyaOvpOs;
        MY3jR mY3jR = aXYSYCVY;
        if (mY3jR == null) {
            return false;
        }
        String strZDWsfFRp = mY3jR.zDWsfFRp();
        if (Intrinsics.areEqual(strZDWsfFRp, "wifi")) {
            i12 = 2801;
        } else {
            if (!Intrinsics.areEqual(strZDWsfFRp, "internet_connectivity")) {
                return false;
            }
            i12 = 2802;
        }
        if (i10 != i12 || (mY3jROyaOvpOs = oyaOvpOs()) == null) {
            return false;
        }
        rjljd6i(mY3jROyaOvpOs, i11);
        return true;
    }

    public final boolean yxejkub() {
        MY3jR mY3jR = aXYSYCVY;
        if (mY3jR == null) {
            return false;
        }
        Activity activity = (Activity) mY3jR.eszJ2B0a().get();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            return true;
        }
        aXYSYCVY(0);
        return false;
    }

    public final void zDWsfFRp(Bundle bundle, String str) {
        bundle.putString("reason", str);
        bundle.putString("error_response_message", str);
    }

    public final void zPJpxWz(Activity activity, Jg4Z0Io9 h5BridgeRequest, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(h5BridgeRequest, "h5BridgeRequest");
        String string2 = (bundle == null || (string = bundle.getString("component_class")) == null) ? null : StringsKt.trim((CharSequence) string).toString();
        if (string2 == null) {
            string2 = "";
        }
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        String strQLLw0g = o5z56vt6.qLLw0g(string2);
        O5Z56VT6.zDWsfFRp(o5z56vt6, "deb_connectivity_intent_probe", "deb_connectivity_intent_probed", CollectionsKt.listOf((Object[]) new String[]{strQLLw0g, o5z56vt6.eszJ2B0a()}), null, 8, null);
        if (string2.length() != 0) {
            AfGFIA afGFIA = AfGFIA.eszJ2B0a;
            if (afGFIA.yxejkub(string2) != null) {
                if (activity == null) {
                    o5z56vt6.ivfTYNl("deb_connectivity_intent_probe", "deb_connectivity_intent_probed", CollectionsKt.listOf((Object[]) new String[]{strQLLw0g, "success=false", "invalid_param", o5z56vt6.eszJ2B0a()}), "invalid_param", "activity_null");
                    AliKj1I.eImdmIyv(h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
                    return;
                }
                int i10 = bundle != null ? bundle.getInt(SDKConstants.GA_SUBS_ID, -1) : -1;
                String string3 = bundle != null ? bundle.getString("spa_destination") : null;
                Intent intent = new Intent();
                intent.setComponent(afGFIA.yxejkub(string2));
                if (i10 != -1) {
                    intent.putExtra("android.provider.extra.SUB_ID", i10);
                }
                if (string3 != null) {
                    intent.putExtra("spaActivityDestination", string3);
                }
                boolean zELbhX59K = afGFIA.eLbhX59K(activity, intent);
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("success", true);
                bundle2.putBoolean("activity_found", zELbhX59K);
                O5Z56VT6.osx7Pl0E(o5z56vt6, "deb_connectivity_intent_probe", "deb_connectivity_intent_probed", CollectionsKt.listOf((Object[]) new String[]{strQLLw0g, "activity_found=" + zELbhX59K, "success=true", o5z56vt6.eszJ2B0a()}), "probed", null, 16, null);
                h5BridgeRequest.zDWsfFRp(bundle2);
                return;
            }
        }
        o5z56vt6.ivfTYNl("deb_connectivity_intent_probe", "deb_connectivity_intent_probed", CollectionsKt.listOf((Object[]) new String[]{strQLLw0g, "success=false", "activity_found=false", "invalid_param", o5z56vt6.eszJ2B0a()}), "invalid_param", "invalid_component_class");
        AliKj1I.eImdmIyv(h5BridgeRequest, "Invalid or missing component_class", 1002);
    }
}
