package com.bumptech.glide.load.model;

import android.content.res.AssetManager;
import android.net.Uri;
import com.bumptech.glide.load.data.GU39Hcg;
import com.bumptech.glide.load.data.VVpVRy;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AssetUriLoader implements AAnYcst {
    public static final int eLbhX59K = 22;
    public final MY3jR aXYSYCVY;
    public final AssetManager eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        com.bumptech.glide.load.data.LNd998w buildFetcher(AssetManager assetManager, String str);
    }

    public AssetUriLoader(AssetManager assetManager, MY3jR mY3jR) {
        this.eszJ2B0a = assetManager;
        this.aXYSYCVY = mY3jR;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AAnYcst.MY3jR eszJ2B0a(Uri uri, int i10, int i11, HicDZW hicDZW) {
        return new AAnYcst.MY3jR(new dyjja.AAnYcst(uri), this.aXYSYCVY.buildFetcher(this.eszJ2B0a, uri.toString().substring(eLbhX59K)));
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class FileDescriptorFactory implements W7Cnq5, MY3jR {
        private final AssetManager assetManager;

        public FileDescriptorFactory(AssetManager assetManager) {
            this.assetManager = assetManager;
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new AssetUriLoader(this.assetManager, this);
        }

        @Override // com.bumptech.glide.load.model.AssetUriLoader.MY3jR
        public com.bumptech.glide.load.data.LNd998w buildFetcher(AssetManager assetManager, String str) {
            return new GU39Hcg(assetManager, str);
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class StreamFactory implements W7Cnq5, MY3jR {
        private final AssetManager assetManager;

        public StreamFactory(AssetManager assetManager) {
            this.assetManager = assetManager;
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new AssetUriLoader(this.assetManager, this);
        }

        @Override // com.bumptech.glide.load.model.AssetUriLoader.MY3jR
        public com.bumptech.glide.load.data.LNd998w buildFetcher(AssetManager assetManager, String str) {
            return new VVpVRy(assetManager, str);
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }
}
