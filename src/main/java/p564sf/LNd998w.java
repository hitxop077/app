package p564sf;

import Fe.AAnYcst;
import android.content.Context;
import com.google.gson.JsonElement;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.base.helper.MTSDKInteractor;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.upi.QChIE25g;
import p557s7.XbU7b;
import p742yf.NumpadGradientAnimationConfig;
import p742yf.RFQ3AA8;
import p742yf.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public NumpadGradientAnimationConfig aXYSYCVY;
    public final Cf.MY3jR eLbhX59K;
    public W7Cnq5 eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public LNd998w(Context context) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        this.eLbhX59K = new p564sf.MY3jR(context);
        JsonElement jsonElementUTIfLNK0 = XbU7b.eszJ2B0a.uTIfLNK0("calc_gradient_config");
        if (jsonElementUTIfLNK0 == null || (string = jsonElementUTIfLNK0.toString()) == null) {
            return;
        }
        aXYSYCVY(string);
    }

    public final void aXYSYCVY(String configJson) {
        Intrinsics.checkNotNullParameter(configJson, "configJson");
        this.aXYSYCVY = RFQ3AA8.eszJ2B0a.eLbhX59K(configJson);
        this.eszJ2B0a = new W7Cnq5(p742yf.XbU7b.eszJ2B0a.eszJ2B0a(this.eLbhX59K));
    }

    public final Pair eszJ2B0a(String str) {
        try {
            W7Cnq5 w7Cnq5 = this.eszJ2B0a;
            NumpadGradientAnimationConfig numpadGradientAnimationConfig = this.aXYSYCVY;
            if (w7Cnq5 != null && numpadGradientAnimationConfig != null) {
                return w7Cnq5.aXYSYCVY(str, numpadGradientAnimationConfig);
            }
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K = SvaBAkIt.aXYSYCVY.eLbhX59K();
            Context applicationContext = QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8ELbhX59K, applicationContext, "UseCase not initialized or config not set for NumpadGradientAnimationUseCaseKMM", MTSDKInteractor.eszJ2B0a.fIz14cTt(), "MT_EAS", null, 16, null);
            return new Pair(Boolean.FALSE, 0);
        } catch (Exception e10) {
            AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
            Pair pair = TuplesKt.to("flow", "MT_EAS");
            MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
            aAnYcst.eLbhX59K("NumpadGradientAnimationUseCaseKMM", "numpad_gradient_animation_invoke_failed", e10, pair, TuplesKt.to("screen", mTSDKInteractor.fIz14cTt()), TuplesKt.to("exceptionClass", e10.getClass().getSimpleName()));
            try {
                Result.Companion companion = Result.INSTANCE;
                net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K2 = SvaBAkIt.aXYSYCVY.eLbhX59K();
                Context applicationContext2 = QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                String message = e10.getMessage();
                if (message == null) {
                    message = "no-message";
                }
                net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8ELbhX59K2, applicationContext2, "Exception in NumpadGradientAnimationUseCaseKMM.invoke: " + message, mTSDKInteractor.fIz14cTt(), "MT_EAS", null, 16, null);
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return new Pair(Boolean.FALSE, 0);
        }
    }
}
