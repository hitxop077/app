package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public final float[] eszJ2B0a;
    public static final LNd998w aXYSYCVY = new LNd998w(null);
    public static final MY3jR eLbhX59K = new C0507MY3jR(new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f});
    public static final MY3jR zDWsfFRp = new RFQ3AA8(new float[]{0.40024f, -0.2263f, 0.0f, 0.7076f, 1.16532f, 0.0f, -0.08081f, 0.0457f, 0.91822f});
    public static final MY3jR ivfTYNl = new AAnYcst(new float[]{0.7328f, -0.7036f, 0.003f, 0.4296f, 1.6975f, 0.0136f, -0.1624f, 0.0061f, 0.9834f});

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public AAnYcst(float[] fArr) {
            super(fArr, null);
        }

        public String toString() {
            return "Ciecat02";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a() {
            return MY3jR.eLbhX59K;
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.colorspace.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0507MY3jR extends MY3jR {
        public C0507MY3jR(float[] fArr) {
            super(fArr, null);
        }

        public String toString() {
            return "Bradford";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends MY3jR {
        public RFQ3AA8(float[] fArr) {
            super(fArr, null);
        }

        public String toString() {
            return "VonKries";
        }
    }

    public /* synthetic */ MY3jR(float[] fArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(fArr);
    }

    public final float[] aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public MY3jR(float[] fArr) {
        this.eszJ2B0a = fArr;
    }
}
