package com.bumptech.glide.load.model;

import android.util.Log;
import com.bumptech.glide.GU39Hcg;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ByteBufferFileLoader implements AAnYcst {
    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AAnYcst.MY3jR eszJ2B0a(File file, int i10, int i11, HicDZW hicDZW) {
        return new AAnYcst.MY3jR(new dyjja.AAnYcst(file), new MY3jR(file));
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(File file) {
        return true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Factory implements W7Cnq5 {
        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new ByteBufferFileLoader();
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements com.bumptech.glide.load.data.LNd998w {
        public final File njNibPNp;

        public MY3jR(File file) {
            this.njNibPNp = file;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public wtq3v5k.MY3jR aXYSYCVY() {
            return wtq3v5k.MY3jR.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void eLbhX59K(GU39Hcg gU39Hcg, com.bumptech.glide.load.data.LNd998w.MY3jR mY3jR) {
            try {
                mY3jR.zDWsfFRp(wjvz9nzo.MY3jR.eszJ2B0a(this.njNibPNp));
            } catch (IOException e10) {
                Log.isLoggable("ByteBufferFileLoader", 3);
                mY3jR.ivfTYNl(e10);
            }
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public Class eszJ2B0a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cleanup() {
        }
    }
}
