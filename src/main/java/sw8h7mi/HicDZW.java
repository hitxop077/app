package sw8h7mi;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final W7Cnq5 aXYSYCVY;
    public final s5pabs.AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Unit eLbhX59K(JQAVH jqavh) {
            jqavh.getLifecycle().eszJ2B0a(new AAnYcst(jqavh));
            return Unit.INSTANCE;
        }

        public final HicDZW aXYSYCVY(final JQAVH owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return new HicDZW(new s5pabs.AAnYcst(owner, new Function0() { // from class: sw8h7mi.GU39Hcg
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HicDZW.MY3jR.eLbhX59K(owner);
                }
            }), null);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ HicDZW(s5pabs.AAnYcst aAnYcst, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst);
    }

    public static final HicDZW eszJ2B0a(JQAVH jqavh) {
        return eLbhX59K.aXYSYCVY(jqavh);
    }

    public final W7Cnq5 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final void eLbhX59K() {
        this.eszJ2B0a.osx7Pl0E();
    }

    public final void ivfTYNl(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        this.eszJ2B0a.rjljd6i(outBundle);
    }

    public final void zDWsfFRp(Bundle bundle) {
        this.eszJ2B0a.oZ7qYn(bundle);
    }

    public HicDZW(s5pabs.AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = new W7Cnq5(aAnYcst);
    }
}
