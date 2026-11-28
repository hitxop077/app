package Fn;

import En.ItemData;
import En.JmXmcSi;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final RFQ3AA8 zDWsfFRp = new RFQ3AA8(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    public final List aXYSYCVY;
    public final Map eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eszJ2B0a() {
            return RFQ3AA8.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(Map byType, List global) {
        Intrinsics.checkNotNullParameter(byType, "byType");
        Intrinsics.checkNotNullParameter(global, "global");
        this.eszJ2B0a = byType;
        this.aXYSYCVY = global;
    }

    public final ItemData aXYSYCVY(ItemData item, String str, AAnYcst ctx) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (!osx7Pl0E()) {
            Iterator it2 = ivfTYNl(str).iterator();
            if (it2.hasNext()) {
                android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                throw null;
            }
        }
        return item;
    }

    public final XbU7b eLbhX59K(XbU7b result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (!osx7Pl0E()) {
            Iterator it2 = CollectionsKt.plus((Collection) this.aXYSYCVY, (Iterable) CollectionsKt.flatten(this.eszJ2B0a.values())).iterator();
            if (it2.hasNext()) {
                android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                throw null;
            }
        }
        return result;
    }

    public final List ivfTYNl(String str) {
        return (str == null || !this.eszJ2B0a.containsKey(str)) ? this.aXYSYCVY : CollectionsKt.plus((Collection) this.aXYSYCVY, (Iterable) MapsKt.getValue(this.eszJ2B0a, str));
    }

    public final boolean osx7Pl0E() {
        return this.eszJ2B0a.isEmpty() && this.aXYSYCVY.isEmpty();
    }

    public final JmXmcSi zDWsfFRp(JmXmcSi view, AAnYcst ctx) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (osx7Pl0E()) {
            return view;
        }
        Iterator it2 = ivfTYNl(view.getType()).iterator();
        if (!it2.hasNext()) {
            return view;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
        throw null;
    }

    public /* synthetic */ RFQ3AA8(Map map, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? MapsKt.emptyMap() : map, (i10 & 2) != 0 ? CollectionsKt.emptyList() : list);
    }
}
