package net.one97.paytm.nativesdk.common.view.proceedButton;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonEvent;", "", "<init>", "()V", "HideProceedProgress", "StartProceedProgress", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonEvent$HideProceedProgress;", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonEvent$StartProceedProgress;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ProceedButtonEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonEvent$HideProceedProgress;", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonEvent;", "<init>", "()V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class HideProceedProgress extends ProceedButtonEvent {
        public static final int $stable = 0;
        public static final HideProceedProgress INSTANCE = new HideProceedProgress();

        private HideProceedProgress() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonEvent$StartProceedProgress;", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonEvent;", "<init>", "()V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class StartProceedProgress extends ProceedButtonEvent {
        public static final int $stable = 0;
        public static final StartProceedProgress INSTANCE = new StartProceedProgress();

        private StartProceedProgress() {
            super(null);
        }
    }

    public /* synthetic */ ProceedButtonEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ProceedButtonEvent() {
    }
}
