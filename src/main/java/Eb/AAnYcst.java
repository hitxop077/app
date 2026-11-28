package Eb;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.KClass;
import p739yb.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {
    public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ p739yb.AAnYcst eLbhX59K(AAnYcst aAnYcst, KClass kClass, List list, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
        }
        if ((i10 & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return aAnYcst.aXYSYCVY(kClass, list);
    }

    public abstract p739yb.AAnYcst aXYSYCVY(KClass kClass, List list);

    public abstract void eszJ2B0a(LNd998w lNd998w);

    public abstract VI3TfJlk ivfTYNl(KClass kClass, Object obj);

    public abstract p739yb.MY3jR zDWsfFRp(KClass kClass, String str);

    public AAnYcst() {
    }
}
