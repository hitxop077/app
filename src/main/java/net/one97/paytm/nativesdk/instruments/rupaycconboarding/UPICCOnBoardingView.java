package net.one97.paytm.nativesdk.instruments.rupaycconboarding;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.platform.ComposeView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/rupaycconboarding/UPICCOnBoardingView;", "Lnet/one97/paytm/nativesdk/instruments/PGBaseView;", "mContext", "Landroid/content/Context;", "instrument", "Lnet/one97/paytm/nativesdk/instruments/Instruments;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/instruments/Instruments;)V", "getMContext", "()Landroid/content/Context;", "getInstrument", "()Lnet/one97/paytm/nativesdk/instruments/Instruments;", "getUPICCOnBoardingView", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "onProceedButtonClicked", "", "proceedButtonInfo", "Lnet/one97/paytm/nativesdk/instruments/ProceedButtonInfo;", "closeView", "openAutoInstrument", "isDefaultSelection", "", "CustomUPICCOnBoardingView", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UPICCOnBoardingView extends PGBaseView {
    public static final int $stable = 8;
    private final Instruments instrument;
    private final Context mContext;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/rupaycconboarding/UPICCOnBoardingView$CustomUPICCOnBoardingView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "upiCCOnBoardingView", "Lnet/one97/paytm/nativesdk/instruments/rupaycconboarding/UPICCOnBoardingView;", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/instruments/rupaycconboarding/UPICCOnBoardingView;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CustomUPICCOnBoardingView extends FrameLayout {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomUPICCOnBoardingView(Context context, final UPICCOnBoardingView upiCCOnBoardingView) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(upiCCOnBoardingView, "upiCCOnBoardingView");
            ComposeView composeView = new ComposeView(context, null, 0, 6, null);
            composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1791325366, true, new Function2<SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.instruments.rupaycconboarding.UPICCOnBoardingView$CustomUPICCOnBoardingView$composeView$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(SFMiYa sFMiYa, Integer num) {
                    invoke(sFMiYa, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(SFMiYa sFMiYa, int i10) {
                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1791325366, i10, -1, "net.one97.paytm.nativesdk.instruments.rupaycconboarding.UPICCOnBoardingView.CustomUPICCOnBoardingView.<anonymous>.<anonymous> (UPICCOnBoardingView.kt:80)");
                    }
                    UPICCOnBoardingViewKt.UPICCOnBoardingView(upiCCOnBoardingView, sFMiYa, 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                }
            }));
            addView(composeView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UPICCOnBoardingView(Context mContext, Instruments instrument) {
        super(instrument, mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        this.mContext = mContext;
        this.instrument = instrument;
    }

    public final Instruments getInstrument() {
        return this.instrument;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final PaytmBaseView getUPICCOnBoardingView() {
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.view = new CustomUPICCOnBoardingView(context, this);
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        Intrinsics.checkNotNullParameter(proceedButtonInfo, "proceedButtonInfo");
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        UpiUtils.proceedWithUPIOnboarding(context, SDKConstants.UPI_CREDIT_CARD);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean isDefaultSelection) {
    }
}
