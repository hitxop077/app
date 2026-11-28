package net.one97.storefront.client.internal;

import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J#\u0010\n\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lnet/one97/storefront/client/internal/HomeFluxActions;", "Lid/LNd998w;", "", "updateProfile", "()V", "updateProfileFlyout", "updateUPILitePill", "", SFConstants.PAGE_ID, "data", "updateHeaderReminder", "(Ljava/lang/String;Ljava/lang/String;)V", "refreshReminder", "(Ljava/lang/String;)V", "uniqueId", "popupTxnId", "Lkotlin/Function1;", "", "callback", "removeReminder", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Ljd/XbU7b;", CJRWalletConstants.REQUEST_CODE, "onActivityResultReplica", "(Ljd/XbU7b;)V", "viewTag", "itemTag", "refreshWidgetLocally", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface HomeFluxActions extends p259id.LNd998w {
    void onActivityResultReplica(p289jd.XbU7b requestCode);

    void refreshReminder(String data);

    void refreshWidgetLocally(String viewTag, String itemTag);

    void removeReminder(String uniqueId, String popupTxnId, Function1<? super Boolean, Unit> callback);

    void updateHeaderReminder(String pageId, String data);

    void updateProfile();

    void updateProfileFlyout();

    void updateUPILitePill();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void refreshWidgetLocally(HomeFluxActions homeFluxActions, String str, String str2) {
        }
    }
}
