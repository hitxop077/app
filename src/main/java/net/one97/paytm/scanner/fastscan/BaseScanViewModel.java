package net.one97.paytm.scanner.fastscan;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.CuakH3s9;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.scanner.fastscan.viewmodel.ScanCoordinator;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u000e\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0010¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\"\u0010\tJ\u0015\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0007¢\u0006\u0004\b'\u0010\tJ\u0010\u0010(\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0016¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0007¢\u0006\u0004\b-\u0010\tJ\u0017\u0010.\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u000100¢\u0006\u0004\b1\u00102J%\u00103\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u00105\u001a\u00020\u0016¢\u0006\u0004\b6\u00107J)\u00109\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u00010\u00162\u0006\u00108\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b9\u0010:J9\u0010A\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u00102\b\u0010@\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\bA\u0010BJ\u0015\u0010C\u001a\u00020\u00072\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bC\u0010DJU\u0010I\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00162\b\b\u0002\u0010E\u001a\u00020\u00102\b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010\u0019\u001a\u0004\u0018\u0001002\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010H\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\u00102\b\u0010@\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u0016¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020\u00072\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bM\u0010DJ\u007f\u0010X\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00162\u0006\u0010O\u001a\u00020\u00102\u0006\u0010P\u001a\u00020\u00102\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u00162\b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010\u0019\u001a\u0004\u0018\u0001002\u0006\u0010R\u001a\u00020\u00102\u0006\u0010S\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010T\u001a\u00020\u00102\b\u0010V\u001a\u0004\u0018\u00010U2\u0006\u0010H\u001a\u00020\u00102\u0006\u0010W\u001a\u00020\u0016¢\u0006\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR%\u0010k\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020h\u0012\u0004\u0012\u00020=0g\u0018\u00010f8F¢\u0006\u0006\u001a\u0004\bi\u0010jR\u0014\u0010m\u001a\u00020\u000b8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bl\u0010\rR\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00070n8F¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0017\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00070n8F¢\u0006\u0006\u001a\u0004\br\u0010pR$\u0010y\u001a\u00020\u00102\u0006\u0010t\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR(\u0010|\u001a\u0004\u0018\u00010\u00162\b\u0010t\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010L\"\u0004\b{\u0010,R(\u0010*\u001a\u0004\u0018\u00010\u00162\b\u0010t\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b}\u0010L\"\u0004\b~\u0010,R&\u0010\u0081\u0001\u001a\u00020\u00102\u0006\u0010t\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\r\u001a\u0004\b\u007f\u0010v\"\u0005\b\u0080\u0001\u0010xR*\u0010\u0084\u0001\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0007\u0012\u0005\u0018\u00010\u0082\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00160g0f8F¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010jR'\u0010\u0087\u0001\u001a\u00020\u00102\u0006\u0010t\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0085\u0001\u0010v\"\u0005\b\u0086\u0001\u0010xR%\u0010\u0089\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020=0g0f8F¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010jR4\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100f2\f\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00100f8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b\u008a\u0001\u0010j\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0013\u0010\u008f\u0001\u001a\u00020\u00108F¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010v¨\u0006\u0090\u0001"}, d2 = {"Lnet/one97/paytm/scanner/fastscan/BaseScanViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lnet/one97/paytm/scanner/fastscan/viewmodel/ScanCoordinator;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "resetScanner", "()V", "resetAndCleanupOldScannerData", "Lnet/one97/paytm/scanner/fastscan/UjGBKKw;", "getQrRepository", "()Lnet/one97/paytm/scanner/fastscan/UjGBKKw;", "Landroid/content/Context;", "context", "", "getOneTimePopupdialogueCheck", "(Landroid/content/Context;)Z", "id", "setOneTimePopupdialogueCheck", "(Landroid/content/Context;Z)V", "", "deeplink", "Landroidx/fragment/app/FragmentActivity;", "activity", "onDeepLinkReceived", "(Ljava/lang/String;Landroidx/fragment/app/FragmentActivity;)V", "Landroidx/lifecycle/RkdvoZ;", "lifecycleOwner", "isScanOnly", "isFromH5", "t6NhO2", "(Landroidx/lifecycle/RkdvoZ;ZZ)V", "onCleared", "LJ6/LNd998w;", "result", "vtWRdB6", "(LJ6/LNd998w;)V", "rOicYIrx", "q621agW", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "qrData", "lRish", "(Ljava/lang/String;)V", "pRC4y", "gUh8W", "(Landroidx/fragment/app/FragmentActivity;)V", "Landroid/app/Activity;", "n40GqHTQ", "(Ljava/lang/String;Landroid/app/Activity;)V", "nTsRtF9", "(Ljava/lang/String;Landroidx/fragment/app/FragmentActivity;Z)V", "title", "lJEvO", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;)V", "message", "rJZoEBN", "(Ljava/lang/String;Ljava/lang/String;Landroidx/fragment/app/FragmentActivity;)V", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "Lnet/one97/paytm/scanner/QRHandler/XbU7b;", "qrOperation", "isPaytmMerchant", "uthMedium", "wsnPLH", "(Landroidx/fragment/app/FragmentActivity;Landroid/os/Bundle;Lnet/one97/paytm/scanner/QRHandler/XbU7b;ZLjava/lang/String;)V", "zY0gbzI", "(Lnet/one97/paytm/scanner/QRHandler/XbU7b;)V", "isProsperityQR", "", "scanTime", "isFragmentTransitionEligible", "fxjjp3L", "(Ljava/lang/String;ZLjava/lang/Long;Landroid/app/Activity;ZZZLjava/lang/String;)V", "p5ixf7A", "()Ljava/lang/String;", "mdZSo", "code", "shouldInvokeRecentFlow", "isCameraScan", "source", "isUpiOnlyUser", ScanNPayPaymentsConstants.DISMISS_KEYBOARD_ON_PAY, "isAutoFlashTxn", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;", "cjrHomePageItem", "screenName", "dQccS3", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/Long;Landroid/app/Activity;ZZZZLnet/one97/paytm/common/entity/shopping/CJRHomePageItem;ZLjava/lang/String;)V", "Lnet/one97/paytm/scanner/fastscan/viewmodel/LksRT6;", "njNibPNp", "Lnet/one97/paytm/scanner/fastscan/viewmodel/LksRT6;", "stateManager", "Lnet/one97/paytm/scanner/fastscan/viewmodel/AXWzg4r;", "vo5p9AUA", "Lnet/one97/paytm/scanner/fastscan/viewmodel/AXWzg4r;", "eventHandler", "Lnet/one97/paytm/scanner/fastscan/viewmodel/MY3jR;", "gmzPK", "Lnet/one97/paytm/scanner/fastscan/viewmodel/MY3jR;", "businessLogic", "Landroidx/lifecycle/AfGFIA;", "Lkotlin/Pair;", "Lnet/one97/paytm/scanner/fastscan/I1KGSb0S;", "znIff", "()Landroidx/lifecycle/AfGFIA;", "qrOperationsLiveData", "mO2eijT", "repository", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "vZ7b2", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "onFirstFrameRendered", "hk3cm", "onGalleryQRNotRecognised", "value", "xaBTL6e", "()Z", "rGuJugJ", "(Z)V", "isGalleryScan", "getQrCodeId", "hOufK", "qrCodeId", "pYrsb", "m8rcW6", "i8UtiT", "aaT6EaG", "needToHandleResult", "", "ueK9oLv", "handledOnView", "lLajV96G", "cS1hSU", "isPermissionDenied", "vY04b", "invokeEvent", "kHUok5hr", "setShouldExist", "(Landroidx/lifecycle/AfGFIA;)V", "shouldExist", "lAA5v0F", "isNewPaytmQRRolloutEnabled", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseScanViewModel extends AndroidViewModel implements ScanCoordinator {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final net.one97.paytm.scanner.fastscan.viewmodel.MY3jR businessLogic;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final net.one97.paytm.scanner.fastscan.viewmodel.LksRT6 stateManager;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final net.one97.paytm.scanner.fastscan.viewmodel.AXWzg4r eventHandler;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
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
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseScanViewModel.this.new MY3jR(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
        
            if (p195gb.W7Cnq5.ivfTYNl(r4) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L47
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L3e
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                net.one97.paytm.scanner.fastscan.BaseScanViewModel r5 = net.one97.paytm.scanner.fastscan.BaseScanViewModel.this
                android.app.Application r5 = r5.getApplication()
                java.lang.String r1 = "android.permission.CAMERA"
                boolean r5 = com.paytm.utility.permission.VVpVRy.eLbhX59K(r5, r1)
                if (r5 == 0) goto L47
                net.one97.paytm.scanner.fastscan.BaseScanViewModel r5 = net.one97.paytm.scanner.fastscan.BaseScanViewModel.this
                kotlinx.coroutines.flow.Qq2TyU2J r5 = r5.vZ7b2()
                r4.label = r3
                java.lang.Object r5 = kotlinx.coroutines.flow.Lx1jI.mK94T(r5, r4)
                if (r5 != r0) goto L3e
                goto L46
            L3e:
                r4.label = r2
                java.lang.Object r5 = p195gb.W7Cnq5.ivfTYNl(r4)
                if (r5 != r0) goto L47
            L46:
                return r0
            L47:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.scanner.fastscan.BaseScanViewModel.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseScanViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        net.one97.paytm.scanner.fastscan.viewmodel.LksRT6 lksRT6 = new net.one97.paytm.scanner.fastscan.viewmodel.LksRT6(application);
        this.stateManager = lksRT6;
        net.one97.paytm.scanner.fastscan.viewmodel.AXWzg4r aXWzg4r = new net.one97.paytm.scanner.fastscan.viewmodel.AXWzg4r(this, lksRT6.zPJpxWz());
        this.eventHandler = aXWzg4r;
        this.businessLogic = new net.one97.paytm.scanner.fastscan.viewmodel.MY3jR(lksRT6, aXWzg4r, this, CuakH3s9.eszJ2B0a(this));
    }

    public static final Unit bbHLTg0(BaseScanViewModel baseScanViewModel, Boolean bool) {
        baseScanViewModel.rGuJugJ(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void aaT6EaG(boolean z10) {
        this.stateManager.aNB31q(z10);
    }

    public final void cS1hSU(boolean z10) {
        this.stateManager.m7KrVcu(z10);
    }

    public final void dQccS3(String code, boolean shouldInvokeRecentFlow, boolean isCameraScan, String source, Long scanTime, Activity activity, boolean isUpiOnlyUser, boolean dismissKeyboardOnPay, boolean isScanOnly, boolean isAutoFlashTxn, CJRHomePageItem cjrHomePageItem, boolean isFragmentTransitionEligible, String screenName) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.businessLogic.zPJpxWz(code, shouldInvokeRecentFlow, isCameraScan, source, scanTime, activity, isUpiOnlyUser, dismissKeyboardOnPay, isScanOnly, isAutoFlashTxn, cjrHomePageItem, isFragmentTransitionEligible, screenName);
    }

    public final void fxjjp3L(String result, boolean isProsperityQR, Long scanTime, Activity activity, boolean isScanOnly, boolean isFragmentTransitionEligible, boolean isPaytmMerchant, String uthMedium) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.businessLogic.oZ7qYn(result, isProsperityQR, scanTime, activity, isScanOnly, isFragmentTransitionEligible, isPaytmMerchant, uthMedium);
    }

    public final void gUh8W(FragmentActivity activity) {
        this.eventHandler.sVizei(activity);
    }

    @Override // net.one97.paytm.scanner.fastscan.viewmodel.ScanCoordinator
    public boolean getOneTimePopupdialogueCheck(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.eventHandler.oyaOvpOs(context);
    }

    @Override // net.one97.paytm.scanner.fastscan.viewmodel.ScanCoordinator
    public UjGBKKw getQrRepository() {
        return this.stateManager.c1pvtY();
    }

    public final void hOufK(String str) {
        this.stateManager.rrOpSI(str);
    }

    public final kotlinx.coroutines.flow.Qq2TyU2J hk3cm() {
        return this.stateManager.jAM6dcNA();
    }

    public final boolean i8UtiT() {
        return this.stateManager.mTWLV();
    }

    public final androidx.lifecycle.AfGFIA kHUok5hr() {
        return this.stateManager.mK94T();
    }

    public final boolean lAA5v0F() {
        return this.stateManager.wtGiK9b();
    }

    public final void lJEvO(FragmentActivity activity, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.eventHandler.wtGiK9b(activity, title);
    }

    public final boolean lLajV96G() {
        return this.stateManager.fk0tr();
    }

    public final void lRish(String qrData) {
        Intrinsics.checkNotNullParameter(qrData, "qrData");
        this.businessLogic.rjljd6i(qrData);
    }

    public final void m8rcW6(String str) {
        this.stateManager.hOK23P5(str);
    }

    public final UjGBKKw mO2eijT() {
        return this.stateManager.c1pvtY();
    }

    public final void mdZSo(net.one97.paytm.scanner.QRHandler.XbU7b qrOperation) {
        Intrinsics.checkNotNullParameter(qrOperation, "qrOperation");
        this.businessLogic.osx7Pl0E(qrOperation);
    }

    public final void n40GqHTQ(String deeplink, Activity activity) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.eventHandler.rtsRj(deeplink, activity);
    }

    public final void nTsRtF9(String result, FragmentActivity activity, boolean isScanOnly) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.eventHandler.z3luKc(result, activity, isScanOnly);
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        mO2eijT().q1ORKN();
        super.onCleared();
    }

    @Override // net.one97.paytm.scanner.fastscan.viewmodel.ScanCoordinator
    public void onDeepLinkReceived(String deeplink, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.eventHandler.n84TFkA9(deeplink, activity);
    }

    public final String p5ixf7A() {
        return this.stateManager.oyaOvpOs();
    }

    public final void pRC4y() {
        this.stateManager.osx7Pl0E();
    }

    public final String pYrsb() {
        return this.stateManager.bsO5Vo();
    }

    public final Object q621agW(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new MY3jR(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void rGuJugJ(boolean z10) {
        this.stateManager.f4bPf(z10);
    }

    public final void rJZoEBN(String title, String message, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.eventHandler.sgXstV(title, message, activity);
    }

    public final void rOicYIrx() {
        mO2eijT().mK94T();
    }

    @Override // net.one97.paytm.scanner.fastscan.viewmodel.ScanCoordinator
    public void resetAndCleanupOldScannerData() {
        resetScanner();
        getQrRepository().q1ORKN();
    }

    @Override // net.one97.paytm.scanner.fastscan.viewmodel.ScanCoordinator
    public void resetScanner() {
        aaT6EaG(true);
        getQrRepository().d3penA();
    }

    @Override // net.one97.paytm.scanner.fastscan.viewmodel.ScanCoordinator
    public void setOneTimePopupdialogueCheck(Context context, boolean id2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eventHandler.nyeBEo(context, id2);
    }

    public final void t6NhO2(androidx.lifecycle.RkdvoZ lifecycleOwner, boolean isScanOnly, boolean isFromH5) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        mO2eijT().d3penA();
        mO2eijT().rtsRj().observe(lifecycleOwner, new AAnYcst(new Function1() { // from class: net.one97.paytm.scanner.fastscan.JmXmcSi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseScanViewModel.bbHLTg0(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    public final androidx.lifecycle.AfGFIA ueK9oLv() {
        return this.stateManager.zPJpxWz();
    }

    public final androidx.lifecycle.AfGFIA vY04b() {
        return this.stateManager.qLLw0g();
    }

    public final kotlinx.coroutines.flow.Qq2TyU2J vZ7b2() {
        return this.stateManager.rJCQt16();
    }

    public final void vtWRdB6(J6.LNd998w result) {
        Intrinsics.checkNotNullParameter(result, "result");
        mO2eijT().eTQUrp(result);
    }

    public final void wsnPLH(FragmentActivity activity, Bundle bundle, net.one97.paytm.scanner.QRHandler.XbU7b qrOperation, boolean isPaytmMerchant, String uthMedium) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(qrOperation, "qrOperation");
        this.businessLogic.ivfTYNl(activity, bundle, qrOperation, isPaytmMerchant, uthMedium);
    }

    public final boolean xaBTL6e() {
        return this.stateManager.nyeBEo();
    }

    public final void zY0gbzI(net.one97.paytm.scanner.QRHandler.XbU7b qrOperation) {
        Intrinsics.checkNotNullParameter(qrOperation, "qrOperation");
        this.businessLogic.dUI84(qrOperation);
    }

    public final androidx.lifecycle.AfGFIA znIff() {
        return this.stateManager.sMxPLer();
    }
}
