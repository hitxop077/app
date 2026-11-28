package com.paytmbank.walletnew.utilitycommon;

import com.paytmbank.walletnew.Wgo6ZTRg;
import com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/P2bListenerProvider;", "", "<init>", "()V", "iP2bListenerProvider", "Lcom/paytmbank/walletnew/p2b/listener/IP2bInteractionListener;", "Companion", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class P2bListenerProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static P2bListenerProvider mInstance;
    private IP2bInteractionListener iP2bListenerProvider;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u0005H\u0007J\n\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\f\u001a\u00020\tH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/P2bListenerProvider$Companion;", "", "<init>", "()V", "mInstance", "Lcom/paytmbank/walletnew/utilitycommon/P2bListenerProvider;", "init", "", "IP2bInteractionListener", "Lcom/paytmbank/walletnew/p2b/listener/IP2bInteractionListener;", "getInstance", "recoverInstance", "getP2bInteractionListener", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final IP2bInteractionListener recoverInstance() {
            try {
                Object objNewInstance = Class.forName(Wgo6ZTRg.eszJ2B0a.qLLw0g()).newInstance();
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener");
                return (IP2bInteractionListener) objNewInstance;
            } catch (ClassNotFoundException e10) {
                e10.printStackTrace();
                return null;
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
                return null;
            } catch (InstantiationException e12) {
                e12.printStackTrace();
                return null;
            }
        }

        @JvmStatic
        public final P2bListenerProvider getInstance() {
            IP2bInteractionListener iP2bInteractionListenerRecoverInstance;
            if (P2bListenerProvider.mInstance == null && (iP2bInteractionListenerRecoverInstance = recoverInstance()) != null) {
                P2bListenerProvider.mInstance = new P2bListenerProvider();
                P2bListenerProvider p2bListenerProvider = P2bListenerProvider.mInstance;
                Intrinsics.checkNotNull(p2bListenerProvider);
                p2bListenerProvider.iP2bListenerProvider = iP2bInteractionListenerRecoverInstance;
            }
            P2bListenerProvider p2bListenerProvider2 = P2bListenerProvider.mInstance;
            if (p2bListenerProvider2 != null) {
                return p2bListenerProvider2;
            }
            throw new RuntimeException("getInstance() called before P2bListenerProvider's init()");
        }

        @JvmStatic
        public final IP2bInteractionListener getP2bInteractionListener() {
            IP2bInteractionListener iP2bInteractionListener = getInstance().iP2bListenerProvider;
            if (iP2bInteractionListener != null) {
                return iP2bInteractionListener;
            }
            Intrinsics.throwUninitializedPropertyAccessException("iP2bListenerProvider");
            return null;
        }

        public final void init(IP2bInteractionListener IP2bInteractionListener) {
            Intrinsics.checkNotNullParameter(IP2bInteractionListener, "IP2bInteractionListener");
            if (P2bListenerProvider.mInstance == null) {
                P2bListenerProvider.mInstance = new P2bListenerProvider();
                P2bListenerProvider p2bListenerProvider = P2bListenerProvider.mInstance;
                Intrinsics.checkNotNull(p2bListenerProvider);
                p2bListenerProvider.iP2bListenerProvider = IP2bInteractionListener;
            }
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final P2bListenerProvider getInstance() {
        return INSTANCE.getInstance();
    }

    @JvmStatic
    public static final IP2bInteractionListener getP2bInteractionListener() {
        return INSTANCE.getP2bInteractionListener();
    }
}
