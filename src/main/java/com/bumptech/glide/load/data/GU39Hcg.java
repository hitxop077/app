package com.bumptech.glide.load.data;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg extends AAnYcst {
    public GU39Hcg(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.AAnYcst
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public AssetFileDescriptor ivfTYNl(AssetManager assetManager, String str) {
        return assetManager.openFd(str);
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public Class eszJ2B0a() {
        return AssetFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.AAnYcst
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public void zDWsfFRp(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }
}
