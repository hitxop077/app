package p457os;

import java.security.Provider;
import java.security.Security;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends N1vNRFSd {
    public static volatile Provider aXYSYCVY;

    public MY3jR() {
        super(rjljd6i());
    }

    public static synchronized Provider rjljd6i() {
        Provider provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
        if (provider instanceof BouncyCastleProvider) {
            return provider;
        }
        if (aXYSYCVY != null) {
            return aXYSYCVY;
        }
        aXYSYCVY = new BouncyCastleProvider();
        return aXYSYCVY;
    }
}
