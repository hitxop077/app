package arfdww15;

import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VI3TfJlk {
    public static U080F eszJ2B0a() {
        switch (Build.VERSION.SDK_INT) {
            case 24:
                return new LksRT6();
            case 25:
                return new IMpOqqn();
            case 26:
                return new ItX6BnZf();
            case 27:
                if (Build.VERSION.PREVIEW_SDK_INT == 0) {
                    return new GMtmhHQ();
                }
                break;
        }
        return new EY5bX();
    }
}
