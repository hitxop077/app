package net.one97.paytm.oauth.sprint.login.action;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.sprint.login.viewmodel.LoginMobileViewModel;
import p596tg.Gyx10a;
import p596tg.U080F;
import p596tg.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public static final Unit uYRSwDm(LoginMobileViewModel loginMobileViewModel, Function0 function0, String str) {
        p354lg.Lx1jI.njNibPNp.osx7Pl0E();
        if (str != null && !StringsKt.isBlank(str)) {
            loginMobileViewModel.cS1hSU(str);
        }
        p685wg.MY3jR.eszJ2B0a.yxejkub(true ^ (str == null || StringsKt.isBlank(str)));
        N1vNRFSd.eszJ2B0a.c1pvtY(str);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public final void aXYSYCVY(FragmentActivity fragmentActivity) {
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        Context applicationContext = n1vNRFSdUTIfLNK0.getApplicationContext();
        n1vNRFSdUTIfLNK0.sendGAMultipleLabelEvent(applicationContext, "login_signup", "login_issue_clicked", new ArrayList(), null, "/login_signup", "oauth", null);
        n1vNRFSdUTIfLNK0.sendGAMultipleLabelEvent(applicationContext, "login_signup", Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_NEED_HELP_CLICKED, new ArrayList(), null, "/login_signup", "oauth", null);
    }

    public final void dUI84(FragmentActivity fragmentActivity, LoginMobileViewModel mobileViewModel) {
        Intrinsics.checkNotNullParameter(mobileViewModel, "mobileViewModel");
        if (mobileViewModel.getProceedHandoffLatch() || fragmentActivity == null) {
            return;
        }
        aXYSYCVY(fragmentActivity);
        String strBaBvqf = p261ig.LNd998w.bsO5Vo().baBvqf();
        Intrinsics.checkNotNullExpressionValue(strBaBvqf, "getOauthLoginNeedHelpDeeplink(...)");
        qLLw0g(strBaBvqf, fragmentActivity);
    }

    public final void eLbhX59K(String str) {
        N1vNRFSd.eszJ2B0a.sMxPLer(str);
    }

    public final void ivfTYNl(FragmentActivity fragmentActivity, LoginMobileViewModel mobileViewModel, Function0 onReferralFluxProceed) throws IOException {
        Intrinsics.checkNotNullParameter(mobileViewModel, "mobileViewModel");
        Intrinsics.checkNotNullParameter(onReferralFluxProceed, "onReferralFluxProceed");
        if (mobileViewModel.getProceedHandoffLatch()) {
            return;
        }
        U080F u080fMbqfW = mobileViewModel.mbqfW();
        if (u080fMbqfW instanceof U080F.MY3jR) {
            mobileViewModel.jcL6PiUV((U080F.MY3jR) u080fMbqfW);
            eLbhX59K("validation_error");
            return;
        }
        if (!(u080fMbqfW instanceof U080F.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        p596tg.W7Cnq5 country = mobileViewModel.getCountry();
        String strIvfTYNl = VVpVRy.eszJ2B0a.ivfTYNl(mobileViewModel.getRawDigits());
        String str = country.eLbhX59K() + strIvfTYNl;
        eLbhX59K("opened");
        uTIfLNK0(mobileViewModel, onReferralFluxProceed);
        qLLw0g(q1ORKN(str), fragmentActivity);
    }

    public final void oZ7qYn(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        N1vNRFSd.eszJ2B0a.uYRSwDm();
        String strBaBvqf = p261ig.LNd998w.bsO5Vo().baBvqf();
        Intrinsics.checkNotNullExpressionValue(strBaBvqf, "getOauthLoginNeedHelpDeeplink(...)");
        qLLw0g(strBaBvqf, fragmentActivity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void osx7Pl0E(FragmentActivity fragmentActivity, LoginMobileViewModel mobileViewModel) {
        Intrinsics.checkNotNullParameter(mobileViewModel, "mobileViewModel");
        if (mobileViewModel.getProceedHandoffLatch() || fragmentActivity == 0) {
            return;
        }
        N1vNRFSd.eszJ2B0a.mTWLV();
        Gyx10a.eszJ2B0a.eLbhX59K(fragmentActivity, mobileViewModel.getCountry().zDWsfFRp());
        net.one97.paytm.oauth.sprint.login.host.AAnYcst aAnYcst = fragmentActivity instanceof net.one97.paytm.oauth.sprint.login.host.AAnYcst ? (net.one97.paytm.oauth.sprint.login.host.AAnYcst) fragmentActivity : null;
        if (aAnYcst != null) {
            aAnYcst.eS7gMnr();
        }
        String strPXVfQS = p261ig.LNd998w.bsO5Vo().pXVfQS();
        Intrinsics.checkNotNullExpressionValue(strPXVfQS, "getOauthLoginChangeLangDeeplink(...)");
        qLLw0g(strPXVfQS, fragmentActivity);
    }

    public final String q1ORKN(String str) {
        String strZlPyDfl = p261ig.LNd998w.bsO5Vo().zlPyDfl();
        Intrinsics.checkNotNull(strZlPyDfl);
        if (strZlPyDfl.length() == 0) {
            return strZlPyDfl;
        }
        return strZlPyDfl + "&refereeMobile=" + str;
    }

    public final void qLLw0g(String str, FragmentActivity fragmentActivity) {
        String string = StringsKt.trim((CharSequence) str).toString();
        if (string.length() == 0) {
            return;
        }
        OauthModule.uTIfLNK0().invokeDeeplink(string, new Bundle(), fragmentActivity);
    }

    public final void rjljd6i(LoginMobileViewModel mobileViewModel, String code) {
        Intrinsics.checkNotNullParameter(mobileViewModel, "mobileViewModel");
        Intrinsics.checkNotNullParameter(code, "code");
        mobileViewModel.cS1hSU(code);
        eLbhX59K("returned");
    }

    public final void uTIfLNK0(final LoginMobileViewModel loginMobileViewModel, final Function0 function0) {
        p354lg.Lx1jI lx1jI = p354lg.Lx1jI.njNibPNp;
        lx1jI.osx7Pl0E();
        lx1jI.eLbhX59K(new Function1() { // from class: net.one97.paytm.oauth.sprint.login.action.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.uYRSwDm(loginMobileViewModel, function0, (String) obj);
            }
        });
    }

    public final void zDWsfFRp(FragmentActivity fragmentActivity) {
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        Context applicationContext = n1vNRFSdUTIfLNK0.getApplicationContext();
        n1vNRFSdUTIfLNK0.sendGAMultipleLabelEvent(applicationContext, "login_signup", "skip_clicked", new ArrayList(), null, "/login_signup", "oauth", null);
        n1vNRFSdUTIfLNK0.sendGAMultipleLabelEvent(applicationContext, "login_signup", "login_skip_event", new ArrayList(), null, "/login_signup", "oauth", null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zPJpxWz(FragmentActivity fragmentActivity) {
        if (fragmentActivity == 0) {
            return;
        }
        zDWsfFRp(fragmentActivity);
        net.one97.paytm.oauth.sprint.login.host.HicDZW hicDZW = fragmentActivity instanceof net.one97.paytm.oauth.sprint.login.host.HicDZW ? (net.one97.paytm.oauth.sprint.login.host.HicDZW) fragmentActivity : null;
        if (hicDZW != null) {
            hicDZW.nZaGFW();
        } else {
            fragmentActivity.setResult(0, new Intent().putExtra("error_msg", "LOGIN_SKIPPED_OR_CANCELLED"));
            fragmentActivity.finish();
        }
    }
}
