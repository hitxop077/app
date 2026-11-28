package com.bumptech.glide.load.model;

import com.bumptech.glide.GU39Hcg;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class UnitModelLoader implements AAnYcst {
    public static final UnitModelLoader eszJ2B0a = new UnitModelLoader();

    public static UnitModelLoader eLbhX59K() {
        return eszJ2B0a;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    public boolean aXYSYCVY(Object obj) {
        return true;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    public AAnYcst.MY3jR eszJ2B0a(Object obj, int i10, int i11, HicDZW hicDZW) {
        return new AAnYcst.MY3jR(new dyjja.AAnYcst(obj), new MY3jR(obj));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Factory<Model> implements W7Cnq5 {
        private static final Factory<?> FACTORY = new Factory<>();

        @Deprecated
        public Factory() {
        }

        public static <T> Factory<T> getInstance() {
            return (Factory<T>) FACTORY;
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return UnitModelLoader.eLbhX59K();
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements com.bumptech.glide.load.data.LNd998w {
        public final Object njNibPNp;

        public MY3jR(Object obj) {
            this.njNibPNp = obj;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public wtq3v5k.MY3jR aXYSYCVY() {
            return wtq3v5k.MY3jR.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void eLbhX59K(GU39Hcg gU39Hcg, com.bumptech.glide.load.data.LNd998w.MY3jR mY3jR) {
            mY3jR.zDWsfFRp(this.njNibPNp);
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public Class eszJ2B0a() {
            return this.njNibPNp.getClass();
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.LNd998w
        public void cleanup() {
        }
    }
}
