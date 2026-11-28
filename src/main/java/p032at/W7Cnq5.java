package p032at;

import wt.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public final class W7Cnq5 extends U080F {
    public final int dUI84;
    public final int ivfTYNl;
    public final int osx7Pl0E;

    public W7Cnq5(AAnYcst aAnYcst) {
        super(aAnYcst);
        this.ivfTYNl = 0;
        this.osx7Pl0E = aAnYcst.ivfTYNl;
        this.dUI84 = aAnYcst.osx7Pl0E;
    }

    public int ivfTYNl() {
        return this.osx7Pl0E;
    }

    public int osx7Pl0E() {
        return this.dUI84;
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
        public int ivfTYNl;
        public int osx7Pl0E;

        public AAnYcst() {
            super(2);
            this.ivfTYNl = 0;
            this.osx7Pl0E = 0;
        }

        public U080F qLLw0g() {
            return new W7Cnq5(this);
        }

        public AAnYcst uTIfLNK0(int i10) {
            this.ivfTYNl = i10;
            return this;
        }

        public AAnYcst uYRSwDm(int i10) {
            this.osx7Pl0E = i10;
            return this;
        }

        @Override // at.U080F.MY3jR
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public AAnYcst ivfTYNl() {
            return this;
        }
    }
}
