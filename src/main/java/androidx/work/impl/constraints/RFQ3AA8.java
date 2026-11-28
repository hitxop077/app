package androidx.work.impl.constraints;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import androidx.work.H8UuVVi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends ConnectivityManager.NetworkCallback {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final Function1 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: androidx.work.impl.constraints.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0737MY3jR extends Lambda implements Function0 {
            final /* synthetic */ Ref.BooleanRef $callbackRegistered;
            final /* synthetic */ ConnectivityManager $connManager;
            final /* synthetic */ RFQ3AA8 $networkCallback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0737MY3jR(Ref.BooleanRef booleanRef, ConnectivityManager connectivityManager, RFQ3AA8 rfq3aa8) {
                super(0);
                this.$callbackRegistered = booleanRef;
                this.$connManager = connectivityManager;
                this.$networkCallback = rfq3aa8;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m309invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m309invoke() {
                if (this.$callbackRegistered.element) {
                    H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "NetworkRequestConstraintController unregister callback");
                    this.$connManager.unregisterNetworkCallback(this.$networkCallback);
                }
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Function0 eszJ2B0a(ConnectivityManager connManager, NetworkRequest networkRequest, Function1 onConstraintState) {
            Intrinsics.checkNotNullParameter(connManager, "connManager");
            Intrinsics.checkNotNullParameter(networkRequest, "networkRequest");
            Intrinsics.checkNotNullParameter(onConstraintState, "onConstraintState");
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(onConstraintState, null);
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            try {
                H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "NetworkRequestConstraintController register callback");
                connManager.registerNetworkCallback(networkRequest, rfq3aa8);
                booleanRef.element = true;
            } catch (RuntimeException e10) {
                String name = e10.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "ex.javaClass.name");
                if (!StringsKt.endsWith$default(name, "TooManyRequestsException", false, 2, (Object) null)) {
                    throw e10;
                }
                H8UuVVi.ivfTYNl().aXYSYCVY(JQAVH.eszJ2B0a, "NetworkRequestConstraintController couldn't register callback", e10);
                onConstraintState.invoke(new AAnYcst.C0733AAnYcst(7));
            }
            return new C0737MY3jR(booleanRef, connManager, rfq3aa8);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ RFQ3AA8(Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
        H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        this.eszJ2B0a.invoke(AAnYcst.MY3jR.eszJ2B0a);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        H8UuVVi.ivfTYNl().eszJ2B0a(JQAVH.eszJ2B0a, "NetworkRequestConstraintController onLost callback");
        this.eszJ2B0a.invoke(new AAnYcst.C0733AAnYcst(7));
    }

    public RFQ3AA8(Function1 function1) {
        this.eszJ2B0a = function1;
    }
}
