package com.paytmbank.kych5.providers;

import S8.PGzD6265;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.imageupload.camera.CustomCKycCameraUI;
import com.paytmbank.imageupload.camera.CustomCameraUI;
import com.paytmbank.upgradeKyc.eventflux.OnBoardingCompletionStatus;
import com.paytmbank.upgradeKyc.helper.UpgradeKycHelper;
import com.paytmbank.upgradeKyc.helper.UpgradeKycListener;
import com.paytmbank.upgradeKyc.utils.DeeplinkManager;
import com.paytmbank.upgradeKyc.utils.KycSharedPrefs;
import com.paytmbank.upgradeKyc.utils.Utility;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.ui.PhoenixActivity;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005¨\u0006\u000e"}, d2 = {"Lcom/paytmbank/kych5/providers/KycNavigation;", "", "<init>", "()V", "isHandledByBank", "", "activity", "Landroid/app/Activity;", "target", "", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "clearBackStack", "finishThis", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KycNavigation {
    public static final KycNavigation INSTANCE = new KycNavigation();

    private KycNavigation() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:60:0x01a2 A[RETURN] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean isHandledByBank(Activity activity, String target, Bundle bundle, boolean clearBackStack, boolean finishThis) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        switch (target.hashCode()) {
            case -1674264285:
                if (target.equals("kycSelfiVerification")) {
                    PhoenixActivity phoenixActivity = (PhoenixActivity) activity;
                    phoenixActivity.fl0uGCpi(7130, "paytmNavigateTo");
                    Intent intent = new Intent(activity, (Class<?>) CustomCameraUI.class);
                    intent.putExtra("isBackCameraActive", bundle.getBoolean("isBackCameraActive", false));
                    phoenixActivity.startActivityForResult(intent, 7130);
                    return true;
                }
                return false;
            case -1349091256:
                if (target.equals("nativeMinKycFlow")) {
                    return true;
                }
                return false;
            case -1287267736:
                if (target.equals("minKycCallback")) {
                    String string = bundle.getString("callbackUrl", "");
                    String string2 = bundle.getString("status", "");
                    boolean z10 = bundle.getBoolean("isOnboarding", false);
                    Intrinsics.checkNotNull(string2);
                    if (OnBoardingCompletionStatus.valueOf(string2) == OnBoardingCompletionStatus.success) {
                        KycSharedPrefs.INSTANCE.setIsMinKYC(activity, true);
                    }
                    if (string != null && string.length() != 0) {
                        try {
                            String strDecode = URLDecoder.decode(string, "UTF-8");
                            UpgradeKycListener upgradeKycListener = UpgradeKycHelper.INSTANCE.getUpgradeKycListener();
                            Intrinsics.checkNotNull(strDecode);
                            upgradeKycListener.checkDeepLinking(activity, strDecode);
                        } catch (UnsupportedEncodingException unused) {
                            Intent intent2 = activity.getIntent();
                            intent2.putExtra("result", string2);
                            activity.setResult(-1, intent2);
                            Unit unit = Unit.INSTANCE;
                        }
                        break;
                    } else {
                        if (z10) {
                            try {
                                PGzD6265 pGzD6265 = PGzD6265.njNibPNp;
                                pGzD6265.eszJ2B0a();
                                pGzD6265.eLbhX59K(OnBoardingCompletionStatus.valueOf(string2));
                                pGzD6265.zDWsfFRp();
                            } catch (Exception e10) {
                                e10.getMessage();
                            }
                        } else {
                            Intent intent3 = activity.getIntent();
                            String lowerCase = string2.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            intent3.putExtra("min_kyc_status", Intrinsics.areEqual(lowerCase, "success"));
                            activity.setResult(-1, intent3);
                        }
                        break;
                    }
                    return true;
                }
                return false;
            case -1190851283:
                if (target.equals("ckycOnboarding")) {
                    PhoenixActivity phoenixActivity2 = (PhoenixActivity) activity;
                    phoenixActivity2.fl0uGCpi(7132, "paytmNavigateTo");
                    Intent intent4 = new Intent(activity, (Class<?>) CustomCKycCameraUI.class);
                    boolean z11 = bundle.getBoolean("isBackCameraActive", false);
                    String string3 = bundle.getString("selfieTitle", "");
                    String string4 = bundle.getString("selfieSubTitle", "");
                    String string5 = bundle.getString("selfieFooterTitle", "");
                    String string6 = bundle.getString("uploadType", "");
                    intent4.putExtra("isBackCameraActive", z11);
                    intent4.putExtra("selfieTitle", string3);
                    intent4.putExtra("selfieSubTitle", string4);
                    intent4.putExtra("selfieFooterTitle", string5);
                    intent4.putExtra("uploadType", string6);
                    phoenixActivity2.startActivityForResult(intent4, 7132);
                    return true;
                }
                return false;
            case -436378652:
                if (target.equals("sendDataToNative")) {
                    try {
                        Set<String> setKeySet = bundle.keySet();
                        Iterator<String> it2 = setKeySet != null ? setKeySet.iterator() : null;
                        if (it2 != null) {
                            JSONObject jSONObject = new JSONObject();
                            while (it2.hasNext()) {
                                String next = it2.next();
                                jSONObject.put(next, bundle.get(next));
                            }
                            UpgradeKycHelper.INSTANCE.getUpgradeKycListener().checkDeepLinking(activity, DeeplinkManager.deeplinkSchemaName() + "login?screen=updatePhone&selfiedata=" + jSONObject);
                            return true;
                        }
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 147704176:
                if (target.equals("kycNearByPointNavigation")) {
                    String string7 = bundle.getString("kyc_point_latitude", CJRNetworkConstants.LOCATION_DEFAULT_VALUE);
                    String string8 = bundle.getString("kyc_point_longitude", CJRNetworkConstants.LOCATION_DEFAULT_VALUE);
                    if (!Intrinsics.areEqual(string7, CJRNetworkConstants.LOCATION_DEFAULT_VALUE) && !Intrinsics.areEqual(string8, CJRNetworkConstants.LOCATION_DEFAULT_VALUE)) {
                        Utility.getSingletonInstance().openNavigationChooser(string7.toString(), string8.toString(), activity);
                        return true;
                    }
                }
                return false;
            default:
                return false;
        }
    }
}
