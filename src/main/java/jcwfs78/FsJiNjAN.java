package jcwfs78;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class FsJiNjAN implements AL02fFI {
    public final DrXCNOo9 eszJ2B0a;

    public FsJiNjAN(DrXCNOo9 drXCNOo9) {
        this.eszJ2B0a = drXCNOo9;
    }

    @Override // jcwfs78.AL02fFI
    public final void aXYSYCVY() throws Throwable {
        this.eszJ2B0a.uTIfLNK0();
    }

    @Override // jcwfs78.AL02fFI
    public final void eszJ2B0a() {
        Iterator it2 = this.eszJ2B0a.fdmP9GD.values().iterator();
        while (it2.hasNext()) {
            ((com.google.android.gms.common.api.MY3jR.XbU7b) it2.next()).aXYSYCVY();
        }
        this.eszJ2B0a.xnFvJEz.mTWLV = Collections.EMPTY_SET;
    }

    @Override // jcwfs78.AL02fFI
    public final boolean ivfTYNl() {
        return true;
    }

    @Override // jcwfs78.AL02fFI
    public final com.google.android.gms.common.api.internal.MY3jR osx7Pl0E(com.google.android.gms.common.api.internal.MY3jR mY3jR) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    @Override // jcwfs78.AL02fFI
    public final com.google.android.gms.common.api.internal.MY3jR zDWsfFRp(com.google.android.gms.common.api.internal.MY3jR mY3jR) {
        this.eszJ2B0a.xnFvJEz.oZ7qYn.add(mY3jR);
        return mY3jR;
    }

    @Override // jcwfs78.AL02fFI
    public final void dUI84(Bundle bundle) {
    }

    @Override // jcwfs78.AL02fFI
    public final void eLbhX59K(int i10) {
    }

    @Override // jcwfs78.AL02fFI
    public final void oZ7qYn(ConnectionResult connectionResult, com.google.android.gms.common.api.MY3jR mY3jR, boolean z10) {
    }
}
