package Vq;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR extends RFQ3AA8 {
    public static final C0214MY3jR eLbhX59K = new C0214MY3jR(null);
    public final N1vNRFSd aXYSYCVY;

    /* JADX INFO: renamed from: Vq.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0214MY3jR {
        public /* synthetic */ C0214MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0214MY3jR() {
        }
    }

    public MY3jR(N1vNRFSd trustRootIndex) {
        Intrinsics.checkNotNullParameter(trustRootIndex, "trustRootIndex");
        this.aXYSYCVY = trustRootIndex;
    }

    public final boolean aXYSYCVY(X509Certificate x509Certificate, X509Certificate x509Certificate2, int i10) {
        if (!Intrinsics.areEqual(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN()) || x509Certificate2.getBasicConstraints() < i10) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof MY3jR) && Intrinsics.areEqual(((MY3jR) obj).aXYSYCVY, this.aXYSYCVY);
    }

    @Override // Vq.RFQ3AA8
    public List eszJ2B0a(List chain, String hostname) throws SSLPeerUnverifiedException {
        X509Certificate x509Certificate;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(chain);
        ArrayList arrayList = new ArrayList();
        Object objRemoveFirst = arrayDeque.removeFirst();
        Intrinsics.checkNotNullExpressionValue(objRemoveFirst, "removeFirst(...)");
        arrayList.add(objRemoveFirst);
        boolean z10 = false;
        for (int i10 = 0; i10 < 9; i10++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate2 = (X509Certificate) obj;
            X509Certificate x509CertificateEszJ2B0a = this.aXYSYCVY.eszJ2B0a(x509Certificate2);
            if (x509CertificateEszJ2B0a != null) {
                if (arrayList.size() > 1 || !Intrinsics.areEqual(x509Certificate2, x509CertificateEszJ2B0a)) {
                    arrayList.add(x509CertificateEszJ2B0a);
                }
                if (aXYSYCVY(x509CertificateEszJ2B0a, x509CertificateEszJ2B0a, arrayList.size() - 2)) {
                    return arrayList;
                }
                z10 = true;
            } else {
                Iterator it2 = arrayDeque.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                do {
                    if (!it2.hasNext()) {
                        if (!z10) {
                            throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate2);
                        }
                        return arrayList;
                    }
                    Object next = it2.next();
                    Intrinsics.checkNotNull(next, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    x509Certificate = (X509Certificate) next;
                } while (!aXYSYCVY(x509Certificate2, x509Certificate, arrayList.size() - 1));
                it2.remove();
                arrayList.add(x509Certificate);
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }

    public int hashCode() {
        return this.aXYSYCVY.hashCode();
    }
}
