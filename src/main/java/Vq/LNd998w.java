package Vq;

import Hq.XbU7b;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p090cr.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w implements HostnameVerifier {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final String aXYSYCVY(String str) {
        if (!zDWsfFRp(str)) {
            return str;
        }
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = str.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final boolean dUI84(String str, X509Certificate x509Certificate) {
        String strAXYSYCVY = aXYSYCVY(str);
        List listELbhX59K = eLbhX59K(x509Certificate, 2);
        if ((listELbhX59K instanceof Collection) && listELbhX59K.isEmpty()) {
            return false;
        }
        Iterator it2 = listELbhX59K.iterator();
        while (it2.hasNext()) {
            if (eszJ2B0a.osx7Pl0E(strAXYSYCVY, (String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public final List eLbhX59K(X509Certificate x509Certificate, int i10) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && Intrinsics.areEqual(list.get(0), Integer.valueOf(i10)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return CollectionsKt.emptyList();
        }
    }

    public final List eszJ2B0a(X509Certificate certificate) {
        Intrinsics.checkNotNullParameter(certificate, "certificate");
        return CollectionsKt.plus((Collection) eLbhX59K(certificate, 7), (Iterable) eLbhX59K(certificate, 2));
    }

    public final boolean ivfTYNl(String host, X509Certificate certificate) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(certificate, "certificate");
        return XbU7b.eszJ2B0a(host) ? oZ7qYn(host, certificate) : dUI84(host, certificate);
    }

    public final boolean oZ7qYn(String str, X509Certificate x509Certificate) {
        String strQLLw0g = XbU7b.qLLw0g(str);
        List listELbhX59K = eLbhX59K(x509Certificate, 7);
        if ((listELbhX59K instanceof Collection) && listELbhX59K.isEmpty()) {
            return false;
        }
        Iterator it2 = listELbhX59K.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(strQLLw0g, XbU7b.qLLw0g((String) it2.next()))) {
                return true;
            }
        }
        return false;
    }

    public final boolean osx7Pl0E(String str, String str2) {
        if (str != null && str.length() != 0 && !StringsKt.startsWith$default(str, ".", false, 2, (Object) null) && !StringsKt.endsWith$default(str, "..", false, 2, (Object) null) && str2 != null && str2.length() != 0 && !StringsKt.startsWith$default(str2, ".", false, 2, (Object) null) && !StringsKt.endsWith$default(str2, "..", false, 2, (Object) null)) {
            if (!StringsKt.endsWith$default(str, ".", false, 2, (Object) null)) {
                str = str + '.';
            }
            String str3 = str;
            if (!StringsKt.endsWith$default(str2, ".", false, 2, (Object) null)) {
                str2 = str2 + '.';
            }
            String strAXYSYCVY = aXYSYCVY(str2);
            if (!StringsKt.contains$default((CharSequence) strAXYSYCVY, (CharSequence) ku.XbU7b.ANY_MARKER, false, 2, (Object) null)) {
                return Intrinsics.areEqual(str3, strAXYSYCVY);
            }
            if (!StringsKt.startsWith$default(strAXYSYCVY, "*.", false, 2, (Object) null) || StringsKt.indexOf$default((CharSequence) strAXYSYCVY, '*', 1, false, 4, (Object) null) != -1 || str3.length() < strAXYSYCVY.length() || Intrinsics.areEqual("*.", strAXYSYCVY)) {
                return false;
            }
            String strSubstring = strAXYSYCVY.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (!StringsKt.endsWith$default(str3, strSubstring, false, 2, (Object) null)) {
                return false;
            }
            int length = str3.length() - strSubstring.length();
            return length <= 0 || StringsKt.lastIndexOf$default((CharSequence) str3, '.', length + (-1), false, 4, (Object) null) == -1;
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String host, SSLSession session) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(session, "session");
        if (!zDWsfFRp(host)) {
            return false;
        }
        try {
            Certificate certificate = session.getPeerCertificates()[0];
            Intrinsics.checkNotNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            return ivfTYNl(host, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }

    public final boolean zDWsfFRp(String str) {
        return str.length() == ((int) ZTkvew3.aXYSYCVY(str, 0, 0, 3, null));
    }
}
