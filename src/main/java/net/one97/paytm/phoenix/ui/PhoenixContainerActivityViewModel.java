package net.one97.paytm.phoenix.ui;

import android.content.Intent;
import android.widget.ImageView;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.PhoenixLoaderUIConfig;
import net.one97.paytm.phoenix.data.PhoenixRetryModel;
import net.one97.paytm.phoenix.data.PhoenixTitleBarPluginEvent;
import net.one97.paytm.phoenix.manager.EventPubSubManager;
import net.one97.paytm.phoenix.provider.TitleBarImageProvider;
import net.one97.paytm.phoenix.viewmodel.Event;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0007\u0018\u0000 ³\u00012\u00020\u0001:\u0002´\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0011\u001a\b\u0018\u00010\u0010R\u00020\u0007H\u0086@¢\u0006\u0004\b\u0011\u0010\u0006J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0004\b\u0013\u0010\u0006J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u0014\u0010\u0006J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0003J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u001d\u0010\u0006J\u0015\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J-\u0010)\u001a\u00020\t2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020\"¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0004¢\u0006\u0004\b/\u0010\u0018J\u0015\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020\u0004¢\u0006\u0004\b1\u0010\u0018J\u0012\u00103\u001a\u0004\u0018\u000102H\u0086@¢\u0006\u0004\b3\u0010\u0006J\u0015\u00105\u001a\u00020\t2\u0006\u0010\u001f\u001a\u000204¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u000107¢\u0006\u0004\b8\u00109J\u0015\u0010<\u001a\u00020\t2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\t¢\u0006\u0004\b>\u0010\u0003J\u0015\u0010A\u001a\u00020\t2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ'\u0010F\u001a\u00020\t2\u0006\u0010C\u001a\u00020\"2\u0006\u0010D\u001a\u00020\"2\b\u0010\b\u001a\u0004\u0018\u00010E¢\u0006\u0004\bF\u0010GJ#\u0010J\u001a\u00020\t2\u0014\u0010I\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020\t0H¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\t¢\u0006\u0004\bL\u0010\u0003J\r\u0010M\u001a\u00020\t¢\u0006\u0004\bM\u0010\u0003J\r\u0010N\u001a\u00020\t¢\u0006\u0004\bN\u0010\u0003J\r\u0010O\u001a\u00020\t¢\u0006\u0004\bO\u0010\u0003R\u001c\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00040P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001e\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001e\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010VR\u001e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010VR\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00040[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040_8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00190[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010]R\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00190_8\u0006¢\u0006\f\n\u0004\bf\u0010a\u001a\u0004\bg\u0010cR\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020\"0[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010]R\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020\"0_8\u0006¢\u0006\f\n\u0004\bk\u0010a\u001a\u0004\bl\u0010cR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00040[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010]R\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00040_8\u0006¢\u0006\f\n\u0004\bp\u0010a\u001a\u0004\bq\u0010cR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00040[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010]R\u001d\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00040_8\u0006¢\u0006\f\n\u0004\bu\u0010a\u001a\u0004\bv\u0010cR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u0002040[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010]R\u001d\u0010|\u001a\b\u0012\u0004\u0012\u0002040_8\u0006¢\u0006\f\n\u0004\bz\u0010a\u001a\u0004\b{\u0010cR\u001a\u0010~\u001a\b\u0012\u0004\u0012\u0002070[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010]R\u001f\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u0002070_8\u0006¢\u0006\r\n\u0004\b\u007f\u0010a\u001a\u0005\b\u0080\u0001\u0010cR\u001c\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020:0[8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010]R\u001f\u0010<\u001a\b\u0012\u0004\u0012\u00020:0_8\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010a\u001a\u0005\b\u0085\u0001\u0010cR\u001c\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\t0[8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010]R\u001f\u0010>\u001a\b\u0012\u0004\u0012\u00020\t0_8\u0006¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010a\u001a\u0005\b\u0089\u0001\u0010cR\u001c\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020?0[8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010]R\u001f\u0010A\u001a\b\u0012\u0004\u0012\u00020?0_8\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010a\u001a\u0005\b\u008d\u0001\u0010cR\u001c\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020'0[8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010]R \u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020'0_8\u0006¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010a\u001a\u0005\b\u0091\u0001\u0010cR\u001c\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020'0[8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010]R \u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020'0_8\u0006¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010a\u001a\u0005\b\u0096\u0001\u0010cR$\u0010\u009b\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0099\u00010\u0098\u00010[8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010]R(\u0010\u009e\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0099\u00010\u0098\u00010_8\u0006¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010a\u001a\u0005\b\u009d\u0001\u0010cR*\u0010 \u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020\t0H0[8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010]R.\u0010£\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020\t0H0_8\u0006¢\u0006\u000e\n\u0005\b¡\u0001\u0010a\u001a\u0005\b¢\u0001\u0010cR\u001c\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\t0[8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¤\u0001\u0010]R \u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020\t0_8\u0006¢\u0006\u000e\n\u0005\b¦\u0001\u0010a\u001a\u0005\b§\u0001\u0010cR\u001c\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\t0[8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b©\u0001\u0010]R \u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020\t0_8\u0006¢\u0006\u000e\n\u0005\b«\u0001\u0010a\u001a\u0005\b¬\u0001\u0010cR\u001c\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\t0[8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b®\u0001\u0010]R \u0010²\u0001\u001a\b\u0012\u0004\u0012\u00020\t0_8\u0006¢\u0006\u000e\n\u0005\b°\u0001\u0010a\u001a\u0005\b±\u0001\u0010c¨\u0006µ\u0001"}, d2 = {"Lnet/one97/paytm/phoenix/ui/PhoenixContainerActivityViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "hdY4U1I", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LYi/O5Z56VT6;", "data", "", "rGuJugJ", "(LYi/O5Z56VT6;)V", "Lnet/one97/paytm/phoenix/manager/EventPubSubManager;", "pubSubManager", "hOufK", "(Lnet/one97/paytm/phoenix/manager/EventPubSubManager;)V", "LYi/O5Z56VT6$MY3jR;", "i8UtiT", "Lnet/one97/paytm/phoenix/domainLayer/XbU7b;", "vZ7b2", "pYrsb", "aaT6EaG", "isFinish", "finishActivity", "(Z)V", "Lnet/one97/paytm/phoenix/data/PhoenixRetryModel;", "model", "q621agW", "(Lnet/one97/paytm/phoenix/data/PhoenixRetryModel;)V", "lJEvO", "Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;", GAUtil.EVENT, "dQccS3", "(Lnet/one97/paytm/phoenix/data/PhoenixTitleBarPluginEvent;)V", "", "reqWidth", "reqHeight", "Landroid/widget/ImageView;", "imageView", "", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "m8rcW6", "(IILandroid/widget/ImageView;Ljava/lang/String;)V", "progress", "nTsRtF9", "(I)V", p497q7.SFMiYa.WEEX_VIEW_VISIBLE_KEY, "cS1hSU", "value", "fxjjp3L", "Landroid/os/Bundle;", "kHUok5hr", "Lnet/one97/paytm/phoenix/api/H5Event;", "invokeBridgeInternally", "(Lnet/one97/paytm/phoenix/api/H5Event;)V", "Lnet/one97/paytm/phoenix/analytics/W7Cnq5;", "rOicYIrx", "(Lnet/one97/paytm/phoenix/analytics/W7Cnq5;)V", "LSi/O5Z56VT6;", "revokeConsentClientIdAndCallback", "getConsentDataForMerchant", "(LSi/O5Z56VT6;)V", "stopLoading", "Lnet/one97/paytm/phoenix/data/PhoenixLoaderUIConfig;", "phoenixLoaderUIConfig", "startLoading", "(Lnet/one97/paytm/phoenix/data/PhoenixLoaderUIConfig;)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "wsnPLH", "(IILandroid/content/Intent;)V", "Lkotlin/Function1;", "callback", "xaBTL6e", "(Lkotlin/jvm/functions/Function1;)V", "vtWRdB6", "lAA5v0F", "lRish", "lLajV96G", "Lkotlinx/coroutines/H8UuVVi;", "njNibPNp", "Lkotlinx/coroutines/H8UuVVi;", "phoenixFragmentInitializationStatus", "Lkotlinx/coroutines/flow/ItX6BnZf;", "vo5p9AUA", "Lkotlinx/coroutines/flow/ItX6BnZf;", "phoenixContainerRepository", "gmzPK", "phoenixTitleBarUseCase", "zYD7SXW6", "Landroidx/lifecycle/AfGFIA;", "xINpNt2d", "Landroidx/lifecycle/AfGFIA;", "_finishActivity", "Landroidx/lifecycle/ZKBAd;", "fdmP9GD", "Landroidx/lifecycle/ZKBAd;", "getFinishActivity", "()Landroidx/lifecycle/ZKBAd;", "vskcqLTQ", "_backPress", "pz7TsV", "getBackPress", "backPress", "dNE3s", "_progressBarProgress", "i2VlO", "hk3cm", "progressBarProgress", "zigsCJW", "_progressBarVisibility", "ca3iT", "p5ixf7A", "progressBarVisibility", "bBHqyf", "_hideLogoutButton", "xnFvJEz", "getHideLogoutButton", "hideLogoutButton", "cOkM2", "_internalBridgeCall", "sRtu3PUY", "getInternalBridgeCall", "internalBridgeCall", "ytgMq", "_sendRevokeConsentEvent", "lw3QOa", "znIff", "sendRevokeConsentEvent", "qLTwSRg", "_getConsentDataForMerchant", "kEFka3", "pRC4y", "nhkrxQ", "_stopLoading", "gzG2nSGx", "zY0gbzI", "aunfN", "_startLoading", "lxTJQA", "mO2eijT", "c7YX1WU9", "_loadJavascript", "unpHX", "ueK9oLv", "loadJavascript", "jac3rpKK", "_loadUrlDataInWebView", "egwiL", "getLoadUrlDataInWebView", "loadUrlDataInWebView", "Lnet/one97/paytm/phoenix/viewmodel/Event;", "Lnet/one97/paytm/phoenix/ui/Ctz0A;", "hPPIn", "_activityLevelActivityResult", "tEbMphw", "mdZSo", "activityLevelActivityResult", "vzUOf", "_invokeGetWebViewUrl", "tsE7SX", "n40GqHTQ", "invokeGetWebViewUrl", "rNBr2J6", "_revokeUserConsent", "gWHlGdCk", "bbHLTg0", "revokeUserConsent", "mmRtg", "_loadUrlAfterConsentRevoked", "iAc5tE", "vY04b", "loadUrlAfterConsentRevoked", "jjhZYMmG", "_retriggerPhoenixFragmentInLightTheme", "xDFeab8G", "t6NhO2", "retriggerPhoenixFragmentInLightTheme", "kTQyJgB", "MY3jR", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixContainerActivityViewModel extends androidx.lifecycle.Q5YIo {
    public static final int qfNLGfG = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _startLoading;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _hideLogoutButton;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _loadJavascript;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _internalBridgeCall;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd progressBarVisibility;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _progressBarProgress;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd loadUrlDataInWebView;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd finishActivity;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd revokeUserConsent;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd stopLoading;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _activityLevelActivityResult;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd progressBarProgress;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd loadUrlAfterConsentRevoked;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _loadUrlDataInWebView;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _retriggerPhoenixFragmentInLightTheme;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd getConsentDataForMerchant;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd sendRevokeConsentEvent;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd startLoading;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _loadUrlAfterConsentRevoked;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _stopLoading;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd backPress;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _getConsentDataForMerchant;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _revokeUserConsent;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd internalBridgeCall;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd activityLevelActivityResult;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd invokeGetWebViewUrl;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd loadJavascript;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _backPress;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _invokeGetWebViewUrl;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd retriggerPhoenixFragmentInLightTheme;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _finishActivity;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final androidx.lifecycle.ZKBAd hideLogoutButton;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _sendRevokeConsentEvent;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA _progressBarVisibility;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public kotlinx.coroutines.H8UuVVi phoenixFragmentInitializationStatus = kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null);

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public kotlinx.coroutines.flow.ItX6BnZf phoenixContainerRepository = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public kotlinx.coroutines.flow.ItX6BnZf phoenixTitleBarUseCase = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(null);

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public kotlinx.coroutines.flow.ItX6BnZf pubSubManager = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivityViewModel.this.i8UtiT(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivityViewModel.this.pYrsb(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivityViewModel.this.kHUok5hr(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivityViewModel.this.vZ7b2(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixContainerActivityViewModel.this.lJEvO(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ PhoenixTitleBarPluginEvent $event;
        int label;
        final /* synthetic */ PhoenixContainerActivityViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(PhoenixTitleBarPluginEvent phoenixTitleBarPluginEvent, PhoenixContainerActivityViewModel phoenixContainerActivityViewModel, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$event = phoenixTitleBarPluginEvent;
            this.this$0 = phoenixContainerActivityViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$event, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "sendTitleBarEvent: event=" + Reflection.getOrCreateKotlinClass(this.$event.getClass()).getSimpleName());
                PhoenixContainerActivityViewModel phoenixContainerActivityViewModel = this.this$0;
                this.label = 1;
                obj = phoenixContainerActivityViewModel.vZ7b2(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            net.one97.paytm.phoenix.domainLayer.XbU7b xbU7b = (net.one97.paytm.phoenix.domainLayer.XbU7b) obj;
            if (xbU7b != null) {
                xbU7b.eLbhX59K(this.$event);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public PhoenixContainerActivityViewModel() {
        androidx.lifecycle.AfGFIA afGFIA = new androidx.lifecycle.AfGFIA();
        this._finishActivity = afGFIA;
        this.finishActivity = afGFIA;
        androidx.lifecycle.AfGFIA afGFIA2 = new androidx.lifecycle.AfGFIA();
        this._backPress = afGFIA2;
        this.backPress = afGFIA2;
        androidx.lifecycle.AfGFIA afGFIA3 = new androidx.lifecycle.AfGFIA();
        this._progressBarProgress = afGFIA3;
        this.progressBarProgress = afGFIA3;
        androidx.lifecycle.AfGFIA afGFIA4 = new androidx.lifecycle.AfGFIA();
        this._progressBarVisibility = afGFIA4;
        this.progressBarVisibility = afGFIA4;
        androidx.lifecycle.AfGFIA afGFIA5 = new androidx.lifecycle.AfGFIA();
        this._hideLogoutButton = afGFIA5;
        this.hideLogoutButton = afGFIA5;
        androidx.lifecycle.AfGFIA afGFIA6 = new androidx.lifecycle.AfGFIA();
        this._internalBridgeCall = afGFIA6;
        this.internalBridgeCall = afGFIA6;
        androidx.lifecycle.AfGFIA afGFIA7 = new androidx.lifecycle.AfGFIA();
        this._sendRevokeConsentEvent = afGFIA7;
        this.sendRevokeConsentEvent = afGFIA7;
        androidx.lifecycle.AfGFIA afGFIA8 = new androidx.lifecycle.AfGFIA();
        this._getConsentDataForMerchant = afGFIA8;
        this.getConsentDataForMerchant = afGFIA8;
        androidx.lifecycle.AfGFIA afGFIA9 = new androidx.lifecycle.AfGFIA();
        this._stopLoading = afGFIA9;
        this.stopLoading = afGFIA9;
        androidx.lifecycle.AfGFIA afGFIA10 = new androidx.lifecycle.AfGFIA();
        this._startLoading = afGFIA10;
        this.startLoading = afGFIA10;
        androidx.lifecycle.AfGFIA afGFIA11 = new androidx.lifecycle.AfGFIA();
        this._loadJavascript = afGFIA11;
        this.loadJavascript = afGFIA11;
        androidx.lifecycle.AfGFIA afGFIA12 = new androidx.lifecycle.AfGFIA();
        this._loadUrlDataInWebView = afGFIA12;
        this.loadUrlDataInWebView = afGFIA12;
        androidx.lifecycle.AfGFIA afGFIA13 = new androidx.lifecycle.AfGFIA();
        this._activityLevelActivityResult = afGFIA13;
        this.activityLevelActivityResult = afGFIA13;
        androidx.lifecycle.AfGFIA afGFIA14 = new androidx.lifecycle.AfGFIA();
        this._invokeGetWebViewUrl = afGFIA14;
        this.invokeGetWebViewUrl = afGFIA14;
        androidx.lifecycle.AfGFIA afGFIA15 = new androidx.lifecycle.AfGFIA();
        this._revokeUserConsent = afGFIA15;
        this.revokeUserConsent = afGFIA15;
        androidx.lifecycle.AfGFIA afGFIA16 = new androidx.lifecycle.AfGFIA();
        this._loadUrlAfterConsentRevoked = afGFIA16;
        this.loadUrlAfterConsentRevoked = afGFIA16;
        androidx.lifecycle.AfGFIA afGFIA17 = new androidx.lifecycle.AfGFIA();
        this._retriggerPhoenixFragmentInLightTheme = afGFIA17;
        this.retriggerPhoenixFragmentInLightTheme = afGFIA17;
    }

    public final void aaT6EaG() {
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixContainerActivityViewModel", "setPhoenixFragmentInitializationCompleted: Marking fragment initialization as complete");
        this.phoenixFragmentInitializationStatus.uYRSwDm(Boolean.TRUE);
        ycaGN.eszJ2B0a("PhoenixContainerActivityViewModel", "setPhoenixFragmentInitializationCompleted: Fragment initialization completed");
    }

    /* JADX INFO: renamed from: bbHLTg0, reason: from getter */
    public final androidx.lifecycle.ZKBAd getRevokeUserConsent() {
        return this.revokeUserConsent;
    }

    public final void cS1hSU(boolean visible) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "setProgressBarVisibility: visible=" + visible);
        Si.MY3jR.eImdmIyv(Boolean.valueOf(visible), this._progressBarVisibility);
    }

    public final void dQccS3(PhoenixTitleBarPluginEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new XbU7b(event, this, null), 3, null);
    }

    public final void finishActivity(boolean isFinish) {
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixContainerActivityViewModel", "finishActivity: isFinish=" + isFinish);
        Si.MY3jR.eImdmIyv(Boolean.valueOf(isFinish), this._finishActivity);
        ycaGN.eszJ2B0a("PhoenixContainerActivityViewModel", "finishActivity: Activity finish signal sent");
    }

    public final void fxjjp3L(boolean value) {
        Si.MY3jR.eImdmIyv(Boolean.valueOf(value), this._hideLogoutButton);
    }

    public final androidx.lifecycle.ZKBAd getBackPress() {
        return this.backPress;
    }

    public final void getConsentDataForMerchant(Si.O5Z56VT6 revokeConsentClientIdAndCallback) {
        Intrinsics.checkNotNullParameter(revokeConsentClientIdAndCallback, "revokeConsentClientIdAndCallback");
        Si.MY3jR.eImdmIyv(revokeConsentClientIdAndCallback, this._getConsentDataForMerchant);
    }

    public final androidx.lifecycle.ZKBAd getFinishActivity() {
        return this.finishActivity;
    }

    public final androidx.lifecycle.ZKBAd getHideLogoutButton() {
        return this.hideLogoutButton;
    }

    public final androidx.lifecycle.ZKBAd getInternalBridgeCall() {
        return this.internalBridgeCall;
    }

    public final androidx.lifecycle.ZKBAd getLoadUrlDataInWebView() {
        return this.loadUrlDataInWebView;
    }

    public final void hOufK(EventPubSubManager pubSubManager) {
        Intrinsics.checkNotNullParameter(pubSubManager, "pubSubManager");
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "setPubSubManager: Setting pubSubManager from Fragment");
        this.pubSubManager.setValue(pubSubManager);
    }

    public final Object hdY4U1I(Continuation continuation) {
        return this.phoenixFragmentInitializationStatus.rjljd6i(continuation);
    }

    /* JADX INFO: renamed from: hk3cm, reason: from getter */
    public final androidx.lifecycle.ZKBAd getProgressBarProgress() {
        return this.progressBarProgress;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i8UtiT(Continuation continuation) {
        AAnYcst aAnYcst;
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel;
        Yi.O5Z56VT6.MY3jR mY3jRGGesuy64;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object objHdY4U1I = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objHdY4U1I);
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "getPhoenixContainerData: Retrieving container data");
            aAnYcst.L$0 = this;
            aAnYcst.label = 1;
            objHdY4U1I = hdY4U1I(aAnYcst);
            if (objHdY4U1I == coroutine_suspended) {
                return coroutine_suspended;
            }
            phoenixContainerActivityViewModel = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            phoenixContainerActivityViewModel = (PhoenixContainerActivityViewModel) aAnYcst.L$0;
            ResultKt.throwOnFailure(objHdY4U1I);
        }
        if (!((Boolean) objHdY4U1I).booleanValue()) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "getPhoenixContainerData: Fragment not initialized, returning null");
            return null;
        }
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        Yi.O5Z56VT6 o5z56vt6 = (Yi.O5Z56VT6) phoenixContainerActivityViewModel.phoenixContainerRepository.getValue();
        ycaGN.eszJ2B0a("PhoenixContainerActivityViewModel", "getPhoenixContainerData: Returning container data=" + ((o5z56vt6 == null || (mY3jRGGesuy64 = o5z56vt6.gGesuy64()) == null) ? null : mY3jRGGesuy64.fk0tr()));
        Yi.O5Z56VT6 o5z56vt7 = (Yi.O5Z56VT6) phoenixContainerActivityViewModel.phoenixContainerRepository.getValue();
        if (o5z56vt7 != null) {
            return o5z56vt7.gGesuy64();
        }
        return null;
    }

    public final void invokeBridgeInternally(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Si.MY3jR.eImdmIyv(event, this._internalBridgeCall);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object kHUok5hr(Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object objHdY4U1I = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objHdY4U1I);
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "getPubSubManager: Retrieving pubSubManager");
            n1vNRFSd.L$0 = this;
            n1vNRFSd.label = 1;
            objHdY4U1I = hdY4U1I(n1vNRFSd);
            if (objHdY4U1I == coroutine_suspended) {
                return coroutine_suspended;
            }
            phoenixContainerActivityViewModel = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            phoenixContainerActivityViewModel = (PhoenixContainerActivityViewModel) n1vNRFSd.L$0;
            ResultKt.throwOnFailure(objHdY4U1I);
        }
        if (!((Boolean) objHdY4U1I).booleanValue()) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "getPubSubManager: Fragment not initialized, returning null");
            return null;
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "getPubSubManager: Returning pubSubManager");
        Yi.O5Z56VT6 o5z56vt6 = (Yi.O5Z56VT6) phoenixContainerActivityViewModel.phoenixContainerRepository.getValue();
        if (o5z56vt6 != null) {
            return o5z56vt6.hFmLjv();
        }
        return null;
    }

    public final void lAA5v0F() {
        Si.MY3jR.eImdmIyv(Unit.INSTANCE, this._loadUrlAfterConsentRevoked);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object lJEvO(Continuation continuation) {
        W7Cnq5 w7Cnq5;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object objVZ7b2 = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objVZ7b2);
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "setUpTitleBar: Calling setUpTitleBar on PhoenixTitleBarUseCase");
            w7Cnq5.label = 1;
            objVZ7b2 = vZ7b2(w7Cnq5);
            if (objVZ7b2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objVZ7b2);
        }
        net.one97.paytm.phoenix.domainLayer.XbU7b xbU7b = (net.one97.paytm.phoenix.domainLayer.XbU7b) objVZ7b2;
        if (xbU7b != null) {
            xbU7b.ivfTYNl();
        }
        return Unit.INSTANCE;
    }

    public final void lLajV96G() {
        this.phoenixFragmentInitializationStatus = kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null);
        this.phoenixContainerRepository.setValue(null);
        this.phoenixTitleBarUseCase.setValue(null);
        this.pubSubManager.setValue(null);
    }

    public final void lRish() {
        Si.MY3jR.eImdmIyv(Unit.INSTANCE, this._retriggerPhoenixFragmentInLightTheme);
    }

    public final void m8rcW6(int reqWidth, int reqHeight, ImageView imageView, String imageUrl) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "setTitleBarImageViaProvider: imageUrl=" + imageUrl);
        TitleBarImageProvider titleBarImageProvider = (TitleBarImageProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(TitleBarImageProvider.class.getName());
        if (titleBarImageProvider != null) {
            titleBarImageProvider.setTitleBarImage(reqWidth, reqHeight, imageView, imageUrl);
        }
    }

    /* JADX INFO: renamed from: mO2eijT, reason: from getter */
    public final androidx.lifecycle.ZKBAd getStartLoading() {
        return this.startLoading;
    }

    /* JADX INFO: renamed from: mdZSo, reason: from getter */
    public final androidx.lifecycle.ZKBAd getActivityLevelActivityResult() {
        return this.activityLevelActivityResult;
    }

    /* JADX INFO: renamed from: n40GqHTQ, reason: from getter */
    public final androidx.lifecycle.ZKBAd getInvokeGetWebViewUrl() {
        return this.invokeGetWebViewUrl;
    }

    public final void nTsRtF9(int progress) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "updateProgressBarProgress: progress=" + progress);
        Si.MY3jR.eImdmIyv(Integer.valueOf(progress), this._progressBarProgress);
    }

    /* JADX INFO: renamed from: p5ixf7A, reason: from getter */
    public final androidx.lifecycle.ZKBAd getProgressBarVisibility() {
        return this.progressBarVisibility;
    }

    /* JADX INFO: renamed from: pRC4y, reason: from getter */
    public final androidx.lifecycle.ZKBAd getGetConsentDataForMerchant() {
        return this.getConsentDataForMerchant;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object pYrsb(Continuation continuation) {
        LNd998w lNd998w;
        PhoenixContainerActivityViewModel phoenixContainerActivityViewModel;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objHdY4U1I = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objHdY4U1I);
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "getPubSubManager: Retrieving pubSubManager");
            lNd998w.L$0 = this;
            lNd998w.label = 1;
            objHdY4U1I = hdY4U1I(lNd998w);
            if (objHdY4U1I == coroutine_suspended) {
                return coroutine_suspended;
            }
            phoenixContainerActivityViewModel = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            phoenixContainerActivityViewModel = (PhoenixContainerActivityViewModel) lNd998w.L$0;
            ResultKt.throwOnFailure(objHdY4U1I);
        }
        if (((Boolean) objHdY4U1I).booleanValue()) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "getPubSubManager: Returning pubSubManager");
            return phoenixContainerActivityViewModel.pubSubManager.getValue();
        }
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "getPubSubManager: Fragment not initialized, returning null");
        return null;
    }

    public final void q621agW(PhoenixRetryModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("PhoenixContainerActivityViewModel", "backPress: Handling back press");
        Si.MY3jR.eImdmIyv(model, this._backPress);
        ycaGN.eszJ2B0a("PhoenixContainerActivityViewModel", "backPress: Back press handled");
    }

    public final void rGuJugJ(Yi.O5Z56VT6 data) {
        Object value;
        Intrinsics.checkNotNullParameter(data, "data");
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "setPhoenixContainerRepository: Updating PhoenixContainerRepository");
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.phoenixContainerRepository;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, data));
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "setPhoenixContainerRepository: Container PhoenixContainerRepository");
    }

    public final void rOicYIrx(net.one97.paytm.phoenix.analytics.W7Cnq5 data) {
        if (data != null) {
            Si.MY3jR.eImdmIyv(data, this._sendRevokeConsentEvent);
        }
    }

    public final void startLoading(PhoenixLoaderUIConfig phoenixLoaderUIConfig) {
        Intrinsics.checkNotNullParameter(phoenixLoaderUIConfig, "phoenixLoaderUIConfig");
        Si.MY3jR.eImdmIyv(phoenixLoaderUIConfig, this._startLoading);
    }

    public final void stopLoading() {
        Si.MY3jR.eImdmIyv(Unit.INSTANCE, this._stopLoading);
    }

    /* JADX INFO: renamed from: t6NhO2, reason: from getter */
    public final androidx.lifecycle.ZKBAd getRetriggerPhoenixFragmentInLightTheme() {
        return this.retriggerPhoenixFragmentInLightTheme;
    }

    /* JADX INFO: renamed from: ueK9oLv, reason: from getter */
    public final androidx.lifecycle.ZKBAd getLoadJavascript() {
        return this.loadJavascript;
    }

    /* JADX INFO: renamed from: vY04b, reason: from getter */
    public final androidx.lifecycle.ZKBAd getLoadUrlAfterConsentRevoked() {
        return this.loadUrlAfterConsentRevoked;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008c, code lost:
    
        if (r9 == r1) goto L27;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008c -> B:28:0x008f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object vZ7b2(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel.RFQ3AA8
            if (r0 == 0) goto L13
            r0 = r9
            net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel$RFQ3AA8 r0 = (net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel.RFQ3AA8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel$RFQ3AA8 r0 = new net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel$RFQ3AA8
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            java.lang.String r5 = "PhoenixContainerActivityViewModel"
            if (r2 == 0) goto L48
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r2 = r0.L$2
            java.lang.Object r4 = r0.L$1
            kotlinx.coroutines.flow.ItX6BnZf r4 = (kotlinx.coroutines.flow.ItX6BnZf) r4
            java.lang.Object r5 = r0.L$0
            net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel r5 = (net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8f
        L38:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L40:
            java.lang.Object r2 = r0.L$0
            net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel r2 = (net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5e
        L48:
            kotlin.ResultKt.throwOnFailure(r9)
            net.one97.paytm.phoenix.util.YcaGN r9 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a
            java.lang.String r2 = "getPhoenixTitleBarUseCase: Retrieving PhoenixTitleBarUseCase"
            r9.eszJ2B0a(r5, r2)
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = r8.hdY4U1I(r0)
            if (r9 != r1) goto L5d
            goto L8e
        L5d:
            r2 = r8
        L5e:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto La8
            net.one97.paytm.phoenix.util.YcaGN r9 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a
            java.lang.String r4 = "getPhoenixTitleBarUseCase: Returning PhoenixTitleBarUseCase"
            r9.eszJ2B0a(r5, r4)
            kotlinx.coroutines.flow.ItX6BnZf r9 = r2.phoenixTitleBarUseCase
            java.lang.Object r9 = r9.getValue()
            if (r9 != 0) goto La1
            kotlinx.coroutines.flow.ItX6BnZf r9 = r2.phoenixTitleBarUseCase
            r4 = r9
            r5 = r2
        L79:
            java.lang.Object r2 = r4.getValue()
            r9 = r2
            net.one97.paytm.phoenix.domainLayer.XbU7b r9 = (net.one97.paytm.phoenix.domainLayer.XbU7b) r9
            r0.L$0 = r5
            r0.L$1 = r4
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r9 = r5.i8UtiT(r0)
            if (r9 != r1) goto L8f
        L8e:
            return r1
        L8f:
            Yi.O5Z56VT6$MY3jR r9 = (Yi.O5Z56VT6.MY3jR) r9
            kotlinx.coroutines.QLaNltKD r6 = androidx.lifecycle.CuakH3s9.eszJ2B0a(r5)
            net.one97.paytm.phoenix.domainLayer.XbU7b r7 = new net.one97.paytm.phoenix.domainLayer.XbU7b
            r7.<init>(r9, r6)
            boolean r9 = r4.compareAndSet(r2, r7)
            if (r9 == 0) goto L79
            r2 = r5
        La1:
            kotlinx.coroutines.flow.ItX6BnZf r9 = r2.phoenixTitleBarUseCase
            java.lang.Object r9 = r9.getValue()
            return r9
        La8:
            net.one97.paytm.phoenix.util.YcaGN r9 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a
            java.lang.String r0 = "getPhoenixTitleBarUseCase: Fragment not initialized, returning null"
            r9.eszJ2B0a(r5, r0)
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.ui.PhoenixContainerActivityViewModel.vZ7b2(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void vtWRdB6() {
        Si.MY3jR.eImdmIyv(Unit.INSTANCE, this._revokeUserConsent);
    }

    public final void wsnPLH(int requestCode, int resultCode, Intent data) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerActivityViewModel", "dispatchActivityLevelActivityResult requestCode=" + requestCode + " resultCode=" + resultCode);
        Si.MY3jR.eImdmIyv(new Event(new Ctz0A(requestCode, resultCode, data)), this._activityLevelActivityResult);
    }

    public final void xaBTL6e(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Si.MY3jR.eImdmIyv(callback, this._invokeGetWebViewUrl);
    }

    /* JADX INFO: renamed from: zY0gbzI, reason: from getter */
    public final androidx.lifecycle.ZKBAd getStopLoading() {
        return this.stopLoading;
    }

    /* JADX INFO: renamed from: znIff, reason: from getter */
    public final androidx.lifecycle.ZKBAd getSendRevokeConsentEvent() {
        return this.sendRevokeConsentEvent;
    }
}
