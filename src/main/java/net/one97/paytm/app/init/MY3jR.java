package net.one97.paytm.app.init;

import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.pps.LksRT6;
import net.one97.paytm.pps.VI3TfJlk;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.MNBnd;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public final QLaNltKD aXYSYCVY;
    public final String eLbhX59K;
    public final CJRJarvisApplication eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements p496q6.N1vNRFSd {
        public AAnYcst() {
        }

        @Override // p496q6.N1vNRFSd
        public boolean eszJ2B0a() {
            return MY3jR.this.eszJ2B0a.shouldUploadEvents();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements p465p5.AAnYcst {
        public LNd998w() {
        }

        @Override // p465p5.AAnYcst
        public boolean eszJ2B0a() {
            return MY3jR.this.eszJ2B0a.shouldUploadEvents();
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.app.init.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1585MY3jR implements p496q6.MY3jR {
        public C1585MY3jR() {
        }

        @Override // p496q6.MY3jR
        public void onError(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            throwable.getMessage();
            if (MY3jR.this.eszJ2B0a.getCurrentLaunchStateIsBackground()) {
                return;
            }
            Ac.HicDZW.zDWsfFRp(throwable);
        }

        @Override // p496q6.MY3jR
        public void onErrorLog(String s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            if (MY3jR.this.eszJ2B0a.getCurrentLaunchStateIsBackground()) {
                return;
            }
            Ac.HicDZW.eLbhX59K(s10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.paicommon.HicDZW.bsO5Vo.ydGaB1bU(CPitRVD.eszJ2B0a.eszJ2B0a(MY3jR.this.eszJ2B0a).bsO5Vo(SFConstants.USER_STAGE, "stage_not_found", false));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(CJRJarvisApplication app2, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.eszJ2B0a = app2;
        this.aXYSYCVY = scope;
        this.eLbhX59K = "CJRJarvisApplication";
    }

    public final String aXYSYCVY() {
        return p480pl.MY3jR.mTWLV() ? "" : "e4e995f8583d49ef89e83f8f34b12a27";
    }

    public final void dUI84() {
        try {
            if (GTMLoader.pGHyP().e6rmnLZn()) {
                GTMLoader gTMLoaderPGHyP = GTMLoader.pGHyP();
                p6.RFQ3AA8.MY3jR mY3jROsx7Pl0E = new p6.RFQ3AA8.MY3jR().rjljd6i("androidapp").nyeBEo(zDWsfFRp()).aXYSYCVY("10.86.13").mK94T("108613").eImdmIyv(2).zPJpxWz(net.one97.paytm.notification.GU39Hcg.eszJ2B0a.eszJ2B0a()).qLLw0g(p497q7.Lx1jI.dhljW(CJRJarvisApplication.INSTANCE.aXYSYCVY())).gA0EO(gTMLoaderPGHyP.pYrsb()).ceTXybVl(Integer.valueOf(gTMLoaderPGHyP.p5ixf7A())).rJCQt16(Boolean.valueOf(gTMLoaderPGHyP.wbdsoq())).c1pvtY(Integer.valueOf(gTMLoaderPGHyP.gGesuy64())).sMxPLer(Integer.valueOf(gTMLoaderPGHyP.oG3PNj())).bsO5Vo(Integer.valueOf(gTMLoaderPGHyP.rE2D9ww())).eTQUrp(Integer.valueOf(gTMLoaderPGHyP.q621agW())).z3luKc(Integer.valueOf((int) TimeUnit.HOURS.toSeconds(1L))).ivfTYNl(gTMLoaderPGHyP.uYRSwDm()).dUI84(gTMLoaderPGHyP.rJCQt16()).uYRSwDm(Boolean.valueOf(gTMLoaderPGHyP.yxejkub())).yxejkub(Boolean.valueOf(gTMLoaderPGHyP.mTWLV())).rtsRj(Boolean.valueOf(gTMLoaderPGHyP.h50zL1N())).oyaOvpOs(Boolean.valueOf(gTMLoaderPGHyP.pwNLHN6())).osx7Pl0E(eLbhX59K());
                String strT6NhO2 = gTMLoaderPGHyP.t6NhO2();
                if (strT6NhO2 != null && !StringsKt.isBlank(strT6NhO2)) {
                    mY3jROsx7Pl0E.jdF33N(strT6NhO2);
                }
                p066c2.MY3jR.uTIfLNK0(mY3jROsx7Pl0E.oZ7qYn());
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final String eLbhX59K() {
        return p480pl.MY3jR.mTWLV() ? "" : "b27bafc6b7c2478cbc42b6bac9639c38";
    }

    public final void ivfTYNl() {
        try {
            if (!GTMLoader.pGHyP().e6rmnLZn()) {
                p066c2.MY3jR.aXYSYCVY();
                return;
            }
            p066c2.MY3jR.osx7Pl0E(this.eszJ2B0a, false, new C1585MY3jR(), new MNBnd(this.eszJ2B0a), new AAnYcst(), true, true);
            p066c2.MY3jR.uTIfLNK0(new p6.RFQ3AA8.MY3jR().rjljd6i("androidapp").aXYSYCVY("10.86.13").mK94T("108613").eImdmIyv(2).qLLw0g(p497q7.Lx1jI.dhljW(CJRJarvisApplication.INSTANCE.aXYSYCVY())).oZ7qYn());
            net.one97.paytm.notification.MY3jR.eLbhX59K(this.eszJ2B0a);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.aXYSYCVY, net.one97.paytm.utils.LNd998w.eszJ2B0a.eszJ2B0a(), null, new RFQ3AA8(null), 2, null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void oZ7qYn() {
        try {
            GTMLoader gTMLoaderPGHyP = GTMLoader.pGHyP();
            W4.XbU7b xbU7bELbhX59K = W4.XbU7b.eLbhX59K();
            p220h5.MY3jR.C1392MY3jR c1392MY3jR = new p220h5.MY3jR.C1392MY3jR();
            CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
            xbU7bELbhX59K.oZ7qYn(c1392MY3jR.c1pvtY(p497q7.LNd998w.gOqrBax(companion.aXYSYCVY())).eImdmIyv(p497q7.LNd998w.yxejkub(companion.aXYSYCVY())).bsO5Vo(p480pl.MY3jR.eLbhX59K()).rJCQt16("paytm").wtGiK9b(gTMLoaderPGHyP.bzHsCEa()).sMxPLer("androidapp").mK94T(gTMLoaderPGHyP.yiLiUsMh()).jdF33N(gTMLoaderPGHyP.hLnhOuCL()).n84TFkA9(gTMLoaderPGHyP.hOK23P5()).rtsRj(gTMLoaderPGHyP.gOqrBax()).oyaOvpOs(gTMLoaderPGHyP.rJCQt16()).mTWLV(gTMLoaderPGHyP.mK94T("enableHEBankUpload", true)).nyeBEo(p497q7.Lx1jI.iqeJCB()).yxejkub());
            p288jc.MY3jR.eszJ2B0a.aXYSYCVY();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void osx7Pl0E() {
        try {
            W4.XbU7b.zDWsfFRp(this.eszJ2B0a, true, new LNd998w(), p497q7.Lx1jI.iqeJCB());
            p288jc.MY3jR.eszJ2B0a.eszJ2B0a();
            VI3TfJlk.zDWsfFRp();
            LksRT6.aXYSYCVY();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final String zDWsfFRp() {
        return p480pl.MY3jR.mTWLV() ? "" : "632b6388699b11e8adc0fa7ae01bbebc";
    }
}
