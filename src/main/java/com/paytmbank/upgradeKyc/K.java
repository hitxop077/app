package com.paytmbank.upgradeKyc;

import S8.Bv3FS;
import S8.Gyx10a;
import S8.QChIE25g;
import S8.SFMiYa;
import S8.U080F;
import S8.UvR31Td;
import S8.VVpVRy;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import com.paytmbank.upgradeKyc.helper.UpgradeKycGTMHelper;
import com.paytmbank.upgradeKyc.helper.UpgradeKycHelper;
import fc6oya3h.RFQ3AA8;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class K extends PaytmActivity {
    public FrameLayout container;
    private TextView header;
    private boolean isKeyBrdAlertShown;
    private boolean isTbJCheckEnable;
    private Toolbar toolbar;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements UvR31Td {
        public MY3jR() {
        }

        @Override // S8.UvR31Td
        public void a(boolean z10) {
            if (!z10 || K.this.isKeyBrdAlertShown) {
                return;
            }
            K.this.isKeyBrdAlertShown = true;
            QChIE25g.eszJ2B0a.zDWsfFRp(K.this, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void eventsForAnalytics$kyc_consumerAppRelease$default(K k10, String str, String str2, HashMap map, String str3, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: eventsForAnalytics");
        }
        if ((i10 & 4) != 0) {
            map = null;
        }
        if ((i10 & 8) != 0) {
            str3 = "signal";
        }
        k10.eventsForAnalytics$kyc_consumerAppRelease(str, str2, map, str3);
    }

    public static /* synthetic */ void pulseEventsForAnalytics$default(K k10, String str, String str2, HashMap map, String str3, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pulseEventsForAnalytics");
        }
        if ((i10 & 4) != 0) {
            map = null;
        }
        HashMap map2 = map;
        if ((i10 & 8) != 0) {
            str3 = "signal";
        }
        String str4 = str3;
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        k10.a(str, str2, map2, str4, z10);
    }

    public final void a() {
        QChIE25g qChIE25g = QChIE25g.eszJ2B0a;
        if (qChIE25g.eLbhX59K()) {
            qChIE25g.dUI84(this, new MY3jR());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getBaseContext(newBase));
    }

    public final FrameLayout getContainer() {
        FrameLayout frameLayout = this.container;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("container");
        return null;
    }

    public final ViewGroup getContentRoot(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewFindViewById = activity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (ViewGroup) viewFindViewById;
    }

    public abstract int getLayoutId();

    public abstract int getToolbarLayoutId();

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.paytmbank.upgradeKyc.MY3jR.eszJ2B0a.zDWsfFRp(this);
        UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
        Boolean boolValueOf = companion != null ? Boolean.valueOf(companion.getTapjackingCheckEnable()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        this.isTbJCheckEnable = boolValueOf.booleanValue();
        setContentView(U080F.activity_toolbar_upgrade_kyc);
        if (getToolbarLayoutId() != -1) {
            setTheme(Gyx10a.KycThemeNoActionBar);
            View viewInflate = getLayoutInflater().inflate(getToolbarLayoutId(), (ViewGroup) null);
            View viewFindViewById = findViewById(SFMiYa.toolbarLayout);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) viewFindViewById).addView(viewInflate);
            this.toolbar = (Toolbar) viewInflate.findViewById(SFMiYa.toolbar);
            this.header = (TextView) viewInflate.findViewById(SFMiYa.tvHeaderMsg);
            setSupportActionBar(this.toolbar);
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.wtGiK9b(VVpVRy.back_arrow);
            }
            ActionBar supportActionBar2 = getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.eImdmIyv(true);
            }
            ActionBar supportActionBar3 = getSupportActionBar();
            if (supportActionBar3 != null) {
                supportActionBar3.sMxPLer(true);
            }
            ActionBar supportActionBar4 = getSupportActionBar();
            if (supportActionBar4 != null) {
                supportActionBar4.mK94T(false);
            }
            ActionBar supportActionBar5 = getSupportActionBar();
            if (supportActionBar5 != null) {
                supportActionBar5.gA0EO(true);
            }
            ActionBar supportActionBar6 = getSupportActionBar();
            if (supportActionBar6 != null) {
                supportActionBar6.oyaOvpOs(new ColorDrawable(RFQ3AA8.eLbhX59K(this, Bv3FS.white)));
            }
        } else {
            setTheme(Gyx10a.KycThemeNoActionBar);
            ActionBar supportActionBar7 = getSupportActionBar();
            if (supportActionBar7 != null) {
                supportActionBar7.uTIfLNK0();
            }
        }
        View viewFindViewById2 = findViewById(SFMiYa.container_framelayout);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.FrameLayout");
        setContainer((FrameLayout) viewFindViewById2);
        if (getLayoutId() != 0) {
            getContainer().addView(getLayoutInflater().inflate(getLayoutId(), (ViewGroup) null));
        }
        a(this.isTbJCheckEnable);
        a();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        try {
            callBackPressEvent();
            getOnBackPressedDispatcher().q1ORKN();
            return true;
        } catch (IllegalStateException unused) {
            return true;
        }
    }

    public final void sendCustomPulseEvent$kyc_consumerAppRelease(String action, String screenName) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        a(screenName, action, null, "signal", true);
    }

    public final void setContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.container = frameLayout;
    }

    @Override // android.app.Activity
    public void setTitle(int i10) {
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mK94T(true);
        }
        TextView textView = this.header;
        if (textView != null) {
            textView.setText(getText(i10));
        }
        super.setTitle(i10);
    }

    public final void eventsForAnalytics$kyc_consumerAppRelease(String screenName, String action, HashMap<String, Object> map, String str) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(str, qYkcJkCHDCbfS.dzLne);
        UpgradeKycHelper.INSTANCE.getUpgradeKycListener().sendCustomGTMEvents(this, "kyc", action, map, screenName, "kyc_new", str, false);
    }

    public final void a(boolean z10) {
        getContentRoot(this).getRootView().setFilterTouchesWhenObscured(z10);
    }

    public final void a(String str, String str2, HashMap map, String str3, boolean z10) {
        UpgradeKycHelper.INSTANCE.getUpgradeKycListener().sendCustomGTMEvents(this, "kyc", str2, map, str, "kyc_new", str3, z10);
    }

    public void callBackPressEvent() {
    }
}
