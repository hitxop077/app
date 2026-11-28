package M8;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class DVb0tc implements Function1 {
    public static final DVb0tc njNibPNp = new DVb0tc();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context ctx = (Context) obj;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        LottieAnimationView lottieAnimationView = new LottieAnimationView(ctx);
        BankMTPpsUtils.INSTANCE.startWalletLoader(lottieAnimationView);
        return lottieAnimationView;
    }
}
