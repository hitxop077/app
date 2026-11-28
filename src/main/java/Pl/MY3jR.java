package Pl;

import android.content.Context;
import android.content.Intent;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: Pl.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public enum EnumC0159MY3jR {
        AuthActivity,
        WebViewActivity,
        ORDER_SUMMARY,
        AJRAutoAddMoneyCreate,
        AJRUpdateMessage,
        AJRRechargePaymentActivity,
        AJRCSTOrderIssues,
        ActiveSubscriptionActivity,
        AddNewAddress,
        AJRAutoAddMoney,
        AJRYoutubeVideoPlay,
        ORDER_HISTORY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC0159MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    Map getActivityMap();

    Intent getMainActivityIntent(Context context);
}
