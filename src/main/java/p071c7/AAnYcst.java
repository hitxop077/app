package p071c7;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Size;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final p101d7.MY3jR aXYSYCVY;
    public final SharedPreferences eszJ2B0a;

    /* JADX INFO: renamed from: c7.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0782AAnYcst {
        AAnYcst oZ7qYn(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements InterfaceC0782AAnYcst {
        public final Context eszJ2B0a;

        public MY3jR(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.eszJ2B0a = context;
        }

        @Override // p071c7.AAnYcst.InterfaceC0782AAnYcst
        public AAnYcst oZ7qYn(int i10) {
            SharedPreferences sharedPreferences = this.eszJ2B0a.getSharedPreferences("scanosaur_prefs_" + i10, 0);
            Intrinsics.checkNotNull(sharedPreferences);
            return new AAnYcst(sharedPreferences);
        }
    }

    public AAnYcst(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.eszJ2B0a = prefs;
        this.aXYSYCVY = new p101d7.MY3jR(AAnYcst.class.getSimpleName());
    }

    public final String aXYSYCVY(W6.MY3jR.AAnYcst.C0217MY3jR c0217MY3jR) {
        return c0217MY3jR.aXYSYCVY() + "," + c0217MY3jR.eszJ2B0a();
    }

    public final void dUI84(W6.MY3jR.AAnYcst size, Size preferredSize) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(preferredSize, "preferredSize");
        SharedPreferences.Editor editorEdit = this.eszJ2B0a.edit();
        W6.MY3jR.AAnYcst.C0217MY3jR c0217MY3jREszJ2B0a = size.eszJ2B0a();
        editorEdit.putString("picture_size", c0217MY3jREszJ2B0a != null ? aXYSYCVY(c0217MY3jREszJ2B0a) : null);
        editorEdit.putString("preview_size", aXYSYCVY(size.aXYSYCVY()));
        editorEdit.putString("current_preferred_size", eLbhX59K(preferredSize));
        editorEdit.apply();
    }

    public final String eLbhX59K(Size size) {
        return size.getWidth() + "," + size.getHeight();
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a.getString("focus_mode", null);
    }

    public final void oZ7qYn(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        SharedPreferences.Editor editorEdit = this.eszJ2B0a.edit();
        editorEdit.putString("focus_mode", mode);
        editorEdit.apply();
    }

    public final int[] osx7Pl0E() {
        Object objM429constructorimpl;
        int[] intArray;
        try {
            Result.Companion companion = Result.INSTANCE;
            String string = this.eszJ2B0a.getString("fps", null);
            if (string != null) {
                List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{","}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
                }
                intArray = CollectionsKt.toIntArray(arrayList);
            } else {
                intArray = null;
            }
            objM429constructorimpl = Result.m429constructorimpl(intArray);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (int[]) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    public final void rjljd6i(int[] iArr) {
        SharedPreferences.Editor editorEdit = this.eszJ2B0a.edit();
        editorEdit.putString("fps", iArr != null ? ArraysKt.joinToString$default(iArr, (CharSequence) ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : null);
        editorEdit.apply();
    }

    public final W6.MY3jR.AAnYcst zDWsfFRp(Size preferredSize) {
        Intrinsics.checkNotNullParameter(preferredSize, "preferredSize");
        if (!Intrinsics.areEqual(this.eszJ2B0a.getString("current_preferred_size", null), eLbhX59K(preferredSize))) {
            return null;
        }
        String string = this.eszJ2B0a.getString("preview_size", null);
        W6.MY3jR.AAnYcst.C0217MY3jR c0217MY3jRZPJpxWz = string != null ? zPJpxWz(string) : null;
        String string2 = this.eszJ2B0a.getString("picture_size", null);
        W6.MY3jR.AAnYcst.C0217MY3jR c0217MY3jRZPJpxWz2 = string2 != null ? zPJpxWz(string2) : null;
        if (c0217MY3jRZPJpxWz != null) {
            return new W6.MY3jR.AAnYcst(c0217MY3jRZPJpxWz, c0217MY3jRZPJpxWz2);
        }
        return null;
    }

    public final W6.MY3jR.AAnYcst.C0217MY3jR zPJpxWz(String str) {
        try {
            Result.Companion companion = Result.INSTANCE;
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
            return new W6.MY3jR.AAnYcst.C0217MY3jR(Integer.parseInt((String) listSplit$default.get(0)), Integer.parseInt((String) listSplit$default.get(1)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            return (W6.MY3jR.AAnYcst.C0217MY3jR) objM429constructorimpl;
        }
    }
}
