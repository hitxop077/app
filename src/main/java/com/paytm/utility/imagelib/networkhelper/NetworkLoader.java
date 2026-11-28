package com.paytm.utility.imagelib.networkhelper;

import android.content.Context;
import com.bumptech.glide.load.model.AAnYcst;
import com.bumptech.glide.load.model.LNd998w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import wjevkne.W7Cnq5;
import wtq3v5k.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class NetworkLoader implements AAnYcst {
    public final Context eszJ2B0a;

    public NetworkLoader(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AAnYcst.MY3jR eszJ2B0a(wjevkne.AAnYcst model, int i10, int i11, HicDZW options) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(options, "options");
        return new AAnYcst.MY3jR(model, new p735y7.AAnYcst(this.eszJ2B0a, model));
    }

    @Override // com.bumptech.glide.load.model.AAnYcst
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean aXYSYCVY(wjevkne.AAnYcst model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/paytm/utility/imagelib/networkhelper/NetworkLoader$Factory;", "Lwjevkne/W7Cnq5;", "Lwjevkne/AAnYcst;", "Ljava/io/InputStream;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/bumptech/glide/load/model/LNd998w;", "multiFactory", "Lcom/bumptech/glide/load/model/AAnYcst;", "build", "(Lcom/bumptech/glide/load/model/LNd998w;)Lcom/bumptech/glide/load/model/AAnYcst;", "", "teardown", "()V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "android-module-utilityCommon_paytmRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Factory implements W7Cnq5 {
        public static final int $stable = 8;
        private final Context context;

        public Factory(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
        }

        @Override // wjevkne.W7Cnq5
        public AAnYcst build(LNd998w multiFactory) {
            Intrinsics.checkNotNullParameter(multiFactory, "multiFactory");
            return new NetworkLoader(this.context);
        }

        public final Context getContext() {
            return this.context;
        }

        @Override // wjevkne.W7Cnq5
        public void teardown() {
        }
    }
}
