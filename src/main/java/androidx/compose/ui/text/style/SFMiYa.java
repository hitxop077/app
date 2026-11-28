package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.BB13E1gA;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.O4dWSEah;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface SFMiYa {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements SFMiYa {
        public static final AAnYcst aXYSYCVY = new AAnYcst();

        @Override // androidx.compose.ui.text.style.SFMiYa
        public float eszJ2B0a() {
            return Float.NaN;
        }

        @Override // androidx.compose.ui.text.style.SFMiYa
        public BcXKTU ivfTYNl() {
            return null;
        }

        @Override // androidx.compose.ui.text.style.SFMiYa
        public long zDWsfFRp() {
            return ANa7XE.aXYSYCVY.osx7Pl0E();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        public LNd998w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SFMiYa invoke() {
            return SFMiYa.this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();

        public final SFMiYa aXYSYCVY(long j10) {
            return j10 != 16 ? new androidx.compose.ui.text.style.LNd998w(j10, null) : AAnYcst.aXYSYCVY;
        }

        public final SFMiYa eszJ2B0a(BcXKTU bcXKTU, float f10) {
            if (bcXKTU == null) {
                return AAnYcst.aXYSYCVY;
            }
            if (bcXKTU instanceof BB13E1gA) {
                return aXYSYCVY(VVpVRy.eLbhX59K(((BB13E1gA) bcXKTU).eszJ2B0a(), f10));
            }
            if (bcXKTU instanceof O4dWSEah) {
                return new androidx.compose.ui.text.style.RFQ3AA8((O4dWSEah) bcXKTU, f10);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(SFMiYa.this.eszJ2B0a());
        }
    }

    default SFMiYa aXYSYCVY(Function0 function0) {
        return !Intrinsics.areEqual(this, AAnYcst.aXYSYCVY) ? this : (SFMiYa) function0.invoke();
    }

    default SFMiYa eLbhX59K(SFMiYa sFMiYa) {
        boolean z10 = sFMiYa instanceof androidx.compose.ui.text.style.RFQ3AA8;
        if (z10 && (this instanceof androidx.compose.ui.text.style.RFQ3AA8)) {
            return new androidx.compose.ui.text.style.RFQ3AA8(((androidx.compose.ui.text.style.RFQ3AA8) sFMiYa).osx7Pl0E(), VVpVRy.zDWsfFRp(sFMiYa.eszJ2B0a(), new RFQ3AA8()));
        }
        if (!z10 || (this instanceof androidx.compose.ui.text.style.RFQ3AA8)) {
            return (z10 || !(this instanceof androidx.compose.ui.text.style.RFQ3AA8)) ? sFMiYa.aXYSYCVY(new LNd998w()) : this;
        }
        return sFMiYa;
    }

    float eszJ2B0a();

    BcXKTU ivfTYNl();

    long zDWsfFRp();
}
