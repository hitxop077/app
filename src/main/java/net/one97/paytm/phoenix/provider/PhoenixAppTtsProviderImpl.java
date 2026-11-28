package net.one97.paytm.phoenix.provider;

import kotlin.Metadata;
import net.one97.paytm.app.CJRJarvisApplication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixAppTtsProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixTtsProvider;", "<init>", "()V", "Lnet/one97/paytm/phoenix/service/MY3jR;", "getTtsService", "()Lnet/one97/paytm/phoenix/service/MY3jR;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixAppTtsProviderImpl implements PhoenixTtsProvider {
    public static final int $stable = 0;

    @Override // net.one97.paytm.phoenix.provider.PhoenixTtsProvider
    public net.one97.paytm.phoenix.service.MY3jR getTtsService() {
        net.one97.paytm.phoenix.service.MY3jR mY3jR = net.one97.paytm.phoenix.service.MY3jR.eszJ2B0a;
        mY3jR.osx7Pl0E(CJRJarvisApplication.INSTANCE.aXYSYCVY());
        return mY3jR;
    }
}
