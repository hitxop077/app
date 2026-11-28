package androidx.paging.compose;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: androidx.paging.compose.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0673MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Function1<Object, Object> $key;
        final /* synthetic */ AAnYcst $this_itemKey;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0673MY3jR(Function1<Object, ? extends Object> function1, AAnYcst aAnYcst) {
            super(1);
            this.$key = function1;
            this.$this_itemKey = aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Object invoke(int i10) {
            if (this.$key == null) {
                return new PagingPlaceholderKey(i10);
            }
            Object objZPJpxWz = this.$this_itemKey.zPJpxWz(i10);
            return objZPJpxWz == null ? new PagingPlaceholderKey(i10) : this.$key.invoke(objZPJpxWz);
        }
    }

    public static final Function1 eszJ2B0a(AAnYcst aAnYcst, Function1 function1) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        return new C0673MY3jR(function1, aAnYcst);
    }
}
