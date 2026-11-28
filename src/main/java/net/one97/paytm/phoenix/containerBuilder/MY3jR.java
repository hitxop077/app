package net.one97.paytm.phoenix.containerBuilder;

import Zi.SFMiYa;
import android.os.Bundle;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static final C1826MY3jR q1ORKN = new C1826MY3jR(null);
    public static final int uTIfLNK0 = 8;
    public static final String uYRSwDm;
    public static final String yxejkub;
    public String aXYSYCVY;
    public Bundle dUI84;
    public String eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public List ivfTYNl;
    public Qi.AAnYcst oZ7qYn;
    public List osx7Pl0E;
    public PhoenixLaunchAnalytics qLLw0g;
    public Qi.RFQ3AA8 rjljd6i;
    public String zDWsfFRp;
    public Qi.MY3jR zPJpxWz;

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.containerBuilder.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1826MY3jR {
        public /* synthetic */ C1826MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1826MY3jR() {
        }
    }

    static {
        String simpleName = MY3jR.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        uYRSwDm = simpleName;
        yxejkub = "appUniqueId must not be empty";
    }

    public MY3jR(AAnYcst containerLaunchType) {
        Intrinsics.checkNotNullParameter(containerLaunchType, "containerLaunchType");
        this.eszJ2B0a = containerLaunchType;
        this.aXYSYCVY = aXYSYCVY();
        this.eLbhX59K = containerLaunchType instanceof AAnYcst.MY3jR ? ((AAnYcst.MY3jR) containerLaunchType).aXYSYCVY() : null;
        this.zDWsfFRp = containerLaunchType instanceof AAnYcst.C1825AAnYcst ? ((AAnYcst.C1825AAnYcst) containerLaunchType).aXYSYCVY() : null;
        this.dUI84 = new Bundle();
    }

    public final String aXYSYCVY() {
        AAnYcst aAnYcst = this.eszJ2B0a;
        if (aAnYcst instanceof AAnYcst.MY3jR) {
            return ((AAnYcst.MY3jR) aAnYcst).eszJ2B0a();
        }
        if (aAnYcst instanceof AAnYcst.C1825AAnYcst) {
            return ((AAnYcst.C1825AAnYcst) aAnYcst).eszJ2B0a();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void bsO5Vo(PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        String str = uYRSwDm;
        ycaGN.eszJ2B0a(str, "validateRequiredData: Validating appUniqueId=" + this.aXYSYCVY);
        if (this.aXYSYCVY.length() == 0) {
            ycaGN.aXYSYCVY(str, "validateRequiredData: App ID is empty, validation failed");
            if (phoenixLaunchAnalytics != null) {
                phoenixLaunchAnalytics.uYRSwDm("App ID is null");
            }
            throw new IllegalArgumentException(yxejkub);
        }
        ycaGN.eszJ2B0a(str, "validateRequiredData: Validation successful for appId=" + this.aXYSYCVY);
    }

    public final AAnYcst dUI84() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final Bundle eszJ2B0a(PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        String str = uYRSwDm;
        ycaGN.eszJ2B0a(str, "build: Starting container build for appId=" + this.aXYSYCVY);
        ycaGN.eszJ2B0a(str, "build: Setting up temp plugins and providers");
        n84TFkA9();
        ycaGN.eszJ2B0a(str, "build: Validating required data");
        bsO5Vo(phoenixLaunchAnalytics);
        ycaGN.eszJ2B0a(str, "build: Getting bundle for launch");
        Bundle bundleOsx7Pl0E = osx7Pl0E(phoenixLaunchAnalytics);
        ycaGN.eszJ2B0a(str, "build: Container build completed, bundle keys=" + bundleOsx7Pl0E.keySet());
        return bundleOsx7Pl0E;
    }

    public final Bundle ivfTYNl() {
        return this.dUI84;
    }

    public final MY3jR jAM6dcNA(Qi.MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.zPJpxWz = listener;
        return this;
    }

    public final MY3jR mTWLV(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.dUI84 = bundle;
        return this;
    }

    public final void n84TFkA9() {
        String strEszJ2B0a = Ri.AAnYcst.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, this.ivfTYNl, this.osx7Pl0E);
        Bundle bundleIvfTYNl = ivfTYNl();
        if (bundleIvfTYNl != null) {
            bundleIvfTYNl.putString("ContainerTempPluginProviderKey", strEszJ2B0a);
        }
    }

    public final String oZ7qYn() {
        return this.zDWsfFRp;
    }

    public Bundle osx7Pl0E(PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        String str = uYRSwDm;
        ycaGN.eszJ2B0a(str, "getBundleForLaunch: Creating launch bundle for appId=" + this.aXYSYCVY);
        ivfTYNl().putString("appUniqueId", this.aXYSYCVY);
        String str2 = this.eLbhX59K;
        if (str2 != null) {
            ycaGN.eszJ2B0a(str, "getBundleForLaunch: Adding URL to bundle: " + str2);
            ivfTYNl().putString("url_asset_path", this.eLbhX59K);
        }
        String str3 = this.zDWsfFRp;
        if (str3 != null) {
            uYRSwDm(str3, ivfTYNl());
            ycaGN.eszJ2B0a(str, "getBundleForLaunch: Adding deeplink to bundle: " + str3);
            ivfTYNl().putString("deeplink", this.zDWsfFRp);
            boolean zQ1ORKN = q1ORKN(str3, ivfTYNl());
            ycaGN.eszJ2B0a(str, "getBundleForLaunch: Dark mode support=" + zQ1ORKN);
            ivfTYNl().putBoolean(OAuthDataProviderImpl.IS_DARK_MODE, zQ1ORKN);
        }
        ycaGN.eszJ2B0a(str, "getBundleForLaunch: Adding launch analytics and startup params");
        ivfTYNl().putParcelable("phoenixLaunchAnalytics", phoenixLaunchAnalytics);
        PhoenixCommonUtils.eszJ2B0a.dUI84(ivfTYNl());
        ycaGN.eszJ2B0a(str, "getBundleForLaunch: Bundle prepared successfully");
        return ivfTYNl();
    }

    public final MY3jR oyaOvpOs(Qi.RFQ3AA8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.rjljd6i = listener;
        return this;
    }

    public final boolean q1ORKN(String str, Bundle bundle) {
        if (!Xi.AAnYcst.eszJ2B0a.aXYSYCVY()) {
            return false;
        }
        JSONObject jSONObjectC1pvtY = new SFMiYa(str).c1pvtY();
        if (Si.MY3jR.uTIfLNK0(jSONObjectC1pvtY)) {
            String strOZ7qYn = jSONObjectC1pvtY != null ? Si.MY3jR.oZ7qYn(jSONObjectC1pvtY, OAuthDataProviderImpl.IS_DARK_MODE) : null;
            if (strOZ7qYn != null) {
                return Boolean.parseBoolean(strOZ7qYn);
            }
        }
        if (bundle.containsKey(OAuthDataProviderImpl.IS_DARK_MODE)) {
            return bundle.getBoolean(OAuthDataProviderImpl.IS_DARK_MODE);
        }
        bundle.getInt(SprintAnalyticsParams.ERROR_TYPE, 0);
        return true;
    }

    public final Qi.RFQ3AA8 qLLw0g() {
        return this.rjljd6i;
    }

    public final MY3jR rJCQt16(String sourceDeepLink) {
        Intrinsics.checkNotNullParameter(sourceDeepLink, "sourceDeepLink");
        this.zDWsfFRp = sourceDeepLink;
        return this;
    }

    public final Qi.MY3jR rjljd6i() {
        return this.zPJpxWz;
    }

    public final MY3jR rtsRj(PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        this.qLLw0g = phoenixLaunchAnalytics;
        return this;
    }

    public final String uTIfLNK0() {
        return this.eLbhX59K;
    }

    public final void uYRSwDm(String deeplink, Bundle bundle) {
        JSONObject jSONObjectC1pvtY;
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Bundle bundle2 = bundle.getBundle("sParams");
        if ((bundle2 != null && !bundle2.isEmpty()) || (jSONObjectC1pvtY = new SFMiYa(deeplink).c1pvtY()) == null || jSONObjectC1pvtY.length() == 0) {
            return;
        }
        Bundle bundle3 = new Bundle();
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        phoenixCommonUtils.ivfTYNl(jSONObjectC1pvtY, bundle3);
        JSONObject jSONObjectOptJSONObject = jSONObjectC1pvtY.optJSONObject("loaderConfig");
        if (jSONObjectOptJSONObject != null) {
            Bundle bundle4 = new Bundle();
            phoenixCommonUtils.ivfTYNl(jSONObjectOptJSONObject, bundle4);
            bundle3.putBundle("loaderConfig", bundle4);
        }
        bundle.putBundle("sParams", bundle3);
        YcaGN.eszJ2B0a.eszJ2B0a(uYRSwDm, "seedStartupParamsFromDeeplink: seeded " + bundle3.keySet());
    }

    public final MY3jR yxejkub(Qi.AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.oZ7qYn = listener;
        return this;
    }

    public final Qi.AAnYcst zDWsfFRp() {
        return this.oZ7qYn;
    }

    public final PhoenixLaunchAnalytics zPJpxWz() {
        return this.qLLw0g;
    }
}
