package net.one97.paytm.scannerV2.fastscan;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Qq2TyU2J;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0011\u0010\u0012JE\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\b2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000b0\u00162\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u0012J'\u0010$\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u001d\u0010*\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u000b¢\u0006\u0004\b,\u0010\u0012J!\u0010/\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010(2\b\u0010.\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u000b¢\u0006\u0004\b1\u0010\u0012J\r\u00102\u001a\u00020\u000b¢\u0006\u0004\b2\u0010\u0012R\u001d\u00109\u001a\b\u0012\u0004\u0012\u000204038\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u0010=\u001a\u00020\u000e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\u0010R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000b0>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000b0>8\u0006¢\u0006\f\n\u0004\bD\u0010@\u001a\u0004\bE\u0010BR\"\u0010I\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010P\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010H\u001a\u0004\bN\u0010J\"\u0004\bO\u0010LR8\u0010W\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010R\u0012\u0006\u0012\u0004\u0018\u00010\"0Q038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u00106\u001a\u0004\bT\u00108\"\u0004\bU\u0010VR)\u0010[\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020X0Q038\u0006¢\u0006\f\n\u0004\bY\u00106\u001a\u0004\bZ\u00108R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020\b038\u0006¢\u0006\f\n\u0004\b\\\u00106\u001a\u0004\b]\u00108R\u001d\u0010a\u001a\b\u0012\u0004\u0012\u00020\b038\u0006¢\u0006\f\n\u0004\b_\u00106\u001a\u0004\b`\u00108R(\u0010e\u001a\b\u0012\u0004\u0012\u00020\b038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u00106\u001a\u0004\bc\u00108\"\u0004\bd\u0010VR$\u0010m\u001a\u0004\u0018\u00010f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010l¨\u0006n"}, d2 = {"Lnet/one97/paytm/scannerV2/fastscan/BaseCoreScanViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/RkdvoZ;", "lifecycleOwner", "", "isScanOnly", "isFromH5", "", "pRC4y", "(Landroidx/lifecycle/RkdvoZ;ZZ)V", "Lnet/one97/paytm/scannerV2/fastscan/Lx1jI;", "i8UtiT", "()Lnet/one97/paytm/scannerV2/fastscan/Lx1jI;", "onCleared", "()V", "LJ6/LNd998w;", "result", "isScanosaurScanner", "Lkotlin/Function1;", "LAm/MY3jR;", "onGalleryOrFound", "Lkotlin/Function0;", "onGalleryQrNotFound", "pYrsb", "(LJ6/LNd998w;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "resetScanner", "Lnet/one97/paytm/activity/PaytmActivity;", "paytmActivity", "Landroidx/fragment/app/Fragment;", "fragment", "", "fragmentTag", "q621agW", "(Lnet/one97/paytm/activity/PaytmActivity;Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "LAm/XbU7b;", "scanUiAction", "", "timeValue", "p5ixf7A", "(LAm/XbU7b;J)V", "zY0gbzI", "onStopTimeStamp", "screenCloseReason", "t6NhO2", "(Ljava/lang/Long;Ljava/lang/String;)V", "bbHLTg0", "znIff", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/scanner/fastscan/I1KGSb0S;", "njNibPNp", "Landroidx/lifecycle/AfGFIA;", "vY04b", "()Landroidx/lifecycle/AfGFIA;", "qrOperationsLiveData", "vo5p9AUA", "Lnet/one97/paytm/scannerV2/fastscan/Lx1jI;", "vZ7b2", "repository", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "gmzPK", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "wsnPLH", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "onFirstFrameRendered", "zYD7SXW6", "mdZSo", "onGalleryQRNotRecognised", "xINpNt2d", "Z", "isGalleryScan", "()Z", "setGalleryScan", "(Z)V", "fdmP9GD", "getNeedToHandleResult", "mO2eijT", "needToHandleResult", "Lkotlin/Pair;", "", "vskcqLTQ", "getHandledOnView", "setHandledOnView", "(Landroidx/lifecycle/AfGFIA;)V", "handledOnView", "Lnet/one97/paytm/scanner/QRHandler/XbU7b;", "pz7TsV", "getInvokeEvent", "invokeEvent", "dNE3s", "getToggleFlash", "toggleFlash", "i2VlO", "getResetCameraOnResponse", "resetCameraOnResponse", "zigsCJW", "getShouldExist", "setShouldExist", "shouldExist", "LAm/N1vNRFSd;", "ca3iT", "LAm/N1vNRFSd;", "hk3cm", "()LAm/N1vNRFSd;", "kHUok5hr", "(LAm/N1vNRFSd;)V", "scanConfigData", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseCoreScanViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Am.N1vNRFSd scanConfigData;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final AfGFIA toggleFlash;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean needToHandleResult;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Qq2TyU2J onFirstFrameRendered;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final AfGFIA resetCameraOnResponse;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final AfGFIA qrOperationsLiveData;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final AfGFIA invokeEvent;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lx1jI repository;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public AfGFIA handledOnView;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isGalleryScan;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Qq2TyU2J onGalleryQRNotRecognised;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public AfGFIA shouldExist;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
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
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Am.XbU7b.values().length];
            try {
                iArr[Am.XbU7b.ATTACH_CHILD_VIEW_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Am.XbU7b.BORDER_ANIMATION_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Am.XbU7b.QR_BURST_ANIMATION_TIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Am.XbU7b.MODULE_INIT_TIME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Am.XbU7b.SCANNER_UI_BINDING_CREATION_TIME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Am.XbU7b.SCANNER_UI_CONTAINER_CREATION_TIME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Am.XbU7b.RECENTS_UI_RENDERING_TIME.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Am.XbU7b.RECENTS_DATA_LOAD_TIME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCoreScanViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        AfGFIA afGFIA = new AfGFIA();
        this.qrOperationsLiveData = afGFIA;
        Lx1jI lx1jI = new Lx1jI(afGFIA);
        this.repository = lx1jI;
        this.onFirstFrameRendered = lx1jI.oyaOvpOs();
        this.onGalleryQRNotRecognised = lx1jI.n84TFkA9();
        this.needToHandleResult = true;
        this.handledOnView = new AfGFIA();
        this.invokeEvent = new AfGFIA();
        this.toggleFlash = new AfGFIA();
        this.resetCameraOnResponse = new AfGFIA();
        this.shouldExist = new AfGFIA();
    }

    public static /* synthetic */ void n40GqHTQ(BaseCoreScanViewModel baseCoreScanViewModel, RkdvoZ rkdvoZ, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getQrData");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        baseCoreScanViewModel.pRC4y(rkdvoZ, z10, z11);
    }

    public static final Unit ueK9oLv(BaseCoreScanViewModel baseCoreScanViewModel, Boolean bool) {
        baseCoreScanViewModel.isGalleryScan = bool.booleanValue();
        return Unit.INSTANCE;
    }

    public final void bbHLTg0() {
        net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a.n84TFkA9();
    }

    /* JADX INFO: renamed from: hk3cm, reason: from getter */
    public final Am.N1vNRFSd getScanConfigData() {
        return this.scanConfigData;
    }

    /* JADX INFO: renamed from: i8UtiT, reason: from getter */
    public final Lx1jI getRepository() {
        return this.repository;
    }

    public final void kHUok5hr(Am.N1vNRFSd n1vNRFSd) {
        this.scanConfigData = n1vNRFSd;
    }

    public final void mO2eijT(boolean z10) {
        this.needToHandleResult = z10;
    }

    /* JADX INFO: renamed from: mdZSo, reason: from getter */
    public final Qq2TyU2J getOnGalleryQRNotRecognised() {
        return this.onGalleryQRNotRecognised;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        Lx1jI lx1jI = this.repository;
        if (lx1jI != null) {
            lx1jI.yxejkub();
        }
        super.onCleared();
    }

    public final void p5ixf7A(Am.XbU7b scanUiAction, long timeValue) {
        Intrinsics.checkNotNullParameter(scanUiAction, "scanUiAction");
        try {
            QrScanSessionLogger qrScanSessionLogger = QrScanSessionLogger.getInstance();
            switch (MY3jR.eszJ2B0a[scanUiAction.ordinal()]) {
                case 1:
                    qrScanSessionLogger.setAttachChildViewTime(Long.valueOf(timeValue));
                    return;
                case 2:
                    qrScanSessionLogger.setBorderAnimationTime(Long.valueOf(timeValue));
                    return;
                case 3:
                    qrScanSessionLogger.setQrBurstAnimationTime(Long.valueOf(timeValue));
                    return;
                case 4:
                    qrScanSessionLogger.setModuleInitTime(Long.valueOf(timeValue));
                    return;
                case 5:
                    qrScanSessionLogger.setScannerUiBindingCreationTime(Long.valueOf(timeValue));
                    return;
                case 6:
                    qrScanSessionLogger.setScannerUiContainerCreationTime(Long.valueOf(timeValue));
                    return;
                case 7:
                    qrScanSessionLogger.setRecentsUiRenderingTime(Long.valueOf(timeValue));
                    return;
                case 8:
                    qrScanSessionLogger.setRecentsDataLoadTime(Long.valueOf(timeValue));
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void pRC4y(RkdvoZ lifecycleOwner, boolean isScanOnly, boolean isFromH5) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.repository.fIz14cTt();
        this.repository.bsO5Vo().observe(lifecycleOwner, new AAnYcst(new Function1() { // from class: net.one97.paytm.scannerV2.fastscan.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseCoreScanViewModel.ueK9oLv(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    public final void pYrsb(J6.LNd998w result, boolean isScanosaurScanner, Function1 onGalleryOrFound, Function0 onGalleryQrNotFound) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(onGalleryOrFound, "onGalleryOrFound");
        Intrinsics.checkNotNullParameter(onGalleryQrNotFound, "onGalleryQrNotFound");
        this.repository.jdF33N(result, isScanosaurScanner, onGalleryOrFound, onGalleryQrNotFound);
    }

    public final void q621agW(PaytmActivity paytmActivity, Fragment fragment, String fragmentTag) {
        UvR31Td uvR31TdRtsRj;
        UvR31Td uvR31TdN84TFkA9;
        UvR31Td uvR31TdOZ7qYn;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fragmentTag, "fragmentTag");
        if (paytmActivity != null) {
            try {
                FragmentManager supportFragmentManager = paytmActivity.getSupportFragmentManager();
                if (supportFragmentManager == null || (uvR31TdRtsRj = supportFragmentManager.rtsRj()) == null || (uvR31TdN84TFkA9 = uvR31TdRtsRj.n84TFkA9(R.id.scan_only_frag_container_ll, fragment, fragmentTag)) == null || (uvR31TdOZ7qYn = uvR31TdN84TFkA9.oZ7qYn(null)) == null) {
                    return;
                }
                uvR31TdOZ7qYn.qLLw0g();
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    public final void resetScanner() {
        this.needToHandleResult = true;
        Lx1jI repository = getRepository();
        if (repository != null) {
            repository.fIz14cTt();
        }
        getRepository().yxejkub();
    }

    public final void t6NhO2(Long onStopTimeStamp, String screenCloseReason) {
        Long lValueOf;
        if (onStopTimeStamp != null) {
            lValueOf = Long.valueOf(System.currentTimeMillis() - onStopTimeStamp.longValue());
        } else {
            lValueOf = null;
        }
        net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a.rJCQt16(lValueOf, screenCloseReason);
    }

    /* JADX INFO: renamed from: vY04b, reason: from getter */
    public final AfGFIA getQrOperationsLiveData() {
        return this.qrOperationsLiveData;
    }

    public final Lx1jI vZ7b2() {
        return this.repository;
    }

    /* JADX INFO: renamed from: wsnPLH, reason: from getter */
    public final Qq2TyU2J getOnFirstFrameRendered() {
        return this.onFirstFrameRendered;
    }

    public final void zY0gbzI() {
        QrScanSessionLogger.getInstance().setScanConfigData(this.scanConfigData);
    }

    public final void znIff() {
        net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a.bsO5Vo();
    }
}
