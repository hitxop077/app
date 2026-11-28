package androidx.camera.core.impl;

import android.util.Size;
import com.paytm.network.utils.RedirectTrail;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class S9Hj6Bxi {
    public static final Map oZ7qYn;
    public static final Map rjljd6i;
    public final AAnYcst aXYSYCVY;
    public final PxxW8Q1 eLbhX59K;
    public final LNd998w eszJ2B0a;
    public final int zDWsfFRp;
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final PxxW8Q1 osx7Pl0E = PxxW8Q1.DEFAULT;
    public static final AAnYcst[] dUI84 = {AAnYcst.S720P_16_9, AAnYcst.S1080P_4_3, AAnYcst.S1080P_16_9, AAnYcst.S1440P_16_9, AAnYcst.UHD, AAnYcst.X_VGA};

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'PREVIEW' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AAnYcst[] $VALUES;
        public static final AAnYcst PREVIEW;
        public static final AAnYcst RECORD;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final int f596id;
        private final Size relatedFixedSize;
        public static final AAnYcst VGA = new AAnYcst("VGA", 0, 0, new Size(640, 480));
        public static final AAnYcst X_VGA = new AAnYcst("X_VGA", 1, 1, new Size(RedirectTrail.MAX_SERIALIZED_LEN, 768));
        public static final AAnYcst S720P_16_9 = new AAnYcst("S720P_16_9", 2, 2, new Size(1280, 720));
        public static final AAnYcst S1080P_4_3 = new AAnYcst("S1080P_4_3", 4, 4, new Size(1440, 1080));
        public static final AAnYcst S1080P_16_9 = new AAnYcst("S1080P_16_9", 5, 5, new Size(1920, 1080));
        public static final AAnYcst S1440P_4_3 = new AAnYcst("S1440P_4_3", 6, 6, new Size(1920, 1440));
        public static final AAnYcst S1440P_16_9 = new AAnYcst("S1440P_16_9", 7, 7, new Size(2560, 1440));
        public static final AAnYcst UHD = new AAnYcst("UHD", 8, 8, new Size(3840, 2160));
        public static final AAnYcst MAXIMUM = new AAnYcst("MAXIMUM", 10, 10, null, 2, null);
        public static final AAnYcst MAXIMUM_4_3 = new AAnYcst("MAXIMUM_4_3", 11, 11, null, 2, null);
        public static final AAnYcst MAXIMUM_16_9 = new AAnYcst("MAXIMUM_16_9", 12, 12, null, 2, null);
        public static final AAnYcst ULTRA_MAXIMUM = new AAnYcst("ULTRA_MAXIMUM", 13, 13, null, 2, null);
        public static final AAnYcst NOT_SUPPORT = new AAnYcst("NOT_SUPPORT", 14, 14, null, 2, null);

        private static final /* synthetic */ AAnYcst[] $values() {
            return new AAnYcst[]{VGA, X_VGA, S720P_16_9, PREVIEW, S1080P_4_3, S1080P_16_9, S1440P_4_3, S1440P_16_9, UHD, RECORD, MAXIMUM, MAXIMUM_4_3, MAXIMUM_16_9, ULTRA_MAXIMUM, NOT_SUPPORT};
        }

        static {
            int i10 = 2;
            DefaultConstructorMarker defaultConstructorMarker = null;
            Size size = null;
            PREVIEW = new AAnYcst("PREVIEW", 3, 3, size, i10, defaultConstructorMarker);
            RECORD = new AAnYcst("RECORD", 9, 9, size, i10, defaultConstructorMarker);
            AAnYcst[] aAnYcstArr$values = $values();
            $VALUES = aAnYcstArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(aAnYcstArr$values);
        }

        private AAnYcst(String str, int i10, int i11, Size size) {
            super(str, i10);
            this.f596id = i11;
            this.relatedFixedSize = size;
        }

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }

        public static AAnYcst valueOf(String str) {
            return (AAnYcst) Enum.valueOf(AAnYcst.class, str);
        }

        public static AAnYcst[] values() {
            return (AAnYcst[]) $VALUES.clone();
        }

        public final int getId() {
            return this.f596id;
        }

        public final Size getRelatedFixedSize() {
            return this.relatedFixedSize;
        }

        public /* synthetic */ AAnYcst(String str, int i10, int i11, Size size, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, i11, (i12 & 2) != 0 ? null : size);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        PRIV,
        YUV,
        JPEG,
        JPEG_R,
        RAW;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LNd998w> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ S9Hj6Bxi dUI84(MY3jR mY3jR, int i10, Size size, KeEzd6Yp keEzd6Yp, int i11, RFQ3AA8 rfq3aa8, PxxW8Q1 pxxW8Q1, int i12, Object obj) {
            if ((i12 & 8) != 0) {
                i11 = 0;
            }
            int i13 = i11;
            if ((i12 & 16) != 0) {
                rfq3aa8 = RFQ3AA8.CAPTURE_SESSION_TABLES;
            }
            RFQ3AA8 rfq3aa9 = rfq3aa8;
            if ((i12 & 32) != 0) {
                pxxW8Q1 = S9Hj6Bxi.osx7Pl0E;
            }
            return mY3jR.osx7Pl0E(i10, size, keEzd6Yp, i13, rfq3aa9, pxxW8Q1);
        }

        public static /* synthetic */ S9Hj6Bxi eLbhX59K(MY3jR mY3jR, LNd998w lNd998w, AAnYcst aAnYcst, PxxW8Q1 pxxW8Q1, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                pxxW8Q1 = S9Hj6Bxi.osx7Pl0E;
            }
            return mY3jR.aXYSYCVY(lNd998w, aAnYcst, pxxW8Q1);
        }

        public final S9Hj6Bxi aXYSYCVY(LNd998w type, AAnYcst size, PxxW8Q1 streamUseCase) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(streamUseCase, "streamUseCase");
            return new S9Hj6Bxi(type, size, streamUseCase);
        }

        public final S9Hj6Bxi eszJ2B0a(LNd998w type, AAnYcst size) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(size, "size");
            return eLbhX59K(this, type, size, null, 4, null);
        }

        public final S9Hj6Bxi ivfTYNl(int i10, Size size, KeEzd6Yp surfaceSizeDefinition) {
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(surfaceSizeDefinition, "surfaceSizeDefinition");
            return dUI84(this, i10, size, surfaceSizeDefinition, 0, null, null, 56, null);
        }

        public final S9Hj6Bxi osx7Pl0E(int i10, Size size, KeEzd6Yp surfaceSizeDefinition, int i11, RFQ3AA8 configSource, PxxW8Q1 streamUseCase) {
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(surfaceSizeDefinition, "surfaceSizeDefinition");
            Intrinsics.checkNotNullParameter(configSource, "configSource");
            Intrinsics.checkNotNullParameter(streamUseCase, "streamUseCase");
            LNd998w lNd998wZDWsfFRp = zDWsfFRp(i10);
            AAnYcst aAnYcst = AAnYcst.NOT_SUPPORT;
            int iELbhX59K = jo3h9.LNd998w.eLbhX59K(size);
            if (i11 == 1) {
                if (iELbhX59K <= jo3h9.LNd998w.eLbhX59K(surfaceSizeDefinition.uTIfLNK0(i10))) {
                    aAnYcst = AAnYcst.S720P_16_9;
                } else if (iELbhX59K <= jo3h9.LNd998w.eLbhX59K(surfaceSizeDefinition.qLLw0g(i10))) {
                    aAnYcst = AAnYcst.S1440P_4_3;
                }
            } else if (configSource == RFQ3AA8.FEATURE_COMBINATION_TABLE) {
                Size sizeDUI84 = surfaceSizeDefinition.dUI84(i10);
                for (AAnYcst aAnYcst2 : S9Hj6Bxi.dUI84) {
                    if (Intrinsics.areEqual(size, aAnYcst2.getRelatedFixedSize())) {
                        aAnYcst = aAnYcst2;
                        break;
                    }
                }
                if (aAnYcst == AAnYcst.NOT_SUPPORT && Intrinsics.areEqual(size, sizeDUI84)) {
                    aAnYcst = AAnYcst.MAXIMUM;
                }
            } else if (iELbhX59K <= jo3h9.LNd998w.eLbhX59K(surfaceSizeDefinition.aXYSYCVY())) {
                aAnYcst = AAnYcst.VGA;
            } else if (iELbhX59K <= jo3h9.LNd998w.eLbhX59K(surfaceSizeDefinition.rjljd6i())) {
                aAnYcst = AAnYcst.PREVIEW;
            } else if (iELbhX59K <= jo3h9.LNd998w.eLbhX59K(surfaceSizeDefinition.zPJpxWz())) {
                aAnYcst = AAnYcst.RECORD;
            } else {
                Size sizeDUI85 = surfaceSizeDefinition.dUI84(i10);
                Size sizeYxejkub = surfaceSizeDefinition.yxejkub(i10);
                if ((sizeDUI85 == null || iELbhX59K <= jo3h9.LNd998w.eLbhX59K(sizeDUI85)) && i11 != 2) {
                    aAnYcst = AAnYcst.MAXIMUM;
                } else if (sizeYxejkub != null && iELbhX59K <= jo3h9.LNd998w.eLbhX59K(sizeYxejkub)) {
                    aAnYcst = AAnYcst.ULTRA_MAXIMUM;
                }
            }
            return aXYSYCVY(lNd998wZDWsfFRp, aAnYcst, streamUseCase);
        }

        public final LNd998w zDWsfFRp(int i10) {
            LNd998w lNd998w = (LNd998w) S9Hj6Bxi.rjljd6i.get(Integer.valueOf(i10));
            return lNd998w == null ? LNd998w.PRIV : lNd998w;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class N1vNRFSd {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            try {
                iArr[AAnYcst.PREVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AAnYcst.RECORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AAnYcst.MAXIMUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AAnYcst.MAXIMUM_4_3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AAnYcst.MAXIMUM_16_9.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AAnYcst.ULTRA_MAXIMUM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AAnYcst.NOT_SUPPORT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public enum RFQ3AA8 {
        FEATURE_COMBINATION_TABLE,
        CAPTURE_SESSION_TABLES;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RFQ3AA8> getEntries() {
            return $ENTRIES;
        }
    }

    static {
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to(LNd998w.YUV, 35), TuplesKt.to(LNd998w.JPEG, 256), TuplesKt.to(LNd998w.JPEG_R, 4101), TuplesKt.to(LNd998w.RAW, 32), TuplesKt.to(LNd998w.PRIV, 34));
        oZ7qYn = mapMapOf;
        Set<Map.Entry> setEntrySet = mapMapOf.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (LNd998w) entry.getKey());
        }
        rjljd6i = linkedHashMap;
    }

    public S9Hj6Bxi(LNd998w configType, AAnYcst configSize, PxxW8Q1 streamUseCase) {
        Intrinsics.checkNotNullParameter(configType, "configType");
        Intrinsics.checkNotNullParameter(configSize, "configSize");
        Intrinsics.checkNotNullParameter(streamUseCase, "streamUseCase");
        this.eszJ2B0a = configType;
        this.aXYSYCVY = configSize;
        this.eLbhX59K = streamUseCase;
        Integer num = (Integer) oZ7qYn.get(configType);
        this.zDWsfFRp = num != null ? num.intValue() : 0;
    }

    public static final S9Hj6Bxi eLbhX59K(LNd998w lNd998w, AAnYcst aAnYcst) {
        return ivfTYNl.eszJ2B0a(lNd998w, aAnYcst);
    }

    public static final LNd998w osx7Pl0E(int i10) {
        return ivfTYNl.zDWsfFRp(i10);
    }

    public static final S9Hj6Bxi q1ORKN(int i10, Size size, KeEzd6Yp keEzd6Yp, int i11, RFQ3AA8 rfq3aa8, PxxW8Q1 pxxW8Q1) {
        return ivfTYNl.osx7Pl0E(i10, size, keEzd6Yp, i11, rfq3aa8, pxxW8Q1);
    }

    public static final S9Hj6Bxi qLLw0g(int i10, Size size, KeEzd6Yp keEzd6Yp) {
        return ivfTYNl.ivfTYNl(i10, size, keEzd6Yp);
    }

    public static final S9Hj6Bxi zDWsfFRp(LNd998w lNd998w, AAnYcst aAnYcst, PxxW8Q1 pxxW8Q1) {
        return ivfTYNl.aXYSYCVY(lNd998w, aAnYcst, pxxW8Q1);
    }

    public final int dUI84() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S9Hj6Bxi)) {
            return false;
        }
        S9Hj6Bxi s9Hj6Bxi = (S9Hj6Bxi) obj;
        return this.eszJ2B0a == s9Hj6Bxi.eszJ2B0a && this.aXYSYCVY == s9Hj6Bxi.aXYSYCVY && this.eLbhX59K == s9Hj6Bxi.eLbhX59K;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
    }

    public final AAnYcst ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final Size oZ7qYn(KeEzd6Yp definition) {
        Size sizeRjljd6i;
        Intrinsics.checkNotNullParameter(definition, "definition");
        switch (N1vNRFSd.eszJ2B0a[this.aXYSYCVY.ordinal()]) {
            case 1:
                sizeRjljd6i = definition.rjljd6i();
                break;
            case 2:
                sizeRjljd6i = definition.zPJpxWz();
                break;
            case 3:
                sizeRjljd6i = definition.dUI84(this.zDWsfFRp);
                break;
            case 4:
                sizeRjljd6i = definition.ivfTYNl(this.zDWsfFRp);
                break;
            case 5:
                sizeRjljd6i = definition.eLbhX59K(this.zDWsfFRp);
                break;
            case 6:
                sizeRjljd6i = definition.yxejkub(this.zDWsfFRp);
                break;
            case 7:
                throw new IllegalStateException("Not supported config size");
            default:
                sizeRjljd6i = this.aXYSYCVY.getRelatedFixedSize();
                break;
        }
        Intrinsics.checkNotNull(sizeRjljd6i);
        return sizeRjljd6i;
    }

    public final PxxW8Q1 rjljd6i() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "SurfaceConfig(configType=" + this.eszJ2B0a + ", configSize=" + this.aXYSYCVY + ", streamUseCase=" + this.eLbhX59K + ')';
    }

    public final boolean zPJpxWz(S9Hj6Bxi other) {
        PxxW8Q1 pxxW8Q1;
        Intrinsics.checkNotNullParameter(other, "other");
        if (other.aXYSYCVY.getId() > this.aXYSYCVY.getId() || other.eszJ2B0a != this.eszJ2B0a) {
            return false;
        }
        PxxW8Q1 pxxW8Q2 = this.eLbhX59K;
        PxxW8Q1 pxxW8Q3 = PxxW8Q1.DEFAULT;
        return pxxW8Q2 == pxxW8Q3 || (pxxW8Q1 = other.eLbhX59K) == pxxW8Q3 || pxxW8Q1 == pxxW8Q2;
    }
}
