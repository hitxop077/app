package com.paytmbank.walletnew.utilitycommon;

import android.util.Base64;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.walletnew.NaInibRC;
import com.paytmbank.walletnew.RsBhoBTN;
import com.paytmbank.walletnew.UHllT;
import com.paytmbank.walletnew.walletaddmoney.newdesign.model.VisibilityMetadata;
import com.paytmbank.walletnew.walletlanding.model.HawkEyeFlowName;
import easypay.manager.Constants;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public static final boolean eLbhX59K(Double d10, String str, Boolean bool, UHllT listener, String str2) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            double d11 = Double.parseDouble(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_LOW_BALANCE_ENABLE_THRESHOLD, "10"));
            double dDoubleValue = d10 != null ? d10.doubleValue() : 0.0d;
            return listener.n() && ((dDoubleValue > d11 ? 1 : (dDoubleValue == d11 ? 0 : -1)) < 0 || (dDoubleValue > d11 ? 1 : (dDoubleValue == d11 ? 0 : -1)) == 0) && (Intrinsics.areEqual(bool, Boolean.TRUE) && ((str == null || str.length() == 0) && str2 != null && str2.length() != 0));
        } catch (Exception e10) {
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName("SFWalletLandingFragment", "handleLowBalanceIndicatorTag()", String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), "LOG_DATA", "WALLET_LANDING", null, 32, null), "Exception : " + e10.getMessage() + " throws while displaying low balance tag enabled threshold", "");
            return false;
        }
    }

    public static final String eszJ2B0a() {
        String cachedWalletSsoId = CJRWalletKYCManager.getCachedWalletSsoId();
        return cachedWalletSsoId == null ? "" : cachedWalletSsoId;
    }

    public static final String oZ7qYn() {
        if (zPJpxWz()) {
            return RsBhoBTN.NO_KYC.toString();
        }
        String cachedWalletRbiState = CJRWalletKYCManager.getCachedWalletRbiState();
        return cachedWalletRbiState == null ? "" : cachedWalletRbiState;
    }

    public static final boolean zPJpxWz() {
        return AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().checkNoKycUser();
    }

    public final boolean aXYSYCVY(VisibilityMetadata visibilityMetadata, String str, String str2, boolean z10, String str3) {
        if (visibilityMetadata == null) {
            return true;
        }
        try {
            if (dUI84(visibilityMetadata.getAllowedWalletRbiStated(), str)) {
                if (zDWsfFRp(visibilityMetadata.getRolloutPercentage(), str2 != null ? Long.valueOf(Long.parseLong(str2)) : null) && ivfTYNl(visibilityMetadata.getMinimumAppVersion())) {
                    String allowedCasaAccountTypes = visibilityMetadata.getAllowedCasaAccountTypes();
                    Boolean boolValueOf = Boolean.valueOf(z10);
                    if (str3 == null) {
                        str3 = BankSharedPrefs.SOURCE_SAVINGS;
                    }
                    if (osx7Pl0E(allowedCasaAccountTypes, boolValueOf, str3)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final boolean dUI84(String str, String str2) {
        String lowerCase;
        if (str == null) {
            return true;
        }
        try {
            if (str.length() == 0) {
                return true;
            }
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                String lowerCase2 = ((String) it2.next()).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                arrayList.add(lowerCase2);
            }
            if (str2 != null) {
                lowerCase = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            return CollectionsKt.contains(arrayList, lowerCase);
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean ivfTYNl(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        String strANB31q = Lx1jI.aNB31q(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext());
        if (strANB31q != null) {
            return CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(str, strANB31q);
        }
        return false;
    }

    public final boolean osx7Pl0E(String str, Boolean bool, String str2) {
        String upperCase;
        if (bool != null) {
            try {
                if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                    upperCase = "NO_CASA";
                } else {
                    upperCase = str2.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                }
            } catch (Exception e10) {
                HawkEyeFlowName hawkEyeFlowName = new HawkEyeFlowName("Data_Sanitization", "checkForCasaUser()", "", "LOCAL_ERROR", "WALLET_LANDING", "CONFIGURATION_ISSUE");
                String message = e10.getMessage();
                if (message == null) {
                    message = "Exception while checking checkForCasaUser";
                }
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, hawkEyeFlowName, message, "checkForCasaUser");
                return false;
            }
        } else {
            upperCase = "NO_CASA";
        }
        if (str != null && str.length() != 0) {
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                String upperCase2 = ((String) it2.next()).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                arrayList.add(upperCase2);
            }
            if (arrayList.contains("NONE")) {
                return false;
            }
            return arrayList.contains(upperCase);
        }
        return true;
    }

    public final String rjljd6i(String str) {
        if (str == null) {
            return null;
        }
        try {
            String strBsO5Vo = NaInibRC.rjljd6i().bsO5Vo();
            Intrinsics.checkNotNull(strBsO5Vo);
            Charset charset = Charsets.UTF_8;
            byte[] bytes = strBsO5Vo.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes.length < 16) {
                bytes = Arrays.copyOf(bytes, 16);
                Intrinsics.checkNotNullExpressionValue(bytes, "copyOf(...)");
            } else {
                int length = bytes.length;
                if (17 > length || length >= 24) {
                    int length2 = bytes.length;
                    if (25 <= length2 && length2 < 32) {
                        bytes = Arrays.copyOf(bytes, 32);
                        Intrinsics.checkNotNullExpressionValue(bytes, "copyOf(...)");
                    } else if (bytes.length > 32) {
                        bytes = Arrays.copyOf(bytes, 32);
                        Intrinsics.checkNotNullExpressionValue(bytes, "copyOf(...)");
                    }
                } else {
                    bytes = Arrays.copyOf(bytes, 24);
                    Intrinsics.checkNotNullExpressionValue(bytes, "copyOf(...)");
                }
            }
            SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, Constants.ALGTHM_TYPE_AES);
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(2, secretKeySpec);
            byte[] bArrDoFinal = cipher.doFinal(Base64.decode(str, 2));
            Intrinsics.checkNotNull(bArrDoFinal);
            return new String(bArrDoFinal, charset);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final boolean zDWsfFRp(Integer num, Long l10) {
        if (num == null) {
            return true;
        }
        try {
            return (num.intValue() == 0 || l10 == null || l10.longValue() % ((long) 100) >= ((long) num.intValue())) ? false : true;
        } catch (Exception unused) {
        }
    }
}
