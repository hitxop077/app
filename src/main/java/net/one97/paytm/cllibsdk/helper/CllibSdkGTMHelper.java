package net.one97.paytm.cllibsdk.helper;

import kotlin.Metadata;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.cllibsdk.model.PoweredByBottomLogos;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u0005J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0018\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/cllibsdk/helper/CllibSdkGTMHelper;", "", "<init>", "()V", "GTM_KEY_POWERED_BY_LOGO_URLS", "", "GTM_KEY_FALLBACK_LOGO_TYPE_FOR_PAYTM", "GTM_KEY_POWERED_BY_PSP_UPI_LOGO_URLS", "GTM_KEY_POWERED_BY_PSP_UPI_RUPAY_LOGO_URLS", "GTM_KEY_POWERED_BY_PSP_UPI_AUTOPAY_LOGO_URLS", "GTM_KEY_POWERED_BY_PSP_UPI_LOGO_URLS_FOR_ULTRA", "GTM_KEY_POWERED_BY_PSP_UPI_RUPAY_LOGO_URLS_FOR_ULTRA", "GTM_KEY_POWERED_BY_PSP_UPI_AUTOPAY_LOGO_URLS_FOR_ULTRA", "getPoweredByLogoUrlsList", "getPoweredByPSPLogoUrlsList", "logoType", "Lnet/one97/paytm/cllibsdk/model/PoweredByBottomLogos;", "isUltraModeEnabled", "", "getFallbackLogoTypeForPaytm", "getString", "key", "getBoolean", "defaultValue", "cl-lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CllibSdkGTMHelper {
    public static final CllibSdkGTMHelper INSTANCE = new CllibSdkGTMHelper();
    private static final String GTM_KEY_POWERED_BY_LOGO_URLS = "cllibsdk_powered_by_logo_urls_list";
    private static final String GTM_KEY_FALLBACK_LOGO_TYPE_FOR_PAYTM = "cllibsdk_is_fallback_logo_paytm";
    private static final String GTM_KEY_POWERED_BY_PSP_UPI_LOGO_URLS = "cllibsdk_powered_by_psp_upi_logo_urls";
    private static final String GTM_KEY_POWERED_BY_PSP_UPI_RUPAY_LOGO_URLS = "cllibsdk_powered_by_psp_upi_rupay_logo_urls";
    private static final String GTM_KEY_POWERED_BY_PSP_UPI_AUTOPAY_LOGO_URLS = "cllibsdk_powered_by_psp_upi_autopay_logo_urls";
    private static final String GTM_KEY_POWERED_BY_PSP_UPI_LOGO_URLS_FOR_ULTRA = "cllibsdk_powered_by_psp_upi_logo_urls_for_ultra";
    private static final String GTM_KEY_POWERED_BY_PSP_UPI_RUPAY_LOGO_URLS_FOR_ULTRA = "cllibsdk_powered_by_psp_upi_rupay_logo_urls_for_ultra";
    private static final String GTM_KEY_POWERED_BY_PSP_UPI_AUTOPAY_LOGO_URLS_FOR_ULTRA = pdEt.piAdqnhkkV;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PoweredByBottomLogos.values().length];
            try {
                iArr[PoweredByBottomLogos.UPI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PoweredByBottomLogos.UPI_RUPAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PoweredByBottomLogos.UPI_AUTOPAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    private CllibSdkGTMHelper() {
    }

    private final boolean getBoolean(String key) {
        ICllibSdkListener clibListener = CllibSdkAppCommunicator.getClibListener();
        if (clibListener != null) {
            return clibListener.getBooleanFromGTM(key, false);
        }
        return false;
    }

    private final String getString(String key) {
        String stringFromGTM;
        ICllibSdkListener clibListener = CllibSdkAppCommunicator.getClibListener();
        return (clibListener == null || (stringFromGTM = clibListener.getStringFromGTM(key)) == null) ? "" : stringFromGTM;
    }

    public final boolean getFallbackLogoTypeForPaytm() {
        return getBoolean(GTM_KEY_FALLBACK_LOGO_TYPE_FOR_PAYTM);
    }

    public final String getPoweredByLogoUrlsList() {
        return getString(GTM_KEY_POWERED_BY_LOGO_URLS);
    }

    public final String getPoweredByPSPLogoUrlsList(PoweredByBottomLogos logoType, boolean isUltraModeEnabled) {
        String str;
        Intrinsics.checkNotNullParameter(logoType, "logoType");
        int i10 = MY3jR.eszJ2B0a[logoType.ordinal()];
        if (i10 == 1) {
            str = isUltraModeEnabled ? GTM_KEY_POWERED_BY_PSP_UPI_LOGO_URLS_FOR_ULTRA : GTM_KEY_POWERED_BY_PSP_UPI_LOGO_URLS;
        } else if (i10 == 2) {
            str = isUltraModeEnabled ? GTM_KEY_POWERED_BY_PSP_UPI_RUPAY_LOGO_URLS_FOR_ULTRA : GTM_KEY_POWERED_BY_PSP_UPI_RUPAY_LOGO_URLS;
        } else {
            if (i10 != 3) {
                return null;
            }
            str = isUltraModeEnabled ? GTM_KEY_POWERED_BY_PSP_UPI_AUTOPAY_LOGO_URLS_FOR_ULTRA : GTM_KEY_POWERED_BY_PSP_UPI_AUTOPAY_LOGO_URLS;
        }
        return getString(str);
    }

    private final String getString(String key, String defaultValue) {
        String stringFromGTM;
        ICllibSdkListener clibListener = CllibSdkAppCommunicator.getClibListener();
        return (clibListener == null || (stringFromGTM = clibListener.getStringFromGTM(key, defaultValue)) == null) ? "" : stringFromGTM;
    }
}
