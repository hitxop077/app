package androidx.compose.foundation.text;

import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.IvVqPzQ;
import androidx.compose.runtime.SvaBAkIt;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AL02fFI {
    public final androidx.compose.runtime.BcXKTU aXYSYCVY;
    public fu36n3.HicDZW eLbhX59K;
    public final androidx.compose.runtime.BcXKTU eszJ2B0a;
    public final FjjWA4N ivfTYNl;
    public long zDWsfFRp;
    public static final RFQ3AA8 osx7Pl0E = new RFQ3AA8(null);
    public static final androidx.compose.runtime.saveable.JQAVH dUI84 = androidx.compose.runtime.saveable.MY3jR.eszJ2B0a(MY3jR.INSTANCE, AAnYcst.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final AL02fFI invoke(List<? extends Object> list) {
            Object obj = list.get(1);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            androidx.compose.foundation.gestures.AliKj1I aliKj1I = ((Boolean) obj).booleanValue() ? androidx.compose.foundation.gestures.AliKj1I.Vertical : androidx.compose.foundation.gestures.AliKj1I.Horizontal;
            Object obj2 = list.get(0);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
            return new AL02fFI(aliKj1I, ((Float) obj2).floatValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final List<Object> invoke(androidx.compose.runtime.saveable.Bv3FS bv3FS, AL02fFI aL02fFI) {
            return CollectionsKt.listOf(Float.valueOf(aL02fFI.zDWsfFRp()), Boolean.valueOf(aL02fFI.osx7Pl0E() == androidx.compose.foundation.gestures.AliKj1I.Vertical));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.compose.runtime.saveable.JQAVH eszJ2B0a() {
            return AL02fFI.dUI84;
        }

        public RFQ3AA8() {
        }
    }

    public AL02fFI(androidx.compose.foundation.gestures.AliKj1I aliKj1I, float f10) {
        this.eszJ2B0a = IvVqPzQ.eszJ2B0a(f10);
        this.aXYSYCVY = IvVqPzQ.eszJ2B0a(0.0f);
        this.eLbhX59K = fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
        this.zDWsfFRp = androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY.eszJ2B0a();
        this.ivfTYNl = SvaBAkIt.rjljd6i(aliKj1I, SvaBAkIt.oyaOvpOs());
    }

    public final void aXYSYCVY(float f10, float f11, int i10) {
        float f12;
        float fZDWsfFRp = zDWsfFRp();
        float f13 = i10;
        float f14 = fZDWsfFRp + f13;
        if (f11 <= f14 && (f10 >= fZDWsfFRp || f11 - f10 <= f13)) {
            f12 = (f10 >= fZDWsfFRp || f11 - f10 > f13) ? 0.0f : f10 - fZDWsfFRp;
        } else {
            f12 = f11 - f14;
        }
        oZ7qYn(zDWsfFRp() + f12);
    }

    public final void dUI84(float f10) {
        this.aXYSYCVY.mTWLV(f10);
    }

    public final float eLbhX59K() {
        return this.aXYSYCVY.eszJ2B0a();
    }

    public final int ivfTYNl(long j10) {
        if (androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(j10) != androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(this.zDWsfFRp)) {
            return androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(j10);
        }
        return androidx.compose.ui.text.Kuh1mAB7.rjljd6i(j10) != androidx.compose.ui.text.Kuh1mAB7.rjljd6i(this.zDWsfFRp) ? androidx.compose.ui.text.Kuh1mAB7.rjljd6i(j10) : androidx.compose.ui.text.Kuh1mAB7.q1ORKN(j10);
    }

    public final void oZ7qYn(float f10) {
        this.eszJ2B0a.mTWLV(f10);
    }

    public final androidx.compose.foundation.gestures.AliKj1I osx7Pl0E() {
        return (androidx.compose.foundation.gestures.AliKj1I) this.ivfTYNl.getValue();
    }

    public final void rjljd6i(long j10) {
        this.zDWsfFRp = j10;
    }

    public final float zDWsfFRp() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public final void zPJpxWz(androidx.compose.foundation.gestures.AliKj1I aliKj1I, fu36n3.HicDZW hicDZW, int i10, int i11) {
        float f10 = i11 - i10;
        dUI84(f10);
        if (hicDZW.rjljd6i() != this.eLbhX59K.rjljd6i() || hicDZW.q1ORKN() != this.eLbhX59K.q1ORKN()) {
            boolean z10 = aliKj1I == androidx.compose.foundation.gestures.AliKj1I.Vertical;
            aXYSYCVY(z10 ? hicDZW.q1ORKN() : hicDZW.rjljd6i(), z10 ? hicDZW.ivfTYNl() : hicDZW.zPJpxWz(), i10);
            this.eLbhX59K = hicDZW;
        }
        oZ7qYn(RangesKt.coerceIn(zDWsfFRp(), 0.0f, f10));
    }

    public /* synthetic */ AL02fFI(androidx.compose.foundation.gestures.AliKj1I aliKj1I, float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aliKj1I, (i10 & 2) != 0 ? 0.0f : f10);
    }
}
