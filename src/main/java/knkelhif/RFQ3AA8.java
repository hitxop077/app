package knkelhif;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.view.SurfaceHolder;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.IvVqPzQ;
import androidx.camera.core.impl.Ncz6mJ;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n71byuu.W7Cnq5;
import nuw20tz.B7egvu;
import nuw20tz.HUwff;
import nuw20tz.Sk4GIh;
import o6e1e5.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public enum RFQ3AA8 {
    PREVIEW(SurfaceHolder.class, 34),
    IMAGE_CAPTURE(null, 256),
    VIDEO_CAPTURE(MediaCodec.class, 34),
    STREAM_SHARING(SurfaceTexture.class, 34),
    UNDEFINED(null, 34);

    private final int defaultImageFormat;
    private final Class<?> surfaceClass;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            try {
                iArr[RFQ3AA8.PREVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RFQ3AA8.IMAGE_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RFQ3AA8.VIDEO_CAPTURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RFQ3AA8.STREAM_SHARING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RFQ3AA8.UNDEFINED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: knkelhif.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C1502MY3jR {
            public static final /* synthetic */ int[] aXYSYCVY;
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[CkUmZ9.AAnYcst.values().length];
                try {
                    iArr[CkUmZ9.AAnYcst.IMAGE_CAPTURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CkUmZ9.AAnYcst.PREVIEW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CkUmZ9.AAnYcst.VIDEO_CAPTURE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CkUmZ9.AAnYcst.STREAM_SHARING.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                eszJ2B0a = iArr;
                int[] iArr2 = new int[fvzau.AAnYcst.values().length];
                try {
                    iArr2[fvzau.AAnYcst.DYNAMIC_RANGE.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[fvzau.AAnYcst.FPS_RANGE.ordinal()] = 2;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[fvzau.AAnYcst.VIDEO_STABILIZATION.ordinal()] = 3;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[fvzau.AAnYcst.IMAGE_FORMAT.ordinal()] = 4;
                } catch (NoSuchFieldError unused8) {
                }
                aXYSYCVY = iArr2;
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 aXYSYCVY(Ncz6mJ ncz6mJ) {
            Intrinsics.checkNotNullParameter(ncz6mJ, "<this>");
            int i10 = C1502MY3jR.eszJ2B0a[ncz6mJ.jNLC3lHE().ordinal()];
            if (i10 == 1) {
                return RFQ3AA8.IMAGE_CAPTURE;
            }
            if (i10 == 2) {
                return RFQ3AA8.PREVIEW;
            }
            if (i10 != 3) {
                return i10 != 4 ? RFQ3AA8.UNDEFINED : RFQ3AA8.STREAM_SHARING;
            }
            return RFQ3AA8.VIDEO_CAPTURE;
        }

        public final boolean dUI84(Sk4GIh sk4GIh) {
            return sk4GIh.ivfTYNl().ivfTYNl(IvVqPzQ.yiLiUsMh);
        }

        public final RFQ3AA8 eLbhX59K(Sk4GIh sk4GIh) {
            Intrinsics.checkNotNullParameter(sk4GIh, "<this>");
            if (sk4GIh instanceof HUwff) {
                return RFQ3AA8.PREVIEW;
            }
            if (sk4GIh instanceof B7egvu) {
                return RFQ3AA8.IMAGE_CAPTURE;
            }
            if (XbU7b.dhljW(sk4GIh)) {
                return RFQ3AA8.VIDEO_CAPTURE;
            }
            return sk4GIh instanceof W7Cnq5 ? RFQ3AA8.STREAM_SHARING : RFQ3AA8.UNDEFINED;
        }

        public final fvzau.AAnYcst eszJ2B0a(Sk4GIh sk4GIh) {
            fvzau.AAnYcst next;
            Intrinsics.checkNotNullParameter(sk4GIh, "<this>");
            Iterator<fvzau.AAnYcst> it2 = fvzau.AAnYcst.getEntries().iterator();
            while (it2.hasNext()) {
                next = it2.next();
                if (RFQ3AA8.Companion.zDWsfFRp(next, sk4GIh)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public final boolean ivfTYNl(Sk4GIh sk4GIh) {
            return sk4GIh.ivfTYNl().mK94T();
        }

        public final boolean oZ7qYn(Sk4GIh sk4GIh) {
            return sk4GIh.ivfTYNl().ivfTYNl(Ncz6mJ.egsKh) || sk4GIh.ivfTYNl().ivfTYNl(Ncz6mJ.ceTXybVl);
        }

        public final boolean osx7Pl0E(Sk4GIh sk4GIh) {
            return sk4GIh.ivfTYNl().oqgjooY();
        }

        public final boolean zDWsfFRp(fvzau.AAnYcst aAnYcst, Sk4GIh sk4GIh) {
            int i10 = C1502MY3jR.aXYSYCVY[aAnYcst.ordinal()];
            if (i10 == 1) {
                return ivfTYNl(sk4GIh);
            }
            if (i10 == 2) {
                return osx7Pl0E(sk4GIh);
            }
            if (i10 == 3) {
                return oZ7qYn(sk4GIh);
            }
            if (i10 == 4) {
                return dUI84(sk4GIh);
            }
            throw new NoWhenBranchMatchedException();
        }

        public MY3jR() {
        }
    }

    RFQ3AA8(Class cls, int i10) {
        this.surfaceClass = cls;
        this.defaultImageFormat = i10;
    }

    public static EnumEntries<RFQ3AA8> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final RFQ3AA8 getFeatureGroupUseCaseType(Ncz6mJ ncz6mJ) {
        return Companion.aXYSYCVY(ncz6mJ);
    }

    public static /* synthetic */ int getImageFormat$default(RFQ3AA8 rfq3aa8, Integer num, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getImageFormat");
        }
        if ((i10 & 1) != 0) {
            num = null;
        }
        return rfq3aa8.getImageFormat(num);
    }

    public final int getDefaultImageFormat() {
        return this.defaultImageFormat;
    }

    public final int getImageFormat(Integer num) {
        return (this != IMAGE_CAPTURE || num == null) ? this.defaultImageFormat : num.intValue();
    }

    public final Class<?> getSurfaceClass() {
        return this.surfaceClass;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i10 = AAnYcst.eszJ2B0a[ordinal()];
        if (i10 == 1) {
            return "Preview";
        }
        if (i10 == 2) {
            return "ImageCapture";
        }
        if (i10 == 3) {
            return "VideoCapture";
        }
        if (i10 == 4) {
            return "StreamSharing";
        }
        if (i10 == 5) {
            return "Undefined";
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    public static final RFQ3AA8 getFeatureGroupUseCaseType(Sk4GIh sk4GIh) {
        return Companion.eLbhX59K(sk4GIh);
    }
}
