package S8;

import android.app.Application;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ZTkvew3 {
    public static final Q5YIo eszJ2B0a(AppCompatActivity appCompatActivity, Class viewModelClass) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        UjGBKKw.MY3jR mY3jR = UjGBKKw.zDWsfFRp;
        Application application = appCompatActivity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return new KpPYc30(appCompatActivity, mY3jR.eszJ2B0a(application)).eszJ2B0a(viewModelClass);
    }
}
