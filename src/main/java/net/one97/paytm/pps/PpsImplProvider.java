package net.one97.paytm.pps;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.chat.ChatLaunchOption;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.PPSLiteProcessingAnimModel;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.mandate.IMandatePostPaymentHost;
import net.one97.paytm.postpaymentsdk.mandate.MandateLiteAutoPayH5Notifier;
import net.one97.paytm.postpaymentsdk.mandate.MandateLiteAutoPayH5NotifierHolder;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;
import net.one97.paytm.ups.listener.ConsentFetchListener;
import net.one97.paytm.ups.network.model.consent.ConsentStatus;
import net.one97.paytm.ups.network.model.consent.ConsentStatusPreference;
import net.one97.paytm.ups.network.model.consent.ConsentStatusResponse;
import net.one97.paytm.ups.repository.UpsConsentRepository;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.blueprints.SFWidget;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0004JE\u0010\u0010\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010'J!\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010(JM\u0010+\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020)2\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u00102J#\u00107\u001a\u00020\u00052\b\u00104\u001a\u0004\u0018\u0001032\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0005H\u0016¢\u0006\u0004\b<\u0010\u0004J\u001d\u0010?\u001a\u00020\u00052\u0006\u0010>\u001a\u00020=2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b?\u0010@J\u0015\u0010C\u001a\u00020\u00052\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ5\u0010L\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020E2\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bL\u0010MJ!\u0010Q\u001a\b\u0012\u0004\u0012\u00020O0N2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020O0N¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0007H\u0016¢\u0006\u0004\bU\u0010VJ\u001b\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070WH\u0016¢\u0006\u0004\bX\u0010YJ\u001b\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070WH\u0016¢\u0006\u0004\bZ\u0010YJ\u000f\u0010[\u001a\u00020\u0007H\u0016¢\u0006\u0004\b[\u0010VJ\u001b\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070WH\u0016¢\u0006\u0004\b\\\u0010YJ\u001f\u0010`\u001a\u00020_2\u0006\u0010]\u001a\u00020\u00072\u0006\u0010^\u001a\u00020\u0007H\u0016¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bb\u0010VJ\u000f\u0010c\u001a\u00020\u0007H\u0016¢\u0006\u0004\bc\u0010VJ\u000f\u0010d\u001a\u00020\u0007H\u0016¢\u0006\u0004\bd\u0010VJ\u000f\u0010e\u001a\u00020\u0007H\u0016¢\u0006\u0004\be\u0010VJ#\u0010f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bh\u0010iJ%\u0010l\u001a\u00020\u00052\u0014\u0010k\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00050jH\u0016¢\u0006\u0004\bl\u0010mJ\u0011\u0010o\u001a\u0004\u0018\u00010nH\u0016¢\u0006\u0004\bo\u0010pJ\u0019\u0010r\u001a\u00020\u00052\b\u0010q\u001a\u0004\u0018\u00010nH\u0016¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\u001bH\u0016¢\u0006\u0004\bt\u0010uJ)\u0010x\u001a\u00020\u00052\u0006\u0010v\u001a\u00020A2\b\u0010w\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\bx\u0010yJ3\u0010~\u001a\u00020\u00052\u0006\u0010z\u001a\u00020\u001b2\u0006\u0010{\u001a\u00020\u00072\b\u0010|\u001a\u0004\u0018\u00010\u00072\b\u0010}\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b~\u0010\u007fR\u0017\u0010\u0080\u0001\u001a\u00020\u00078\u0006X\u0086T¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0019\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b4\u0010\u0082\u0001R\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R#\u0010\u0088\u0001\u001a\f\u0012\u0005\u0012\u00030\u0087\u0001\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0019\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b6\u0010\u008d\u0001R\u001b\u0010\u008e\u0001\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0017\u0010\u0090\u0001\u001a\u00020\u00078\u0002X\u0082T¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0081\u0001R\u0017\u0010\u0091\u0001\u001a\u00020\u00078\u0002X\u0082T¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0081\u0001¨\u0006\u0092\u0001"}, d2 = {"Lnet/one97/paytm/pps/PpsImplProvider;", "Lnet/one97/paytm/postpaymentsdk/helper/IPostPaymentListener;", "Lnet/one97/paytm/postpaymentsdk/mandate/IMandatePostPaymentHost;", "<init>", "()V", "", "initialize", "", "txnId", "orderId", "merchantCategory", "Landroid/content/Context;", "context", "payMode", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "viewModel", "loadCashBackOffers", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;)V", "getApplicationContext", "()Landroid/content/Context;", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "Landroid/content/ContextWrapper;", "getBaseContext", "(Landroid/content/Context;)Landroid/content/ContextWrapper;", "key", "", "defaultValue", "getBooleanFromGTM", "(Ljava/lang/String;Z)Z", "", "getIntFromGTM", "(Ljava/lang/String;)I", "(Ljava/lang/String;I)I", "", "getLongFromGTM", "(Ljava/lang/String;J)J", "getStringFromGTM", "(Ljava/lang/String;)Ljava/lang/String;", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "getloadCashbackOffersView", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "initPostTxnCashBackHelper", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", "isFeatureApplicableForRollout", "(Landroid/content/Context;Ljava/lang/String;)Z", "Lnet/one97/storefront/widgets/blueprints/IStaticWidget;", "sfWidget", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "ratingWidget", "updateSFWidget", "(Lnet/one97/storefront/widgets/blueprints/IStaticWidget;Lnet/one97/storefront/widgets/blueprints/SFWidget;)V", "url", "checkDeepLinking", "(Landroid/content/Context;Ljava/lang/String;)V", "finishPostTxnCashBack", "", SFConstants.UPI_LITE_BALANCE, "launchPassbookforPPBApp", "(DLandroid/content/Context;)V", "Landroid/app/Activity;", "ctx", "callLoginActivity", "(Landroid/app/Activity;)V", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "sender", "receiver", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKPostPaymentResponse;", "response", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "sourceTracker", "sendPostTxnResponseToChat", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKPostPaymentResponse;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)V", "", "Lnet/one97/storefront/modal/sfcommon/View;", SFAsyncDataSourceManager.DESTINATION_VIEWS, "removeV2Widgets", "(Ljava/util/List;)Ljava/util/List;", "downloadPPSAnimationFiles", "(Landroid/content/Context;)V", "getPPSProcessingThemeUrl", "()Ljava/lang/String;", "Lkotlin/Pair;", "getLiteProcessingInAnimUrl", "()Lkotlin/Pair;", "getLiteProcessingLoopingAnimUrl", "getLiteProcessingSplashAnimUrl", "getLiteProcessingSuccessTickAnimUrl", "deepLink", "aid", "Lsd/HicDZW;", "getSilentDebFragment", "(Ljava/lang/String;Ljava/lang/String;)Lsd/HicDZW;", "getPaymentSuccessAudioFileUrl", "getPaymentSuccessFullScreenAnimUrl", "getPaymentSuccessGreenTickUrl", "getPaymentSuccessGreenTickUrlV2", "getLocalisedString", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "isScratchCardFeatureApplicableForRollout", "(Landroid/content/Context;)Z", "Lkotlin/Function1;", "callback", "getPushNotificationConsent", "(Lkotlin/jvm/functions/Function1;)V", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "getPPSTerminalDataModel", "()Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "dataModel", "setPPSTerminalDataModel", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "isSSEOrchestrationEnabled", "()Z", "activity", p524r4.HicDZW.KEY_ACC_REF_ID, "fetchAccountBalance", "(Landroid/app/Activity;Ljava/lang/String;Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;)V", "isSuccess", "status", "data", AddMoneyConstants.THIRD_PARTY_ERROR, "notifyLiteAutoPayResult", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", RkpDetection.RKP_TAG, "Ljava/lang/String;", "Lnet/one97/storefront/widgets/blueprints/IStaticWidget;", "Lnc/Gyx10a;", "postTxnCashBackHelper", "Lnc/Gyx10a;", "", "Lke/MY3jR;", "homeTabItems", "[Lke/MY3jR;", "Lnet/one97/paytm/chat/NUIvmoc;", "onChatTransactionListener", "Lnet/one97/paytm/chat/NUIvmoc;", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "ppsDataModel", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "SCREEN_NAME_POST_TRANSACTION", "FLOW_NAME_CHECK_BALANCE", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PpsImplProvider implements IPostPaymentListener, IMandatePostPaymentHost {
    public static final int $stable;
    private static final String FLOW_NAME_CHECK_BALANCE = "check_balance_cta";
    public static final PpsImplProvider INSTANCE;
    private static final String SCREEN_NAME_POST_TRANSACTION = "post_transaction";
    public static final String TAG = "PpsImplProvider";
    private static p321ke.MY3jR[] homeTabItems;
    private static net.one97.paytm.chat.NUIvmoc onChatTransactionListener;
    private static p411nc.Gyx10a postTxnCashBackHelper;
    private static PostPaymentTransactionUIDataModel ppsDataModel;
    private static SFWidget ratingWidget;
    private static IStaticWidget sfWidget;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class AAnYcst implements ConsentFetchListener {
        public final /* synthetic */ Function1 eszJ2B0a;

        public AAnYcst(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        @Override // net.one97.paytm.ups.listener.ConsentFetchListener
        public void onConsentFetchFailure(int i10) {
            this.eszJ2B0a.invoke(null);
        }

        @Override // net.one97.paytm.ups.listener.ConsentFetchListener
        public void onConsentFetchSuccess(ConsentStatus consentStatus) {
            List<ConsentStatusPreference> preferences;
            Object next;
            Intrinsics.checkNotNullParameter(consentStatus, "consentStatus");
            ConsentStatusResponse response = consentStatus.getResponse();
            boolean z10 = false;
            if (response != null && (preferences = response.getPreferences()) != null) {
                Iterator<T> it2 = preferences.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((ConsentStatusPreference) next).getKey(), "ocl.notification.order_update.push"));
                ConsentStatusPreference consentStatusPreference = (ConsentStatusPreference) next;
                if (consentStatusPreference != null && consentStatusPreference.getValue()) {
                    z10 = true;
                }
            }
            consentStatus.toString();
            this.eszJ2B0a.invoke(Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class LNd998w implements p411nc.N1vNRFSd {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ Context eszJ2B0a;
        public final /* synthetic */ PostPaymentEventSharedViewModel ivfTYNl;
        public final /* synthetic */ String zDWsfFRp;

        public LNd998w(Context context, String str, String str2, String str3, PostPaymentEventSharedViewModel postPaymentEventSharedViewModel) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
            this.zDWsfFRp = str3;
            this.ivfTYNl = postPaymentEventSharedViewModel;
        }

        @Override // p411nc.LNd998w
        public void aXYSYCVY(String s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            IStaticWidget iStaticWidget = PpsImplProvider.sfWidget;
            if (iStaticWidget != null) {
                iStaticWidget.AnimateView(s10);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p411nc.N1vNRFSd
        public void eLbhX59K(HashMap map) {
            Objects.toString(map);
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.ivfTYNl;
            if (map == null) {
                map = new HashMap();
            }
            postPaymentEventSharedViewModel.updateCashBackData(map);
        }

        @Override // p411nc.HicDZW
        public void eszJ2B0a(String str, boolean z10) {
            IStaticWidget iStaticWidget;
            if (z10) {
                if (str == null || (iStaticWidget = PpsImplProvider.sfWidget) == null) {
                    return;
                }
                iStaticWidget.AnimateView(str);
                return;
            }
            String strAXYSYCVY = net.one97.paytm.scanner.utils.GU39Hcg.eszJ2B0a.aXYSYCVY(this.eszJ2B0a, this.aXYSYCVY);
            if (strAXYSYCVY != null) {
                Context context = this.eszJ2B0a;
                String str2 = this.eLbhX59K;
                String str3 = this.zDWsfFRp;
                HashMap<String, Object> map = new HashMap<>();
                map.put("vertical", context.getString(R.string.wallet_p2p_post_txn_rating_vertical));
                map.put(SFConstants.INTENT_PARAM_VERTICAL_KEY, strAXYSYCVY);
                HashMap map2 = new HashMap();
                if (str2 != null) {
                    map2.put("orderid", str2);
                }
                map2.put("pgtxnid", str3);
                map.put("transaction_detail", map2);
                SFWidget sFWidget = PpsImplProvider.ratingWidget;
                if (sFWidget != null) {
                    sFWidget.showWidget(map);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class RFQ3AA8 implements p411nc.N1vNRFSd {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ PostPaymentEventSharedViewModel eLbhX59K;
        public final /* synthetic */ Context eszJ2B0a;

        public RFQ3AA8(Context context, String str, PostPaymentEventSharedViewModel postPaymentEventSharedViewModel) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = str;
            this.eLbhX59K = postPaymentEventSharedViewModel;
        }

        @Override // p411nc.LNd998w
        public void aXYSYCVY(String str) {
            IStaticWidget iStaticWidget;
            if (str == null || (iStaticWidget = PpsImplProvider.sfWidget) == null) {
                return;
            }
            iStaticWidget.animateView(str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p411nc.N1vNRFSd
        public void eLbhX59K(HashMap map) {
            Objects.toString(map);
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eLbhX59K;
            if (map == null) {
                map = new HashMap();
            }
            postPaymentEventSharedViewModel.updateCashBackData(map);
        }

        @Override // p411nc.HicDZW
        public void eszJ2B0a(String str, boolean z10) {
            IStaticWidget iStaticWidget;
            if (z10) {
                if (str == null || (iStaticWidget = PpsImplProvider.sfWidget) == null) {
                    return;
                }
                iStaticWidget.animateView(str);
                return;
            }
            HashMap<String, Object> map = new HashMap<>();
            map.put("vertical", this.eszJ2B0a.getString(R.string.money_transfer_rating_widget_key));
            map.put(SFConstants.INTENT_PARAM_VERTICAL_KEY, this.eszJ2B0a.getString(R.string.money_transfer_rating_widget_tracking_key));
            HashMap map2 = new HashMap();
            map2.put("upi_txn_id", this.aXYSYCVY);
            map.put("transaction_detail", map2);
            SFWidget sFWidget = PpsImplProvider.ratingWidget;
            if (sFWidget != null) {
                sFWidget.showWidget(map);
            }
        }
    }

    static {
        PpsImplProvider ppsImplProvider = new PpsImplProvider();
        INSTANCE = ppsImplProvider;
        PostPaymentAppCommunicator postPaymentAppCommunicator = PostPaymentAppCommunicator.INSTANCE;
        postPaymentAppCommunicator.init(ppsImplProvider);
        postPaymentAppCommunicator.initMandateHost(ppsImplProvider);
        $stable = 8;
    }

    private PpsImplProvider() {
    }

    private final void loadCashBackOffers(String txnId, String orderId, String merchantCategory, Context context, String payMode, PostPaymentEventSharedViewModel viewModel) {
        p411nc.Gyx10a gyx10a = postTxnCashBackHelper;
        if (gyx10a == null || !gyx10a.rpQQ1bZ(p514qp.MY3jR.SCAN_PAY.getId(), 0)) {
            return;
        }
        nc.O5Z56VT6.MY3jR mY3jR = new nc.O5Z56VT6.MY3jR();
        mY3jR.zDWsfFRp(orderId);
        mY3jR.ivfTYNl(txnId);
        mY3jR.eLbhX59K(merchantCategory);
        gyx10a.k85yoboL(mY3jR.eszJ2B0a(), new LNd998w(context, payMode, orderId, txnId, viewModel));
    }

    public final void callLoginActivity(Activity ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intent intent = new Intent(ctx, (Class<?>) AJRAuthActivity.class);
        intent.putExtra("launchSignUp", false);
        intent.putExtra(p497q7.SFMiYa.SET_RESULT_REQUIRED, true);
        intent.putExtra("VERTICAL_NAME", "Wallet");
        ctx.startActivityForResult(intent, 301);
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public void checkDeepLinking(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        p745yi.MY3jR.aXYSYCVY(context, url);
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public void downloadPPSAnimationFiles(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.pluginupi.common.utils.filedownload.JQAVH.eszJ2B0a.uTIfLNK0(context);
    }

    @Override // net.one97.paytm.postpaymentsdk.mandate.IMandatePostPaymentHost
    public void fetchAccountBalance(Activity activity, String accRefId, PostPaymentEventSharedViewModel viewModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (accRefId == null || StringsKt.isBlank(accRefId)) {
            viewModel.changeBalanceState(Zk.LNd998w.AAnYcst.aXYSYCVY);
            return;
        }
        viewModel.changeBalanceState(new Zk.LNd998w.C0262LNd998w(1));
        if (net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(activity)) {
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.oZ7qYn(accRefId, activity, 0, new net.one97.paytm.pluginupi.AAnYcst(SCREEN_NAME_POST_TRANSACTION, FLOW_NAME_CHECK_BALANCE, "POST_PAYMENT", FLOW_NAME_CHECK_BALANCE, null, null, 48, null), new MY3jR(viewModel, activity));
        } else {
            viewModel.changeBalanceState(Zk.LNd998w.AAnYcst.aXYSYCVY);
        }
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public void finishPostTxnCashBack() {
        p411nc.Gyx10a gyx10a = postTxnCashBackHelper;
        if (gyx10a == null || gyx10a == null) {
            return;
        }
        gyx10a.cSo0B();
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public Application getApplication() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public Context getApplicationContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public ContextWrapper getBaseContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = p563se.W7Cnq5.osx7Pl0E(context);
        Intrinsics.checkNotNullExpressionValue(contextThemeWrapperOsx7Pl0E, "wrapContext(...)");
        return contextThemeWrapperOsx7Pl0E;
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public boolean getBooleanFromGTM(String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mK94T(key, defaultValue);
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public int getIntFromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().k1RnCK1W(key);
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public Pair<String, String> getLiteProcessingInAnimUrl() {
        String liteLoopingAnimation;
        String liteLoopingAnimation2;
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        PPSLiteProcessingAnimModel pPSLiteProcessingAnimModelGOqrBax = upiUtilsKT.gOqrBax(false);
        String str = "";
        if (pPSLiteProcessingAnimModelGOqrBax == null || (liteLoopingAnimation = pPSLiteProcessingAnimModelGOqrBax.getLiteLoopingAnimation()) == null) {
            liteLoopingAnimation = "";
        }
        PPSLiteProcessingAnimModel pPSLiteProcessingAnimModelGOqrBax2 = upiUtilsKT.gOqrBax(true);
        if (pPSLiteProcessingAnimModelGOqrBax2 != null && (liteLoopingAnimation2 = pPSLiteProcessingAnimModelGOqrBax2.getLiteLoopingAnimation()) != null) {
            str = liteLoopingAnimation2;
        }
        return new Pair<>(liteLoopingAnimation, str);
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public Pair<String, String> getLiteProcessingLoopingAnimUrl() {
        String liteLoopingAnimation;
        String liteLoopingAnimation2;
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        PPSLiteProcessingAnimModel pPSLiteProcessingAnimModelGOqrBax = upiUtilsKT.gOqrBax(false);
        String str = "";
        if (pPSLiteProcessingAnimModelGOqrBax == null || (liteLoopingAnimation = pPSLiteProcessingAnimModelGOqrBax.getLiteLoopingAnimation()) == null) {
            liteLoopingAnimation = "";
        }
        PPSLiteProcessingAnimModel pPSLiteProcessingAnimModelGOqrBax2 = upiUtilsKT.gOqrBax(true);
        if (pPSLiteProcessingAnimModelGOqrBax2 != null && (liteLoopingAnimation2 = pPSLiteProcessingAnimModelGOqrBax2.getLiteLoopingAnimation()) != null) {
            str = liteLoopingAnimation2;
        }
        return new Pair<>(liteLoopingAnimation, str);
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public String getLiteProcessingSplashAnimUrl() {
        String strH50zL1N = UpiGTMLoader.pv6OM().h50zL1N();
        Intrinsics.checkNotNull(strH50zL1N);
        return strH50zL1N;
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public Pair<String, String> getLiteProcessingSuccessTickAnimUrl() {
        String liteSuccessTickAnimation;
        String liteSuccessTickAnimation2;
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        PPSLiteProcessingAnimModel pPSLiteProcessingAnimModelGOqrBax = upiUtilsKT.gOqrBax(false);
        String str = "";
        if (pPSLiteProcessingAnimModelGOqrBax == null || (liteSuccessTickAnimation = pPSLiteProcessingAnimModelGOqrBax.getLiteSuccessTickAnimation()) == null) {
            liteSuccessTickAnimation = "";
        }
        PPSLiteProcessingAnimModel pPSLiteProcessingAnimModelGOqrBax2 = upiUtilsKT.gOqrBax(true);
        if (pPSLiteProcessingAnimModelGOqrBax2 != null && (liteSuccessTickAnimation2 = pPSLiteProcessingAnimModelGOqrBax2.getLiteSuccessTickAnimation()) != null) {
            str = liteSuccessTickAnimation2;
        }
        return new Pair<>(liteSuccessTickAnimation, str);
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public String getLocalisedString(Context context, String key) {
        p563se.N1vNRFSd n1vNRFSdZDWsfFRp;
        Intrinsics.checkNotNullParameter(context, "context");
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = p563se.W7Cnq5.osx7Pl0E(context);
        p563se.HicDZW hicDZW = contextThemeWrapperOsx7Pl0E instanceof p563se.HicDZW ? (p563se.HicDZW) contextThemeWrapperOsx7Pl0E : null;
        Resources resources = hicDZW != null ? hicDZW.getResources() : null;
        p563se.U080F u080f = resources instanceof p563se.U080F ? (p563se.U080F) resources : null;
        if (u080f != null) {
            u080f.zDWsfFRp();
        }
        if (key == null || u080f == null || (n1vNRFSdZDWsfFRp = u080f.zDWsfFRp()) == null) {
            return null;
        }
        return n1vNRFSdZDWsfFRp.ivfTYNl(BgOcqi.eLbhX59K(context), key, 0);
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public long getLongFromGTM(String key, long defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().r5PETn(key, defaultValue);
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public String getPPSProcessingThemeUrl() {
        String strKHUok5hr = UpiGTMLoader.pv6OM().kHUok5hr();
        Intrinsics.checkNotNull(strKHUok5hr);
        return strKHUok5hr;
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public PostPaymentTransactionUIDataModel getPPSTerminalDataModel() {
        return ppsDataModel;
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public String getPaymentSuccessAudioFileUrl() {
        String strP5ixf7A = UpiGTMLoader.pv6OM().p5ixf7A();
        Intrinsics.checkNotNullExpressionValue(strP5ixf7A, "getPostPaymentSdkPaymentSuccessAudioFileUrl(...)");
        return strP5ixf7A;
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public String getPaymentSuccessFullScreenAnimUrl() {
        String strPYrsb = UpiGTMLoader.pv6OM().pYrsb();
        Intrinsics.checkNotNullExpressionValue(strPYrsb, "getPostPaymentSdkPayment…essFullScreenAnimUrl(...)");
        return strPYrsb;
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public String getPaymentSuccessGreenTickUrl() {
        String strT6NhO2 = UpiGTMLoader.pv6OM().t6NhO2();
        Intrinsics.checkNotNullExpressionValue(strT6NhO2, "getPostPaymentSdkPaymentSuccessGreenTickUrl(...)");
        return strT6NhO2;
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public String getPaymentSuccessGreenTickUrlV2() {
        String strBbHLTg0 = UpiGTMLoader.pv6OM().bbHLTg0();
        Intrinsics.checkNotNullExpressionValue(strBbHLTg0, "getPostPaymentSdkPaymentSuccessGreenTickUrlV2(...)");
        return strBbHLTg0;
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public void getPushNotificationConsent(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        UpsConsentRepository.INSTANCE.getConsent(CollectionsKt.arrayListOf("ocl.notification.order_update.push"), new AAnYcst(callback));
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public p562sd.HicDZW getSilentDebFragment(String deepLink, String aid) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(aid, "aid");
        return UjGBKKw.qLLw0g().q1ORKN().eszJ2B0a(new net.one97.paytm.phoenix.containerBuilder.LNd998w(new net.one97.paytm.phoenix.containerBuilder.AAnYcst.C1825AAnYcst(deepLink, aid), null, 2, 0 == true ? 1 : 0));
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public String getStringFromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mO2eijT(key);
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public void getloadCashbackOffersView(String txnId, String orderId, String merchantCategory, Context context, CJRCommonNetworkCall.VerticalId verticalId, String payMode, PostPaymentEventSharedViewModel viewModel) {
        p411nc.Gyx10a gyx10a;
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (!TextUtils.isEmpty(orderId) && !TextUtils.isEmpty(txnId)) {
            loadCashBackOffers(txnId, orderId, merchantCategory, context, payMode, viewModel);
            return;
        }
        if (TextUtils.isEmpty(txnId) || (gyx10a = postTxnCashBackHelper) == null) {
            return;
        }
        nc.O5Z56VT6.MY3jR mY3jR = new nc.O5Z56VT6.MY3jR();
        if (verticalId == CJRCommonNetworkCall.VerticalId.WALLET) {
            mY3jR.rjljd6i(txnId);
        } else {
            mY3jR.dUI84(txnId);
        }
        mY3jR.oZ7qYn("0");
        mY3jR.osx7Pl0E(String.valueOf(p514qp.MY3jR.PAY_USING_UPI.getId()));
        gyx10a.k85yoboL(mY3jR.eszJ2B0a(), new RFQ3AA8(context, txnId, viewModel));
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public void initPostTxnCashBackHelper(Context context, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        if (net.one97.paytm.deeplink.RFQ3AA8.ivfTYNl()) {
            p411nc.Gyx10a gyx10aEszJ2B0a = p411nc.JQAVH.eszJ2B0a();
            postTxnCashBackHelper = gyx10aEszJ2B0a;
            if (gyx10aEszJ2B0a != null) {
                gyx10aEszJ2B0a.unpHX((AppCompatActivity) context);
            }
        }
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public boolean isFeatureApplicableForRollout(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return ECK8f.eszJ2B0a.zDWsfFRp(context, key);
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public boolean isSSEOrchestrationEnabled() {
        return Jf.VI3TfJlk.ivfTYNl();
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public boolean isScratchCardFeatureApplicableForRollout(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.isScratchCardRevampEnabled(context);
    }

    public final void launchPassbookforPPBApp(double balance, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        p745yi.MY3jR.aXYSYCVY(context, "paytmmp://cash_wallet?featuretype=cash_ledger&tab=savings");
    }

    @Override // net.one97.paytm.postpaymentsdk.mandate.IMandatePostPaymentHost
    public void notifyLiteAutoPayResult(boolean isSuccess, String status, String data, String error) {
        Intrinsics.checkNotNullParameter(status, "status");
        MandateLiteAutoPayH5Notifier notifier = MandateLiteAutoPayH5NotifierHolder.INSTANCE.getNotifier();
        if (notifier != null) {
            notifier.notifyResult(isSuccess, status, data, error);
        }
    }

    public final List<View> removeV2Widgets(List<? extends View> views) {
        String customType;
        Intrinsics.checkNotNullParameter(views, "views");
        List mutableList = CollectionsKt.toMutableList((Collection) views);
        ArrayList arrayList = new ArrayList();
        for (Object obj : mutableList) {
            Properties properties = ((View) obj).getProperties();
            boolean z10 = false;
            if (properties != null && (customType = properties.getCustomType()) != null && StringsKt.equals(customType, "V2", true)) {
                z10 = true;
            }
            if (!z10) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void sendPostTxnResponseToChat(Context context, ChatPayeeUser sender, ChatPayeeUser receiver, MTSDKPostPaymentResponse response, MPCChatSourceTracker sourceTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        ChatDeepLinkHandler.eszJ2B0a.nyeBEo(context, sender, receiver, response, null, new ChatLaunchOption.None(), sourceTracker);
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public void setPPSTerminalDataModel(PostPaymentTransactionUIDataModel dataModel) {
        ppsDataModel = dataModel;
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public void updateSFWidget(IStaticWidget sfWidget2, SFWidget ratingWidget2) {
        sfWidget = sfWidget2;
        ratingWidget = ratingWidget2;
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public int getIntFromGTM(String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().pIeOLUO0(key, defaultValue);
    }

    @Override // net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener
    public String getStringFromGTM(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return GTMLoader.pGHyP().kHUok5hr(key, defaultValue);
    }

    @JvmStatic
    public static final void initialize() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MY3jR implements UPICheckBalanceWrapper.UPICheckBalanceListener {
        public final /* synthetic */ PostPaymentEventSharedViewModel njNibPNp;
        public final /* synthetic */ Activity vo5p9AUA;

        public MY3jR(PostPaymentEventSharedViewModel postPaymentEventSharedViewModel, Activity activity) {
            this.njNibPNp = postPaymentEventSharedViewModel;
            this.vo5p9AUA = activity;
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onError(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum errorUPI) {
            Intrinsics.checkNotNullParameter(errorUPI, "errorUPI");
            errorUPI.name();
            this.njNibPNp.changeBalanceState(Zk.LNd998w.AAnYcst.aXYSYCVY);
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onFetchBalanceSuccess(String str, String str2, String accountType) {
            Intrinsics.checkNotNullParameter(accountType, "accountType");
            if (str2 == null) {
                this.njNibPNp.changeBalanceState(Zk.LNd998w.AAnYcst.aXYSYCVY);
                return;
            }
            Activity activity = this.vo5p9AUA;
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.njNibPNp;
            String string = activity.getString(R.string.pps_available_balance_bold, str2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            postPaymentEventSharedViewModel.changeBalanceState(new Zk.LNd998w.RFQ3AA8(string, 1));
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onRequestStart() {
            this.njNibPNp.changeBalanceState(new Zk.LNd998w.C0262LNd998w(1));
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onRequestEnd() {
        }
    }
}
