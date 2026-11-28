package net.one97.paytm.postpaymentsdk.helper;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.mandate.IMandatePostPaymentHost;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000bJ\n\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0007J\n\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0007R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/helper/PostPaymentAppCommunicator;", "", "<init>", "()V", "iPPSListener", "Lnet/one97/paytm/postpaymentsdk/helper/IPostPaymentListener;", "getIPPSListener", "()Lnet/one97/paytm/postpaymentsdk/helper/IPostPaymentListener;", "setIPPSListener", "(Lnet/one97/paytm/postpaymentsdk/helper/IPostPaymentListener;)V", "mandateHost", "Lnet/one97/paytm/postpaymentsdk/mandate/IMandatePostPaymentHost;", "init", "", "initMandateHost", "host", "getPpsListener", "getMandateHost", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PostPaymentAppCommunicator {
    private static IPostPaymentListener iPPSListener;
    private static IMandatePostPaymentHost mandateHost;
    public static final PostPaymentAppCommunicator INSTANCE = new PostPaymentAppCommunicator();
    public static final int $stable = 8;

    private PostPaymentAppCommunicator() {
    }

    @JvmStatic
    public static final IMandatePostPaymentHost getMandateHost() {
        return mandateHost;
    }

    @JvmStatic
    public static final IPostPaymentListener getPpsListener() {
        return iPPSListener;
    }

    public final IPostPaymentListener getIPPSListener() {
        return iPPSListener;
    }

    public final void init(IPostPaymentListener iPPSListener2) {
        Intrinsics.checkNotNullParameter(iPPSListener2, "iPPSListener");
        iPPSListener = iPPSListener2;
    }

    public final void initMandateHost(IMandatePostPaymentHost host) {
        Intrinsics.checkNotNullParameter(host, "host");
        mandateHost = host;
    }

    public final void setIPPSListener(IPostPaymentListener iPostPaymentListener) {
        iPPSListener = iPostPaymentListener;
    }
}
