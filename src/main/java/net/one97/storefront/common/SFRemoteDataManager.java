package net.one97.storefront.common;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGTMConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0004\u0010\u0006R\u001b\u0010\t\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lnet/one97/storefront/common/SFRemoteDataManager;", "", "<init>", "()V", "isImFormatEnabled", "", "()Z", "isImFormatEnabled$delegate", "Lkotlin/Lazy;", "isAkamaiParamsEnabled", "isAkamaiParamsEnabled$delegate", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFRemoteDataManager {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: isImFormatEnabled$delegate, reason: from kotlin metadata */
    private final Lazy isImFormatEnabled = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.common.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(SFRemoteDataManager.isImFormatEnabled_delegate$lambda$0());
        }
    });

    /* JADX INFO: renamed from: isAkamaiParamsEnabled$delegate, reason: from kotlin metadata */
    private final Lazy isAkamaiParamsEnabled = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.common.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(SFRemoteDataManager.isAkamaiParamsEnabled_delegate$lambda$1());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isAkamaiParamsEnabled_delegate$lambda$1() {
        return SFArtifact.getInstance().getCommunicationListener().getGTMBoolean(SFGTMConstants.ENABLE_IM_QR, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isImFormatEnabled_delegate$lambda$0() {
        return SFArtifact.getInstance().getCommunicationListener().getGTMBoolean(SFConstants.IMAGE_IMFORMAT_ENABLED, false);
    }

    public final boolean isAkamaiParamsEnabled() {
        return ((Boolean) this.isAkamaiParamsEnabled.getValue()).booleanValue();
    }

    public final boolean isImFormatEnabled() {
        return ((Boolean) this.isImFormatEnabled.getValue()).booleanValue();
    }
}
