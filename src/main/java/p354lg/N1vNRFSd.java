package p354lg;

import android.content.Context;
import com.paytm.eventflux.sdk.Lx1jI;
import com.paytm.eventflux.sdk.MY3jR;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd implements Lx1jI {
    public static final N1vNRFSd njNibPNp = new N1vNRFSd();

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean dUI84(Function1 function1, MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.eLbhX59K() == EventType.APP_IN_BACKGROUND) {
            function1.invoke(Boolean.TRUE);
            return true;
        }
        function1.invoke(Boolean.FALSE);
        return true;
    }

    public static /* synthetic */ IDClkQ0 ivfTYNl(N1vNRFSd n1vNRFSd, Context context, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        return n1vNRFSd.eLbhX59K(context, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean osx7Pl0E(MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public final IDClkQ0 eLbhX59K(Context context, String fragmentType, final Function1 onAppBackgroundStateChanged) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
        Intrinsics.checkNotNullParameter(onAppBackgroundStateChanged, "onAppBackgroundStateChanged");
        return com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.rJCQt16(this, CollectionsKt.mutableListOf(EventType.APP_IN_FOREGROUND, EventType.APP_IN_BACKGROUND), new Function1() { // from class: lg.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(N1vNRFSd.osx7Pl0E((MY3jR) obj));
            }
        }, new Function1() { // from class: lg.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(N1vNRFSd.dUI84(onAppBackgroundStateChanged, (MY3jR) obj));
            }
        });
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return CJRCommonNetworkCall.VerticalId.AUTH.toString();
    }

    public final IDClkQ0 zDWsfFRp(Context context, Function1 onAppBackgroundStateChanged) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onAppBackgroundStateChanged, "onAppBackgroundStateChanged");
        return ivfTYNl(this, context, null, onAppBackgroundStateChanged, 2, null);
    }
}
