package net.one97.storefront.sfpopuplanding.ui;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.ZIAa4n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFBgColor;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\u0012\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/sfpopuplanding/ui/SFPopupLandingActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "applyStatusBarToMatchPopupBackground", "sfBgColor", "Lnet/one97/storefront/color/model/SFBgColor;", "startActivityAnimations", "transition", "Lnet/one97/storefront/sfpopuplanding/ui/SFPopupLandingActivity$Companion$TRANSITION;", "finish", "attachBaseContext", "newBase", "Landroid/content/Context;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFPopupLandingActivity extends PaytmActivity {
    public static final int $stable = 0;

    private final void applyStatusBarToMatchPopupBackground(SFBgColor sfBgColor) {
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(this, sfBgColor, false, 4, null);
        getWindow().clearFlags(67108864);
        getWindow().addFlags(Integer.MIN_VALUE);
        ZIAa4n.eLbhX59K(getWindow(), true);
        ZIAa4n.aXYSYCVY(getWindow(), getWindow().getDecorView()).ivfTYNl(false);
        getWindow().setStatusBarColor(iResolveColor$default);
    }

    private final void startActivityAnimations(Companion.TRANSITION transition) {
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(transition == Companion.TRANSITION.OPEN ? 0 : 1, R.anim.sf_folderview_fade_in, R.anim.sf_folderview_fade_out);
        } else {
            overridePendingTransition(R.anim.sf_folderview_fade_in, R.anim.sf_folderview_fade_out);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        Intrinsics.checkNotNull(newBase);
        super.attachBaseContext(communicationListener.getBaseContext(newBase));
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        startActivityAnimations(Companion.TRANSITION.CLOSE);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Uc.AAnYcst.q1ORKN(this, SFArtifact.getInstance().getCommunicationListener().isDarkThemeEnabled(this), true);
        super.onCreate(savedInstanceState);
        try {
            if (Build.VERSION.SDK_INT != 26) {
                setRequestedOrientation(1);
            }
            startActivityAnimations(Companion.TRANSITION.OPEN);
            setContentView(R.layout.activity_sfpopup_landing);
        } catch (Exception e10) {
            e10.getMessage();
            finish();
        }
        SFBgColor sFBgColorCreateSfBgColor = SFPaletteUtility.createSfBgColor(SFPalette.BG.DARK_POPUP_BG, R.color.color_D9101010, null, new CustomAction.Builder().setISFContainerDataProvider(new SFPopupLandingActivity$onCreate$popupBackground$1()).build());
        int i10 = R.id.frag_container;
        View viewFindViewById = findViewById(i10);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        SFPaletteUtility.setSfBgColor(viewFindViewById, sFBgColorCreateSfBgColor);
        applyStatusBarToMatchPopupBackground(sFBgColorCreateSfBgColor);
        getSupportFragmentManager().rtsRj().aXYSYCVY(i10, SFPopupLandingFragment.INSTANCE.newInstance(getIntent().getStringExtra("deeplink"))).zPJpxWz();
    }
}
