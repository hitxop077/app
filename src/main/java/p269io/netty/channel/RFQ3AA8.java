package p269io.netty.channel;

import java.util.ArrayList;
import kotlin.io.ConstantsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RFQ3AA8 extends UjGBKKw {
    public static final int[] rjljd6i;
    public static final RFQ3AA8 zPJpxWz;
    public final int dUI84;
    public final int ivfTYNl;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends UjGBKKw.MY3jR {
        public boolean mTWLV;
        public final int q1ORKN;
        public final int qLLw0g;
        public final int uTIfLNK0;
        public int uYRSwDm;
        public int yxejkub;
        public final int zPJpxWz;

        public MY3jR(int i10, int i11, int i12, int i13, int i14) {
            super();
            this.zPJpxWz = i10;
            this.qLLw0g = i11;
            this.uYRSwDm = i12;
            this.yxejkub = Math.max(RFQ3AA8.rjljd6i[this.uYRSwDm], i13);
            this.q1ORKN = i13;
            this.uTIfLNK0 = i14;
        }

        @Override // io.netty.channel.ZQB7k.AAnYcst
        public int dUI84() {
            return this.yxejkub;
        }

        @Override // io.netty.channel.UjGBKKw.MY3jR, io.netty.channel.ZQB7k.AAnYcst
        public void eLbhX59K() {
            yxejkub(uYRSwDm());
        }

        @Override // io.netty.channel.UjGBKKw.MY3jR, io.netty.channel.ZQB7k.AAnYcst
        public void osx7Pl0E(int i10) {
            if (i10 == uTIfLNK0()) {
                yxejkub(i10);
            }
            super.osx7Pl0E(i10);
        }

        public final void yxejkub(int i10) {
            if (i10 > RFQ3AA8.rjljd6i[Math.max(0, this.uYRSwDm - 1)]) {
                if (i10 >= this.yxejkub) {
                    this.uYRSwDm = Math.min(this.uYRSwDm + 4, this.qLLw0g);
                    this.yxejkub = Math.min(RFQ3AA8.rjljd6i[this.uYRSwDm], this.uTIfLNK0);
                    this.mTWLV = false;
                    return;
                }
                return;
            }
            if (!this.mTWLV) {
                this.mTWLV = true;
                return;
            }
            this.uYRSwDm = Math.max(this.uYRSwDm - 1, this.zPJpxWz);
            this.yxejkub = Math.max(RFQ3AA8.rjljd6i[this.uYRSwDm], this.q1ORKN);
            this.mTWLV = false;
        }
    }

    static {
        int i10;
        ArrayList arrayList = new ArrayList();
        int i11 = 16;
        while (true) {
            if (i11 >= 512) {
                break;
            }
            arrayList.add(Integer.valueOf(i11));
            i11 += 16;
        }
        for (i10 = ConstantsKt.MINIMUM_BLOCK_SIZE; i10 > 0; i10 <<= 1) {
            arrayList.add(Integer.valueOf(i10));
        }
        rjljd6i = new int[arrayList.size()];
        int i12 = 0;
        while (true) {
            int[] iArr = rjljd6i;
            if (i12 >= iArr.length) {
                zPJpxWz = new RFQ3AA8();
                return;
            } else {
                iArr[i12] = ((Integer) arrayList.get(i12)).intValue();
                i12++;
            }
        }
    }

    public RFQ3AA8() {
        this(64, EmiUtil.EMI_PLAN_REQUEST_CODE, 65536);
    }

    public static int dUI84(int i10) {
        int length = rjljd6i.length - 1;
        int i11 = 0;
        while (length >= i11) {
            if (length == i11) {
                return length;
            }
            int i12 = (i11 + length) >>> 1;
            int[] iArr = rjljd6i;
            int i13 = iArr[i12];
            int i14 = i12 + 1;
            if (i10 > iArr[i14]) {
                i11 = i14;
            } else {
                if (i10 >= i13) {
                    return i10 == i13 ? i12 : i14;
                }
                length = i12 - 1;
            }
        }
        return i11;
    }

    @Override // p269io.netty.channel.ZQB7k
    public ZQB7k.AAnYcst eszJ2B0a() {
        return new MY3jR(this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn);
    }

    public RFQ3AA8(int i10, int i11, int i12) {
        VVpVRy.osx7Pl0E(i10, "minimum");
        if (i11 < i10) {
            throw new IllegalArgumentException("initial: " + i11);
        }
        if (i12 < i11) {
            throw new IllegalArgumentException("maximum: " + i12);
        }
        int iDUI84 = dUI84(i10);
        int[] iArr = rjljd6i;
        if (iArr[iDUI84] < i10) {
            this.zDWsfFRp = iDUI84 + 1;
        } else {
            this.zDWsfFRp = iDUI84;
        }
        int iDUI85 = dUI84(i12);
        if (iArr[iDUI85] > i12) {
            this.ivfTYNl = iDUI85 - 1;
        } else {
            this.ivfTYNl = iDUI85;
        }
        int iDUI86 = dUI84(i11);
        if (iArr[iDUI86] > i11) {
            this.osx7Pl0E = iDUI86 - 1;
        } else {
            this.osx7Pl0E = iDUI86;
        }
        this.dUI84 = i10;
        this.oZ7qYn = i12;
    }
}
