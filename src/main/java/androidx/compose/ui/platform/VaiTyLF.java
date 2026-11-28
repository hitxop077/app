package androidx.compose.ui.platform;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VaiTyLF {
    public static final Class[] eszJ2B0a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(VaiTyLF.osx7Pl0E(obj));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ sw8h7mi.W7Cnq5 $androidxRegistry;
        final /* synthetic */ String $key;
        final /* synthetic */ boolean $registered;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, sw8h7mi.W7Cnq5 w7Cnq5, String str) {
            super(0);
            this.$registered = z10;
            this.$androidxRegistry = w7Cnq5;
            this.$key = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m241invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m241invoke() {
            if (this.$registered) {
                this.$androidxRegistry.ivfTYNl(this.$key);
            }
        }
    }

    public static final FtRxP0tp aXYSYCVY(View view, sw8h7mi.JQAVH jqavh) {
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) parent;
        Object tag = view2.getTag(androidx.compose.ui.SFMiYa.compose_view_saveable_id_tag);
        String strValueOf = tag instanceof String ? (String) tag : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(view2.getId());
        }
        return eLbhX59K(strValueOf, jqavh);
    }

    public static final Bundle dUI84(Map map) {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            bundle.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
        }
        return bundle;
    }

    public static final FtRxP0tp eLbhX59K(String str, sw8h7mi.JQAVH jqavh) {
        boolean z10;
        String str2 = androidx.compose.runtime.saveable.W7Cnq5.class.getSimpleName() + ':' + str;
        sw8h7mi.W7Cnq5 savedStateRegistry = jqavh.getSavedStateRegistry();
        Bundle bundleEszJ2B0a = savedStateRegistry.eszJ2B0a(str2);
        final androidx.compose.runtime.saveable.W7Cnq5 w7Cnq5EszJ2B0a = androidx.compose.runtime.saveable.HicDZW.eszJ2B0a(bundleEszJ2B0a != null ? oZ7qYn(bundleEszJ2B0a) : null, AAnYcst.INSTANCE);
        try {
            savedStateRegistry.eLbhX59K(str2, new sw8h7mi.W7Cnq5.AAnYcst() { // from class: androidx.compose.ui.platform.PNhZ1c
                @Override // sw8h7mi.W7Cnq5.AAnYcst
                public final Bundle eszJ2B0a() {
                    return VaiTyLF.zDWsfFRp(w7Cnq5EszJ2B0a);
                }
            });
            z10 = true;
        } catch (IllegalArgumentException unused) {
            z10 = false;
        }
        return new FtRxP0tp(w7Cnq5EszJ2B0a, new MY3jR(z10, savedStateRegistry, str2));
    }

    public static final Map oZ7qYn(Bundle bundle) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : bundle.keySet()) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(str);
            Intrinsics.checkNotNull(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }");
            linkedHashMap.put(str, parcelableArrayList);
        }
        return linkedHashMap;
    }

    public static final boolean osx7Pl0E(Object obj) {
        if (obj instanceof androidx.compose.runtime.snapshots.JmXmcSi) {
            androidx.compose.runtime.snapshots.JmXmcSi jmXmcSi = (androidx.compose.runtime.snapshots.JmXmcSi) obj;
            if (jmXmcSi.eLbhX59K() != androidx.compose.runtime.SvaBAkIt.qLLw0g() && jmXmcSi.eLbhX59K() != androidx.compose.runtime.SvaBAkIt.oyaOvpOs() && jmXmcSi.eLbhX59K() != androidx.compose.runtime.SvaBAkIt.rJCQt16()) {
                return false;
            }
            Object value = jmXmcSi.getValue();
            if (value == null) {
                return true;
            }
            return osx7Pl0E(value);
        }
        if ((obj instanceof Function) && (obj instanceof Serializable)) {
            return false;
        }
        for (Class cls : eszJ2B0a) {
            if (cls.isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    public static final Bundle zDWsfFRp(androidx.compose.runtime.saveable.W7Cnq5 w7Cnq5) {
        return dUI84(w7Cnq5.eLbhX59K());
    }
}
