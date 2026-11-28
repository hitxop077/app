package p269io.netty.channel;

import Aa.Bv3FS;
import Aa.SFMiYa;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QChIE25g implements ECK8f {
    public static final ECK8f aXYSYCVY = new QChIE25g(8);
    public final ECK8f.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements ECK8f.MY3jR {
        public final int eszJ2B0a;

        @Override // io.netty.channel.ECK8f.MY3jR
        public int eszJ2B0a(Object obj) {
            if (obj instanceof Bv3FS) {
                return ((Bv3FS) obj).readableBytes();
            }
            return obj instanceof SFMiYa ? ((SFMiYa) obj).q1ORKN().readableBytes() : this.eszJ2B0a;
        }

        public AAnYcst(int i10) {
            this.eszJ2B0a = i10;
        }
    }

    public QChIE25g(int i10) {
        VVpVRy.oZ7qYn(i10, "unknownSize");
        this.eszJ2B0a = new AAnYcst(i10);
    }

    @Override // p269io.netty.channel.ECK8f
    public ECK8f.MY3jR eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
