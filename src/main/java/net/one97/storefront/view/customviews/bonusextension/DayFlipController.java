package net.one97.storefront.view.customviews.bonusextension;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003R+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R/\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\b¨\u0006\u0019"}, d2 = {"Lnet/one97/storefront/view/customviews/bonusextension/DayFlipController;", "", "<init>", "()V", "", "newDayDigits", "", "trigger", "(Ljava/lang/String;)V", "markFlipped", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "Lnet/one97/storefront/view/customviews/bonusextension/DayFlipPhase;", "<set-?>", "phase$delegate", "Landroidx/compose/runtime/FjjWA4N;", "getPhase", "()Lnet/one97/storefront/view/customviews/bonusextension/DayFlipPhase;", "setPhase", "(Lnet/one97/storefront/view/customviews/bonusextension/DayFlipPhase;)V", "phase", "overrideDayDigits$delegate", "getOverrideDayDigits", "()Ljava/lang/String;", "setOverrideDayDigits", "overrideDayDigits", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DayFlipController {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: phase$delegate, reason: from kotlin metadata */
    private final FjjWA4N phase = AWBQ0Hz.ivfTYNl(DayFlipPhase.Idle, null, 2, null);

    /* JADX INFO: renamed from: overrideDayDigits$delegate, reason: from kotlin metadata */
    private final FjjWA4N overrideDayDigits = AWBQ0Hz.ivfTYNl(null, null, 2, null);

    private final void setOverrideDayDigits(String str) {
        this.overrideDayDigits.setValue(str);
    }

    private final void setPhase(DayFlipPhase dayFlipPhase) {
        this.phase.setValue(dayFlipPhase);
    }

    public final String getOverrideDayDigits() {
        return (String) this.overrideDayDigits.getValue();
    }

    public final DayFlipPhase getPhase() {
        return (DayFlipPhase) this.phase.getValue();
    }

    public final void markFlipped() {
        setPhase(DayFlipPhase.Flipped);
    }

    public final void reset() {
        setPhase(DayFlipPhase.Idle);
        setOverrideDayDigits(null);
    }

    public final void trigger(String newDayDigits) {
        Intrinsics.checkNotNullParameter(newDayDigits, "newDayDigits");
        setOverrideDayDigits(newDayDigits);
        setPhase(DayFlipPhase.Flipping);
    }
}
