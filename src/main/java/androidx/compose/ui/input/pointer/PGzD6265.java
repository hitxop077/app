package androidx.compose.ui.input.pointer;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PGzD6265 {
    public final androidx.collection.Jg4Z0Io9 eszJ2B0a = new androidx.collection.Jg4Z0Io9(0, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final long aXYSYCVY;
        public final boolean eLbhX59K;
        public final long eszJ2B0a;
        public final int zDWsfFRp;

        public /* synthetic */ MY3jR(long j10, long j11, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, j11, z10, i10);
        }

        public final long aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final long eLbhX59K() {
            return this.eszJ2B0a;
        }

        public final boolean eszJ2B0a() {
            return this.eLbhX59K;
        }

        public MY3jR(long j10, long j11, boolean z10, int i10) {
            this.eszJ2B0a = j10;
            this.aXYSYCVY = j11;
            this.eLbhX59K = z10;
            this.zDWsfFRp = i10;
        }
    }

    public final W7Cnq5 aXYSYCVY(AliKj1I aliKj1I, QLaNltKD qLaNltKD) {
        long jELbhX59K;
        boolean zEszJ2B0a;
        long jYxejkub;
        androidx.collection.Jg4Z0Io9 jg4Z0Io9 = new androidx.collection.Jg4Z0Io9(aliKj1I.aXYSYCVY().size());
        List listAXYSYCVY = aliKj1I.aXYSYCVY();
        int size = listAXYSYCVY.size();
        for (int i10 = 0; i10 < size; i10++) {
            ItX6BnZf itX6BnZf = (ItX6BnZf) listAXYSYCVY.get(i10);
            MY3jR mY3jR = (MY3jR) this.eszJ2B0a.zDWsfFRp(itX6BnZf.zDWsfFRp());
            if (mY3jR == null) {
                zEszJ2B0a = false;
                jELbhX59K = itX6BnZf.qLLw0g();
                jYxejkub = itX6BnZf.osx7Pl0E();
            } else {
                jELbhX59K = mY3jR.eLbhX59K();
                zEszJ2B0a = mY3jR.eszJ2B0a();
                jYxejkub = qLaNltKD.yxejkub(mY3jR.aXYSYCVY());
            }
            jg4Z0Io9.rjljd6i(itX6BnZf.zDWsfFRp(), new IMpOqqn(itX6BnZf.zDWsfFRp(), itX6BnZf.qLLw0g(), itX6BnZf.osx7Pl0E(), itX6BnZf.aXYSYCVY(), itX6BnZf.oZ7qYn(), jELbhX59K, jYxejkub, zEszJ2B0a, false, itX6BnZf.zPJpxWz(), itX6BnZf.eLbhX59K(), itX6BnZf.rjljd6i(), itX6BnZf.ivfTYNl(), null));
            if (itX6BnZf.aXYSYCVY()) {
                this.eszJ2B0a.rjljd6i(itX6BnZf.zDWsfFRp(), new MY3jR(itX6BnZf.qLLw0g(), itX6BnZf.dUI84(), itX6BnZf.aXYSYCVY(), itX6BnZf.zPJpxWz(), null));
            } else {
                this.eszJ2B0a.uTIfLNK0(itX6BnZf.zDWsfFRp());
            }
        }
        return new W7Cnq5(jg4Z0Io9, aliKj1I);
    }

    public final void eszJ2B0a() {
        this.eszJ2B0a.eszJ2B0a();
    }
}
