package com.paytmbank.upgradeKyc.helper;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\n¨\u0006\u000e"}, d2 = {"Lcom/paytmbank/upgradeKyc/helper/UpgradeKycGTMHelper;", "", "<init>", "()V", "getString", "", "key", "getInt", "", "getBoolean", "", "defValue", "getTapjackingCheckEnable", "Companion", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpgradeKycGTMHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static UpgradeKycGTMHelper mInstance;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u0004\u0018\u00010\u0005R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/paytmbank/upgradeKyc/helper/UpgradeKycGTMHelper$Companion;", "", "<init>", "()V", "mInstance", "Lcom/paytmbank/upgradeKyc/helper/UpgradeKycGTMHelper;", "getMInstance", "()Lcom/paytmbank/upgradeKyc/helper/UpgradeKycGTMHelper;", "setMInstance", "(Lcom/paytmbank/upgradeKyc/helper/UpgradeKycGTMHelper;)V", "getInstance", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UpgradeKycGTMHelper getInstance() {
            if (getMInstance() == null) {
                setMInstance(new UpgradeKycGTMHelper());
            }
            return getMInstance();
        }

        public final UpgradeKycGTMHelper getMInstance() {
            return UpgradeKycGTMHelper.mInstance;
        }

        public final void setMInstance(UpgradeKycGTMHelper upgradeKycGTMHelper) {
            UpgradeKycGTMHelper.mInstance = upgradeKycGTMHelper;
        }

        private Companion() {
        }
    }

    public final boolean getBoolean(String key, boolean defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        UpgradeKycListener upgradeKycListenerForHome = UpgradeKycHelper.INSTANCE.getUpgradeKycListenerForHome();
        return upgradeKycListenerForHome != null ? upgradeKycListenerForHome.getBooleanFromGTM(key, defValue) : defValue;
    }

    public final int getInt(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        UpgradeKycListener upgradeKycListenerForHome = UpgradeKycHelper.INSTANCE.getUpgradeKycListenerForHome();
        if (upgradeKycListenerForHome != null) {
            return upgradeKycListenerForHome.getIntFromGTM(key);
        }
        return -1;
    }

    public final String getString(String key) {
        String stringFromGTM;
        Intrinsics.checkNotNullParameter(key, "key");
        UpgradeKycListener upgradeKycListenerForHome = UpgradeKycHelper.INSTANCE.getUpgradeKycListenerForHome();
        return (upgradeKycListenerForHome == null || (stringFromGTM = upgradeKycListenerForHome.getStringFromGTM(key)) == null) ? "" : stringFromGTM;
    }

    public final boolean getTapjackingCheckEnable() {
        UpgradeKycListener upgradeKycListenerForHome = UpgradeKycHelper.INSTANCE.getUpgradeKycListenerForHome();
        if (upgradeKycListenerForHome != null) {
            return upgradeKycListenerForHome.getBooleanFromGTM(GTMConstants.KEY_IS_KYC_TAPJACKING_CHECK_ENABLE, false);
        }
        return true;
    }
}
