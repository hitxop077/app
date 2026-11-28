package E6;

import android.graphics.Matrix;
import android.media.Image;
import androidx.camera.core.LNd998w;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.internal.ProgressionUtilKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.IMpOqqn;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public final QLaNltKD aXYSYCVY;
    public final IMpOqqn eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR {
        public final Matrix aXYSYCVY;
        public final Image eLbhX59K;
        public final LNd998w eszJ2B0a;
        public final int ivfTYNl;
        public final int osx7Pl0E;
        public final int zDWsfFRp;

        public MY3jR(LNd998w proxy, Matrix matrix) {
            Intrinsics.checkNotNullParameter(proxy, "proxy");
            this.eszJ2B0a = proxy;
            this.aXYSYCVY = matrix;
            this.eLbhX59K = proxy.sgXstV();
            this.zDWsfFRp = proxy.nCkWf().ivfTYNl();
            this.ivfTYNl = proxy.getWidth();
            this.osx7Pl0E = proxy.getHeight();
        }

        public final Image aXYSYCVY() {
            Image image = this.eLbhX59K;
            if (image != null) {
                return image;
            }
            throw new IllegalStateException("Invalid image proxy. Did you forget to check `isValidImage`?");
        }

        public final byte[] dUI84(ByteBuffer byteBuffer, int i10) {
            Integer numValueOf = Integer.valueOf(MathKt.roundToInt((this.ivfTYNl * this.osx7Pl0E) / i10));
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 1;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i10);
            try {
                int i11 = 0;
                if (!byteBuffer.hasArray() || byteBuffer.arrayOffset() != 0) {
                    byteBuffer.rewind();
                    IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, byteBuffer.limit()), iIntValue);
                    int first = intProgressionStep.getFirst();
                    int last = intProgressionStep.getLast();
                    int step = intProgressionStep.getStep();
                    if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                        while (true) {
                            byteArrayOutputStream.write(byteBuffer.get(first));
                            if (first == last) {
                                break;
                            }
                            first += step;
                        }
                    }
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    Intrinsics.checkNotNull(bArrArray);
                    int lastIndex = ArraysKt.getLastIndex(bArrArray);
                    if (iIntValue <= 0) {
                        throw new IllegalArgumentException("Step must be positive, was: " + iIntValue + ".");
                    }
                    int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, lastIndex, iIntValue);
                    if (progressionLastElement >= 0) {
                        while (true) {
                            byteArrayOutputStream.write(byteBuffer.get(i11));
                            if (i11 == progressionLastElement) {
                                break;
                            }
                            i11 += iIntValue;
                        }
                    }
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                CloseableKt.closeFinally(byteArrayOutputStream, null);
                Intrinsics.checkNotNullExpressionValue(byteArray, "use(...)");
                return byteArray;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(byteArrayOutputStream, th2);
                    throw th3;
                }
            }
        }

        public final int eLbhX59K() {
            return this.zDWsfFRp;
        }

        public final int eszJ2B0a() {
            return this.osx7Pl0E;
        }

        public final int ivfTYNl() {
            return this.ivfTYNl;
        }

        public final byte[] oZ7qYn(int i10) {
            ByteBuffer byteBufferZDWsfFRp;
            LNd998w.MY3jR mY3jR = this.eszJ2B0a.pv6OM()[0];
            if (mY3jR == null || (byteBufferZDWsfFRp = mY3jR.zDWsfFRp()) == null) {
                return null;
            }
            return dUI84(byteBufferZDWsfFRp, i10);
        }

        public final boolean osx7Pl0E() {
            return this.eLbhX59K != null;
        }

        public final Matrix zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    public AAnYcst(UjGBKKw dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        IMpOqqn iMpOqqnAXYSYCVY = S104V.aXYSYCVY(null, 1, null);
        this.eszJ2B0a = iMpOqqnAXYSYCVY;
        this.aXYSYCVY = YcaGN.eszJ2B0a(dispatcher.plus(iMpOqqnAXYSYCVY).plus(Q6.MY3jR.eszJ2B0a()));
    }

    public void eLbhX59K() {
        HUx1xD.qLLw0g(this.eszJ2B0a, null, 1, null);
    }

    public abstract Object eszJ2B0a(MY3jR mY3jR, Continuation continuation);

    public final QLaNltKD ivfTYNl() {
        return this.aXYSYCVY;
    }

    public abstract boolean osx7Pl0E();
}
