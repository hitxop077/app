package Ab;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HicDZW {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Iterator, KMappedMarker {
        public int njNibPNp;
        public final /* synthetic */ XbU7b vo5p9AUA;

        public AAnYcst(XbU7b xbU7b) {
            this.vo5p9AUA = xbU7b;
            this.njNibPNp = xbU7b.ivfTYNl();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public String next() {
            XbU7b xbU7b = this.vo5p9AUA;
            int iIvfTYNl = xbU7b.ivfTYNl();
            int i10 = this.njNibPNp;
            this.njNibPNp = i10 - 1;
            return xbU7b.osx7Pl0E(iIvfTYNl - i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Iterable, KMappedMarker {
        public final /* synthetic */ XbU7b njNibPNp;

        public LNd998w(XbU7b xbU7b) {
            this.njNibPNp = xbU7b;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new AAnYcst(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Iterator, KMappedMarker {
        public int njNibPNp;
        public final /* synthetic */ XbU7b vo5p9AUA;

        public MY3jR(XbU7b xbU7b) {
            this.vo5p9AUA = xbU7b;
            this.njNibPNp = xbU7b.ivfTYNl();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public XbU7b next() {
            XbU7b xbU7b = this.vo5p9AUA;
            int iIvfTYNl = xbU7b.ivfTYNl();
            int i10 = this.njNibPNp;
            this.njNibPNp = i10 - 1;
            return xbU7b.zDWsfFRp(iIvfTYNl - i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Iterable, KMappedMarker {
        public final /* synthetic */ XbU7b njNibPNp;

        public RFQ3AA8(XbU7b xbU7b) {
            this.njNibPNp = xbU7b;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new MY3jR(this.njNibPNp);
        }
    }

    public static final Iterable aXYSYCVY(XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        return new LNd998w(xbU7b);
    }

    public static final Iterable eszJ2B0a(XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(xbU7b, "<this>");
        return new RFQ3AA8(xbU7b);
    }
}
