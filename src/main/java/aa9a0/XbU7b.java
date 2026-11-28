package aa9a0;

import android.content.Context;
import coil3.util.GMtmhHQ;
import com.paytm.network.utils.RedirectTrail;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public final Object aXYSYCVY;
    public final bk1xwvoq.N1vNRFSd bsO5Vo;
    public final coil3.Bv3FS c1pvtY;
    public final String dUI84;
    public final RFQ3AA8 eImdmIyv;
    public final a0pnrl77.MY3jR eLbhX59K;
    public final Context eszJ2B0a;
    public final String ivfTYNl;
    public final Function1 jAM6dcNA;
    public final AAnYcst mK94T;
    public final aa9a0.RFQ3AA8 mTWLV;
    public final bk1xwvoq.GU39Hcg n84TFkA9;
    public final p090cr.Bv3FS oZ7qYn;
    public final Map osx7Pl0E;
    public final Function1 oyaOvpOs;
    public final CoroutineContext q1ORKN;
    public final CoroutineContext qLLw0g;
    public final b0p387t.LNd998w.AAnYcst rJCQt16;
    public final Pair rjljd6i;
    public final Function1 rtsRj;
    public final bk1xwvoq.RFQ3AA8 sMxPLer;
    public final CoroutineContext uTIfLNK0;
    public final aa9a0.RFQ3AA8 uYRSwDm;
    public final aa9a0.RFQ3AA8 yxejkub;
    public final LNd998w zDWsfFRp;
    public final coil3.decode.HicDZW.MY3jR zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void aXYSYCVY(XbU7b xbU7b, N1vNRFSd n1vNRFSd);

        void eLbhX59K(XbU7b xbU7b);

        void eszJ2B0a(XbU7b xbU7b, NUIvmoc nUIvmoc);

        void zDWsfFRp(XbU7b xbU7b);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final CoroutineContext aXYSYCVY;
        public final aa9a0.RFQ3AA8 dUI84;
        public final CoroutineContext eLbhX59K;
        public final p090cr.Bv3FS eszJ2B0a;
        public final aa9a0.RFQ3AA8 ivfTYNl;
        public final Function1 oZ7qYn;
        public final aa9a0.RFQ3AA8 osx7Pl0E;
        public final bk1xwvoq.N1vNRFSd q1ORKN;
        public final bk1xwvoq.GU39Hcg qLLw0g;
        public final Function1 rjljd6i;
        public final bk1xwvoq.RFQ3AA8 uTIfLNK0;
        public final CoroutineContext zDWsfFRp;
        public final Function1 zPJpxWz;

        public RFQ3AA8(p090cr.Bv3FS bv3FS, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, aa9a0.RFQ3AA8 rfq3aa8, aa9a0.RFQ3AA8 rfq3aa9, aa9a0.RFQ3AA8 rfq3aa10, Function1 function1, Function1 function2, Function1 function3, bk1xwvoq.GU39Hcg gU39Hcg, bk1xwvoq.N1vNRFSd n1vNRFSd, bk1xwvoq.RFQ3AA8 rfq3aa11) {
            this.eszJ2B0a = bv3FS;
            this.aXYSYCVY = coroutineContext;
            this.eLbhX59K = coroutineContext2;
            this.zDWsfFRp = coroutineContext3;
            this.ivfTYNl = rfq3aa8;
            this.osx7Pl0E = rfq3aa9;
            this.dUI84 = rfq3aa10;
            this.oZ7qYn = function1;
            this.rjljd6i = function2;
            this.zPJpxWz = function3;
            this.qLLw0g = gU39Hcg;
            this.q1ORKN = n1vNRFSd;
            this.uTIfLNK0 = rfq3aa11;
        }

        public final aa9a0.RFQ3AA8 aXYSYCVY() {
            return this.osx7Pl0E;
        }

        public final CoroutineContext dUI84() {
            return this.aXYSYCVY;
        }

        public final Function1 eLbhX59K() {
            return this.rjljd6i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp) && this.ivfTYNl == rfq3aa8.ivfTYNl && this.osx7Pl0E == rfq3aa8.osx7Pl0E && this.dUI84 == rfq3aa8.dUI84 && Intrinsics.areEqual(this.oZ7qYn, rfq3aa8.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, rfq3aa8.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, rfq3aa8.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, rfq3aa8.qLLw0g) && this.q1ORKN == rfq3aa8.q1ORKN && this.uTIfLNK0 == rfq3aa8.uTIfLNK0;
        }

        public final CoroutineContext eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            p090cr.Bv3FS bv3FS = this.eszJ2B0a;
            int iHashCode = (bv3FS == null ? 0 : bv3FS.hashCode()) * 31;
            CoroutineContext coroutineContext = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (coroutineContext == null ? 0 : coroutineContext.hashCode())) * 31;
            CoroutineContext coroutineContext2 = this.eLbhX59K;
            int iHashCode3 = (iHashCode2 + (coroutineContext2 == null ? 0 : coroutineContext2.hashCode())) * 31;
            CoroutineContext coroutineContext3 = this.zDWsfFRp;
            int iHashCode4 = (iHashCode3 + (coroutineContext3 == null ? 0 : coroutineContext3.hashCode())) * 31;
            aa9a0.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
            int iHashCode5 = (iHashCode4 + (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 31;
            aa9a0.RFQ3AA8 rfq3aa9 = this.osx7Pl0E;
            int iHashCode6 = (iHashCode5 + (rfq3aa9 == null ? 0 : rfq3aa9.hashCode())) * 31;
            aa9a0.RFQ3AA8 rfq3aa10 = this.dUI84;
            int iHashCode7 = (iHashCode6 + (rfq3aa10 == null ? 0 : rfq3aa10.hashCode())) * 31;
            Function1 function1 = this.oZ7qYn;
            int iHashCode8 = (iHashCode7 + (function1 == null ? 0 : function1.hashCode())) * 31;
            Function1 function2 = this.rjljd6i;
            int iHashCode9 = (iHashCode8 + (function2 == null ? 0 : function2.hashCode())) * 31;
            Function1 function3 = this.zPJpxWz;
            int iHashCode10 = (iHashCode9 + (function3 == null ? 0 : function3.hashCode())) * 31;
            bk1xwvoq.GU39Hcg gU39Hcg = this.qLLw0g;
            int iHashCode11 = (iHashCode10 + (gU39Hcg == null ? 0 : gU39Hcg.hashCode())) * 31;
            bk1xwvoq.N1vNRFSd n1vNRFSd = this.q1ORKN;
            int iHashCode12 = (iHashCode11 + (n1vNRFSd == null ? 0 : n1vNRFSd.hashCode())) * 31;
            bk1xwvoq.RFQ3AA8 rfq3aa11 = this.uTIfLNK0;
            return iHashCode12 + (rfq3aa11 != null ? rfq3aa11.hashCode() : 0);
        }

        public final CoroutineContext ivfTYNl() {
            return this.eLbhX59K;
        }

        public final aa9a0.RFQ3AA8 oZ7qYn() {
            return this.ivfTYNl;
        }

        public final p090cr.Bv3FS osx7Pl0E() {
            return this.eszJ2B0a;
        }

        public final bk1xwvoq.N1vNRFSd q1ORKN() {
            return this.q1ORKN;
        }

        public final bk1xwvoq.RFQ3AA8 qLLw0g() {
            return this.uTIfLNK0;
        }

        public final aa9a0.RFQ3AA8 rjljd6i() {
            return this.dUI84;
        }

        public String toString() {
            return "Defined(fileSystem=" + this.eszJ2B0a + ", interceptorCoroutineContext=" + this.aXYSYCVY + ", fetcherCoroutineContext=" + this.eLbhX59K + ", decoderCoroutineContext=" + this.zDWsfFRp + ", memoryCachePolicy=" + this.ivfTYNl + ", diskCachePolicy=" + this.osx7Pl0E + ", networkCachePolicy=" + this.dUI84 + ", placeholderFactory=" + this.oZ7qYn + ", errorFactory=" + this.rjljd6i + ", fallbackFactory=" + this.zPJpxWz + ", sizeResolver=" + this.qLLw0g + ", scale=" + this.q1ORKN + ", precision=" + this.uTIfLNK0 + ')';
        }

        public final bk1xwvoq.GU39Hcg uTIfLNK0() {
            return this.qLLw0g;
        }

        public final Function1 zDWsfFRp() {
            return this.zPJpxWz;
        }

        public final Function1 zPJpxWz() {
            return this.oZ7qYn;
        }
    }

    public /* synthetic */ XbU7b(Context context, Object obj, a0pnrl77.MY3jR mY3jR, LNd998w lNd998w, String str, Map map, String str2, p090cr.Bv3FS bv3FS, Pair pair, coil3.decode.HicDZW.MY3jR mY3jR2, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, aa9a0.RFQ3AA8 rfq3aa8, aa9a0.RFQ3AA8 rfq3aa9, aa9a0.RFQ3AA8 rfq3aa10, b0p387t.LNd998w.AAnYcst aAnYcst, Function1 function1, Function1 function2, Function1 function3, bk1xwvoq.GU39Hcg gU39Hcg, bk1xwvoq.N1vNRFSd n1vNRFSd, bk1xwvoq.RFQ3AA8 rfq3aa11, coil3.Bv3FS bv3FS2, RFQ3AA8 rfq3aa12, AAnYcst aAnYcst2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, mY3jR, lNd998w, str, map, str2, bv3FS, pair, mY3jR2, coroutineContext, coroutineContext2, coroutineContext3, rfq3aa8, rfq3aa9, rfq3aa10, aAnYcst, function1, function2, function3, gU39Hcg, n1vNRFSd, rfq3aa11, bv3FS2, rfq3aa12, aAnYcst2);
    }

    public static /* synthetic */ MY3jR eTQUrp(XbU7b xbU7b, Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = xbU7b.eszJ2B0a;
        }
        return xbU7b.mK94T(context);
    }

    public final coil3.SFMiYa aXYSYCVY() {
        coil3.SFMiYa sFMiYa = (coil3.SFMiYa) this.oyaOvpOs.invoke(this);
        return sFMiYa == null ? (coil3.SFMiYa) this.mK94T.dUI84().invoke(this) : sFMiYa;
    }

    public final bk1xwvoq.RFQ3AA8 bsO5Vo() {
        return this.sMxPLer;
    }

    public final bk1xwvoq.GU39Hcg c1pvtY() {
        return this.n84TFkA9;
    }

    public final AAnYcst dUI84() {
        return this.mK94T;
    }

    public final a0pnrl77.MY3jR eImdmIyv() {
        return this.eLbhX59K;
    }

    public final Context eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, xbU7b.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, xbU7b.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, xbU7b.dUI84) && Intrinsics.areEqual(this.oZ7qYn, xbU7b.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, xbU7b.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, xbU7b.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, xbU7b.qLLw0g) && Intrinsics.areEqual(this.q1ORKN, xbU7b.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, xbU7b.uTIfLNK0) && this.uYRSwDm == xbU7b.uYRSwDm && this.yxejkub == xbU7b.yxejkub && this.mTWLV == xbU7b.mTWLV && Intrinsics.areEqual(this.rJCQt16, xbU7b.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, xbU7b.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, xbU7b.rtsRj) && Intrinsics.areEqual(this.oyaOvpOs, xbU7b.oyaOvpOs) && Intrinsics.areEqual(this.n84TFkA9, xbU7b.n84TFkA9) && this.bsO5Vo == xbU7b.bsO5Vo && this.sMxPLer == xbU7b.sMxPLer && Intrinsics.areEqual(this.c1pvtY, xbU7b.c1pvtY) && Intrinsics.areEqual(this.eImdmIyv, xbU7b.eImdmIyv) && Intrinsics.areEqual(this.mK94T, xbU7b.mK94T);
    }

    public final coil3.SFMiYa eszJ2B0a() {
        coil3.SFMiYa sFMiYa = (coil3.SFMiYa) this.rtsRj.invoke(this);
        return sFMiYa == null ? (coil3.SFMiYa) this.mK94T.ivfTYNl().invoke(this) : sFMiYa;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        a0pnrl77.MY3jR mY3jR = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        LNd998w lNd998w = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (lNd998w == null ? 0 : lNd998w.hashCode())) * 31;
        String str = this.ivfTYNl;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.osx7Pl0E.hashCode()) * 31;
        String str2 = this.dUI84;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.oZ7qYn.hashCode()) * 31;
        Pair pair = this.rjljd6i;
        int iHashCode6 = (iHashCode5 + (pair == null ? 0 : pair.hashCode())) * 31;
        coil3.decode.HicDZW.MY3jR mY3jR2 = this.zPJpxWz;
        int iHashCode7 = (((((((((((((iHashCode6 + (mY3jR2 == null ? 0 : mY3jR2.hashCode())) * 31) + this.qLLw0g.hashCode()) * 31) + this.q1ORKN.hashCode()) * 31) + this.uTIfLNK0.hashCode()) * 31) + this.uYRSwDm.hashCode()) * 31) + this.yxejkub.hashCode()) * 31) + this.mTWLV.hashCode()) * 31;
        b0p387t.LNd998w.AAnYcst aAnYcst = this.rJCQt16;
        return ((((((((((((((((((iHashCode7 + (aAnYcst != null ? aAnYcst.hashCode() : 0)) * 31) + this.jAM6dcNA.hashCode()) * 31) + this.rtsRj.hashCode()) * 31) + this.oyaOvpOs.hashCode()) * 31) + this.n84TFkA9.hashCode()) * 31) + this.bsO5Vo.hashCode()) * 31) + this.sMxPLer.hashCode()) * 31) + this.c1pvtY.hashCode()) * 31) + this.eImdmIyv.hashCode()) * 31) + this.mK94T.hashCode();
    }

    public final CoroutineContext ivfTYNl() {
        return this.uTIfLNK0;
    }

    public final Map jAM6dcNA() {
        return this.osx7Pl0E;
    }

    public final MY3jR mK94T(Context context) {
        return new MY3jR(this, context);
    }

    public final LNd998w mTWLV() {
        return this.zDWsfFRp;
    }

    public final b0p387t.LNd998w.AAnYcst n84TFkA9() {
        return this.rJCQt16;
    }

    public final coil3.SFMiYa nyeBEo() {
        coil3.SFMiYa sFMiYa = (coil3.SFMiYa) this.jAM6dcNA.invoke(this);
        return sFMiYa == null ? (coil3.SFMiYa) this.mK94T.uTIfLNK0().invoke(this) : sFMiYa;
    }

    public final RFQ3AA8 oZ7qYn() {
        return this.eImdmIyv;
    }

    public final coil3.decode.HicDZW.MY3jR osx7Pl0E() {
        return this.zPJpxWz;
    }

    public final aa9a0.RFQ3AA8 oyaOvpOs() {
        return this.mTWLV;
    }

    public final CoroutineContext q1ORKN() {
        return this.q1ORKN;
    }

    public final coil3.Bv3FS qLLw0g() {
        return this.c1pvtY;
    }

    public final String rJCQt16() {
        return this.ivfTYNl;
    }

    public final String rjljd6i() {
        return this.dUI84;
    }

    public final aa9a0.RFQ3AA8 rtsRj() {
        return this.uYRSwDm;
    }

    public final bk1xwvoq.N1vNRFSd sMxPLer() {
        return this.bsO5Vo;
    }

    public String toString() {
        return "ImageRequest(context=" + this.eszJ2B0a + ", data=" + this.aXYSYCVY + ", target=" + this.eLbhX59K + ", listener=" + this.zDWsfFRp + ", memoryCacheKey=" + this.ivfTYNl + ", memoryCacheKeyExtras=" + this.osx7Pl0E + ", diskCacheKey=" + this.dUI84 + ", fileSystem=" + this.oZ7qYn + ", fetcherFactory=" + this.rjljd6i + ", decoderFactory=" + this.zPJpxWz + ", interceptorCoroutineContext=" + this.qLLw0g + ", fetcherCoroutineContext=" + this.q1ORKN + ", decoderCoroutineContext=" + this.uTIfLNK0 + ", memoryCachePolicy=" + this.uYRSwDm + ", diskCachePolicy=" + this.yxejkub + ", networkCachePolicy=" + this.mTWLV + ", placeholderMemoryCacheKey=" + this.rJCQt16 + ", placeholderFactory=" + this.jAM6dcNA + ", errorFactory=" + this.rtsRj + ", fallbackFactory=" + this.oyaOvpOs + ", sizeResolver=" + this.n84TFkA9 + ", scale=" + this.bsO5Vo + ", precision=" + this.sMxPLer + ", extras=" + this.c1pvtY + ", defined=" + this.eImdmIyv + ", defaults=" + this.mK94T + ')';
    }

    public final Pair uTIfLNK0() {
        return this.rjljd6i;
    }

    public final p090cr.Bv3FS uYRSwDm() {
        return this.oZ7qYn;
    }

    public final CoroutineContext yxejkub() {
        return this.qLLw0g;
    }

    public final Object zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public final aa9a0.RFQ3AA8 zPJpxWz() {
        return this.yxejkub;
    }

    public XbU7b(Context context, Object obj, a0pnrl77.MY3jR mY3jR, LNd998w lNd998w, String str, Map map, String str2, p090cr.Bv3FS bv3FS, Pair pair, coil3.decode.HicDZW.MY3jR mY3jR2, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, aa9a0.RFQ3AA8 rfq3aa8, aa9a0.RFQ3AA8 rfq3aa9, aa9a0.RFQ3AA8 rfq3aa10, b0p387t.LNd998w.AAnYcst aAnYcst, Function1 function1, Function1 function2, Function1 function3, bk1xwvoq.GU39Hcg gU39Hcg, bk1xwvoq.N1vNRFSd n1vNRFSd, bk1xwvoq.RFQ3AA8 rfq3aa11, coil3.Bv3FS bv3FS2, RFQ3AA8 rfq3aa12, AAnYcst aAnYcst2) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = obj;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = lNd998w;
        this.ivfTYNl = str;
        this.osx7Pl0E = map;
        this.dUI84 = str2;
        this.oZ7qYn = bv3FS;
        this.rjljd6i = pair;
        this.zPJpxWz = mY3jR2;
        this.qLLw0g = coroutineContext;
        this.q1ORKN = coroutineContext2;
        this.uTIfLNK0 = coroutineContext3;
        this.uYRSwDm = rfq3aa8;
        this.yxejkub = rfq3aa9;
        this.mTWLV = rfq3aa10;
        this.rJCQt16 = aAnYcst;
        this.jAM6dcNA = function1;
        this.rtsRj = function2;
        this.oyaOvpOs = function3;
        this.n84TFkA9 = gU39Hcg;
        this.bsO5Vo = n1vNRFSd;
        this.sMxPLer = rfq3aa11;
        this.c1pvtY = bv3FS2;
        this.eImdmIyv = rfq3aa12;
        this.mK94T = aAnYcst2;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final CoroutineContext aXYSYCVY;
        public final aa9a0.RFQ3AA8 dUI84;
        public final CoroutineContext eLbhX59K;
        public final p090cr.Bv3FS eszJ2B0a;
        public final aa9a0.RFQ3AA8 ivfTYNl;
        public final Function1 oZ7qYn;
        public final aa9a0.RFQ3AA8 osx7Pl0E;
        public final bk1xwvoq.N1vNRFSd q1ORKN;
        public final bk1xwvoq.GU39Hcg qLLw0g;
        public final Function1 rjljd6i;
        public final bk1xwvoq.RFQ3AA8 uTIfLNK0;
        public final coil3.Bv3FS uYRSwDm;
        public final CoroutineContext zDWsfFRp;
        public final Function1 zPJpxWz;
        public static final MY3jR yxejkub = new MY3jR(null);
        public static final AAnYcst mTWLV = new AAnYcst(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public MY3jR() {
            }
        }

        public AAnYcst(p090cr.Bv3FS bv3FS, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, aa9a0.RFQ3AA8 rfq3aa8, aa9a0.RFQ3AA8 rfq3aa9, aa9a0.RFQ3AA8 rfq3aa10, Function1 function1, Function1 function2, Function1 function3, bk1xwvoq.GU39Hcg gU39Hcg, bk1xwvoq.N1vNRFSd n1vNRFSd, bk1xwvoq.RFQ3AA8 rfq3aa11, coil3.Bv3FS bv3FS2) {
            this.eszJ2B0a = bv3FS;
            this.aXYSYCVY = coroutineContext;
            this.eLbhX59K = coroutineContext2;
            this.zDWsfFRp = coroutineContext3;
            this.ivfTYNl = rfq3aa8;
            this.osx7Pl0E = rfq3aa9;
            this.dUI84 = rfq3aa10;
            this.oZ7qYn = function1;
            this.rjljd6i = function2;
            this.zPJpxWz = function3;
            this.qLLw0g = gU39Hcg;
            this.q1ORKN = n1vNRFSd;
            this.uTIfLNK0 = rfq3aa11;
            this.uYRSwDm = bv3FS2;
        }

        public final Function1 dUI84() {
            return this.zPJpxWz;
        }

        public final CoroutineContext eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && this.ivfTYNl == aAnYcst.ivfTYNl && this.osx7Pl0E == aAnYcst.osx7Pl0E && this.dUI84 == aAnYcst.dUI84 && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, aAnYcst.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, aAnYcst.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, aAnYcst.qLLw0g) && this.q1ORKN == aAnYcst.q1ORKN && this.uTIfLNK0 == aAnYcst.uTIfLNK0 && Intrinsics.areEqual(this.uYRSwDm, aAnYcst.uYRSwDm);
        }

        public final AAnYcst eszJ2B0a(p090cr.Bv3FS bv3FS, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, aa9a0.RFQ3AA8 rfq3aa8, aa9a0.RFQ3AA8 rfq3aa9, aa9a0.RFQ3AA8 rfq3aa10, Function1 function1, Function1 function2, Function1 function3, bk1xwvoq.GU39Hcg gU39Hcg, bk1xwvoq.N1vNRFSd n1vNRFSd, bk1xwvoq.RFQ3AA8 rfq3aa11, coil3.Bv3FS bv3FS2) {
            return new AAnYcst(bv3FS, coroutineContext, coroutineContext2, coroutineContext3, rfq3aa8, rfq3aa9, rfq3aa10, function1, function2, function3, gU39Hcg, n1vNRFSd, rfq3aa11, bv3FS2);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31) + this.oZ7qYn.hashCode()) * 31) + this.rjljd6i.hashCode()) * 31) + this.zPJpxWz.hashCode()) * 31) + this.qLLw0g.hashCode()) * 31) + this.q1ORKN.hashCode()) * 31) + this.uTIfLNK0.hashCode()) * 31) + this.uYRSwDm.hashCode();
        }

        public final Function1 ivfTYNl() {
            return this.rjljd6i;
        }

        public final bk1xwvoq.GU39Hcg mTWLV() {
            return this.qLLw0g;
        }

        public final CoroutineContext oZ7qYn() {
            return this.eLbhX59K;
        }

        public final coil3.Bv3FS osx7Pl0E() {
            return this.uYRSwDm;
        }

        public final aa9a0.RFQ3AA8 q1ORKN() {
            return this.dUI84;
        }

        public final aa9a0.RFQ3AA8 qLLw0g() {
            return this.ivfTYNl;
        }

        public final p090cr.Bv3FS rjljd6i() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "Defaults(fileSystem=" + this.eszJ2B0a + ", interceptorCoroutineContext=" + this.aXYSYCVY + ", fetcherCoroutineContext=" + this.eLbhX59K + ", decoderCoroutineContext=" + this.zDWsfFRp + ", memoryCachePolicy=" + this.ivfTYNl + ", diskCachePolicy=" + this.osx7Pl0E + ", networkCachePolicy=" + this.dUI84 + ", placeholderFactory=" + this.oZ7qYn + ", errorFactory=" + this.rjljd6i + ", fallbackFactory=" + this.zPJpxWz + ", sizeResolver=" + this.qLLw0g + ", scale=" + this.q1ORKN + ", precision=" + this.uTIfLNK0 + ", extras=" + this.uYRSwDm + ')';
        }

        public final Function1 uTIfLNK0() {
            return this.oZ7qYn;
        }

        public final bk1xwvoq.RFQ3AA8 uYRSwDm() {
            return this.uTIfLNK0;
        }

        public final bk1xwvoq.N1vNRFSd yxejkub() {
            return this.q1ORKN;
        }

        public final aa9a0.RFQ3AA8 zDWsfFRp() {
            return this.osx7Pl0E;
        }

        public final CoroutineContext zPJpxWz() {
            return this.aXYSYCVY;
        }

        public /* synthetic */ AAnYcst(p090cr.Bv3FS bv3FS, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, aa9a0.RFQ3AA8 rfq3aa8, aa9a0.RFQ3AA8 rfq3aa9, aa9a0.RFQ3AA8 rfq3aa10, Function1 function1, Function1 function2, Function1 function3, bk1xwvoq.GU39Hcg gU39Hcg, bk1xwvoq.N1vNRFSd n1vNRFSd, bk1xwvoq.RFQ3AA8 rfq3aa11, coil3.Bv3FS bv3FS2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? coil3.util.Bv3FS.eszJ2B0a() : bv3FS, (i10 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i10 & 4) != 0 ? coil3.util.N1vNRFSd.eszJ2B0a() : coroutineContext2, (i10 & 8) != 0 ? coil3.util.N1vNRFSd.eszJ2B0a() : coroutineContext3, (i10 & 16) != 0 ? aa9a0.RFQ3AA8.ENABLED : rfq3aa8, (i10 & 32) != 0 ? aa9a0.RFQ3AA8.ENABLED : rfq3aa9, (i10 & 64) != 0 ? aa9a0.RFQ3AA8.ENABLED : rfq3aa10, (i10 & 128) != 0 ? GMtmhHQ.qLLw0g() : function1, (i10 & 256) != 0 ? GMtmhHQ.qLLw0g() : function2, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? GMtmhHQ.qLLw0g() : function3, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? bk1xwvoq.GU39Hcg.eLbhX59K : gU39Hcg, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? bk1xwvoq.N1vNRFSd.FIT : n1vNRFSd, (i10 & 4096) != 0 ? bk1xwvoq.RFQ3AA8.EXACT : rfq3aa11, (i10 & 8192) != 0 ? coil3.Bv3FS.eLbhX59K : bv3FS2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public AAnYcst aXYSYCVY;
        public Function1 bsO5Vo;
        public bk1xwvoq.N1vNRFSd c1pvtY;
        public boolean dUI84;
        public bk1xwvoq.RFQ3AA8 eImdmIyv;
        public Object eLbhX59K;
        public final Context eszJ2B0a;
        public LNd998w ivfTYNl;
        public aa9a0.RFQ3AA8 jAM6dcNA;
        public Object mK94T;
        public aa9a0.RFQ3AA8 mTWLV;
        public Function1 n84TFkA9;
        public Object oZ7qYn;
        public String osx7Pl0E;
        public Function1 oyaOvpOs;
        public coil3.decode.HicDZW.MY3jR q1ORKN;
        public Pair qLLw0g;
        public aa9a0.RFQ3AA8 rJCQt16;
        public String rjljd6i;
        public b0p387t.LNd998w.AAnYcst rtsRj;
        public bk1xwvoq.GU39Hcg sMxPLer;
        public CoroutineContext uTIfLNK0;
        public CoroutineContext uYRSwDm;
        public CoroutineContext yxejkub;
        public a0pnrl77.MY3jR zDWsfFRp;
        public p090cr.Bv3FS zPJpxWz;

        public MY3jR(Context context) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = AAnYcst.mTWLV;
            this.eLbhX59K = null;
            this.zDWsfFRp = null;
            this.ivfTYNl = null;
            this.osx7Pl0E = null;
            this.oZ7qYn = MapsKt.emptyMap();
            this.rjljd6i = null;
            this.zPJpxWz = null;
            this.qLLw0g = null;
            this.q1ORKN = null;
            this.uTIfLNK0 = null;
            this.uYRSwDm = null;
            this.yxejkub = null;
            this.mTWLV = null;
            this.rJCQt16 = null;
            this.jAM6dcNA = null;
            this.rtsRj = null;
            this.oyaOvpOs = GMtmhHQ.qLLw0g();
            this.n84TFkA9 = GMtmhHQ.qLLw0g();
            this.bsO5Vo = GMtmhHQ.qLLw0g();
            this.sMxPLer = null;
            this.c1pvtY = null;
            this.eImdmIyv = null;
            this.mK94T = coil3.Bv3FS.eLbhX59K;
        }

        public final MY3jR aXYSYCVY(CoroutineContext coroutineContext) {
            this.uTIfLNK0 = coroutineContext;
            this.uYRSwDm = coroutineContext;
            this.yxejkub = coroutineContext;
            return this;
        }

        public final MY3jR dUI84(bk1xwvoq.N1vNRFSd n1vNRFSd) {
            this.c1pvtY = n1vNRFSd;
            return this;
        }

        public final MY3jR eLbhX59K(Object obj) {
            this.eLbhX59K = obj;
            return this;
        }

        public final XbU7b eszJ2B0a() {
            Map mapZDWsfFRp;
            coil3.Bv3FS bv3FSEszJ2B0a;
            Context context = this.eszJ2B0a;
            Object obj = this.eLbhX59K;
            if (obj == null) {
                obj = Lx1jI.eszJ2B0a;
            }
            Object obj2 = obj;
            a0pnrl77.MY3jR mY3jR = this.zDWsfFRp;
            LNd998w lNd998w = this.ivfTYNl;
            String str = this.osx7Pl0E;
            Object obj3 = this.oZ7qYn;
            if (Intrinsics.areEqual(obj3, Boolean.valueOf(this.dUI84))) {
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.MutableMap<*, *>");
                mapZDWsfFRp = coil3.util.RFQ3AA8.zDWsfFRp(TypeIntrinsics.asMutableMap(obj3));
            } else {
                if (!(obj3 instanceof Map)) {
                    throw new AssertionError();
                }
                mapZDWsfFRp = (Map) obj3;
            }
            Map map = mapZDWsfFRp;
            Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            String str2 = this.rjljd6i;
            p090cr.Bv3FS bv3FSRjljd6i = this.zPJpxWz;
            if (bv3FSRjljd6i == null) {
                bv3FSRjljd6i = this.aXYSYCVY.rjljd6i();
            }
            p090cr.Bv3FS bv3FS = bv3FSRjljd6i;
            Pair pair = this.qLLw0g;
            coil3.decode.HicDZW.MY3jR mY3jR2 = this.q1ORKN;
            aa9a0.RFQ3AA8 rfq3aa8QLLw0g = this.mTWLV;
            if (rfq3aa8QLLw0g == null) {
                rfq3aa8QLLw0g = this.aXYSYCVY.qLLw0g();
            }
            aa9a0.RFQ3AA8 rfq3aa8 = rfq3aa8QLLw0g;
            aa9a0.RFQ3AA8 rfq3aa8ZDWsfFRp = this.rJCQt16;
            if (rfq3aa8ZDWsfFRp == null) {
                rfq3aa8ZDWsfFRp = this.aXYSYCVY.zDWsfFRp();
            }
            aa9a0.RFQ3AA8 rfq3aa9 = rfq3aa8ZDWsfFRp;
            aa9a0.RFQ3AA8 rfq3aa8Q1ORKN = this.jAM6dcNA;
            if (rfq3aa8Q1ORKN == null) {
                rfq3aa8Q1ORKN = this.aXYSYCVY.q1ORKN();
            }
            aa9a0.RFQ3AA8 rfq3aa10 = rfq3aa8Q1ORKN;
            CoroutineContext coroutineContextZPJpxWz = this.uTIfLNK0;
            if (coroutineContextZPJpxWz == null) {
                coroutineContextZPJpxWz = this.aXYSYCVY.zPJpxWz();
            }
            CoroutineContext coroutineContext = coroutineContextZPJpxWz;
            CoroutineContext coroutineContextOZ7qYn = this.uYRSwDm;
            if (coroutineContextOZ7qYn == null) {
                coroutineContextOZ7qYn = this.aXYSYCVY.oZ7qYn();
            }
            CoroutineContext coroutineContext2 = coroutineContextOZ7qYn;
            CoroutineContext coroutineContextELbhX59K = this.yxejkub;
            if (coroutineContextELbhX59K == null) {
                coroutineContextELbhX59K = this.aXYSYCVY.eLbhX59K();
            }
            CoroutineContext coroutineContext3 = coroutineContextELbhX59K;
            b0p387t.LNd998w.AAnYcst aAnYcst = this.rtsRj;
            Function1 function1UTIfLNK0 = this.oyaOvpOs;
            if (function1UTIfLNK0 == null) {
                function1UTIfLNK0 = this.aXYSYCVY.uTIfLNK0();
            }
            Function1 function1 = function1UTIfLNK0;
            Function1 function1IvfTYNl = this.n84TFkA9;
            if (function1IvfTYNl == null) {
                function1IvfTYNl = this.aXYSYCVY.ivfTYNl();
            }
            Function1 function2 = function1IvfTYNl;
            Function1 function1DUI84 = this.bsO5Vo;
            if (function1DUI84 == null) {
                function1DUI84 = this.aXYSYCVY.dUI84();
            }
            Function1 function3 = function1DUI84;
            bk1xwvoq.GU39Hcg gU39HcgMTWLV = this.sMxPLer;
            if (gU39HcgMTWLV == null) {
                gU39HcgMTWLV = this.aXYSYCVY.mTWLV();
            }
            bk1xwvoq.GU39Hcg gU39Hcg = gU39HcgMTWLV;
            bk1xwvoq.N1vNRFSd n1vNRFSdYxejkub = this.c1pvtY;
            if (n1vNRFSdYxejkub == null) {
                n1vNRFSdYxejkub = this.aXYSYCVY.yxejkub();
            }
            bk1xwvoq.N1vNRFSd n1vNRFSd = n1vNRFSdYxejkub;
            bk1xwvoq.RFQ3AA8 rfq3aa8UYRSwDm = this.eImdmIyv;
            if (rfq3aa8UYRSwDm == null) {
                rfq3aa8UYRSwDm = this.aXYSYCVY.uYRSwDm();
            }
            bk1xwvoq.RFQ3AA8 rfq3aa11 = rfq3aa8UYRSwDm;
            Object obj4 = this.mK94T;
            if (obj4 instanceof coil3.Bv3FS.MY3jR) {
                bv3FSEszJ2B0a = ((coil3.Bv3FS.MY3jR) obj4).eszJ2B0a();
            } else {
                if (!(obj4 instanceof coil3.Bv3FS)) {
                    throw new AssertionError();
                }
                bv3FSEszJ2B0a = (coil3.Bv3FS) obj4;
            }
            return new XbU7b(context, obj2, mY3jR, lNd998w, str, map, str2, bv3FS, pair, mY3jR2, coroutineContext, coroutineContext2, coroutineContext3, rfq3aa8, rfq3aa9, rfq3aa10, aAnYcst, function1, function2, function3, gU39Hcg, n1vNRFSd, rfq3aa11, bv3FSEszJ2B0a, new RFQ3AA8(this.zPJpxWz, this.uTIfLNK0, this.uYRSwDm, this.yxejkub, this.mTWLV, this.rJCQt16, this.jAM6dcNA, this.oyaOvpOs, this.n84TFkA9, this.bsO5Vo, this.sMxPLer, this.c1pvtY, this.eImdmIyv), this.aXYSYCVY, null);
        }

        public final coil3.Bv3FS.MY3jR ivfTYNl() {
            Object obj = this.mK94T;
            if (obj instanceof coil3.Bv3FS.MY3jR) {
                return (coil3.Bv3FS.MY3jR) obj;
            }
            if (!(obj instanceof coil3.Bv3FS)) {
                throw new AssertionError();
            }
            coil3.Bv3FS.MY3jR mY3jRZDWsfFRp = ((coil3.Bv3FS) obj).zDWsfFRp();
            this.mK94T = mY3jRZDWsfFRp;
            return mY3jRZDWsfFRp;
        }

        public final MY3jR oZ7qYn(bk1xwvoq.GU39Hcg gU39Hcg) {
            this.sMxPLer = gU39Hcg;
            return this;
        }

        public final MY3jR osx7Pl0E(bk1xwvoq.RFQ3AA8 rfq3aa8) {
            this.eImdmIyv = rfq3aa8;
            return this;
        }

        public final MY3jR rjljd6i(a0pnrl77.MY3jR mY3jR) {
            this.zDWsfFRp = mY3jR;
            return this;
        }

        public final MY3jR zDWsfFRp(AAnYcst aAnYcst) {
            this.aXYSYCVY = aAnYcst;
            return this;
        }

        public MY3jR(XbU7b xbU7b, Context context) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = xbU7b.dUI84();
            this.eLbhX59K = xbU7b.zDWsfFRp();
            this.zDWsfFRp = xbU7b.eImdmIyv();
            this.ivfTYNl = xbU7b.mTWLV();
            this.osx7Pl0E = xbU7b.rJCQt16();
            this.oZ7qYn = xbU7b.jAM6dcNA();
            this.rjljd6i = xbU7b.rjljd6i();
            this.zPJpxWz = xbU7b.oZ7qYn().osx7Pl0E();
            this.qLLw0g = xbU7b.uTIfLNK0();
            this.q1ORKN = xbU7b.osx7Pl0E();
            this.uTIfLNK0 = xbU7b.oZ7qYn().dUI84();
            this.uYRSwDm = xbU7b.oZ7qYn().ivfTYNl();
            this.yxejkub = xbU7b.oZ7qYn().eszJ2B0a();
            this.mTWLV = xbU7b.oZ7qYn().oZ7qYn();
            this.rJCQt16 = xbU7b.oZ7qYn().aXYSYCVY();
            this.jAM6dcNA = xbU7b.oZ7qYn().rjljd6i();
            this.rtsRj = xbU7b.n84TFkA9();
            this.oyaOvpOs = xbU7b.oZ7qYn().zPJpxWz();
            this.n84TFkA9 = xbU7b.oZ7qYn().eLbhX59K();
            this.bsO5Vo = xbU7b.oZ7qYn().zDWsfFRp();
            this.sMxPLer = xbU7b.oZ7qYn().uTIfLNK0();
            this.c1pvtY = xbU7b.oZ7qYn().q1ORKN();
            this.eImdmIyv = xbU7b.oZ7qYn().qLLw0g();
            this.mK94T = xbU7b.qLLw0g();
        }
    }
}
