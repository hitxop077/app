package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Kb9URZ {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends Bv3FS {
        private static final long serialVersionUID = 0;
        transient com.google.common.base.RkdvoZ factory;

        public AAnYcst(Map<Object, Collection<Object>> map, com.google.common.base.RkdvoZ rkdvoZ) {
            super(map);
            this.factory = (com.google.common.base.RkdvoZ) com.google.common.base.O5Z56VT6.uYRSwDm(rkdvoZ);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.factory = (com.google.common.base.RkdvoZ) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            setMap((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        @Override // com.google.common.collect.LNd998w, com.google.common.collect.W7Cnq5
        public Map<Object, Collection<Object>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.LNd998w, com.google.common.collect.W7Cnq5
        public Set<Object> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.Bv3FS, com.google.common.collect.LNd998w
        public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
            if (collection instanceof NavigableSet) {
                return NrgHOGN.q1ORKN((NavigableSet) collection);
            }
            return collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
        }

        @Override // com.google.common.collect.Bv3FS, com.google.common.collect.LNd998w
        public Collection<Object> wrapCollection(Object obj, Collection<Object> collection) {
            if (collection instanceof NavigableSet) {
                return new com.google.common.collect.LNd998w.VVpVRy(obj, (NavigableSet) collection, null);
            }
            return collection instanceof SortedSet ? new com.google.common.collect.LNd998w.U080F(obj, (SortedSet) collection, null) : new com.google.common.collect.LNd998w.SFMiYa(obj, (Set) collection);
        }

        @Override // com.google.common.collect.Bv3FS, com.google.common.collect.LNd998w
        public Set<Object> createCollection() {
            return (Set) this.factory.get();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends GU39Hcg {
        public final Ncz6mJ njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends JYfojWs {

            /* JADX INFO: renamed from: com.google.common.collect.Kb9URZ$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public class C0869MY3jR extends JyjRhy.MY3jR {
                public final /* synthetic */ Map.Entry njNibPNp;
                public final /* synthetic */ MY3jR vo5p9AUA;

                public C0869MY3jR(MY3jR mY3jR, Map.Entry entry) {
                    this.njNibPNp = entry;
                    this.vo5p9AUA = mY3jR;
                }

                @Override // com.google.common.collect.QwG7ExJ.MY3jR
                public int getCount() {
                    return ((Collection) this.njNibPNp.getValue()).size();
                }

                @Override // com.google.common.collect.QwG7ExJ.MY3jR
                public Object getElement() {
                    return this.njNibPNp.getKey();
                }
            }

            public MY3jR(Iterator it2) {
                super(it2);
            }

            @Override // com.google.common.collect.JYfojWs
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public QwG7ExJ.MY3jR eszJ2B0a(Map.Entry entry) {
                return new C0869MY3jR(this, entry);
            }
        }

        public LNd998w(Ncz6mJ ncz6mJ) {
            this.njNibPNp = ncz6mJ;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.njNibPNp.clear();
        }

        @Override // com.google.common.collect.GU39Hcg, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
        public boolean contains(Object obj) {
            return this.njNibPNp.containsKey(obj);
        }

        @Override // com.google.common.collect.QwG7ExJ
        public int count(Object obj) {
            Collection collection = (Collection) IWF8xU2q.yxejkub(this.njNibPNp.asMap(), obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // com.google.common.collect.GU39Hcg
        public int distinctElements() {
            return this.njNibPNp.asMap().size();
        }

        @Override // com.google.common.collect.GU39Hcg
        public Iterator elementIterator() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.GU39Hcg, com.google.common.collect.QwG7ExJ
        public Set elementSet() {
            return this.njNibPNp.keySet();
        }

        @Override // com.google.common.collect.GU39Hcg
        public Iterator entryIterator() {
            return new MY3jR(this.njNibPNp.asMap().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return IWF8xU2q.oZ7qYn(this.njNibPNp.entries().iterator());
        }

        @Override // com.google.common.collect.GU39Hcg, com.google.common.collect.QwG7ExJ
        public int remove(Object obj, int i10) {
            Wg91SLQ.aXYSYCVY(i10, "occurrences");
            if (i10 == 0) {
                return count(obj);
            }
            Collection collection = (Collection) IWF8xU2q.yxejkub(this.njNibPNp.asMap(), obj);
            if (collection == null) {
                return 0;
            }
            int size = collection.size();
            if (i10 >= size) {
                collection.clear();
                return size;
            }
            Iterator it2 = collection.iterator();
            for (int i11 = 0; i11 < i10; i11++) {
                it2.next();
                it2.remove();
            }
            return size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.QwG7ExJ
        public int size() {
            return this.njNibPNp.size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends com.google.common.collect.RFQ3AA8 {
        private static final long serialVersionUID = 0;
        transient com.google.common.base.RkdvoZ factory;

        public MY3jR(Map<Object, Collection<Object>> map, com.google.common.base.RkdvoZ rkdvoZ) {
            super(map);
            this.factory = (com.google.common.base.RkdvoZ) com.google.common.base.O5Z56VT6.uYRSwDm(rkdvoZ);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.factory = (com.google.common.base.RkdvoZ) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            setMap((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        @Override // com.google.common.collect.LNd998w, com.google.common.collect.W7Cnq5
        public Map<Object, Collection<Object>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.LNd998w, com.google.common.collect.W7Cnq5
        public Set<Object> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.RFQ3AA8, com.google.common.collect.LNd998w
        public List<Object> createCollection() {
            return (List) this.factory.get();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 extends AbstractCollection {
        public abstract Ncz6mJ aXYSYCVY();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            aXYSYCVY().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return aXYSYCVY().containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return aXYSYCVY().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return aXYSYCVY().size();
        }
    }

    public static AWBQ0Hz aXYSYCVY(Map map, com.google.common.base.RkdvoZ rkdvoZ) {
        return new MY3jR(map, rkdvoZ);
    }

    public static XyHtCm eLbhX59K(Map map, com.google.common.base.RkdvoZ rkdvoZ) {
        return new AAnYcst(map, rkdvoZ);
    }

    public static boolean eszJ2B0a(Ncz6mJ ncz6mJ, Object obj) {
        if (obj == ncz6mJ) {
            return true;
        }
        if (obj instanceof Ncz6mJ) {
            return ncz6mJ.asMap().equals(((Ncz6mJ) obj).asMap());
        }
        return false;
    }
}
