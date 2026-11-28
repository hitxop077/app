package com.paytm.utility.imagelib.urlloader;

import com.bumptech.glide.load.model.AAnYcst;
import com.bumptech.glide.load.model.LNd998w;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import wjevkne.W7Cnq5;
import wjevkne.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\u0005R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/paytm/utility/imagelib/urlloader/PaytmImageUrlLoaderFactory;", "Lwjevkne/W7Cnq5;", "Lx7/AAnYcst;", "Ljava/io/InputStream;", "<init>", "()V", "Lcom/bumptech/glide/load/model/LNd998w;", "multiFactory", "Lcom/bumptech/glide/load/model/AAnYcst;", "build", "(Lcom/bumptech/glide/load/model/LNd998w;)Lcom/bumptech/glide/load/model/AAnYcst;", "", "teardown", "Lwjevkne/XbU7b;", "Lwjevkne/AAnYcst;", "modelCache", "Lwjevkne/XbU7b;", "android-module-utilityCommon_paytmRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PaytmImageUrlLoaderFactory implements W7Cnq5 {
    public static final int $stable = 8;
    private final XbU7b modelCache = new XbU7b(500);

    @Override // wjevkne.W7Cnq5
    public AAnYcst build(LNd998w multiFactory) {
        Intrinsics.checkNotNullParameter(multiFactory, "multiFactory");
        AAnYcst aAnYcstZDWsfFRp = multiFactory.zDWsfFRp(wjevkne.AAnYcst.class, InputStream.class);
        Intrinsics.checkNotNullExpressionValue(aAnYcstZDWsfFRp, "build(...)");
        return new A7.AAnYcst(aAnYcstZDWsfFRp, this.modelCache);
    }

    @Override // wjevkne.W7Cnq5
    public void teardown() {
    }
}
