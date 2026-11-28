package net.one97.paytm.phoenix.plugin;

import android.webkit.URLUtil;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.download.FileDownloadError;
import net.one97.paytm.phoenix.provider.download.FileDownloadErrorCodesKt;
import net.one97.paytm.phoenix.provider.download.PhoenixFileDownloadProvider;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class WEiZIW extends net.one97.paytm.phoenix.core.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements PhoenixFileDownloadProvider.OnFileDeletedInterface {
        public final /* synthetic */ H5Event aXYSYCVY;

        public AAnYcst(H5Event h5Event) {
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.phoenix.provider.download.PhoenixFileDownloadProvider.OnFileDeletedInterface
        public void onFileDeletionOperationFinished(String str, boolean z10, FileDownloadError fileDownloadError) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            if (fileDownloadError == null) {
                jSONObject.put("success", "true");
            } else {
                jSONObject.put("success", SDKConstants.FALSE);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", fileDownloadError.getCode());
                jSONObject2.put("message", fileDownloadError.getMessage());
                jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, jSONObject2);
            }
            WEiZIW.this.jAM6dcNA(this.aXYSYCVY, jSONObject);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements PhoenixFileDownloadProvider.OnFileDownloadedInterface {
        public final /* synthetic */ H5Event aXYSYCVY;

        public MY3jR(H5Event h5Event) {
            this.aXYSYCVY = h5Event;
        }

        @Override // net.one97.paytm.phoenix.provider.download.PhoenixFileDownloadProvider.OnFileDownloadedInterface
        public void onDownloadOperationFinished(String str, String str2, String str3, FileDownloadError fileDownloadError) throws JSONException {
            WEiZIW.this.rJCQt16(this.aXYSYCVY, str, str3, str2, fileDownloadError);
        }
    }

    public WEiZIW() {
        super("paytmDownloadFile", "paytmGetFilePath", "paytmRemoveFile");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixFileDownloadProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixFileDownloadProvider phoenixFileDownloadProvider = (PhoenixFileDownloadProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixFileDownloadProvider != null) {
            String action$phoenix_release = event.getAction$phoenix_release();
            JSONObject params = event.getParams();
            String strOptString = params != null ? params.optString(HawkEyeUtils.FILE_NAME) : null;
            boolean zOptBoolean = params != null ? params.optBoolean("useExternalStorage") : false;
            FragmentActivity containerActivity = getContainerActivity();
            if (containerActivity == null) {
                return false;
            }
            if (strOptString != null && !StringsKt.isBlank(strOptString)) {
                if (action$phoenix_release != null) {
                    int iHashCode = action$phoenix_release.hashCode();
                    if (iHashCode == -1959423658) {
                        String str = strOptString;
                        boolean z10 = zOptBoolean;
                        if (action$phoenix_release.equals("paytmGetFilePath")) {
                            Object filePath = phoenixFileDownloadProvider.getFilePath(containerActivity, z10, str);
                            JSONObject jSONObject = new JSONObject();
                            if (filePath != null) {
                                jSONObject.put("filePath", filePath);
                                jSONObject.put("success", true);
                                jAM6dcNA(event, jSONObject);
                                return true;
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("code", 6);
                            jSONObject2.put("message", FileDownloadErrorCodesKt.FILE_NOT_FOUND_ERR_MSG);
                            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, jSONObject2);
                            jSONObject.put("success", false);
                            jAM6dcNA(event, jSONObject);
                        }
                    } else if (iHashCode == 991648801) {
                        String str2 = strOptString;
                        boolean z11 = zOptBoolean;
                        if (action$phoenix_release.equals("paytmRemoveFile")) {
                            phoenixFileDownloadProvider.enqueueFileRemoval(containerActivity, str2, z11, new AAnYcst(event));
                            return true;
                        }
                    } else if (iHashCode == 1836355045 && action$phoenix_release.equals("paytmDownloadFile")) {
                        String strOptString2 = params != null ? params.optString("fileDownloadUrl") : null;
                        if (strOptString2 == null || StringsKt.isBlank(strOptString2)) {
                            sendError(event, Fi.AAnYcst.INVALID_PARAM, "value empty!");
                            return false;
                        }
                        if (URLUtil.isHttpUrl(strOptString2)) {
                            sendCustomErrorMessage(event, Fi.AAnYcst.INVALID_PARAM, "http url not allowed!");
                            return false;
                        }
                        phoenixFileDownloadProvider.enqueueFileDownload(containerActivity, strOptString, strOptString2, zOptBoolean, new MY3jR(event));
                        return true;
                    }
                }
                return false;
            }
            sendError(event, Fi.AAnYcst.INVALID_PARAM, "value empty!");
        }
        return false;
    }

    public final void jAM6dcNA(H5Event h5Event, JSONObject jSONObject) throws JSONException {
        addDataInResult("data", jSONObject);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, true, 2, null);
    }

    public final void rJCQt16(H5Event h5Event, String str, String str2, String str3, FileDownloadError fileDownloadError) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            jSONObject.put(HawkEyeUtils.FILE_NAME, str);
        }
        if (str3 != null) {
            jSONObject.put("fileDownloadUrl", str3);
        }
        if (str2 != null) {
            jSONObject.put("filePath", str2);
        }
        if (fileDownloadError != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", fileDownloadError.getCode());
            jSONObject2.put("message", fileDownloadError.getMessage());
            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, jSONObject2);
            jSONObject.put("success", false);
        } else {
            jSONObject.put("success", true);
        }
        jAM6dcNA(h5Event, jSONObject);
    }
}
