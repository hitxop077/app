package net.one97.paytm.phoenix.provider;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\bf\u0018\u00002\u00020\u0001JM\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0002\u0010\u0010J.\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H&J\u001c\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\bH&J\u001a\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001b\u001a\u00020\bH&J\u001c\u0010\u001e\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eH&J\"\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u000eH&¨\u0006\""}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixShowPaymentModesProvider;", "", "openPromoPayOptionsBottomSheet", "", "verticalName", "", "mid", "context", "Landroid/content/Context;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "amount", "", "payMethodResponse", "Lorg/json/JSONObject;", "verifyResponseData", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Ljava/lang/Double;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "secondVerifySuccess", "payMethodResponseJson", "verifyResponseDataJson", "verifyResponseCart", "shouldExcludeClearPromoStep", "", "secondVerifyError", AddMoneyConstants.THIRD_PARTY_ERROR, "errorIdentifier", "resetStep", "activity", "showPromoList", "obj", "promoListVerifyCompleted", "clearPromoCode", p497q7.SFMiYa.PUSH_RECHARGE_PROMO, "success", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixShowPaymentModesProvider {
    void clearPromoCode(String promo, boolean success, JSONObject error);

    void openPromoPayOptionsBottomSheet(String verticalName, String mid, Context context, FragmentManager fragmentManager, Double amount, JSONObject payMethodResponse, JSONObject verifyResponseData);

    void promoListVerifyCompleted(JSONObject obj, JSONObject error);

    void resetStep(Context activity);

    void secondVerifyError(String error, String errorIdentifier);

    void secondVerifySuccess(JSONObject payMethodResponseJson, JSONObject verifyResponseDataJson, JSONObject verifyResponseCart, boolean shouldExcludeClearPromoStep);

    void showPromoList(JSONObject obj, Context activity);
}
