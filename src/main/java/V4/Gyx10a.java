package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Gyx10a implements RNKsLmd {
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean eLbhX59K(Ref.IntRef intRef, Gyx10a gyx10a, Ref.ObjectRef objectRef, String line) {
        T string;
        int i10;
        Intrinsics.checkNotNullParameter(line, "line");
        if (StringsKt.startsWith$default(line, "TracerPid:", false, 2, (Object) null)) {
            gyx10a.getClass();
            try {
                i10 = Integer.parseInt(StringsKt.trim((CharSequence) StringsKt.substringAfter$default(line, p497q7.SFMiYa.COLON, (String) null, 2, (Object) null)).toString());
            } catch (Throwable unused) {
                i10 = -1;
            }
            intRef.element = i10;
        } else if (StringsKt.startsWith$default(line, "SigBlk:", false, 2, (Object) null)) {
            gyx10a.getClass();
            try {
                string = StringsKt.trim((CharSequence) StringsKt.substringAfter$default(line, p497q7.SFMiYa.COLON, (String) null, 2, (Object) null)).toString();
            } catch (Throwable unused2) {
                string = "";
            }
            objectRef.element = string;
        }
        return intRef.element >= 0 && ((CharSequence) objectRef.element).length() > 0;
    }

    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "TracerPidSigBlkAntiDebug";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        long jEszJ2B0a;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Function1 function1 = new Function1() { // from class: V4.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Gyx10a.eLbhX59K(intRef, this, objectRef, (String) obj));
            }
        };
        ujGBKKw.getClass();
        UjGBKKw.ivfTYNl("/proc/self/status", function1);
        if (intRef.element != 0 || ((CharSequence) objectRef.element).length() == 0) {
            return Boxing.boxBoolean(false);
        }
        String str = (String) objectRef.element;
        try {
            jEszJ2B0a = VVpVRy.eszJ2B0a(str, 0, str.length(), 16);
        } catch (Throwable unused) {
            jEszJ2B0a = 0;
        }
        boolean z10 = (16 & jEszJ2B0a) != 0;
        boolean z11 = (jEszJ2B0a & 262144) != 0;
        if (!z10 && !z11) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("TracerPidSigBlkAntiDebug", "sigblk_leak", "TracerPid:0,SigBlk:mismatch");
        return Boxing.boxBoolean(true);
    }
}
