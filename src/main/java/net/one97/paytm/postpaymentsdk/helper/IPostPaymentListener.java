package net.one97.paytm.postpaymentsdk.helper;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.blueprints.SFWidget;
import p497q7.SFMiYa;
import p562sd.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001f\u0010 JM\u0010)\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\f2\b\u0010#\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010\f2\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001eH&¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\fH&¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\fH&¢\u0006\u0004\b2\u00103J\u001b\u00105\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f04H&¢\u0006\u0004\b5\u00106J\u001b\u00107\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f04H&¢\u0006\u0004\b7\u00106J\u000f\u00108\u001a\u00020\fH&¢\u0006\u0004\b8\u00103J\u001b\u00109\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f04H&¢\u0006\u0004\b9\u00106J#\u0010>\u001a\u00020\u001e2\b\u0010;\u001a\u0004\u0018\u00010:2\b\u0010=\u001a\u0004\u0018\u00010<H&¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b@\u0010AJ\u001f\u0010E\u001a\u00020D2\u0006\u0010B\u001a\u00020\f2\u0006\u0010C\u001a\u00020\fH&¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\fH&¢\u0006\u0004\bG\u00103J\u000f\u0010H\u001a\u00020\fH&¢\u0006\u0004\bH\u00103J\u000f\u0010I\u001a\u00020\fH&¢\u0006\u0004\bI\u00103J\u000f\u0010J\u001a\u00020\fH&¢\u0006\u0004\bJ\u00103J#\u0010K\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\bM\u0010NJ%\u0010Q\u001a\u00020\u001e2\u0014\u0010P\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u001e0OH&¢\u0006\u0004\bQ\u0010RJ\u0011\u0010T\u001a\u0004\u0018\u00010SH&¢\u0006\u0004\bT\u0010UJ\u0019\u0010W\u001a\u00020\u001e2\b\u0010V\u001a\u0004\u0018\u00010SH&¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u0012H&¢\u0006\u0004\bY\u0010Z¨\u0006["}, d2 = {"Lnet/one97/paytm/postpaymentsdk/helper/IPostPaymentListener;", "", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "context", "Landroid/content/ContextWrapper;", "getBaseContext", "(Landroid/content/Context;)Landroid/content/ContextWrapper;", "", "key", "getStringFromGTM", "(Ljava/lang/String;)Ljava/lang/String;", "defaultValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "getBooleanFromGTM", "(Ljava/lang/String;Z)Z", "", "getIntFromGTM", "(Ljava/lang/String;)I", "(Ljava/lang/String;I)I", "", "getLongFromGTM", "(Ljava/lang/String;J)J", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "initPostTxnCashBackHelper", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", "txnId", "orderId", "merchantCategory", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "payMode", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "viewModel", "getloadCashbackOffersView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;)V", "finishPostTxnCashBack", "()V", "url", "checkDeepLinking", "(Landroid/content/Context;Ljava/lang/String;)V", "downloadPPSAnimationFiles", "(Landroid/content/Context;)V", "getPPSProcessingThemeUrl", "()Ljava/lang/String;", "Lkotlin/Pair;", "getLiteProcessingInAnimUrl", "()Lkotlin/Pair;", "getLiteProcessingLoopingAnimUrl", "getLiteProcessingSplashAnimUrl", "getLiteProcessingSuccessTickAnimUrl", "Lnet/one97/storefront/widgets/blueprints/IStaticWidget;", "sfWidget", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "ratingWidget", "updateSFWidget", "(Lnet/one97/storefront/widgets/blueprints/IStaticWidget;Lnet/one97/storefront/widgets/blueprints/SFWidget;)V", "isFeatureApplicableForRollout", "(Landroid/content/Context;Ljava/lang/String;)Z", "deepLink", "aid", "Lsd/HicDZW;", "getSilentDebFragment", "(Ljava/lang/String;Ljava/lang/String;)Lsd/HicDZW;", "getPaymentSuccessGreenTickUrl", "getPaymentSuccessGreenTickUrlV2", "getPaymentSuccessFullScreenAnimUrl", "getPaymentSuccessAudioFileUrl", "getLocalisedString", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "isScratchCardFeatureApplicableForRollout", "(Landroid/content/Context;)Z", "Lkotlin/Function1;", "callback", "getPushNotificationConsent", "(Lkotlin/jvm/functions/Function1;)V", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "getPPSTerminalDataModel", "()Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "dataModel", "setPPSTerminalDataModel", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "isSSEOrchestrationEnabled", "()Z", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IPostPaymentListener {
    void checkDeepLinking(Context context, String url);

    void downloadPPSAnimationFiles(Context context);

    void finishPostTxnCashBack();

    Application getApplication();

    Context getApplicationContext();

    ContextWrapper getBaseContext(Context context);

    boolean getBooleanFromGTM(String key, boolean defaultValue);

    int getIntFromGTM(String key);

    int getIntFromGTM(String key, int defaultValue);

    Pair<String, String> getLiteProcessingInAnimUrl();

    Pair<String, String> getLiteProcessingLoopingAnimUrl();

    String getLiteProcessingSplashAnimUrl();

    Pair<String, String> getLiteProcessingSuccessTickAnimUrl();

    String getLocalisedString(Context context, String key);

    long getLongFromGTM(String key, long defaultValue);

    String getPPSProcessingThemeUrl();

    PostPaymentTransactionUIDataModel getPPSTerminalDataModel();

    String getPaymentSuccessAudioFileUrl();

    String getPaymentSuccessFullScreenAnimUrl();

    String getPaymentSuccessGreenTickUrl();

    String getPaymentSuccessGreenTickUrlV2();

    void getPushNotificationConsent(Function1<? super Boolean, Unit> callback);

    HicDZW getSilentDebFragment(String deepLink, String aid);

    String getStringFromGTM(String key);

    String getStringFromGTM(String key, String defaultValue);

    void getloadCashbackOffersView(String txnId, String orderId, String merchantCategory, Context context, CJRCommonNetworkCall.VerticalId verticalId, String payMode, PostPaymentEventSharedViewModel viewModel);

    void initPostTxnCashBackHelper(Context context, FragmentManager fragmentManager);

    boolean isFeatureApplicableForRollout(Context context, String key);

    boolean isSSEOrchestrationEnabled();

    boolean isScratchCardFeatureApplicableForRollout(Context context);

    void setPPSTerminalDataModel(PostPaymentTransactionUIDataModel dataModel);

    void updateSFWidget(IStaticWidget sfWidget, SFWidget ratingWidget);
}
