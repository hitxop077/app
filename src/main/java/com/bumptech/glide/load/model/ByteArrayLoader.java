package com.bumptech.glide.load.model;

import com.bumptech.glide.GU39Hcg;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ByteArrayLoader implements com.bumptech.glide.load.model.AAnYcst {
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        Object aXYSYCVY(byte[] bArr);

        Class eszJ2B0a();
    }

    public ByteArrayLoader(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.model.AAnYcst.MY3jR eszJ2B0a(byte[] bArr, int i10, int i11, HicDZW hicDZW) {
        return new com.bumptech.glide.load.model.AAnYcst.MY3jR(new dyjja.AAnYcst(bArr), new AAnYcst(bArr, this.eszJ2B0a));
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(byte[] bArr) {
        return true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements com.bumptech.glide.load.data.LNd998w {
        public final byte[] njNibPNp;
        public final MY3jR vo5p9AUA;

        public AAnYcst(byte[] bArr, MY3jR mY3jR) {
            this.njNibPNp = bArr;
            this.vo5p9AUA = mY3jR;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public wtq3v5k.MY3jR aXYSYCVY() {
            return wtq3v5k.MY3jR.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void eLbhX59K(GU39Hcg gU39Hcg, com.bumptech.glide.load.data.LNd998w.MY3jR mY3jR) {
            mY3jR.zDWsfFRp(this.vo5p9AUA.aXYSYCVY(this.njNibPNp));
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public Class eszJ2B0a() {
            return this.vo5p9AUA.eszJ2B0a();
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cleanup() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class ByteBufferFactory implements W7Cnq5 {

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public class MY3jR implements MY3jR {
            public MY3jR() {
            }

            @Override // com.bumptech.glide.load.model.ByteArrayLoader.MY3jR
            /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
            public ByteBuffer aXYSYCVY(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }

            @Override // com.bumptech.glide.load.model.ByteArrayLoader.MY3jR
            public Class eszJ2B0a() {
                return ByteBuffer.class;
            }
        }

        @Override // wjevkne.W7Cnq5
        public com.bumptech.glide.load.model.AAnYcst build(LNd998w lNd998w) {
            return new ByteArrayLoader(new MY3jR());
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class StreamFactory implements W7Cnq5 {

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public class MY3jR implements MY3jR {
            public MY3jR() {
            }

            @Override // com.bumptech.glide.load.model.ByteArrayLoader.MY3jR
            /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
            public InputStream aXYSYCVY(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }

            @Override // com.bumptech.glide.load.model.ByteArrayLoader.MY3jR
            public Class eszJ2B0a() {
                return InputStream.class;
            }
        }

        @Override // wjevkne.W7Cnq5
        public com.bumptech.glide.load.model.AAnYcst build(LNd998w lNd998w) {
            return new ByteArrayLoader(new MY3jR());
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }
}
