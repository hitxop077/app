package com.bumptech.glide.load.model;

import android.content.ContentResolver;
import android.net.Uri;
import com.bumptech.glide.load.data.HicDZW;
import com.bumptech.glide.load.data.SFMiYa;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import wjevkne.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class UriLoader implements AAnYcst {
    public static final Set aXYSYCVY = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AssetFileDescriptorFactory implements W7Cnq5, MY3jR {
        private final ContentResolver contentResolver;

        public AssetFileDescriptorFactory(ContentResolver contentResolver) {
            this.contentResolver = contentResolver;
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new UriLoader(this);
        }

        @Override // com.bumptech.glide.load.model.UriLoader.MY3jR
        public com.bumptech.glide.load.data.LNd998w build(Uri uri) {
            return new com.bumptech.glide.load.data.MY3jR(this.contentResolver, uri);
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class FileDescriptorFactory implements W7Cnq5, MY3jR {
        private final ContentResolver contentResolver;

        public FileDescriptorFactory(ContentResolver contentResolver) {
            this.contentResolver = contentResolver;
        }

        @Override // com.bumptech.glide.load.model.UriLoader.MY3jR
        public com.bumptech.glide.load.data.LNd998w build(Uri uri) {
            return new HicDZW(this.contentResolver, uri);
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new UriLoader(this);
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        com.bumptech.glide.load.data.LNd998w build(Uri uri);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class StreamFactory implements W7Cnq5, MY3jR {
        private final ContentResolver contentResolver;

        public StreamFactory(ContentResolver contentResolver) {
            this.contentResolver = contentResolver;
        }

        @Override // com.bumptech.glide.load.model.UriLoader.MY3jR
        public com.bumptech.glide.load.data.LNd998w build(Uri uri) {
            return new SFMiYa(this.contentResolver, uri);
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new UriLoader(this);
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    public UriLoader(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AAnYcst.MY3jR eszJ2B0a(Uri uri, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        return new AAnYcst.MY3jR(new dyjja.AAnYcst(uri), this.eszJ2B0a.build(uri));
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(Uri uri) {
        return aXYSYCVY.contains(uri.getScheme());
    }
}
