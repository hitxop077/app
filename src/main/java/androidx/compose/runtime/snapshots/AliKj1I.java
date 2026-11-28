package androidx.compose.runtime.snapshots;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AliKj1I extends ItX6BnZf implements Iterator, KMutableIterator {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Map.Entry, KMutableMap.Entry {
        public final Object njNibPNp;
        public Object vo5p9AUA;

        public MY3jR() {
            Map.Entry entryOsx7Pl0E = AliKj1I.this.osx7Pl0E();
            Intrinsics.checkNotNull(entryOsx7Pl0E);
            this.njNibPNp = entryOsx7Pl0E.getKey();
            Map.Entry entryOsx7Pl0E2 = AliKj1I.this.osx7Pl0E();
            Intrinsics.checkNotNull(entryOsx7Pl0E2);
            this.vo5p9AUA = entryOsx7Pl0E2.getValue();
        }

        public void eszJ2B0a(Object obj) {
            this.vo5p9AUA = obj;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.njNibPNp;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.vo5p9AUA;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            AliKj1I aliKj1I = AliKj1I.this;
            if (aliKj1I.dUI84().dUI84() != aliKj1I.gmzPK) {
                throw new ConcurrentModificationException();
            }
            Object value = getValue();
            aliKj1I.dUI84().put(getKey(), obj);
            eszJ2B0a(obj);
            return value;
        }
    }

    public AliKj1I(H8UuVVi h8UuVVi, Iterator it2) {
        super(h8UuVVi, it2);
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        ivfTYNl();
        if (osx7Pl0E() != null) {
            return new MY3jR();
        }
        throw new IllegalStateException();
    }
}
