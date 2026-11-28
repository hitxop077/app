package net.one97.paytm.nativesdk.common.theme;

import easypay.manager.PaytmAssist;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\r\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\b\u0010\u0012\u001a\u00020\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/nativesdk/common/theme/AssistDarkModeSync;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "SETTER_NAME", "setter", "Ljava/lang/reflect/Method;", "getSetter", "()Ljava/lang/reflect/Method;", "setter$delegate", "Lkotlin/Lazy;", "lookupSetter", "apply", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "", "applyFromPaytmSdk", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AssistDarkModeSync {
    private static final String SETTER_NAME = "setIsDarkModeEnabled";
    private static final String TAG = "AssistDarkModeSync";
    public static final AssistDarkModeSync INSTANCE = new AssistDarkModeSync();

    /* JADX INFO: renamed from: setter$delegate, reason: from kotlin metadata */
    private static final Lazy setter = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.nativesdk.common.theme.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AssistDarkModeSync.setter_delegate$lambda$0();
        }
    });
    public static final int $stable = 8;

    private AssistDarkModeSync() {
    }

    @JvmStatic
    public static final void apply(boolean enabled) {
        try {
            Method setter2 = INSTANCE.getSetter();
            if (setter2 != null) {
                setter2.invoke(null, Boolean.valueOf(enabled));
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    @JvmStatic
    public static final void applyFromPaytmSdk() {
        apply(PaytmSDK.isIsDarkModeEnabled());
    }

    private final Method getSetter() {
        return (Method) setter.getValue();
    }

    private final Method lookupSetter() {
        try {
            return PaytmAssist.class.getMethod(SETTER_NAME, Boolean.TYPE);
        } catch (NoSuchMethodException unused) {
            LogUtility.d(TAG, "setIsDarkModeEnabled not present on this Assist AAR");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method setter_delegate$lambda$0() {
        return INSTANCE.lookupSetter();
    }
}
