package com.paytm.android.pd.scanner.viewmodel;

import Am.N1vNRFSd;
import W3.Bv3FS;
import W3.NUIvmoc;
import W3.W7Cnq5;
import android.graphics.Point;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.CuakH3s9;
import com.paytm.android.pd.base.viewmodel.VPDBaseLegacyViewModel;
import com.paytm.android.pd.scanner.usecase.GU39Hcg;
import com.paytm.android.pd.scanner.usecase.Gyx10a;
import com.paytm.android.pd.scanner.usecase.LksRT6;
import com.paytm.android.pd.scanner.usecase.O5Z56VT6;
import com.paytm.android.pd.scanner.usecase.VI3TfJlk;
import com.paytm.android.pd.scanner.usecase.XbU7b;
import com.paytm.android.pd.tomobile.HicDZW;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.common.entity.chat.moneytransfer.MTPaymentTransactionMode;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p065c1.LNd998w;
import p760z3.Lx1jI;
import p760z3.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ¬\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u00ad\u0001®\u0001B{\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!Ja\u00100\u001a\u00020/2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020#2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*2\u0006\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020#H\u0002¢\u0006\u0004\b0\u00101Ji\u00104\u001a\u0002032\u0006\u00102\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020#2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*2\u0006\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020#H\u0002¢\u0006\u0004\b4\u00105J'\u0010:\u001a\u0002092\u0006\u0010.\u001a\u00020#2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020#H\u0002¢\u0006\u0004\b:\u0010;J'\u0010=\u001a\u0002092\u0006\u0010<\u001a\u00020#2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020#H\u0002¢\u0006\u0004\b=\u0010;J\u000f\u0010>\u001a\u000209H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u0002092\u0006\u00108\u001a\u00020#H\u0002¢\u0006\u0004\b@\u0010AJ'\u0010B\u001a\u0002092\u0006\u0010<\u001a\u00020#2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020#H\u0002¢\u0006\u0004\bB\u0010;J;\u0010H\u001a\u00020/2\u0006\u0010D\u001a\u00020C2\u0006\u0010$\u001a\u00020#2\u0006\u0010-\u001a\u00020#2\b\b\u0002\u0010F\u001a\u00020E2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bH\u0010IJ\u001d\u0010L\u001a\u00020/2\u0006\u0010J\u001a\u00020\u00152\u0006\u0010K\u001a\u00020#¢\u0006\u0004\bL\u0010MJ\u001f\u0010P\u001a\u00020/2\u0006\u0010N\u001a\u00020\u00152\b\b\u0002\u0010O\u001a\u00020#¢\u0006\u0004\bP\u0010MJ\r\u0010Q\u001a\u00020#¢\u0006\u0004\bQ\u0010RJ\u0015\u0010T\u001a\u00020/2\u0006\u0010S\u001a\u00020\u0015¢\u0006\u0004\bT\u0010UJ\r\u0010V\u001a\u00020/¢\u0006\u0004\bV\u0010WJ\u0015\u0010Y\u001a\u00020/2\u0006\u0010X\u001a\u00020#¢\u0006\u0004\bY\u0010ZJ\u0015\u0010\\\u001a\u00020/2\u0006\u0010[\u001a\u00020#¢\u0006\u0004\b\\\u0010ZJ\u0015\u0010^\u001a\u00020/2\u0006\u0010]\u001a\u00020#¢\u0006\u0004\b^\u0010ZJ\u0015\u0010a\u001a\u00020/2\u0006\u0010`\u001a\u00020_¢\u0006\u0004\ba\u0010bJ\u0015\u0010e\u001a\u00020/2\u0006\u0010d\u001a\u00020c¢\u0006\u0004\be\u0010fJ\u0015\u0010h\u001a\u00020/2\u0006\u0010g\u001a\u00020c¢\u0006\u0004\bh\u0010fJ\u0015\u0010j\u001a\u00020/2\u0006\u0010i\u001a\u00020\u0015¢\u0006\u0004\bj\u0010UJ\u001d\u0010o\u001a\u00020/2\u0006\u0010l\u001a\u00020k2\u0006\u0010n\u001a\u00020m¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020/¢\u0006\u0004\bq\u0010WJ\u0019\u0010s\u001a\u00020/2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bs\u0010UJ\u0015\u0010u\u001a\u00020/2\u0006\u0010t\u001a\u00020#¢\u0006\u0004\bu\u0010ZJ\u0015\u0010x\u001a\u00020/2\u0006\u0010w\u001a\u00020v¢\u0006\u0004\bx\u0010yJ\r\u0010z\u001a\u00020/¢\u0006\u0004\bz\u0010WJ\r\u0010{\u001a\u00020/¢\u0006\u0004\b{\u0010WJ\r\u0010|\u001a\u00020/¢\u0006\u0004\b|\u0010WJ\r\u0010}\u001a\u00020/¢\u0006\u0004\b}\u0010WJ\r\u0010~\u001a\u00020\u0015¢\u0006\u0004\b~\u0010\u007fJ\u0019\u0010\u0081\u0001\u001a\u00020#2\u0007\u0010\u0080\u0001\u001a\u00020#¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0019\u0010\u0083\u0001\u001a\u00020#2\u0007\u0010\u0080\u0001\u001a\u00020#¢\u0006\u0006\b\u0083\u0001\u0010\u0082\u0001J\u0018\u0010\u0085\u0001\u001a\u00020/2\u0007\u0010\u0084\u0001\u001a\u00020#¢\u0006\u0005\b\u0085\u0001\u0010ZJ\u000f\u0010\u0086\u0001\u001a\u00020\u0015¢\u0006\u0005\b\u0086\u0001\u0010\u007fJ\u000f\u0010\u0087\u0001\u001a\u00020#¢\u0006\u0005\b\u0087\u0001\u0010RJ\u0011\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0015¢\u0006\u0005\b\u0088\u0001\u0010\u007fJ\u000f\u0010\u0089\u0001\u001a\u00020#¢\u0006\u0005\b\u0089\u0001\u0010RJ\u000f\u0010\u008a\u0001\u001a\u00020#¢\u0006\u0005\b\u008a\u0001\u0010RR\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0016\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001b\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0016\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¢\u0001R\u0019\u0010¥\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010 \u0001R!\u0010«\u0001\u001a\u00030¦\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001¨\u0006¯\u0001"}, d2 = {"Lcom/paytm/android/pd/scanner/viewmodel/ScannerVM;", "Lcom/paytm/android/pd/base/viewmodel/VPDBaseLegacyViewModel;", "La4/MY3jR;", "LH3/MY3jR;", "configStore", "Lcom/paytm/android/pd/scanner/usecase/O5Z56VT6;", "resolveQRActionUseCase", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "utility", "LK3/MY3jR;", "prefs", "Lcom/paytm/android/pd/common/repo/MY3jR;", "repo", "Lcom/paytm/android/pd/scanner/usecase/LksRT6;", "scannerAnalytics", "Lcom/paytm/android/pd/scanner/usecase/MY3jR;", "boundaryDetectionUseCase", "LAm/N1vNRFSd;", "scanConfig", "LW3/W7Cnq5;", "animConfig", "", "pulseScreenName", "Lkotlinx/coroutines/UjGBKKw;", "defaultDispatcher", "ioDispatcher", "LO3/RFQ3AA8;", "communicator", "<init>", "(LH3/MY3jR;Lcom/paytm/android/pd/scanner/usecase/O5Z56VT6;Lcom/paytm/android/pd/common/manager/utility/MY3jR;LK3/MY3jR;Lcom/paytm/android/pd/common/repo/MY3jR;Lcom/paytm/android/pd/scanner/usecase/LksRT6;Lcom/paytm/android/pd/scanner/usecase/MY3jR;LAm/N1vNRFSd;LW3/W7Cnq5;Ljava/lang/String;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;LO3/RFQ3AA8;)V", "Lc1/LNd998w;", ScanNPayPaymentsConstants.VCARD, "dQccS3", "(Lc1/LNd998w;)Ljava/lang/String;", "qrData", "", "isFromGalleryScan", "isPaytmMerchant", "isProprietaryQr", "", "scanTime", "scanSessionTime", "", "Landroid/graphics/Point;", "cornerPoints", "isMultiQR", "vpaMatchesRegEx", "", "rJZoEBN", "(Ljava/lang/String;ZZZJJ[Landroid/graphics/Point;ZZ)V", "isLoginRequired", "La4/MY3jR$W7Cnq5;", "aaT6EaG", "(ZLjava/lang/String;ZZZJJ[Landroid/graphics/Point;ZZ)La4/MY3jR$W7Cnq5;", "LW3/Bv3FS;", "animationConfigState", "canBoundaryBeDrawn", "", "cS1hSU", "(ZLW3/Bv3FS;Z)I", "isPaytmQr", "m8rcW6", "lRish", "()I", "vtWRdB6", "(Z)I", "hOufK", "LAm/MY3jR;", "data", "", "scannerZoomRatio", "zoomMethod", "zqwV0", "(LAm/MY3jR;ZZFLjava/lang/String;)V", "deeplink", "isGalleryScan", "nTsRtF9", "(Ljava/lang/String;Z)V", "url", "isPaytmUrl", "ahxwvx7", "kwniG", "()Z", "label", "ywA25jds", "(Ljava/lang/String;)V", "lfkSI", "()V", "permissionGranted", "ytuWpJ", "(Z)V", "enable", "nuVNgEgU", "secondAttempt", "xtQACAHT", "Lcom/paytm/android/pd/scanner/usecase/N1vNRFSd;", "choice", "mtvoSHYx", "(Lcom/paytm/android/pd/scanner/usecase/N1vNRFSd;)V", "Lcom/paytm/android/pd/scanner/usecase/XbU7b;", "ctaShown", "ygu2r", "(Lcom/paytm/android/pd/scanner/usecase/XbU7b;)V", "ctaClicked", "aJzbOa5L", "ctaClick", "mpAwBV", "Lcom/paytm/android/pd/scanner/usecase/VI3TfJlk;", "animationType", "Lcom/paytm/android/pd/scanner/usecase/Gyx10a;", "qrType", "mbqfW", "(Lcom/paytm/android/pd/scanner/usecase/VI3TfJlk;Lcom/paytm/android/pd/scanner/usecase/Gyx10a;)V", "roOlr", "campaignId", "eeGvX4e", "shownStatus", "uGNMI", "Lcom/paytm/android/pd/scanner/usecase/GU39Hcg$MY3jR;", "frameTimeData", "o8XBpFs", "(Lcom/paytm/android/pd/scanner/usecase/GU39Hcg$MY3jR;)V", "rFPiQv6", "xh7Miikf", "jG8vLKI", "j7Fl83", "pOWyalWZ", "()Ljava/lang/String;", "isThemeEnabled", "wbdsoq", "(Z)Z", "kYt7w", "muted", "yFlnvGrD", "rjEcYLh", "nMgzJAb", "lLajV96G", "eGN7m5", "e6rmnLZn", "fdmP9GD", "LH3/MY3jR;", "vskcqLTQ", "Lcom/paytm/android/pd/scanner/usecase/O5Z56VT6;", "pz7TsV", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "dNE3s", "LK3/MY3jR;", "i2VlO", "Lcom/paytm/android/pd/common/repo/MY3jR;", "zigsCJW", "Lcom/paytm/android/pd/scanner/usecase/LksRT6;", "ca3iT", "Lcom/paytm/android/pd/scanner/usecase/MY3jR;", "bBHqyf", "LAm/N1vNRFSd;", "xnFvJEz", "LW3/W7Cnq5;", "getAnimConfig", "()LW3/W7Cnq5;", "cOkM2", "Ljava/lang/String;", "sRtu3PUY", "Lkotlinx/coroutines/UjGBKKw;", "ytgMq", "lw3QOa", "currentCameraVersion", "Lz6/MY3jR;", "qLTwSRg", "Lkotlin/Lazy;", "rOicYIrx", "()Lz6/MY3jR;", "gpuClass", "kEFka3", "AAnYcst", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScannerVM extends VPDBaseLegacyViewModel<p008a4.MY3jR> {
    public static final int nhkrxQ = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final N1vNRFSd scanConfig;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final String pulseScreenName;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final com.paytm.android.pd.scanner.usecase.MY3jR boundaryDetectionUseCase;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final K3.MY3jR prefs;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final H3.MY3jR configStore;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.repo.MY3jR repo;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String currentCameraVersion;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.manager.utility.MY3jR utility;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Lazy gpuClass;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final UjGBKKw defaultDispatcher;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final O5Z56VT6 resolveQRActionUseCase;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final W7Cnq5 animConfig;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final UjGBKKw ioDispatcher;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final LksRT6 scannerAnalytics;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        ScannerVM eszJ2B0a(N1vNRFSd n1vNRFSd, W7Cnq5 w7Cnq5, String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Am.MY3jR $data;
        final /* synthetic */ boolean $isFromGalleryScan;
        final /* synthetic */ boolean $isMultiQR;
        final /* synthetic */ float $scannerZoomRatio;
        final /* synthetic */ String $zoomMethod;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ScannerVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Am.MY3jR mY3jR, ScannerVM scannerVM, boolean z10, float f10, String str, boolean z11, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$data = mY3jR;
            this.this$0 = scannerVM;
            this.$isFromGalleryScan = z10;
            this.$scannerZoomRatio = f10;
            this.$zoomMethod = str;
            this.$isMultiQR = z11;
        }

        private static final void invokeSuspend$showDQRError(ScannerVM scannerVM, String str) {
            scannerVM.pRC4y(new a4.MY3jR.O5Z56VT6(str));
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$data, this.this$0, this.$isFromGalleryScan, this.$scannerZoomRatio, this.$zoomMethod, this.$isMultiQR, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        /* JADX WARN: Code restructure failed: missing block: B:98:0x086d, code lost:
        
            if (r2 == r0) goto L99;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 2619
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.scanner.viewmodel.ScannerVM.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScannerVM(H3.MY3jR configStore, O5Z56VT6 resolveQRActionUseCase, com.paytm.android.pd.common.manager.utility.MY3jR utility, K3.MY3jR prefs, com.paytm.android.pd.common.repo.MY3jR repo, LksRT6 scannerAnalytics, com.paytm.android.pd.scanner.usecase.MY3jR boundaryDetectionUseCase, N1vNRFSd scanConfig, W7Cnq5 animConfig, String pulseScreenName, UjGBKKw defaultDispatcher, UjGBKKw ioDispatcher, O3.RFQ3AA8 communicator) {
        super(communicator);
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(resolveQRActionUseCase, "resolveQRActionUseCase");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(scannerAnalytics, "scannerAnalytics");
        Intrinsics.checkNotNullParameter(boundaryDetectionUseCase, "boundaryDetectionUseCase");
        Intrinsics.checkNotNullParameter(scanConfig, "scanConfig");
        Intrinsics.checkNotNullParameter(animConfig, "animConfig");
        Intrinsics.checkNotNullParameter(pulseScreenName, "pulseScreenName");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.configStore = configStore;
        this.resolveQRActionUseCase = resolveQRActionUseCase;
        this.utility = utility;
        this.prefs = prefs;
        this.repo = repo;
        this.scannerAnalytics = scannerAnalytics;
        this.boundaryDetectionUseCase = boundaryDetectionUseCase;
        this.scanConfig = scanConfig;
        this.animConfig = animConfig;
        this.pulseScreenName = pulseScreenName;
        this.defaultDispatcher = defaultDispatcher;
        this.ioDispatcher = ioDispatcher;
        this.currentCameraVersion = "";
        this.gpuClass = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.scanner.viewmodel.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ScannerVM.lJEvO(this.njNibPNp);
            }
        });
    }

    public static /* synthetic */ void gUh8W(ScannerVM scannerVM, String str, boolean z10, boolean z11, boolean z12, long j10, long j11, Point[] pointArr, boolean z13, boolean z14, int i10, Object obj) {
        scannerVM.rJZoEBN(str, z10, z11, (i10 & 8) != 0 ? false : z12, j10, j11, pointArr, z13, z14);
    }

    public static /* synthetic */ void jcL6PiUV(ScannerVM scannerVM, Am.MY3jR mY3jR, boolean z10, boolean z11, float f10, String str, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i10 & 16) != 0) {
            str = null;
        }
        scannerVM.zqwV0(mY3jR, z10, z11, f11, str);
    }

    public static final p763z6.MY3jR lJEvO(ScannerVM scannerVM) {
        return scannerVM.utility.zDWsfFRp();
    }

    public static /* synthetic */ void mnnFu(ScannerVM scannerVM, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        scannerVM.ahxwvx7(str, z10);
    }

    public static final String rGuJugJ(String str, ScannerVM scannerVM) {
        if (str == null) {
            return null;
        }
        String strRJCQt16 = scannerVM.utility.rJCQt16(str);
        if (HicDZW.eszJ2B0a.uYRSwDm(strRJCQt16)) {
            return strRJCQt16;
        }
        return null;
    }

    public final void aJzbOa5L(XbU7b ctaClicked) {
        Intrinsics.checkNotNullParameter(ctaClicked, "ctaClicked");
        this.scannerAnalytics.q1ORKN(ctaClicked, this.pulseScreenName);
    }

    public final void ahxwvx7(String url, boolean isPaytmUrl) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (isPaytmUrl) {
            pRC4y(new a4.MY3jR.Bv3FS(url));
        } else {
            pRC4y(new a4.MY3jR.XbU7b(Uri.parse(url)));
        }
    }

    public final int cS1hSU(boolean vpaMatchesRegEx, Bv3FS animationConfigState, boolean canBoundaryBeDrawn) {
        if (CollectionsKt.listOf((Object[]) new Bv3FS[]{Bv3FS.BORDER_ONLY, Bv3FS.BORDER_AND_FALLBACK, Bv3FS.BORDER_AND_BOUNDARY_AND_FALLBACK}).contains(animationConfigState)) {
            return lRish();
        }
        if ((vpaMatchesRegEx || animationConfigState == Bv3FS.PAYTM_BORDER_AND_BOUNDARY_AND_FALLBACK) && canBoundaryBeDrawn) {
            return this.animConfig.dUI84() ? U080F.diwali_qr_detected : U080F.qr_detected_paytm_only;
        }
        return lRish();
    }

    public final String dQccS3(LNd998w vCard) {
        int i10;
        int i11;
        String[] strArrRJCQt16 = vCard.rJCQt16();
        int i12 = -1;
        if (strArrRJCQt16 == null) {
            i10 = -1;
            break;
        }
        int length = strArrRJCQt16.length;
        i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            String str = strArrRJCQt16[i10];
            if (str != null && StringsKt.startsWith(str, "mobile", true)) {
                break;
            }
            i10++;
        }
        String[] strArrRJCQt17 = vCard.rJCQt16();
        if (strArrRJCQt17 == null) {
            i11 = -1;
            break;
        }
        int length2 = strArrRJCQt17.length;
        i11 = 0;
        while (true) {
            if (i11 >= length2) {
                i11 = -1;
                break;
            }
            String str2 = strArrRJCQt17[i11];
            if (str2 != null && StringsKt.startsWith(str2, "work", true)) {
                break;
            }
            i11++;
        }
        String[] strArrRJCQt18 = vCard.rJCQt16();
        if (strArrRJCQt18 != null) {
            int length3 = strArrRJCQt18.length;
            for (int i13 = 0; i13 < length3; i13++) {
                String str3 = strArrRJCQt18[i13];
                if (str3 != null && StringsKt.startsWith(str3, "home", true)) {
                    i12 = i13;
                    break;
                }
            }
        }
        String[] strArrMTWLV = vCard.mTWLV();
        Intrinsics.checkNotNullExpressionValue(strArrMTWLV, "getPhoneNumbers(...)");
        String strRGuJugJ = rGuJugJ(com.paytm.android.pd.tomobile.W7Cnq5.eImdmIyv((String) ArraysKt.getOrNull(strArrMTWLV, i10)), this);
        if (strRGuJugJ == null) {
            String[] strArrMTWLV2 = vCard.mTWLV();
            Intrinsics.checkNotNullExpressionValue(strArrMTWLV2, "getPhoneNumbers(...)");
            strRGuJugJ = rGuJugJ(com.paytm.android.pd.tomobile.W7Cnq5.eImdmIyv((String) ArraysKt.getOrNull(strArrMTWLV2, i11)), this);
            if (strRGuJugJ == null) {
                String[] strArrMTWLV3 = vCard.mTWLV();
                Intrinsics.checkNotNullExpressionValue(strArrMTWLV3, "getPhoneNumbers(...)");
                return rGuJugJ(com.paytm.android.pd.tomobile.W7Cnq5.eImdmIyv((String) ArraysKt.getOrNull(strArrMTWLV3, i12)), this);
            }
        }
        return strRGuJugJ;
    }

    public final boolean e6rmnLZn() {
        return this.configStore.aB0u11();
    }

    public final boolean eGN7m5() {
        return this.configStore.yiLiUsMh();
    }

    public final void eeGvX4e(String campaignId) {
        this.scannerAnalytics.dUI84(campaignId);
    }

    public final int hOufK(boolean isPaytmQr, Bv3FS animationConfigState, boolean canBoundaryBeDrawn) {
        if (CollectionsKt.listOf((Object[]) new Bv3FS[]{Bv3FS.BORDER_ONLY, Bv3FS.BORDER_AND_FALLBACK, Bv3FS.BORDER_AND_BOUNDARY_AND_FALLBACK}).contains(animationConfigState)) {
            return Lx1jI.qr_dummy_182;
        }
        return ((isPaytmQr || animationConfigState == Bv3FS.PAYTM_BORDER_AND_BOUNDARY_AND_FALLBACK) && canBoundaryBeDrawn) ? Lx1jI.qr_dummy_paytm_only : Lx1jI.qr_dummy_182;
    }

    public final void j7Fl83() {
        this.scannerAnalytics.n84TFkA9(this.pulseScreenName);
    }

    public final void jG8vLKI() {
        this.scannerAnalytics.eszJ2B0a(this.pulseScreenName);
    }

    public final boolean kYt7w(boolean isThemeEnabled) {
        return wbdsoq(isThemeEnabled) && this.prefs.oZ7qYn();
    }

    public final boolean kwniG() {
        return this.utility.zPJpxWz();
    }

    public final String lLajV96G() {
        return this.configStore.f4bPf();
    }

    public final int lRish() {
        return this.animConfig.dUI84() ? U080F.diwali_qr_detected_generic : U080F.qr_detected;
    }

    public final void lfkSI() {
        this.scannerAnalytics.oyaOvpOs(this.pulseScreenName);
    }

    public final int m8rcW6(boolean isPaytmQr, Bv3FS animationConfigState, boolean canBoundaryBeDrawn) {
        if (CollectionsKt.listOf((Object[]) new Bv3FS[]{Bv3FS.BORDER_ONLY, Bv3FS.BORDER_AND_FALLBACK, Bv3FS.BORDER_AND_BOUNDARY_AND_FALLBACK}).contains(animationConfigState)) {
            return vtWRdB6(canBoundaryBeDrawn);
        }
        if ((isPaytmQr || animationConfigState == Bv3FS.PAYTM_BORDER_AND_BOUNDARY_AND_FALLBACK) && canBoundaryBeDrawn) {
            return this.animConfig.dUI84() ? U080F.diwali_qr_scatter : U080F.qr_scatter_paytm_only;
        }
        return vtWRdB6(canBoundaryBeDrawn);
    }

    public final void mbqfW(VI3TfJlk animationType, Gyx10a qrType) {
        Intrinsics.checkNotNullParameter(animationType, "animationType");
        Intrinsics.checkNotNullParameter(qrType, "qrType");
        this.scannerAnalytics.qLLw0g(animationType, qrType, rOicYIrx(), this.currentCameraVersion, this.pulseScreenName);
    }

    public final void mpAwBV(String ctaClick) {
        Intrinsics.checkNotNullParameter(ctaClick, "ctaClick");
        this.scannerAnalytics.osx7Pl0E(ctaClick, this.pulseScreenName);
    }

    public final void mtvoSHYx(com.paytm.android.pd.scanner.usecase.N1vNRFSd choice) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        this.scannerAnalytics.rjljd6i(choice, this.pulseScreenName);
    }

    public final boolean nMgzJAb() {
        return this.configStore.iQPti();
    }

    public final void nTsRtF9(String deeplink, boolean isGalleryScan) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        if (this.utility.uTIfLNK0(deeplink)) {
            CJRHomePageItem cJRHomePageItemNyeBEo = getCommunicator().nyeBEo(deeplink);
            if (cJRHomePageItemNyeBEo == null) {
                pRC4y(a4.MY3jR.VI3TfJlk.eszJ2B0a);
                return;
            }
            cJRHomePageItemNyeBEo.getURLType();
            if (StringsKt.equals("external", cJRHomePageItemNyeBEo.getURLType(), true)) {
                pRC4y(new a4.MY3jR.VVpVRy(Uri.parse(deeplink)));
            } else {
                pRC4y(new a4.MY3jR.N1vNRFSd(deeplink, isGalleryScan, true));
            }
        }
    }

    public final void nuVNgEgU(boolean enable) {
        this.scannerAnalytics.mTWLV(enable, this.pulseScreenName);
    }

    public final void o8XBpFs(GU39Hcg.MY3jR frameTimeData) {
        Intrinsics.checkNotNullParameter(frameTimeData, "frameTimeData");
        this.scannerAnalytics.eImdmIyv(frameTimeData, this.pulseScreenName);
    }

    public final String pOWyalWZ() {
        return this.configStore.egsKh();
    }

    public final void rFPiQv6() {
        this.scannerAnalytics.eLbhX59K(this.pulseScreenName);
    }

    public final void rJZoEBN(String qrData, boolean isFromGalleryScan, boolean isPaytmMerchant, boolean isProprietaryQr, long scanTime, long scanSessionTime, Point[] cornerPoints, boolean isMultiQR, boolean vpaMatchesRegEx) {
        Object objM429constructorimpl;
        boolean zCn2fu = getCommunicator().cn2fu(qrData, isProprietaryQr);
        boolean z10 = !this.utility.zPJpxWz();
        if (!zCn2fu) {
            getCommunicator().c1pvtY("activity");
            getCommunicator().hOK23P5("UPI");
            this.scannerAnalytics.qLLw0g(VI3TfJlk.NO_ANIMATION, Gyx10a.ThirdPartyQr, rOicYIrx(), this.currentCameraVersion, this.pulseScreenName);
            String strOsx7Pl0E = NUIvmoc.osx7Pl0E(this.scanConfig, this.animConfig, this.utility.dUI84(), this.utility.zDWsfFRp(), false, vpaMatchesRegEx, false, this.currentCameraVersion);
            Boolean boolOsx7Pl0E = this.scanConfig.osx7Pl0E();
            pRC4y(new a4.MY3jR.SFMiYa(z10, qrData, isFromGalleryScan, scanSessionTime, boolOsx7Pl0E != null ? boolOsx7Pl0E.booleanValue() : false, isPaytmMerchant, strOsx7Pl0E, isProprietaryQr));
            return;
        }
        getCommunicator().c1pvtY("fragment");
        try {
            Result.Companion companion = Result.INSTANCE;
            pRC4y(aaT6EaG(z10, qrData, isFromGalleryScan, isPaytmMerchant, isProprietaryQr, scanTime, scanSessionTime, cornerPoints, isMultiQR, vpaMatchesRegEx));
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            Ac.HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
        }
        Result.m428boximpl(objM429constructorimpl);
    }

    public final p763z6.MY3jR rOicYIrx() {
        return (p763z6.MY3jR) this.gpuClass.getValue();
    }

    public final String rjEcYLh() {
        return this.configStore.jdF33N();
    }

    public final void roOlr() {
        this.scannerAnalytics.yxejkub(this.pulseScreenName);
    }

    public final void uGNMI(boolean shownStatus) {
        this.scannerAnalytics.rJCQt16(shownStatus, this.pulseScreenName);
    }

    public final int vtWRdB6(boolean canBoundaryBeDrawn) {
        if (this.animConfig.dUI84()) {
            return U080F.diwali_qr_scatter_generic;
        }
        return canBoundaryBeDrawn ? U080F.qr_scatter_without_zoom_p3 : U080F.qr_scatter_with_zoom_p1;
    }

    public final boolean wbdsoq(boolean isThemeEnabled) {
        return this.configStore.xAepMXB() && this.configStore.oqgjooY() && isThemeEnabled;
    }

    public final void xh7Miikf() {
        this.scannerAnalytics.c1pvtY(this.pulseScreenName);
    }

    public final void xtQACAHT(boolean secondAttempt) {
        this.scannerAnalytics.uTIfLNK0(secondAttempt, this.pulseScreenName);
    }

    public final void yFlnvGrD(boolean muted) {
        this.prefs.dUI84(muted);
    }

    public final void ygu2r(XbU7b ctaShown) {
        Intrinsics.checkNotNullParameter(ctaShown, "ctaShown");
        this.scannerAnalytics.zPJpxWz(ctaShown, this.pulseScreenName);
    }

    public final void ytuWpJ(boolean permissionGranted) {
        this.scannerAnalytics.rtsRj(permissionGranted, this.pulseScreenName);
    }

    public final void ywA25jds(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.scannerAnalytics.aXYSYCVY(label, this.pulseScreenName);
    }

    public final void zqwV0(Am.MY3jR data, boolean isFromGalleryScan, boolean isMultiQR, float scannerZoomRatio, String zoomMethod) {
        Intrinsics.checkNotNullParameter(data, "data");
        wsnPLH(this.defaultDispatcher, new RFQ3AA8(data, this, isFromGalleryScan, scannerZoomRatio, zoomMethod, isMultiQR, null));
    }

    public final a4.MY3jR.W7Cnq5 aaT6EaG(boolean isLoginRequired, String qrData, boolean isFromGalleryScan, boolean isPaytmMerchant, boolean isProprietaryQr, long scanTime, long scanSessionTime, Point[] cornerPoints, boolean isMultiQR, boolean vpaMatchesRegEx) {
        ArrayList arrayList;
        boolean z10;
        boolean z11;
        ArrayList arrayList2;
        if (cornerPoints != null) {
            arrayList = new ArrayList(cornerPoints.length);
            for (Point point : cornerPoints) {
                arrayList.add(point);
            }
        } else {
            arrayList = null;
        }
        StringsKt.trimIndent("\n            getOpenEASState ->\n            isLoginRequired: " + isLoginRequired + ",\n            qrData: " + qrData + lqJkkIVotwJU.aQYT + isFromGalleryScan + ",\n            isPaytmMerchant: " + isPaytmMerchant + ",\n            isProprietaryQr: " + isProprietaryQr + ",\n            scanTime: " + scanTime + ",\n            scanSessionTime: " + scanSessionTime + ",\n            cornerPoints: " + arrayList + ",\n            isMultiQR: " + isMultiQR + ",\n            vpaMatchesRegEx: " + vpaMatchesRegEx + "\n        ");
        String strFIz14cTt = isLoginRequired ? null : getCommunicator().fIz14cTt(CuakH3s9.eszJ2B0a(this), new MTPaymentTransactionMode.QrCode(qrData, isPaytmMerchant, Boolean.valueOf(isFromGalleryScan), isProprietaryQr), new HashMap());
        Bv3FS bv3FSAXYSYCVY = this.animConfig.aXYSYCVY();
        boolean zEszJ2B0a = this.animConfig.eszJ2B0a();
        Bv3FS bv3FS = Bv3FS.BORDER_AND_BOUNDARY_AND_FALLBACK_FOR_PAYTM_ONLY;
        if (bv3FSAXYSYCVY != bv3FS || vpaMatchesRegEx) {
            boolean zOZ7qYn = this.animConfig.oZ7qYn();
            z10 = zOZ7qYn;
        } else {
            z10 = false;
        }
        if (bv3FSAXYSYCVY != bv3FS || vpaMatchesRegEx) {
            boolean zIvfTYNl = this.animConfig.ivfTYNl();
            z11 = zIvfTYNl;
        } else {
            z11 = false;
        }
        boolean zZDWsfFRp = this.animConfig.zDWsfFRp();
        boolean z12 = !zZDWsfFRp && this.animConfig.eLbhX59K();
        String strOsx7Pl0E = this.animConfig.osx7Pl0E();
        com.paytm.android.pd.scanner.usecase.MY3jR mY3jR = this.boundaryDetectionUseCase;
        if (cornerPoints != null) {
            ArrayList arrayList3 = new ArrayList(cornerPoints.length);
            int i10 = 0;
            for (int length = cornerPoints.length; i10 < length; length = length) {
                arrayList3.add(com.paytm.android.pd.scanner.usecase.LNd998w.eszJ2B0a(cornerPoints[i10]));
                i10++;
            }
            arrayList2 = arrayList3;
        } else {
            arrayList2 = null;
        }
        boolean zEszJ2B0a2 = com.paytm.android.pd.scanner.usecase.MY3jR.C1094MY3jR.eszJ2B0a(mY3jR, arrayList2, isMultiQR, z11, 0.0f, 8, null);
        boolean z13 = z11;
        long jWtGiK9b = this.configStore.wtGiK9b();
        long jAjI4U = this.configStore.ajI4U();
        String strDUI84 = NUIvmoc.dUI84(this.scanConfig, this.animConfig, this.utility.dUI84(), this.utility.zDWsfFRp(), zEszJ2B0a2, vpaMatchesRegEx, false, this.currentCameraVersion, 32, null);
        O3.RFQ3AA8 communicator = getCommunicator();
        Uri uri = Uri.parse(qrData);
        boolean zAreEqual = Intrinsics.areEqual(this.scanConfig.osx7Pl0E(), Boolean.TRUE);
        String strAXYSYCVY = this.scanConfig.aXYSYCVY();
        if (strAXYSYCVY == null) {
            strAXYSYCVY = "";
        }
        Fragment fragmentGbFHS2 = communicator.gbFHS2(uri, isFromGalleryScan, zAreEqual, scanTime, scanSessionTime, isProprietaryQr, strAXYSYCVY, isPaytmMerchant, strDUI84, strFIz14cTt, strOsx7Pl0E);
        if (fragmentGbFHS2 == null) {
            throw new NullPointerException("PDScannerVM: EAS Fragment is Null");
        }
        int iHOufK = hOufK(vpaMatchesRegEx, bv3FSAXYSYCVY, zEszJ2B0a2);
        return new a4.MY3jR.W7Cnq5(isLoginRequired, zEszJ2B0a, z10, z13, fragmentGbFHS2, cornerPoints, zEszJ2B0a2, jWtGiK9b, jAjI4U, this.animConfig.aXYSYCVY(), m8rcW6(vpaMatchesRegEx, bv3FSAXYSYCVY, zEszJ2B0a2), cS1hSU(vpaMatchesRegEx, bv3FSAXYSYCVY, zEszJ2B0a2), iHOufK, vpaMatchesRegEx, iHOufK == Lx1jI.qr_dummy_paytm_only ? this.configStore.ax4dV() : this.configStore.u4hrVG5i(), zZDWsfFRp, z12);
    }
}
