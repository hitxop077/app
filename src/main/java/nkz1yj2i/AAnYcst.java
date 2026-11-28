package nkz1yj2i;

import android.util.Size;
import androidx.camera.core.impl.Ctz0A;
import androidx.camera.core.impl.OhhnIqrf;
import androidx.camera.core.impl.UjGBKKw;
import dyzrs.Bv3FS;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import zp09c.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements Ctz0A {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public final Map dUI84;
    public final UjGBKKw eLbhX59K;
    public final FtRxP0tp.MY3jR ivfTYNl;
    public final Lazy osx7Pl0E;
    public final List zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(UjGBKKw cameraInfo, List targetQualities, FtRxP0tp.MY3jR videoEncoderInfoFinder) {
        Intrinsics.checkNotNullParameter(cameraInfo, "cameraInfo");
        Intrinsics.checkNotNullParameter(targetQualities, "targetQualities");
        Intrinsics.checkNotNullParameter(videoEncoderInfoFinder, "videoEncoderInfoFinder");
        this.eLbhX59K = cameraInfo;
        this.zDWsfFRp = targetQualities;
        this.ivfTYNl = videoEncoderInfoFinder;
        this.osx7Pl0E = LazyKt.lazy(new Function0() { // from class: nkz1yj2i.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AAnYcst.rJCQt16(this.njNibPNp);
            }
        });
        this.dUI84 = new LinkedHashMap();
    }

    public static /* synthetic */ OhhnIqrf dUI84(AAnYcst aAnYcst, int i10, int i11, OhhnIqrf.RFQ3AA8 rfq3aa8, OhhnIqrf.MY3jR mY3jR, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 60;
        }
        if ((i12 & 2) != 0) {
            i11 = 2;
        }
        return aAnYcst.osx7Pl0E(i10, i11, rfq3aa8, mY3jR);
    }

    public static /* synthetic */ OhhnIqrf.MY3jR ivfTYNl(AAnYcst aAnYcst, int i10, String str, int i11, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i10 = 3;
        }
        if ((i15 & 2) != 0) {
            str = "audio/mp4a-latm";
        }
        if ((i15 & 4) != 0) {
            i11 = 96000;
        }
        if ((i15 & 8) != 0) {
            i12 = 44100;
        }
        if ((i15 & 16) != 0) {
            i13 = 1;
        }
        if ((i15 & 32) != 0) {
            i14 = 2;
        }
        int i16 = i13;
        int i17 = i14;
        return aAnYcst.zDWsfFRp(i10, str, i11, i12, i16, i17);
    }

    public static final List rJCQt16(AAnYcst aAnYcst) {
        return aAnYcst.eLbhX59K.oyaOvpOs(34);
    }

    public static /* synthetic */ OhhnIqrf.RFQ3AA8 rjljd6i(AAnYcst aAnYcst, int i10, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, Object obj) {
        if ((i19 & 1) != 0) {
            i10 = 2;
        }
        if ((i19 & 2) != 0) {
            str = "video/avc";
        }
        if ((i19 & 32) != 0) {
            i14 = 30;
        }
        if ((i19 & 64) != 0) {
            i15 = -1;
        }
        if ((i19 & 128) != 0) {
            i16 = 8;
        }
        if ((i19 & 256) != 0) {
            i17 = 0;
        }
        return aAnYcst.oZ7qYn(i10, str, i11, i12, i13, i14, i15, i16, i17, (i19 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? 0 : i18);
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public boolean aXYSYCVY(int i10) {
        return uTIfLNK0(i10) != null;
    }

    @Override // androidx.camera.core.impl.Ctz0A
    public OhhnIqrf eszJ2B0a(int i10) {
        return uTIfLNK0(i10);
    }

    public final OhhnIqrf.RFQ3AA8 mTWLV(int i10, int i11, int i12) {
        OhhnIqrf.RFQ3AA8 rfq3aa8Rjljd6i = rjljd6i(this, 0, null, i10, i11, i12, 0, 0, 0, 0, 0, 995, null);
        FtRxP0tp ftRxP0tpEszJ2B0a = this.ivfTYNl.eszJ2B0a(rfq3aa8Rjljd6i.rjljd6i());
        if (ftRxP0tpEszJ2B0a == null || !ftRxP0tpEszJ2B0a.aXYSYCVY(i10, i11)) {
            return null;
        }
        Integer num = (Integer) ftRxP0tpEszJ2B0a.eLbhX59K().clamp(Integer.valueOf(i12));
        if (num != null && num.intValue() == i12) {
            return rfq3aa8Rjljd6i;
        }
        Intrinsics.checkNotNull(num);
        return rjljd6i(this, 0, null, i10, i11, num.intValue(), 0, 0, 0, 0, 0, 995, null);
    }

    public final OhhnIqrf.RFQ3AA8 oZ7qYn(int i10, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        OhhnIqrf.RFQ3AA8 rfq3aa8EszJ2B0a = OhhnIqrf.RFQ3AA8.eszJ2B0a(i10, str, i13, i14, i11, i12, i15, i16, i17, i18);
        Intrinsics.checkNotNullExpressionValue(rfq3aa8EszJ2B0a, "create(...)");
        return rfq3aa8EszJ2B0a;
    }

    public final OhhnIqrf osx7Pl0E(int i10, int i11, OhhnIqrf.RFQ3AA8 rfq3aa8, OhhnIqrf.MY3jR mY3jR) {
        OhhnIqrf.AAnYcst aAnYcstOZ7qYn = OhhnIqrf.AAnYcst.oZ7qYn(i10, i11, CollectionsKt.listOf(mY3jR), CollectionsKt.listOf(rfq3aa8));
        Intrinsics.checkNotNullExpressionValue(aAnYcstOZ7qYn, "create(...)");
        return aAnYcstOZ7qYn;
    }

    public final OhhnIqrf.RFQ3AA8 q1ORKN(int i10) {
        OhhnIqrf.RFQ3AA8 rfq3aa8MTWLV;
        Bv3FS.AAnYcst aAnYcstZPJpxWz = zPJpxWz(this.zDWsfFRp, i10);
        if (aAnYcstZPJpxWz == null) {
            return null;
        }
        for (Size size : aAnYcstZPJpxWz.osx7Pl0E()) {
            if (uYRSwDm().contains(size) && (rfq3aa8MTWLV = mTWLV(size.getWidth(), size.getHeight(), yxejkub(aAnYcstZPJpxWz))) != null) {
                return rfq3aa8MTWLV;
            }
        }
        return null;
    }

    public final OhhnIqrf qLLw0g(int i10) {
        OhhnIqrf.RFQ3AA8 rfq3aa8Q1ORKN = q1ORKN(i10);
        if (rfq3aa8Q1ORKN == null) {
            return null;
        }
        return dUI84(this, 0, 0, rfq3aa8Q1ORKN, ivfTYNl(this, 0, null, 0, 0, 0, 0, 63, null), 3, null);
    }

    public final OhhnIqrf uTIfLNK0(int i10) {
        if (this.dUI84.containsKey(Integer.valueOf(i10))) {
            return (OhhnIqrf) this.dUI84.get(Integer.valueOf(i10));
        }
        OhhnIqrf ohhnIqrfQLLw0g = qLLw0g(i10);
        this.dUI84.put(Integer.valueOf(i10), ohhnIqrfQLLw0g);
        return ohhnIqrfQLLw0g;
    }

    public final List uYRSwDm() {
        return (List) this.osx7Pl0E.getValue();
    }

    public final int yxejkub(Bv3FS bv3FS) {
        if (Intrinsics.areEqual(bv3FS, Bv3FS.zDWsfFRp)) {
            return 40000000;
        }
        if (Intrinsics.areEqual(bv3FS, Bv3FS.eLbhX59K)) {
            return 10000000;
        }
        if (Intrinsics.areEqual(bv3FS, Bv3FS.aXYSYCVY)) {
            return 4000000;
        }
        if (Intrinsics.areEqual(bv3FS, Bv3FS.eszJ2B0a)) {
            return 2000000;
        }
        throw new IllegalArgumentException("Undefined bitrate for quality: " + bv3FS);
    }

    public final OhhnIqrf.MY3jR zDWsfFRp(int i10, String str, int i11, int i12, int i13, int i14) {
        OhhnIqrf.MY3jR mY3jREszJ2B0a = OhhnIqrf.MY3jR.eszJ2B0a(i10, str, i11, i12, i13, i14);
        Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "create(...)");
        return mY3jREszJ2B0a;
    }

    public final Bv3FS.AAnYcst zPJpxWz(List list, int i10) {
        Object next;
        Bv3FS bv3FS;
        Iterator it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            bv3FS = (Bv3FS) next;
            Intrinsics.checkNotNull(bv3FS, "null cannot be cast to non-null type androidx.camera.video.Quality.ConstantQuality");
        } while (((Bv3FS.AAnYcst) bv3FS).ivfTYNl(1) != i10);
        if (next instanceof Bv3FS.AAnYcst) {
            return (Bv3FS.AAnYcst) next;
        }
        return null;
    }
}
