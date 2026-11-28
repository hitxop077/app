package com.bumptech.glide.load.model.stream;

import com.bumptech.glide.load.data.JQAVH;
import com.bumptech.glide.load.model.AAnYcst;
import com.bumptech.glide.load.model.LNd998w;
import wjevkne.W7Cnq5;
import wjevkne.XbU7b;
import wtq3v5k.GU39Hcg;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HttpGlideUrlLoader implements AAnYcst {
    public static final GU39Hcg aXYSYCVY = GU39Hcg.osx7Pl0E("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);
    public final XbU7b eszJ2B0a;

    public HttpGlideUrlLoader(XbU7b xbU7b) {
        this.eszJ2B0a = xbU7b;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AAnYcst.MY3jR eszJ2B0a(wjevkne.AAnYcst aAnYcst, int i10, int i11, HicDZW hicDZW) {
        XbU7b xbU7b = this.eszJ2B0a;
        if (xbU7b != null) {
            wjevkne.AAnYcst aAnYcst2 = (wjevkne.AAnYcst) xbU7b.eszJ2B0a(aAnYcst, 0, 0);
            if (aAnYcst2 == null) {
                this.eszJ2B0a.aXYSYCVY(aAnYcst, 0, 0, aAnYcst);
            } else {
                aAnYcst = aAnYcst2;
            }
        }
        return new AAnYcst.MY3jR(aAnYcst, new JQAVH(aAnYcst, ((Integer) hicDZW.eLbhX59K(aXYSYCVY)).intValue()));
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(wjevkne.AAnYcst aAnYcst) {
        return true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class Factory implements W7Cnq5 {
        private final XbU7b modelCache = new XbU7b(500);

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new HttpGlideUrlLoader(this.modelCache);
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }
}
