package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CWlPQz9u implements AliKj1I {
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends BgOcqi {
        public AAnYcst() {
            super(null);
        }

        public final void dUI84(MY3jR mY3jR, ItX6BnZf itX6BnZf) {
            mY3jR.eLbhX59K(itX6BnZf);
        }

        public MY3jR osx7Pl0E(Object obj, int i10) {
            MY3jR mY3jR = new MY3jR(obj, null, 0, 6, null);
            eLbhX59K().oyaOvpOs(i10, mY3jR);
            return mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends YcaGN {
        public int eLbhX59K;

        public /* synthetic */ MY3jR(Object obj, ItX6BnZf itX6BnZf, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, itX6BnZf, i10);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(mY3jR.aXYSYCVY(), aXYSYCVY()) && Intrinsics.areEqual(mY3jR.eszJ2B0a(), eszJ2B0a()) && AXWzg4r.eLbhX59K(mY3jR.eLbhX59K, this.eLbhX59K);
        }

        public int hashCode() {
            Object objAXYSYCVY = aXYSYCVY();
            return ((((objAXYSYCVY != null ? objAXYSYCVY.hashCode() : 0) * 31) + AXWzg4r.zDWsfFRp(this.eLbhX59K)) * 31) + eszJ2B0a().hashCode();
        }

        public final int zDWsfFRp() {
            return this.eLbhX59K;
        }

        public /* synthetic */ MY3jR(Object obj, ItX6BnZf itX6BnZf, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i11 & 2) != 0 ? ZKBAd.ivfTYNl() : itX6BnZf, (i11 & 4) != 0 ? AXWzg4r.eszJ2B0a.eszJ2B0a() : i10, null);
        }

        public MY3jR(Object obj, ItX6BnZf itX6BnZf, int i10) {
            super(obj, itX6BnZf, null);
            this.eLbhX59K = i10;
        }
    }

    public CWlPQz9u(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    @Override // androidx.compose.animation.core.AliKj1I, androidx.compose.animation.core.HicDZW
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public PI2oT3rO eszJ2B0a(Wg91SLQ wg91SLQ) {
        long[] jArr;
        int[] iArr;
        androidx.collection.PGzD6265 pGzD6265 = new androidx.collection.PGzD6265(this.eszJ2B0a.eLbhX59K().ivfTYNl() + 2);
        androidx.collection.AliKj1I aliKj1I = new androidx.collection.AliKj1I(this.eszJ2B0a.eLbhX59K().ivfTYNl());
        androidx.collection.AliKj1I aliKj1IELbhX59K = this.eszJ2B0a.eLbhX59K();
        int[] iArr2 = aliKj1IELbhX59K.aXYSYCVY;
        Object[] objArr = aliKj1IELbhX59K.eLbhX59K;
        long[] jArr2 = aliKj1IELbhX59K.eszJ2B0a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr2[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8;
                    int i12 = 8 - ((~(i10 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((255 & j10) < 128) {
                            int i14 = (i10 << 3) + i13;
                            int i15 = iArr2[i14];
                            MY3jR mY3jR = (MY3jR) objArr[i14];
                            pGzD6265.oZ7qYn(i15);
                            aliKj1I.oyaOvpOs(i15, new IDClkQ0((Gyx10a) wg91SLQ.eszJ2B0a().invoke(mY3jR.aXYSYCVY()), mY3jR.eszJ2B0a(), mY3jR.zDWsfFRp(), null));
                        }
                        j10 >>= i11;
                        i13++;
                        i11 = i11;
                        jArr2 = jArr2;
                        iArr2 = iArr2;
                    }
                    jArr = jArr2;
                    iArr = iArr2;
                    if (i12 != i11) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    iArr = iArr2;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                jArr2 = jArr;
                iArr2 = iArr;
            }
        }
        if (!this.eszJ2B0a.eLbhX59K().eszJ2B0a(0)) {
            pGzD6265.dUI84(0, 0);
        }
        if (!this.eszJ2B0a.eLbhX59K().eszJ2B0a(this.eszJ2B0a.aXYSYCVY())) {
            pGzD6265.oZ7qYn(this.eszJ2B0a.aXYSYCVY());
        }
        pGzD6265.uYRSwDm();
        return new PI2oT3rO(pGzD6265, aliKj1I, this.eszJ2B0a.aXYSYCVY(), this.eszJ2B0a.eszJ2B0a(), ZKBAd.ivfTYNl(), AXWzg4r.eszJ2B0a.eszJ2B0a(), null);
    }
}
