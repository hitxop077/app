package androidx.compose.foundation.text;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ROakya {
    public MY3jR aXYSYCVY;
    public MY3jR eLbhX59K;
    public final int eszJ2B0a;
    public Long ivfTYNl;
    public boolean osx7Pl0E;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public androidx.compose.ui.text.input.CWlPQz9u aXYSYCVY;
        public MY3jR eszJ2B0a;

        public MY3jR(MY3jR mY3jR, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = cWlPQz9u;
        }

        public final androidx.compose.ui.text.input.CWlPQz9u aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final void eLbhX59K(MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        public final MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public final void zDWsfFRp(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u) {
            this.aXYSYCVY = cWlPQz9u;
        }
    }

    public ROakya(int i10) {
        this.eszJ2B0a = i10;
    }

    public static /* synthetic */ void osx7Pl0E(ROakya rOakya, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = BcXKTU.eszJ2B0a();
        }
        rOakya.ivfTYNl(cWlPQz9u, j10);
    }

    public final void aXYSYCVY(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u) {
        androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uAXYSYCVY;
        this.osx7Pl0E = false;
        MY3jR mY3jR = this.aXYSYCVY;
        if (Intrinsics.areEqual(cWlPQz9u, mY3jR != null ? mY3jR.aXYSYCVY() : null)) {
            return;
        }
        String strOZ7qYn = cWlPQz9u.oZ7qYn();
        MY3jR mY3jR2 = this.aXYSYCVY;
        if (Intrinsics.areEqual(strOZ7qYn, (mY3jR2 == null || (cWlPQz9uAXYSYCVY = mY3jR2.aXYSYCVY()) == null) ? null : cWlPQz9uAXYSYCVY.oZ7qYn())) {
            MY3jR mY3jR3 = this.aXYSYCVY;
            if (mY3jR3 == null) {
                return;
            }
            mY3jR3.zDWsfFRp(cWlPQz9u);
            return;
        }
        this.aXYSYCVY = new MY3jR(this.aXYSYCVY, cWlPQz9u);
        this.eLbhX59K = null;
        int length = this.zDWsfFRp + cWlPQz9u.oZ7qYn().length();
        this.zDWsfFRp = length;
        if (length > this.eszJ2B0a) {
            zDWsfFRp();
        }
    }

    public final androidx.compose.ui.text.input.CWlPQz9u dUI84() {
        MY3jR mY3jREszJ2B0a;
        MY3jR mY3jR = this.aXYSYCVY;
        if (mY3jR == null || (mY3jREszJ2B0a = mY3jR.eszJ2B0a()) == null) {
            return null;
        }
        this.aXYSYCVY = mY3jREszJ2B0a;
        this.zDWsfFRp -= mY3jR.aXYSYCVY().oZ7qYn().length();
        this.eLbhX59K = new MY3jR(this.eLbhX59K, mY3jR.aXYSYCVY());
        return mY3jREszJ2B0a.aXYSYCVY();
    }

    public final androidx.compose.ui.text.input.CWlPQz9u eLbhX59K() {
        MY3jR mY3jR = this.eLbhX59K;
        if (mY3jR == null) {
            return null;
        }
        this.eLbhX59K = mY3jR.eszJ2B0a();
        this.aXYSYCVY = new MY3jR(this.aXYSYCVY, mY3jR.aXYSYCVY());
        this.zDWsfFRp += mY3jR.aXYSYCVY().oZ7qYn().length();
        return mY3jR.aXYSYCVY();
    }

    public final void eszJ2B0a() {
        this.osx7Pl0E = true;
    }

    public final void ivfTYNl(androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, long j10) {
        if (!this.osx7Pl0E) {
            Long l10 = this.ivfTYNl;
            if (j10 <= (l10 != null ? l10.longValue() : 0L) + ((long) CPitRVD.eszJ2B0a())) {
                return;
            }
        }
        this.ivfTYNl = Long.valueOf(j10);
        aXYSYCVY(cWlPQz9u);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    public final void zDWsfFRp() {
        MY3jR mY3jREszJ2B0a;
        MY3jR mY3jREszJ2B0a2 = this.aXYSYCVY;
        if ((mY3jREszJ2B0a2 != null ? mY3jREszJ2B0a2.eszJ2B0a() : null) == null) {
            return;
        }
        while (true) {
            if (mY3jREszJ2B0a2 == null) {
                mY3jREszJ2B0a = null;
            } else {
                MY3jR mY3jREszJ2B0a3 = mY3jREszJ2B0a2.eszJ2B0a();
                if (mY3jREszJ2B0a3 != null) {
                    mY3jREszJ2B0a = mY3jREszJ2B0a3.eszJ2B0a();
                } else {
                    mY3jREszJ2B0a = null;
                }
            }
            if (mY3jREszJ2B0a == null) {
                break;
            } else {
                mY3jREszJ2B0a2 = mY3jREszJ2B0a2.eszJ2B0a();
            }
        }
        if (mY3jREszJ2B0a2 == null) {
            return;
        }
        mY3jREszJ2B0a2.eLbhX59K(null);
    }

    public /* synthetic */ ROakya(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 100000 : i10);
    }
}
