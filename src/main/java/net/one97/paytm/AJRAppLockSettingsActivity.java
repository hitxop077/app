package net.one97.paytm;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJRAppLockSettingsActivity extends PaytmActivity {
    public TextView fdmP9GD;
    public TextView gmzPK;
    public Switch njNibPNp;
    public TextView pz7TsV;
    public Button vo5p9AUA;
    public View vskcqLTQ;
    public boolean xINpNt2d;
    public int zYD7SXW6 = 111;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements CompoundButton.OnCheckedChangeListener {
        public MY3jR() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
            if (!AJRAppLockSettingsActivity.this.xINpNt2d) {
                if (compoundButton.getTag() != null && (compoundButton.getTag() instanceof Boolean) && ((Boolean) compoundButton.getTag()).booleanValue()) {
                    compoundButton.setTag(null);
                    return;
                }
                AJRAppLockSettingsActivity.this.jac3rpKK(z10);
                if (z10) {
                    net.one97.paytm.gtm.LNd998w.tV9jQB5(AJRAppLockSettingsActivity.this, "manage_security_shield", "toggle_clicked", SFConstants.TOGGLE_ON, "", "", "");
                } else {
                    net.one97.paytm.gtm.LNd998w.tV9jQB5(AJRAppLockSettingsActivity.this, "manage_security_shield", "toggle_clicked", SFConstants.TOGGLE_OFF, "", "", "");
                }
                AJRAppLockSettingsActivity.this.i2VlO(z10);
            }
            AJRAppLockSettingsActivity.this.xINpNt2d = false;
        }
    }

    private void init() {
        this.njNibPNp = (Switch) findViewById(R.id.security_toggle_button);
        this.vo5p9AUA = (Button) findViewById(R.id.setDeviceLockbtn);
        this.gmzPK = (TextView) findViewById(R.id.toggleInfoTv);
        this.fdmP9GD = (TextView) findViewById(R.id.accProtectedTv);
        this.vskcqLTQ = findViewById(R.id.view_protected_account);
        this.pz7TsV = (TextView) findViewById(R.id.description1Tv);
        OAuthPreferenceHelper oAuthPreferenceHelper = OAuthPreferenceHelper.eszJ2B0a;
        tEbMphw(Boolean.valueOf(oAuthPreferenceHelper.ceTXybVl()));
        vzUOf();
        this.njNibPNp.setOnCheckedChangeListener(new MY3jR());
        if (oAuthPreferenceHelper.ceTXybVl()) {
            unpHX();
        }
        this.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.xnFvJEz(view);
            }
        });
        ((ImageView) findViewById(R.id.back_image)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.sRtu3PUY(view);
            }
        });
    }

    public final void c7YX1WU9() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.slide_down_security_shield);
        this.fdmP9GD.startAnimation(animationLoadAnimation);
        this.fdmP9GD.setVisibility(0);
        this.vskcqLTQ.startAnimation(animationLoadAnimation);
        this.vskcqLTQ.setVisibility(0);
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.ytgMq();
            }
        }, 2000L);
    }

    public final void i2VlO(boolean z10) {
        net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.rJCQt16(this, 207, z10 ? "activate" : "confirm", false, false, "settings", true, z10 ? getString(R.string.enable_paytm_security_shield) : getString(R.string.disable_paytm_security_shield), Boolean.FALSE, null, null, null, Boolean.TRUE);
    }

    public final void jac3rpKK(boolean z10) {
        OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(this, "settings_app_lock", z10 ? "enable_app_lock" : "disable_app_lock", null, "", "/settings_app_lock", "oauth", null);
    }

    public final /* synthetic */ void nhkrxQ() {
        net.one97.paytm.gtm.LNd998w.tV9jQB5(this, "manage_security_shield", "phone_lock_set_successfully", "", "", "", "");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.zYD7SXW6 = i11;
        if (i10 != 207) {
            if (i10 == 2003) {
                boolean zMK94T = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.mK94T(this);
                OAuthPreferenceHelper.eszJ2B0a.gOqrBax(zMK94T);
                tEbMphw(Boolean.valueOf(zMK94T));
                this.vo5p9AUA.setVisibility(zMK94T ? 8 : 0);
                this.njNibPNp.setVisibility(zMK94T ? 0 : 8);
                this.gmzPK.setVisibility(zMK94T ? 0 : 8);
                this.pz7TsV.setText(getString(zMK94T ? R.string.existing_phone_lock_text : R.string.security_settings_description));
                if (zMK94T) {
                    new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.LNd998w
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.nhkrxQ();
                        }
                    }, 200L);
                    c7YX1WU9();
                    unpHX();
                    aedbszp.MY3jR.aXYSYCVY(this).zDWsfFRp(new Intent("update_flyout_app_lock_changed_security_settings"));
                    return;
                }
                return;
            }
            return;
        }
        if (i11 != -1) {
            if (p497q7.LNd998w.iQPti(this)) {
                tEbMphw(Boolean.valueOf(!this.njNibPNp.isChecked()));
                return;
            }
            return;
        }
        if (p497q7.LNd998w.iQPti(this)) {
            if (this.njNibPNp.isChecked()) {
                OAuthPreferenceHelper.eszJ2B0a.gOqrBax(true);
                net.one97.paytm.oauth.utils.HicDZW hicDZW = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a;
                hicDZW.sVizei(System.currentTimeMillis());
                hicDZW.yiLiUsMh(true, true, true);
                new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.RFQ3AA8
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.qLTwSRg();
                    }
                }, 200L);
                c7YX1WU9();
                unpHX();
            } else if (!this.njNibPNp.isChecked()) {
                OAuthPreferenceHelper.eszJ2B0a.gOqrBax(false);
                net.one97.paytm.oauth.utils.HicDZW hicDZW2 = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a;
                hicDZW2.sVizei(-1L);
                net.one97.paytm.common.utils.LNd998w.INSTANCE.showSecFeatureModelPref(this, true);
                hicDZW2.yiLiUsMh(false, true, true);
            }
            aedbszp.MY3jR.aXYSYCVY(this).zDWsfFRp(new Intent("update_flyout_app_lock_changed_security_settings"));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(this.zYD7SXW6);
        net.one97.paytm.gtm.LNd998w.tV9jQB5(this, "manage_security_shield", "back_clicked", "", "", "", "");
        super.onBackPressed();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean zBooleanValue;
        try {
            zBooleanValue = p497q7.LNd998w.akPTh9t().booleanValue();
        } catch (Throwable unused) {
            zBooleanValue = false;
        }
        setTheme(zBooleanValue ? R.style.PaytmThemeDarkV3 : R.style.PaytmThemeLightV3);
        super.onCreate(bundle);
        setContentView(R.layout.layout_settings_app_lock);
        if (getSupportActionBar() != null) {
            getSupportActionBar().uTIfLNK0();
        }
        androidx.core.view.ZIAa4n.aXYSYCVY(getWindow(), getWindow().getDecorView()).ivfTYNl(false);
        init();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        this.njNibPNp.setTag(Boolean.TRUE);
        super.onRestoreInstanceState(bundle);
        this.njNibPNp.setTag(null);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.mK94T(this)) {
            this.pz7TsV.setText(getString(R.string.existing_phone_lock_text));
            this.vo5p9AUA.setVisibility(8);
            this.njNibPNp.setVisibility(0);
            this.gmzPK.setVisibility(0);
            return;
        }
        this.pz7TsV.setText(getString(R.string.security_settings_description));
        this.vo5p9AUA.setVisibility(0);
        this.njNibPNp.setVisibility(8);
        tEbMphw(Boolean.FALSE);
        this.gmzPK.setVisibility(8);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void onResumeFragments() {
        super.onResumeFragments();
    }

    public final /* synthetic */ void qLTwSRg() {
        net.one97.paytm.gtm.LNd998w.tV9jQB5(this, "manage_security_shield", "phone_lock_set_successfully", "", "", "", "");
    }

    public final /* synthetic */ void sRtu3PUY(View view) {
        onBackPressed();
    }

    public final void tEbMphw(Boolean bool) {
        this.njNibPNp.setTag(Boolean.TRUE);
        this.njNibPNp.setChecked(bool.booleanValue());
        this.njNibPNp.setTag(null);
    }

    public final void unpHX() {
        if (p261ig.LNd998w.bsO5Vo().z3luKc() && OAuthPreferenceHelper.eszJ2B0a.ceTXybVl()) {
            this.njNibPNp.setEnabled(false);
            this.njNibPNp.setOnCheckedChangeListener(null);
            this.gmzPK.setText(getString(R.string.security_setting_activated_text));
        }
    }

    public final void vzUOf() {
        if (net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.mK94T(this)) {
            return;
        }
        tEbMphw(Boolean.FALSE);
        OAuthPreferenceHelper.eszJ2B0a.gOqrBax(false);
    }

    public final /* synthetic */ void xnFvJEz(View view) {
        net.one97.paytm.gtm.LNd998w.tV9jQB5(this, "manage_security_shield", "set_device_lock_clicked", "", "", "", "");
        this.xINpNt2d = true;
        net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.mTWLV(this, 2003, CJRConstants.KEY_ACTION_SET, false, false, null, true, null);
    }

    public final /* synthetic */ void ytgMq() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.slide_up_security_shield);
        this.fdmP9GD.startAnimation(animationLoadAnimation);
        this.fdmP9GD.setVisibility(8);
        this.vskcqLTQ.startAnimation(animationLoadAnimation);
        this.vskcqLTQ.setVisibility(8);
    }
}
