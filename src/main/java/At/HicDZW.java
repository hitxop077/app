package At;

import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import wt.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW extends X509CertSelector implements VI3TfJlk {
    @Override // java.security.cert.X509CertSelector, java.security.cert.CertSelector
    public Object clone() {
        return (HicDZW) super.clone();
    }

    @Override // wt.VI3TfJlk
    public boolean match(Object obj) {
        if (obj instanceof X509Certificate) {
            return super.match((Certificate) obj);
        }
        return false;
    }

    @Override // java.security.cert.X509CertSelector, java.security.cert.CertSelector
    public boolean match(Certificate certificate) {
        return match((Object) certificate);
    }
}
