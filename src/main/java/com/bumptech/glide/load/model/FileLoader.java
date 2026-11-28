package com.bumptech.glide.load.model;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.GU39Hcg;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class FileLoader implements com.bumptech.glide.load.model.AAnYcst {
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        void aXYSYCVY(Object obj);

        Object eLbhX59K(File file);

        Class eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class FileDescriptorFactory extends Factory<ParcelFileDescriptor> {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements AAnYcst {
            @Override // com.bumptech.glide.load.model.FileLoader.AAnYcst
            public Class eszJ2B0a() {
                return ParcelFileDescriptor.class;
            }

            @Override // com.bumptech.glide.load.model.FileLoader.AAnYcst
            /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
            public ParcelFileDescriptor eLbhX59K(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }

            @Override // com.bumptech.glide.load.model.FileLoader.AAnYcst
            /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
            public void aXYSYCVY(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }
        }

        public FileDescriptorFactory() {
            super(new MY3jR());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class StreamFactory extends Factory<InputStream> {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements AAnYcst {
            @Override // com.bumptech.glide.load.model.FileLoader.AAnYcst
            public Class eszJ2B0a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.model.FileLoader.AAnYcst
            /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
            public InputStream eLbhX59K(File file) {
                return new FileInputStream(file);
            }

            @Override // com.bumptech.glide.load.model.FileLoader.AAnYcst
            /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
            public void aXYSYCVY(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        }

        public StreamFactory() {
            super(new MY3jR());
        }
    }

    public FileLoader(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.model.AAnYcst.MY3jR eszJ2B0a(File file, int i10, int i11, HicDZW hicDZW) {
        return new com.bumptech.glide.load.model.AAnYcst.MY3jR(new dyjja.AAnYcst(file), new MY3jR(file, this.eszJ2B0a));
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(File file) {
        return true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR implements com.bumptech.glide.load.data.LNd998w {
        public Object gmzPK;
        public final File njNibPNp;
        public final AAnYcst vo5p9AUA;

        public MY3jR(File file, AAnYcst aAnYcst) {
            this.njNibPNp = file;
            this.vo5p9AUA = aAnYcst;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public wtq3v5k.MY3jR aXYSYCVY() {
            return wtq3v5k.MY3jR.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cleanup() {
            Object obj = this.gmzPK;
            if (obj != null) {
                try {
                    this.vo5p9AUA.aXYSYCVY(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void eLbhX59K(GU39Hcg gU39Hcg, com.bumptech.glide.load.data.LNd998w.MY3jR mY3jR) {
            try {
                Object objELbhX59K = this.vo5p9AUA.eLbhX59K(this.njNibPNp);
                this.gmzPK = objELbhX59K;
                mY3jR.zDWsfFRp(objELbhX59K);
            } catch (FileNotFoundException e10) {
                Log.isLoggable("FileLoader", 3);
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
    public static class Factory<Data> implements W7Cnq5 {
        private final AAnYcst opener;

        public Factory(AAnYcst aAnYcst) {
            this.opener = aAnYcst;
        }

        @Override // wjevkne.W7Cnq5
        public final com.bumptech.glide.load.model.AAnYcst build(LNd998w lNd998w) {
            return new FileLoader(this.opener);
        }

        @Override // wjevkne.W7Cnq5
        public final void teardown() {
        }
    }
}
