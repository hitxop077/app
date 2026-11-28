package net.one97.paytm.phoenix.domainLayer;

import Yi.O5Z56VT6;
import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.ZKBAd;
import java.io.FileInputStream;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.data.PhoenixLoaderDataSource;
import net.one97.paytm.phoenix.data.PhoenixLoaderUIConfig;
import net.one97.paytm.phoenix.provider.download.FileDownloadError;
import net.one97.paytm.phoenix.provider.download.PhoenixFileDownloadProvider;
import net.one97.paytm.phoenix.util.PhoenixConfigUtils;
import net.one97.paytm.phoenix.util.UvR31Td;
import net.one97.paytm.phoenix.util.YcaGN;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd implements Ji.MY3jR.InterfaceC0095MY3jR, androidx.lifecycle.N1vNRFSd {
    public Timer gmzPK;
    public final O5Z56VT6.MY3jR njNibPNp;
    public final QLaNltKD vo5p9AUA;
    public final Lazy xINpNt2d;
    public final AfGFIA zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends TimerTask {
        public AAnYcst() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            N1vNRFSd.this.uTIfLNK0(new net.one97.paytm.phoenix.ui.AAnYcst.MY3jR(new net.one97.paytm.phoenix.error.MY3jR(7, null, null, null, 14, null)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $fileName;
        final /* synthetic */ String $uri;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.phoenix.domainLayer.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1829MY3jR implements PhoenixFileDownloadProvider.OnFileDownloadedInterface {
            public final /* synthetic */ String aXYSYCVY;
            public final /* synthetic */ N1vNRFSd eszJ2B0a;

            public C1829MY3jR(N1vNRFSd n1vNRFSd, String str) {
                this.eszJ2B0a = n1vNRFSd;
                this.aXYSYCVY = str;
            }

            @Override // net.one97.paytm.phoenix.provider.download.PhoenixFileDownloadProvider.OnFileDownloadedInterface
            public void onDownloadOperationFinished(String str, String str2, String str3, FileDownloadError fileDownloadError) {
                String str4 = unxpZGuGQEiNMG.bIRJh;
                if (fileDownloadError != null) {
                    YcaGN.eszJ2B0a.aXYSYCVY(str4, "file download error: " + fileDownloadError);
                    return;
                }
                FileInputStream fileInputStreamOZ7qYn = UvR31Td.eszJ2B0a.oZ7qYn(str3);
                if (fileInputStreamOZ7qYn == null) {
                    YcaGN.eszJ2B0a.aXYSYCVY(str4, "download file input stream is null");
                    return;
                }
                YcaGN.eszJ2B0a.eszJ2B0a(str4, "fileInputStream is ready from phoenix file download. path: " + str3);
                this.eszJ2B0a.uTIfLNK0(new net.one97.paytm.phoenix.ui.AAnYcst.LNd998w(fileInputStreamOZ7qYn, this.aXYSYCVY, new PhoenixLoaderUIConfig(0, false, false, null, this.eszJ2B0a.njNibPNp.sVizei(), this.eszJ2B0a.njNibPNp.m7KrVcu(), this.eszJ2B0a.njNibPNp.rrOpSI(), null, 143, null)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, String str, String str2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$fileName = str;
            this.$uri = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new MY3jR(this.$context, this.$fileName, this.$uri, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PhoenixFileDownloadProvider phoenixFileDownloadProviderDUI84 = N1vNRFSd.this.dUI84();
            String filePath = phoenixFileDownloadProviderDUI84 != null ? phoenixFileDownloadProviderDUI84.getFilePath(this.$context, false, this.$fileName) : null;
            if (filePath == null || StringsKt.isBlank(filePath)) {
                PhoenixFileDownloadProvider phoenixFileDownloadProviderDUI85 = N1vNRFSd.this.dUI84();
                if (phoenixFileDownloadProviderDUI85 != null) {
                    Context context = this.$context;
                    String str = this.$fileName;
                    String str2 = this.$uri;
                    phoenixFileDownloadProviderDUI85.enqueueFileDownload(context, str, str2, false, new C1829MY3jR(N1vNRFSd.this, str2));
                }
                return Unit.INSTANCE;
            }
            FileInputStream fileInputStreamOZ7qYn = UvR31Td.eszJ2B0a.oZ7qYn(filePath);
            if (fileInputStreamOZ7qYn != null) {
                PhoenixLoaderUIConfig phoenixLoaderUIConfig = new PhoenixLoaderUIConfig(0, false, false, null, N1vNRFSd.this.njNibPNp.sVizei(), N1vNRFSd.this.njNibPNp.m7KrVcu(), N1vNRFSd.this.njNibPNp.rrOpSI(), null, 143, null);
                YcaGN ycaGN = YcaGN.eszJ2B0a;
                ycaGN.eszJ2B0a("PhoenixLoadingUseCase", "fileInputStream is ready from cached file. path: " + filePath);
                ycaGN.eszJ2B0a("PhoenixLoadingUseCase", "loader download complete. loaderUIConfig: " + phoenixLoaderUIConfig);
                N1vNRFSd.this.uTIfLNK0(new net.one97.paytm.phoenix.ui.AAnYcst.LNd998w(fileInputStreamOZ7qYn, this.$uri, phoenixLoaderUIConfig));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public N1vNRFSd(O5Z56VT6.MY3jR phoenixContainerData, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(phoenixContainerData, "phoenixContainerData");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.njNibPNp = phoenixContainerData;
        this.vo5p9AUA = scope;
        this.zYD7SXW6 = new AfGFIA();
        this.xINpNt2d = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.domainLayer.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.zDWsfFRp();
            }
        });
    }

    public static final PhoenixFileDownloadProvider zDWsfFRp() {
        return (PhoenixFileDownloadProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixFileDownloadProvider.class.getName());
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void baCZg(int i10, boolean z10) {
        Ji.MY3jR.InterfaceC0095MY3jR.C0096MY3jR.eLbhX59K(this, i10, z10);
    }

    public final void bsO5Vo() {
        uTIfLNK0(net.one97.paytm.phoenix.ui.AAnYcst.RFQ3AA8.eszJ2B0a);
    }

    public final PhoenixFileDownloadProvider dUI84() {
        return (PhoenixFileDownloadProvider) this.xINpNt2d.getValue();
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void egwiL(boolean z10) {
        if (z10) {
            if (yxejkub()) {
                rtsRj(zPJpxWz());
            } else {
                uTIfLNK0(net.one97.paytm.phoenix.ui.AAnYcst.RFQ3AA8.eszJ2B0a);
            }
        }
    }

    public final void jAM6dcNA(Context context) {
        PhoenixLoaderDataSource localFilePath;
        Intrinsics.checkNotNullParameter(context, "context");
        if (mTWLV()) {
            String strYiLiUsMh = this.njNibPNp.yiLiUsMh();
            String strGOqrBax = this.njNibPNp.gOqrBax();
            String strHOK23P5 = this.njNibPNp.hOK23P5();
            int iGbFHS2 = this.njNibPNp.gbFHS2();
            boolean zTV9jQB5 = this.njNibPNp.tV9jQB5();
            Integer numValueOf = this.njNibPNp.tV9jQB5() ? Integer.valueOf(rjljd6i()) : null;
            float fSVizei = this.njNibPNp.sVizei();
            String strM7KrVcu = this.njNibPNp.m7KrVcu();
            float fRrOpSI = this.njNibPNp.rrOpSI();
            if (strHOK23P5 != null && !StringsKt.isBlank(strHOK23P5)) {
                localFilePath = new PhoenixLoaderDataSource.BundledAsset(strHOK23P5);
            } else if (strYiLiUsMh != null && !StringsKt.isBlank(strYiLiUsMh)) {
                String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(strYiLiUsMh, "/", (String) null, 2, (Object) null);
                FileInputStream fileInputStreamOZ7qYn = UvR31Td.eszJ2B0a.oZ7qYn(strYiLiUsMh);
                if (fileInputStreamOZ7qYn == null) {
                    localFilePath = PhoenixLoaderDataSource.Default.INSTANCE;
                } else {
                    if (!StringsKt.isBlank(strSubstringAfterLast$default)) {
                        strYiLiUsMh = strSubstringAfterLast$default;
                    }
                    localFilePath = new PhoenixLoaderDataSource.LocalFilePath(strYiLiUsMh, fileInputStreamOZ7qYn);
                }
            } else if (strGOqrBax == null || StringsKt.isBlank(strGOqrBax)) {
                localFilePath = PhoenixLoaderDataSource.Default.INSTANCE;
            } else {
                String strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strGOqrBax, "/", (String) null, 2, (Object) null);
                UvR31Td uvR31Td = UvR31Td.eszJ2B0a;
                PhoenixFileDownloadProvider phoenixFileDownloadProviderDUI84 = dUI84();
                FileInputStream fileInputStreamOZ7qYn2 = uvR31Td.oZ7qYn(phoenixFileDownloadProviderDUI84 != null ? phoenixFileDownloadProviderDUI84.getFilePath(context, false, strSubstringAfterLast$default2) : null);
                if (fileInputStreamOZ7qYn2 == null) {
                    rJCQt16(context, strGOqrBax);
                    localFilePath = new PhoenixLoaderDataSource.Uri(strGOqrBax);
                } else {
                    if (!StringsKt.isBlank(strSubstringAfterLast$default2)) {
                        strGOqrBax = strSubstringAfterLast$default2;
                    }
                    localFilePath = new PhoenixLoaderDataSource.LocalFilePath(strGOqrBax, fileInputStreamOZ7qYn2);
                }
            }
            oyaOvpOs(new PhoenixLoaderUIConfig(iGbFHS2, false, zTV9jQB5, numValueOf, fSVizei, strM7KrVcu, fRrOpSI, localFilePath, 2, null));
        }
    }

    public final boolean mTWLV() {
        if (uYRSwDm()) {
            return false;
        }
        if (this.njNibPNp.gA0EO()) {
            return this.njNibPNp.u4hrVG5i();
        }
        return true;
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void mVdmkF(boolean z10) {
        Ji.MY3jR.InterfaceC0095MY3jR.C0096MY3jR.aXYSYCVY(this, z10);
    }

    public final void n84TFkA9() {
        Timer timer = this.gmzPK;
        if (timer != null) {
            timer.cancel();
        }
        this.gmzPK = null;
    }

    public final int oZ7qYn(int i10) {
        if (i10 == 0 || i10 == 1) {
            return i10;
        }
        return 1;
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onDestroy(RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onDestroy(owner);
        n84TFkA9();
    }

    public final boolean osx7Pl0E() {
        return (!this.njNibPNp.gA0EO() && Intrinsics.areEqual(this.njNibPNp.cn2fu(), "dots")) || PhoenixConfigUtils.eszJ2B0a.uYRSwDm(this.njNibPNp.fk0tr());
    }

    public final void oyaOvpOs(PhoenixLoaderUIConfig loaderUIConfig) {
        Intrinsics.checkNotNullParameter(loaderUIConfig, "loaderUIConfig");
        loaderUIConfig.setAlpha(oZ7qYn(loaderUIConfig.getAlpha()));
        uTIfLNK0(new net.one97.paytm.phoenix.ui.AAnYcst.C1840AAnYcst(loaderUIConfig));
    }

    public final void q1ORKN() {
        if (uYRSwDm()) {
            n84TFkA9();
            bsO5Vo();
        }
    }

    public final ZKBAd qLLw0g() {
        return this.zYD7SXW6;
    }

    @Override // Ji.MY3jR.InterfaceC0095MY3jR
    public void rGuJugJ(boolean z10) {
        Ji.MY3jR.InterfaceC0095MY3jR.C0096MY3jR.zDWsfFRp(this, z10);
    }

    public final void rJCQt16(Context context, String str) {
        try {
            Result.Companion companion = Result.INSTANCE;
            String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(str, "/", (String) null, 2, (Object) null);
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixLoadingUseCase", "startLoaderDownload: fileName: " + strSubstringAfterLast$default);
            Result.m429constructorimpl(Lx1jI.zDWsfFRp(this.vo5p9AUA, Q5YIo.aXYSYCVY(), null, new MY3jR(context, strSubstringAfterLast$default, str, null), 2, null));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final int rjljd6i() {
        int iOFBLnx7 = this.njNibPNp.oFBLnx7();
        if (iOFBLnx7 <= 100) {
            return 100;
        }
        return iOFBLnx7;
    }

    public final void rtsRj(long j10) {
        try {
            if (this.gmzPK == null) {
                this.gmzPK = new Timer();
            }
            Timer timer = this.gmzPK;
            if (timer != null) {
                timer.schedule(new AAnYcst(), j10);
            }
        } catch (Throwable th2) {
            YcaGN.eszJ2B0a.aXYSYCVY("PhoenixLoadingUseCase", "startLoaderTimer: Exception occurred: " + th2.getMessage());
            bsO5Vo();
        }
    }

    public final void uTIfLNK0(net.one97.paytm.phoenix.ui.AAnYcst loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        Si.MY3jR.eImdmIyv(loadingState, this.zYD7SXW6);
    }

    public final boolean uYRSwDm() {
        if (this.njNibPNp.baBvqf()) {
            return Xi.LNd998w.eszJ2B0a.eLbhX59K("whitelisted_aids_hide_native_loader", this.njNibPNp.fk0tr());
        }
        return false;
    }

    public final boolean yxejkub() {
        return (uYRSwDm() || !osx7Pl0E() || this.njNibPNp.htsFy() || this.njNibPNp.pwNLHN6()) ? false : true;
    }

    public final long zPJpxWz() {
        Long lSupclA = this.njNibPNp.supclA();
        return lSupclA != null ? lSupclA.longValue() : PhoenixConfigUtils.eszJ2B0a.zPJpxWz();
    }
}
