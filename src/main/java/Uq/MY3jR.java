package Uq;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.platform.LNd998w;
import p090cr.Kuh1mAB7;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR extends AAnYcst {
    public static final C0205MY3jR dUI84 = new C0205MY3jR(null);
    public static final String oZ7qYn = "PublicSuffixDatabase.list";
    public final String osx7Pl0E;

    /* JADX INFO: renamed from: Uq.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0205MY3jR {
        public /* synthetic */ C0205MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0205MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? oZ7qYn : str);
    }

    @Override // Uq.AAnYcst
    public Kuh1mAB7 ivfTYNl() throws IOException {
        AssetManager assets;
        Context contextAXYSYCVY = LNd998w.eszJ2B0a.aXYSYCVY();
        if (contextAXYSYCVY == null || (assets = contextAXYSYCVY.getAssets()) == null) {
            throw new IOException("Platform applicationContext not initialized");
        }
        InputStream inputStreamOpen = assets.open(zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        return ZKBAd.zPJpxWz(inputStreamOpen);
    }

    @Override // Uq.AAnYcst
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public String zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public MY3jR(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.osx7Pl0E = path;
    }
}
