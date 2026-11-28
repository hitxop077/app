package p269io.ktor.http.cio;

import java.io.IOException;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {
    public static final p738ya.LNd998w eszJ2B0a = new AAnYcst();
    public static final p738ya.LNd998w aXYSYCVY = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends p738ya.LNd998w {
        public AAnYcst() {
            super(1000);
        }

        @Override // p738ya.LNd998w
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public int[] eszJ2B0a(int[] instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            ArraysKt.fill$default(instance, -1, 0, 0, 6, (Object) null);
            return (int[]) super.eszJ2B0a(instance);
        }

        @Override // p738ya.LNd998w
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public int[] dUI84() {
            int[] iArr = new int[768];
            for (int i10 = 0; i10 < 768; i10++) {
                iArr[i10] = -1;
            }
            return iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends p738ya.LNd998w {
        public MY3jR() {
            super(1000);
        }

        @Override // p738ya.LNd998w
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public p269io.ktor.http.cio.AAnYcst eszJ2B0a(p269io.ktor.http.cio.AAnYcst instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            instance.osx7Pl0E();
            return (p269io.ktor.http.cio.AAnYcst) super.eszJ2B0a(instance);
        }

        @Override // p738ya.LNd998w
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public p269io.ktor.http.cio.AAnYcst dUI84() {
            return new p269io.ktor.http.cio.AAnYcst();
        }
    }

    public static final void eLbhX59K(RFQ3AA8 rfq3aa8, String indent, Appendable out) throws IOException {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        Intrinsics.checkNotNullParameter(indent, "indent");
        Intrinsics.checkNotNullParameter(out, "out");
        Iterator it2 = rfq3aa8.zDWsfFRp().iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            out.append(indent);
            out.append(rfq3aa8.eLbhX59K(iIntValue));
            out.append(" => ");
            out.append(rfq3aa8.rjljd6i(iIntValue));
            out.append("\n");
        }
    }
}
