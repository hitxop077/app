package net.one97.paytm.phoenix.urlRedirection;

import Yi.O5Z56VT6;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.fragment.app.FragmentActivity;
import java.util.Observable;
import java.util.Observer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.analytics.Lx1jI;
import net.one97.paytm.phoenix.data.DomainControlErrorData;
import net.one97.paytm.phoenix.data.UrlRedirectionData;
import net.one97.paytm.phoenix.helper.PhoenixDownloadManagerHelper;
import net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.paytm.phoenix.util.ZQB7k;
import org.json.JSONException;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b {
    public final FragmentActivity aXYSYCVY;
    public final Lazy eLbhX59K;
    public final Pi.MY3jR eszJ2B0a;
    public final String zDWsfFRp;

    public static final void ivfTYNl(Ref.BooleanRef booleanRef, Observable observable, Object obj) {
        boolean z10 = obj instanceof Boolean;
        if (z10 && Intrinsics.areEqual(obj, Boolean.TRUE)) {
            booleanRef.element = true;
        } else if (z10 && Intrinsics.areEqual(obj, Boolean.FALSE)) {
            booleanRef.element = false;
        }
    }

    public static /* synthetic */ boolean oZ7qYn(XbU7b xbU7b, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return xbU7b.dUI84(str, z10);
    }

    public static final O5Z56VT6.MY3jR osx7Pl0E(XbU7b xbU7b) {
        return xbU7b.eszJ2B0a.dUI84().q1ORKN();
    }

    public final boolean dUI84(String str, boolean z10) {
        ZQB7k.MY3jR mY3jR = ZQB7k.eszJ2B0a;
        String strIvfTYNl = mY3jR.ivfTYNl(eLbhX59K().fk0tr(), mY3jR.eLbhX59K());
        YcaGN.eszJ2B0a.eszJ2B0a(this.zDWsfFRp, "prefValue: " + strIvfTYNl);
        if (StringsKt.equals(strIvfTYNl, "1:1", true)) {
            return true;
        }
        if (StringsKt.equals(strIvfTYNl, "1:0", true)) {
            if (str != null) {
                this.eszJ2B0a.dUI84().jAM6dcNA(str);
            }
            return true;
        }
        if (StringsKt.equals(strIvfTYNl, "1:1", true) && StringsKt.equals(strIvfTYNl, "1:0", true)) {
            return true;
        }
        this.eszJ2B0a.dUI84().gA0EO(new DomainControlErrorData(str, false, z10));
        return true;
    }

    public final O5Z56VT6.MY3jR eLbhX59K() {
        return (O5Z56VT6.MY3jR) this.eLbhX59K.getValue();
    }

    public final boolean zDWsfFRp(String str, String str2, Boolean bool, PhoenixDomainControlPermissionProvider phoenixDomainControlPermissionProvider, String str3) throws JSONException {
        String strSgXstV = eLbhX59K().sgXstV();
        UrlRedirectionData urlRedirectionDataGGesuy64 = eLbhX59K().gGesuy64();
        Boolean allowRedirection = urlRedirectionDataGGesuy64 != null ? urlRedirectionDataGGesuy64.getAllowRedirection() : null;
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        String strSMxPLer = phoenixCommonUtils.sMxPLer(strSgXstV);
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.zDWsfFRp, "baseDomain: " + strSMxPLer);
        ycaGN.eszJ2B0a(this.zDWsfFRp, "redirectionUrlDomain: " + str2);
        ycaGN.eszJ2B0a(this.zDWsfFRp, "has gesture: " + bool);
        ycaGN.eszJ2B0a(this.zDWsfFRp, "container url: " + strSgXstV);
        ycaGN.eszJ2B0a(this.zDWsfFRp, "redirected url: " + str);
        if (phoenixDomainControlPermissionProvider != null) {
            Pair<Boolean, Boolean> pairDoesMerchantAppHasPermissionToOpenThisDomain = phoenixDomainControlPermissionProvider.doesMerchantAppHasPermissionToOpenThisDomain(strSMxPLer, str2);
            boolean zBooleanValue = pairDoesMerchantAppHasPermissionToOpenThisDomain.component1().booleanValue();
            boolean zBooleanValue2 = pairDoesMerchantAppHasPermissionToOpenThisDomain.component2().booleanValue();
            ycaGN.eszJ2B0a(this.zDWsfFRp, "isBlackList: " + zBooleanValue);
            ycaGN.eszJ2B0a(this.zDWsfFRp, "isWhiteList: " + zBooleanValue2);
            UrlRedirectionData urlRedirectionData = new UrlRedirectionData(null, null, null, null, null, null, 63, null);
            urlRedirectionData.setTargetDomain(str);
            Boolean bool2 = Boolean.TRUE;
            urlRedirectionData.setContainerOpen(bool2);
            if (zBooleanValue) {
                this.eszJ2B0a.dUI84().uYRSwDm(urlRedirectionData);
                phoenixCommonUtils.asrpyB(eLbhX59K(), PhoenixManager.getContext(), str2, "domainBlocking", eLbhX59K().sgXstV());
                Lx1jI lx1jI = new Lx1jI();
                lx1jI.oZ7qYn(lx1jI.osx7Pl0E(), "", lx1jI.eszJ2B0a(eLbhX59K().wtGiK9b(), eLbhX59K().eTQUrp(), eLbhX59K().jdF33N(), eLbhX59K().sgXstV(), eLbhX59K().fk0tr(), eLbhX59K().aNB31q()), this.eszJ2B0a.eLbhX59K());
                return true;
            }
            if (zBooleanValue2) {
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                ycaGN.eszJ2B0a(this.zDWsfFRp, "open whiteListed domain: " + zBooleanValue2);
                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(Uri.parse(str).toString());
                phoenixCommonUtils.asrpyB(eLbhX59K(), PhoenixManager.getContext(), str2, "domainLog", eLbhX59K().sgXstV());
                if (fileExtensionFromUrl == null || !StringsKt.equals(fileExtensionFromUrl, "ashx", true)) {
                    return booleanRef.element;
                }
                if (PhoenixDomainControlPermissionProvider.DefaultImpls.doesRedirectionUrlContainsExtension$default(phoenixDomainControlPermissionProvider, fileExtensionFromUrl, null, 2, null)) {
                    Si.Lx1jI lx1jI2 = Si.Lx1jI.eszJ2B0a;
                    lx1jI2.dUI84("android.intent.action.VIEW");
                    lx1jI2.rjljd6i("DRIEFCASE");
                    PhoenixDownloadManagerHelper.ceTXybVl(new PhoenixDownloadManagerHelper(this.eszJ2B0a), str, "zip", "application/zip", null, 8, null);
                    this.eszJ2B0a.oZ7qYn().qLLw0g().addObserver(new Observer() { // from class: net.one97.paytm.phoenix.urlRedirection.LNd998w
                        @Override // java.util.Observer
                        public final void update(Observable observable, Object obj) {
                            XbU7b.ivfTYNl(booleanRef, observable, obj);
                        }
                    });
                    this.eszJ2B0a.oZ7qYn().qLLw0g().deleteObservers();
                } else {
                    booleanRef.element = true;
                }
                return booleanRef.element;
            }
            ycaGN.eszJ2B0a(this.zDWsfFRp, "cannot open redirected url in webview, is redirection allowed?: " + allowRedirection);
            if (Intrinsics.areEqual(allowRedirection, bool2)) {
                if (!Intrinsics.areEqual(bool, bool2)) {
                    phoenixCommonUtils.asrpyB(eLbhX59K(), PhoenixManager.getContext(), str2, "domainLog", eLbhX59K().sgXstV());
                    return false;
                }
                ycaGN.eszJ2B0a(this.zDWsfFRp, "cannot open redirected url in webview,redirection allowed, open in external browser, check for gesture: " + bool);
                ycaGN.eszJ2B0a(this.zDWsfFRp, "appUniqueID: " + eLbhX59K().fk0tr());
                oZ7qYn(this, str, false, 2, null);
                phoenixCommonUtils.asrpyB(eLbhX59K(), PhoenixManager.getContext(), str2, "domainRedirection", eLbhX59K().sgXstV());
                return true;
            }
            ycaGN.eszJ2B0a(this.zDWsfFRp, "redirection not allowed, do nothing!");
            phoenixCommonUtils.asrpyB(eLbhX59K(), PhoenixManager.getContext(), str2, "domainDisabled", eLbhX59K().sgXstV());
        }
        return true;
    }

    public XbU7b(Pi.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, AKXHYEfN.oWTCVwIy);
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = mY3jR.q1ORKN().getContainerActivity();
        this.eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.urlRedirection.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.osx7Pl0E(this.njNibPNp);
            }
        });
        this.zDWsfFRp = XbU7b.class.getSimpleName() + "Url Redirection";
    }
}
