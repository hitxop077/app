package androidx.compose.foundation.lazy.layout;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Qq2TyU2J {
    public final Function1 aXYSYCVY;
    public final Kuh1mAB7 eLbhX59K;
    public final ZQB7k eszJ2B0a;
    public FsJiNjAN zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void cancel();

        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements CWlPQz9u {
        public final List eszJ2B0a = new ArrayList();

        public MY3jR() {
        }

        public final List aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public void eLbhX59K(int i10, long j10) {
            FsJiNjAN fsJiNjANELbhX59K = Qq2TyU2J.this.eLbhX59K();
            if (fsJiNjANELbhX59K == null) {
                return;
            }
            this.eszJ2B0a.add(fsJiNjANELbhX59K.eLbhX59K(i10, j10, Qq2TyU2J.this.eLbhX59K));
        }

        @Override // androidx.compose.foundation.lazy.layout.CWlPQz9u
        public void eszJ2B0a(int i10) {
            eLbhX59K(i10, AfGFIA.eszJ2B0a);
        }
    }

    public Qq2TyU2J(ZQB7k zQB7k, Function1 function1) {
        this.eszJ2B0a = zQB7k;
        this.aXYSYCVY = function1;
        this.eLbhX59K = new Kuh1mAB7();
    }

    public final List aXYSYCVY() {
        Function1 function1 = this.aXYSYCVY;
        if (function1 == null) {
            return CollectionsKt.emptyList();
        }
        MY3jR mY3jR = new MY3jR();
        function1.invoke(mY3jR);
        return mY3jR.aXYSYCVY();
    }

    public final FsJiNjAN eLbhX59K() {
        return this.zDWsfFRp;
    }

    public final AAnYcst ivfTYNl(int i10, long j10) {
        AAnYcst aAnYcstZDWsfFRp;
        FsJiNjAN fsJiNjAN = this.zDWsfFRp;
        return (fsJiNjAN == null || (aAnYcstZDWsfFRp = fsJiNjAN.zDWsfFRp(i10, j10, this.eLbhX59K)) == null) ? RFQ3AA8.eszJ2B0a : aAnYcstZDWsfFRp;
    }

    public final void osx7Pl0E(FsJiNjAN fsJiNjAN) {
        this.zDWsfFRp = fsJiNjAN;
    }

    public final ZQB7k zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ Qq2TyU2J(ZQB7k zQB7k, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : zQB7k, (i10 & 2) != 0 ? null : function1);
    }
}
