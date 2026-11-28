package Nn;

import Fi.RFQ3AA8;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final C0129MY3jR njNibPNp = new C0129MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Fi.AAnYcst.values().length];
            try {
                iArr[Fi.AAnYcst.NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Fi.AAnYcst.INVALID_PARAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Fi.AAnYcst.UNKNOWN_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Fi.AAnYcst.FORBIDDEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: renamed from: Nn.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0129MY3jR {
        public /* synthetic */ C0129MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0129MY3jR() {
        }
    }

    public MY3jR() {
        super("sendFirebaseEvent");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext) || !isValidParam(event)) {
            return true;
        }
        yxejkub(event);
        return true;
    }

    public final String mTWLV(Fi.AAnYcst aAnYcst) {
        int i10 = AAnYcst.eszJ2B0a[aAnYcst.ordinal()];
        if (i10 == 1) {
            return "Not implemented!";
        }
        if (i10 == 2) {
            return "Invalid parameter!";
        }
        if (i10 != 3) {
            return i10 != 4 ? "None error!" : "Forbidden!";
        }
        return "Unknown error!";
    }

    public final String rJCQt16() {
        return "paytmnotifications-4f440";
    }

    public final void yxejkub(H5Event h5Event) throws JSONException {
        String strOptString;
        Iterator<String> itKeys;
        if (Intrinsics.areEqual(h5Event.getBridgeName(), "sendFirebaseEvent")) {
            JSONObject params = h5Event.getParams();
            if (params != null && (strOptString = params.optString(SFMiYa.KEY_EVENT_NAME)) != null) {
                if (strOptString.length() <= 0) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    try {
                        Bundle bundle = new Bundle();
                        JSONObject params2 = h5Event.getParams();
                        JSONObject jSONObjectOptJSONObject = params2 != null ? params2.optJSONObject("data") : null;
                        if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                Object objOpt = jSONObjectOptJSONObject.opt(next);
                                if (objOpt instanceof String) {
                                    bundle.putString(next, (String) objOpt);
                                } else if (objOpt instanceof Integer) {
                                    bundle.putInt(next, ((Number) objOpt).intValue());
                                } else if (objOpt instanceof Boolean) {
                                    bundle.putBoolean(next, ((Boolean) objOpt).booleanValue());
                                } else if (objOpt instanceof Double) {
                                    bundle.putDouble(next, ((Number) objOpt).doubleValue());
                                } else if (objOpt instanceof Long) {
                                    bundle.putLong(next, ((Number) objOpt).longValue());
                                }
                            }
                        }
                        bundle.putString("firebase_id", rJCQt16());
                        CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
                        bundle.putString(SFMiYa.CUSTOMER_ID_KEY, Lx1jI.mdZSo(companion.aXYSYCVY()));
                        FirebaseAnalytics.getInstance(companion.aXYSYCVY()).aXYSYCVY(strOptString, bundle);
                        addDataInResult("success", Boolean.TRUE);
                        sendSuccessResult(h5Event, null, false);
                        return;
                    } catch (Exception e10) {
                        addDataInResult("success", Boolean.FALSE);
                        Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
                        addDataInResult(AddMoneyConstants.THIRD_PARTY_ERROR, Integer.valueOf(aAnYcst.ordinal()));
                        addDataInResult("message", mTWLV(aAnYcst));
                        addDataInResult("customMessage", String.valueOf(e10.getMessage()));
                        sendSuccessResult(h5Event, null, false);
                        return;
                    }
                }
            }
            addDataInResult("success", Boolean.FALSE);
            Fi.AAnYcst aAnYcst2 = Fi.AAnYcst.INVALID_PARAM;
            addDataInResult(AddMoneyConstants.THIRD_PARTY_ERROR, Integer.valueOf(aAnYcst2.ordinal()));
            addDataInResult("message", mTWLV(aAnYcst2));
            addDataInResult("customMessage", "Please pass the valid input json");
            sendSuccessResult(h5Event, null, false);
        }
    }
}
