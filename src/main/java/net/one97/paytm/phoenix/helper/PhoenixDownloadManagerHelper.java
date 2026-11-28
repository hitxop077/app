package net.one97.paytm.phoenix.helper;

import Fi.AAnYcst;
import Fi.JQAVH;
import Pi.MY3jR;
import Si.Lx1jI;
import Yi.O5Z56VT6;
import android.app.Activity;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import hby71.NwCF.cGjUweLtXwkulA;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.RFQ3AA8;
import net.one97.paytm.phoenix.data.AlertDialogDetails;
import net.one97.paytm.phoenix.data.DomainControlErrorData;
import net.one97.paytm.phoenix.helper.PhoenixDownloadManagerHelper;
import net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider;
import net.one97.paytm.phoenix.util.IMpOqqn;
import net.one97.paytm.phoenix.util.O0DWnU;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PhoenixDownloadManagerHelper {
    public final FragmentActivity aXYSYCVY;
    public BroadcastReceiver dUI84;
    public final String eLbhX59K;
    public final MY3jR eszJ2B0a;
    public final Lazy ivfTYNl;
    public H5Event osx7Pl0E;
    public final String zDWsfFRp;

    public PhoenixDownloadManagerHelper(MY3jR archServiceProviderImpl) {
        Intrinsics.checkNotNullParameter(archServiceProviderImpl, "archServiceProviderImpl");
        this.eszJ2B0a = archServiceProviderImpl;
        this.aXYSYCVY = archServiceProviderImpl.q1ORKN().getContainerActivity();
        this.eLbhX59K = "PhoenixDownloadManagerHelper";
        this.zDWsfFRp = "No app found to open this file";
        this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: Si.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixDownloadManagerHelper.rtsRj(this.njNibPNp);
            }
        });
        this.dUI84 = new BroadcastReceiver() { // from class: net.one97.paytm.phoenix.helper.PhoenixDownloadManagerHelper$downloadReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) throws Throwable {
                Intrinsics.checkNotNullParameter(intent, "intent");
                YcaGN.eszJ2B0a.eszJ2B0a(this.eszJ2B0a.rjljd6i(), "download result received");
                this.eszJ2B0a.zPJpxWz(context, intent);
                this.eszJ2B0a.myMyVU();
            }
        };
    }

    public static /* synthetic */ void c1pvtY(PhoenixDownloadManagerHelper phoenixDownloadManagerHelper, String str, String str2, int i10, Object obj) throws JSONException {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        phoenixDownloadManagerHelper.sMxPLer(str, str2);
    }

    public static /* synthetic */ void ceTXybVl(PhoenixDownloadManagerHelper phoenixDownloadManagerHelper, String str, String str2, String str3, H5Event h5Event, int i10, Object obj) throws JSONException {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        if ((i10 & 8) != 0) {
            h5Event = null;
        }
        phoenixDownloadManagerHelper.egsKh(str, str2, str3, h5Event);
    }

    public static final void q1ORKN(PhoenixDownloadManagerHelper phoenixDownloadManagerHelper) {
        phoenixDownloadManagerHelper.eszJ2B0a.dUI84().egsKh();
    }

    public static final O5Z56VT6.MY3jR rtsRj(PhoenixDownloadManagerHelper phoenixDownloadManagerHelper) {
        return phoenixDownloadManagerHelper.eszJ2B0a.dUI84().q1ORKN();
    }

    public static /* synthetic */ void wtGiK9b(PhoenixDownloadManagerHelper phoenixDownloadManagerHelper, boolean z10, String str, int i10, Object obj) throws JSONException {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        phoenixDownloadManagerHelper.nyeBEo(z10, str);
    }

    public final void bsO5Vo(JSONObject jSONObject) {
        H5Event h5EventAXYSYCVY = Lx1jI.eszJ2B0a.aXYSYCVY();
        if (h5EventAXYSYCVY != null) {
            this.eszJ2B0a.aXYSYCVY().zDWsfFRp(h5EventAXYSYCVY, jSONObject);
        }
    }

    public final void d3penA(String str, String str2, String str3) throws JSONException {
        String strCeTXybVl;
        String strGuessFileName;
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        if (!phoenixCommonUtils.gbFHS2(this.aXYSYCVY)) {
            this.eszJ2B0a.oZ7qYn().qLLw0g().eszJ2B0a(Boolean.FALSE);
            if (Intrinsics.areEqual(zDWsfFRp(), "android.intent.action.SEND")) {
                qLLw0g();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, AAnYcst.UNKNOWN_ERROR.ordinal());
                jSONObject.put("message", "No internet, cannot download the file!");
                bsO5Vo(jSONObject);
            }
            c1pvtY(this, "No internet, cannot download the file!", null, 2, null);
            this.eszJ2B0a.dUI84().z3luKc(new AlertDialogDetails(null, "We can not detect any internet connectivity. Please check your internet connection and try again.", null, null, false, false, null, false, null, null, SFMiYa.ADD_PEOPLE_REQUEST, null));
            return;
        }
        try {
            Uri uri = Uri.parse(str);
            if (TextUtils.isEmpty(str3)) {
                Intrinsics.checkNotNull(uri);
                strCeTXybVl = phoenixCommonUtils.ceTXybVl(uri);
            } else {
                strCeTXybVl = str3;
            }
            Si.SFMiYa sFMiYa = Si.SFMiYa.eszJ2B0a;
            String strIvfTYNl = sFMiYa.ivfTYNl();
            if (strIvfTYNl == null) {
                strIvfTYNl = Lx1jI.eszJ2B0a.eLbhX59K();
            }
            if (TextUtils.isEmpty(strIvfTYNl)) {
                strGuessFileName = URLUtil.guessFileName(str, null, strCeTXybVl);
            } else {
                strGuessFileName = strIvfTYNl + "." + str2;
            }
            if (Intrinsics.areEqual(zDWsfFRp(), "android.intent.action.SEND") && TextUtils.isEmpty(strCeTXybVl)) {
                strCeTXybVl = (String) IMpOqqn.eszJ2B0a.eszJ2B0a().get("." + str2);
            }
            if (sFMiYa.oZ7qYn()) {
                mTWLV("startDownloadingFile", "resolvedFileName=" + strGuessFileName + " mimeType=" + strCeTXybVl + " waActive=" + uYRSwDm() + " action=" + zDWsfFRp());
            }
            DownloadManager.Request request = new DownloadManager.Request(uri);
            request.setAllowedNetworkTypes(3);
            request.setTitle(strGuessFileName);
            if (strCeTXybVl == null || !StringsKt.contains((CharSequence) strCeTXybVl, (CharSequence) "octet-stream", true)) {
                request.setMimeType(strCeTXybVl);
            } else {
                YcaGN ycaGN = YcaGN.eszJ2B0a;
                String str4 = this.eLbhX59K;
                Intrinsics.checkNotNull(uri);
                ycaGN.eszJ2B0a(str4, "startDownloadingFile octet stream mimetype: " + phoenixCommonUtils.ceTXybVl(uri));
                request.setMimeType(phoenixCommonUtils.ceTXybVl(uri));
            }
            request.setDescription("Downloading...");
            request.setNotificationVisibility(1);
            request.setDestinationInExternalFilesDir(this.aXYSYCVY, Environment.DIRECTORY_DOWNLOADS, strGuessFileName);
            FragmentActivity fragmentActivity = this.aXYSYCVY;
            DownloadManager downloadManager = (DownloadManager) (fragmentActivity != null ? fragmentActivity.getSystemService(Item.CTA_URL_TYPE_DOWNLOAD) : null);
            Long lValueOf = downloadManager != null ? Long.valueOf(downloadManager.enqueue(request)) : null;
            YcaGN.eszJ2B0a.eszJ2B0a(this.eLbhX59K, "startDownloadingFile ID: " + lValueOf);
            if (sFMiYa.oZ7qYn()) {
                mTWLV("startDownloadingFile", "downloadId=" + lValueOf + " destination=" + strGuessFileName);
            }
        } catch (Exception e10) {
            this.eszJ2B0a.oZ7qYn().qLLw0g().eszJ2B0a(Boolean.FALSE);
            if (Intrinsics.areEqual(zDWsfFRp(), "android.intent.action.SEND")) {
                qLLw0g();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(AddMoneyConstants.THIRD_PARTY_ERROR, AAnYcst.UNKNOWN_ERROR.ordinal());
                jSONObject2.put("message", "something went wrong!");
                jSONObject2.put("exception", e10.getMessage());
                bsO5Vo(jSONObject2);
                HashMap mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(PhoenixCommonUtils.eszJ2B0a, "paytmShareFile Exception", oZ7qYn().wtGiK9b(), oZ7qYn().nyeBEo(), oZ7qYn().fk0tr(), oZ7qYn().kOOHmYh(), null, oZ7qYn().aNB31q(), 32, null);
                mapUTIfLNK0.put("errorMessage", e10.getClass().getSimpleName());
                mapUTIfLNK0.put("customMessage", e10.getMessage());
                O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK0);
            }
            sMxPLer("something went wrong!", e10.getMessage());
            YcaGN.eszJ2B0a.eszJ2B0a(this.eLbhX59K, "exception: " + e10.getMessage());
        }
    }

    public final Uri dUI84(String str, String str2) throws UnsupportedEncodingException {
        Uri uri = Uri.parse("https://api.whatsapp.com/send?phone=" + str + "&text=" + URLEncoder.encode(str2, "UTF-8"));
        mTWLV("buildWhatsAppSendUri", "phone=" + str + " uri=" + uri);
        Intrinsics.checkNotNull(uri);
        return uri;
    }

    public final void eImdmIyv() {
        H5Event h5Event = this.osx7Pl0E;
        if (h5Event == null) {
            return;
        }
        this.osx7Pl0E = null;
        this.eszJ2B0a.aXYSYCVY().eszJ2B0a(h5Event, "data", new JSONObject().put("success", true));
    }

    public final void eTQUrp(String str) throws JSONException {
        mTWLV("sendWhatsAppShareError", "message=" + str);
        H5Event h5EventZDWsfFRp = Si.SFMiYa.eszJ2B0a.zDWsfFRp();
        if (h5EventZDWsfFRp == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", false);
        jSONObject.put("message", str);
        this.eszJ2B0a.aXYSYCVY().eszJ2B0a(h5EventZDWsfFRp, "data", jSONObject);
    }

    public final void egsKh(String str, String fileExt, String mimetype, H5Event h5Event) throws JSONException {
        Intrinsics.checkNotNullParameter(fileExt, "fileExt");
        Intrinsics.checkNotNullParameter(mimetype, "mimetype");
        this.osx7Pl0E = h5Event;
        Si.SFMiYa sFMiYa = Si.SFMiYa.eszJ2B0a;
        if (sFMiYa.oZ7qYn()) {
            mTWLV("startDownload", SFMiYa.DEEPLINK_URL_PREFIX + str + " ext=" + fileExt + " mime=" + mimetype + " actionType=" + sFMiYa.aXYSYCVY() + " fileName=" + sFMiYa.ivfTYNl());
        }
        oyaOvpOs();
        d3penA(str, fileExt, mimetype);
    }

    public final void f4bPf(Activity activity, String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.SEND");
        if (str2 == null) {
            str2 = SFMiYa.ACCEPT_VALUE;
        }
        intent.setType(str2);
        intent.putExtra("android.intent.extra.STREAM", uri);
        if (!StringsKt.isBlank(str3)) {
            intent.putExtra("android.intent.extra.TEXT", str3);
        }
        intent.setPackage(str);
        intent.addFlags(3);
        activity.startActivity(intent);
    }

    public final void fk0tr(Activity activity, String str, String str2, Uri uri, String str3) {
        if (str != null && !StringsKt.isBlank(str2)) {
            Intent intent = new Intent("android.intent.action.SENDTO", ivfTYNl(str));
            intent.putExtra("sms_body", str2);
            activity.startActivity(intent);
            return;
        }
        if (str != null) {
            activity.startActivity(new Intent("android.intent.action.SENDTO", ivfTYNl(str)));
            return;
        }
        if (!StringsKt.isBlank(str2)) {
            Intent intent2 = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:"));
            intent2.putExtra("sms_body", str2);
            activity.startActivity(intent2);
            return;
        }
        Intent intent3 = new Intent("android.intent.action.SEND");
        if (str3 == null) {
            str3 = SFMiYa.ACCEPT_VALUE;
        }
        intent3.setType(str3);
        intent3.putExtra("android.intent.extra.STREAM", uri);
        intent3.addFlags(1);
        activity.startActivity(intent3);
    }

    public final String gA0EO(Pair uri) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        qLLw0g();
        FragmentActivity fragmentActivity = this.aXYSYCVY;
        if (fragmentActivity == null) {
            mTWLV("shareFileOnWhatsAppOrSms", "abort no activity");
            return null;
        }
        try {
            Uri uri2 = (Uri) uri.component1();
            String str = (String) uri.component2();
            Si.SFMiYa sFMiYa = Si.SFMiYa.eszJ2B0a;
            String strDUI84 = sFMiYa.dUI84();
            if (strDUI84 == null) {
                strDUI84 = "";
            }
            String str2 = strDUI84;
            String strOsx7Pl0E = sFMiYa.osx7Pl0E();
            String strN84TFkA9 = n84TFkA9(fragmentActivity);
            mTWLV("shareFileOnWhatsAppOrSms", "uri=" + uri2 + " mime=" + str + " captionLength=" + str2.length() + " contact=" + strOsx7Pl0E + " waPackage=" + strN84TFkA9);
            if (strOsx7Pl0E != null && strN84TFkA9 != null) {
                Intent intentOsx7Pl0E = osx7Pl0E(uri2, str, str2, strOsx7Pl0E, strN84TFkA9);
                mTWLV("shareFileOnWhatsAppOrSms", "branch=contactFileShare jid=" + strOsx7Pl0E + "@s.whatsapp.net action=" + intentOsx7Pl0E.getAction() + " type=" + intentOsx7Pl0E.getType());
                fragmentActivity.startActivity(intentOsx7Pl0E);
                return null;
            }
            if (strN84TFkA9 != null) {
                mTWLV("shareFileOnWhatsAppOrSms", "branch=genericWhatsAppFile package=" + strN84TFkA9);
                f4bPf(fragmentActivity, strN84TFkA9, uri2, str, str2);
                return null;
            }
            mTWLV("shareFileOnWhatsAppOrSms", "branch=smsFileFallback contact=" + strOsx7Pl0E);
            sFMiYa.q1ORKN("WhatsApp not installed; opened SMS");
            fk0tr(fragmentActivity, strOsx7Pl0E, str2, uri2, str);
            return sFMiYa.eLbhX59K();
        } catch (Exception e10) {
            mTWLV("shareFileOnWhatsAppOrSms", "error=" + e10.getMessage());
            yxejkub(e10);
            eTQUrp("something went wrong!");
            return null;
        }
    }

    public final Uri ivfTYNl(String str) {
        Uri uri = Uri.parse("smsto:" + str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    public final boolean jAM6dcNA(Context context, Uri downloadUri, String mimeType) {
        Intrinsics.checkNotNullParameter(downloadUri, "downloadUri");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        qLLw0g();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setDataAndType(downloadUri, mimeType);
        intent.addFlags(1073741825);
        Intent intentCreateChooser = Intent.createChooser(intent, "Open file");
        Context context2 = this.aXYSYCVY;
        if (context2 == null) {
            if (context == null) {
                return false;
            }
            context2 = context;
        }
        if (!(context2 instanceof Activity)) {
            intentCreateChooser.addFlags(268435456);
        }
        try {
            context2.startActivity(intentCreateChooser);
            return true;
        } catch (ActivityNotFoundException unused) {
            this.eszJ2B0a.dUI84().z3luKc(new AlertDialogDetails(null, "You don't have any supported app to view this content.Please install any file viewer to open this file.", null, null, false, false, null, false, null, null, SFMiYa.ADD_PEOPLE_REQUEST, null));
            return false;
        }
    }

    public final void jdF33N(Pair uri) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        qLLw0g();
        try {
            Uri uri2 = (Uri) uri.component1();
            String str = (String) uri.component2();
            YcaGN.eszJ2B0a.eszJ2B0a(this.eLbhX59K + " shareFile", "uri  " + uri2 + " mimeType  " + str);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(str);
            intent.putExtra("android.intent.extra.STREAM", uri2);
            Lx1jI lx1jI = Lx1jI.eszJ2B0a;
            intent.putExtra("android.intent.extra.TITLE", lx1jI.osx7Pl0E());
            intent.putExtra("android.intent.extra.TEXT", lx1jI.ivfTYNl());
            intent.addFlags(3);
            FragmentActivity fragmentActivity = this.aXYSYCVY;
            if (fragmentActivity != null) {
                fragmentActivity.startActivity(Intent.createChooser(intent, "Select app to share file"));
            }
        } catch (Exception e10) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, AAnYcst.UNKNOWN_ERROR.ordinal());
            jSONObject.put("message", "something went wrong!");
            jSONObject.put("exception", e10.getMessage());
            bsO5Vo(jSONObject);
            HashMap mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(PhoenixCommonUtils.eszJ2B0a, "paytmShareFile Exception", oZ7qYn().wtGiK9b(), oZ7qYn().nyeBEo(), oZ7qYn().fk0tr(), oZ7qYn().kOOHmYh(), null, oZ7qYn().aNB31q(), 32, null);
            mapUTIfLNK0.put("errorMessage", e10.getClass().getSimpleName());
            mapUTIfLNK0.put("customMessage", e10.getMessage());
            O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK0);
            YcaGN.eszJ2B0a.eszJ2B0a(this.eLbhX59K + " shareFile", "cannot share file " + e10.getMessage());
        }
    }

    public final void mK94T() throws JSONException {
        mTWLV("sendWhatsAppDownloadFailureCallback", "image download failed");
        qLLw0g();
        H5Event h5EventZDWsfFRp = Si.SFMiYa.eszJ2B0a.zDWsfFRp();
        if (h5EventZDWsfFRp == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", false);
        jSONObject.put("message", "image download failed");
        this.eszJ2B0a.aXYSYCVY().eszJ2B0a(h5EventZDWsfFRp, "data", jSONObject);
    }

    public final void mTWLV(String str, String str2) {
        YcaGN.eszJ2B0a.eszJ2B0a("PhxWaShare", str + " | " + str2);
    }

    public final void myMyVU() {
        FragmentActivity fragmentActivity = this.aXYSYCVY;
        if (fragmentActivity != null) {
            aedbszp.MY3jR.aXYSYCVY(fragmentActivity).osx7Pl0E(this.dUI84);
        }
        YcaGN.eszJ2B0a.eszJ2B0a(this.eLbhX59K, "download listener removed");
    }

    public final void nyeBEo(boolean z10, String str) throws JSONException {
        mTWLV("sendWhatsAppShareSuccessCallback", "includeDownloadFailureMsg=" + z10 + " message=" + str);
        H5Event h5EventZDWsfFRp = Si.SFMiYa.eszJ2B0a.zDWsfFRp();
        if (h5EventZDWsfFRp == null) {
            mTWLV("sendWhatsAppShareSuccessCallback", "abort no event");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", true);
        if (z10) {
            jSONObject.put("message", "image download failed");
        } else if (str != null && !StringsKt.isBlank(str)) {
            jSONObject.put("message", str);
        }
        this.eszJ2B0a.aXYSYCVY().eszJ2B0a(h5EventZDWsfFRp, "data", jSONObject);
    }

    public final O5Z56VT6.MY3jR oZ7qYn() {
        return (O5Z56VT6.MY3jR) this.ivfTYNl.getValue();
    }

    public final Intent osx7Pl0E(Uri uri, String str, String str2, String str3, String str4) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.putExtra("jid", str3 + "@s.whatsapp.net");
        if (!StringsKt.isBlank(str2)) {
            intent.putExtra("android.intent.extra.TEXT", str2);
        }
        intent.setAction("android.intent.action.SEND");
        intent.setPackage(str4);
        if (str == null) {
            str = SFMiYa.ACCEPT_VALUE;
        }
        intent.setType(str);
        intent.addFlags(268435459);
        return intent;
    }

    public final void oyaOvpOs() {
        FragmentActivity fragmentActivity = this.aXYSYCVY;
        if (fragmentActivity != null) {
            aedbszp.MY3jR.aXYSYCVY(fragmentActivity).eLbhX59K(this.dUI84, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE_PHOENIX"));
        }
        YcaGN.eszJ2B0a.eszJ2B0a(this.eLbhX59K, "download listener attached");
    }

    public final void qLLw0g() {
        FragmentActivity fragmentActivity;
        if (!Lx1jI.eszJ2B0a.zDWsfFRp() || (fragmentActivity = this.aXYSYCVY) == null) {
            return;
        }
        fragmentActivity.runOnUiThread(new Runnable() { // from class: Si.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                PhoenixDownloadManagerHelper.q1ORKN(this.njNibPNp);
            }
        });
    }

    public final boolean rJCQt16(String url, String mimetype) throws JSONException {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mimetype, "mimetype");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(String.valueOf(this.eLbhX59K), " onDownloadRequestReceived: " + fileExtensionFromUrl + " " + url + " " + mimetype);
        JQAVH jqavhAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixDomainControlPermissionProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixDomainControlPermissionProvider phoenixDomainControlPermissionProvider = (PhoenixDomainControlPermissionProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixDomainControlPermissionProvider != null) {
            Intrinsics.checkNotNull(fileExtensionFromUrl);
            boolValueOf = Boolean.valueOf(phoenixDomainControlPermissionProvider.doesMerchantAppHasPermissionToOpenUrlWithThisExtension(fileExtensionFromUrl, mimetype));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            ycaGN.eszJ2B0a("shouldOverrideUrlLoading Url Redirection", "shouldOverrideUrlLoading check for file extension is true, block the url");
            this.eszJ2B0a.dUI84().gA0EO(new DomainControlErrorData(url, true, false));
            return false;
        }
        Intrinsics.checkNotNull(fileExtensionFromUrl);
        uTIfLNK0(url, uri, fileExtensionFromUrl, mimetype);
        return true;
    }

    public final String rjljd6i() {
        return this.eLbhX59K;
    }

    public final void sMxPLer(String str, String str2) throws JSONException {
        H5Event h5Event = this.osx7Pl0E;
        if (h5Event == null) {
            return;
        }
        this.osx7Pl0E = null;
        qLLw0g();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, AAnYcst.UNKNOWN_ERROR.ordinal());
        jSONObject.put("message", str);
        if (str2 != null) {
            jSONObject.put("exception", str2);
        }
        this.eszJ2B0a.aXYSYCVY().zDWsfFRp(h5Event, jSONObject);
    }

    public final void uTIfLNK0(String str, Uri uri, String str2, String str3) throws JSONException {
        String scheme = uri.getScheme();
        if (scheme != null && StringsKt.equals(scheme, "blob", true)) {
            YcaGN.eszJ2B0a.eszJ2B0a(this.eLbhX59K, "blob url to load");
            this.eszJ2B0a.dUI84().sgXstV(PhoenixCommonUtils.eszJ2B0a.rtsRj(str));
        } else {
            YcaGN.eszJ2B0a.eszJ2B0a(this.eLbhX59K, "start download");
            Lx1jI.eszJ2B0a.dUI84("android.intent.action.VIEW");
            ceTXybVl(this, str, str2, str3, null, 8, null);
        }
    }

    public final boolean uYRSwDm() {
        Si.SFMiYa sFMiYa = Si.SFMiYa.eszJ2B0a;
        boolean z10 = sFMiYa.oZ7qYn() && Intrinsics.areEqual(zDWsfFRp(), "android.intent.action.SEND");
        if (sFMiYa.oZ7qYn()) {
            boolean z11 = sFMiYa.zDWsfFRp() != null;
            mTWLV("isWhatsAppShareActive", "active=" + z10 + " helperEvent=" + z11 + " action=" + zDWsfFRp());
        }
        return z10;
    }

    public final void yxejkub(Exception exc) {
        HashMap mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(PhoenixCommonUtils.eszJ2B0a, "paytmShareOnWhatsApp Exception", oZ7qYn().wtGiK9b(), oZ7qYn().nyeBEo(), oZ7qYn().fk0tr(), oZ7qYn().kOOHmYh(), null, oZ7qYn().aNB31q(), 32, null);
        mapUTIfLNK0.put("errorMessage", exc.getClass().getSimpleName());
        mapUTIfLNK0.put("customMessage", exc.getMessage());
        O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK0);
        YcaGN.eszJ2B0a.eszJ2B0a(this.eLbhX59K, "paytmShareOnWhatsApp share failed " + exc.getMessage());
    }

    public final String z3luKc(String text) throws JSONException {
        Intrinsics.checkNotNullParameter(text, "text");
        qLLw0g();
        FragmentActivity fragmentActivity = this.aXYSYCVY;
        if (fragmentActivity == null) {
            mTWLV("shareTextOnWhatsAppOrSms", "abort no activity");
            return null;
        }
        try {
            Si.SFMiYa sFMiYa = Si.SFMiYa.eszJ2B0a;
            String strOsx7Pl0E = sFMiYa.osx7Pl0E();
            String strN84TFkA9 = n84TFkA9(fragmentActivity);
            mTWLV("shareTextOnWhatsAppOrSms", "textLength=" + text.length() + " contact=" + strOsx7Pl0E + " waPackage=" + strN84TFkA9);
            if (strOsx7Pl0E != null && strN84TFkA9 != null) {
                Uri uriDUI84 = dUI84(strOsx7Pl0E, text);
                mTWLV("shareTextOnWhatsAppOrSms", "branch=contactDeepLink uri=" + uriDUI84 + " package=" + strN84TFkA9);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uriDUI84);
                intent.setPackage(strN84TFkA9);
                fragmentActivity.startActivity(intent);
                return null;
            }
            if (strN84TFkA9 != null) {
                mTWLV("shareTextOnWhatsAppOrSms", "branch=genericWhatsAppText package=" + strN84TFkA9);
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", text);
                intent2.setPackage(strN84TFkA9);
                fragmentActivity.startActivity(intent2);
                return null;
            }
            if (strOsx7Pl0E == null) {
                mTWLV("shareTextOnWhatsAppOrSms", "branch=genericSms");
                sFMiYa.q1ORKN("WhatsApp not installed; opened SMS");
                Intent intent3 = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:"));
                intent3.putExtra("sms_body", text);
                fragmentActivity.startActivity(intent3);
                return sFMiYa.eLbhX59K();
            }
            mTWLV("shareTextOnWhatsAppOrSms", "branch=smsToContact contact=" + strOsx7Pl0E);
            sFMiYa.q1ORKN("WhatsApp not installed; opened SMS");
            Intent intent4 = new Intent("android.intent.action.SENDTO", ivfTYNl(strOsx7Pl0E));
            intent4.putExtra("sms_body", text);
            fragmentActivity.startActivity(intent4);
            return sFMiYa.eLbhX59K();
        } catch (Exception e10) {
            mTWLV("shareTextOnWhatsAppOrSms", "error=" + e10.getMessage());
            yxejkub(e10);
            eTQUrp("something went wrong!");
            return null;
        }
    }

    public final String zDWsfFRp() {
        String strAXYSYCVY = Si.SFMiYa.eszJ2B0a.aXYSYCVY();
        return strAXYSYCVY == null ? Lx1jI.eszJ2B0a.eszJ2B0a() : strAXYSYCVY;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x047b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v17, types: [T, android.net.Uri] */
    /* JADX WARN: Type inference failed for: r13v6, types: [T, android.net.Uri] */
    public final void zPJpxWz(Context context, Intent intent) throws Throwable {
        Cursor cursor;
        String str;
        String path;
        String str2;
        Oi.AAnYcst.XbU7b xbU7bQLLw0g;
        if (!Intrinsics.areEqual("android.intent.action.DOWNLOAD_COMPLETE_PHOENIX", intent.getAction())) {
            return;
        }
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.eLbhX59K, "download result action completed");
        long longExtra = intent.getLongExtra("extra_download_id", 0L);
        DownloadManager.Query filterById = new DownloadManager.Query().setFilterById(longExtra);
        Object systemService = context != null ? context.getSystemService(Item.CTA_URL_TYPE_DOWNLOAD) : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
        DownloadManager downloadManager = (DownloadManager) systemService;
        Cursor cursorQuery = downloadManager.query(filterById);
        try {
            try {
                if (cursorQuery.moveToFirst()) {
                    int i10 = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                    int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("reason"));
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("local_uri"));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("media_type"));
                    cursor = cursorQuery;
                    try {
                        ycaGN.eszJ2B0a(this.eLbhX59K, "handleDownloadResult status reason: " + i10 + " " + i11);
                        if (i10 == 1) {
                            if (Intrinsics.areEqual(zDWsfFRp(), "android.intent.action.SEND")) {
                                qLLw0g();
                            }
                            this.eszJ2B0a.oZ7qYn().qLLw0g().eszJ2B0a(Boolean.FALSE);
                            Toast.makeText(context, "Download pending...", 1).show();
                        } else if (i10 == 2) {
                            if (Intrinsics.areEqual(zDWsfFRp(), "android.intent.action.SEND")) {
                                qLLw0g();
                            }
                            this.eszJ2B0a.oZ7qYn().qLLw0g().eszJ2B0a(Boolean.FALSE);
                            Toast.makeText(context, "Download running..", 1).show();
                        } else if (i10 == 4) {
                            if (Intrinsics.areEqual(zDWsfFRp(), "android.intent.action.SEND")) {
                                qLLw0g();
                            }
                            this.eszJ2B0a.oZ7qYn().qLLw0g().eszJ2B0a(Boolean.FALSE);
                            if (i11 == 1) {
                                str = "PAUSED_WAITING_TO_RETRY";
                            } else if (i11 == 2) {
                                str = "PAUSED_WAITING_FOR_NETWORK";
                            } else if (i11 == 3) {
                                str = "PAUSED_QUEUED_FOR_WIFI";
                            } else if (i11 != 4) {
                                str = "Error code " + i11;
                            } else {
                                str = "PAUSED_UNKNOWN";
                            }
                            if (Intrinsics.areEqual(zDWsfFRp(), "android.intent.action.SEND")) {
                                qLLw0g();
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, AAnYcst.UNKNOWN_ERROR.ordinal());
                                jSONObject.put("message", str);
                                bsO5Vo(jSONObject);
                            }
                            c1pvtY(this, str, null, 2, null);
                            Toast.makeText(context, "Download paused due to " + str, 1).show();
                        } else if (i10 == 8) {
                            this.eszJ2B0a.oZ7qYn().qLLw0g().aXYSYCVY(Boolean.TRUE);
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            ?? r13 = Uri.parse(string);
                            objectRef.element = r13;
                            if (Intrinsics.areEqual("file", r13.getScheme()) && (path = ((Uri) objectRef.element).getPath()) != null) {
                                objectRef.element = FileProvider.oZ7qYn(context, context.getPackageName() + ".provider", new File(path));
                            }
                            String mimeTypeForDownloadedFile = downloadManager.getMimeTypeForDownloadedFile(longExtra);
                            ycaGN.eszJ2B0a(this.eLbhX59K, "download complete uri  " + objectRef.element + " mimeType  " + mimeTypeForDownloadedFile);
                            Si.SFMiYa sFMiYa = Si.SFMiYa.eszJ2B0a;
                            if (sFMiYa.oZ7qYn()) {
                                mTWLV("downloadComplete", "uri=" + objectRef.element + " mime=" + mimeTypeForDownloadedFile + " downloadMime=" + string2 + " waActive=" + uYRSwDm() + " action=" + zDWsfFRp());
                            }
                            if (Intrinsics.areEqual(zDWsfFRp(), "android.intent.action.VIEW")) {
                                T element = objectRef.element;
                                Intrinsics.checkNotNullExpressionValue(element, "element");
                                Intrinsics.checkNotNull(mimeTypeForDownloadedFile);
                                if (jAM6dcNA(context, (Uri) element, mimeTypeForDownloadedFile)) {
                                    eImdmIyv();
                                } else {
                                    c1pvtY(this, this.zDWsfFRp, null, 2, null);
                                }
                            } else if (Intrinsics.areEqual(zDWsfFRp(), "android.intent.action.SEND")) {
                                if (uYRSwDm()) {
                                    mTWLV("downloadComplete", "branch=shareFileOnWhatsAppOrSms");
                                    wtGiK9b(this, false, gA0EO(new Pair(objectRef.element, string2)), 1, null);
                                    sFMiYa.eszJ2B0a();
                                } else {
                                    mTWLV("downloadComplete", "branch=genericShareChooser waHelperActive=" + sFMiYa.oZ7qYn());
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("success", true);
                                    H5Event h5EventAXYSYCVY = Lx1jI.eszJ2B0a.aXYSYCVY();
                                    if (h5EventAXYSYCVY != null) {
                                        this.eszJ2B0a.aXYSYCVY().eszJ2B0a(h5EventAXYSYCVY, "data", jSONObject2);
                                    }
                                    jdF33N(new Pair(objectRef.element, string2));
                                }
                            }
                        } else if (i10 == 16) {
                            if (Intrinsics.areEqual(zDWsfFRp(), "android.intent.action.SEND")) {
                                qLLw0g();
                            }
                            Oi.AAnYcst aAnYcstOZ7qYn = this.eszJ2B0a.oZ7qYn();
                            if (aAnYcstOZ7qYn != null && (xbU7bQLLw0g = aAnYcstOZ7qYn.qLLw0g()) != null) {
                                xbU7bQLLw0g.eszJ2B0a(Boolean.FALSE);
                            }
                            switch (i11) {
                                case 1000:
                                    str2 = "ERROR_UNKNOWN";
                                    break;
                                case 1001:
                                    str2 = "ERROR_FILE_ERROR";
                                    break;
                                case 1002:
                                    str2 = "ERROR_UNHANDLED_HTTP_CODE";
                                    break;
                                case 1003:
                                default:
                                    str2 = "Error code " + i11;
                                    break;
                                case 1004:
                                    str2 = "ERROR_HTTP_DATA_ERROR";
                                    break;
                                case 1005:
                                    str2 = "ERROR_TOO_MANY_REDIRECTS";
                                    break;
                                case 1006:
                                    str2 = "ERROR_INSUFFICIENT_SPACE";
                                    break;
                                case 1007:
                                    str2 = "ERROR_DEVICE_NOT_FOUND";
                                    break;
                                case 1008:
                                    str2 = "ERROR_CANNOT_RESUME";
                                    break;
                                case 1009:
                                    str2 = "ERROR_FILE_ALREADY_EXISTS";
                                    break;
                            }
                            if (Intrinsics.areEqual(zDWsfFRp(), "android.intent.action.SEND")) {
                                qLLw0g();
                                if (uYRSwDm()) {
                                    mTWLV("downloadFailed", "reason=" + str2);
                                    mK94T();
                                    Si.SFMiYa.eszJ2B0a.eszJ2B0a();
                                } else {
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put(AddMoneyConstants.THIRD_PARTY_ERROR, AAnYcst.UNKNOWN_ERROR.ordinal());
                                    jSONObject3.put("message", str2);
                                    bsO5Vo(jSONObject3);
                                }
                            }
                            c1pvtY(this, str2, null, 2, null);
                            Toast.makeText(context, "Download failed due to " + str2, 1).show();
                        }
                    } catch (Exception e10) {
                        e = e10;
                        this.eszJ2B0a.oZ7qYn().qLLw0g().eszJ2B0a(Boolean.FALSE);
                        if (Intrinsics.areEqual(zDWsfFRp(), "android.intent.action.SEND")) {
                            qLLw0g();
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put(AddMoneyConstants.THIRD_PARTY_ERROR, AAnYcst.UNKNOWN_ERROR.ordinal());
                            jSONObject4.put("message", "something went wrong!");
                            jSONObject4.put("exception", e.getMessage());
                            bsO5Vo(jSONObject4);
                            HashMap mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(PhoenixCommonUtils.eszJ2B0a, "paytmShareFile Exception", oZ7qYn().wtGiK9b(), oZ7qYn().nyeBEo(), oZ7qYn().fk0tr(), oZ7qYn().kOOHmYh(), null, oZ7qYn().aNB31q(), 32, null);
                            mapUTIfLNK0.put("errorMessage", e.getClass().getSimpleName());
                            mapUTIfLNK0.put("customMessage", e.getMessage());
                            O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK0);
                        }
                        sMxPLer("something went wrong!", e.getMessage());
                        YcaGN.eszJ2B0a.eszJ2B0a(this.eLbhX59K, "Handling download result failed due to  " + e.getMessage());
                        if (Xi.AAnYcst.eszJ2B0a.zPJpxWz()) {
                            Toast.makeText(context, "Handling download result failed due to " + e.getMessage(), 1).show();
                        }
                        if (cursor != null) {
                            cursor.close();
                            return;
                        }
                        return;
                    }
                } else {
                    cursor = cursorQuery;
                }
                cursor.close();
            } catch (Exception e11) {
                e = e11;
                cursor = cursorQuery;
            } catch (Throwable th2) {
                th = th2;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final String n84TFkA9(Activity activity) {
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        String str = cGjUweLtXwkulA.xaiYvmcb;
        if (!phoenixCommonUtils.supclA(activity, str)) {
            str = "com.whatsapp.w4b";
            if (!phoenixCommonUtils.supclA(activity, "com.whatsapp.w4b")) {
                str = null;
            }
        }
        mTWLV("resolveInstalledWhatsAppPackage", "resolved=" + str);
        return str;
    }
}
