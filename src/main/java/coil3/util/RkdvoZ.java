package coil3.util;

import java.util.List;
import java.util.ServiceLoader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RkdvoZ {
    public static final RkdvoZ eszJ2B0a = new RkdvoZ();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: coil3.util.H8UuVVi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RkdvoZ.zDWsfFRp();
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: coil3.util.LksRT6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RkdvoZ.eLbhX59K();
        }
    });

    public static final List eLbhX59K() {
        return RFQ3AA8.eLbhX59K(SequencesKt.toList(SequencesKt.asSequence(ServiceLoader.load(XbU7b.class, XbU7b.class.getClassLoader()).iterator())));
    }

    public static final List zDWsfFRp() {
        return RFQ3AA8.eLbhX59K(SequencesKt.toList(SequencesKt.asSequence(ServiceLoader.load(GU39Hcg.class, GU39Hcg.class.getClassLoader()).iterator())));
    }

    public final List ivfTYNl() {
        return (List) eLbhX59K.getValue();
    }

    public final List osx7Pl0E() {
        return (List) aXYSYCVY.getValue();
    }
}
