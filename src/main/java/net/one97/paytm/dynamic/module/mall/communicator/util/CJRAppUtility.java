package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.media.ExifInterface;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Window;
import android.widget.TextView;
import com.paytm.network.model.CJRError;
import com.paytm.network.model.NetworkCustomError;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.communicator.helper.CJRDefaultRequestParam;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.UvR31Td;
import net.one97.storefront.utils.LogUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.AXWzg4r;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRAppUtility {
    private static String AUTHORIZATION_VALUE = null;
    public static final String IMAGE_FORMAT_WEBP = ".webp";
    public static final String NATIVE_MERCHANT_ID = "merchant_id";
    public static final String NATIVE_SDK_ENABLED = "nativeSdkEnabled";
    public static final String NATIVE_SDK_MID = "mid";
    public static final String NATIVE_SDK_ORDER_ID = "orderid";
    public static final String NATIVE_SDK_TRANSACTION_TOKEN = "txnToken";
    private static final String TAG = "CJRAppUtility";
    public static String TOKEN_TYPE = "tokenType";
    private static String VALUE_CLIENT = null;
    private static String VALUE_CLIENT_ID = null;
    private static String VALUE_CLIENT_SECRET_CODE = null;
    private static String VALUE_SITE_ID = null;
    private static String VALUE_USER_ID = null;
    public static String VERSION = "version";
    private static ProgressDialog mProgressDialog;

    public static String addAuthDefaultParams(String str) {
        String authDefaultParams = CJRDefaultRequestParam.getAuthDefaultParams();
        if (!TextUtils.isEmpty(str) && str.contains("?")) {
            authDefaultParams = "&" + authDefaultParams.substring(1);
        }
        return str + authDefaultParams;
    }

    public static String addDefaultParamsWithoutSSO(Context context, String str) {
        return addDefaultParamsWithoutSSO(context, str, false);
    }

    public static String addSSOTokenAndAddDefaultParams(Context context, String str) {
        return CJRDefaultRequestParam.getDefaultParamsForProductDetail(str, context);
    }

    public static HashMap<String, String> addSSOTokenInHeader(HashMap<String, String> map, Context context) {
        map.put("sso_token", O0DWnU.oZ7qYn(context));
        return map;
    }

    public static int calculateInSampleSize(BitmapFactory.Options options, int i10, int i11) {
        int iRound;
        int i12 = options.outHeight;
        int i13 = options.outWidth;
        if (i12 > i11 || i13 > i10) {
            iRound = Math.round(i12 / i11);
            int iRound2 = Math.round(i13 / i10);
            if (iRound >= iRound2) {
                iRound = iRound2;
            }
        } else {
            iRound = 1;
        }
        while ((i13 * i12) / (iRound * iRound) > i10 * i11 * 2) {
            iRound++;
        }
        return iRound;
    }

    public static boolean checkErrorCode(Context context, NetworkCustomError networkCustomError, String str) {
        String str2;
        if (context == null || networkCustomError == null) {
            return true;
        }
        String alertMessage = networkCustomError.getAlertMessage();
        if ("parsing_error".equalsIgnoreCase(alertMessage)) {
            return false;
        }
        String str3 = null;
        if (TextUtils.isEmpty(null) || TextUtils.isEmpty(null)) {
            CJRError displayError = getDisplayError(alertMessage);
            String title = displayError.getTitle();
            str2 = displayError.getMessage() + "(" + str + " | HTTP " + networkCustomError.getAlertMessage() + ")";
            str3 = title;
        } else {
            str2 = null;
        }
        if (alertMessage.equalsIgnoreCase(String.valueOf(503))) {
            launchContingency(context, str2, str3);
            return true;
        }
        showAlert(context, str3, str2);
        return true;
    }

    public static String compressImage(String str) throws Throwable {
        Bitmap bitmapCreateBitmap;
        Throwable th2;
        String str2;
        StringBuilder sb2;
        FileOutputStream fileOutputStream = null;
        if (str == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        File file = new File(str);
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int i10 = options.outHeight;
        int i11 = options.outWidth;
        if (i10 <= 0) {
            i10 = 1;
        }
        if (i11 <= 0) {
            i11 = 1;
        }
        float f10 = i11;
        float f11 = i10;
        float f12 = f10 / f11;
        if (f11 > 816.0f || f10 > 612.0f) {
            if (f12 < 0.75f) {
                i11 = (int) ((816.0f / f11) * f10);
                i10 = (int) 816.0f;
            } else {
                i10 = f12 > 0.75f ? (int) ((612.0f / f10) * f11) : (int) 816.0f;
                i11 = (int) 612.0f;
            }
        }
        options.inSampleSize = calculateInSampleSize(options, i11, i10);
        options.inJustDecodeBounds = false;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inTempStorage = new byte[SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE];
        try {
            bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        } catch (OutOfMemoryError e10) {
            LogUtils.d(TAG, "Exception occurred == " + e10.getMessage());
        }
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(i11, i10, Bitmap.Config.ARGB_8888);
        } catch (OutOfMemoryError e11) {
            LogUtils.d(TAG, "Exception occurred == " + e11.getMessage());
            bitmapCreateBitmap = null;
        }
        float f13 = i11;
        float f14 = f13 / options.outWidth;
        float f15 = i10;
        float f16 = f15 / options.outHeight;
        float f17 = f13 / 2.0f;
        float f18 = f15 / 2.0f;
        if (bitmapDecodeFile != null) {
            Matrix matrix = new Matrix();
            matrix.setScale(f14, f16, f17, f18);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.setMatrix(matrix);
            if (bitmapDecodeFile.getWidth() / 2 == 0 && bitmapDecodeFile.getHeight() / 2 == 0) {
                canvas.drawBitmap(bitmapDecodeFile, 0.0f, 0.0f, new Paint(2));
            } else if (bitmapDecodeFile.getWidth() / 2 == 0) {
                canvas.drawBitmap(bitmapDecodeFile, 0.0f, f18 - (bitmapDecodeFile.getHeight() / 2), new Paint(2));
            } else if (bitmapDecodeFile.getHeight() / 2 == 0) {
                canvas.drawBitmap(bitmapDecodeFile, f17 - (bitmapDecodeFile.getWidth() / 2), 0.0f, new Paint(2));
            } else {
                canvas.drawBitmap(bitmapDecodeFile, f17 - (bitmapDecodeFile.getWidth() / 2), f18 - (bitmapDecodeFile.getHeight() / 2), new Paint(2));
            }
            try {
                int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 0);
                Matrix matrix2 = new Matrix();
                if (attributeInt == 6) {
                    matrix2.postRotate(90.0f);
                } else if (attributeInt == 3) {
                    matrix2.postRotate(180.0f);
                } else if (attributeInt == 8) {
                    matrix2.postRotate(270.0f);
                }
                if (bitmapCreateBitmap != null) {
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix2, true);
                }
            } catch (IOException e12) {
                e12.getMessage();
            }
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                    if (bitmapCreateBitmap != null) {
                        try {
                            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream2);
                        } catch (FileNotFoundException e13) {
                            e = e13;
                            fileOutputStream = fileOutputStream2;
                            e.getMessage();
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e14) {
                                    e = e14;
                                    str2 = TAG;
                                    sb2 = new StringBuilder();
                                    sb2.append("Exception occurred == ");
                                    sb2.append(e.getMessage());
                                    LogUtils.d(str2, sb2.toString());
                                }
                            }
                            return str;
                        } catch (Throwable th3) {
                            th2 = th3;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream == null) {
                                throw th2;
                            }
                            try {
                                fileOutputStream.close();
                                throw th2;
                            } catch (IOException e15) {
                                LogUtils.d(TAG, "Exception occurred == " + e15.getMessage());
                                throw th2;
                            }
                        }
                    }
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e16) {
                        e = e16;
                        str2 = TAG;
                        sb2 = new StringBuilder();
                        sb2.append("Exception occurred == ");
                        sb2.append(e.getMessage());
                        LogUtils.d(str2, sb2.toString());
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (FileNotFoundException e17) {
                e = e17;
            }
        }
        return str;
    }

    public static void disableAlert() {
        AXWzg4r.dUI84();
    }

    public static int dpToPx(int i10) {
        try {
            return (int) (i10 * Resources.getSystem().getDisplayMetrics().density);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String formatNumber(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance(Locale.ENGLISH);
            decimalFormat.applyPattern("##,##,##,##,###.##");
            return decimalFormat.format(Float.parseFloat(str));
        } catch (Exception unused) {
            return new DecimalFormat("##,##,##,##,###.##").format(Float.parseFloat(str));
        }
    }

    public static String getAuthorizationValue() {
        return AUTHORIZATION_VALUE;
    }

    public static String getClient() {
        return VALUE_CLIENT;
    }

    public static String getClientId() {
        return VALUE_CLIENT_ID;
    }

    public static String getClientSecret() {
        return VALUE_CLIENT_SECRET_CODE;
    }

    public static CJRError getDisplayError(String str) {
        String string;
        String string2;
        int iIntValue = 0;
        Context applicationContext = JarvisHelper.getApplicationContext();
        CJRError cJRError = new CJRError();
        str.getClass();
        switch (str) {
            case "parsing_error":
                string = applicationContext.getString(R.string.error_data_display);
                string2 = applicationContext.getString(R.string.parse_error);
                break;
            case "network_error":
            case "timeout_error":
                string = applicationContext.getString(R.string.network_error_heading);
                string2 = applicationContext.getString(R.string.network_error_message);
                break;
            case "unknown_error":
                string = applicationContext.getString(R.string.error_title_inconvenience);
                string2 = applicationContext.getString(R.string.error_msg_default);
                break;
            default:
                try {
                    iIntValue = Integer.valueOf(str).intValue();
                    break;
                } catch (NumberFormatException unused) {
                }
                string = applicationContext.getString(R.string.error_title_inconvenience);
                if (iIntValue != 400) {
                    if (iIntValue == 404) {
                        string2 = applicationContext.getString(R.string.error_msg_404);
                    } else if (iIntValue == 408) {
                        string2 = applicationContext.getString(R.string.error_msg_408);
                    } else if (iIntValue == 429) {
                        string2 = applicationContext.getString(R.string.error_msg_429);
                    } else if (iIntValue == 500) {
                        string2 = applicationContext.getString(R.string.error_msg_500);
                    } else if (iIntValue == 503) {
                        string2 = applicationContext.getString(R.string.error_msg_503);
                    } else {
                        string2 = applicationContext.getString(R.string.error_msg_default);
                    }
                    break;
                } else {
                    string2 = applicationContext.getString(R.string.error_msg_400);
                    break;
                }
                break;
        }
        cJRError.setTitle(string);
        cJRError.setMessage(string2);
        return cJRError;
    }

    public static String getEmail(Context context) {
        return MallSecuredPrefUtil.getPref(context.getApplicationContext()).bsO5Vo("email", "", true);
    }

    public static String getFirstName(Context context) {
        return MallSecuredPrefUtil.getPref(context.getApplicationContext()).bsO5Vo("first name", "", true);
    }

    public static String getLastName(Context context) {
        return MallSecuredPrefUtil.getPref(context.getApplicationContext()).bsO5Vo("last name", "", true);
    }

    public static int getOSVersion() {
        return Build.VERSION.SDK_INT;
    }

    public static String getProfilePicParentPath(Context context) {
        if (context == null) {
            return null;
        }
        return SFMiYa.USER_PROFILE_PIC_BASE_PATH + context.getPackageName();
    }

    public static int getScreenWidth(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (activity == null || activity.isFinishing()) {
            return 0;
        }
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static String getSiteId() {
        return VALUE_SITE_ID;
    }

    public static String getUserId() {
        return VALUE_USER_ID;
    }

    public static void handleError(Activity activity, NetworkCustomError networkCustomError, String str, Bundle bundle, String str2) {
        if (activity == null || activity.isFinishing() || networkCustomError == null) {
            return;
        }
        if (networkCustomError.getStatusCode() == 401 || networkCustomError.getStatusCode() == 403) {
            handleErrorCall(activity, str, bundle);
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (str2.contains(MallKeyValueManager.getInstance().getString(CJRConstants.GTM_KEY_AUTH) + "")) {
            reportError(activity, networkCustomError, SFMiYa.AUTH_ERROR_MAIL);
            return;
        }
        if (!str2.contains(MallKeyValueManager.getInstance().getString(CJRConstants.GTM_KEY_BASE_URL_KYC) + "")) {
            if (!str2.contains(MallKeyValueManager.getInstance().getString(CJRConstants.GTM_KEY_BASE_URL_GOLDEN_GATE) + "")) {
                if (str2.contains(MallKeyValueManager.getInstance().getString(CJRConstants.GTM_KEY_WALLET) + "")) {
                    reportError(activity, networkCustomError, SFMiYa.WALLET_ERROR_MAIL);
                    return;
                }
                return;
            }
        }
        reportError(activity, networkCustomError, "error.kyc@paytm.com");
    }

    private static void handleErrorCall(Activity activity, String str, Bundle bundle) {
        UvR31Td.uTIfLNK0(activity, null, str, bundle, false);
    }

    public static void initPostVerifyNativePGFlow(CJRRechargePayment cJRRechargePayment, Intent intent) {
        String string;
        if (!isNativePGEnabled(cJRRechargePayment)) {
            intent.putExtra("price", cJRRechargePayment.getmPGParams().get("txnAmount"));
            intent.putExtra("nativeSdkEnabled", false);
            return;
        }
        try {
            string = new JSONObject(cJRRechargePayment.getmPGParams().get("txnAmount")).getString("value");
        } catch (JSONException e10) {
            e10.getMessage();
            string = null;
        }
        intent.putExtra("price", string);
        intent.putExtra("txnToken", cJRRechargePayment.getmTxnToken());
        intent.putExtra("mid", cJRRechargePayment.getMID());
        intent.putExtra("merchant_id", cJRRechargePayment.getMID());
        intent.putExtra("orderid", cJRRechargePayment.getOrderId());
        intent.putExtra("nativeSdkEnabled", true);
    }

    public static boolean isNativePGEnabled(CJRRechargePayment cJRRechargePayment) {
        return "1".equalsIgnoreCase(cJRRechargePayment.isNativeEnabled());
    }

    public static boolean isNetworkAvailable(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return false;
        }
        return activeNetworkInfo.isConnected();
    }

    public static boolean isPaytmMallSmartLinkUrl(String str) {
        return str.startsWith("http://pytm.ml") || str.startsWith("https://pytm.ml");
    }

    public static boolean isPaytmSmartLinkUrl(String str) {
        return str.startsWith("http://m.p-y.tm") || str.startsWith("https://m.p-y.tm") || str.startsWith("https://p-y.tm") || str.startsWith("http://p-y.tm");
    }

    public static boolean isUserSignedIn(Context context) {
        return !TextUtils.isEmpty(CJRServerUtility.getSSOToken(context));
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[SYNTHETIC] */
    public static String loadStringFromAsset(Context context, String str) throws Throwable {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        String str2;
        StringBuilder sb2;
        BufferedReader bufferedReader2 = null;
        string = null;
        string = null;
        String string = null;
        bufferedReader2 = null;
        try {
            StringBuilder sb3 = new StringBuilder();
            inputStreamReader = new InputStreamReader(context.getAssets().open(str));
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb3.append(line);
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader2 = bufferedReader;
                            if (bufferedReader2 != null) {
                                try {
                                    bufferedReader2.close();
                                } catch (IOException e10) {
                                    LogUtils.d(TAG, "Exception occurred == " + e10.getMessage());
                                }
                            }
                            if (inputStreamReader != null) {
                                throw th;
                            }
                            try {
                                inputStreamReader.close();
                                throw th;
                            } catch (IOException e11) {
                                LogUtils.d(TAG, "Exception occurred == " + e11.getMessage());
                                throw th;
                            }
                        }
                    } catch (IOException e12) {
                        e = e12;
                        LogUtils.e(TAG, e.getMessage(), e);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e13) {
                                LogUtils.d(TAG, "Exception occurred == " + e13.getMessage());
                            }
                        }
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (IOException e14) {
                                e = e14;
                                str2 = TAG;
                                sb2 = new StringBuilder();
                                sb2.append("Exception occurred == ");
                                sb2.append(e.getMessage());
                                LogUtils.d(str2, sb2.toString());
                            }
                        }
                    }
                }
                bufferedReader.close();
                string = sb3.toString();
                try {
                    bufferedReader.close();
                } catch (IOException e15) {
                    LogUtils.d(TAG, "Exception occurred == " + e15.getMessage());
                }
                try {
                    inputStreamReader.close();
                } catch (IOException e16) {
                    e = e16;
                    str2 = TAG;
                    sb2 = new StringBuilder();
                    sb2.append("Exception occurred == ");
                    sb2.append(e.getMessage());
                    LogUtils.d(str2, sb2.toString());
                }
            } catch (IOException e17) {
                e = e17;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                if (inputStreamReader != null) {
                    throw th;
                }
                inputStreamReader.close();
                throw th;
            }
        } catch (IOException e18) {
            e = e18;
            bufferedReader = null;
            inputStreamReader = null;
        } catch (Throwable th4) {
            th = th4;
            inputStreamReader = null;
        }
        return string;
    }

    public static void log(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        CJRAppCommonUtility.log(str, str2);
    }

    public static boolean openOSWebClient(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return false;
        }
        if (str.toLowerCase().startsWith(SFMiYa.EMAIL_URI_PREFIX_FOR_INTENT)) {
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setData(Uri.parse(str));
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
            }
            return true;
        }
        if (str.startsWith(SFMiYa.CALL_URI_CONSTANT_PREFIX)) {
            context.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(str)));
            return true;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("url_open");
        if (TextUtils.isEmpty(queryParameter) || !queryParameter.equalsIgnoreCase("ext_browser")) {
            return false;
        }
        context.startActivity(new Intent("android.intent.action.VIEW", uri));
        return true;
    }

    public static String postRequestBodyForV2() {
        return JarvisHelper.postRequestBodyForV2();
    }

    public static String remove(String str, char c10) {
        if (TextUtils.isEmpty(str) || str.indexOf(c10) == -1) {
            return str;
        }
        char[] charArray = str.toCharArray();
        int i10 = 0;
        for (char c11 : charArray) {
            if (c11 != c10) {
                charArray[i10] = c11;
                i10++;
            }
        }
        return new String(charArray, 0, i10);
    }

    public static void removeProgressDialog() {
        try {
            ProgressDialog progressDialog = mProgressDialog;
            if (progressDialog == null || !progressDialog.isShowing()) {
                return;
            }
            mProgressDialog.dismiss();
            mProgressDialog = null;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private static void reportError(Activity activity, NetworkCustomError networkCustomError, String str) {
        PGzD6265.wtGiK9b(activity, networkCustomError, str);
    }

    public static void saveReferrer(Context context, String str) {
        C6.AAnYcst pref = MallSecuredPrefUtil.getPref(context.getApplicationContext());
        if (TextUtils.isEmpty(str)) {
            return;
        }
        pref.wtGiK9b("referrer", str, true);
    }

    public static void setRobotoLightFont(TextView textView) {
        if (textView == null) {
            return;
        }
        if (getOSVersion() >= 14) {
            textView.setTypeface(Typeface.create("sans-serif-light", 0));
        } else {
            textView.setTypeface(null, 0);
        }
    }

    public static void setRobotoMediumFont(TextView textView) {
        if (textView == null) {
            return;
        }
        if (getOSVersion() >= 14) {
            textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        } else {
            textView.setTypeface(null, 0);
        }
    }

    public static void setStatusBarColor(Activity activity, int i10, boolean z10) {
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        Window window = activity.getWindow();
        window.setStatusBarColor(i10);
        if (z10) {
            window.getDecorView().setSystemUiVisibility(8192);
        }
    }

    public static void setValuesInConstants(Map<String, String> map) {
        VALUE_SITE_ID = map.get(CJRConstants.SITE_ID);
        VALUE_CLIENT_ID = map.get("client_id");
        VALUE_CLIENT_SECRET_CODE = map.get(CJRConstants.SECRET_CODE);
        AUTHORIZATION_VALUE = map.get(CJRConstants.AUTHORIZATION_VALUE);
        VALUE_USER_ID = map.get(CJRConstants.USER_ID);
        VALUE_CLIENT = map.get(CJRConstants.CLIENT);
    }

    public static void showAlert(Context context, String str, String str2) {
        showAlert(context, str, str2, false);
    }

    public static void showDataDisplayError(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        String string = context.getResources().getString(R.string.message_error_data_display);
        if (!TextUtils.isEmpty(str)) {
            string = string + "(" + str + ")";
        }
        if (!TextUtils.isEmpty(str2) && !str2.equalsIgnoreCase("-1")) {
            string = string + "| Http Code " + str2;
        }
        showAlert(context, context.getResources().getString(R.string.error_data_display), string);
    }

    public static void showProgressDialog(Activity activity, String str) {
        if (activity == null) {
            return;
        }
        ProgressDialog progressDialog = mProgressDialog;
        if (progressDialog == null || !progressDialog.isShowing()) {
            SafeProgressDialog safeProgressDialog = new SafeProgressDialog(activity);
            mProgressDialog = safeProgressDialog;
            try {
                safeProgressDialog.setProgressStyle(0);
                mProgressDialog.setMessage(str);
                mProgressDialog.setCancelable(false);
                mProgressDialog.setCanceledOnTouchOutside(false);
                mProgressDialog.show();
            } catch (IllegalArgumentException e10) {
                e10.getMessage();
            } catch (Exception unused) {
            }
        }
    }

    public static String addDefaultParamsWithoutSSO(Context context, String str, boolean z10) {
        return CJRDefaultRequestParam.getDefaultParamsForProductDetailWithoutSSO(str, context, z10);
    }

    public static void showAlert(Context context, String str, String str2, boolean z10) {
        showAlert(context, str, str2, z10, false);
    }

    public static void showAlert(Context context, String str, String str2, boolean z10, boolean z11) {
        if (context == null || str2 == null) {
            return;
        }
        String sSOToken = CJRServerUtility.getSSOToken(context);
        if (!TextUtils.isEmpty(sSOToken)) {
            String str3 = "/" + sSOToken;
            if (str2.contains(str3)) {
                str2 = str2.replace(str3, "");
            }
        }
        String cartID = CJRServerUtility.getCartID();
        if (!TextUtils.isEmpty(cartID)) {
            String str4 = "/" + cartID;
            if (str2.contains(str4)) {
                str2 = str2.replace(str4, "");
            }
        }
        AXWzg4r.zPJpxWz(context, str, str2);
    }

    public static void showProgressDialog(Activity activity, String str, Boolean bool, Boolean bool2) {
        if (activity == null) {
            return;
        }
        ProgressDialog progressDialog = mProgressDialog;
        if (progressDialog == null || !progressDialog.isShowing()) {
            SafeProgressDialog safeProgressDialog = new SafeProgressDialog(activity);
            mProgressDialog = safeProgressDialog;
            try {
                safeProgressDialog.setProgressStyle(0);
                mProgressDialog.setMessage(str);
                mProgressDialog.setCancelable(bool.booleanValue());
                mProgressDialog.setCanceledOnTouchOutside(bool2.booleanValue());
                mProgressDialog.show();
            } catch (IllegalArgumentException e10) {
                e10.getMessage();
            } catch (Exception unused) {
            }
        }
    }

    private static void launchContingency(Context context, String str, String str2) {
    }
}
