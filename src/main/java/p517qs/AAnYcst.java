package p517qs;

import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends CertPathValidatorException {
    private Throwable cause;

    public AAnYcst(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public AAnYcst(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }

    public AAnYcst(String str, Throwable th2, CertPath certPath, int i10) {
        super(str, th2, certPath, i10);
        this.cause = th2;
    }
}
