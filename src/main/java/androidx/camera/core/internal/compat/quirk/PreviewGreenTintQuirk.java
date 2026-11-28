package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.impl.S104V;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nuw20tz.HUwff;
import nuw20tz.Sk4GIh;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, d2 = {"Landroidx/camera/core/internal/compat/quirk/PreviewGreenTintQuirk;", "Landroidx/camera/core/impl/S104V;", "<init>", "()V", "", "oZ7qYn", "()Z", "", "cameraId", "", "Lnuw20tz/Sk4GIh;", "appUseCases", "rjljd6i", "(Ljava/lang/String;Ljava/util/Collection;)Z", "zPJpxWz", "dUI84", "isMotoE20", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreviewGreenTintQuirk implements S104V {
    public static final PreviewGreenTintQuirk eszJ2B0a = new PreviewGreenTintQuirk();

    private PreviewGreenTintQuirk() {
    }

    public static final boolean oZ7qYn() {
        return eszJ2B0a.dUI84();
    }

    public static final boolean rjljd6i(String cameraId, Collection appUseCases) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(appUseCases, "appUseCases");
        PreviewGreenTintQuirk previewGreenTintQuirk = eszJ2B0a;
        if (previewGreenTintQuirk.dUI84()) {
            return previewGreenTintQuirk.zPJpxWz(cameraId, appUseCases);
        }
        return false;
    }

    public final boolean dUI84() {
        return StringsKt.equals("motorola", Build.BRAND, true) && StringsKt.equals("moto e20", Build.MODEL, true);
    }

    public final boolean zPJpxWz(String cameraId, Collection appUseCases) {
        boolean z10;
        boolean z11;
        if (Intrinsics.areEqual(cameraId, "0") && appUseCases.size() == 2) {
            Collection collection = appUseCases;
            boolean z12 = collection instanceof Collection;
            if (!z12 || !collection.isEmpty()) {
                Iterator it2 = collection.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z10 = false;
                        break;
                    }
                    if (((Sk4GIh) it2.next()) instanceof HUwff) {
                        z10 = true;
                        break;
                    }
                }
            } else {
                z10 = false;
                break;
            }
            if (!z12 || !collection.isEmpty()) {
                Iterator it3 = collection.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z11 = false;
                        break;
                    }
                    Sk4GIh sk4GIh = (Sk4GIh) it3.next();
                    if (sk4GIh.q1ORKN().ivfTYNl(Ncz6mJ.z3luKc) && sk4GIh.q1ORKN().jNLC3lHE() == CkUmZ9.AAnYcst.VIDEO_CAPTURE) {
                        z11 = true;
                        break;
                    }
                }
            } else {
                z11 = false;
                break;
            }
            if (z10 && z11) {
                return true;
            }
        }
        return false;
    }
}
