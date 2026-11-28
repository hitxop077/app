package com.paytm.paymentsettings.common.data;

import android.app.Activity;
import android.content.Context;
import java.util.HashMap;
import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/paytm/paymentsettings/common/data/PaymentSettingsCallBacks;", "", "sendCustomGtmEventWithMap", "", "key", "", Item.CTA_URL_TYPE_MAP, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "context", "Landroid/content/Context;", "showSessionTimeoutAlert", "activity", "Landroid/app/Activity;", "paymentsettings_debug"}, k = 1, mv = {1, 1, 16})
public interface PaymentSettingsCallBacks {
    void sendCustomGtmEventWithMap(String key, HashMap<String, String> map, Context context);

    void showSessionTimeoutAlert(Activity activity);
}
