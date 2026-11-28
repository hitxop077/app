package com.paytmbank.walletnew.utilitycommon;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/AddMoneyListenerProvider;", "", "<init>", "()V", "iAddMoneyListener", "Lcom/paytmbank/walletnew/utilitycommon/IAddMoneyListener;", "Companion", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMoneyListenerProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static AddMoneyListenerProvider mInstance;
    private IAddMoneyListener iAddMoneyListener;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\u0005H\u0007J\b\u0010\u000b\u001a\u00020\tH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/AddMoneyListenerProvider$Companion;", "", "<init>", "()V", "mInstance", "Lcom/paytmbank/walletnew/utilitycommon/AddMoneyListenerProvider;", "init", "", "iAddMoneyListener", "Lcom/paytmbank/walletnew/utilitycommon/IAddMoneyListener;", "getAddMoneyListenerProviderInstance", "getAddMoneyListener", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final IAddMoneyListener getAddMoneyListener() {
            if (getAddMoneyListenerProviderInstance().iAddMoneyListener == null) {
                c.eszJ2B0a.oyaOvpOs();
            }
            IAddMoneyListener iAddMoneyListener = getAddMoneyListenerProviderInstance().iAddMoneyListener;
            if (iAddMoneyListener != null) {
                return iAddMoneyListener;
            }
            Intrinsics.throwUninitializedPropertyAccessException("iAddMoneyListener");
            return null;
        }

        @JvmStatic
        public final AddMoneyListenerProvider getAddMoneyListenerProviderInstance() {
            if (AddMoneyListenerProvider.mInstance == null) {
                synchronized (AddMoneyListenerProvider.class) {
                    try {
                        if (AddMoneyListenerProvider.mInstance == null) {
                            c.eszJ2B0a.oyaOvpOs();
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            AddMoneyListenerProvider addMoneyListenerProvider = AddMoneyListenerProvider.mInstance;
            if (addMoneyListenerProvider != null) {
                return addMoneyListenerProvider;
            }
            throw new RuntimeException("getInstance() called before init()");
        }

        @JvmStatic
        public final void init(IAddMoneyListener iAddMoneyListener) {
            Intrinsics.checkNotNullParameter(iAddMoneyListener, "iAddMoneyListener");
            if (AddMoneyListenerProvider.mInstance == null) {
                AddMoneyListenerProvider.mInstance = new AddMoneyListenerProvider();
                AddMoneyListenerProvider addMoneyListenerProvider = AddMoneyListenerProvider.mInstance;
                if (addMoneyListenerProvider != null) {
                    addMoneyListenerProvider.iAddMoneyListener = iAddMoneyListener;
                }
            }
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final IAddMoneyListener getAddMoneyListener() {
        return INSTANCE.getAddMoneyListener();
    }

    @JvmStatic
    public static final AddMoneyListenerProvider getAddMoneyListenerProviderInstance() {
        return INSTANCE.getAddMoneyListenerProviderInstance();
    }

    @JvmStatic
    public static final void init(IAddMoneyListener iAddMoneyListener) {
        INSTANCE.init(iAddMoneyListener);
    }
}
