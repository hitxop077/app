package net.one97.paytm.nativesdk;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/paytm/nativesdk/ConvenienceFeeOrController;", "Lnet/one97/paytm/nativesdk/ConvenienceFeeController;", "<init>", "()V", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConvenienceFeeOrController extends ConvenienceFeeController {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static ConvenienceFeeOrController INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/ConvenienceFeeOrController$Companion;", "", "<init>", "()V", "INSTANCE", "Lnet/one97/paytm/nativesdk/ConvenienceFeeOrController;", "getInstance", "destroyInstance", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void destroyInstance() {
            ConvenienceFeeOrController.INSTANCE = null;
        }

        @JvmStatic
        public final ConvenienceFeeOrController getInstance() {
            if (ConvenienceFeeOrController.INSTANCE == null) {
                ConvenienceFeeOrController.INSTANCE = new ConvenienceFeeOrController();
            }
            ConvenienceFeeOrController convenienceFeeOrController = ConvenienceFeeOrController.INSTANCE;
            Intrinsics.checkNotNull(convenienceFeeOrController);
            return convenienceFeeOrController;
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final void destroyInstance() {
        INSTANCE.destroyInstance();
    }

    @JvmStatic
    public static final ConvenienceFeeOrController getInstance() {
        return INSTANCE.getInstance();
    }
}
