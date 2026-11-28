package Ab;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public List aXYSYCVY;
    public final List dUI84;
    public final List eLbhX59K;
    public final String eszJ2B0a;
    public final List ivfTYNl;
    public final List osx7Pl0E;
    public final Set zDWsfFRp;

    public MY3jR(String serialName) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.eszJ2B0a = serialName;
        this.aXYSYCVY = CollectionsKt.emptyList();
        this.eLbhX59K = new ArrayList();
        this.zDWsfFRp = new HashSet();
        this.ivfTYNl = new ArrayList();
        this.osx7Pl0E = new ArrayList();
        this.dUI84 = new ArrayList();
    }

    public static /* synthetic */ void aXYSYCVY(MY3jR mY3jR, String str, XbU7b xbU7b, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        mY3jR.eszJ2B0a(str, xbU7b, list, z10);
    }

    public final List dUI84() {
        return this.dUI84;
    }

    public final List eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final void eszJ2B0a(String elementName, XbU7b descriptor, List annotations, boolean z10) {
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        if (this.zDWsfFRp.add(elementName)) {
            this.eLbhX59K.add(elementName);
            this.ivfTYNl.add(descriptor);
            this.osx7Pl0E.add(annotations);
            this.dUI84.add(Boolean.valueOf(z10));
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + elementName + "' is already registered in " + this.eszJ2B0a).toString());
    }

    public final List ivfTYNl() {
        return this.ivfTYNl;
    }

    public final void oZ7qYn(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.aXYSYCVY = list;
    }

    public final List osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final List zDWsfFRp() {
        return this.osx7Pl0E;
    }
}
