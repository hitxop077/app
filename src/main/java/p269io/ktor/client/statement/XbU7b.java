package p269io.ktor.client.statement;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p269io.ktor.util.pipeline.HicDZW;
import p269io.ktor.util.pipeline.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b extends LNd998w {
    public final boolean osx7Pl0E;
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final HicDZW oZ7qYn = new HicDZW("Receive");
    public static final HicDZW rjljd6i = new HicDZW("Parse");
    public static final HicDZW zPJpxWz = new HicDZW("Transform");
    public static final HicDZW qLLw0g = new HicDZW("State");
    public static final HicDZW q1ORKN = new HicDZW("After");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HicDZW aXYSYCVY() {
            return XbU7b.oZ7qYn;
        }

        public final HicDZW eLbhX59K() {
            return XbU7b.zPJpxWz;
        }

        public final HicDZW eszJ2B0a() {
            return XbU7b.rjljd6i;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ XbU7b(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10);
    }

    @Override // p269io.ktor.util.pipeline.LNd998w
    public boolean dUI84() {
        return this.osx7Pl0E;
    }

    public XbU7b(boolean z10) {
        super(oZ7qYn, rjljd6i, zPJpxWz, qLLw0g, q1ORKN);
        this.osx7Pl0E = z10;
    }
}
