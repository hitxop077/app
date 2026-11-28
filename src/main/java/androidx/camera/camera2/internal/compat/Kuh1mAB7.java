package androidx.camera.camera2.internal.compat;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Kuh1mAB7 extends FsJiNjAN {
    public Kuh1mAB7(Context context) {
        super(context);
    }

    @Override // androidx.camera.camera2.internal.compat.ECK8f, androidx.camera.camera2.internal.compat.CWlPQz9u.AAnYcst
    public Set osx7Pl0E() throws GU39Hcg {
        try {
            return this.eszJ2B0a.getConcurrentCameraIds();
        } catch (CameraAccessException e10) {
            throw GU39Hcg.toCameraAccessExceptionCompat(e10);
        }
    }
}
