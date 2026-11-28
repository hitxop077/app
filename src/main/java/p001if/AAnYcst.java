package p001if;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String zDWsfFRp;

    public AAnYcst(String accountRefId, String virtualAddress, String verificationData, String bioAuthCred, String txnId) {
        Intrinsics.checkNotNullParameter(accountRefId, "accountRefId");
        Intrinsics.checkNotNullParameter(virtualAddress, "virtualAddress");
        Intrinsics.checkNotNullParameter(verificationData, "verificationData");
        Intrinsics.checkNotNullParameter(bioAuthCred, "bioAuthCred");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        this.eszJ2B0a = accountRefId;
        this.aXYSYCVY = virtualAddress;
        this.eLbhX59K = verificationData;
        this.zDWsfFRp = bioAuthCred;
        this.ivfTYNl = txnId;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final String eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "BioAuthServiceActionRequest(accountRefId=" + this.eszJ2B0a + ", virtualAddress=" + this.aXYSYCVY + ", verificationData=" + this.eLbhX59K + ", bioAuthCred=" + this.zDWsfFRp + ", txnId=" + this.ivfTYNl + ")";
    }

    public final String zDWsfFRp() {
        return this.eLbhX59K;
    }
}
