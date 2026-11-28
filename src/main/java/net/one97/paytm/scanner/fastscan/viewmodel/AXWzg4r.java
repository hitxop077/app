package net.one97.paytm.scanner.fastscan.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AfGFIA;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.scanner.activity.AJRScanWebView;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AXWzg4r {
    public final AfGFIA aXYSYCVY;
    public final ScanCoordinator eszJ2B0a;

    public AXWzg4r(ScanCoordinator coordinator, AfGFIA handledOnView) {
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        Intrinsics.checkNotNullParameter(handledOnView, "handledOnView");
        this.eszJ2B0a = coordinator;
        this.aXYSYCVY = handledOnView;
    }

    public static final Unit aNB31q(AXWzg4r aXWzg4r) {
        aXWzg4r.eszJ2B0a.resetScanner();
        return Unit.INSTANCE;
    }

    public static final void c1pvtY(AXWzg4r aXWzg4r, FragmentActivity fragmentActivity, boolean z10, Lc.RFQ3AA8 rfq3aa8, View view) {
        aXWzg4r.eTQUrp(fragmentActivity, false, z10);
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.uYRSwDm("denied");
        rfq3aa8.dismiss();
    }

    public static final void ceTXybVl(FragmentActivity fragmentActivity, String str, AXWzg4r aXWzg4r, boolean z10, Lc.RFQ3AA8 rfq3aa8, View view) {
        p454op.MY3jR.eszJ2B0a(fragmentActivity, str);
        aXWzg4r.eTQUrp(fragmentActivity, true, z10);
        rfq3aa8.dismiss();
    }

    public static final void d3penA(AXWzg4r aXWzg4r, FragmentActivity fragmentActivity, boolean z10, Lc.RFQ3AA8 rfq3aa8, View view) {
        aXWzg4r.eTQUrp(fragmentActivity, false, z10);
        rfq3aa8.dismiss();
    }

    public static final Unit eImdmIyv(AXWzg4r aXWzg4r) {
        aXWzg4r.eszJ2B0a.resetScanner();
        return Unit.INSTANCE;
    }

    public static final void egsKh(AXWzg4r aXWzg4r, String str, FragmentActivity fragmentActivity, boolean z10, Lc.RFQ3AA8 rfq3aa8, View view) {
        aXWzg4r.eszJ2B0a.onDeepLinkReceived(str, fragmentActivity);
        aXWzg4r.eTQUrp(fragmentActivity, true, z10);
        rfq3aa8.dismiss();
    }

    public static final Unit f4bPf(AXWzg4r aXWzg4r) {
        aXWzg4r.eszJ2B0a.resetScanner();
        return Unit.INSTANCE;
    }

    public static final Unit fIz14cTt(AXWzg4r aXWzg4r) {
        aXWzg4r.eszJ2B0a.resetAndCleanupOldScannerData();
        return Unit.INSTANCE;
    }

    public static final Unit fk0tr(AXWzg4r aXWzg4r) {
        aXWzg4r.eszJ2B0a.resetAndCleanupOldScannerData();
        return Unit.INSTANCE;
    }

    public static final Unit gA0EO(AXWzg4r aXWzg4r) {
        aXWzg4r.eszJ2B0a.resetScanner();
        return Unit.INSTANCE;
    }

    public static final Unit hOK23P5(AXWzg4r aXWzg4r) {
        aXWzg4r.eszJ2B0a.resetAndCleanupOldScannerData();
        return Unit.INSTANCE;
    }

    public static final void jdF33N(Lc.RFQ3AA8 rfq3aa8, View view) {
        rfq3aa8.dismiss();
    }

    public static final void m7KrVcu(Lc.RFQ3AA8 rfq3aa8, View view) {
        rfq3aa8.dismiss();
    }

    public static final Unit mK94T(AXWzg4r aXWzg4r) {
        aXWzg4r.eszJ2B0a.resetAndCleanupOldScannerData();
        return Unit.INSTANCE;
    }

    public static final Unit myMyVU(AXWzg4r aXWzg4r) {
        aXWzg4r.eszJ2B0a.resetAndCleanupOldScannerData();
        return Unit.INSTANCE;
    }

    public static final Unit rrOpSI(AXWzg4r aXWzg4r) {
        aXWzg4r.eszJ2B0a.resetScanner();
        return Unit.INSTANCE;
    }

    public static final void sMxPLer(Lc.RFQ3AA8 rfq3aa8, AXWzg4r aXWzg4r, FragmentActivity fragmentActivity, String str, boolean z10, View view) {
        if (rfq3aa8.getIsCheckboxChecked()) {
            aXWzg4r.eszJ2B0a.setOneTimePopupdialogueCheck(fragmentActivity, true);
        }
        aXWzg4r.eszJ2B0a.onDeepLinkReceived(str, fragmentActivity);
        aXWzg4r.eTQUrp(fragmentActivity, true, z10);
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.uYRSwDm("allowed");
        rfq3aa8.dismiss();
    }

    public static final void ydGaB1bU(Lc.RFQ3AA8 rfq3aa8, View view) {
        rfq3aa8.dismiss();
    }

    public final void bsO5Vo(final String deeplinkMessage, final FragmentActivity fragmentActivity, final boolean z10) {
        Intrinsics.checkNotNullParameter(deeplinkMessage, "deeplinkMessage");
        if (fragmentActivity == null || fragmentActivity.isFinishing()) {
            return;
        }
        final Lc.RFQ3AA8 rfq3aa8 = new Lc.RFQ3AA8();
        rfq3aa8.kizXFy("");
        rfq3aa8.mEx3H();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = fragmentActivity.getString(R.string.on_time_confirmation);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{deeplinkMessage}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        rfq3aa8.oBgel(str);
        rfq3aa8.setCancelable(true);
        String string2 = fragmentActivity.getString(R.string.on_time_confirmation_checkbox);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        rfq3aa8.oXxpXY(string2);
        String string3 = fragmentActivity.getResources().getString(R.string.on_time_confirmation_button);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        rfq3aa8.ncaY0ovd(string3, new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AXWzg4r.sMxPLer(rfq3aa8, this, fragmentActivity, deeplinkMessage, z10, view);
            }
        });
        String string4 = fragmentActivity.getResources().getString(R.string.on_time_confirmation_cancel);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        rfq3aa8.tGEOvI2(string4, new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AXWzg4r.c1pvtY(this.njNibPNp, fragmentActivity, z10, rfq3aa8, view);
            }
        });
        rfq3aa8.zQo6G(new Function0() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.eImdmIyv(this.njNibPNp);
            }
        });
        p454op.AAnYcst.zPJpxWz(rfq3aa8, new Function0() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.mK94T(this.njNibPNp);
            }
        });
        rfq3aa8.show(fragmentActivity.getSupportFragmentManager(), "onTimeConfirmationPopup");
    }

    public final void eTQUrp(FragmentActivity fragmentActivity, boolean z10, boolean z11) {
        try {
            HashMap map = new HashMap();
            if (z11) {
                map.put(Ac.RFQ3AA8.GTM_KEY_SCAN_SOURCE, Ac.RFQ3AA8.GTM_VALUE_SCAN_SOURCE_SCAN);
            } else {
                map.put(Ac.RFQ3AA8.GTM_KEY_SCAN_SOURCE, Ac.RFQ3AA8.GTM_VALUE_SCAN_SOURCE_PAY);
            }
            if (z10) {
                map.put(Ac.RFQ3AA8.GTM_KEY_SCAN_POPUP_ACTION, "copy");
            } else {
                map.put(Ac.RFQ3AA8.GTM_KEY_SCAN_POPUP_ACTION, p497q7.SFMiYa.CLOSE_ACTION);
            }
            map.put(Ac.RFQ3AA8.GTM_KEY_SCAN_QR_TYPE, "text");
            Ec.MY3jR.eszJ2B0a().sendCustomGTMEvent(fragmentActivity, Ac.RFQ3AA8.GTM_EVENT_SCAN_QR_POPUP_ACTION, map);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.toString();
            }
        }
    }

    public final void n84TFkA9(String deeplink, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        if (fragmentActivity == null || fragmentActivity.isFinishing()) {
            return;
        }
        if (!p454op.MY3jR.bsO5Vo(deeplink) && p497q7.Lx1jI.yFlnvGrD(deeplink)) {
            if (!StringsKt.contains$default((CharSequence) deeplink, (CharSequence) "p-y.tm", false, 2, (Object) null) || p454op.MY3jR.rJCQt16(deeplink)) {
                try {
                    fragmentActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(deeplink).normalizeScheme()));
                    fragmentActivity.finish();
                } catch (Exception unused) {
                }
            } else {
                Intent intent = new Intent(fragmentActivity, (Class<?>) AJRScanWebView.class);
                intent.putExtra("KEY_IS_SHARE_VISIBLE", true);
                intent.putExtra("url", deeplink);
                fragmentActivity.startActivity(intent);
                fragmentActivity.finish();
            }
        }
        rtsRj(deeplink, fragmentActivity);
    }

    public final void nyeBEo(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.scanner.utils.AXWzg4r.MY3jR mY3jR = net.one97.paytm.scanner.utils.AXWzg4r.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.aXYSYCVY(applicationContext).eImdmIyv(p497q7.SFMiYa.ONE_TIME_DIALOGUE_CHECKED_FOR_EXTERNALQR, z10, true);
    }

    public final boolean oyaOvpOs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.scanner.utils.AXWzg4r.MY3jR mY3jR = net.one97.paytm.scanner.utils.AXWzg4r.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext).qLLw0g(p497q7.SFMiYa.ONE_TIME_DIALOGUE_CHECKED_FOR_EXTERNALQR, false, true);
    }

    public final void rtsRj(String deeplink, Activity activity) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        if (activity != null) {
            try {
                if (activity.isFinishing()) {
                    return;
                }
                if (!p497q7.Lx1jI.mpAwBV(deeplink, activity)) {
                    String strBx8pGa = p497q7.Lx1jI.bx8pGa(deeplink, activity);
                    if (StringsKt.equals(strBx8pGa, deeplink, true)) {
                        String strOsx7Pl0E = p454op.MY3jR.osx7Pl0E(activity, deeplink);
                        if (TextUtils.isEmpty(strOsx7Pl0E)) {
                            activity.startActivity(p454op.MY3jR.rjljd6i(deeplink));
                            return;
                        }
                        activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + strOsx7Pl0E)));
                        return;
                    }
                    deeplink = strBx8pGa;
                }
                CJRHomePageItem deeplinkDataItem = p454op.AAnYcst.zDWsfFRp().getDeeplinkDataItem(activity, deeplink);
                if (deeplinkDataItem == null) {
                    this.aXYSYCVY.postValue(new Pair(1, deeplink));
                    return;
                }
                if (StringsKt.equals("external", deeplinkDataItem.getURLType(), true)) {
                    p454op.AAnYcst.zDWsfFRp().sendDeeplinkOpen("", deeplinkDataItem, activity);
                    activity.startActivity(p454op.MY3jR.rjljd6i(TextUtils.isEmpty(deeplinkDataItem.getURL()) ? deeplink : deeplinkDataItem.getURL()));
                } else {
                    if (p454op.AAnYcst.zDWsfFRp().handleDeepLink(activity, deeplink, new Bundle())) {
                        return;
                    }
                    this.aXYSYCVY.postValue(new Pair(1, deeplink));
                }
            } catch (Exception e10) {
                e10.toString();
                this.aXYSYCVY.postValue(new Pair(1, deeplink));
            }
        }
    }

    public final void sVizei(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            try {
                if (fragmentActivity.isFinishing()) {
                    return;
                }
                final Lc.RFQ3AA8 rfq3aa8 = new Lc.RFQ3AA8();
                String string = fragmentActivity.getResources().getString(R.string.no_connection);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                rfq3aa8.kizXFy(string);
                String string2 = fragmentActivity.getResources().getString(R.string.no_internet);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                rfq3aa8.oBgel(string2);
                String string3 = fragmentActivity.getResources().getString(R.string.f4045ok);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                rfq3aa8.ncaY0ovd(string3, new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.AAnYcst
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AXWzg4r.m7KrVcu(rfq3aa8, view);
                    }
                });
                rfq3aa8.zQo6G(new Function0() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.Lx1jI
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AXWzg4r.rrOpSI(this.njNibPNp);
                    }
                });
                rfq3aa8.setCancelable(true);
                p454op.AAnYcst.zPJpxWz(rfq3aa8, new Function0() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AXWzg4r.hOK23P5(this.njNibPNp);
                    }
                });
                rfq3aa8.show(fragmentActivity.getSupportFragmentManager(), "network_error_dialog");
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.toString();
                }
            }
        }
    }

    public final void sgXstV(String str, String message, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (fragmentActivity == null || fragmentActivity.isFinishing()) {
            return;
        }
        final Lc.RFQ3AA8 rfq3aa8 = new Lc.RFQ3AA8();
        if (str != null) {
            rfq3aa8.kizXFy(str);
        }
        rfq3aa8.oBgel(message);
        rfq3aa8.setCancelable(true);
        String string = fragmentActivity.getResources().getString(R.string.f4045ok);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        rfq3aa8.ncaY0ovd(string, new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AXWzg4r.ydGaB1bU(rfq3aa8, view);
            }
        });
        rfq3aa8.zQo6G(new Function0() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.aNB31q(this.njNibPNp);
            }
        });
        if (!fragmentActivity.isFinishing()) {
            p454op.AAnYcst.zPJpxWz(rfq3aa8, new Function0() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.U080F
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AXWzg4r.fIz14cTt(this.njNibPNp);
                }
            });
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            if (supportFragmentManager != null) {
                rfq3aa8.show(supportFragmentManager, "errorDialog");
            }
        }
    }

    public final void wtGiK9b(FragmentActivity fragmentActivity, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (fragmentActivity == null || fragmentActivity.isFinishing()) {
            return;
        }
        final Lc.RFQ3AA8 rfq3aa8 = new Lc.RFQ3AA8();
        rfq3aa8.kizXFy(title);
        rfq3aa8.setCancelable(true);
        String string = fragmentActivity.getResources().getString(R.string.f4045ok);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        rfq3aa8.ncaY0ovd(string, new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.VI3TfJlk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AXWzg4r.jdF33N(rfq3aa8, view);
            }
        });
        rfq3aa8.zQo6G(new Function0() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.Gyx10a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.gA0EO(this.njNibPNp);
            }
        });
        if (fragmentActivity.isFinishing()) {
            return;
        }
        p454op.AAnYcst.zPJpxWz(rfq3aa8, new Function0() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.fk0tr(this.njNibPNp);
            }
        });
        rfq3aa8.show(fragmentActivity.getSupportFragmentManager(), "bharatQrAlert");
    }

    public final void z3luKc(final String result, final FragmentActivity activity, final boolean z10) {
        String str;
        boolean z11;
        final Lc.RFQ3AA8 rfq3aa8;
        String str2;
        final boolean z12;
        final FragmentActivity fragmentActivity;
        final AXWzg4r aXWzg4r;
        String strReplaceFirst;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            return;
        }
        if (Ec.MY3jR.eszJ2B0a().canMiniAppHandleThisURL(activity, result)) {
            Ec.MY3jR.eszJ2B0a().passURLToMiniApp(activity, result);
            return;
        }
        String[] strArr = (String[]) StringsKt.split$default((CharSequence) result, new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length == 1) {
            if (p497q7.Lx1jI.yFlnvGrD(result)) {
                if (p454op.MY3jR.eTQUrp(result)) {
                    this.eszJ2B0a.onDeepLinkReceived(result, activity);
                    return;
                } else if (this.eszJ2B0a.getOneTimePopupdialogueCheck(activity)) {
                    this.eszJ2B0a.onDeepLinkReceived(result, activity);
                    return;
                } else {
                    bsO5Vo(result, activity, z10);
                    return;
                }
            }
            if (p497q7.Lx1jI.qLLw0g(result)) {
                if (StringsKt.contains$default((CharSequence) result, (CharSequence) "http://", false, 2, (Object) null)) {
                    strReplaceFirst = new Regex(".*(?=http://)").replaceFirst(result, "");
                } else if (StringsKt.contains$default((CharSequence) result, (CharSequence) "https://", false, 2, (Object) null)) {
                    strReplaceFirst = new Regex(".*(?=https://)").replaceFirst(result, "");
                } else {
                    strReplaceFirst = "http://" + result;
                }
                if (this.eszJ2B0a.getOneTimePopupdialogueCheck(activity)) {
                    this.eszJ2B0a.onDeepLinkReceived(strReplaceFirst, activity);
                    return;
                } else {
                    bsO5Vo(strReplaceFirst, activity, z10);
                    return;
                }
            }
        }
        int length = strArr.length;
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                String str3 = strArr[i10];
                if (p497q7.Lx1jI.yFlnvGrD(str3)) {
                    str = str3;
                } else {
                    if (p497q7.Lx1jI.qLLw0g(str3)) {
                        str = str3;
                        z11 = true;
                        break;
                    }
                    i10++;
                }
            } else {
                str = null;
            }
            z11 = false;
            break;
        }
        Lc.RFQ3AA8 rfq3aa9 = new Lc.RFQ3AA8();
        rfq3aa9.kizXFy("");
        if (str != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
            String strSubstring = result.substring(0, StringsKt.indexOf$default((CharSequence) result, str, 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            spannableStringBuilder.append((CharSequence) strSubstring);
            spannableStringBuilder.append((CharSequence) str);
            String strSubstring2 = result.substring(StringsKt.indexOf$default((CharSequence) result, str, 0, false, 6, (Object) null) + str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            spannableStringBuilder.append((CharSequence) strSubstring2);
            rfq3aa8 = rfq3aa9;
            str2 = "getString(...)";
            spannableStringBuilder.setSpan(new ForegroundColorSpan(Yc.XbU7b.eszJ2B0a.aXYSYCVY(activity, R.attr.textPrimaryStrong, "")), StringsKt.indexOf$default((CharSequence) spannableStringBuilder, str, 0, false, 6, (Object) null), StringsKt.indexOf$default((CharSequence) spannableStringBuilder, str, 0, false, 6, (Object) null) + str.length(), 18);
            rfq3aa8.oBgel(spannableStringBuilder);
            if (z11) {
                str = "http://" + str;
            }
            final String str4 = str;
            rfq3aa8.setCancelable(true);
            String string = activity.getResources().getString(R.string.go_to);
            Intrinsics.checkNotNullExpressionValue(string, str2);
            rfq3aa8.ncaY0ovd(string, new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.O5Z56VT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AXWzg4r.egsKh(this.njNibPNp, str4, activity, z10, rfq3aa8, view);
                }
            });
            aXWzg4r = this;
            fragmentActivity = activity;
            z12 = z10;
        } else {
            rfq3aa8 = rfq3aa9;
            str2 = "getString(...)";
            rfq3aa8.oBgel(result);
            rfq3aa8.setCancelable(true);
            String string2 = activity.getResources().getString(R.string.copy);
            Intrinsics.checkNotNullExpressionValue(string2, str2);
            z12 = z10;
            fragmentActivity = activity;
            aXWzg4r = this;
            rfq3aa8.ncaY0ovd(string2, new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AXWzg4r.ceTXybVl(activity, result, this, z12, rfq3aa8, view);
                }
            });
        }
        String string3 = fragmentActivity.getResources().getString(R.string.close);
        Intrinsics.checkNotNullExpressionValue(string3, str2);
        rfq3aa8.tGEOvI2(string3, new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AXWzg4r.d3penA(this.njNibPNp, fragmentActivity, z12, rfq3aa8, view);
            }
        });
        rfq3aa8.zQo6G(new Function0() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.f4bPf(this.njNibPNp);
            }
        });
        if (fragmentActivity.isFinishing() || rfq3aa8.isVisible()) {
            return;
        }
        try {
            p454op.AAnYcst.zPJpxWz(rfq3aa8, new Function0() { // from class: net.one97.paytm.scanner.fastscan.viewmodel.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AXWzg4r.myMyVU(this.njNibPNp);
                }
            });
            rfq3aa8.show(fragmentActivity.getSupportFragmentManager(), "CopyTextDialog");
        } catch (Exception unused) {
        }
    }
}
