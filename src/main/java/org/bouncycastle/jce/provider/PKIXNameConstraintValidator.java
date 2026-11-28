package org.bouncycastle.jce.provider;

import p211gr.AliKj1I;
import p637ur.RFQ3AA8;
import p696wr.H8UuVVi;
import p696wr.RNKsLmd;
import p696wr.RkdvoZ;
import p696wr.ZKBAd;

/* JADX INFO: loaded from: classes5.dex */
public class PKIXNameConstraintValidator {
    RNKsLmd validator = new RNKsLmd();

    public void addExcludedSubtree(RkdvoZ rkdvoZ) {
        this.validator.eszJ2B0a(rkdvoZ);
    }

    public void checkExcluded(H8UuVVi h8UuVVi) throws PKIXNameConstraintValidatorException {
        try {
            this.validator.eLbhX59K(h8UuVVi);
        } catch (ZKBAd e10) {
            throw new PKIXNameConstraintValidatorException(e10.getMessage(), e10);
        }
    }

    public void checkExcludedDN(AliKj1I aliKj1I) throws PKIXNameConstraintValidatorException {
        try {
            this.validator.ivfTYNl(RFQ3AA8.ivfTYNl(aliKj1I));
        } catch (ZKBAd e10) {
            throw new PKIXNameConstraintValidatorException(e10.getMessage(), e10);
        }
    }

    public void checkPermitted(H8UuVVi h8UuVVi) throws PKIXNameConstraintValidatorException {
        try {
            this.validator.qLLw0g(h8UuVVi);
        } catch (ZKBAd e10) {
            throw new PKIXNameConstraintValidatorException(e10.getMessage(), e10);
        }
    }

    public void checkPermittedDN(AliKj1I aliKj1I) throws PKIXNameConstraintValidatorException {
        try {
            this.validator.uTIfLNK0(RFQ3AA8.ivfTYNl(aliKj1I));
        } catch (ZKBAd e10) {
            throw new PKIXNameConstraintValidatorException(e10.getMessage(), e10);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof PKIXNameConstraintValidator) {
            return this.validator.equals(((PKIXNameConstraintValidator) obj).validator);
        }
        return false;
    }

    public int hashCode() {
        return this.validator.hashCode();
    }

    public void intersectEmptyPermittedSubtree(int i10) {
        this.validator.gA0EO(i10);
    }

    public void intersectPermittedSubtree(RkdvoZ rkdvoZ) {
        this.validator.d3penA(rkdvoZ);
    }

    public String toString() {
        return this.validator.toString();
    }

    public void intersectPermittedSubtree(RkdvoZ[] rkdvoZArr) {
        this.validator.f4bPf(rkdvoZArr);
    }
}
