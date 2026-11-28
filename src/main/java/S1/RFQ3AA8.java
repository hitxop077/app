package S1;

import R1.Config;
import R1.Metadata;
import com.paytm.ads.GU39Hcg;
import com.paytm.ads.PaytmVideoAdView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        CLICK_PIXEL_URL,
        IMPRESSION_PIXEL_URL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public final List aXYSYCVY(MY3jR pixelURLType, List urlList) {
        Intrinsics.checkNotNullParameter(pixelURLType, "pixelURLType");
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = urlList.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (str.length() > 0) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public final ArrayList dUI84(Metadata metadata) {
        ArrayList arrayList = new ArrayList(4);
        arrayList.addAll(CollectionsKt.arrayListOf(metadata != null ? metadata.getFirstQuartilePixelUrl() : null, metadata != null ? metadata.getSecondQuartilePixelUrl() : null, metadata != null ? metadata.getThirdQuartilePixelUrl() : null, metadata != null ? metadata.getFourthQuartilePixelUrl() : null));
        eszJ2B0a("Ad_SDK - Setting-Quartile-Impression-Urls :: Quartile URLs: [" + arrayList.get(PaytmVideoAdView.AAnYcst.FIRST.getIndex()) + ", " + arrayList.get(PaytmVideoAdView.AAnYcst.SECOND.getIndex()) + ", " + arrayList.get(PaytmVideoAdView.AAnYcst.THIRD.getIndex()) + ", " + arrayList.get(PaytmVideoAdView.AAnYcst.FOURTH.getIndex()) + "]");
        return arrayList;
    }

    public final String eLbhX59K(String str, Integer num) {
        if ((num != null && num.intValue() == -1) || num == null || str == null || str.length() == 0) {
            return null;
        }
        return str + "_" + num;
    }

    public final LNd998w ivfTYNl(Metadata metadata) {
        Config config;
        Config config2;
        String trackingPixel = null;
        eszJ2B0a("Ad_SDK - Setting-Config :: trackingPixel : " + ((metadata == null || (config2 = metadata.getConfig()) == null) ? null : config2.getTrackingPixel()));
        if (metadata != null && (config = metadata.getConfig()) != null) {
            trackingPixel = config.getTrackingPixel();
        }
        return new LNd998w(trackingPixel);
    }

    public final List oZ7qYn(Metadata metadata) {
        eszJ2B0a("Ad_SDK - Setting-Signal-Event :: signalEvent : " + (metadata != null ? metadata.getSignalEvents() : null));
        if (metadata != null) {
            return metadata.getSignalEvents();
        }
        return null;
    }

    public final GU39Hcg osx7Pl0E(Metadata metadata) {
        if ((metadata != null ? metadata.getVendorKey() : null) == null) {
            if ((metadata != null ? metadata.getJavascriptResourceUrl() : null) == null) {
                eszJ2B0a("Ad_SDK - Setting-AdVerificationResources :: AdVerificationScriptResources is not valid");
                return null;
            }
        }
        GU39Hcg gU39Hcg = new GU39Hcg(metadata.getVendorKey(), metadata.getVerificationParameters(), metadata.getJavascriptResourceUrl());
        eszJ2B0a("Ad_SDK - Setting-AdVerificationResources :: Parameter: " + gU39Hcg.eszJ2B0a() + ", VendorKey: " + gU39Hcg.eLbhX59K() + ", URL: " + gU39Hcg.aXYSYCVY() + " ");
        return gU39Hcg;
    }

    public final String zDWsfFRp(String str, Integer num) {
        String strELbhX59K = eLbhX59K(str, num);
        if (strELbhX59K == null || strELbhX59K.length() == 0) {
            eszJ2B0a("Ad_SDK - Setting-AdId :: adId is null");
            return null;
        }
        eszJ2B0a("Ad_SDK - Setting-AdId :: adId: " + strELbhX59K);
        return strELbhX59K;
    }

    public final void eszJ2B0a(String str) {
    }
}
