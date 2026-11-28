package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.Observable;
import java.util.Observer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.TextScannerProvider;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class OkJT6HP extends net.one97.paytm.phoenix.core.AAnYcst {
    public final String njNibPNp;

    public OkJT6HP() {
        super("textScanner");
        this.njNibPNp = "::SCANNER_ANALYSIS_TIMEOUT::";
    }

    public static final void jAM6dcNA(OkJT6HP okJT6HP, TextScannerProvider textScannerProvider, H5Event h5Event, Observable observable, Object obj) {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableRtsRj;
        try {
            if (obj instanceof Intent) {
                net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                ycaGN.eszJ2B0a("textScannerLogs", "=== PROCESSING TEXT SCANNER RESULT ===");
                ycaGN.eszJ2B0a("textScannerLogs", "Intent received: " + obj);
                ycaGN.eszJ2B0a("textScannerLogs", "Intent extras: " + ((Intent) obj).getExtras());
                String strExtractScannedText = textScannerProvider.extractScannedText((Intent) obj);
                Double confidenceScore = textScannerProvider.getConfidenceScore((Intent) obj);
                ycaGN.eszJ2B0a("textScannerLogs", "Extracted text: '" + strExtractScannedText + "'");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Confidence: ");
                sb2.append(confidenceScore);
                ycaGN.eszJ2B0a("textScannerLogs", sb2.toString());
                if (strExtractScannedText != null && strExtractScannedText.length() != 0 && !strExtractScannedText.equals(okJT6HP.njNibPNp)) {
                    okJT6HP.addDataInResult("status", "success");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("text", strExtractScannedText);
                    if (confidenceScore != null) {
                        jSONObject.put("confidence", confidenceScore.doubleValue());
                    }
                    int intExtra = ((Intent) obj).getIntExtra("ATTEMPTED_COUNT", -1);
                    if (intExtra > 0) {
                        jSONObject.put("attempted", intExtra);
                    }
                    okJT6HP.addDataInResult("data", jSONObject);
                    ycaGN.eszJ2B0a("textScannerLogs", "Final response data: status=success, text=" + strExtractScannedText + ", confidence=" + confidenceScore);
                    JSONObject resultData = okJT6HP.getResultData();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Result being sent: ");
                    sb3.append(resultData);
                    ycaGN.eszJ2B0a("textScannerLogs", sb3.toString());
                    ycaGN.eszJ2B0a("textScannerLogs", "Text scan success: " + strExtractScannedText + " with confidence: " + confidenceScore);
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(okJT6HP, h5Event, null, true, 2, null);
                } else if (StringsKt.equals$default(strExtractScannedText, okJT6HP.njNibPNp, false, 2, null)) {
                    okJT6HP.addDataInResult("status", "failure");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", 11);
                    jSONObject2.put("message", "Timeout");
                    okJT6HP.addDataInResult(AddMoneyConstants.THIRD_PARTY_ERROR, jSONObject2);
                    ycaGN.eszJ2B0a("textScannerLogs", "No text found in scan result");
                    ycaGN.eszJ2B0a("textScannerLogs", "Error result being sent: " + okJT6HP.getResultData());
                    net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(okJT6HP, h5Event, null, true, 2, null);
                }
                ycaGN.eszJ2B0a("textScannerLogs", "=== END PROCESSING ===");
            } else if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                okJT6HP.addDataInResult("status", "failure");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 10);
                jSONObject3.put("message", "User cancelled");
                okJT6HP.addDataInResult(AddMoneyConstants.THIRD_PARTY_ERROR, jSONObject3);
                net.one97.paytm.phoenix.util.YcaGN ycaGN2 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                ycaGN2.eszJ2B0a("textScannerLogs", "Text scan cancelled by user");
                ycaGN2.eszJ2B0a("textScannerLogs", "Cancelled result being sent: " + okJT6HP.getResultData());
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(okJT6HP, h5Event, null, true, 2, null);
            } else {
                okJT6HP.addDataInResult("status", "failure");
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("code", 30);
                jSONObject4.put("message", "Text scan failed");
                okJT6HP.addDataInResult(AddMoneyConstants.THIRD_PARTY_ERROR, jSONObject4);
                net.one97.paytm.phoenix.util.YcaGN ycaGN3 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
                ycaGN3.eszJ2B0a("textScannerLogs", "Text scan failed: " + obj);
                ycaGN3.eszJ2B0a("textScannerLogs", "Error result being sent: " + okJT6HP.getResultData());
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(okJT6HP, h5Event, null, true, 2, null);
            }
        } catch (Exception e10) {
            net.one97.paytm.phoenix.util.YcaGN ycaGN4 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            ycaGN4.aXYSYCVY("textScannerLogs", "Error processing text scan result: " + e10.getMessage());
            okJT6HP.addDataInResult("status", "failure");
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("code", 40);
            jSONObject5.put("message", "Error processing scan result: " + e10.getMessage());
            okJT6HP.addDataInResult(AddMoneyConstants.THIRD_PARTY_ERROR, jSONObject5);
            ycaGN4.eszJ2B0a("textScannerLogs", "Exception result being sent: " + okJT6HP.getResultData());
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(okJT6HP, h5Event, null, true, 2, null);
        } finally {
            Pi.MY3jR archServiceProviderImpl = okJT6HP.getArchServiceProviderImpl();
            if (archServiceProviderImpl != null && (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) != null && (observableRtsRj = aAnYcstOZ7qYn.rtsRj()) != null) {
                observableRtsRj.deleteObservers();
            }
        }
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity != null) {
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = TextScannerProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            TextScannerProvider textScannerProvider = (TextScannerProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (textScannerProvider == null) {
                sendCustomErrorMessage(event, Fi.AAnYcst.FORBIDDEN, "No Implementation found for 'TextScannerProvider'");
                return false;
            }
            JSONObject params = event.getParams();
            String strOptString = params != null ? params.optString("func") : null;
            if (Intrinsics.areEqual(strOptString, "startTextScanning")) {
                return rtsRj(event, textScannerProvider, containerActivity);
            }
            if (Intrinsics.areEqual(strOptString, "checkAvailability")) {
                return mTWLV(event, textScannerProvider);
            }
            sendCustomErrorMessage(event, Fi.AAnYcst.INVALID_PARAM, "Invalid function name: " + strOptString);
        }
        return false;
    }

    public final boolean mTWLV(H5Event h5Event, TextScannerProvider textScannerProvider) throws JSONException {
        boolean zIsTextScannerAvailable = textScannerProvider.isTextScannerAvailable();
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("textScannerLogs", "Text scanner availability: " + zIsTextScannerAvailable);
        if (zIsTextScannerAvailable) {
            addDataInResult("status", "success");
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, true, 2, null);
            return true;
        }
        addDataInResult("status", "failure");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 12);
        jSONObject.put("message", "No text found");
        addDataInResult(AddMoneyConstants.THIRD_PARTY_ERROR, jSONObject);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, true, 2, null);
        return false;
    }

    public final void rJCQt16(Activity activity, final H5Event h5Event, final TextScannerProvider textScannerProvider) {
        Oi.AAnYcst aAnYcstOZ7qYn;
        Observable observableRtsRj;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl == null || (aAnYcstOZ7qYn = archServiceProviderImpl.oZ7qYn()) == null || (observableRtsRj = aAnYcstOZ7qYn.rtsRj()) == null) {
            return;
        }
        observableRtsRj.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.plugin.J91M57db
            @Override // java.util.Observer
            public final void update(Observable observable, Object obj) {
                OkJT6HP.jAM6dcNA(this.eszJ2B0a, textScannerProvider, h5Event, observable, obj);
            }
        });
    }

    public final boolean rtsRj(H5Event h5Event, TextScannerProvider textScannerProvider, Activity activity) throws JSONException {
        Integer intOrNull;
        String str;
        Exception e10;
        Ni.MY3jR mY3jREszJ2B0a;
        JSONObject params = h5Event.getParams();
        String strOptString = params != null ? params.optString("length") : null;
        String strOptString2 = params != null ? params.optString("scannerType") : null;
        String strOptString3 = params != null ? params.optString("title") : null;
        String strOptString4 = params != null ? params.optString("regex") : null;
        JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("help") : null;
        if (strOptString2 == null || strOptString2.length() == 0) {
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "scannerType is required");
            return false;
        }
        if (strOptString != null) {
            try {
                intOrNull = StringsKt.toIntOrNull(strOptString);
            } catch (Exception e11) {
                e10 = e11;
                str = "textScannerLogs";
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY(str, "Error starting text scanner: " + e10.getMessage());
                sendCustomErrorMessage(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Error starting text scanner: " + e10.getMessage());
                return false;
            }
        } else {
            intOrNull = null;
        }
        str = "textScannerLogs";
        try {
            Intent intentCreateTextScannerIntent = textScannerProvider.createTextScannerIntent(activity, strOptString2, strOptString3, intOrNull, strOptString4, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(p497q7.SFMiYa.KEY_CONTACT_IMAGEURL) : null, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("title") : null, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("subtitle") : null, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("link") : null);
            if (intentCreateTextScannerIntent == null) {
                sendCustomErrorMessage(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Failed to create text scanner intent");
                return false;
            }
            JSONObject params2 = h5Event.getParams();
            int iOptInt = params2 != null ? params2.optInt(CJRWalletConstants.REQUEST_CODE) : SDKConstants.REQUEST_LOCATION;
            rJCQt16(activity, h5Event, textScannerProvider);
            Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
            if (archServiceProviderImpl != null && (mY3jREszJ2B0a = archServiceProviderImpl.eszJ2B0a()) != null) {
                mY3jREszJ2B0a.yxejkub(intentCreateTextScannerIntent, iOptInt, "textScanner");
            }
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(str, "Text scanner started with type: " + strOptString2);
            return true;
        } catch (Exception e12) {
            e10 = e12;
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY(str, "Error starting text scanner: " + e10.getMessage());
            sendCustomErrorMessage(h5Event, Fi.AAnYcst.UNKNOWN_ERROR, "Error starting text scanner: " + e10.getMessage());
            return false;
        }
    }
}
