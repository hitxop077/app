package com.bumptech.glide.load.model;

import android.util.Base64;
import com.bumptech.glide.GU39Hcg;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class DataUrlLoader implements com.bumptech.glide.load.model.AAnYcst {
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        void aXYSYCVY(Object obj);

        Object eLbhX59K(String str);

        Class eszJ2B0a();
    }

    public DataUrlLoader(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    public boolean aXYSYCVY(Object obj) {
        return obj.toString().startsWith("data:image");
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    public com.bumptech.glide.load.model.AAnYcst.MY3jR eszJ2B0a(Object obj, int i10, int i11, HicDZW hicDZW) {
        return new com.bumptech.glide.load.model.AAnYcst.MY3jR(new dyjja.AAnYcst(obj), new AAnYcst(obj.toString(), this.eszJ2B0a));
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst implements com.bumptech.glide.load.data.LNd998w {
        public Object gmzPK;
        public final String njNibPNp;
        public final MY3jR vo5p9AUA;

        public AAnYcst(String str, MY3jR mY3jR) {
            this.njNibPNp = str;
            this.vo5p9AUA = mY3jR;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public wtq3v5k.MY3jR aXYSYCVY() {
            return wtq3v5k.MY3jR.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cleanup() {
            try {
                this.vo5p9AUA.aXYSYCVY(this.gmzPK);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void eLbhX59K(GU39Hcg gU39Hcg, com.bumptech.glide.load.data.LNd998w.MY3jR mY3jR) {
            try {
                Object objELbhX59K = this.vo5p9AUA.eLbhX59K(this.njNibPNp);
                this.gmzPK = objELbhX59K;
                mY3jR.zDWsfFRp(objELbhX59K);
            } catch (IllegalArgumentException e10) {
                mY3jR.ivfTYNl(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public Class eszJ2B0a() {
            return this.vo5p9AUA.eszJ2B0a();
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cancel() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class StreamFactory<Model> implements W7Cnq5 {
        private final MY3jR opener = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements MY3jR {
            public MY3jR() {
            }

            @Override // com.bumptech.glide.load.model.DataUrlLoader.MY3jR
            public Class eszJ2B0a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.model.DataUrlLoader.MY3jR
            /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
            public InputStream eLbhX59K(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }

            @Override // com.bumptech.glide.load.model.DataUrlLoader.MY3jR
            /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
            public void aXYSYCVY(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        }

        @Override // wjevkne.W7Cnq5
        public com.bumptech.glide.load.model.AAnYcst build(LNd998w lNd998w) {
            return new DataUrlLoader(this.opener);
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }
}
