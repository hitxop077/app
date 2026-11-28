package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.core.view.HTDmd;
import de9omo38.AXWzg4r;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy implements Bv3FS {
    public final ArrayList aXYSYCVY;
    public final de9omo38.Lx1jI eszJ2B0a;

    public VVpVRy(de9omo38.Lx1jI densityCompatHelper) {
        Intrinsics.checkNotNullParameter(densityCompatHelper, "densityCompatHelper");
        this.eszJ2B0a = densityCompatHelper;
        this.aXYSYCVY = CollectionsKt.arrayListOf(Integer.valueOf(HTDmd.VI3TfJlk.dUI84()), Integer.valueOf(HTDmd.VI3TfJlk.osx7Pl0E()), Integer.valueOf(HTDmd.VI3TfJlk.eszJ2B0a()), Integer.valueOf(HTDmd.VI3TfJlk.eLbhX59K()), Integer.valueOf(HTDmd.VI3TfJlk.rjljd6i()), Integer.valueOf(HTDmd.VI3TfJlk.ivfTYNl()), Integer.valueOf(HTDmd.VI3TfJlk.zPJpxWz()), Integer.valueOf(HTDmd.VI3TfJlk.aXYSYCVY()));
    }

    public Lx1jI aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AXWzg4r.eszJ2B0a.eszJ2B0a().eszJ2B0a(context, this.eszJ2B0a);
    }

    public Lx1jI eszJ2B0a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return AXWzg4r.eszJ2B0a.eszJ2B0a().aXYSYCVY(activity, this.eszJ2B0a);
    }

    public /* synthetic */ VVpVRy(de9omo38.Lx1jI lx1jI, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? de9omo38.Lx1jI.eszJ2B0a.eszJ2B0a() : lx1jI);
    }
}
