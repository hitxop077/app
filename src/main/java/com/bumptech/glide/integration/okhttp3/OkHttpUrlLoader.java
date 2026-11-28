package com.bumptech.glide.integration.okhttp3;

import com.bumptech.glide.load.model.AAnYcst;
import com.bumptech.glide.load.model.LNd998w;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class OkHttpUrlLoader implements AAnYcst {
    public final Call.Factory eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Factory implements W7Cnq5 {
        private static volatile Call.Factory internalClient;
        private final Call.Factory client;

        public Factory() {
            this(getInternalClient());
        }

        private static Call.Factory getInternalClient() {
            if (internalClient == null) {
                synchronized (Factory.class) {
                    try {
                        if (internalClient == null) {
                            internalClient = new OkHttpClient();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return internalClient;
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w lNd998w) {
            return new OkHttpUrlLoader(this.client);
        }

        public Factory(Call.Factory factory) {
            this.client = factory;
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }

    public OkHttpUrlLoader(Call.Factory factory) {
        this.eszJ2B0a = factory;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AAnYcst.MY3jR eszJ2B0a(wjevkne.AAnYcst aAnYcst, int i10, int i11, HicDZW hicDZW) {
        return new AAnYcst.MY3jR(aAnYcst, new dpyz18.MY3jR(this.eszJ2B0a, aAnYcst));
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(wjevkne.AAnYcst aAnYcst) {
        return true;
    }
}
