package p269io.netty.util.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AXWzg4r extends ArrayList {
    private static final int DEFAULT_INITIAL_CAPACITY = 8;
    private static final Bv3FS RECYCLER = Bv3FS.aXYSYCVY(new MY3jR());
    private static final long serialVersionUID = -8605125654176467947L;
    private final Bv3FS.MY3jR handle;
    private boolean insertSinceRecycled;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Bv3FS.AAnYcst {
        @Override // io.netty.util.internal.Bv3FS.AAnYcst
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public AXWzg4r eszJ2B0a(Bv3FS.MY3jR mY3jR) {
            return new AXWzg4r(mY3jR, (MY3jR) null);
        }
    }

    public /* synthetic */ AXWzg4r(Bv3FS.MY3jR mY3jR, MY3jR mY3jR2) {
        this(mY3jR);
    }

    private static void checkNullElements(Collection<?> collection) {
        if (!(collection instanceof RandomAccess) || !(collection instanceof List)) {
            Iterator<?> it2 = collection.iterator();
            while (it2.hasNext()) {
                if (it2.next() == null) {
                    throw new IllegalArgumentException("c contains null values");
                }
            }
            return;
        }
        List list = (List) collection;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10) == null) {
                throw new IllegalArgumentException("c contains null values");
            }
        }
    }

    public static AXWzg4r newInstance() {
        return newInstance(8);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        if (!super.add(VVpVRy.eLbhX59K(obj, "element"))) {
            return false;
        }
        this.insertSinceRecycled = true;
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<?> collection) {
        checkNullElements(collection);
        if (!super.addAll(collection)) {
            return false;
        }
        this.insertSinceRecycled = true;
        return true;
    }

    public boolean insertSinceRecycled() {
        return this.insertSinceRecycled;
    }

    public boolean recycle() {
        clear();
        this.insertSinceRecycled = false;
        this.handle.nyeBEo(this);
        return true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        Object obj2 = super.set(i10, VVpVRy.eLbhX59K(obj, "element"));
        this.insertSinceRecycled = true;
        return obj2;
    }

    private AXWzg4r(Bv3FS.MY3jR mY3jR) {
        this(mY3jR, 8);
    }

    public static AXWzg4r newInstance(int i10) {
        AXWzg4r aXWzg4r = (AXWzg4r) RECYCLER.eszJ2B0a();
        aXWzg4r.ensureCapacity(i10);
        return aXWzg4r;
    }

    private AXWzg4r(Bv3FS.MY3jR mY3jR, int i10) {
        super(i10);
        this.handle = mY3jR;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        super.add(i10, VVpVRy.eLbhX59K(obj, "element"));
        this.insertSinceRecycled = true;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<?> collection) {
        checkNullElements(collection);
        if (!super.addAll(i10, collection)) {
            return false;
        }
        this.insertSinceRecycled = true;
        return true;
    }
}
