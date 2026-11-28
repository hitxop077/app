package com.bumptech.glide.load.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.GU39Hcg;
import java.io.IOException;
import java.io.InputStream;
import soch7u.VVpVRy;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements com.bumptech.glide.load.model.AAnYcst {
    public final N1vNRFSd aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface N1vNRFSd {
        void aXYSYCVY(Object obj);

        Object eLbhX59K(Resources.Theme theme, Resources resources, int i10);

        Class eszJ2B0a();
    }

    public MY3jR(Context context, N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = context.getApplicationContext();
        this.aXYSYCVY = n1vNRFSd;
    }

    public static W7Cnq5 dUI84(Context context) {
        return new RFQ3AA8(context);
    }

    public static W7Cnq5 eLbhX59K(Context context) {
        return new C0835MY3jR(context);
    }

    public static W7Cnq5 ivfTYNl(Context context) {
        return new AAnYcst(context);
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(Integer num) {
        return true;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.model.AAnYcst.MY3jR eszJ2B0a(Integer num, int i10, int i11, HicDZW hicDZW) {
        Resources.Theme theme = (Resources.Theme) hicDZW.eLbhX59K(VVpVRy.aXYSYCVY);
        return new com.bumptech.glide.load.model.AAnYcst.MY3jR(new dyjja.AAnYcst(num), new LNd998w(theme, theme != null ? theme.getResources() : this.eszJ2B0a.getResources(), this.aXYSYCVY, num.intValue()));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements W7Cnq5, N1vNRFSd {
        public final Context eszJ2B0a;

        public AAnYcst(Context context) {
            this.eszJ2B0a = context;
        }

        @Override // wjevkne.W7Cnq5
        public com.bumptech.glide.load.model.AAnYcst build(com.bumptech.glide.load.model.LNd998w lNd998w) {
            return new MY3jR(this.eszJ2B0a, this);
        }

        @Override // com.bumptech.glide.load.model.MY3jR.N1vNRFSd
        public Class eszJ2B0a() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.model.MY3jR.N1vNRFSd
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public Drawable eLbhX59K(Resources.Theme theme, Resources resources, int i10) {
            return soch7u.HicDZW.eszJ2B0a(this.eszJ2B0a, i10, theme);
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }

        @Override // com.bumptech.glide.load.model.MY3jR.N1vNRFSd
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(Drawable drawable) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements com.bumptech.glide.load.data.LNd998w {
        public final N1vNRFSd gmzPK;
        public final Resources.Theme njNibPNp;
        public final Resources vo5p9AUA;
        public Object xINpNt2d;
        public final int zYD7SXW6;

        public LNd998w(Resources.Theme theme, Resources resources, N1vNRFSd n1vNRFSd, int i10) {
            this.njNibPNp = theme;
            this.vo5p9AUA = resources;
            this.gmzPK = n1vNRFSd;
            this.zYD7SXW6 = i10;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public wtq3v5k.MY3jR aXYSYCVY() {
            return wtq3v5k.MY3jR.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cleanup() {
            Object obj = this.xINpNt2d;
            if (obj != null) {
                try {
                    this.gmzPK.aXYSYCVY(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void eLbhX59K(GU39Hcg gU39Hcg, com.bumptech.glide.load.data.LNd998w.MY3jR mY3jR) {
            try {
                Object objELbhX59K = this.gmzPK.eLbhX59K(this.njNibPNp, this.vo5p9AUA, this.zYD7SXW6);
                this.xINpNt2d = objELbhX59K;
                mY3jR.zDWsfFRp(objELbhX59K);
            } catch (Resources.NotFoundException e10) {
                mY3jR.ivfTYNl(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public Class eszJ2B0a() {
            return this.gmzPK.eszJ2B0a();
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cancel() {
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.model.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0835MY3jR implements W7Cnq5, N1vNRFSd {
        public final Context eszJ2B0a;

        public C0835MY3jR(Context context) {
            this.eszJ2B0a = context;
        }

        @Override // wjevkne.W7Cnq5
        public com.bumptech.glide.load.model.AAnYcst build(com.bumptech.glide.load.model.LNd998w lNd998w) {
            return new MY3jR(this.eszJ2B0a, this);
        }

        @Override // com.bumptech.glide.load.model.MY3jR.N1vNRFSd
        public Class eszJ2B0a() {
            return AssetFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.model.MY3jR.N1vNRFSd
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public AssetFileDescriptor eLbhX59K(Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResourceFd(i10);
        }

        @Override // com.bumptech.glide.load.model.MY3jR.N1vNRFSd
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements W7Cnq5, N1vNRFSd {
        public final Context eszJ2B0a;

        public RFQ3AA8(Context context) {
            this.eszJ2B0a = context;
        }

        @Override // wjevkne.W7Cnq5
        public com.bumptech.glide.load.model.AAnYcst build(com.bumptech.glide.load.model.LNd998w lNd998w) {
            return new MY3jR(this.eszJ2B0a, this);
        }

        @Override // com.bumptech.glide.load.model.MY3jR.N1vNRFSd
        public Class eszJ2B0a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.model.MY3jR.N1vNRFSd
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public InputStream eLbhX59K(Resources.Theme theme, Resources resources, int i10) {
            return resources.openRawResource(i10);
        }

        @Override // com.bumptech.glide.load.model.MY3jR.N1vNRFSd
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void aXYSYCVY(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }
}
