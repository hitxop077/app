package com.paytmbank.upgradeKyc.helper;

import com.paytmbank.upgradeKyc.AAnYcst;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/paytmbank/upgradeKyc/helper/UpgradeKycHelper;", "", "<init>", "()V", "upgradeKycListener", "Lcom/paytmbank/upgradeKyc/helper/UpgradeKycListener;", "getUpgradeKycListener", "()Lcom/paytmbank/upgradeKyc/helper/UpgradeKycListener;", "setUpgradeKycListener", "(Lcom/paytmbank/upgradeKyc/helper/UpgradeKycListener;)V", UpgradeKycHelper.TAG, "", "Companion", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpgradeKycHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "UpgradeKycHelper";
    private static UpgradeKycHelper mInstance;
    private UpgradeKycListener upgradeKycListener;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u000bJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bJ\b\u0010\u000f\u001a\u00020\tH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/paytmbank/upgradeKyc/helper/UpgradeKycHelper$Companion;", "", "<init>", "()V", "mInstance", "Lcom/paytmbank/upgradeKyc/helper/UpgradeKycHelper;", RkpDetection.RKP_TAG, "", "initialize", "", "upgradeKycListener", "Lcom/paytmbank/upgradeKyc/helper/UpgradeKycListener;", "getInstance", "getUpgradeKycListener", "getUpgradeKycListenerForHome", "initInstance", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void initInstance() {
            try {
                Class.forName(AAnYcst.eszJ2B0a.ivfTYNl()).getMethod("initialize", null).invoke(null, null);
            } catch (ClassNotFoundException e10) {
                e10.getMessage();
            } catch (IllegalAccessException e11) {
                e11.getMessage();
            } catch (NoSuchMethodException e12) {
                e12.getMessage();
            } catch (InvocationTargetException e13) {
                e13.getMessage();
            }
        }

        public final UpgradeKycHelper getInstance() {
            if (UpgradeKycHelper.mInstance == null) {
                synchronized (UpgradeKycHelper.class) {
                    UpgradeKycHelper.INSTANCE.initInstance();
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (UpgradeKycHelper.mInstance == null) {
                throw new RuntimeException("getInstance() called before UpgradeKycProvider's init()");
            }
            UpgradeKycHelper upgradeKycHelper = UpgradeKycHelper.mInstance;
            Intrinsics.checkNotNull(upgradeKycHelper);
            return upgradeKycHelper;
        }

        public final UpgradeKycListener getUpgradeKycListener() {
            UpgradeKycListener upgradeKycListener = getInstance().getUpgradeKycListener();
            Intrinsics.checkNotNull(upgradeKycListener);
            return upgradeKycListener;
        }

        public final UpgradeKycListener getUpgradeKycListenerForHome() {
            return getInstance().getUpgradeKycListener();
        }

        public final void initialize(UpgradeKycListener upgradeKycListener) {
            Intrinsics.checkNotNullParameter(upgradeKycListener, "upgradeKycListener");
            if (UpgradeKycHelper.mInstance == null) {
                try {
                    UpgradeKycHelper.mInstance = new UpgradeKycHelper();
                    UpgradeKycHelper upgradeKycHelper = UpgradeKycHelper.mInstance;
                    Intrinsics.checkNotNull(upgradeKycHelper);
                    upgradeKycHelper.setUpgradeKycListener(upgradeKycListener);
                    com.paytmbank.upgradeKyc.MY3jR.eszJ2B0a.rjljd6i(false);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }

        private Companion() {
        }
    }

    public final UpgradeKycListener getUpgradeKycListener() {
        return this.upgradeKycListener;
    }

    public final void setUpgradeKycListener(UpgradeKycListener upgradeKycListener) {
        this.upgradeKycListener = upgradeKycListener;
    }

    private final void UpgradeKycHelper() {
    }
}
