package Ab;

import Cb.Wg91SLQ;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Bv3FS {
    public static final XbU7b dUI84(String serialName, VVpVRy kind, XbU7b[] typeParameters, Function1 builder) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (StringsKt.isBlank(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (Intrinsics.areEqual(kind, SFMiYa.MY3jR.eszJ2B0a)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        MY3jR mY3jR = new MY3jR(serialName);
        builder.invoke(mY3jR);
        return new GU39Hcg(serialName, kind, mY3jR.osx7Pl0E().size(), ArraysKt.toList(typeParameters), mY3jR);
    }

    public static final XbU7b eLbhX59K(String serialName, N1vNRFSd kind) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (StringsKt.isBlank(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        return Wg91SLQ.eszJ2B0a(serialName, kind);
    }

    public static /* synthetic */ XbU7b ivfTYNl(String str, XbU7b[] xbU7bArr, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = new Function1() { // from class: Ab.JQAVH
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Bv3FS.osx7Pl0E((MY3jR) obj2);
                }
            };
        }
        return zDWsfFRp(str, xbU7bArr, function1);
    }

    public static /* synthetic */ XbU7b oZ7qYn(String str, VVpVRy vVpVRy, XbU7b[] xbU7bArr, Function1 function1, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function1 = new Function1() { // from class: Ab.Lx1jI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Bv3FS.rjljd6i((MY3jR) obj2);
                }
            };
        }
        return dUI84(str, vVpVRy, xbU7bArr, function1);
    }

    public static final Unit osx7Pl0E(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        return Unit.INSTANCE;
    }

    public static final XbU7b zDWsfFRp(String serialName, XbU7b[] typeParameters, Function1 builderAction) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        if (StringsKt.isBlank(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        MY3jR mY3jR = new MY3jR(serialName);
        builderAction.invoke(mY3jR);
        return new GU39Hcg(serialName, SFMiYa.MY3jR.eszJ2B0a, mY3jR.osx7Pl0E().size(), ArraysKt.toList(typeParameters), mY3jR);
    }
}
