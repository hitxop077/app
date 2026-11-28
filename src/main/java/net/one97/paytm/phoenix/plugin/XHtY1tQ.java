package net.one97.paytm.phoenix.plugin;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Patterns;
import android.webkit.URLUtil;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Observable;
import java.util.Observer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.PhoenixLoaderUIConfig;
import net.one97.paytm.phoenix.helper.PhoenixDownloadManagerHelper;
import net.one97.paytm.phoenix.provider.PhoenixPermissionCallback;
import net.one97.paytm.phoenix.provider.PhoenixPermissionProvider;
import net.one97.paytm.phoenix.util.ContainerType;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XHtY1tQ extends net.one97.paytm.phoenix.core.AAnYcst {
    public final String njNibPNp;
    public final String vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MY3jR.values().length];
            try {
                iArr[MY3jR.FILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MY3jR.WHATSAPP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public enum MY3jR {
        FILE,
        WHATSAPP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements PhoenixPermissionCallback {
        public final /* synthetic */ H5Event aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ MY3jR ivfTYNl;
        public final /* synthetic */ String zDWsfFRp;

        public RFQ3AA8(H5Event h5Event, String str, String str2, MY3jR mY3jR) {
            this.aXYSYCVY = h5Event;
            this.eLbhX59K = str;
            this.zDWsfFRp = str2;
            this.ivfTYNl = mY3jR;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixPermissionCallback
        public void onPermissionResultReceived(String[] permissionsAsked) throws JSONException {
            Intrinsics.checkNotNullParameter(permissionsAsked, "permissionsAsked");
            XHtY1tQ.this.jdF33N(this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
        }
    }

    public XHtY1tQ() {
        super("paytmShareFile", "paytmShareOnWhatsApp");
        this.njNibPNp = "mandatory_permission";
        this.vo5p9AUA = "bridgeName";
    }

    private final boolean c1pvtY(H5Event h5Event) {
        JSONObject params = h5Event.getParams();
        return params != null && params.optBoolean(this.njNibPNp, false);
    }

    public static final void mK94T(XHtY1tQ xHtY1tQ, H5Event h5Event, String str, String str2, MY3jR mY3jR, Observable observable, Object obj) throws JSONException {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableRJCQt16;
        xHtY1tQ.jdF33N(h5Event, str, str2, mY3jR);
        Pi.MY3jR archServiceProviderImpl = xHtY1tQ.getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableRJCQt16 = aAnYcstOZ7qYn.rJCQt16()) == null) {
            return;
        }
        observableRJCQt16.deleteObservers();
    }

    private final void sMxPLer() {
        Pi.MY3jR archServiceProviderImpl;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        if (!Si.Lx1jI.eszJ2B0a.zDWsfFRp() || (archServiceProviderImpl = getArchServiceProviderImpl()) == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null) {
            return;
        }
        mY3jRDUI84.egsKh();
    }

    private final void z3luKc() {
        Pi.MY3jR archServiceProviderImpl;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        if (!Si.Lx1jI.eszJ2B0a.zDWsfFRp() || (archServiceProviderImpl = getArchServiceProviderImpl()) == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null) {
            return;
        }
        mY3jRDUI84.eLbhX59K(new PhoenixLoaderUIConfig(0, false, false, null, 0.0f, null, 0.0f, null, 254, null));
    }

    public final boolean bsO5Vo(H5Event h5Event) throws Throwable {
        String str;
        boolean zETQUrp;
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhxWaShare", "handlePaytmShareOnWhatsApp start");
        Si.SFMiYa sFMiYa = Si.SFMiYa.eszJ2B0a;
        sFMiYa.eszJ2B0a();
        JSONObject params = h5Event.getParams();
        String strOptString = params != null ? params.optString("fileUrl") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        String strOptString2 = params != null ? params.optString("fileData") : null;
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        String strOptString3 = params != null ? params.optString("filePath") : null;
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        String strOptString4 = params != null ? params.optString("text") : null;
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        String strOptString5 = params != null ? params.optString("contactNumber") : null;
        if (strOptString5 == null) {
            strOptString5 = "";
        }
        String strOptString6 = params != null ? params.optString("type") : null;
        String str2 = strOptString6 != null ? strOptString6 : "";
        boolean z10 = !StringsKt.isBlank(strOptString4);
        boolean z11 = !StringsKt.isBlank(strOptString);
        boolean z12 = !StringsKt.isBlank(strOptString3);
        boolean z13 = !StringsKt.isBlank(strOptString2);
        StringBuilder sb2 = new StringBuilder();
        String str3 = strOptString2;
        sb2.append("params hasText=");
        sb2.append(z10);
        sb2.append(" hasFileUrl=");
        sb2.append(z11);
        sb2.append(" hasFilePath=");
        sb2.append(z12);
        sb2.append(" hasFileData=");
        sb2.append(z13);
        sb2.append(" type=");
        sb2.append(str2);
        sb2.append(" contactNumber=");
        sb2.append(strOptString5);
        ycaGN.eszJ2B0a("PhxWaShare", sb2.toString());
        if (StringsKt.isBlank(strOptString4) && StringsKt.isBlank(strOptString) && StringsKt.isBlank(strOptString3) && StringsKt.isBlank(str3)) {
            ycaGN.eszJ2B0a("PhxWaShare", "reject missing payload");
            sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "Either text/fileUrl/filePath/fileData is required");
            return false;
        }
        boolean z14 = (StringsKt.isBlank(strOptString) && StringsKt.isBlank(strOptString3) && StringsKt.isBlank(str3)) ? false : true;
        if (z14 && StringsKt.isBlank(str2)) {
            ycaGN.eszJ2B0a("PhxWaShare", "reject file input without type");
            sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "type is required when sharing a file");
            return false;
        }
        if (!StringsKt.isBlank(strOptString5)) {
            sFMiYa.qLLw0g(strOptString5);
        }
        sFMiYa.yxejkub(strOptString4);
        sFMiYa.uTIfLNK0(h5Event);
        sFMiYa.uYRSwDm("Phoenix_File");
        try {
            if (!z14) {
                ycaGN.eszJ2B0a("PhxWaShare", "route=textOnly");
                zETQUrp = fk0tr(h5Event, strOptString4);
            } else {
                if (StringsKt.isBlank(strOptString)) {
                    if (StringsKt.isBlank(strOptString3)) {
                        ycaGN.eszJ2B0a("PhxWaShare", "route=fileData base64Length=" + str3.length());
                        str = str3;
                        try {
                            zETQUrp = eTQUrp(h5Event, str, str2, MY3jR.WHATSAPP);
                        } catch (Throwable th2) {
                            th = th2;
                            if (!StringsKt.isBlank(strOptString3) || !StringsKt.isBlank(str)) {
                                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhxWaShare", "clear state after filePath/fileData");
                                Si.SFMiYa.eszJ2B0a.eszJ2B0a();
                            }
                            throw th;
                        }
                    } else {
                        ycaGN.eszJ2B0a("PhxWaShare", "route=filePath path=" + strOptString3);
                        zETQUrp = wtGiK9b(h5Event, strOptString3, str2, MY3jR.WHATSAPP);
                    }
                    if (!StringsKt.isBlank(strOptString3) && StringsKt.isBlank(str)) {
                        return zETQUrp;
                    }
                    ycaGN.eszJ2B0a("PhxWaShare", "clear state after filePath/fileData");
                    sFMiYa.eszJ2B0a();
                    return zETQUrp;
                }
                ycaGN.eszJ2B0a("PhxWaShare", "route=fileUrl url=" + strOptString);
                zETQUrp = rtsRj(h5Event, strOptString, str2);
            }
            str = str3;
            if (!StringsKt.isBlank(strOptString3)) {
            }
            ycaGN.eszJ2B0a("PhxWaShare", "clear state after filePath/fileData");
            sFMiYa.eszJ2B0a();
            return zETQUrp;
        } catch (Throwable th3) {
            th = th3;
            str = str3;
        }
    }

    public final void eImdmIyv(final H5Event h5Event, final String str, final String str2, final MY3jR mY3jR) {
        Ni.MY3jR mY3jREszJ2B0a;
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableRJCQt16;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            return;
        }
        String[] strArr = {"android.permission.WRITE_EXTERNAL_STORAGE"};
        PhoenixPermissionProvider phoenixPermissionProvider = (PhoenixPermissionProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixPermissionProvider.class.getName());
        if (phoenixPermissionProvider != null) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(h5Event, str, str2, mY3jR);
            Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN = null;
            boolean zC1pvtY = c1pvtY(h5Event);
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            if (archServiceProviderImpl != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null) {
                mY3jRQ1ORKN = mY3jRDUI84.q1ORKN();
            }
            phoenixPermissionProvider.requestPermission(containerActivity, strArr, zC1pvtY, phoenixCommonUtils.gOqrBax(h5Event, mY3jRQ1ORKN), "Bridge Analytics", rfq3aa8);
            return;
        }
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 != null && (aAnYcstOZ7qYn = archServiceProviderImpl2.oZ7qYn()) != null && (observableRJCQt16 = aAnYcstOZ7qYn.rJCQt16()) != null) {
            observableRJCQt16.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.JmDWKvbs
                @Override // java.util.Observer
                public final void update(Observable observable, Object obj) throws JSONException {
                    XHtY1tQ.mK94T(this.eszJ2B0a, h5Event, str, str2, mY3jR, observable, obj);
                }
            });
        }
        Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
        if (archServiceProviderImpl3 == null || (mY3jREszJ2B0a = archServiceProviderImpl3.eszJ2B0a()) == null) {
            return;
        }
        Ni.MY3jR.qLLw0g(mY3jREszJ2B0a, strArr, 0, 2, null);
    }

    public final boolean eTQUrp(H5Event h5Event, String str, String str2, MY3jR mY3jR) {
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            return false;
        }
        String str3 = (String) net.one97.paytm.phoenix.util.IMpOqqn.eszJ2B0a.eszJ2B0a().get("." + str2);
        if (Build.VERSION.SDK_INT >= 29 || ((str3 == null || !StringsKt.startsWith$default(str3, "image", false, 2, (Object) null)) && ((str3 == null || !StringsKt.startsWith$default(str3, "video", false, 2, (Object) null)) && (str3 == null || !StringsKt.startsWith$default(str3, "audio", false, 2, (Object) null))))) {
            return nyeBEo(h5Event, str, str2, mY3jR);
        }
        if (PhoenixCommonUtils.eszJ2B0a.akPTh9t(containerActivity)) {
            return nyeBEo(h5Event, str, str2, mY3jR);
        }
        eImdmIyv(h5Event, str, str2, mY3jR);
        return true;
    }

    public final void egsKh(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    public final boolean fk0tr(H5Event h5Event, String str) throws Throwable {
        Throwable th2;
        H5Event h5Event2;
        Exception exc;
        String message;
        String strZ3luKc;
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhxWaShare", "shareTextOnWhatsApp textLength=" + str.length());
        try {
            if (getContainerActivity() == null) {
                ycaGN.eszJ2B0a("PhxWaShare", "shareTextOnWhatsApp abort no activity");
                return false;
            }
            try {
                PhoenixDownloadManagerHelper phoenixDownloadManagerHelperOyaOvpOs = oyaOvpOs();
                if (phoenixDownloadManagerHelperOyaOvpOs != null) {
                    try {
                        strZ3luKc = phoenixDownloadManagerHelperOyaOvpOs.z3luKc(str);
                    } catch (Exception e10) {
                        exc = e10;
                        h5Event2 = h5Event;
                        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhxWaShare", "shareTextOnWhatsApp error=" + exc.getMessage());
                        Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
                        message = exc.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        sendErrorWithAdditionalMessage(h5Event2, aAnYcst, message);
                        Si.SFMiYa.eszJ2B0a.eszJ2B0a();
                        return false;
                    } catch (Throwable th3) {
                        th2 = th3;
                        Si.SFMiYa.eszJ2B0a.eszJ2B0a();
                        throw th2;
                    }
                } else {
                    strZ3luKc = null;
                }
                ycaGN.eszJ2B0a("PhxWaShare", "shareTextOnWhatsApp done fallbackMessage=" + strZ3luKc);
                addDataInResult("success", Boolean.TRUE);
                if (strZ3luKc != null) {
                    addDataInResult("message", strZ3luKc);
                }
                h5Event2 = h5Event;
                try {
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event2, null, false, 6, null);
                    Si.SFMiYa.eszJ2B0a.eszJ2B0a();
                    return true;
                } catch (Exception e11) {
                    e = e11;
                    exc = e;
                    net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhxWaShare", "shareTextOnWhatsApp error=" + exc.getMessage());
                    Fi.AAnYcst aAnYcst2 = Fi.AAnYcst.UNKNOWN_ERROR;
                    message = exc.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    sendErrorWithAdditionalMessage(h5Event2, aAnYcst2, message);
                    Si.SFMiYa.eszJ2B0a.eszJ2B0a();
                    return false;
                }
            } catch (Exception e12) {
                e = e12;
                h5Event2 = h5Event;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                Si.SFMiYa.eszJ2B0a.eszJ2B0a();
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        String bridgeName;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return false;
        }
        JSONObject params = event.getParams();
        if (params == null || (bridgeName = params.optString(this.vo5p9AUA)) == null) {
            bridgeName = event.getBridgeName();
        } else {
            if (StringsKt.isBlank(bridgeName)) {
                bridgeName = null;
            }
            if (bridgeName == null) {
                bridgeName = event.getBridgeName();
            }
        }
        if (Intrinsics.areEqual(bridgeName, "paytmShareFile")) {
            return n84TFkA9(event);
        }
        if (Intrinsics.areEqual(bridgeName, "paytmShareOnWhatsApp")) {
            return bsO5Vo(event);
        }
        sendError(event, Fi.AAnYcst.INVALID_PARAM, "invalid parameter!");
        return false;
    }

    public final boolean jAM6dcNA(H5Event h5Event, String str, String str2) throws JSONException {
        if (URLUtil.isHttpUrl(str)) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "http url not allowed!");
            return false;
        }
        if (!URLUtil.isValidUrl(str) || !Patterns.WEB_URL.matcher(str).matches()) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "invalid file url!");
            return false;
        }
        z3luKc();
        Si.Lx1jI lx1jI = Si.Lx1jI.eszJ2B0a;
        boolean zAreEqual = Intrinsics.areEqual(lx1jI.eszJ2B0a(), "android.intent.action.VIEW");
        if (!zAreEqual) {
            lx1jI.dUI84("android.intent.action.SEND");
        }
        PhoenixDownloadManagerHelper phoenixDownloadManagerHelperOyaOvpOs = oyaOvpOs();
        if (phoenixDownloadManagerHelperOyaOvpOs == null) {
            return true;
        }
        if (!zAreEqual) {
            h5Event = null;
        }
        PhoenixDownloadManagerHelper.ceTXybVl(phoenixDownloadManagerHelperOyaOvpOs, str, str2, null, h5Event, 4, null);
        return true;
    }

    public final void jdF33N(H5Event h5Event, String str, String str2, MY3jR mY3jR) throws JSONException {
        String[] strArr = {"android.permission.WRITE_EXTERNAL_STORAGE"};
        FragmentActivity containerActivity = getContainerActivity();
        Integer numValueOf = containerActivity != null ? Integer.valueOf(Si.W7Cnq5.dUI84(containerActivity, new Si.Bv3FS(strArr, Si.XbU7b.ALL_MANDATORY))) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            nyeBEo(h5Event, str, str2, mY3jR);
        } else {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Storage permission not granted");
        }
    }

    public final boolean n84TFkA9(H5Event h5Event) throws JSONException {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        JSONObject params = h5Event.getParams();
        String str = "";
        if (params == null || (strOptString = params.optString("fileUrl")) == null) {
            strOptString = "";
        }
        if (params == null || (strOptString2 = params.optString("fileData")) == null) {
            strOptString2 = "";
        }
        if (params == null || (strOptString3 = params.optString("filePath")) == null) {
            strOptString3 = "";
        }
        if (params == null || (strOptString4 = params.optString(HawkEyeUtils.FILE_NAME)) == null) {
            strOptString4 = "";
        }
        boolean zOptBoolean = params != null ? params.optBoolean("showLoading", true) : true;
        boolean zOptBoolean2 = params != null ? params.optBoolean("openPreview", false) : false;
        if (params == null || (strOptString5 = params.optString("title")) == null) {
            strOptString5 = "";
        }
        if (params == null || (strOptString6 = params.optString("text")) == null) {
            strOptString6 = "";
        }
        if (params != null && (strOptString7 = params.optString("type")) != null) {
            str = strOptString7;
        }
        if (StringsKt.isBlank(str)) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "invalid parameter!");
            return false;
        }
        Si.Lx1jI lx1jI = Si.Lx1jI.eszJ2B0a;
        lx1jI.q1ORKN(strOptString5);
        lx1jI.qLLw0g(strOptString6);
        if (StringsKt.isBlank(strOptString4)) {
            lx1jI.rjljd6i("Phoenix_File");
        } else {
            lx1jI.rjljd6i(strOptString4);
        }
        lx1jI.zPJpxWz(zOptBoolean);
        lx1jI.dUI84(zOptBoolean2 ? "android.intent.action.VIEW" : "android.intent.action.SEND");
        lx1jI.oZ7qYn(h5Event);
        if (!StringsKt.isBlank(strOptString)) {
            return jAM6dcNA(h5Event, strOptString, str);
        }
        if (!StringsKt.isBlank(strOptString3)) {
            return wtGiK9b(h5Event, strOptString3, str, MY3jR.FILE);
        }
        if (!StringsKt.isBlank(strOptString2)) {
            return eTQUrp(h5Event, strOptString2, str, MY3jR.FILE);
        }
        sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "invalid parameter!");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0282  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:141:0x02be  */
    /* JADX WARN: Code duplicated, block: B:144:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:157:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:160:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:165:0x030f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0317  */
    /* JADX WARN: Code duplicated, block: B:175:0x015c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e4 A[Catch: all -> 0x0035, Exception -> 0x00c1, TryCatch #2 {all -> 0x0035, blocks: (B:8:0x0020, B:11:0x002e, B:20:0x0049, B:24:0x00af, B:26:0x00b6, B:51:0x0156, B:55:0x0162, B:69:0x0177, B:71:0x018a, B:87:0x01b8, B:89:0x01c6, B:91:0x01cc, B:93:0x01d2, B:95:0x01db, B:97:0x01e1, B:99:0x01e7, B:101:0x01ed, B:103:0x01f6, B:105:0x01fc, B:107:0x0202, B:109:0x0208, B:111:0x0211, B:113:0x0217, B:115:0x021d, B:117:0x0223, B:119:0x022c, B:121:0x0232, B:123:0x023b, B:125:0x0275, B:63:0x016d, B:64:0x0170, B:34:0x00ce, B:36:0x00db, B:38:0x00e4, B:40:0x00f0, B:43:0x00f8, B:44:0x00fc, B:46:0x010b, B:47:0x010e, B:17:0x003d, B:18:0x0042, B:19:0x0043), top: B:174:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f0 A[Catch: all -> 0x0035, Exception -> 0x00c1, TRY_LEAVE, TryCatch #2 {all -> 0x0035, blocks: (B:8:0x0020, B:11:0x002e, B:20:0x0049, B:24:0x00af, B:26:0x00b6, B:51:0x0156, B:55:0x0162, B:69:0x0177, B:71:0x018a, B:87:0x01b8, B:89:0x01c6, B:91:0x01cc, B:93:0x01d2, B:95:0x01db, B:97:0x01e1, B:99:0x01e7, B:101:0x01ed, B:103:0x01f6, B:105:0x01fc, B:107:0x0202, B:109:0x0208, B:111:0x0211, B:113:0x0217, B:115:0x021d, B:117:0x0223, B:119:0x022c, B:121:0x0232, B:123:0x023b, B:125:0x0275, B:63:0x016d, B:64:0x0170, B:34:0x00ce, B:36:0x00db, B:38:0x00e4, B:40:0x00f0, B:43:0x00f8, B:44:0x00fc, B:46:0x010b, B:47:0x010e, B:17:0x003d, B:18:0x0042, B:19:0x0043), top: B:174:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:46:0x010b A[Catch: all -> 0x0035, Exception -> 0x00c1, TryCatch #2 {all -> 0x0035, blocks: (B:8:0x0020, B:11:0x002e, B:20:0x0049, B:24:0x00af, B:26:0x00b6, B:51:0x0156, B:55:0x0162, B:69:0x0177, B:71:0x018a, B:87:0x01b8, B:89:0x01c6, B:91:0x01cc, B:93:0x01d2, B:95:0x01db, B:97:0x01e1, B:99:0x01e7, B:101:0x01ed, B:103:0x01f6, B:105:0x01fc, B:107:0x0202, B:109:0x0208, B:111:0x0211, B:113:0x0217, B:115:0x021d, B:117:0x0223, B:119:0x022c, B:121:0x0232, B:123:0x023b, B:125:0x0275, B:63:0x016d, B:64:0x0170, B:34:0x00ce, B:36:0x00db, B:38:0x00e4, B:40:0x00f0, B:43:0x00f8, B:44:0x00fc, B:46:0x010b, B:47:0x010e, B:17:0x003d, B:18:0x0042, B:19:0x0043), top: B:174:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0156 A[Catch: all -> 0x0035, Exception -> 0x0171, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0035, blocks: (B:8:0x0020, B:11:0x002e, B:20:0x0049, B:24:0x00af, B:26:0x00b6, B:51:0x0156, B:55:0x0162, B:69:0x0177, B:71:0x018a, B:87:0x01b8, B:89:0x01c6, B:91:0x01cc, B:93:0x01d2, B:95:0x01db, B:97:0x01e1, B:99:0x01e7, B:101:0x01ed, B:103:0x01f6, B:105:0x01fc, B:107:0x0202, B:109:0x0208, B:111:0x0211, B:113:0x0217, B:115:0x021d, B:117:0x0223, B:119:0x022c, B:121:0x0232, B:123:0x023b, B:125:0x0275, B:63:0x016d, B:64:0x0170, B:34:0x00ce, B:36:0x00db, B:38:0x00e4, B:40:0x00f0, B:43:0x00f8, B:44:0x00fc, B:46:0x010b, B:47:0x010e, B:17:0x003d, B:18:0x0042, B:19:0x0043), top: B:174:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0174  */
    /* JADX WARN: Code duplicated, block: B:69:0x0177 A[Catch: all -> 0x0035, Exception -> 0x018e, TRY_ENTER, TryCatch #0 {Exception -> 0x018e, blocks: (B:69:0x0177, B:71:0x018a, B:87:0x01b8, B:89:0x01c6, B:91:0x01cc, B:93:0x01d2, B:95:0x01db, B:97:0x01e1, B:99:0x01e7, B:101:0x01ed, B:103:0x01f6, B:105:0x01fc, B:107:0x0202, B:109:0x0208, B:111:0x0211, B:113:0x0217, B:115:0x021d, B:117:0x0223, B:119:0x022c, B:121:0x0232, B:123:0x023b, B:43:0x00f8), top: B:171:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x018a A[Catch: all -> 0x0035, Exception -> 0x018e, TRY_LEAVE, TryCatch #0 {Exception -> 0x018e, blocks: (B:69:0x0177, B:71:0x018a, B:87:0x01b8, B:89:0x01c6, B:91:0x01cc, B:93:0x01d2, B:95:0x01db, B:97:0x01e1, B:99:0x01e7, B:101:0x01ed, B:103:0x01f6, B:105:0x01fc, B:107:0x0202, B:109:0x0208, B:111:0x0211, B:113:0x0217, B:115:0x021d, B:117:0x0223, B:119:0x022c, B:121:0x0232, B:123:0x023b, B:43:0x00f8), top: B:171:0x00f8 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public final boolean nyeBEo(H5Event h5Event, String str, String str2, MY3jR mY3jR) throws JSONException {
        String str3;
        ContainerType containerTypeANB31q;
        Pi.MY3jR archServiceProviderImpl;
        String strWtGiK9b;
        Pi.MY3jR archServiceProviderImpl2;
        String strNyeBEo;
        Pi.MY3jR archServiceProviderImpl3;
        String strFk0tr;
        Pi.MY3jR archServiceProviderImpl4;
        String strKOOHmYh;
        Yi.O5Z56VT6.MY3jR containerData;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN2;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI86;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN3;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI87;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN4;
        String strELbhX59K;
        String str4;
        File file;
        Uri uriOZ7qYn;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI88;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN5;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI89;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN6;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI810;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN7;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI811;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN8;
        byte[] bArrDecode;
        String strRJCQt16;
        OutputStream outputStreamOpenOutputStream;
        XHtY1tQ xHtY1tQ = this;
        FragmentActivity containerActivity = xHtY1tQ.getContainerActivity();
        if (containerActivity == null) {
            return false;
        }
        if (mY3jR == MY3jR.FILE) {
            xHtY1tQ.z3luKc();
        }
        try {
            try {
                int i10 = AAnYcst.eszJ2B0a[mY3jR.ordinal()];
                if (i10 == 1) {
                    strELbhX59K = Si.Lx1jI.eszJ2B0a.eLbhX59K();
                } else {
                    if (i10 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    strELbhX59K = Si.SFMiYa.eszJ2B0a.ivfTYNl();
                }
                String str5 = (String) net.one97.paytm.phoenix.util.IMpOqqn.eszJ2B0a.eszJ2B0a().get("." + str2);
                String str6 = new SimpleDateFormat(p497q7.SFMiYa.CST_ISSUE_DETAIL_DATE_FORMAT, Locale.getDefault()).format(new Date());
                Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                ContentResolver contentResolver = containerActivity.getContentResolver();
                Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", strELbhX59K + str6);
                contentValues.put("mime_type", str5);
                if (str5 != null) {
                    str4 = "PhoenixFileSharingPlugin";
                    containerTypeANB31q = null;
                    try {
                        if (StringsKt.startsWith$default(str5, "image", false, 2, (Object) null)) {
                            uriOZ7qYn = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                        }
                        try {
                            try {
                                try {
                                    bArrDecode = Base64.decode(str, 0);
                                    Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                                    if (uriOZ7qYn != null) {
                                        outputStreamOpenOutputStream = contentResolver.openOutputStream(uriOZ7qYn);
                                        try {
                                            if (outputStreamOpenOutputStream != null) {
                                                try {
                                                    xHtY1tQ.egsKh(outputStreamOpenOutputStream, bArrDecode);
                                                    Unit unit = Unit.INSTANCE;
                                                    CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                                                } catch (Throwable th2) {
                                                    try {
                                                        throw th2;
                                                    } catch (Throwable th3) {
                                                        CloseableKt.closeFinally(outputStreamOpenOutputStream, th2);
                                                        throw th3;
                                                    }
                                                }
                                            }
                                        } catch (Exception e10) {
                                            e = e10;
                                            if (mY3jR == MY3jR.FILE) {
                                                sMxPLer();
                                            }
                                            xHtY1tQ = this;
                                            net.one97.paytm.phoenix.core.AAnYcst.sendCustomErrorMessage$default(xHtY1tQ, h5Event, null, "invalid file data!", 2, null);
                                            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
                                            Pi.MY3jR archServiceProviderImpl5 = xHtY1tQ.getArchServiceProviderImpl();
                                            String strWtGiK9b2 = (archServiceProviderImpl5 == null || (mY3jRDUI811 = archServiceProviderImpl5.dUI84()) == null || (mY3jRQ1ORKN8 = mY3jRDUI811.q1ORKN()) == null) ? containerTypeANB31q : mY3jRQ1ORKN8.wtGiK9b();
                                            Pi.MY3jR archServiceProviderImpl6 = xHtY1tQ.getArchServiceProviderImpl();
                                            String strNyeBEo2 = (archServiceProviderImpl6 == null || (mY3jRDUI810 = archServiceProviderImpl6.dUI84()) == null || (mY3jRQ1ORKN7 = mY3jRDUI810.q1ORKN()) == null) ? containerTypeANB31q : mY3jRQ1ORKN7.nyeBEo();
                                            Pi.MY3jR archServiceProviderImpl7 = xHtY1tQ.getArchServiceProviderImpl();
                                            String strFk0tr2 = (archServiceProviderImpl7 == null || (mY3jRDUI89 = archServiceProviderImpl7.dUI84()) == null || (mY3jRQ1ORKN6 = mY3jRDUI89.q1ORKN()) == null) ? containerTypeANB31q : mY3jRQ1ORKN6.fk0tr();
                                            Pi.MY3jR archServiceProviderImpl8 = xHtY1tQ.getArchServiceProviderImpl();
                                            String strKOOHmYh2 = (archServiceProviderImpl8 == null || (mY3jRDUI88 = archServiceProviderImpl8.dUI84()) == null || (mY3jRQ1ORKN5 = mY3jRDUI88.q1ORKN()) == null) ? containerTypeANB31q : mY3jRQ1ORKN5.kOOHmYh();
                                            Yi.O5Z56VT6.MY3jR containerData2 = xHtY1tQ.getContainerData();
                                            HashMap mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(phoenixCommonUtils, "paytmShareFile Exception", strWtGiK9b2, strNyeBEo2, strFk0tr2, strKOOHmYh2, null, containerData2 != null ? containerData2.aNB31q() : containerTypeANB31q, 32, null);
                                            mapUTIfLNK0.put("errorMessage", e.getClass().getSimpleName());
                                            mapUTIfLNK0.put("customMessage", e.getMessage());
                                            phoenixCommonUtils.iQPti(containerActivity, mapUTIfLNK0);
                                            str3 = str4;
                                            try {
                                                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(str3, "invalid file data " + e.getMessage());
                                                return false;
                                            } catch (Exception e11) {
                                                e = e11;
                                            }
                                        }
                                    }
                                    if (uriOZ7qYn != null) {
                                        strRJCQt16 = xHtY1tQ.rJCQt16(mY3jR, new Pair(uriOZ7qYn, str5));
                                        xHtY1tQ.addDataInResult("success", Boolean.TRUE);
                                        if (strRJCQt16 != null) {
                                            xHtY1tQ.addDataInResult("message", strRJCQt16);
                                        }
                                    }
                                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(xHtY1tQ, h5Event, null, false, 6, null);
                                    return true;
                                } catch (Exception e12) {
                                    e = e12;
                                    containerTypeANB31q = null;
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        } catch (Exception e13) {
                            e = e13;
                            xHtY1tQ = this;
                            str3 = str4;
                            if (mY3jR == MY3jR.FILE) {
                                xHtY1tQ.sMxPLer();
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("message", "something went wrong!");
                            jSONObject.put("exception", e.getMessage());
                            xHtY1tQ.sendErrorWithCustomData(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, jSONObject);
                            PhoenixCommonUtils phoenixCommonUtils2 = PhoenixCommonUtils.eszJ2B0a;
                            archServiceProviderImpl = xHtY1tQ.getArchServiceProviderImpl();
                            if (archServiceProviderImpl != null) {
                                strWtGiK9b = containerTypeANB31q;
                            } else {
                                strWtGiK9b = containerTypeANB31q;
                            }
                            archServiceProviderImpl2 = xHtY1tQ.getArchServiceProviderImpl();
                            if (archServiceProviderImpl2 != null) {
                                strNyeBEo = containerTypeANB31q;
                            } else {
                                strNyeBEo = containerTypeANB31q;
                            }
                            archServiceProviderImpl3 = xHtY1tQ.getArchServiceProviderImpl();
                            if (archServiceProviderImpl3 != null) {
                                strFk0tr = containerTypeANB31q;
                            } else {
                                strFk0tr = containerTypeANB31q;
                            }
                            archServiceProviderImpl4 = xHtY1tQ.getArchServiceProviderImpl();
                            if (archServiceProviderImpl4 != null) {
                                strKOOHmYh = containerTypeANB31q;
                            } else {
                                strKOOHmYh = containerTypeANB31q;
                            }
                            containerData = xHtY1tQ.getContainerData();
                            if (containerData != null) {
                                containerTypeANB31q = containerData.aNB31q();
                            }
                            HashMap mapUTIfLNK1 = PhoenixCommonUtils.uTIfLNK0(phoenixCommonUtils2, "paytmShareFile Exception", strWtGiK9b, strNyeBEo, strFk0tr, strKOOHmYh, null, containerTypeANB31q, 32, null);
                            mapUTIfLNK1.put("errorMessage", e.getClass().getSimpleName());
                            mapUTIfLNK1.put("customMessage", e.getMessage());
                            phoenixCommonUtils2.iQPti(containerActivity, mapUTIfLNK1);
                            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(str3, "File corresponding to the uri does not exist " + e.getMessage());
                            return false;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        str3 = str4;
                        containerTypeANB31q = null;
                    }
                } else {
                    str4 = "PhoenixFileSharingPlugin";
                }
                if (str5 == null) {
                    if (str5 == null) {
                        containerTypeANB31q = null;
                        String strValueOf = String.valueOf(containerActivity.getExternalFilesDir(null));
                        file = new File(strValueOf);
                        if (!file.exists()) {
                            file.delete();
                        }
                        file.mkdirs();
                        File file2 = new File(strValueOf + "/" + strELbhX59K + "." + str2);
                        String packageName = containerActivity.getPackageName();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(packageName);
                        sb2.append(".provider");
                        uriOZ7qYn = FileProvider.oZ7qYn(containerActivity, sb2.toString(), file2);
                        bArrDecode = Base64.decode(str, 0);
                        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                        if (uriOZ7qYn != null) {
                            outputStreamOpenOutputStream = contentResolver.openOutputStream(uriOZ7qYn);
                            if (outputStreamOpenOutputStream != null) {
                                xHtY1tQ.egsKh(outputStreamOpenOutputStream, bArrDecode);
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                            }
                        }
                        if (uriOZ7qYn != null) {
                            strRJCQt16 = xHtY1tQ.rJCQt16(mY3jR, new Pair(uriOZ7qYn, str5));
                            xHtY1tQ.addDataInResult("success", Boolean.TRUE);
                            if (strRJCQt16 != null) {
                                xHtY1tQ.addDataInResult("message", strRJCQt16);
                            }
                        }
                        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(xHtY1tQ, h5Event, null, false, 6, null);
                        return true;
                    }
                    containerTypeANB31q = null;
                    if (StringsKt.startsWith$default(str5, "audio", false, 2, (Object) null)) {
                        uriOZ7qYn = contentResolver.insert(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, contentValues);
                    } else {
                        containerTypeANB31q = null;
                        String strValueOf2 = String.valueOf(containerActivity.getExternalFilesDir(null));
                        file = new File(strValueOf2);
                        if (!file.exists()) {
                            file.delete();
                        }
                        file.mkdirs();
                        File file3 = new File(strValueOf2 + "/" + strELbhX59K + "." + str2);
                        String packageName2 = containerActivity.getPackageName();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(packageName2);
                        sb3.append(".provider");
                        uriOZ7qYn = FileProvider.oZ7qYn(containerActivity, sb3.toString(), file3);
                    }
                    bArrDecode = Base64.decode(str, 0);
                    Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                    if (uriOZ7qYn != null) {
                        outputStreamOpenOutputStream = contentResolver.openOutputStream(uriOZ7qYn);
                        if (outputStreamOpenOutputStream != null) {
                            xHtY1tQ.egsKh(outputStreamOpenOutputStream, bArrDecode);
                            Unit unit3 = Unit.INSTANCE;
                            CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                        }
                    }
                    if (uriOZ7qYn != null) {
                        strRJCQt16 = xHtY1tQ.rJCQt16(mY3jR, new Pair(uriOZ7qYn, str5));
                        xHtY1tQ.addDataInResult("success", Boolean.TRUE);
                        if (strRJCQt16 != null) {
                            xHtY1tQ.addDataInResult("message", strRJCQt16);
                        }
                    }
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(xHtY1tQ, h5Event, null, false, 6, null);
                    return true;
                }
                containerTypeANB31q = null;
                if (StringsKt.startsWith$default(str5, "video", false, 2, (Object) null)) {
                    uriOZ7qYn = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
                } else if (str5 == null) {
                    containerTypeANB31q = null;
                    if (StringsKt.startsWith$default(str5, "audio", false, 2, (Object) null)) {
                        uriOZ7qYn = contentResolver.insert(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, contentValues);
                    } else {
                        containerTypeANB31q = null;
                        try {
                            String strValueOf3 = String.valueOf(containerActivity.getExternalFilesDir(null));
                            file = new File(strValueOf3);
                            if (!file.exists()) {
                                file.delete();
                            }
                            file.mkdirs();
                            File file4 = new File(strValueOf3 + "/" + strELbhX59K + "." + str2);
                            String packageName3 = containerActivity.getPackageName();
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(packageName3);
                            sb4.append(".provider");
                            uriOZ7qYn = FileProvider.oZ7qYn(containerActivity, sb4.toString(), file4);
                        } catch (Exception e15) {
                            e = e15;
                            str3 = str4;
                            if (mY3jR == MY3jR.FILE) {
                                xHtY1tQ.sMxPLer();
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("message", "something went wrong!");
                            jSONObject2.put("exception", e.getMessage());
                            xHtY1tQ.sendErrorWithCustomData(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, jSONObject2);
                            PhoenixCommonUtils phoenixCommonUtils3 = PhoenixCommonUtils.eszJ2B0a;
                            archServiceProviderImpl = xHtY1tQ.getArchServiceProviderImpl();
                            if (archServiceProviderImpl != null) {
                                strWtGiK9b = containerTypeANB31q;
                            } else {
                                strWtGiK9b = containerTypeANB31q;
                            }
                            archServiceProviderImpl2 = xHtY1tQ.getArchServiceProviderImpl();
                            if (archServiceProviderImpl2 != null) {
                                strNyeBEo = containerTypeANB31q;
                            } else {
                                strNyeBEo = containerTypeANB31q;
                            }
                            archServiceProviderImpl3 = xHtY1tQ.getArchServiceProviderImpl();
                            if (archServiceProviderImpl3 != null) {
                                strFk0tr = containerTypeANB31q;
                            } else {
                                strFk0tr = containerTypeANB31q;
                            }
                            archServiceProviderImpl4 = xHtY1tQ.getArchServiceProviderImpl();
                            if (archServiceProviderImpl4 != null) {
                                strKOOHmYh = containerTypeANB31q;
                            } else {
                                strKOOHmYh = containerTypeANB31q;
                            }
                            containerData = xHtY1tQ.getContainerData();
                            if (containerData != null) {
                                containerTypeANB31q = containerData.aNB31q();
                            }
                            HashMap mapUTIfLNK2 = PhoenixCommonUtils.uTIfLNK0(phoenixCommonUtils3, "paytmShareFile Exception", strWtGiK9b, strNyeBEo, strFk0tr, strKOOHmYh, null, containerTypeANB31q, 32, null);
                            mapUTIfLNK2.put("errorMessage", e.getClass().getSimpleName());
                            mapUTIfLNK2.put("customMessage", e.getMessage());
                            phoenixCommonUtils3.iQPti(containerActivity, mapUTIfLNK2);
                            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(str3, "File corresponding to the uri does not exist " + e.getMessage());
                            return false;
                        }
                    }
                } else {
                    containerTypeANB31q = null;
                    String strValueOf4 = String.valueOf(containerActivity.getExternalFilesDir(null));
                    file = new File(strValueOf4);
                    if (!file.exists()) {
                        file.delete();
                    }
                    file.mkdirs();
                    File file5 = new File(strValueOf4 + "/" + strELbhX59K + "." + str2);
                    String packageName4 = containerActivity.getPackageName();
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(packageName4);
                    sb5.append(".provider");
                    uriOZ7qYn = FileProvider.oZ7qYn(containerActivity, sb5.toString(), file5);
                }
                bArrDecode = Base64.decode(str, 0);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                if (uriOZ7qYn != null) {
                    outputStreamOpenOutputStream = contentResolver.openOutputStream(uriOZ7qYn);
                    if (outputStreamOpenOutputStream != null) {
                        xHtY1tQ.egsKh(outputStreamOpenOutputStream, bArrDecode);
                        Unit unit4 = Unit.INSTANCE;
                        CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                    }
                }
                if (uriOZ7qYn != null) {
                    strRJCQt16 = xHtY1tQ.rJCQt16(mY3jR, new Pair(uriOZ7qYn, str5));
                    xHtY1tQ.addDataInResult("success", Boolean.TRUE);
                    if (strRJCQt16 != null) {
                        xHtY1tQ.addDataInResult("message", strRJCQt16);
                    }
                }
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(xHtY1tQ, h5Event, null, false, 6, null);
                return true;
            } catch (Exception e16) {
                e = e16;
                str3 = "PhoenixFileSharingPlugin";
            }
        } catch (Throwable th5) {
            throw th5;
        }
        if (mY3jR == MY3jR.FILE) {
            xHtY1tQ.sMxPLer();
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("message", "something went wrong!");
        jSONObject3.put("exception", e.getMessage());
        xHtY1tQ.sendErrorWithCustomData(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, jSONObject3);
        PhoenixCommonUtils phoenixCommonUtils4 = PhoenixCommonUtils.eszJ2B0a;
        archServiceProviderImpl = xHtY1tQ.getArchServiceProviderImpl();
        if (archServiceProviderImpl != null || (mY3jRDUI87 = archServiceProviderImpl.dUI84()) == null || (mY3jRQ1ORKN4 = mY3jRDUI87.q1ORKN()) == null) {
            strWtGiK9b = containerTypeANB31q;
        } else {
            strWtGiK9b = mY3jRQ1ORKN4.wtGiK9b();
        }
        archServiceProviderImpl2 = xHtY1tQ.getArchServiceProviderImpl();
        if (archServiceProviderImpl2 != null || (mY3jRDUI86 = archServiceProviderImpl2.dUI84()) == null || (mY3jRQ1ORKN3 = mY3jRDUI86.q1ORKN()) == null) {
            strNyeBEo = containerTypeANB31q;
        } else {
            strNyeBEo = mY3jRQ1ORKN3.nyeBEo();
        }
        archServiceProviderImpl3 = xHtY1tQ.getArchServiceProviderImpl();
        if (archServiceProviderImpl3 != null || (mY3jRDUI85 = archServiceProviderImpl3.dUI84()) == null || (mY3jRQ1ORKN2 = mY3jRDUI85.q1ORKN()) == null) {
            strFk0tr = containerTypeANB31q;
        } else {
            strFk0tr = mY3jRQ1ORKN2.fk0tr();
        }
        archServiceProviderImpl4 = xHtY1tQ.getArchServiceProviderImpl();
        if (archServiceProviderImpl4 != null || (mY3jRDUI84 = archServiceProviderImpl4.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) == null) {
            strKOOHmYh = containerTypeANB31q;
        } else {
            strKOOHmYh = mY3jRQ1ORKN.kOOHmYh();
        }
        containerData = xHtY1tQ.getContainerData();
        if (containerData != null) {
            containerTypeANB31q = containerData.aNB31q();
        }
        HashMap mapUTIfLNK3 = PhoenixCommonUtils.uTIfLNK0(phoenixCommonUtils4, "paytmShareFile Exception", strWtGiK9b, strNyeBEo, strFk0tr, strKOOHmYh, null, containerTypeANB31q, 32, null);
        mapUTIfLNK3.put("errorMessage", e.getClass().getSimpleName());
        mapUTIfLNK3.put("customMessage", e.getMessage());
        phoenixCommonUtils4.iQPti(containerActivity, mapUTIfLNK3);
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(str3, "File corresponding to the uri does not exist " + e.getMessage());
        return false;
    }

    public final PhoenixDownloadManagerHelper oyaOvpOs() {
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl != null) {
            return new PhoenixDownloadManagerHelper(archServiceProviderImpl);
        }
        return null;
    }

    public final String rJCQt16(MY3jR mY3jR, Pair pair) throws JSONException {
        if (mY3jR == MY3jR.WHATSAPP) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhxWaShare", "deliverSharedFile whatsApp uri=" + pair.getFirst() + " mime=" + pair.getSecond());
        }
        int i10 = AAnYcst.eszJ2B0a[mY3jR.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            PhoenixDownloadManagerHelper phoenixDownloadManagerHelperOyaOvpOs = oyaOvpOs();
            if (phoenixDownloadManagerHelperOyaOvpOs != null) {
                return phoenixDownloadManagerHelperOyaOvpOs.gA0EO(pair);
            }
            return null;
        }
        PhoenixDownloadManagerHelper phoenixDownloadManagerHelperOyaOvpOs2 = oyaOvpOs();
        if (Intrinsics.areEqual(Si.Lx1jI.eszJ2B0a.eszJ2B0a(), "android.intent.action.VIEW")) {
            Uri uri = (Uri) pair.component1();
            String str = (String) pair.component2();
            if (phoenixDownloadManagerHelperOyaOvpOs2 != null) {
                FragmentActivity containerActivity = getContainerActivity();
                if (str == null) {
                    str = p497q7.SFMiYa.ACCEPT_VALUE;
                }
                phoenixDownloadManagerHelperOyaOvpOs2.jAM6dcNA(containerActivity, uri, str);
            }
        } else if (phoenixDownloadManagerHelperOyaOvpOs2 != null) {
            phoenixDownloadManagerHelperOyaOvpOs2.jdF33N(pair);
        }
        return null;
    }

    public final boolean rtsRj(H5Event h5Event, String str, String str2) throws JSONException {
        if (URLUtil.isHttpUrl(str)) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhxWaShare", "downloadAndShareWhatsAppFile reject http url=" + str);
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "http url not allowed!");
            return false;
        }
        if (!URLUtil.isValidUrl(str) || !Patterns.WEB_URL.matcher(str).matches()) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhxWaShare", "downloadAndShareWhatsAppFile reject invalid url=" + str);
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "invalid file url!");
            return false;
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhxWaShare", "downloadAndShareWhatsAppFile enqueue url=" + str + " type=" + str2);
        Si.SFMiYa.eszJ2B0a.zPJpxWz("android.intent.action.SEND");
        PhoenixDownloadManagerHelper phoenixDownloadManagerHelperOyaOvpOs = oyaOvpOs();
        if (phoenixDownloadManagerHelperOyaOvpOs == null) {
            return true;
        }
        PhoenixDownloadManagerHelper.ceTXybVl(phoenixDownloadManagerHelperOyaOvpOs, str, str2, null, null, 12, null);
        return true;
    }

    public final boolean wtGiK9b(H5Event h5Event, String str, String str2, MY3jR mY3jR) throws JSONException {
        H5Event h5Event2;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN2;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI86;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN3;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI87;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN4;
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            return false;
        }
        MY3jR mY3jR2 = MY3jR.FILE;
        if (mY3jR == mY3jR2) {
            z3luKc();
        }
        String strDecode = Uri.decode(Uri.parse(str).toString());
        try {
            String str3 = (String) net.one97.paytm.phoenix.util.IMpOqqn.eszJ2B0a.eszJ2B0a().get("." + str2);
            if (strDecode == null || str3 == null) {
                h5Event2 = h5Event;
                if (mY3jR == mY3jR2) {
                    try {
                        sMxPLer();
                    } catch (Exception e10) {
                        e = e10;
                    }
                }
                sendCustomErrorMessage(h5Event2, Fi.AAnYcst.UNKNOWN_ERROR, strDecode == null ? "Uri is null!" : "Mime Type is null!");
                return false;
            }
            String strRJCQt16 = rJCQt16(mY3jR, new Pair(Uri.parse(strDecode), str3));
            if (strRJCQt16 != null) {
                addDataInResult("message", strRJCQt16);
            }
            addDataInResult("success", Boolean.TRUE);
            try {
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
                return true;
            } catch (Exception e11) {
                e = e11;
                h5Event2 = h5Event;
            }
        } catch (Exception e12) {
            e = e12;
            h5Event2 = h5Event;
        }
        if (mY3jR == MY3jR.FILE) {
            sMxPLer();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("message", "something went wrong!");
        jSONObject.put("exception", e.getMessage());
        sendErrorWithCustomData(h5Event2, Fi.AAnYcst.UNKNOWN_ERROR, jSONObject);
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        String strWtGiK9b = (archServiceProviderImpl == null || (mY3jRDUI87 = archServiceProviderImpl.dUI84()) == null || (mY3jRQ1ORKN4 = mY3jRDUI87.q1ORKN()) == null) ? null : mY3jRQ1ORKN4.wtGiK9b();
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        String strNyeBEo = (archServiceProviderImpl2 == null || (mY3jRDUI86 = archServiceProviderImpl2.dUI84()) == null || (mY3jRQ1ORKN3 = mY3jRDUI86.q1ORKN()) == null) ? null : mY3jRQ1ORKN3.nyeBEo();
        Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
        String strFk0tr = (archServiceProviderImpl3 == null || (mY3jRDUI85 = archServiceProviderImpl3.dUI84()) == null || (mY3jRQ1ORKN2 = mY3jRDUI85.q1ORKN()) == null) ? null : mY3jRQ1ORKN2.fk0tr();
        Pi.MY3jR archServiceProviderImpl4 = getArchServiceProviderImpl();
        String strKOOHmYh = (archServiceProviderImpl4 == null || (mY3jRDUI84 = archServiceProviderImpl4.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) == null) ? null : mY3jRQ1ORKN.kOOHmYh();
        Yi.O5Z56VT6.MY3jR containerData = getContainerData();
        HashMap mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(phoenixCommonUtils, "paytmShareFile Exception", strWtGiK9b, strNyeBEo, strFk0tr, strKOOHmYh, null, containerData != null ? containerData.aNB31q() : null, 32, null);
        mapUTIfLNK0.put("errorMessage", e.getClass().getSimpleName());
        mapUTIfLNK0.put("customMessage", e.getMessage());
        phoenixCommonUtils.iQPti(containerActivity, mapUTIfLNK0);
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixFileSharingPlugin", "File corresponding to the uri does not exist " + e.getMessage());
        return false;
    }
}
