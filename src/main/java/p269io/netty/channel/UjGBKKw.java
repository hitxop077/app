package p269io.netty.channel;

import Aa.Bv3FS;
import kotlin.jvm.internal.IntCompanionObject;
import p269io.netty.util.IMpOqqn;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class UjGBKKw implements Kuh1mAB7 {
    public volatile int aXYSYCVY;
    public volatile boolean eLbhX59K;
    public final boolean eszJ2B0a;

    public UjGBKKw() {
        this(1);
    }

    @Override // p269io.netty.channel.Kuh1mAB7
    public Kuh1mAB7 aXYSYCVY(int i10) {
        VVpVRy.osx7Pl0E(i10, "maxMessagesPerRead");
        this.aXYSYCVY = i10;
        return this;
    }

    @Override // p269io.netty.channel.Kuh1mAB7
    public int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public UjGBKKw(int i10) {
        this(i10, false);
    }

    public UjGBKKw(int i10, boolean z10) {
        this.eLbhX59K = true;
        this.eszJ2B0a = z10;
        aXYSYCVY(i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class MY3jR implements ZQB7k.MY3jR {
        public int aXYSYCVY;
        public final boolean dUI84;
        public int eLbhX59K;
        public XbU7b eszJ2B0a;
        public int ivfTYNl;
        public final IMpOqqn oZ7qYn = new C1439MY3jR();
        public int osx7Pl0E;
        public int zDWsfFRp;

        /* JADX INFO: renamed from: io.netty.channel.UjGBKKw$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C1439MY3jR implements IMpOqqn {
            public C1439MY3jR() {
            }

            @Override // p269io.netty.util.IMpOqqn
            public boolean get() {
                return MY3jR.this.ivfTYNl == MY3jR.this.osx7Pl0E;
            }
        }

        public MY3jR() {
            this.dUI84 = UjGBKKw.this.eLbhX59K;
        }

        @Override // io.netty.channel.ZQB7k.AAnYcst
        public void aXYSYCVY(int i10) {
            this.ivfTYNl = i10;
        }

        @Override // io.netty.channel.ZQB7k.MY3jR
        public boolean eszJ2B0a(IMpOqqn iMpOqqn) {
            if (!this.eszJ2B0a.dUI84()) {
                return false;
            }
            if ((!this.dUI84 || iMpOqqn.get()) && this.eLbhX59K < this.aXYSYCVY) {
                return UjGBKKw.this.eszJ2B0a || this.zDWsfFRp > 0;
            }
            return false;
        }

        @Override // io.netty.channel.ZQB7k.AAnYcst
        public void ivfTYNl(XbU7b xbU7b) {
            this.eszJ2B0a = xbU7b;
            this.aXYSYCVY = UjGBKKw.this.eLbhX59K();
            this.zDWsfFRp = 0;
            this.eLbhX59K = 0;
        }

        @Override // io.netty.channel.ZQB7k.AAnYcst
        public final int oZ7qYn() {
            return this.osx7Pl0E;
        }

        @Override // io.netty.channel.ZQB7k.AAnYcst
        public void osx7Pl0E(int i10) {
            this.osx7Pl0E = i10;
            if (i10 > 0) {
                this.zDWsfFRp += i10;
            }
        }

        @Override // io.netty.channel.ZQB7k.AAnYcst
        public Bv3FS rjljd6i(Aa.VVpVRy vVpVRy) {
            return vVpVRy.ioBuffer(dUI84());
        }

        public int uTIfLNK0() {
            return this.ivfTYNl;
        }

        public final int uYRSwDm() {
            int i10 = this.zDWsfFRp;
            return i10 < 0 ? IntCompanionObject.MAX_VALUE : i10;
        }

        @Override // io.netty.channel.ZQB7k.AAnYcst
        public final void zDWsfFRp(int i10) {
            this.eLbhX59K += i10;
        }

        @Override // io.netty.channel.ZQB7k.AAnYcst
        public boolean zPJpxWz() {
            return eszJ2B0a(this.oZ7qYn);
        }

        @Override // io.netty.channel.ZQB7k.AAnYcst
        public void eLbhX59K() {
        }
    }
}
