package hd07qwtb;

import Jk.lHPv.dmEsJK;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends HicDZW {
    public final Integer aXYSYCVY;
    public final Integer dUI84;
    public final GU39Hcg eLbhX59K;
    public final String eszJ2B0a;
    public final long ivfTYNl;
    public final String oZ7qYn;
    public final Map osx7Pl0E;
    public final byte[] rjljd6i;
    public final long zDWsfFRp;
    public final byte[] zPJpxWz;

    /* JADX INFO: renamed from: hd07qwtb.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class C1396AAnYcst extends HicDZW.MY3jR {
        public Integer aXYSYCVY;
        public Integer dUI84;
        public GU39Hcg eLbhX59K;
        public String eszJ2B0a;
        public Long ivfTYNl;
        public String oZ7qYn;
        public Map osx7Pl0E;
        public byte[] rjljd6i;
        public Long zDWsfFRp;
        public byte[] zPJpxWz;

        @Override // hd07qwtb.HicDZW.MY3jR
        public HicDZW.MY3jR dUI84(Integer num) {
            this.aXYSYCVY = num;
            return this;
        }

        @Override // hd07qwtb.HicDZW.MY3jR
        public Map ivfTYNl() {
            Map map = this.osx7Pl0E;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // hd07qwtb.HicDZW.MY3jR
        public HicDZW.MY3jR oZ7qYn(GU39Hcg gU39Hcg) {
            if (gU39Hcg == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.eLbhX59K = gU39Hcg;
            return this;
        }

        @Override // hd07qwtb.HicDZW.MY3jR
        public HicDZW.MY3jR osx7Pl0E(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.osx7Pl0E = map;
            return this;
        }

        @Override // hd07qwtb.HicDZW.MY3jR
        public HicDZW.MY3jR q1ORKN(Integer num) {
            this.dUI84 = num;
            return this;
        }

        @Override // hd07qwtb.HicDZW.MY3jR
        public HicDZW.MY3jR qLLw0g(byte[] bArr) {
            this.zPJpxWz = bArr;
            return this;
        }

        @Override // hd07qwtb.HicDZW.MY3jR
        public HicDZW.MY3jR rjljd6i(long j10) {
            this.zDWsfFRp = Long.valueOf(j10);
            return this;
        }

        @Override // hd07qwtb.HicDZW.MY3jR
        public HicDZW.MY3jR uTIfLNK0(String str) {
            this.oZ7qYn = str;
            return this;
        }

        @Override // hd07qwtb.HicDZW.MY3jR
        public HicDZW.MY3jR uYRSwDm(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.eszJ2B0a = str;
            return this;
        }

        @Override // hd07qwtb.HicDZW.MY3jR
        public HicDZW.MY3jR yxejkub(long j10) {
            this.ivfTYNl = Long.valueOf(j10);
            return this;
        }

        @Override // hd07qwtb.HicDZW.MY3jR
        public HicDZW.MY3jR zPJpxWz(byte[] bArr) {
            this.rjljd6i = bArr;
            return this;
        }

        @Override // hd07qwtb.HicDZW.MY3jR
        public HicDZW zDWsfFRp() {
            String str = "";
            if (this.eszJ2B0a == null) {
                str = " transportName";
            }
            if (this.eLbhX59K == null) {
                str = str + " encodedPayload";
            }
            if (this.zDWsfFRp == null) {
                str = str + " eventMillis";
            }
            if (this.ivfTYNl == null) {
                str = str + " uptimeMillis";
            }
            if (this.osx7Pl0E == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp.longValue(), this.ivfTYNl.longValue(), this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz);
            }
            throw new IllegalStateException(dmEsJK.mYbHUuRLQwQb + str);
        }
    }

    @Override // hd07qwtb.HicDZW
    public byte[] dUI84() {
        return this.rjljd6i;
    }

    @Override // hd07qwtb.HicDZW
    public Map eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof HicDZW) {
            HicDZW hicDZW = (HicDZW) obj;
            if (this.eszJ2B0a.equals(hicDZW.uYRSwDm()) && ((num = this.aXYSYCVY) != null ? num.equals(hicDZW.zDWsfFRp()) : hicDZW.zDWsfFRp() == null) && this.eLbhX59K.equals(hicDZW.ivfTYNl()) && this.zDWsfFRp == hicDZW.osx7Pl0E() && this.ivfTYNl == hicDZW.yxejkub() && this.osx7Pl0E.equals(hicDZW.eLbhX59K()) && ((num2 = this.dUI84) != null ? num2.equals(hicDZW.q1ORKN()) : hicDZW.q1ORKN() == null) && ((str = this.oZ7qYn) != null ? str.equals(hicDZW.uTIfLNK0()) : hicDZW.uTIfLNK0() == null)) {
                boolean z10 = hicDZW instanceof AAnYcst;
                if (Arrays.equals(this.rjljd6i, z10 ? ((AAnYcst) hicDZW).rjljd6i : hicDZW.dUI84())) {
                    if (Arrays.equals(this.zPJpxWz, z10 ? ((AAnYcst) hicDZW).zPJpxWz : hicDZW.oZ7qYn())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.eszJ2B0a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.aXYSYCVY;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003;
        long j10 = this.zDWsfFRp;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.ivfTYNl;
        int iHashCode3 = (((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.osx7Pl0E.hashCode()) * 1000003;
        Integer num2 = this.dUI84;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.oZ7qYn;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.rjljd6i)) * 1000003) ^ Arrays.hashCode(this.zPJpxWz);
    }

    @Override // hd07qwtb.HicDZW
    public GU39Hcg ivfTYNl() {
        return this.eLbhX59K;
    }

    @Override // hd07qwtb.HicDZW
    public byte[] oZ7qYn() {
        return this.zPJpxWz;
    }

    @Override // hd07qwtb.HicDZW
    public long osx7Pl0E() {
        return this.zDWsfFRp;
    }

    @Override // hd07qwtb.HicDZW
    public Integer q1ORKN() {
        return this.dUI84;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.eszJ2B0a + ", code=" + this.aXYSYCVY + ", encodedPayload=" + this.eLbhX59K + ", eventMillis=" + this.zDWsfFRp + ", uptimeMillis=" + this.ivfTYNl + ", autoMetadata=" + this.osx7Pl0E + ", productId=" + this.dUI84 + ", pseudonymousId=" + this.oZ7qYn + ", experimentIdsClear=" + Arrays.toString(this.rjljd6i) + ", experimentIdsEncrypted=" + Arrays.toString(this.zPJpxWz) + "}";
    }

    @Override // hd07qwtb.HicDZW
    public String uTIfLNK0() {
        return this.oZ7qYn;
    }

    @Override // hd07qwtb.HicDZW
    public String uYRSwDm() {
        return this.eszJ2B0a;
    }

    @Override // hd07qwtb.HicDZW
    public long yxejkub() {
        return this.ivfTYNl;
    }

    @Override // hd07qwtb.HicDZW
    public Integer zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public AAnYcst(String str, Integer num, GU39Hcg gU39Hcg, long j10, long j11, Map map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = num;
        this.eLbhX59K = gU39Hcg;
        this.zDWsfFRp = j10;
        this.ivfTYNl = j11;
        this.osx7Pl0E = map;
        this.dUI84 = num2;
        this.oZ7qYn = str2;
        this.rjljd6i = bArr;
        this.zPJpxWz = bArr2;
    }
}
