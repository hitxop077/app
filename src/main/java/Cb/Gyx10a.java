package Cb;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Gyx10a extends VI3TfJlk {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gyx10a(p739yb.AAnYcst element) {
        super(element, null);
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public Iterator ivfTYNl(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return collection.iterator();
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public int osx7Pl0E(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return collection.size();
    }
}
