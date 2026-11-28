package net.one97.paytm.passbook;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.passbook.utility.RNKsLmd;
import p537ri.Instrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: net.one97.paytm.passbook.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C1718MY3jR {
        public static /* synthetic */ void aXYSYCVY(MY3jR mY3jR, Context context, String str, WeakReference weakReference, FragmentActivity fragmentActivity, rh.RFQ3AA8.AAnYcst aAnYcst, ViewGroup viewGroup, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPassbookAdBanner");
            }
            if ((i10 & 32) != 0) {
                viewGroup = null;
            }
            mY3jR.setPassbookAdBanner(context, str, weakReference, fragmentActivity, aAnYcst, viewGroup);
        }

        public static /* synthetic */ void eLbhX59K(MY3jR mY3jR, String str, CJRCommonNetworkCall.VerticalId verticalId, QLaNltKD qLaNltKD, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: syncLatestTransactions");
            }
            if ((i10 & 4) != 0) {
                qLaNltKD = null;
            }
            mY3jR.syncLatestTransactions(str, verticalId, qLaNltKD);
        }

        public static /* synthetic */ void eszJ2B0a(MY3jR mY3jR, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fireUthHawkeyeEvent");
            }
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            if ((i10 & 4) != 0) {
                str3 = null;
            }
            if ((i10 & 8) != 0) {
                str4 = null;
            }
            if ((i10 & 16) != 0) {
                str5 = null;
            }
            if ((i10 & 32) != 0) {
                str6 = null;
            }
            if ((i10 & 64) != 0) {
                str7 = null;
            }
            if ((i10 & 128) != 0) {
                str8 = null;
            }
            mY3jR.fireUthHawkeyeEvent(str, str2, str3, str4, str5, str6, str7, str8);
        }
    }

    void PassbookRecentEntriesComposable(String str, p773zh.RFQ3AA8 rfq3aa8, Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, int i10);

    void cancelPassbookSyncWorker();

    long currentTimeMillis();

    void deleteAllEntriesOfPPSDataFromUthRecords();

    void deleteUthCacheData(boolean z10);

    void deleteUthCacheDataExceptPPSDataFailureCases(boolean z10);

    void fireChatForSplitDeeplink(Double d10, String str, String str2, Context context);

    void fireDeeplink(String str, Activity activity);

    void fireUthHawkeyeEvent(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8);

    Context getApplicationContext();

    String getApplicationId();

    boolean getBooleanFromGTM(String str, boolean z10);

    String getBuildType();

    int getIntFromGTM(String str, int i10);

    String getLocalisedString(Context context, String str);

    Object getPostpaidBalance(String str, Continuation continuation);

    p773zh.RFQ3AA8 getRecentStateGenerator(int i10, FragmentActivity fragmentActivity);

    String getStringFromGTM(String str, String str2);

    kotlinx.coroutines.flow.HicDZW getTransactionsAsPagingData(String str, String str2, boolean z10, String str3, CJRCommonNetworkCall.VerticalId verticalId);

    ZKBAd getUpiPassbookCTAsBanner(Context context);

    void getUserName(Context context, RNKsLmd.MY3jR mY3jR);

    String getUserStage();

    ContextWrapper getWrapedContextWithRestring(Context context);

    void initPassbookSyncManager();

    boolean isAllDataFetchedInBackground();

    boolean isDarkModeEnabled();

    Object isUpiLiteBinded(Continuation continuation);

    boolean isUpiLiteSupported();

    boolean isUserWhitelistedForBackgroundSync();

    void logAdditionalNetworkLog(String str, String str2, String str3);

    String maskSensitiveInfo(String str);

    void offlinePendingStatusCheck(String str, String str2);

    void openCSTOrderIssueUsingCstPojo(AppCompatActivity appCompatActivity, String str);

    void openChatProfile(Context context, ChatPayeeUser chatPayeeUser, MPCChatSourceTracker mPCChatSourceTracker);

    net.one97.paytm.passbook.passbookupiinteractor.MY3jR passbookUpiInteraction();

    CJRCommonNetworkCall.VerticalId passbookVerticalId();

    void publishDeletedOfflineTxn(List list);

    void sendNewCustomPulseEventsWithMultipleLabel(Context context, String str, String str2, ArrayList arrayList, String str3, String str4, String str5);

    void setPassbookAdBanner(Context context, String str, WeakReference weakReference, FragmentActivity fragmentActivity, rh.RFQ3AA8.AAnYcst aAnYcst, ViewGroup viewGroup);

    void showCheckBalanceBioAuthActivation(FragmentActivity fragmentActivity, Instrument gU39Hcg, Function1 function1);

    void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11);

    IDClkQ0 subscribeToPPSEvent();

    void syncLatestTransactions(String str, CJRCommonNetworkCall.VerticalId verticalId, QLaNltKD qLaNltKD);

    void triggerDeeplink(String str, Context context);

    Object upiLiteBalance(Continuation continuation);
}
