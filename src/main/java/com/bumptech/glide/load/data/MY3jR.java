package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends Bv3FS {
    public MY3jR(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // com.bumptech.glide.load.data.Bv3FS
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public AssetFileDescriptor ivfTYNl(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
            return assetFileDescriptorOpenAssetFileDescriptor;
        }
        throw new FileNotFoundException("FileDescriptor is null for: " + uri);
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public Class eszJ2B0a() {
        return AssetFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.Bv3FS
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public void zDWsfFRp(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }
}
