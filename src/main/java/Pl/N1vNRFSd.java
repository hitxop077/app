package Pl;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.common.entity.CJRItem;
import net.one97.paytm.common.entity.CJRPGTokenList;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener;
import net.one97.paytm.nativesdk.common.listeners.NativeSDKListener;
import net.one97.paytm.nativesdk.orflow.interfaces.OnPromoActivityDestroyListener;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.widgets.blueprints.SFWidget;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface N1vNRFSd {
    void checkDeepLinking(Context context, String str);

    boolean checkErrorCode(Context context, Exception exc);

    void clearNativeSdkHelper();

    void clearRiskData();

    void dropBreadCrumb(String str, String str2);

    void fetchWalletToken(Context context, Ml.MY3jR mY3jR);

    Context getApplicationContext();

    String getBankAuthPasscodeRSA();

    String getCartID(Context context);

    HashMap getCategoryIdUrl();

    HashMap getCategoryIdUrlType();

    void getCstOrderIssueIntent(Context context, Bundle bundle);

    CJRHomePageItem getDeepLinkDataItem(Context context, String str);

    Fragment getFJRGoldSubscriptionListFragment();

    CJRFrequentOrderList getFrequentOrderList();

    long getFrequentOrderListLastUpdatedTime();

    Map getHeader(Context context);

    RecyclerView.GU39Hcg getHomeFragmentWidgetAdapter(p298jm.AAnYcst aAnYcst, FragmentActivity fragmentActivity, CJRHomePageV2 cJRHomePageV2, String str, RecyclerView recyclerView, CJRItem cJRItem, View view, p298jm.N1vNRFSd n1vNRFSd, IGAHandlerListener iGAHandlerListener, boolean z10);

    Intent getIntent(String str, Context context, CJRHomePageItem cJRHomePageItem);

    String getPgToken(CJRPGTokenList cJRPGTokenList);

    boolean getPicassoIsInMemory();

    View getPostTxnCashBackView(FragmentActivity fragmentActivity, Integer num, String str, int i10, String str2, String str3, List list, SFWidget sFWidget);

    CJRHomePageV2 getRechargeHomePageTabs();

    String getResourceId(Context context);

    String getRistJsonData();

    String getSSOToken(Context context);

    String getStoreFrontAdApiBody(Context context);

    void getUpdatedCstOrderIssueIntent(Activity activity, Bundle bundle, DuA2vx duA2vx);

    String getWalletSSOToken(Context context);

    long getWalletTokenExpireTime(Context context);

    ContextWrapper getWrapedContextWithRestring(Context context);

    void handleError(Activity activity, Exception exc, String str, Bundle bundle, boolean z10);

    void initializeNativeSdkHelper(Activity activity, NativeSDKListener nativeSDKListener);

    void initiateTransaction(Intent intent, int i10);

    boolean isBuildTypeStaging();

    void launchDeelink(Context context, String str, CJRHomePageItem cJRHomePageItem);

    void loadPage(Context context, String str, IJRDataModel iJRDataModel, String str2, int i10, ArrayList arrayList, boolean z10, String str3);

    void openDetailPage(String str);

    void openHoHoPaymentSuccessActivity(Activity activity, String str);

    void openIFSCCodeActivity(Context context, int i10);

    void openPromoSelectionScreen(Context context, String str, double d10, String str2, String str3, VerifyPromoCallbackListener verifyPromoCallbackListener, OnPromoActivityDestroyListener onPromoActivityDestroyListener);

    String postRequestBodyForV2(Context context, String str, String str2);

    boolean reportError(Context context, NetworkCustomError networkCustomError, String str);

    void sendEventToPaytmAnalytics(p451om.AAnYcst aAnYcst, Context context);

    void setFrequentOrderList(CJRFrequentOrderList cJRFrequentOrderList);

    void setRechargeHomePageTabs(CJRHomePageV2 cJRHomePageV2);

    void setRiskExtendedInfo(Context context, String str, String str2, boolean z10, String str3);

    void setupBottomTabs(Context context, LinearLayout linearLayout, View.OnClickListener onClickListener);

    void showSessionTimeoutAlert(Activity activity, Fragment fragment, String str, Bundle bundle, NetworkCustomError networkCustomError, boolean z10, boolean z11);

    void showSessionTimeoutAlert(Activity activity, Fragment fragment, String str, Bundle bundle, NetworkCustomError networkCustomError, boolean z10, boolean z11, int i10);

    void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, NetworkCustomError networkCustomError);

    void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, NetworkCustomError networkCustomError, boolean z10);

    void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, NetworkCustomError networkCustomError, boolean z10, boolean z11);

    void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, NetworkCustomError networkCustomError, boolean z10, boolean z11, int i10);

    void signOut(Activity activity, boolean z10, NetworkCustomError networkCustomError);

    void startBCLLSuccessBookingActivity(Activity activity, Intent intent, boolean z10);

    void startHelpAndSupport(Context context);

    void updateRecentHistory();

    void updateStoreFrontResponseData(Activity activity, RecyclerView.GU39Hcg gU39Hcg, p298jm.N1vNRFSd n1vNRFSd, CJRHomePageV2 cJRHomePageV2);

    void updateTransactionData(double d10, String str, String str2, String str3, String str4, int i10, CJRRechargeCart cJRRechargeCart);
}
