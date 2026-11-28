package p560sb;

import Bb.RFQ3AA8;
import Bb.XbU7b;
import Cb.AAnYcst;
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
public final class MY3jR extends AAnYcst {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final Lazy aXYSYCVY = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) C2239MY3jR.INSTANCE);

    /* JADX INFO: renamed from: sb.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2239MY3jR extends Lambda implements Function0 {
        public static final C2239MY3jR INSTANCE = new C2239MY3jR();

        public C2239MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bv3FS invoke() {
            return new Bv3FS("kotlinx.datetime.DateTimeUnit.DateBased", Reflection.getOrCreateKotlinClass(LNd998w.AAnYcst.class), new KClass[]{Reflection.getOrCreateKotlinClass(LNd998w.RFQ3AA8.class), Reflection.getOrCreateKotlinClass(LNd998w.C2139LNd998w.class)}, new p739yb.AAnYcst[]{LNd998w.eszJ2B0a, JQAVH.eszJ2B0a});
        }
    }

    @Override // Cb.AAnYcst
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk ivfTYNl(XbU7b encoder, LNd998w.AAnYcst value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        return oZ7qYn().ivfTYNl(encoder, value);
    }

    @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return oZ7qYn().getDescriptor();
    }

    public final Bv3FS oZ7qYn() {
        return (Bv3FS) aXYSYCVY.getValue();
    }

    @Override // Cb.AAnYcst
    public KClass osx7Pl0E() {
        return Reflection.getOrCreateKotlinClass(LNd998w.AAnYcst.class);
    }

    @Override // Cb.AAnYcst
    public p739yb.MY3jR zDWsfFRp(RFQ3AA8 decoder, String str) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return oZ7qYn().zDWsfFRp(decoder, str);
    }
}
