package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import androidx.work.H8UuVVi;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg extends ConnectivityManager.NetworkCallback {
    public static boolean ivfTYNl;
    public static NetworkCapabilities zDWsfFRp;
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();
    public static final Object aXYSYCVY = new Object();
    public static final Map eLbhX59K = new LinkedHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ ConnectivityManager $connManager;
        final /* synthetic */ Function1<AAnYcst, Unit> $onConstraintState;
        final /* synthetic */ GU39Hcg this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function1<? super AAnYcst, Unit> function1, ConnectivityManager connectivityManager, GU39Hcg gU39Hcg) {
            super(0);
            this.$onConstraintState = function1;
            this.$connManager = connectivityManager;
            this.this$0 = gU39Hcg;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m307invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m307invoke() {
            Object obj = GU39Hcg.aXYSYCVY;
            Function1<AAnYcst, Unit> function1 = this.$onConstraintState;
            ConnectivityManager connectivityManager = this.$connManager;
            GU39Hcg gU39Hcg = this.this$0;
            synchronized (obj) {
                try {
                    GU39Hcg.eLbhX59K.remove(function1);
                    if (GU39Hcg.eLbhX59K.isEmpty()) {
                        H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "NetworkRequestConstraintController unregister shared callback");
                        connectivityManager.unregisterNetworkCallback(gU39Hcg);
                        GU39Hcg gU39Hcg2 = GU39Hcg.eszJ2B0a;
                        gU39Hcg2.ivfTYNl(null);
                        gU39Hcg2.osx7Pl0E(false);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final Function0 eLbhX59K(ConnectivityManager connManager, NetworkRequest networkRequest, Function1 onConstraintState) {
        Intrinsics.checkNotNullParameter(connManager, "connManager");
        Intrinsics.checkNotNullParameter(networkRequest, "networkRequest");
        Intrinsics.checkNotNullParameter(onConstraintState, "onConstraintState");
        synchronized (aXYSYCVY) {
            try {
                Map map = eLbhX59K;
                boolean zIsEmpty = map.isEmpty();
                map.put(onConstraintState, networkRequest);
                if (zIsEmpty) {
                    H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "NetworkRequestConstraintController register shared callback");
                    connManager.registerDefaultNetworkCallback(this);
                }
                H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "NetworkRequestConstraintController send initial capabilities");
                onConstraintState.invoke(networkRequest.canBeSatisfiedBy(eszJ2B0a.zDWsfFRp(connManager)) ? AAnYcst.MY3jR.eszJ2B0a : new AAnYcst.C0733AAnYcst(7));
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return new MY3jR(onConstraintState, connManager, this);
    }

    public final void ivfTYNl(NetworkCapabilities networkCapabilities) {
        zDWsfFRp = networkCapabilities;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
        H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        synchronized (aXYSYCVY) {
            try {
                zDWsfFRp = networkCapabilities;
                for (Map.Entry entry : eLbhX59K.entrySet()) {
                    ((Function1) entry.getKey()).invoke(((NetworkRequest) entry.getValue()).canBeSatisfiedBy(networkCapabilities) ? AAnYcst.MY3jR.eszJ2B0a : new AAnYcst.C0733AAnYcst(7));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "NetworkRequestConstraintController onLost callback");
        synchronized (aXYSYCVY) {
            try {
                zDWsfFRp = null;
                Iterator it2 = eLbhX59K.keySet().iterator();
                while (it2.hasNext()) {
                    ((Function1) it2.next()).invoke(new AAnYcst.C0733AAnYcst(7));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void osx7Pl0E(boolean z10) {
        ivfTYNl = z10;
    }

    public final NetworkCapabilities zDWsfFRp(ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        if (ivfTYNl) {
            return zDWsfFRp;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        zDWsfFRp = networkCapabilities;
        ivfTYNl = true;
        return networkCapabilities;
    }
}
