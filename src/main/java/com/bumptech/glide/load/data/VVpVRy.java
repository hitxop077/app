package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class VVpVRy extends AAnYcst {
    public VVpVRy(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.AAnYcst
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public InputStream ivfTYNl(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public Class eszJ2B0a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AAnYcst
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public void zDWsfFRp(InputStream inputStream) throws IOException {
        inputStream.close();
    }
}
