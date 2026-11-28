package androidx.compose.ui.tooling;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH {
    public static final List aXYSYCVY(tmwql.RFQ3AA8 rfq3aa8, Function1 function1) {
        return zDWsfFRp(rfq3aa8, function1, false, 4, null);
    }

    public static final List eLbhX59K(tmwql.RFQ3AA8 rfq3aa8, Function1 function1, boolean z10) {
        ArrayList arrayList = new ArrayList();
        List listMutableListOf = CollectionsKt.mutableListOf(rfq3aa8);
        while (!listMutableListOf.isEmpty()) {
            tmwql.RFQ3AA8 rfq3aa9 = (tmwql.RFQ3AA8) CollectionsKt.removeLast(listMutableListOf);
            if (((Boolean) function1.invoke(rfq3aa9)).booleanValue()) {
                if (z10) {
                    return CollectionsKt.listOf(rfq3aa9);
                }
                arrayList.add(rfq3aa9);
            }
            listMutableListOf.addAll(rfq3aa9.aXYSYCVY());
        }
        return arrayList;
    }

    public static final Class eszJ2B0a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e10) {
            HicDZW.eszJ2B0a.eszJ2B0a("Unable to find PreviewProvider '" + str + '\'', e10);
            return null;
        }
    }

    public static final tmwql.RFQ3AA8 ivfTYNl(tmwql.RFQ3AA8 rfq3aa8, Function1 function1) {
        return (tmwql.RFQ3AA8) CollectionsKt.firstOrNull(eLbhX59K(rfq3aa8, function1, true));
    }

    public static final Object[] osx7Pl0E(Class cls, int i10) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        int i11 = 0;
        if (cls == null) {
            return new Object[0];
        }
        try {
            Constructor<?>[] constructors = cls.getConstructors();
            int length = constructors.length;
            boolean z10 = false;
            Constructor<?> constructor = null;
            while (true) {
                if (i11 >= length) {
                    if (z10) {
                        break;
                    }
                } else {
                    Constructor<?> constructor2 = constructors[i11];
                    if (constructor2.getParameterTypes().length == 0) {
                        if (!z10) {
                            z10 = true;
                            constructor = constructor2;
                        }
                    }
                    i11++;
                }
                constructor = null;
                break;
            }
            if (constructor == null) {
                throw new IllegalArgumentException("PreviewParameterProvider constructor can not have parameters");
            }
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(null);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type androidx.compose.ui.tooling.preview.PreviewParameterProvider<*>");
            android.support.v4.media.MY3jR.eszJ2B0a(objNewInstance);
            if (i10 < 0) {
                throw null;
            }
            throw null;
        } catch (KotlinReflectionNotSupportedError unused) {
            throw new IllegalStateException("Deploying Compose Previews with PreviewParameterProvider arguments requires adding a dependency to the kotlin-reflect library.\nConsider adding 'debugImplementation \"org.jetbrains.kotlin:kotlin-reflect:$kotlin_version\"' to the module's build.gradle.");
        }
    }

    public static /* synthetic */ List zDWsfFRp(tmwql.RFQ3AA8 rfq3aa8, Function1 function1, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return eLbhX59K(rfq3aa8, function1, z10);
    }
}
