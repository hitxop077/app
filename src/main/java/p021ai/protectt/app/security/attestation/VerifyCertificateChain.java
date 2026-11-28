package p021ai.protectt.app.security.attestation;

import java.security.GeneralSecurityException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.X509Certificate;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VerifyCertificateChain {
    public static void verifyCertificateChain(X509Certificate[] x509CertificateArr) throws GeneralSecurityException {
        if (x509CertificateArr == null || x509CertificateArr.length == 0) {
            throw new CertificateException("Certificate chain is empty or null");
        }
        X509Certificate x509Certificate = x509CertificateArr[x509CertificateArr.length - 1];
        int length = x509CertificateArr.length - 1;
        while (length >= 0) {
            X509Certificate x509Certificate2 = x509CertificateArr[length];
            try {
                x509Certificate2.checkValidity();
            } catch (CertificateExpiredException e10) {
                AttestationHelper.INSTANCE.setCertificateException(e10.toString());
                LogUtil logUtil = LogUtil.INSTANCE;
                e10.toString();
                logUtil.getClass();
            }
            x509Certificate2.verify(x509Certificate.getPublicKey());
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            String str = N5ObrQe.toknQ2 + "|" + x509Certificate2.getIssuerDN();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            N5ObrQe.toknQ2 = str;
            String str2 = N5ObrQe.qfRG + "|" + x509Certificate2.getSubjectDN();
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            N5ObrQe.qfRG = str2;
            length--;
            x509Certificate = x509Certificate2;
        }
    }
}
