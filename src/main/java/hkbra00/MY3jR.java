package hkbra00;

import android.text.SegmentFinder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: hkbra00.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1398MY3jR extends SegmentFinder {
        public final /* synthetic */ XbU7b eszJ2B0a;

        public C1398MY3jR(XbU7b xbU7b) {
            this.eszJ2B0a = xbU7b;
        }

        public int nextEndBoundary(int i10) {
            return this.eszJ2B0a.zDWsfFRp(i10);
        }

        public int nextStartBoundary(int i10) {
            return this.eszJ2B0a.aXYSYCVY(i10);
        }

        public int previousEndBoundary(int i10) {
            return this.eszJ2B0a.eszJ2B0a(i10);
        }

        public int previousStartBoundary(int i10) {
            return this.eszJ2B0a.eLbhX59K(i10);
        }
    }

    public final SegmentFinder eszJ2B0a(XbU7b xbU7b) {
        return f5kfo1.RFQ3AA8.eszJ2B0a(new C1398MY3jR(xbU7b));
    }
}
