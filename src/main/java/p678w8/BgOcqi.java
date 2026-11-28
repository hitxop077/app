package p678w8;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.oauth.models.DeviceBindingError;
import com.paytmbank.oauth.utils.DeviceBindingUtils;
import com.paytmbank.oauth.utils.OauthSmsManager;
import com.paytmbank.oauth.viewmodel.BankOauthDeBVM;
import com.paytmbank.oauth.viewmodel.VerificationTimerViewModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.utils.SFConstants;
import p619u8.JQAVH;
import p707x8.MY3jR;
import p765z8.AAnYcst;
import p765z8.Bv3FS;
import p765z8.DebStatusAPIModel;
import p765z8.InitiateDebAPIModel;
import p765z8.InitiateDebResponseAPIModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\u0018\u0000 ¤\u00012\u00020\u00012\u00020\u0002:\u0002¥\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010\u0004J\u0017\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010+J\u000f\u0010-\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u0010\u0004J\u000f\u00100\u001a\u00020\tH\u0002¢\u0006\u0004\b0\u0010\u0004J\u0019\u00103\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J+\u0010:\u001a\u0002092\u0006\u00106\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001072\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b:\u0010;J!\u0010=\u001a\u00020\t2\u0006\u0010<\u001a\u0002092\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\tH\u0016¢\u0006\u0004\b?\u0010\u0004J\u000f\u0010@\u001a\u00020\tH\u0016¢\u0006\u0004\b@\u0010\u0004J\u000f\u0010A\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010\u0004J\u0017\u0010C\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u0005H\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\tH\u0016¢\u0006\u0004\bE\u0010\u0004J\u000f\u0010F\u001a\u00020\u0005H\u0016¢\u0006\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010QR\u0016\u0010V\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0016\u0010Z\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010QR\u0016\u0010^\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010UR\u0016\u0010b\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010]R&\u0010g\u001a\u0012\u0012\u0004\u0012\u00020\u00050cj\b\u0012\u0004\u0012\u00020\u0005`d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010i\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010]R\u0016\u0010k\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010UR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010UR\u0016\u0010t\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010x\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010|\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001a\u0010\u0082\u0001\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u007fR\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010UR \u0010\u008c\u0001\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R \u0010\u0090\u0001\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u0089\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R \u0010\u0093\u0001\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0089\u0001\u001a\u0006\b\u0092\u0001\u0010\u008f\u0001R \u0010\u0096\u0001\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0089\u0001\u001a\u0006\b\u0095\u0001\u0010\u008f\u0001R \u0010\u0099\u0001\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0089\u0001\u001a\u0006\b\u0098\u0001\u0010\u008f\u0001R \u0010\u009c\u0001\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u0089\u0001\u001a\u0006\b\u009b\u0001\u0010\u008b\u0001R \u0010\u009f\u0001\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u0089\u0001\u001a\u0006\b\u009e\u0001\u0010\u008f\u0001R \u0010£\u0001\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b \u0001\u0010\u0089\u0001\u001a\u0006\b¡\u0001\u0010¢\u0001¨\u0006¦\u0001"}, d2 = {"Lw8/BgOcqi;", "Lw8/AAnYcst;", "Lx8/MY3jR;", "<init>", "()V", "", "customMessage", "customMessage1", "uri", "", "bglEEIR", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "nXpFZpm", "hjl7J", "vpxfL5", "Lcom/paytmbank/oauth/models/DeviceBindingError;", AddMoneyConstants.THIRD_PARTY_ERROR, "oUtADv", "(Lcom/paytmbank/oauth/models/DeviceBindingError;)V", "initViews", "m4NIP", "qxaeMne0", "", "millisUntilFinished", "totalTimeInMillis", "gVPJ4", "(JJ)V", "gqSXcI", "", "withDelay", "kNsovV", "(Z)V", "pollingDelay", "ot8ywK", "(J)V", "gPR8wSDL", "Lz8/LNd998w;", "dataModel", "ydWkWRd", "(Lz8/LNd998w;)V", "errorCode", "errorMsg", "lJbmTkk", "(Ljava/lang/String;Ljava/lang/String;)V", "jMuFaJ", "bdisc7a", "pI1P8L2", "r3XKhbvb", "fXhhr6w", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onStop", "ceTXybVl", "reason", "mTWLV", "(Ljava/lang/String;)V", "onDestroy", "oXxpXY", "()Ljava/lang/String;", "Lu8/JQAVH;", "zYD7SXW6", "Lu8/JQAVH;", "binding", "Lcom/paytmbank/oauth/viewmodel/VerificationTimerViewModel;", "xINpNt2d", "Lcom/paytmbank/oauth/viewmodel/VerificationTimerViewModel;", "verificationTimerVM", "fdmP9GD", "J", "vskcqLTQ", "currentTime", "pz7TsV", "Z", "isSmsSent", "dNE3s", "isTop6SentSmsCheckVerified", "i2VlO", "lastSentSmsTimestamp", "", "zigsCJW", "I", "smsFailureCount", "ca3iT", "isDebStatusReceived", "bBHqyf", "pollingFreqIndex", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "xnFvJEz", "Ljava/util/ArrayList;", "selectedVmnList", "cOkM2", "timeLapsed", "sRtu3PUY", "unregisterSmsReceiver", "Lkotlinx/coroutines/IDClkQ0;", "ytgMq", "Lkotlinx/coroutines/IDClkQ0;", "eventFluxJob", "lw3QOa", "isIntervene", "qLTwSRg", "Ljava/lang/String;", "selectedVmn", "Lz8/W7Cnq5;", "kEFka3", "Lz8/W7Cnq5;", "smsInitData", "Lz8/Bv3FS;", "nhkrxQ", "Lz8/Bv3FS;", "inputData", "Landroid/os/Handler;", "gzG2nSGx", "Landroid/os/Handler;", "sendSmsHandler", "aunfN", "statusApiHandler", "Lcom/paytmbank/oauth/utils/OauthSmsManager;", "lxTJQA", "Lcom/paytmbank/oauth/utils/OauthSmsManager;", "oauthSmsManager", "c7YX1WU9", "unpHX", "Lkotlin/Lazy;", "bnJzqfq", "()I", "pollingThreshold", "jac3rpKK", "l9JoL", "()J", "defaultPollingDelay", "egwiL", "zLvhw", "initialTotalTimeForText", "hPPIn", "o5jRF", "crossBtnVisibilityTime", "tEbMphw", "hKDYFgjB", "bindingTimeout", "vzUOf", "yx4qN1St", "maxSmsFailure", "tsE7SX", "qCGxj", "smsTimeOut", "rNBr2J6", "hTBFqFPh", "()Z", "deliveryReceipt", "gWHlGdCk", "MY3jR", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BgOcqi extends p678w8.AAnYcst implements MY3jR {

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public Handler statusApiHandler;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public int pollingFreqIndex;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public boolean withDelay;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public int timeLapsed;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean isDebStatusReceived;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isTop6SentSmsCheckVerified;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public long totalTimeInMillis;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public Handler sendSmsHandler;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public long lastSentSmsTimestamp;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public InitiateDebAPIModel smsInitData;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public boolean isIntervene;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public OauthSmsManager oauthSmsManager;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public Bv3FS inputData;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isSmsSent;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public boolean unregisterSmsReceiver;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public long currentTime;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public VerificationTimerViewModel verificationTimerVM;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public IDClkQ0 eventFluxJob;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public JQAVH binding;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public int smsFailureCount;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ArrayList selectedVmnList = new ArrayList();

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public String selectedVmn = "";

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Lazy pollingThreshold = LazyKt.lazy(new Function0() { // from class: w8.I1KGSb0S
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(BgOcqi.s6YWl(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final Lazy defaultPollingDelay = LazyKt.lazy(new Function0() { // from class: w8.UjGBKKw
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(BgOcqi.yuVF0a(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final Lazy initialTotalTimeForText = LazyKt.lazy(new Function0() { // from class: w8.QChIE25g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(BgOcqi.hmKWj3(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final Lazy crossBtnVisibilityTime = LazyKt.lazy(new Function0() { // from class: w8.UvR31Td
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(BgOcqi.aIDER(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final Lazy bindingTimeout = LazyKt.lazy(new Function0() { // from class: w8.O0DWnU
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(BgOcqi.zqnm7T(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final Lazy maxSmsFailure = LazyKt.lazy(new Function0() { // from class: w8.QLaNltKD
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(BgOcqi.hYBrF(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public final Lazy smsTimeOut = LazyKt.lazy(new Function0() { // from class: w8.YcaGN
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(BgOcqi.k3ZBqHt3(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public final Lazy deliveryReceipt = LazyKt.lazy(new Function0() { // from class: w8.CWlPQz9u
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(BgOcqi.eeNMl(this.njNibPNp));
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[DeviceBindingError.values().length];
            try {
                iArr[DeviceBindingError.VERIFICATION_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceBindingError.SMS_SENDING_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        public int label;

        public LNd998w(Continuation continuation) {
            super(2, continuation);
        }

        public static final Unit invokeSuspend$lambda$0(BgOcqi bgOcqi, BankOauthDeBVM.RFQ3AA8 rfq3aa8) {
            BgOcqi.INSTANCE.eLbhX59K("debInitData: " + rfq3aa8);
            if (!(rfq3aa8 instanceof BankOauthDeBVM.RFQ3AA8.AAnYcst)) {
                if (rfq3aa8 instanceof BankOauthDeBVM.RFQ3AA8.C1273RFQ3AA8) {
                    bgOcqi.ydWkWRd(((BankOauthDeBVM.RFQ3AA8.C1273RFQ3AA8) rfq3aa8).eszJ2B0a());
                } else if (rfq3aa8 instanceof BankOauthDeBVM.RFQ3AA8.MY3jR) {
                    BankOauthDeBVM.RFQ3AA8.MY3jR mY3jR = (BankOauthDeBVM.RFQ3AA8.MY3jR) rfq3aa8;
                    bgOcqi.lJbmTkk(mY3jR.eszJ2B0a(), mY3jR.aXYSYCVY());
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BgOcqi.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ZKBAd zKBAdN40GqHTQ;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BankOauthDeBVM debApiViewModel = BgOcqi.this.getDebApiViewModel();
            if (debApiViewModel != null && (zKBAdN40GqHTQ = debApiViewModel.n40GqHTQ()) != null) {
                RkdvoZ viewLifecycleOwner = BgOcqi.this.getViewLifecycleOwner();
                final BgOcqi bgOcqi = BgOcqi.this;
                zKBAdN40GqHTQ.observe(viewLifecycleOwner, new N1vNRFSd(new Function1() { // from class: w8.Kuh1mAB7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return BgOcqi.LNd998w.invokeSuspend$lambda$0(bgOcqi, (BankOauthDeBVM.RFQ3AA8) obj2);
                    }
                }));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: w8.BgOcqi$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BgOcqi aXYSYCVY() {
            return new BgOcqi();
        }

        public Companion() {
        }

        public final void eLbhX59K(String str) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public N1vNRFSd(Function1 function) {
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
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        public int label;

        public RFQ3AA8(Continuation continuation) {
            super(2, continuation);
        }

        public static final Unit invokeSuspend$lambda$0(BgOcqi bgOcqi, p765z8.AAnYcst aAnYcst) {
            JQAVH jqavh = null;
            if (aAnYcst.aXYSYCVY()) {
                BgOcqi.INSTANCE.eLbhX59K("OnTimer finished -> {isDebStatusReceived: " + bgOcqi.isDebStatusReceived + ", isSmsSent: " + bgOcqi.isSmsSent + "}");
                if (bgOcqi.isAdded()) {
                    C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "isDebStatusReceived [" + bgOcqi.isDebStatusReceived + "] | isSmsSent [" + bgOcqi.isSmsSent + "] ", "", null, bgOcqi.oXxpXY() + " | observeCountdownData | customTimer.isFinished", 4, null);
                    bgOcqi.unregisterSmsReceiver = true;
                    JQAVH jqavh2 = bgOcqi.binding;
                    if (jqavh2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        jqavh2 = null;
                    }
                    jqavh2.gmzPK.setProgress(1.0f);
                    Handler handler = bgOcqi.statusApiHandler;
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                    }
                    if (!bgOcqi.isDebStatusReceived) {
                        bgOcqi.isDebStatusReceived = true;
                        if (bgOcqi.isSmsSent) {
                            bgOcqi.oUtADv(DeviceBindingError.VERIFICATION_FAILED);
                        } else {
                            bgOcqi.oUtADv(DeviceBindingError.SMS_SENDING_FAILED);
                        }
                    }
                }
            } else {
                bgOcqi.currentTime = aAnYcst.eszJ2B0a();
                long j10 = 1000;
                bgOcqi.timeLapsed = (int) ((bgOcqi.totalTimeInMillis - aAnYcst.eszJ2B0a()) / j10);
                if (bgOcqi.hKDYFgjB() - ((long) ((int) (aAnYcst.eszJ2B0a() / j10))) >= bgOcqi.o5jRF()) {
                    JQAVH jqavh3 = bgOcqi.binding;
                    if (jqavh3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        jqavh = jqavh3;
                    }
                    AppCompatImageView imgCross = jqavh.xINpNt2d;
                    Intrinsics.checkNotNullExpressionValue(imgCross, "imgCross");
                    C8.AAnYcst.oZ7qYn(imgCross);
                }
                if (aAnYcst.eszJ2B0a() > bgOcqi.totalTimeInMillis - bgOcqi.zLvhw()) {
                    bgOcqi.gVPJ4(aAnYcst.eszJ2B0a() - (bgOcqi.totalTimeInMillis - bgOcqi.zLvhw()), bgOcqi.zLvhw());
                } else {
                    bgOcqi.gVPJ4(aAnYcst.eszJ2B0a(), bgOcqi.totalTimeInMillis - bgOcqi.zLvhw());
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BgOcqi.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AfGFIA afGFIAQ621agW;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VerificationTimerViewModel verificationTimerViewModel = BgOcqi.this.verificationTimerVM;
            if (verificationTimerViewModel != null && (afGFIAQ621agW = verificationTimerViewModel.q621agW()) != null) {
                RkdvoZ viewLifecycleOwner = BgOcqi.this.getViewLifecycleOwner();
                final BgOcqi bgOcqi = BgOcqi.this;
                afGFIAQ621agW.observe(viewLifecycleOwner, new N1vNRFSd(new Function1() { // from class: w8.FsJiNjAN
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return BgOcqi.RFQ3AA8.invokeSuspend$lambda$0(bgOcqi, (AAnYcst) obj2);
                    }
                }));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        public int label;

        public XbU7b(Continuation continuation) {
            super(2, continuation);
        }

        public static final Unit invokeSuspend$lambda$0(BgOcqi bgOcqi, boolean z10, String str) {
            String str2;
            C8.RFQ3AA8 rfq3aa8 = C8.RFQ3AA8.eszJ2B0a;
            if (str.length() > 0) {
                str2 = " | msg [" + str + "]";
            } else {
                str2 = "";
            }
            C8.RFQ3AA8.aXYSYCVY(rfq3aa8, "isSmsVerified [" + z10 + "]" + str2, null, null, bgOcqi.oXxpXY() + " |  OauthSmsManager | verifyTopSixSentMessages | callback", 6, null);
            bgOcqi.isTop6SentSmsCheckVerified = z10;
            bgOcqi.kNsovV(bgOcqi.withDelay);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BgOcqi.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InitiateDebResponseAPIModel responseData;
            InitiateDebResponseAPIModel responseData2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OauthSmsManager oauthSmsManager = BgOcqi.this.oauthSmsManager;
            if (oauthSmsManager != null) {
                long j10 = BgOcqi.this.lastSentSmsTimestamp;
                ArrayList arrayList = BgOcqi.this.selectedVmnList;
                InitiateDebAPIModel initiateDebAPIModel = BgOcqi.this.smsInitData;
                String verificationCode = null;
                String telcoSmsPrefix = (initiateDebAPIModel == null || (responseData2 = initiateDebAPIModel.getResponseData()) == null) ? null : responseData2.getTelcoSmsPrefix();
                InitiateDebAPIModel initiateDebAPIModel2 = BgOcqi.this.smsInitData;
                if (initiateDebAPIModel2 != null && (responseData = initiateDebAPIModel2.getResponseData()) != null) {
                    verificationCode = responseData.getVerificationCode();
                }
                String str = telcoSmsPrefix + verificationCode;
                final BgOcqi bgOcqi = BgOcqi.this;
                oauthSmsManager.uTIfLNK0(j10, arrayList, str, new Function2() { // from class: w8.ECK8f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return BgOcqi.XbU7b.invokeSuspend$lambda$0(bgOcqi, ((Boolean) obj2).booleanValue(), (String) obj3);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void aI4k8(BgOcqi bgOcqi) {
        bgOcqi.gPR8wSDL();
    }

    public static final long aIDER(BgOcqi bgOcqi) {
        long jOsx7Pl0E = p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().osx7Pl0E() * 1000;
        qi41xwp(bgOcqi, "VerifyCrossShow on " + jOsx7Pl0E + " left", null, "GTM | gtmOauthDebVerifyCross", 2, null);
        return jOsx7Pl0E;
    }

    public static final void ag50RLn1(BgOcqi bgOcqi) {
        bgOcqi.isDebStatusReceived = true;
        bgOcqi.unregisterSmsReceiver = true;
        bgOcqi.oUtADv(DeviceBindingError.SMS_SENDING_FAILED);
    }

    public static final boolean eeNMl(BgOcqi bgOcqi) {
        boolean zEszJ2B0a = p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().eszJ2B0a();
        qi41xwp(bgOcqi, "CheckSmsDeliveredReceipt [" + zEszJ2B0a + "]", null, "GTM | gtmOauthCheckSmsDeliveredReceipt", 2, null);
        return zEszJ2B0a;
    }

    public static final int hYBrF(BgOcqi bgOcqi) {
        int iJAM6dcNA = p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().jAM6dcNA();
        qi41xwp(bgOcqi, "MaxSMSFailureAllowed [" + iJAM6dcNA + "]", null, "GTM | gtmKeyMaxSMSFailureAllowed", 2, null);
        return iJAM6dcNA;
    }

    public static final long hmKWj3(BgOcqi bgOcqi) {
        long jQ1ORKN = p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().q1ORKN() * 1000;
        qi41xwp(bgOcqi, "InitialTimeForText [" + jQ1ORKN + "]", null, "GTM | gtmOauthDebVerifyTimer", 2, null);
        return jQ1ORKN;
    }

    public static final long k3ZBqHt3(BgOcqi bgOcqi) {
        long jZPJpxWz = p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().zPJpxWz() * 1000;
        qi41xwp(bgOcqi, "SMSSendTimeout [" + jZPJpxWz + "]", null, "GTM | gtmKeySendSMSTimeout", 2, null);
        return jZPJpxWz;
    }

    public static /* synthetic */ void qi41xwp(BgOcqi bgOcqi, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        bgOcqi.bglEEIR(str, str2, str3);
    }

    public static final int s6YWl(BgOcqi bgOcqi) {
        int iRjljd6i = p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().rjljd6i();
        qi41xwp(bgOcqi, "Max PollingThreshold [" + iRjljd6i + "]", null, "GTM | gtmDefaultDeBPollingThreshold", 2, null);
        return iRjljd6i;
    }

    public static final void xpUQKT(BgOcqi bgOcqi) {
        INSTANCE.eLbhX59K("SMS Sending time out after " + bgOcqi.qCGxj() + " ms. and smsSent " + bgOcqi.isSmsSent);
        if (bgOcqi.isSmsSent) {
            return;
        }
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "isSmsSent [false]", "SMS not sent within smsTimeOut [" + bgOcqi.qCGxj() + "] duration", null, bgOcqi.oXxpXY() + " | startSmsTimeOutHandler", 4, null);
        bgOcqi.unregisterSmsReceiver = true;
        bgOcqi.isDebStatusReceived = true;
        bgOcqi.oUtADv(DeviceBindingError.SMS_SENDING_FAILED);
    }

    public static final void yCg4C59z(BgOcqi bgOcqi, View view) {
        p678w8.AAnYcst.dxmdhl6(bgOcqi, false, "VERIFYING_MOBILE_NO", false, 5, null);
    }

    public static final Unit yhHcx(BgOcqi bgOcqi, boolean z10) {
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "isIntervene [" + z10 + "]", null, null, bgOcqi.oXxpXY() + " | subscribeForAppStateChange", 6, null);
        bgOcqi.isIntervene = true;
        return Unit.INSTANCE;
    }

    public static final long yuVF0a(BgOcqi bgOcqi) {
        long jOZ7qYn = p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().oZ7qYn() * 1000;
        qi41xwp(bgOcqi, "Default polling delay [" + jOZ7qYn + "]", null, "GTM | gtmDefaultDeBPollingDelay", 2, null);
        return jOZ7qYn;
    }

    public static final long zqnm7T(BgOcqi bgOcqi) {
        long jDUI84 = p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().dUI84() * 1000;
        qi41xwp(bgOcqi, "DeBTimeout [" + jDUI84 + "]", null, "GTM | gtmDefaultDeBTimeout", 2, null);
        return jDUI84;
    }

    public final void bdisc7a() {
        String mobile;
        if (!isAdded() || this.binding == null) {
            return;
        }
        INSTANCE.eLbhX59K("validateDeBStatusOnInboxVerify");
        JQAVH jqavh = this.binding;
        if (jqavh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jqavh = null;
        }
        jqavh.fdmP9GD.setImageResource(p498q8.XbU7b.verifying_mobile_icon);
        try {
            JQAVH jqavh2 = this.binding;
            if (jqavh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                jqavh2 = null;
            }
            AppCompatTextView appCompatTextView = jqavh2.i2VlO;
            int i10 = p498q8.JQAVH.verifying_mobile_number;
            DeviceBindingUtils deviceBindingUtils = DeviceBindingUtils.INSTANCE;
            Bv3FS bv3FS = this.inputData;
            if (bv3FS == null || (mobile = bv3FS.getMobile()) == null) {
                mobile = "";
            }
            appCompatTextView.setText(getString(i10, deviceBindingUtils.formatMobileNumber$oauth_consumerAppRelease(mobile, "IN")));
        } catch (Exception e10) {
            e10.getMessage();
        }
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "Sheet status change to [Verifying...]", null, null, oXxpXY() + " | validateDeBStatusOnInboxVerify", 6, null);
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), Q5YIo.eszJ2B0a(), null, new XbU7b(null), 2, null);
    }

    public final void bglEEIR(String customMessage, String customMessage1, String uri) {
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, customMessage, customMessage1, null, uri, 4, null);
    }

    public final int bnJzqfq() {
        return ((Number) this.pollingThreshold.getValue()).intValue();
    }

    @Override // p707x8.MY3jR
    public void ceTXybVl() {
        if (!isAdded() || this.binding == null) {
            return;
        }
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "isSmsSent [" + this.isSmsSent + "] | deliveryReceipt [" + hTBFqFPh() + "]", null, null, oXxpXY() + " | onSmsSuccess", 6, null);
        if (this.isSmsSent) {
            return;
        }
        this.isSmsSent = true;
        if (hTBFqFPh()) {
            bdisc7a();
        }
    }

    public final void fXhhr6w() {
        this.eventFluxJob = p649v8.RFQ3AA8.njNibPNp.eszJ2B0a(new Function1() { // from class: w8.ZKBAd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BgOcqi.yhHcx(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:27:0x003f  */
    public final void gPR8wSDL() {
        String str;
        InitiateDebResponseAPIModel responseData;
        String verificationCode;
        String nextStep;
        String workflowId;
        if (isAdded()) {
            InitiateDebAPIModel initiateDebAPIModel = this.smsInitData;
            String str2 = (initiateDebAPIModel == null || (workflowId = initiateDebAPIModel.getWorkflowId()) == null) ? "" : workflowId;
            InitiateDebAPIModel initiateDebAPIModel2 = this.smsInitData;
            String str3 = (initiateDebAPIModel2 == null || (nextStep = initiateDebAPIModel2.getNextStep()) == null) ? "" : nextStep;
            String str4 = this.selectedVmn;
            Bv3FS bv3FS = this.inputData;
            if (bv3FS != null) {
                String iccId = bv3FS.getIccId();
                if (iccId.length() == 0) {
                    iccId = bv3FS.getSsId();
                }
                if (iccId == null) {
                    str = "";
                } else {
                    str = iccId;
                }
            } else {
                str = "";
            }
            InitiateDebAPIModel initiateDebAPIModel3 = this.smsInitData;
            p765z8.RFQ3AA8 rfq3aa8 = new p765z8.RFQ3AA8(str2, str3, str4, str, (initiateDebAPIModel3 == null || (responseData = initiateDebAPIModel3.getResponseData()) == null || (verificationCode = responseData.getVerificationCode()) == null) ? "" : verificationCode, this.isIntervene, this.isSmsSent, this.isTop6SentSmsCheckVerified);
            int i10 = this.pollingFreqIndex + 1;
            this.pollingFreqIndex = i10;
            String str5 = "Polling[" + i10 + "] @ " + C8.AAnYcst.zDWsfFRp();
            String str6 = rfq3aa8.zDWsfFRp().length() == 0 ? "invalid" : "valid";
            String str7 = rfq3aa8.ivfTYNl().length() == 0 ? "invalid" : "valid";
            String str8 = rfq3aa8.eLbhX59K().length() == 0 ? "invalid" : "valid";
            String strEszJ2B0a = rfq3aa8.eszJ2B0a();
            if (strEszJ2B0a.length() == 0) {
                strEszJ2B0a = "invalid";
            }
            String str9 = rfq3aa8.aXYSYCVY().length() == 0 ? "invalid" : "valid";
            bglEEIR(str5, "workflowId [" + str6 + "] | workflowStep [" + str7 + "] | vmn [" + str8 + "] | ssId [" + ((Object) strEszJ2B0a) + "] | verificationCode [" + str9 + "] | isIntervene [" + rfq3aa8.osx7Pl0E() + "] | isSmsSentCheck [" + rfq3aa8.oZ7qYn() + "] | isOutboxChecked [" + rfq3aa8.dUI84() + "]", "bank-oauth/ext/v1/workflow/execute");
            BankOauthDeBVM debApiViewModel = getDebApiViewModel();
            if (debApiViewModel != null) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                debApiViewModel.mdZSo(contextRequireContext, rfq3aa8);
            }
        }
    }

    public final void gVPJ4(long millisUntilFinished, long totalTimeInMillis) {
        JQAVH jqavh;
        if (!isAdded() || (jqavh = this.binding) == null) {
            return;
        }
        int i10 = ((int) (millisUntilFinished / ((long) 1000))) + 1;
        JQAVH jqavh2 = null;
        if (jqavh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jqavh = null;
        }
        jqavh.zigsCJW.setText(String.valueOf(i10));
        JQAVH jqavh3 = this.binding;
        if (jqavh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            jqavh2 = jqavh3;
        }
        jqavh2.gmzPK.setProgress((totalTimeInMillis - millisUntilFinished) / totalTimeInMillis);
    }

    public final void gqSXcI() {
        if (isAdded()) {
            RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new LNd998w(null), 3, null);
        }
    }

    public final long hKDYFgjB() {
        return ((Number) this.bindingTimeout.getValue()).longValue();
    }

    public final boolean hTBFqFPh() {
        return ((Boolean) this.deliveryReceipt.getValue()).booleanValue();
    }

    public final void hjl7J() {
        INSTANCE.eLbhX59K("startVerificationOrSmsTimeoutHandler with deliveryReceipt " + hTBFqFPh());
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "deliveryReceipt [" + hTBFqFPh() + "]", null, null, oXxpXY() + " | startVerificationOrSmsTimeoutHandler", 6, null);
        if (hTBFqFPh()) {
            m4NIP();
        } else {
            bdisc7a();
        }
    }

    public final void initViews() {
        JQAVH jqavh = this.binding;
        JQAVH jqavh2 = null;
        if (jqavh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jqavh = null;
        }
        try {
            AppCompatTextView appCompatTextView = jqavh.i2VlO;
            int i10 = p498q8.JQAVH.lbl_sending_sms;
            DeviceBindingUtils deviceBindingUtils = DeviceBindingUtils.INSTANCE;
            String mobile = getMobile();
            String str = "";
            if (mobile == null) {
                mobile = "";
            }
            String mobileNumber$oauth_consumerAppRelease = deviceBindingUtils.formatMobileNumber$oauth_consumerAppRelease(mobile, "IN");
            if (mobileNumber$oauth_consumerAppRelease != null) {
                str = mobileNumber$oauth_consumerAppRelease;
            }
            appCompatTextView.setText(getString(i10, str));
        } catch (Exception e10) {
            e10.getMessage();
        }
        JQAVH jqavh3 = this.binding;
        if (jqavh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            jqavh2 = jqavh3;
        }
        jqavh2.fdmP9GD.setImageResource(p498q8.XbU7b.verify_sms_icon);
        jqavh.zigsCJW.setText(String.valueOf(zLvhw() / ((long) 1000)));
        jqavh.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: w8.RNKsLmd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BgOcqi.yCg4C59z(this.njNibPNp, view);
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void jMuFaJ(String errorCode, String errorMsg) {
        switch (errorCode.hashCode()) {
            case 1656380:
                if (errorCode.equals("6002")) {
                    p678w8.AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.RFQ3AA8.aXYSYCVY), false, 2, null);
                    return;
                }
                break;
            case 1656381:
                if (errorCode.equals("6003")) {
                    p678w8.AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.XbU7b.aXYSYCVY), false, 2, null);
                    return;
                }
                break;
            case 1656382:
                if (errorCode.equals("6004")) {
                    p678w8.AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.AAnYcst.aXYSYCVY), false, 2, null);
                    return;
                }
                break;
        }
        p678w8.AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(new BankOauthDeBVM.N1vNRFSd.Lx1jI(errorCode, errorMsg)), false, 2, null);
    }

    public final void kNsovV(boolean withDelay) {
        long jL9JoL;
        StringBuilder sb2;
        String str;
        if (withDelay) {
            jL9JoL = l9JoL();
        } else {
            this.withDelay = true;
            jL9JoL = 0;
        }
        C8.RFQ3AA8 rfq3aa8 = C8.RFQ3AA8.eszJ2B0a;
        if (this.pollingFreqIndex == bnJzqfq()) {
            int iBnJzqfq = bnJzqfq();
            sb2 = new StringBuilder();
            sb2.append("Threshold ");
            sb2.append(iBnJzqfq);
            str = " reached";
        } else {
            int i10 = this.pollingFreqIndex;
            sb2 = new StringBuilder();
            sb2.append("pollingFreqIndex [");
            sb2.append(i10);
            str = "]";
        }
        sb2.append(str);
        C8.RFQ3AA8.aXYSYCVY(rfq3aa8, "pollingDelay [" + jL9JoL + "] | " + sb2.toString(), oXxpXY() + " | callDeviceBindingStatusApi", null, "bank-oauth/ext/v1/workflow/execute", 4, null);
        if (this.pollingFreqIndex < bnJzqfq()) {
            ot8ywK(jL9JoL);
        } else {
            this.isDebStatusReceived = false;
            p678w8.AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(new BankOauthDeBVM.N1vNRFSd.Lx1jI("", "")), false, 2, null);
        }
    }

    public final long l9JoL() {
        return ((Number) this.defaultPollingDelay.getValue()).longValue();
    }

    public final void lJbmTkk(String errorCode, String errorMsg) {
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "errorCode [" + errorCode + "] | errorMsg [" + errorMsg + "]", null, null, oXxpXY() + " | bank-oauth/ext/v1/workflow/execute | handleErrorCode", 6, null);
        if (Intrinsics.areEqual(errorCode, "ERROR_NETWORK_FAIL")) {
            p678w8.AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.C1272N1vNRFSd.aXYSYCVY), false, 2, null);
        } else if (Intrinsics.areEqual(errorCode, "ERROR_NETWORK_TIMEOUT")) {
            p678w8.AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.XbU7b.aXYSYCVY), false, 2, null);
        } else {
            jMuFaJ(errorCode, errorMsg);
        }
    }

    public final void m4NIP() {
        Handler handler = this.sendSmsHandler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: w8.Qq2TyU2J
                @Override // java.lang.Runnable
                public final void run() {
                    BgOcqi.xpUQKT(this.njNibPNp);
                }
            }, qCGxj());
        }
    }

    @Override // p707x8.MY3jR
    public void mTWLV(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!isAdded() || this.binding == null) {
            return;
        }
        this.smsFailureCount++;
        yx4qN1St();
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "reason [" + reason + "] | smsFailureCount [" + this.smsFailureCount + "] | isSmsSent [" + this.isSmsSent + "] | maxSmsFailure [" + yx4qN1St() + "]", "isVisible [" + isVisible() + "]", null, oXxpXY() + " |  onSmsFailure", 4, null);
        if (this.smsFailureCount == yx4qN1St() && !this.isSmsSent && isVisible()) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: w8.EY5bX
                @Override // java.lang.Runnable
                public final void run() {
                    BgOcqi.ag50RLn1(this.njNibPNp);
                }
            }, 1000L);
        }
    }

    public final void nXpFZpm() {
        InitiateDebAPIModel initiateDebAPIModel;
        ArrayList<String> arrayList;
        InitiateDebResponseAPIModel responseData;
        Serializable serializable;
        Serializable serializable2;
        Bundle arguments = getArguments();
        Bv3FS bv3FS = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                serializable2 = arguments.getSerializable("key_extra_sms_data", InitiateDebAPIModel.class);
            } else {
                Serializable serializable3 = arguments.getSerializable("key_extra_sms_data");
                if (!(serializable3 instanceof InitiateDebAPIModel)) {
                    serializable3 = null;
                }
                serializable2 = (InitiateDebAPIModel) serializable3;
            }
            initiateDebAPIModel = (InitiateDebAPIModel) serializable2;
        } else {
            initiateDebAPIModel = null;
        }
        this.smsInitData = initiateDebAPIModel;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                serializable = arguments2.getSerializable("key_extra_verify_input_data", Bv3FS.class);
            } else {
                Serializable serializable4 = arguments2.getSerializable("key_extra_verify_input_data");
                serializable = (Bv3FS) (serializable4 instanceof Bv3FS ? serializable4 : null);
            }
            bv3FS = (Bv3FS) serializable;
        }
        this.inputData = bv3FS;
        InitiateDebAPIModel initiateDebAPIModel2 = this.smsInitData;
        if (initiateDebAPIModel2 == null || (responseData = initiateDebAPIModel2.getResponseData()) == null || (arrayList = responseData.getVmns()) == null) {
            arrayList = new ArrayList<>();
        }
        this.selectedVmnList = arrayList;
        this.smsFailureCount = 0;
        this.statusApiHandler = new Handler(Looper.getMainLooper());
        this.sendSmsHandler = new Handler(Looper.getMainLooper());
    }

    public final long o5jRF() {
        return ((Number) this.crossBtnVisibilityTime.getValue()).longValue();
    }

    public final void oUtADv(DeviceBindingError error) {
        int i10 = AAnYcst.eszJ2B0a[error.ordinal()];
        if (i10 == 1) {
            p678w8.AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(new BankOauthDeBVM.N1vNRFSd.Lx1jI("", "")), false, 2, null);
        } else if (i10 != 2) {
            p678w8.AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.JQAVH.aXYSYCVY), false, 2, null);
        } else {
            p678w8.AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(new BankOauthDeBVM.N1vNRFSd.HicDZW(this.smsInitData, this.inputData)), false, 2, null);
        }
    }

    @Override // p678w8.AAnYcst
    public String oXxpXY() {
        String simpleName = BgOcqi.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @Override // p678w8.AAnYcst, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            this.verificationTimerVM = (VerificationTimerViewModel) new KpPYc30(parentFragment, new E8.RFQ3AA8()).eszJ2B0a(VerificationTimerViewModel.class);
        } else {
            INSTANCE.eLbhX59K("parentFragment instance not available");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        JQAVH jqavhELbhX59K = JQAVH.eLbhX59K(inflater, container, false);
        this.binding = jqavhELbhX59K;
        if (jqavhELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            jqavhELbhX59K = null;
        }
        ConstraintLayout root = jqavhELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        CancellationException cancellationException = new CancellationException();
        IDClkQ0 iDClkQ0 = this.eventFluxJob;
        if (iDClkQ0 != null) {
            iDClkQ0.dUI84(cancellationException);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().c1pvtY()) {
            long j10 = this.currentTime;
            if (j10 != 0) {
                VerificationTimerViewModel verificationTimerViewModel = this.verificationTimerVM;
                if (verificationTimerViewModel != null) {
                    verificationTimerViewModel.pRC4y(j10, 5L, true);
                }
                INSTANCE.eLbhX59K("[onStart] deliveryReceipt: " + hTBFqFPh() + ", isSmsSent: " + this.isSmsSent);
                C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "isDebContinueOnIntervene [true] | interveneFlag [" + this.isIntervene + "] | deliveryReceipt [" + hTBFqFPh() + "] | isSmsSent [" + this.isSmsSent + "]", null, null, oXxpXY() + " | onStart", 6, null);
                if (!hTBFqFPh() || this.isSmsSent) {
                    kNsovV(this.withDelay);
                }
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        try {
            INSTANCE.eLbhX59K("[onStop] pauseTimer: " + this.timeLapsed);
            VerificationTimerViewModel verificationTimerViewModel = this.verificationTimerVM;
            if (verificationTimerViewModel != null) {
                verificationTimerViewModel.wsnPLH();
            }
            Handler handler = this.statusApiHandler;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        r3XKhbvb();
    }

    @Override // p678w8.AAnYcst, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (this.binding == null) {
            return;
        }
        OauthSmsManager.MY3jR mY3jR = OauthSmsManager.oZ7qYn;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.oauthSmsManager = mY3jR.eszJ2B0a(contextRequireContext, this);
        nXpFZpm();
        initViews();
        gqSXcI();
        vpxfL5();
        pI1P8L2();
        qxaeMne0();
        hjl7J();
        fXhhr6w();
    }

    public final void ot8ywK(long pollingDelay) {
        Handler handler = this.statusApiHandler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: w8.AfGFIA
                @Override // java.lang.Runnable
                public final void run() {
                    BgOcqi.aI4k8(this.njNibPNp);
                }
            }, pollingDelay);
        }
    }

    public final void pI1P8L2() {
        int i10;
        InitiateDebResponseAPIModel responseData;
        InitiateDebResponseAPIModel responseData2;
        String ssId;
        if (isAdded()) {
            this.selectedVmn = (String) CollectionsKt.random(this.selectedVmnList, Random.INSTANCE);
            this.lastSentSmsTimestamp = System.currentTimeMillis();
            try {
                Bv3FS bv3FS = this.inputData;
                i10 = (bv3FS == null || (ssId = bv3FS.getSsId()) == null) ? -1 : Integer.parseInt(ssId);
            } catch (Exception unused) {
            }
            InitiateDebAPIModel initiateDebAPIModel = this.smsInitData;
            String verificationCode = null;
            String telcoSmsPrefix = (initiateDebAPIModel == null || (responseData2 = initiateDebAPIModel.getResponseData()) == null) ? null : responseData2.getTelcoSmsPrefix();
            InitiateDebAPIModel initiateDebAPIModel2 = this.smsInitData;
            if (initiateDebAPIModel2 != null && (responseData = initiateDebAPIModel2.getResponseData()) != null) {
                verificationCode = responseData.getVerificationCode();
            }
            String str = telcoSmsPrefix + verificationCode;
            INSTANCE.eLbhX59K("[sendSmsToVMNs] vmn: " + this.selectedVmn + ", ssIdInt: " + i10 + ", smsContent: " + str + ", lastSentSmsTimestamp: " + this.lastSentSmsTimestamp);
            C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "subscriptionId [" + i10 + "] | smsFailureCount [" + this.smsFailureCount + "] | isSmsSent [" + this.isSmsSent + "] | maxSmsFailure [" + yx4qN1St() + "]", null, null, oXxpXY() + " |  sendSmsToVMNs", 6, null);
            if (i10 == -1) {
                oUtADv(DeviceBindingError.SMS_SENDING_FAILED);
                return;
            }
            OauthSmsManager oauthSmsManager = this.oauthSmsManager;
            if (oauthSmsManager != null) {
                OauthSmsManager.oZ7qYn(oauthSmsManager, i10, str, this.selectedVmn, null, 8, null);
            }
        }
    }

    public final long qCGxj() {
        return ((Number) this.smsTimeOut.getValue()).longValue();
    }

    public final void qxaeMne0() {
        long jHKDYFgjB = hKDYFgjB();
        this.totalTimeInMillis = jHKDYFgjB;
        VerificationTimerViewModel verificationTimerViewModel = this.verificationTimerVM;
        if (verificationTimerViewModel != null) {
            verificationTimerViewModel.pRC4y(jHKDYFgjB, 5L, false);
        }
    }

    public final void r3XKhbvb() {
        OauthSmsManager oauthSmsManager;
        YcaGN.osx7Pl0E(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, 1, null);
        Handler handler = this.sendSmsHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        OauthSmsManager oauthSmsManager2 = this.oauthSmsManager;
        if (oauthSmsManager2 != null) {
            oauthSmsManager2.osx7Pl0E();
        }
        INSTANCE.eLbhX59K("[onSmsSuccess] deliveryReceipt: " + hTBFqFPh() + ", isSmsSent: " + this.isSmsSent);
        if ((!hTBFqFPh() || this.isSmsSent || this.unregisterSmsReceiver) && (oauthSmsManager = this.oauthSmsManager) != null) {
            oauthSmsManager.q1ORKN(getContext());
        }
        OauthSmsManager oauthSmsManager3 = this.oauthSmsManager;
        if (oauthSmsManager3 != null) {
            oauthSmsManager3.qLLw0g(true);
        }
    }

    public final void vpxfL5() {
        if (!isAdded() || this.binding == null) {
            return;
        }
        RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new RFQ3AA8(null), 3, null);
    }

    public final void ydWkWRd(DebStatusAPIModel dataModel) {
        if (isAdded()) {
            C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "workflowStatus [" + dataModel.getWorkflowStatus() + "]", "status [" + dataModel.getStatus() + "] | responseCode [" + dataModel.getResponseCode() + "] | message [" + dataModel.getMessage() + "]", null, oXxpXY() + " | bank-oauth/ext/v1/workflow/execute | onApiSuccess", 4, null);
            String workflowStatus = dataModel.getWorkflowStatus();
            if (workflowStatus != null) {
                int iHashCode = workflowStatus.hashCode();
                if (iHashCode == -604548089) {
                    if (workflowStatus.equals("IN_PROGRESS")) {
                        kNsovV(this.withDelay);
                    }
                } else {
                    if (iHashCode == 1383663147) {
                        if (workflowStatus.equals("COMPLETED")) {
                            this.isDebStatusReceived = true;
                            p678w8.AAnYcst.nZA6mbkU(this, BankOauthDeBVM.AAnYcst.XbU7b.aXYSYCVY, false, 2, null);
                            return;
                        }
                        return;
                    }
                    if (iHashCode == 2066319421 && workflowStatus.equals("FAILED")) {
                        String responseCode = dataModel.getResponseCode();
                        if (responseCode == null) {
                            responseCode = "";
                        }
                        String message = dataModel.getMessage();
                        jMuFaJ(responseCode, message != null ? message : "");
                    }
                }
            }
        }
    }

    public final int yx4qN1St() {
        return ((Number) this.maxSmsFailure.getValue()).intValue();
    }

    public final long zLvhw() {
        return ((Number) this.initialTotalTimeForText.getValue()).longValue();
    }
}
