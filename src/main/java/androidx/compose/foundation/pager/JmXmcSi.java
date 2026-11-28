package androidx.compose.foundation.pager;

import androidx.compose.ui.layout.O0DWnU;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi implements SFMiYa, O0DWnU {
    public final int aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final List eszJ2B0a;
    public final androidx.compose.foundation.gestures.AliKj1I ivfTYNl;
    public final List jAM6dcNA;
    public final boolean mTWLV;
    public final boolean oZ7qYn;
    public final int osx7Pl0E;
    public final /* synthetic */ O0DWnU oyaOvpOs;
    public float q1ORKN;
    public final N1vNRFSd qLLw0g;
    public final List rJCQt16;
    public final int rjljd6i;
    public final QLaNltKD rtsRj;
    public int uTIfLNK0;
    public boolean uYRSwDm;
    public final androidx.compose.foundation.gestures.snapping.Lx1jI yxejkub;
    public final int zDWsfFRp;
    public final N1vNRFSd zPJpxWz;

    public JmXmcSi(List list, int i10, int i11, int i12, androidx.compose.foundation.gestures.AliKj1I aliKj1I, int i13, int i14, boolean z10, int i15, N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2, float f10, int i16, boolean z11, androidx.compose.foundation.gestures.snapping.Lx1jI lx1jI, O0DWnU o0DWnU, boolean z12, List list2, List list3, QLaNltKD qLaNltKD) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
        this.ivfTYNl = aliKj1I;
        this.osx7Pl0E = i13;
        this.dUI84 = i14;
        this.oZ7qYn = z10;
        this.rjljd6i = i15;
        this.zPJpxWz = n1vNRFSd;
        this.qLLw0g = n1vNRFSd2;
        this.q1ORKN = f10;
        this.uTIfLNK0 = i16;
        this.uYRSwDm = z11;
        this.yxejkub = lx1jI;
        this.mTWLV = z12;
        this.rJCQt16 = list2;
        this.jAM6dcNA = list3;
        this.rtsRj = qLaNltKD;
        this.oyaOvpOs = o0DWnU;
    }

    @Override // androidx.compose.foundation.pager.SFMiYa
    public long aXYSYCVY() {
        return fxz8mb.O5Z56VT6.eszJ2B0a(getWidth(), getHeight());
    }

    public final boolean bsO5Vo(int i10) {
        int i11;
        int iRjljd6i = rjljd6i() + qLLw0g();
        if (!this.mTWLV && !zPJpxWz().isEmpty() && this.zPJpxWz != null && (i11 = this.uTIfLNK0 - i10) >= 0 && i11 < iRjljd6i) {
            float f10 = iRjljd6i != 0 ? i10 / iRjljd6i : 0.0f;
            float f11 = this.q1ORKN - f10;
            if (this.qLLw0g != null && f11 < 0.5f && f11 > -0.5f) {
                N1vNRFSd n1vNRFSd = (N1vNRFSd) CollectionsKt.first(zPJpxWz());
                N1vNRFSd n1vNRFSd2 = (N1vNRFSd) CollectionsKt.last(zPJpxWz());
                if (i10 >= 0 ? Math.min(zDWsfFRp() - n1vNRFSd.eszJ2B0a(), ivfTYNl() - n1vNRFSd2.eszJ2B0a()) > i10 : Math.min((n1vNRFSd.eszJ2B0a() + iRjljd6i) - zDWsfFRp(), (n1vNRFSd2.eszJ2B0a() + iRjljd6i) - ivfTYNl()) > (-i10)) {
                    this.q1ORKN -= f10;
                    this.uTIfLNK0 -= i10;
                    List listZPJpxWz = zPJpxWz();
                    int size = listZPJpxWz.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        ((N1vNRFSd) listZPJpxWz.get(i12)).aXYSYCVY(i10);
                    }
                    List list = this.rJCQt16;
                    int size2 = list.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        ((N1vNRFSd) list.get(i13)).aXYSYCVY(i10);
                    }
                    List list2 = this.jAM6dcNA;
                    int size3 = list2.size();
                    for (int i14 = 0; i14 < size3; i14++) {
                        ((N1vNRFSd) list2.get(i14)).aXYSYCVY(i10);
                    }
                    if (!this.uYRSwDm && i10 > 0) {
                        this.uYRSwDm = true;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.foundation.pager.SFMiYa
    public androidx.compose.foundation.gestures.snapping.Lx1jI dUI84() {
        return this.yxejkub;
    }

    @Override // androidx.compose.foundation.pager.SFMiYa
    public int eLbhX59K() {
        return this.zDWsfFRp;
    }

    @Override // androidx.compose.foundation.pager.SFMiYa
    public androidx.compose.foundation.gestures.AliKj1I eszJ2B0a() {
        return this.ivfTYNl;
    }

    @Override // androidx.compose.ui.layout.O0DWnU
    public int getHeight() {
        return this.oyaOvpOs.getHeight();
    }

    @Override // androidx.compose.ui.layout.O0DWnU
    public int getWidth() {
        return this.oyaOvpOs.getWidth();
    }

    @Override // androidx.compose.foundation.pager.SFMiYa
    public int ivfTYNl() {
        return this.dUI84;
    }

    @Override // androidx.compose.ui.layout.O0DWnU
    public Map jAM6dcNA() {
        return this.oyaOvpOs.jAM6dcNA();
    }

    public final float mTWLV() {
        return this.q1ORKN;
    }

    public final int n84TFkA9() {
        return this.uTIfLNK0;
    }

    @Override // androidx.compose.foundation.pager.SFMiYa
    public boolean oZ7qYn() {
        return this.oZ7qYn;
    }

    @Override // androidx.compose.foundation.pager.SFMiYa
    public int osx7Pl0E() {
        return -zDWsfFRp();
    }

    @Override // androidx.compose.ui.layout.O0DWnU
    public void oyaOvpOs() {
        this.oyaOvpOs.oyaOvpOs();
    }

    @Override // androidx.compose.foundation.pager.SFMiYa
    public int q1ORKN() {
        return this.rjljd6i;
    }

    @Override // androidx.compose.foundation.pager.SFMiYa
    public int qLLw0g() {
        return this.eLbhX59K;
    }

    public final N1vNRFSd rJCQt16() {
        return this.zPJpxWz;
    }

    @Override // androidx.compose.foundation.pager.SFMiYa
    public int rjljd6i() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.ui.layout.O0DWnU
    public Function1 rtsRj() {
        return this.oyaOvpOs.rtsRj();
    }

    public final boolean uTIfLNK0() {
        N1vNRFSd n1vNRFSd = this.zPJpxWz;
        return ((n1vNRFSd != null ? n1vNRFSd.getIndex() : 0) == 0 && this.uTIfLNK0 == 0) ? false : true;
    }

    public final boolean uYRSwDm() {
        return this.uYRSwDm;
    }

    public final N1vNRFSd yxejkub() {
        return this.qLLw0g;
    }

    @Override // androidx.compose.foundation.pager.SFMiYa
    public int zDWsfFRp() {
        return this.osx7Pl0E;
    }

    @Override // androidx.compose.foundation.pager.SFMiYa
    public List zPJpxWz() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ JmXmcSi(List list, int i10, int i11, int i12, androidx.compose.foundation.gestures.AliKj1I aliKj1I, int i13, int i14, boolean z10, int i15, N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2, float f10, int i16, boolean z11, androidx.compose.foundation.gestures.snapping.Lx1jI lx1jI, O0DWnU o0DWnU, boolean z12, List list2, List list3, QLaNltKD qLaNltKD, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i10, i11, i12, aliKj1I, i13, i14, z10, i15, n1vNRFSd, n1vNRFSd2, f10, i16, z11, lx1jI, o0DWnU, z12, (i17 & 131072) != 0 ? CollectionsKt.emptyList() : list2, (i17 & 262144) != 0 ? CollectionsKt.emptyList() : list3, qLaNltKD);
    }
}
