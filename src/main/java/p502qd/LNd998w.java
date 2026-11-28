package p502qd;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.UvR31Td;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.flyout.fragment.LeftFlyoutFragment;
import net.one97.paytm.homepage.helper.ItX6BnZf;
import net.one97.paytm.homepage.helper.Jg4Z0Io9;
import p497q7.SFMiYa;
import p740yc.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public LeftFlyoutFragment aXYSYCVY;
    public final PaytmActivity eszJ2B0a;

    public LNd998w(PaytmActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.eszJ2B0a = activity;
    }

    public final void aXYSYCVY() {
        Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
        ItX6BnZf.uYRSwDm(jg4Z0Io9.ydGaB1bU(jg4Z0Io9.cn2fu() ? 0 : -1), this.eszJ2B0a, null, null, 6, null).getTooltipManager().hideCurrentTooltip();
    }

    public final void dUI84() {
        LeftFlyoutFragment leftFlyoutFragment = this.aXYSYCVY;
        if (leftFlyoutFragment != null) {
            leftFlyoutFragment.onBackPressed();
        }
    }

    public final Fragment eLbhX59K() {
        Fragment fragmentYRhi0ouT = this.eszJ2B0a.getSupportFragmentManager().yRhi0ouT(RFQ3AA8.eLbhX59K().sMxPLer(this.eszJ2B0a).getId());
        if (fragmentYRhi0ouT instanceof LeftFlyoutFragment) {
            this.aXYSYCVY = (LeftFlyoutFragment) fragmentYRhi0ouT;
        }
        return this.aXYSYCVY;
    }

    public final void eszJ2B0a() {
        this.aXYSYCVY = new LeftFlyoutFragment();
    }

    public final void ivfTYNl() {
        if (eLbhX59K() == null) {
            eszJ2B0a();
            SFMiYa.needToRefreshLeftNavigation = false;
            UvR31Td uvR31TdZDWsfFRp = zDWsfFRp();
            LeftFlyoutFragment leftFlyoutFragment = this.aXYSYCVY;
            if (leftFlyoutFragment != null && !leftFlyoutFragment.isAdded()) {
                uvR31TdZDWsfFRp.n84TFkA9(RFQ3AA8.eLbhX59K().sMxPLer(this.eszJ2B0a).getId(), leftFlyoutFragment, SFMiYa.TAG_FRAGMENT_FLYOUT);
                uvR31TdZDWsfFRp.qLLw0g();
            }
            if (this.eszJ2B0a.isFinishing()) {
                this.eszJ2B0a.getSupportFragmentManager().qCP0O();
            }
            N1vNRFSd.eszJ2B0a.osx7Pl0E(RFQ3AA8.aXYSYCVY().isDarkThemeEnabled(this.eszJ2B0a));
        }
    }

    public final void oZ7qYn() {
        LeftFlyoutFragment leftFlyoutFragment = this.aXYSYCVY;
        if (leftFlyoutFragment != null) {
            leftFlyoutFragment.verQq();
        }
        LeftFlyoutFragment leftFlyoutFragment2 = this.aXYSYCVY;
        if (leftFlyoutFragment2 != null) {
            leftFlyoutFragment2.gqSXcI(false);
        }
        N1vNRFSd.eszJ2B0a.dUI84(false);
    }

    public final void osx7Pl0E() {
        LeftFlyoutFragment leftFlyoutFragment = this.aXYSYCVY;
        if (leftFlyoutFragment != null) {
            leftFlyoutFragment.kNsovV();
            leftFlyoutFragment.gqSXcI(true);
            leftFlyoutFragment.l67YuttP();
        }
    }

    public final void rjljd6i() {
        osx7Pl0E();
        N1vNRFSd.eszJ2B0a.dUI84(true);
        aXYSYCVY();
    }

    public final UvR31Td zDWsfFRp() {
        UvR31Td uvR31TdRtsRj = this.eszJ2B0a.getSupportFragmentManager().rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        return uvR31TdRtsRj;
    }

    public final void zPJpxWz() {
        if (eLbhX59K() == null) {
            ivfTYNl();
            return;
        }
        if (SFMiYa.needToRefreshLeftNavigation || N1vNRFSd.eszJ2B0a.eLbhX59K() != p497q7.LNd998w.iQPti(this.eszJ2B0a.getApplicationContext())) {
            eszJ2B0a();
            SFMiYa.needToRefreshLeftNavigation = false;
            UvR31Td uvR31TdZDWsfFRp = zDWsfFRp();
            LeftFlyoutFragment leftFlyoutFragment = this.aXYSYCVY;
            if (leftFlyoutFragment == null || leftFlyoutFragment.isAdded()) {
                return;
            }
            uvR31TdZDWsfFRp.n84TFkA9(RFQ3AA8.eLbhX59K().sMxPLer(this.eszJ2B0a).getId(), leftFlyoutFragment, SFMiYa.TAG_FRAGMENT_FLYOUT);
            uvR31TdZDWsfFRp.uTIfLNK0();
        }
    }
}
