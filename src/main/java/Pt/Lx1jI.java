package Pt;

import Jt.Bv3FS;
import java.net.URI;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class Lx1jI implements Nt.MY3jR {
    @Override // Nt.MY3jR
    public Set aXYSYCVY() {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList("wss")));
    }

    @Override // Nt.MY3jR
    public Bv3FS eLbhX59K(URI uri, It.HicDZW hicDZW, String str) throws Rt.AAnYcst {
        Mt.MY3jR mY3jR;
        String[] strArrIvfTYNl;
        String host = uri.getHost();
        int port = uri.getPort();
        if (port == -1) {
            port = 443;
        }
        int i10 = port;
        SocketFactory socketFactoryUTIfLNK0 = hicDZW.uTIfLNK0();
        if (socketFactoryUTIfLNK0 == null) {
            Mt.MY3jR mY3jR2 = new Mt.MY3jR();
            Properties propertiesQLLw0g = hicDZW.qLLw0g();
            if (propertiesQLLw0g != null) {
                mY3jR2.oyaOvpOs(propertiesQLLw0g, null);
            }
            mY3jR = mY3jR2;
            socketFactoryUTIfLNK0 = mY3jR2.eLbhX59K(null);
        } else {
            if (!(socketFactoryUTIfLNK0 instanceof SSLSocketFactory)) {
                throw Rt.MY3jR.eszJ2B0a(32105);
            }
            mY3jR = null;
        }
        JQAVH jqavh = new JQAVH((SSLSocketFactory) socketFactoryUTIfLNK0, uri.toString(), host, i10, str);
        jqavh.oZ7qYn(hicDZW.aXYSYCVY());
        jqavh.dUI84(hicDZW.zPJpxWz());
        jqavh.osx7Pl0E(hicDZW.n84TFkA9());
        jqavh.qLLw0g(hicDZW.eLbhX59K());
        if (mY3jR != null && (strArrIvfTYNl = mY3jR.ivfTYNl(null)) != null) {
            jqavh.ivfTYNl(strArrIvfTYNl);
        }
        return jqavh;
    }

    @Override // Nt.MY3jR
    public void eszJ2B0a(URI uri) {
    }
}
