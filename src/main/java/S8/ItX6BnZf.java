package S8;

import android.content.Intent;
import android.os.Build;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ItX6BnZf {
    public static final Serializable aXYSYCVY(Intent intent, String key, Class m_class) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(m_class, "m_class");
        if (Build.VERSION.SDK_INT < 33) {
            return intent.getSerializableExtra(key);
        }
        Serializable serializableExtra = intent.getSerializableExtra(key, m_class);
        Intrinsics.checkNotNull(serializableExtra);
        return serializableExtra;
    }

    public static final Parcelable eszJ2B0a(Intent intent, String key, Class m_class) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(m_class, "m_class");
        if (Build.VERSION.SDK_INT >= 33) {
            Object parcelableExtra = intent.getParcelableExtra(key, m_class);
            Intrinsics.checkNotNull(parcelableExtra);
            return (Parcelable) parcelableExtra;
        }
        Parcelable parcelableExtra2 = intent.getParcelableExtra(key);
        Intrinsics.checkNotNull(parcelableExtra2);
        return parcelableExtra2;
    }
}
