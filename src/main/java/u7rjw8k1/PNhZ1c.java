package u7rjw8k1;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PNhZ1c {
    public boolean aXYSYCVY;
    public boolean dUI84;
    public boolean eLbhX59K;
    public String ivfTYNl;
    public KClass oZ7qYn;
    public boolean osx7Pl0E;
    public Object rjljd6i;
    public final FtRxP0tp.MY3jR eszJ2B0a = new FtRxP0tp.MY3jR();
    public int zDWsfFRp = -1;

    public final FtRxP0tp aXYSYCVY() {
        FtRxP0tp.MY3jR mY3jR = this.eszJ2B0a;
        mY3jR.zDWsfFRp(this.aXYSYCVY);
        mY3jR.q1ORKN(this.eLbhX59K);
        String str = this.ivfTYNl;
        if (str != null) {
            mY3jR.rjljd6i(str, this.osx7Pl0E, this.dUI84);
        } else {
            KClass kClass = this.oZ7qYn;
            if (kClass != null) {
                Intrinsics.checkNotNull(kClass);
                mY3jR.zPJpxWz(kClass, this.osx7Pl0E, this.dUI84);
            } else {
                Object obj = this.rjljd6i;
                if (obj != null) {
                    Intrinsics.checkNotNull(obj);
                    mY3jR.oZ7qYn(obj, this.osx7Pl0E, this.dUI84);
                } else {
                    mY3jR.dUI84(this.zDWsfFRp, this.osx7Pl0E, this.dUI84);
                }
            }
        }
        return mY3jR.eszJ2B0a();
    }

    public final void dUI84(boolean z10) {
        this.eLbhX59K = z10;
    }

    public final void eLbhX59K(int i10, Function1 popUpToBuilder) {
        Intrinsics.checkNotNullParameter(popUpToBuilder, "popUpToBuilder");
        ivfTYNl(i10);
        osx7Pl0E(null);
        CpUzy cpUzy = new CpUzy();
        popUpToBuilder.invoke(cpUzy);
        this.osx7Pl0E = cpUzy.eszJ2B0a();
        this.dUI84 = cpUzy.aXYSYCVY();
    }

    public final void eszJ2B0a(Function1 animBuilder) {
        Intrinsics.checkNotNullParameter(animBuilder, "animBuilder");
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        animBuilder.invoke(rfq3aa8);
        this.eszJ2B0a.aXYSYCVY(rfq3aa8.eszJ2B0a()).eLbhX59K(rfq3aa8.aXYSYCVY()).ivfTYNl(rfq3aa8.eLbhX59K()).osx7Pl0E(rfq3aa8.zDWsfFRp());
    }

    public final void ivfTYNl(int i10) {
        this.zDWsfFRp = i10;
        this.osx7Pl0E = false;
    }

    public final void osx7Pl0E(String str) {
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                throw new IllegalArgumentException("Cannot pop up to an empty route");
            }
            this.ivfTYNl = str;
            this.osx7Pl0E = false;
        }
    }

    public final void zDWsfFRp(boolean z10) {
        this.aXYSYCVY = z10;
    }
}
