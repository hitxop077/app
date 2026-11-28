package net.one97.paytm.nativesdk.emiSubvention.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import java.text.DecimalFormat;
import java.util.ArrayList;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.aio.emi_subvention.models.EmiSubventionInfo;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.EmiAmount;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.emiSubvention.models.PlanDetail;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.listeners.SetOnEmiClickListener;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheetParent;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiUtil {
    public static final int EMI_PLAN_REQUEST_CODE = 2048;
    private static final String TAG = "EmiUtil";

    public static EmiSubventionInfo createEmiSubventionInfoObject(String str, double d10, Object obj) {
        return new EmiSubventionInfo(str, new EmiAmount(String.valueOf(new DecimalFormat("#.00").format(d10)), "INR"), obj);
    }

    public static void fetchTenures(BankData bankData, ISubventionProvider.IBankTenureListener iBankTenureListener, ArrayList<PaymentIntent> arrayList) {
        fetchTenuresWithOffers(bankData, iBankTenureListener, arrayList, null);
    }

    public static void fetchTenuresWithOffers(BankData bankData, ISubventionProvider.IBankTenureListener iBankTenureListener, ArrayList<PaymentIntent> arrayList, ApplyPromoResponse.PaymentOffer paymentOffer) {
        String json = OfferPromoUtils.isOfferValid(paymentOffer) ? new Gson().toJson(paymentOffer) : null;
        JSONObject jSONObject = TextUtils.isEmpty(json) ? null : getJSONObject(json);
        if (DirectPaymentBL.getInstance().getSubventionProvider() != null) {
            DirectPaymentBL.getInstance().getSubventionProvider().fetchTenures(bankData, arrayList, jSONObject, iBankTenureListener);
        }
    }

    public static String getItemAmountWithOffer(String str, String str2, double d10) {
        if (d10 != 0.0d) {
            try {
                double d11 = AmountFormatUtils.parseDouble(str2);
                return AmountFormatUtils.getDoubleFormaAmount(d11 - (d10 * (d11 / AmountFormatUtils.parseDouble(str))));
            } catch (Exception e10) {
                LogUtility.e(TAG, "EmiUtil Exception: " + e10.getMessage());
            }
        }
        return str2;
    }

    public static JSONObject getJSONObject(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return null;
        } catch (Exception e11) {
            LogUtility.printStackTrace(TAG, e11);
            return null;
        }
    }

    public static String getPriceAmountWithOffer(String str, double d10) {
        return d10 != 0.0d ? AmountFormatUtils.getDoubleFormaAmount(AmountFormatUtils.parseDouble(str) - d10) : str;
    }

    public static String getSubventionAmountWithOffer(String str, String str2, double d10) {
        if (d10 == 0.0d) {
            return str2;
        }
        double d11 = AmountFormatUtils.parseDouble(str2);
        return AmountFormatUtils.getDoubleFormaAmount(d11 - ((d10 / AmountFormatUtils.parseDouble(str)) * d11));
    }

    public static double getTotalInstantDiscount(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has(SDKConstants.KEY_TOTAL_INSTANT_DISCOUNT)) {
            return 0.0d;
        }
        try {
            return jSONObject.getDouble(SDKConstants.KEY_TOTAL_INSTANT_DISCOUNT);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return 0.0d;
        }
    }

    public static boolean isAuthError(PaytmSDKRequestClient.ApiResponseError apiResponseError) {
        int statusCode = apiResponseError != null ? apiResponseError.getStatusCode() : 0;
        return statusCode == 401 || statusCode == 403 || statusCode == 410;
    }

    public static void showBottomSheet(Context context, String str, Double d10, String str2) {
        if (DirectPaymentBL.getInstance().getSubventionProvider() != null) {
            DirectPaymentBL.getInstance().getSubventionProvider().showBottomSheet(context, str, d10, str2);
        }
    }

    public static void showErrorPopup(Activity activity, String str, String str2) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            final Dialog dialog = new Dialog(activity);
            dialog.setContentView(R.layout.error_bank_screen_popup);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            dialog.setCancelable(false);
            dialog.setCanceledOnTouchOutside(false);
            TextView textView = (TextView) dialog.findViewById(R.id.txt_emi_availbale);
            TextView textView2 = (TextView) dialog.findViewById(R.id.otherEmiTxt);
            String string = activity.getString(R.string.pg_emi_not_available_msg);
            String string2 = activity.getString(R.string.pg_emi_unavailable_msg);
            if (TextUtils.isEmpty(str)) {
                str = string;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = string2;
            }
            textView.setText(str);
            textView2.setText(str2);
            ((Button) dialog.findViewById(R.id.errorButton)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    dialog.dismiss();
                }
            });
            dialog.show();
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public static EmiDetailsBottomSheetParent startEmiPlanActivity(Context context, BankData bankData, String str, String str2, ArrayList<PaymentIntent> arrayList, ApplyPromoResponse.PaymentOffer paymentOffer, int i10, boolean z10, String str3, String str4, SetOnEmiClickListener setOnEmiClickListener) {
        EmiDetailsBottomSheetParent emiDetailsBottomSheetParent = EmiDetailsBottomSheetParent.getInstance(bankData, str, arrayList, paymentOffer, i10, z10, setOnEmiClickListener, str2, str3, str4);
        emiDetailsBottomSheetParent.show(((AppCompatActivity) context).getSupportFragmentManager(), EmiDetailsBottomSheetParent.class.getSimpleName());
        return emiDetailsBottomSheetParent;
    }

    public static void validateEMIPlan(String str, String str2, PlanDetail planDetail, ArrayList<PaymentIntent> arrayList, ISubventionProvider.IBankValidator iBankValidator, ApplyPromoResponse.PaymentOffer paymentOffer) {
        if (DirectPaymentBL.getInstance().getSubventionProvider() != null) {
            String json = OfferPromoUtils.isOfferValid(paymentOffer) ? new Gson().toJson(paymentOffer) : null;
            DirectPaymentBL.getInstance().getSubventionProvider().validateTenure(str, str2, planDetail, iBankValidator, arrayList, TextUtils.isEmpty(json) ? null : getJSONObject(json));
        }
    }
}
