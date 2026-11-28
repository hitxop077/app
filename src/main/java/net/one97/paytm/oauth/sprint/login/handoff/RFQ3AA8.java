package net.one97.paytm.oauth.sprint.login.handoff;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.h5.AliKj1I;
import net.one97.paytm.oauth.sprint.login.viewmodel.LoginMobileViewModel;
import p596tg.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public final void aXYSYCVY(Activity activity, LNd998w payload, Bundle bundle) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity != null) {
            XbU7b.eszJ2B0a.eszJ2B0a(fragmentActivity);
        }
        Bundle bundleEszJ2B0a = eszJ2B0a(payload);
        long jEszJ2B0a = net.one97.paytm.oauth.sprint.login.action.W7Cnq5.eszJ2B0a.eszJ2B0a();
        if (jEszJ2B0a > 0) {
            net.one97.paytm.oauth.sprint.login.action.N1vNRFSd.eszJ2B0a.yxejkub(jEszJ2B0a);
        }
        AliKj1I.oyaOvpOs(activity, false, "", false, "fullscreen_login", payload.ivfTYNl(), !OauthModule.q1ORKN().mTWLV(), payload.eszJ2B0a(), payload.aXYSYCVY(), "", bundle == null ? new Bundle() : bundle, bundleEszJ2B0a, payload.osx7Pl0E());
    }

    public final LNd998w eLbhX59K(LoginMobileViewModel mobileViewModel, p656vg.N1vNRFSd consent, String mobileNumberSource, String mobileFieldState) {
        Intrinsics.checkNotNullParameter(mobileViewModel, "mobileViewModel");
        Intrinsics.checkNotNullParameter(consent, "consent");
        Intrinsics.checkNotNullParameter(mobileNumberSource, "mobileNumberSource");
        Intrinsics.checkNotNullParameter(mobileFieldState, "mobileFieldState");
        p596tg.W7Cnq5 w7Cnq5 = mobileViewModel.getCom.appsflyer.AdRevenueScheme.COUNTRY java.lang.String();
        return new LNd998w(VVpVRy.eszJ2B0a.ivfTYNl(mobileViewModel.getRawDigits()), w7Cnq5.zDWsfFRp(), w7Cnq5.eLbhX59K(), mobileNumberSource, mobileFieldState, consent.eLbhX59K(), consent.eszJ2B0a(), consent.aXYSYCVY(), w7Cnq5, mobileViewModel.lJEvO());
    }

    public final Bundle eszJ2B0a(LNd998w payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_native_landing_rendered", true);
        bundle.putString("mobile_number_source", payload.zDWsfFRp());
        bundle.putString("mobile_field_state", payload.eLbhX59K());
        bundle.putBoolean("ups_consent_provided", payload.zPJpxWz());
        bundle.putBoolean("tnc_credit_consent_provided", payload.oZ7qYn());
        bundle.putBoolean("ups_consent_box_visible", payload.rjljd6i());
        bundle.putString("native_landing_selected_country_detail", AAnYcst.eszJ2B0a.eszJ2B0a(payload.dUI84()));
        return bundle;
    }
}
