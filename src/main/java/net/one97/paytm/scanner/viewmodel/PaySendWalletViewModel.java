package net.one97.paytm.scanner.viewmodel;

import Ac.HicDZW;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.base.BaseViewModel;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.scanner.fastscan.ScanConfigStore;
import net.one97.paytm.scanner.models.localmodels.ScannerGrowthModel;
import net.one97.paytm.scanner.utils.AXWzg4r;
import net.one97.paytm.scanner.utils.Gyx10a;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.scanner.utils.ScanPayDeeplinkConstants;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import net.one97.paytm.upi.transaction.mandate.utils.JQAVH;
import net.one97.paytm.widget.RkdvoZ;
import net.one97.storefront.common.StoreFrontGAHandler;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\t\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\bJ\u0017\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\bJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\bJ\u0015\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\r¢\u0006\u0004\b!\u0010\u0010J\r\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\bJ\u0010\u0010#\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\bJ\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010\bJ\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\bJ\r\u0010+\u001a\u00020\u0006¢\u0006\u0004\b+\u0010\bR\"\u00101\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010)\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010=\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010-\u001a\u0004\b;\u0010)\"\u0004\b<\u00100R3\u0010D\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0>j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r`?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010I\u001a\u00020\r8\u0006X\u0086D¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010L\u001a\u00020\r8\u0006X\u0086D¢\u0006\f\n\u0004\bJ\u0010F\u001a\u0004\bK\u0010HR\u001b\u0010R\u001a\u00020M8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR(\u0010Z\u001a\b\u0012\u0004\u0012\u00020'0S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001c\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R*\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010`0_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001f\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0h8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00060n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010s\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010-R$\u0010w\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010F\u001a\u0004\bu\u0010H\"\u0004\bv\u0010\u0010R\"\u0010{\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u00104\u001a\u0004\by\u00106\"\u0004\bz\u00108R\"\u0010\u007f\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010-\u001a\u0004\b}\u0010)\"\u0004\b~\u00100R,\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020'0_8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0080\u0001\u0010b\u001a\u0005\b\u0081\u0001\u0010d\"\u0005\b\u0082\u0001\u0010fR&\u0010\u0087\u0001\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0084\u0001\u0010-\u001a\u0005\b\u0085\u0001\u0010)\"\u0005\b\u0086\u0001\u00100R&\u0010\u008b\u0001\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010-\u001a\u0005\b\u0089\u0001\u0010)\"\u0005\b\u008a\u0001\u00100R&\u0010\u008f\u0001\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010-\u001a\u0005\b\u008d\u0001\u0010)\"\u0005\b\u008e\u0001\u00100R)\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0005\b\u0094\u0001\u0010\u0015R&\u0010\u0098\u0001\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0095\u0001\u0010-\u001a\u0005\b\u0096\u0001\u0010)\"\u0005\b\u0097\u0001\u00100R*\u0010 \u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R&\u0010¤\u0001\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¡\u0001\u0010-\u001a\u0005\b¢\u0001\u0010)\"\u0005\b£\u0001\u00100R&\u0010¨\u0001\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¥\u0001\u0010-\u001a\u0005\b¦\u0001\u0010)\"\u0005\b§\u0001\u00100R&\u0010¬\u0001\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b©\u0001\u0010-\u001a\u0005\bª\u0001\u0010)\"\u0005\b«\u0001\u00100R&\u0010°\u0001\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u00ad\u0001\u00104\u001a\u0005\b®\u0001\u00106\"\u0005\b¯\u0001\u00108R&\u0010´\u0001\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010-\u001a\u0005\b²\u0001\u0010)\"\u0005\b³\u0001\u00100R*\u0010¸\u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bµ\u0001\u0010\u009b\u0001\u001a\u0006\b¶\u0001\u0010\u009d\u0001\"\u0006\b·\u0001\u0010\u009f\u0001R&\u0010¼\u0001\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¹\u0001\u0010-\u001a\u0005\bº\u0001\u0010)\"\u0005\b»\u0001\u00100R-\u0010Á\u0001\u001a\t\u0012\u0005\u0012\u00030½\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¾\u0001\u0010U\u001a\u0005\b¿\u0001\u0010W\"\u0005\bÀ\u0001\u0010YR(\u0010Å\u0001\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÂ\u0001\u0010F\u001a\u0005\bÃ\u0001\u0010H\"\u0005\bÄ\u0001\u0010\u0010R\u001c\u0010É\u0001\u001a\u0005\u0018\u00010Æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001¨\u0006Ê\u0001"}, d2 = {"Lnet/one97/paytm/scanner/viewmodel/PaySendWalletViewModel;", "Lnet/one97/paytm/base/BaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "ytuWpJ", "()V", "i8UtiT", "gUh8W", "nTsRtF9", "ywA25jds", "", "screenTrigger", "ahxwvx7", "(Ljava/lang/String;)V", "lfkSI", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;", "homePageItem", "mpAwBV", "(Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;)V", "deeplink", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "vY04b", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/scanner/models/localmodels/ScannerGrowthModel;", "model", "xtQACAHT", "(Lnet/one97/paytm/scanner/models/localmodels/ScannerGrowthModel;)V", "mtvoSHYx", "jcL6PiUV", "result", "j7Fl83", "mnnFu", "ueK9oLv", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ygu2r", "mbqfW", "", "uGNMI", "()Z", "aJzbOa5L", "lJEvO", "vo5p9AUA", "Z", "zqwV0", "c8t6q", "(Z)V", ScanNPayPaymentsConstants.IS_UPI_ONLY_USER, "", "gmzPK", "I", "hk3cm", "()I", "setChatChannelsLimit", "(I)V", "chatChannelsLimit", "zYD7SXW6", "t6NhO2", "yFlnvGrD", ScanNPayPaymentsConstants.DISMISS_KEYBOARD_ON_PAY, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "xINpNt2d", "Ljava/util/HashMap;", "pYrsb", "()Ljava/util/HashMap;", "deeplinkMetaMap", "fdmP9GD", "Ljava/lang/String;", "aaT6EaG", "()Ljava/lang/String;", "TO_MOBILE_SCAN", "vskcqLTQ", "vtWRdB6", "SOURCE", "Lnet/one97/paytm/scanner/utils/JQAVH;", "pz7TsV", "Lkotlin/Lazy;", "kHUok5hr", "()Lnet/one97/paytm/scanner/utils/JQAVH;", "hawkeyeLogger", "Landroidx/lifecycle/AfGFIA;", "dNE3s", "Landroidx/lifecycle/AfGFIA;", "fxjjp3L", "()Landroidx/lifecycle/AfGFIA;", "setInitRecent", "(Landroidx/lifecycle/AfGFIA;)V", "initRecent", "Lkotlinx/coroutines/flow/ItX6BnZf;", "i2VlO", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_growthWidgetUiState", "Lnet/one97/paytm/upi/transaction/mandate/utils/JQAVH;", "Ljava/lang/Void;", "zigsCJW", "Lnet/one97/paytm/upi/transaction/mandate/utils/JQAVH;", "xaBTL6e", "()Lnet/one97/paytm/upi/transaction/mandate/utils/JQAVH;", "setInitRequestGeneratorFragment", "(Lnet/one97/paytm/upi/transaction/mandate/utils/JQAVH;)V", "initRequestGeneratorFragment", "Lkotlinx/coroutines/flow/CWlPQz9u;", "ca3iT", "Lkotlinx/coroutines/flow/CWlPQz9u;", "znIff", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "growthWidgetUiState", "Lkotlinx/coroutines/flow/AliKj1I;", "bBHqyf", "Lkotlinx/coroutines/flow/AliKj1I;", "_canShowGrowthWidget", "xnFvJEz", "isQrFound", "cOkM2", "cS1hSU", "setUpiInternationalRegex", "upiInternationalRegex", "sRtu3PUY", "rGuJugJ", "setSlideDownAnimationTime", "slideDownAnimationTime", "ytgMq", "eGN7m5", "setFragmentEnable", "isFragmentEnable", "lw3QOa", "p5ixf7A", "setCloseScannerOnSlideDown", "closeScannerOnSlideDown", "qLTwSRg", "o8XBpFs", "hLnhOuCL", "isScanOnly", "kEFka3", "bbHLTg0", "roOlr", "doReadText", "nhkrxQ", "kYt7w", "jG8vLKI", "isDeviceIdValidateOnly", "gzG2nSGx", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;", "zY0gbzI", "()Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;", "wbdsoq", "aunfN", "lAA5v0F", "rjEcYLh", "initialOpen", "", "lxTJQA", "J", "lLajV96G", "()J", "pOWyalWZ", "(J)V", "openScreenTimeStamp", "c7YX1WU9", "eeGvX4e", "nMgzJAb", "isFromMiddleScan", "unpHX", "lRish", "cSLNcU", "resetTimer", "jac3rpKK", "kwniG", "e6rmnLZn", "isFromH5", "egwiL", "rOicYIrx", "kD6QDVn", "scannerType", "hPPIn", "dQccS3", "m9CVKvQy", "shouldExit", "tEbMphw", "vZ7b2", "xh7Miikf", "activityOnCreateTimeStamp", "vzUOf", "getShouldProcess", "sjlceay", "shouldProcess", "Lnet/one97/paytm/scanner/QRHandler/XbU7b;", "tsE7SX", "mO2eijT", "setHandleDeeplinkOperation", "handleDeeplinkOperation", "rNBr2J6", "hOufK", "mam7B", "uthMedium", "Lkotlinx/coroutines/IDClkQ0;", "gWHlGdCk", "Lkotlinx/coroutines/IDClkQ0;", "loadGrowthWidgetJob", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaySendWalletViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public boolean initialOpen;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final AliKj1I _canShowGrowthWidget;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public boolean isFromMiddleScan;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String upiInternationalRegex;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final CWlPQz9u growthWidgetUiState;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public AfGFIA initRecent;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public int scannerType;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final String TO_MOBILE_SCAN;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public IDClkQ0 loadGrowthWidgetJob;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int chatChannelsLimit;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public CJRHomePageItem homePageItem;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public boolean shouldExit;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final ItX6BnZf _growthWidgetUiState;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public boolean isFromH5;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public boolean doReadText;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public JQAVH closeScannerOnSlideDown;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public long openScreenTimeStamp;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public boolean isDeviceIdValidateOnly;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy hawkeyeLogger;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean isScanOnly;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public String uthMedium;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public int slideDownAnimationTime;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public long activityOnCreateTimeStamp;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public AfGFIA handleDeeplinkOperation;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public boolean resetTimer;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean isUPIOnlyUser;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final String SOURCE;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public boolean shouldProcess;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final HashMap deeplinkMetaMap;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public boolean isQrFound;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean isFragmentEnable;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean dismissKeyboardOnPay;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public JQAVH initRequestGeneratorFragment;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaySendWalletViewModel.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ItX6BnZf itX6BnZf;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (PaySendWalletViewModel.this.getGrowthWidgetUiState().getValue() != null) {
                    return Unit.INSTANCE;
                }
                System.currentTimeMillis();
                String strAXYSYCVY = Lx1jI.aXYSYCVY(PaySendWalletViewModel.this.getApplication(), p454op.AAnYcst.zDWsfFRp().getStringFromGTM("scan&pay_scannerGrowthUrl_android", "https://storefront.paytm.com/v2/h/scan-and-pay-growth"));
                System.currentTimeMillis();
                ItX6BnZf itX6BnZf2 = PaySendWalletViewModel.this._growthWidgetUiState;
                RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
                Intrinsics.checkNotNull(strAXYSYCVY);
                this.L$0 = itX6BnZf2;
                this.label = 1;
                obj = rkdvoZ.eszJ2B0a(strAXYSYCVY, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                itX6BnZf = itX6BnZf2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                itX6BnZf = (ItX6BnZf) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            itX6BnZf.setValue(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ CJRHomePageItem $homePageItem;
        int label;
        final /* synthetic */ PaySendWalletViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(CJRHomePageItem cJRHomePageItem, PaySendWalletViewModel paySendWalletViewModel, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$homePageItem = cJRHomePageItem;
            this.this$0 = paySendWalletViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$homePageItem, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CJRHomePageItem cJRHomePageItem = this.$homePageItem;
            if (cJRHomePageItem != null) {
                PaySendWalletViewModel paySendWalletViewModel = this.this$0;
                String deeplink = cJRHomePageItem.getDeeplink();
                String uRLType = cJRHomePageItem.getURLType();
                String featureType = cJRHomePageItem.getFeatureType();
                if (deeplink != null && deeplink.length() != 0 && StringsKt.equals(ScanPayDeeplinkConstants.URL_TYPE_PAY_SCANQR, uRLType, true)) {
                    try {
                        Uri uri = Uri.parse(deeplink);
                        if (uri != null) {
                            paySendWalletViewModel.c8t6q(uri.getBooleanQueryParameter("instantUPI", false));
                            paySendWalletViewModel.getIsUPIOnlyUser();
                            return Unit.INSTANCE;
                        }
                    } catch (Exception e10) {
                        net.one97.paytm.scanner.utils.JQAVH.eLbhX59K(paySendWalletViewModel.kHUok5hr(), "upi-instant-exception", "PaySendWalletViewModel", "deeplink = " + deeplink + " + " + Log.getStackTraceString(e10), CJRCommonNetworkCall.VerticalId.SCAN_AND_PAY, null, null, 48, null);
                        HicDZW.zDWsfFRp(e10);
                    }
                } else if (deeplink != null && deeplink.length() != 0 && StringsKt.equals("cash_wallet", uRLType, true) && StringsKt.equals("scanner", featureType, true)) {
                    paySendWalletViewModel.getDeeplinkMetaMap().clear();
                    try {
                        Uri uri2 = Uri.parse(deeplink);
                        if (uri2 != null) {
                            Set<String> queryParameterNames = uri2.getQueryParameterNames();
                            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                            for (String str : queryParameterNames) {
                                if (str != null && str.length() != 0 && StringsKt.startsWith$default(str, "p2mt", false, 2, (Object) null)) {
                                    HashMap deeplinkMetaMap = paySendWalletViewModel.getDeeplinkMetaMap();
                                    String queryParameter = uri2.getQueryParameter(str);
                                    if (queryParameter == null) {
                                        queryParameter = "";
                                    }
                                    deeplinkMetaMap.put(str, queryParameter);
                                    if (StringsKt.contains$default((CharSequence) deeplink, (CharSequence) "p2mt_source", false, 2, (Object) null)) {
                                        paySendWalletViewModel.getDeeplinkMetaMap().put(paySendWalletViewModel.getSOURCE(), paySendWalletViewModel.getTO_MOBILE_SCAN() + "_" + uri2.getQueryParameter(str));
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                    } catch (Exception e11) {
                        net.one97.paytm.scanner.utils.JQAVH.eLbhX59K(paySendWalletViewModel.kHUok5hr(), "scanner-deeplink-exception", "PaySendWalletViewModel", "deeplink = " + deeplink + " + " + Log.getStackTraceString(e11), CJRCommonNetworkCall.VerticalId.SCAN_AND_PAY, null, null, 48, null);
                        HicDZW.zDWsfFRp(e11);
                    }
                    p454op.AAnYcst.n84TFkA9(paySendWalletViewModel.getDeeplinkMetaMap());
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $deeplink;
        final /* synthetic */ String $urlType;
        int label;
        final /* synthetic */ PaySendWalletViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String str2, PaySendWalletViewModel paySendWalletViewModel, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$deeplink = str;
            this.$urlType = str2;
            this.this$0 = paySendWalletViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$deeplink, this.$urlType, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str2 = this.$deeplink;
            if (str2 != null && str2.length() != 0 && (str = this.$urlType) != null && str.length() != 0 && StringsKt.equals(this.$urlType, ScanPayDeeplinkConstants.URL_TYPE_PAY_SCANQR, true)) {
                try {
                    Uri uri = Uri.parse(this.$deeplink);
                    if (uri != null) {
                        PaySendWalletViewModel paySendWalletViewModel = this.this$0;
                        paySendWalletViewModel.yFlnvGrD(uri.getBooleanQueryParameter(ScanNPayPaymentsConstants.DISMISS_KEYBOARD_ON_PAY, false));
                        paySendWalletViewModel.getDismissKeyboardOnPay();
                    }
                } catch (Exception e10) {
                    net.one97.paytm.scanner.utils.JQAVH.eLbhX59K(this.this$0.kHUok5hr(), "dismiss-keyboard-exception", "PaySendWalletViewModel", "deeplink = " + this.$deeplink + " + " + Log.getStackTraceString(e10), CJRCommonNetworkCall.VerticalId.SCAN_AND_PAY, null, null, 48, null);
                    HicDZW.zDWsfFRp(e10);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p454op.AAnYcst.zDWsfFRp().sendCustomGTMEvents("offline_payments_1", "growth_property_clicked", "", (String) null, p454op.AAnYcst.eLbhX59K(), "scanning_QR", PostPaymentConstants.OFFLINE_PAYMENTS);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $screenTrigger;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$screenTrigger = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$screenTrigger, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AXWzg4r.MY3jR mY3jR = AXWzg4r.eszJ2B0a;
            Context context = p454op.AAnYcst.zDWsfFRp().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            p454op.AAnYcst.zDWsfFRp().pushClickOnPayHawkeyeEvent(p454op.AAnYcst.zDWsfFRp().getContext(), this.$screenTrigger, System.currentTimeMillis() - mY3jR.aXYSYCVY(context).rtsRj("HOME_LAUNCH_MILLIS", 0L, false));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$result = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$result, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.q1ORKN(this.$result);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ ScannerGrowthModel $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(ScannerGrowthModel scannerGrowthModel, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$model = scannerGrowthModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$model, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String deeplink = this.$model.getDeeplink();
            p454op.AAnYcst.zDWsfFRp().sendCustomGTMEvents("offline_payments_1", "growth_property_shown", (deeplink == null || deeplink.length() == 0) ? "property_not_interactive" : "property_interactive", (String) null, p454op.AAnYcst.eLbhX59K(), "scanning_QR", PostPaymentConstants.OFFLINE_PAYMENTS);
            StoreFrontGAHandler gaHandler = this.$model.getGaHandler();
            if (gaHandler != null) {
                gaHandler.fireImpression(this.$model.getSfItem(), 0);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaySendWalletViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.chatChannelsLimit = 15;
        this.deeplinkMetaMap = new HashMap();
        this.TO_MOBILE_SCAN = "to_mobile_scan";
        this.SOURCE = "source";
        this.hawkeyeLogger = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.viewmodel.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaySendWalletViewModel.m8rcW6();
            }
        });
        this.initRecent = new AfGFIA();
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(null);
        this._growthWidgetUiState = itX6BnZfEszJ2B0a;
        this.initRequestGeneratorFragment = new JQAVH();
        this.growthWidgetUiState = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        this._canShowGrowthWidget = RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
        this.slideDownAnimationTime = 200;
        this.closeScannerOnSlideDown = new JQAVH();
        this.initialOpen = true;
        this.resetTimer = true;
        this.shouldExit = true;
        this.shouldProcess = true;
        this.handleDeeplinkOperation = new AfGFIA();
        this.uthMedium = "";
    }

    public static final net.one97.paytm.scanner.utils.JQAVH m8rcW6() {
        return new net.one97.paytm.scanner.utils.JQAVH(p454op.AAnYcst.zDWsfFRp());
    }

    public static final void nuVNgEgU() {
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.mTWLV();
    }

    public static final void rFPiQv6() {
        Gyx10a.aXYSYCVY();
        Gyx10a.eszJ2B0a().ivfTYNl(Long.valueOf(System.currentTimeMillis()));
    }

    public static final void rJZoEBN(PaySendWalletViewModel paySendWalletViewModel) {
        paySendWalletViewModel.ytuWpJ();
    }

    public final void aJzbOa5L() {
        this.isQrFound = false;
    }

    /* JADX INFO: renamed from: aaT6EaG, reason: from getter */
    public final String getTO_MOBILE_SCAN() {
        return this.TO_MOBILE_SCAN;
    }

    public final void ahxwvx7(String screenTrigger) {
        if (screenTrigger != null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new RFQ3AA8(screenTrigger, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: bbHLTg0, reason: from getter */
    public final boolean getDoReadText() {
        return this.doReadText;
    }

    public final void c8t6q(boolean z10) {
        this.isUPIOnlyUser = z10;
    }

    /* JADX INFO: renamed from: cS1hSU, reason: from getter */
    public final String getUpiInternationalRegex() {
        return this.upiInternationalRegex;
    }

    public final void cSLNcU(boolean z10) {
        this.resetTimer = z10;
    }

    /* JADX INFO: renamed from: dQccS3, reason: from getter */
    public final boolean getShouldExit() {
        return this.shouldExit;
    }

    public final void e6rmnLZn(boolean z10) {
        this.isFromH5 = z10;
    }

    /* JADX INFO: renamed from: eGN7m5, reason: from getter */
    public final boolean getIsFragmentEnable() {
        return this.isFragmentEnable;
    }

    /* JADX INFO: renamed from: eeGvX4e, reason: from getter */
    public final boolean getIsFromMiddleScan() {
        return this.isFromMiddleScan;
    }

    /* JADX INFO: renamed from: fxjjp3L, reason: from getter */
    public final AfGFIA getInitRecent() {
        return this.initRecent;
    }

    public final void gUh8W() {
        System.currentTimeMillis();
        this.deeplinkMetaMap.put(this.SOURCE, this.TO_MOBILE_SCAN);
        System.currentTimeMillis();
        this.chatChannelsLimit = p454op.AAnYcst.zDWsfFRp().getIntegerFromGTM(ScanPayGtmKeys.KEY_SCANNER_CHAT_CHANNEL_LIMIT, 15);
        System.currentTimeMillis();
        this.initRecent.setValue(Boolean.TRUE);
        System.currentTimeMillis();
    }

    public final void hLnhOuCL(boolean z10) {
        this.isScanOnly = z10;
    }

    /* JADX INFO: renamed from: hOufK, reason: from getter */
    public final String getUthMedium() {
        return this.uthMedium;
    }

    /* JADX INFO: renamed from: hk3cm, reason: from getter */
    public final int getChatChannelsLimit() {
        return this.chatChannelsLimit;
    }

    public final void i8UtiT() {
        int integerFromGTM = p454op.AAnYcst.zDWsfFRp().getIntegerFromGTM(ScanPayGtmKeys.KEY_CASHIER_EAS_FRAGMENT_ROLLOUT, -1);
        this.isFragmentEnable = Mm.AAnYcst.aXYSYCVY(Lx1jI.mdZSo(p454op.AAnYcst.eLbhX59K()), Integer.valueOf(integerFromGTM), p454op.AAnYcst.zDWsfFRp().getStringFromGTM(ScanPayGtmKeys.KEY_WHITELIST_USERS_ANDROID));
    }

    public final void j7Fl83(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new W7Cnq5(result, null), 2, null);
    }

    public final void jG8vLKI(boolean z10) {
        this.isDeviceIdValidateOnly = z10;
    }

    public final void jcL6PiUV() {
        if (this.growthWidgetUiState.getValue() != null) {
            return;
        }
        IDClkQ0 iDClkQ0 = this.loadGrowthWidgetJob;
        if ((iDClkQ0 == null || !iDClkQ0.isActive()) && ScanConfigStore.INSTANCE.isGrowthWidgetEnabled()) {
            this.loadGrowthWidgetJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new AAnYcst(null), 2, null);
        }
    }

    public final void kD6QDVn(int i10) {
        this.scannerType = i10;
    }

    public final net.one97.paytm.scanner.utils.JQAVH kHUok5hr() {
        return (net.one97.paytm.scanner.utils.JQAVH) this.hawkeyeLogger.getValue();
    }

    /* JADX INFO: renamed from: kYt7w, reason: from getter */
    public final boolean getIsDeviceIdValidateOnly() {
        return this.isDeviceIdValidateOnly;
    }

    /* JADX INFO: renamed from: kwniG, reason: from getter */
    public final boolean getIsFromH5() {
        return this.isFromH5;
    }

    /* JADX INFO: renamed from: lAA5v0F, reason: from getter */
    public final boolean getInitialOpen() {
        return this.initialOpen;
    }

    public final void lJEvO() {
        i8UtiT();
        this.upiInternationalRegex = p454op.AAnYcst.zDWsfFRp().getStringFromGTM(ScanPayGtmKeys.KEY_UPI_INTERNATIONAL_REGEX, ScanNPayPaymentsConstants.UPI_INTERNATIONAL_REGEX);
    }

    /* JADX INFO: renamed from: lLajV96G, reason: from getter */
    public final long getOpenScreenTimeStamp() {
        return this.openScreenTimeStamp;
    }

    /* JADX INFO: renamed from: lRish, reason: from getter */
    public final boolean getResetTimer() {
        return this.resetTimer;
    }

    public final void lfkSI() {
        Future futureELbhX59K = net.one97.paytm.common.utils.MY3jR.eszJ2B0a().eLbhX59K(new Runnable() { // from class: net.one97.paytm.scanner.viewmodel.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                PaySendWalletViewModel.nuVNgEgU();
            }
        });
        net.one97.paytm.base.W7Cnq5 compositeDisposable = getCompositeDisposable();
        Intrinsics.checkNotNull(futureELbhX59K);
        compositeDisposable.eszJ2B0a(futureELbhX59K);
    }

    public final void m9CVKvQy(boolean z10) {
        this.shouldExit = z10;
    }

    /* JADX INFO: renamed from: mO2eijT, reason: from getter */
    public final AfGFIA getHandleDeeplinkOperation() {
        return this.handleDeeplinkOperation;
    }

    public final void mam7B(String str) {
        this.uthMedium = str;
    }

    public final void mbqfW() {
        this.isQrFound = true;
    }

    public final void mnnFu() {
        if (ScanConfigStore.INSTANCE.isGrowthWidgetEnabled()) {
            this._canShowGrowthWidget.eLbhX59K(Unit.INSTANCE);
        }
    }

    public final void mpAwBV(CJRHomePageItem homePageItem) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new LNd998w(homePageItem, this, null), 2, null);
    }

    public final void mtvoSHYx() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new N1vNRFSd(null), 2, null);
    }

    public final void nMgzJAb(boolean z10) {
        this.isFromMiddleScan = z10;
    }

    public final void nTsRtF9() {
        Future futureELbhX59K = net.one97.paytm.common.utils.MY3jR.eszJ2B0a().eLbhX59K(new Runnable() { // from class: net.one97.paytm.scanner.viewmodel.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                PaySendWalletViewModel.rJZoEBN(this.njNibPNp);
            }
        });
        ywA25jds();
        net.one97.paytm.base.W7Cnq5 compositeDisposable = getCompositeDisposable();
        Intrinsics.checkNotNull(futureELbhX59K);
        compositeDisposable.eszJ2B0a(futureELbhX59K);
    }

    /* JADX INFO: renamed from: o8XBpFs, reason: from getter */
    public final boolean getIsScanOnly() {
        return this.isScanOnly;
    }

    /* JADX INFO: renamed from: p5ixf7A, reason: from getter */
    public final JQAVH getCloseScannerOnSlideDown() {
        return this.closeScannerOnSlideDown;
    }

    public final void pOWyalWZ(long j10) {
        this.openScreenTimeStamp = j10;
    }

    /* JADX INFO: renamed from: pYrsb, reason: from getter */
    public final HashMap getDeeplinkMetaMap() {
        return this.deeplinkMetaMap;
    }

    /* JADX INFO: renamed from: rGuJugJ, reason: from getter */
    public final int getSlideDownAnimationTime() {
        return this.slideDownAnimationTime;
    }

    /* JADX INFO: renamed from: rOicYIrx, reason: from getter */
    public final int getScannerType() {
        return this.scannerType;
    }

    public final void rjEcYLh(boolean z10) {
        this.initialOpen = z10;
    }

    public final void roOlr(boolean z10) {
        this.doReadText = z10;
    }

    public final void sjlceay(boolean z10) {
        this.shouldProcess = z10;
    }

    /* JADX INFO: renamed from: t6NhO2, reason: from getter */
    public final boolean getDismissKeyboardOnPay() {
        return this.dismissKeyboardOnPay;
    }

    /* JADX INFO: renamed from: uGNMI, reason: from getter */
    public final boolean getIsQrFound() {
        return this.isQrFound;
    }

    public final Object ueK9oLv(Continuation continuation) {
        Object objMK94T = kotlinx.coroutines.flow.Lx1jI.mK94T(this._canShowGrowthWidget, continuation);
        return objMK94T == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMK94T : Unit.INSTANCE;
    }

    public final void vY04b(String deeplink, String urlType) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new MY3jR(deeplink, urlType, this, null), 2, null);
    }

    /* JADX INFO: renamed from: vZ7b2, reason: from getter */
    public final long getActivityOnCreateTimeStamp() {
        return this.activityOnCreateTimeStamp;
    }

    /* JADX INFO: renamed from: vtWRdB6, reason: from getter */
    public final String getSOURCE() {
        return this.SOURCE;
    }

    public final void wbdsoq(CJRHomePageItem cJRHomePageItem) {
        this.homePageItem = cJRHomePageItem;
    }

    /* JADX INFO: renamed from: xaBTL6e, reason: from getter */
    public final JQAVH getInitRequestGeneratorFragment() {
        return this.initRequestGeneratorFragment;
    }

    public final void xh7Miikf(long j10) {
        this.activityOnCreateTimeStamp = j10;
    }

    public final void xtQACAHT(ScannerGrowthModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new XbU7b(model, null), 2, null);
    }

    public final void yFlnvGrD(boolean z10) {
        this.dismissKeyboardOnPay = z10;
    }

    public final void ygu2r() {
        this._canShowGrowthWidget.aXYSYCVY();
    }

    public final void ytuWpJ() {
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.yxejkub();
    }

    public final void ywA25jds() {
        Future futureELbhX59K = net.one97.paytm.common.utils.MY3jR.eszJ2B0a().eLbhX59K(new Runnable() { // from class: net.one97.paytm.scanner.viewmodel.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                PaySendWalletViewModel.rFPiQv6();
            }
        });
        net.one97.paytm.base.W7Cnq5 compositeDisposable = getCompositeDisposable();
        Intrinsics.checkNotNull(futureELbhX59K);
        compositeDisposable.eszJ2B0a(futureELbhX59K);
    }

    /* JADX INFO: renamed from: zY0gbzI, reason: from getter */
    public final CJRHomePageItem getHomePageItem() {
        return this.homePageItem;
    }

    /* JADX INFO: renamed from: znIff, reason: from getter */
    public final CWlPQz9u getGrowthWidgetUiState() {
        return this.growthWidgetUiState;
    }

    /* JADX INFO: renamed from: zqwV0, reason: from getter */
    public final boolean getIsUPIOnlyUser() {
        return this.isUPIOnlyUser;
    }
}
