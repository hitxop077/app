package Xk;

import Yk.MandateCtaDto;
import Yk.MandateCtaExtendedInfoDto;
import Yk.MandateCtaTitleDetailDto;
import Yk.MandateCtaTitleExtendedInfoDto;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.TitleDetail;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTAType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final boolean aXYSYCVY(String str) {
        return StringsKt.equals(str, SDKConstants.HYBRID_LEVEL_PRIMARY, true);
    }

    public final ArrayList dUI84(MandateCtaExtendedInfoDto mandateCtaExtendedInfoDto) {
        MandateCtaTitleExtendedInfoDto extendedInfo;
        List titleDetails = (mandateCtaExtendedInfoDto == null || (extendedInfo = mandateCtaExtendedInfoDto.getExtendedInfo()) == null) ? null : extendedInfo.getTitleDetails();
        if (titleDetails == null) {
            titleDetails = CollectionsKt.emptyList();
        }
        if (titleDetails.isEmpty()) {
            return null;
        }
        List<MandateCtaTitleDetailDto> list = titleDetails;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (MandateCtaTitleDetailDto mandateCtaTitleDetailDto : list) {
            arrayList.add(new TitleDetail(mandateCtaTitleDetailDto.getTitle(), mandateCtaTitleDetailDto.getDuration(), mandateCtaTitleDetailDto.getAnimation(), mandateCtaTitleDetailDto.getAmount()));
        }
        return new ArrayList(arrayList);
    }

    public final boolean eLbhX59K(String str) {
        String upperCase;
        if (str != null) {
            upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        if (upperCase == null) {
            return false;
        }
        int iHashCode = upperCase.hashCode();
        if (iHashCode == -1354194606) {
            return upperCase.equals("PRIMARY_CENTER");
        }
        if (iHashCode != -445360801) {
            return iHashCode == 1232376900 && upperCase.equals("PRIMARY_LEFT");
        }
        return upperCase.equals("PRIMARY_RIGHT");
    }

    public final boolean eszJ2B0a(String str) {
        return StringsKt.equals(str, "INLINE", true) || StringsKt.equals(str, "LINK", true);
    }

    public final boolean ivfTYNl(String str) {
        return StringsKt.equals(str, "SECONDARY_CARD", true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        if (r2.equals(com.paytmbank.walletnew.passbook.utility.PassbookAppUtils.CTA_SECONDARY) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        if (r2.equals("BUTTON_BLUE") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r2.equals("BUTTON_WHITE") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0037, code lost:
    
        return net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme.CIRCULAR_RECT_HALLOW;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        if (r2.equals(com.paytmbank.walletnew.passbook.utility.PassbookAppUtils.CTA_PRIMARY) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0047, code lost:
    
        if (r2.equals("LINK") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0068, code lost:
    
        if (r2.equals("BUTTON_PRIMARY_WHITE") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006d, code lost:
    
        return net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme.CIRCULAR_RECT_DEFAULT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0091, code lost:
    
        if (r2.equals("INLINE") == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0096, code lost:
    
        return net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme.LINK;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme oZ7qYn(java.lang.String r2, boolean r3) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Xk.LNd998w.oZ7qYn(java.lang.String, boolean):net.one97.paytm.postpaymentsdk.model.enum.PostPaymentCTATheme");
    }

    public final boolean osx7Pl0E(String str) {
        return StringsKt.equals(str, "TERTIARY", true);
    }

    public final PostPaymentCTAType rjljd6i(String str) {
        return (Intrinsics.areEqual(str, "LINK") || Intrinsics.areEqual(str, "INLINE")) ? PostPaymentCTAType.INLINE : PostPaymentCTAType.DEFAULT;
    }

    public final boolean zDWsfFRp(String str) {
        return StringsKt.equals(str, SDKConstants.HYBRID_LEVEL_SECONDARY, true);
    }

    public final CTA zPJpxWz(MandateCtaDto dto, boolean z10) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        String deeplink = dto.getDeeplink();
        if (deeplink == null) {
            deeplink = "";
        }
        String label = dto.getLabel();
        if (label == null && (label = dto.getText()) == null) {
            return null;
        }
        String str = label;
        String str2 = StringsKt.isBlank(deeplink) ? str : deeplink;
        PostPaymentCTAType postPaymentCTATypeRjljd6i = rjljd6i(dto.getType());
        String deeplink2 = dto.getDeeplink();
        PostPaymentCTATheme postPaymentCTAThemeOZ7qYn = oZ7qYn(dto.getType(), z10);
        String position = dto.getPosition();
        MandateCtaExtendedInfoDto extendedInfo = dto.getExtendedInfo();
        return new CTA(str2, str, postPaymentCTATypeRjljd6i, deeplink2, postPaymentCTAThemeOZ7qYn, position, extendedInfo != null ? extendedInfo.getLogoUrl() : null, dUI84(dto.getExtendedInfo()));
    }
}
