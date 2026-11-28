package net.one97.paytm.upi.transaction.mandate.view;

import Do.N1vNRFSd;
import Hj.LNd998w;
import Hj.Lx1jI;
import Io.MandateDefaultResponseModelPlugin;
import Io.MandateItem;
import Mj.UpiSinglePspBankAccount;
import Vo.XbU7b;
import Xo.AXWzg4r;
import Zo.CreateMandateUiModelPlugin;
import Zo.PostTransactionUiModelPlugin;
import Zo.UpdateInfo;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.VI3TfJlk;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.transaction.YcaGN;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.GMtmhHQ;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.HicDZW;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.databinding.FragmentMandatePosttxnBinding;
import net.one97.paytm.upi.transaction.mandate.confirmation.viewmodel.MandateConfirmationViewModel;
import net.one97.paytm.upi.transaction.mandate.utils.Bv3FS;
import net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg;
import net.one97.paytm.upi.transaction.mandate.utils.W7Cnq5;
import net.one97.paytm.upi.transaction.mandate.view.model.PendingMandatePagerItemViewModel;
import net.one97.paytm.upi.transaction.mandate.viewmodels.MandatePostTransactionViewModel;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u0081\u00012\u00020\u0001:\u0002\u0082\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010\u0019J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\u0019J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010\u0019J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b$\u0010\u0019J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b%\u0010\u0019J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b&\u0010\u0019J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010\u0019J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010\u0019J'\u0010+\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u001aH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b-\u0010\u0019J\u000f\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010\u0003J\u0017\u0010/\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0016H\u0002¢\u0006\u0004\b/\u0010\u0019J\u0017\u00101\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u001aH\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0004H\u0002¢\u0006\u0004\b3\u0010\u0003J\u000f\u00104\u001a\u00020\u0004H\u0002¢\u0006\u0004\b4\u0010\u0003J\u000f\u00105\u001a\u00020\u0004H\u0002¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u0010\u0003J\u000f\u00107\u001a\u00020\u0004H\u0002¢\u0006\u0004\b7\u0010\u0003J\u000f\u00108\u001a\u00020\u0004H\u0002¢\u0006\u0004\b8\u0010\u0003J\u000f\u00109\u001a\u00020\u0004H\u0002¢\u0006\u0004\b9\u0010\u0003J\u000f\u0010:\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u0010\u0003J!\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u00020;2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b=\u0010>J!\u0010?\u001a\u00020\u00042\u0006\u0010<\u001a\u00020;2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b?\u0010>J!\u0010@\u001a\u00020\u00042\u0006\u0010<\u001a\u00020;2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b@\u0010>J/\u0010F\u001a\u00020E2\u0006\u0010A\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020\u001aH\u0002¢\u0006\u0004\bF\u0010GJ\u0019\u0010H\u001a\u00020\u00042\b\u0010D\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u001aH\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u001aH\u0002¢\u0006\u0004\bL\u0010KJ\u000f\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0004H\u0016¢\u0006\u0004\bP\u0010\u0003J\r\u0010Q\u001a\u00020\u0004¢\u0006\u0004\bQ\u0010\u0003J\u000f\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u001aH\u0016¢\u0006\u0004\bU\u0010KJ\u000f\u0010V\u001a\u00020\u001aH\u0016¢\u0006\u0004\bV\u0010KJ\u000f\u0010W\u001a\u00020\u001aH\u0016¢\u0006\u0004\bW\u0010KJ=\u0010]\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010X\u001a\u00020\u001a2\u0006\u0010Y\u001a\u00020\u001a2\u0006\u0010Z\u001a\u00020\u001a2\u0006\u0010[\u001a\u00020\u001a2\u0006\u0010\\\u001a\u00020\u001a¢\u0006\u0004\b]\u0010^R\u0016\u0010b\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010f\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010j\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010n\u001a\u00020k8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010r\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010v\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u001b\u0010|\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u0015\u0010\u0080\u0001\u001a\u00020}8\u0002X\u0082D¢\u0006\u0006\n\u0004\b~\u0010\u007f¨\u0006\u0083\u0001"}, d2 = {"Lnet/one97/paytm/upi/transaction/mandate/view/AAnYcst;", "LDo/N1vNRFSd;", "<init>", "()V", "", "gqSXcI", "Lnet/one97/paytm/upi/databinding/FragmentMandatePosttxnBinding;", "nixfT0", "()Lnet/one97/paytm/upi/databinding/FragmentMandatePosttxnBinding;", "r3XKhbvb", "zqnm7T", "pI1P8L2", "vpxfL5", "ag50RLn1", "s6YWl", "observeViewModel", "fHcjTPEy", "LMj/AXWzg4r;", "defaultBank", "yuVF0a", "(LMj/AXWzg4r;)V", "xUx1Ru", "LZo/LNd998w;", "baseUpiResponse", "eeNMl", "(LZo/LNd998w;)V", "", "customMessage", "flow", "hYBrF", "(Ljava/lang/String;Ljava/lang/String;)V", "postTxnUiModel", "bglEEIR", "qCGxj", "mCGnzV2j", "hjl7J", "mJ8rD82V", "vxViW", "h0P4LE", "b2Rm3GCi", "ydWkWRd", "action", "screenName", "hmKWj3", "(Ljava/lang/String;LZo/LNd998w;Ljava/lang/String;)V", "odQfI1", "gQPRgpV", "uwVTjyq", "endDate", "gPR8wSDL", "(Ljava/lang/String;)Ljava/lang/String;", "mr1fTNK", "ybuvckV", "aDOYv", "rTaR0", "uQYm2Wum", "pkC1aPfm", "oc8Tbfa", "hKDYFgjB", "LHj/MY3jR;", "statusType", "qi41xwp", "(LHj/MY3jR;LZo/LNd998w;)V", "gVPJ4", "o5jRF", "status", "responseCode", "bankRRn", "txnId", "Landroid/content/Intent;", "aIDER", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "jMuFaJ", "(Ljava/lang/String;)V", "lJbmTkk", "()Ljava/lang/String;", "nXpFZpm", "Landroidx/databinding/VI3TfJlk;", "kizXFy", "()Landroidx/databinding/VI3TfJlk;", "initViews", "bbm3Ae8Q", "", "zECWbFJ", "()Z", "oBgel", "zQo6G", "wPmIc", "eventLabel", "eventLabel2", "eventLabel3", "eventLabel4", "eventValue", "yCg4C59z", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/upi/transaction/mandate/viewmodels/MandatePostTransactionViewModel;", "xINpNt2d", "Lnet/one97/paytm/upi/transaction/mandate/viewmodels/MandatePostTransactionViewModel;", "postTxnViewModel", "Lnet/one97/paytm/upi/transaction/mandate/confirmation/viewmodel/MandateConfirmationViewModel;", "fdmP9GD", "Lnet/one97/paytm/upi/transaction/mandate/confirmation/viewmodel/MandateConfirmationViewModel;", "mandateConfirmationViewModel", "Lnet/one97/paytm/upi/transaction/mandate/view/model/PendingMandatePagerItemViewModel;", "vskcqLTQ", "Lnet/one97/paytm/upi/transaction/mandate/view/model/PendingMandatePagerItemViewModel;", "pendingMandatePagerItemViewModel", "LHj/LNd998w;", "pz7TsV", "LHj/LNd998w;", "mandateSource", "LZo/MY3jR;", "dNE3s", "LZo/MY3jR;", "createMandateData", "LIo/W7Cnq5;", "i2VlO", "LIo/W7Cnq5;", "createMandateStatus", "LXo/AXWzg4r;", "zigsCJW", "Lkotlin/Lazy;", "kNsovV", "()LXo/AXWzg4r;", "mMandateRedirectBottomSheet", "", "ca3iT", "I", "resetPinRequestCode", "bBHqyf", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends N1vNRFSd {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public CreateMandateUiModelPlugin createMandateData;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public MandateConfirmationViewModel mandateConfirmationViewModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public MandateDefaultResponseModelPlugin createMandateStatus;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public LNd998w mandateSource;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public MandatePostTransactionViewModel postTxnViewModel;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy mMandateRedirectBottomSheet = LazyKt.lazy(new Function0() { // from class: Xo.U080F
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return net.one97.paytm.upi.transaction.mandate.view.AAnYcst.l9JoL();
        }
    });

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final int resetPinRequestCode = 1010;

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.view.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C2070AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;
        public static final /* synthetic */ int[] zDWsfFRp;

        static {
            int[] iArr = new int[LNd998w.values().length];
            try {
                iArr[LNd998w.COLLECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LNd998w.INTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LNd998w.COLLECT_AUTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LNd998w.PAYER_UPDATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LNd998w.PAYEE_UPDATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[Ho.MY3jR.AAnYcst.values().length];
            try {
                iArr2[Ho.MY3jR.AAnYcst.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Ho.MY3jR.AAnYcst.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Ho.MY3jR.AAnYcst.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[Bv3FS.values().length];
            try {
                iArr3[Bv3FS.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[Bv3FS.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[Bv3FS.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            eLbhX59K = iArr3;
            int[] iArr4 = new int[Lx1jI.values().length];
            try {
                iArr4[Lx1jI.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[Lx1jI.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[Lx1jI.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[Lx1jI.UPDATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            zDWsfFRp = iArr4;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.transaction.mandate.view.AAnYcst$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Fragment eszJ2B0a(MandateDefaultResponseModelPlugin mandateDefaultResponseModel, CreateMandateUiModelPlugin createMandateUIData, LNd998w source) {
            Intrinsics.checkNotNullParameter(mandateDefaultResponseModel, "mandateDefaultResponseModel");
            Intrinsics.checkNotNullParameter(createMandateUIData, "createMandateUIData");
            Intrinsics.checkNotNullParameter(source, "source");
            AAnYcst aAnYcst = new AAnYcst();
            Bundle bundle = new Bundle();
            bundle.putSerializable("create_mandate_response_model", mandateDefaultResponseModel);
            bundle.putSerializable("create_mandate_data", createMandateUIData);
            bundle.putSerializable("mandate_source", source);
            aAnYcst.setArguments(bundle);
            return aAnYcst;
        }

        public Companion() {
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

    public static final void aI4k8(AAnYcst aAnYcst, View view) {
        aAnYcst.hKDYFgjB();
    }

    public static final void bdisc7a(AAnYcst aAnYcst, Hj.MY3jR mY3jR, PostTransactionUiModelPlugin postTransactionUiModelPlugin, DialogInterface dialogInterface) {
        aAnYcst.o5jRF(mY3jR, postTransactionUiModelPlugin);
        aAnYcst.bbm3Ae8Q();
    }

    public static final Unit bnJzqfq(AAnYcst aAnYcst, GU39Hcg gU39Hcg) {
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        Bv3FS bv3FSELbhX59K = gU39Hcg != null ? gU39Hcg.eLbhX59K() : null;
        int i10 = bv3FSELbhX59K == null ? -1 : C2070AAnYcst.eLbhX59K[bv3FSELbhX59K.ordinal()];
        if (i10 == 1) {
            aAnYcst.fHcjTPEy();
        } else if (i10 == 2) {
            MandatePostTransactionViewModel mandatePostTransactionViewModel = aAnYcst.postTxnViewModel;
            if (mandatePostTransactionViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                mandatePostTransactionViewModel = null;
            }
            MandateConfirmationViewModel mandateConfirmationViewModel2 = aAnYcst.mandateConfirmationViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateConfirmationViewModel");
            } else {
                mandateConfirmationViewModel = mandateConfirmationViewModel2;
            }
            CreateMandateUiModelPlugin createMandateUiModelPluginCS1hSU = mandateConfirmationViewModel.cS1hSU();
            Object objEszJ2B0a = gU39Hcg.eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a);
            mandatePostTransactionViewModel.mO2eijT(createMandateUiModelPluginCS1hSU, (MandateDefaultResponseModelPlugin) objEszJ2B0a);
        }
        return Unit.INSTANCE;
    }

    public static final void fXhhr6w(AAnYcst aAnYcst, PostTransactionUiModelPlugin postTransactionUiModelPlugin, View view) {
        ZTkvew3.dUI84(aAnYcst.getActivity(), "mandate_rrn", postTransactionUiModelPlugin.getRrn());
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        ExtensionsKt.z3luKc(aAnYcst, aAnYcst.getString(Gyx10a.rrn_copy_msg), 0, 2, null);
        MandateConfirmationViewModel mandateConfirmationViewModel2 = aAnYcst.mandateConfirmationViewModel;
        if (mandateConfirmationViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateConfirmationViewModel");
        } else {
            mandateConfirmationViewModel = mandateConfirmationViewModel2;
        }
        mandateConfirmationViewModel.m9CVKvQy();
    }

    private final void gqSXcI() {
        String strZ3luKc = UpiGTMLoader.pv6OM().z3luKc();
        String str = p497q7.Lx1jI.oZ7qYn(getActivity(), ((Object) strZ3luKc) + VVpVRy.q1ORKN(getActivity())) + "&child_site_id=" + p497q7.LNd998w.uYRSwDm() + "&site_id=" + p497q7.LNd998w.fIz14cTt();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            QChIE25g.zDWsfFRp().ivfTYNl().fIz14cTt(nixfT0().bottomBarLayout, null, str, activity, null);
        }
    }

    public static final Unit hTBFqFPh(AAnYcst aAnYcst, PostTransactionUiModelPlugin postTransactionUiModelPlugin) {
        if (postTransactionUiModelPlugin != null) {
            aAnYcst.bglEEIR(postTransactionUiModelPlugin);
        }
        return Unit.INSTANCE;
    }

    private final void hYBrF(String customMessage, String flow) {
        GMtmhHQ gMtmhHQIvfTYNl = QChIE25g.zDWsfFRp().ivfTYNl();
        Context context = getContext();
        gMtmhHQIvfTYNl.sMxPLer(context != null ? context.getApplicationContext() : null, customMessage, "MandatePostTxnActivity", flow);
    }

    private final void jMuFaJ(String txnId) {
        String umn;
        LNd998w lNd998w = this.mandateSource;
        MandatePostTransactionViewModel mandatePostTransactionViewModel = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            lNd998w = null;
        }
        Objects.toString(lNd998w);
        LNd998w lNd998w2 = this.mandateSource;
        if (lNd998w2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            lNd998w2 = null;
        }
        if (lNd998w2 == LNd998w.COLLECT) {
            MandatePostTransactionViewModel mandatePostTransactionViewModel2 = this.postTxnViewModel;
            if (mandatePostTransactionViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                mandatePostTransactionViewModel2 = null;
            }
            CreateMandateUiModelPlugin createMandateUiModelPluginN40GqHTQ = mandatePostTransactionViewModel2.n40GqHTQ();
            String umn2 = createMandateUiModelPluginN40GqHTQ != null ? createMandateUiModelPluginN40GqHTQ.getUmn() : null;
            if (umn2 == null || StringsKt.isBlank(umn2)) {
                return;
            }
            net.one97.paytm.pluginupi.eventflux.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp;
            gU39Hcg.uTIfLNK0();
            MandatePostTransactionViewModel mandatePostTransactionViewModel3 = this.postTxnViewModel;
            if (mandatePostTransactionViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
            } else {
                mandatePostTransactionViewModel = mandatePostTransactionViewModel3;
            }
            CreateMandateUiModelPlugin createMandateUiModelPluginN40GqHTQ2 = mandatePostTransactionViewModel.n40GqHTQ();
            if (createMandateUiModelPluginN40GqHTQ2 == null || (umn = createMandateUiModelPluginN40GqHTQ2.getUmn()) == null) {
                umn = "";
            }
            if (txnId == null) {
                txnId = "";
            }
            gU39Hcg.qLLw0g(gU39Hcg.aXYSYCVY(umn, txnId));
        }
    }

    public static final void k3ZBqHt3(AAnYcst aAnYcst, View view) {
        MandateConfirmationViewModel mandateConfirmationViewModel = aAnYcst.mandateConfirmationViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateConfirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        mandateConfirmationViewModel.hLnhOuCL();
        FragmentActivity activity = aAnYcst.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final AXWzg4r l9JoL() {
        return new AXWzg4r();
    }

    public static final void m4NIP(AAnYcst aAnYcst, View view) {
        MandatePostTransactionViewModel mandatePostTransactionViewModel = aAnYcst.postTxnViewModel;
        if (mandatePostTransactionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
            mandatePostTransactionViewModel = null;
        }
        mandatePostTransactionViewModel.bbHLTg0("action_view_qr");
    }

    public static final void oUtADv(AAnYcst aAnYcst, View view) {
        XbU7b.Companion companion = XbU7b.INSTANCE;
        MandatePostTransactionViewModel mandatePostTransactionViewModel = aAnYcst.postTxnViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        if (mandatePostTransactionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
            mandatePostTransactionViewModel = null;
        }
        MandateItem mandateItemUeK9oLv = mandatePostTransactionViewModel.ueK9oLv();
        FragmentManager childFragmentManager = aAnYcst.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        companion.eszJ2B0a(mandateItemUeK9oLv, childFragmentManager);
        MandateConfirmationViewModel mandateConfirmationViewModel2 = aAnYcst.mandateConfirmationViewModel;
        if (mandateConfirmationViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateConfirmationViewModel");
        } else {
            mandateConfirmationViewModel = mandateConfirmationViewModel2;
        }
        mandateConfirmationViewModel.mam7B();
        aAnYcst.ag50RLn1();
    }

    public static final void ot8ywK(AAnYcst aAnYcst, View view) {
        aAnYcst.hKDYFgjB();
    }

    private final void pI1P8L2() {
        String string;
        nixfT0().llViewPassbook.setOnClickListener(new View.OnClickListener() { // from class: Xo.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.upi.transaction.mandate.view.AAnYcst.qxaeMne0(this.njNibPNp, view);
            }
        });
        nixfT0().tvMakePayment.setOnClickListener(new View.OnClickListener() { // from class: Xo.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.upi.transaction.mandate.view.AAnYcst.ot8ywK(this.njNibPNp, view);
            }
        });
        nixfT0().ivMakePaymentArrow.setOnClickListener(new View.OnClickListener() { // from class: Xo.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.upi.transaction.mandate.view.AAnYcst.aI4k8(this.njNibPNp, view);
            }
        });
        nixfT0().tvViewQr.setOnClickListener(new View.OnClickListener() { // from class: Xo.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.upi.transaction.mandate.view.AAnYcst.m4NIP(this.njNibPNp, view);
            }
        });
        nixfT0().llNeedHelp.setOnClickListener(new View.OnClickListener() { // from class: Xo.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.upi.transaction.mandate.view.AAnYcst.xpUQKT(this.njNibPNp, view);
            }
        });
        nixfT0().ivBackArrow.setOnClickListener(new View.OnClickListener() { // from class: Xo.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.upi.transaction.mandate.view.AAnYcst.k3ZBqHt3(this.njNibPNp, view);
            }
        });
        TextView textView = nixfT0().amountInWords;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        CreateMandateUiModelPlugin createMandateUiModelPlugin2 = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        if (Intrinsics.areEqual(createMandateUiModelPlugin.getMandateConfirmationUiModel().getAmountRule(), "MAX")) {
            int i10 = Gyx10a.mt_amount_in_words_placeholder;
            CreateMandateUiModelPlugin createMandateUiModelPlugin3 = this.createMandateData;
            if (createMandateUiModelPlugin3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin3 = null;
            }
            string = getString(i10, net.one97.paytm.upi.common.util.AAnYcst.aXYSYCVY(createMandateUiModelPlugin3.getAmount()));
            Intrinsics.checkNotNull(string);
        } else {
            String string2 = getString(Gyx10a.upi_mandate_upto);
            int i11 = Gyx10a.mt_amount_in_words_placeholder;
            CreateMandateUiModelPlugin createMandateUiModelPlugin4 = this.createMandateData;
            if (createMandateUiModelPlugin4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin4 = null;
            }
            string = string2 + " " + getString(i11, net.one97.paytm.upi.common.util.AAnYcst.aXYSYCVY(createMandateUiModelPlugin4.getAmount()));
        }
        textView.setText(string);
        nixfT0().viewDetailsTextView.setOnClickListener(new View.OnClickListener() { // from class: Xo.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                net.one97.paytm.upi.transaction.mandate.view.AAnYcst.oUtADv(this.njNibPNp, view);
            }
        });
        TextView uptoPlaceHolder = nixfT0().uptoPlaceHolder;
        Intrinsics.checkNotNullExpressionValue(uptoPlaceHolder, "uptoPlaceHolder");
        CreateMandateUiModelPlugin createMandateUiModelPlugin5 = this.createMandateData;
        if (createMandateUiModelPlugin5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
        } else {
            createMandateUiModelPlugin2 = createMandateUiModelPlugin5;
        }
        ExtensionsKt.c1pvtY(uptoPlaceHolder, Intrinsics.areEqual(createMandateUiModelPlugin2.getMandateConfirmationUiModel().getAmountRule(), "MAX"));
        TextView tvImportantLabel = nixfT0().tvImportantLabel;
        Intrinsics.checkNotNullExpressionValue(tvImportantLabel, "tvImportantLabel");
        ExtensionsKt.rtsRj(tvImportantLabel, net.one97.paytm.upi.Lx1jI.upi_ic_important);
        nixfT0().tvTxnDate.setText(ZTkvew3.oyaOvpOs());
    }

    public static final void qxaeMne0(AAnYcst aAnYcst, View view) {
        MandateConfirmationViewModel mandateConfirmationViewModel = aAnYcst.mandateConfirmationViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateConfirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        mandateConfirmationViewModel.rJf1uA1G();
        Context context = aAnYcst.getContext();
        if (context != null) {
            UpiUtilsKT.eszJ2B0a.tV9jQB5(context);
        }
        FragmentActivity activity = aAnYcst.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void r3XKhbvb() {
        Application application;
        FragmentActivity activity = getActivity();
        if (activity == null || (application = activity.getApplication()) == null) {
            return;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.postTxnViewModel = (MandatePostTransactionViewModel) new KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(MandatePostTransactionViewModel.class);
        this.mandateConfirmationViewModel = (MandateConfirmationViewModel) new KpPYc30(this, new W7Cnq5(application)).eszJ2B0a(MandateConfirmationViewModel.class);
        this.pendingMandatePagerItemViewModel = (PendingMandatePagerItemViewModel) new KpPYc30(this).eszJ2B0a(PendingMandatePagerItemViewModel.class);
        MandateConfirmationViewModel mandateConfirmationViewModel = this.mandateConfirmationViewModel;
        MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateConfirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        LNd998w lNd998w = this.mandateSource;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            lNd998w = null;
        }
        mandateConfirmationViewModel.um2Aw(lNd998w);
        MandatePostTransactionViewModel mandatePostTransactionViewModel = this.postTxnViewModel;
        if (mandatePostTransactionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
            mandatePostTransactionViewModel = null;
        }
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin2 = this.createMandateStatus;
        if (mandateDefaultResponseModelPlugin2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateStatus");
        } else {
            mandateDefaultResponseModelPlugin = mandateDefaultResponseModelPlugin2;
        }
        mandatePostTransactionViewModel.mO2eijT(createMandateUiModelPlugin, mandateDefaultResponseModelPlugin);
    }

    private final void xUx1Ru(UpiSinglePspBankAccount defaultBank) {
        Oo.MY3jR mY3jR = Oo.MY3jR.eszJ2B0a;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        MandateItem mandateItemOZ7qYn = mY3jR.oZ7qYn(createMandateUiModelPlugin.getMandateConfirmationUiModel(), defaultBank);
        net.one97.paytm.pluginupi.common.model.transaction.QChIE25g qChIE25gZPJpxWz = mY3jR.zPJpxWz(mandateItemOZ7qYn);
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel2 = this.pendingMandatePagerItemViewModel;
        if (pendingMandatePagerItemViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingMandatePagerItemViewModel");
            pendingMandatePagerItemViewModel2 = null;
        }
        pendingMandatePagerItemViewModel2.hk3cm(mandateItemOZ7qYn);
        PendingMandatePagerItemViewModel pendingMandatePagerItemViewModel3 = this.pendingMandatePagerItemViewModel;
        if (pendingMandatePagerItemViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pendingMandatePagerItemViewModel");
        } else {
            pendingMandatePagerItemViewModel = pendingMandatePagerItemViewModel3;
        }
        pendingMandatePagerItemViewModel.vZ7b2(qChIE25gZPJpxWz, defaultBank);
    }

    public static final void xpUQKT(AAnYcst aAnYcst, View view) {
        aAnYcst.vpxfL5();
        MandateConfirmationViewModel mandateConfirmationViewModel = aAnYcst.mandateConfirmationViewModel;
        MandatePostTransactionViewModel mandatePostTransactionViewModel = null;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateConfirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        mandateConfirmationViewModel.kD6QDVn();
        MandatePostTransactionViewModel mandatePostTransactionViewModel2 = aAnYcst.postTxnViewModel;
        if (mandatePostTransactionViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
        } else {
            mandatePostTransactionViewModel = mandatePostTransactionViewModel2;
        }
        YcaGN ycaGNP5ixf7A = mandatePostTransactionViewModel.p5ixf7A(aAnYcst.nixfT0().tvScheduleStatusTitle.getText().toString());
        net.one97.paytm.upi.transaction.common.models.N1vNRFSd n1vNRFSd = new net.one97.paytm.upi.transaction.common.models.N1vNRFSd();
        n1vNRFSd.setIssueText("UPI");
        n1vNRFSd.setId(1000517);
        FragmentActivity activity = aAnYcst.getActivity();
        if (activity != null) {
            QChIE25g.zDWsfFRp().ivfTYNl().wZvYQ(activity, ycaGNP5ixf7A, n1vNRFSd);
        }
    }

    public static final void yhHcx(AAnYcst aAnYcst, View view) {
        FragmentActivity activity = aAnYcst.getActivity();
        MandatePostTransactionViewModel mandatePostTransactionViewModel = aAnYcst.postTxnViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        if (mandatePostTransactionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
            mandatePostTransactionViewModel = null;
        }
        CreateMandateUiModelPlugin createMandateUiModelPluginN40GqHTQ = mandatePostTransactionViewModel.n40GqHTQ();
        ZTkvew3.dUI84(activity, "mandate_umn", createMandateUiModelPluginN40GqHTQ != null ? createMandateUiModelPluginN40GqHTQ.getUmn() : null);
        ExtensionsKt.z3luKc(aAnYcst, aAnYcst.getString(Gyx10a.umn_copy_msg), 0, 2, null);
        MandateConfirmationViewModel mandateConfirmationViewModel2 = aAnYcst.mandateConfirmationViewModel;
        if (mandateConfirmationViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateConfirmationViewModel");
        } else {
            mandateConfirmationViewModel = mandateConfirmationViewModel2;
        }
        mandateConfirmationViewModel.c8t6q();
    }

    public static final Unit yx4qN1St(Ho.MY3jR mY3jR) {
        if (C2070AAnYcst.aXYSYCVY[mY3jR.eLbhX59K().ordinal()] != 1) {
            O0DWnU.aXYSYCVY("PaytmTrace", "Forgot Mpin Error");
        }
        return Unit.INSTANCE;
    }

    public static final Unit zLvhw(AAnYcst aAnYcst, Ho.MY3jR mY3jR) {
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        Ho.MY3jR.AAnYcst aAnYcstELbhX59K = mY3jR != null ? mY3jR.eLbhX59K() : null;
        if ((aAnYcstELbhX59K == null ? -1 : C2070AAnYcst.aXYSYCVY[aAnYcstELbhX59K.ordinal()]) == 1) {
            MandateConfirmationViewModel mandateConfirmationViewModel2 = aAnYcst.mandateConfirmationViewModel;
            if (mandateConfirmationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateConfirmationViewModel");
            } else {
                mandateConfirmationViewModel = mandateConfirmationViewModel2;
            }
            UpiSinglePspBankAccount upiSinglePspBankAccount = mandateConfirmationViewModel.get_defaultBank();
            if (upiSinglePspBankAccount != null) {
                aAnYcst.yuVF0a(upiSinglePspBankAccount);
            }
        }
        return Unit.INSTANCE;
    }

    private final void zqnm7T() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("create_mandate_data") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.view.model.CreateMandateUiModelPlugin");
        this.createMandateData = (CreateMandateUiModelPlugin) serializable;
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable("create_mandate_response_model") : null;
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateDefaultResponseModelPlugin");
        this.createMandateStatus = (MandateDefaultResponseModelPlugin) serializable2;
        Bundle arguments3 = getArguments();
        Serializable serializable3 = arguments3 != null ? arguments3.getSerializable("mandate_source") : null;
        Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.constants.MandateSource");
        this.mandateSource = (LNd998w) serializable3;
    }

    public final void aDOYv() {
        String string;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        LNd998w lNd998w = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        UpdateInfo updateInfo = createMandateUiModelPlugin.getUpdateInfo();
        Lx1jI update = updateInfo != null ? updateInfo.getUpdate() : null;
        TextView textView = nixfT0().tvScheduleStatusTitle;
        int i10 = update == null ? -1 : C2070AAnYcst.zDWsfFRp[update.ordinal()];
        if (i10 == -1) {
            LNd998w lNd998w2 = this.mandateSource;
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                lNd998w2 = null;
            }
            if (lNd998w2 == LNd998w.PAYEE_UPDATE) {
                string = getString(Gyx10a.upi_update_mandate_failure_msg);
            } else {
                LNd998w lNd998w3 = this.mandateSource;
                if (lNd998w3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                } else {
                    lNd998w = lNd998w3;
                }
                string = lNd998w == LNd998w.COLLECT_AUTH ? getString(Gyx10a.mandate_upi_payment_failed) : getString(Gyx10a.upi_create_mandate_failure_msg);
            }
        } else if (i10 == 1) {
            string = getString(Gyx10a.upi_pause_mandate_failure_msg);
        } else if (i10 == 2) {
            string = getString(Gyx10a.upi_resume_mandate_failure_msg);
        } else if (i10 == 3) {
            string = getString(Gyx10a.upi_cancel_mandate_failure_msg);
        } else if (i10 != 4) {
            LNd998w lNd998w4 = this.mandateSource;
            if (lNd998w4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                lNd998w4 = null;
            }
            if (lNd998w4 == LNd998w.PAYEE_UPDATE) {
                string = getString(Gyx10a.upi_update_mandate_failure_msg);
            } else {
                LNd998w lNd998w5 = this.mandateSource;
                if (lNd998w5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                } else {
                    lNd998w = lNd998w5;
                }
                string = lNd998w == LNd998w.COLLECT_AUTH ? getString(Gyx10a.mandate_upi_payment_failed) : getString(Gyx10a.upi_create_mandate_failure_msg);
            }
        } else {
            string = getString(Gyx10a.upi_update_mandate_failure_msg);
        }
        textView.setText(string);
    }

    public final Intent aIDER(String status, String responseCode, String bankRRn, String txnId) {
        Intent intent = new Intent();
        intent.putExtra("Status", status);
        intent.putExtra("responseCode", responseCode);
        intent.putExtra("ApprovalRefNo", bankRRn);
        intent.putExtra("txnId", txnId);
        intent.setFlags(33554432);
        O0DWnU.eszJ2B0a("mandate_result", "Status: " + status + " \n responseCode: " + responseCode + " \n bankRRn: " + bankRRn + " \n txnId: " + txnId);
        return intent;
    }

    public final void ag50RLn1() {
        String status;
        String status2;
        String status3;
        String status4;
        MandatePostTransactionViewModel mandatePostTransactionViewModel = this.postTxnViewModel;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = null;
        if (mandatePostTransactionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
            mandatePostTransactionViewModel = null;
        }
        String str = mandatePostTransactionViewModel.pRC4y().getMandateConfirmationUiModel().isIPOTxn() ? "/IPO_create_post-transaction" : "/Automatic_Payment_create_post-transaction";
        LNd998w lNd998w = this.mandateSource;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            lNd998w = null;
        }
        int i10 = C2070AAnYcst.eszJ2B0a[lNd998w.ordinal()];
        if (i10 == 1) {
            Context contextRequireContext = requireContext();
            MandatePostTransactionViewModel mandatePostTransactionViewModel2 = this.postTxnViewModel;
            if (mandatePostTransactionViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                mandatePostTransactionViewModel2 = null;
            }
            PostTransactionUiModelPlugin postTransactionUiModelPlugin = (PostTransactionUiModelPlugin) mandatePostTransactionViewModel2.vZ7b2().getValue();
            String str2 = (postTransactionUiModelPlugin == null || (status = postTransactionUiModelPlugin.getStatus()) == null) ? "" : status;
            CreateMandateUiModelPlugin createMandateUiModelPlugin2 = this.createMandateData;
            if (createMandateUiModelPlugin2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin2 = null;
            }
            String payeeAccountVpa = createMandateUiModelPlugin2.getPayeeAccountVpa();
            String str3 = payeeAccountVpa == null ? "" : payeeAccountVpa;
            CreateMandateUiModelPlugin createMandateUiModelPlugin3 = this.createMandateData;
            if (createMandateUiModelPlugin3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            } else {
                createMandateUiModelPlugin = createMandateUiModelPlugin3;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext, "/Automatic_Payment_Collect_Creation", "Create_post_transaction_view_details_label", str2, "", "", str3, createMandateUiModelPlugin.getAmount(), str, "TPAP_UPI");
            return;
        }
        if (i10 == 2) {
            Context contextRequireContext2 = requireContext();
            MandatePostTransactionViewModel mandatePostTransactionViewModel3 = this.postTxnViewModel;
            if (mandatePostTransactionViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                mandatePostTransactionViewModel3 = null;
            }
            PostTransactionUiModelPlugin postTransactionUiModelPlugin2 = (PostTransactionUiModelPlugin) mandatePostTransactionViewModel3.vZ7b2().getValue();
            String str4 = (postTransactionUiModelPlugin2 == null || (status2 = postTransactionUiModelPlugin2.getStatus()) == null) ? "" : status2;
            CreateMandateUiModelPlugin createMandateUiModelPlugin4 = this.createMandateData;
            if (createMandateUiModelPlugin4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin4 = null;
            }
            String payeeAccountVpa2 = createMandateUiModelPlugin4.getPayeeAccountVpa();
            String str5 = payeeAccountVpa2 == null ? "" : payeeAccountVpa2;
            CreateMandateUiModelPlugin createMandateUiModelPlugin5 = this.createMandateData;
            if (createMandateUiModelPlugin5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            } else {
                createMandateUiModelPlugin = createMandateUiModelPlugin5;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext2, "/Automatic_Payment_Intent_Creation", "Create_post_transaction_view_details_label", str4, "", "", str5, createMandateUiModelPlugin.getAmount(), str, "TPAP_UPI");
            return;
        }
        if (i10 == 3) {
            Context contextRequireContext3 = requireContext();
            MandatePostTransactionViewModel mandatePostTransactionViewModel4 = this.postTxnViewModel;
            if (mandatePostTransactionViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                mandatePostTransactionViewModel4 = null;
            }
            PostTransactionUiModelPlugin postTransactionUiModelPlugin3 = (PostTransactionUiModelPlugin) mandatePostTransactionViewModel4.vZ7b2().getValue();
            String str6 = (postTransactionUiModelPlugin3 == null || (status3 = postTransactionUiModelPlugin3.getStatus()) == null) ? "" : status3;
            CreateMandateUiModelPlugin createMandateUiModelPlugin6 = this.createMandateData;
            if (createMandateUiModelPlugin6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin6 = null;
            }
            String payeeAccountVpa3 = createMandateUiModelPlugin6.getPayeeAccountVpa();
            String str7 = payeeAccountVpa3 == null ? "" : payeeAccountVpa3;
            CreateMandateUiModelPlugin createMandateUiModelPlugin7 = this.createMandateData;
            if (createMandateUiModelPlugin7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            } else {
                createMandateUiModelPlugin = createMandateUiModelPlugin7;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext3, "/Automatic_Payment_Collect_Execution", "Create_post_transaction_view_details_label", str6, "", "", str7, createMandateUiModelPlugin.getAmount(), str, "TPAP_UPI");
            return;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            Context contextRequireContext4 = requireContext();
            MandatePostTransactionViewModel mandatePostTransactionViewModel5 = this.postTxnViewModel;
            if (mandatePostTransactionViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                mandatePostTransactionViewModel5 = null;
            }
            PostTransactionUiModelPlugin postTransactionUiModelPlugin4 = (PostTransactionUiModelPlugin) mandatePostTransactionViewModel5.vZ7b2().getValue();
            String str8 = (postTransactionUiModelPlugin4 == null || (status4 = postTransactionUiModelPlugin4.getStatus()) == null) ? "" : status4;
            CreateMandateUiModelPlugin createMandateUiModelPlugin8 = this.createMandateData;
            if (createMandateUiModelPlugin8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin8 = null;
            }
            String payeeAccountVpa4 = createMandateUiModelPlugin8.getPayeeAccountVpa();
            String str9 = payeeAccountVpa4 == null ? "" : payeeAccountVpa4;
            CreateMandateUiModelPlugin createMandateUiModelPlugin9 = this.createMandateData;
            if (createMandateUiModelPlugin9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            } else {
                createMandateUiModelPlugin = createMandateUiModelPlugin9;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext4, "/Automatic_Payment_Collect_Update", "Create_post_transaction_view_details_label", str8, "", "", str9, createMandateUiModelPlugin.getAmount(), str, "TPAP_UPI");
        }
    }

    public final void b2Rm3GCi(PostTransactionUiModelPlugin baseUpiResponse) {
        hYBrF("UPI_REPONSE - " + baseUpiResponse.getRespCode() + " + TXN_ID - " + baseUpiResponse.getSeqNo() + " +amount - " + baseUpiResponse.getAmount() + " + payerVPA  - " + baseUpiResponse.getPayerVpa() + "+ payeeVPA  - " + baseUpiResponse.getPayeeAccountVpa(), "salt_data");
    }

    public final void bbm3Ae8Q() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finishAndRemoveTask();
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x016f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0181  */
    /* JADX WARN: Code duplicated, block: B:57:0x0262  */
    public final void bglEEIR(PostTransactionUiModelPlugin postTxnUiModel) {
        String strIsAmountLimit;
        if (Intrinsics.areEqual(postTxnUiModel.getCategory(), SDKConstants.P2M)) {
            String status = postTxnUiModel.getStatus();
            Hj.MY3jR mY3jR = Hj.MY3jR.PENDING;
            if (Intrinsics.areEqual(status, mY3jR.getType())) {
                Group viewDetailsGroup = nixfT0().viewDetailsGroup;
                Intrinsics.checkNotNullExpressionValue(viewDetailsGroup, "viewDetailsGroup");
                ZKBAd.eszJ2B0a(viewDetailsGroup);
                TextView tvStatusDescription = nixfT0().tvStatusDescription;
                Intrinsics.checkNotNullExpressionValue(tvStatusDescription, "tvStatusDescription");
                ZKBAd.osx7Pl0E(tvStatusDescription);
                TextView tvImportantLabel = nixfT0().tvImportantLabel;
                Intrinsics.checkNotNullExpressionValue(tvImportantLabel, "tvImportantLabel");
                ZKBAd.osx7Pl0E(tvImportantLabel);
                h0P4LE(postTxnUiModel);
                hjl7J(postTxnUiModel);
                jMuFaJ(postTxnUiModel.getSeqNo());
                if (postTxnUiModel.isPolling()) {
                    ProgressBar pbProgress = nixfT0().pbProgress;
                    Intrinsics.checkNotNullExpressionValue(pbProgress, "pbProgress");
                    ZKBAd.osx7Pl0E(pbProgress);
                    odQfI1(postTxnUiModel);
                    qCGxj(postTxnUiModel);
                } else {
                    qCGxj(postTxnUiModel);
                    qi41xwp(mY3jR, postTxnUiModel);
                    nixfT0().ivStatusIcon.setImageResource(net.one97.paytm.upi.Lx1jI.ic_pending_copy);
                    ProgressBar pbProgress2 = nixfT0().pbProgress;
                    Intrinsics.checkNotNullExpressionValue(pbProgress2, "pbProgress");
                    ZKBAd.eszJ2B0a(pbProgress2);
                    nixfT0().tvStatusDescription.setText(getString(Gyx10a.upi_create_mandate_p2m_pending_desc, postTxnUiModel.getPayerBankName()));
                    ydWkWRd(postTxnUiModel);
                }
            } else {
                Hj.MY3jR mY3jR2 = Hj.MY3jR.FAILURE;
                if (Intrinsics.areEqual(status, mY3jR2.getType())) {
                    Group viewDetailsGroup2 = nixfT0().viewDetailsGroup;
                    Intrinsics.checkNotNullExpressionValue(viewDetailsGroup2, "viewDetailsGroup");
                    ZKBAd.eszJ2B0a(viewDetailsGroup2);
                    vxViW(postTxnUiModel);
                    nixfT0().ivStatusIcon.setImageResource(net.one97.paytm.upi.Lx1jI.upi_txn_failed);
                    ProgressBar pbProgress3 = nixfT0().pbProgress;
                    Intrinsics.checkNotNullExpressionValue(pbProgress3, "pbProgress");
                    ZKBAd.eszJ2B0a(pbProgress3);
                    qi41xwp(mY3jR2, postTxnUiModel);
                    TextView tvImportantLabel2 = nixfT0().tvImportantLabel;
                    Intrinsics.checkNotNullExpressionValue(tvImportantLabel2, "tvImportantLabel");
                    ZKBAd.eszJ2B0a(tvImportantLabel2);
                    TextView tvStatusDescription2 = nixfT0().tvStatusDescription;
                    Intrinsics.checkNotNullExpressionValue(tvStatusDescription2, "tvStatusDescription");
                    ZKBAd.eszJ2B0a(tvStatusDescription2);
                    TextView upiPinIncorrectHeading = nixfT0().upiPinIncorrectHeading;
                    Intrinsics.checkNotNullExpressionValue(upiPinIncorrectHeading, "upiPinIncorrectHeading");
                    ZKBAd.osx7Pl0E(upiPinIncorrectHeading);
                    hjl7J(postTxnUiModel);
                    if (postTxnUiModel.getShowRetry()) {
                        nixfT0().upiPinIncorrectHeading.setText(getString(Gyx10a.mandate_the_upi_pin_entered_was_incorrect));
                    } else {
                        nixfT0().upiPinIncorrectHeading.setText(postTxnUiModel.getRespMessage());
                    }
                    ydWkWRd(postTxnUiModel);
                    jMuFaJ(postTxnUiModel.getSeqNo());
                } else {
                    Hj.MY3jR mY3jR3 = Hj.MY3jR.SUCCESS;
                    if (Intrinsics.areEqual(status, mY3jR3.getType())) {
                        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
                        if (createMandateUiModelPlugin == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                            createMandateUiModelPlugin = null;
                        }
                        UpdateInfo updateInfo = createMandateUiModelPlugin.getUpdateInfo();
                        if ((updateInfo != null ? updateInfo.getUpdate() : null) != null) {
                            Group viewDetailsGroup3 = nixfT0().viewDetailsGroup;
                            Intrinsics.checkNotNullExpressionValue(viewDetailsGroup3, "viewDetailsGroup");
                            ZKBAd.osx7Pl0E(viewDetailsGroup3);
                            mJ8rD82V(postTxnUiModel);
                            hjl7J(postTxnUiModel);
                            jMuFaJ(postTxnUiModel.getSeqNo());
                            nixfT0().ivStatusIcon.setImageResource(net.one97.paytm.upi.Lx1jI.ic_payment_success);
                            TextView tvViewQr = nixfT0().tvViewQr;
                            Intrinsics.checkNotNullExpressionValue(tvViewQr, "tvViewQr");
                            ZKBAd.eszJ2B0a(tvViewQr);
                            ProgressBar pbProgress4 = nixfT0().pbProgress;
                            Intrinsics.checkNotNullExpressionValue(pbProgress4, "pbProgress");
                            ZKBAd.eszJ2B0a(pbProgress4);
                            qi41xwp(mY3jR3, postTxnUiModel);
                            TextView tvImportantLabel3 = nixfT0().tvImportantLabel;
                            Intrinsics.checkNotNullExpressionValue(tvImportantLabel3, "tvImportantLabel");
                            ZKBAd.osx7Pl0E(tvImportantLabel3);
                            TextView tvStatusDescription3 = nixfT0().tvStatusDescription;
                            Intrinsics.checkNotNullExpressionValue(tvStatusDescription3, "tvStatusDescription");
                            ZKBAd.osx7Pl0E(tvStatusDescription3);
                            odQfI1(postTxnUiModel);
                            mr1fTNK();
                            ydWkWRd(postTxnUiModel);
                        } else {
                            CreateMandateUiModelPlugin createMandateUiModelPlugin2 = this.createMandateData;
                            if (createMandateUiModelPlugin2 == null) {
                                strIsAmountLimit = postTxnUiModel.isAmountLimit();
                                if (strIsAmountLimit == null && StringsKt.equals(strIsAmountLimit, "Y", true)) {
                                    mCGnzV2j();
                                } else {
                                    Group viewDetailsGroup4 = nixfT0().viewDetailsGroup;
                                    Intrinsics.checkNotNullExpressionValue(viewDetailsGroup4, "viewDetailsGroup");
                                    ZKBAd.osx7Pl0E(viewDetailsGroup4);
                                    mJ8rD82V(postTxnUiModel);
                                    hjl7J(postTxnUiModel);
                                    jMuFaJ(postTxnUiModel.getSeqNo());
                                    nixfT0().ivStatusIcon.setImageResource(net.one97.paytm.upi.Lx1jI.ic_payment_success);
                                    TextView tvViewQr2 = nixfT0().tvViewQr;
                                    Intrinsics.checkNotNullExpressionValue(tvViewQr2, "tvViewQr");
                                    ZKBAd.eszJ2B0a(tvViewQr2);
                                    ProgressBar pbProgress5 = nixfT0().pbProgress;
                                    Intrinsics.checkNotNullExpressionValue(pbProgress5, "pbProgress");
                                    ZKBAd.eszJ2B0a(pbProgress5);
                                    qi41xwp(mY3jR3, postTxnUiModel);
                                    TextView tvImportantLabel4 = nixfT0().tvImportantLabel;
                                    Intrinsics.checkNotNullExpressionValue(tvImportantLabel4, "tvImportantLabel");
                                    ZKBAd.osx7Pl0E(tvImportantLabel4);
                                    TextView tvStatusDescription4 = nixfT0().tvStatusDescription;
                                    Intrinsics.checkNotNullExpressionValue(tvStatusDescription4, "tvStatusDescription");
                                    ZKBAd.osx7Pl0E(tvStatusDescription4);
                                    odQfI1(postTxnUiModel);
                                    mr1fTNK();
                                    ydWkWRd(postTxnUiModel);
                                }
                            } else {
                                if (createMandateUiModelPlugin2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                                    createMandateUiModelPlugin2 = null;
                                }
                                if (!createMandateUiModelPlugin2.getMandateConfirmationUiModel().isDeferredTransaction()) {
                                    strIsAmountLimit = postTxnUiModel.isAmountLimit();
                                    if (strIsAmountLimit == null) {
                                    }
                                    Group viewDetailsGroup5 = nixfT0().viewDetailsGroup;
                                    Intrinsics.checkNotNullExpressionValue(viewDetailsGroup5, "viewDetailsGroup");
                                    ZKBAd.osx7Pl0E(viewDetailsGroup5);
                                    mJ8rD82V(postTxnUiModel);
                                    hjl7J(postTxnUiModel);
                                    jMuFaJ(postTxnUiModel.getSeqNo());
                                    nixfT0().ivStatusIcon.setImageResource(net.one97.paytm.upi.Lx1jI.ic_payment_success);
                                    TextView tvViewQr3 = nixfT0().tvViewQr;
                                    Intrinsics.checkNotNullExpressionValue(tvViewQr3, "tvViewQr");
                                    ZKBAd.eszJ2B0a(tvViewQr3);
                                    ProgressBar pbProgress6 = nixfT0().pbProgress;
                                    Intrinsics.checkNotNullExpressionValue(pbProgress6, "pbProgress");
                                    ZKBAd.eszJ2B0a(pbProgress6);
                                    qi41xwp(mY3jR3, postTxnUiModel);
                                    TextView tvImportantLabel5 = nixfT0().tvImportantLabel;
                                    Intrinsics.checkNotNullExpressionValue(tvImportantLabel5, "tvImportantLabel");
                                    ZKBAd.osx7Pl0E(tvImportantLabel5);
                                    TextView tvStatusDescription5 = nixfT0().tvStatusDescription;
                                    Intrinsics.checkNotNullExpressionValue(tvStatusDescription5, "tvStatusDescription");
                                    ZKBAd.osx7Pl0E(tvStatusDescription5);
                                    odQfI1(postTxnUiModel);
                                    mr1fTNK();
                                    ydWkWRd(postTxnUiModel);
                                }
                                mCGnzV2j();
                            }
                        }
                    }
                }
            }
        }
        eeNMl(postTxnUiModel);
        MandatePostTransactionViewModel mandatePostTransactionViewModel = this.postTxnViewModel;
        if (mandatePostTransactionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
            mandatePostTransactionViewModel = null;
        }
        String simpleName = AAnYcst.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        mandatePostTransactionViewModel.q621agW(postTxnUiModel, simpleName, "CAPTURE_DETAILED_EVENTS_FLOW");
        if (TextUtils.isEmpty(postTxnUiModel.getNote()) || StringsKt.equals(postTxnUiModel.getNote(), "NA", true)) {
            TextView tvNote = nixfT0().tvNote;
            Intrinsics.checkNotNullExpressionValue(tvNote, "tvNote");
            ZKBAd.eszJ2B0a(tvNote);
        } else {
            LNd998w lNd998w = this.mandateSource;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                lNd998w = null;
            }
            if (lNd998w != LNd998w.COLLECT) {
                LNd998w lNd998w2 = this.mandateSource;
                if (lNd998w2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                    lNd998w2 = null;
                }
                if (lNd998w2 != LNd998w.INTENT) {
                    TextView tvNote2 = nixfT0().tvNote;
                    Intrinsics.checkNotNullExpressionValue(tvNote2, "tvNote");
                    ZKBAd.eszJ2B0a(tvNote2);
                }
            }
            TextView tvNote3 = nixfT0().tvNote;
            Intrinsics.checkNotNullExpressionValue(tvNote3, "tvNote");
            ZKBAd.eszJ2B0a(tvNote3);
            nixfT0().tvNote.setText("\" " + postTxnUiModel.getNote() + " \"");
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(Gyx10a.rs_str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{VVpVRy.ceTXybVl(postTxnUiModel.getAmount())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        VVpVRy.bzHsCEa(str, nixfT0().tvAmount);
        TextView textView = nixfT0().tvPayeeName;
        String string2 = getString(Gyx10a.upi_direction_to);
        String payeeAccountName = postTxnUiModel.getPayeeAccountName();
        textView.setText(string2 + (payeeAccountName != null ? ZKBAd.dUI84(payeeAccountName) : null));
        nixfT0().tvPayeeVpa.setText(getString(Gyx10a.upi_address_value, postTxnUiModel.getPayeeAccountVpa()));
        if (TextUtils.isEmpty(postTxnUiModel.getRrn())) {
            return;
        }
        nixfT0().tvUPIRef.setText(getString(Gyx10a.upi_reference_num, postTxnUiModel.getRrn()));
    }

    public final void eeNMl(PostTransactionUiModelPlugin baseUpiResponse) {
        MandatePostTransactionViewModel mandatePostTransactionViewModel;
        String strEgsKh = UpiGTMLoader.pv6OM().egsKh();
        String respCode = baseUpiResponse.getRespCode();
        if (respCode != null) {
            Intrinsics.checkNotNull(strEgsKh);
            if (StringsKt.contains$default((CharSequence) strEgsKh, (CharSequence) respCode, false, 2, (Object) null)) {
                MandatePostTransactionViewModel mandatePostTransactionViewModel2 = this.postTxnViewModel;
                if (mandatePostTransactionViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                    mandatePostTransactionViewModel = null;
                } else {
                    mandatePostTransactionViewModel = mandatePostTransactionViewModel2;
                }
                String seqNo = baseUpiResponse.getSeqNo();
                String respCode2 = baseUpiResponse.getRespCode();
                String npicTrust = baseUpiResponse.getNpicTrust();
                if (npicTrust == null) {
                    npicTrust = "";
                }
                mandatePostTransactionViewModel.hdY4U1I(seqNo, respCode2, npicTrust, baseUpiResponse.getAmount(), baseUpiResponse.getPayerVpa(), baseUpiResponse.getPayeeAccountVpa());
                b2Rm3GCi(baseUpiResponse);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    /* JADX WARN: Code duplicated, block: B:25:0x008c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x0095  */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    public final void fHcjTPEy() {
        LNd998w lNd998w;
        String string;
        LNd998w lNd998w2 = null;
        nixfT0().ivStatusIcon.setImageDrawable(null);
        Group viewDetailsGroup = nixfT0().viewDetailsGroup;
        Intrinsics.checkNotNullExpressionValue(viewDetailsGroup, "viewDetailsGroup");
        ZKBAd.eszJ2B0a(viewDetailsGroup);
        TextView tvStatusDescription = nixfT0().tvStatusDescription;
        Intrinsics.checkNotNullExpressionValue(tvStatusDescription, "tvStatusDescription");
        ZKBAd.osx7Pl0E(tvStatusDescription);
        TextView tvImportantLabel = nixfT0().tvImportantLabel;
        Intrinsics.checkNotNullExpressionValue(tvImportantLabel, "tvImportantLabel");
        ZKBAd.osx7Pl0E(tvImportantLabel);
        MandatePostTransactionViewModel mandatePostTransactionViewModel = this.postTxnViewModel;
        if (mandatePostTransactionViewModel == null) {
            TextView textView = nixfT0().tvScheduleStatusTitle;
            lNd998w = this.mandateSource;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            } else {
                lNd998w2 = lNd998w;
            }
            if (lNd998w2 == LNd998w.PAYEE_UPDATE) {
                string = getString(Gyx10a.upi_update_mandate_processing_msg);
            } else {
                string = getString(Gyx10a.upi_create_mandate_processing_msg);
            }
            textView.setText(string);
        } else {
            if (mandatePostTransactionViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                mandatePostTransactionViewModel = null;
            }
            if (mandatePostTransactionViewModel.pRC4y() == null) {
                TextView textView2 = nixfT0().tvScheduleStatusTitle;
                lNd998w = this.mandateSource;
                if (lNd998w == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                } else {
                    lNd998w2 = lNd998w;
                }
                if (lNd998w2 == LNd998w.PAYEE_UPDATE) {
                    string = getString(Gyx10a.upi_update_mandate_processing_msg);
                } else {
                    string = getString(Gyx10a.upi_create_mandate_processing_msg);
                }
                textView2.setText(string);
            } else {
                MandatePostTransactionViewModel mandatePostTransactionViewModel2 = this.postTxnViewModel;
                if (mandatePostTransactionViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                    mandatePostTransactionViewModel2 = null;
                }
                if (mandatePostTransactionViewModel2.pRC4y().getMandateConfirmationUiModel().isIPOTxn()) {
                    TextView textView3 = nixfT0().tvScheduleStatusTitle;
                    LNd998w lNd998w3 = this.mandateSource;
                    if (lNd998w3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                    } else {
                        lNd998w2 = lNd998w3;
                    }
                    textView3.setText(lNd998w2 == LNd998w.PAYEE_UPDATE ? getString(Gyx10a.ipo_upi_update_mandate_processing_msg) : getString(Gyx10a.ipo_upi_create_mandate_processing_msg));
                } else {
                    TextView textView4 = nixfT0().tvScheduleStatusTitle;
                    lNd998w = this.mandateSource;
                    if (lNd998w == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                    } else {
                        lNd998w2 = lNd998w;
                    }
                    if (lNd998w2 == LNd998w.PAYEE_UPDATE) {
                        string = getString(Gyx10a.upi_update_mandate_processing_msg);
                    } else {
                        string = getString(Gyx10a.upi_create_mandate_processing_msg);
                    }
                    textView4.setText(string);
                }
            }
        }
        ProgressBar pbProgress = nixfT0().pbProgress;
        Intrinsics.checkNotNullExpressionValue(pbProgress, "pbProgress");
        ZKBAd.osx7Pl0E(pbProgress);
        nixfT0().tvStatusDescription.setText(getString(Gyx10a.mandate_important_note));
    }

    public final String gPR8wSDL(String endDate) {
        try {
            String string = getString(Gyx10a.ipo_post_txn_imp_message, endDate);
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception unused) {
            String string2 = getString(Gyx10a.ipo_post_txn_imp_message_without_date);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
    }

    public final void gQPRgpV() {
        String string;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        UpdateInfo updateInfo = createMandateUiModelPlugin.getUpdateInfo();
        Lx1jI update = updateInfo != null ? updateInfo.getUpdate() : null;
        int i10 = update == null ? -1 : C2070AAnYcst.zDWsfFRp[update.ordinal()];
        if (i10 == 1) {
            string = getString(Gyx10a.mandate_pause_imp_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (i10 == 2) {
            string = getString(Gyx10a.mandate_resume_imp_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (i10 == 3) {
            string = getString(Gyx10a.mandate_cancel_imp_message_post_txn);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (i10 != 4) {
            string = getString(Gyx10a.mandate_important_note);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = getString(Gyx10a.mandate_important_note);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        nixfT0().tvStatusDescription.setText(string);
    }

    public final void gVPJ4(final Hj.MY3jR statusType, final PostTransactionUiModelPlugin baseUpiResponse) {
        if (baseUpiResponse == null || baseUpiResponse.isQRScanRequest()) {
            return;
        }
        LNd998w lNd998w = this.mandateSource;
        LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            lNd998w = null;
        }
        LNd998w lNd998w3 = LNd998w.INTENT;
        if (lNd998w != lNd998w3) {
            LNd998w lNd998w4 = this.mandateSource;
            if (lNd998w4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            } else {
                lNd998w2 = lNd998w4;
            }
            if (lNd998w2 == lNd998w3) {
                o5jRF(statusType, baseUpiResponse);
                return;
            }
            return;
        }
        AXWzg4r aXWzg4rKNsovV = kNsovV();
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        String payeeName = createMandateUiModelPlugin.getMandateConfirmationUiModel().getPayeeName();
        if (payeeName == null) {
            payeeName = "Merchant";
        }
        aXWzg4rKNsovV.awwDYus(payeeName);
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || !isAdded() || kNsovV().isAdded() || kNsovV().isVisible()) {
            return;
        }
        kNsovV().nZA6mbkU(new DialogInterface.OnDismissListener() { // from class: Xo.GU39Hcg
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                net.one97.paytm.upi.transaction.mandate.view.AAnYcst.bdisc7a(this.njNibPNp, statusType, baseUpiResponse, dialogInterface);
            }
        });
        AXWzg4r.eKMa02P(kNsovV(), getChildFragmentManager(), null, 2, null);
    }

    public final void h0P4LE(PostTransactionUiModelPlugin postTxnUiModel) {
        if (this.mandateConfirmationViewModel == null || !postTxnUiModel.m1isIpoTxn()) {
            ybuvckV();
        } else {
            pkC1aPfm();
        }
    }

    public final void hjl7J(final PostTransactionUiModelPlugin postTxnUiModel) {
        FragmentMandatePosttxnBinding fragmentMandatePosttxnBindingNixfT0 = nixfT0();
        String rrn = postTxnUiModel.getRrn();
        if (rrn == null || StringsKt.isBlank(rrn)) {
            Group groupRRN = fragmentMandatePosttxnBindingNixfT0.groupRRN;
            Intrinsics.checkNotNullExpressionValue(groupRRN, "groupRRN");
            ZKBAd.eszJ2B0a(groupRRN);
        } else {
            fragmentMandatePosttxnBindingNixfT0.tvRRN.setText(getString(Gyx10a.mandate_post_txn_rrn, postTxnUiModel.getRrn()));
            fragmentMandatePosttxnBindingNixfT0.tvRRNCopy.setOnClickListener(new View.OnClickListener() { // from class: Xo.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    net.one97.paytm.upi.transaction.mandate.view.AAnYcst.fXhhr6w(this.njNibPNp, postTxnUiModel, view);
                }
            });
            Group groupRRN2 = fragmentMandatePosttxnBindingNixfT0.groupRRN;
            Intrinsics.checkNotNullExpressionValue(groupRRN2, "groupRRN");
            ZKBAd.osx7Pl0E(groupRRN2);
        }
        MandatePostTransactionViewModel mandatePostTransactionViewModel = this.postTxnViewModel;
        if (mandatePostTransactionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
            mandatePostTransactionViewModel = null;
        }
        if (mandatePostTransactionViewModel.n40GqHTQ() != null) {
            MandatePostTransactionViewModel mandatePostTransactionViewModel2 = this.postTxnViewModel;
            if (mandatePostTransactionViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                mandatePostTransactionViewModel2 = null;
            }
            CreateMandateUiModelPlugin createMandateUiModelPluginN40GqHTQ = mandatePostTransactionViewModel2.n40GqHTQ();
            String umn = createMandateUiModelPluginN40GqHTQ != null ? createMandateUiModelPluginN40GqHTQ.getUmn() : null;
            if (umn != null && !StringsKt.isBlank(umn)) {
                TextView textView = fragmentMandatePosttxnBindingNixfT0.tvUMN;
                int i10 = Gyx10a.mandate_post_txn_umn;
                MandatePostTransactionViewModel mandatePostTransactionViewModel3 = this.postTxnViewModel;
                if (mandatePostTransactionViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                    mandatePostTransactionViewModel3 = null;
                }
                CreateMandateUiModelPlugin createMandateUiModelPluginN40GqHTQ2 = mandatePostTransactionViewModel3.n40GqHTQ();
                textView.setText(getString(i10, createMandateUiModelPluginN40GqHTQ2 != null ? createMandateUiModelPluginN40GqHTQ2.getUmn() : null));
                fragmentMandatePosttxnBindingNixfT0.tvUMNCopy.setOnClickListener(new View.OnClickListener() { // from class: Xo.W7Cnq5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        net.one97.paytm.upi.transaction.mandate.view.AAnYcst.yhHcx(this.njNibPNp, view);
                    }
                });
                Group groupUMN = fragmentMandatePosttxnBindingNixfT0.groupUMN;
                Intrinsics.checkNotNullExpressionValue(groupUMN, "groupUMN");
                ZKBAd.osx7Pl0E(groupUMN);
                return;
            }
        }
        Group groupUMN2 = fragmentMandatePosttxnBindingNixfT0.groupUMN;
        Intrinsics.checkNotNullExpressionValue(groupUMN2, "groupUMN");
        ZKBAd.eszJ2B0a(groupUMN2);
    }

    public final void hmKWj3(String action, PostTransactionUiModelPlugin postTxnUiModel, String screenName) {
        Lx1jI update;
        Lx1jI update2;
        Context contextRequireContext = requireContext();
        String status = postTxnUiModel.getStatus();
        String str = status == null ? "" : status;
        String respMessage = postTxnUiModel.getRespMessage();
        String str2 = respMessage == null ? "" : respMessage;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        CreateMandateUiModelPlugin createMandateUiModelPlugin2 = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        String payeeAccountVpa = createMandateUiModelPlugin.getPayeeAccountVpa();
        String str3 = payeeAccountVpa == null ? "" : payeeAccountVpa;
        CreateMandateUiModelPlugin createMandateUiModelPlugin3 = this.createMandateData;
        if (createMandateUiModelPlugin3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin3 = null;
        }
        Qq2TyU2J.zDWsfFRp(contextRequireContext, "/Automatic_Payment_Section", action, str, str2, "", str3, createMandateUiModelPlugin3.getAmount(), screenName, "TPAP_UPI");
        if (zECWbFJ()) {
            CreateMandateUiModelPlugin createMandateUiModelPlugin4 = this.createMandateData;
            if (createMandateUiModelPlugin4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin4 = null;
            }
            UpdateInfo updateInfo = createMandateUiModelPlugin4.getUpdateInfo();
            String str4 = ZKBAd.dUI84((updateInfo == null || (update2 = updateInfo.getUpdate()) == null) ? null : update2.name()) + "_proceed_bottomsheet_clicked";
            String status2 = postTxnUiModel.getStatus();
            if (status2 == null) {
                status2 = "";
            }
            String respMessage2 = postTxnUiModel.getRespMessage();
            if (respMessage2 == null) {
                respMessage2 = "";
            }
            CreateMandateUiModelPlugin createMandateUiModelPlugin5 = this.createMandateData;
            if (createMandateUiModelPlugin5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin5 = null;
            }
            String payeeAccountVpa2 = createMandateUiModelPlugin5.getPayeeAccountVpa();
            String str5 = payeeAccountVpa2 == null ? "" : payeeAccountVpa2;
            CreateMandateUiModelPlugin createMandateUiModelPlugin6 = this.createMandateData;
            if (createMandateUiModelPlugin6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            } else {
                createMandateUiModelPlugin2 = createMandateUiModelPlugin6;
            }
            String amount = createMandateUiModelPlugin2.getAmount();
            yCg4C59z(str4, status2, respMessage2, "", str5, amount == null ? "" : amount);
            return;
        }
        CreateMandateUiModelPlugin createMandateUiModelPlugin7 = this.createMandateData;
        if (createMandateUiModelPlugin7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin7 = null;
        }
        UpdateInfo updateInfo2 = createMandateUiModelPlugin7.getUpdateInfo();
        String str6 = ZKBAd.dUI84((updateInfo2 == null || (update = updateInfo2.getUpdate()) == null) ? null : update.name()) + "_proceed_bottomsheet_clicked";
        String status3 = postTxnUiModel.getStatus();
        if (status3 == null) {
            status3 = "";
        }
        String respMessage3 = postTxnUiModel.getRespMessage();
        if (respMessage3 == null) {
            respMessage3 = "";
        }
        CreateMandateUiModelPlugin createMandateUiModelPlugin8 = this.createMandateData;
        if (createMandateUiModelPlugin8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin8 = null;
        }
        String payeeAccountVpa3 = createMandateUiModelPlugin8.getPayeeAccountVpa();
        String str7 = payeeAccountVpa3 == null ? "" : payeeAccountVpa3;
        CreateMandateUiModelPlugin createMandateUiModelPlugin9 = this.createMandateData;
        if (createMandateUiModelPlugin9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
        } else {
            createMandateUiModelPlugin2 = createMandateUiModelPlugin9;
        }
        String amount2 = createMandateUiModelPlugin2.getAmount();
        yCg4C59z(str6, status3, respMessage3, "", str7, amount2 == null ? "" : amount2);
    }

    @Override // Do.N1vNRFSd
    public void initViews() {
        zqnm7T();
        pI1P8L2();
        s6YWl();
        r3XKhbvb();
        observeViewModel();
        gqSXcI();
    }

    public final AXWzg4r kNsovV() {
        return (AXWzg4r) this.mMandateRedirectBottomSheet.getValue();
    }

    @Override // Do.N1vNRFSd
    public VI3TfJlk kizXFy() {
        FragmentMandatePosttxnBinding fragmentMandatePosttxnBindingInflate = FragmentMandatePosttxnBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentMandatePosttxnBindingInflate, "inflate(...)");
        return fragmentMandatePosttxnBindingInflate;
    }

    public final String lJbmTkk() {
        Lx1jI update;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        String strName = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        UpdateInfo updateInfo = createMandateUiModelPlugin.getUpdateInfo();
        if (updateInfo != null && (update = updateInfo.getUpdate()) != null) {
            strName = update.name();
        }
        return "/mt_ipo_mandate_payments_" + ZKBAd.dUI84(strName) + "_post-transaction";
    }

    public final void mCGnzV2j() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            DefferedMandatePostTransactionActivity.Companion companion = DefferedMandatePostTransactionActivity.INSTANCE;
            MandateDefaultResponseModelPlugin mandateDefaultResponseModelPlugin = this.createMandateStatus;
            LNd998w lNd998w = null;
            if (mandateDefaultResponseModelPlugin == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateStatus");
                mandateDefaultResponseModelPlugin = null;
            }
            CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
            if (createMandateUiModelPlugin == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin = null;
            }
            LNd998w lNd998w2 = this.mandateSource;
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            } else {
                lNd998w = lNd998w2;
            }
            companion.eszJ2B0a(activity, mandateDefaultResponseModelPlugin, createMandateUiModelPlugin, lNd998w);
            activity.finish();
        }
    }

    public final void mJ8rD82V(PostTransactionUiModelPlugin postTxnUiModel) {
        if (this.mandateConfirmationViewModel == null || !postTxnUiModel.m1isIpoTxn()) {
            rTaR0();
        } else {
            uQYm2Wum();
        }
    }

    public final void mr1fTNK() {
        Lx1jI update;
        int i10;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        UpdateInfo updateInfo = createMandateUiModelPlugin.getUpdateInfo();
        if (updateInfo == null || (update = updateInfo.getUpdate()) == null) {
            return;
        }
        int i11 = C2070AAnYcst.zDWsfFRp[update.ordinal()];
        if (i11 == 1) {
            i10 = net.one97.paytm.upi.Lx1jI.ic_mandate_pause_payment;
        } else if (i11 == 2) {
            i10 = net.one97.paytm.upi.Lx1jI.ic_mandate_resume_payment;
        } else if (i11 != 3) {
            i10 = i11 != 4 ? net.one97.paytm.upi.Lx1jI.ic_mandate_update_payment : net.one97.paytm.upi.Lx1jI.ic_mandate_update_payment;
        } else {
            i10 = net.one97.paytm.upi.Lx1jI.ic_mandate_cancel_payment;
        }
        nixfT0().ivStatusIcon.setImageResource(i10);
    }

    public final String nXpFZpm() {
        Lx1jI update;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        String strName = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        UpdateInfo updateInfo = createMandateUiModelPlugin.getUpdateInfo();
        if (updateInfo != null && (update = updateInfo.getUpdate()) != null) {
            strName = update.name();
        }
        return "/mt_upi_automatic_payments_" + ZKBAd.dUI84(strName) + "_post-transaction";
    }

    public final FragmentMandatePosttxnBinding nixfT0() {
        VI3TfJlk vI3TfJlkMEx3H = mEx3H();
        FragmentMandatePosttxnBinding fragmentMandatePosttxnBinding = vI3TfJlkMEx3H instanceof FragmentMandatePosttxnBinding ? (FragmentMandatePosttxnBinding) vI3TfJlkMEx3H : null;
        if (fragmentMandatePosttxnBinding != null) {
            return fragmentMandatePosttxnBinding;
        }
        FragmentMandatePosttxnBinding fragmentMandatePosttxnBindingInflate = FragmentMandatePosttxnBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentMandatePosttxnBindingInflate, "inflate(...)");
        return fragmentMandatePosttxnBindingInflate;
    }

    public final void o5jRF(Hj.MY3jR statusType, PostTransactionUiModelPlugin baseUpiResponse) {
        String respCode;
        String rrn;
        String seqNo;
        String str = "";
        StringBuilder sb2 = new StringBuilder("");
        String str2 = statusType == Hj.MY3jR.SUCCESS ? "SUCCESS" : "FAILURE";
        sb2.append("txnId=" + (baseUpiResponse != null ? baseUpiResponse.getSeqNo() : null));
        if (!TextUtils.isEmpty(baseUpiResponse != null ? baseUpiResponse.getRespCode() : null)) {
            sb2.append("&responseCode=" + (baseUpiResponse != null ? baseUpiResponse.getRespCode() : null));
        }
        if (!TextUtils.isEmpty(baseUpiResponse != null ? baseUpiResponse.getRrn() : null)) {
            sb2.append("&ApprovalRefNo=" + (baseUpiResponse != null ? baseUpiResponse.getRrn() : null));
        }
        if (!TextUtils.isEmpty(str2)) {
            sb2.append("&Status=" + str2);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (baseUpiResponse == null || (respCode = baseUpiResponse.getRespCode()) == null) {
            respCode = "";
        }
        if (baseUpiResponse == null || (rrn = baseUpiResponse.getRrn()) == null) {
            rrn = "";
        }
        if (baseUpiResponse != null && (seqNo = baseUpiResponse.getSeqNo()) != null) {
            str = seqNo;
        }
        Intent intentAIDER = aIDER(str2, respCode, rrn, str);
        intentAIDER.putExtra("response", string);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intentAIDER);
        }
    }

    @Override // Do.N1vNRFSd
    public String oBgel() {
        return "/IPO_create_post-transaction";
    }

    public final void observeViewModel() {
        MandatePostTransactionViewModel mandatePostTransactionViewModel = this.postTxnViewModel;
        MandateConfirmationViewModel mandateConfirmationViewModel = null;
        if (mandatePostTransactionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
            mandatePostTransactionViewModel = null;
        }
        mandatePostTransactionViewModel.vZ7b2().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: Xo.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return net.one97.paytm.upi.transaction.mandate.view.AAnYcst.hTBFqFPh(this.njNibPNp, (PostTransactionUiModelPlugin) obj);
            }
        }));
        MandateConfirmationViewModel mandateConfirmationViewModel2 = this.mandateConfirmationViewModel;
        if (mandateConfirmationViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateConfirmationViewModel");
            mandateConfirmationViewModel2 = null;
        }
        mandateConfirmationViewModel2.lRish().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: Xo.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return net.one97.paytm.upi.transaction.mandate.view.AAnYcst.zLvhw(this.njNibPNp, (Ho.MY3jR) obj);
            }
        }));
        MandateConfirmationViewModel mandateConfirmationViewModel3 = this.mandateConfirmationViewModel;
        if (mandateConfirmationViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateConfirmationViewModel");
            mandateConfirmationViewModel3 = null;
        }
        mandateConfirmationViewModel3.getOpenSetMpinScreen().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: Xo.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return net.one97.paytm.upi.transaction.mandate.view.AAnYcst.yx4qN1St((Ho.MY3jR) obj);
            }
        }));
        MandateConfirmationViewModel mandateConfirmationViewModel4 = this.mandateConfirmationViewModel;
        if (mandateConfirmationViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateConfirmationViewModel");
        } else {
            mandateConfirmationViewModel = mandateConfirmationViewModel4;
        }
        mandateConfirmationViewModel.xaBTL6e().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: Xo.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return net.one97.paytm.upi.transaction.mandate.view.AAnYcst.bnJzqfq(this.njNibPNp, (net.one97.paytm.upi.transaction.mandate.utils.GU39Hcg) obj);
            }
        }));
    }

    public final void oc8Tbfa() {
        String string;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        LNd998w lNd998w = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        UpdateInfo updateInfo = createMandateUiModelPlugin.getUpdateInfo();
        Lx1jI update = updateInfo != null ? updateInfo.getUpdate() : null;
        TextView textView = nixfT0().tvScheduleStatusTitle;
        int i10 = update == null ? -1 : C2070AAnYcst.zDWsfFRp[update.ordinal()];
        if (i10 == 1) {
            string = getString(Gyx10a.ipo_pause_mandate_failure_msg);
        } else if (i10 == 2) {
            string = getString(Gyx10a.ipo_resume_mandate_failure_msg);
        } else if (i10 == 3) {
            string = getString(Gyx10a.ipo_cancel_mandate_failure_msg);
        } else if (i10 != 4) {
            LNd998w lNd998w2 = this.mandateSource;
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            } else {
                lNd998w = lNd998w2;
            }
            int i11 = C2070AAnYcst.eszJ2B0a[lNd998w.ordinal()];
            if (i11 != 3) {
                string = i11 != 5 ? getString(Gyx10a.ipo_create_mandate_failure_msg) : getString(Gyx10a.ipo_update_mandate_failure_msg);
            } else {
                string = getString(Gyx10a.ipo_upi_payment_failed);
            }
        } else {
            string = getString(Gyx10a.ipo_update_mandate_failure_msg);
        }
        textView.setText(string);
    }

    public final void odQfI1(PostTransactionUiModelPlugin postTxnUiModel) {
        if (this.mandateConfirmationViewModel == null || !postTxnUiModel.m1isIpoTxn()) {
            gQPRgpV();
        } else {
            uwVTjyq(postTxnUiModel);
        }
    }

    public final void pkC1aPfm() {
        String string;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        LNd998w lNd998w = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        UpdateInfo updateInfo = createMandateUiModelPlugin.getUpdateInfo();
        Lx1jI update = updateInfo != null ? updateInfo.getUpdate() : null;
        TextView textView = nixfT0().tvScheduleStatusTitle;
        int i10 = update == null ? -1 : C2070AAnYcst.zDWsfFRp[update.ordinal()];
        if (i10 == 1) {
            string = getString(Gyx10a.ipo_pause_mandate_processing_msg);
        } else if (i10 == 2) {
            string = getString(Gyx10a.ipo_resume_mandate_processing_msg);
        } else if (i10 == 3) {
            string = getString(Gyx10a.ipo_cancel_mandate_processing_msg);
        } else if (i10 != 4) {
            LNd998w lNd998w2 = this.mandateSource;
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            } else {
                lNd998w = lNd998w2;
            }
            int i11 = C2070AAnYcst.eszJ2B0a[lNd998w.ordinal()];
            if (i11 != 3) {
                string = i11 != 5 ? getString(Gyx10a.ipo_create_mandate_processing_msg) : getString(Gyx10a.ipo_update_mandate_processing_msg);
            } else {
                string = getString(Gyx10a.ipo_upi_payment_processing);
            }
        } else {
            string = getString(Gyx10a.ipo_update_mandate_processing_msg);
        }
        textView.setText(string);
    }

    public final void qCGxj(PostTransactionUiModelPlugin postTxnUiModel) {
        String strIsAmountLimit;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        UpdateInfo updateInfo = createMandateUiModelPlugin.getUpdateInfo();
        if ((updateInfo != null ? updateInfo.getUpdate() : null) != null || postTxnUiModel.m1isIpoTxn() || (strIsAmountLimit = postTxnUiModel.isAmountLimit()) == null || !StringsKt.equals(strIsAmountLimit, "Y", true)) {
            return;
        }
        mCGnzV2j();
    }

    public final void qi41xwp(Hj.MY3jR statusType, PostTransactionUiModelPlugin baseUpiResponse) {
        String seqNo;
        if (baseUpiResponse != null && (seqNo = baseUpiResponse.getSeqNo()) != null) {
            net.one97.paytm.upi.common.util.Qq2TyU2J.eszJ2B0a.aXYSYCVY(new net.one97.paytm.upi.common.util.Qq2TyU2J.MY3jR("PAY", seqNo));
        }
        gVPJ4(statusType, baseUpiResponse);
        Context context = getContext();
        if (context != null) {
            aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(context);
            Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "getInstance(...)");
            mY3jRAXYSYCVY.zDWsfFRp(new Intent("action_refresh_received_mandates"));
            mY3jRAXYSYCVY.zDWsfFRp(new Intent("action_refresh_pending_mandates"));
            mY3jRAXYSYCVY.zDWsfFRp(new Intent("action_refresh_scheduled_mandates"));
        }
    }

    public final void rTaR0() {
        String string;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        LNd998w lNd998w = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        UpdateInfo updateInfo = createMandateUiModelPlugin.getUpdateInfo();
        Lx1jI update = updateInfo != null ? updateInfo.getUpdate() : null;
        TextView textView = nixfT0().tvScheduleStatusTitle;
        int i10 = update == null ? -1 : C2070AAnYcst.zDWsfFRp[update.ordinal()];
        if (i10 == 1) {
            string = getString(Gyx10a.mandate_pause_schedule_payment);
        } else if (i10 == 2) {
            string = getString(Gyx10a.mandate_resume_schedule_payment);
        } else if (i10 == 3) {
            string = getString(Gyx10a.mandate_cancel_schedule_payment);
        } else if (i10 != 4) {
            LNd998w lNd998w2 = this.mandateSource;
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            } else {
                lNd998w = lNd998w2;
            }
            int i11 = C2070AAnYcst.eszJ2B0a[lNd998w.ordinal()];
            if (i11 != 3) {
                string = i11 != 5 ? getString(Gyx10a.mandate_payment_scheduled_for) : getString(Gyx10a.mandate_update_payment_scheduled_for);
            } else {
                string = getString(Gyx10a.mandate_upi_payment_success);
            }
        } else {
            string = getString(Gyx10a.mandate_update_payment_scheduled_for);
        }
        textView.setText(string);
    }

    public final void s6YWl() {
        nixfT0().pbProgress.getIndeterminateDrawable().setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), HicDZW.pending_color), PorterDuff.Mode.SRC_IN);
    }

    public final void uQYm2Wum() {
        String string;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        CreateMandateUiModelPlugin createMandateUiModelPlugin2 = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        UpdateInfo updateInfo = createMandateUiModelPlugin.getUpdateInfo();
        Lx1jI update = updateInfo != null ? updateInfo.getUpdate() : null;
        TextView textView = nixfT0().tvScheduleStatusTitle;
        int i10 = update == null ? -1 : C2070AAnYcst.zDWsfFRp[update.ordinal()];
        if (i10 == 1) {
            string = getString(Gyx10a.ipo_pause_schedule_payment);
        } else if (i10 == 2) {
            string = getString(Gyx10a.ipo_resume_schedule_payment);
        } else if (i10 == 3) {
            string = getString(Gyx10a.ipo_cancel_schedule_payment);
        } else if (i10 != 4) {
            LNd998w lNd998w = this.mandateSource;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
                lNd998w = null;
            }
            int i11 = C2070AAnYcst.eszJ2B0a[lNd998w.ordinal()];
            if (i11 == 3) {
                string = getString(Gyx10a.ipo_upi_payment_success);
            } else if (i11 != 5) {
                int i12 = Gyx10a.ipo_payment_scheduled_for;
                CreateMandateUiModelPlugin createMandateUiModelPlugin3 = this.createMandateData;
                if (createMandateUiModelPlugin3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                } else {
                    createMandateUiModelPlugin2 = createMandateUiModelPlugin3;
                }
                string = getString(i12, createMandateUiModelPlugin2.getMandateConfirmationUiModel().getPayeeName());
            } else {
                string = getString(Gyx10a.ipo_update_payment_scheduled_for);
            }
        } else {
            string = getString(Gyx10a.ipo_update_payment_scheduled_for);
        }
        textView.setText(string);
    }

    public final void uwVTjyq(PostTransactionUiModelPlugin postTxnUiModel) {
        String string;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        CreateMandateUiModelPlugin createMandateUiModelPlugin2 = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        UpdateInfo updateInfo = createMandateUiModelPlugin.getUpdateInfo();
        Lx1jI update = updateInfo != null ? updateInfo.getUpdate() : null;
        int i10 = update == null ? -1 : C2070AAnYcst.zDWsfFRp[update.ordinal()];
        if (i10 == -1) {
            CreateMandateUiModelPlugin createMandateUiModelPlugin3 = this.createMandateData;
            if (createMandateUiModelPlugin3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin3 = null;
            }
            UpdateInfo updateInfo2 = createMandateUiModelPlugin3.getUpdateInfo();
            String validityEndDate = updateInfo2 != null ? updateInfo2.getValidityEndDate() : null;
            if (validityEndDate == null || StringsKt.isBlank(validityEndDate)) {
                CreateMandateUiModelPlugin createMandateUiModelPlugin4 = this.createMandateData;
                if (createMandateUiModelPlugin4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                    createMandateUiModelPlugin4 = null;
                }
                String endDate = createMandateUiModelPlugin4.getEndDate();
                if (endDate == null || StringsKt.isBlank(endDate)) {
                    string = getString(Gyx10a.upi_mandate_one_time_imp_message);
                    Intrinsics.checkNotNull(string);
                } else {
                    CreateMandateUiModelPlugin createMandateUiModelPlugin5 = this.createMandateData;
                    if (createMandateUiModelPlugin5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                    } else {
                        createMandateUiModelPlugin2 = createMandateUiModelPlugin5;
                    }
                    String strWtGiK9b = ZTkvew3.wtGiK9b(createMandateUiModelPlugin2.getEndDate());
                    Intrinsics.checkNotNullExpressionValue(strWtGiK9b, "getMandateFormattedDate(...)");
                    string = gPR8wSDL(strWtGiK9b);
                }
            } else {
                CreateMandateUiModelPlugin createMandateUiModelPlugin6 = this.createMandateData;
                if (createMandateUiModelPlugin6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                    createMandateUiModelPlugin6 = null;
                }
                UpdateInfo updateInfo3 = createMandateUiModelPlugin6.getUpdateInfo();
                String strWtGiK9b2 = ZTkvew3.wtGiK9b(updateInfo3 != null ? updateInfo3.getValidityEndDate() : null);
                Intrinsics.checkNotNullExpressionValue(strWtGiK9b2, "getMandateFormattedDate(...)");
                string = gPR8wSDL(strWtGiK9b2);
            }
        } else if (i10 == 1) {
            string = getString(Gyx10a.ipo_pause_imp_message);
        } else if (i10 == 2) {
            string = getString(Gyx10a.ipo_resume_imp_message);
        } else if (i10 == 3) {
            string = getString(Gyx10a.ipo_cancel_imp_message_post_txn);
        } else if (i10 != 4) {
            string = "";
        } else {
            CreateMandateUiModelPlugin createMandateUiModelPlugin7 = this.createMandateData;
            if (createMandateUiModelPlugin7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin7 = null;
            }
            UpdateInfo updateInfo4 = createMandateUiModelPlugin7.getUpdateInfo();
            String validityEndDate2 = updateInfo4 != null ? updateInfo4.getValidityEndDate() : null;
            if (validityEndDate2 == null || StringsKt.isBlank(validityEndDate2)) {
                string = getString(Gyx10a.upi_mandate_one_time_imp_message);
                Intrinsics.checkNotNull(string);
            } else {
                CreateMandateUiModelPlugin createMandateUiModelPlugin8 = this.createMandateData;
                if (createMandateUiModelPlugin8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                    createMandateUiModelPlugin8 = null;
                }
                UpdateInfo updateInfo5 = createMandateUiModelPlugin8.getUpdateInfo();
                String strWtGiK9b3 = ZTkvew3.wtGiK9b(updateInfo5 != null ? updateInfo5.getValidityEndDate() : null);
                Intrinsics.checkNotNullExpressionValue(strWtGiK9b3, "getMandateFormattedDate(...)");
                string = gPR8wSDL(strWtGiK9b3);
            }
        }
        nixfT0().tvStatusDescription.setText(string);
    }

    public final void vpxfL5() {
        String status;
        String status2;
        String status3;
        String status4;
        MandatePostTransactionViewModel mandatePostTransactionViewModel = this.postTxnViewModel;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = null;
        if (mandatePostTransactionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
            mandatePostTransactionViewModel = null;
        }
        String str = mandatePostTransactionViewModel.pRC4y().getMandateConfirmationUiModel().isIPOTxn() ? "/IPO_create_post-transaction" : "/Automatic_Payment_create_post-transaction";
        LNd998w lNd998w = this.mandateSource;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            lNd998w = null;
        }
        int i10 = C2070AAnYcst.eszJ2B0a[lNd998w.ordinal()];
        if (i10 == 1) {
            Context contextRequireContext = requireContext();
            MandatePostTransactionViewModel mandatePostTransactionViewModel2 = this.postTxnViewModel;
            if (mandatePostTransactionViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                mandatePostTransactionViewModel2 = null;
            }
            PostTransactionUiModelPlugin postTransactionUiModelPlugin = (PostTransactionUiModelPlugin) mandatePostTransactionViewModel2.vZ7b2().getValue();
            String str2 = (postTransactionUiModelPlugin == null || (status = postTransactionUiModelPlugin.getStatus()) == null) ? "" : status;
            CreateMandateUiModelPlugin createMandateUiModelPlugin2 = this.createMandateData;
            if (createMandateUiModelPlugin2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin2 = null;
            }
            String payeeAccountVpa = createMandateUiModelPlugin2.getPayeeAccountVpa();
            String str3 = payeeAccountVpa == null ? "" : payeeAccountVpa;
            CreateMandateUiModelPlugin createMandateUiModelPlugin3 = this.createMandateData;
            if (createMandateUiModelPlugin3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            } else {
                createMandateUiModelPlugin = createMandateUiModelPlugin3;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext, "/Automatic_Payment_Collect_Creation", Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_NEED_HELP_CLICKED, str2, "", "", str3, createMandateUiModelPlugin.getAmount(), str, "TPAP_UPI");
            return;
        }
        if (i10 == 2) {
            Context contextRequireContext2 = requireContext();
            MandatePostTransactionViewModel mandatePostTransactionViewModel3 = this.postTxnViewModel;
            if (mandatePostTransactionViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                mandatePostTransactionViewModel3 = null;
            }
            PostTransactionUiModelPlugin postTransactionUiModelPlugin2 = (PostTransactionUiModelPlugin) mandatePostTransactionViewModel3.vZ7b2().getValue();
            String str4 = (postTransactionUiModelPlugin2 == null || (status2 = postTransactionUiModelPlugin2.getStatus()) == null) ? "" : status2;
            CreateMandateUiModelPlugin createMandateUiModelPlugin4 = this.createMandateData;
            if (createMandateUiModelPlugin4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin4 = null;
            }
            String payeeAccountVpa2 = createMandateUiModelPlugin4.getPayeeAccountVpa();
            String str5 = payeeAccountVpa2 == null ? "" : payeeAccountVpa2;
            CreateMandateUiModelPlugin createMandateUiModelPlugin5 = this.createMandateData;
            if (createMandateUiModelPlugin5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            } else {
                createMandateUiModelPlugin = createMandateUiModelPlugin5;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext2, "/Automatic_Payment_Intent_Creation", Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_NEED_HELP_CLICKED, str4, "", "", str5, createMandateUiModelPlugin.getAmount(), str, "TPAP_UPI");
            return;
        }
        if (i10 == 3) {
            Context contextRequireContext3 = requireContext();
            MandatePostTransactionViewModel mandatePostTransactionViewModel4 = this.postTxnViewModel;
            if (mandatePostTransactionViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                mandatePostTransactionViewModel4 = null;
            }
            PostTransactionUiModelPlugin postTransactionUiModelPlugin3 = (PostTransactionUiModelPlugin) mandatePostTransactionViewModel4.vZ7b2().getValue();
            String str6 = (postTransactionUiModelPlugin3 == null || (status3 = postTransactionUiModelPlugin3.getStatus()) == null) ? "" : status3;
            CreateMandateUiModelPlugin createMandateUiModelPlugin6 = this.createMandateData;
            if (createMandateUiModelPlugin6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin6 = null;
            }
            String payeeAccountVpa3 = createMandateUiModelPlugin6.getPayeeAccountVpa();
            String str7 = payeeAccountVpa3 == null ? "" : payeeAccountVpa3;
            CreateMandateUiModelPlugin createMandateUiModelPlugin7 = this.createMandateData;
            if (createMandateUiModelPlugin7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            } else {
                createMandateUiModelPlugin = createMandateUiModelPlugin7;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext3, "/Automatic_Payment_Collect_Execution", Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_NEED_HELP_CLICKED, str6, "", "", str7, createMandateUiModelPlugin.getAmount(), str, "TPAP_UPI");
            return;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            Context contextRequireContext4 = requireContext();
            MandatePostTransactionViewModel mandatePostTransactionViewModel5 = this.postTxnViewModel;
            if (mandatePostTransactionViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
                mandatePostTransactionViewModel5 = null;
            }
            PostTransactionUiModelPlugin postTransactionUiModelPlugin4 = (PostTransactionUiModelPlugin) mandatePostTransactionViewModel5.vZ7b2().getValue();
            String str8 = (postTransactionUiModelPlugin4 == null || (status4 = postTransactionUiModelPlugin4.getStatus()) == null) ? "" : status4;
            CreateMandateUiModelPlugin createMandateUiModelPlugin8 = this.createMandateData;
            if (createMandateUiModelPlugin8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin8 = null;
            }
            String payeeAccountVpa4 = createMandateUiModelPlugin8.getPayeeAccountVpa();
            String str9 = payeeAccountVpa4 == null ? "" : payeeAccountVpa4;
            CreateMandateUiModelPlugin createMandateUiModelPlugin9 = this.createMandateData;
            if (createMandateUiModelPlugin9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            } else {
                createMandateUiModelPlugin = createMandateUiModelPlugin9;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext4, "/Automatic_Payment_Collect_Update", Ac.RFQ3AA8.GTM_KEY_MUMBAI_METRO_EVENT_ACTION_NEED_HELP_CLICKED, str8, "", "", str9, createMandateUiModelPlugin.getAmount(), str, "TPAP_UPI");
        }
    }

    public final void vxViW(PostTransactionUiModelPlugin postTxnUiModel) {
        if (this.mandateConfirmationViewModel == null || !postTxnUiModel.m1isIpoTxn()) {
            aDOYv();
        } else {
            oc8Tbfa();
        }
    }

    @Override // Do.N1vNRFSd
    public String wPmIc() {
        return zECWbFJ() ? "/IPO_create_post-transaction" : "/Automatic_Payment_create_post-transaction";
    }

    public final void yCg4C59z(String action, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4, String eventValue) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(eventLabel2, "eventLabel2");
        Intrinsics.checkNotNullParameter(eventLabel3, "eventLabel3");
        Intrinsics.checkNotNullParameter(eventLabel4, "eventLabel4");
        Intrinsics.checkNotNullParameter(eventValue, "eventValue");
        if (zECWbFJ()) {
            Qq2TyU2J.zDWsfFRp(requireContext(), "/IPO_Payment_create_cashier_screen", action, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventValue, lJbmTkk(), "TPAP_UPI");
        } else {
            Qq2TyU2J.zDWsfFRp(requireContext(), "/Automatic_Payment_Section", action, eventLabel, eventLabel2, eventLabel3, eventLabel4, eventValue, nXpFZpm(), "TPAP_UPI");
        }
    }

    public final void ybuvckV() {
        String string;
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        LNd998w lNd998w = null;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin = null;
        }
        UpdateInfo updateInfo = createMandateUiModelPlugin.getUpdateInfo();
        Lx1jI update = updateInfo != null ? updateInfo.getUpdate() : null;
        TextView textView = nixfT0().tvScheduleStatusTitle;
        int i10 = update == null ? -1 : C2070AAnYcst.zDWsfFRp[update.ordinal()];
        if (i10 == 1) {
            string = getString(Gyx10a.upi_pause_mandate_processing_msg);
        } else if (i10 == 2) {
            string = getString(Gyx10a.upi_resume_mandate_processing_msg);
        } else if (i10 == 3) {
            string = getString(Gyx10a.upi_cancel_mandate_processing_msg);
        } else if (i10 != 4) {
            LNd998w lNd998w2 = this.mandateSource;
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            } else {
                lNd998w = lNd998w2;
            }
            int i11 = C2070AAnYcst.eszJ2B0a[lNd998w.ordinal()];
            if (i11 != 3) {
                string = i11 != 5 ? getString(Gyx10a.upi_create_mandate_processing_msg) : getString(Gyx10a.upi_update_mandate_processing_msg);
            } else {
                string = getString(Gyx10a.mandate_upi_payment_processing);
            }
        } else {
            string = getString(Gyx10a.upi_update_mandate_processing_msg);
        }
        textView.setText(string);
    }

    public final void ydWkWRd(PostTransactionUiModelPlugin postTxnUiModel) {
        CreateMandateUiModelPlugin createMandateUiModelPlugin;
        CreateMandateUiModelPlugin createMandateUiModelPlugin2;
        CreateMandateUiModelPlugin createMandateUiModelPlugin3;
        int i10;
        String str;
        MandatePostTransactionViewModel mandatePostTransactionViewModel = this.postTxnViewModel;
        if (mandatePostTransactionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
            mandatePostTransactionViewModel = null;
        }
        String str2 = mandatePostTransactionViewModel.pRC4y().getMandateConfirmationUiModel().isIPOTxn() ? "/IPO_create_post-transaction" : "/Automatic_Payment_create_post-transaction";
        String str3 = Intrinsics.areEqual(postTxnUiModel.getStatus(), Hj.MY3jR.FAILURE.getType()) ? "screen_open_with_error" : "screen_open";
        LNd998w lNd998w = this.mandateSource;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            lNd998w = null;
        }
        int i11 = C2070AAnYcst.eszJ2B0a[lNd998w.ordinal()];
        String str4 = "";
        if (i11 == 1) {
            Context contextRequireContext = requireContext();
            String status = postTxnUiModel.getStatus();
            String str5 = status == null ? "" : status;
            String respMessage = postTxnUiModel.getRespMessage();
            String str6 = respMessage == null ? "" : respMessage;
            CreateMandateUiModelPlugin createMandateUiModelPlugin4 = this.createMandateData;
            if (createMandateUiModelPlugin4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin4 = null;
            }
            String payeeAccountVpa = createMandateUiModelPlugin4.getPayeeAccountVpa();
            String str7 = payeeAccountVpa == null ? "" : payeeAccountVpa;
            CreateMandateUiModelPlugin createMandateUiModelPlugin5 = this.createMandateData;
            if (createMandateUiModelPlugin5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin = null;
            } else {
                createMandateUiModelPlugin = createMandateUiModelPlugin5;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext, "/Automatic_Payment_Collect_Creation", str3, str5, str6, "", str7, createMandateUiModelPlugin.getAmount(), str2, "TPAP_UPI");
            return;
        }
        if (i11 == 2) {
            Context contextRequireContext2 = requireContext();
            String status2 = postTxnUiModel.getStatus();
            String str8 = status2 == null ? "" : status2;
            String respMessage2 = postTxnUiModel.getRespMessage();
            String str9 = respMessage2 == null ? "" : respMessage2;
            CreateMandateUiModelPlugin createMandateUiModelPlugin6 = this.createMandateData;
            if (createMandateUiModelPlugin6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin6 = null;
            }
            String payeeAccountVpa2 = createMandateUiModelPlugin6.getPayeeAccountVpa();
            String str10 = payeeAccountVpa2 == null ? "" : payeeAccountVpa2;
            CreateMandateUiModelPlugin createMandateUiModelPlugin7 = this.createMandateData;
            if (createMandateUiModelPlugin7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin2 = null;
            } else {
                createMandateUiModelPlugin2 = createMandateUiModelPlugin7;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext2, "/Automatic_Payment_Intent_Creation", str3, str8, str9, "", str10, createMandateUiModelPlugin2.getAmount(), str2, "TPAP_UPI");
            return;
        }
        if (i11 == 3) {
            Context contextRequireContext3 = requireContext();
            String status3 = postTxnUiModel.getStatus();
            if (status3 == null) {
                status3 = "";
            }
            String respMessage3 = postTxnUiModel.getRespMessage();
            String str11 = respMessage3 == null ? "" : respMessage3;
            CreateMandateUiModelPlugin createMandateUiModelPlugin8 = this.createMandateData;
            if (createMandateUiModelPlugin8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin8 = null;
            }
            String payeeAccountVpa3 = createMandateUiModelPlugin8.getPayeeAccountVpa();
            String str12 = payeeAccountVpa3 == null ? "" : payeeAccountVpa3;
            CreateMandateUiModelPlugin createMandateUiModelPlugin9 = this.createMandateData;
            if (createMandateUiModelPlugin9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin3 = null;
            } else {
                createMandateUiModelPlugin3 = createMandateUiModelPlugin9;
            }
            Qq2TyU2J.zDWsfFRp(contextRequireContext3, "/Automatic_Payment_Collect_Execution", str3, status3, str11, "", str12, createMandateUiModelPlugin3.getAmount(), "/Automatic_Payment_Execution_post-transaction", "TPAP_UPI");
            return;
        }
        if (i11 == 4) {
            CreateMandateUiModelPlugin createMandateUiModelPlugin10 = this.createMandateData;
            if (createMandateUiModelPlugin10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
                createMandateUiModelPlugin10 = null;
            }
            UpdateInfo updateInfo = createMandateUiModelPlugin10.getUpdateInfo();
            Lx1jI update = updateInfo != null ? updateInfo.getUpdate() : null;
            i10 = update != null ? C2070AAnYcst.zDWsfFRp[update.ordinal()] : -1;
            if (i10 == 1) {
                str4 = "/mt_upi_automatic_payments_pause_post-transaction";
            } else if (i10 == 2) {
                str4 = "/mt_upi_automatic_payments_Resume_post-transaction";
            } else if (i10 == 3) {
                str4 = "/mt_upi_automatic_payments_Revoke_post-transaction";
            } else if (i10 == 4) {
                str4 = "/mt_upi_automatic_payments_payer-update_post-transaction";
            }
            hmKWj3(str3, postTxnUiModel, str4);
            return;
        }
        if (i11 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        CreateMandateUiModelPlugin createMandateUiModelPlugin11 = this.createMandateData;
        if (createMandateUiModelPlugin11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin11 = null;
        }
        UpdateInfo updateInfo2 = createMandateUiModelPlugin11.getUpdateInfo();
        Lx1jI update2 = updateInfo2 != null ? updateInfo2.getUpdate() : null;
        i10 = update2 != null ? C2070AAnYcst.zDWsfFRp[update2.ordinal()] : -1;
        if (i10 == 1) {
            str = "/mt_upi_automatic_payments_pause_post-transaction";
        } else if (i10 == 2) {
            str = "/mt_upi_automatic_payments_Resume_post-transaction";
        } else if (i10 != 3) {
            str = i10 != 4 ? "" : "/mt_upi_automatic_payments_payer-update_post-transaction";
        } else {
            str = "/mt_upi_automatic_payments_Revoke_post-transaction";
        }
        Context contextRequireContext4 = requireContext();
        String status4 = postTxnUiModel.getStatus();
        if (status4 == null) {
            status4 = "";
        }
        String respMessage4 = postTxnUiModel.getRespMessage();
        String str13 = respMessage4 == null ? "" : respMessage4;
        CreateMandateUiModelPlugin createMandateUiModelPlugin12 = this.createMandateData;
        if (createMandateUiModelPlugin12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin12 = null;
        }
        String payeeAccountVpa4 = createMandateUiModelPlugin12.getPayeeAccountVpa();
        String str14 = payeeAccountVpa4 == null ? "" : payeeAccountVpa4;
        CreateMandateUiModelPlugin createMandateUiModelPlugin13 = this.createMandateData;
        if (createMandateUiModelPlugin13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createMandateData");
            createMandateUiModelPlugin13 = null;
        }
        Qq2TyU2J.zDWsfFRp(contextRequireContext4, "/Automatic_Payment_Collect_Update", str3, status4, str13, "", str14, createMandateUiModelPlugin13.getAmount(), str, "TPAP_UPI");
        hmKWj3(str3, postTxnUiModel, str);
    }

    @Override // Do.N1vNRFSd
    public boolean zECWbFJ() {
        MandatePostTransactionViewModel mandatePostTransactionViewModel = this.postTxnViewModel;
        if (mandatePostTransactionViewModel == null) {
            return false;
        }
        if (mandatePostTransactionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("postTxnViewModel");
            mandatePostTransactionViewModel = null;
        }
        return mandatePostTransactionViewModel.pRC4y().getMandateConfirmationUiModel().isIPOTxn();
    }

    @Override // Do.N1vNRFSd
    public String zQo6G() {
        return "/Automatic_Payment_create_post-transaction";
    }

    public final void yuVF0a(UpiSinglePspBankAccount defaultBank) {
        LNd998w lNd998w = this.mandateSource;
        LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
            lNd998w = null;
        }
        int i10 = C2070AAnYcst.eszJ2B0a[lNd998w.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3) {
                xUx1Ru(defaultBank);
                return;
            } else {
                if (i10 == 4) {
                    throw new NotImplementedError(null, 1, null);
                }
                if (i10 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        MandateConfirmationViewModel mandateConfirmationViewModel = this.mandateConfirmationViewModel;
        if (mandateConfirmationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateConfirmationViewModel");
            mandateConfirmationViewModel = null;
        }
        CreateMandateUiModelPlugin createMandateUiModelPlugin = this.createMandateData;
        if (createMandateUiModelPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException(lkIInf.NOoM);
            createMandateUiModelPlugin = null;
        }
        Bo.AAnYcst mandateConfirmationUiModel = createMandateUiModelPlugin.getMandateConfirmationUiModel();
        LNd998w lNd998w3 = this.mandateSource;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateSource");
        } else {
            lNd998w2 = lNd998w3;
        }
        mandateConfirmationViewModel.xh7Miikf(mandateConfirmationUiModel, lNd998w2);
    }

    public final void hKDYFgjB() {
    }
}
