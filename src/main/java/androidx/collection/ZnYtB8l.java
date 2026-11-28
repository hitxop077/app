package androidx.collection;

import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZnYtB8l {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Iterator, KMappedMarker {
        public int njNibPNp;
        public final /* synthetic */ AL02fFI vo5p9AUA;

        public AAnYcst(AL02fFI aL02fFI) {
            this.vo5p9AUA = aL02fFI;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp < this.vo5p9AUA.jAM6dcNA();
        }

        @Override // java.util.Iterator
        public Object next() {
            AL02fFI aL02fFI = this.vo5p9AUA;
            int i10 = this.njNibPNp;
            this.njNibPNp = i10 + 1;
            return aL02fFI.rtsRj(i10);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends IntIterator {
        public int njNibPNp;
        public final /* synthetic */ AL02fFI vo5p9AUA;

        public MY3jR(AL02fFI aL02fFI) {
            this.vo5p9AUA = aL02fFI;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp < this.vo5p9AUA.jAM6dcNA();
        }

        @Override // kotlin.collections.IntIterator
        public int nextInt() {
            AL02fFI aL02fFI = this.vo5p9AUA;
            int i10 = this.njNibPNp;
            this.njNibPNp = i10 + 1;
            return aL02fFI.uTIfLNK0(i10);
        }
    }

    public static final Iterator aXYSYCVY(AL02fFI aL02fFI) {
        Intrinsics.checkNotNullParameter(aL02fFI, "<this>");
        return new AAnYcst(aL02fFI);
    }

    public static final IntIterator eszJ2B0a(AL02fFI aL02fFI) {
        Intrinsics.checkNotNullParameter(aL02fFI, "<this>");
        return new MY3jR(aL02fFI);
    }
}
