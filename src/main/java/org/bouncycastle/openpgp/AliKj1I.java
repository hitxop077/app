package org.bouncycastle.openpgp;

import java.util.ArrayList;
import java.util.List;
import p754yr.I1KGSb0S;

/* JADX INFO: loaded from: classes5.dex */
public class AliKj1I {
    public List eszJ2B0a = new ArrayList();

    public void aXYSYCVY(boolean z10, String str) {
        if (str == null) {
            throw new IllegalArgumentException("attempt to set null SignerUserID");
        }
        this.eszJ2B0a.add(new Ar.Gyx10a(z10, str));
    }

    public ItX6BnZf eszJ2B0a() {
        List list = this.eszJ2B0a;
        return new ItX6BnZf((I1KGSb0S[]) list.toArray(new I1KGSb0S[list.size()]));
    }
}
