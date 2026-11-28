package Cb;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd extends Gyx10a {
    public final Ab.XbU7b aXYSYCVY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(p739yb.AAnYcst element) {
        super(element);
        Intrinsics.checkNotNullParameter(element, "element");
        this.aXYSYCVY = new LNd998w(element.getDescriptor());
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
    public ArrayList q1ORKN(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = list instanceof ArrayList ? (ArrayList) list : null;
        return arrayList == null ? new ArrayList(list) : arrayList;
    }

    @Override // Cb.VI3TfJlk, p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return this.aXYSYCVY;
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public ArrayList aXYSYCVY() {
        return new ArrayList();
    }

    @Override // Cb.VI3TfJlk
    /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
    public void yxejkub(ArrayList arrayList, int i10, Object obj) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        arrayList.add(i10, obj);
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: oyaOvpOs, reason: merged with bridge method [inline-methods] */
    public void zDWsfFRp(ArrayList arrayList, int i10) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        arrayList.ensureCapacity(i10);
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public int eLbhX59K(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public List uTIfLNK0(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        return arrayList;
    }
}
