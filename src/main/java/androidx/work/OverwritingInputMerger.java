package androidx.work;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/OverwritingInputMerger;", "Landroidx/work/SFMiYa;", "<init>", "()V", "", "Landroidx/work/XbU7b;", "inputs", "eszJ2B0a", "(Ljava/util/List;)Landroidx/work/XbU7b;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OverwritingInputMerger extends SFMiYa {
    @Override // androidx.work.SFMiYa
    public XbU7b eszJ2B0a(List inputs) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        XbU7b.MY3jR mY3jR = new XbU7b.MY3jR();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = inputs.iterator();
        while (it2.hasNext()) {
            linkedHashMap.putAll(((XbU7b) it2.next()).ivfTYNl());
        }
        mY3jR.zDWsfFRp(linkedHashMap);
        return mY3jR.eszJ2B0a();
    }
}
