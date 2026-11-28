package nuw20tz;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class EY5bX {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.camera.core.impl.Q5YIo {
        public final List eszJ2B0a;

        public MY3jR(List list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
            }
            this.eszJ2B0a = Collections.unmodifiableList(new ArrayList(list));
        }

        @Override // androidx.camera.core.impl.Q5YIo
        public List eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public static androidx.camera.core.impl.Q5YIo aXYSYCVY() {
        return eszJ2B0a(new androidx.camera.core.impl.IJQvNt.MY3jR());
    }

    public static androidx.camera.core.impl.Q5YIo eszJ2B0a(androidx.camera.core.impl.IJQvNt... iJQvNtArr) {
        return new MY3jR(Arrays.asList(iJQvNtArr));
    }
}
