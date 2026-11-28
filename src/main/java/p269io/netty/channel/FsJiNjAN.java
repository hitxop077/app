package p269io.netty.channel;

import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class FsJiNjAN extends UjGBKKw {
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends UjGBKKw.MY3jR {
        public final int zPJpxWz;

        public MY3jR(int i10) {
            super();
            this.zPJpxWz = i10;
        }

        @Override // io.netty.channel.ZQB7k.AAnYcst
        public int dUI84() {
            return this.zPJpxWz;
        }
    }

    public FsJiNjAN(int i10) {
        VVpVRy.osx7Pl0E(i10, "bufferSize");
        this.zDWsfFRp = i10;
    }

    @Override // p269io.netty.channel.ZQB7k
    public ZQB7k.AAnYcst eszJ2B0a() {
        return new MY3jR(this.zDWsfFRp);
    }
}
