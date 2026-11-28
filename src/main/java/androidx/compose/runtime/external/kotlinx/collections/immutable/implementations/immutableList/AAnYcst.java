package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.AbstractList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst extends AbstractList implements ltl6b3m.N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Collection<Object> $elements;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Collection<Object> collection) {
            super(1);
            this.$elements = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(this.$elements.contains(obj));
        }
    }

    @Override // java.util.Collection, java.util.List, ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd addAll(Collection collection) {
        ltl6b3m.N1vNRFSd.MY3jR mY3jRBuilder = builder();
        mY3jRBuilder.addAll(collection);
        return mY3jRBuilder.build();
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it2 = collection2.iterator();
        while (it2.hasNext()) {
            if (!contains(it2.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator();
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List, ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd remove(Object obj) {
        int iIndexOf = indexOf(obj);
        return iIndexOf != -1 ? pRC4y(iIndexOf) : this;
    }

    @Override // java.util.Collection, java.util.List, ltl6b3m.N1vNRFSd
    public ltl6b3m.N1vNRFSd removeAll(Collection collection) {
        return sxIF4R1(new MY3jR(collection));
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public ltl6b3m.RFQ3AA8 subList(int i10, int i11) {
        return super.subList(i10, i11);
    }
}
