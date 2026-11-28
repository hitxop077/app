package net.one97.paytm.pluginupi.eventflux;

import android.os.Handler;
import android.os.Looper;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Lx1jI implements com.paytm.eventflux.sdk.Lx1jI {
    public MY3jR gmzPK;
    public IDClkQ0 njNibPNp;
    public final List vo5p9AUA;
    public final String zYD7SXW6;
    public static final AAnYcst xINpNt2d = new AAnYcst(null);
    public static final int fdmP9GD = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Lx1jI aXYSYCVY(MY3jR callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            return new Lx1jI(callback);
        }

        public final Lx1jI eszJ2B0a() {
            return new Lx1jI();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(com.paytm.eventflux.sdk.GU39Hcg gU39Hcg);
    }

    public Lx1jI() {
        this.vo5p9AUA = CollectionsKt.listOf(EventType.H5_UPI_PLUGIN_SDK_LITE_ONBOARDED);
        this.zYD7SXW6 = "UpiPlugin";
    }

    public static final void dUI84(Lx1jI lx1jI, com.paytm.eventflux.sdk.MY3jR mY3jR, MY3jR mY3jR2) {
        O0DWnU.eszJ2B0a(lx1jI.zYD7SXW6, "event data -> type:" + mY3jR.eLbhX59K() + ", data:" + mY3jR.eszJ2B0a());
        mY3jR2.eszJ2B0a(mY3jR.eszJ2B0a());
    }

    public static final boolean osx7Pl0E(final Lx1jI lx1jI, final MY3jR mY3jR, final com.paytm.eventflux.sdk.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        O0DWnU.eszJ2B0a(lx1jI.zYD7SXW6, "Upi plugin event received");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.pluginupi.eventflux.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                Lx1jI.dUI84(this.njNibPNp, event, mY3jR);
            }
        });
        return true;
    }

    public final void eLbhX59K() {
        O0DWnU.eszJ2B0a(this.zYD7SXW6, "cancelCurrentJob()");
        IDClkQ0 iDClkQ0 = this.njNibPNp;
        if (iDClkQ0 == null || iDClkQ0 == null || iDClkQ0.isCancelled()) {
            O0DWnU.eszJ2B0a(this.zYD7SXW6, "job is null or already cancelled -> " + this.njNibPNp);
            return;
        }
        O0DWnU.eszJ2B0a(this.zYD7SXW6, "cancel job -> " + this.njNibPNp);
        IDClkQ0 iDClkQ1 = this.njNibPNp;
        if (iDClkQ1 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
        }
        this.njNibPNp = null;
    }

    @Override // com.paytm.eventflux.sdk.Lx1jI
    public String getSubscriberName() {
        return CJRCommonNetworkCall.VerticalId.NATIVE_SDK.toString();
    }

    public final void ivfTYNl(final MY3jR mY3jR) {
        O0DWnU.eszJ2B0a(this.zYD7SXW6, "subscribe(callback)");
        IDClkQ0 iDClkQ0 = this.njNibPNp;
        if (iDClkQ0 != null && (iDClkQ0 == null || !iDClkQ0.isCancelled())) {
            O0DWnU.eszJ2B0a(this.zYD7SXW6, "already subscribed with " + this.njNibPNp);
            return;
        }
        O0DWnU.eszJ2B0a(this.zYD7SXW6, "subscribed with " + this.njNibPNp);
        this.njNibPNp = com.paytm.eventflux.sdk.N1vNRFSd.rtsRj(com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a, this, this.vo5p9AUA, null, new Function1() { // from class: net.one97.paytm.pluginupi.eventflux.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Lx1jI.osx7Pl0E(this.njNibPNp, mY3jR, (com.paytm.eventflux.sdk.MY3jR) obj));
            }
        }, 4, null);
    }

    public final void zDWsfFRp() {
        MY3jR mY3jR = this.gmzPK;
        if (mY3jR == null) {
            O0DWnU.eszJ2B0a("UPI_MAPPER", "Listener not registered!!");
            return;
        }
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            mY3jR = null;
        }
        ivfTYNl(mY3jR);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Lx1jI(MY3jR callback) {
        this();
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.gmzPK = callback;
    }
}
