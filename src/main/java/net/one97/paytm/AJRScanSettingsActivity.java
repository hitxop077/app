package net.one97.paytm;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import androidx.appcompat.app.ActionBar;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.viewmodel.RemoteAppSettingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lnet/one97/paytm/AJRScanSettingsActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onPause", "", "checkStatus", "xINpNt2d", "(Z)V", "fdmP9GD", "Landroid/widget/Switch;", "njNibPNp", "Landroid/widget/Switch;", "mToggleSwitch", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "vo5p9AUA", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "mCheckedChangeListener", "Lnet/one97/paytm/viewmodel/RemoteAppSettingViewModel;", "gmzPK", "Lnet/one97/paytm/viewmodel/RemoteAppSettingViewModel;", "ldrPnFf5", "()Lnet/one97/paytm/viewmodel/RemoteAppSettingViewModel;", "setMRemoteAppSettingViewModel", "(Lnet/one97/paytm/viewmodel/RemoteAppSettingViewModel;)V", "mRemoteAppSettingViewModel", "Lnet/one97/paytm/XlD7V;", "zYD7SXW6", "Lnet/one97/paytm/XlD7V;", "bottomSheetFragment", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AJRScanSettingsActivity extends PaytmActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public RemoteAppSettingViewModel mRemoteAppSettingViewModel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Switch mToggleSwitch;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public CompoundButton.OnCheckedChangeListener mCheckedChangeListener;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public XlD7V bottomSheetFragment;

    public static final void gmzPK(AJRScanSettingsActivity aJRScanSettingsActivity, View view) {
        net.one97.paytm.gtm.LNd998w.tV9jQB5(aJRScanSettingsActivity, "allow_remote_desktop_apps", "back_clicked", "", "", "", "");
        aJRScanSettingsActivity.onBackPressed();
    }

    public static final void vo5p9AUA(AJRScanSettingsActivity aJRScanSettingsActivity, Boolean bool) {
        if (bool.booleanValue()) {
            aJRScanSettingsActivity.xINpNt2d(true);
            net.one97.paytm.utils.PGzD6265.d3penA(aJRScanSettingsActivity, true);
        } else {
            aJRScanSettingsActivity.xINpNt2d(false);
            net.one97.paytm.utils.PGzD6265.d3penA(aJRScanSettingsActivity, false);
        }
    }

    public final void fdmP9GD() {
        Switch r10 = this.mToggleSwitch;
        if (r10 != null) {
            r10.setChecked(false);
        }
        XlD7V xlD7V = new XlD7V();
        this.bottomSheetFragment = xlD7V;
        xlD7V.show(getSupportFragmentManager().rtsRj(), XlD7V.class.getName());
    }

    /* JADX INFO: renamed from: ldrPnFf5, reason: from getter */
    public final RemoteAppSettingViewModel getMRemoteAppSettingViewModel() {
        return this.mRemoteAppSettingViewModel;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        net.one97.paytm.gtm.LNd998w.tV9jQB5(this, "allow_remote_desktop_apps", "back_clicked", "", "", "", "");
        super.onBackPressed();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        androidx.lifecycle.ZKBAd zKBAdHdY4U1I;
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_remote_apps_settings);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.uTIfLNK0();
        }
        this.mRemoteAppSettingViewModel = (RemoteAppSettingViewModel) androidx.lifecycle.FtRxP0tp.eLbhX59K(this).eszJ2B0a(RemoteAppSettingViewModel.class);
        Switch r10 = (Switch) findViewById(R.id.security_toggle_button);
        this.mToggleSwitch = r10;
        if (r10 != null) {
            Intrinsics.checkNotNull(r10, "null cannot be cast to non-null type android.widget.Switch");
            r10.setChecked(net.one97.paytm.utils.PGzD6265.mTWLV(this));
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.Qq2TyU2J
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                AJRScanSettingsActivity.njNibPNp(this.njNibPNp, compoundButton, z10);
            }
        };
        this.mCheckedChangeListener = onCheckedChangeListener;
        Switch r11 = this.mToggleSwitch;
        if (r11 != null) {
            r11.setOnCheckedChangeListener(onCheckedChangeListener);
        }
        RemoteAppSettingViewModel remoteAppSettingViewModel = this.mRemoteAppSettingViewModel;
        if (remoteAppSettingViewModel != null && (zKBAdHdY4U1I = remoteAppSettingViewModel.hdY4U1I()) != null) {
            zKBAdHdY4U1I.observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.AfGFIA
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AJRScanSettingsActivity.vo5p9AUA(this.njNibPNp, (Boolean) obj);
                }
            });
        }
        ((ImageView) findViewById(R.id.back_image)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.RNKsLmd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AJRScanSettingsActivity.gmzPK(this.njNibPNp, view);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        XlD7V xlD7V = this.bottomSheetFragment;
        if (xlD7V != null) {
            XlD7V xlD7V2 = null;
            if (xlD7V == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetFragment");
                xlD7V = null;
            }
            if (xlD7V.isVisible()) {
                XlD7V xlD7V3 = this.bottomSheetFragment;
                if (xlD7V3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomSheetFragment");
                } else {
                    xlD7V2 = xlD7V3;
                }
                xlD7V2.dismiss();
            }
        }
        super.onPause();
    }

    public final void xINpNt2d(boolean checkStatus) {
        Switch r10 = this.mToggleSwitch;
        if (r10 != null) {
            if (r10 != null) {
                r10.setOnCheckedChangeListener(null);
            }
            Switch r11 = this.mToggleSwitch;
            if (r11 != null) {
                r11.setChecked(checkStatus);
            }
            Switch r12 = this.mToggleSwitch;
            if (r12 != null) {
                r12.setOnCheckedChangeListener(this.mCheckedChangeListener);
            }
        }
    }

    public static final void njNibPNp(AJRScanSettingsActivity aJRScanSettingsActivity, CompoundButton buttonView, boolean z10) {
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        net.one97.paytm.gtm.LNd998w.tV9jQB5(aJRScanSettingsActivity, lOwuPvixBgDWa.UAGlmxlaiIATYvT, "toggle_clicked", String.valueOf(z10), "", "", "");
        if (z10) {
            aJRScanSettingsActivity.fdmP9GD();
            return;
        }
        RemoteAppSettingViewModel remoteAppSettingViewModel = aJRScanSettingsActivity.mRemoteAppSettingViewModel;
        if (remoteAppSettingViewModel != null) {
            remoteAppSettingViewModel.q621agW(false);
        }
    }
}
