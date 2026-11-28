package net.one97.paytm.moneytransfer.intent;

import Hj.AXWzg4r;
import Jf.Jg4Z0Io9;
import Vn.Eu8HaRy;
import Vn.GlDZha1l;
import Vn.PYiNAdIe;
import Vn.ZbNvtLI;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.cllibsdk.model.PoweredByBottomLogos;
import net.one97.paytm.cllibsdk.util.CllibSdkUtils;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.UvR31Td;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.GMtmhHQ;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.databinding.IMpOqqn;
import net.one97.paytm.upi.transaction.common.combinationV2.LastTxnHelper;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import net.one97.paytm.upi.transaction.deeplink.DummyDeepLinkActivity;
import net.one97.paytm.upi.transaction.deeplink.IntentAnalyticsViewModel;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ¹\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002º\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0019\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u0019\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u0019\u0010\u0018\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J!\u0010\u001c\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u0006J\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010\u0011J\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\u0006J7\u0010'\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010\u000e2\u0006\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010\u0006J9\u00103\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000eH\u0002¢\u0006\u0004\b5\u00106J!\u00109\u001a\u00020\n2\u0006\u0010\u001f\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\nH\u0002¢\u0006\u0004\b;\u0010\u0006J\u000f\u0010<\u001a\u00020\nH\u0002¢\u0006\u0004\b<\u0010\u0006J\u000f\u0010=\u001a\u00020\nH\u0002¢\u0006\u0004\b=\u0010\u0006J\u000f\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\nH\u0002¢\u0006\u0004\bA\u0010\u0006J\u000f\u0010B\u001a\u00020\nH\u0002¢\u0006\u0004\bB\u0010\u0006J\u0019\u0010D\u001a\u0004\u0018\u00010\u000e2\u0006\u0010C\u001a\u00020\u0013H\u0002¢\u0006\u0004\bD\u0010EJ+\u0010M\u001a\u00020L2\u0006\u0010G\u001a\u00020F2\b\u0010I\u001a\u0004\u0018\u00010H2\b\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bM\u0010NJ!\u0010P\u001a\u00020\n2\u0006\u0010O\u001a\u00020L2\b\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bP\u0010QJ\u0019\u0010S\u001a\u00020R2\b\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u00020\n¢\u0006\u0004\bU\u0010\u0006J\r\u0010V\u001a\u00020\n¢\u0006\u0004\bV\u0010\u0006J\u0017\u0010Y\u001a\u00020\n2\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\u0019\u0010\\\u001a\u00020\n2\b\u0010[\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\b\\\u0010]J\r\u0010^\u001a\u00020\n¢\u0006\u0004\b^\u0010\u0006J\r\u0010_\u001a\u00020\n¢\u0006\u0004\b_\u0010\u0006J\u0017\u0010a\u001a\u00020\n2\u0006\u0010`\u001a\u00020\u0007H\u0016¢\u0006\u0004\ba\u0010bJ\u0019\u0010c\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bc\u0010\u0016J\u0019\u0010d\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bd\u0010\u0016J\u0017\u0010e\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\be\u0010\u0016J\u0019\u0010f\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bf\u0010\u0016J9\u0010k\u001a\u00020\n2\u0006\u00100\u001a\u00020\u00072\u0006\u0010g\u001a\u00020\u000e2\u0006\u0010h\u001a\u00020\u00072\b\u0010i\u001a\u0004\u0018\u00010\u000e2\u0006\u0010j\u001a\u00020\u000eH\u0016¢\u0006\u0004\bk\u0010lJ\r\u0010m\u001a\u00020\n¢\u0006\u0004\bm\u0010\u0006J)\u0010q\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020o0nj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020o`p¢\u0006\u0004\bq\u0010rJ\r\u0010t\u001a\u00020s¢\u0006\u0004\bt\u0010uJ\r\u0010v\u001a\u00020\n¢\u0006\u0004\bv\u0010\u0006J\u0017\u0010x\u001a\u00020\n2\b\u0010w\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bx\u0010\u0011J\u0017\u0010y\u001a\u00020\n2\b\u0010w\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\by\u0010\u0011J\u000f\u0010z\u001a\u00020\nH\u0016¢\u0006\u0004\bz\u0010\u0006J)\u0010~\u001a\u00020\n2\u0006\u0010{\u001a\u00020s2\u0006\u0010|\u001a\u00020s2\b\u0010}\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u0006J\u0011\u0010\u0081\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0081\u0001\u0010\u0006J\u0019\u0010\u0082\u0001\u001a\u00020\n2\u0006\u0010w\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u0082\u0001\u0010\u0011J\u0019\u0010\u0083\u0001\u001a\u00020\n2\u0006\u0010w\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u0083\u0001\u0010\u0011R'\u0010\u0088\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0005\b\u0086\u0001\u00106\"\u0005\b\u0087\u0001\u0010\u0011R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R,\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R*\u0010\u009c\u0001\u001a\u00030\u0095\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0019\u0010\u009e\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0085\u0001R\u001b\u0010 \u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0085\u0001R\u001c\u0010¤\u0001\u001a\u0005\u0018\u00010¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001a\u0010¨\u0001\u001a\u00030¥\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001b\u0010«\u0001\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R*\u0010³\u0001\u001a\u00030¬\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R\u001a\u0010·\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001a\u00108\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010\u0085\u0001¨\u0006»\u0001"}, d2 = {"Lnet/one97/paytm/moneytransfer/intent/Lx1jI;", "Lsd/W7Cnq5;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/moneytransfer/intent/MY3jR$MY3jR;", "LJf/Jg4Z0Io9;", "<init>", "()V", "", "egPsQi", "()Z", "", "ii763sXT", "bnJzqfq", "bPMWP", "", "errorMessage", "nXpFZpm", "(Ljava/lang/String;)V", "nixfT0", "Lnet/one97/paytm/pluginupi/common/model/AAnYcst;", "baseUpiResponse", "kNsovV", "(Lnet/one97/paytm/pluginupi/common/model/AAnYcst;)V", "o5jRF", "hmKWj3", "respCode", "hKDYFgjB", "withDelay", "eLTtT", "(Lnet/one97/paytm/pluginupi/common/model/AAnYcst;Z)V", "y2LsG", "status", "zLvhw", "hTBFqFPh", "responseCode", "refId", "bankRRn", "txnId", "Landroid/content/Intent;", "verQq", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "customMessage", "flowName", "r3XKhbvb", "(Ljava/lang/String;Ljava/lang/String;)V", "gPR8wSDL", "txnStatus", "redirectionSuccess", "isFailure", "failureOkClicked", "failureErrorCode", "l9JoL", "(Ljava/lang/String;ZZZLjava/lang/String;)V", "oTNo2", "()Ljava/lang/String;", "Lnet/one97/paytm/upi/transaction/common/models/VVpVRy;", "errorCode", "yuVF0a", "(Lnet/one97/paytm/upi/transaction/common/models/VVpVRy;Ljava/lang/String;)V", "lJbmTkk", "eeNMl", "sxFvHXY", "LJf/AAnYcst;", "aIDER", "()LJf/AAnYcst;", "awwDYus", "eYV4OT", "response", "ujRx4Hw0", "(Lnet/one97/paytm/pluginupi/common/model/AAnYcst;)Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "showLoading", "hideLoading", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "eszJ2B0a", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "v", "onClick", "(Landroid/view/View;)V", "yCg4C59z", "b2Rm3GCi", "doShow", "uGNMI", "(Z)V", "mO2eijT", "pVONR3", "nZA6mbkU", "iQJlO", "statusCode", "isReqSent", "intErrorCode", "payMode", "e6rmnLZn", "(ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "zqnm7T", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "k5jtefQd", "()Ljava/util/HashMap;", "", "l67YuttP", "()I", "bbm3Ae8Q", "rawJson", "cHqesYC", "xdu68", "fxjjp3L", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "m9CVKvQy", "iSYsk6K", "fJF5ikJ", "njNibPNp", "Ljava/lang/String;", "getTAG", "setTAG", RkpDetection.RKP_TAG, "Lcom/airbnb/lottie/LottieAnimationView;", "vo5p9AUA", "Lcom/airbnb/lottie/LottieAnimationView;", "mProgressBar", "Landroid/net/Uri;", "gmzPK", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "uri", "", "zYD7SXW6", "J", "getBgTimeInMillis", "()J", "setBgTimeInMillis", "(J)V", "bgTimeInMillis", "xINpNt2d", TxnTagBottomSheetV3.EVENT_CATEGORY, "fdmP9GD", "mRefId", "LPj/AAnYcst;", "vskcqLTQ", "LPj/AAnYcst;", "postPaymentTrace", "Lnet/one97/paytm/moneytransfer/intent/MY3jR;", "pz7TsV", "Lnet/one97/paytm/moneytransfer/intent/MY3jR;", "upiCommonPayHelper", "dNE3s", "Landroid/content/Intent;", "intentDataFromParent", "Lnet/one97/paytm/upi/databinding/IMpOqqn;", "i2VlO", "Lnet/one97/paytm/upi/databinding/IMpOqqn;", "rVUZ0kT", "()Lnet/one97/paytm/upi/databinding/IMpOqqn;", "yx4qN1St", "(Lnet/one97/paytm/upi/databinding/IMpOqqn;)V", "binding", "Lnet/one97/paytm/upi/transaction/deeplink/IntentAnalyticsViewModel;", "zigsCJW", "Lnet/one97/paytm/upi/transaction/deeplink/IntentAnalyticsViewModel;", "analyticsViewModel", "ca3iT", "bBHqyf", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Lx1jI extends p562sd.W7Cnq5 implements View.OnClickListener, MY3jR.InterfaceC1672MY3jR, Jg4Z0Io9 {
    public static final int xnFvJEz = 8;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String errorCode;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public Intent intentDataFromParent;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String mRefId;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Uri uri;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public IMpOqqn binding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public MY3jR upiCommonPayHelper;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public LottieAnimationView mProgressBar;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Pj.AAnYcst postPaymentTrace;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public long bgTimeInMillis;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public IntentAnalyticsViewModel analyticsViewModel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String TAG = "UPIDeeplinkBottomSheetFragment";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String eventCategory = Eu8HaRy.eszJ2B0a.egsKh();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $errorCode;
        final /* synthetic */ net.one97.paytm.upi.transaction.common.models.VVpVRy $status;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, net.one97.paytm.upi.transaction.common.models.VVpVRy vVpVRy, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$errorCode = str;
            this.$status = vVpVRy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Lx1jI.this.new LNd998w(this.$errorCode, this.$status, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InstrumentData instrumentData;
            PaymentInstrumentItem selectedSenderInstrument;
            InstrumentData instrumentData2;
            PaymentInstrumentItem selectedSenderInstrument2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LastTxnHelper lastTxnHelper = LastTxnHelper.eszJ2B0a;
            Context context = Lx1jI.this.getContext();
            String type = UvR31Td.PAYMENT_TYPE_UPI.getType();
            Bundle arguments = Lx1jI.this.getArguments();
            PaymentBaseClass paymentBaseClass = arguments != null ? (PaymentBaseClass) arguments.getParcelable(PaymentBaseClass.class.getSimpleName()) : null;
            if (paymentBaseClass == null) {
                paymentBaseClass = null;
            }
            String accRefId = (paymentBaseClass == null || (instrumentData2 = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument2 = instrumentData2.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument2.getAccRefId();
            Bundle arguments2 = Lx1jI.this.getArguments();
            PaymentBaseClass paymentBaseClass2 = arguments2 != null ? (PaymentBaseClass) arguments2.getParcelable(PaymentBaseClass.class.getSimpleName()) : null;
            if (paymentBaseClass2 == null) {
                paymentBaseClass2 = null;
            }
            String accountType = (paymentBaseClass2 == null || (instrumentData = paymentBaseClass2.getInstrumentData()) == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument.getAccountType();
            PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
            String strDuEaP9h = pYiNAdIe.duEaP9h();
            Bundle arguments3 = Lx1jI.this.getArguments();
            String string = arguments3 != null ? arguments3.getString(SDKConstants.NATIVESDK_PAYEE_VPA) : null;
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String string2 = null;
            String str = string;
            String str2 = this.$errorCode;
            Bundle arguments4 = Lx1jI.this.getArguments();
            if (arguments4 != null) {
                string2 = arguments4.getString("amount");
            }
            lastTxnHelper.eLbhX59K(context, new p751yo.RFQ3AA8(type, accRefId, accountType, strDuEaP9h, "UPIID", str, strValueOf, str2, string2, this.$status.getValue(), pYiNAdIe.lbvd5O0k()));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements B7.RFQ3AA8 {
        public N1vNRFSd() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            Lx1jI.this.rVUZ0kT().kEFka3.vo5p9AUA.setImageDrawable(drawable);
            Lx1jI.this.getTAG();
            ConstraintLayout root = Lx1jI.this.rVUZ0kT().kEFka3.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ZKBAd.osx7Pl0E(root);
            Lx1jI.this.rVUZ0kT().vzUOf.vo5p9AUA.setImageDrawable(drawable);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Lx1jI.this.getTAG();
            ConstraintLayout root = Lx1jI.this.rVUZ0kT().kEFka3.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ZKBAd.eszJ2B0a(root);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Zj.RFQ3AA8 {
        public final /* synthetic */ net.one97.paytm.pluginupi.common.model.AAnYcst aXYSYCVY;

        public RFQ3AA8(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
            this.aXYSYCVY = aAnYcst;
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            Lx1jI.dtqdTx(Lx1jI.this, this.aXYSYCVY);
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            if (z10) {
                Lx1jI.this.zqnm7T();
            } else {
                Lx1jI.dtqdTx(Lx1jI.this, this.aXYSYCVY);
            }
        }
    }

    public static final void aDAs2Wj(Lx1jI lx1jI, View view) {
        lx1jI.onClick(view);
    }

    private final void bPMWP() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finishAndRemoveTask();
        }
    }

    public static final Unit bglEEIR(Lx1jI lx1jI, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
        lx1jI.nZA6mbkU(aAnYcst);
        return Unit.INSTANCE;
    }

    public static final void dtqdTx(final Lx1jI lx1jI, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
        String string;
        String string2;
        Bundle arguments = lx1jI.getArguments();
        if (arguments == null || !arguments.getBoolean("newIntentUI")) {
            ConstraintLayout easRevampFailure = lx1jI.rVUZ0kT().i2VlO;
            Intrinsics.checkNotNullExpressionValue(easRevampFailure, "easRevampFailure");
            ZKBAd.eszJ2B0a(easRevampFailure);
            lx1jI.rVUZ0kT().qfNLGfG.setText(lx1jI.getString(XR9Xco.upi_payment_failed));
            lx1jI.rVUZ0kT().qfNLGfG.setTextSize(0, lx1jI.getResources().getDimension(net.one97.paytm.moneytransfer.Gyx10a.dimen_21sp));
            lx1jI.rVUZ0kT().qfNLGfG.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(lx1jI.requireActivity(), net.one97.paytm.moneytransfer.VI3TfJlk.color_fd5c5c));
            TextView textView = lx1jI.rVUZ0kT().aunfN;
            if (aAnYcst == null || (string = aAnYcst.getMessage()) == null) {
                string = lx1jI.getString(XR9Xco.upi_some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView.setText(string);
            lx1jI.rVUZ0kT().kTQyJgB.setVisibility(8);
            lx1jI.rVUZ0kT().jjhZYMmG.setVisibility(0);
            lx1jI.rVUZ0kT().jjhZYMmG.setImageResource(net.one97.paytm.moneytransfer.NUIvmoc.upi_txn_failed);
            lx1jI.rVUZ0kT().lxTJQA.setVisibility(8);
            lx1jI.rVUZ0kT().vskcqLTQ.setVisibility(8);
            Context context = lx1jI.getContext();
            if (context != null) {
                lx1jI.rVUZ0kT().egwiL.setText(lx1jI.getString(XR9Xco.f3944ok));
                lx1jI.rVUZ0kT().egwiL.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(context, net.one97.paytm.moneytransfer.NUIvmoc.button_blue));
                lx1jI.rVUZ0kT().egwiL.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, net.one97.paytm.moneytransfer.VI3TfJlk.white));
            }
            PaytmButton retry = lx1jI.rVUZ0kT().iAc5tE;
            Intrinsics.checkNotNullExpressionValue(retry, "retry");
            ZKBAd.eszJ2B0a(retry);
            RelativeLayout errorLayout = lx1jI.rVUZ0kT().ca3iT;
            Intrinsics.checkNotNullExpressionValue(errorLayout, "errorLayout");
            ZKBAd.osx7Pl0E(errorLayout);
        } else {
            RelativeLayout errorLayout2 = lx1jI.rVUZ0kT().ca3iT;
            Intrinsics.checkNotNullExpressionValue(errorLayout2, "errorLayout");
            ZKBAd.eszJ2B0a(errorLayout2);
            ConstraintLayout easRevampFailure2 = lx1jI.rVUZ0kT().i2VlO;
            Intrinsics.checkNotNullExpressionValue(easRevampFailure2, "easRevampFailure");
            ZKBAd.osx7Pl0E(easRevampFailure2);
            lx1jI.rVUZ0kT().bBHqyf.setText(lx1jI.getString(XR9Xco.upi_payment_failed));
            TextView textView2 = lx1jI.rVUZ0kT().xnFvJEz;
            if (aAnYcst == null || (string2 = aAnYcst.getMessage()) == null) {
                string2 = lx1jI.getString(XR9Xco.upi_some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            textView2.setText(string2);
            lx1jI.rVUZ0kT().tsE7SX.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.intent.HicDZW
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Lx1jI.aDAs2Wj(this.njNibPNp, view);
                }
            });
            lx1jI.rVUZ0kT().fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.intent.JQAVH
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Lx1jI.zHXKq7(this.njNibPNp, view);
                }
            });
            LinearLayout llBottomSheetNormal = lx1jI.rVUZ0kT().ytgMq;
            Intrinsics.checkNotNullExpressionValue(llBottomSheetNormal, "llBottomSheetNormal");
            ZKBAd.eszJ2B0a(llBottomSheetNormal);
        }
        lx1jI.yuVF0a(net.one97.paytm.upi.transaction.common.models.VVpVRy.FAILURE, aAnYcst != null ? aAnYcst.getResponse() : null);
        lx1jI.zLvhw("failure");
        lx1jI.hKDYFgjB(aAnYcst != null ? aAnYcst.getResponse() : null);
        Pj.AAnYcst aAnYcst2 = lx1jI.postPaymentTrace;
        if (aAnYcst2 != null) {
            aAnYcst2.putAttribute("actionEvent", "Failure");
        }
        lx1jI.gPR8wSDL();
        lx1jI.l9JoL(PYiNAdIe.eszJ2B0a.oiPCSb(), true, true, false, aAnYcst != null ? aAnYcst.getResponse() : null);
        if (lx1jI.egPsQi()) {
            lx1jI.eLTtT(aAnYcst, false);
        }
    }

    public static final void iQdQxA(Lx1jI lx1jI, View view) {
        lx1jI.onClick(view);
    }

    public static final void jMuFaJ(Lx1jI lx1jI, View view) {
        lx1jI.onClick(view);
    }

    private final String oTNo2() {
        String string;
        Bundle arguments = getArguments();
        return (arguments == null || (string = arguments.getString(SDKConstants.NATIVESDK_PAYEE_VPA)) == null) ? "" : string;
    }

    public static final void onCreateDialog$lambda$0(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
        }
    }

    public static final void qCGxj(Lx1jI lx1jI, View view) {
        lx1jI.onClick(view);
    }

    public static final void wfoNLtWI(Lx1jI lx1jI, View view) {
        lx1jI.onClick(view);
    }

    public static final void xUx1Ru(Lx1jI lx1jI, String str, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, String str2) {
        String seqNo;
        String bankRRN;
        String response;
        lx1jI.y2LsG();
        String str3 = (aAnYcst == null || (response = aAnYcst.getResponse()) == null) ? "" : response;
        String str4 = lx1jI.mRefId;
        Intent intentVerQq = lx1jI.verQq(str, str3, str4 == null ? "" : str4, (aAnYcst == null || (bankRRN = aAnYcst.getBankRRN()) == null) ? "" : bankRRN, (aAnYcst == null || (seqNo = aAnYcst.getSeqNo()) == null) ? "" : seqNo);
        intentVerQq.putExtra("response", str2);
        FragmentActivity activity = lx1jI.getActivity();
        if (activity != null) {
            activity.setResult(-1, intentVerQq);
        }
        lx1jI.bPMWP();
    }

    public static final void zHXKq7(Lx1jI lx1jI, View view) {
        lx1jI.onClick(view);
    }

    public final Jf.AAnYcst aIDER() {
        Jf.AAnYcst aAnYcstELbhX59K = Jf.VVpVRy.eszJ2B0a.eLbhX59K();
        if (aAnYcstELbhX59K == null) {
            return Jf.VI3TfJlk.dUI84();
        }
        Jf.Gyx10a.eszJ2B0a("Intent payment reusing orchestration from amount screen.");
        return aAnYcstELbhX59K;
    }

    public final void awwDYus() {
        MY3jR mY3jR = this.upiCommonPayHelper;
        if (mY3jR == null) {
            return;
        }
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
            mY3jR = null;
        }
        if (!mY3jR.rtsRj().jAM6dcNA()) {
            Jf.Gyx10a.eszJ2B0a("Intent payment — no EAS SSE handoff; using classic flow.");
        } else {
            eYV4OT();
            sxFvHXY();
        }
    }

    public final void b2Rm3GCi() {
        MPCChatSourceTracker mPCChatSourceTrackerD3penA;
        String queryParameter;
        Bundle extras;
        if (isAdded()) {
            r3XKhbvb(String.valueOf(this.uri), "upi_deeplink_uri");
            try {
                IntentPaymentModelClass intentPaymentModelClassCNOKsX = new IntentPaymentModelClass().cNOKsX(this.uri);
                intentPaymentModelClassCNOKsX.ixFdeR(this.bgTimeInMillis);
                intentPaymentModelClassCNOKsX.zgyCN88q();
                ScanPaymentModelClass scanPaymentModelClass = new ScanPaymentModelClass();
                Uri uri = this.uri;
                Boolean bool = Boolean.TRUE;
                Boolean bool2 = Boolean.FALSE;
                ScanPaymentModelClass scanPaymentModelClassVY04b = scanPaymentModelClass.vY04b(uri, bool, bool2, 0L, 0L, bool, bool2);
                scanPaymentModelClassVY04b.ixFdeR(this.bgTimeInMillis);
                scanPaymentModelClassVY04b.zgyCN88q();
                nixfT0();
                Intent intent = this.intentDataFromParent;
                boolean z10 = false;
                if (intent != null) {
                    String strJAM6dcNA = UpiGTMLoader.pv6OM().jAM6dcNA();
                    String strRtsRj = UpiGTMLoader.pv6OM().rtsRj();
                    List listOyaOvpOs = UpiGTMLoader.pv6OM().oyaOvpOs();
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        activity.getCallingPackage();
                    }
                    FragmentActivity activity2 = getActivity();
                    if ((activity2 != null ? activity2.getCallingPackage() : null) != null) {
                        FragmentActivity activity3 = getActivity();
                        if (StringsKt.equals$default(activity3 != null ? activity3.getCallingPackage() : null, strJAM6dcNA, false, 2, null) && (extras = intent.getExtras()) != null && extras.containsKey(strRtsRj)) {
                            Bundle extras2 = intent.getExtras();
                            String strValueOf = String.valueOf(extras2 != null ? extras2.get(strRtsRj) : null);
                            if (listOyaOvpOs != null && listOyaOvpOs.size() > 0 && listOyaOvpOs.contains(strValueOf)) {
                                z10 = true;
                            }
                        }
                    }
                }
                Context context = getContext();
                if (context != null) {
                    if (z10) {
                        QChIE25g.zDWsfFRp().ivfTYNl().ceTXybVl(context, scanPaymentModelClassVY04b, UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null));
                    } else {
                        GMtmhHQ gMtmhHQIvfTYNl = QChIE25g.zDWsfFRp().ivfTYNl();
                        Uri uri2 = this.uri;
                        if (uri2 == null || (queryParameter = uri2.getQueryParameter("source")) == null || (mPCChatSourceTrackerD3penA = UpiUtilsKT.eszJ2B0a.ceTXybVl(queryParameter, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", queryParameter)))) == null) {
                            mPCChatSourceTrackerD3penA = UpiUtilsKT.d3penA(UpiUtilsKT.eszJ2B0a, null, null, null, 7, null);
                        }
                        gMtmhHQIvfTYNl.sgXstV(context, intentPaymentModelClassCNOKsX, mPCChatSourceTrackerD3penA);
                    }
                }
                hideLoading();
                y2LsG();
                FragmentActivity activity4 = getActivity();
                if (activity4 != null) {
                    activity4.finish();
                }
            } catch (Exception e10) {
                if (e10 instanceof IllegalAccessException) {
                    nXpFZpm(getString(XR9Xco.not_supported_deeplink_mandate_in_upi));
                } else {
                    ZKBAd.zDWsfFRp(e10);
                }
            }
        }
    }

    public final void bbm3Ae8Q() {
        if (this.upiCommonPayHelper == null) {
            return;
        }
        Bundle arguments = getArguments();
        MY3jR mY3jR = null;
        Jf.Gyx10a.aXYSYCVY(arguments != null ? arguments.getString("extra_key_deeplink_txn_id") : null, "SSE connection is ready for intent payment.");
        MY3jR mY3jR2 = this.upiCommonPayHelper;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
        } else {
            mY3jR = mY3jR2;
        }
        mY3jR.z3luKc(getContext());
    }

    public final void bnJzqfq() {
        InstrumentData instrumentData;
        PaymentInstrumentItem selectedSenderInstrument;
        InstrumentData instrumentData2;
        PaymentInstrumentItem selectedSenderInstrument2;
        Context context = getContext();
        if (context != null) {
            CllibSdkUtils cllibSdkUtils = CllibSdkUtils.INSTANCE;
            Bundle arguments = getArguments();
            String paymentMode = null;
            PaymentBaseClass paymentBaseClass = arguments != null ? (PaymentBaseClass) arguments.getParcelable(PaymentBaseClass.class.getSimpleName()) : null;
            if (paymentBaseClass == null) {
                paymentBaseClass = null;
            }
            String pspName = (paymentBaseClass == null || (instrumentData2 = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument2 = instrumentData2.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument2.getPspName();
            Bundle arguments2 = getArguments();
            PaymentBaseClass paymentBaseClass2 = arguments2 != null ? (PaymentBaseClass) arguments2.getParcelable(PaymentBaseClass.class.getSimpleName()) : null;
            if (paymentBaseClass2 == null) {
                paymentBaseClass2 = null;
            }
            if (paymentBaseClass2 != null && (instrumentData = paymentBaseClass2.getInstrumentData()) != null && (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) != null) {
                paymentMode = selectedSenderInstrument.getPaymentMode();
            }
            PoweredByBottomLogos poweredByBottomLogos = Intrinsics.areEqual(paymentMode, AXWzg4r.osx7Pl0E) ? PoweredByBottomLogos.UPI_RUPAY : PoweredByBottomLogos.UPI;
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            cllibSdkUtils.getCommonPoweredByLogo(context, pspName, poweredByBottomLogos, boolAkPTh9t.booleanValue(), new N1vNRFSd());
        }
    }

    public final void cHqesYC(String rawJson) {
        if (rawJson == null || StringsKt.isBlank(rawJson) || this.upiCommonPayHelper == null) {
            return;
        }
        Bundle arguments = getArguments();
        MY3jR mY3jR = null;
        Jf.Gyx10a.aXYSYCVY(arguments != null ? arguments.getString("extra_key_deeplink_txn_id") : null, "Received SSE payment summary (intent).");
        MY3jR mY3jR2 = this.upiCommonPayHelper;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
        } else {
            mY3jR = mY3jR2;
        }
        mY3jR.fk0tr(rawJson);
    }

    @Override // net.one97.paytm.moneytransfer.intent.MY3jR.InterfaceC1672MY3jR
    public void e6rmnLZn(boolean isFailure, String statusCode, boolean isReqSent, String intErrorCode, String payMode) {
        Intrinsics.checkNotNullParameter(statusCode, "statusCode");
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        if (isAdded()) {
            String strOiPCSb = isFailure ? PYiNAdIe.eszJ2B0a.oiPCSb() : PYiNAdIe.eszJ2B0a.g96J5T();
            IntentAnalyticsViewModel intentAnalyticsViewModel = this.analyticsViewModel;
            if (intentAnalyticsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
                intentAnalyticsViewModel = null;
            }
            intentAnalyticsViewModel.wsnPLH(isFailure, payMode, Eu8HaRy.eszJ2B0a.egsKh(), strOiPCSb, statusCode, isReqSent, intErrorCode);
        }
    }

    public final void eLTtT(final net.one97.paytm.pluginupi.common.model.AAnYcst baseUpiResponse, boolean withDelay) {
        String seqNo;
        String bankRRN;
        String response;
        Handler handler = new Handler();
        StringBuilder sb2 = new StringBuilder("");
        final String str = (baseUpiResponse == null || !baseUpiResponse.isSuccess()) ? "FAILURE" : "SUCCESS";
        sb2.append("txnId=" + (baseUpiResponse != null ? baseUpiResponse.getSeqNo() : null));
        if (!TextUtils.isEmpty(baseUpiResponse != null ? baseUpiResponse.getResponse() : null)) {
            sb2.append("&responseCode=" + (baseUpiResponse != null ? baseUpiResponse.getResponse() : null));
        }
        if (!TextUtils.isEmpty(baseUpiResponse != null ? baseUpiResponse.getBankRRN() : null)) {
            sb2.append("&ApprovalRefNo=" + (baseUpiResponse != null ? baseUpiResponse.getBankRRN() : null));
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append("&Status=" + str);
        }
        if (!TextUtils.isEmpty(this.mRefId)) {
            sb2.append("&txnRef=" + this.mRefId);
        }
        final String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (withDelay) {
            handler.postDelayed(new Runnable() { // from class: net.one97.paytm.moneytransfer.intent.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    Lx1jI.xUx1Ru(this.njNibPNp, str, baseUpiResponse, string);
                }
            }, p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY);
            return;
        }
        String str2 = (baseUpiResponse == null || (response = baseUpiResponse.getResponse()) == null) ? "" : response;
        String str3 = this.mRefId;
        Intent intentVerQq = verQq(str, str2, str3 == null ? "" : str3, (baseUpiResponse == null || (bankRRN = baseUpiResponse.getBankRRN()) == null) ? "" : bankRRN, (baseUpiResponse == null || (seqNo = baseUpiResponse.getSeqNo()) == null) ? "" : seqNo);
        intentVerQq.putExtra("response", string);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intentVerQq);
        }
        bPMWP();
    }

    public final void eYV4OT() {
        MY3jR mY3jR = this.upiCommonPayHelper;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
            mY3jR = null;
        }
        mY3jR.rtsRj().hOK23P5(new AAnYcst());
    }

    public final void eeNMl() {
        new AnalyticsEventBuilder("gold coin banner shown on intent PPS").action("gold_coin_banner_shown").category(Eu8HaRy.eszJ2B0a.egsKh()).screenName(GlDZha1l.eszJ2B0a.oqgjooY()).label(6, oTNo2()).logMoneyTransferEvent(getContext());
    }

    public final boolean egPsQi() {
        Uri uri = this.uri;
        if (uri == null) {
            return false;
        }
        Intrinsics.checkNotNull(uri);
        if (!Intrinsics.areEqual(uri.getScheme(), "paytmmp")) {
            return false;
        }
        Uri uri2 = this.uri;
        String queryParameter = uri2 != null ? uri2.getQueryParameter(SDKConstants.KEY_UTM_SOURCE) : null;
        return (queryParameter == null || StringsKt.isBlank(queryParameter)) ? false : true;
    }

    @Override // net.one97.paytm.moneytransfer.intent.MY3jR.InterfaceC1672MY3jR
    public void eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (isAdded()) {
            Bundle arguments = getArguments();
            if (arguments == null || !arguments.getBoolean("newIntentUI")) {
                rVUZ0kT().qLTwSRg.getRoot().setVisibility(8);
                rVUZ0kT().iKLSkMU1.setVisibility(8);
                rVUZ0kT().ca3iT.setVisibility(8);
                rVUZ0kT().lw3QOa.setVisibility(8);
                rVUZ0kT().ytgMq.setVisibility(0);
                ConstraintLayout easRevamp = rVUZ0kT().dNE3s;
                Intrinsics.checkNotNullExpressionValue(easRevamp, "easRevamp");
                ZKBAd.eszJ2B0a(easRevamp);
                ConstraintLayout easRevampFailure = rVUZ0kT().i2VlO;
                Intrinsics.checkNotNullExpressionValue(easRevampFailure, "easRevampFailure");
                ZKBAd.eszJ2B0a(easRevampFailure);
            } else {
                rVUZ0kT().qLTwSRg.getRoot().setVisibility(8);
                rVUZ0kT().iKLSkMU1.setVisibility(8);
                rVUZ0kT().ca3iT.setVisibility(8);
                rVUZ0kT().lw3QOa.setVisibility(8);
                rVUZ0kT().ytgMq.setVisibility(8);
                ConstraintLayout easRevamp2 = rVUZ0kT().dNE3s;
                Intrinsics.checkNotNullExpressionValue(easRevamp2, "easRevamp");
                ZKBAd.eszJ2B0a(easRevamp2);
                ConstraintLayout easRevampFailure2 = rVUZ0kT().i2VlO;
                Intrinsics.checkNotNullExpressionValue(easRevampFailure2, "easRevampFailure");
                ZKBAd.osx7Pl0E(easRevampFailure2);
                rVUZ0kT().tsE7SX.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.intent.LNd998w
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Lx1jI.qCGxj(this.njNibPNp, view);
                    }
                });
                rVUZ0kT().fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.intent.N1vNRFSd
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Lx1jI.jMuFaJ(this.njNibPNp, view);
                    }
                });
            }
            yCg4C59z();
        }
    }

    @Override // Jf.Jg4Z0Io9
    public void fJF5ikJ(String rawJson) {
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        xdu68(rawJson);
    }

    @Override // net.one97.paytm.moneytransfer.intent.MY3jR.InterfaceC1672MY3jR
    public void fxjjp3L() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            SvaBAkIt.aXYSYCVY.eLbhX59K().dUI84(activity, this, null, null, new NetworkCustomError(), false, true);
        }
    }

    public final void gPR8wSDL() {
        Pj.AAnYcst aAnYcst = this.postPaymentTrace;
        if (aAnYcst != null) {
            aAnYcst.stopTrace();
        }
        Pj.AAnYcst aAnYcst2 = this.postPaymentTrace;
        if (aAnYcst2 != null) {
            Pj.RFQ3AA8.eszJ2B0a.osx7Pl0E(aAnYcst2);
        }
        Bundle arguments = getArguments();
        String str = (arguments == null || !arguments.getBoolean("is_upi_lite_flow", false)) ? "UPI" : "UPI_LITE";
        Context context = getContext();
        if (context != null) {
            Pj.RFQ3AA8.eszJ2B0a.eLbhX59K(context, str, l67YuttP(), SDKConstants.PUSH_FROM_INTENT);
        }
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void hKDYFgjB(String respCode) {
        String string;
        InstrumentData instrumentData;
        PaymentInstrumentItem selectedSenderInstrument;
        Bundle arguments = getArguments();
        String bankName = null;
        PaymentBaseClass paymentBaseClass = arguments != null ? (PaymentBaseClass) arguments.getParcelable(PaymentBaseClass.class.getSimpleName()) : null;
        if (paymentBaseClass == null) {
            paymentBaseClass = null;
        }
        if (paymentBaseClass != null && (instrumentData = paymentBaseClass.getInstrumentData()) != null && (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) != null) {
            bankName = selectedSenderInstrument.getBankName();
        }
        Context contextRequireContext = requireContext();
        String str = this.eventCategory;
        String str2 = respCode == null ? "" : respCode;
        String str3 = bankName == null ? "" : bankName;
        Bundle arguments2 = getArguments();
        Qq2TyU2J.zDWsfFRp(contextRequireContext, str, "transaction_intent_failure", str2, str3, "", (arguments2 == null || (string = arguments2.getString(SDKConstants.NATIVESDK_PAYEE_VPA)) == null) ? "" : string, "", "mt_transactionstatus", CJRCommonNetworkCall.VerticalId.TPAP_UPI.value);
    }

    public final void hTBFqFPh() {
        String queryParameter;
        String queryParameter2;
        Context contextRequireContext = requireContext();
        String str = this.eventCategory;
        Uri uri = this.uri;
        String str2 = (uri == null || (queryParameter2 = uri.getQueryParameter("pa")) == null) ? "" : queryParameter2;
        Uri uri2 = this.uri;
        Qq2TyU2J.zDWsfFRp(contextRequireContext, str, "screen_open", "", "", "", str2, (uri2 == null || (queryParameter = uri2.getQueryParameter("am")) == null) ? "" : queryParameter, "/mt_post-transaction_bottom_sheet", "TPAP_UPI");
    }

    public final void hideLoading() {
        if (isAdded()) {
            rVUZ0kT().qLTwSRg.getRoot().setVisibility(8);
            rVUZ0kT().iKLSkMU1.setVisibility(8);
            rVUZ0kT().qLTwSRg.vo5p9AUA.setVisibility(8);
            net.one97.paytm.pluginupi.common.utils.SFMiYa.eLbhX59K(this.mProgressBar);
        }
    }

    public final void hmKWj3(final net.one97.paytm.pluginupi.common.model.AAnYcst baseUpiResponse) {
        O0DWnU.eszJ2B0a(this.TAG, "inside of  startSuccessAnimation() UpIdeepLinkBottomSheet Frage ");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            nZA6mbkU(baseUpiResponse);
        } else {
            O0DWnU.eszJ2B0a(this.TAG, "inside of  activity?.let{ startSuccessAnimation UpIdeepLinkBottomSheet Frage ");
            Vk.AAnYcst.eszJ2B0a.startAnimation(activity, rVUZ0kT().jjhZYMmG, "upideeplink_activity", "upi_deeplink_uri", new Function0() { // from class: net.one97.paytm.moneytransfer.intent.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Lx1jI.bglEEIR(this.njNibPNp, baseUpiResponse);
                }
            });
        }
    }

    @Override // net.one97.paytm.moneytransfer.intent.MY3jR.InterfaceC1672MY3jR
    public void iQJlO(net.one97.paytm.pluginupi.common.model.AAnYcst baseUpiResponse) {
        if (isAdded()) {
            try {
                setCancelable(false);
                uGNMI(false);
                Bundle arguments = getArguments();
                if (arguments == null || !arguments.getBoolean("newIntentUI")) {
                    rVUZ0kT().qfNLGfG.setText(getString(XR9Xco.upi_payment_pending));
                    rVUZ0kT().qfNLGfG.setTextSize(0, getResources().getDimension(net.one97.paytm.moneytransfer.Gyx10a.dimen_21sp));
                    rVUZ0kT().qfNLGfG.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireActivity(), net.one97.paytm.moneytransfer.VI3TfJlk.color_ffa400));
                    rVUZ0kT().aunfN.setText(getString(XR9Xco.upi_not_able_to_verify_details));
                    rVUZ0kT().kTQyJgB.setText(getString(XR9Xco.upi_payment_pending_tip));
                    rVUZ0kT().jjhZYMmG.setVisibility(0);
                    rVUZ0kT().jjhZYMmG.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(requireActivity(), net.one97.paytm.moneytransfer.NUIvmoc.ic_pending_copy));
                    rVUZ0kT().lxTJQA.setVisibility(8);
                    rVUZ0kT().vskcqLTQ.setVisibility(8);
                    rVUZ0kT().ca3iT.setVisibility(0);
                    PaytmButton retry = rVUZ0kT().iAc5tE;
                    Intrinsics.checkNotNullExpressionValue(retry, "retry");
                    ZKBAd.eszJ2B0a(retry);
                } else {
                    RelativeLayout errorLayout = rVUZ0kT().ca3iT;
                    Intrinsics.checkNotNullExpressionValue(errorLayout, "errorLayout");
                    ZKBAd.eszJ2B0a(errorLayout);
                    ConstraintLayout easRevampFailure = rVUZ0kT().i2VlO;
                    Intrinsics.checkNotNullExpressionValue(easRevampFailure, "easRevampFailure");
                    ZKBAd.osx7Pl0E(easRevampFailure);
                    rVUZ0kT().bBHqyf.setText(getString(XR9Xco.upi_payment_pending));
                    rVUZ0kT().bBHqyf.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireActivity(), net.one97.paytm.moneytransfer.VI3TfJlk.mt_color_ff9d00));
                    rVUZ0kT().zigsCJW.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(requireActivity(), net.one97.paytm.moneytransfer.NUIvmoc.ic_status_pending_16));
                    rVUZ0kT().xnFvJEz.setText(getString(XR9Xco.intent_pending));
                    rVUZ0kT().tsE7SX.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.intent.W7Cnq5
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            Lx1jI.wfoNLtWI(this.njNibPNp, view);
                        }
                    });
                    rVUZ0kT().fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.intent.GU39Hcg
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            Lx1jI.iQdQxA(this.njNibPNp, view);
                        }
                    });
                    LinearLayout llBottomSheetNormal = rVUZ0kT().ytgMq;
                    Intrinsics.checkNotNullExpressionValue(llBottomSheetNormal, "llBottomSheetNormal");
                    ZKBAd.eszJ2B0a(llBottomSheetNormal);
                }
                eLTtT(baseUpiResponse, true);
                zLvhw("pending");
                l9JoL(PYiNAdIe.eszJ2B0a.g96J5T(), true, false, false, null);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
    }

    @Override // Jf.Jg4Z0Io9
    public void iSYsk6K(String rawJson) {
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        cHqesYC(rawJson);
    }

    public final void ii763sXT() {
        if (!egPsQi()) {
            p331ko.MY3jR mY3jR = p331ko.MY3jR.eszJ2B0a;
            LinearLayout llBottomSheetProcessing = rVUZ0kT().lw3QOa;
            Intrinsics.checkNotNullExpressionValue(llBottomSheetProcessing, "llBottomSheetProcessing");
            mY3jR.eszJ2B0a(llBottomSheetProcessing);
            LinearLayout llBottomSheetNormal = rVUZ0kT().ytgMq;
            Intrinsics.checkNotNullExpressionValue(llBottomSheetNormal, "llBottomSheetNormal");
            ZKBAd.osx7Pl0E(llBottomSheetNormal);
            return;
        }
        LinearLayout llBottomSheetProcessing2 = rVUZ0kT().lw3QOa;
        Intrinsics.checkNotNullExpressionValue(llBottomSheetProcessing2, "llBottomSheetProcessing");
        ZKBAd.osx7Pl0E(llBottomSheetProcessing2);
        p331ko.MY3jR mY3jR2 = p331ko.MY3jR.eszJ2B0a;
        LinearLayout llBottomSheetNormal2 = rVUZ0kT().ytgMq;
        Intrinsics.checkNotNullExpressionValue(llBottomSheetNormal2, "llBottomSheetNormal");
        mY3jR2.eszJ2B0a(llBottomSheetNormal2);
        ConstraintLayout easRevamp = rVUZ0kT().dNE3s;
        Intrinsics.checkNotNullExpressionValue(easRevamp, "easRevamp");
        ZKBAd.eszJ2B0a(easRevamp);
        Group processingGroup = rVUZ0kT().rNBr2J6;
        Intrinsics.checkNotNullExpressionValue(processingGroup, "processingGroup");
        mY3jR2.aXYSYCVY(processingGroup);
    }

    public final HashMap k5jtefQd() {
        HashMap map = new HashMap();
        map.put("category", "Intent");
        map.put("screenName", AddMoneyConstants.POST_TRANSACTION_CATEGORY);
        return map;
    }

    public final void kNsovV(net.one97.paytm.pluginupi.common.model.AAnYcst baseUpiResponse) {
        String string;
        Context applicationContext;
        String name;
        ReceiverData receiverData;
        String string2;
        ReceiverData receiverData2;
        O0DWnU.eszJ2B0a(this.TAG, "inside of  renderSuccessResponse UpIdeepLinkBottomSheet Frage ");
        setCancelable(false);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || !arguments.getBoolean("newIntentUI")) {
            ConstraintLayout easRevampFailure = rVUZ0kT().i2VlO;
            Intrinsics.checkNotNullExpressionValue(easRevampFailure, "easRevampFailure");
            ZKBAd.eszJ2B0a(easRevampFailure);
            uGNMI(false);
            rVUZ0kT().qfNLGfG.setText(getString(XR9Xco.upi_paid_successfully));
            rVUZ0kT().qfNLGfG.setTextSize(0, getResources().getDimension(net.one97.paytm.moneytransfer.Gyx10a.dimen_21sp));
            rVUZ0kT().qfNLGfG.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireActivity(), net.one97.paytm.moneytransfer.VI3TfJlk.upi_pin_green));
            rVUZ0kT().aunfN.setTypeface(Typeface.DEFAULT_BOLD);
            TextView textView = rVUZ0kT().aunfN;
            int i10 = XR9Xco.upi_for_your_order;
            Bundle arguments2 = getArguments();
            if (arguments2 != null && (string = arguments2.getString("amount")) != null) {
                str = string;
            }
            textView.setText(getString(i10, net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(str)));
            rVUZ0kT().kTQyJgB.setVisibility(8);
            rVUZ0kT().egwiL.setVisibility(8);
            rVUZ0kT().jjhZYMmG.setVisibility(0);
            PaytmButton retry = rVUZ0kT().iAc5tE;
            Intrinsics.checkNotNullExpressionValue(retry, "retry");
            ZKBAd.eszJ2B0a(retry);
            rVUZ0kT().lxTJQA.setVisibility(8);
            rVUZ0kT().vskcqLTQ.setVisibility(8);
            rVUZ0kT().ca3iT.setVisibility(0);
        } else {
            Bundle arguments3 = getArguments();
            PaymentBaseClass paymentBaseClass = arguments3 != null ? (PaymentBaseClass) arguments3.getParcelable(PaymentBaseClass.class.getSimpleName()) : null;
            if (paymentBaseClass == null) {
                paymentBaseClass = null;
            }
            TextView tip = rVUZ0kT().kTQyJgB;
            Intrinsics.checkNotNullExpressionValue(tip, "tip");
            ZKBAd.eszJ2B0a(tip);
            PaytmButton ok2 = rVUZ0kT().egwiL;
            Intrinsics.checkNotNullExpressionValue(ok2, "ok");
            ZKBAd.eszJ2B0a(ok2);
            ImageView statusImage = rVUZ0kT().jjhZYMmG;
            Intrinsics.checkNotNullExpressionValue(statusImage, "statusImage");
            ZKBAd.eszJ2B0a(statusImage);
            PaytmButton retry2 = rVUZ0kT().iAc5tE;
            Intrinsics.checkNotNullExpressionValue(retry2, "retry");
            ZKBAd.eszJ2B0a(retry2);
            RelativeLayout networkErrorLayout = rVUZ0kT().lxTJQA;
            Intrinsics.checkNotNullExpressionValue(networkErrorLayout, "networkErrorLayout");
            ZKBAd.eszJ2B0a(networkErrorLayout);
            ImageView crossIcon = rVUZ0kT().vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(crossIcon, "crossIcon");
            ZKBAd.eszJ2B0a(crossIcon);
            RelativeLayout errorLayout = rVUZ0kT().ca3iT;
            Intrinsics.checkNotNullExpressionValue(errorLayout, "errorLayout");
            ZKBAd.eszJ2B0a(errorLayout);
            ConstraintLayout easRevamp = rVUZ0kT().dNE3s;
            Intrinsics.checkNotNullExpressionValue(easRevamp, "easRevamp");
            ZKBAd.osx7Pl0E(easRevamp);
            TextView textView2 = rVUZ0kT().hPPIn;
            int i11 = XR9Xco.mt_paid_to_intent;
            if (paymentBaseClass == null || (receiverData2 = paymentBaseClass.getReceiverData()) == null || (name = receiverData2.getUserVerifiedName()) == null) {
                name = (paymentBaseClass == null || (receiverData = paymentBaseClass.getReceiverData()) == null) ? null : receiverData.getName();
            }
            textView2.setText(getString(i11, name));
            TextView textView3 = rVUZ0kT().gmzPK;
            int i12 = XR9Xco.mt_rs;
            Bundle arguments4 = getArguments();
            if (arguments4 != null && (string2 = arguments4.getString("amount")) != null) {
                str = string2;
            }
            textView3.setText(getString(i12, net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(str)));
            Group successGroup = rVUZ0kT().xDFeab8G;
            Intrinsics.checkNotNullExpressionValue(successGroup, "successGroup");
            ZKBAd.osx7Pl0E(successGroup);
            ConstraintLayout easRevampFailure2 = rVUZ0kT().i2VlO;
            Intrinsics.checkNotNullExpressionValue(easRevampFailure2, "easRevampFailure");
            ZKBAd.eszJ2B0a(easRevampFailure2);
            p331ko.MY3jR mY3jR = p331ko.MY3jR.eszJ2B0a;
            Group processingGroup = rVUZ0kT().rNBr2J6;
            Intrinsics.checkNotNullExpressionValue(processingGroup, "processingGroup");
            mY3jR.aXYSYCVY(processingGroup);
            lJbmTkk();
        }
        Context context = getContext();
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            UpiUtilsKT.eszJ2B0a.sgCXktTD(applicationContext, UpiGTMLoader.pv6OM().p5ixf7A());
        }
        yuVF0a(net.one97.paytm.upi.transaction.common.models.VVpVRy.SUCCESS, null);
        zLvhw("success");
        o5jRF();
        Pj.AAnYcst aAnYcst = this.postPaymentTrace;
        if (aAnYcst != null) {
            aAnYcst.putAttribute("actionEvent", "Success");
        }
        gPR8wSDL();
        l9JoL(PYiNAdIe.eszJ2B0a.tgls5xml(), true, false, false, null);
    }

    public final int l67YuttP() {
        MY3jR mY3jR = this.upiCommonPayHelper;
        if (mY3jR == null) {
            return 0;
        }
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
            mY3jR = null;
        }
        return mY3jR.m7KrVcu();
    }

    public final void l9JoL(String txnStatus, boolean redirectionSuccess, boolean isFailure, boolean failureOkClicked, String failureErrorCode) {
        InstrumentData instrumentData;
        PaymentInstrumentItem selectedSenderInstrument;
        AnalyticsEventBuilder analyticsEventBuilderLabel = new AnalyticsEventBuilder("payment processing bottomsheet opens").action(ZbNvtLI.eszJ2B0a.dXn2Y()).category(Eu8HaRy.eszJ2B0a.egsKh()).screenName(GlDZha1l.eszJ2B0a.oqgjooY()).label(1, txnStatus);
        Bundle arguments = getArguments();
        String pspName = null;
        PaymentBaseClass paymentBaseClass = arguments != null ? (PaymentBaseClass) arguments.getParcelable(PaymentBaseClass.class.getSimpleName()) : null;
        if (paymentBaseClass == null) {
            paymentBaseClass = null;
        }
        if (paymentBaseClass != null && (instrumentData = paymentBaseClass.getInstrumentData()) != null && (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) != null) {
            pspName = selectedSenderInstrument.getPspName();
        }
        AnalyticsEventBuilder analyticsEventBuilderValue = analyticsEventBuilderLabel.label(2, pspName).label(6, oTNo2()).value(String.valueOf(this.bgTimeInMillis));
        if (isFailure) {
            PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
            analyticsEventBuilderValue.label(3, failureOkClicked ? pYiNAdIe.emzViPK() : pYiNAdIe.xz0VdT());
            analyticsEventBuilderValue.label(4, failureErrorCode);
        }
        analyticsEventBuilderValue.logMoneyTransferEvent(getContext());
    }

    public final void lJbmTkk() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        try {
            if (UpiGTMLoader.pv6OM().ioVdxLDA(context)) {
                net.one97.paytm.pluginupi.common.utils.filedownload.JQAVH jqavh = net.one97.paytm.pluginupi.common.utils.filedownload.JQAVH.eszJ2B0a;
                String strRCZ0V = UpiGTMLoader.pv6OM().rCZ0V();
                Intrinsics.checkNotNullExpressionValue(strRCZ0V, "getGoldCoinBannerUrl(...)");
                String strDUI84 = jqavh.dUI84(context, strRCZ0V);
                if (StringsKt.isBlank(strDUI84)) {
                    return;
                }
                rVUZ0kT().cOkM2.setAnimationFromJson(strDUI84, "dynamic_animation");
                rVUZ0kT().cOkM2.playAnimation();
                LottieAnimationView goldCoinBanner = rVUZ0kT().cOkM2;
                Intrinsics.checkNotNullExpressionValue(goldCoinBanner, "goldCoinBanner");
                ZKBAd.osx7Pl0E(goldCoinBanner);
                eeNMl();
            }
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            e10.getMessage();
        }
    }

    @Override // Jf.Jg4Z0Io9
    public void m9CVKvQy() {
        bbm3Ae8Q();
    }

    @Override // net.one97.paytm.moneytransfer.intent.MY3jR.InterfaceC1672MY3jR
    public void mO2eijT(net.one97.paytm.pluginupi.common.model.AAnYcst baseUpiResponse) {
        O0DWnU.eszJ2B0a(this.TAG, "inside of  UpiDeepLinkBottomSheetFragmnet onViewCreated ");
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue() || !isResumed()) {
                return;
            }
            if (egPsQi()) {
                eLTtT(baseUpiResponse, false);
                return;
            }
            kNsovV(baseUpiResponse);
            if (!UpiGTMLoader.pv6OM().nTsRtF9().booleanValue()) {
                nZA6mbkU(baseUpiResponse);
                return;
            }
            O0DWnU.eszJ2B0a(this.TAG, "inside of  UpiDeepLinkBottomSheetFragmnet onViewCreated GTM value showFullScreenSuccessAnimation = true");
            rVUZ0kT().jjhZYMmG.setVisibility(4);
            hmKWj3(baseUpiResponse);
        }
    }

    public final void nXpFZpm(String errorMessage) {
        if (!isAdded() || errorMessage == null || StringsKt.isBlank(errorMessage)) {
            bPMWP();
            return;
        }
        rVUZ0kT().vskcqLTQ.setVisibility(0);
        rVUZ0kT().lxTJQA.setVisibility(0);
        rVUZ0kT().qLTwSRg.getRoot().setVisibility(8);
        rVUZ0kT().jac3rpKK.setVisibility(8);
        rVUZ0kT().unpHX.setText(errorMessage);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            rVUZ0kT().unpHX.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(activity, net.one97.paytm.moneytransfer.VI3TfJlk.color_fd5c5c));
        }
        ImageView imageView = rVUZ0kT().c7YX1WU9;
        Context context = getContext();
        imageView.setImageDrawable(context != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context, net.one97.paytm.moneytransfer.NUIvmoc.upi_something_wrong) : null);
    }

    public final void nZA6mbkU(net.one97.paytm.pluginupi.common.model.AAnYcst baseUpiResponse) {
        ImageView statusImage = rVUZ0kT().jjhZYMmG;
        Intrinsics.checkNotNullExpressionValue(statusImage, "statusImage");
        ZKBAd.osx7Pl0E(statusImage);
        eLTtT(baseUpiResponse, true);
    }

    public final void nixfT0() {
        Intent intent = new Intent(getContext(), (Class<?>) DummyDeepLinkActivity.class);
        intent.setFlags(268468224);
        startActivity(intent);
    }

    public final void o5jRF() {
        String string;
        Context contextRequireContext = requireContext();
        String str = this.eventCategory;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(SDKConstants.NATIVESDK_PAYEE_VPA)) == null) {
            string = "";
        }
        Qq2TyU2J.zDWsfFRp(contextRequireContext, str, "transaction_intent_success", "", "", "", string, "", "mt_transactionstatus", CJRCommonNetworkCall.VerticalId.TPAP_UPI.value);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle arguments;
        Jf.AAnYcst aAnYcstAIDER;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 3 && resultCode == -1 && (arguments = getArguments()) != null) {
            MY3jR mY3jR = this.upiCommonPayHelper;
            MY3jR mY3jR2 = null;
            if (mY3jR != null) {
                if (mY3jR == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
                    mY3jR = null;
                }
                aAnYcstAIDER = mY3jR.rtsRj();
            } else {
                aAnYcstAIDER = aIDER();
            }
            if (arguments.getBoolean("is_upi_lite_flow", false)) {
                this.upiCommonPayHelper = new MY3jR(arguments, this, aAnYcstAIDER);
                awwDYus();
                aAnYcstAIDER.sVizei();
                MY3jR mY3jR3 = this.upiCommonPayHelper;
                if (mY3jR3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
                } else {
                    mY3jR2 = mY3jR3;
                }
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                mY3jR2.q1ORKN(fragmentActivityRequireActivity, "LiteIntent");
                return;
            }
            this.upiCommonPayHelper = new MY3jR(arguments, this, aAnYcstAIDER);
            awwDYus();
            aAnYcstAIDER.sVizei();
            MY3jR mY3jR4 = this.upiCommonPayHelper;
            if (mY3jR4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
            } else {
                mY3jR2 = mY3jR4;
            }
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            mY3jR2.qLLw0g(fragmentActivityRequireActivity2, "Intent");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        InstrumentData instrumentData;
        PaymentInstrumentItem selectedSenderInstrument;
        InstrumentData instrumentData2;
        PaymentInstrumentItem selectedSenderInstrument2;
        if (!Intrinsics.areEqual(v10, rVUZ0kT().egwiL) && !Intrinsics.areEqual(v10, rVUZ0kT().tsE7SX)) {
            if (Intrinsics.areEqual(v10, rVUZ0kT().vskcqLTQ) || Intrinsics.areEqual(v10, rVUZ0kT().fdmP9GD)) {
                bPMWP();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(rVUZ0kT().egwiL.getText(), getString(XR9Xco.mt_back_to_merchant))) {
            IntentAnalyticsViewModel intentAnalyticsViewModel = this.analyticsViewModel;
            if (intentAnalyticsViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
                intentAnalyticsViewModel = null;
            }
            String str = this.errorCode;
            String strOTNo2 = oTNo2();
            Bundle arguments = getArguments();
            PaymentBaseClass paymentBaseClass = arguments != null ? (PaymentBaseClass) arguments.getParcelable(PaymentBaseClass.class.getSimpleName()) : null;
            if (paymentBaseClass == null) {
                paymentBaseClass = null;
            }
            intentAnalyticsViewModel.hdY4U1I(str, strOTNo2, (paymentBaseClass == null || (instrumentData2 = paymentBaseClass.getInstrumentData()) == null || (selectedSenderInstrument2 = instrumentData2.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument2.getPspName());
        } else {
            IntentAnalyticsViewModel intentAnalyticsViewModel2 = this.analyticsViewModel;
            if (intentAnalyticsViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
                intentAnalyticsViewModel2 = null;
            }
            Bundle arguments2 = getArguments();
            PaymentBaseClass paymentBaseClass2 = arguments2 != null ? (PaymentBaseClass) arguments2.getParcelable(PaymentBaseClass.class.getSimpleName()) : null;
            if (paymentBaseClass2 == null) {
                paymentBaseClass2 = null;
            }
            intentAnalyticsViewModel2.q621agW((paymentBaseClass2 == null || (instrumentData = paymentBaseClass2.getInstrumentData()) == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument.getPspName());
        }
        eLTtT(null, false);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("newIntentUI")) {
            Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
            Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
            return dialogOnCreateDialog;
        }
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.moneytransfer.intent.AAnYcst
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Lx1jI.onCreateDialog$lambda$0(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        yx4qN1St(IMpOqqn.eLbhX59K(getLayoutInflater()));
        this.mProgressBar = rVUZ0kT().qLTwSRg.vo5p9AUA;
        PaytmButton ok2 = rVUZ0kT().egwiL;
        Intrinsics.checkNotNullExpressionValue(ok2, "ok");
        ok2.setOnClickListener(this);
        ImageView crossIcon = rVUZ0kT().vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(crossIcon, "crossIcon");
        crossIcon.setOnClickListener(this);
        FrameLayout root = rVUZ0kT().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        MY3jR mY3jR = this.upiCommonPayHelper;
        if (mY3jR != null) {
            if (mY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
                mY3jR = null;
            }
            mY3jR.eszJ2B0a("intent_destroyed");
            MY3jR mY3jR2 = this.upiCommonPayHelper;
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
                mY3jR2 = null;
            }
            mY3jR2.rtsRj().hOK23P5(null);
        }
        Jf.VI3TfJlk.qLLw0g(this);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.analyticsViewModel = (IntentAnalyticsViewModel) new KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(IntentAnalyticsViewModel.class);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("doPayment")) {
            showLoading();
            b2Rm3GCi();
        } else {
            Bundle arguments2 = getArguments();
            IntentAnalyticsViewModel intentAnalyticsViewModel = null;
            this.uri = arguments2 != null ? (Uri) arguments2.getParcelable("uri") : null;
            Bundle arguments3 = getArguments();
            String string = arguments3 != null ? arguments3.getString(SDKConstants.KEY_UTM_SOURCE) : null;
            if (string != null && string.length() != 0) {
                Bundle arguments4 = getArguments();
                String string2 = arguments4 != null ? arguments4.getString(SDKConstants.KEY_UTM_SOURCE) : null;
                this.eventCategory = string2 + "_" + Eu8HaRy.eszJ2B0a.egsKh();
            }
            IntentAnalyticsViewModel intentAnalyticsViewModel2 = this.analyticsViewModel;
            if (intentAnalyticsViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("analyticsViewModel");
            } else {
                intentAnalyticsViewModel = intentAnalyticsViewModel2;
            }
            intentAnalyticsViewModel.setCategory(this.eventCategory);
            ii763sXT();
            hTBFqFPh();
            zqnm7T();
        }
        bnJzqfq();
    }

    @Override // net.one97.paytm.moneytransfer.intent.MY3jR.InterfaceC1672MY3jR
    public void pVONR3(net.one97.paytm.pluginupi.common.model.AAnYcst baseUpiResponse) {
        String response;
        String pspName;
        InstrumentData instrumentData;
        PaymentInstrumentItem selectedSenderInstrument;
        if (isAdded()) {
            if (baseUpiResponse != null) {
                try {
                    response = baseUpiResponse.getResponse();
                } catch (Exception e10) {
                    Context context = getContext();
                    if (context != null) {
                        net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(SvaBAkIt.aXYSYCVY.eLbhX59K(), context, "Could not render failure screen for no internet due to following error - " + e10.getMessage(), SDKConstants.GA_ENTER_AMOUNT_SCREEN, "INTENT", null, 16, null);
                    }
                    ZKBAd.zDWsfFRp(e10);
                    return;
                }
            } else {
                response = null;
            }
            this.errorCode = response;
            setCancelable(false);
            uGNMI(false);
            if (!Intrinsics.areEqual(this.errorCode, "1006")) {
                dtqdTx(this, baseUpiResponse);
                return;
            }
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
            PaytmActivity paytmActivity = (PaytmActivity) activity;
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(baseUpiResponse);
            Bundle arguments = getArguments();
            PaymentBaseClass paymentBaseClass = arguments != null ? (PaymentBaseClass) arguments.getParcelable(PaymentBaseClass.class.getSimpleName()) : null;
            PaymentBaseClass paymentBaseClass2 = paymentBaseClass != null ? paymentBaseClass : null;
            if (paymentBaseClass2 == null || (instrumentData = paymentBaseClass2.getInstrumentData()) == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null || (pspName = selectedSenderInstrument.getPspName()) == null) {
                pspName = "";
            }
            Zj.LNd998w.zDWsfFRp(paytmActivity, rfq3aa8, true, true, "DebitApi", "UpiDeeplinkBottomSheet", "", "", pspName, null, null, 1536, null);
        }
    }

    public final void r3XKhbvb(String customMessage, String flowName) {
        Context context;
        if (customMessage == null || StringsKt.isBlank(customMessage) || (context = getContext()) == null) {
            return;
        }
        QChIE25g.zDWsfFRp().ivfTYNl().sMxPLer(context, customMessage, "upideeplink_activity", flowName);
    }

    public final IMpOqqn rVUZ0kT() {
        IMpOqqn iMpOqqn = this.binding;
        if (iMpOqqn != null) {
            return iMpOqqn;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void showLoading() {
        net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(this.mProgressBar);
    }

    public final void sxFvHXY() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("extra_key_deeplink_txn_id") : null;
        Jf.Gyx10a.aXYSYCVY(string, "Intent payment sheet listening to SSE.");
        Jf.VI3TfJlk.eszJ2B0a(string, this);
    }

    @Override // net.one97.paytm.moneytransfer.intent.MY3jR.InterfaceC1672MY3jR
    public void uGNMI(boolean doShow) {
        if (isAdded()) {
            Bundle arguments = getArguments();
            if (arguments == null || !arguments.getBoolean("newIntentUI")) {
                if (!doShow) {
                    net.one97.paytm.pluginupi.common.utils.SFMiYa.eLbhX59K(this.mProgressBar);
                    rVUZ0kT().qLTwSRg.getRoot().setVisibility(8);
                    rVUZ0kT().iKLSkMU1.setVisibility(8);
                    rVUZ0kT().qLTwSRg.vo5p9AUA.setVisibility(8);
                    return;
                }
                setCancelable(false);
                rVUZ0kT().qLTwSRg.getRoot().setVisibility(0);
                rVUZ0kT().iKLSkMU1.setVisibility(0);
                rVUZ0kT().qLTwSRg.vo5p9AUA.setVisibility(0);
                net.one97.paytm.pluginupi.common.utils.SFMiYa.aXYSYCVY(this.mProgressBar);
                rVUZ0kT().iKLSkMU1.setText(getString(XR9Xco.upi_intent_merchant_polling_msg));
                return;
            }
            if (egPsQi()) {
                return;
            }
            if (!doShow) {
                p331ko.MY3jR mY3jR = p331ko.MY3jR.eszJ2B0a;
                LottieAnimationView progress = rVUZ0kT().mmRtg;
                Intrinsics.checkNotNullExpressionValue(progress, "progress");
                mY3jR.eszJ2B0a(progress);
                ConstraintLayout easRevamp = rVUZ0kT().dNE3s;
                Intrinsics.checkNotNullExpressionValue(easRevamp, "easRevamp");
                ZKBAd.eszJ2B0a(easRevamp);
                Group processingGroup = rVUZ0kT().rNBr2J6;
                Intrinsics.checkNotNullExpressionValue(processingGroup, "processingGroup");
                mY3jR.aXYSYCVY(processingGroup);
                View view = rVUZ0kT().dUMDR3;
                Intrinsics.checkNotNullExpressionValue(view, "view");
                ZKBAd.osx7Pl0E(view);
                View view2 = rVUZ0kT().utI2b6;
                Intrinsics.checkNotNullExpressionValue(view2, "view2");
                ZKBAd.osx7Pl0E(view2);
                LinearLayout llBottomSheetNormal = rVUZ0kT().ytgMq;
                Intrinsics.checkNotNullExpressionValue(llBottomSheetNormal, "llBottomSheetNormal");
                ZKBAd.osx7Pl0E(llBottomSheetNormal);
                rVUZ0kT().qLTwSRg.getRoot().setVisibility(8);
                rVUZ0kT().iKLSkMU1.setVisibility(8);
                return;
            }
            setCancelable(false);
            ConstraintLayout easRevamp2 = rVUZ0kT().dNE3s;
            Intrinsics.checkNotNullExpressionValue(easRevamp2, "easRevamp");
            ZKBAd.osx7Pl0E(easRevamp2);
            Group processingGroup2 = rVUZ0kT().rNBr2J6;
            Intrinsics.checkNotNullExpressionValue(processingGroup2, "processingGroup");
            ZKBAd.osx7Pl0E(processingGroup2);
            LinearLayout llBottomSheetNormal2 = rVUZ0kT().ytgMq;
            Intrinsics.checkNotNullExpressionValue(llBottomSheetNormal2, "llBottomSheetNormal");
            ZKBAd.eszJ2B0a(llBottomSheetNormal2);
            TextView tvProcessingTitle = rVUZ0kT().pl7gz;
            Intrinsics.checkNotNullExpressionValue(tvProcessingTitle, "tvProcessingTitle");
            ZKBAd.eszJ2B0a(tvProcessingTitle);
            View view3 = rVUZ0kT().dUMDR3;
            Intrinsics.checkNotNullExpressionValue(view3, "view");
            ZKBAd.eszJ2B0a(view3);
            View view4 = rVUZ0kT().utI2b6;
            Intrinsics.checkNotNullExpressionValue(view4, "view2");
            ZKBAd.eszJ2B0a(view4);
            LottieAnimationView progress2 = rVUZ0kT().mmRtg;
            Intrinsics.checkNotNullExpressionValue(progress2, "progress");
            ZKBAd.osx7Pl0E(progress2);
        }
    }

    public final String ujRx4Hw0(net.one97.paytm.pluginupi.common.model.AAnYcst response) {
        String apiStatus;
        String status;
        Object mobileAppData = response.getMobileAppData();
        CWlPQz9u cWlPQz9u = mobileAppData instanceof CWlPQz9u ? (CWlPQz9u) mobileAppData : null;
        CWlPQz9u.MY3jR details = cWlPQz9u != null ? cWlPQz9u.getDetails() : null;
        if (details != null && (status = details.getStatus()) != null) {
            if (StringsKt.isBlank(status)) {
                status = null;
            }
            if (status != null) {
                return status;
            }
        }
        if (details == null || (apiStatus = details.getApiStatus()) == null || StringsKt.isBlank(apiStatus)) {
            return null;
        }
        return apiStatus;
    }

    public final Intent verQq(String status, String responseCode, String refId, String bankRRn, String txnId) {
        Intent intent = new Intent();
        intent.putExtra("Status", status);
        intent.putExtra("responseCode", responseCode);
        intent.putExtra("txnRef", refId);
        intent.putExtra("ApprovalRefNo", bankRRn);
        intent.putExtra("txnId", txnId);
        return intent;
    }

    public final void xdu68(String rawJson) {
        if (rawJson == null || StringsKt.isBlank(rawJson) || this.upiCommonPayHelper == null) {
            return;
        }
        Bundle arguments = getArguments();
        MY3jR mY3jR = null;
        Jf.Gyx10a.aXYSYCVY(arguments != null ? arguments.getString("extra_key_deeplink_txn_id") : null, "Received SSE full payment screen (intent).");
        MY3jR mY3jR2 = this.upiCommonPayHelper;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
        } else {
            mY3jR = mY3jR2;
        }
        mY3jR.gA0EO(rawJson);
    }

    public final void y2LsG() {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                return;
            }
            dismissAllowingStateLoss();
        }
    }

    public final void yCg4C59z() {
        if (isAdded()) {
            TextView textView = rVUZ0kT().jac3rpKK;
            int i10 = XR9Xco.something_went_wrong;
            textView.setText(getString(i10));
            TextView textView2 = rVUZ0kT().unpHX;
            int i11 = XR9Xco.server_down_error_message;
            textView2.setText(getString(i11));
            ImageView imageView = rVUZ0kT().c7YX1WU9;
            Context context = getContext();
            imageView.setImageDrawable(context != null ? fc6oya3h.RFQ3AA8.osx7Pl0E(context, net.one97.paytm.moneytransfer.NUIvmoc.upi_something_wrong) : null);
            rVUZ0kT().vskcqLTQ.setVisibility(0);
            rVUZ0kT().lxTJQA.setVisibility(0);
            rVUZ0kT().bBHqyf.setText(getString(i10));
            rVUZ0kT().xnFvJEz.setText(getString(i11));
        }
    }

    public final void yuVF0a(net.one97.paytm.upi.transaction.common.models.VVpVRy status, String errorCode) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), Q5YIo.aXYSYCVY(), null, new LNd998w(errorCode, status, null), 2, null);
    }

    public final void yx4qN1St(IMpOqqn iMpOqqn) {
        Intrinsics.checkNotNullParameter(iMpOqqn, "<set-?>");
        this.binding = iMpOqqn;
    }

    public final void zLvhw(String status) {
        String queryParameter;
        String queryParameter2;
        Context contextRequireContext = requireContext();
        String str = this.eventCategory;
        Uri uri = this.uri;
        String str2 = (uri == null || (queryParameter2 = uri.getQueryParameter("pa")) == null) ? "" : queryParameter2;
        Uri uri2 = this.uri;
        Qq2TyU2J.zDWsfFRp(contextRequireContext, str, "screen_open", status, "", "", str2, (uri2 == null || (queryParameter = uri2.getQueryParameter("am")) == null) ? "" : queryParameter, "/mt_post-transaction_bottom_sheet", "TPAP_UPI");
    }

    public final void zqnm7T() {
        MY3jR mY3jR = null;
        if (getArguments() == null) {
            y2LsG();
            eLTtT(null, false);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mRefId = arguments.getString("extra_key_ref_id");
            if (getContext() != null) {
                Pj.AAnYcst aAnYcst = new Pj.AAnYcst(k5jtefQd(), "intentpps");
                this.postPaymentTrace = aAnYcst;
                aAnYcst.startTrace();
            }
            if (arguments.getBoolean("is_upi_lite_flow", false)) {
                this.upiCommonPayHelper = new MY3jR(arguments, this, aIDER());
                awwDYus();
                MY3jR mY3jR2 = this.upiCommonPayHelper;
                if (mY3jR2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
                } else {
                    mY3jR = mY3jR2;
                }
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                mY3jR.q1ORKN(fragmentActivityRequireActivity, "LiteIntent");
                return;
            }
            this.upiCommonPayHelper = new MY3jR(arguments, this, aIDER());
            awwDYus();
            MY3jR mY3jR3 = this.upiCommonPayHelper;
            if (mY3jR3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
            } else {
                mY3jR = mY3jR3;
            }
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            mY3jR.qLLw0g(fragmentActivityRequireActivity2, "Intent");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Jf.SFMiYa {
        public AAnYcst() {
        }

        public static final void bsO5Vo(Lx1jI lx1jI, String str, String str2) {
            if (lx1jI.isAdded()) {
                Jf.Gyx10a.aXYSYCVY(str, "Orchestration stopped polling for intent (" + str2 + ").");
                MY3jR mY3jR = lx1jI.upiCommonPayHelper;
                if (mY3jR == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
                    mY3jR = null;
                }
                mY3jR.jdF33N();
            }
        }

        public static final void jAM6dcNA(Lx1jI lx1jI, String str, String str2) {
            if (lx1jI.isAdded()) {
                Jf.Gyx10a.aXYSYCVY(str, "Starting status checks for intent payment (" + str2 + ").");
                MY3jR mY3jR = lx1jI.upiCommonPayHelper;
                if (mY3jR == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
                    mY3jR = null;
                }
                Context contextRequireContext = lx1jI.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                mY3jR.wtGiK9b(contextRequireContext);
            }
        }

        public static final void n84TFkA9(Lx1jI lx1jI, Af.MY3jR mY3jR, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, boolean z10) {
            if (lx1jI.isAdded()) {
                Bundle arguments = lx1jI.getArguments();
                MY3jR mY3jR2 = null;
                String string = arguments != null ? arguments.getString("extra_key_deeplink_txn_id") : null;
                Jf.Gyx10a.aXYSYCVY(string, "SSE summary ready for intent — applying if SUCCESS not shown yet.");
                Jf.Gyx10a.dUI84(string, mY3jR.name(), "SUMMARY_SUCCESS", lx1jI.ujRx4Hw0(aAnYcst), aAnYcst.getResponse(), Boolean.valueOf(z10), "deliverOrchestratedUiUpdate");
                MY3jR mY3jR3 = lx1jI.upiCommonPayHelper;
                if (mY3jR3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
                } else {
                    mY3jR2 = mY3jR3;
                }
                Context contextRequireContext = lx1jI.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                mY3jR2.uTIfLNK0(contextRequireContext, aAnYcst);
            }
        }

        public static final void oyaOvpOs(Lx1jI lx1jI, Af.MY3jR mY3jR, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
            if (lx1jI.isAdded()) {
                Bundle arguments = lx1jI.getArguments();
                MY3jR mY3jR2 = null;
                Jf.Gyx10a.oZ7qYn(arguments != null ? arguments.getString("extra_key_deeplink_txn_id") : null, mY3jR.name(), "FULL_PENDING", lx1jI.ujRx4Hw0(aAnYcst), aAnYcst.getResponse(), null, "deliverOrchestratedUiUpdate", 32, null);
                MY3jR mY3jR3 = lx1jI.upiCommonPayHelper;
                if (mY3jR3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
                } else {
                    mY3jR2 = mY3jR3;
                }
                Context contextRequireContext = lx1jI.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                mY3jR2.uTIfLNK0(contextRequireContext, aAnYcst);
            }
        }

        public static final void rJCQt16(Lx1jI lx1jI, int i10) {
            if (lx1jI.isAdded()) {
                Bundle arguments = lx1jI.getArguments();
                Jf.Gyx10a.aXYSYCVY(arguments != null ? arguments.getString("extra_key_deeplink_txn_id") : null, "SSE subscribe auth failure (HTTP " + i10 + ") — session timeout UX.");
                lx1jI.fxjjp3L();
            }
        }

        public static final void rtsRj(Lx1jI lx1jI, String str, String str2) {
            if (lx1jI.isAdded()) {
                MY3jR mY3jR = lx1jI.upiCommonPayHelper;
                if (mY3jR == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
                    mY3jR = null;
                }
                Context contextRequireContext = lx1jI.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                mY3jR.uYRSwDm(contextRequireContext, str, str2);
            }
        }

        public static final void sMxPLer(Lx1jI lx1jI, Af.MY3jR mY3jR, net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
            if (lx1jI.isAdded()) {
                Bundle arguments = lx1jI.getArguments();
                MY3jR mY3jR2 = null;
                String string = arguments != null ? arguments.getString("extra_key_deeplink_txn_id") : null;
                Jf.Gyx10a.aXYSYCVY(string, "Orchestration terminal payload for intent (summary/full/check_status).");
                Jf.Gyx10a.oZ7qYn(string, mY3jR.name(), "TERMINAL_FINAL", lx1jI.ujRx4Hw0(aAnYcst), aAnYcst.getResponse(), null, "deliverOrchestratedUiUpdate", 32, null);
                MY3jR mY3jR3 = lx1jI.upiCommonPayHelper;
                if (mY3jR3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
                    mY3jR3 = null;
                }
                mY3jR3.jdF33N();
                MY3jR mY3jR4 = lx1jI.upiCommonPayHelper;
                if (mY3jR4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upiCommonPayHelper");
                } else {
                    mY3jR2 = mY3jR4;
                }
                Context contextRequireContext = lx1jI.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                mY3jR2.uTIfLNK0(contextRequireContext, aAnYcst);
            }
        }

        @Override // Jf.SFMiYa
        public void aXYSYCVY(final String reason, final String str) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            FragmentActivity activity = Lx1jI.this.getActivity();
            if (activity != null) {
                final Lx1jI lx1jI = Lx1jI.this;
                activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.moneytransfer.intent.VI3TfJlk
                    @Override // java.lang.Runnable
                    public final void run() {
                        Lx1jI.AAnYcst.bsO5Vo(lx1jI, str, reason);
                    }
                });
            }
        }

        @Override // Jf.SFMiYa
        public void dUI84(final String reason, final String str) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            FragmentActivity activity = Lx1jI.this.getActivity();
            if (activity != null) {
                final Lx1jI lx1jI = Lx1jI.this;
                activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.moneytransfer.intent.SFMiYa
                    @Override // java.lang.Runnable
                    public final void run() {
                        Lx1jI.AAnYcst.jAM6dcNA(lx1jI, str, reason);
                    }
                });
            }
        }

        @Override // Jf.SFMiYa
        public void eLbhX59K(String str) {
            Jf.SFMiYa.MY3jR.eszJ2B0a(this, str);
        }

        @Override // Jf.SFMiYa
        public void eszJ2B0a(final net.one97.paytm.pluginupi.common.model.AAnYcst response, final Af.MY3jR renderFlow) {
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(renderFlow, "renderFlow");
            FragmentActivity activity = Lx1jI.this.getActivity();
            if (activity != null) {
                final Lx1jI lx1jI = Lx1jI.this;
                activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.moneytransfer.intent.U080F
                    @Override // java.lang.Runnable
                    public final void run() {
                        Lx1jI.AAnYcst.oyaOvpOs(lx1jI, renderFlow, response);
                    }
                });
            }
        }

        @Override // Jf.SFMiYa
        public void ivfTYNl(final int i10) {
            FragmentActivity activity = Lx1jI.this.getActivity();
            if (activity != null) {
                final Lx1jI lx1jI = Lx1jI.this;
                activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.moneytransfer.intent.NUIvmoc
                    @Override // java.lang.Runnable
                    public final void run() {
                        Lx1jI.AAnYcst.rJCQt16(lx1jI, i10);
                    }
                });
            }
        }

        @Override // Jf.SFMiYa
        public void oZ7qYn(final String str, final String str2, String str3) {
            FragmentActivity activity = Lx1jI.this.getActivity();
            if (activity != null) {
                final Lx1jI lx1jI = Lx1jI.this;
                activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.moneytransfer.intent.Bv3FS
                    @Override // java.lang.Runnable
                    public final void run() {
                        Lx1jI.AAnYcst.rtsRj(lx1jI, str, str2);
                    }
                });
            }
        }

        @Override // Jf.SFMiYa
        public void rjljd6i(final net.one97.paytm.pluginupi.common.model.AAnYcst response, final Af.MY3jR renderFlow) {
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(renderFlow, "renderFlow");
            FragmentActivity activity = Lx1jI.this.getActivity();
            if (activity != null) {
                final Lx1jI lx1jI = Lx1jI.this;
                activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.moneytransfer.intent.Gyx10a
                    @Override // java.lang.Runnable
                    public final void run() {
                        Lx1jI.AAnYcst.sMxPLer(lx1jI, renderFlow, response);
                    }
                });
            }
        }

        @Override // Jf.SFMiYa
        public void zDWsfFRp(final net.one97.paytm.pluginupi.common.model.AAnYcst response, final boolean z10, final Af.MY3jR renderFlow) {
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(renderFlow, "renderFlow");
            FragmentActivity activity = Lx1jI.this.getActivity();
            if (activity != null) {
                final Lx1jI lx1jI = Lx1jI.this;
                activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.moneytransfer.intent.VVpVRy
                    @Override // java.lang.Runnable
                    public final void run() {
                        Lx1jI.AAnYcst.n84TFkA9(lx1jI, renderFlow, response, z10);
                    }
                });
            }
        }

        @Override // Jf.SFMiYa
        public void osx7Pl0E(String str) {
        }
    }
}
