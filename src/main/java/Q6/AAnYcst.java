package Q6;

import androidx.camera.view.SFMiYa;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;
import nuw20tz.HUwff;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AAnYcst {
    public static final HUwff eszJ2B0a(SFMiYa sFMiYa) throws IllegalAccessException, NoSuchFieldException {
        Intrinsics.checkNotNullParameter(sFMiYa, "<this>");
        Field declaredField = sFMiYa.getClass().getSuperclass().getDeclaredField("mPreview");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(sFMiYa);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.camera.core.Preview");
        return (HUwff) obj;
    }
}
