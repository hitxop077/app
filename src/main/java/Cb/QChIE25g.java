package Cb;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QChIE25g extends BgOcqi {
    public final Ab.XbU7b eLbhX59K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QChIE25g(p739yb.AAnYcst kSerializer, p739yb.AAnYcst vSerializer) {
        super(kSerializer, vSerializer, null);
        Intrinsics.checkNotNullParameter(kSerializer, "kSerializer");
        Intrinsics.checkNotNullParameter(vSerializer, "vSerializer");
        this.eLbhX59K = new UjGBKKw(kSerializer.getDescriptor(), vSerializer.getDescriptor());
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
    public int osx7Pl0E(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return map.size();
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: c1pvtY, reason: merged with bridge method [inline-methods] */
    public Map uTIfLNK0(LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        return linkedHashMap;
    }

    @Override // Cb.BgOcqi, p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
    public Ab.XbU7b getDescriptor() {
        return this.eLbhX59K;
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public LinkedHashMap aXYSYCVY() {
        return new LinkedHashMap();
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
    public Iterator ivfTYNl(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return map.entrySet().iterator();
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: oyaOvpOs, reason: merged with bridge method [inline-methods] */
    public void zDWsfFRp(LinkedHashMap linkedHashMap, int i10) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public int eLbhX59K(LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    @Override // Cb.MY3jR
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public LinkedHashMap q1ORKN(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = map instanceof LinkedHashMap ? (LinkedHashMap) map : null;
        return linkedHashMap == null ? new LinkedHashMap(map) : linkedHashMap;
    }
}
