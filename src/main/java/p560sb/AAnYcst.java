package p560sb;

import Bb.RFQ3AA8;
import Bb.XbU7b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import p440ob.LNd998w;
import p739yb.Bv3FS;
import p739yb.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst extends Cb.AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final Lazy aXYSYCVY = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) MY3jR.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bv3FS invoke() {
            return new Bv3FS("kotlinx.datetime.DateTimeUnit", Reflection.getOrCreateKotlinClass(LNd998w.class), new KClass[]{Reflection.getOrCreateKotlinClass(LNd998w.RFQ3AA8.class), Reflection.getOrCreateKotlinClass(LNd998w.C2139LNd998w.class), Reflection.getOrCreateKotlinClass(LNd998w.N1vNRFSd.class)}, new p739yb.AAnYcst[]{LNd998w.eszJ2B0a, JQAVH.eszJ2B0a, Lx1jI.eszJ2B0a});
        }
    }

    private final Bv3FS oZ7qYn() {
        return (Bv3FS) aXYSYCVY.getValue();
    }

    @Override // Cb.AAnYcst
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk ivfTYNl(XbU7b encoder, LNd998w value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        return oZ7qYn().ivfTYNl(encoder, value);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return oZ7qYn().getDescriptor();
    }

    @Override // Cb.AAnYcst
    public KClass osx7Pl0E() {
        return Reflection.getOrCreateKotlinClass(LNd998w.class);
    }

    @Override // Cb.AAnYcst
    public p739yb.MY3jR zDWsfFRp(RFQ3AA8 decoder, String str) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return oZ7qYn().zDWsfFRp(decoder, str);
    }
}
