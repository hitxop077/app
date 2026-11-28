package androidx.compose.runtime.saveable;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: androidx.compose.runtime.saveable.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0499MY3jR extends Lambda implements Function2 {
        final /* synthetic */ Function2<Bv3FS, Object, List<Object>> $save;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0499MY3jR(Function2<? super Bv3FS, Object, ? extends List<Object>> function2) {
            super(2);
            this.$save = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Bv3FS bv3FS, Object obj) {
            List<Object> listInvoke = this.$save.invoke(bv3FS, obj);
            int size = listInvoke.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj2 = listInvoke.get(i10);
                if (obj2 != null && !bv3FS.eszJ2B0a(obj2)) {
                    throw new IllegalArgumentException("item can't be saved");
                }
            }
            List<Object> list = listInvoke;
            if (list.isEmpty()) {
                return null;
            }
            return new ArrayList(list);
        }
    }

    public static final JQAVH eszJ2B0a(Function2 function2, Function1 function1) {
        C0499MY3jR c0499MY3jR = new C0499MY3jR(function2);
        Intrinsics.checkNotNull(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, Original of androidx.compose.runtime.saveable.ListSaverKt.listSaver?>");
        return Lx1jI.eszJ2B0a(c0499MY3jR, (Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function1, 1));
    }
}
