package S1;

import R1.AdData;
import R1.DisplayMetadata;
import R1.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static final MY3jR aXYSYCVY(AdData adData) {
        Intrinsics.checkNotNullParameter(adData, "<this>");
        DisplayMetadata displayMetadata = adData.getDisplayMetadata();
        Metadata metadata = displayMetadata != null ? displayMetadata.getMetadata() : null;
        Integer id2 = adData.getId();
        int iIntValue = id2 != null ? id2.intValue() : -1;
        String adRequestId = adData.getAdRequestId();
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        return new MY3jR(iIntValue, adRequestId, rfq3aa8.zDWsfFRp(adData.getAdRequestId(), adData.getId()), adData.getListPosition(), adData.getScreenName(), adData.getViewId(), adData.getAdsSelectionId(), new N1vNRFSd(new XbU7b(rfq3aa8.aXYSYCVY(RFQ3AA8.MY3jR.CLICK_PIXEL_URL, CollectionsKt.listOfNotNull((Object[]) new String[]{metadata != null ? metadata.getClickPixel1() : null, metadata != null ? metadata.getClickPixel2() : null, metadata != null ? metadata.getClickPixel3() : null, metadata != null ? metadata.getClickPixel4() : null})), rfq3aa8.aXYSYCVY(RFQ3AA8.MY3jR.IMPRESSION_PIXEL_URL, CollectionsKt.listOfNotNull((Object[]) new String[]{metadata != null ? metadata.getImpressionPixel1() : null, metadata != null ? metadata.getImpressionPixel2() : null, metadata != null ? metadata.getImpressionPixel3() : null})), rfq3aa8.osx7Pl0E(metadata), rfq3aa8.dUI84(metadata), rfq3aa8.oZ7qYn(metadata), rfq3aa8.ivfTYNl(metadata))));
    }

    public static final XbU7b eszJ2B0a(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        return mY3jR.eLbhX59K().eszJ2B0a();
    }
}
