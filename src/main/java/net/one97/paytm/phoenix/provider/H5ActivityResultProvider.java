package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.exoplayer2.OTtpwH;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.gson.JsonObject;
import com.paytmbank.kych5.providers.KycActivityResultHelper;
import com.paytmbank.payments.h5.providers.BankActivityResultHelper;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.util.HashMap;
import java.util.Objects;
import net.one97.paytm.landingpage.utils.croptool.CropImage;
import net.one97.paytm.oauth.h5.AliKj1I;
import net.one97.paytm.oauth.h5.JmXmcSi;
import net.one97.paytm.passbook.search.activity.SearchTransactionHistory;
import net.one97.paytm.phoenix.plugin.PaytmPhoenixGetUpiIntentApps;
import net.one97.paytm.utils.O0DWnU;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class H5ActivityResultProvider implements PhoenixActivityResultProvider {
    private static final String TAG = "H5ActivityResultProvider";
    private String responseText = "response";

    private String getSignInResult(Task<GoogleSignInAccount> task) {
        try {
            return getStringBuilder((GoogleSignInAccount) task.yxejkub(ApiException.class));
        } catch (ApiException e10) {
            return "failed code=" + e10.getStatusCode();
        }
    }

    private static String getStringBuilder(GoogleSignInAccount googleSignInAccount) {
        String strQLLw0g = googleSignInAccount.qLLw0g();
        String strYxejkub = googleSignInAccount.yxejkub();
        String strZlPyDfl = googleSignInAccount.zlPyDfl();
        Uri uriAB0u11 = googleSignInAccount.aB0u11();
        String strMtvoSHYx = googleSignInAccount.mtvoSHYx();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("displayName", strQLLw0g);
            jSONObject.put("familyName", strYxejkub);
            jSONObject.put("tokenID", strZlPyDfl);
            jSONObject.put("photoUrl", uriAB0u11 != null ? uriAB0u11.toString() : null);
            jSONObject.put("serverAuthCode", strMtvoSHYx);
            jSONObject.toString();
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    public Object getBankResult(Context context, int i10, int i11, Intent intent) {
        return BankActivityResultHelper.INSTANCE.isHandledByBank(context, i10, i11, intent);
    }

    public Object getKycResult(Context context, int i10, int i11, Intent intent) {
        return KycActivityResultHelper.INSTANCE.isHandledByBank(context, i10, i11, intent);
    }

    public void informStatus(JSONObject jSONObject, Context context) {
        Bundle bundle = H5NavigationClassProvider.karzaBundle;
        if (bundle == null || jSONObject == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("event_category", "KYC-WorkFlow");
        map.put("event_action", "okyc_xml_downloaded_android_consumer");
        String string = bundle.getString("vertical");
        String string2 = bundle.getString("uniqueId");
        if (string2 != null && !string2.isEmpty()) {
            string2 = string + "_" + string2;
        }
        map.put("event_label", string2);
        String string3 = bundle.getString(p497q7.SFMiYa.FAV_PRODUCT_ID);
        map.put("event_label2", Long.valueOf(System.currentTimeMillis()));
        map.put("event_label3", string3);
        try {
            if (TextUtils.isEmpty(jSONObject.getString("zipFileBase64"))) {
                map.put("event_label4", "FAIL");
            } else {
                map.put("event_label4", "SUCCESS");
            }
            String string4 = jSONObject.getString("message");
            if (!TextUtils.isEmpty(string4)) {
                map.put("event_label5", string4);
            }
            String string5 = jSONObject.getString("code");
            if (!TextUtils.isEmpty(string5)) {
                map.put("event_label6", string5);
            }
            net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, (Activity) context);
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:173:0x022c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0236  */
    @Override // net.one97.paytm.phoenix.provider.PhoenixActivityResultProvider
    public Object onActivityResult(Context context, Oi.MY3jR mY3jR, int i10, int i11, Intent intent) {
        String stringExtra;
        Objects.toString(intent);
        if (i10 == 1094) {
            AliKj1I.jAM6dcNA(i11, intent, context);
        } else {
            if (i10 != 1095) {
                if (i10 == 1221) {
                    return O0DWnU.oZ7qYn(context);
                }
                if (i10 != 1222) {
                    if (i10 != 2801 && i10 != 2802) {
                        switch (i10) {
                            case 11:
                                return net.one97.paytm.phoenix.util.U080F.aXYSYCVY(intent);
                            case 110:
                                if (intent != null && intent.getExtras().containsKey("email")) {
                                    return intent.getExtras().getString("email");
                                }
                                break;
                            case 1010:
                                if (intent != null) {
                                    return intent.getStringExtra("payload");
                                }
                                if (intent != null && intent.hasExtra("payload")) {
                                    return intent.getStringExtra("payload");
                                }
                                if (intent != null) {
                                    return intent.getStringExtra(SMGb.rRclkpAjR);
                                }
                                return (intent != null || (stringExtra = intent.getStringExtra(this.responseText)) == null) ? "" : stringExtra;
                            case 2018:
                                return Boolean.valueOf(net.one97.paytm.recharge.AliKj1I.eszJ2B0a.osx7Pl0E(i11 == -1));
                            case 2112:
                                if (intent != null) {
                                }
                                break;
                            case OTtpwH.ERROR_CODE_PARSING_CONTAINER_MALFORMED /* 3001 */:
                                if (intent != null && intent.hasExtra("orderId")) {
                                    return intent.getStringExtra("orderId");
                                }
                                break;
                            case p497q7.SFMiYa.REQUEST_SET_PASSCODE_BANK /* 4444 */:
                                if (intent != null) {
                                    return intent.getStringExtra("payload");
                                }
                                if (intent != null) {
                                    return intent.getStringExtra(SMGb.rRclkpAjR);
                                }
                                if (intent != null) {
                                }
                                break;
                            case SearchTransactionHistory.SEARCH_REQUEST_CODE /* 9001 */:
                                if (intent != null && intent.hasExtra("payload")) {
                                    try {
                                        return new JSONObject(intent.getStringExtra("payload"));
                                    } catch (Exception e10) {
                                        Ac.HicDZW.zDWsfFRp(e10);
                                    }
                                }
                                break;
                            case 9901:
                                if (intent != null) {
                                    if (intent.hasExtra(AddMoneyConstants.KEY_ADDMONEY_STATUS)) {
                                        return intent.getStringExtra(AddMoneyConstants.KEY_ADDMONEY_STATUS);
                                    }
                                    return intent.hasExtra(this.responseText) ? intent.getStringExtra(this.responseText) : "";
                                }
                                break;
                            case 10021:
                                return Boolean.valueOf(intent != null ? intent.getBooleanExtra("status", false) : false);
                            case 50001:
                            case 90011:
                                JsonObject jsonObject = new JsonObject();
                                if (intent != null) {
                                    String stringExtra2 = intent.getStringExtra("status");
                                    if (stringExtra2 == null) {
                                        stringExtra2 = intent.getStringExtra("Status");
                                    }
                                    jsonObject.addProperty(PMConstants.IS_TRANSACTION_DONE, Boolean.valueOf(-1 == i11 && "SUCCESS".equalsIgnoreCase(stringExtra2)));
                                } else {
                                    jsonObject.addProperty(PMConstants.IS_TRANSACTION_DONE, Boolean.FALSE);
                                }
                                PaytmPhoenixGetUpiIntentApps.njNibPNp.jAM6dcNA(jsonObject);
                                return "";
                            default:
                                switch (i10) {
                                    case 1014:
                                        if (intent != null) {
                                            return intent.getStringExtra(SMGb.rRclkpAjR);
                                        }
                                        if (intent != null) {
                                        }
                                        break;
                                    case 1015:
                                        if (intent != null) {
                                            if (intent.hasExtra("payload")) {
                                                return intent.getStringExtra("payload");
                                            }
                                            return null;
                                        }
                                        break;
                                    case 1016:
                                        if (intent != null) {
                                            if (intent.hasExtra("payload")) {
                                                return intent.getStringExtra("payload");
                                            }
                                            return null;
                                        }
                                        break;
                                    case 1017:
                                        return (intent == null || !intent.getExtras().containsKey("barCodeResult")) ? Boolean.FALSE : intent.getStringExtra("barCodeResult");
                                    default:
                                        switch (i10) {
                                            case 1224:
                                                break;
                                            case 1225:
                                                return i11 == -1 ? "Success" : "Failed";
                                            case 1226:
                                            case 1227:
                                            case 1228:
                                                JSONObject jSONObject = new JSONObject();
                                                if (intent != null) {
                                                    try {
                                                        if (intent.hasExtra("order_id")) {
                                                            jSONObject.put("order_id", intent.getStringExtra("order_id"));
                                                        }
                                                        if (intent.hasExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL)) {
                                                            jSONObject.put(p497q7.SFMiYa.EXTRA_IS_CANCEL, intent.getBooleanExtra(p497q7.SFMiYa.EXTRA_IS_CANCEL, false));
                                                        }
                                                        if (intent.hasExtra("From")) {
                                                            jSONObject.put("From", intent.getStringExtra("From"));
                                                        }
                                                    } catch (Exception e11) {
                                                        try {
                                                            jSONObject.put("status", i11);
                                                        } catch (JSONException unused) {
                                                            e11.getMessage();
                                                        }
                                                    }
                                                    break;
                                                }
                                                return jSONObject.toString();
                                            case 1229:
                                                JSONObject jSONObject2 = new JSONObject();
                                                if (intent != null && intent.getExtras() != null) {
                                                    Bundle extras = intent.getExtras();
                                                    try {
                                                        for (String str : extras.keySet()) {
                                                            jSONObject2.put(str, JSONObject.wrap(extras.get(str)));
                                                        }
                                                        if (i11 == -1) {
                                                            jSONObject2.put("result", "Success");
                                                        } else {
                                                            jSONObject2.put("result", "Failed");
                                                        }
                                                    } catch (Exception e12) {
                                                        e12.getMessage();
                                                    }
                                                }
                                                informStatus(jSONObject2, context);
                                                return jSONObject2.toString();
                                            default:
                                                switch (i10) {
                                                    case 1232:
                                                        if (i11 == -1 && intent != null) {
                                                            JSONObject jSONObjectEszJ2B0a = new net.one97.paytm.phoenix.util.GU39Hcg().eszJ2B0a(context, intent);
                                                            return jSONObjectEszJ2B0a.length() > 0 ? jSONObjectEszJ2B0a : Boolean.FALSE;
                                                        }
                                                    case 1231:
                                                        if (intent == null || intent.getParcelableExtra("CROP_IMAGE_EXTRA_RESULT") == null) {
                                                            PhoenixCropperProviderImpl.INSTANCE.setData(null);
                                                        } else {
                                                            PhoenixCropperProviderImpl.INSTANCE.setData((CropImage.ActivityResult) intent.getParcelableExtra("CROP_IMAGE_EXTRA_RESULT"));
                                                        }
                                                        break;
                                                    case 1233:
                                                        if (intent != null) {
                                                            JSONObject jSONObject3 = new JSONObject();
                                                            try {
                                                                jSONObject3.put("signInResult", getSignInResult(com.google.android.gms.auth.api.signin.MY3jR.zDWsfFRp(intent)));
                                                                jSONObject3.toString();
                                                                return jSONObject3.toString();
                                                            } catch (JSONException e13) {
                                                                e13.getMessage();
                                                            }
                                                        }
                                                        return null;
                                                    default:
                                                        switch (i10) {
                                                            case 7701:
                                                                return Boolean.valueOf(i11 == -1);
                                                            case 7702:
                                                                return Boolean.valueOf(i11 == -1);
                                                            case 7703:
                                                                return Boolean.valueOf(i11 == -1);
                                                            case 7704:
                                                            case 7705:
                                                            case 7706:
                                                                return intent;
                                                        }
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    } else {
                        JmXmcSi.eszJ2B0a.uYRSwDm(i10, i11, intent);
                    }
                } else if (intent != null) {
                    return intent.getStringExtra("uploadResponse");
                }
                if (intent != null && intent.getData() != null) {
                    Cursor cursorQuery = context.getContentResolver().query(intent.getData(), null, null, null, null);
                    if (cursorQuery != null && cursorQuery.moveToFirst() && "1".equalsIgnoreCase(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("has_phone_number")))) {
                        try {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("data1"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("name", string2);
                            jSONObject4.put("mobile", string);
                            cursorQuery.close();
                            return jSONObject4.toString();
                        } catch (Exception e14) {
                            e14.getMessage();
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
                return "";
            }
            AliKj1I.rJCQt16(i11, intent, context);
        }
        Object bankResult = getBankResult(context, i10, i11, intent);
        if (bankResult != null) {
            return bankResult;
        }
        Object kycResult = getKycResult(context, i10, i11, intent);
        if (kycResult != null) {
            return kycResult;
        }
        return null;
    }
}
