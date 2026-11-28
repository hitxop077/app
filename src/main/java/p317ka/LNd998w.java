package p317ka;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.S104V;
import p269io.ktor.client.engine.GU39Hcg;
import p269io.ktor.client.engine.HicDZW;
import p348la.AAnYcst;
import p409na.ECK8f;
import p409na.H8UuVVi;
import p409na.RkdvoZ;
import p409na.TPlO3;
import p409na.U080F;
import p409na.UjGBKKw;
import p409na.VI3TfJlk;
import p469pa.RFQ3AA8;
import p499qa.AliKj1I;
import p499qa.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w implements H8UuVVi {
    public static final MY3jR dUI84 = new MY3jR(null);
    public final UjGBKKw eszJ2B0a = new UjGBKKw(null, null, 0, null, null, null, null, null, false, 511, null);
    public RkdvoZ aXYSYCVY = RkdvoZ.aXYSYCVY.eLbhX59K();
    public final VI3TfJlk eLbhX59K = new VI3TfJlk(0, 1, null);
    public Object zDWsfFRp = AAnYcst.eszJ2B0a;
    public IDClkQ0 ivfTYNl = S104V.aXYSYCVY(null, 1, null);
    public final p499qa.AAnYcst osx7Pl0E = p499qa.LNd998w.eszJ2B0a(true);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public static final Map uYRSwDm() {
        return new LinkedHashMap();
    }

    public final Object dUI84(GU39Hcg key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = (Map) this.osx7Pl0E.osx7Pl0E(HicDZW.eszJ2B0a());
        if (map != null) {
            return map.get(key);
        }
        return null;
    }

    public final N1vNRFSd eLbhX59K() {
        TPlO3 tPlO3AXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        RkdvoZ rkdvoZ = this.aXYSYCVY;
        U080F u080fYxejkub = eszJ2B0a().yxejkub();
        Object obj = this.zDWsfFRp;
        RFQ3AA8 rfq3aa8 = obj instanceof RFQ3AA8 ? (RFQ3AA8) obj : null;
        if (rfq3aa8 != null) {
            return new N1vNRFSd(tPlO3AXYSYCVY, rkdvoZ, u080fYxejkub, rfq3aa8, this.ivfTYNl, this.osx7Pl0E);
        }
        throw new IllegalStateException(("No request transformation found: " + this.zDWsfFRp).toString());
    }

    @Override // p409na.H8UuVVi
    public VI3TfJlk eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final Object ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final LNd998w jAM6dcNA(LNd998w builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.ivfTYNl = builder.ivfTYNl;
        return rJCQt16(builder);
    }

    public final void mTWLV(RkdvoZ rkdvoZ) {
        Intrinsics.checkNotNullParameter(rkdvoZ, "<set-?>");
        this.aXYSYCVY = rkdvoZ;
    }

    public final IDClkQ0 oZ7qYn() {
        return this.ivfTYNl;
    }

    public final p651va.MY3jR osx7Pl0E() {
        return (p651va.MY3jR) this.osx7Pl0E.osx7Pl0E(JQAVH.eszJ2B0a());
    }

    public final void q1ORKN(p651va.MY3jR mY3jR) {
        if (mY3jR != null) {
            this.osx7Pl0E.eLbhX59K(JQAVH.eszJ2B0a(), mY3jR);
        } else {
            this.osx7Pl0E.aXYSYCVY(JQAVH.eszJ2B0a());
        }
    }

    public final void qLLw0g(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<set-?>");
        this.zDWsfFRp = obj;
    }

    public final LNd998w rJCQt16(LNd998w builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.aXYSYCVY = builder.aXYSYCVY;
        this.zDWsfFRp = builder.zDWsfFRp;
        q1ORKN(builder.osx7Pl0E());
        ECK8f.rjljd6i(this.eszJ2B0a, builder.eszJ2B0a);
        UjGBKKw ujGBKKw = this.eszJ2B0a;
        ujGBKKw.bsO5Vo(ujGBKKw.dUI84());
        AliKj1I.eLbhX59K(eszJ2B0a(), builder.eszJ2B0a());
        N1vNRFSd.eszJ2B0a(this.osx7Pl0E, builder.osx7Pl0E);
        return this;
    }

    public final RkdvoZ rjljd6i() {
        return this.aXYSYCVY;
    }

    public final void uTIfLNK0(GU39Hcg key, Object capability) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(capability, "capability");
        ((Map) this.osx7Pl0E.dUI84(HicDZW.eszJ2B0a(), new Function0() { // from class: ka.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.uYRSwDm();
            }
        })).put(key, capability);
    }

    public final void yxejkub(IDClkQ0 iDClkQ0) {
        Intrinsics.checkNotNullParameter(iDClkQ0, "<set-?>");
        this.ivfTYNl = iDClkQ0;
    }

    public final p499qa.AAnYcst zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public final UjGBKKw zPJpxWz() {
        return this.eszJ2B0a;
    }
}
