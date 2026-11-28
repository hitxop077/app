package p499qa;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PGzD6265 implements H8UuVVi {
    public final boolean eLbhX59K;
    public final Map zDWsfFRp;

    public PGzD6265(boolean z10, Map values) {
        Intrinsics.checkNotNullParameter(values, "values");
        this.eLbhX59K = z10;
        Map mapEszJ2B0a = z10 ? SFMiYa.eszJ2B0a() : new LinkedHashMap();
        for (Map.Entry entry : values.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add((String) list.get(i10));
            }
            mapEszJ2B0a.put(str, arrayList);
        }
        this.zDWsfFRp = mapEszJ2B0a;
    }

    @Override // p499qa.H8UuVVi
    public final boolean aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // p499qa.H8UuVVi
    public void eLbhX59K(Function2 body) {
        Intrinsics.checkNotNullParameter(body, "body");
        for (Map.Entry entry : this.zDWsfFRp.entrySet()) {
            body.invoke((String) entry.getKey(), (List) entry.getValue());
        }
    }

    @Override // p499qa.H8UuVVi
    public Set entries() {
        return VVpVRy.eszJ2B0a(this.zDWsfFRp.entrySet());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H8UuVVi)) {
            return false;
        }
        H8UuVVi h8UuVVi = (H8UuVVi) obj;
        if (this.eLbhX59K != h8UuVVi.aXYSYCVY()) {
            return false;
        }
        return AliKj1I.zDWsfFRp(entries(), h8UuVVi.entries());
    }

    @Override // p499qa.H8UuVVi
    public List eszJ2B0a(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return zDWsfFRp(name);
    }

    @Override // p499qa.H8UuVVi
    public String get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List listZDWsfFRp = zDWsfFRp(name);
        if (listZDWsfFRp != null) {
            return (String) CollectionsKt.firstOrNull(listZDWsfFRp);
        }
        return null;
    }

    public int hashCode() {
        return AliKj1I.ivfTYNl(entries(), Boolean.hashCode(this.eLbhX59K) * 31);
    }

    @Override // p499qa.H8UuVVi
    public boolean isEmpty() {
        return this.zDWsfFRp.isEmpty();
    }

    @Override // p499qa.H8UuVVi
    public Set names() {
        return VVpVRy.eszJ2B0a(this.zDWsfFRp.keySet());
    }

    public final List zDWsfFRp(String str) {
        return (List) this.zDWsfFRp.get(str);
    }
}
