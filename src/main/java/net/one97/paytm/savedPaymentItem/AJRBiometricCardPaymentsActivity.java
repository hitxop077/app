package net.one97.paytm.savedPaymentItem;

import Yc.XbU7b;
import android.R;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.MediaController;
import android.widget.ProgressBar;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.core.view.ZIAa4n;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity;
import net.one97.paytm.savedPaymentItem.AJRBiometricCardPaymentsActivity;
import net.one97.paytm.utils.XaeRKn;
import p497q7.Lx1jI;
import p563se.W7Cnq5;
import xg1i86h.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AJRBiometricCardPaymentsActivity extends ThemedPaytmActivity {
    public ProgressBar gmzPK;
    public View njNibPNp;
    public VideoView vo5p9AUA;
    public int xINpNt2d;
    public boolean zYD7SXW6;

    private void i2VlO() {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        View viewFindViewById = findViewById(R.id.content);
        B7egvu.oG3PNj(viewFindViewById, new RNKsLmd() { // from class: ym.LNd998w
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                return AJRBiometricCardPaymentsActivity.nimiGA(view, hTDmd);
            }
        });
        B7egvu.e13FQ6(viewFindViewById);
    }

    public static /* synthetic */ HTDmd nimiGA(View view, HTDmd hTDmd) {
        N1vNRFSd n1vNRFSdOsx7Pl0E = hTDmd.osx7Pl0E(HTDmd.VI3TfJlk.dUI84() | HTDmd.VI3TfJlk.aXYSYCVY());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            int i10 = marginLayoutParams.topMargin;
            int i11 = n1vNRFSdOsx7Pl0E.aXYSYCVY;
            if (i10 != i11) {
                marginLayoutParams.topMargin = i11;
                view.setLayoutParams(marginLayoutParams);
            }
        }
        return hTDmd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qLTwSRg(View view) {
        sRtu3PUY();
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(W7Cnq5.osx7Pl0E(context));
    }

    public final /* synthetic */ void c7YX1WU9(MediaPlayer mediaPlayer) {
        this.zYD7SXW6 = true;
        this.gmzPK.setVisibility(8);
        mediaPlayer.setLooping(false);
        this.vo5p9AUA.start();
    }

    public final void dUMDR3() {
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(this.vo5p9AUA);
        this.vo5p9AUA.setMediaController(mediaController);
        this.vo5p9AUA.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: ym.N1vNRFSd
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                this.eszJ2B0a.c7YX1WU9(mediaPlayer);
            }
        });
        this.vo5p9AUA.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: ym.XbU7b
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
                return this.njNibPNp.unpHX(mediaPlayer, i10, i11);
            }
        });
        this.vo5p9AUA.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: ym.W7Cnq5
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                this.njNibPNp.jac3rpKK(mediaPlayer);
            }
        });
    }

    public final void gWHlGdCk() {
        this.njNibPNp.setVisibility(0);
        rNBr2J6(fc6oya3h.RFQ3AA8.eLbhX59K(this, R.color.black), false);
        if (this.zYD7SXW6 && this.vo5p9AUA.isPlaying()) {
            return;
        }
        this.gmzPK.setVisibility(0);
        try {
            this.vo5p9AUA.setVideoURI(Uri.parse(xDFeab8G()));
            this.vo5p9AUA.requestFocus();
        } catch (RuntimeException e10) {
            e10.getMessage();
            Toast.makeText(this, net.one97.paytm.R.string.biometric_card_payment_video_unavailable, 0).show();
            sRtu3PUY();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.STATUS_BAR;
    }

    public final String iKLSkMU1() {
        return jjhZYMmG("biometric_visa_passkey_url", "https://in.auth.visa.com/");
    }

    public final /* synthetic */ void jac3rpKK(MediaPlayer mediaPlayer) {
        sRtu3PUY();
    }

    public final String jjhZYMmG(String str, String str2) {
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(str, str2);
        return TextUtils.isEmpty(strKHUok5hr) ? str2 : strKHUok5hr;
    }

    public final /* synthetic */ void nhkrxQ(View view) {
        gWHlGdCk();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        View view = this.njNibPNp;
        if (view == null || view.getVisibility() != 0) {
            super.onBackPressed();
        } else {
            sRtu3PUY();
        }
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ZIAa4n.eLbhX59K(getWindow(), false);
        setContentView(net.one97.paytm.R.layout.activity_biometric_card_payments);
        xnFvJEz();
        Lx1jI.uYRSwDm(this);
        setSupportActionBar((Toolbar) findViewById(net.one97.paytm.R.id.toolbar_biometric));
        if (getSupportActionBar() != null) {
            getSupportActionBar().sMxPLer(true);
        }
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) findViewById(net.one97.paytm.R.id.header_biometric);
        collapsingToolbarLayout.setTitle(getString(net.one97.paytm.R.string.biometric_card_payments_title));
        collapsingToolbarLayout.setContentScrimColor(this.xINpNt2d);
        i2VlO();
        SwitchCompat switchCompat = (SwitchCompat) findViewById(net.one97.paytm.R.id.switch_biometric_card_payment);
        switchCompat.setChecked(getSharedPreferences(SDKConstants.PREF_BIOMETRIC_CARD_PAYMENT, 0).getBoolean(SDKConstants.KEY_BIOMETRIC_ENABLED, true));
        switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ym.MY3jR
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                this.njNibPNp.ytgMq(compoundButton, z10);
            }
        });
        this.njNibPNp = findViewById(net.one97.paytm.R.id.overlay_how_it_works_video);
        this.vo5p9AUA = (VideoView) findViewById(net.one97.paytm.R.id.video_how_it_works);
        this.gmzPK = (ProgressBar) findViewById(net.one97.paytm.R.id.progress_video_loading);
        dUMDR3();
        findViewById(net.one97.paytm.R.id.btn_close_video).setOnClickListener(new View.OnClickListener() { // from class: ym.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.qLTwSRg(view);
            }
        });
        findViewById(net.one97.paytm.R.id.row_how_it_works).setOnClickListener(new View.OnClickListener() { // from class: ym.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.nhkrxQ(view);
            }
        });
        utI2b6();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        VideoView videoView = this.vo5p9AUA;
        if (videoView != null) {
            videoView.stopPlayback();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        VideoView videoView = this.vo5p9AUA;
        if (videoView == null || !videoView.isPlaying()) {
            return;
        }
        this.vo5p9AUA.pause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    public final String qfNLGfG() {
        return jjhZYMmG("biometric_mastercard_passkey_url", "https://www.mastercard.co.in/public/my-data/dgr-public/personal-data-request.html?locale=en-in&region=APAC#/");
    }

    public final void rNBr2J6(int i10, boolean z10) {
        if (getWindow() == null) {
            return;
        }
        getWindow().setStatusBarColor(i10);
        getWindow().setBackgroundDrawable(new ColorDrawable(i10));
        ZIAa4n.aXYSYCVY(getWindow(), getWindow().getDecorView()).ivfTYNl(z10);
    }

    public final void sRtu3PUY() {
        VideoView videoView = this.vo5p9AUA;
        if (videoView != null) {
            videoView.stopPlayback();
            this.vo5p9AUA.setVideoURI(null);
        }
        this.zYD7SXW6 = false;
        ProgressBar progressBar = this.gmzPK;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        View view = this.njNibPNp;
        if (view != null) {
            view.setVisibility(8);
        }
        rNBr2J6(this.xINpNt2d, !PaytmSDK.isIsDarkModeEnabled());
    }

    public final /* synthetic */ void tEbMphw(View view) {
        tsE7SX(iKLSkMU1());
    }

    public final void tsE7SX(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException e10) {
            e10.getMessage();
            Toast.makeText(this, net.one97.paytm.R.string.unable_to_open_link, 0).show();
        }
    }

    public final /* synthetic */ boolean unpHX(MediaPlayer mediaPlayer, int i10, int i11) {
        Toast.makeText(this, net.one97.paytm.R.string.biometric_card_payment_video_unavailable, 0).show();
        sRtu3PUY();
        return true;
    }

    public final void utI2b6() {
        findViewById(net.one97.paytm.R.id.tv_visa_passkey_header).setOnClickListener(new View.OnClickListener() { // from class: ym.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.tEbMphw(view);
            }
        });
        findViewById(net.one97.paytm.R.id.tv_mastercard_passkey_header).setOnClickListener(new View.OnClickListener() { // from class: ym.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.vzUOf(view);
            }
        });
    }

    public final /* synthetic */ void vzUOf(View view) {
        tsE7SX(qfNLGfG());
    }

    public final String xDFeab8G() {
        return jjhZYMmG("biometric_how_it_works_video_url", "https://staticpg.paytmpayments.com/checkoutjs/2527/assets/images/paytm-biometrics-v2.mp4");
    }

    public final void xnFvJEz() {
        SdkThemeUtils.applyStatusBar(this);
        int iEszJ2B0a = XbU7b.eszJ2B0a.eszJ2B0a(this, net.one97.paytm.R.attr.surface1, fc6oya3h.RFQ3AA8.eLbhX59K(this, net.one97.paytm.R.color.white));
        this.xINpNt2d = iEszJ2B0a;
        rNBr2J6(iEszJ2B0a, !PaytmSDK.isIsDarkModeEnabled());
    }

    public final /* synthetic */ void ytgMq(CompoundButton compoundButton, boolean z10) {
        getSharedPreferences(SDKConstants.PREF_BIOMETRIC_CARD_PAYMENT, 0).edit().putBoolean(SDKConstants.KEY_BIOMETRIC_ENABLED, z10).apply();
    }
}
