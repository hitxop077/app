package com.paytmbank.paymentsBank;

import G8.BgOcqi;
import G8.C7hy1o;
import G8.FOuNY;
import G8.MNBnd;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements SFMiYa.MY3jR {
        public final /* synthetic */ String eszJ2B0a;

        public AAnYcst(String str) {
            this.eszJ2B0a = str;
        }

        @Override // com.paytmbank.paymentsBank.SFMiYa.MY3jR
        public void eszJ2B0a(String key, SFMiYa.AAnYcst aAnYcst) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (aAnYcst == null || this.eszJ2B0a == null) {
                return;
            }
            if (Intrinsics.areEqual(key, p497q7.SFMiYa.EXTRA_INTENT_USER_INFO)) {
                aAnYcst.onResult(this.eszJ2B0a);
            } else {
                aAnYcst.onResult("");
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SFMiYa.MY3jR {
        public final /* synthetic */ Context eszJ2B0a;

        public MY3jR(Context context) {
            this.eszJ2B0a = context;
        }

        /* JADX WARN: Code duplicated, block: B:119:0x01c0  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.paytmbank.paymentsBank.SFMiYa.MY3jR
        public void eszJ2B0a(String key, SFMiYa.AAnYcst aAnYcst) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (aAnYcst == null) {
                return;
            }
            boolean z10 = true;
            switch (key.hashCode()) {
                case -1940613496:
                    if (key.equals("networkType")) {
                        aAnYcst.onResult(p497q7.Lx1jI.nCkWf(this.eszJ2B0a));
                        return;
                    }
                    break;
                case -1459599807:
                    if (key.equals(p497q7.SFMiYa.KEY_SIGN_UP_LAST_NAME)) {
                        aAnYcst.onResult(p497q7.Lx1jI.pwNLHN6(this.eszJ2B0a));
                        return;
                    }
                    break;
                case -1400970552:
                    if (key.equals("buildType")) {
                        aAnYcst.onResult("release");
                        return;
                    }
                    break;
                case -1297826871:
                    if (key.equals("isOpenWifi")) {
                        if (FOuNY.bsO5Vo()) {
                            PBUtils pBUtils = PBUtils.INSTANCE;
                            if (!pBUtils.isOpenWifi(true) && !pBUtils.isOpenWifi(false)) {
                                z10 = false;
                            }
                        } else {
                            z10 = false;
                        }
                        aAnYcst.onResult(Boolean.valueOf(z10));
                        return;
                    }
                    break;
                case -1256036185:
                    if (key.equals("getProfileImageUrl")) {
                        aAnYcst.onResult(p497q7.Lx1jI.k3b39g5(this.eszJ2B0a));
                        return;
                    }
                    break;
                case -1133543344:
                    if (key.equals("deviceLocale")) {
                        aAnYcst.onResult(p497q7.Lx1jI.xAepMXB());
                        return;
                    }
                    break;
                case -1068855134:
                    if (key.equals("mobile")) {
                        aAnYcst.onResult(p497q7.Lx1jI.jQ1un5PA(this.eszJ2B0a));
                        return;
                    }
                    break;
                case -884431007:
                    if (key.equals(ScanNPayPaymentsConstants.BANK_SCOPE_TOKEN)) {
                        aAnYcst.onResult(W7Cnq5.eszJ2B0a.eszJ2B0a(this.eszJ2B0a));
                        return;
                    }
                    break;
                case -836030906:
                    if (key.equals("userId")) {
                        aAnYcst.onResult(p497q7.Lx1jI.mdZSo(this.eszJ2B0a));
                        return;
                    }
                    break;
                case -662089212:
                    if (key.equals("appVersionCode")) {
                        aAnYcst.onResult(1);
                        return;
                    }
                    break;
                case -661774686:
                    if (key.equals("appVersionName")) {
                        aAnYcst.onResult(p497q7.Lx1jI.aNB31q(this.eszJ2B0a));
                        return;
                    }
                    break;
                case -240386554:
                    if (key.equals("launchToken")) {
                        aAnYcst.onResult(W7Cnq5.eszJ2B0a.eLbhX59K(this.eszJ2B0a));
                        return;
                    }
                    break;
                case 3208616:
                    if (key.equals("host")) {
                        aAnYcst.onResult(PaymentsBankHelper.getImplListener().getHostAppName());
                        return;
                    }
                    break;
                case 96619420:
                    if (key.equals("email")) {
                        aAnYcst.onResult(p497q7.Lx1jI.ajI4U(this.eszJ2B0a));
                        return;
                    }
                    break;
                case 132835675:
                    if (key.equals(p497q7.SFMiYa.KEY_SIGN_UP_FIRST_NAME)) {
                        aAnYcst.onResult(p497q7.Lx1jI.ax4dV(this.eszJ2B0a));
                        return;
                    }
                    break;
                case 780988929:
                    if (key.equals(PayUtility.DEVICE_NAME)) {
                        aAnYcst.onResult(Build.MODEL);
                        return;
                    }
                    break;
                case 787104109:
                    if (key.equals("isThirdPartyKeyboardUsed")) {
                        aAnYcst.onResult(Boolean.valueOf(PaymentsBankHelper.getImplListener().getBooleanFromGTM("isBankAndroidKeyBoardCheckEnabled", false) && BgOcqi.eszJ2B0a.osx7Pl0E(this.eszJ2B0a, false)));
                        return;
                    }
                    break;
                case 802258218:
                    if (key.equals(SDKConstants.KEY_SSO_TOKEN)) {
                        aAnYcst.onResult(p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a));
                        return;
                    }
                    break;
                case 866168583:
                    if (key.equals(CJRConstants.PASS_ACCT_TYPE)) {
                        aAnYcst.onResult(BankSharedPrefs.INSTANCE.getBankTypeOnly(this.eszJ2B0a));
                        return;
                    }
                    break;
                case 1109191185:
                    if (key.equals("deviceId")) {
                        aAnYcst.onResult(p497q7.LNd998w.rrOpSI(this.eszJ2B0a.getApplicationContext()));
                        return;
                    }
                    break;
                case 1812004436:
                    if (key.equals("osVersion")) {
                        aAnYcst.onResult(Integer.valueOf(p497q7.Lx1jI.wzitIAJ8()));
                        return;
                    }
                    break;
                case 1874684019:
                    if (key.equals(PayUtility.PLATFORM)) {
                        aAnYcst.onResult(SDKConstants.OS_TYPE);
                        return;
                    }
                    break;
                case 1998308679:
                    if (key.equals("deviceManufacturer")) {
                        aAnYcst.onResult(Build.MANUFACTURER);
                        return;
                    }
                    break;
            }
            aAnYcst.onResult("");
        }
    }

    public static /* synthetic */ void oZ7qYn(HicDZW hicDZW, Context context, Bundle bundle, String str, String str2, Boolean bool, boolean z10, String str3, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        if ((i10 & 16) != 0) {
            bool = Boolean.TRUE;
        }
        if ((i10 & 32) != 0) {
            z10 = false;
        }
        if ((i10 & 64) != 0) {
            str3 = null;
        }
        hicDZW.osx7Pl0E(context, bundle, str, str2, bool, z10, str3);
    }

    public final String aXYSYCVY(Uri.Builder uriBuilder, String str, String keyNotToBeAdded) {
        Intrinsics.checkNotNullParameter(uriBuilder, "uriBuilder");
        Intrinsics.checkNotNullParameter(keyNotToBeAdded, "keyNotToBeAdded");
        if (str == null) {
            return uriBuilder.build().toString();
        }
        Uri uri = Uri.parse(str);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null) {
            for (String str2 : queryParameterNames) {
                if (!StringsKt.equals(str2, keyNotToBeAdded, true)) {
                    uriBuilder.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
            }
        }
        return uriBuilder.build().toString();
    }

    public final void dUI84(Context context, String str) {
        SFMiYa.eszJ2B0a.aXYSYCVY(str, new MY3jR(context));
    }

    public final void eLbhX59K(Context ctx, Bundle bundle) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        oZ7qYn(this, ctx, bundle, FOuNY.ivfTYNl(), null, null, false, null, 120, null);
    }

    public final String eszJ2B0a() {
        return "c6afc1a63f4644376e516db2ed73f2acb82315b6";
    }

    public final void ivfTYNl(Context ctx, Bundle bundle, String str, String str2) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (str == null || str2 == null || str2.length() == 0) {
            return;
        }
        oZ7qYn(this, ctx, bundle, Uri.parse(str2).buildUpon().build().toString(), null, null, true, str, 24, null);
    }

    public final void mTWLV(Context ctx, Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C7hy1o.eszJ2B0a = false;
        bundle.putBoolean("ACTIVITY_FORWARD_RESULT", true);
        oZ7qYn(this, ctx, bundle, str, null, null, false, null, 120, null);
    }

    public final void osx7Pl0E(Context ctx, Bundle bundle, String str, String str2, Boolean bool, boolean z10, String str3) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!z10 || str3 == null) {
            dUI84(ctx, "bank");
        } else {
            rjljd6i(str3);
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str4 : bundle.keySet()) {
            Intrinsics.checkNotNull(bool);
            if (!bool.booleanValue()) {
                break;
            }
            builderBuildUpon.appendQueryParameter(str4, bundle.getString(str4));
        }
        if (str2 != null && str2.length() != 0) {
            builderBuildUpon.appendPath(str2);
        }
        bundle.putBoolean("paytmShowTitleBar", false);
        bundle.putBoolean("showProgress", false);
        bundle.putString("paytmChangeStatusBarColor", FOuNY.uTIfLNK0());
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!z10 || str3 == null) {
            MNBnd.eszJ2B0a.eszJ2B0a(ctx, "bank", "c6afc1a63f4644376e516db2ed73f2acb82315b6", string, bundle, "", false);
        } else {
            MNBnd.eszJ2B0a.aXYSYCVY("avenue", "98de674a0c92424a82658fd1fc7ca12b", string, bundle, "", false);
        }
    }

    public final void q1ORKN(Context ctx, Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C7hy1o.eszJ2B0a = true;
        oZ7qYn(this, ctx, bundle, str, null, Boolean.FALSE, false, null, 104, null);
    }

    public final boolean qLLw0g() {
        return true;
    }

    public final boolean rJCQt16() {
        return FOuNY.mK94T();
    }

    public final void rjljd6i(String str) {
        SFMiYa.eszJ2B0a.aXYSYCVY("avenue", new AAnYcst(str));
    }

    public final boolean uTIfLNK0() {
        return true;
    }

    public final void uYRSwDm(Context ctx, Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C7hy1o.eszJ2B0a = false;
        oZ7qYn(this, ctx, bundle, str, null, Boolean.FALSE, false, null, 104, null);
    }

    public final boolean yxejkub() {
        return true;
    }

    public final void zDWsfFRp(Context ctx, Bundle bundle, String path) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(path, "path");
        oZ7qYn(this, ctx, bundle, FOuNY.osx7Pl0E(), path, null, false, null, 112, null);
    }

    public final void zPJpxWz(Context ctx, Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String strDUI84 = FOuNY.dUI84();
        if (str != null && str.length() != 0) {
            Intrinsics.checkNotNull(strDUI84);
            strDUI84 = strDUI84 + (StringsKt.contains$default((CharSequence) strDUI84, (CharSequence) "?", false, 2, (Object) null) ? "&flowType=" : "?flowType=") + str;
        }
        oZ7qYn(this, ctx, bundle, strDUI84, null, null, false, null, 120, null);
    }
}
