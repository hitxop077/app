package kotlinx.serialization.json.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class B7egvu {
    public static final boolean eLbhX59K(Ab.XbU7b xbU7b) {
        return (xbU7b.getKind() instanceof Ab.N1vNRFSd) || xbU7b.getKind() == Ab.VVpVRy.AAnYcst.eszJ2B0a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit ivfTYNl(Ref.ObjectRef objectRef, JsonElement it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        objectRef.element = it2;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final JsonElement zDWsfFRp(Db.AAnYcst json, Object obj, p739yb.VI3TfJlk serializer) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        new QChIE25g(json, new Function1() { // from class: kotlinx.serialization.json.internal.DrXCNOo9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return B7egvu.ivfTYNl(objectRef, (JsonElement) obj2);
            }
        }).q1ORKN(serializer, obj);
        T t10 = objectRef.element;
        if (t10 != 0) {
            return (JsonElement) t10;
        }
        Intrinsics.throwUninitializedPropertyAccessException("result");
        return null;
    }
}
