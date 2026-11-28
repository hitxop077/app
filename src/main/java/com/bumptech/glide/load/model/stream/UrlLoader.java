package com.bumptech.glide.load.model.stream;

import com.bumptech.glide.load.model.AAnYcst;
import com.bumptech.glide.load.model.LNd998w;
import java.io.InputStream;
import java.net.URL;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class UrlLoader implements AAnYcst {
    public final AAnYcst eszJ2B0a;

    public UrlLoader(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AAnYcst.MY3jR eszJ2B0a(URL url, int i10, int i11, HicDZW hicDZW) {
        return this.eszJ2B0a.eszJ2B0a(new wjevkne.AAnYcst(url), i10, i11, hicDZW);
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(URL url) {
        return true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class StreamFactory implements W7Cnq5 {
        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new UrlLoader(lNd998w.zDWsfFRp(wjevkne.AAnYcst.class, InputStream.class));
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }
}
