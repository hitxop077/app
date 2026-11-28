package Pt;

import Jt.Bv3FS;
import java.net.URI;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class GU39Hcg implements Nt.MY3jR {
    @Override // Nt.MY3jR
    public Set aXYSYCVY() {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList("ws")));
    }

    @Override // Nt.MY3jR
    public Bv3FS eLbhX59K(URI uri, It.HicDZW hicDZW, String str) throws Rt.AAnYcst {
        String host = uri.getHost();
        int port = uri.getPort();
        if (port == -1) {
            port = 80;
        }
        int i10 = port;
        SocketFactory socketFactoryUTIfLNK0 = hicDZW.uTIfLNK0();
        if (socketFactoryUTIfLNK0 == null) {
            socketFactoryUTIfLNK0 = SocketFactory.getDefault();
        } else if (socketFactoryUTIfLNK0 instanceof SSLSocketFactory) {
            throw Rt.MY3jR.eszJ2B0a(32105);
        }
        W7Cnq5 w7Cnq5 = new W7Cnq5(socketFactoryUTIfLNK0, uri.toString(), host, i10, str);
        w7Cnq5.zDWsfFRp(hicDZW.aXYSYCVY());
        w7Cnq5.dUI84(hicDZW.eLbhX59K());
        return w7Cnq5;
    }

    @Override // Nt.MY3jR
    public void eszJ2B0a(URI uri) {
    }
}
