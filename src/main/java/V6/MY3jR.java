package V6;

import android.hardware.Camera;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements U6.MY3jR {
    public static final C0209MY3jR osx7Pl0E = new C0209MY3jR(null);
    public final Camera.Size aXYSYCVY;
    public final int eLbhX59K;
    public final ByteBuffer eszJ2B0a;
    public final int ivfTYNl;
    public final int zDWsfFRp;

    /* JADX INFO: renamed from: V6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0209MY3jR {
        public /* synthetic */ C0209MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final U6.MY3jR eszJ2B0a(ByteBuffer data, Camera camera) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(camera, "camera");
            return new MY3jR(data, camera, null);
        }

        public C0209MY3jR() {
        }
    }

    public /* synthetic */ MY3jR(ByteBuffer byteBuffer, Camera camera, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteBuffer, camera);
    }

    @Override // U6.MY3jR
    public ByteBuffer getData() {
        return this.eszJ2B0a;
    }

    @Override // U6.MY3jR
    public int getHeight() {
        return this.zDWsfFRp;
    }

    @Override // U6.MY3jR
    public int getWidth() {
        return this.eLbhX59K;
    }

    public MY3jR(ByteBuffer byteBuffer, Camera camera) {
        this.eszJ2B0a = byteBuffer;
        Camera.Size previewSize = camera.getParameters().getPreviewSize();
        this.aXYSYCVY = previewSize;
        this.eLbhX59K = previewSize.width;
        this.zDWsfFRp = previewSize.height;
        this.ivfTYNl = camera.getParameters().getPreviewFormat();
    }
}
