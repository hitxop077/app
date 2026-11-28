package com.bumptech.glide.load.model;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class UrlUriLoader implements AAnYcst {
    public static final Set aXYSYCVY = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));
    public final AAnYcst eszJ2B0a;

    public UrlUriLoader(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AAnYcst.MY3jR eszJ2B0a(Uri uri, int i10, int i11, HicDZW hicDZW) {
        return this.eszJ2B0a.eszJ2B0a(new wjevkne.AAnYcst(uri.toString()), i10, i11, hicDZW);
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(Uri uri) {
        return aXYSYCVY.contains(uri.getScheme());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class StreamFactory implements W7Cnq5 {
        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new UrlUriLoader(lNd998w.zDWsfFRp(wjevkne.AAnYcst.class, InputStream.class));
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }
}
