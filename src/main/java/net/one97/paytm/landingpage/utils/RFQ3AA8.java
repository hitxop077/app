package net.one97.paytm.landingpage.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.home.ITabFragment;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.homepage.fragment.RNKsLmd;
import net.one97.paytm.homepage.fragment.SFHomeFragment;
import net.one97.paytm.homepage.helper.Jg4Z0Io9;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.phoenix.fragmented.Db8eU7XV;
import net.one97.paytm.recharge.common.utils.TPlO3;
import net.one97.paytm.referral.fragment.ReferralHomeFragment;
import net.one97.paytm.storefront.RemoveExpireItemWork;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.Qq2TyU2J;
import net.one97.paytm.vipcashback.fragment.CashbackHomeFragment;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class RFQ3AA8 implements p740yc.MY3jR {
    public static final AfGFIA eLbhX59K = new AfGFIA();
    public p421nl.MY3jR aXYSYCVY;
    public p411nc.Gyx10a eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class AAnYcst implements K7.MY3jR.AAnYcst {
        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class MY3jR implements p411nc.LNd998w {
        public final /* synthetic */ AppCompatActivity eszJ2B0a;

        public MY3jR(AppCompatActivity appCompatActivity) {
            this.eszJ2B0a = appCompatActivity;
        }

        @Override // p411nc.LNd998w
        public void aXYSYCVY(String str) {
            RFQ3AA8.this.jdF33N(this.eszJ2B0a, str);
        }
    }

    @Override // p740yc.MY3jR
    public boolean aXYSYCVY(Context context) {
        return net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.mK94T(context);
    }

    @Override // p740yc.MY3jR
    public Context attachBaseContext(Context context) {
        return p563se.W7Cnq5.osx7Pl0E(context);
    }

    @Override // p740yc.MY3jR
    public boolean bsO5Vo() {
        return OAuthPreferenceHelper.eszJ2B0a.ceTXybVl();
    }

    @Override // p740yc.MY3jR
    public ITabFragment c1pvtY(Nd.N1vNRFSd n1vNRFSd, int i10) {
        LogUtils.d(net.one97.paytm.homepage.fragment.Lx1jI.INSTANCE.eszJ2B0a(), "fetching fragment for pos " + i10);
        Bundle bundle = new Bundle();
        bundle.putInt(SFConstants.HOME_FRAGMENT_POSITION, i10);
        bundle.putSerializable("home_fragment_tab", n1vNRFSd);
        if ("cashback".equalsIgnoreCase(n1vNRFSd.getUrlType()) || "deals".equalsIgnoreCase(n1vNRFSd.getUrlType())) {
            CashbackHomeFragment cashbackHomeFragment = new CashbackHomeFragment();
            cashbackHomeFragment.setArguments(bundle);
            return cashbackHomeFragment;
        }
        if ("referral".equalsIgnoreCase(n1vNRFSd.getUrlType())) {
            ReferralHomeFragment referralHomeFragment = new ReferralHomeFragment();
            if (!n1vNRFSd.getUrl().isEmpty()) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("homeItemUrl", n1vNRFSd.getUrl());
                referralHomeFragment.setArguments(bundle2);
            }
            return referralHomeFragment;
        }
        if ("h5".equalsIgnoreCase(n1vNRFSd.getUrlType())) {
            try {
                n1vNRFSd.getUrl();
                net.one97.paytm.phoenix.containerBuilder.RFQ3AA8 rfq3aa8Q1ORKN = UjGBKKw.qLLw0g().q1ORKN();
                net.one97.paytm.phoenix.containerBuilder.LNd998w lNd998w = new net.one97.paytm.phoenix.containerBuilder.LNd998w(new net.one97.paytm.phoenix.containerBuilder.AAnYcst.C1825AAnYcst(n1vNRFSd.getUrl(), Uri.parse(n1vNRFSd.getUrl()).getQueryParameter("aId") != null ? Uri.parse(n1vNRFSd.getUrl()).getQueryParameter("aId") : AddMoneyConstants.THIRD_PARTY_ERROR));
                net.one97.paytm.phoenix.util.UjGBKKw ujGBKKwEszJ2B0a = net.one97.paytm.phoenix.util.UjGBKKw.uYRSwDm.eszJ2B0a(n1vNRFSd.getUrl());
                if (ujGBKKwEszJ2B0a != null) {
                    boolean zN84TFkA9 = ujGBKKwEszJ2B0a.n84TFkA9("onDemandPageLoad", true);
                    boolean zN84TFkA10 = ujGBKKwEszJ2B0a.n84TFkA9("deferredLayoutInflation", true);
                    lNd998w.eImdmIyv(zN84TFkA9);
                    lNd998w.c1pvtY(zN84TFkA10);
                } else {
                    lNd998w.eImdmIyv(true);
                    lNd998w.c1pvtY(true);
                }
                return new C1644RFQ3AA8(lNd998w, rfq3aa8Q1ORKN, rfq3aa8Q1ORKN.eszJ2B0a(lNd998w));
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        Jg4Z0Io9.MY3jR mY3jRBsO5Vo = Jg4Z0Io9.eszJ2B0a.bsO5Vo();
        mY3jRBsO5Vo.setArguments(bundle);
        return mY3jRBsO5Vo;
    }

    @Override // p740yc.MY3jR
    public void checkDeepLinking(Context context, String str) {
        net.one97.paytm.deeplink.Gyx10a.eszJ2B0a.zPJpxWz(context, str, null, new net.one97.paytm.deeplink.Jg4Z0Io9() { // from class: net.one97.paytm.landingpage.utils.AAnYcst
            @Override // net.one97.paytm.deeplink.Jg4Z0Io9
            public final void eszJ2B0a(String str2, Bundle bundle, net.one97.paytm.deeplink.JmXmcSi jmXmcSi, CJRCommonNetworkCall.VerticalId verticalId) {
                LogUtils.d("HomeSFDeeplinkResultHandlerTest", "SFCommunicationListener ::: CHECK handleDeepLinkopenpop onResult status == " + jmXmcSi);
            }
        });
    }

    @Override // p740yc.MY3jR
    public C6.AAnYcst dUI84(Context context) {
        return CPitRVD.aXYSYCVY(context.getApplicationContext());
    }

    @Override // p740yc.MY3jR
    public void eImdmIyv(IVerticalCallbackListener iVerticalCallbackListener) {
        Qq2TyU2J.eszJ2B0a.dUI84(CJRJarvisApplication.getAppContext(), iVerticalCallbackListener);
    }

    @Override // p740yc.MY3jR
    public Boolean eLbhX59K(Context context) {
        boolean z10;
        ArrayList arrayList = new ArrayList();
        arrayList.add("ocl.permission.universal.whatsapp_consent");
        arrayList.add("ocl.permission.universal.sms_read_consent");
        for (Map.Entry entry : net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.ivfTYNl(context, arrayList).entrySet()) {
            Objects.toString(entry.getValue());
            if (!((Boolean) entry.getValue()).booleanValue()) {
                z10 = false;
                return Boolean.valueOf(z10);
            }
        }
        z10 = true;
        return Boolean.valueOf(z10);
    }

    @Override // p740yc.MY3jR
    public boolean eszJ2B0a() {
        return CJRJarvisApplication.getAppContext().getIsDeepLinkLaunch();
    }

    @Override // p740yc.MY3jR
    public Context getApplicationContext() {
        return CJRJarvisApplication.getAppContext();
    }

    @Override // p740yc.MY3jR
    public boolean getIsMinKyc(Context context) {
        return K7.AAnYcst.eszJ2B0a.eszJ2B0a(context);
    }

    @Override // p740yc.MY3jR
    public boolean isDarkThemeEnabled(Context context) {
        return CJRJarvisApplication.isPaytmDarkModeEnabled();
    }

    @Override // p740yc.MY3jR
    public void ivfTYNl(Context context, p421nl.MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
        K7.MY3jR.eLbhX59K().zDWsfFRp(context, false, new AAnYcst());
    }

    @Override // p740yc.MY3jR
    public void jAM6dcNA() {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.pIeOLUO0("Cache fetching post Threshold breach");
        net.one97.paytm.storefront.RFQ3AA8.aXYSYCVY(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError);
    }

    public final void jdF33N(AppCompatActivity appCompatActivity, String str) {
        IStaticWidget iStaticWidgetFqMRXWn;
        SFHomeFragment sFHomeFragmentWtGiK9b = wtGiK9b(appCompatActivity);
        if (sFHomeFragmentWtGiK9b == null || (iStaticWidgetFqMRXWn = sFHomeFragmentWtGiK9b.getFloatingWidget()) == null) {
            return;
        }
        iStaticWidgetFqMRXWn.animateView(str);
    }

    @Override // p740yc.MY3jR
    public RNKsLmd mK94T(Context context) {
        return AXWzg4r.rtsRj(context);
    }

    @Override // p740yc.MY3jR
    public void mTWLV(Activity activity) {
        try {
            TPlO3.eLbhX59K(activity);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // p740yc.MY3jR
    public Fragment n84TFkA9(Item item) {
        if (item != null && !item.getTag().isEmpty()) {
            String lowerCase = item.getTag().toLowerCase();
            lowerCase.getClass();
            if (lowerCase.equals("h5") && !TextUtils.isEmpty(item.getMUrl())) {
                item.getMUrl();
                return UjGBKKw.qLLw0g().q1ORKN().eszJ2B0a(new net.one97.paytm.phoenix.containerBuilder.LNd998w(new net.one97.paytm.phoenix.containerBuilder.AAnYcst.C1825AAnYcst(item.getMUrl(), Uri.parse(item.getMUrl()).getQueryParameter("aId") != null ? Uri.parse(item.getMUrl()).getQueryParameter("aId") : AddMoneyConstants.THIRD_PARTY_ERROR)));
            }
        }
        return null;
    }

    @Override // p740yc.MY3jR
    public String oZ7qYn(Context context, String str) {
        return GTMLoader.pGHyP().kHUok5hr(str, "");
    }

    @Override // p740yc.MY3jR
    public void osx7Pl0E(boolean z10) {
        CJRJarvisApplication.getHomeCommunicator().sMxPLer(z10);
    }

    @Override // p740yc.MY3jR
    public void oyaOvpOs(Context context) {
        com.paytm.taskpilot.JQAVH.oZ7qYn(context).dUI84(p376m7.MY3jR.REMOVE_EXPIRED_ITEM, p345l7.AAnYcst.KEEP, new o7.AAnYcst.MY3jR(RemoveExpireItemWork.class, TimeUnit.DAYS.toMinutes(7L)).mTWLV(2L, TimeUnit.MINUTES).yxejkub(new androidx.work.N1vNRFSd.MY3jR().eLbhX59K(true).eszJ2B0a()).aXYSYCVY());
    }

    @Override // p740yc.MY3jR
    public void q1ORKN(FragmentActivity fragmentActivity) {
        if (fragmentActivity instanceof AJRMainActivity) {
            ((AJRMainActivity) fragmentActivity).uyFebS();
        }
    }

    @Override // p740yc.MY3jR
    public void qLLw0g() {
        net.one97.paytm.wallet.newdesign.fastscan.ultra.AAnYcst.eszJ2B0a.zDWsfFRp();
    }

    @Override // p740yc.MY3jR
    public String rJCQt16(Context context, String str, String str2) {
        return CPitRVD.eszJ2B0a(context).bsO5Vo(str, str2, false);
    }

    @Override // p740yc.MY3jR
    public void rjljd6i() {
        this.aXYSYCVY = null;
    }

    @Override // p740yc.MY3jR
    public RNKsLmd rtsRj() {
        return AXWzg4r.uTIfLNK0();
    }

    @Override // p740yc.MY3jR
    public boolean sMxPLer(Context context, String str, boolean z10) {
        return GTMLoader.pGHyP().mK94T(str, z10);
    }

    @Override // p740yc.MY3jR
    public void sendCustomEventWithMap(String str, HashMap map, Context context) {
        net.one97.paytm.gtm.LNd998w.jwHWK(str, map, context);
    }

    @Override // p740yc.MY3jR
    public void sendCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        net.one97.paytm.gtm.XbU7b.aXYSYCVY(context, str, str2, str3, str4, str5, str6);
    }

    @Override // p740yc.MY3jR
    public void uTIfLNK0(AppCompatActivity appCompatActivity) {
        if (net.one97.paytm.deeplink.RFQ3AA8.ivfTYNl()) {
            p411nc.Gyx10a gyx10aEszJ2B0a = p411nc.JQAVH.eszJ2B0a();
            this.eszJ2B0a = gyx10aEszJ2B0a;
            if (gyx10aEszJ2B0a != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("eventType", "APP_OPEN");
                    this.eszJ2B0a.hFmLjv(appCompatActivity, new MY3jR(appCompatActivity), jSONObject.toString());
                } catch (JSONException unused) {
                }
            }
        }
    }

    @Override // p740yc.MY3jR
    public void uYRSwDm(FragmentActivity fragmentActivity, Item item) {
        if (fragmentActivity instanceof AJRMainActivity) {
            ((AJRMainActivity) fragmentActivity).i73tA(item);
        }
    }

    public final SFHomeFragment wtGiK9b(AppCompatActivity appCompatActivity) {
        if (appCompatActivity instanceof AJRMainActivity) {
            ViewPager viewPager = ((AJRMainActivity) appCompatActivity).jac3rpKK;
            androidx.viewpager.widget.MY3jR adapter = viewPager != null ? viewPager.getAdapter() : null;
            if (adapter instanceof Jd.AAnYcst) {
                return ((Jd.AAnYcst) adapter).osx7Pl0E();
            }
        }
        return null;
    }

    @Override // p740yc.MY3jR
    public void yxejkub(FragmentActivity fragmentActivity) {
        net.one97.paytm.smssdk.JQAVH.eszJ2B0a.ivfTYNl(fragmentActivity);
    }

    @Override // p740yc.MY3jR
    public void zDWsfFRp(FragmentActivity fragmentActivity) {
        if (fragmentActivity instanceof AJRMainActivity) {
            fragmentActivity.startActivity(new Intent(fragmentActivity, (Class<?>) AJRAuthActivity.class));
        }
    }

    @Override // p740yc.MY3jR
    public void zPJpxWz() {
        if (this.eszJ2B0a != null) {
            this.eszJ2B0a = null;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.landingpage.utils.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class C1644RFQ3AA8 implements ITabFragment {
        public final /* synthetic */ Db8eU7XV gmzPK;
        public final /* synthetic */ net.one97.paytm.phoenix.containerBuilder.LNd998w njNibPNp;
        public final /* synthetic */ net.one97.paytm.phoenix.containerBuilder.RFQ3AA8 vo5p9AUA;

        public C1644RFQ3AA8(net.one97.paytm.phoenix.containerBuilder.LNd998w lNd998w, net.one97.paytm.phoenix.containerBuilder.RFQ3AA8 rfq3aa8, Db8eU7XV db8eU7XV) {
            this.njNibPNp = lNd998w;
            this.vo5p9AUA = rfq3aa8;
            this.gmzPK = db8eU7XV;
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public Bundle getArguments() {
            return this.gmzPK.getArguments();
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public Fragment getFragment() {
            return this.gmzPK;
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public String getStorefrontUIType() {
            return "v2";
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public boolean onBackPressed() {
            return this.vo5p9AUA.eLbhX59K(this.gmzPK);
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public void onHomeSettle() {
            this.vo5p9AUA.osx7Pl0E(this.gmzPK);
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public RecyclerView onRVScroll() {
            return null;
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public void onTabReSelected() {
            this.vo5p9AUA.dUI84(this.gmzPK);
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public void onTabSelected() {
            this.vo5p9AUA.oZ7qYn(this.gmzPK);
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public void setArguments(Bundle bundle) {
            this.njNibPNp.mTWLV(bundle);
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public void onTabUnselected() {
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public void onDeeplink(String str) {
        }

        @Override // net.one97.paytm.common.entity.home.ITabFragment
        public void onForeGround(boolean z10) {
        }
    }
}
