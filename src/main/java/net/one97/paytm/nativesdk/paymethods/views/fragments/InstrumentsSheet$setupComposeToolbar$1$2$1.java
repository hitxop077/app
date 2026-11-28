package net.one97.paytm.nativesdk.paymethods.views.fragments;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.paymethods.model.ToolbarEvent;
import net.one97.paytm.nativesdk.paymethods.viewmodel.PaymentHeaderSummaryViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class InstrumentsSheet$setupComposeToolbar$1$2$1 extends FunctionReferenceImpl implements Function1<ToolbarEvent, Unit> {
    public InstrumentsSheet$setupComposeToolbar$1$2$1(Object obj) {
        super(1, obj, PaymentHeaderSummaryViewModel.class, "handleEvent", "handleEvent(Lnet/one97/paytm/nativesdk/paymethods/model/ToolbarEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ToolbarEvent toolbarEvent) {
        invoke2(toolbarEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ToolbarEvent p10) {
        Intrinsics.checkNotNullParameter(p10, "p0");
        ((PaymentHeaderSummaryViewModel) this.receiver).handleEvent(p10);
    }
}
