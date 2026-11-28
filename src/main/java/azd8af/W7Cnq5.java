package azd8af;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import coil.memory.MemoryCache;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.UjGBKKw;
import okhttp3.Headers;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public final Object aXYSYCVY;
    public final azd8af.AAnYcst bsO5Vo;
    public final UjGBKKw c1pvtY;
    public final Drawable ceTXybVl;
    public final Integer d3penA;
    public final Bitmap.Config dUI84;
    public final UjGBKKw eImdmIyv;
    public final fpqzll.MY3jR eLbhX59K;
    public final androidx.lifecycle.VI3TfJlk eTQUrp;
    public final Integer egsKh;
    public final Context eszJ2B0a;
    public final Drawable f4bPf;
    public final Integer fk0tr;
    public final MemoryCache.Key gA0EO;
    public final MemoryCache.Key ivfTYNl;
    public final boolean jAM6dcNA;
    public final Bv3FS jdF33N;
    public final UjGBKKw mK94T;
    public final boolean mTWLV;
    public final LNd998w myMyVU;
    public final azd8af.AAnYcst n84TFkA9;
    public final l2hxr7s.HicDZW nyeBEo;
    public final ColorSpace oZ7qYn;
    public final String osx7Pl0E;
    public final azd8af.AAnYcst oyaOvpOs;
    public final List q1ORKN;
    public final coil.decode.HicDZW.MY3jR qLLw0g;
    public final boolean rJCQt16;
    public final l2hxr7s.N1vNRFSd rjljd6i;
    public final boolean rtsRj;
    public final UjGBKKw sMxPLer;
    public final RFQ3AA8 sgXstV;
    public final t9uusaj.AAnYcst.MY3jR uTIfLNK0;
    public final Headers uYRSwDm;
    public final l2hxr7s.W7Cnq5 wtGiK9b;
    public final Gyx10a yxejkub;
    public final Drawable z3luKc;
    public final AAnYcst zDWsfFRp;
    public final Pair zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY(W7Cnq5 w7Cnq5, N1vNRFSd n1vNRFSd);

        void eLbhX59K(W7Cnq5 w7Cnq5);

        void eszJ2B0a(W7Cnq5 w7Cnq5, U080F u080f);

        void zDWsfFRp(W7Cnq5 w7Cnq5);
    }

    public /* synthetic */ W7Cnq5(Context context, Object obj, fpqzll.MY3jR mY3jR, AAnYcst aAnYcst, MemoryCache.Key key, String str, Bitmap.Config config, ColorSpace colorSpace, l2hxr7s.N1vNRFSd n1vNRFSd, Pair pair, coil.decode.HicDZW.MY3jR mY3jR2, List list, t9uusaj.AAnYcst.MY3jR mY3jR3, Headers headers, Gyx10a gyx10a, boolean z10, boolean z11, boolean z12, boolean z13, azd8af.AAnYcst aAnYcst2, azd8af.AAnYcst aAnYcst3, azd8af.AAnYcst aAnYcst4, UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2, UjGBKKw ujGBKKw3, UjGBKKw ujGBKKw4, androidx.lifecycle.VI3TfJlk vI3TfJlk, l2hxr7s.HicDZW hicDZW, l2hxr7s.W7Cnq5 w7Cnq5, Bv3FS bv3FS, MemoryCache.Key key2, Integer num, Drawable drawable, Integer num2, Drawable drawable2, Integer num3, Drawable drawable3, LNd998w lNd998w, RFQ3AA8 rfq3aa8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, mY3jR, aAnYcst, key, str, config, colorSpace, n1vNRFSd, pair, mY3jR2, list, mY3jR3, headers, gyx10a, z10, z11, z12, z13, aAnYcst2, aAnYcst3, aAnYcst4, ujGBKKw, ujGBKKw2, ujGBKKw3, ujGBKKw4, vI3TfJlk, hicDZW, w7Cnq5, bv3FS, key2, num, drawable, num2, drawable2, num3, drawable3, lNd998w, rfq3aa8);
    }

    public static /* synthetic */ MY3jR m7KrVcu(W7Cnq5 w7Cnq5, Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = w7Cnq5.eszJ2B0a;
        }
        return w7Cnq5.sVizei(context);
    }

    public final List aNB31q() {
        return this.q1ORKN;
    }

    public final UjGBKKw bsO5Vo() {
        return this.c1pvtY;
    }

    public final Headers c1pvtY() {
        return this.uYRSwDm;
    }

    public final boolean ceTXybVl() {
        return this.rtsRj;
    }

    public final l2hxr7s.W7Cnq5 d3penA() {
        return this.wtGiK9b;
    }

    public final boolean dUI84() {
        return this.mTWLV;
    }

    public final UjGBKKw eImdmIyv() {
        return this.sMxPLer;
    }

    public final AAnYcst eTQUrp() {
        return this.zDWsfFRp;
    }

    public final l2hxr7s.N1vNRFSd egsKh() {
        return this.rjljd6i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        if (Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, w7Cnq5.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, w7Cnq5.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, w7Cnq5.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, w7Cnq5.osx7Pl0E) && this.dUI84 == w7Cnq5.dUI84) {
            return (Build.VERSION.SDK_INT < 26 || Intrinsics.areEqual(this.oZ7qYn, w7Cnq5.oZ7qYn)) && this.rjljd6i == w7Cnq5.rjljd6i && Intrinsics.areEqual(this.zPJpxWz, w7Cnq5.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, w7Cnq5.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, w7Cnq5.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, w7Cnq5.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, w7Cnq5.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, w7Cnq5.yxejkub) && this.mTWLV == w7Cnq5.mTWLV && this.rJCQt16 == w7Cnq5.rJCQt16 && this.jAM6dcNA == w7Cnq5.jAM6dcNA && this.rtsRj == w7Cnq5.rtsRj && this.oyaOvpOs == w7Cnq5.oyaOvpOs && this.n84TFkA9 == w7Cnq5.n84TFkA9 && this.bsO5Vo == w7Cnq5.bsO5Vo && Intrinsics.areEqual(this.sMxPLer, w7Cnq5.sMxPLer) && Intrinsics.areEqual(this.c1pvtY, w7Cnq5.c1pvtY) && Intrinsics.areEqual(this.eImdmIyv, w7Cnq5.eImdmIyv) && Intrinsics.areEqual(this.mK94T, w7Cnq5.mK94T) && Intrinsics.areEqual(this.gA0EO, w7Cnq5.gA0EO) && Intrinsics.areEqual(this.fk0tr, w7Cnq5.fk0tr) && Intrinsics.areEqual(this.z3luKc, w7Cnq5.z3luKc) && Intrinsics.areEqual(this.egsKh, w7Cnq5.egsKh) && Intrinsics.areEqual(this.ceTXybVl, w7Cnq5.ceTXybVl) && Intrinsics.areEqual(this.d3penA, w7Cnq5.d3penA) && Intrinsics.areEqual(this.f4bPf, w7Cnq5.f4bPf) && Intrinsics.areEqual(this.eTQUrp, w7Cnq5.eTQUrp) && Intrinsics.areEqual(this.nyeBEo, w7Cnq5.nyeBEo) && this.wtGiK9b == w7Cnq5.wtGiK9b && Intrinsics.areEqual(this.jdF33N, w7Cnq5.jdF33N) && Intrinsics.areEqual(this.myMyVU, w7Cnq5.myMyVU) && Intrinsics.areEqual(this.sgXstV, w7Cnq5.sgXstV);
        }
        return false;
    }

    public final l2hxr7s.HicDZW f4bPf() {
        return this.nyeBEo;
    }

    public final t9uusaj.AAnYcst.MY3jR fIz14cTt() {
        return this.uTIfLNK0;
    }

    public final Drawable fk0tr() {
        return coil.util.HicDZW.eLbhX59K(this, this.z3luKc, this.fk0tr, this.sgXstV.q1ORKN());
    }

    public final Bv3FS gA0EO() {
        return this.jdF33N;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        fpqzll.MY3jR mY3jR = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (mY3jR != null ? mY3jR.hashCode() : 0)) * 31;
        AAnYcst aAnYcst = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (aAnYcst != null ? aAnYcst.hashCode() : 0)) * 31;
        MemoryCache.Key key = this.ivfTYNl;
        int iHashCode4 = (iHashCode3 + (key != null ? key.hashCode() : 0)) * 31;
        String str = this.osx7Pl0E;
        int iHashCode5 = (((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31) + this.dUI84.hashCode()) * 31;
        ColorSpace colorSpace = this.oZ7qYn;
        int iHashCode6 = (((iHashCode5 + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31) + this.rjljd6i.hashCode()) * 31;
        Pair pair = this.zPJpxWz;
        int iHashCode7 = (iHashCode6 + (pair != null ? pair.hashCode() : 0)) * 31;
        coil.decode.HicDZW.MY3jR mY3jR2 = this.qLLw0g;
        int iHashCode8 = (((((((((((((((((((((((((((((((((((((((iHashCode7 + (mY3jR2 != null ? mY3jR2.hashCode() : 0)) * 31) + this.q1ORKN.hashCode()) * 31) + this.uTIfLNK0.hashCode()) * 31) + this.uYRSwDm.hashCode()) * 31) + this.yxejkub.hashCode()) * 31) + Boolean.hashCode(this.mTWLV)) * 31) + Boolean.hashCode(this.rJCQt16)) * 31) + Boolean.hashCode(this.jAM6dcNA)) * 31) + Boolean.hashCode(this.rtsRj)) * 31) + this.oyaOvpOs.hashCode()) * 31) + this.n84TFkA9.hashCode()) * 31) + this.bsO5Vo.hashCode()) * 31) + this.sMxPLer.hashCode()) * 31) + this.c1pvtY.hashCode()) * 31) + this.eImdmIyv.hashCode()) * 31) + this.mK94T.hashCode()) * 31) + this.eTQUrp.hashCode()) * 31) + this.nyeBEo.hashCode()) * 31) + this.wtGiK9b.hashCode()) * 31) + this.jdF33N.hashCode()) * 31;
        MemoryCache.Key key2 = this.gA0EO;
        int iHashCode9 = (iHashCode8 + (key2 != null ? key2.hashCode() : 0)) * 31;
        Integer num = this.fk0tr;
        int iHashCode10 = (iHashCode9 + (num != null ? num.hashCode() : 0)) * 31;
        Drawable drawable = this.z3luKc;
        int iHashCode11 = (iHashCode10 + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Integer num2 = this.egsKh;
        int iHashCode12 = (iHashCode11 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Drawable drawable2 = this.ceTXybVl;
        int iHashCode13 = (iHashCode12 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Integer num3 = this.d3penA;
        int iHashCode14 = (iHashCode13 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Drawable drawable3 = this.f4bPf;
        return ((((iHashCode14 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31) + this.myMyVU.hashCode()) * 31) + this.sgXstV.hashCode();
    }

    public final String jAM6dcNA() {
        return this.osx7Pl0E;
    }

    public final azd8af.AAnYcst jdF33N() {
        return this.bsO5Vo;
    }

    public final androidx.lifecycle.VI3TfJlk mK94T() {
        return this.eTQUrp;
    }

    public final RFQ3AA8 mTWLV() {
        return this.sgXstV;
    }

    public final Gyx10a myMyVU() {
        return this.yxejkub;
    }

    public final Drawable n84TFkA9() {
        return coil.util.HicDZW.eLbhX59K(this, this.f4bPf, this.d3penA, this.sgXstV.dUI84());
    }

    public final MemoryCache.Key nyeBEo() {
        return this.ivfTYNl;
    }

    public final boolean oZ7qYn() {
        return this.rJCQt16;
    }

    public final Drawable oyaOvpOs() {
        return coil.util.HicDZW.eLbhX59K(this, this.ceTXybVl, this.egsKh, this.sgXstV.osx7Pl0E());
    }

    public final Context q1ORKN() {
        return this.eszJ2B0a;
    }

    public final ColorSpace qLLw0g() {
        return this.oZ7qYn;
    }

    public final LNd998w rJCQt16() {
        return this.myMyVU;
    }

    public final boolean rjljd6i() {
        return this.jAM6dcNA;
    }

    public final azd8af.AAnYcst rtsRj() {
        return this.n84TFkA9;
    }

    public final Pair sMxPLer() {
        return this.zPJpxWz;
    }

    public final MY3jR sVizei(Context context) {
        return new MY3jR(this, context);
    }

    public final fpqzll.MY3jR sgXstV() {
        return this.eLbhX59K;
    }

    public final Object uTIfLNK0() {
        return this.aXYSYCVY;
    }

    public final UjGBKKw uYRSwDm() {
        return this.eImdmIyv;
    }

    public final azd8af.AAnYcst wtGiK9b() {
        return this.oyaOvpOs;
    }

    public final UjGBKKw ydGaB1bU() {
        return this.mK94T;
    }

    public final coil.decode.HicDZW.MY3jR yxejkub() {
        return this.qLLw0g;
    }

    public final MemoryCache.Key z3luKc() {
        return this.gA0EO;
    }

    public final Bitmap.Config zPJpxWz() {
        return this.dUI84;
    }

    public W7Cnq5(Context context, Object obj, fpqzll.MY3jR mY3jR, AAnYcst aAnYcst, MemoryCache.Key key, String str, Bitmap.Config config, ColorSpace colorSpace, l2hxr7s.N1vNRFSd n1vNRFSd, Pair pair, coil.decode.HicDZW.MY3jR mY3jR2, List list, t9uusaj.AAnYcst.MY3jR mY3jR3, Headers headers, Gyx10a gyx10a, boolean z10, boolean z11, boolean z12, boolean z13, azd8af.AAnYcst aAnYcst2, azd8af.AAnYcst aAnYcst3, azd8af.AAnYcst aAnYcst4, UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2, UjGBKKw ujGBKKw3, UjGBKKw ujGBKKw4, androidx.lifecycle.VI3TfJlk vI3TfJlk, l2hxr7s.HicDZW hicDZW, l2hxr7s.W7Cnq5 w7Cnq5, Bv3FS bv3FS, MemoryCache.Key key2, Integer num, Drawable drawable, Integer num2, Drawable drawable2, Integer num3, Drawable drawable3, LNd998w lNd998w, RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = obj;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = key;
        this.osx7Pl0E = str;
        this.dUI84 = config;
        this.oZ7qYn = colorSpace;
        this.rjljd6i = n1vNRFSd;
        this.zPJpxWz = pair;
        this.qLLw0g = mY3jR2;
        this.q1ORKN = list;
        this.uTIfLNK0 = mY3jR3;
        this.uYRSwDm = headers;
        this.yxejkub = gyx10a;
        this.mTWLV = z10;
        this.rJCQt16 = z11;
        this.jAM6dcNA = z12;
        this.rtsRj = z13;
        this.oyaOvpOs = aAnYcst2;
        this.n84TFkA9 = aAnYcst3;
        this.bsO5Vo = aAnYcst4;
        this.sMxPLer = ujGBKKw;
        this.c1pvtY = ujGBKKw2;
        this.eImdmIyv = ujGBKKw3;
        this.mK94T = ujGBKKw4;
        this.eTQUrp = vI3TfJlk;
        this.nyeBEo = hicDZW;
        this.wtGiK9b = w7Cnq5;
        this.jdF33N = bv3FS;
        this.gA0EO = key2;
        this.fk0tr = num;
        this.z3luKc = drawable;
        this.egsKh = num2;
        this.ceTXybVl = drawable2;
        this.d3penA = num3;
        this.f4bPf = drawable3;
        this.myMyVU = lNd998w;
        this.sgXstV = rfq3aa8;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public l2hxr7s.W7Cnq5 aNB31q;
        public RFQ3AA8 aXYSYCVY;
        public azd8af.AAnYcst bsO5Vo;
        public UjGBKKw c1pvtY;
        public Drawable ceTXybVl;
        public androidx.lifecycle.VI3TfJlk d3penA;
        public String dUI84;
        public UjGBKKw eImdmIyv;
        public Object eLbhX59K;
        public UjGBKKw eTQUrp;
        public Integer egsKh;
        public final Context eszJ2B0a;
        public l2hxr7s.HicDZW f4bPf;
        public Integer fk0tr;
        public Drawable gA0EO;
        public AAnYcst ivfTYNl;
        public Boolean jAM6dcNA;
        public Integer jdF33N;
        public UjGBKKw mK94T;
        public Map mTWLV;
        public l2hxr7s.W7Cnq5 myMyVU;
        public azd8af.AAnYcst n84TFkA9;
        public Bv3FS.MY3jR nyeBEo;
        public Bitmap.Config oZ7qYn;
        public MemoryCache.Key osx7Pl0E;
        public boolean oyaOvpOs;
        public coil.decode.HicDZW.MY3jR q1ORKN;
        public Pair qLLw0g;
        public boolean rJCQt16;
        public ColorSpace rjljd6i;
        public Boolean rtsRj;
        public azd8af.AAnYcst sMxPLer;
        public androidx.lifecycle.VI3TfJlk sgXstV;
        public List uTIfLNK0;
        public t9uusaj.AAnYcst.MY3jR uYRSwDm;
        public MemoryCache.Key wtGiK9b;
        public l2hxr7s.HicDZW ydGaB1bU;
        public Headers.Builder yxejkub;
        public Drawable z3luKc;
        public fpqzll.MY3jR zDWsfFRp;
        public l2hxr7s.N1vNRFSd zPJpxWz;

        public MY3jR(Context context) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = coil.util.HicDZW.aXYSYCVY();
            this.eLbhX59K = null;
            this.zDWsfFRp = null;
            this.ivfTYNl = null;
            this.osx7Pl0E = null;
            this.dUI84 = null;
            this.oZ7qYn = null;
            if (Build.VERSION.SDK_INT >= 26) {
                this.rjljd6i = null;
            }
            this.zPJpxWz = null;
            this.qLLw0g = null;
            this.q1ORKN = null;
            this.uTIfLNK0 = CollectionsKt.emptyList();
            this.uYRSwDm = null;
            this.yxejkub = null;
            this.mTWLV = null;
            this.rJCQt16 = true;
            this.jAM6dcNA = null;
            this.rtsRj = null;
            this.oyaOvpOs = true;
            this.n84TFkA9 = null;
            this.bsO5Vo = null;
            this.sMxPLer = null;
            this.c1pvtY = null;
            this.eImdmIyv = null;
            this.mK94T = null;
            this.eTQUrp = null;
            this.nyeBEo = null;
            this.wtGiK9b = null;
            this.jdF33N = null;
            this.gA0EO = null;
            this.fk0tr = null;
            this.z3luKc = null;
            this.egsKh = null;
            this.ceTXybVl = null;
            this.d3penA = null;
            this.f4bPf = null;
            this.myMyVU = null;
            this.sgXstV = null;
            this.ydGaB1bU = null;
            this.aNB31q = null;
        }

        public final MY3jR aXYSYCVY(Object obj) {
            this.eLbhX59K = obj;
            return this;
        }

        public final void dUI84() {
            this.sgXstV = null;
            this.ydGaB1bU = null;
            this.aNB31q = null;
        }

        public final MY3jR eLbhX59K(coil.decode.HicDZW.MY3jR mY3jR) {
            this.q1ORKN = mY3jR;
            return this;
        }

        public final W7Cnq5 eszJ2B0a() {
            Context context = this.eszJ2B0a;
            Object obj = this.eLbhX59K;
            if (obj == null) {
                obj = HicDZW.eszJ2B0a;
            }
            Object obj2 = obj;
            fpqzll.MY3jR mY3jR = this.zDWsfFRp;
            AAnYcst aAnYcst = this.ivfTYNl;
            MemoryCache.Key key = this.osx7Pl0E;
            String str = this.dUI84;
            Bitmap.Config configELbhX59K = this.oZ7qYn;
            if (configELbhX59K == null) {
                configELbhX59K = this.aXYSYCVY.eLbhX59K();
            }
            Bitmap.Config config = configELbhX59K;
            ColorSpace colorSpace = this.rjljd6i;
            l2hxr7s.N1vNRFSd n1vNRFSdUTIfLNK0 = this.zPJpxWz;
            if (n1vNRFSdUTIfLNK0 == null) {
                n1vNRFSdUTIfLNK0 = this.aXYSYCVY.uTIfLNK0();
            }
            l2hxr7s.N1vNRFSd n1vNRFSd = n1vNRFSdUTIfLNK0;
            Pair pair = this.qLLw0g;
            coil.decode.HicDZW.MY3jR mY3jR2 = this.q1ORKN;
            List list = this.uTIfLNK0;
            t9uusaj.AAnYcst.MY3jR mY3jRYxejkub = this.uYRSwDm;
            if (mY3jRYxejkub == null) {
                mY3jRYxejkub = this.aXYSYCVY.yxejkub();
            }
            t9uusaj.AAnYcst.MY3jR mY3jR3 = mY3jRYxejkub;
            Headers.Builder builder = this.yxejkub;
            Headers headersSMxPLer = coil.util.Lx1jI.sMxPLer(builder != null ? builder.build() : null);
            Map map = this.mTWLV;
            Gyx10a gyx10aBsO5Vo = coil.util.Lx1jI.bsO5Vo(map != null ? Gyx10a.aXYSYCVY.eszJ2B0a(map) : null);
            boolean z10 = this.rJCQt16;
            Boolean bool = this.jAM6dcNA;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : this.aXYSYCVY.eszJ2B0a();
            Boolean bool2 = this.rtsRj;
            boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : this.aXYSYCVY.aXYSYCVY();
            boolean z11 = this.oyaOvpOs;
            azd8af.AAnYcst aAnYcstZPJpxWz = this.n84TFkA9;
            if (aAnYcstZPJpxWz == null) {
                aAnYcstZPJpxWz = this.aXYSYCVY.zPJpxWz();
            }
            azd8af.AAnYcst aAnYcst2 = aAnYcstZPJpxWz;
            azd8af.AAnYcst aAnYcstIvfTYNl = this.bsO5Vo;
            if (aAnYcstIvfTYNl == null) {
                aAnYcstIvfTYNl = this.aXYSYCVY.ivfTYNl();
            }
            azd8af.AAnYcst aAnYcst3 = aAnYcstIvfTYNl;
            azd8af.AAnYcst aAnYcstQLLw0g = this.sMxPLer;
            if (aAnYcstQLLw0g == null) {
                aAnYcstQLLw0g = this.aXYSYCVY.qLLw0g();
            }
            azd8af.AAnYcst aAnYcst4 = aAnYcstQLLw0g;
            UjGBKKw ujGBKKwRjljd6i = this.c1pvtY;
            if (ujGBKKwRjljd6i == null) {
                ujGBKKwRjljd6i = this.aXYSYCVY.rjljd6i();
            }
            UjGBKKw ujGBKKw = ujGBKKwRjljd6i;
            UjGBKKw ujGBKKwOZ7qYn = this.eImdmIyv;
            if (ujGBKKwOZ7qYn == null) {
                ujGBKKwOZ7qYn = this.aXYSYCVY.oZ7qYn();
            }
            UjGBKKw ujGBKKw2 = ujGBKKwOZ7qYn;
            UjGBKKw ujGBKKwZDWsfFRp = this.mK94T;
            if (ujGBKKwZDWsfFRp == null) {
                ujGBKKwZDWsfFRp = this.aXYSYCVY.zDWsfFRp();
            }
            UjGBKKw ujGBKKw3 = ujGBKKwZDWsfFRp;
            UjGBKKw ujGBKKwUYRSwDm = this.eTQUrp;
            if (ujGBKKwUYRSwDm == null) {
                ujGBKKwUYRSwDm = this.aXYSYCVY.uYRSwDm();
            }
            UjGBKKw ujGBKKw4 = ujGBKKwUYRSwDm;
            androidx.lifecycle.VI3TfJlk vI3TfJlkOZ7qYn = this.d3penA;
            if (vI3TfJlkOZ7qYn == null && (vI3TfJlkOZ7qYn = this.sgXstV) == null) {
                vI3TfJlkOZ7qYn = oZ7qYn();
            }
            androidx.lifecycle.VI3TfJlk vI3TfJlk = vI3TfJlkOZ7qYn;
            l2hxr7s.HicDZW hicDZWZPJpxWz = this.f4bPf;
            if (hicDZWZPJpxWz == null && (hicDZWZPJpxWz = this.ydGaB1bU) == null) {
                hicDZWZPJpxWz = zPJpxWz();
            }
            l2hxr7s.HicDZW hicDZW = hicDZWZPJpxWz;
            l2hxr7s.W7Cnq5 w7Cnq5Rjljd6i = this.myMyVU;
            if (w7Cnq5Rjljd6i == null && (w7Cnq5Rjljd6i = this.aNB31q) == null) {
                w7Cnq5Rjljd6i = rjljd6i();
            }
            l2hxr7s.W7Cnq5 w7Cnq5 = w7Cnq5Rjljd6i;
            Bv3FS.MY3jR mY3jR4 = this.nyeBEo;
            return new W7Cnq5(context, obj2, mY3jR, aAnYcst, key, str, config, colorSpace, n1vNRFSd, pair, mY3jR2, list, mY3jR3, headersSMxPLer, gyx10aBsO5Vo, z10, zBooleanValue, zBooleanValue2, z11, aAnYcst2, aAnYcst3, aAnYcst4, ujGBKKw, ujGBKKw2, ujGBKKw3, ujGBKKw4, vI3TfJlk, hicDZW, w7Cnq5, coil.util.Lx1jI.n84TFkA9(mY3jR4 != null ? mY3jR4.eszJ2B0a() : null), this.wtGiK9b, this.jdF33N, this.gA0EO, this.fk0tr, this.z3luKc, this.egsKh, this.ceTXybVl, new LNd998w(this.d3penA, this.f4bPf, this.myMyVU, this.c1pvtY, this.eImdmIyv, this.mK94T, this.eTQUrp, this.uYRSwDm, this.zPJpxWz, this.oZ7qYn, this.jAM6dcNA, this.rtsRj, this.n84TFkA9, this.bsO5Vo, this.sMxPLer), this.aXYSYCVY, null);
        }

        public final MY3jR ivfTYNl(l2hxr7s.N1vNRFSd n1vNRFSd) {
            this.zPJpxWz = n1vNRFSd;
            return this;
        }

        public final androidx.lifecycle.VI3TfJlk oZ7qYn() {
            androidx.lifecycle.VI3TfJlk vI3TfJlkELbhX59K = coil.util.LNd998w.eLbhX59K(this.eszJ2B0a);
            return vI3TfJlkELbhX59K == null ? XbU7b.aXYSYCVY : vI3TfJlkELbhX59K;
        }

        public final void osx7Pl0E() {
            this.aNB31q = null;
        }

        public final MY3jR q1ORKN(l2hxr7s.HicDZW hicDZW) {
            this.f4bPf = hicDZW;
            dUI84();
            return this;
        }

        public final MY3jR qLLw0g(l2hxr7s.W7Cnq5 w7Cnq5) {
            this.myMyVU = w7Cnq5;
            return this;
        }

        public final l2hxr7s.W7Cnq5 rjljd6i() {
            View view;
            l2hxr7s.HicDZW hicDZW = this.f4bPf;
            View view2 = null;
            l2hxr7s.Lx1jI lx1jI = hicDZW instanceof l2hxr7s.Lx1jI ? (l2hxr7s.Lx1jI) hicDZW : null;
            if (lx1jI != null && (view = lx1jI.getView()) != null) {
                view2 = view;
            }
            return view2 instanceof ImageView ? coil.util.Lx1jI.uTIfLNK0((ImageView) view2) : l2hxr7s.W7Cnq5.FIT;
        }

        public final MY3jR uTIfLNK0(fpqzll.MY3jR mY3jR) {
            this.zDWsfFRp = mY3jR;
            dUI84();
            return this;
        }

        public final MY3jR zDWsfFRp(RFQ3AA8 rfq3aa8) {
            this.aXYSYCVY = rfq3aa8;
            osx7Pl0E();
            return this;
        }

        public final l2hxr7s.HicDZW zPJpxWz() {
            return new l2hxr7s.LNd998w(this.eszJ2B0a);
        }

        public MY3jR(W7Cnq5 w7Cnq5, Context context) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = w7Cnq5.mTWLV();
            this.eLbhX59K = w7Cnq5.uTIfLNK0();
            this.zDWsfFRp = w7Cnq5.sgXstV();
            this.ivfTYNl = w7Cnq5.eTQUrp();
            this.osx7Pl0E = w7Cnq5.nyeBEo();
            this.dUI84 = w7Cnq5.jAM6dcNA();
            this.oZ7qYn = w7Cnq5.rJCQt16().eLbhX59K();
            if (Build.VERSION.SDK_INT >= 26) {
                this.rjljd6i = w7Cnq5.qLLw0g();
            }
            this.zPJpxWz = w7Cnq5.rJCQt16().qLLw0g();
            this.qLLw0g = w7Cnq5.sMxPLer();
            this.q1ORKN = w7Cnq5.yxejkub();
            this.uTIfLNK0 = w7Cnq5.aNB31q();
            this.uYRSwDm = w7Cnq5.rJCQt16().yxejkub();
            this.yxejkub = w7Cnq5.c1pvtY().newBuilder();
            this.mTWLV = MapsKt.toMutableMap(w7Cnq5.myMyVU().eszJ2B0a());
            this.rJCQt16 = w7Cnq5.dUI84();
            this.jAM6dcNA = w7Cnq5.rJCQt16().eszJ2B0a();
            this.rtsRj = w7Cnq5.rJCQt16().aXYSYCVY();
            this.oyaOvpOs = w7Cnq5.ceTXybVl();
            this.n84TFkA9 = w7Cnq5.rJCQt16().rjljd6i();
            this.bsO5Vo = w7Cnq5.rJCQt16().ivfTYNl();
            this.sMxPLer = w7Cnq5.rJCQt16().zPJpxWz();
            this.c1pvtY = w7Cnq5.rJCQt16().dUI84();
            this.eImdmIyv = w7Cnq5.rJCQt16().osx7Pl0E();
            this.mK94T = w7Cnq5.rJCQt16().zDWsfFRp();
            this.eTQUrp = w7Cnq5.rJCQt16().uYRSwDm();
            this.nyeBEo = w7Cnq5.gA0EO().dUI84();
            this.wtGiK9b = w7Cnq5.z3luKc();
            this.jdF33N = w7Cnq5.fk0tr;
            this.gA0EO = w7Cnq5.z3luKc;
            this.fk0tr = w7Cnq5.egsKh;
            this.z3luKc = w7Cnq5.ceTXybVl;
            this.egsKh = w7Cnq5.d3penA;
            this.ceTXybVl = w7Cnq5.f4bPf;
            this.d3penA = w7Cnq5.rJCQt16().oZ7qYn();
            this.f4bPf = w7Cnq5.rJCQt16().uTIfLNK0();
            this.myMyVU = w7Cnq5.rJCQt16().q1ORKN();
            if (w7Cnq5.q1ORKN() == context) {
                this.sgXstV = w7Cnq5.mK94T();
                this.ydGaB1bU = w7Cnq5.f4bPf();
                this.aNB31q = w7Cnq5.d3penA();
            } else {
                this.sgXstV = null;
                this.ydGaB1bU = null;
                this.aNB31q = null;
            }
        }
    }
}
