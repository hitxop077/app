package net.one97.paytm.moneytransfer;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.upi.transaction.common.models.MTSFAccountDetail;
import net.one97.paytm.upi.transaction.common.models.MTUpiProfile;
import net.one97.paytm.utils.CPitRVD;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import net.one97.storefront.modal.SFVerticalErrorModel;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MoneyTransferSFImplProvider {
    public static final MoneyTransferSFImplProvider eszJ2B0a = new MoneyTransferSFImplProvider();

    public final JsonObject aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strBsO5Vo = mY3jR.eszJ2B0a(applicationContext).bsO5Vo("profile_sf_cache", "", false);
        if (strBsO5Vo == null || StringsKt.isBlank(strBsO5Vo)) {
            return null;
        }
        return (JsonObject) new Gson().fromJson(strBsO5Vo, JsonObject.class);
    }

    public final Item eLbhX59K(MTSFAccountDetail mTSFAccountDetail) {
        Item item = new Item();
        item.setmId(mTSFAccountDetail.getOrderID());
        item.setmTitle(mTSFAccountDetail.getDisplayText());
        item.setmImageUrl(mTSFAccountDetail.getLogoUrl());
        item.setmAltImageUrl("");
        item.setUrlType("embed");
        item.setUrl(mTSFAccountDetail.getDeepLink());
        item.setmSource("MT");
        item.setmItemId(Long.valueOf(Long.parseLong(mTSFAccountDetail.getOrderID())));
        item.setmGaCategory(mTSFAccountDetail.getCategory());
        return item;
    }

    public final void eszJ2B0a(Context context, JsonObject jsonObject) {
        if (zDWsfFRp(jsonObject)) {
            return;
        }
        CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.eszJ2B0a(applicationContext).wtGiK9b("profile_sf_cache", new Gson().toJson((JsonElement) jsonObject), false);
    }

    public final MTUpiProfile ivfTYNl(Context context, JsonObject jsonObject) {
        if (jsonObject == null) {
            return null;
        }
        try {
            return (MTUpiProfile) new Gson().fromJson(jsonObject, new TypeToken<MTUpiProfile>() { // from class: net.one97.paytm.moneytransfer.MoneyTransferSFImplProvider$parseResponse$1$myType$1
            }.getType());
        } catch (Exception unused) {
            MoneyTransferSFImplProvider moneyTransferSFImplProvider = eszJ2B0a;
            return moneyTransferSFImplProvider.ivfTYNl(context, moneyTransferSFImplProvider.aXYSYCVY(context));
        }
    }

    public final void osx7Pl0E(Context context, String verticalMethod, JsonObject jsonObject, IVerticalCallbackListener callbackListener) {
        ArrayList<MTSFAccountDetail> bankList;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalMethod, "verticalMethod");
        Intrinsics.checkNotNullParameter(callbackListener, "callbackListener");
        JsonObject jsonObjectAXYSYCVY = zDWsfFRp(jsonObject) ? aXYSYCVY(context) : jsonObject;
        if (jsonObjectAXYSYCVY != null) {
            ArrayList arrayList = new ArrayList();
            MTUpiProfile mTUpiProfileIvfTYNl = eszJ2B0a.ivfTYNl(context, jsonObjectAXYSYCVY);
            if (mTUpiProfileIvfTYNl != null && (bankList = mTUpiProfileIvfTYNl.getBankList()) != null) {
                int i10 = 0;
                for (Object obj : bankList) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(eszJ2B0a.eLbhX59K((MTSFAccountDetail) obj));
                    i10 = i11;
                }
            }
            MoneyTransferSFImplProvider moneyTransferSFImplProvider = eszJ2B0a;
            if (!moneyTransferSFImplProvider.zDWsfFRp(jsonObject)) {
                moneyTransferSFImplProvider.eszJ2B0a(context, jsonObject);
            }
            callbackListener.onSuccess(arrayList);
        }
        if (jsonObjectAXYSYCVY == null) {
            callbackListener.onError(new SFVerticalErrorModel("Data not avail.", null, null, new Throwable(), 6, null));
        }
    }

    public final boolean zDWsfFRp(JsonObject jsonObject) {
        return jsonObject == null || jsonObject.size() == 0;
    }
}
