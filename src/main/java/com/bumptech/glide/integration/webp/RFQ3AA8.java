package com.bumptech.glide.integration.webp;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import net.one97.storefront.customviews.PriceRangeSeekBar;
import pswdyn.IMpOqqn;
import wjvz9nzo.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public static final boolean eszJ2B0a = osx7Pl0E();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements InterfaceC0833RFQ3AA8 {
        public final ByteBuffer eszJ2B0a;

        public AAnYcst(ByteBuffer byteBuffer) {
            this.eszJ2B0a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.integration.webp.RFQ3AA8.InterfaceC0833RFQ3AA8
        public int aXYSYCVY() {
            if (this.eszJ2B0a.remaining() < 1) {
                return -1;
            }
            return this.eszJ2B0a.get();
        }

        @Override // com.bumptech.glide.integration.webp.RFQ3AA8.InterfaceC0833RFQ3AA8
        public int eszJ2B0a() {
            return ((aXYSYCVY() << 8) & PriceRangeSeekBar.ACTION_POINTER_INDEX_MASK) | (aXYSYCVY() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.RFQ3AA8.InterfaceC0833RFQ3AA8
        public long skip(long j10) {
            int iMin = (int) Math.min(this.eszJ2B0a.remaining(), j10);
            ByteBuffer byteBuffer = this.eszJ2B0a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements InterfaceC0833RFQ3AA8 {
        public final InputStream eszJ2B0a;

        public LNd998w(InputStream inputStream) {
            this.eszJ2B0a = inputStream;
        }

        @Override // com.bumptech.glide.integration.webp.RFQ3AA8.InterfaceC0833RFQ3AA8
        public int aXYSYCVY() {
            return this.eszJ2B0a.read();
        }

        @Override // com.bumptech.glide.integration.webp.RFQ3AA8.InterfaceC0833RFQ3AA8
        public int eszJ2B0a() {
            return ((this.eszJ2B0a.read() << 8) & PriceRangeSeekBar.ACTION_POINTER_INDEX_MASK) | (this.eszJ2B0a.read() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.RFQ3AA8.InterfaceC0833RFQ3AA8
        public long skip(long j10) throws IOException {
            if (j10 < 0) {
                return 0L;
            }
            long j11 = j10;
            while (j11 > 0) {
                long jSkip = this.eszJ2B0a.skip(j11);
                if (jSkip <= 0) {
                    if (this.eszJ2B0a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j11 -= jSkip;
            }
            return j10 - j11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR implements InterfaceC0833RFQ3AA8 {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final byte[] eszJ2B0a;
        public int zDWsfFRp;

        public MY3jR(byte[] bArr, int i10, int i11) {
            this.eszJ2B0a = bArr;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = i10;
        }

        @Override // com.bumptech.glide.integration.webp.RFQ3AA8.InterfaceC0833RFQ3AA8
        public int aXYSYCVY() {
            int i10 = this.zDWsfFRp;
            if (i10 >= this.aXYSYCVY + this.eLbhX59K) {
                return -1;
            }
            byte[] bArr = this.eszJ2B0a;
            this.zDWsfFRp = i10 + 1;
            return bArr[i10];
        }

        @Override // com.bumptech.glide.integration.webp.RFQ3AA8.InterfaceC0833RFQ3AA8
        public int eszJ2B0a() {
            return ((aXYSYCVY() << 8) & PriceRangeSeekBar.ACTION_POINTER_INDEX_MASK) | (aXYSYCVY() & 255);
        }

        @Override // com.bumptech.glide.integration.webp.RFQ3AA8.InterfaceC0833RFQ3AA8
        public long skip(long j10) {
            int iMin = (int) Math.min((this.aXYSYCVY + this.eLbhX59K) - this.zDWsfFRp, j10);
            this.zDWsfFRp += iMin;
            return iMin;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        WEBP_SIMPLE(false, false),
        WEBP_LOSSLESS(false, false),
        WEBP_LOSSLESS_WITH_ALPHA(true, false),
        WEBP_EXTENDED(false, false),
        WEBP_EXTENDED_WITH_ALPHA(true, false),
        WEBP_EXTENDED_ANIMATED(false, true),
        NONE_WEBP(false, false);

        private final boolean hasAlpha;
        private final boolean hasAnimation;

        N1vNRFSd(boolean z10, boolean z11) {
            this.hasAlpha = z10;
            this.hasAnimation = z11;
        }

        public boolean hasAlpha() {
            return this.hasAlpha;
        }

        public boolean hasAnimation() {
            return this.hasAnimation;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.integration.webp.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface InterfaceC0833RFQ3AA8 {
        int aXYSYCVY();

        int eszJ2B0a();

        long skip(long j10);
    }

    public static N1vNRFSd aXYSYCVY(InputStream inputStream, hw7y7j.AAnYcst aAnYcst) throws IOException {
        if (inputStream == null) {
            return N1vNRFSd.NONE_WEBP;
        }
        if (!inputStream.markSupported()) {
            inputStream = new IMpOqqn(inputStream, aAnYcst);
        }
        inputStream.mark(21);
        try {
            return eszJ2B0a(new LNd998w((InputStream) Lx1jI.zDWsfFRp(inputStream)));
        } finally {
            inputStream.reset();
        }
    }

    public static boolean dUI84(N1vNRFSd n1vNRFSd) {
        return n1vNRFSd == N1vNRFSd.WEBP_SIMPLE || n1vNRFSd == N1vNRFSd.WEBP_LOSSLESS || n1vNRFSd == N1vNRFSd.WEBP_LOSSLESS_WITH_ALPHA || n1vNRFSd == N1vNRFSd.WEBP_EXTENDED || n1vNRFSd == N1vNRFSd.WEBP_EXTENDED_WITH_ALPHA;
    }

    public static N1vNRFSd eLbhX59K(ByteBuffer byteBuffer) {
        return byteBuffer == null ? N1vNRFSd.NONE_WEBP : eszJ2B0a(new AAnYcst((ByteBuffer) Lx1jI.zDWsfFRp(byteBuffer)));
    }

    public static N1vNRFSd eszJ2B0a(InterfaceC0833RFQ3AA8 interfaceC0833RFQ3AA8) {
        if ((((interfaceC0833RFQ3AA8.eszJ2B0a() << 16) & (-65536)) | (interfaceC0833RFQ3AA8.eszJ2B0a() & 65535)) != 1380533830) {
            return N1vNRFSd.NONE_WEBP;
        }
        interfaceC0833RFQ3AA8.skip(4L);
        if ((((interfaceC0833RFQ3AA8.eszJ2B0a() << 16) & (-65536)) | (interfaceC0833RFQ3AA8.eszJ2B0a() & 65535)) != 1464156752) {
            return N1vNRFSd.NONE_WEBP;
        }
        int iEszJ2B0a = ((interfaceC0833RFQ3AA8.eszJ2B0a() << 16) & (-65536)) | (interfaceC0833RFQ3AA8.eszJ2B0a() & 65535);
        if (iEszJ2B0a == 1448097824) {
            return N1vNRFSd.WEBP_SIMPLE;
        }
        if (iEszJ2B0a == 1448097868) {
            interfaceC0833RFQ3AA8.skip(4L);
            return (interfaceC0833RFQ3AA8.aXYSYCVY() & 8) != 0 ? N1vNRFSd.WEBP_LOSSLESS_WITH_ALPHA : N1vNRFSd.WEBP_LOSSLESS;
        }
        if (iEszJ2B0a != 1448097880) {
            return N1vNRFSd.NONE_WEBP;
        }
        interfaceC0833RFQ3AA8.skip(4L);
        int iAXYSYCVY = interfaceC0833RFQ3AA8.aXYSYCVY();
        if ((iAXYSYCVY & 2) != 0) {
            return N1vNRFSd.WEBP_EXTENDED_ANIMATED;
        }
        return (iAXYSYCVY & 16) != 0 ? N1vNRFSd.WEBP_EXTENDED_WITH_ALPHA : N1vNRFSd.WEBP_EXTENDED;
    }

    public static boolean ivfTYNl(N1vNRFSd n1vNRFSd) {
        return n1vNRFSd == N1vNRFSd.WEBP_EXTENDED_ANIMATED;
    }

    public static boolean osx7Pl0E() {
        return true;
    }

    public static N1vNRFSd zDWsfFRp(byte[] bArr, int i10, int i11) {
        return eszJ2B0a(new MY3jR(bArr, i10, i11));
    }
}
