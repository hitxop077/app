package net.one97.paytm.recharge.metro.activity;

import android.os.Bundle;
import android.view.Menu;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import com.google.android.youtube.player.YouTubePlayer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.Bv3FS;
import net.one97.paytm.recharge.NUIvmoc;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lnet/one97/paytm/recharge/metro/activity/CJRBaseMetroActivity;", "Lnet/one97/paytm/recharge/common/activity/CJRRechargeBaseActivity;", "", "<init>", "()V", "", "onBackPressed", "gmzPK", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "titleId", "setTitle", "(I)V", "setUpActionBar", "Landroid/view/Menu;", "menu", "", "onPrepareOptionsMenu", "(Landroid/view/Menu;)Z", "Lcom/google/android/youtube/player/YouTubePlayer;", "bBHqyf", "Lcom/google/android/youtube/player/YouTubePlayer;", "youTubePlayer", "xnFvJEz", "Z", "isYoutubeVideoPlayingInFullScreen", "Landroid/widget/FrameLayout;", "cOkM2", "Landroid/widget/FrameLayout;", "nhkrxQ", "()Landroid/widget/FrameLayout;", "c7YX1WU9", "(Landroid/widget/FrameLayout;)V", "mFrameLayout", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJRBaseMetroActivity extends CJRRechargeBaseActivity {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public YouTubePlayer youTubePlayer;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public FrameLayout mFrameLayout;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public boolean isYoutubeVideoPlayingInFullScreen;

    public final void c7YX1WU9(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.mFrameLayout = frameLayout;
    }

    public final FrameLayout nhkrxQ() {
        FrameLayout frameLayout = this.mFrameLayout;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFrameLayout");
        return null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        YouTubePlayer youTubePlayer;
        if (!this.isYoutubeVideoPlayingInFullScreen || (youTubePlayer = this.youTubePlayer) == null) {
            super.onBackPressed();
        } else if (youTubePlayer != null) {
            youTubePlayer.setFullscreen(false);
        }
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        setTheme(NUIvmoc.WhiteStatusBarTheme);
        super.onCreate(savedInstanceState);
        setContentView(SFMiYa.activity_base_metro);
        setSupportActionBar((Toolbar) findViewById(VVpVRy.common_toolbar));
        this.zYD7SXW6 = getSupportActionBar();
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.sMxPLer(true);
        }
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.f4bPf("");
        }
        i2VlO(true);
        ActionBar supportActionBar3 = getSupportActionBar();
        if (supportActionBar3 != null) {
            supportActionBar3.wtGiK9b(Bv3FS.back_arrow_re);
        }
        c7YX1WU9((FrameLayout) findViewById(VVpVRy.container));
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public void setTitle(int titleId) {
        ((TextView) findViewById(VVpVRy.title)).setText(titleId);
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity
    public void gmzPK() {
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity
    public void setUpActionBar() {
    }
}
