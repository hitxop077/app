package C5;

import E5.IntegrityChecks;
import android.content.Context;
import com.google.gson.Gson;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI {
    public static IntegrityChecks eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            InputStream inputStreamOpen = context.getAssets().open("ic.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            Object objFromJson = new Gson().fromJson(p585t5.JQAVH.eszJ2B0a.aXYSYCVY(new String(bArr, Charsets.UTF_8)), (Class<Object>) IntegrityChecks.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (IntegrityChecks) objFromJson;
        } catch (Exception e10) {
            e10.getMessage();
            throw new RuntimeException("Failed to load RootBeer config from assets! Please check the bundled config!!", e10);
        }
    }
}
