package com.paytmbank.walletnew.walletlanding.view;

import D7.GU39Hcg;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.JQAVH;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.Gson;
import com.pairip.VMRunner;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.walletnew.AWBQ0Hz;
import com.paytmbank.walletnew.CLofV;
import com.paytmbank.walletnew.DztMZac;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.KOcix7AQ;
import com.paytmbank.walletnew.Latkr;
import com.paytmbank.walletnew.MkXy0K3;
import com.paytmbank.walletnew.QLQNwrw;
import com.paytmbank.walletnew.Rd6mON;
import com.paytmbank.walletnew.V5yw5Kcl;
import com.paytmbank.walletnew.XyHtCm;
import com.paytmbank.walletnew.YHkH3a;
import com.paytmbank.walletnew.c7;
import com.paytmbank.walletnew.gv.view.AddMoneyToGvSelfStatusActivity;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import com.paytmbank.walletnew.utilitycommon.XbU7b;
import com.paytmbank.walletnew.utilitycommon.c;
import com.paytmbank.walletnew.utilitycommon.d;
import com.paytmbank.walletnew.utils.CasaAccountExistListener;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletaddmoney.towallet.view.AddMoneyToWalletPostTxnActivity;
import com.paytmbank.walletnew.walletlanding.model.CJRUserDetailsResponse;
import com.paytmbank.walletnew.walletlanding.model.FetchUserDetailsIntent;
import com.paytmbank.walletnew.walletlanding.model.HawkEyeFlowName;
import com.paytmbank.walletnew.walletlanding.model.WalletCommonErrorRes;
import com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity;
import com.paytmbank.walletnew.x0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewmodel.HomeResponse;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.JmXmcSi;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u0019\u0010\u001f\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\"\u0010 J\u0019\u0010$\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b$\u0010 J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010\u0004J\u001b\u0010)\u001a\u00020\u00052\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b)\u0010 J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010.H\u0014¢\u0006\u0004\b0\u00101J\u001b\u00104\u001a\u00020\u00052\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000502¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0005¢\u0006\u0004\b6\u0010\u0004J\r\u00107\u001a\u00020\u0018¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0005¢\u0006\u0004\b9\u0010\u0004J\r\u0010:\u001a\u00020\u0005¢\u0006\u0004\b:\u0010\u0004J\r\u0010;\u001a\u00020\u0005¢\u0006\u0004\b;\u0010\u0004J\r\u0010<\u001a\u00020\u0018¢\u0006\u0004\b<\u00108J\r\u0010=\u001a\u00020\u0018¢\u0006\u0004\b=\u00108J\r\u0010>\u001a\u00020\u0015¢\u0006\u0004\b>\u0010\u0017J\r\u0010?\u001a\u00020\u0015¢\u0006\u0004\b?\u0010\u0017J\r\u0010A\u001a\u00020@¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u0015¢\u0006\u0004\bC\u0010\u0017J\u000f\u0010D\u001a\u00020\u0005H\u0014¢\u0006\u0004\bD\u0010\u0004J\r\u0010E\u001a\u00020\u0005¢\u0006\u0004\bE\u0010\u0004J'\u0010J\u001a\u00020\u00052\u000e\u0010H\u001a\n\u0018\u00010Fj\u0004\u0018\u0001`G2\b\b\u0002\u0010I\u001a\u00020\u0018¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010L\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bM\u0010\u001cJ)\u0010R\u001a\u00020\u00052\u0006\u0010N\u001a\u00020@2\u0006\u0010O\u001a\u00020@2\b\u0010Q\u001a\u0004\u0018\u00010PH\u0014¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0005H\u0014¢\u0006\u0004\bT\u0010\u0004J\u000f\u0010U\u001a\u00020\u0005H\u0016¢\u0006\u0004\bU\u0010\u0004J\u0017\u0010X\u001a\u00020\u00052\b\u0010W\u001a\u0004\u0018\u00010V¢\u0006\u0004\bX\u0010YJ\u0019\u0010\\\u001a\u00020\u00052\b\u0010[\u001a\u0004\u0018\u00010ZH\u0014¢\u0006\u0004\b\\\u0010]J!\u0010_\u001a\u00020\u00052\u0006\u0010^\u001a\u00020\u00182\b\u0010L\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b_\u0010\u001cJ\u0019\u0010a\u001a\u00020\u00052\b\u0010`\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\ba\u0010 R\u001f\u0010c\u001a\n b*\u0004\u0018\u00010\u00150\u00158\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010\u0017R\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010i\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010dR\u0018\u0010k\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010m\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010nR\u0016\u0010p\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010dR\u0016\u0010r\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010nR\u0016\u0010s\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010nR\u0016\u0010t\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010nR\u0016\u0010<\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010nR\u0016\u0010=\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010nR\u0016\u0010u\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010dR\u0016\u0010v\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010dR\u0016\u0010w\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010dR\u0016\u0010z\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010nR\u0016\u00107\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010nR\u001e\u0010}\u001a\n\u0018\u00010{j\u0004\u0018\u0001`|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001e\u0010\u007f\u001a\n\u0018\u00010{j\u0004\u0018\u0001`|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010~R\u001c\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0083\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010nR\u0016\u0010_\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010nR\u0018\u0010\u0084\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010nR\u0018\u0010\u0085\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010nR\u001f\u0010\u0089\u0001\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0005\b\u0088\u0001\u0010\u0017R\u001f\u0010\u008c\u0001\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008a\u0001\u0010\u0087\u0001\u001a\u0005\b\u008b\u0001\u0010\u0017R\u001f\u0010\u008f\u0001\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u008d\u0001\u0010\u0087\u0001\u001a\u0005\b\u008e\u0001\u0010\u0017R\u0018\u0010\u0090\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010nR\u0018\u0010\u0091\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010nR\u0018\u0010L\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010dR\u001a\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010d¨\u0006\u0093\u0001"}, d2 = {"Lcom/paytmbank/walletnew/walletlanding/view/AddMoneyNewActivity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "Lcom/paytmbank/walletnew/utils/CasaAccountExistListener;", "<init>", "()V", "", "initObserver", "fetchUserDetailsAndCache", "finishThisActivity", "Lcom/paytmbank/walletnew/walletlanding/model/CJRUserDetailsResponse;", "userDetailsResponse", "checkForWalletTypeAndBlockerPage", "(Lcom/paytmbank/walletnew/walletlanding/model/CJRUserDetailsResponse;)V", "fetchKycState", "checkAndLoadSFWalletLanding", "startSwipeTrace", "startSwipeTraceForPaytmBalance", "isOrOffersNewFlowEnabled", "isManualPromoEnabled", "showEmptyBalance", "initErrorObserver", "", "getH5JsonString", "()Ljava/lang/String;", "", "isCasaExist", "remoteJson", "loadSfWalletLandingFragment", "(ZLjava/lang/String;)V", "addMoneySuccess", SFMiYa.EXTRA_INTENT_ORDER_ID, "checkPaymentStatus", "(Ljava/lang/String;)V", SFMiYa.SUBSCRIPTION_ID, "showCombinedStatus", "msg", "showErrorInTopSnackbar", "hideTopSnackbarError", "setObserver", "setFetchUserObserver", "errorMsg", "showErrorDialog", "Landroid/content/DialogInterface;", "dialog", "dismissLogoutDialog", "(Landroid/content/DialogInterface;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lkotlin/Function0;", "fetchUserDetails", "showAlertDialog", "(Lkotlin/jvm/functions/Function0;)V", "pendingOnCreateWorkAndOpenAddMoneyWalletFragment", "isSFLoadingTraceEnabled", "()Z", "stopSwipeTrace", "stopSwipeTraceForPaytmBalance", "openBlockerPage", "isDynamicBannerFeatureEnabled", "isDeepLinkContainsNoBlocker", "getCachedFreezeCode", "getCachedUserState", "", "getCachedFreezeStatus", "()I", "getCachedKycStatus", "onResume", "sendSTOErrorToH5", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRCommonNetworkCall;", "request", "isForWalletBalance", "showNetworkDialog", "(Lcom/paytmbank/networkmodule/PBCommonNetworkCall;Z)V", "casaAccountType", "openNewAddmoneyWalletFragment", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "onBackPressed", "Landroid/app/Activity;", "ctx", "callLoginActivity", "(Landroid/app/Activity;)V", "Landroid/content/Context;", "context", "attachBaseContext", "(Landroid/content/Context;)V", "isAccountExist", "isCasaAccountExist", AddMoneyConstants.THIRD_PARTY_ERROR, "casaAccountError", "kotlin.jvm.PlatformType", RkpDetection.RKP_TAG, "Ljava/lang/String;", "getTAG", "Lcom/airbnb/lottie/LottieAnimationView;", "mProgressView", "Lcom/airbnb/lottie/LottieAnimationView;", "mOrderID", "Lcom/paytmbank/walletnew/x0;", "viewModel", "Lcom/paytmbank/walletnew/x0;", "isForGiftVoucher", "Z", "isBankAddMoney", AddMoneyConstants.KEY_IS_CALLBACK_NEED, "doneButtonText", "isOrOffersEnabledFlow", "ismanualPromoEnabledFlowFinal", "isFromThirdPartyApp", "cachedFreezeCode", "cachedUserState", "cachedFreezeStatus", "I", "cachedKycStatus", "isVpaFeatureEnabled", "LD7/RFQ3AA8;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankTrace;", "swipeTrace", "LD7/RFQ3AA8;", "swipeTraceBalance", "Landroid/widget/TextView;", "tvErrorTop", "Landroid/widget/TextView;", "isCasaValueUpdated", "skipLogoutFlagInDeepLink", "skipLogout", "localWalletLandingJsonWithCasa$delegate", "Lkotlin/Lazy;", "getLocalWalletLandingJsonWithCasa", "localWalletLandingJsonWithCasa", "localWalletLandingJsonWithoutCasa$delegate", "getLocalWalletLandingJsonWithoutCasa", "localWalletLandingJsonWithoutCasa", "localWalletLandingJsonGeneric$delegate", "getLocalWalletLandingJsonGeneric", "localWalletLandingJsonGeneric", "isWalletTypeAndBlockerChecked", "isNotEligibleDeeplink", SFMiYa.KEY_KYC_STATE, "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMoneyNewActivity extends BaseActivity implements CasaAccountExistListener {
    private int cachedFreezeStatus;
    private String casaAccountType;
    private String doneButtonText;
    private boolean isBankAddMoney;
    private boolean isCallbackRequired;
    private boolean isCasaAccountExist;
    private boolean isCasaValueUpdated;
    private boolean isDeepLinkContainsNoBlocker;
    private boolean isDynamicBannerFeatureEnabled;
    private boolean isForGiftVoucher;
    private boolean isFromThirdPartyApp;
    private boolean isNotEligibleDeeplink;
    private boolean isOrOffersEnabledFlow;
    private boolean isSFLoadingTraceEnabled;
    private boolean isVpaFeatureEnabled;
    private boolean isWalletTypeAndBlockerChecked;
    private boolean ismanualPromoEnabledFlowFinal;
    private String kycState;
    private String mOrderID;
    private LottieAnimationView mProgressView;
    private boolean skipLogout;
    private boolean skipLogoutFlagInDeepLink;
    private D7.RFQ3AA8 swipeTrace;
    private D7.RFQ3AA8 swipeTraceBalance;
    private TextView tvErrorTop;
    private x0 viewModel;
    private final String TAG = AddMoneyNewActivity.class.getSimpleName();
    private String cachedFreezeCode = new String();
    private String cachedUserState = new String();
    private String cachedKycStatus = new String();

    /* JADX INFO: renamed from: localWalletLandingJsonWithCasa$delegate, reason: from kotlin metadata */
    private final Lazy localWalletLandingJsonWithCasa = LazyKt.lazy(new Function0() { // from class: t9.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyNewActivity.localWalletLandingJsonWithCasa_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: localWalletLandingJsonWithoutCasa$delegate, reason: from kotlin metadata */
    private final Lazy localWalletLandingJsonWithoutCasa = LazyKt.lazy(new Function0() { // from class: t9.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyNewActivity.localWalletLandingJsonWithoutCasa_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: localWalletLandingJsonGeneric$delegate, reason: from kotlin metadata */
    private final Lazy localWalletLandingJsonGeneric = LazyKt.lazy(new Function0() { // from class: t9.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyNewActivity.localWalletLandingJsonGeneric_delegate$lambda$2();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AnimatorListenerAdapter {
        public final /* synthetic */ TextView eszJ2B0a;

        public AAnYcst(TextView textView) {
            this.eszJ2B0a = textView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            this.eszJ2B0a.setVisibility(8);
            this.eszJ2B0a.setTranslationY(0.0f);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public LNd998w(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements CJRFetchUserDetailsManager.FetchUserDetailsListener {
        public MY3jR() {
        }

        public static final Unit aXYSYCVY(AddMoneyNewActivity addMoneyNewActivity) {
            addMoneyNewActivity.fetchUserDetailsAndCache();
            return Unit.INSTANCE;
        }

        public static final Unit eszJ2B0a(AddMoneyNewActivity addMoneyNewActivity) {
            addMoneyNewActivity.fetchUserDetailsAndCache();
            return Unit.INSTANCE;
        }

        @Override // com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager.FetchUserDetailsListener
        public void onError(WalletCommonErrorRes walletCommonErrorRes) {
            final AddMoneyNewActivity addMoneyNewActivity = AddMoneyNewActivity.this;
            addMoneyNewActivity.showAlertDialog(new Function0() { // from class: t9.JmXmcSi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AddMoneyNewActivity.MY3jR.eszJ2B0a(addMoneyNewActivity);
                }
            });
        }

        @Override // com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager.FetchUserDetailsListener
        public void onSuccess(CJRUserDetailsResponse cJRUserDetailsResponse) {
            if (cJRUserDetailsResponse != null) {
                AddMoneyNewActivity.this.checkForWalletTypeAndBlockerPage(cJRUserDetailsResponse);
            } else {
                final AddMoneyNewActivity addMoneyNewActivity = AddMoneyNewActivity.this;
                addMoneyNewActivity.showAlertDialog(new Function0() { // from class: t9.Jg4Z0Io9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AddMoneyNewActivity.MY3jR.aXYSYCVY(addMoneyNewActivity);
                    }
                });
            }
            AddMoneyNewActivity.this.pendingOnCreateWorkAndOpenAddMoneyWalletFragment();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements CJRFetchUserDetailsManager.FetchUserDetailsListener {
        public RFQ3AA8() {
        }

        @Override // com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager.FetchUserDetailsListener
        public void onError(WalletCommonErrorRes walletCommonErrorRes) {
            AddMoneyNewActivity.this.pendingOnCreateWorkAndOpenAddMoneyWalletFragment();
        }

        @Override // com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager.FetchUserDetailsListener
        public void onSuccess(CJRUserDetailsResponse cJRUserDetailsResponse) {
            AddMoneyNewActivity.this.pendingOnCreateWorkAndOpenAddMoneyWalletFragment();
        }
    }

    private final void addMoneySuccess() {
        Fragment fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(IN53Wicu.wallet_Fragment_container);
        if (fragmentYRhi0ouT instanceof c7) {
            ((c7) fragmentYRhi0ouT).egsKh();
        }
    }

    private final void checkAndLoadSFWalletLanding() {
        AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().isCasaAccountExist(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    public final void checkForWalletTypeAndBlockerPage(CJRUserDetailsResponse userDetailsResponse) {
        String freezeCode;
        String userState;
        boolean z10;
        String kycStatus;
        Integer freezeStatus;
        this.isWalletTypeAndBlockerChecked = true;
        CJRUserDetailsResponse.Response response = userDetailsResponse.getResponse();
        String str = "";
        if (response == null || (freezeCode = response.getFreezeCode()) == null) {
            freezeCode = "";
        }
        this.cachedFreezeCode = freezeCode;
        CJRUserDetailsResponse.Response response2 = userDetailsResponse.getResponse();
        if (response2 == null || (userState = response2.getUserState()) == null) {
            userState = "";
        }
        this.cachedUserState = userState;
        CJRUserDetailsResponse.Response response3 = userDetailsResponse.getResponse();
        this.cachedFreezeStatus = (response3 == null || (freezeStatus = response3.getFreezeStatus()) == null) ? 0 : freezeStatus.intValue();
        CJRUserDetailsResponse.Response response4 = userDetailsResponse.getResponse();
        if (response4 != null && (kycStatus = response4.getKycStatus()) != null) {
            str = kycStatus;
        }
        this.cachedKycStatus = str;
        if (this.isDeepLinkContainsNoBlocker) {
            z10 = false;
        } else {
            Latkr latkr = Latkr.eszJ2B0a;
            CJRUserDetailsResponse.Response response5 = userDetailsResponse.getResponse();
            if (latkr.eLbhX59K(response5 != null ? response5.getShowBlocker() : null)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        setShowBlocker(z10);
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        if (!Latkr.zDWsfFRp(Latkr.aXYSYCVY(companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_WALLET_ELIGIBLE_RBI_WALLET_TYPE_LIST, AddMoneyConstants.AM_WALLET_ELIGIBLE_RBI_WALLET_TYPE_LIST)), this.cachedKycStatus)) {
            this.isNotEligibleDeeplink = true;
            companion.getAddMoneyListener().handleDeepLink(this, companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_WALLET_MIN_KYC_DEEPLINK, "paytmmp://min_kyc?featuretype=popup"), null);
            finish();
        } else {
            if (getShowBlocker()) {
                openBlockerPage();
                return;
            }
            if ((StringsKt.equals(this.cachedUserState, "INACTIVE", true) || this.cachedFreezeCode.length() > 0) && this.isFromThirdPartyApp) {
                Intent intent = new Intent();
                intent.putExtra(AddMoneyConstants.THIRD_PARTY_ERROR, QLQNwrw.WALLET_INACTIVE.b());
                setResult(0, intent);
                finish();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c5  */
    private final void checkPaymentStatus(String orderID) {
        boolean z10;
        Intent intentPutExtra;
        ZKBAd zKBAdHOufK;
        String str;
        ZKBAd zKBAdHOufK2;
        String str2;
        ZKBAd zKBAdNimiGA;
        JQAVH jqavhHE6Cgm;
        JQAVH jqavhHE6Cgm2;
        String strTGEOvI2;
        JQAVH jqavhDqdxF;
        JQAVH jqavhDqdxF2;
        this.mOrderID = orderID;
        addMoneySuccess();
        x0 x0Var = this.viewModel;
        if (x0Var != null && (jqavhDqdxF2 = x0Var.dqdxF()) != null) {
        }
        x0 x0Var2 = this.viewModel;
        if ((x0Var2 == null || (jqavhDqdxF = x0Var2.dqdxF()) == null) ? false : Intrinsics.areEqual(jqavhDqdxF.get(), Boolean.TRUE)) {
            Intent intent = new Intent();
            Fragment fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(IN53Wicu.wallet_Fragment_container);
            if (fragmentYRhi0ouT instanceof c7) {
                strTGEOvI2 = ((c7) fragmentYRhi0ouT).tGEOvI2();
                Intrinsics.checkNotNull(strTGEOvI2);
            } else {
                strTGEOvI2 = "";
            }
            intent.putExtra("amount", strTGEOvI2);
            intent.putExtra("orderId", orderID);
            setResult(-1, intent);
            finish();
            return;
        }
        if (this.isForGiftVoucher) {
            intentPutExtra = new Intent(this, (Class<?>) AddMoneyToGvSelfStatusActivity.class);
        } else {
            x0 x0Var3 = this.viewModel;
            if ((x0Var3 == null || (zKBAdNimiGA = x0Var3.nimiGA()) == null) ? false : Intrinsics.areEqual(zKBAdNimiGA.getValue(), Boolean.FALSE)) {
                x0 x0Var4 = this.viewModel;
                if ((x0Var4 == null || (zKBAdHOufK2 = x0Var4.hOufK()) == null || (str2 = (String) zKBAdHOufK2.getValue()) == null || !StringsKt.equals(str2, "PENDING", true)) ? false : true) {
                    z10 = false;
                } else {
                    x0 x0Var5 = this.viewModel;
                    if ((x0Var5 == null || (zKBAdHOufK = x0Var5.hOufK()) == null || (str = (String) zKBAdHOufK.getValue()) == null || !StringsKt.equals(str, AddMoneyConstants.STATUS_IN_PROGRESS, true)) ? false : true) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
            } else {
                z10 = false;
            }
            intentPutExtra = new Intent(this, (Class<?>) AddMoneyToWalletPostTxnActivity.class).putExtra(AddMoneyConstants.KEY_SETUP_AUTOMATIC_ADD_MONEY_VIEW, z10);
            Intrinsics.checkNotNull(intentPutExtra);
        }
        boolean z11 = this.isCallbackRequired;
        if (z11) {
            intentPutExtra.putExtra(AddMoneyConstants.KEY_IS_CALLBACK_NEED, z11);
            intentPutExtra.putExtra(AddMoneyConstants.EXTRA_DONE_BUTTON_TEXT, this.doneButtonText);
            intentPutExtra.addFlags(33554432);
        }
        intentPutExtra.putExtra(AddMoneyConstants.DO_CHECK_ORDER_STATUS_BY_POLLING, true);
        intentPutExtra.putExtra("order_id", orderID);
        x0 x0Var6 = this.viewModel;
        String str3 = null;
        String str4 = (x0Var6 == null || (jqavhHE6Cgm2 = x0Var6.hE6Cgm()) == null) ? null : (String) jqavhHE6Cgm2.get();
        if (!(str4 == null || str4.length() == 0)) {
            x0 x0Var7 = this.viewModel;
            if (x0Var7 != null && (jqavhHE6Cgm = x0Var7.hE6Cgm()) != null) {
                str3 = (String) jqavhHE6Cgm.get();
            }
            intentPutExtra.putExtra("source", str3);
        }
        startActivity(intentPutExtra);
        if (this.isCallbackRequired) {
            finish();
        }
    }

    private final void dismissLogoutDialog(DialogInterface dialog) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        dialog.dismiss();
    }

    private final void fetchKycState() {
        if (!Lx1jI.eGN7m5(this)) {
            showNetworkDialog((PBCommonNetworkCall) null, false);
            return;
        }
        setFetchUserObserver();
        CLofV.mTWLV(this.mProgressView);
        x0 x0Var = this.viewModel;
        if (x0Var != null) {
            x0Var.vvJ24K();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchUserDetailsAndCache() {
        CJRFetchUserDetailsManager.fetchUserDetailsAndCache$default(FetchUserDetailsIntent.DATA_MISMATCH, new MY3jR(), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishThisActivity() {
        if (!this.skipLogout) {
            AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().clearBankToken();
        }
        finish();
    }

    private final String getH5JsonString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_msg", "session_timeout");
            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, 20);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    private final String getLocalWalletLandingJsonGeneric() {
        return (String) this.localWalletLandingJsonGeneric.getValue();
    }

    private final String getLocalWalletLandingJsonWithCasa() {
        return (String) this.localWalletLandingJsonWithCasa.getValue();
    }

    private final String getLocalWalletLandingJsonWithoutCasa() {
        return (String) this.localWalletLandingJsonWithoutCasa.getValue();
    }

    private final void hideTopSnackbarError() {
        TextView textView = this.tvErrorTop;
        if (textView == null || textView.getVisibility() != 0) {
            return;
        }
        textView.animate().alpha(0.0f).translationY(-200.0f).setDuration(300L).setListener(new AAnYcst(textView));
    }

    private final void initErrorObserver() {
        ZKBAd zKBAdP7HVIC;
        ZKBAd zKBAdBbHLTg0;
        ZKBAd zKBAdCS1hSU;
        AfGFIA afGFIACsdTuPIG;
        ZKBAd zKBAdT6NhO2;
        ZKBAd zKBAdXaBTL6e;
        ZKBAd zKBAdZnIff;
        x0 x0Var = this.viewModel;
        if (x0Var != null && (zKBAdZnIff = x0Var.znIff()) != null) {
            zKBAdZnIff.observe(this, new RNKsLmd() { // from class: t9.O5Z56VT6
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AddMoneyNewActivity.initErrorObserver$lambda$11(this.njNibPNp, (YHkH3a) obj);
                }
            });
        }
        x0 x0Var2 = this.viewModel;
        if (x0Var2 != null && (zKBAdXaBTL6e = x0Var2.xaBTL6e()) != null) {
            zKBAdXaBTL6e.observe(this, new RNKsLmd() { // from class: t9.AXWzg4r
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AddMoneyNewActivity.initErrorObserver$lambda$13(this.njNibPNp, (YHkH3a) obj);
                }
            });
        }
        x0 x0Var3 = this.viewModel;
        if (x0Var3 != null && (zKBAdT6NhO2 = x0Var3.t6NhO2()) != null) {
            zKBAdT6NhO2.observe(this, new RNKsLmd() { // from class: t9.AAnYcst
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AddMoneyNewActivity.initErrorObserver$lambda$14(this.njNibPNp, (YHkH3a) obj);
                }
            });
        }
        x0 x0Var4 = this.viewModel;
        if (x0Var4 != null && (afGFIACsdTuPIG = x0Var4.csdTuPIG()) != null) {
            afGFIACsdTuPIG.observe(this, new RNKsLmd() { // from class: t9.RFQ3AA8
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AddMoneyNewActivity.initErrorObserver$lambda$17(this.njNibPNp, (Boolean) obj);
                }
            });
        }
        x0 x0Var5 = this.viewModel;
        if (x0Var5 != null && (zKBAdCS1hSU = x0Var5.cS1hSU()) != null) {
            zKBAdCS1hSU.observe(this, new RNKsLmd() { // from class: t9.LNd998w
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AddMoneyNewActivity.initErrorObserver$lambda$19(this.njNibPNp, (Double) obj);
                }
            });
        }
        x0 x0Var6 = this.viewModel;
        if (x0Var6 != null && (zKBAdBbHLTg0 = x0Var6.bbHLTg0()) != null) {
            zKBAdBbHLTg0.observe(this, new RNKsLmd() { // from class: t9.N1vNRFSd
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AddMoneyNewActivity.initErrorObserver$lambda$20(this.njNibPNp, (Boolean) obj);
                }
            });
        }
        x0 x0Var7 = this.viewModel;
        if (x0Var7 == null || (zKBAdP7HVIC = x0Var7.p7HVIC()) == null) {
            return;
        }
        zKBAdP7HVIC.observe(this, new RNKsLmd() { // from class: t9.XbU7b
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AddMoneyNewActivity.initErrorObserver$lambda$21(this.njNibPNp, (Pair) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initErrorObserver$lambda$11(AddMoneyNewActivity addMoneyNewActivity, YHkH3a yHkH3a) {
        if (yHkH3a != null) {
            addMoneyNewActivity.showEmptyBalance();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initErrorObserver$lambda$13(AddMoneyNewActivity addMoneyNewActivity, YHkH3a yHkH3a) {
        XyHtCm.eszJ2B0a(yHkH3a.eszJ2B0a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initErrorObserver$lambda$14(AddMoneyNewActivity addMoneyNewActivity, YHkH3a yHkH3a) {
        showNetworkDialog$default(addMoneyNewActivity, (PBCommonNetworkCall) yHkH3a.eszJ2B0a(), false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initErrorObserver$lambda$17(AddMoneyNewActivity addMoneyNewActivity, Boolean bool) {
        x0 x0Var;
        JQAVH jqavhHdY4U1I;
        x0 x0Var2;
        JQAVH jqavhAhGz5t;
        if (bool.booleanValue()) {
            CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
            String prefMainWalletBalance = cJRWalletUtility.getPrefMainWalletBalance(addMoneyNewActivity);
            if (prefMainWalletBalance != null && prefMainWalletBalance.length() != 0 && (x0Var2 = addMoneyNewActivity.viewModel) != null && (jqavhAhGz5t = x0Var2.ahGz5t()) != null) {
                jqavhAhGz5t.set(addMoneyNewActivity.getString(KOcix7AQ.your_avialbale_balance, Lx1jI.asrpyB(prefMainWalletBalance)));
            }
            String prefVoucherBalance = cJRWalletUtility.getPrefVoucherBalance(addMoneyNewActivity);
            if (prefVoucherBalance == null || prefVoucherBalance.length() == 0 || (x0Var = addMoneyNewActivity.viewModel) == null || (jqavhHdY4U1I = x0Var.hdY4U1I()) == null) {
                return;
            }
            jqavhHdY4U1I.set(addMoneyNewActivity.getString(KOcix7AQ.your_avialbale_balance, Lx1jI.asrpyB(prefVoucherBalance)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initErrorObserver$lambda$19(AddMoneyNewActivity addMoneyNewActivity, Double d10) {
        JQAVH jqavhRJf1uA1G;
        AfGFIA afGFIAD1Kf5;
        if (d10 != null) {
            double dDoubleValue = d10.doubleValue();
            String str = addMoneyNewActivity.getString(KOcix7AQ.uam_rupee_symbol) + Lx1jI.asrpyB(String.valueOf(dDoubleValue));
            x0 x0Var = addMoneyNewActivity.viewModel;
            if (x0Var != null && (afGFIAD1Kf5 = x0Var.d1Kf5()) != null) {
                afGFIAD1Kf5.setValue(str);
            }
            x0 x0Var2 = addMoneyNewActivity.viewModel;
            if (x0Var2 == null || (jqavhRJf1uA1G = x0Var2.rJf1uA1G()) == null) {
                return;
            }
            x0 x0Var3 = addMoneyNewActivity.viewModel;
            jqavhRJf1uA1G.set(x0Var3 != null ? x0Var3.j7Fl83((String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null)), (String) CollectionsKt.lastOrNull(StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null))) : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initErrorObserver$lambda$20(AddMoneyNewActivity addMoneyNewActivity, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            addMoneyNewActivity.sendSTOErrorToH5();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initErrorObserver$lambda$21(AddMoneyNewActivity addMoneyNewActivity, Pair pair) {
        if (((Boolean) pair.getFirst()).booleanValue()) {
            addMoneyNewActivity.showErrorInTopSnackbar((String) pair.getSecond());
        } else {
            addMoneyNewActivity.hideTopSnackbarError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initObserver() {
        ZKBAd zKBAdLOS5q;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (zKBAdLOS5q = x0Var.lOS5q()) == null) {
            return;
        }
        zKBAdLOS5q.observe(this, new LNd998w(new Function1() { // from class: t9.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMoneyNewActivity.initObserver$lambda$5(this.njNibPNp, (Pair) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initObserver$lambda$5(AddMoneyNewActivity addMoneyNewActivity, Pair pair) {
        addMoneyNewActivity.loadSfWalletLandingFragment(((Boolean) pair.getFirst()).booleanValue(), (String) pair.getSecond());
        return Unit.INSTANCE;
    }

    private final void isManualPromoEnabled() {
        String strANB31q = Lx1jI.aNB31q(this);
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
        Intrinsics.checkNotNull(strANB31q);
        String stringfromGTM = addMoneyListener.getStringfromGTM(AddMoneyGTMConstants.AM_IS_MANUAL_PROMO_ENABLED_VERSION, strANB31q);
        boolean z10 = false;
        if (companion.getAddMoneyListener().getBooleanValueFromGTM(AddMoneyGTMConstants.AM_MANUAL_PROMO_FLOW_KEY, false) && stringfromGTM.length() > 0 && CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q)) {
            z10 = true;
        }
        this.ismanualPromoEnabledFlowFinal = z10;
    }

    private final void isOrOffersNewFlowEnabled() {
        String strANB31q = Lx1jI.aNB31q(this);
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
        Intrinsics.checkNotNull(strANB31q);
        String stringfromGTM = addMoneyListener.getStringfromGTM(AddMoneyGTMConstants.AM_IS_OR_OFFERS_ENABLED_VERSION, strANB31q);
        this.isOrOffersEnabledFlow = companion.getAddMoneyListener().getBooleanValueFromGTM(AddMoneyGTMConstants.AM_NEW_PROMO_FLOW_KEY, true) && stringfromGTM.length() > 0 && CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q);
    }

    private final void loadSfWalletLandingFragment(boolean isCasaExist, String remoteJson) {
        Bundle bundle = new Bundle();
        if (getIntent() != null) {
            if (getIntent().hasExtra("amount")) {
                bundle.putDouble("amount", getIntent().getDoubleExtra("amount", 0.0d));
            }
            if (getIntent().hasExtra("tab")) {
                bundle.putString("tab", getIntent().getStringExtra("tab"));
            }
            if (getIntent().hasExtra("take_to_pg_page")) {
                bundle.putString("take_to_pg_page", getIntent().getStringExtra("take_to_pg_page"));
            }
        }
        bundle.putBoolean(UtilsConstants.IS_OR_OFFER_FLOW_ENABLED, this.isOrOffersEnabledFlow);
        bundle.putBoolean(UtilsConstants.IS_MANUAL_PROMO_FLOW_ENABLED, this.ismanualPromoEnabledFlowFinal);
        bundle.putBoolean(UtilsConstants.IS_VPA_FEATURE_ENABLED, this.isVpaFeatureEnabled);
        bundle.putBoolean(UtilsConstants.IS_FROM_THIRD_PARTY_APP, this.isFromThirdPartyApp);
        bundle.putBoolean(UtilsConstants.IS_CASA_ACCOUNT_EXIST, isCasaExist);
        bundle.putString(UtilsConstants.CASA_ACCOUNT_TYPE, this.casaAccountType);
        c7 c7Var = new c7();
        if (AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().isStaging() || remoteJson == null || remoteJson.length() == 0) {
            remoteJson = d.eszJ2B0a.osx7Pl0E(getLocalWalletLandingJsonGeneric(), this);
        }
        bundle.putSerializable(SFConstants.PRE_FETCHED_RESPONSE, (HomeResponse) new Gson().fromJson(remoteJson, HomeResponse.class));
        c7Var.setArguments(bundle);
        getSupportFragmentManager().rtsRj().oyaOvpOs(IN53Wicu.wallet_Fragment_container, c7Var).oZ7qYn("SFWalletLandingFragment").qLLw0g();
        CLofV.bsO5Vo(this.mProgressView);
    }

    public static /* synthetic */ void loadSfWalletLandingFragment$default(AddMoneyNewActivity addMoneyNewActivity, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        addMoneyNewActivity.loadSfWalletLandingFragment(z10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String localWalletLandingJsonGeneric_delegate$lambda$2() {
        return "walletlandinggeneric.json";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String localWalletLandingJsonWithCasa_delegate$lambda$0() {
        return "walletlandingwithcasa.json";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String localWalletLandingJsonWithoutCasa_delegate$lambda$1() {
        return "walletlandingwithoutcasa.json";
    }

    private final void setFetchUserObserver() {
        ZKBAd zKBAdDPwO8aR;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (zKBAdDPwO8aR = x0Var.dPwO8aR()) == null) {
            return;
        }
        zKBAdDPwO8aR.observe(this, new LNd998w(new Function1() { // from class: t9.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMoneyNewActivity.setFetchUserObserver$lambda$32(this.njNibPNp, (String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setFetchUserObserver$lambda$32(AddMoneyNewActivity addMoneyNewActivity, String str) {
        if (str == null || str.length() == 0) {
            CLofV.bsO5Vo(addMoneyNewActivity.mProgressView);
            showErrorDialog$default(addMoneyNewActivity, null, 1, null);
        } else {
            addMoneyNewActivity.kycState = str;
            addMoneyNewActivity.checkAndLoadSFWalletLanding();
        }
        return Unit.INSTANCE;
    }

    private final void setObserver() {
        AfGFIA afGFIAI8UtiT;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (afGFIAI8UtiT = x0Var.i8UtiT()) == null) {
            return;
        }
        afGFIAI8UtiT.observe(this, new LNd998w(new Function1() { // from class: t9.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMoneyNewActivity.setObserver$lambda$31(this.njNibPNp, (DztMZac) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setObserver$lambda$31(AddMoneyNewActivity addMoneyNewActivity, DztMZac dztMZac) {
        if (dztMZac != null) {
            if (dztMZac.eLbhX59K() == Rd6mON.SUCCESS) {
                Object objEszJ2B0a = dztMZac.eszJ2B0a();
                Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type com.paytmbank.walletnew.walletlanding.model.tokengeneration.ValidateTokenApiResponse");
                AWBQ0Hz aWBQ0Hz = (AWBQ0Hz) objEszJ2B0a;
                Integer responseCode = aWBQ0Hz.getResponseCode();
                if (responseCode == null || responseCode.intValue() != 200) {
                    String message = aWBQ0Hz.getMessage();
                    if (message == null) {
                        message = addMoneyNewActivity.getString(KOcix7AQ.some_went_wrong);
                        Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                    }
                    Lx1jI.iu8f9oI(addMoneyNewActivity, addMoneyNewActivity.getString(KOcix7AQ.error), message);
                } else {
                    addMoneyNewActivity.finish();
                }
            } else if (dztMZac.eLbhX59K() == Rd6mON.ERROR) {
                String string = addMoneyNewActivity.getString(KOcix7AQ.some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if ((dztMZac.aXYSYCVY() instanceof PBNetworkCustomError) && dztMZac.aXYSYCVY() != null) {
                    Throwable thAXYSYCVY = dztMZac.aXYSYCVY();
                    Intrinsics.checkNotNull(thAXYSYCVY, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkCustomError");
                    if (((PBNetworkCustomError) thAXYSYCVY).getAlertMessage() != null) {
                        Throwable thAXYSYCVY2 = dztMZac.aXYSYCVY();
                        Intrinsics.checkNotNull(thAXYSYCVY2, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkCustomError");
                        string = ((PBNetworkCustomError) thAXYSYCVY2).getAlertMessage();
                        Intrinsics.checkNotNull(string);
                    }
                }
                Lx1jI.iu8f9oI(addMoneyNewActivity, addMoneyNewActivity.getString(KOcix7AQ.error), string);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAlertDialog$lambda$6(Function0 function0, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAlertDialog$lambda$7(AddMoneyNewActivity addMoneyNewActivity, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        addMoneyNewActivity.finishThisActivity();
    }

    private final void showCombinedStatus(String subscriptionId) {
        JQAVH jqavhHE6Cgm;
        JQAVH jqavhHE6Cgm2;
        if (subscriptionId == null || subscriptionId.length() == 0) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) AddMoneyToWalletPostTxnActivity.class);
        boolean z10 = this.isCallbackRequired;
        if (z10) {
            intent.putExtra(AddMoneyConstants.KEY_IS_CALLBACK_NEED, z10);
            intent.putExtra(AddMoneyConstants.EXTRA_DONE_BUTTON_TEXT, this.doneButtonText);
            intent.addFlags(33554432);
        }
        intent.putExtra(AddMoneyConstants.DO_CHECK_ORDER_STATUS_BY_POLLING, false);
        intent.putExtra(AddMoneyConstants.IS_ADD_MONEY_POST_TXN_AUTOMATIC, true);
        intent.putExtra(AddMoneyConstants.SUBSCRIPTION_ID, subscriptionId);
        intent.putExtra(AddMoneyConstants.ADD_MONEY_KYC_STATUS, XbU7b.oZ7qYn());
        x0 x0Var = this.viewModel;
        String str = null;
        String str2 = (x0Var == null || (jqavhHE6Cgm2 = x0Var.hE6Cgm()) == null) ? null : (String) jqavhHE6Cgm2.get();
        if (str2 != null && str2.length() != 0) {
            x0 x0Var2 = this.viewModel;
            if (x0Var2 != null && (jqavhHE6Cgm = x0Var2.hE6Cgm()) != null) {
                str = (String) jqavhHE6Cgm.get();
            }
            intent.putExtra("source", str);
        }
        startActivity(intent);
    }

    private final void showEmptyBalance() {
        String name;
        JQAVH jqavhRJf1uA1G;
        x0 x0Var = this.viewModel;
        if (x0Var != null && (jqavhRJf1uA1G = x0Var.rJf1uA1G()) != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            StyleSpan styleSpan = new StyleSpan(1);
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) getString(KOcix7AQ.am_sf_no_amount_text));
            spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
            jqavhRJf1uA1G.set(spannableStringBuilder);
        }
        x0 x0Var2 = this.viewModel;
        if (x0Var2 != null) {
            x0Var2.mam7B(false);
        }
        try {
            String str = this.TAG;
            new N1vNRFSd();
            Method enclosingMethod = N1vNRFSd.class.getEnclosingMethod();
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.SF_WALLET_LANDING, new HawkEyeFlowName(str, (enclosingMethod == null || (name = enclosingMethod.getName()) == null) ? "" : name, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()), SDKConstants.API_ERROR, "WALLET_LANDING", null, 32, null), "Empty Balance text showing " + getString(KOcix7AQ.am_sf_no_amount_text), "");
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private final void showErrorDialog(String errorMsg) {
        String string = getString(KOcix7AQ.p2b_error_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(KOcix7AQ.p2b_something_went_wrong_please_try);
        if (TextUtils.isEmpty(errorMsg)) {
            errorMsg = string2;
        }
        final JmXmcSi jmXmcSi = new JmXmcSi(this);
        jmXmcSi.setTitle(string);
        jmXmcSi.zDWsfFRp(errorMsg);
        jmXmcSi.setCancelable(false);
        jmXmcSi.eLbhX59K(-2, getString(KOcix7AQ.p2b_ok), new View.OnClickListener() { // from class: t9.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMoneyNewActivity.showErrorDialog$lambda$33(jmXmcSi, this, view);
            }
        });
        jmXmcSi.eLbhX59K(-1, getString(KOcix7AQ.retry), new View.OnClickListener() { // from class: t9.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMoneyNewActivity.showErrorDialog$lambda$34(jmXmcSi, this, view);
            }
        });
        jmXmcSi.show();
    }

    public static /* synthetic */ void showErrorDialog$default(AddMoneyNewActivity addMoneyNewActivity, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        addMoneyNewActivity.showErrorDialog(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showErrorDialog$lambda$33(JmXmcSi jmXmcSi, AddMoneyNewActivity addMoneyNewActivity, View view) {
        jmXmcSi.dismiss();
        addMoneyNewActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showErrorDialog$lambda$34(JmXmcSi jmXmcSi, AddMoneyNewActivity addMoneyNewActivity, View view) {
        jmXmcSi.dismiss();
        addMoneyNewActivity.fetchKycState();
    }

    private final void showErrorInTopSnackbar(String msg) {
        TextView textView = this.tvErrorTop;
        if (textView == null || textView.getVisibility() == 0) {
            return;
        }
        textView.setTranslationY(-200.0f);
        textView.setVisibility(0);
        if (msg == null || msg.length() == 0) {
            msg = getString(KOcix7AQ.some_went_wrong);
        }
        textView.setText(msg);
        textView.animate().alpha(1.0f).translationY(0.0f).setDuration(300L);
    }

    public static /* synthetic */ void showNetworkDialog$default(AddMoneyNewActivity addMoneyNewActivity, PBCommonNetworkCall pBCommonNetworkCall, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        addMoneyNewActivity.showNetworkDialog(pBCommonNetworkCall, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNetworkDialog$lambda$22(AddMoneyNewActivity addMoneyNewActivity, PBCommonNetworkCall pBCommonNetworkCall, boolean z10, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        if (!Lx1jI.eGN7m5(addMoneyNewActivity)) {
            addMoneyNewActivity.showNetworkDialog(pBCommonNetworkCall, z10);
            return;
        }
        x0 x0Var = addMoneyNewActivity.viewModel;
        if (x0Var != null) {
            x0Var.gSaZIdj(true);
        }
        pBCommonNetworkCall.performNetworkRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNetworkDialog$lambda$23(AddMoneyNewActivity addMoneyNewActivity, boolean z10, PBCommonNetworkCall pBCommonNetworkCall, DialogInterface dialogInterface, int i10) {
        dialogInterface.cancel();
        if (!Lx1jI.eGN7m5(addMoneyNewActivity)) {
            addMoneyNewActivity.showNetworkDialog(pBCommonNetworkCall, z10);
            return;
        }
        if (!z10) {
            addMoneyNewActivity.fetchKycState();
            return;
        }
        x0 x0Var = addMoneyNewActivity.viewModel;
        if (x0Var != null) {
            x0Var.cD2sVQK();
        }
    }

    private final void startSwipeTrace() {
        D7.RFQ3AA8 rfq3aa8 = this.swipeTrace;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        this.swipeTrace = null;
        D7.RFQ3AA8 rfq3aa8AXYSYCVY = D7.RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg(AddMoneyConstants.SCREEN_NAME_SF_WALLET_LANDING, AddMoneyConstants.FLOW_NAME_SF_WALLET_LANDING));
        this.swipeTrace = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("SFWalletLanding_SwipeToSFWalletLanding");
        }
    }

    private final void startSwipeTraceForPaytmBalance() {
        D7.RFQ3AA8 rfq3aa8 = this.swipeTraceBalance;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
        this.swipeTraceBalance = null;
        D7.RFQ3AA8 rfq3aa8AXYSYCVY = D7.RFQ3AA8.rjljd6i.aXYSYCVY(new GU39Hcg(AddMoneyConstants.SCREEN_NAME_SF_WALLET_LANDING, AddMoneyConstants.FLOW_NAME_SF_WALLET_LANDING_PAYTM_BALANCE));
        this.swipeTraceBalance = rfq3aa8AXYSYCVY;
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.uTIfLNK0("SFWalletLanding_SwipeToPaytmBalance");
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (context != null) {
            super.attachBaseContext(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().wrapContext(context));
        }
    }

    public final void callLoginActivity(Activity ctx) {
        if (ctx == null) {
            return;
        }
        Intent intentForAJRAuthActivity = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getIntentForAJRAuthActivity(this);
        intentForAJRAuthActivity.putExtra("launchSignUp", false);
        intentForAJRAuthActivity.putExtra(SFMiYa.SET_RESULT_REQUIRED, true);
        intentForAJRAuthActivity.putExtra("VERTICAL_NAME", PBCommonNetworkCall.VerticalId.PB_WALLET);
        ctx.startActivityForResult(intentForAJRAuthActivity, 301);
    }

    @Override // com.paytmbank.walletnew.utils.CasaAccountExistListener
    public void casaAccountError(String error) {
        this.isCasaValueUpdated = true;
        this.casaAccountType = null;
        this.isCasaAccountExist = true;
        openNewAddmoneyWalletFragment(true, null);
    }

    public final String getCachedFreezeCode() {
        return this.cachedFreezeCode;
    }

    public final int getCachedFreezeStatus() {
        return this.cachedFreezeStatus;
    }

    public final String getCachedKycStatus() {
        return this.cachedKycStatus;
    }

    public final String getCachedUserState() {
        return this.cachedUserState;
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.paytmbank.walletnew.utils.CasaAccountExistListener
    public void isCasaAccountExist(boolean isAccountExist, String casaAccountType) {
        this.isCasaValueUpdated = true;
        this.casaAccountType = casaAccountType;
        this.isCasaAccountExist = isAccountExist;
        openNewAddmoneyWalletFragment(isAccountExist, casaAccountType);
    }

    /* JADX INFO: renamed from: isDeepLinkContainsNoBlocker, reason: from getter */
    public final boolean getIsDeepLinkContainsNoBlocker() {
        return this.isDeepLinkContainsNoBlocker;
    }

    /* JADX INFO: renamed from: isDynamicBannerFeatureEnabled, reason: from getter */
    public final boolean getIsDynamicBannerFeatureEnabled() {
        return this.isDynamicBannerFeatureEnabled;
    }

    /* JADX INFO: renamed from: isSFLoadingTraceEnabled, reason: from getter */
    public final boolean getIsSFLoadingTraceEnabled() {
        return this.isSFLoadingTraceEnabled;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        JQAVH jqavhDqdxF;
        JQAVH jqavhHE6Cgm;
        JQAVH jqavhHE6Cgm2;
        JQAVH jqavhDqdxF2;
        String stringExtra;
        String strDQccS3;
        JQAVH jqavhDqdxF3;
        super.onActivityResult(requestCode, resultCode, data);
        x0 x0Var = this.viewModel;
        if (x0Var != null && (jqavhDqdxF3 = x0Var.dqdxF()) != null) {
        }
        x0 x0Var2 = this.viewModel;
        if (x0Var2 != null) {
            x0Var2.w3z30k();
        }
        String str = "";
        boolean zAreEqual = false;
        if (resultCode != -1) {
            if (requestCode == 104) {
                x0 x0Var3 = this.viewModel;
                if (x0Var3 != null && x0Var3.w3z30k()) {
                    if (data == null || !data.hasExtra("response")) {
                        return;
                    }
                    setResult(0, data);
                    finish();
                    return;
                }
            }
            if (requestCode == 1001) {
                x0 x0Var4 = this.viewModel;
                if (x0Var4 != null) {
                    String strDQccS4 = x0Var4.dQccS3();
                    x0Var4.ygu2r(strDQccS4 != null ? strDQccS4 : "", true);
                    return;
                }
                return;
            }
            if (requestCode == 3 || requestCode == 301) {
                finish();
                return;
            }
            Fragment fragmentYRhi0ouT = getSupportFragmentManager().yRhi0ouT(IN53Wicu.wallet_Fragment_container);
            if (fragmentYRhi0ouT instanceof c7) {
                ((c7) fragmentYRhi0ouT).eQJA4mG();
            }
            x0 x0Var5 = this.viewModel;
            if (x0Var5 != null && (jqavhDqdxF = x0Var5.dqdxF()) != null) {
                zAreEqual = Intrinsics.areEqual(jqavhDqdxF.get(), Boolean.TRUE);
            }
            if (zAreEqual) {
                Intent intent = new Intent();
                intent.putExtra(AddMoneyConstants.THIRD_PARTY_ERROR, QLQNwrw.PAYMENT_FAILED.b());
                setResult(1, intent);
                finish();
                return;
            }
            return;
        }
        String stringExtra2 = null;
        if (requestCode != 3) {
            if (requestCode == 104) {
                if (data != null) {
                    String stringExtra3 = data.getStringExtra("intent_extra_wallet_order_id");
                    boolean booleanExtra = data.getBooleanExtra("intent_extra_wallet_is_payment_cancelled", false);
                    String stringExtra4 = data.getStringExtra("pg_screen");
                    this.isForGiftVoucher = data.getBooleanExtra(CJRWalletConstants.IS_FOR_GIFT_VOUCHER, false);
                    this.isBankAddMoney = data.getBooleanExtra("is_bank_add_money", false);
                    if (booleanExtra && StringsKt.equals("2", stringExtra4, true)) {
                        checkPaymentStatus(stringExtra3);
                        return;
                    }
                    if (!booleanExtra) {
                        checkPaymentStatus(stringExtra3);
                        return;
                    }
                    x0 x0Var6 = this.viewModel;
                    if (x0Var6 != null && (jqavhDqdxF2 = x0Var6.dqdxF()) != null) {
                        zAreEqual = Intrinsics.areEqual(jqavhDqdxF2.get(), Boolean.TRUE);
                    }
                    if (zAreEqual) {
                        checkPaymentStatus(stringExtra3);
                        return;
                    }
                    return;
                }
                return;
            }
            if (requestCode != 301) {
                if (requestCode != 1001) {
                    if (requestCode != 1004) {
                        return;
                    }
                    if (data != null) {
                        data.getStringExtra("order_id");
                    }
                    if (data != null) {
                        data.getBooleanExtra(SFMiYa.EXTRA_IS_CANCEL, false);
                    }
                    String stringExtra5 = data != null ? data.getStringExtra("retry_allowed") : null;
                    Fragment fragmentYRhi0ouT2 = getSupportFragmentManager().yRhi0ouT(IN53Wicu.wallet_Fragment_container);
                    if (StringsKt.equals("true", stringExtra5, true)) {
                        stringExtra2 = data != null ? data.getStringExtra("error_message") : null;
                        if (TextUtils.isEmpty(stringExtra2)) {
                            stringExtra2 = getResources().getString(KOcix7AQ.error);
                        }
                        if (fragmentYRhi0ouT2 instanceof c7) {
                            ((c7) fragmentYRhi0ouT2).jwHWK(stringExtra2);
                        }
                        Lx1jI.iu8f9oI(this, "Error", stringExtra2);
                        return;
                    }
                    return;
                }
                if (data == null || (stringExtra = data.getStringExtra("response")) == null) {
                    return;
                }
                try {
                    if (d.eszJ2B0a.q1ORKN(new JSONObject(stringExtra))) {
                        x0 x0Var7 = this.viewModel;
                        if (x0Var7 != null && (strDQccS3 = x0Var7.dQccS3()) != null) {
                            str = strDQccS3;
                        }
                        showCombinedStatus(str);
                        Unit unit = Unit.INSTANCE;
                        return;
                    }
                    x0 x0Var8 = this.viewModel;
                    if (x0Var8 != null) {
                        String strDQccS5 = x0Var8.dQccS3();
                        if (strDQccS5 != null) {
                            str = strDQccS5;
                        }
                        x0Var8.ygu2r(str, true);
                        Unit unit2 = Unit.INSTANCE;
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    Unit unit3 = Unit.INSTANCE;
                    return;
                }
            }
        }
        if (Lx1jI.ywA25jds(getApplicationContext())) {
            Intent intent2 = new Intent(this, (Class<?>) AddMoneyNewActivity.class);
            if (data != null && data.hasExtra("tab")) {
                intent2.putExtra("tab", data.getStringExtra("tab"));
            }
            if (data != null && data.hasExtra("amount")) {
                intent2.putExtra("amount", data.getStringExtra("amount"));
            }
            x0 x0Var9 = this.viewModel;
            String str2 = (x0Var9 == null || (jqavhHE6Cgm2 = x0Var9.hE6Cgm()) == null) ? null : (String) jqavhHE6Cgm2.get();
            if (!(str2 == null || str2.length() == 0)) {
                x0 x0Var10 = this.viewModel;
                if (x0Var10 != null && (jqavhHE6Cgm = x0Var10.hE6Cgm()) != null) {
                    stringExtra2 = (String) jqavhHE6Cgm.get();
                }
                intent2.putExtra("source", stringExtra2);
            }
            startActivity(intent2);
            finish();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        V5yw5Kcl.rJCQt16(this, "custom_event", "back_button_clicked", new ArrayList(), XbU7b.oZ7qYn(), Ac.RFQ3AA8.GTM_BACK_BUTTON, GAConstants.WALLET_HOME_SCREEN_NAME, null, 64, null);
        if (this.skipLogout) {
            finish();
        } else {
            showLogoutDialog();
        }
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        VMRunner.invoke("WT8IySpo2nvndUHL", new Object[]{this, savedInstanceState});
    }

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        JQAVH jqavhDqdxF;
        super.onDestroy();
        this.isFromThirdPartyApp = false;
        x0 x0Var = this.viewModel;
        if (x0Var == null || (jqavhDqdxF = x0Var.dqdxF()) == null) {
            return;
        }
        jqavhDqdxF.set(Boolean.valueOf(this.isFromThirdPartyApp));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        x0 x0Var;
        super.onResume();
        if (!Lx1jI.eGN7m5(this)) {
            showEmptyBalance();
            return;
        }
        x0 x0Var2 = this.viewModel;
        if (x0Var2 != null) {
            x0Var2.cD2sVQK();
        }
        if (XbU7b.zPJpxWz() || (x0Var = this.viewModel) == null) {
            return;
        }
        x0Var.roOlr();
    }

    public final void openBlockerPage() {
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        if (companion.getAddMoneyListener().getBooleanValueFromGTM(AddMoneyGTMConstants.AM_SF_WALLET_LANDING_PAGE_OPEN_BLOCKER_GOOGLE, true)) {
            if (!this.isFromThirdPartyApp) {
                companion.getAddMoneyListener().checkDeepLinking(this, companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_WALLET_BLOCKER_PAGE_DEEP_LINK, "paytmmp://kyc_module?featuretype=common_mini&open_screen=wallet_landing_details"));
                finish();
            } else {
                Intent intent = new Intent();
                intent.putExtra(AddMoneyConstants.THIRD_PARTY_ERROR, QLQNwrw.WALLET_INACTIVE.b());
                setResult(0, intent);
                finish();
            }
        }
    }

    public final void openNewAddmoneyWalletFragment(boolean isCasaExist, String casaAccountType) {
        CLofV.mTWLV(this.mProgressView);
        x0 x0Var = this.viewModel;
        if (x0Var != null) {
            String str = this.kycState;
            if (str == null) {
                str = "";
            }
            x0Var.mtvoSHYx(isCasaExist, str, casaAccountType);
        }
    }

    public final void pendingOnCreateWorkAndOpenAddMoneyWalletFragment() {
        JQAVH jqavhHE6Cgm;
        this.kycState = XbU7b.oZ7qYn();
        if (isNewWalletPasscodeVersionCompatible() && !this.isNotEligibleDeeplink && c.eszJ2B0a.yxejkub()) {
            checkPasscodeStatusOrIncrementActivityCount(getEnabledVersion(), getAppVersion());
        }
        String strANB31q = Lx1jI.aNB31q(this);
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
        Intrinsics.checkNotNull(strANB31q);
        String stringfromGTM = addMoneyListener.getStringfromGTM(AddMoneyGTMConstants.AM_IS_WALLET_VPA_ENABLED_VERSION, strANB31q);
        boolean z10 = false;
        this.isVpaFeatureEnabled = stringfromGTM.length() > 0 && CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q);
        isOrOffersNewFlowEnabled();
        isManualPromoEnabled();
        initErrorObserver();
        String str = null;
        str = null;
        if (!Lx1jI.ywA25jds(this)) {
            x0 x0Var = this.viewModel;
            Boolean boolValueOf = x0Var != null ? Boolean.valueOf(x0Var.w3z30k()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                sendSTOErrorToH5();
                return;
            } else {
                callLoginActivity(this);
                return;
            }
        }
        String stringfromGTM2 = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_SF_WALLET_LANDING_LOADING_TRACE_ENABLED_VERSION, strANB31q);
        if (stringfromGTM2.length() > 0 && CJRWalletUtility.INSTANCE.isFeatureCompatibleWithMinVersion(stringfromGTM2, strANB31q)) {
            z10 = true;
        }
        this.isSFLoadingTraceEnabled = z10;
        String str2 = this.kycState;
        if (str2 == null || str2.length() == 0) {
            fetchKycState();
        } else {
            checkAndLoadSFWalletLanding();
        }
        String strOZ7qYn = XbU7b.oZ7qYn();
        x0 x0Var2 = this.viewModel;
        if (x0Var2 != null && (jqavhHE6Cgm = x0Var2.hE6Cgm()) != null) {
            str = (String) jqavhHE6Cgm.get();
        }
        MkXy0K3.zDWsfFRp(this, "add_money", "Add_money_clicked", Ac.RFQ3AA8.GTM_SCREEN_NAME_ADD_MONEY, CollectionsKt.arrayListOf(strOZ7qYn, "", "", str), null);
        if (this.isSFLoadingTraceEnabled) {
            startSwipeTrace();
            startSwipeTraceForPaytmBalance();
        }
    }

    public final void sendSTOErrorToH5() {
        Intent intent = new Intent();
        intent.putExtra("response", getH5JsonString());
        setResult(0, intent);
        finish();
    }

    public final void showAlertDialog(final Function0<Unit> fetchUserDetails) {
        Intrinsics.checkNotNullParameter(fetchUserDetails, "fetchUserDetails");
        if (isFinishing()) {
            return;
        }
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(this);
        mY3jR.setTitle(getResources().getString(KOcix7AQ.error));
        mY3jR.osx7Pl0E(getResources().getString(KOcix7AQ.error_something_went_wrong));
        mY3jR.qLLw0g(getResources().getString(KOcix7AQ.wallet_passbook_network_retry_yes), new DialogInterface.OnClickListener() { // from class: t9.VI3TfJlk
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                AddMoneyNewActivity.showAlertDialog$lambda$6(fetchUserDetails, dialogInterface, i10);
            }
        });
        mY3jR.dUI84(getResources().getString(KOcix7AQ.f2581ok), new DialogInterface.OnClickListener() { // from class: t9.Gyx10a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                AddMoneyNewActivity.showAlertDialog$lambda$7(this.njNibPNp, dialogInterface, i10);
            }
        });
        mY3jR.rjljd6i(new DialogInterface.OnDismissListener() { // from class: t9.NUIvmoc
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.njNibPNp.finishThisActivity();
            }
        });
        mY3jR.uYRSwDm();
    }

    public final void showNetworkDialog(final PBCommonNetworkCall request, final boolean isForWalletBalance) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(KOcix7AQ.no_connection));
        builder.setMessage(getResources().getString(KOcix7AQ.no_internet));
        if (request != null) {
            builder.setPositiveButton(getResources().getString(KOcix7AQ.network_retry_yes), new DialogInterface.OnClickListener() { // from class: t9.JQAVH
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    AddMoneyNewActivity.showNetworkDialog$lambda$22(this.njNibPNp, request, isForWalletBalance, dialogInterface, i10);
                }
            });
        } else {
            builder.setPositiveButton(getResources().getString(KOcix7AQ.retry), new DialogInterface.OnClickListener() { // from class: t9.Lx1jI
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    AddMoneyNewActivity.showNetworkDialog$lambda$23(this.njNibPNp, isForWalletBalance, request, dialogInterface, i10);
                }
            });
            if (!isForWalletBalance) {
                builder.setCancelable(false);
            }
        }
        builder.show();
    }

    public final void stopSwipeTrace() {
        D7.RFQ3AA8 rfq3aa8 = this.swipeTrace;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(true);
        }
        this.swipeTrace = null;
    }

    public final void stopSwipeTraceForPaytmBalance() {
        D7.RFQ3AA8 rfq3aa8 = this.swipeTraceBalance;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a(true);
        }
        this.swipeTraceBalance = null;
    }
}
