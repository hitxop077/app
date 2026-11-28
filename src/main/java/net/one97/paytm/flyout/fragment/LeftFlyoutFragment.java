package net.one97.paytm.flyout.fragment;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytm.sprint.sdk.SprintModelParcelable;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.List;
import java.util.Locale;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutSharedViewModel;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutViewModel;
import net.one97.paytm.landingpage.databinding.FragmentLeftFlyoutBinding;
import net.one97.paytm.profilecard.viewmodel.ProfileCardViewModel;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.client.internal.HomeFluxActions;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002\u0096\u0001\b\u0007\u0018\u0000 ´\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002µ\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\rJ\u0019\u0010\u001e\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\rJ\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\rJ\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0005J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b&\u0010\u001fJ\u0019\u0010)\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J+\u00100\u001a\u00020/2\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b0\u00101J!\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u00020/2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0006¢\u0006\u0004\b5\u0010\u0005J\u001d\u0010:\u001a\u00020\u00062\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u0006¢\u0006\u0004\b<\u0010\u0005J\r\u0010=\u001a\u00020\u0006¢\u0006\u0004\b=\u0010\u0005J\u0015\u0010?\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\n¢\u0006\u0004\b?\u0010\rJ\r\u0010@\u001a\u00020\u0006¢\u0006\u0004\b@\u0010\u0005J\r\u0010A\u001a\u00020\u0006¢\u0006\u0004\bA\u0010\u0005J\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\u0005J\r\u0010C\u001a\u00020\n¢\u0006\u0004\bC\u0010\u0014J\u000f\u0010D\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010\u0005J\u000f\u0010E\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010\u0005J\u000f\u0010F\u001a\u00020\u0006H\u0016¢\u0006\u0004\bF\u0010\u0005J#\u0010I\u001a\u00020\u00062\b\u0010G\u001a\u0004\u0018\u00010\u00152\b\u0010H\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bI\u0010JJ\u0019\u0010K\u001a\u00020\u00062\b\u0010H\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bK\u0010LJ3\u0010Q\u001a\u00020\u00062\u0006\u0010M\u001a\u00020\u00152\u0006\u0010N\u001a\u00020\u00152\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060OH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010U\u001a\u00020\u00062\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0006H\u0016¢\u0006\u0004\bW\u0010\u0005J\u000f\u0010X\u001a\u00020\u0015H\u0016¢\u0006\u0004\bX\u0010\u0017J\r\u0010Y\u001a\u00020\u0006¢\u0006\u0004\bY\u0010\u0005J\u0015\u0010[\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020\n¢\u0006\u0004\b[\u0010\rR\u0016\u0010^\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010b\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010]R\u0014\u0010l\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u001e\u0010p\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u001e\u0010r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010oR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010x\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010]R\u0016\u0010z\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010]R\u0016\u0010}\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u007f\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010|R\u001d\u0010\u0085\u0001\u001a\u00030\u0080\u00018\u0006¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u008f\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010|R\u0018\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0090\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0092\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R!\u0010\u009f\u0001\u001a\u00030\u009a\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R!\u0010¤\u0001\u001a\u00030 \u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¡\u0001\u0010\u009c\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R!\u0010©\u0001\u001a\u00030¥\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¦\u0001\u0010\u009c\u0001\u001a\u0006\b§\u0001\u0010¨\u0001R!\u0010®\u0001\u001a\u00030ª\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b«\u0001\u0010\u009c\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R\u001f\u0010³\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001¨\u0006¶\u0001"}, d2 = {"Lnet/one97/paytm/flyout/fragment/LeftFlyoutFragment;", "Lsd/HicDZW;", "Lnet/one97/storefront/client/internal/HomeFluxActions;", "Lcom/paytm/eventflux/sdk/JQAVH;", "<init>", "()V", "", "setColors", "qCGxj", "lJbmTkk", "", "isEnabled", "hTBFqFPh", "(Z)V", "paytmAppLockEnabled", "zLvhw", "hmKWj3", "bnJzqfq", "jMuFaJ", "zqnm7T", "()Z", "", "iQdQxA", "()Ljava/lang/String;", "dtqdTx", "ydWkWRd", "l9JoL", "b2Rm3GCi", "Landroid/content/Context;", "context", "oTNo2", "(Landroid/content/Context;)V", "isSignUp", "ujRx4Hw0", "ag50RLn1", "xUx1Ru", "k5jtefQd", "o5jRF", "onAttach", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "yx4qN1St", "Lcom/paytm/eventflux/sdk/HicDZW;", "homeEventType", "Lnet/one97/paytm/eventflux/model/SFEventModel;", "sfEventModel", "eeNMl", "(Lcom/paytm/eventflux/sdk/HicDZW;Lnet/one97/paytm/eventflux/model/SFEventModel;)V", "s6YWl", "kNsovV", "isOpen", "gqSXcI", "l67YuttP", "verQq", "onDestroy", "nixfT0", "updateProfile", "updateProfileFlyout", "updateUPILitePill", SFConstants.PAGE_ID, "data", "updateHeaderReminder", "(Ljava/lang/String;Ljava/lang/String;)V", "refreshReminder", "(Ljava/lang/String;)V", "uniqueId", "popupTxnId", "Lkotlin/Function1;", "callback", "removeReminder", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Ljd/XbU7b;", CJRWalletConstants.REQUEST_CODE, "onActivityResultReplica", "(Ljd/XbU7b;)V", "onDestroyView", "getPublisherName", "onBackPressed", "isPaytmAppLockEnabled", "pI1P8L2", "njNibPNp", "Z", "isTabCreatedImpressionFired", "Lnet/one97/paytm/landingpage/databinding/FragmentLeftFlyoutBinding;", "vo5p9AUA", "Lnet/one97/paytm/landingpage/databinding/FragmentLeftFlyoutBinding;", "viewBinding", "Landroidx/drawerlayout/widget/DrawerLayout;", "gmzPK", "Landroidx/drawerlayout/widget/DrawerLayout;", "mDrawerLayout", "zYD7SXW6", "isSecurityShieldCancelPopup", "Landroid/content/IntentFilter;", "xINpNt2d", "Landroid/content/IntentFilter;", "flyoutIntentFilter", "Landroidx/lifecycle/RNKsLmd;", "fdmP9GD", "Landroidx/lifecycle/RNKsLmd;", "securityShieldStateObserver", "vskcqLTQ", "emailUpdateObserver", "Landroid/app/Activity;", "pz7TsV", "Landroid/app/Activity;", "mActivity", "dNE3s", "isClickAvailable", "i2VlO", "isCreated", "zigsCJW", "Ljava/lang/String;", "screenName", "ca3iT", "verticalName", "Landroid/os/Handler;", "bBHqyf", "Landroid/os/Handler;", "getMainThreadHandler", "()Landroid/os/Handler;", "mainThreadHandler", "LJn/MY3jR;", "xnFvJEz", "LJn/MY3jR;", "fluxManager", "Lnet/one97/paytm/flyout/fragment/AAnYcst;", "cOkM2", "Lnet/one97/paytm/flyout/fragment/AAnYcst;", "childFragment", "sRtu3PUY", "storefrontUiType", "", "ytgMq", "F", "FLYOUT_SLIDE_THRESHOLD", "lw3QOa", "FLYOUT_DRAG_THRESHOLD_PERCENTAGE", "net/one97/paytm/flyout/fragment/LeftFlyoutFragment$flyoutBroadcastReceiver$1", "qLTwSRg", "Lnet/one97/paytm/flyout/fragment/LeftFlyoutFragment$flyoutBroadcastReceiver$1;", "flyoutBroadcastReceiver", "Lnet/one97/paytm/profilecard/viewmodel/ProfileCardViewModel;", "kEFka3", "Lkotlin/Lazy;", "wfoNLtWI", "()Lnet/one97/paytm/profilecard/viewmodel/ProfileCardViewModel;", "profileCardViewModel", "Lnet/one97/paytm/profilecard/viewmodel/MY3jR;", "nhkrxQ", "zHXKq7", "()Lnet/one97/paytm/profilecard/viewmodel/MY3jR;", "profileCardSingleton", "Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutSharedViewModel;", "gzG2nSGx", "aDAs2Wj", "()Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutSharedViewModel;", "leftFlyoutSharedViewModel", "Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutViewModel;", "aunfN", "ii763sXT", "()Lnet/one97/paytm/flyout/viewmodel/LeftFlyoutViewModel;", "viewModel", "", "Lnet/one97/paytm/eventflux/EventType;", "lxTJQA", "Ljava/util/List;", "pubEventTypes", "c7YX1WU9", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LeftFlyoutFragment extends p562sd.HicDZW implements HomeFluxActions, com.paytm.eventflux.sdk.JQAVH {
    public static final int unpHX = 8;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public net.one97.paytm.flyout.fragment.AAnYcst childFragment;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public RNKsLmd securityShieldStateObserver;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public DrawerLayout mDrawerLayout;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isCreated;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isTabCreatedImpressionFired;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Activity mActivity;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public FragmentLeftFlyoutBinding viewBinding;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public RNKsLmd emailUpdateObserver;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean isSecurityShieldCancelPopup;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final IntentFilter flyoutIntentFilter = new IntentFilter();

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isClickAvailable = true;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String screenName = "";

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String verticalName = "";

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Handler mainThreadHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Jn.MY3jR fluxManager = new Jn.MY3jR(this);

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String storefrontUiType = "v2";

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final float FLYOUT_SLIDE_THRESHOLD = 0.1f;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final float FLYOUT_DRAG_THRESHOLD_PERCENTAGE = 0.9f;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final LeftFlyoutFragment$flyoutBroadcastReceiver$1 flyoutBroadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.flyout.fragment.LeftFlyoutFragment$flyoutBroadcastReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                if (StringsKt.equals(action, p740yc.RFQ3AA8.eLbhX59K().dUI84(), false)) {
                    this.eszJ2B0a.isSecurityShieldCancelPopup = true;
                    new p502qd.N1vNRFSd().c1pvtY("I will do it later", "security_shield_off", context, this.eszJ2B0a.screenName, this.eszJ2B0a.verticalName);
                    this.eszJ2B0a.hTBFqFPh(false);
                } else if (StringsKt.equals(action, "update_flyout_app_lock_changed_security_settings", false)) {
                    boolean zBsO5Vo = p740yc.RFQ3AA8.aXYSYCVY().bsO5Vo();
                    this.eszJ2B0a.zLvhw(zBsO5Vo);
                    this.eszJ2B0a.hTBFqFPh(zBsO5Vo);
                    this.eszJ2B0a.pI1P8L2(zBsO5Vo);
                }
            }
        }
    };

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final Lazy profileCardViewModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.flyout.fragment.JmXmcSi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LeftFlyoutFragment.hKDYFgjB(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final Lazy profileCardSingleton = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.flyout.fragment.Jg4Z0Io9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LeftFlyoutFragment.r3XKhbvb(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final Lazy leftFlyoutSharedViewModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.flyout.fragment.XR9Xco
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LeftFlyoutFragment.gPR8wSDL(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.flyout.fragment.H8UuVVi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LeftFlyoutFragment.k3ZBqHt3(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final List pubEventTypes = CollectionsKt.listOf(EventType.STOREFRONT_EVENT);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LeftFlyoutFragment.this.new AAnYcst(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!LeftFlyoutFragment.this.isTabCreatedImpressionFired && LeftFlyoutFragment.this.viewBinding != null) {
                Context context = this.$context;
                if (context != null) {
                    p502qd.N1vNRFSd n1vNRFSd = new p502qd.N1vNRFSd();
                    String lowerCase = "CONSUMER".toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    n1vNRFSd.uTIfLNK0(context, lowerCase + "_tab_created");
                }
                LeftFlyoutFragment.this.isTabCreatedImpressionFired = true;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements DrawerLayout.N1vNRFSd {
        public final /* synthetic */ Ref.BooleanRef gmzPK;
        public final /* synthetic */ Ref.FloatRef njNibPNp;
        public final /* synthetic */ LeftFlyoutFragment vo5p9AUA;

        public LNd998w(Ref.FloatRef floatRef, LeftFlyoutFragment leftFlyoutFragment, Ref.BooleanRef booleanRef) {
            this.njNibPNp = floatRef;
            this.vo5p9AUA = leftFlyoutFragment;
            this.gmzPK = booleanRef;
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
        public void onDrawerClosed(View drawerView) {
            Intrinsics.checkNotNullParameter(drawerView, "drawerView");
            net.one97.paytm.flyout.fragment.AAnYcst aAnYcst = this.vo5p9AUA.childFragment;
            if (aAnYcst != null) {
                aAnYcst.e13FQ6();
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
        public void onDrawerOpened(View drawerView) {
            Intrinsics.checkNotNullParameter(drawerView, "drawerView");
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
        public void pXVfQS(int i10) {
            this.gmzPK.element = i10 == 1;
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
        public void rD35B(View drawerView, float f10) {
            net.one97.paytm.flyout.fragment.AAnYcst aAnYcst;
            Intrinsics.checkNotNullParameter(drawerView, "drawerView");
            if (this.njNibPNp.element - f10 > this.vo5p9AUA.FLYOUT_SLIDE_THRESHOLD) {
                net.one97.paytm.flyout.fragment.AAnYcst aAnYcst2 = this.vo5p9AUA.childFragment;
                if (aAnYcst2 != null) {
                    aAnYcst2.cD2sVQK();
                }
            } else if (this.gmzPK.element && this.njNibPNp.element > f10 && f10 < this.vo5p9AUA.FLYOUT_DRAG_THRESHOLD_PERCENTAGE && (aAnYcst = this.vo5p9AUA.childFragment) != null) {
                aAnYcst.cD2sVQK();
            }
            this.njNibPNp.element = f10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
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

    public static final Unit aIDER(Bundle bundle, LeftFlyoutFragment leftFlyoutFragment, Boolean bool) {
        if (bool.booleanValue() && bundle != null) {
            leftFlyoutFragment.kNsovV();
        }
        return Unit.INSTANCE;
    }

    public static final void bbm3Ae8Q(LeftFlyoutFragment leftFlyoutFragment, boolean z10) {
        Context context = leftFlyoutFragment.getContext();
        if (context != null) {
            new p502qd.N1vNRFSd().c1pvtY(z10 == p502qd.N1vNRFSd.eszJ2B0a.ivfTYNl() ? "failure" : "success", z10 ? "security_shield_on" : "security_shield_off", context, leftFlyoutFragment.screenName, leftFlyoutFragment.verticalName);
        }
    }

    public static final Unit bglEEIR(final LeftFlyoutFragment leftFlyoutFragment, int i10) {
        if (leftFlyoutFragment.isClickAvailable) {
            leftFlyoutFragment.isClickAvailable = false;
            leftFlyoutFragment.mainThreadHandler.postDelayed(new Runnable() { // from class: net.one97.paytm.flyout.fragment.VI3TfJlk
                @Override // java.lang.Runnable
                public final void run() {
                    LeftFlyoutFragment.qi41xwp(this.njNibPNp);
                }
            }, 500L);
            if (i10 == p229he.W7Cnq5.ln_profile_login) {
                leftFlyoutFragment.k5jtefQd();
                leftFlyoutFragment.ujRx4Hw0(false);
            } else if (i10 == p229he.W7Cnq5.ln_profile_signup) {
                leftFlyoutFragment.k5jtefQd();
                leftFlyoutFragment.ujRx4Hw0(true);
            } else if (i10 == p229he.W7Cnq5.switch_security_shield) {
                leftFlyoutFragment.xUx1Ru();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void eLTtT(LeftFlyoutFragment leftFlyoutFragment, boolean z10) {
        leftFlyoutFragment.ag50RLn1(z10);
    }

    public static final void egPsQi(Activity activity, final LeftFlyoutFragment leftFlyoutFragment, final boolean z10) {
        activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.flyout.fragment.AXWzg4r
            @Override // java.lang.Runnable
            public final void run() {
                LeftFlyoutFragment.eLTtT(this.njNibPNp, z10);
            }
        });
    }

    public static final LeftFlyoutSharedViewModel gPR8wSDL(LeftFlyoutFragment leftFlyoutFragment) {
        FragmentActivity fragmentActivityRequireActivity = leftFlyoutFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (LeftFlyoutSharedViewModel) new KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(LeftFlyoutSharedViewModel.class);
    }

    public static final ProfileCardViewModel hKDYFgjB(LeftFlyoutFragment leftFlyoutFragment) {
        FragmentActivity fragmentActivityRequireActivity = leftFlyoutFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (ProfileCardViewModel) new KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(ProfileCardViewModel.class);
    }

    public static final Unit hYBrF(LeftFlyoutFragment leftFlyoutFragment, Pair data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String str = (String) data.getFirst();
        if (str != null) {
            leftFlyoutFragment.screenName = str;
        }
        String str2 = (String) data.getSecond();
        if (str2 != null) {
            leftFlyoutFragment.verticalName = str2;
        }
        return Unit.INSTANCE;
    }

    private final LeftFlyoutViewModel ii763sXT() {
        return (LeftFlyoutViewModel) this.viewModel.getValue();
    }

    public static final LeftFlyoutViewModel k3ZBqHt3(LeftFlyoutFragment leftFlyoutFragment) {
        FragmentActivity fragmentActivityRequireActivity = leftFlyoutFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (LeftFlyoutViewModel) new KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(LeftFlyoutViewModel.class);
    }

    public static final void nXpFZpm(LeftFlyoutFragment leftFlyoutFragment, boolean z10) {
        boolean zBsO5Vo = p740yc.RFQ3AA8.aXYSYCVY().bsO5Vo();
        leftFlyoutFragment.pI1P8L2(zBsO5Vo);
        leftFlyoutFragment.zLvhw(zBsO5Vo);
        leftFlyoutFragment.hTBFqFPh(z10);
    }

    public static final void qi41xwp(LeftFlyoutFragment leftFlyoutFragment) {
        leftFlyoutFragment.isClickAvailable = true;
    }

    public static final net.one97.paytm.profilecard.viewmodel.MY3jR r3XKhbvb(LeftFlyoutFragment leftFlyoutFragment) {
        net.one97.paytm.profilecard.viewmodel.MY3jR.C1944MY3jR c1944MY3jR = net.one97.paytm.profilecard.viewmodel.MY3jR.zPJpxWz;
        Application application = leftFlyoutFragment.requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return c1944MY3jR.eszJ2B0a(application);
    }

    public static final Unit vpxfL5(LeftFlyoutFragment leftFlyoutFragment, Boolean bool) {
        FragmentActivity activity;
        if (bool.booleanValue() && (activity = leftFlyoutFragment.getActivity()) != null) {
            new p502qd.N1vNRFSd().q1ORKN(activity);
        }
        return Unit.INSTANCE;
    }

    public static final void yCg4C59z(LeftFlyoutFragment leftFlyoutFragment, boolean z10) {
        leftFlyoutFragment.l9JoL();
    }

    public static final Unit yuVF0a(LeftFlyoutFragment leftFlyoutFragment, Integer num) {
        if (num != null) {
            FragmentLeftFlyoutBinding fragmentLeftFlyoutBinding = leftFlyoutFragment.viewBinding;
            if (fragmentLeftFlyoutBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentLeftFlyoutBinding = null;
            }
            fragmentLeftFlyoutBinding.accParentLayoutFlyout.setBackgroundColor(num.intValue());
        }
        return Unit.INSTANCE;
    }

    public final LeftFlyoutSharedViewModel aDAs2Wj() {
        return (LeftFlyoutSharedViewModel) this.leftFlyoutSharedViewModel.getValue();
    }

    public final void ag50RLn1(boolean isSignUp) {
        String str;
        Intent intentYxejkub = p740yc.RFQ3AA8.eLbhX59K().yxejkub(getActivity());
        intentYxejkub.putExtra("isUpiFlow", true);
        intentYxejkub.putExtra(p497q7.SFMiYa.EXTRA_INTENT_SIGN_IN_WITH_STEP_2, true);
        if (isSignUp) {
            intentYxejkub.putExtra(p497q7.SFMiYa.SIGN_UP_TITLE, getString(p229he.JQAVH.sign_up));
            intentYxejkub.putExtra("launchSignUp", true);
            str = "/signup_clicked_from_hmenu";
        } else {
            intentYxejkub.putExtra(p497q7.SFMiYa.SIGN_UP_TITLE, getString(p229he.JQAVH.hello_sign_in));
            str = "/login_clicked_from_hmenu";
        }
        intentYxejkub.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, str);
        intentYxejkub.putExtra("VERTICAL_NAME", "marketplace");
        intentYxejkub.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, true);
        Activity activity = this.mActivity;
        if (activity != null) {
            activity.startActivityForResult(intentYxejkub, 111);
        }
    }

    public final void b2Rm3GCi(final boolean isEnabled) {
        qd.N1vNRFSd.MY3jR mY3jR = p502qd.N1vNRFSd.eszJ2B0a;
        if (mY3jR.zDWsfFRp() && !this.isSecurityShieldCancelPopup) {
            this.mainThreadHandler.postDelayed(new Runnable() { // from class: net.one97.paytm.flyout.fragment.U080F
                @Override // java.lang.Runnable
                public final void run() {
                    LeftFlyoutFragment.bbm3Ae8Q(this.njNibPNp, isEnabled);
                }
            }, 200L);
        }
        mY3jR.zPJpxWz(isEnabled);
    }

    public final void bnJzqfq() {
        if (p502qd.N1vNRFSd.eszJ2B0a.eLbhX59K()) {
            IntentFilter intentFilter = this.flyoutIntentFilter;
            intentFilter.addAction(p740yc.RFQ3AA8.eLbhX59K().dUI84());
            intentFilter.addAction("update_flyout_app_lock_changed_security_settings");
        }
        Context context = getContext();
        if (context != null) {
            aedbszp.MY3jR.aXYSYCVY(context).eLbhX59K(this.flyoutBroadcastReceiver, this.flyoutIntentFilter);
        }
    }

    public final String dtqdTx() {
        if (p502qd.N1vNRFSd.eszJ2B0a.eLbhX59K()) {
            p502qd.N1vNRFSd n1vNRFSd = new p502qd.N1vNRFSd();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            return n1vNRFSd.rtsRj(contextRequireContext, "home_banner_url");
        }
        p502qd.N1vNRFSd n1vNRFSd2 = new p502qd.N1vNRFSd();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        return n1vNRFSd2.rtsRj(contextRequireContext2, "flyout_logout_url");
    }

    public final void eeNMl(com.paytm.eventflux.sdk.HicDZW homeEventType, SFEventModel sfEventModel) {
        Intrinsics.checkNotNullParameter(homeEventType, "homeEventType");
        Intrinsics.checkNotNullParameter(sfEventModel, "sfEventModel");
        yx4qN1St();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, homeEventType, sfEventModel);
        s6YWl();
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return "LeftFlyout";
    }

    public final void gqSXcI(boolean isOpen) {
        if (getActivity() != null && isAdded()) {
            ii763sXT().pYrsb(isOpen);
        }
        net.one97.paytm.flyout.fragment.AAnYcst aAnYcst = this.childFragment;
        if (aAnYcst != null) {
            aAnYcst.mVyDwN(isOpen);
        }
    }

    public final void hTBFqFPh(boolean isEnabled) {
        if (this.viewBinding != null) {
            b2Rm3GCi(isEnabled);
            if (isEnabled) {
                SFInterface.INSTANCE.notifySuccessTransaction(p497q7.SFMiYa.URL_TYPE_FLYOUT);
            } else {
                this.isSecurityShieldCancelPopup = false;
            }
            net.one97.paytm.flyout.fragment.AAnYcst aAnYcst = this.childFragment;
            if (aAnYcst != null) {
                aAnYcst.eeGvX4e(p502qd.N1vNRFSd.eszJ2B0a.zDWsfFRp());
            }
            p502qd.N1vNRFSd.eszJ2B0a.rjljd6i(false);
        }
    }

    public final void hmKWj3() {
        ii763sXT().getFlyoutItemClickLiveData().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.flyout.fragment.IMpOqqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LeftFlyoutFragment.bglEEIR(this.njNibPNp, ((Integer) obj).intValue());
            }
        }));
        ii763sXT().getPulseParamsLiveData().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.flyout.fragment.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LeftFlyoutFragment.hYBrF(this.njNibPNp, (Pair) obj);
            }
        }));
        ii763sXT().getBackButtonLiveData().observe(this, new RFQ3AA8(new Function1() { // from class: net.one97.paytm.flyout.fragment.AliKj1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LeftFlyoutFragment.vpxfL5(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    public final String iQdQxA() {
        p740yc.MY3jR mY3jRAXYSYCVY;
        String strOZ7qYn;
        Context context = getContext();
        if (context != null && (mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY()) != null && (strOZ7qYn = mY3jRAXYSYCVY.oZ7qYn(context, "sprint_flyout_logout_deeplink")) != null) {
            if (StringsKt.isBlank(strOZ7qYn)) {
                strOZ7qYn = null;
            }
            if (strOZ7qYn != null) {
                return strOZ7qYn;
            }
        }
        return "paytmmp://sprint?data=eyJsIjp7InUiOiJodHRwczovL3dlYmFwcHNzdGF0aWMucGF5dG0uY29tL2dyb3d0aC9zcHJpbnQvZmx5b3V0L2xvZ291dF9mbHlvdXQuanNvbiIsInQiOiJuZXR3b3JrIiwiYyI6ImZsX2wifSwiZCI6eyJ1IjoiaHR0cHM6Ly9zdG9yZWZyb250LnBheXRtLmNvbS92Mi9oL2xvZ291dF9mbHlvdXQiLCJ0IjoibmV0d29yayIsImMiOiJmbF9kIn0sInQiOiJGbHlvdXQiLCJwIjp7InNjcmVlbiI6ImZseW91dCIsInNmX3Nhbml0aXplIjoidHJ1ZSJ9fQ==&refPolicy=deferred";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [net.one97.paytm.flyout.fragment.AAnYcst] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final void jMuFaJ() {
        SprintModelParcelable sprintModelParcelableAXYSYCVY;
        Fragment fragmentEszJ2B0a;
        String strDtqdTx = dtqdTx();
        if (zqnm7T() && !p502qd.N1vNRFSd.eszJ2B0a.eLbhX59K()) {
            sprintModelParcelableAXYSYCVY = GMtmhHQ.INSTANCE.aXYSYCVY(iQdQxA());
        } else {
            sprintModelParcelableAXYSYCVY = null;
        }
        if (sprintModelParcelableAXYSYCVY != null) {
            fragmentEszJ2B0a = GMtmhHQ.INSTANCE.eszJ2B0a(sprintModelParcelableAXYSYCVY);
        } else {
            SFMiYa sFMiYa = new SFMiYa();
            Bundle bundle = new Bundle();
            bundle.putString("flyout_url", strDtqdTx);
            sFMiYa.setArguments(bundle);
            fragmentEszJ2B0a = sFMiYa;
        }
        this.childFragment = fragmentEszJ2B0a != null ? fragmentEszJ2B0a : 0;
        getChildFragmentManager().rtsRj().oyaOvpOs(p229he.W7Cnq5.acc_flyout_container, fragmentEszJ2B0a).qLLw0g();
        wfoNLtWI().pRC4y(false);
        ii763sXT().t6NhO2(false);
        if (getContext() == null || !p502qd.N1vNRFSd.eszJ2B0a.eLbhX59K()) {
            return;
        }
        p740yc.RFQ3AA8.eLbhX59K().mTWLV(requireContext(), "CONSUMER");
    }

    public final void k5jtefQd() {
        DrawerLayout drawerLayout = this.mDrawerLayout;
        if (drawerLayout != null) {
            drawerLayout.zDWsfFRp(8388611);
        }
    }

    public final void kNsovV() {
        if (this.isCreated && p497q7.LNd998w.dhljW(getContext())) {
            this.isCreated = false;
            net.one97.paytm.flyout.fragment.AAnYcst aAnYcst = this.childFragment;
            if (aAnYcst != null) {
                aAnYcst.owktvLvb();
            }
        }
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing() || !p502qd.N1vNRFSd.eszJ2B0a.eLbhX59K()) {
            return;
        }
        net.one97.paytm.profilecard.viewmodel.MY3jR.n84TFkA9(zHXKq7(), false, this.storefrontUiType, 1, null);
        o5jRF();
    }

    public final void l67YuttP() {
        Context context = getContext();
        new p502qd.N1vNRFSd().yxejkub(context);
        oTNo2(context);
    }

    public final void l9JoL() {
        ii763sXT().vZ7b2(true);
    }

    public final void lJbmTkk() {
        RNKsLmd rNKsLmd = new RNKsLmd() { // from class: net.one97.paytm.flyout.fragment.Gyx10a
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                LeftFlyoutFragment.nXpFZpm(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        };
        this.securityShieldStateObserver = rNKsLmd;
        RNKsLmd rNKsLmd2 = new RNKsLmd() { // from class: net.one97.paytm.flyout.fragment.NUIvmoc
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                LeftFlyoutFragment.yCg4C59z(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        };
        this.emailUpdateObserver = rNKsLmd2;
        aDAs2Wj().getAppLockEnableLiveData().observe(getViewLifecycleOwner(), rNKsLmd);
        aDAs2Wj().getEmailUpdateLiveData().observe(getViewLifecycleOwner(), rNKsLmd2);
    }

    public final boolean nixfT0() {
        return p502qd.N1vNRFSd.eszJ2B0a.eLbhX59K();
    }

    public final void o5jRF() {
        net.one97.paytm.flyout.fragment.AAnYcst aAnYcst;
        if (this.viewBinding == null || (aAnYcst = this.childFragment) == null) {
            return;
        }
        aAnYcst.sRtu3PUY();
    }

    public final void oTNo2(Context context) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new AAnYcst(context, null), 3, null);
    }

    @Override // net.one97.storefront.client.internal.HomeFluxActions
    public void onActivityResultReplica(p289jd.XbU7b requestCode) {
        Intrinsics.checkNotNullParameter(requestCode, "requestCode");
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mDrawerLayout = p740yc.RFQ3AA8.eLbhX59K().oZ7qYn(getActivity());
        if (context instanceof Activity) {
            this.mActivity = (Activity) context;
        }
        this.isCreated = true;
    }

    public final void onBackPressed() {
        net.one97.paytm.flyout.fragment.AAnYcst aAnYcst = this.childFragment;
        if (aAnYcst != null) {
            aAnYcst.cD2sVQK();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        qd.N1vNRFSd.MY3jR mY3jR = p502qd.N1vNRFSd.eszJ2B0a;
        mY3jR.oZ7qYn(p497q7.LNd998w.iQPti(getActivity()));
        mY3jR.zPJpxWz(p740yc.RFQ3AA8.aXYSYCVY().bsO5Vo());
        hmKWj3();
        bnJzqfq();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.viewBinding = (FragmentLeftFlyoutBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, p229he.GU39Hcg.fragment_left_flyout, container, false);
        ydWkWRd();
        this.fluxManager.qLLw0g();
        jMuFaJ();
        FragmentLeftFlyoutBinding fragmentLeftFlyoutBinding = this.viewBinding;
        if (fragmentLeftFlyoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentLeftFlyoutBinding = null;
        }
        View root = fragmentLeftFlyoutBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.fluxManager.zPJpxWz();
        Context context = getContext();
        if (context != null) {
            aedbszp.MY3jR.aXYSYCVY(context).osx7Pl0E(this.flyoutBroadcastReceiver);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.childFragment = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, final Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setColors();
        lJbmTkk();
        aDAs2Wj().getAfterHomeSettleLiveData().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: net.one97.paytm.flyout.fragment.LksRT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LeftFlyoutFragment.aIDER(savedInstanceState, this, (Boolean) obj);
            }
        }));
        qCGxj();
        ii763sXT().getStatusBarColorLiveData().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: net.one97.paytm.flyout.fragment.RkdvoZ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LeftFlyoutFragment.yuVF0a(this.njNibPNp, (Integer) obj);
            }
        }));
    }

    public final void pI1P8L2(boolean isPaytmAppLockEnabled) {
        SFCacheUtils.INSTANCE.updateVerticalData(new SFVerticalCacheData("security_shield", new SFCacheDataType.BooleanTypeSF(isPaytmAppLockEnabled), true), true);
    }

    public final void qCGxj() {
        DrawerLayout drawerLayoutOZ7qYn = p740yc.RFQ3AA8.eLbhX59K().oZ7qYn(getActivity());
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = p502qd.N1vNRFSd.eszJ2B0a.aXYSYCVY() ? 1.0f : 0.0f;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (drawerLayoutOZ7qYn != null) {
            drawerLayoutOZ7qYn.eszJ2B0a(new LNd998w(floatRef, this, booleanRef));
        }
    }

    @Override // net.one97.storefront.client.internal.HomeFluxActions
    public void refreshWidgetLocally(String str, String str2) {
        HomeFluxActions.DefaultImpls.refreshWidgetLocally(this, str, str2);
    }

    @Override // net.one97.storefront.client.internal.HomeFluxActions
    public void removeReminder(String uniqueId, String popupTxnId, Function1 callback) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(popupTxnId, "popupTxnId");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public final void s6YWl() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.bsO5Vo(this);
    }

    public final void setColors() {
        Context context = getContext();
        if (context != null) {
            int iResolveColor$default = ROakya.resolveColor$default(ROakya.SURFACE_4, context, p229he.LNd998w.color_F4F5F7, null, 4, null);
            FragmentLeftFlyoutBinding fragmentLeftFlyoutBinding = this.viewBinding;
            if (fragmentLeftFlyoutBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentLeftFlyoutBinding = null;
            }
            fragmentLeftFlyoutBinding.accParentLayoutFlyout.setBackgroundColor(iResolveColor$default);
        }
    }

    public final void ujRx4Hw0(final boolean isSignUp) {
        final Activity activity = this.mActivity;
        if (activity != null) {
            this.mainThreadHandler.postDelayed(new Runnable() { // from class: net.one97.paytm.flyout.fragment.O5Z56VT6
                @Override // java.lang.Runnable
                public final void run() {
                    LeftFlyoutFragment.egPsQi(activity, this, isSignUp);
                }
            }, 250L);
        }
    }

    @Override // net.one97.storefront.client.internal.HomeFluxActions
    public void updateProfile() {
        net.one97.paytm.profilecard.viewmodel.MY3jR.n84TFkA9(zHXKq7(), false, this.storefrontUiType, 1, null);
    }

    @Override // net.one97.storefront.client.internal.HomeFluxActions
    public void updateProfileFlyout() {
        zHXKq7().oyaOvpOs(true, this.storefrontUiType);
    }

    public final void verQq() {
        Context context = getContext();
        if (context != null) {
            new p502qd.N1vNRFSd().uYRSwDm(context);
        }
    }

    public final ProfileCardViewModel wfoNLtWI() {
        return (ProfileCardViewModel) this.profileCardViewModel.getValue();
    }

    public final void xUx1Ru() {
        qd.N1vNRFSd.MY3jR mY3jR = p502qd.N1vNRFSd.eszJ2B0a;
        if (mY3jR.ivfTYNl()) {
            return;
        }
        mY3jR.rjljd6i(true);
        Context context = getContext();
        if (context != null) {
            new p502qd.N1vNRFSd().n84TFkA9(context);
        }
    }

    public final void ydWkWRd() {
        zHXKq7().mK94T("/upi_pop_up", p497q7.SFMiYa.URL_TYPE_FLYOUT);
    }

    public final void yx4qN1St() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, this.pubEventTypes);
    }

    public final net.one97.paytm.profilecard.viewmodel.MY3jR zHXKq7() {
        return (net.one97.paytm.profilecard.viewmodel.MY3jR) this.profileCardSingleton.getValue();
    }

    public final void zLvhw(boolean paytmAppLockEnabled) {
        if (paytmAppLockEnabled) {
            Toast.makeText(getContext(), p229he.JQAVH.home_paytm_security_shield_activated, 0).show();
        }
        eeNMl(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_WIDGET_REFRESH.INSTANCE, null, null, null, SFConstants.SF_SHORTCUT_LOCAL_REFRESH, SFConstants.SECURITY_SHIELDS, 14, null));
    }

    public final boolean zqnm7T() {
        p740yc.MY3jR mY3jRAXYSYCVY;
        Context context = getContext();
        if (context == null || (mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY()) == null) {
            return false;
        }
        return mY3jRAXYSYCVY.sMxPLer(context, "is_sprint_flyout_enabled", false);
    }

    @Override // net.one97.storefront.client.internal.HomeFluxActions
    public void updateUPILitePill() {
    }

    @Override // net.one97.storefront.client.internal.HomeFluxActions
    public void refreshReminder(String data) {
    }

    @Override // net.one97.storefront.client.internal.HomeFluxActions
    public void updateHeaderReminder(String pageId, String data) {
    }
}
