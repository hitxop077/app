package net.one97.paytm.sprintSdk;

import androidx.fragment.app.Fragment;
import com.paytm.sprint.sdk.SprintAndroidBottomSheetFactory;
import com.paytm.sprint.sdk.SprintAndroidFragmentFactory;
import com.paytm.sprint.sdk.SprintAndroidPresentationHooksKt;
import com.paytm.sprint.sdk.SprintBottomSheetFragment;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintModelParcelable;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.platform.PlatformContext;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.oauth.sprint.login.host.AL02fFI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JmXmcSi {
    public static boolean aXYSYCVY;
    public static final JmXmcSi eszJ2B0a = new JmXmcSi();
    public static final int eLbhX59K = 8;

    public static final SprintBottomSheetFragment dUI84(SprintModelParcelable model, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (p535rg.XbU7b.eszJ2B0a.aXYSYCVY(model, str)) {
            return new AL02fFI();
        }
        if (Intrinsics.areEqual(str, "mt_bioauth_dark") || Intrinsics.areEqual(str, "mt_bioauth_inline") || Intrinsics.areEqual(str, "mt_bioauth_check_balance")) {
            return new net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst();
        }
        return null;
    }

    public static final Fragment zDWsfFRp(SprintModelParcelable model, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -1116737858) {
            if (str.equals("mt_bioauth_check_balance")) {
                return new net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst();
            }
            return null;
        }
        if (iHashCode == 1427546272) {
            if (str.equals("mt_bioauth_inline")) {
                return new net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst();
            }
            return null;
        }
        if (iHashCode == 1681769277 && str.equals("mt_bioauth_dark")) {
            return new net.one97.paytm.moneytransfer.sprint.bioauth.AAnYcst();
        }
        return null;
    }

    public final void eLbhX59K() {
        try {
            CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
            CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = companion.aXYSYCVY();
            SprintSDK.INSTANCE.init(new PlatformContext(cJRJarvisApplicationAXYSYCVY), SprintAndroidPresentationHooksKt.androidSprintBottomSheetFactory(SprintAndroidPresentationHooksKt.androidSprintFragmentFactory(SprintConfig.INSTANCE.builder().networkDelegate(new VI3TfJlk(cJRJarvisApplicationAXYSYCVY, null, null, null, 14, null)).addDomainInterceptor(new Jg4Z0Io9(cJRJarvisApplicationAXYSYCVY)).addInterceptor(new MY3jR(cJRJarvisApplicationAXYSYCVY)).gtmDelegate(new Bv3FS()).colorDelegate(new W7Cnq5()).assetResolver(new N1vNRFSd(cJRJarvisApplicationAXYSYCVY)).fontDelegate(new JQAVH()).localizationDelegate(new VVpVRy(cJRJarvisApplicationAXYSYCVY)).addResponseInterceptor(new NUIvmoc(CollectionsKt.listOf("storefront.paytm.com"), false)).isDebugBuild(p480pl.MY3jR.oZ7qYn() || p480pl.MY3jR.rjljd6i()), new SprintAndroidFragmentFactory() { // from class: net.one97.paytm.sprintSdk.O5Z56VT6
                @Override // com.paytm.sprint.sdk.SprintAndroidFragmentFactory
                public final Fragment createFragment(SprintModelParcelable sprintModelParcelable, String str) {
                    return JmXmcSi.zDWsfFRp(sprintModelParcelable, str);
                }
            }).useGenericPayloadBuilder(new Gyx10a()).analyticsDelegate(new LNd998w()).cacheDataDelegate(new XbU7b(cJRJarvisApplicationAXYSYCVY)).navigationDelegate(new SFMiYa()).addCustomActionable(new AAnYcst(companion.aXYSYCVY())), osx7Pl0E()).build());
            com.paytm.sprint.motion.U080F u080f = com.paytm.sprint.motion.U080F.eszJ2B0a;
            u080f.eszJ2B0a(cJRJarvisApplicationAXYSYCVY);
            u080f.aXYSYCVY(cJRJarvisApplicationAXYSYCVY, CollectionsKt.listOf((Object[]) new String[]{"lottie/bio_auth_processing.lottie", "lottie/bio_auth_success.lottie"}));
            aXYSYCVY = true;
        } catch (Exception unused) {
        }
    }

    public final boolean ivfTYNl() {
        return aXYSYCVY;
    }

    public final SprintAndroidBottomSheetFactory osx7Pl0E() {
        return new SprintAndroidBottomSheetFactory() { // from class: net.one97.paytm.sprintSdk.AXWzg4r
            @Override // com.paytm.sprint.sdk.SprintAndroidBottomSheetFactory
            public final SprintBottomSheetFragment createBottomSheet(SprintModelParcelable sprintModelParcelable, String str) {
                return JmXmcSi.dUI84(sprintModelParcelable, str);
            }
        };
    }
}
