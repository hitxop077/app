package fe6rs;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy implements arfdww15.B7egvu {
    public final arfdww15.B7egvu eszJ2B0a;

    public VVpVRy(arfdww15.B7egvu b7egvu) {
        this.eszJ2B0a = b7egvu;
    }

    @Override // arfdww15.B7egvu, arfdww15.AL02fFI
    public final /* bridge */ /* synthetic */ Object zza() {
        String string;
        Context contextEszJ2B0a = ((Lx1jI) this.eszJ2B0a).eszJ2B0a();
        try {
            Bundle bundle = contextEszJ2B0a.getPackageManager().getApplicationInfo(contextEszJ2B0a.getPackageName(), 128).metaData;
            if (bundle != null && (string = bundle.getString("local_testing_dir")) != null) {
                return new File(contextEszJ2B0a.getExternalFilesDir(null), string);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }
}
