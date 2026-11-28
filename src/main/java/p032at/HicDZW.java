package p032at;

import wt.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public final class HicDZW extends U080F {
    public final int dUI84;
    public final int ivfTYNl;
    public final int osx7Pl0E;

    public HicDZW(AAnYcst aAnYcst) {
        super(aAnYcst);
        this.ivfTYNl = aAnYcst.ivfTYNl;
        this.osx7Pl0E = aAnYcst.osx7Pl0E;
        this.dUI84 = aAnYcst.dUI84;
    }

    public int dUI84() {
        return this.dUI84;
    }

    public int ivfTYNl() {
        return this.ivfTYNl;
    }

    public int osx7Pl0E() {
        return this.osx7Pl0E;
    }

    @Override // p032at.U080F
    public byte[] zDWsfFRp() {
        byte[] bArrZDWsfFRp = super.zDWsfFRp();
        SFMiYa.dUI84(this.ivfTYNl, bArrZDWsfFRp, 16);
        SFMiYa.dUI84(this.osx7Pl0E, bArrZDWsfFRp, 20);
        SFMiYa.dUI84(this.dUI84, bArrZDWsfFRp, 24);
        return bArrZDWsfFRp;
    }

    public static class AAnYcst extends U080F.MY3jR {
        public int dUI84;
        public int ivfTYNl;
        public int osx7Pl0E;

        public AAnYcst() {
            super(1);
            this.ivfTYNl = 0;
            this.osx7Pl0E = 0;
            this.dUI84 = 0;
        }

        public AAnYcst mTWLV(int i10) {
            this.dUI84 = i10;
            return this;
        }

        public U080F q1ORKN() {
            return new HicDZW(this);
        }

        public AAnYcst uYRSwDm(int i10) {
            this.ivfTYNl = i10;
            return this;
        }

        public AAnYcst yxejkub(int i10) {
            this.osx7Pl0E = i10;
            return this;
        }

        @Override // at.U080F.MY3jR
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public AAnYcst ivfTYNl() {
            return this;
        }
    }
}
