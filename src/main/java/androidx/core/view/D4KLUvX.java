package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class D4KLUvX {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Iterator<View> invoke(View view) {
            Sequence sequenceAXYSYCVY;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null || (sequenceAXYSYCVY = D4KLUvX.aXYSYCVY(viewGroup)) == null) {
                return null;
            }
            return sequenceAXYSYCVY.iterator();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class LNd998w implements Sequence {
        public final /* synthetic */ ViewGroup eszJ2B0a;

        public LNd998w(ViewGroup viewGroup) {
            this.eszJ2B0a = viewGroup;
        }

        @Override // kotlin.sequences.Sequence
        public Iterator iterator() {
            return new AL02fFI(D4KLUvX.aXYSYCVY(this.eszJ2B0a).iterator(), AAnYcst.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Sequence {
        final /* synthetic */ ViewGroup eszJ2B0a;

        public MY3jR(ViewGroup viewGroup) {
            this.eszJ2B0a = viewGroup;
        }

        @Override // kotlin.sequences.Sequence
        public Iterator iterator() {
            return D4KLUvX.zDWsfFRp(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Iterator, KMutableIterator {
        public int njNibPNp;
        final /* synthetic */ ViewGroup vo5p9AUA;

        public RFQ3AA8(ViewGroup viewGroup) {
            this.vo5p9AUA = viewGroup;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public View next() {
            ViewGroup viewGroup = this.vo5p9AUA;
            int i10 = this.njNibPNp;
            this.njNibPNp = i10 + 1;
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp < this.vo5p9AUA.getChildCount();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup viewGroup = this.vo5p9AUA;
            int i10 = this.njNibPNp - 1;
            this.njNibPNp = i10;
            viewGroup.removeViewAt(i10);
        }
    }

    public static final Sequence aXYSYCVY(ViewGroup viewGroup) {
        return new MY3jR(viewGroup);
    }

    public static final Sequence eLbhX59K(ViewGroup viewGroup) {
        return new LNd998w(viewGroup);
    }

    public static final View eszJ2B0a(ViewGroup viewGroup, int i10) {
        View childAt = viewGroup.getChildAt(i10);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + viewGroup.getChildCount());
    }

    public static final Iterator zDWsfFRp(ViewGroup viewGroup) {
        return new RFQ3AA8(viewGroup);
    }
}
